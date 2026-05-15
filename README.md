# 📱 PaiwebAutomation

Framework de automatización de pruebas QA para la aplicación móvil **PAIWEB** usando **Serenity BDD**, **Cucumber** y **Appium**.

---

## 📋 Descripción

**PaiwebAutomation** es un framework robusto y escalable para automatizar pruebas de la aplicación móvil PAIWEB en dispositivos Android. Utiliza el patrón **Screenplay** de Serenity BDD para garantizar tests mantenibles, legibles y reutilizables.

### Características Principales

- ✅ **BDD (Behavior-Driven Development)** con Gherkin/Cucumber
- ✅ **Patrón Screenplay** para mejor mantenibilidad
- ✅ **Appium** para automatización de dispositivos Android
- ✅ **Serenity BDD** para reportes detallados y logs
- ✅ **Gestión de datos** desde CSV para parametrización
- ✅ **Modo offline** (Airplane mode) para pruebas sin conexión
- ✅ **Headless mode** para ejecución en CI/CD
- ✅ **Gestión automática del driver** (apertura y cierre)

---

## 🛠️ Requisitos Previos

### Software Requerido

- **Java 17+** - [Descargar](https://www.oracle.com/java/technologies/downloads/)
- **Android SDK** - Emulador o dispositivo Android 16+
- **Node.js + Appium** - `npm install -g appium`
- **adb (Android Debug Bridge)** - Incluido en Android SDK
- **Gradle 8.14+** - Incluido en el proyecto (wrapper)
- **Git** - Para control de versiones

### Verificar Instalación

```powershell
# Java
java -version

# Android SDK
adb devices

# Appium
appium --version

# Gradle
.\gradlew --version
```

---

## 📦 Instalación

### 1. Clonar el Repositorio

```powershell
git clone https://github.com/AutomatizadorTCI/PaiwebAutomation.git
cd PaiwebAutomation
```

### 2. Configurar Git (Usuario Local)

```powershell
git config --local user.name "AutomatizadorTCI"
git config --local user.email "qa@grupotci.com.co"
```

### 3. Instalar Dependencias

```powershell
# Compilar el proyecto
.\gradlew clean compileJava compileTestJava
```

### 4. Arrancar Servicios Necesarios

```powershell
# Terminal 1: Iniciar Android Emulator
emulator -avd emulator-5554

# Terminal 2: Iniciar Appium con permisos de adb_shell
appium --allow-insecure=adb_shell

# Terminal 3: Verificar conexión
adb devices
```

---

## ⚙️ Configuración

### Serenity.properties

Archivo principal: `Serenity.properties`

```ini
# Driver
webdriver.driver= appium
appium.automationName = UiAutomator2
appium.hub = http://127.0.0.1:4723

# Dispositivo
appium.platformName = Android
appium.platformVersion = '16'
appium.deviceName = emulator-5554
appium.udid = emulator-5554

# Aplicación
appium.appPackage = co.gov.sispropreprod.apppaiweb
appium.appActivity = co.gov.sispropreprod.apppaiweb.MainActivity

# ChromeDriver para WebView
appium.chromedriverExecutable = C:/Users/sandr/OneDrive/Escritorio/APS/Automatizacion/PAIWEB/PaiwebAutomation/drivers/chromedriver.exe

# Permisos y configuración
appium.autoGrantPermissions = true
appium.noReset = true
appium.newCommandTimeout = 120

# Serenity
serenity.take.screenshots = AFTER_EACH_STEP
serenity.logging = VERBOSE
```

### Datos de Prueba (CSV)

Archivo: `src/test/resources/Data/data.csv`

```csv
escenario,numeroDocumento,contrasena
credenciales validas,1121886771,Pruebas123*
credenciales invalidas,9999999999,PasswordInvalida123
usuario admin,1122334455,AdminPassword123*
```

---

## 📂 Estructura del Proyecto

```
PaiwebAutomation/
├── src/
│   ├── main/java/com/paiweb/
│   │   ├── tasks/              # Acciones que realiza el usuario
│   │   ├── userInterfaces/     # Mapeo de elementos UI (Page Objects)
│   │   ├── questions/          # Validaciones y verificaciones
│   │   ├── models/             # Clases de datos (User, JsonBody, etc.)
│   │   ├── interactions/       # Interacciones complejas
│   │   └── utils/              # Utilidades (ReadData, Dictionary, etc.)
│   │
│   └── test/java/com/paiweb/
│       ├── stepDefinitions/    # Pasos Cucumber → Java
│       ├── runners/            # Test runners JUnit
│       ├── setup/              # Configuración y hooks
│       └── resources/
│           ├── features/       # Archivos .feature (Gherkin)
│           └── Data/           # Datos CSV
│
├── drivers/                    # ChromDriver ejecutables
├── gradle/                     # Gradle wrapper
├── build/                      # Compilación y reportes
├── target/                     # Reportes Serenity
├── build.gradle               # Configuración de dependencias
├── Serenity.properties        # Configuración de Serenity/Appium
└── README.md                  # Este archivo
```

---

## 🚀 Ejecutar Pruebas

### Ejecutar Todos los Tests

```powershell
cd "C:\Users\sandr\OneDrive\Escritorio\APS\Automatizacion\PAIWEB\PaiwebAutomation"
.\gradlew clean test --no-daemon
```

### Ejecutar un Runner Específico

```powershell
# Login
.\gradlew -Dtest.single=LoginRunner test --no-daemon

# Datos Maestros
.\gradlew -Dtest.single=DatosMaestroRunner test --no-daemon

# Registro de Pacientes
.\gradlew -Dtest.single=RegistrarPacienteRunner test --no-daemon

# Consulta de Pacientes
.\gradlew -Dtest.single=ConsultarPacientesRunner test --no-daemon
```

### Ejecutar Por Tags

```powershell
# Solo login válido
.\gradlew test --no-daemon -Dtags="@loginValido"

# Solo datos maestros descargados
.\gradlew test --no-daemon -Dtags="@ConsultarDatosMestrosDescargados"

# Múltiples tags
.\gradlew test --no-daemon -Dtags="@loginValido or @loginInvalido"
```

### Ejecutar en Modo Headless

```powershell
# Automáticamente, ya está configurado en Serenity.properties
.\gradlew test --no-daemon
```

---

## 📝 Escenarios de Prueba

### 1. Login (LoginRunner)

- ✅ Login con credenciales válidas
- ❌ Login con credenciales inválidas
- 🔐 Validar sesión existente en otro navegador

**Archivo Feature:** `src/test/resources/features/login.feature`

### 2. Datos Maestros (DatosMaestroRunner)

- 📥 Descarga exitosa de datos maestros
- ✔️ Validación de descarga correcta
- 📱 Consulta offline en modo avión

**Archivo Feature:** `src/test/resources/features/datosMaestros.feature`

### 3. Registro de Pacientes (RegistrarPacienteRunner)

- ➕ Crear paciente nuevo no existente
- 🔗 Registro con datos de interoperabilidad
- ❌ Validación de campos obligatorios
- ⚠️ Validación de formato de datos
- 🚫 Cancelación de registro

**Archivo Feature:** `src/test/resources/features/registrarPacientes.feature`

### 4. Consulta de Pacientes (ConsultarPacientesRunner)

- 🔍 Búsqueda de pacientes existentes
- 📊 Filtrado por criterios
- 📄 Visualización de detalles

**Archivo Feature:** `src/test/resources/features/consultarPacientes.feature`

---

## 🔧 Patrón Screenplay

### Ejemplo de Uso

```java
// En un Step Definition
@When("El usuario ingresa sus credenciales válidas")
public void ingresar_credenciales(Actor actor) {
    actor.attemptsTo(
            IngresarCredenciales.validas(),  // Task
            EsperarResolverCaptcha.por(0)
    );
}

@Then("El usuario debería ser redirigido a la página principal")
public void validar_login(Actor actor) {
    actor.attemptsTo(
            ValidarLogin.exitoso()  // Task (que internamente usa Questions)
    );
}
```

### Componentes

| Componente | Descripción |
|-----------|------------|
| **Tasks** | Acciones que realiza el usuario (IngresarCredenciales, DescargarDatos) |
| **Pages/UI** | Mapeo de elementos (LoginUI, ConsultaUI) |
| **Questions** | Validaciones (ValidarLogin.exitoso()) |
| **Actors** | Usuarios que ejecutan los tests |

---

## 📊 Reportes

Los reportes se generan automáticamente en:

```
target/site/serenity/index.html
```

### Acceder a los Reportes

```powershell
# Abrir en navegador
start target/site/serenity/index.html
```

---

## 🌐 Cambiar Dispositivo/Emulador

En `Serenity.properties`, modifica:

```ini
appium.deviceName = tu-dispositivo
appium.udid = tu-udid
```

Obtén el UDID con:

```powershell
adb devices -l
```

---

## 🐛 Solución de Problemas

### Error: "adb_shell not enabled"

Arranca Appium con:

```powershell
appium --allow-insecure=adb_shell
```

### Error: "Session deleted as the browser has closed"

El hook `@After` debe cerrarse correctamente. Verifica que `Hooks.java` esté en el glue path.

### Error: No se encuentra el elemento

- Aumenta el timeout en `Serenity.properties`: `webdriver.timeouts.fluentwait = 15000`
- Verifica que los XPath/selectors en `UserInterfaces/*.java` sean correctos

### El emulador no conecta

```powershell
# Reinicia adb
adb kill-server
adb start-server
adb devices
```

---

## 📚 Documentación Adicional

- [Serenity BDD Documentation](https://serenity-bdd.info/)
- [Appium Documentation](http://appium.io/)
- [Cucumber Documentation](https://cucumber.io/)
- [Screenplay Pattern](https://serenity-bdd.info/docs/screenplay/)

---

## 🤝 Contribuciones

Las contribuciones son bienvenidas. Para cambios importantes:

1. Fork el proyecto
2. Crea una rama para tu feature (`git checkout -b feature/nueva-funcionalidad`)
3. Commit tus cambios (`git commit -am 'Agregar nueva funcionalidad'`)
4. Push a la rama (`git push origin feature/nueva-funcionalidad`)
5. Abre un Pull Request

---

## 📞 Contacto

- **Equipo:** AutomatizadorTCI
- **Email:** qa@grupotci.com.co
- **GitHub:** [AutomatizadorTCI](https://github.com/AutomatizadorTCI)

---

## 📄 Licencia

Este proyecto está bajo licencia MIT. Ver archivo `LICENSE` para más detalles.

---

## 📅 Última Actualización

- **Fecha:** Mayo 2026
- **Versión:** 1.0.0
- **Estado:** ✅ Activo y en desarrollo

---

### ¿Necesitas Ayuda?

Consulta la [Wiki del Proyecto](https://github.com/AutomatizadorTCI/PaiwebAutomation/wiki) o abre un [issue](https://github.com/AutomatizadorTCI/PaiwebAutomation/issues).
