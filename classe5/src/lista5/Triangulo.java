package lista5;
/**
 * representa um triangulo deriav da Formageometrica
 */
public class Triangulo extends FormaGeometrica {

	private int base;
	private int altura;
	private int ladoA;
	private int ladoB;
	private int ladoC;
	
	/**
	 * método construtor da classe triangulo
	 * @param base
	 * @param altura
	 * @param ladoA
	 * @param ladoB
	 * @param ladoC
	 */
	public Triangulo(int base, int altura, int ladoA, int ladoB, int ladoC) {
		
		this.base = base;
		this.altura = altura;
		this.ladoA = ladoA;
		this.ladoB = ladoB;
		this.ladoC = ladoC;
		
	}
	
	/**
	 * método get da variavel a
	 * @return
	 */
	public int getBase() {
		
		return this.base;
		
	}
	
	/**
	 * método set da variavel abse
	 */
	public void setBase(int base) {
		
		this.base = this.base;
		
	}
	/**
	 * método get da variavel altura
	 * @return
	 */
	public int getAltura() {
		
		return this.altura;
		
	}
	
	/**
	 * método set da variavel altura
	 */
	public void setAltura(int altura) {
		
		this.base = altura;
		
	}
	
	/**
	 * método get da variavel lado A
	 * @return
	 */
	public int getLadoA() {
		
		return this.ladoA;
		
	}
	
	/**
	 * método set da variavel lado A
	 */
	public void setLadoA(int ladoA) {
		
		this.ladoA = ladoA;
		
	}
	
	/**
	 * método get da variavel lado B
	 * @return
	 */
	public int getLadoB() {
		
		return this.ladoB;
		
	}
	
	/**
	 * método set da variavel lado B
	 */
	public void setLadoB(int ladoB) {
		
		this.ladoA = ladoB;
		
	}
	/**
	 * método get da variavel lado C
	 * @return
	 */
	public int getLadoC() {
		
		return this.ladoC;
		
	}
	
	/**
	 * método set da variavel lado C
	 */
	public void setLadoC(int ladoC) {
		
		this.ladoA = ladoC;
		
	}
	/**
	 * método responsavel por calcular a area do triangulo
	 * @return
	 */
	public int calcularArea() {
		
		return ((altura*base)/2);
		
	}
	
	public int calcularPerimetro() {
		
		return (ladoA+ladoB+ladoC);
		
	}
	
	public void dados() {
		
		System.out.println("Area: "+(((altura*base)/2)));
		System.out.println("Perimetro: "+( (ladoA+ladoB+ladoC)));
		
	}

 }
