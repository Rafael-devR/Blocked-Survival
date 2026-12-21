<p align="center">
  <img src="src/main/resources/assets/blockedsurvival/icon.png" width="128" alt="Blocked Survival">
</p>

<h1 align="center">Blocked Survival</h1>

<p align="center">A trava do Hardcore no seu mundo de Sobrevivência, sem morte permanente.<br>
<i>Mod Fabric para Minecraft Java.</i></p>

Ligue a chavinha **Trava Sobrevivência** ao criar o mundo e não há volta: modo de jogo,
dificuldade e comandos ficam bloqueados para sempre.

| Criar Novo Mundo | Opções do mundo |
|---|---|
| ![Chavinha na criação do mundo](docs/screenshots/criar-mundo.png) | ![Opções bloqueadas](docs/screenshots/opcoes-do-mundo.png) |

## O que trava
- **Modo de jogo** sempre Sobrevivência (inclusive para convidados via LAN).
- **Dificuldade** escolhida na criação.
- **Comandos** bloqueados para jogadores (`/gamemode`, `/difficulty`, `/gamerule`, F3+F4...).
  Continuam liberados: `help, list, me, msg, tell, w, teammsg, tm, trigger`.
- **Botões** correspondentes ficam cinza: criação do mundo, Abrir para LAN e Opções do mundo.
- Conquistas (advancements) continuam funcionando.

## Versões suportadas
| Minecraft | Java | Arquivo |
|---|---|---|
| 26.4 / 26.4.1 | 25 | `blocked-survival-1.2.0+mc26.4.1.jar` |
| 26.3, 26.2, 26.1.2 | 25 | `blocked-survival-1.2.0+mc<versão>.jar` |
| 1.21.11, 1.21.10, 1.21.8, 1.21.5, 1.21.4, 1.21.1 | 21 | `blocked-survival-1.2.0+mc<versão>.jar` |
| 1.20.1 | 17 | `blocked-survival-1.2.0+mc1.20.1.jar` |

## Instalação
1. Instale o [Fabric Loader](https://fabricmc.net/use/installer/) para a sua versão.
2. Baixe o [Fabric API](https://modrinth.com/mod/fabric-api) da mesma versão.
3. Baixe o `.jar` da sua versão em [Releases](../../releases).
4. Coloque os dois na pasta `mods`.
5. Criar Novo Mundo → aba **Jogo** → **Trava Sobrevivência** → Criar.

## Limites
- A trava existe só em mundos **criados** com a chavinha ligada.
- Ela é o arquivo `blocked_survival.lock` na pasta do mundo. Apagar o arquivo à mão, ou abrir o
  mundo sem o mod, remove a trava. Nenhum mod consegue impedir isso.
- Em servidor multiplayer, instale o mod também no servidor.

## Desenvolvimento
```bash
./gradlew build -Pmc=1.21.1      # gera build/1.21.1/libs/
./gradlew runClient -Pmc=26.4.1  # abre o jogo com o mod
```
Compile com JDK 25. O código comum fica em `src/`; o que muda entre versões fica em `compat/`,
e cada `versions/<versão>.properties` escolhe os módulos.

- [Changelog](CHANGELOG.md)
- [Como publicar no Modrinth e CurseForge](docs/publicacao/PUBLICAR.md)

## Licença
[MIT](LICENSE)
