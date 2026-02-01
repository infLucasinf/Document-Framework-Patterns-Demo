package br.ifba.edu.inf011.model.operacoes;

import br.ifba.edu.inf011.model.FWDocumentException;
import br.ifba.edu.inf011.model.GerenciadorDocumentoModel;
import br.ifba.edu.inf011.model.GestorDocumento;
import br.ifba.edu.inf011.model.documentos.Documento;
import br.ifba.edu.inf011.model.operador.Operador;

public class AssinarDocumentoCommand implements DocumentoCommand {

    private final GerenciadorDocumentoModel model;
    private final GestorDocumento gestor;
    private final Operador operador;
    private Documento antes;
    private Documento depois;

    public AssinarDocumentoCommand(GerenciadorDocumentoModel model, Documento documento, GestorDocumento gestor, Operador operador) {
        this.model = model;
        this.gestor = gestor;
        this.operador = operador;
        this.antes = documento;
    }

    @Override
    public void executar() throws FWDocumentException {
        if (this.depois == null) {
            this.depois = gestor.assinar(antes, operador);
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
        return "Assinar Documento";
    }
}
