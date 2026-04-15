package com.serenity.steps;

import com.serenity.pages.CompraPage;

import static org.hamcrest.MatcherAssert.assertThat;
import static org.hamcrest.core.IsEqual.equalTo;

public class CompraSteps {
	private CompraPage compra;

	public void llenarInformacionDelCliente(String apeliidoPaterno,String apeliidoMaterno,String email) {
		compra.ingresarNombre(apeliidoPaterno,apeliidoMaterno,email);
	}
	public void finalizarCompra() {
		compra.finalizarCheckOut();
		compra.finalizarCompra();
	}
	public void validarMensajeConfirmacion() {
		String mensajeConfirmacion = compra.obtenerMensajeConfirmacion();
		System.out.println(mensajeConfirmacion);
		assertThat("Validar mensaje de confirmación",
				mensajeConfirmacion, equalTo("Your order has been placed!"));

	}
}
