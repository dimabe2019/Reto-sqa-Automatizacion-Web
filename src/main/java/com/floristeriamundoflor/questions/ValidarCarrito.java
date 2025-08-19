package com.floristeriamundoflor.questions;

import net.serenitybdd.core.pages.WebElementFacade;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Question;
import net.serenitybdd.screenplay.targets.Target;
import java.util.List;
import java.util.stream.Collectors;

public class ValidarCarrito {


    public static Question<List<String>> contieneProducto() {
        return new Question<List<String>>() {
            @Override
            public List<String> answeredBy(Actor actor) {
                List<String> productos = Target
                        .the("Nombres de los productos en el carrito")
                        .locatedBy("//div[@class='mcart-border']/ul[@class='cart_list product_list_widget ']/li/div/a[@class='product-name']")

                        .resolveAllFor(actor)
                        .stream()
                        .map(WebElementFacade::getText)
                        .map(String::trim)
                        .collect(Collectors.toList());
                return productos;
            }


        };
    }

    }

