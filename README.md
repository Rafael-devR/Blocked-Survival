# Blocked-Survival

Addon (Behavior Pack) para Minecraft Bedrock que cria uma "trava" no modo Sobrevivência,
parecida com a do Hardcore: depois de ativada, **modo de jogo e dificuldade não mudam mais**.

## Instalar
1. Copie a pasta `BlockedSurvival_BP` para `development_behavior_packs`
   (Android: `games/com.mojang/development_behavior_packs`) ou zip e renomeie para `.mcaddon`.
2. Ao criar o mundo, em **Packs de Comportamento** ative "Blocked Survival".
3. Entre no mundo: você ganha um **Relógio "Chave da Trava"**. Clique com ele,
   escolha a dificuldade, ligue a chavinha e confirme.

## Como funciona
A cada 0,5 s o script força Sobrevivência em todos os jogadores e restaura a dificuldade
escolhida. O estado fica salvo no mundo (dynamic properties), então persiste.

## Limites (leia)
- Um addon **não altera a tela "Criar Novo Mundo"** nem o botão nativo; a chavinha é um menu in-game.
- A trava só vale enquanto o pack estiver ativo no mundo. Quem tem acesso ao dono do mundo
  pode remover o pack nas configurações. Para travar de verdade, desative "Ativar Trapaças"
  e não mexa em Packs depois (ou entregue a configuração para outra pessoa).
