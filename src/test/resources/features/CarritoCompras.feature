Feature: Carrito de compras

  @test_add
  Scenario: agregar productos a carrito de compras
    Given estoy en la aplicación de SauceLabs
    And valido que carguen correctamente los productos en la galeria
    When selecciono un producto
    And agrego el producto al carrito

