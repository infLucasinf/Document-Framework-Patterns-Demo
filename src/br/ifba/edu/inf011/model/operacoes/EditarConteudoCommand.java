package br.ifba.edu.inf011.model.operacoes;

import br.ifba.edu.inf011.model.FWDocumentException;
import br.ifba.edu.inf011.model.GerenciadorDocumentoModel;
import br.ifba.edu.inf011.model.documentos.Documento;

public class EditarConteudoCommand implements DocumentoCommand {

    private final GerenciadorDocumentoModel model;
    private final Documento documento;
    private final String novoConteudo;
    private String conteudoAnterior;
    private boolean capturado;

    public EditarConteudoCommand(GerenciadorDocumentoModel model, Documento documento, String novoConteudo) {
        this.model = model;
        this.documento = documento;
        this.novoConteudo = novoConteudo;
        this.capturado = false;
    }

    @Override
    public void executar() throws FWDocumentException {
        if (!capturado) {
            this.conteudoAnterior = documento.getConteudo();
            this.capturado = true;
        }
        documento.setConteudo(novoConteudo);
        model.setDocumentoAtual(documento);
    }

    @Override
    public void desfazer() throws FWDocumentException {
        documento.setConteudo(conteudoAnterior);
        model.setDocumentoAtual(documento);
    }

    @Override
    public String getNome() {
        return "Editar Conteúdo";
    }
}
