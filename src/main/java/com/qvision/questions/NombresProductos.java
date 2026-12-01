package com.qvision.questions;

import com.qvision.userInterfaces.HomePage;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Question;
import net.serenitybdd.screenplay.questions.Text;

import java.util.List;

public class NombresProductos implements Question<List<String>> {

    public static NombresProductos mostrados() {
        return new NombresProductos();
    }

    @Override
    public List<String> answeredBy(Actor actor) {
        return actor.asksFor(Text.ofEach(HomePage.NOMBRES_PRODUCTOS))
                .stream().map(String::trim).toList();
    }
}