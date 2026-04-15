package com.serenity.pages;

import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;
import net.serenitybdd.core.annotations.findby.FindBy;
import net.serenitybdd.core.pages.PageObject;
import net.serenitybdd.core.pages.WebElementFacade;
import java.time.Duration;

public class CompraPage extends PageObject{
	@FindBy(name ="lastname")
	WebElementFacade txtLastname;
	@FindBy(name ="firstname")
	WebElementFacade txtFirstname;
	@FindBy(xpath ="//*[@id=\"input-payment-email\"]")
	WebElementFacade txtEmail;
	@FindBy(name ="telephone")
	WebElementFacade txtTelephone;
	@FindBy(name ="address_1")
	WebElementFacade txtAddress1;
	@FindBy(name ="city")
	WebElementFacade txtCity;
	@FindBy(name ="postcode")
	WebElementFacade txtPostcode;
	@FindBy(id ="input-payment-country")
	WebElementFacade txtInputPaymentCountry;
	@FindBy(xpath ="//*[@id=\"input-payment-zone\"]")
	WebElementFacade TxtInputPaymentZone;
	@FindBy(xpath ="//*[@id=\"button-guest\"]")
	WebElementFacade btnContinuarCompra;
	@FindBy(xpath ="//*[@id=\"button-shipping-method\"]")
	WebElementFacade btnContinuarDelivery;
	@FindBy(xpath ="//*[@id=\"collapse-payment-method\"]/div/div[3]/div/input[1]")
	WebElementFacade btnTeminosYCondiciones;
	@FindBy(id ="button-payment-method")
	WebElementFacade btnFinalizarCompra;
	@FindBy(id ="button-confirm")
	WebElementFacade btnConfirmararCompra;
	@FindBy(xpath = "(//*[@id=\"content\"]/p[3])//preceding::h1[1]")
	WebElementFacade txtMensajeConfirmacion;

	public void finalizarCheckOut() {
		WebDriverWait wait = new WebDriverWait(getDriver(), Duration.ofSeconds(30));
		wait.until(ExpectedConditions.elementToBeClickable(btnContinuarCompra)).click();
		btnContinuarDelivery.click();
	}
	public void finalizarCompra() {
		WebDriverWait wait = new WebDriverWait(getDriver(), Duration.ofSeconds(30));
		wait.until(ExpectedConditions.elementToBeClickable(btnTeminosYCondiciones)).click();
		btnFinalizarCompra.click();
		btnConfirmararCompra.click();
	}
	public void ingresarNombre(String apellidoPaterno,String apellidoMaterno,String email) {

		WebDriverWait wait = new WebDriverWait(getDriver(), Duration.ofSeconds(30));
		wait.until(ExpectedConditions.elementToBeClickable(txtLastname)).click();
		txtLastname.type(apellidoPaterno);
		txtFirstname.type(apellidoMaterno);
		txtEmail.type(email);
		txtTelephone.type("1234567890");
		txtAddress1.type("Calle Falsa 123");
		txtCity.type("Ciudad Ejemplo");
		txtPostcode.type("12345");
		Select select1 = new Select($(txtInputPaymentCountry));
		select1.selectByValue("18");
		Select select2 = new Select($(TxtInputPaymentZone));
		select2.selectByValue("323");

	}
	public String obtenerMensajeConfirmacion() {
		if (txtMensajeConfirmacion.isPresent()) {

			return txtMensajeConfirmacion.getText();
		}
		return "0";
	}
}