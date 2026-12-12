# Migração do JAR 1.1.0 para a 2.0

Idiomas: [Italiano](Migrazione.md) | [English](en-Migration.md) | [Español](es-Migration.md) | [简体中文](zh-Migration.md) | [हिन्दी](hi-Migration.md) | [العربية](ar-Migration.md) | [Português](pt-Migration.md) | [বাংলা](bn-Migration.md) | [Русский](ru-Migration.md) | [اردو](ur-Migration.md)

BetterVanilla+ 2.0 volta a ser um único JAR. Todas as funções estão dentro dele e cada uma é ativada ou desativada na configuração.

## O que continua igual para os mundos

- **IDs de blocos e itens.** Os elevadores mantêm os IDs `elevators:<variante>_elevator` e a aba `elevators:elevators`. Um mundo salvo com o JAR 1.1.0 abre com o JAR 2.0.
- **Configuração.** O arquivo continua em `config/bettervanilla/config.json` com as mesmas chaves.
- **KeepInventory pessoal.** A chave de dados do jogador `BetterVanillaKeepInventory` não muda.
- **Comandos.** `/gameset player keepinventory`, `/gameset villagertrade` e `/gameset treecut` funcionam como antes.

## Não misture JARs

Deixe só um JAR do BetterVanilla+ na pasta `mods`. Remova o JAR 1.1.0 e também qualquer JAR 2.0 dividido (`BetterVanilla+-core-*` ou `BetterVanilla+-<função>-*`). Eles usam o mesmo ID de mod, e o Fabric não inicia com os dois.

## Procedimento

1. Feche o jogo ou o servidor e faça backup da pasta do mundo e de `config/`.
2. Remova de `mods/` o JAR 1.1.0 e quaisquer JARs 2.0 divididos.
3. Instale a Fabric API e `BetterVanilla+-2.0.0-rc.4-26.4.jar`.
4. Não desative a função de elevadores em um mundo que já tem blocos de elevador, senão esses blocos podem sumir. O mesmo vale para tochas subaquáticas, melancias brilhantes e bonecos de treino: ative-os antes de abrir um mundo que os usa.
5. Inicie o jogo e verifique o log em busca de erros de registro.

## Cliente e servidor

O servidor e cada cliente devem usar o mesmo JAR com as mesmas configurações de função. Um cliente com uma função desativada pode mostrar os blocos dela como desconhecidos.

## Verificação

O teste de atualização de mundo está descrito em `docs/FEATURE_STATUS.md`. Não considere a atualização suportada até que ela tenha sido executada em uma cópia de um mundo real.
