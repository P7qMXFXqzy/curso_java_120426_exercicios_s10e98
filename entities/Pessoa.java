package entities;

public class Pessoa {
	private String nome;
	private int idade;
	private double altura;
	
	public Pessoa(String nome, int idade, double altura) {
		this.nome = nome;
		this.idade = idade;
		this.altura = altura;
	}
	
	public String toString() {
		return ("Nome " + this.nome +
				"\nIdade: " + this.idade +
				"\nAltura: " + (String.format("%.2f", this.altura))
				);
	}
	
	public double getAltura() {
		return this.altura;
	}
	
	public int getIdade() {
		return this.idade;
	}
	
	public String getNome() {
		return this.nome;
	}
}
