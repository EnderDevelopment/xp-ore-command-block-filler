package com.enderdevelopment.plugin;

import net.kyori.adventure.text.Component;
import net.kyori.adventure.text.format.NamedTextColor;
import org.bukkit.Location;
import org.bukkit.Material;
import org.bukkit.block.Block;
import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;

import java.util.List;
import java.util.Random;

public class FillMineCommand implements CommandExecutor {

    private static final List<WeightedOre> ORE_TABLE = List.of(
            new WeightedOre(Material.COAL_ORE,    30),
            new WeightedOre(Material.IRON_ORE,    25),
            new WeightedOre(Material.COPPER_ORE,  20),
            new WeightedOre(Material.GOLD_ORE,    12),
            new WeightedOre(Material.REDSTONE_ORE, 10),
            new WeightedOre(Material.LAPIS_ORE,    8),
            new WeightedOre(Material.DIAMOND_ORE,  5),
            new WeightedOre(Material.EMERALD_ORE,  3),
            new WeightedOre(Material.DEEPSLATE_DIAMOND_ORE, 2)
    );
    private static final int TOTAL_WEIGHT = ORE_TABLE.stream()
            .mapToInt(WeightedOre::weight).sum();

    private static final int MAX_RADIUS = 8;

    private final Main plugin;
    private final Random random = new Random();

    public FillMineCommand(Main plugin) {
        this.plugin = plugin;
    }

    @Override
    public boolean onCommand(CommandSender sender, Command command, String label, String[] args) {
        if (!(sender instanceof Player player)) {
            sender.sendMessage(Component.text("Only players can use this command.", NamedTextColor.RED));
            return true;
        }

        int radius = 3;
        if (args.length >= 1) {
            try {
                radius = Integer.parseInt(args[0]);
            } catch (NumberFormatException e) {
                player.sendMessage(Component.text("Radius must be a number.", NamedTextColor.RED));
                return true;
            }
            if (radius < 1 || radius > MAX_RADIUS) {
                player.sendMessage(Component.text("Radius must be between 1 and " + MAX_RADIUS + ".",
                        NamedTextColor.RED));
                return true;
            }
        }

        // Build the area around the player's feet block.
        Location base = player.getLocation().getBlock().getLocation();
        int side = radius * 2 + 1;
        int volume = side * side * side;

        // Cost: each block costs a small share of xp; level cost scales with radius.
        int levelCost = radius * 2;
        float xpCost = radius * 1.5f;

        if (player.getLevel() < levelCost
                || (player.getLevel() == levelCost && player.getExp() < xpCost)) {
            player.sendMessage(Component.text("Not enough XP! You need level " + levelCost
                    + " and " + Math.round(xpCost) + " extra XP points.", NamedTextColor.RED));
            return true;
        }

        // Take the XP away.
        player.setLevel(player.getLevel() - levelCost);
        player.setExp(Math.max(0.0f, player.getExp() - xpCost));

        int filled = 0;
        for (int x = -radius; x <= radius; x++) {
            for (int y = -1; y <= radius; y++) {
                for (int z = -radius; z <= radius; z++) {
                    if (x == 0 && y == 0 && z == 0) {
                        continue; // never trap the player in ore
                    }
                    Block block = base.clone().add(x, y, z).getBlock();
                    if (block.getType().isAir() || block.getType() == Material.STONE) {
                        block.setType(pickOre());
                        filled++;
                    }
                }
            }
        }

        player.sendMessage(Component.text("Filled " + filled + " blocks with ores for "
                + levelCost + " levels and " + Math.round(xpCost) + " XP.",
                NamedTextColor.GREEN));
        return true;
    }

    private Material pickOre() {
        int roll = random.nextInt(TOTAL_WEIGHT);
        for (WeightedOre ore : ORE_TABLE) {
            roll -= ore.weight();
            if (roll < 0) {
                return ore.material();
            }
        }
        return Material.COAL_ORE;
    }

    private record WeightedOre(Material material, int weight) {}
}
