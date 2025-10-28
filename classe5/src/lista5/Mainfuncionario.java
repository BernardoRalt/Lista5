package lista5;

public class Mainfuncionario {

	public static void main(String[] args) {
		
		Funcionario gerente = new Gerente("João", 1245);
		Funcionario vendedor = new Vendedor("Henrique", 1758, 6);
		Funcionario funcionario = new Funcionario("Robson", 1789);
		
		Funcionario [] Firma = {funcionario, gerente, vendedor};
		
		for(Funcionario a: Firma) {
			
			a.dadosRH();
		}
		
	
	}

}
