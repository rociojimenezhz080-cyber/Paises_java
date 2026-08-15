package paises_java;

public class Japon extends Pais {
	int noDeIslas;
	
	public Japon() {
		super();
		this.noDeIslas = 0;
		
	}
	public Japon(String nombre, String continente, int noDeIslas) {
		super(nombre, continente);
		this.noDeIslas = noDeIslas;
		
	}
	public int getnoDeIslas() {
		return noDeIslas;
	}
	
	public void setnoDeIslas(int noDeIslas) {
		this.noDeIslas = noDeIslas;
	}
	
	public void jap() {
		System.out.println("El país se llama " + getNombre() + " y pertenece al continente " + getContinente() + " su total en islas es de " + getnoDeIslas());
	}
	public int ver() {
		   if(noDeIslas>= 1000) {
			   System.out.println("pais con muchas islas");
			   return noDeIslas;   
			   }else {
		       System.out.println("no tiene muchas islas");
		       return noDeIslas;
       }
		   
	}
	
}
		   
