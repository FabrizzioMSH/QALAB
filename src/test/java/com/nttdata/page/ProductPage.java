package com.nttdata.page;

import org.openqa.selenium.By;

public class ProductPage {

    public static By inputCantidad = By.id("quantity_wanted");
    public static By btnAñadirCarrito = By.xpath("//button[@type='submit']");
    public static By popupConfirmacion = By.id("myModalLabel");
    public static By popupPrecioUnitario = By.xpath("//p[@class='product-price']");
    public static By popupCantidad = By.cssSelector("span[class='product-quantity'] strong");
    public static By popupTotal = By.cssSelector("p[class='product-total'] span[class='value']");
    public static By btnFinalizarCompra = By.xpath("//div[@class='cart-content-btn']//a[@class='btn btn-primary']");
}
