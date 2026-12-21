import { world, system, GameMode, Difficulty, ItemStack } from "@minecraft/server";
import { ModalFormData, MessageFormData } from "@minecraft/server-ui";

const PROP_LOCKED = "blocked:locked";
const PROP_DIFFICULTY = "blocked:difficulty";
const KEY_ITEM = "minecraft:clock";
const KEY_NAME = "§6Chave da Trava";

const DIFFICULTIES = [
  { label: "Pacífico", value: Difficulty.Peaceful },
  { label: "Fácil", value: Difficulty.Easy },
  { label: "Normal", value: Difficulty.Normal },
  { label: "Difícil", value: Difficulty.Hard },
];

const isLocked = () => world.getDynamicProperty(PROP_LOCKED) === true;
const lockedDifficulty = () => world.getDynamicProperty(PROP_DIFFICULTY);

// ---------- Aplicação da trava (a cada meio segundo) ----------
system.runInterval(() => {
  if (!isLocked()) return;

  const wanted = lockedDifficulty();
  if (wanted && world.getDifficulty() !== wanted) {
    world.setDifficulty(wanted);
  }

  for (const player of world.getAllPlayers()) {
    if (player.getGameMode() !== GameMode.Survival) {
      player.setGameMode(GameMode.Survival);
      player.onScreenDisplay.setActionBar("§c🔒 Modo de jogo travado em Sobrevivência");
    }
  }
}, 10);

// ---------- Chave (relógio com nome especial) ----------
function hasKey(player) {
  const inv = player.getComponent("inventory").container;
  for (let i = 0; i < inv.size; i++) {
    const item = inv.getItem(i);
    if (item && item.typeId === KEY_ITEM && item.nameTag === KEY_NAME) return true;
  }
  return false;
}

function giveKey(player) {
  const item = new ItemStack(KEY_ITEM, 1);
  item.nameTag = KEY_NAME;
  item.setLore(["§7Use para abrir a trava de Sobrevivência"]);
  item.lockMode = "inventory"; // não pode ser dropado
  player.getComponent("inventory").container.addItem(item);
}

world.afterEvents.playerSpawn.subscribe(({ player, initialSpawn }) => {
  if (!initialSpawn) return;
  if (isLocked()) {
    player.sendMessage("§c🔒 Este mundo está com a trava de Sobrevivência ATIVA.");
    return;
  }
  if (!hasKey(player)) giveKey(player);
});

world.afterEvents.itemUse.subscribe(({ source, itemStack }) => {
  if (itemStack.typeId !== KEY_ITEM || itemStack.nameTag !== KEY_NAME) return;
  openMenu(source);
});

// ---------- Menu com a "chavinha" ----------
async function show(player, form) {
  // Se o chat/inventário estiver aberto o formulário falha; tenta de novo.
  for (let i = 0; i < 20; i++) {
    const res = await form.show(player);
    if (res.cancelationReason !== "UserBusy") return res;
    await new Promise((r) => system.runTimeout(r, 10));
  }
  return { canceled: true };
}

async function openMenu(player) {
  if (isLocked()) {
    const diff = DIFFICULTIES.find((d) => d.value === lockedDifficulty());
    await show(
      player,
      new MessageFormData()
        .title("Trava de Sobrevivência")
        .body(`§c🔒 TRAVA ATIVA\n\n§rModo de jogo: Sobrevivência\nDificuldade: ${diff ? diff.label : "?"}\n\nNão dá para desativar.`)
        .button1("OK")
        .button2("Fechar")
    );
    return;
  }

  const current = DIFFICULTIES.findIndex((d) => d.value === world.getDifficulty());
  const res = await show(
    player,
    new ModalFormData()
      .title("Trava de Sobrevivência")
      .dropdown("Travar dificuldade em:", DIFFICULTIES.map((d) => d.label), { defaultValueIndex: Math.max(current, 0) })
      .toggle("Ativar trava (igual ao Hardcore)", { defaultValue: false })
  );
  if (res.canceled) return;

  const [diffIndex, enable] = res.formValues;
  if (!enable) return;

  if (player.getGameMode() !== GameMode.Survival) {
    player.sendMessage("§cMude para Sobrevivência antes de ativar a trava.");
    return;
  }

  const diff = DIFFICULTIES[diffIndex];
  const confirm = await show(
    player,
    new MessageFormData()
      .title("Tem certeza?")
      .body(`Vai travar em Sobrevivência + dificuldade ${diff.label}.\n\n§cNão tem botão de desfazer.`)
      .button1("Sim, travar")
      .button2("Cancelar")
  );
  // No MessageFormData, button1 => selection 0, button2 => selection 1 (mas verifique o retorno: ver README)
  if (confirm.canceled || confirm.selection !== 0) return;

  world.setDynamicProperty(PROP_DIFFICULTY, diff.value);
  world.setDynamicProperty(PROP_LOCKED, true);
  world.setDifficulty(diff.value);
  world.sendMessage(`§c🔒 Trava ativada por ${player.name}: Sobrevivência + ${diff.label}.`);
}
