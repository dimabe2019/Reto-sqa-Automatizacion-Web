package com.floristeriamundoflor.tasks;


import com.floristeriamundoflor.interactions.Hover;
import com.floristeriamundoflor.utils.Scroll;
import net.serenitybdd.core.steps.Instrumented;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.actions.Click;
import net.serenitybdd.screenplay.waits.WaitUntil;

import static com.floristeriamundoflor.userinterefaces.AgregarProductPage.*;
import static net.serenitybdd.screenplay.matchers.WebElementStateMatchers.isVisible;

public class Agregar implements Task {

    private final int numero;

    Scroll scroll = new Scroll();



    public Agregar(int numero) {
        this.numero = numero;
    }

    public static Agregar producto(int numero) {
        return Instrumented.instanceOf(Agregar.class).withProperties(numero);
    }

 /*   private final int numero;

    public Agregar(int numero) {
        this.numero = numero;
    } */

   /* public static Agregar producto(int numero) {
        return new Agregar(numero);
    } */

    @Override
    public <T extends Actor> void performAs(T actor) {

        scroll.HacerScroll();

        switch (numero) {
            case 1 -> {
                actor.attemptsTo(
                        WaitUntil.the(IMAGEN_PRIMER_PROD, isVisible()).forNoMoreThan(5).seconds(),
                        Hover.over(IMAGEN_PRIMER_PROD),
                        WaitUntil.the(PRIMER_PRODUCTO, isVisible()).forNoMoreThan(5).seconds(),
                        Click.on(botonAgregarProducto(numero).resolveFor(actor)),
                        //Click.on(PRIMER_PRODUCTO),
                        WaitUntil.the(BTN_SEGUIR_COMPRANDO, isVisible()).forNoMoreThan(5).seconds(),
                        Click.on(BTN_SEGUIR_COMPRANDO)

                );
            }
            case 2 -> {
                actor.attemptsTo(
                        WaitUntil.the(IMAGEN_SEGUNDO_PROD, isVisible()).forNoMoreThan(5).seconds(),
                        Hover.over(IMAGEN_SEGUNDO_PROD),
                        WaitUntil.the(SEGUNDO_PRODUCTO, isVisible()).forNoMoreThan(5).seconds(),
                        Click.on(botonAgregarProducto(numero).resolveFor(actor)),
                        //Click.on(SEGUNDO_PRODUCTO)
                        Click.on(BTN_SEGUIR_COMPRANDO)
                        );

                        //scroll.HacerScroll();
                        actor.attemptsTo(
                                WaitUntil.the(BTN_CARRO, isVisible()).forNoMoreThan(15).seconds(),
                                Click.on(BTN_CARRO)
                                //WaitUntil.the(BTN_CARRO, isVisible()).forNoMoreThan(15).seconds()
                               // WaitUntil.the(BTN_VER_CARRITO, isVisible()).forNoMoreThan(10).seconds()
                               // Click.on(BTN_VER_CARRITO)
                        );


            }
            default -> {
                System.out.println("No se encontro elemento");
            }
        }

    }


}
