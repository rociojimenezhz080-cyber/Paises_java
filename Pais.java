package paises_java;

public class Pais {
	String nombre;
	String continente;
	
public Pais() {
	this.nombre = "";
	this.continente = ""; 
}
public Pais(String nombre, String continente) {
	this.nombre = nombre;
	this.continente = continente;
}
public String getNombre() {
	return nombre;
}
public String getContinente() {
	return continente;
}
public void setNombre(String nombre) {
	this.nombre = nombre;
}
public void setContinente(String continente) {
	this.continente = continente;
}
public void pai() {
	System.out.println("El país se llama  " + getNombre() + " y se encuentra en el continente de " + getContinente());
}


}
