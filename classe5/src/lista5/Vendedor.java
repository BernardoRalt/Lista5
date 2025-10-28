package lista5;

/**
 * representa um vendedor que deriva de funcionario
 */
public class Vendedor extends Funcionario{

	private int totalDeVendas;
	
	/**
	 * metodo construtor do vendedor
	 * @param nome
	 * @param salario
	 * @param totalDeVendas
	 */
	public Vendedor(String nome, double salario, int totalDeVendas) {
		
		super(nome,salario);
		this.totalDeVendas = totalDeVendas;
	}
	
	/**
	 * metodo get da variavel total de vendas
	 * @return
	 */
	public int gettotalDeVendas() {
		
		return this.totalDeVendas;
		
	}
	
	/**
	 * Metodo set da varial total de vendas
	 * @param TotalDeVendas
	 */
	public void settoalDeVendas(int TotalDeVendas) {
		
		this.totalDeVendas = totalDeVendas;
		
	}
	
	/**
	 * metodo responsavel por rertonar o salario do vendedor mais sua comissão que é baseada no seu total de vendas
	 */
	public double calcularBonus() {
		
		return this.salario + (totalDeVendas*0.05);
		
	}
	
	/**
	 * metodo responsavel por imprimir as informações do vendedor incluindo o bonus em cima da sua comissão
	 */
	public void dadosRH() {
		
		super.dadosRH();
		System.out.println("salario mais comissão: "+ (this.salario + (this.totalDeVendas*0.05)));
		
	}
	
}
