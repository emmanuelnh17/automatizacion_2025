Feature: Sistema de calificacion de carros
  Como usuario del sitio web
  Quiero poder registrarme y buscar carros
  Para dejar calificaciones

  Background:
    Given que abro el sitio web de carros

  Scenario: Verificar que la pagina principal carga
    Then veo que la pagina cargo correctamente


  Scenario Outline: Registrar multiples usuarios exitosamente
    When hago clic en el enlace de registro
    And lleno el formulario con usuario "<usuario>", clave "<clave>", nombre "<nombre>" y apellido "<apellido>"
    Then veo un mensaje de registro exitoso

    Examples: Usuarios validos
      | usuario          | clave           | nombre         | apellido  |
      | udea2025_25      | Calidad123_     | Emmanuel       | Narvaez   |
      | udea2025_26      | Calidad123_     | Rene           | Higuita   |
      | udea2025_27      | Calidad123_     | James          | Rodriguez |
      | udea2025_28     | Calidad123_     | Nestor         | Lorenzo   |


  Scenario: Intentar registrar un usuario que ya existe
    When hago clic en el enlace de registro
    And lleno el formulario de registro
      | usuario          | clave       | nombre   | apellido |
      | calidadudea9999  | Calidad123_ | Emmanuel | Narvaez  |
    Then veo un mensaje de error de usuario ya existe

  Scenario: Iniciar sesion con credenciales validas
    When ingreso mis credenciales
      | usuario          | clave       |
      | calidadudea9999  | Calidad123_ |
    Then veo que estoy autenticado

  Scenario: Buscar un modelo de carro especifico
    When ingreso mis credenciales
      | usuario          | clave       |
      | calidadudea9999  | Calidad123_ |
    And busco carros de la marca "Lamborghini"
    And selecciono el modelo "Diablo"
    Then veo los detalles del carro

  Scenario: Votar y comentar en un carro
    When ingreso mis credenciales
      | usuario          | clave       |
      | udea2025_25      | Calidad123_ |
    And busco carros de la marca "Lamborghini"
    And selecciono el modelo "Diablo"
    And dejo un comentario "Calidad UdeA Lunes Exposicion "
    Then veo el mensaje de agradecimiento por votar
    And veo mi comentario publicado
