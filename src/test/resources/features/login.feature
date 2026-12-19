@login
Feature: Inicio de sesión en CiberEnvíos

  @smoke @regresion
  Scenario: Ingreso exitoso
    Given que Ana abre CiberEnvíos
    When ingresa con el usuario "ana" y la contraseña "Cibertec123"
    Then debería ver el saludo "Hola, Ana Flores"

  @validaciones @regresion
  Scenario Outline: Validación del login - <caso>
    Given que Ana abre CiberEnvíos
    When ingresa con el usuario "<usuario>" y la contraseña "<clave>"
    Then debería ver el mensaje de error "<mensaje>"
    And la app debería seguir en el login

    Examples:
      | caso                 | usuario | clave      | mensaje                      |
      | usuario vacío        |         | Cibertec123 | El usuario es obligatorio    |
      | contraseña vacía     | ana     |            | La contraseña es obligatoria |
      | contraseña incorrecta | ana     | incorrecta | Credenciales inválidas       |