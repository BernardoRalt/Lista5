package lista5;

/**
 * mrepresentar o gerente, deriva do funcionario
 */
public class Gerente extends Funcionario{

	public Gerente(String nome, double salario) {
		
		super(nome,salario);
		
	}
	/**
	 * metodo que retorna o salario do gerente, a diferença esta no valor que esta sendo multiplicado para o gerenet é 15%
	 */
	public double calcularBonus() {
		
		return (salario*0.15);
		
	}

	/**
	 * metodo que retorna os dados do gerente, incluindo o bonus com a diferença de 15%
	 */
	public void dadosRH() {
		
		super.dadosRH();
		System.out.println("salario bonus: "+ (salario*0.15));
		
	}
}
