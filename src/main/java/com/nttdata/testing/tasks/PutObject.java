package com.nttdata.testing.tasks;

import io.restassured.http.ContentType;
import net.serenitybdd.rest.SerenityRest;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Performable;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.actors.OnStage;
import net.serenitybdd.screenplay.rest.interactions.Post;
import net.serenitybdd.screenplay.rest.interactions.Put;

import static net.serenitybdd.screenplay.Tasks.instrumented;

public class PutObject implements Task {

    private final String name,year, price, cpuModel, hardDiskSize;
    private final String id;

    public PutObject(String name, String year, String price, String cpuModel, String hardDiskSize) {
        this.name = name;
        this.year = year;
        this.price = price;
        this.cpuModel = cpuModel;
        this.hardDiskSize = hardDiskSize;
        this.id = OnStage.theActorInTheSpotlight().recall("id");
    }

    public static Performable fromPage(String name, String year, String price, String cpuModel, String hardDiskSize) {
        return  instrumented(PutObject.class, name, year, price, cpuModel, hardDiskSize);
    }

    @Override
    public <T extends Actor> void performAs(T actor) {

        String jsonBody = "{\"name\":\"" + name + "\"," +
                "\"data\": {" +
                "\"year\":" + year + "," +
                "\"price\":" + price + "," +
                "\"CPU model\":\"" + cpuModel + "\"," +
                "\"Hard disk size\":\"" + hardDiskSize + "\"" +
                "}}";

        actor.attemptsTo(Put.to("/objects/" + id)
                .with(requestSpecification -> requestSpecification
                        .contentType(ContentType.JSON)
                        .header("Accept", "application/json")
                        .body(jsonBody)
                        .log().all()
                ));
    }

}
