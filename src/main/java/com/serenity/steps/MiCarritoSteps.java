package com.serenity.steps;

import com.serenity.pages.CarritoPage;

public class MiCarritoSteps {
	private CarritoPage user;
	public void visualizoCarrito() {
		user.ingresarCarrito();
	}
	public void realizarChekOut() {

		user.realizarChekOut();
	}
}
