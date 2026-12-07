
# UniClub - Actividades Extracurriculares Universitarias

## Descripción

UniClub es una aplicación móvil para Android desarrollada en Kotlin y XML que permite visualizar, agregar y eliminar actividades extracurriculares universitarias.

El proyecto tiene como objetivo implementar un diseño responsivo, adaptable a diferentes tamaños de pantalla y orientaciones, conservando el estado de la aplicación durante los cambios de configuración.

## Funcionalidades

- Visualización de 12 actividades extracurriculares iniciales.
- Registro de nuevas actividades y selección de categorías.
- Eliminación dinámica de actividades.
- Contador automático de actividades disponibles.
- Validación de campos obligatorios.
- Diseño adaptable a orientación vertical y horizontal.
- Conservación de datos durante los cambios de configuración.

## Tecnologías utilizadas

- Android Studio.
- Kotlin.
- XML.
- RecyclerView.
- LinearLayout.
- Material Design.
- Gradle.
- Android SDK 35.

## Estructura del proyecto

- `Actividad.kt`: modelo de datos de las actividades.
- `ActividadAdapter.kt`: adaptador personalizado del RecyclerView.
- `MainActivity.kt`: lógica principal de la aplicación.
- `layout/`: diseño en orientación vertical.
- `layout-land/`: diseño en orientación horizontal.
- `drawable/`: recursos gráficos e iconos.
- `values/`: colores, estilos, textos y dimensiones.
- `values-sw600dp/`: dimensiones adaptativas para pantallas grandes.

## Diseño responsivo

La aplicación utiliza LinearLayout y dos diseños independientes para adaptar la distribución de los componentes:

- **Portrait:** formulario superior y listado inferior.
- **Landscape:** formulario a la izquierda y listado a la derecha.

Se utilizan los archivos `dimens.xml` y `styles.xml` para mantener la consistencia visual en diferentes tamaños de pantalla.

## Manejo de cambios de configuración

Se implementaron los siguientes métodos:

- `onConfigurationChanged()`: permite gestionar los cambios de orientación sin recrear innecesariamente la actividad.
- `onSaveInstanceState()`: permite guardar temporalmente el estado de la lista y los datos ingresados por el usuario.

La aplicación conserva la información durante los cambios de configuración, sin utilizar una base de datos permanente.

## Requisitos

- Android Studio.
- JDK 17.
- Android SDK 35.
- Android 7.0 o superior (API 24).

## Ejecución del proyecto

1. Descargar o clonar el repositorio.
2. Abrir el proyecto en Android Studio.
3. Sincronizar las dependencias de Gradle.
4. Seleccionar un emulador o dispositivo Android.
5. Presionar Run para ejecutar la aplicación.

## Pruebas

El plan de pruebas contempla tres tipos de dispositivos:

- Teléfono inteligente.
- Tableta.
- Dispositivo plegable.

Se verifica la responsividad, los cambios de orientación, la incorporación y eliminación de actividades y la conservación del estado de la aplicación.

## Autora

Camila Cabrera.

Proyecto académico de desarrollo de aplicaciones móviles Android.
