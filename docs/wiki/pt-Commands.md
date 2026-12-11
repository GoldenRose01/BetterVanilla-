# Comandos

Idiomas: [Italiano](Comandi.md) | [English](en-Commands.md) | [Español](es-Commands.md) | [简体中文](zh-Commands.md) | [हिन्दी](hi-Commands.md) | [العربية](ar-Commands.md) | [Português](pt-Commands.md) | [বাংলা](bn-Commands.md) | [Русский](ru-Commands.md) | [اردو](ur-Commands.md)

Todos os comandos `/gameset` exigem a permissão `COMMANDS_GAMEMASTER`. O core registra um único `/gameset`; cada sub-mod instalado adiciona o próprio ramo, então só aparecem os comandos dos sub-mods instalados.

## KeepInventory individual (`keepinventory`)

```text
/gameset player keepinventory on <jogador>
/gameset player keepinventory off <jogador>
```

Mantém ou não o inventário e a experiência do jogador indicado ao morrer. A configuração é pessoal, independente da regra `keepInventory`, e é salva com os dados do jogador. O jogador deve estar online.

## Editor de negociações de aldeões (`villagertrade`)

```text
/gameset villagertrade
```

Abre o editor do aldeão mais próximo, a cerca de 16 blocos na horizontal. Crie, edite ou apague ofertas, definindo o item e a quantidade do custo, um segundo custo opcional, o resultado e o número máximo de usos. Pegue um item e clique no respectivo slot: o menu copia o tipo sem consumir o item na mão.

## Corte de árvores (`treecut`)

```text
/gameset treecut off
/gameset treecut fell
/gameset treecut chop
```

Define o modo de corte com machado ao agachar: `off` (quebra vanilla), `fell` (um tronco por vez, a árvore cai) ou `chop` (a árvore inteira). O modo é salvo em `config/bettervanilla/config.json`.

## Funções opcionais (`underwatertorch`, `glisteringmelon`, `trainingdummy`)

```text
/gameset glow_torch [on|off]
/gameset glistering_melon_block [on|off]
/gameset training_dummy [on|off]
```

Sem argumento, mostra o estado atual. Com `on` ou `off`, altera a chave. As receitas também mudam: depois execute `/reload` (ou reinicie o servidor). Todas as funções opcionais vêm desativadas por padrão.


## Saque de escavação do Sniffer (`sniffer`)

```text
/gameset sniffer_loot [on|off]
```

Quando ativo, o Sniffer que escava em desertos ou biomas frios encontra o saque daquele bioma. Padrão `off`. Depois de alterar, execute `/reload`.


## Corantes extras (`dyes`) e foice de madeira (`farmtools`)

```text
/gameset dyes [on|off]
/gameset farmtools [on|off]
```

Desbloqueiam as receitas dos quatro corantes (âmbar, água, índigo, marrom-avermelhado) e da foice de madeira. Padrão `off`. Depois de alterar, execute `/reload`.

Com o interruptor ligado, uma foice na mão principal permite que a foice na mão secundária ataque um alvo (clique direito numa entidade, recarga de 12 ticks). A foice de madeira tem dano +1 e velocidade de ataque -2,4.

## Receitas de corantes vanilla (`recipes`)

```text
/gameset disable_cyan_pitcher_dye [on|off]
/gameset disable_orange_torchflower_dye [on|off]
```

Oculta as receitas vanilla do corante ciano (de Pitcher Plant) e laranja (de Torchflower) para que não concorram com os corantes extra. Padrão `off`. Execute `/reload` após alterá-los.

---

## Conteúdo

- [Início](pt-Home.md)
- [Instalação](pt-Installation.md)
- [Elevadores](pt-Elevators.md)
- [Receitas](pt-Recipes.md)
- [Caldeirões](pt-Cauldrons.md)
- [Beacon](pt-Beacon.md)
- [Comandos](pt-Commands.md)
- [Migração](pt-Migration.md)
- [Versão 1.1.0](pt-Release-1.1.0.md)
- [Compatibilidade](pt-Compatibility.md)
- [Perguntas frequentes](pt-FAQ.md)

[Repositório](https://github.com/GoldenRose01/BetterVanilla-) | [Relatar um problema](https://github.com/GoldenRose01/BetterVanilla-/issues)
