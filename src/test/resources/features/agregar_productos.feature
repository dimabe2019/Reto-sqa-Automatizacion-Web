Feature: Agregar productos de la categoría Agradecimientos al carrito
  Como usuario de la página Floristería Mundo Flor
  Quiero agregar productos de la categoría "Agradecimientos"
  Para validar que se muestran correctamente en el carrito de compras

  Background:
    Given que el usuario navega a la página principal de Floristería Mundo Flor

  @carrito @agradecimientos
  Scenario: Agregar dos productos de la categoría "Agradecimientos" al carrito
    When el usuario selecciona la categoría "Agradecimientos"
    And agrega el primer producto al carrito
    And agrega el segundo producto al carrito
    Then debería ver ambos productos listados en el carrito

