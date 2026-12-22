Blocked Survival adds a Survival Lock switch to the Create New World screen. It is for players who want the Hardcore rules about game mode and cheats but still want to respawn when they die.

## How to use it

1. Open Create New World and pick your difficulty.
2. Turn Survival Lock on.
3. Create the world.

The lock cannot be switched off from inside the game.

## What it does

With the lock on, the world stays in Survival and keeps the difficulty you picked. Commands such as `/gamemode`, `/difficulty` and `/gamerule` are refused. The matching buttons are greyed out when you create the world, in the world options and in Open to LAN, including for LAN guests.

These commands still work: `/help`, `/list`, `/me`, `/msg`, `/tell`, `/w`, `/teammsg`, `/tm` and `/trigger`. Advancements work as usual.

## Limits

- The switch only applies to new worlds. It does not appear for worlds you already have.
- The lock is a file called `blocked_survival.lock` in the world folder. If you delete it, or open the world without the mod, the lock is gone.
- Command blocks and the server console can still run commands.
- A dedicated server has no switch. Create the world with the lock in singleplayer, then copy the world folder to the server. Players need the mod too, otherwise its messages show up as raw text.

## Requirements

Fabric Loader and Fabric API. Download the file that matches your Minecraft version: 1.20.1, 1.21.1, 1.21.4, 1.21.5, 1.21.8, 1.21.10, 1.21.11, 26.1.2, 26.2, 26.3, 26.4 or 26.4.1.

---

## Português

Blocked Survival coloca a chave Trava Sobrevivência na tela Criar Novo Mundo. Com ela ligada, o mundo fica em Sobrevivência, na dificuldade que você escolheu, e sem comandos de trapaça. Você continua renascendo quando morre. Escolha a dificuldade antes de ligar a chave. Precisa de Fabric Loader e Fabric API.
