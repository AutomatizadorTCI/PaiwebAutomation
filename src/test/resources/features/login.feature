Feature: Login Paiweb
  Como usuario registrado en Paiweb
    Quiero iniciar sesión en la plataforma
    Para acceder a las funcionalidades disponibles para mi Rol

  @loginExitoso
  Scenario: Iniciar sesión con credenciales válidas
    Given El usuario se encuentra en la página de inicio de sesión
    When El usuario ingresa sus credenciales válidas
    Then El usuario debería ser redirigido a la página de inicio de Paiweb


    @loginFallido
    Scenario: Iniciar sesión con credenciales inválidas
        Given El usuario se encuentra en la página de inicio de sesión
        When El usuario ingresa credenciales inválidas
        Then El usuario debería ver un mensaje de error indicando que las credenciales son incorrectas
