package com.nttdata.page;

import org.openqa.selenium.By;

public class MainPage {

    public static By iniciarSesion = By.xpath("//span[normalize-space()='Iniciar sesión']");

    //Generación dinámica para el localizador de categoría
    public By obtenerCategoriaDinamica(String nombreCategoria) {
        return By.xpath(String.format("//a[contains(., '%s')]", nombreCategoria));
    }

    //Generación dinámica para el localizador de categoría
    public By obtenerSubcategoriaDinamica(String nombreSubcategoria) {
        return By.xpath(String.format("//a[contains(., '%s')]", nombreSubcategoria));
    }

}
