package com.floristeriamundoflor.userinterefaces;

import net.serenitybdd.screenplay.targets.Target;
import org.openqa.selenium.By;

public class AgregarProductPage {

    public static final Target CATEGORIA_AGRADECIMIENTOS = Target.the("Categoria agradecimientos")
            .located(By.xpath("//a[contains(text(),'Agradecimientos')]"));

    public static final Target PRIMER_PRODUCTO = Target.the("primer producto categoria agradecimientos")
            .located(By.xpath("//span[contains(text(),'Añadir al carrito')]/ancestor::a[@data-product_id='4079']"));
    //span[contains(text(),'Añadir al carrito')]/ancestor::a[@data-product_id='4079']

    public static Target botonAgregarProducto(int idProducto) {
        return Target.the("Boton Añadir al carrito del producto " + idProducto)
                .located(By.xpath("(//span[contains(text(),'Añadir al carrito')])["+idProducto+"]"));
    }

    public static final Target IMAGEN_PRIMER_PROD = Target.the("Imagen del primer producto")
            .located(By.xpath("//img[@src='https://www.floristeriamundoflor.com/wp-content/uploads/2019/02/ancheta_frutas-427x546.jpg']"));

    public static final Target IMAGEN_SEGUNDO_PROD = Target.the("Imagen del segundo producto")
            .located(By.xpath("//img[@src='https://www.floristeriamundoflor.com/wp-content/uploads/2019/02/95-427x546.jpg']"));

    public static final Target BTN_SEGUIR_COMPRANDO = Target.the("Boton para seguir comprando")
            .located(By.xpath("//a[contains(text(),'Seguir comprando')]"));


    public static final Target SEGUNDO_PRODUCTO = Target.the("segundo producto categoria agradecimientos")
            .located(By.xpath("//span[contains(text(),'Añadir al carrito')]/ancestor::a[@data-product_id='4065']"));

    public static final Target BTN_CARRO = Target.the("Boton para poder previsualizar los productos en el carrito de compra")
            .located(By.cssSelector("#cart > a > span.sub-title"));

    public static final Target BTN_VER_CARRITO = Target.the("Boton para visulizar en el carrito con los productos")
            .located(By.xpath("(//*[@id='cart']/div/div/div/div/div/p[2]/a[1]"));


}
