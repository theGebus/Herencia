package com.krakedev.herencia.TestHijo;

import com.krakedev.herencia.Hija;
import com.krakedev.herencia.Hijo;
import com.krakedev.herencia.Padre;

public class TestAhorros {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		Padre padre = new Padre(10, 5,"Luis");
		System.out.println("=======================Padre=======================");
		padre.ahorrar(50);
		padre.imprimir();
		
		Hija hija = new Hija(3, 6);
		System.out.println("=======================Hija=======================");
		hija.ahorrar(50);
		hija.imprimir();
		
		Hijo hijo =new Hijo(2, 5, 70);
		System.out.println("=======================Hijo=======================");
		hijo.ahorrar(50);
		hijo.imprimir();
	}

}
