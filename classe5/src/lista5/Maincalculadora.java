package lista5;

public class Maincalculadora {

	public static void main(String[] args) {

		Calculadora b1 = new Calculadora();
		CalculadoraCientifica b2 = new CalculadoraCientifica();
		
			b1.somar(8, 5);
			b1.subtracao(4.5, 6.7);
			b1.multiplicacao(4, 5);
			b1.divisao(6, 6);
			b2.RaizQuadrada(9);
			
			b1.Informações();
			b2.Informações();
			
	}

}
