package com.nttdata.testing.tasks;

import io.cucumber.java.en_old.Ac;
import io.restassured.http.ContentType;
import net.serenitybdd.rest.SerenityRest;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Performable;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.actors.OnStage;
import net.serenitybdd.screenplay.rest.interactions.Post;

import static net.serenitybdd.screenplay.Tasks.instrumented;

public class PostObject implements Task {

    private final String name,year, price, cpuModel, hardDiskSize;

    public PostObject(String name, String year, String price, String cpuModel, String hardDiskSize) {
        this.name = name;
        this.year = year;
        this.price = price;
        this.cpuModel = cpuModel;
        this.hardDiskSize = hardDiskSize;

    }

   public static Performable fromPage(String name, String year, String price, String cpuModel, String hardDiskSize) {
        return  instrumented(PostObject.class, name, year, price, cpuModel, hardDiskSize);
   }

//   Actor intenta realizar un POST con el siguiente request.
   @Override
   public <T extends Actor> void performAs(T actor) {

       String jsonBody = "{\"name\":\"" + name + "\"," +
               "\"data\": {" +
               "\"year\":" + year + "," +
               "\"price\":" + price + "," +
               "\"CPU model\":\"" + cpuModel + "\"," +
               "\"Hard disk size\":\"" + hardDiskSize + "\"" +
               "}}";

        actor.attemptsTo(Post.to("/objects")
                .with(requestSpecification -> requestSpecification
                        .contentType(ContentType.JSON)
                        .header("Accept", "application/json")
                        .body(jsonBody)
                        .log().all()
                ));

//        Imprimimos el response
       SerenityRest.lastResponse().body().prettyPrint();
//       Si el response tiene como código 200, entonces
       if(SerenityRest.lastResponse().statusCode() == 200) {
           OnStage.theActorInTheSpotlight().remember("id", SerenityRest.lastResponse().path("id").toString());
           String objectId = actor.recall("id");
           System.out.println("Object ID: " + objectId);
       }
    }
}
