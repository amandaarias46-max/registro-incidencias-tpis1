# RegistroIncidencias

## Propósito del proyecto

**RegistroIncidencias** es una aplicación cuyo propósito es servir como prototipo para el registro y seguimiento de incidencias.

El proyecto busca proporcionar una base para que los usuarios puedan registrar información relacionada con incidencias de manera organizada, permitiendo que la aplicación evolucione durante el ciclo académico.

## Herramientas utilizadas

* **Android Studio**
* **Kotlin**
* **Jetpack Compose**
* **Git**
* **GitHub**

## Estado actual

### Implementado

* Proyecto Android creado y configurado.
* Interfaz inicial desarrollada utilizando Jetpack Compose.
* Pantalla inicial del prototipo de RegistroIncidencias.
* Título de la pantalla para el registro de incidencias.
* Campo de entrada para capturar el título de la incidencia.
* Campo de entrada para capturar una descripción breve de la incidencia.
* Implementación de estado básico mediante `remember` y `mutableStateOf`.
* Configuración de opciones de teclado mediante `KeyboardOptions`.
* Uso de capitalización de oraciones y acción IME para facilitar la entrada de información.
* Selección de prioridad de la incidencia mediante las opciones **Alta, Media y Baja**.
* Interacción táctil mediante componentes clicables para seleccionar la prioridad.
* Retroalimentación visible al seleccionar una prioridad.
* Botón **Crear reporte** para producir una retroalimentación visible.
* La aplicación responde a la información ingresada por el usuario.
* Aplicación ejecutándose correctamente en un dispositivo físico.
* Proyecto versionado utilizando Git.
* Repositorio remoto creado en GitHub.
* Commits realizados para respaldar los avances del proyecto.
* Proyecto sincronizado correctamente con GitHub mediante `git push`.

### Avance de la Semana 6

Durante esta semana se mejoró la pantalla inicial de **RegistroIncidencias** para que dejara de ser únicamente una interfaz estática y pudiera reaccionar a la entrada básica del usuario.

Se agregaron dos campos de entrada para registrar el **título de la incidencia** y una **descripción breve**.

Para almacenar temporalmente la información ingresada se implementó estado básico utilizando `remember` y `mutableStateOf`.

También se implementó el botón **Crear reporte**, que genera una retroalimentación visible en pantalla utilizando el título ingresado por el usuario.

La información ingresada todavía no se almacena en una base de datos, debido a que esta actividad se enfoca en la implementación de una interfaz con estado básico y una retroalimentación inicial.

### Avance de la Semana 10

Durante esta semana se mejoró la aplicación **RegistroIncidencias** incorporando características relacionadas con el teclado y la interacción mediante pantalla táctil.

En el campo de entrada del título se configuraron opciones de teclado utilizando `KeyboardOptions`, estableciendo una configuración adecuada para la escritura de texto y una acción IME coherente con el flujo de la pantalla.

También se incorporó una selección de prioridad para las incidencias mediante las opciones **Alta, Media y Baja**. Estas opciones permiten al usuario interactuar mediante toque y seleccionar la prioridad correspondiente.

La selección de prioridad modifica el estado de la aplicación y genera una **retroalimentación visible**, permitiendo comprobar qué opción fue seleccionada.

Finalmente, se realizaron pruebas de la aplicación en un **dispositivo físico**, verificando el funcionamiento de la entrada de texto, la interacción táctil, el cambio de prioridad y la generación del reporte.


## Cómo abrir el proyecto

1. Abrir **Android Studio**.
2. Seleccionar **Open**.
3. Ubicar la carpeta del proyecto `RegistroIncidencias`.
4. Seleccionar la carpeta y abrirla.
5. Esperar a que Android Studio sincronice y configure el proyecto.
6. Ejecutar la aplicación utilizando un dispositivo Android o un emulador configurado.

## Control de versiones

El proyecto utiliza **Git** para el control de versiones y **GitHub** como repositorio remoto.

Esto permite mantener un historial de los cambios realizados y conservar una copia remota del proyecto.

Durante la Semana 6 se realizaron commits para respaldar los avances de la implementación de la interfaz con estado y posteriormente se sincronizaron los cambios con el repositorio remoto mediante `git push`.

Durante la Semana 10 se realizaron nuevos cambios relacionados con la configuración del teclado y la incorporación de interacción táctil para la selección de prioridad, los cuales serán respaldados mediante un commit correspondiente a esta semana.

## Autor

**Amanda Daniela Arias Reyes**

Proyecto académico — UTEC
