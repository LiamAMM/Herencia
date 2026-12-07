package com.krakedev.herencia.test;

import com.krakedev.herencia.Hija;
import com.krakedev.herencia.Hijo;
import com.krakedev.herencia.Padre;

public class TestAhorros {

	public static void main(String[] args) {
		double monto = 100;
		
		Padre padre = new Padre(5, 10);
		padre.ahorrar(monto);
		System.out.println("Total ahorrado por el padre: " + padre.getTotalAhorrado());
		
		Hija hija = new Hija(3, 8);
		hija.ahorrar(monto);
		System.out.println("Total ahorrado por la hija: " + hija.getTotalAhorrado());
		
		Hijo hijo = new Hijo(2, 7, 4);
		hijo.ahorrar(monto);
		System.out.println("Total ahorrado por el hijo: " + hijo.getTotalAhorrado());
		
		

	}

}
