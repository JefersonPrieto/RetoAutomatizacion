package com.qvision.tasks;

import com.qvision.userInterfaces.HomePage;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.Tasks;
import net.serenitybdd.screenplay.actions.Click;
import net.serenitybdd.screenplay.questions.Text;
import net.serenitybdd.screenplay.waits.Wait;
import net.serenitybdd.screenplay.waits.WaitUntil;

import static net.serenitybdd.screenplay.matchers.WebElementStateMatchers.isVisible;
import static org.hamcrest.Matchers.equalTo;
import static org.hamcrest.Matchers.not;

public class ClickCategoria implements Task {

    public static ClickCategoria categoriaHammer() {
        return Tasks.instrumented(ClickCategoria.class);
    }

    @Override
    public <T extends Actor> void performAs(T actor) {
        actor.attemptsTo(
                WaitUntil.the(HomePage.NOMBRE_PRIMER_PRODUCTO, isVisible()).forNoMoreThan(10).seconds(),
                WaitUntil.the(HomePage.SELECT_CATEGORIA, isVisible()).forNoMoreThan(10).seconds()
        );

        String primerProductoAntes = actor.asksFor(Text.of(HomePage.NOMBRE_PRIMER_PRODUCTO));

        actor.attemptsTo(
                Click.on(HomePage.SELECT_CATEGORIA),
                Wait.until(Text.of(HomePage.NOMBRE_PRIMER_PRODUCTO), not(equalTo(primerProductoAntes)))
                        .forNoMoreThan(10).seconds()
        );
    }
}