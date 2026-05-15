Feature: como usuario de la aplicacion PAIWEB
  Quiero poder descargar los datos maestros de la aplicacion en mi dispositivo
    Para poder tener acceso a ellos sin necesidad de estar conectado a internet
    y Realizar consultar de forma mas rapida


  @DescargaExitosaDatosMaestros
  Scenario: Descarga o sincronizacion de datos maestro
    Given El usuario ha iniciado sesion exitosamente en la aplicacion PAIWEB
    And  El usuario se encuentra en la pantalla de descarga de datos maestros
    When El usuario inicia la descarga o sincronizacion de datos maestros
    Then El sistema al finalizar la descarga muestra un mensaje indicando que la sincronizacion se ha realizado exitosamente


  @ValidarDatosMestrosDescargados

  Scenario: Validar que los datos maestros se hayan descargado correctamente
    Given que el usuario ha realizado la descarga o sincronizacion de datos maestros exitosamente
    When El usuario intenta descargar nuevamente los datos maestros
    Then El usuario visualiza un mensaje indicando que no hay datos pendientes por sincronizar



  @ConsultarDatosMestrosDescargados
    Scenario: Validar que los datos maestros se hayan descargado correctamente
    Given El usuario ha iniciado sesion exitosamente en la aplicacion PAIWEB de modo offline
    And  El usuario se encuentra en la pantalla de descarga de datos maestros
    When se dirige al modulo de consulta de pacientes o registro de pacientes
    Then El usuario puede acceder a los datos maestros descargados sin necesidad de estar conectado a internet