# RegistroIncidencias

## Descripción del proyecto

RegistroIncidencias es una aplicación móvil desarrollada para Android como parte de la asignatura Técnicas de Producción Industrial de Software I.

Su propósito es facilitar el registro, almacenamiento y consulta de incidencias de manera sencilla y organizada.

## Objetivo

Desarrollar una aplicación móvil que permita registrar diferentes incidencias, almacenar su información localmente y facilitar su consulta.

## Tecnologías utilizadas

- Android Studio.
- Kotlin.
- Jetpack Compose.
- Room Database.
- ViewModel.
- Gradle.

## Funcionalidades principales

- Registro de incidencias.
- Ingreso del título de cada incidencia.
- Descripción de los problemas reportados.
- Selección del nivel de prioridad.
- Almacenamiento de información mediante Room.
- Consulta de las incidencias registradas.
- Persistencia local de los datos.

## Estructura del proyecto

- **Incidencia.kt:** Define la estructura de los datos de cada incidencia.
- **IncidenciaDao.kt:** Contiene las operaciones para insertar y consultar registros.
- **AppDatabase.kt:** Configura la base de datos local mediante Room.
- **IncidenciaViewModel.kt:** Administra los datos y estados de la aplicación.
- **IncidenciaViewModelFactory.kt:** Permite crear la instancia del ViewModel.
- **MainActivity.kt:** Contiene la actividad principal y la interfaz de usuario.

## Instrucciones de instalación y ejecución

1. Descargar o clonar el repositorio.
2. Abrir Android Studio.
3. Seleccionar la opción Open.
4. Buscar la carpeta del proyecto RegistroIncidencias.
5. Esperar a que Gradle sincronice las dependencias.
6. Conectar un dispositivo Android o iniciar un emulador.
7. Presionar el botón Run para ejecutar la aplicación.

## Base de datos

La aplicación utiliza Room Database para almacenar localmente las incidencias registradas, permitiendo conservar la información aunque la aplicación se cierre.

## Autora

Amanda Arias

Universidad Tecnológica de El Salvador

Asignatura: Técnicas de Producción Industrial de Software I

Ciclo 02-2026