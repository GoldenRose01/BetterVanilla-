# Migração do JAR 1.1.0 para o core e os sub-mods

Idiomas: [Italiano](Migrazione.md) | [English](en-Migration.md) | [Español](es-Migration.md) | [简体中文](zh-Migration.md) | [हिन्दी](hi-Migration.md) | [العربية](ar-Migration.md) | [Português](pt-Migration.md) | [বাংলা](bn-Migration.md) | [Русский](ru-Migration.md) | [اردو](ur-Migration.md)

O BetterVanilla+ 2.0 não é mais um único JAR. O **core** inicia sozinho e contém a configuração e o `/gameset`. Cada função é um **sub-mod** que requer o core.

## O que continua igual nos mundos

- **IDs de blocos e itens.** Os elevadores mantêm os IDs `elevators:<variante>_elevator` e a aba criativa `elevators:elevators`. Um mundo salvo com o JAR 1.1.0 abre com o novo sub-mod elevators.
- **Configuração.** O arquivo continua em `config/bettervanilla/config.json`, com as mesmas chaves. As chaves de sub-mods que você não instala são preservadas.
- **KeepInventory pessoal.** A chave de dados do jogador `BetterVanillaKeepInventory` não muda.
- **Comandos.** `/gameset player keepinventory`, `/gameset villagertrade` e `/gameset treecut` funcionam como antes.

## Não misture os JARs

O core declara `breaks: elevators`. Se `mods` contiver o JAR 1.1.0 e o core, o Fabric não inicia o jogo e mostra uma mensagem de incompatibilidade. Remova o JAR 1.1.0 antes de instalar o core.

## Procedimento

1. Feche o jogo ou o servidor e faça backup da pasta do mundo e de `config/`.
2. Remova `BetterVanilla+-1.1.0-26.3.jar` (ou o JAR da snapshot 26.4) de `mods/`.
3. Instale a Fabric API e o **core** (`BetterVanilla+-core-2.0.0-alpha.1-26.3.jar`).
4. Instale os sub-mods de que o mundo precisa. **Para abrir um mundo com blocos de elevadores, instale o sub-mod `elevators`**; sem ele esses blocos ficam ausentes.
5. Da mesma forma, um mundo com tochas, melões reluzentes ou bonecos de treino (quando ativados) precisa do sub-mod correspondente.
6. Inicie o jogo e verifique no log se há erros de registro.

## Cliente e servidor

O servidor e cada cliente devem ter os mesmos sub-mods. Um cliente sem o sub-mod de elevadores verá os elevadores como blocos desconhecidos.

## Verificação

O teste de atualização de mundo está descrito em `docs/FEATURE_STATUS.md`. Não considere a atualização suportada até que ele tenha sido executado em uma cópia de um mundo real.
