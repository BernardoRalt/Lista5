package lista5;
/**
 * representa uma calculadora que consegue calcular de dois a tres algorismos ao mesmo tempo
 */
public class Calculadora {
	
	/**
	 * serve para imprimir as informações da calculadora
	 * @return informações da calculadora
	 */
	public void Informações() {
		
		System.out.println("esta é uma calculadora padrão");
		
	}

	/**
	 * representa uma soma entre dois numeros inteiros
	 * @param a
	 * @param b
	 * @return resutado da soma
	 */
	public 	void somar(int a, int b) {
		
		System.out.println("Método chamado: somar(int, int)");
		System.out.println(a+" somado com "+b+" é igual a:"+ (a+b));
	}
	/**
	 * representa uma soma entre tres numeros inteiros
	 * @param a
	 * @param b
	 * @param c
	 * @return resutado da soma
	 */
	public 	void somar(int a, int b, int c) {
		
		System.out.println("Método chamado: somar(int, int, int)");
		System.out.println(a+" somado com "+b+" mais "+c+" é igual a:"+ (a+b+c));
	}
	/**
	 * representa uma soma entre dois numeros quebrados(double)
	 * @param a
	 * @param b
	 * @return resutado da soma
	 */
	public 	void somar(double a, double b) {
		
		System.out.println("Método chamado: somar(double, double)");
		System.out.println(a+" somado com "+b+" é igual a:"+ (a+b));
	}
	/**
	 * representa uma soma entre tres numeros quebrados(double)
	 * @param a
	 * @param b
	 * @param c
	 * @return resutado da soma
	 */
	public 	void somar(double a, double b, double c) {
		
		System.out.println("Método chamado: somar(double, double, double)");
		System.out.println(a+" somado com "+b+" mais "+c+" é igual a:"+ (a+b+c));
	
}
	/**
	 * representa uma multiplicação entre dois numeros inteiros
	 * @param a
	 * @param b
	 * @return resutado da multiplicação
	 */
	public 	void multiplicacao(int a, int b) {
		

		System.out.println("Método chamado: multiplicação(int, int)");
		System.out.println(a+" multiplicado com "+b+" é igual a:"+ (a*b));
		
	}
	/**
	 * representa uma multiplicação entre tres numeros inteiros
	 * @param a
	 * @param b
	 * @param c
	 * @return resutado da multiplicação
	 */
	public 	void multiplicacao(int a, int b, int c) {
		
		System.out.println("Método chamado: multiplicação(int, int, int)");
		System.out.println(a+" multiplicado com "+b+" vezes "+c+" é igual a:"+ (a*b*c));
				
	}
	/**
	 * representa uma multiplicação entre dois numeros quebrados(double)
	 * @param a
	 * @param b
	 * @return resutado da multiplicação
	 */
	public 	void multiplicao(double a, double b) {
		
		System.out.println("Método chamado: multiplicação(double, double)");
		System.out.println(a+" multiplicado com "+b+" é igual a:"+ (a*b));
		
	}
	/**
	 * representa uma multiplicação entre tres numeros quebrados(double)
	 * @param a
	 * @param b
	 * @param c
	 * @return resutado da multiplicação
	 */
	public 	void muultiplicacao(double a, double b, double c) {
		
		System.out.println("Método chamado: multiplicação(double, double, double)");
		System.out.println(a+" multiplicado com "+b+" vezes "+c+" é igual a:"+ (a*b*c));
					
}
	/**
	 * representa uma subtração entre tres numeros quebrados(double)
	 * @param a
	 * @param b
	 * @param c
	 * @return resutado da subtração
	 */
	public 	void subtracao(double a, double b, double c) {
		
		System.out.println("Método chamado: subtração(double, double, double)");
		System.out.println(a+" menos "+b+" menos "+c+" é igual a:"+ (a-b-c));	
}
	
	/**
	 * representa uma subtração entre dois numeros quebrados(double)
	 * @param a
	 * @param b
	 * @return resutado da subtração
	 */
	public 	void subtracao(double a, double b) {

		System.out.println("Método chamado: subtração(double, double)");
		System.out.println(a+" menos "+b+" menos é igual a:"+ (a-b));
		}
	
	/**
	 * representa uma subtração entre dois numeros inteiros
	 * @param a
	 * @param b
	 * @return resutado da subtração
	 */
	public 	void subtracao(int a, int b) {
		
		System.out.println("Método chamado: subtração(int, int)");
		System.out.println(a+" menos "+b+" é igual a:"+ (a-b));
		}
	/**
	 * representa uma subtração entre tres numeros inteiros
	 * @param a
	 * @param b
	 * @return resutado da subtração
	 */
	public 	void subtracao(int a, int b, int c) {
		
		System.out.println("Método chamado: subtração(int, int)");
		System.out.println(a+" menos "+b+" menos "+c+" é igual a:"+ (a-b-c));
		}
	/**
	 * representa uma divisão entre dois numeros inteiros, nao aceita 0 como um divisor
	 * @param a
	 * @param b
	 * @return resutado da subtração
	 */
	public 	void  divisao (int a, int b) {
		
		if(b == 0) {
			
			System.out.println("não é possivel dividir por 0");
		}else {
			
			System.out.println("Método chamado: divisão(int, int)");
			System.out.println("divisão: "+a/b);
}
	}
}