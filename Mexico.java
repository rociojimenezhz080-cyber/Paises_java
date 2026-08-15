package paises_java;

public class Mexico extends Pais {
	String moneda;
	
	public Mexico() {
		super();
		this.moneda = "";
		
	}
	public Mexico(String nombre, String continente, String moneda) {
		super(nombre, continente);
		this.moneda = moneda;
		
	}
	public String getMoneda() {
		return moneda;
	}
	
	public void setMoneda(String moneda) {
		this.moneda = moneda;
	}
	
	public void mex() {
		System.out.println("El país se llama " + getNombre() + " y se encuentra en el continente " + getContinente() + " y tiene el " + getMoneda() + " como moneda");
	
	}

}
