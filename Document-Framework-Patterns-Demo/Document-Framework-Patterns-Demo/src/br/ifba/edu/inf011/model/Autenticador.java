package br.ifba.edu.inf011.model;

import java.util.HashMap;
import java.util.Map;

import br.ifba.edu.inf011.model.autenticacao.RegraAutenticacao;
import br.ifba.edu.inf011.model.autenticacao.RegraPadrao;
import br.ifba.edu.inf011.model.documentos.Documento;

public class Autenticador {
	
	private final Map<Integer, RegraAutenticacao> regras;
	private RegraAutenticacao regraPadrao;
	
	public Autenticador() {
		this.regras = new HashMap<>();
		this.regraPadrao = new RegraPadrao();
	}
	
	public void registrarRegra(Integer tipo, RegraAutenticacao regra) {
		if (tipo == null || regra == null) {
			return;
		}
		this.regras.put(tipo, regra);
	}
	
	public void setRegraPadrao(RegraAutenticacao regraPadrao) {
		if (regraPadrao != null) {
			this.regraPadrao = regraPadrao;
		}
	}
	
	public void autenticar(Integer tipo, Documento documento) {
		RegraAutenticacao regra = this.regras.getOrDefault(tipo, this.regraPadrao);
		String numero = regra.gerarNumero(documento);
		documento.setNumero(numero);
	}

}
