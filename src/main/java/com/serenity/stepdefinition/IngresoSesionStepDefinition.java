package com.serenity.stepdefinition;

import com.serenity.steps.LoginSteps;

import io.cucumber.java.en.Given;
import net.serenitybdd.annotations.Steps;

public class IngresoSesionStepDefinition {
	@Steps
	LoginSteps user;
	@Steps
	LoginSteps homeSteps;
	@Given("que ingreso a la web")
	public void que_ingreso_a_la_web() {
		user.cargaWeb();
	}
}
