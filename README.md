# Hide HealthBar

Server-side Hytale mod that hides entity health bars and combat text, separately for players and NPCs.

## Install

Requires Hytale Server 0.7.7 or a later 0.7 release, or Hytale 0.8.0-pre.6 or a later 0.8 release. The same jar runs on both.

Put `HideHealthBar-1.1.3.jar` in the server's `mods` folder. To build it yourself, run `mvn clean verify` (JDK 25, Maven 3.9+). The build compiles against Hytale 0.8.0-pre.8 and runs the tests against both 0.8.0-pre.8 and 0.7.7.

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

`/hhb` is short for `/hidehealthbar`. Commands require `xytronix.hide_healthbar.command.hidehealthbar` plus the subcommand node (`status`, `toggle`, `reload`).

- `/hhb status`
- `/hhb toggle <players|npcs> <healthbar|damage|all>`
- `/hhb reload`

Changes apply to entities as they load. Restart to apply them to every entity.
