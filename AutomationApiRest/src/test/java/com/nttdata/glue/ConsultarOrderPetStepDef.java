package com.nttdata.glue;

import com.nttdata.steps.ConsultarOrderPetStep;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import net.thucydides.core.annotations.Steps;

public class ConsultarOrderPetStepDef {

    @Steps
    ConsultarOrderPetStep consultarOrderPetStep;

    @When("envío una solicitud GET con orderId {int}")
    public void envíoUnaSolicitudGETConOrderId(int orderId) {
        consultarOrderPetStep.obtenerOrden(orderId);
    }

    @Then("el codigo de la respuesta es {int}")
    public void elCodigoDeLaRespuestaEs(int statusCode) {
        consultarOrderPetStep.validarCodigoRespuesta(statusCode);
    }
}