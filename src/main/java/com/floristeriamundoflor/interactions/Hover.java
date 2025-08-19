package com.floristeriamundoflor.interactions;

import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Interaction;
import net.serenitybdd.screenplay.Tasks;
import net.serenitybdd.screenplay.abilities.BrowseTheWeb;
import net.serenitybdd.screenplay.targets.Target;
import org.openqa.selenium.interactions.Actions;

public class Hover implements Interaction {

    private final Target target;

    public Hover(Target target) {
        this.target = target;
    }


    @Override
    public <T extends Actor> void performAs(T actor) {
        Actions actions = new Actions(BrowseTheWeb.as(actor).getDriver());
        actions.moveToElement(target.resolveFor(actor)).perform();
    }

    public static Hover over(Target target) {
        return Tasks.instrumented(Hover.class, target);
    }
}
