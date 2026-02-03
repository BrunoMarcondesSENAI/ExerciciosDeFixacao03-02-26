package exerciciosFixacao;

public class Matricula {
	private String dataMatricula;
	private String status;
	
	public Matricula(String dataMatricula, String status) {
		this.dataMatricula = dataMatricula;
		this.status = status;
	}
	
	public String getDataMatricula() {
		return dataMatricula;
	}
	
	public String getStatus() {
		return status;
	}
}