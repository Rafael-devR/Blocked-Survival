# Blocked Survival: documento do projeto

## Objetivo

Dar a um mundo de Sobrevivência as travas de modo de jogo e comandos do Hardcore, sem a morte permanente.
O jogador decide na criação do mundo, ligando a chave **Trava Sobrevivência**.

## Como se comporta

A dificuldade precisa ser escolhida antes de ligar a chave. Ao ligar, os botões de modo de jogo, dificuldade
e comandos ficam cinza. Quando o mundo abre pela primeira vez, o mod grava `blocked_survival.lock` na pasta
dele, com a dificuldade. Daí em diante, enquanto o arquivo existir:

- o modo padrão e o modo de cada jogador voltam para Sobrevivência (conferido a cada 10 ticks);
- a dificuldade volta para a gravada e fica marcada como travada;
- comandos digitados por jogadores são recusados, menos `help, list, me, msg, tell, w, teammsg, tm, trigger`;
- as telas de opções do mundo e de LAN mostram os botões correspondentes desativados.

Se o arquivo existir mas estiver ilegível, a trava continua ligada em dificuldade Difícil.

## Limites conhecidos

- Apagar o arquivo, ou abrir o mundo sem o mod, remove a trava.
- Blocos de comando e o console do servidor não são bloqueados.
- O servidor dedicado não tem a chave. É preciso copiar para ele um mundo criado com a trava.

## Código

| Caminho | Conteúdo |
|---|---|
| `src/main` | trava, gravação do arquivo e filtro de comandos (`LockState`, `BlockedSurvival`, `CommandGuard`) |
| `src/client` | chave na criação do mundo e botões desativados |
| `compat/` | trechos que mudam entre versões do Minecraft |
| `versions/` | um arquivo por versão: dependências, Java, módulos de `compat` e mixins |

### Módulos de compatibilidade

| Módulo | Versões |
|---|---|
| `cmd-int` | 1.20.1 |
| `cmd-void` | 1.21.1 a 26.3 |
| `cmd-parsebox` | 26.4.1 |
| `cheats-old` | 1.20.1 |
| `cheats-new` | 1.21.1 em diante |
| `button-legacy` | 1.20.1 a 1.21.10 |
| `button-modern` | 1.21.11 em diante |
| `lan` | 1.20.1 a 26.1.2 |
| `options-262` | 26.2 |
| `options-263` | 26.3 e 26.4.1 |

## Compilar e testar

```bash
./gradlew build -Pmc=1.21.1     # gera build/1.21.1/libs/
./gradlew runClient -Pmc=1.21.1 # jogo em modo de desenvolvimento
./gradlew runProd -Pmc=1.21.1   # jogo com o .jar final
```

É preciso JDK 25. O workflow `Build` compila as 11 versões a cada push na `main`. O workflow `Release`,
acionado à mão, cria a release com a versão de `gradle.properties` e o texto do `CHANGELOG.md`.

### Adicionar uma versão do Minecraft

1. Copie o arquivo mais próximo em `versions/` e ajuste as versões.
2. Compile. Se um mixin não encaixar, crie um módulo novo em `compat/`.
3. Abra o jogo e crie um mundo com a chave ligada. Um mixin errado pode compilar e só falhar ao abrir a tela.
4. Acrescente a versão à matriz de `.github/workflows/build.yml`.

## O que foi testado na 1.2.0

Nas 11 versões: criar um mundo com a chave ligada e conferir os botões e a mensagem no log.
Não foram testados: digitar os comandos bloqueados no jogo, um segundo jogador pela LAN e servidor dedicado.
