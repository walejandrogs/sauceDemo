# language: es
Característica: Flujo de compra completo en SauceDemo

  Escenario: Loguearse, filtrar productos por precio, realizar la compra y verificar la orden con exito
    Dado que el usuario se encuentra logueado en la pagina de SauceDemo
    Cuando filtra los productos por precio de menor a mayor, agrega los productos mas economicos al carrito
    Y se dirige al carrito para iniciar el checkout
    Y completa el formulario de información
    Y continua a la pagina de revisión general
    Entonces debería ver que los productos agregados están presentes en el resumen
    Cuando finaliza la compra
    Entonces debería ver el mensaje de confirmación