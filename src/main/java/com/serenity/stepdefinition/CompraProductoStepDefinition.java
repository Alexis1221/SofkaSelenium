package com.serenity.stepdefinition;

import com.serenity.steps.CompraSteps;
import com.serenity.steps.MiCarritoSteps;
import com.serenity.steps.ProductosSteps;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import net.serenitybdd.annotations.Steps;

public class CompraProductoStepDefinition {
	@Steps
	ProductosSteps prodcutosSteps;
	@Steps
	MiCarritoSteps carritoSteps;
	@Steps
	CompraSteps compraSteps;
	@Steps
	CompraSteps myAccountSteps;
	@When("^agrego el carrito el producto (.*)$")
	public void selecciono_el_producto(String Producto) {
		prodcutosSteps.seleccionarProducto(Producto);
	}
	@When("^procedo al checkout como invitado$")
	public void procedo_al_checkout() {
		carritoSteps.realizarChekOut();
	}
	@When("^completo el formulario de compra con (.*) , (.*) y (.*)$")
	public void completarFormulario(String apeliidoPaterno,String apeliidoMaterno,String email){
		compraSteps.llenarInformacionDelCliente(apeliidoPaterno,apeliidoMaterno,email);
	}
	@When("^finalizo la compra$")
	public void finalizar_compra() {
		compraSteps.finalizarCompra();
	}
	@When("^visualizo el carrito$")
	public void visualizo_carrito() {
		carritoSteps.visualizoCarrito();
	}
	@Then("^debo ver el mensaje de confirmación \"Your order has been placed!\"$")
	public void validar_mensaje_confirmacion() {
		myAccountSteps.validarMensajeConfirmacion();
	}


}
