package com.qvision.tasks;

import com.qvision.models.RegistroUsuario;
import com.qvision.userInterfaces.FormularioRegistroPage;
import com.qvision.utils.GeneradorCorreo;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.Tasks;
import net.serenitybdd.screenplay.actions.Click;
import net.serenitybdd.screenplay.actions.Enter;
import net.serenitybdd.screenplay.actions.SelectFromOptions;
import net.serenitybdd.screenplay.waits.WaitUntil;


import static net.serenitybdd.screenplay.matchers.WebElementStateMatchers.isVisible;

public class RegistrarUsuario implements Task {

    private final RegistroUsuario usuario;

    public RegistrarUsuario(RegistroUsuario usuario) {
        this.usuario = usuario;
    }

    public static RegistrarUsuario creoUsuarioNuevo(RegistroUsuario usuario) {
        return Tasks.instrumented(RegistrarUsuario.class, usuario);
    }

    @Override
    public <T extends Actor> void performAs(T actor) {
        String correoGenerado = GeneradorCorreo.correoAleatorio();

        actor.attemptsTo(
                WaitUntil.the(FormularioRegistroPage.BTN_REGISTRAR, isVisible()).forNoMoreThan(10).seconds(),
                Enter.theValue(usuario.getNombre()).into(FormularioRegistroPage.TXT_NOMBRE),
                Enter.theValue(usuario.getApellido()).into(FormularioRegistroPage.TXT_APELLIDO),
                Enter.theValue(usuario.getFechaNacimiento()).into(FormularioRegistroPage.TXT_FECHA_NACIMIENTO),
                SelectFromOptions.byVisibleText(usuario.getPais()).from(FormularioRegistroPage.SLC_PAIS),
                Enter.theValue(usuario.getCodigoPostal()).into(FormularioRegistroPage.TXT_CODIGO_POSTAL),
                Enter.theValue(usuario.getNumero()).into(FormularioRegistroPage.TXT_NUMERO),
                Enter.theValue(usuario.getCalle()).into(FormularioRegistroPage.TXT_CALLE),
                Enter.theValue(usuario.getCiudad()).into(FormularioRegistroPage.TXT_CIUDAD),
                Enter.theValue(usuario.getEstado()).into(FormularioRegistroPage.TXT_ESTADO),
                Enter.theValue(usuario.getTelefono()).into(FormularioRegistroPage.TXT_TELEFONO),
                Enter.theValue(correoGenerado).into(FormularioRegistroPage.TXT_CORREO),
                Enter.theValue(usuario.getClave()).into(FormularioRegistroPage.TXT_CONTRASEÑA),
                Click.on(FormularioRegistroPage.BTN_REGISTRAR)
        );

        actor.remember("CorreoRegistrado", correoGenerado);
        actor.remember("ClaveRegistrada", usuario.getClave());
    }

}
