# Como publicar no Modrinth e no CurseForge

Antes de começar, crie a release (só uma vez): no GitHub, aba **Actions** → **Release** → **Run workflow**.
Depois baixe os arquivos `.jar` na página de **Releases** do repositório.
Cada `.jar` serve para **uma** versão do Minecraft (ela está no nome: `+mc1.21.1`, etc.).

| Item | Valor |
|---|---|
| Nome | Blocked Survival |
| Resumo (summary) | A Hardcore-style lock for Survival worlds: game mode, difficulty and commands, without permadeath. |
| Descrição | copie de `docs/publicacao/descricao-en.md` |
| Ícone | `src/main/resources/assets/blockedsurvival/icon.png` |
| Licença | MIT |
| Loader | Fabric |
| Ambiente | Cliente obrigatório; servidor opcional |
| Dependência obrigatória | Fabric API |
| Categorias | Game Mechanics, Utility |

Tire de 2 a 4 capturas de tela (a chavinha na criação do mundo e a tela de Opções do mundo com tudo cinza).

## Modrinth (recomendado começar por aqui)
1. Entre em https://modrinth.com e clique em **Sign in** (dá para usar a conta do GitHub).
2. Clique no **+** no topo → **New project**.
3. Preencha nome, URL (`blocked-survival`), visibilidade **Public** e o resumo.
4. Em **Description**, cole a descrição. Em **Gallery**, envie as capturas. No ícone, envie o `icon.png`.
5. Em **Settings → Tags**, escolha as categorias; em **License**, escolha **MIT**.
6. Aba **Versions → Upload a version**. Para cada `.jar`:
   - Arraste o arquivo.
   - Número da versão: `1.2.0+mc<versão>` (o mesmo do nome do arquivo).
   - Loader: **Fabric**. Versão do jogo: a do nome (no arquivo 26.4.1, marque **26.4** e **26.4.1**).
   - Em **Dependencies**, adicione **Fabric API** como *Required*.
7. Volte à página do projeto e clique em **Submit for review**. A revisão costuma levar de horas a alguns dias.

## CurseForge
1. Entre em https://authors.curseforge.com e faça login (ou crie a conta).
2. **Create Project** → jogo **Minecraft** → tipo **Mods**.
3. Preencha nome, resumo, descrição, ícone, categorias e licença **MIT**. Envie.
4. No projeto, aba **Files → Upload file**. Para cada `.jar`:
   - **Release type**: Release.
   - **Supported versions**: a versão do Minecraft, **Fabric**, a versão do Java (17 para 1.20.1, 21 para 1.21.x, 25 para 26.x) e **Client** e **Server**.
   - **Related projects**: **Fabric API** como *Required dependency*.
5. Aguarde a aprovação do projeto e dos arquivos.

## Cuidados
- Publique com a sua conta e leia as regras de cada site.
- Não use o logo oficial do Minecraft nem diga que o mod é oficial.
- O repositório está **privado**. Se quiser que o link "Source" funcione para o público, deixe-o público
  em *GitHub → Settings → General → Danger Zone → Change visibility*. Não é obrigatório para publicar.
