# Hide HealthBar

Server-side Hytale mod that hides entity health bars and combat text, separately for players and NPCs.

Download it on [CurseForge](https://www.curseforge.com/hytale/mods/hide-healthbar).

## Install

Requires Hytale Server 0.8.0 or a later 0.8 release, or 0.9.0-pre.1 or any later 0.9 version. The same jar runs on both.

Put `HideHealthBar-1.1.4.jar` in the server's `mods` folder.

## Configuration

`mods/HideHealthBar/config.json`:

```json
{
  "targets": [
    { "target": "players", "hideHealthBar": true, "hideDamage": true },
    { "target": "npcs", "hideHealthBar": true, "hideDamage": true }
  ]
}
```

Only the entity UI is hidden. Health, damage and the player's own HUD are unchanged.

## Commands

`/hhb` is short for `/hidehealthbar`. Commands require `xytronix.hide_healthbar.command.hidehealthbar` and the node of the subcommand, such as `xytronix.hide_healthbar.command.hidehealthbar.toggle`.

- `/hhb status`
- `/hhb toggle <players|npcs> <healthbar|damage|all>`
- `/hhb reload`

`/hhb toggle` saves to `config.json`. `/hhb reload` reads the file again after editing it by hand.

Changes apply to entities as they load. Restart to apply them to every entity.

## Building

Run `./hytale-mvn clean verify` with JDK 27, Maven 3.9+ and curl. It builds against the newest Hytale pre-release and tests against both that and the newest release. The JAR records both in `META-INF/MANIFEST.MF` as `Hytale-Pre-Release` and `Hytale-Release`. To reproduce a build, set `HYTALE_RELEASE` and `HYTALE_PRE_RELEASE` to those versions.

## License

[MIT](LICENSE).
