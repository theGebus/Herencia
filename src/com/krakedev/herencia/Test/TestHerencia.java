package com.krakedev.herencia.Test;

import com.krakedev.herencia.Hija;

public class TestHerencia {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		Hija hija = new Hija(1,10);
		
		System.out.println("Virtudes: "+hija.getVirtudes());
		System.out.println("Defectos: "+hija.getDefectos());
		System.out.println("Herencia===");
		hija.imprimir();
	}

}
