Feature:Consultar orden de mascota en PetStore

  @crearOrderMascota @consultarOrderMascota
  Scenario Outline: Consultar orden de mascota y validar respuesta
    Given que estoy en la tienda PetStore
    When envío una solicitud GET con orderId <orderId>
    Then el codigo de la respuesta es <statusCode>
    Examples:
      | orderId         | statusCode |
      | 2               | 200        |
      | 12              | 200        |
      | 13              | 404        |