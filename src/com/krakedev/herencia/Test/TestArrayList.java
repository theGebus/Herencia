package com.krakedev.herencia.Test;
import java.util.ArrayList;

import com.krakedev.herencia.*;

public class TestArrayList {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		ArrayList<Hija> listaDeHijas = new ArrayList<Hija>();
		
		
		Hija hija1 = new Hija(20,2);
		
		
		listaDeHijas.add(hija1);
		
		Hija hija2 = new Hija(10,1);
	
		
		listaDeHijas.add(hija2);
		
		Hija hija3 = new Hija(30,2);

		
		listaDeHijas.add(hija3);
		
		System.out.println(listaDeHijas);
		
	}

}
