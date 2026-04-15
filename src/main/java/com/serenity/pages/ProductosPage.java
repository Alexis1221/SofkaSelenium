package com.serenity.pages;

import net.serenitybdd.core.annotations.findby.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import net.serenitybdd.core.pages.PageObject;

import java.time.Duration;

public class ProductosPage extends PageObject{
	private static final Logger log = LoggerFactory.getLogger(CompraPage.class);

	public void seleccionarProducto(String Producto) {

		WebDriverWait wait = new WebDriverWait(getDriver(), Duration.ofSeconds(30));
		log.info("Selecciono producto "+Producto);

		WebElement boton = wait.until(ExpectedConditions.elementToBeClickable(
				By.xpath("//a[text()='" + Producto + "']/following::button[contains(@onclick, 'cart.add')][1]")
		));
		boton.click();
	}
}
