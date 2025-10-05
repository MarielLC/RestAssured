package com.nttdata.steps;

import com.nttdata.model.OrderPet;
import io.restassured.response.Response;
import static net.serenitybdd.rest.SerenityRest.given;
import static net.serenitybdd.rest.SerenityRest.lastResponse;
import static org.hamcrest.CoreMatchers.is;
import static org.hamcrest.MatcherAssert.assertThat;

public class ConsultarOrderPetStep extends BaseStep {
    public OrderPet orderpet;
    public void obtenerOrden(int id){

        Response response = given()
                .baseUri(getSerenityProperty("base.url"))
                .relaxedHTTPSValidation()
                .log()
                .all()
                .when()
                .get("/store/order/"+ id);
        if(response.statusCode() == 200){
            orderpet = response.as(OrderPet.class);
            listarOrder(orderpet);
        } else if (response.statusCode()== 404) {
            String message = response.toString();
            System.out.println(message);
        }
    }
    public void listarOrder( OrderPet orderpet){
        System.out.println("-----------------------");
        System.out.println("OrderId: "+ orderpet.getId());
        System.out.println("PetId: "+ orderpet.getPetId());
        System.out.println("Quantity: "+ orderpet.getQuantity());
        System.out.println("ShipDate: "+ orderpet.getShipDate());
        System.out.println("Status: "+ orderpet.getStatus());
        System.out.println("Complete: "+ orderpet.getComplete());
        System.out.println("-----------------------");
    }
    public void validarCodigoRespuesta(int statusCode){
        assertThat(lastResponse().statusCode(), is(statusCode));
    }
}