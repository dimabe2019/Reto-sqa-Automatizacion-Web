package com.floristeriamundoflor.stepdefinitions;

import com.floristeriamundoflor.questions.ValidarCarrito;
import com.floristeriamundoflor.tasks.Agregar;
import com.floristeriamundoflor.tasks.Seleccionar;
import io.cucumber.java.Before;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import net.serenitybdd.screenplay.actions.Open;
import net.serenitybdd.screenplay.actors.OnStage;
import net.serenitybdd.screenplay.actors.OnlineCast;

import static com.floristeriamundoflor.utils.GlobalData.ACTOR;
import static com.floristeriamundoflor.utils.GlobalData.URL;
import static net.serenitybdd.screenplay.GivenWhenThen.seeThat;
import static org.hamcrest.Matchers.hasItems;

public class AgregarProductStepDefinitions {

    @Before
    public void setup() {
        OnStage.setTheStage(new OnlineCast());
    }

    @Given("que el usuario navega a la página principal de Floristería Mundo Flor")
    public void queElUsuarioNavegaALaPáginaPrincipalDeFloristeríaMundoFlor() {
        OnStage.theActorCalled(ACTOR).wasAbleTo(Open.url(URL));
    }
    @When("el usuario selecciona la categoría {string}")
    public void elUsuarioSeleccionaLaCategoría(String categoria) {
        OnStage.theActorInTheSpotlight().attemptsTo(Seleccionar.categoria(categoria));
    }
    @When("agrega el primer producto al carrito")
    public void agregaElPrimerProductoAlCarrito() {
        OnStage.theActorInTheSpotlight().attemptsTo(Agregar.producto(1));
    }
    @When("agrega el segundo producto al carrito")
    public void agregaElSegundoProductoAlCarrito() {
        OnStage.theActorInTheSpotlight().attemptsTo(Agregar.producto(2));
    }

    @Then("debería ver ambos productos listados en el carrito")
    public void deberíaVerAmbosProductosListadosEnElCarrito() {
        OnStage.theActorInTheSpotlight().should(
                seeThat(ValidarCarrito.contieneProducto(),
                        hasItems("MDF 00015","MDF 00029"))
        );
    }

}
