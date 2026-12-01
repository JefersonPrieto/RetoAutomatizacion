package com.qvision.tasks;

import com.qvision.userInterfaces.FormularioRegistroPage;
import com.qvision.userInterfaces.IniciarSesionPage;
import com.qvision.utils.GeneradorCorreo;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.Tasks;
import net.serenitybdd.screenplay.actions.Click;
import net.serenitybdd.screenplay.actions.Enter;
import net.serenitybdd.screenplay.waits.Wait;
import net.serenitybdd.screenplay.waits.WaitUntil;

import static net.serenitybdd.screenplay.matchers.WebElementStateMatchers.isVisible;

public class IngresarDatosLogin implements Task {

    private final String correo;
    private final String contrasena;

    public IngresarDatosLogin(String correo, String contrasena) {
        this.correo = correo;
        this.contrasena = contrasena;
    }

    public static IngresarDatosLogin ingresaCorreoYContrasena()
    {
        return Tasks.instrumented(IngresarDatosLogin.class, null, null);
    }
    public static IngresarDatosLogin conCredenciales(String correo, String contrasena) {
        return Tasks.instrumented(IngresarDatosLogin.class, correo, contrasena);
    }

    @Override
    public <T extends Actor> void performAs(T actor) {
        String correoAUsar = (correo != null) ? correo : recordar(actor, "CorreoRegistrado");
        String contrasenaAUsar = (contrasena != null) ? contrasena : recordar(actor, "ContraseñaRegistrada");
        actor.attemptsTo(
                WaitUntil.the(IniciarSesionPage.TXT_CORREO_ELECTRONICO, isVisible()),
                Enter.theValue(correoAUsar).into(IniciarSesionPage.TXT_CORREO_ELECTRONICO),
                Enter.theValue(contrasenaAUsar).into(IniciarSesionPage.TXT_CONTRASEÑA));
        actor.attemptsTo(Click.on(IniciarSesionPage.BTN_INICIAR_SESION));
    }
    private String recordar(Actor actor, String clave) {
        Object valor = actor.recall(clave);
        if (valor == null) {
            throw new IllegalStateException("El actor no recuerda '" + clave + "'");
        }
        return valor.toString();
    }
}
