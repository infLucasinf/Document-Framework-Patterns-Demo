package br.ifba.edu.inf011.model.operacoes;

import br.ifba.edu.inf011.model.FWDocumentException;
import br.ifba.edu.inf011.model.GerenciadorDocumentoModel;
import br.ifba.edu.inf011.model.GestorDocumento;
import br.ifba.edu.inf011.model.documentos.Documento;

public class ProtegerDocumentoCommand implements DocumentoCommand {

    private final GerenciadorDocumentoModel model;
    private final GestorDocumento gestor;
    private Documento antes;
    private Documento depois;

    public ProtegerDocumentoCommand(GerenciadorDocumentoModel model, Documento documento, GestorDocumento gestor) {
        this.model = model;
        this.gestor = gestor;
        this.antes = documento;
    }

    @Override
    public void executar() throws FWDocumentException {
        if (this.depois == null) {
            this.depois = gestor.proteger(antes);
        }
        model.atualizarRepositorio(antes, depois);
        model.setDocumentoAtual(depois);
    }

    @Override
    public void desfazer() throws FWDocumentException {
        model.atualizarRepositorio(depois, antes);
        model.setDocumentoAtual(antes);
    }

    @Override
    public String getNome() {
        return "Proteger Documento";
    }
}
