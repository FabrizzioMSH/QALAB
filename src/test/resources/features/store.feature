#language: es
@testfeature
Característica: Product - Store

  @test
  Esquema del escenario: Validación del Precio de un Producto
  Dado que estoy en la página de la tienda
  Y me logueo con mi usuario "<usuario>" y clave "<clave>"
  Cuando navego a la categoria "<categoria>" y subcategoria "<subcategoria>"
  Y agrego <cantidad> unidades del primer producto al carrito
  Entonces valido en el popup la confirmación del producto agregado
  Y valido en el popup que el monto total sea calculado correctamente
  Cuando finalizo la compra
  Entonces valido el titulo de la pagina del carrito
  Y vuelvo a validar el calculo de precios en el carrito
  Ejemplos:
    | usuario | clave | categoria | subcategoria | cantidad |
    | fabrizzio@salazar.com.pe | Fm%Sh#Rx1703 | Clothes | Men | 2 |
    | testincorrecto@gmail.com | abcdefghi | Clothes | Men | 2 |
    | fabrizzio@salazar.com.pe | Fm%Sh#Rx1703 | Autos | Deportivos | 2 |