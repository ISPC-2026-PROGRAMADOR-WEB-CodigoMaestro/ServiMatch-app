# 🔧 ServiMatch - El servicio ideal, con la confianza que necesitás

### Código Maestro - Programador de Aplicaciones para Móviles - Segundo Cuatrimestre 2026

---

## 🧾 Descripción del Proyecto

**ServiMatch** es una aplicación móvil desarrollada para facilitar la búsqueda de trabajadores de oficios confiables en la provincia de Córdoba, tales como electricistas, carpinteros, pintores, plomeros, gasistas y otros profesionales independientes.

Actualmente, muchas personas que residen en distintas localidades de Córdoba enfrentan dificultades para encontrar prestadores de servicios responsables, con experiencia y que generen confianza al momento de contratarlos.

En muchos casos, la búsqueda se realiza mediante recomendaciones informales, redes sociales o publicaciones que no siempre ofrecen información suficiente sobre los profesionales.

Frente a esta problemática, **ServiMatch** propone una solución tecnológica que permite conectar usuarios con trabajadores de diferentes oficios dentro de la provincia de Córdoba, facilitando el acceso a información sobre sus especialidades, experiencias laborales y ubicaciones.

La aplicación busca ofrecer una experiencia sencilla, organizada y accesible desde dispositivos Android, contribuyendo a mejorar la búsqueda de servicios y promoviendo oportunidades laborales para los profesionales cordobeses.

---

## 🎯 Objetivo del proyecto

Desarrollar una aplicación móvil que facilite la búsqueda y consulta de profesionales de diferentes oficios en la provincia de Córdoba, mediante una plataforma intuitiva que permita acceder a información actualizada y organizada.

Asimismo, implementar herramientas de administración para gestionar usuarios, oficios y ubicaciones, integrando la aplicación con una API REST y una base de datos remota.

El proyecto también busca mejorar la calidad, seguridad y accesibilidad del software mediante buenas prácticas de desarrollo, pruebas manuales y automatizadas, y mecanismos de protección de la información.

---

## 📱 Funcionalidades de la aplicación

### 🔐 Autenticación de usuarios

- Registro de nuevos usuarios.
- Validación de los campos del formulario de registro.
- Inicio de sesión mediante correo electrónico y contraseña.
- Autenticación mediante JWT.
- Identificación de usuarios según su rol.
- Acceso a diferentes funcionalidades según los permisos correspondientes.
- Gestión y cierre de sesión.

### 👤 Usuario estándar

- Acceso a la pantalla principal.
- Visualización del listado de profesionales disponibles.
- Consulta de los oficios de los profesionales.
- Visualización de la ciudad y provincia de los profesionales.
- Consulta de experiencias laborales.
- Consulta y modificación de los datos del perfil personal.
- Gestión de experiencias laborales propias, cuando corresponda.
- Envío de consultas mediante el formulario de contacto.

### 🛠️ Administrador

El administrador dispone de un panel de gestión que permite administrar los datos del sistema.

**Gestión de usuarios (CRUD):**

- Registrar nuevos usuarios.
- Consultar usuarios existentes.
- Modificar información de usuarios.
- Eliminar usuarios.

**Gestión de oficios (CRUD):**

- Registrar nuevos oficios.
- Consultar los oficios disponibles.
- Actualizar información de oficios.
- Eliminar oficios.

**Gestión de ubicaciones (CRUD):**

- Registrar nuevas ubicaciones.
- Consultar ciudades y provincias.
- Modificar ubicaciones.
- Eliminar ubicaciones.

---

## 🚀 Tecnologías utilizadas

| Tecnología | Función |
|---|---|
| Android Studio | Entorno de desarrollo de la aplicación móvil. |
| Java | Lenguaje de programación. |
| XML | Diseño de interfaces gráficas. |
| Retrofit | Comunicación con la API REST. |
| JSON | Intercambio de información entre aplicación y servidor. |
| Django | Desarrollo del backend. |
| Django REST Framework | Desarrollo de la API REST. |
| MySQL | Gestión de la base de datos. |
| Railway | Alojamiento del backend. |
| JWT | Autenticación de usuarios mediante tokens. |
| Gradle | Gestión de dependencias, compilación y ejecución de pruebas. |
| Git y GitHub | Control de versiones y trabajo colaborativo. |

---

## 🏗️ Arquitectura de la aplicación

La aplicación móvil utiliza una arquitectura cliente-servidor que permite la comunicación entre el dispositivo Android, el backend y la base de datos remota.

1. El usuario interactúa con la aplicación Android.
2. La aplicación realiza solicitudes HTTP mediante Retrofit.
3. La API REST desarrollada con Django procesa las solicitudes.
4. El backend realiza las validaciones y verifica los permisos correspondientes.
5. El backend consulta o modifica la información almacenada en MySQL.
6. La API devuelve respuestas en formato JSON.
7. La aplicación muestra la información correspondiente al usuario.

**Flujo de comunicación:**

Android (Java + XML) ↔ Retrofit ↔ API REST (Django + DRF) ↔ MySQL

La comunicación con el backend desplegado en Railway permite consultar y administrar información de manera remota.

---

## 🔒 Ciberseguridad

La aplicación incorpora mecanismos de seguridad para proteger la información de los usuarios y el acceso a las funcionalidades del sistema.

### Mecanismos de seguridad implementados

- Autenticación mediante JWT.
- Diferenciación de permisos según roles.
- Gestión de sesiones de usuario.
- Validación de tokens JWT y su fecha de expiración.
- Almacenamiento de contraseñas mediante hashing.
- Validación de los datos recibidos por la API REST.
- Protección de endpoints que requieren autenticación.
- Restricción de funcionalidades administrativas para usuarios no autorizados.
- Comunicación con el backend mediante HTTPS.
- Gestión de configuraciones sensibles mediante variables de entorno.
- Registro de eventos de seguridad e intentos de acceso no autorizados mediante logs.

### Pruebas de ciberseguridad

Se diseñaron casos de prueba orientados a verificar los mecanismos de autenticación, autorización, validación de datos y protección de recursos del sistema.

Los resultados y las evidencias se registran en la planilla de casos de prueba y en la documentación correspondiente del proyecto.

---

## 🧪 Testing y aseguramiento de la calidad

Durante el desarrollo de ServiMatch se implementaron pruebas manuales y automatizadas con el objetivo de verificar el correcto funcionamiento de la aplicación, detectar errores y mejorar la calidad del software.

La estrategia de Testing contempla diferentes niveles de prueba, considerando la pirámide de automatización y la importancia de las funcionalidades del sistema.

### Herramientas utilizadas

| Herramienta | Tipo de prueba | Finalidad |
|---|---|---|
| JUnit | Unitaria | Verificar las validaciones y la lógica de negocio. |
| Mockito | Unitaria | Simular dependencias y aislar componentes. |
| MockWebServer | Integración de red | Simular respuestas HTTP y verificar la comunicación mediante Retrofit. |
| Postman | API externa | Validar el funcionamiento de los endpoints del backend. |
| Newman | API externa | Ejecutar la colección de Postman y generar reportes automatizados. |
| Espresso | UI instrumentada | Verificar los flujos críticos de la aplicación. |
| Screen Object | Patrón de diseño | Organizar y reutilizar las interacciones con las pantallas. |
| Accessibility Scanner | Accesibilidad | Identificar problemas de accesibilidad en las interfaces. |
| Accessibility Test Framework | Accesibilidad automatizada | Realizar comprobaciones de accesibilidad durante las pruebas con Espresso. |

---

### 🔹 Pruebas unitarias con JUnit y Mockito

Las pruebas unitarias permiten verificar de manera aislada el comportamiento de los componentes de la aplicación, principalmente las validaciones de formularios y la lógica del inicio de sesión.

**Clases de prueba:**

- `LoginValidatorTest`
- `LoginViewModelTest`
- `RegistroValidatorTest`

Mockito permite simular dependencias para verificar el comportamiento de los componentes sin necesidad de establecer una conexión con el backend real.

### 🔹 Pruebas de integración de red con MockWebServer

Las pruebas de integración de red permiten verificar la comunicación entre Retrofit y la API REST mediante un servidor HTTP simulado.

**Clase de prueba:**

- `ApiServiceMockWebServerTest`

Estas pruebas permiten evaluar:

- Procesamiento de respuestas HTTP exitosas.
- Manejo de códigos de error HTTP.
- Consumo de datos en formato JSON.
- Comportamiento de Retrofit frente a diferentes respuestas del servidor.

### ▶️ Ejecución de pruebas unitarias y de integración de red

Para ejecutar las pruebas automatizadas de JUnit, Mockito y MockWebServer de ServiMatch, se deben seguir los siguientes pasos desde Android Studio.

#### 1. Acceder a la carpeta de pruebas

Desde el panel Project de Android Studio, acceder a la siguiente ubicación:

`app/src/test/java/`

Dentro de esta carpeta se encuentran los paquetes que contienen las pruebas unitarias y de integración de red.

#### 2. Ejecutar las pruebas unitarias con JUnit y Mockito

1. Localizar el paquete `com.ispc.servimatch`.
2. Hacer clic derecho sobre el paquete.
3. Seleccionar la opción **Run 'Tests in com.ispc.servimatch'**.
4. Esperar a que finalice la ejecución de las pruebas.

Las principales clases de prueba son:

- `LoginValidatorTest`
- `LoginViewModelTest`
- `RegistroValidatorTest`

#### 3. Ejecutar las pruebas de integración de red con MockWebServer

1. Localizar el paquete `api`.
2. Hacer clic derecho sobre el paquete.
3. Seleccionar la opción **Run 'Tests in api'**.
4. Esperar a que finalice la ejecución de las pruebas.

Este procedimiento ejecuta las pruebas correspondientes a la clase:

- `ApiServiceMockWebServerTest`

#### 4. Ejecutar todas las pruebas de manera grupal

1. Hacer clic derecho sobre la carpeta `java`, ubicada dentro de `test`.
2. Seleccionar la opción **Run 'Tests in java'**.
3. Esperar a que finalice la ejecución.

Este procedimiento permite ejecutar conjuntamente las pruebas de JUnit, Mockito y MockWebServer.

#### 5. Acceder al reporte de resultados

Una vez finalizada la ejecución mediante Gradle, se genera un reporte HTML en la siguiente ubicación:

```text
app/build/reports/tests/testDebugUnitTest/index.html
```

Para abrir el reporte directamente desde la terminal, ejecutar:

```bash
explorer.exe app/build/reports/tests/testDebugUnitTest/index.html
```

El reporte permite visualizar la cantidad de pruebas ejecutadas, las pruebas exitosas, los fallos detectados, los tiempos de ejecución y el porcentaje de éxito.

Se recomienda ejecutar todas las pruebas de manera grupal para obtener un reporte completo, ya que una nueva ejecución individual puede reemplazar el reporte anterior.

---

### 🔹 Pruebas de API con Postman y Newman

Se implementó una colección de pruebas automatizadas para verificar el funcionamiento de los endpoints de la API REST desarrollada con Django REST Framework.

Las pruebas contemplan:

- Validación de códigos de estado HTTP.
- Validación de campos y tipos de datos.
- Validación del contenido de las respuestas.
- Validación del Content-Type.
- Control de los tiempos de respuesta.
- Pruebas positivas y negativas.
- Operaciones CRUD.
- Autenticación mediante JWT.
- Control de acceso a recursos protegidos.

La colección de Postman y su archivo de entorno se encuentran organizados dentro de la carpeta:

`tests/api/`

Newman permite ejecutar la colección de manera automatizada desde la terminal y generar reportes con los resultados obtenidos.

### ▶️ Ejecución de pruebas de API mediante Newman

Para ejecutar las pruebas automatizadas de la API REST de ServiMatch y generar el reporte HTML, se deben seguir los siguientes pasos desde una terminal (Windows PowerShell).

#### 1. Verificar la instalación de Node.js y npm

```powershell
node --version
npm --version
```

En caso de no tener Node.js instalado, descargarlo desde:

https://nodejs.org/

#### 2. Instalar Newman

```powershell
npm install -g newman
```

#### 3. Instalar el generador de reportes HTML

```powershell
npm install -g newman-reporter-htmlextra
```

#### 4. Verificar la instalación de Newman

```powershell
newman --version
```

#### 5. Acceder a la carpeta de pruebas de API

Desde la carpeta raíz del proyecto, ejecutar:

```powershell
cd tests/api
```

#### 6. Verificar los archivos de la colección y del entorno

```powershell
dir
```

La carpeta debe contener los siguientes archivos:

- `ServiMatch - Pruebas Automatizadas API.postman_collection.json`
- `ServiMatch - Railway.postman_environment.json`

#### 7. Ejecutar la colección de Postman

Reemplazar las credenciales del usuario administrador y del usuario estándar por las correspondientes a las cuentas de prueba proporcionadas por el equipo. Las credenciales están al final del archivo.

```powershell
newman run "ServiMatch - Pruebas Automatizadas API.postman_collection.json" -e "ServiMatch - Railway.postman_environment.json" --env-var "emailLogin=CORREO_ADMIN" --env-var "passwordLogin=CONTRASEÑA_ADMIN" --env-var "emailEstandar=CORREO_ESTANDAR" --env-var "passwordEstandar=CONTRASEÑA_ESTANDAR" -r htmlextra
```

#### 8. Acceder al reporte de resultados

Una vez finalizada la ejecución, Newman generará automáticamente una carpeta denominada `newman`, que contendrá el reporte HTML.

Para abrir dicha carpeta, ejecutar:

```powershell
explorer.exe newman
```

Abrir el archivo HTML generado para visualizar los resultados de las pruebas, las validaciones realizadas, los tiempos de respuesta y los posibles errores detectados.

---

### 🔹 Pruebas de interfaz con Espresso y Screen Objects

Las pruebas instrumentadas permiten verificar la interacción del usuario con los elementos de la interfaz y el funcionamiento de los flujos críticos de la aplicación.

**Flujos automatizados:**

- Inicio de sesión exitoso.
- Registro de un nuevo usuario.
- Envío de una consulta mediante el formulario de contacto.

**Clases de prueba:**

- `LoginTest`
- `RegistroTest`
- `ContactoTest`

**Screen Objects:**

- `LoginScreen`
- `RegistroScreen`
- `DashboardScreen`
- `ContactoScreen`

El patrón Screen Object permite centralizar las interacciones con las pantallas, facilitando la organización, reutilización y mantenimiento de las pruebas automatizadas.

### ▶️ Ejecución de pruebas instrumentadas mediante Espresso

Para ejecutar las pruebas automatizadas de interfaz de usuario de ServiMatch, se debe disponer de un emulador iniciado o un dispositivo Android conectado.

Los siguientes comandos deben ejecutarse desde Git Bash, ubicados en la carpeta raíz del proyecto.

#### 1. Ejecutar todas las pruebas de manera grupal

```bash
./gradlew connectedDebugAndroidTest
```

Este comando ejecuta todas las pruebas instrumentadas del proyecto:

- LoginTest.
- RegistroTest.
- ContactoTest.

#### 2. Ejecutar las pruebas de manera individual

**Prueba de inicio de sesión (LoginTest):**

```bash
./gradlew connectedDebugAndroidTest -Pandroid.testInstrumentationRunnerArguments.class=com.ispc.servimatch.LoginTest
```

**Prueba de registro (RegistroTest):**

```bash
./gradlew connectedDebugAndroidTest -Pandroid.testInstrumentationRunnerArguments.class=com.ispc.servimatch.RegistroTest
```

**Prueba de contacto (ContactoTest):**

```bash
./gradlew connectedDebugAndroidTest -Pandroid.testInstrumentationRunnerArguments.class=com.ispc.servimatch.ContactoTest
```

#### 3. Acceder al reporte de resultados

Una vez finalizada la ejecución, Gradle genera un reporte HTML que normalmente se encuentra en la siguiente ubicación:

```text
app/build/reports/androidTests/connected/debug/index.html
```

Para abrir el reporte directamente desde la terminal, ejecutar:

```bash
explorer.exe app/build/reports/androidTests/connected/debug/index.html
```

El reporte permite visualizar la cantidad de pruebas ejecutadas, las pruebas exitosas, los fallos detectados, los tiempos de ejecución y el porcentaje de éxito.

---

## ♿ Accesibilidad

Durante el desarrollo de ServiMatch se incorporaron criterios de accesibilidad y usabilidad con el objetivo de facilitar la interacción de los usuarios con la aplicación.

Para evaluar la accesibilidad de las interfaces se utilizaron herramientas automáticas y revisiones manuales, tomando como referencia las pautas de accesibilidad de Android y los criterios aplicables de WCAG 2.2.

### Herramientas utilizadas

- **Accessibility Scanner:** permite identificar problemas de accesibilidad en las pantallas de la aplicación.
- **Accessibility Test Framework:** permite realizar comprobaciones automatizadas de accesibilidad durante la ejecución de las pruebas instrumentadas con Espresso.

### Aspectos evaluados

- Etiquetas y descripciones de elementos interactivos.
- Contraste entre textos y fondos.
- Tamaño de las áreas táctiles.
- Legibilidad de los textos.
- Organización de los elementos de la interfaz.
- Identificación de problemas de accesibilidad.

Los problemas detectados se registran mediante GitHub Issues, permitiendo realizar un seguimiento de las incidencias, implementar correcciones y verificar las mejoras realizadas.

---

## 📋 Metodología de trabajo

El desarrollo de ServiMatch se organiza mediante el marco de trabajo Scrum, promoviendo la colaboración, la comunicación y la entrega incremental de funcionalidades.

Para la gestión del proyecto se utilizan las siguientes herramientas y prácticas:

- Product Backlog.
- Sprint Backlog.
- Historias de Usuario y Criterios de Aceptación.
- Sprint Planning.
- Daily Scrum.
- Sprint Review.
- Sprint Retrospective.
- GitHub Issues.
- GitHub Milestones.
- Tablero Kanban.
- Pull Requests.
- Control de versiones mediante Git y GitHub.

El equipo utiliza un esquema de branching basado en GitFlow para organizar el desarrollo de funcionalidades y mantener versiones estables del proyecto.

---

## 📥 Instalación de la aplicación

Para instalar ServiMatch en un dispositivo Android:

1. Acceder al enlace de descarga disponible en la Wiki del repositorio.
2. Descargar el archivo APK disponible.
3. Abrir el archivo desde el dispositivo.
4. Autorizar la instalación desde esa fuente si Android lo solicita.
5. Completar la instalación y abrir ServiMatch.

La aplicación requiere una conexión a Internet para comunicarse con el backend y acceder a la información almacenada en la base de datos remota.

### 👤 Usuarios para probar la aplicación

Para evaluar las funcionalidades de ServiMatch, se dispone de cuentas de prueba correspondientes a los dos roles del sistema.

| Rol | Acceso |
|---|---|
| Estándar | Email: carlos@gmail.com  Contraseña: Carlos1234 |
| Administrador | Email: agustin@servimatch.com  Contraseña: Admin1234 |

---

## 📚 Documentación del proyecto

La documentación del proyecto se organiza mediante la Wiki del repositorio y los documentos correspondientes a cada espacio curricular.

### Proyecto Integrador II

- Documento de especificación de requerimientos IEEE 830.
- Historias de Usuario y Criterios de Aceptación.
- Diagramas y documentación técnica.
- Documentación de las ceremonias Scrum.
- Planificación y seguimiento de los Sprints.

### Testeador de Software

- Plan de pruebas.
- Planilla de casos de prueba.
- Pruebas manuales y automatizadas.
- Evidencias y reportes de ejecución.
- Documentación de accesibilidad.
- Registro y seguimiento de incidencias.

### Ciberseguridad

- Políticas de seguridad.
- Autenticación y autorización.
- Control de acceso según roles.
- Protección de la información.
- Casos de prueba y evidencias de seguridad.

---

## 👥 Integrantes del equipo

| Integrante | Rol |
|---|---|
| Agustin Exequiel Gimenez Benitez | Scrum Master |
| Guadalupe Magali Turri Sánchez | Developer |
| Franco Daniel Gimenez Benitez | Developer |
| Emilce Agustina Torres | Developer |
| Kevin Cristofer Lorea Tannfeld | Developer |
| Fernando Guillermo Cazon | Developer |

---

**ServiMatch - Código Maestro**

Instituto Superior Politécnico Córdoba (ISPC) - 2026

*El servicio ideal, con la confianza que necesitás.*
