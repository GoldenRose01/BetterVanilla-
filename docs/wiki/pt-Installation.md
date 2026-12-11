# Instalação

Idiomas: [Italiano](Installazione.md) | [English](en-Installation.md) | [Español](es-Installation.md) | [简体中文](zh-Installation.md) | [हिन्दी](hi-Installation.md) | [العربية](ar-Installation.md) | [Português](pt-Installation.md) | [বাংলা](bn-Installation.md) | [Русский](ru-Installation.md) | [اردو](ur-Installation.md)

## Requisitos

- Minecraft Java **26.3**.
- Fabric Loader **0.19.5** ou posterior.
- Fabric API **0.169.0+26.3**.
- Java **25**.

## Quais JARs instalar

Instale sempre o **core** e depois adicione apenas os sub-mods de que precisar. Os sub-mods não dependem uns dos outros.

| JAR | Conteúdo | Obrigatório |
|---|---|---|
| `BetterVanilla+-core-<versão>-26.3.jar` | configuração e `/gameset` | sim |
| `BetterVanilla+-elevators-<versão>-26.3.jar` | elevadores | não |
| `BetterVanilla+-beacon-<versão>-26.3.jar` | maçã dourada em beacons | não |
| `BetterVanilla+-cauldrons-<versão>-26.3.jar` | caldeirões | não |
| `BetterVanilla+-treecut-<versão>-26.3.jar` | corte de árvores | não |
| `BetterVanilla+-keepinventory-<versão>-26.3.jar` | keep-inventory pessoal | não |
| `BetterVanilla+-villagertrade-<versão>-26.3.jar` | editor de negociações de aldeões | não |
| `BetterVanilla+-underwatertorch-<versão>-26.3.jar` | tocha subaquática (opcional, desativada) | não |
| `BetterVanilla+-glisteringmelon-<versão>-26.3.jar` | bloco de melão reluzente (opcional, desativado) | não |
| `BetterVanilla+-trainingdummy-<versão>-26.3.jar` | boneco de treino (opcional, desativado) | não |
| `BetterVanilla+-sniffer-<versão>-26.3.jar` | saque do Sniffer (opcional, desativado) | não |
| `BetterVanilla+-dyes-<versão>-26.3.jar` | corantes extras (opcional, desativado) | não |
| `BetterVanilla+-farmtools-<versão>-26.3.jar` | foice de madeira (opcional, desativado) | não |
| `BetterVanilla+-recipes-<versão>-26.3.jar` | receitas vanilla de corante ciano/laranja (opcional, desativado) | não |

Cada sub-mod requer o core.

## Instalar

1. Instale o Fabric Loader para Minecraft 26.3.
2. Copie a Fabric API, o core e os sub-mods escolhidos para a pasta `mods`.
3. Remova qualquer JAR 1.1.0. O core não inicia junto com ele. Veja [Migração](pt-Migration.md).
4. Inicie o Minecraft com o perfil Fabric.

## Servidor e cliente

Instale os mesmos sub-mods no servidor e em cada cliente que se conectar. Um bloco de um sub-mod ausente aparece como bloco desconhecido. Comandos e configurações são executados no servidor; as partículas dos elevadores são um efeito do cliente do sub-mod elevators.

## Compilar a partir do código

Com JDK 25, execute `./gradlew build` (no Windows, `gradlew.bat build`). Os JARs de todos os módulos ficam em `*/build/libs/`. Builds automáticos estão na aba **Actions** do repositório.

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
