package com.qvision.stepDefinitions;

import com.qvision.models.CredencialesSesionInvalida;
import com.qvision.questions.InicioSesionInvalid;
import com.qvision.tasks.ClickInicioSesion;
import com.qvision.tasks.IngresarDatosLogin;
import com.qvision.userInterfaces.IniciarSesionPage;
import io.cucumber.datatable.DataTable;
import io.cucumber.java.es.Cuando;
import io.cucumber.java.es.Dado;
import io.cucumber.java.es.Entonces;
import net.serenitybdd.screenplay.actions.Open;
import net.serenitybdd.screenplay.waits.WaitUntil;

import java.util.Map;

import static net.serenitybdd.screenplay.GivenWhenThen.seeThat;
import static net.serenitybdd.screenplay.actors.OnStage.theActorInTheSpotlight;
import static net.serenitybdd.screenplay.matchers.WebElementStateMatchers.isVisible;
import static org.hamcrest.Matchers.is;

public class InicioSesionInvalidoStepDefinitions {

    @Dado("que ingreso a la pagina de iniciar sesion")
    public void queIngresoALaPaginaDeIniciarSesion() {
        theActorInTheSpotlight().attemptsTo(Open.relativeUrl("/"),
                ClickInicioSesion.irAInicioDeSesion());

    }

    @Cuando("ingreso credenciales invalidas de inicio de sesion")
    public void ingresoCredencialesInvalidasDeInicioDeSesion(DataTable tabla) {
        Map<String, String> datos = tabla.asMaps().get(0);

        CredencialesSesionInvalida usuario = new CredencialesSesionInvalida();
        usuario.setCorreo(datos.get("correo"));
        usuario.setContrasena(datos.get("clave"));

        theActorInTheSpotlight().attemptsTo(
                IngresarDatosLogin.conCredenciales(usuario.getCorreo(), usuario.getContrasena())
        );
    }

    @Entonces("valido el mensaje de inicio de sesion fallido")
    public void validoElMensajeDeInicioDeSesionFallido() {
        theActorInTheSpotlight().attemptsTo(
                WaitUntil.the(IniciarSesionPage.TXT_CREDENCIALES_INVALIDAS, isVisible()).
                        forNoMoreThan(10).seconds());

        theActorInTheSpotlight().should(seeThat("Mensaje de error es Visible?", InicioSesionInvalid.credencialesInvalidas(), is(true)));




    }


}
