package lista5;
/**
 * representa um circulo deriva da forma geometrica
 */
public class Circulo extends FormaGeometrica{

	protected int raio;
	/**
	 * método construtor da classe circulo
	 * @param raio
	 */
	public Circulo(int raio) {
		
		this.raio = raio;
		
	}
	
	/**
	 * método get da variavel raio
	 * @return
	 */
	public int getRaio() {
		
		return raio;
		
	}
	
	/**
	 * método set da variavel raio
	 * @param raio
	 */
	public void setRaio(int raio) {
		
		this.raio = raio;
		
	}
	/**
	 * método responsavel por calcular a area do circulo, (o (int) serve para transformar o resultado em tipo int)
	 */
	public int calcularArea() {
		
		return(int)(3.14 * (2*raio));
		
	}
	
	/**
	 * método responsavel por calcular o perimetro do circulo((int) para transformar o resultado em int)
	 */
	public int calcularPerimetro() {
		
		return (int)(2*3.14*raio);
		
	}
	
	public void dados() {
		
		System.out.println("Perimetro: "+((int)(2*3.14*raio)));
		System.out.println("Area: "+((int)(3.14 * (2*raio))));
		
	}
	
	
	
}
