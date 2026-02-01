# AvaliacaoIII20252 - Padrões aplicados

## Pré-requisitos
- Java 16+ (uso de `record` no projeto).
- Compilação com encoding UTF-8 para manter os símbolos da UI.

## Questão I — Geração de protocolo no Autenticador
**Padrão escolhido:** Strategy.

**Justificativa:** as regras de geração do número de protocolo variam por contexto e devem ser acopladas dinamicamente, sem alterar o núcleo do framework. A Strategy elimina o `if/else`, facilita extensão e respeita o OCP.

**Papéis (participantes):**
- **Context:** `Autenticador` (escolhe e aplica a regra)
- **Strategy:** `RegraAutenticacao`
- **ConcreteStrategy:** `RegraCriminal`, `RegraPessoal`, `RegraExportacao`, `RegraPadrao`
- **Client/Configurator:** `GerenciadorDocumentoModel` (registra as regras padrão)

**Como estender:** basta implementar `RegraAutenticacao` e registrar com `Autenticador.registrarRegra(tipo, regra)`.

---

## Questão II — Operações com log, desfazer/refazer e macros
**Padrão escolhido:** Command (com MacroCommand para operações compostas).

**Justificativa:** Command encapsula cada ação como objeto, permitindo log, desfazer/refazer e composição de operações em bloco. A lista de desfazer/refazer e a consolidação tornam-se responsabilidades de um único invocador.

**Papéis (participantes):**
- **Command:** `DocumentoCommand`
- **ConcreteCommand:** `EditarConteudoCommand`, `AssinarDocumentoCommand`, `ProtegerDocumentoCommand`, `TornarUrgenteDocumentoCommand`
- **MacroCommand:** `MacroDocumentoCommand` (ações rápidas como “Alterar e Assinar” e “Priorizar”)
- **Invoker:** `GerenciadorOperacoes` (executa, desfaz, refaz, consolida e registra log)
- **Receiver:** `GestorDocumento` e o próprio `Documento`
- **Client:** `GerenciadorDocumentoModel` (monta comandos e aciona o invocador)

**Requisitos atendidos:**
- **Log de operações em arquivo:** `GerenciadorOperacoes` registra em `operacoes.log`.
- **Undo/Redo:** pilhas internas em `GerenciadorOperacoes`.
- **Macros:** `MacroDocumentoCommand`.
- **Consolidar:** limpa as pilhas em `GerenciadorOperacoes.consolidar()`.

---

## Observações de execução
- Se ocorrer erro de encoding, compile com `-encoding UTF-8`.
- O log é criado no diretório de execução com o nome `operacoes.log`.
