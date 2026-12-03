package com.krakedev.herencia;

public class Padre {

	private int defectos;
	private int virtudes;
	private double totalAhorrado;
	private String nombre;
	
	
	
	@Override
	public String toString() {
		return "Padre [defectos=" + defectos + ", virtudes=" + virtudes + "TotalAhorrado"+totalAhorrado+"Nombre"+nombre+"]";
	}
	
	//public Padre() {
	//	System.out.println("Soy el constructor vacio del padre");
	//}
	
	public Padre(int virtudes, int defectos, String nombre) {
		this.defectos = defectos;
		this.virtudes = virtudes;
		this.nombre = nombre;
	}
	
	//===============Get y Set ============
	
	
	public int getDefectos() {
		return defectos;
	}
	public String getNombre() {
		return nombre;
	}

	public void setNombre(String nombre) {
		this.nombre = nombre;
	}

	public double getTotalAhorrado() {
		return totalAhorrado;
	}

	public void setTotalAhorrado(double totalAhorrado) {
		this.totalAhorrado = totalAhorrado;
	}

	public void setDefectos(int defectos) {
		this.defectos = defectos;
	}
	public int getVirtudes() {
		return virtudes;
	}
	public void setVirtudes(int virtudes) {
		this.virtudes = virtudes;
	}
	
	//=============Metodos=============
	
	public void imprimir() {
		System.out.println("Virtudes: "+virtudes);
		System.out.println("Defectos: "+defectos);
		System.out.println("Total Ahorrado:  "+totalAhorrado);
		System.out.println("Nombre:  "+nombre);
	}
	
	public void secreto() {
		System.out.println("El secreto no se hereda ");
	}
	
	
	public void ahorrar(double monto) {
	    totalAhorrado += monto;
	}
}
