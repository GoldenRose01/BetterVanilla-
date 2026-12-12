# Instalação

Idiomas: [Italiano](Installazione.md) | [English](en-Installation.md) | [Español](es-Installation.md) | [简体中文](zh-Installation.md) | [हिन्दी](hi-Installation.md) | [العربية](ar-Installation.md) | [Português](pt-Installation.md) | [বাংলা](bn-Installation.md) | [Русский](ru-Installation.md) | [اردو](ur-Installation.md)

## Requisitos

- Minecraft Java **26.4**.
- Fabric Loader **0.20.1** ou superior.
- Fabric API **0.169.3+26.4**.
- Java **25**.

## Qual JAR instalar

BetterVanilla+ é um único JAR: `BetterVanilla+-<versão>-26.4.jar`. Todas as funções estão dentro dele. Ative ou desative cada função em `config/bettervanilla/config.json` ou com `/gameset`.

| Função | Conteúdo | Padrão |
|---|---|---|
| elevators | elevadores | ativada |
| beacon | maçã dourada em beacons | ativada |
| cauldrons | caldeirões | ativada |
| treecut | corte de árvores | ativada |
| keepinventory | keep-inventory pessoal | ativada |
| villagertrade | editor de trocas de aldeões | ativada |
| underwatertorch | tocha luminosa subaquática | desativada |
| glisteringmelon | bloco de melancia brilhante | desativada |
| trainingdummy | boneco de treino | desativada |
| sniffer | saque do Sniffer | desativada |
| dyes | corantes extras | desativada |
| farmtools | foice de madeira | desativada |
| recipes | receitas originais de corantes ciano e laranja, substituíveis | desativada |

## Instalação

1. Instale o Fabric Loader para Minecraft 26.4.
2. Copie a Fabric API e `BetterVanilla+-<versão>-26.4.jar` para a pasta `mods`.
3. Remova qualquer JAR 1.1.0 ou JAR dividido anterior do BetterVanilla+. Veja [Migração](pt-Migration.md).
4. Inicie o Minecraft com o perfil Fabric e ative as funções que quiser.

## Servidor e cliente

Instale o mesmo JAR no servidor e em cada cliente que se conectar. Comandos e configurações rodam no servidor; as partículas dos elevadores são um efeito do cliente.

## Compilar a partir do código-fonte

Com JDK 25, execute `./gradlew build` (no Windows, `gradlew.bat build`). O JAR fica em `core/build/libs/`. Builds automáticos estão disponíveis na aba **Actions** do repositório.

---

## Índice

- [Início](pt-Home.md)
- [Instalação](pt-Installation.md)
- [Elevadores](Ascensori.md)
- [Receitas](Ricette.md)
- [Caldeirões](Calderoni.md)
- [Bônus do beacon](Beacon.md)
- [Comandos](pt-Commands.md)
- [Migração](pt-Migration.md)
- [Versão 1.1.0](Versione-1.1.0.md)
- [Compatibilidade](pt-Compatibility.md)
- [Perguntas frequentes](pt-FAQ.md)

[Repositório](https://github.com/GoldenRose01/BetterVanilla-) | [Relatar um problema](https://github.com/GoldenRose01/BetterVanilla-/issues)
