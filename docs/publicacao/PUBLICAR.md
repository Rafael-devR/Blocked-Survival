# Como publicar no Modrinth e no CurseForge

Os arquivos `.jar` estão na página de Releases do repositório. Baixe os que **não** terminam em `-dev.jar`.
Cada um serve para uma versão do Minecraft, escrita no nome (`+mc1.21.1`, por exemplo).

## Dados do projeto

| Campo | O que colocar |
|---|---|
| Nome | Blocked Survival |
| Resumo (summary) | Lock a Survival world's game mode, difficulty and commands, like Hardcore, but you still respawn. |
| Descrição no Modrinth | [modrinth.md](modrinth.md) |
| Descrição no CurseForge | [curseforge.md](curseforge.md) |
| Ícone | `src/main/resources/assets/blockedsurvival/icon.png` |
| Capturas | as duas de `docs/screenshots/` |
| Licença | MIT |
| Loader | Fabric |
| Ambiente | cliente obrigatório, servidor opcional |
| Dependência obrigatória | Fabric API |
| Categorias | Game Mechanics e Utility (ou as mais parecidas que o site oferecer) |

## Modrinth

1. Entre em https://modrinth.com com a conta do GitHub.
2. Clique em **+** e depois em **New project**. Use `blocked-survival` como URL e cole o resumo.
3. Em **Description**, abra `modrinth.md` no GitHub, clique no botão **Raw**, copie tudo e cole.
4. Envie o ícone. Em **Gallery**, envie as capturas.
5. Em **Settings**, escolha as categorias e a licença MIT.
6. Em **Versions**, envie um `.jar` por vez:
   - número da versão: `1.2.0+mc<versão>`
   - loader: Fabric
   - versão do jogo: a do nome do arquivo (no de 26.4.1, marque 26.4 e 26.4.1)
   - dependência: Fabric API, como *Required*
7. Clique em **Submit for review**.

## CurseForge

1. Entre em https://authors.curseforge.com.
2. Clique em **Create Project**, escolha Minecraft e depois Mods.
3. Preencha nome e resumo. Para a descrição, abra `curseforge.md` no GitHub, selecione o texto **já formatado**
   (a visão normal, sem ser Raw), copie e cole no editor. Assim os títulos e listas vêm junto.
4. Envie o ícone e, em **Images**, as capturas. Escolha a licença MIT.
5. Em **Files**, envie um `.jar` por vez:
   - tipo: Release
   - versões: a do Minecraft, Fabric, a do Java (17 para 1.20.1, 21 para 1.21.x, 25 para 26.x), Client e Server
   - dependência: Fabric API, como *Required dependency*

## Antes de enviar

- Leia as regras de cada site. Os dois analisam o projeto antes de publicar.
- Não use o logo oficial do Minecraft nem diga que o mod é oficial.
- O repositório está privado. Só preencha o link "Source" se você tornar o repositório público.
