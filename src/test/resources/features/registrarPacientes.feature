Feature: Registro de pacientes en PAIWEB
  Como usuario de la aplicación
  Quiero consultar y registrar pacientes
  Para gestionar su información

  Background:
    Given el usuario ha iniciado sesion exitosamente y se encuentra en el módulo de consulta de pacientes


@crearPacienteNuevo
Scenario: Registro de paciente que no existe en el sistema

When el usuario realiza una búsqueda con datos inexistentes
Then el usuario visualiza un mensaje que indica que no hay resultados
When el usuario decide registrar un nuevo paciente
And ingresa la información requerida del paciente en todas las secciones del formulario de registro
Then el sistema registra el paciente exitosamente y muestra un mensaje de confirmación


@CancelarRegistroPacienteInteroperabilidad
Scenario: Registro de paciente con datos provenientes de interoperabilidad

When realiza una búsqueda con un documento existente en las interoperabilidades configuradas
And decide continuar con el registro del paciente
Then el usuario visualiza precargados los datos básicos del paciente en el formulario de registro
When el usuario decide no cotinuar con el registro
Then el sistema no guarda la información
And retorna al modulo de consulta inicial


@crearPacienteSinCamposObligatorios
Scenario: Validación de campos obligatorios en el registro de un paciente
Given el usuario inicia el registro de paciente
When ingresa información incompleta
Then el sistema impide continuar
And muestra mensajes correspondientes indicando los campos obligatorios que faltan

@crearPacienteDatosInvalidos
Scenario Outline: Validación de formato de datos del paciente
Given el usuario inicia el registro de paciente
When ingresa el <valor> inválido en el campo <campo>
Then el sistema muestra el mensaje <mensaje>

Examples:
|valor           | campo             | mensaje                 |
|0*asd@123       | documento         | documento inválido      |
|correonovalido*/| correo            | formato inválido        |
|0000000000      | teléfono          | formato incorrecto      |


@cancelarRegistroPaciente
Scenario: Cancelación del registro de paciente
Given el usuario se encuentra en el proceso de registro
When decide cancelar el proceso
