package paises_java;

public class Guatemala extends Pais {
	int departamentos;
	
	public Guatemala() {
		super();
		this.departamentos = 0;
		
	}
	public Guatemala(String nombre, String continente,int departamentos) {
		super(nombre, continente);
		this.departamentos = departamentos;
		
	}
	public int getDepartamentos() {
		return departamentos;
	}
	
	public void setDepartamentos(int departamentos) {
		this.departamentos = departamentos;
	}
	
	public void guat() {
		System.out.println("El país se llama " + getNombre() + " y se encuentra en el continente  " + getContinente() + " y tiene  " + getDepartamentos() + " departamentos");
	
	}
	public int evaluar() {
		   if(departamentos > 20) {
			   System.out.println("pais con muchos departamentos");
			   return departamentos;   
			   }else {
		       System.out.println("no posee muchos departamentos");
		       return departamentos;
	    }
     }
}