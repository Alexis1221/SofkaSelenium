package com.serenity.pages;

import java.time.Duration;
import java.util.concurrent.TimeUnit;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import net.serenitybdd.core.annotations.findby.FindBy;
import net.serenitybdd.core.pages.PageObject;
import net.serenitybdd.core.pages.WebElementFacade;

public class CarritoPage extends PageObject{
	private static final Logger log = LoggerFactory.getLogger(CarritoPage.class);
	@FindBy(xpath ="//*[@id=\"top-links\"]/ul/li[4]/a/span")
	WebElementFacade btnCarrito;
	@FindBy(xpath ="//a[text()='Checkout']")
	WebElementFacade btnCheckOut;
	@FindBy(xpath ="//input[@type=\"radio\" and @value=\"guest\"]")
	WebElementFacade rbtnCheckOutGuest;
	@FindBy(xpath ="//input[@type=\"button\" and @value=\"Continue\" and @id=\"button-account\"]")
	WebElementFacade btnContinue;

	@FindBy(xpath ="//*[@id=\"details-button\"]")
	WebElementFacade btnIngnore1;

	@FindBy(xpath ="//*[@id=\"proceed-link\"]")
	WebElementFacade btnIngnore2;

	public void ingresarCarrito() {

		WebDriverWait wait = new WebDriverWait(getDriver(), Duration.ofSeconds(40));
		wait.until(ExpectedConditions.elementToBeClickable(btnCarrito)).click();
		log.info("Ingreso al carrito de compras");
		btnCarrito.click();
	}
	public void realizarChekOut() {
		btnCheckOut.withTimeoutOf(30, TimeUnit.SECONDS).waitUntilVisible();
		btnCheckOut.click();
		btnIngnore1.withTimeoutOf(30, TimeUnit.SECONDS).waitUntilVisible();
		if (!btnIngnore1.isDisabled()) {
			log.info("El elemento existe");
			btnIngnore1.click();
			btnIngnore2.withTimeoutOf(30, TimeUnit.SECONDS).waitUntilVisible();
			btnIngnore2.click();
			rbtnCheckOutGuest.withTimeoutOf(30, TimeUnit.SECONDS).waitUntilVisible();
			rbtnCheckOutGuest.click();
			btnContinue.withTimeoutOf(30, TimeUnit.SECONDS).waitUntilVisible();
			btnContinue.click();
		}
		else {
			log.info("El elemento no existe");
			rbtnCheckOutGuest.withTimeoutOf(30, TimeUnit.SECONDS).waitUntilVisible();
			rbtnCheckOutGuest.click();
			btnContinue.withTimeoutOf(30, TimeUnit.SECONDS).waitUntilVisible();
			btnContinue.click();
		}
	}
}