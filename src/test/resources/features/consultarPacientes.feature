Feature: Consulta de pacientes en PAIWEB
  Como usuario de la aplicación
  Quiero consultar y registrar pacientes
  Para gestionar su información


  Background:
    Given el usuario ha iniciado sesion exitosamente y ha descargado los datos maaestro en su dispositivo
    And el usuario se encuentra en el módulo de consulta de pacientes

  @consultaBasicaPaciente
  Scenario: Consulta Basica exitosa de paciente por numero de documento
    When el realiza una búsqueda basica con datos válidos de un paciente existente
    Then el sistema muestra los resultados de la búsqueda
    And el usuario puede visualizar el detalle del paciente en secciones desplegables para facilitar la navegación

  @consultaPorDatosPaciente
  Scenario: Consulta Avanzada exitosa de paciente por datos del paciente
    When realiza una búsqueda avanzada con datos válidos de un paciente existente
    Then el sistema muestra los resultados de la búsqueda
    And el usuario puede visualizar el detalle del paciente
    And el usuario puede visualizar el detalle del paciente en secciones desplegables para facilitar la navegación

  @consultaPorDatosMadrePaciente
  Scenario: Consulta Avanzada exitosa de paciente por datos de la madre o cuidador del paciente
    When realiza una búsqueda avanzada con datos de la madre o cuidador de un paciente existente
    Then el sistema muestra los resultados de la búsqueda
    And el usuario puede visualizar el detalle del paciente
    And el usuario puede visualizar el detalle del paciente en secciones desplegables para facilitar la navegación

