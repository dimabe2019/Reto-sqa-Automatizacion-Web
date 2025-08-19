package com.floristeriamundoflor.utils;

import net.serenitybdd.screenplay.Performable;
import org.openqa.selenium.JavascriptExecutor;

import static net.serenitybdd.core.Serenity.getDriver;

public class Scroll {

    public void HacerScroll() {
        JavascriptExecutor jse = (JavascriptExecutor) getDriver();
        jse.executeScript("window.scrollBy(0,350)");
    }

}
