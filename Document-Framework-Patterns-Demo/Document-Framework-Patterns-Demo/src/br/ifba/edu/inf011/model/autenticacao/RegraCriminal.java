package br.ifba.edu.inf011.model.autenticacao;

import java.time.LocalDate;

import br.ifba.edu.inf011.model.documentos.Documento;

public class RegraCriminal implements RegraAutenticacao {

    @Override
    public String gerarNumero(Documento documento) {
        return "CRI-" + LocalDate.now().getYear() + "-" + documento.hashCode();
    }
}
