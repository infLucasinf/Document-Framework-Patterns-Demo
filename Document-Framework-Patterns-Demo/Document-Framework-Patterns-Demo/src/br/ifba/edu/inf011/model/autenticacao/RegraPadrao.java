package br.ifba.edu.inf011.model.autenticacao;

import br.ifba.edu.inf011.model.documentos.Documento;

public class RegraPadrao implements RegraAutenticacao {

    @Override
    public String gerarNumero(Documento documento) {
        return "DOC-" + System.currentTimeMillis();
    }
}
