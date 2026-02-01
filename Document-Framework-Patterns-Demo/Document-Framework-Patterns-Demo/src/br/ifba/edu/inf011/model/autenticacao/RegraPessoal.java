package br.ifba.edu.inf011.model.autenticacao;

import java.time.LocalDate;

import br.ifba.edu.inf011.model.documentos.Documento;

public class RegraPessoal implements RegraAutenticacao {

    @Override
    public String gerarNumero(Documento documento) {
        return "PES-" + LocalDate.now().getDayOfYear() + "-" + documento.getProprietario().hashCode();
    }
}
