# CozyFun - Minecraft Plugin

CozyFun is a fun and cozy Minecraft plugin for Paper servers that adds cozy building and roleplay extras: players can sit on stair blocks, wrap themselves in a warm `/cozy` particle moment, and receive a small builder's gift kit with `/gift`. It is lightweight, permission-controlled, and ready to drop into any modern Paper 1.21 server.

## Install

1. Build the plugin with Maven: run `mvn package` in the project root. The jar is created in the `target/` folder as `plugin.jar`.
2. Copy `plugin.jar` into your server's `plugins/` folder.
3. Restart the server. On startup the console logs: "CozyFun enabled: /cozy, /gift and stair sitting are ready."

## Use

- **Sit on stairs:** Right-click any bottom-half stair block (empty hands, not sneaking). You will sit on the stair facing its direction. Sneak off or leave the server to stand up; the seat armor stand is removed automatically.
- **`/cozy`:** Spawns campfire smoke, warm dust particles and hearts around you, extinguishes any fire on you, and shows a cozy message. Requires permission `cozyfun.cozy` (default: all players).
- **`/gift`:** Adds a builder's gift kit to your inventory: 4 lanterns, 16 oak stairs, 8 red carpet, 8 cookies, and a "Cozy Builder's Shovel" enchanted with Efficiency II. Requires permission `cozyfun.gift` (default: all players).
- **`cozyfun.sit`:** Permission controlling stair sitting (default: all players).

Requires Java 21 and a Paper 1.21+ server.

---

More Minecraft plugin projects by EnderDevelopment: https://github.com/EnderDevelopment

Project page: https://dash.enderdevelopment.com/community/4586a0d0-50be-474e-a61f-91858f23d072?utm_source=github&utm_medium=readme&utm_campaign=auto_publish&utm_content=4586a0d0-50be-474e-a61f-91858f23d072
