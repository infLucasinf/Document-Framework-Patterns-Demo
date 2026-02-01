package br.ifba.edu.inf011.model.operacoes;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.ArrayDeque;
import java.util.Deque;
import java.util.logging.FileHandler;
import java.util.logging.Formatter;
import java.util.logging.Level;
import java.util.logging.LogRecord;
import java.util.logging.Logger;

import br.ifba.edu.inf011.model.FWDocumentException;

public class GerenciadorOperacoes {

    private final Deque<DocumentoCommand> pilhaDesfazer;
    private final Deque<DocumentoCommand> pilhaRefazer;
    private final Logger logger;

    public GerenciadorOperacoes() {
        this.pilhaDesfazer = new ArrayDeque<>();
        this.pilhaRefazer = new ArrayDeque<>();
        this.logger = Logger.getLogger(GerenciadorOperacoes.class.getName());
        this.configurarLogger();
    }

    public void executar(DocumentoCommand comando) throws FWDocumentException {
        comando.executar();
        this.pilhaDesfazer.push(comando);
        this.pilhaRefazer.clear();
        this.logar("EXECUTAR", comando.getNome());
    }

    public void desfazer() throws FWDocumentException {
        if (this.pilhaDesfazer.isEmpty()) {
            return;
        }
        DocumentoCommand comando = this.pilhaDesfazer.pop();
        comando.desfazer();
        this.pilhaRefazer.push(comando);
        this.logar("DESFAZER", comando.getNome());
    }

    public void refazer() throws FWDocumentException {
        if (this.pilhaRefazer.isEmpty()) {
            return;
        }
        DocumentoCommand comando = this.pilhaRefazer.pop();
        comando.executar();
        this.pilhaDesfazer.push(comando);
        this.logar("REFAZER", comando.getNome());
    }

    public void consolidar() {
        this.pilhaDesfazer.clear();
        this.pilhaRefazer.clear();
        this.logar("CONSOLIDAR", "Limpeza de histórico");
    }

    private void configurarLogger() {
        try {
            Path logPath = Paths.get("operacoes.log");
            Files.createDirectories(logPath.toAbsolutePath().getParent());
            FileHandler handler = new FileHandler(logPath.toString(), true);
            handler.setLevel(Level.INFO);
            handler.setFormatter(new Formatter() {
                @Override
                public String format(LogRecord record) {
                    return String.format("%1$tF %1$tT [%2$s] %3$s%n", record.getMillis(), record.getLevel(), record.getMessage());
                }
            });
            this.logger.setUseParentHandlers(false);
            this.logger.addHandler(handler);
        } catch (IOException e) {
            this.logger.log(Level.WARNING, "Falha ao configurar logger de operações", e);
        }
    }

    private void logar(String acao, String nome) {
        this.logger.info(String.format("%s - %s", acao, nome));
    }
}
