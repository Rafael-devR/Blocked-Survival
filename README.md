<p align="center">
  <img src="src/main/resources/assets/blockedsurvival/icon.png" width="128" alt="Blocked Survival">
</p>

<h1 align="center">Blocked Survival</h1>

<p align="center">Mod Fabric para Minecraft Java que trava o modo de jogo, a dificuldade e os comandos de um mundo de Sobrevivência.</p>

Ao criar um mundo, escolha a dificuldade e ligue a chave **Trava Sobrevivência**. O mundo passa a seguir as
travas do Hardcore, e você continua renascendo quando morre. Não há botão nem comando para desligar.

| Criar Novo Mundo | Opções do mundo |
|---|---|
| ![Chavinha na criação do mundo](docs/screenshots/criar-mundo.png) | ![Opções bloqueadas](docs/screenshots/opcoes-do-mundo.png) |

## O que trava
O modo de jogo fica em Sobrevivência, inclusive para convidados via LAN, e a dificuldade fica na que você
escolheu. Comandos como `/gamemode`, `/difficulty` e `/gamerule` são recusados. Os botões correspondentes
ficam cinza na criação do mundo, em Abrir para LAN e em Opções do mundo.

Continuam funcionando: `help, list, me, msg, tell, w, teammsg, tm, trigger`. As conquistas também.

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
5. Em Criar Novo Mundo, na aba **Jogo**, escolha a dificuldade, ligue **Trava Sobrevivência** e crie o mundo.

## Limites
- A chave só aparece na criação de mundos novos.
- A trava é o arquivo `blocked_survival.lock` na pasta do mundo. Apagar o arquivo, ou abrir o mundo sem
  o mod, remove a trava.
- Blocos de comando e o console do servidor não são bloqueados.
- Servidor dedicado não tem a chave: copie para ele um mundo criado com a trava. Os jogadores também
  precisam do mod.

## Desenvolvimento
```bash
./gradlew build -Pmc=1.21.1      # gera build/1.21.1/libs/
./gradlew runClient -Pmc=26.4.1  # abre o jogo com o mod
```
Compile com JDK 25. O código comum fica em `src/`; o que muda entre versões fica em `compat/`,
e cada `versions/<versão>.properties` escolhe os módulos.

- [Documento do projeto](docs/PROJETO.md)
- [Changelog](CHANGELOG.md)
- [Como publicar no Modrinth e CurseForge](docs/publicacao/PUBLICAR.md)

## Licença
[MIT](LICENSE)
