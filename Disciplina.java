package exerciciosFixacao;

public class Disciplina {
	private String nome;
	private String cargaHoraria;
	private String descricao;
	
	public Disciplina(String nome, String cargaHoraria, String descricao) {
		this.nome = nome;
		this.cargaHoraria = cargaHoraria;
		this.descricao = descricao;
	}
	
	public String getNome() {
		return nome;
	}

	public String getCargaHoraria() {
		return cargaHoraria;
	}
	
	public String getDescricao() {
		return descricao;
	}
}