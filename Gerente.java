package Empresa;

public class Gerente {

	private String beneficios;
	private Double premiacao;

	public Gerente(String beneficios, Double premiacao) {
		this.beneficios = beneficios;
		this.premiacao = premiacao;
	}

	public String getBeneficios() {
		return beneficios;
	}

	public void setBeneficios(String benificios) {
		this.beneficios = beneficios;
	}

	public Double getPremiacao() {
		return premiacao;
	}

	public void setPremiacao(Double premiacao) {
		this.premiacao = premiacao;
	}
}
