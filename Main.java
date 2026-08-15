package paises_java;

public class Main {

	public static void main(String[] args) {
		

		System.out.println("--------------------------------------------");
		
		Guatemala guatemala = new Guatemala("Guatemala", "Americano", 22);
		guatemala.guat();
		guatemala.evaluar();
		
		System.out.println("--------------------------------------------");
		Japon japon = new Japon("Japon", "Asiatico", 6852);
		japon.jap();
		japon.ver();
		
		System.out.println("--------------------------------------------");
		Mexico mexico = new Mexico("Mexico", "Americano", "Peso mexicano");
		mexico.mex();
		

	}

}
