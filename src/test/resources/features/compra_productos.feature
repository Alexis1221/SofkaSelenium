@CompraProducto
Feature: Compra Producto

  Background:
    Given que ingreso a la web

  Scenario Outline: Flujo de compra como invitado
    When agrego el carrito el producto <producto1>
    And agrego el carrito el producto <producto2>
    When visualizo el carrito
    And procedo al checkout como invitado
    And completo el formulario de compra con <ApellidoPat> , <ApellidoMat> y <email>
    And finalizo la compra
    Then debo ver el mensaje de confirmación "Your order has been placed!"

    Examples:
      |producto1|producto2| ApellidoPat | ApellidoMat | email           |
      |MacBook  |iPhone   | Alex        | Alex        | alex@test.com   |
      |MacBook  |iPhone   | Juan        | Perez       | juan@test.com   |