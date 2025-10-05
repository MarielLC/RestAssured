Feature:Crear orden de mascota en PetStore

  @crearOrderMascota
  Scenario: Crear orden de mascota y validar respuesta
    Given que estoy en la tienda PetStore
    When envío una solicitud POST con id 12 y status "placed"
    Then el codigo de la respuesta del orden es 200
    And el body devuelve id 12 y status "placed"
