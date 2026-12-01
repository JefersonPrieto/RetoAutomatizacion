package com.qvision.questions;

import com.qvision.userInterfaces.IniciarSesionPage;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Question;
import net.serenitybdd.screenplay.questions.Visibility;
import net.serenitybdd.screenplay.questions.page.TheWebPage;

public class InicioSesionInvalid implements Question<Boolean> {
    public static InicioSesionInvalid credencialesInvalidas (){
        return new InicioSesionInvalid();
    }

    @Override
    public Boolean answeredBy(Actor actor) {

        boolean textVisible = actor.asksFor(Visibility.of(IniciarSesionPage.TXT_CREDENCIALES_INVALIDAS));
        boolean pageVisible = actor.asksFor(TheWebPage.currentUrl()).contains("/login");

        return textVisible && pageVisible;
    }

}