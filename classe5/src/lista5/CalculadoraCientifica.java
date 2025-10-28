package lista5;

public class CalculadoraCientifica extends Calculadora {

	/**
	 * representa umam potenciação de uma base b elevado a um expoente e
	 * @return b elevado a e
	 * @param b
	 * @param e
	 */
	public void potencia(int b, int e) {
		
		System.out.println("Método chamado: potenciação(int, int)");
		System.out.println(b+" elevado a "+e+" é igual a: "+Math.pow(b, e));
	}

	/**
	 * representa a raiz quadrada de um numero
	 * @return a raiz quadrada de a
	 * @param a
	 */
	public void RaizQuadrada(int a) {
		
		System.out.println("Método chamado: Raiz quadrada de(int)");
		System.out.println("a raiz quadrada de "+a+" é igual a: "+Math.sqrt(a));
		
	}
	
	/**
	 * serve para representa as informações da calculadora que o usuario esta usando 
	 * @return informações da calculadora
	 */
	public void Informações() {
		
		System.out.println("esta é uma calculadora científica");
		
	}
}



