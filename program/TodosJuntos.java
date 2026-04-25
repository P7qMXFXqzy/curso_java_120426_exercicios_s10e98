package program;

import java.util.Locale;
import java.util.Scanner;

import entities.Pessoa;

public class TodosJuntos {

	public static void main(String[] args) {
/* Exercício 1:
 * Faça um programa que leia um número inteiro positivo N (máximo = 10) e depois N números inteiros e armazene-os 
 * em um vetor. Em seguida, mostrar na tela todos os números negativos lidos.
 */
		Scanner scanner = new Scanner(System.in);
		int quantidadeDeInputs;
		
		System.out.println("Quantos Números irá digitar?");
		quantidadeDeInputs = scanner.nextInt();
		
		int[] valoresLidos = new int[quantidadeDeInputs];
		
		for (int i=0; i < valoresLidos.length; i++) {
			System.out.println("Digite um número: ");
			valoresLidos[i] = scanner.nextInt();
		}
		
		System.out.println("Negativos lidos:");
		for (int i=0; i < valoresLidos.length; i++) {
			if (valoresLidos[i] < 0) System.out.println(valoresLidos[i]);
		}
		
		scanner.close();
		
/* Exercício 2:
 * Faça um programa que leia N números reais e armazene-os em um vetor. Em seguida:
 * - Imprimir todos os elementos do vetor
 * - Mostrar na tela a soma e a média dos elementos do vetor
 */
		
		Locale.setDefault(Locale.US);
		
		Scanner scanner = new Scanner(System.in);
		int quantidadeDeInputs;
		double media=0, soma=0;
		
		System.out.println("Quantos Números irá digitar?");
		quantidadeDeInputs = scanner.nextInt();
		
		double[] valoresLidos = new double[quantidadeDeInputs];
		
		for (int i=0; i < valoresLidos.length; i++) {
			System.out.println("Digite um número: ");
			valoresLidos[i] = scanner.nextDouble();
		}
		
		System.out.println("Todos os valores:");
		for (int i=0; i < valoresLidos.length; i++) {
			System.out.println(valoresLidos[i]);
			soma += valoresLidos[i];
		}
		
		media = soma / (valoresLidos.length);
		
		System.out.printf("Soma: %.2f\nMédia: %.2f", soma, media);
		
		scanner.close();
		
/* Exercício 3:
 * Fazer um programa para ler nome, idade e altura de N pessoas, conforme exemplo. Depois, mostrar na
 * tela a altura média das pessoas, e mostrar também a porcentagem de pessoas com menos de 16 anos,
 * bem como os nomes dessas pessoas caso houver
 */
		
		Locale.setDefault(Locale.US);
		
		Scanner scanner = new Scanner(System.in);
		int quantidadeDeInputs;
		
		String nomeInserido;
		int idadeInserida, contagemMenoresDeDezesseis=0;
		double alturaInserida, somaAlturas=0, mediaAlturas=0, porcentagemMenoresDeDezesseis;
		
		
		System.out.println("Quantos pessoas irá digitar?");
		quantidadeDeInputs = scanner.nextInt();
		
		Pessoa[] pessoasCadastradas = new Pessoa[quantidadeDeInputs];
		
		for (int i=0; i < pessoasCadastradas.length; i++) {
			System.out.println("\nPessoa " + (i+1) + ":");
			System.out.println("Digite o nome: ");
			scanner.nextLine();
			nomeInserido = scanner.nextLine();
			System.out.println("Digite a idade: ");
			idadeInserida = scanner.nextInt();
			System.out.println("Digite a altura: ");
			alturaInserida = scanner.nextDouble();
			pessoasCadastradas[i] = new Pessoa(nomeInserido, idadeInserida, alturaInserida);
			
		}
		
		for (int i=0; i < pessoasCadastradas.length; i++) {
			somaAlturas += pessoasCadastradas[i].getAltura();
			if (pessoasCadastradas[i].getIdade() < 16) {
				contagemMenoresDeDezesseis += 1;
			}
		}
		
		mediaAlturas = somaAlturas / pessoasCadastradas.length;
		porcentagemMenoresDeDezesseis = (100 * contagemMenoresDeDezesseis / pessoasCadastradas.length);
		
		System.out.printf("\nAltura média: %.2f\nPorcentagem de menores de 16 anos: %.1f\n", mediaAlturas, porcentagemMenoresDeDezesseis );
		
		//Mostrar todos os menores de 16.
		if (contagemMenoresDeDezesseis > 0) {
			for (int i=0; i < pessoasCadastradas.length; i++) {
				if (pessoasCadastradas[i].getIdade() < 16) {
					System.out.println(pessoasCadastradas[i].getNome());
				}
			}
		}
		
		scanner.close();
	}

}
