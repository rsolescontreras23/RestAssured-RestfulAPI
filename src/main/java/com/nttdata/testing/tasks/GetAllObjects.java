package com.nttdata.testing.tasks;

import io.restassured.http.ContentType;
import lombok.AllArgsConstructor;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Performable;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.rest.interactions.Get;

import static net.serenitybdd.screenplay.Tasks.instrumented;


public class GetAllObjects implements Task {

    private final String endpoint;

    public GetAllObjects(String endpoint){
        this.endpoint = endpoint;
    }

    public static Performable fromEndpoint(String endpoint) {
        return  instrumented(GetAllObjects.class, endpoint);
    }

    @Override
    public <T extends Actor> void performAs (T actor) {
//        El actor intenta obtener el recurso del endpoint de tipo JSON.
        actor.attemptsTo(
                Get.resource(endpoint).with(
                        requestSpecification -> requestSpecification
                                .contentType(ContentType.JSON).
                                log().all()
                )
        );
    }

}