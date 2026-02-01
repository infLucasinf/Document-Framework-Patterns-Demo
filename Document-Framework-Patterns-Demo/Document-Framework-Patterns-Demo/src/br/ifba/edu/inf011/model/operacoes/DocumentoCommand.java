package br.ifba.edu.inf011.model.operacoes;

import br.ifba.edu.inf011.model.FWDocumentException;

public interface DocumentoCommand {
    void executar() throws FWDocumentException;
    void desfazer() throws FWDocumentException;
    String getNome();
}
