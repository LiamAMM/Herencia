package com.krakedev.herencia.test;

import com.krakedev.herencia.Hija;
import com.krakedev.herencia.Hijo;
import com.krakedev.herencia.Padre;

public class TestAhorros {

	public static void main(String[] args) {
		double monto = 100;
		
		Padre padre = new Padre("Carlos", 5, 10);
		padre.ahorrar(monto);
		System.out.println(padre);
		
		Hija hija = new Hija("Maria", 3, 8);
		hija.ahorrar(monto);
		System.out.println(hija);
		
		
		Hijo hijo = new Hijo("Juan", 2, 7, 4);
		hijo.ahorrar(monto);
		System.out.println(hijo);
		
	}

}
