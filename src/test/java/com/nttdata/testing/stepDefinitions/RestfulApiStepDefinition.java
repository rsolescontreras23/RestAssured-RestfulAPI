package com.nttdata.testing.stepDefinitions;

import com.nttdata.testing.questions.ResponseCode;
import com.nttdata.testing.tasks.*;
import io.cucumber.datatable.DataTable;
import io.cucumber.java.Before;
import io.cucumber.java.PendingException;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import io.cucumber.java.en_old.Ac;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.actors.OnStage;
import net.serenitybdd.screenplay.actors.OnlineCast;
import net.serenitybdd.screenplay.rest.abilities.CallAnApi;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import static net.serenitybdd.screenplay.GivenWhenThen.seeThat;
import static net.serenitybdd.screenplay.actors.OnStage.theActorInTheSpotlight;
import static org.hamcrest.CoreMatchers.equalTo;

public class RestfulApiStepDefinition {

    public static Logger LOGGER = LoggerFactory.getLogger(RestfulApiStepDefinition.class);

    @Before
    public void setTheStage() {
        OnStage.setTheStage(new OnlineCast());
    }
    @Given("el {actor} establece el endpoint de la tienda")
    public void elActorEstableceElEndpointDeLaTienda(Actor actor) {
//        El actor llama a la API https://api.restful-api.dev
        actor.whoCan(CallAnApi.at("https://api.restful-api.dev"));
    }

    @When("el {actor} realiza una solicitud GET")
    public void elActorRealizaUnaSolicitudGET(Actor actor) {
//        El actor ve que el código de respuesta es igual al código esperado.
        actor.attemptsTo(GetAllObjects.fromEndpoint("/objects"));
    }

    @Then("el codigo de respuesta debe ser {int}")
    public void elCodigoDeRespuestaDebeSer(int responseCode) {
        //        El actor ve que el código de respuesta es igual al código esperado.
        theActorInTheSpotlight().should(seeThat("El código de respuesta", ResponseCode.getStatus(), equalTo(responseCode)));
    }

    @When("el actor crea un objeto con el {string} {string} {string} {string} {string}")
    public void elActorCreaUnObjetoConEl(String name, String year, String price, String cpu, String hardisk) {
        theActorInTheSpotlight().attemptsTo(PostObject.fromPage(name, year, price, cpu, hardisk ));
    }

    @When("el actor actualiza un objeto con los datos {string} {string} {string} {string} {string}")
    public void elActorActualizaUnObjetoConLosDatos(String name, String year, String price, String cpu, String hardisk) {
        theActorInTheSpotlight().attemptsTo(PutObject.fromPage(name, year, price, cpu, hardisk));
    }
}
