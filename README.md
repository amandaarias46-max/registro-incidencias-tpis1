# RegistroIncidencias

## Propósito del proyecto

RegistroIncidencias es una aplicación móvil desarrollada en Android Studio utilizando Kotlin y Jetpack Compose. Su objetivo es crear una interfaz para registrar incidencias, ingresar información, seleccionar prioridades y mostrar mensajes de retroalimentación al usuario.

Como parte del desarrollo académico, se han incorporado funcionalidades adicionales, entre ellas la lectura y visualización de los datos del sensor acelerómetro del dispositivo Android.

## Herramientas utilizadas

- **Android Studio:** entorno de desarrollo integrado (IDE).
- **Kotlin:** lenguaje de programación utilizado.
- **Jetpack Compose:** herramienta para construir la interfaz de usuario.
- **Git:** sistema de control de versiones.
- **GitHub:** plataforma para almacenar y administrar el repositorio remoto.
- **Gradle:** herramienta para configurar y compilar el proyecto.
- **Dispositivo Android físico:** utilizado para realizar pruebas de la aplicación.
- **Sensor acelerómetro:** sensor utilizado para obtener información relacionada con el movimiento del dispositivo.

## Estado actual del proyecto

### Implementado

- Configuración inicial del proyecto Android.
- Desarrollo de la interfaz de usuario mediante Jetpack Compose.
- Campo de texto para ingresar el título de una incidencia.
- Campo de texto para ingresar la descripción de una incidencia.
- Administración de los datos ingresados mediante `remember` y `mutableStateOf`.
- Configuración del teclado mediante `KeyboardOptions`.
- Selección de prioridad de la incidencia: Alta, Media y Baja.
- Botón para crear el reporte.
- Mensajes de retroalimentación para el usuario.
- Interacción con los componentes de la interfaz.
- Pruebas de funcionamiento en un dispositivo Android físico.
- Control de versiones mediante Git.
- Publicación de los cambios en el repositorio de GitHub.
- Integración del sensor acelerómetro mediante `SensorManager`.
- Obtención del acelerómetro mediante `Sensor.TYPE_ACCELEROMETER`.
- Implementación de `SensorEventListener` para recibir eventos del sensor.
- Lectura de los valores correspondientes a los ejes X, Y y Z.
- Visualización de los valores del acelerómetro en una tarjeta denominada **Sensor de movimiento**.
- Actualización de los valores del sensor mediante estados de Jetpack Compose.
- Gestión del registro y la liberación del sensor según el ciclo de vida de la pantalla.
- Uso de `DisposableEffect` y un observador del ciclo de vida para administrar la escucha del sensor.
- Incorporación de la dependencia `androidx.lifecycle:lifecycle-runtime-compose:2.8.7`.
- Compilación correcta del proyecto después de integrar el acelerómetro.

### Avance de la Semana 6

Durante esta semana se desarrolló la interfaz inicial de la aplicación RegistroIncidencias.

Se incorporaron los campos de texto para ingresar el título y la descripción de una incidencia. También se utilizaron estados de Jetpack Compose mediante `remember` y `mutableStateOf` para administrar los datos ingresados por el usuario.

Además, se implementó un botón para crear el reporte y mostrar un mensaje de retroalimentación según la interacción realizada.

En esta etapa se establecieron las bases de la interfaz y su comportamiento. Los reportes todavía no se almacenan en una base de datos.

### Avance de la Semana 10

Durante esta semana se realizaron mejoras en la interfaz y en la interacción de la aplicación.

Se incorporó la configuración del teclado para facilitar el ingreso de información, así como la selección de prioridades Alta, Media y Baja. También se mejoró la retroalimentación visual para informar al usuario sobre las acciones realizadas.

Se llevaron a cabo pruebas de funcionamiento en un dispositivo Android físico para verificar la interacción con los campos de texto, la selección de prioridades y el botón para crear reportes.

Los cambios correspondientes se incorporaron al repositorio del proyecto mediante Git y GitHub.

### Avance de la Semana 11

Durante esta semana se amplió la aplicación RegistroIncidencias mediante la integración del sensor acelerómetro del dispositivo Android, utilizando Kotlin y las herramientas proporcionadas por el sistema operativo.

Se incorporó el acceso al servicio `SensorManager` para obtener el sensor mediante `Sensor.TYPE_ACCELEROMETER`. Esto permite recibir información relacionada con el movimiento del dispositivo.

También se implementó `SensorEventListener` para recibir las actualizaciones del sensor y obtener los valores correspondientes a los ejes X, Y y Z. Estos valores se muestran en la interfaz mediante una tarjeta denominada **Sensor de movimiento**.

Para presentar los datos se utilizaron estados de Compose mediante `remember` y `mutableStateOf`, permitiendo actualizar la información visible cuando se reciben nuevos eventos del sensor.

Además, se incorporó `DisposableEffect` junto con un observador del ciclo de vida de la aplicación para registrar y dejar de registrar el sensor según corresponda, evitando mantener la escucha activa innecesariamente cuando la pantalla deja de estar en primer plano.

Se agregó la dependencia `androidx.lifecycle:lifecycle-runtime-compose:2.8.7` para facilitar el uso de las herramientas de ciclo de vida de Jetpack Compose.

Finalmente, se comprobó que la aplicación compila correctamente y que la interfaz muestra los valores del acelerómetro.

**Resultado:** la aplicación cuenta con una interfaz para registrar incidencias y una sección que permite visualizar los datos del acelerómetro. Esta funcionalidad constituye un avance del prototipo y no implica que los reportes se almacenen todavía en una base de datos.


### Avance de la práctica integradora: tablero de diagnóstico del dispositivo

En esta práctica se amplió el proyecto RegistroIncidencias para incorporar una sección denominada **Diagnóstico del dispositivo**, utilizando el acelerómetro de un teléfono Android.

Se realizaron mejoras en la presentación de la información del sensor. Además de mostrar los valores correspondientes a los ejes X, Y y Z, la aplicación presenta el estado del acelerómetro y una interpretación aproximada del movimiento del dispositivo.

Para comprobar la disponibilidad del sensor se utiliza `SensorManager` junto con `Sensor.TYPE_ACCELEROMETER`. Cuando el sensor está disponible, se registran sus eventos mediante `SensorEventListener` y se actualizan los valores en la interfaz utilizando los estados de Jetpack Compose.

También se incorporó una interpretación basada en la magnitud de la aceleración, que permite mostrar mensajes como **“Movimiento detectado”** o **“Teléfono relativamente estable”**. Esta interpretación es orientativa, ya que el acelerómetro también registra el efecto de la gravedad.

Se mejoró el control del ciclo de vida mediante `LifecycleEventObserver`, registrando el sensor cuando la actividad vuelve al estado activo y deteniendo la lectura cuando pasa a pausa. Asimismo, se libera el listener cuando deja de ser necesario.

La interfaz incluye un mensaje informativo cuando el acelerómetro no está disponible o no es posible iniciar su lectura. De esta manera, se mejora la comunicación con el usuario y se contempla la disponibilidad del recurso del dispositivo.

Se realizaron pruebas de ejecución en un dispositivo Android físico para comprobar la visualización de la sección de diagnóstico y observar los cambios en las lecturas al mover el teléfono.

**Resultado:** el proyecto cuenta con una interfaz para registrar incidencias y una sección de diagnóstico que permite consultar las lecturas del acelerómetro y observar una interpretación aproximada del movimiento. Los reportes continúan siendo informativos y todavía no se almacenan en una base de datos.

**Evidencias:** se preparó un documento con capturas de pantalla, explicación técnica, limitaciones y reflexión personal sobre los conocimientos relacionados con los sensores y el ciclo de vida de una actividad Android.


## Cómo abrir el proyecto

1. Abrir Android Studio.
2. Seleccionar la opción para abrir un proyecto existente.
3. Buscar la carpeta del proyecto `RegistroIncidencias`.
4. Seleccionar la carpeta y abrirla.
5. Esperar a que Gradle termine de sincronizar las dependencias.
6. Conectar un dispositivo Android físico o iniciar un emulador.
7. Ejecutar la aplicación mediante el botón **Run** de Android Studio.
8. Comprobar que se muestre la interfaz de registro de incidencias.
9. Verificar que los campos de texto y la selección de prioridades funcionen correctamente.
10. Comprobar que la tarjeta **Sensor de movimiento** muestre los valores X, Y y Z cuando el dispositivo disponga de un acelerómetro compatible.

## Control de versiones

El proyecto utiliza Git para llevar un registro de los cambios realizados durante el desarrollo y GitHub como repositorio remoto.

Los cambios se organizan mediante commits que describen las funcionalidades implementadas.

Durante la Semana 6 se trabajó en la interfaz inicial, los campos de texto, los estados y el botón para crear reportes.

Durante la Semana 10 se realizaron mejoras en la interacción de la interfaz, la configuración del teclado y la selección de prioridades.

Durante la Semana 11 se registraron los cambios relacionados con la integración del acelerómetro mediante el commit `d8f4436`, con el mensaje `Implementa lectura del acelerometro`.

Posteriormente, los cambios se publicaron correctamente en la rama `main` del repositorio remoto mediante el comando `git push origin main`.

## Autor

**Amanda Daniela Arias Reyes**

Proyecto académico — Universidad Tecnológica de El Salvador (UTEC).

