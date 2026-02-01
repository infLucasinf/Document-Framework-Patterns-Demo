package br.ifba.edu.inf011.model.autenticacao;

import br.ifba.edu.inf011.model.documentos.Documento;
import br.ifba.edu.inf011.model.documentos.Privacidade;

public class RegraExportacao implements RegraAutenticacao {

    @Override
    public String gerarNumero(Documento documento) {
        if (documento.getPrivacidade() == Privacidade.SIGILOSO) {
            return "SECURE-" + documento.getNumero().hashCode();
        }
        return "PUB-" + documento.hashCode();
    }
}
