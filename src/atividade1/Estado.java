package atividade1;

public class Estado {
	public String nome;
	public String sigla;
	public Cidade cidade;
	
	public void criarCidade(String nome, String estado) {
		cidade = new Cidade();
		cidade.setEstado(estado);
		cidade.setNome(nome);
	}
			
	public String getNome() {
		return nome;
	}
	public void setNome(String nome) {
		this.nome = nome;
	}
	public String getSigla() {
		return sigla;
	}
	public void setSigla(String sigla) {
		this.sigla = sigla;
	}
}
