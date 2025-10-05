package com.nttdata.steps;

import net.serenitybdd.rest.SerenityRest;
import java.time.OffsetDateTime;
import static net.serenitybdd.rest.SerenityRest.restAssuredThat;
import static org.hamcrest.CoreMatchers.equalTo;
import static org.hamcrest.core.IsNull.notNullValue;

public class CrearOrderPetStep extends BaseStep{

    public void crearOrder(int id, String status){
        SerenityRest.given()
                .baseUri(getSerenityProperty("base.url"))
                .contentType("application/json")
                .relaxedHTTPSValidation()
                .body("{\n" +
                        "  \"id\": " + id + ",\n" +
                        "  \"petId\": 1,\n" +
                        "  \"quantity\": 1,\n" +
                        "  \"shipDate\": \"" + OffsetDateTime.now() + "\",\n" +
                        "  \"status\": \"" + status + "\",\n" +
                        "  \"complete\": true\n" +
                        "}")
                .log().all()
                .post("/store/order")
                .then()
                .log().all();

    }

    public void validarCodigoRespuesta(int statusCode) {
        restAssuredThat(response -> response.statusCode(statusCode));
    }
    public void validarCuerpo(int idEsperado, String statusEsperado) {
        // no nulls
        restAssuredThat(response -> response.body("id", notNullValue()));
        restAssuredThat(response -> response.body("status", notNullValue()));
        // coincida con el paylad
        restAssuredThat(response -> response.body("id", equalTo(idEsperado)));
        restAssuredThat(response -> response.body("status", equalTo(statusEsperado)));
    }
}
