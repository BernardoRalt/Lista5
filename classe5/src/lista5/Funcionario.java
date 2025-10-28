package lista5;

/**
 * representa um funcionario e suas funcoes basicas e atributos
 */

public class Funcionario {

	protected String nome;
	protected double salario;
	
	/**
	 * metodo construtor da classe
	 * @param nome
	 * @param salario
	 */
	public Funcionario(String nome, double salario) {
		
		
		this.nome = nome;
		this.salario = salario;
				
	}
	
	/**
	 * metodo get da variavel nome
	 * @return
	 */
	protected String getnome() {
		
		return nome;
		
	}
	/**
	 * metodo set da variavel nome
	 * @param nome
	 */
	protected void setnome(String nome) {
		
		this.nome = nome;
		
	}
	
	/**
	 * metodo get da variavel salario
	 * @return
	 */
	protected double getsalario() {
		
		return salario;
		
	}

	/**
	 * metodo set da variavel salario
	 * @param saldo
	 */
	protected void setsaldo(Double salario) {
		
		this.salario = salario;
		
	}
	
	/**
	 * metodo que calcular bonus do salario
	 * @return
	 */
		public double calcularBonus() {
			
			return (salario*0.10);
			
		}
		
		public void dadosRH() {
			
			System.out.println("nome: "+nome);
			System.out.println("salario: "+salario);
			System.out.println("salario bonus: "+(salario*0.10));
		}
	
}
