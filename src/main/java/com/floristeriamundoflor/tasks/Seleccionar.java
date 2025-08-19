package com.floristeriamundoflor.tasks;

import com.floristeriamundoflor.userinterefaces.AgregarProductPage;
import net.serenitybdd.core.steps.Instrumented;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.actions.Click;
import net.serenitybdd.screenplay.waits.WaitUntil;

import static com.floristeriamundoflor.userinterefaces.AgregarProductPage.*;
import static net.serenitybdd.screenplay.matchers.WebElementStateMatchers.isVisible;

public class Seleccionar implements Task {

    @Override
    public <T extends Actor> void performAs(T actor) {
        actor.attemptsTo(
                WaitUntil.the(CATEGORIA_AGRADECIMIENTOS, isVisible()).forNoMoreThan(10).seconds(),
                Click.on(CATEGORIA_AGRADECIMIENTOS)
        );
    }

    public static Seleccionar categoria(String categoria) {
        return Instrumented.instanceOf(Seleccionar.class).withProperties(categoria);
    }

}
