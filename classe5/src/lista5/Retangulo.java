package lista5;
/**
 * classe que representa um retangulo
 */
public class Retangulo extends FormaGeometrica {

	private int base;
	private int altura;
	
	public Retangulo(int base, int altura) {
		
		this.base = base;
		this.altura = altura;
		
	}
	
	/**
	 * métiodo get da vbariavel base
	 * @return
	 */
	public int getbase() {
		
		return this.base;
		
	}
	
	/**
	 * método set da variavel base
	 * @param base
	 */
	public void setbase(int base) {
		
		this.base = base;
		
	}
	
	/**
	 * método get da variavel altura
	 * @return
	 */
	public int getaltura() {
		
		return this.altura;
		
	}
	
	/**
	 * método set da variaevl altura
	 * @param altura
	 */
	public void setaltura(int altura) {
		
		this.altura = altura;
		
	}
	
	/**
	 * método responsavel por calcular a area do retangulo
	 */
	public int calcularArea() {
		
		return (base*altura);
		
	}
	
	/**
	 * método responsavel por representar o calculo do perimetro do retangulo
	 */
	public int calcularPerimetro() {
		
		return (2*(base+altura));
		
	}
	
	public void dados() {
		
		System.out.println("Perimetro: "+((2*(base+altura))));
		System.out.println("area: "+((base*altura)));
	}
}
