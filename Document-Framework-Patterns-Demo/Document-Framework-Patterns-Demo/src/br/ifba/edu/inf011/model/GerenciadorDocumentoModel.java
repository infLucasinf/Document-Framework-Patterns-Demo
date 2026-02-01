package br.ifba.edu.inf011.model;

import java.util.ArrayList;
import java.util.List;

import java.util.Arrays;

import br.ifba.edu.inf011.af.DocumentOperatorFactory;
import br.ifba.edu.inf011.model.autenticacao.RegraCriminal;
import br.ifba.edu.inf011.model.autenticacao.RegraExportacao;
import br.ifba.edu.inf011.model.autenticacao.RegraPadrao;
import br.ifba.edu.inf011.model.autenticacao.RegraPessoal;
import br.ifba.edu.inf011.model.documentos.Documento;
import br.ifba.edu.inf011.model.documentos.Privacidade;
import br.ifba.edu.inf011.model.operacoes.AssinarDocumentoCommand;
import br.ifba.edu.inf011.model.operacoes.EditarConteudoCommand;
import br.ifba.edu.inf011.model.operacoes.GerenciadorOperacoes;
import br.ifba.edu.inf011.model.operacoes.MacroDocumentoCommand;
import br.ifba.edu.inf011.model.operacoes.ProtegerDocumentoCommand;
import br.ifba.edu.inf011.model.operacoes.TornarUrgenteDocumentoCommand;
import br.ifba.edu.inf011.model.operador.Operador;

public class GerenciadorDocumentoModel {

	private List<Documento> repositorio;
    private DocumentOperatorFactory factory;
    private Autenticador autenticador;
    private GestorDocumento gestor;
    private Documento atual;
    private GerenciadorOperacoes historico;


    public GerenciadorDocumentoModel(DocumentOperatorFactory factory) {
        this.repositorio = new ArrayList<>();
        this.factory = factory;
        this.autenticador = new Autenticador();
        this.gestor = new GestorDocumento();
        this.atual = null;
        this.historico = new GerenciadorOperacoes();
        this.autenticador.registrarRegra(0, new RegraCriminal());
        this.autenticador.registrarRegra(1, new RegraPessoal());
        this.autenticador.registrarRegra(2, new RegraExportacao());
        this.autenticador.registrarRegra(3, new RegraPadrao());
    }

    public Documento criarDocumento(int tipoAutenticadorIndex, Privacidade privacidade) throws FWDocumentException {
        Operador operador = factory.getOperador();
        Documento documento = factory.getDocumento();
        
        operador.inicializar("jdc", "João das Couves");
        documento.inicializar(operador, privacidade);
        
        this.autenticador.autenticar(tipoAutenticadorIndex, documento);
        this.repositorio.add(documento);
        this.atual = documento;
        return documento;
    }

    public void salvarDocumento(Documento doc, String conteudo) throws Exception {
        if (doc == null) {
            return;
        }
        this.historico.executar(new EditarConteudoCommand(this, doc, conteudo));
    }

    public List<Documento> getRepositorio() {
        return repositorio;
    }
    
    public Documento assinarDocumento(Documento doc) throws FWDocumentException {
        if (doc == null) return null;
        Operador operador = factory.getOperador();
        operador.inicializar("jdc", "João das Couves");
        this.historico.executar(new AssinarDocumentoCommand(this, doc, gestor, operador));
        return this.atual;
    }    
    
    public Documento protegerDocumento(Documento doc) throws FWDocumentException {
        if (doc == null) return null;
        this.historico.executar(new ProtegerDocumentoCommand(this, doc, gestor));
        return this.atual;        
    }    
    
    
    public Documento tornarUrgente(Documento doc) throws FWDocumentException {
        if (doc == null) return null;
        this.historico.executar(new TornarUrgenteDocumentoCommand(this, doc, gestor));
        return this.atual;         
    }      

    public Documento alterarEAssinar(Documento doc, String conteudo) throws FWDocumentException {
        if (doc == null) return null;
        Operador operador = factory.getOperador();
        operador.inicializar("jdc", "João das Couves");
        this.historico.executar(new MacroDocumentoCommand(
            "Alterar e Assinar",
            Arrays.asList(
                new EditarConteudoCommand(this, doc, conteudo),
                new AssinarDocumentoCommand(this, doc, gestor, operador)
            )
        ));
        return this.atual;
    }

    public Documento priorizar(Documento doc) throws FWDocumentException {
        if (doc == null) return null;
        Operador operador = factory.getOperador();
        operador.inicializar("jdc", "João das Couves");
        this.historico.executar(new MacroDocumentoCommand(
            "Priorizar",
            Arrays.asList(
                new TornarUrgenteDocumentoCommand(this, doc, gestor),
                new AssinarDocumentoCommand(this, doc, gestor, operador)
            )
        ));
        return this.atual;
    }

    public void desfazer() throws FWDocumentException {
        this.historico.desfazer();
    }

    public void refazer() throws FWDocumentException {
        this.historico.refazer();
    }

    public void consolidar() {
        this.historico.consolidar();
    }
    
    public void atualizarRepositorio(Documento antigo, Documento novo) {
        int index = repositorio.indexOf(antigo);
        if (index != -1) {
            repositorio.set(index, novo);
        }
    } 
    
	public Documento getDocumentoAtual() {
		return this.atual;
	}
	
	public void setDocumentoAtual(Documento doc) {
		this.atual = doc;
	}        
    
    
}
