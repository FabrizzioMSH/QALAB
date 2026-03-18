package com.nttdata.stepsdefinitions;

import com.nttdata.steps.StepsProductStore;
import io.cucumber.java.PendingException;
import io.cucumber.java.es.Cuando;
import io.cucumber.java.es.Dado;
import io.cucumber.java.es.Entonces;
import io.cucumber.java.es.Y;

public class ProductStoreStepsDef {

    StepsProductStore stepsProductStore;
    @Dado("que estoy en la página de la tienda")
    public void queEstoyEnLaPáginaDeLaTienda() {
        stepsProductStore = new StepsProductStore();
        stepsProductStore.queEstoyEnLaPáginaDeLaTienda();
    }

    @Y("me logueo con mi usuario {string} y clave {string}")
    public void meLogueoConMiUsuarioYClave(String usuario, String clave) {
        stepsProductStore.meLogueoConMiUsuarioYClave(usuario, clave);
    }

    @Cuando("navego a la categoria {string} y subcategoria {string}")
    public void navegoALaCategoriaYSubcategoria(String categoria, String subcategoria) {
        stepsProductStore.navegoALaCategoriaYSubcategoria(categoria, subcategoria);
    }

    @Y("agrego {int} unidades del primer producto al carrito")
    public void agregoCantidadUnidadesDelPrimerProductoAlCarrito(int cantidad) {
        stepsProductStore.agregoCantidadUnidadesDelPrimerProductoAlCarrito(cantidad);
    }

    @Entonces("valido en el popup la confirmación del producto agregado")
    public void validoEnElPopupLaConfirmaciónDelProductoAgregado() {
        stepsProductStore.validoEnElPopupLaConfirmaciónDelProductoAgregado();
    }

    @Y("valido en el popup que el monto total sea calculado correctamente")
    public void validoEnElPopupQueElMontoTotalSeaCalculadoCorrectamente() {
        stepsProductStore.validoEnElPopupQueElMontoTotalSeaCalculadoCorrectamente();
    }

    @Cuando("finalizo la compra")
    public void finalizoLaCompra() {
        stepsProductStore.finalizoLaCompra();
    }

    @Entonces("valido el titulo de la pagina del carrito")
    public void validoElTituloDeLaPaginaDelCarrito() {
        stepsProductStore.validoElTituloDeLaPaginaDelCarrito();
    }

    @Y("vuelvo a validar el calculo de precios en el carrito")
    public void vuelvoAValidarElCalculoDePreciosEnElCarrito() {
        stepsProductStore.vuelvoAValidarElCalculoDePreciosEnElCarrito();
    }

}
