package lista5;

public class MainFormaGeometrica {

	public static void main(String[] args) {

		
		FormaGeometrica [] vamo = new FormaGeometrica[3];
		
		vamo[0] = new Retangulo(4,6);
		vamo[1] = new Circulo(5);
		vamo[2] = new Triangulo(3,6,4,5,7);

		
		for(FormaGeometrica a: vamo) {
			
			a.dados();
			
		}
	}

}
