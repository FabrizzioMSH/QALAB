package com.nttdata.page;

import org.openqa.selenium.By;

public class CarritoPage {

    public static By tituloCarrito = By.xpath("//h1[normalize-space()='Carrito']");
    public static By precioUnitario = By.cssSelector("span[class='price']");
    public static By inputCantidad = By.xpath("//input[@name='product-quantity-spin']");
    public static By totalCarrito = By.cssSelector("div[class='cart-summary-line cart-total'] span[class='value']");

}
