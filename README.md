# Blocked Survival (Fabric, Minecraft Java 26.4.1)

Mod Fabric que adiciona uma **chavinha "Trava Sobrevivência"** na aba *Jogo* da tela
**Criar Novo Mundo**, logo abaixo de "Permitir Comandos".

Com a chavinha ligada o mundo fica travado **para sempre**, como no Hardcore (mas sem morte permanente):

- **Modo de jogo**: sempre Sobrevivência (qualquer outro é revertido em até 0,5 s; vale também para convidados via LAN).
- **Dificuldade**: a escolhida na criação fica travada (usa o mesmo cadeado de dificuldade do jogo, que reaparece sozinho se alguém o tirar).
- **Comandos**: bloqueados para jogadores (inclui F3+F4/F3+N, `/gamemode`, `/difficulty`, `/gamerule`...).
  Só passam `help, list, me, msg, tell, w, teammsg, tm, trigger`.
- "Permitir Comandos" nasce desligado. **Conquistas (advancements) continuam funcionando.**

Não há botão, comando nem opção para desativar.

## Instalar
1. Instale o [Fabric Loader](https://fabricmc.net/use/installer/) para **26.4.1** e o [Fabric API](https://modrinth.com/mod/fabric-api).
2. Precisa de **Java 25** (o launcher oficial já traz).
3. Baixe `dist/blocked-survival-1.0.0.jar` deste repositório e coloque na pasta `mods`.
4. Criar Novo Mundo → aba **Jogo** → ligue **Trava Sobrevivência** → Criar.

## Compilar
- **No GitHub**: aba *Actions* → workflow *Build mod* → baixe o artefato `blocked-survival-mod`.
- **Local**: `./gradlew build` (JDK 25) → `build/libs/blocked-survival-1.0.0.jar`.

## Como funciona / limites honestos
- A trava vira o arquivo `blocked_survival.lock` dentro da pasta do mundo. O mod nunca o apaga.
- Quem apagar esse arquivo à mão (ou jogar o mundo sem o mod instalado) consegue burlar a trava. Nenhum mod consegue impedir isso;
  se quiser mais proteção, deixe outra pessoa guardar o mod / a pasta `saves`.
- Mundos antigos não ganham a chavinha: ela só existe na criação.
- Feito para 26.4.1. Outras versões podem exigir ajustes nos mixins.

`bedrock-addon-BlockedSurvival_BP/` é a versão antiga para Bedrock (desativa conquistas).
