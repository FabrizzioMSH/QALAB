package com.nttdata.steps;

import com.nttdata.page.*;
import org.junit.Assert;
import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.List;

import static com.nttdata.core.DriverManager.getDriver;

public class StepsProductStore {

    WebDriver driver;
    WebDriverWait wait;

    public void queEstoyEnLaPáginaDeLaTienda(){
        driver = getDriver();
        wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        driver.get("https://qalab.bensg.com/store/es/");
        System.out.println("Se ingresó a la web");
    }

    public void meLogueoConMiUsuarioYClave(String usuario, String clave) {
        //Se espera a que cargue la página
        wait.until(ExpectedConditions.visibilityOfElementLocated(MainPage.iniciarSesion));
        driver.findElement(MainPage.iniciarSesion).click();

        //Se espera a que cargue la página para iniciar sesión
        wait.until(ExpectedConditions.visibilityOfElementLocated(LoginPage.userInput));

        //Se escribe el usuario y la contraseña
        driver.findElement(LoginPage.userInput).sendKeys(usuario);
        driver.findElement(LoginPage.passInput).sendKeys(clave);

        //Se hace click para intentar hacer login
        driver.findElement(LoginPage.loginButton).click();
        System.out.println("Se enviaron el usuario y la contraseña");

        //Validación de usuario y contraseña correctos
        List<WebElement> errores = driver.findElements(LoginPage.errorAutenticacion);

        if (!errores.isEmpty()) {
            System.out.println("Se detectó un mensaje de error de autenticación.");

            // Se valida el contenido del error
            String textoError = errores.get(0).getText();
            Assert.assertTrue("El error no contiene el texto esperado", textoError.contains("Error de autenticación"));

            // Se detiene la prueba
            Assert.fail("Prueba terminada: Se validó exitosamente un login fallido");
        } else {
            // Si la lista está vacía, el login fue exitoso.
            System.out.println("No se detectó ningún error");
        }

        System.out.println("Se inició sesión");
    }

    public void navegoALaCategoriaYSubcategoria(String categoria, String subcategoria) {
        MainPage mainPage = new MainPage();
        System.out.println("Se intenta navegar a la Categoría: " + categoria + ", y a la Subcategoría: " + subcategoria);

        //Se arman los localizadores dinámicamente
        By locCategoria = mainPage.obtenerCategoriaDinamica(categoria);
        By locSubcategoria = mainPage.obtenerSubcategoriaDinamica(subcategoria);

        //Navegación y validación a la categoría
        List<WebElement> listaCategorias = driver.findElements(locCategoria);

        if (listaCategorias.isEmpty()) {
            //Si la lista está vacía, entonces la categoría buscada no existe
            Assert.fail("Prueba terminada: La categoría '" + categoria + "' no existe");
        } else {
            //Si existiese, se usa una espera explícita para esperar por la aparición de la categoría
            WebElement elementoCategoria = wait.until(ExpectedConditions.visibilityOfElementLocated(locCategoria));

            //Se hace hover sobre la categoría para desplegar su menú
            Actions actions = new Actions(driver);
            actions.moveToElement(elementoCategoria).perform();
            System.out.println("Se desplegó el menú de la categoría: " + categoria);
        }

        //Navegación y validación a la subcategoría
        List<WebElement> listaSubcategorias = driver.findElements(locSubcategoria);

        if (listaSubcategorias.isEmpty()) {
            Assert.fail("Prueba terminada: La subcategoría '" + subcategoria + "' no existe");
        } else {
            wait.until(ExpectedConditions.elementToBeClickable(locSubcategoria)).click();
            System.out.println("Se hizo click en la subcategoría: " + subcategoria);
        }
    }

    public void agregoCantidadUnidadesDelPrimerProductoAlCarrito(int cantidad) {
        //Se espera a que el primer producto sea visible para hacer click en él
        System.out.println("Se selecciona el primer producto");
        wait.until(ExpectedConditions.elementToBeClickable(SubcategoryPage.primerProducto)).click();

        //Se limpia la cantidad del producto y se reemplaza por la cantidad ingresada
        System.out.println("Se cambia la cantidad default por: " + cantidad);
        WebElement cajaCantidad = wait.until(ExpectedConditions.visibilityOfElementLocated(ProductPage.inputCantidad));
        cajaCantidad.sendKeys(Keys.chord(Keys.CONTROL, "a"), String.valueOf(cantidad));

        //Se añade al carrito
        wait.until(ExpectedConditions.elementToBeClickable(ProductPage.btnAñadirCarrito)).click();

        System.out.println("Se agrega el producto al carrito");
    }

    public void validoEnElPopupLaConfirmaciónDelProductoAgregado() {
        //Se espera a que el popup de confirmación aparezca
        WebElement mensajePopup = wait.until(ExpectedConditions.visibilityOfElementLocated(ProductPage.popupConfirmacion));

        //Se extrae el texto para validarlo
        String textoRecibido = mensajePopup.getText();
        String mensajeEsperado = "Producto añadido correctamente a su carrito de compra";
        Assert.assertTrue(
                "El mensaje de confirmación no apareció o es incorrecto. Texto actual: " + textoRecibido,
                textoRecibido.contains(mensajeEsperado)
        );

        System.out.println("Se validó la confirmación del producto");
    }

    public void validoEnElPopupQueElMontoTotalSeaCalculadoCorrectamente() {
        //Se extraen los valores a validar
        String precioUnitarioText = wait.until(ExpectedConditions.visibilityOfElementLocated(ProductPage.popupPrecioUnitario)).getText();
        String cantidadText = wait.until(ExpectedConditions.visibilityOfElementLocated(ProductPage.popupCantidad)).getText();
        String totalText = wait.until(ExpectedConditions.visibilityOfElementLocated(ProductPage.popupTotal)).getText();

        //Los valores se convierten en datos numéricos
        double precioUnitario = limpiarYParsearPrecio(precioUnitarioText);
        int cantidad = Integer.parseInt(cantidadText.trim());
        double totalMostrado = limpiarYParsearPrecio(totalText);

        //Se calcula el valor esperado
        double totalEsperado = precioUnitario * cantidad;

        System.out.println("Precio unitario: " + precioUnitario);
        System.out.println("Cantidad: " + cantidad);
        System.out.println("Total esperado (calculado): " + totalEsperado);
        System.out.println("Total mostrado en el popup: " + totalMostrado);

        //Se usa un assertion para confirmar que el valor calculado sea el que se muestra en pantalla
        //También se deja un margen de error para evitar problemas con los decimales al multiplicar
        Assert.assertEquals(
                "El monto total no fue calculado correctamente",
                totalEsperado,
                totalMostrado,
                0.01
        );

        System.out.println("Los montos se validaron exitosamente");
    }

    //Metodo usado para eliminar el nombre de la moneda del cálculo
    private double limpiarYParsearPrecio(String textoPrecio) {
        //Reemplaza los datos no numericos por espacio vacíos, y la coma por un punto
        String textoLimpio = textoPrecio.replaceAll("[^0-9,]", "").replace(",", ".");
        return Double.parseDouble(textoLimpio);
    }

    public void finalizoLaCompra() {
        driver.findElement(ProductPage.btnFinalizarCompra).click();
        System.out.println("Se finalizó la compra");
    }

    public void validoElTituloDeLaPaginaDelCarrito() {
        //Se espera a que aparezca el título de la página del carrito
        WebElement tituloPagina = wait.until(ExpectedConditions.visibilityOfElementLocated(CarritoPage.tituloCarrito));

        //Se extrae el texto para validarlo
        String textoRecibido = tituloPagina.getText();
        String mensajeEsperado = "CARRITO";
        Assert.assertTrue(
                "El título del carrito no apareció o es diferente del esperado. Texto actual: " + textoRecibido,
                textoRecibido.contains(mensajeEsperado)
        );
        System.out.println("Se validó el título del carrito");
    }

    public void vuelvoAValidarElCalculoDePreciosEnElCarrito() {
        //Se extraen los valores a validar (el valor en la caja se extrae de manera diferente para no recibir un "")
        String precioUnitarioText = wait.until(ExpectedConditions.visibilityOfElementLocated(CarritoPage.precioUnitario)).getText();
        WebElement cajaCantidad = wait.until(ExpectedConditions.visibilityOfElementLocated(CarritoPage.inputCantidad));
        String cantidadText = cajaCantidad.getAttribute("value");
        String totalText = wait.until(ExpectedConditions.visibilityOfElementLocated(CarritoPage.totalCarrito)).getText();

        //Los valores se convierten en datos numéricos
        double precioUnitario = limpiarYParsearPrecio(precioUnitarioText);
        int cantidad = Integer.parseInt(cantidadText.trim());
        double totalMostrado = limpiarYParsearPrecio(totalText);

        //Se calcula el valor esperado
        double totalEsperado = precioUnitario * cantidad;

        System.out.println("Precio unitario: " + precioUnitario);
        System.out.println("Cantidad: " + cantidad);
        System.out.println("Total esperado (calculado): " + totalEsperado);
        System.out.println("Total mostrado en el carrito: " + totalMostrado);

        //Se usa un assertion para confirmar que el valor calculado sea el que se muestra en pantalla
        //También se deja un margen de error para evitar problemas con los decimales al multiplicar
        Assert.assertEquals(
                "El monto total en el carrito no fue calculado correctamente",
                totalEsperado,
                totalMostrado,
                0.01
        );

        System.out.println("Los montos en el carrito se validaron exitosamente");
    }

}
