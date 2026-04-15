package com.serenity.pages;


import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import net.serenitybdd.core.pages.PageObject;

public class LoginPage extends PageObject{
	private static final Logger log = LoggerFactory.getLogger(LoginPage.class);

	public void cargaWeb() {
		log.info("cargando la web.");
		open();
		getDriver().manage().window().maximize();
	}
}
