# XP/Ore Command Block Filler — Minecraft Plugin

A Minecraft plugin that lets players spend XP levels and experience points to instantly fill a mining area around themselves with randomly generated ores. Acting as a player-driven alternative to command blocks, the plugin converts a configurable radius of air and stone into a weighted mix of coal, iron, copper, gold, redstone, lapis, diamond, emerald and deepslate diamond ores. It is built for Paper/Spigot servers running Minecraft 1.21 and is ideal for survival, skyblock or mining-focused servers where players should be able to buy fresh mining material with their experience.

## Install

1. Build the project with Maven (`mvn package`) or download the prebuilt `plugin.jar`.
2. Copy the jar into your server's `plugins` folder.
3. Restart the server. The plugin registers the `/fillmine` command and prints a startup message to the console.

## Use

1. Stand where you want the mining area to appear. The area is generated around your feet block, so it works well standing in a stone or air chamber.
2. Run `/fillmine <radius>`, for example `/fillmine 3`. Radius must be between 1 and 8; omitting it uses a default radius of 3.
3. If you have enough XP (levels cost scales as twice the radius, plus 1.5 XP points per radius), the levels and XP are deducted and the area is filled.
4. Only air and stone blocks are replaced, and the block at your feet is never changed, so you cannot be trapped inside ore.
5. Use `/fillmine` again whenever you want a fresh batch of ores. The command requires the `orefille.use` permission (granted to all players by default).

---

More Minecraft plugin projects by EnderDevelopment: https://github.com/EnderDevelopment

Project page: https://dash.enderdevelopment.com/community/a491b35b-c337-49a4-a541-51a78e5b517b?utm_source=github&utm_medium=readme&utm_campaign=auto_publish&utm_content=a491b35b-c337-49a4-a541-51a78e5b517b
