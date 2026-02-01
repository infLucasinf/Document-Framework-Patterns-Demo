package br.ifba.edu.inf011.model.operacoes;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

import br.ifba.edu.inf011.model.FWDocumentException;

public class MacroDocumentoCommand implements DocumentoCommand {

    private final String nome;
    private final List<DocumentoCommand> comandos;

    public MacroDocumentoCommand(String nome, List<DocumentoCommand> comandos) {
        this.nome = nome;
        this.comandos = new ArrayList<>(comandos);
    }

    @Override
    public void executar() throws FWDocumentException {
        for (DocumentoCommand comando : comandos) {
            comando.executar();
        }
    }

    @Override
    public void desfazer() throws FWDocumentException {
        List<DocumentoCommand> reverso = new ArrayList<>(comandos);
        Collections.reverse(reverso);
        for (DocumentoCommand comando : reverso) {
            comando.desfazer();
        }
    }

    @Override
    public String getNome() {
        return nome;
    }
}
