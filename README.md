# StarWars App

Una aplicación de Android moderna construida con **Jetpack Compose** que explora el universo de Star Wars. El proyecto demuestra la implementación de arquitecturas robustas (MVVM), inyección de dependencias con Hilt y navegación avanzada en Compose.

## Desarrollador
**David Casasola Vilchez:**(https://github.com/DavidCasasolaVilchez)

## Características

* **Gestión de Personajes:** Visualización de personajes con datos dinámicos.
* **UI Moderna:** Interfaz reactiva construida al 100% con Jetpack Compose.
* **Navegación Fluida:** Sistema de navegación declarativa entre pantallas.
* **Inyección de Dependencias:** Uso de Hilt para una arquitectura desacoplada y escalable.
* **Animaciones:** Integración de Lottie para una experiencia de usuario enriquecida.
* **Arquitectura UDF:** Flujo de datos unidireccional (Unidirectional Data Flow) mediante estados y eventos.

## Stack Tecnológico

La aplicación utiliza las últimas librerías y recomendaciones de Google:

* **UI:** [Jetpack Compose BOM 2024.09.00](https://developer.android.com/jetpack/compose)
* **Gestión de Bases de Datos:** Room
* **Material Design:** Material 3 (v1.4.0)
* **Inyección de Dependencias:** [Dagger Hilt](https://dagger.dev/hilt/) (v2.57.2)
* **Navegación:** [Navigation Compose](https://developer.android.com/jetpack/compose/navigation) (v2.9.6)
* **Ciclo de Vida:** Lifecycle Runtime Compose (v2.7.0) para observación de estados.
* **Animaciones:** [Lottie Compose](https://github.com/airbnb/lottie-android) (v6.7.0)
* **Layouts:** ConstraintLayout Compose (v1.1.1)
* **Lenguaje:** Kotlin con Corrutinas y Flow.

## Arquitectura

El proyecto sigue el patrón **MVVM (Model-View-ViewModel)** adaptado a Compose:

1. **UI Layer:** Componentes `@Composable` que reaccionan a cambios de estado.
2. **State Management:** Clases de estado inmutables para representar la UI y eventos para las acciones del usuario.
3. **ViewModel Layer:** Encargado de la lógica de negocio y de transformar datos en estados observables.
4. **Data Layer:** Repositorios que centralizan el acceso a las fuentes de datos.

## Vista de Ejecución

**Listado de People**
![Listado de People](docs/VistaListadoPersonajes.jpeg)

**Creación de People**
![Creacion de People](docs/VistaCreacionPersonaje.jpeg)

**Edición de People**
![Edicion de People](docs/VistaEdicionPersonaje.jpeg)

## Instalación

### Requisitos Previos

- **Android Studio Ladybug** (o superior)
- **JDK 17** o superior
- **SDK de Android:** API 24 (Android 7.0) como mínimo
- **Git** instalado en tu sistema

### Pasos de Instalación

1. **Clona el repositorio:**

   ```bash
   git clone https://github.com/DavidCasasolaVilchez/StarsWars.git
   ```

2. **Abre el proyecto en Android Studio:**

   - Inicia Android Studio
   - Selecciona `File > Open`
   - Navega hasta la carpeta del proyecto clonado y ábrelo

3. **Sincroniza las dependencias de Gradle:**

   - Android Studio debería sincronizar automáticamente las dependencias
   - Si no lo hace, haz clic en `File > Sync Project with Gradle Files`
   - Espera a que se descarguen todas las dependencias necesarias

4. **Configura un dispositivo:**

   - **Emulador:** Configura un AVD (Android Virtual Device) desde `Tools > Device Manager`
   - **Dispositivo físico:** Habilita las opciones de desarrollador y la depuración USB en tu dispositivo Android

5. **Ejecuta la aplicación:**

   - Haz clic en el botón `Run` o usa el atajo `Shift + F10`
   - Selecciona el dispositivo donde deseas ejecutar la app
   - Espera a que se compile e instale la aplicación

### Solución de Problemas

- **Error de compilación de Gradle:** Asegúrate de tener la versión correcta del JDK (17+)
- **Problemas con Hilt:** Ejecuta `Build > Clean Project` seguido de `Build > Rebuild Project`
- **Dependencias no encontradas:** Verifica tu conexión a Internet y vuelve a sincronizar Gradle

### Configuración Adicional (Opcional)

Si deseas modificar la configuración de la aplicación:

- **Versión del SDK:** Edita `build.gradle.kts` en el módulo `app`
- **API Key (si aplica):** Añade tus claves en el archivo `local.properties`

## Contribuir

Si deseas contribuir al proyecto:

1. Haz un fork del repositorio
2. Crea una rama para tu feature (`git checkout -b feature/nueva-funcionalidad`)
3. Realiza tus cambios y haz commit (`git commit -am 'Añade nueva funcionalidad'`)
4. Sube los cambios a tu fork (`git push origin feature/nueva-funcionalidad`)
5. Abre un Pull Request

