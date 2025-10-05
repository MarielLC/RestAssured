package com.nttdata.glue;

import com.nttdata.steps.CrearOrderPetStep;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import net.thucydides.core.annotations.Steps;

public class CrearOrderPetStepDef {
    @Steps
    CrearOrderPetStep crearOrderPetStep;
    @Given("que estoy en la tienda PetStore")
    public void queEstoyEnLaTiendaPetStore() {
    }
    @When("envío una solicitud POST con id {int} y status {string}")
    public void envíoUnaSolicitudPOSTConIdYStatus(int id, String status) {
        crearOrderPetStep.crearOrder(id, status);
    }

    @Then("el codigo de la respuesta del orden es {int}")
    public void elCodigoDeLaRespuestaDelOrdenEs(int statusCode) {
        crearOrderPetStep.validarCodigoRespuesta(statusCode);
    }

    @And("el body devuelve id {int} y status {string}")
    public void elBodyDevuelveIdYStatus(int id, String status) {
        crearOrderPetStep.validarCuerpo(id, status);
    }
}
