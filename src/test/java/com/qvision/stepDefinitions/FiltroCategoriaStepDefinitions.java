package com.qvision.stepDefinitions;

import com.qvision.questions.NombresProductos;
import com.qvision.tasks.ClickCategoria;
import io.cucumber.java.es.Cuando;
import io.cucumber.java.es.Dado;
import io.cucumber.java.es.Entonces;
import net.serenitybdd.screenplay.actions.Open;
import static net.serenitybdd.screenplay.GivenWhenThen.seeThat;
import static net.serenitybdd.screenplay.actors.OnStage.theActorInTheSpotlight;
import static org.hamcrest.Matchers.*;

public class FiltroCategoriaStepDefinitions {

    @Dado("que el cliente se encuentra en la página principal de Toolshop")
    public void queElClienteSeEncuentraEnLaPáginaPrincipalDeToolshop() {
        theActorInTheSpotlight().attemptsTo(Open.relativeUrl("/"));

    }

    @Cuando("filtra por la categoria Hammer")
    public void filtraPorLaCategoriaHammer() {
        theActorInTheSpotlight().attemptsTo(ClickCategoria.categoriaHammer());

    }

    @Entonces("todos los productos mostrados pertenecen a la categoría {string}")
    public void todosLosProductosMostradosPertenecenALaCategoría(String categoria) {
        theActorInTheSpotlight().should(
                seeThat("lista de productos filtrados",
                        NombresProductos.mostrados(), not(empty())),
                seeThat("nombre de cada producto",
                        NombresProductos.mostrados(), everyItem(containsStringIgnoringCase(categoria)))
        );
    }
}
