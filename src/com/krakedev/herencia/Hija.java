package com.krakedev.herencia;

public class Hija extends Padre {

	
	public Hija(int virtudes,int defectos) {
		super(virtudes, defectos, "Zoe");
	}
	
	public void escucharMusica() {
		System.out.print("Escuchando musica");
		
		
	}

	@Override
	public String toString() {
		return "defectos: "+getDefectos()+"  "+"Virtudes: "+getVirtudes();
	}
	
	
}
