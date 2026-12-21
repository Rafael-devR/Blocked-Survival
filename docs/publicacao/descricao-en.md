# Blocked Survival

**Commit to your Survival world. No shortcuts.**

Blocked Survival adds one switch to the **Create New World** screen: **Survival Lock**.
Turn it on and the world is locked like Hardcore, but **without permadeath**.

## What gets locked, forever
- **Game mode** stays Survival (also for LAN guests)
- **Difficulty** stays the one you picked
- **Commands** are disabled for players (`/gamemode`, `/difficulty`, `/gamerule`, F3+F4...)
- The matching buttons are greyed out, both when creating the world and in the in-game world options

Chat commands such as `/msg`, `/me` and `/help` keep working. Advancements keep working.

## Good to know
- The lock only exists for worlds **created** with the switch on.
- It is stored in `blocked_survival.lock` inside the world folder. Deleting that file by hand,
  or opening the world without the mod, removes the lock: no mod can prevent that.
- On multiplayer servers, install it on the server too.

Requires **Fabric Loader** and **Fabric API**.
