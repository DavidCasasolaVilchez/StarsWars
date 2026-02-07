## StarWars App

Una aplicación de Android moderna construida con **Jetpack Compose** que explora el universo de Star Wars. El proyecto demuestra la implementación de arquitecturas robustas (MVVM), inyección de dependencias con Hilt y navegación avanzada en Compose.

## Características

- **Gestión de Personajes:** Visualización de personajes con datos dinámicos.
- **UI Moderna:** Interfaz reactiva construida al 100% con Jetpack Compose.
- **Navegación Fluida:** Sistema de navegación declarativa entre pantallas.
- **Inyección de Dependencias:** Uso de Hilt para una arquitectura desacoplada y escalable.
- **Animaciones:** Integración de Lottie para una experiencia de usuario enriquecida.
- **Arquitectura UDF:** Flujo de datos unidireccional (Unidirectional Data Flow) mediante estados y eventos.

## Stack Tecnológico

La aplicación utiliza las últimas librerías y recomendaciones de Google:

- **UI:** [Jetpack Compose BOM 2024.09.00](https://developer.android.com/jetpack/compose)
- **Gestion de Bases de Datos:** Room 
- **Material Design:** Material 3 (v1.4.0)
- **Inyección de Dependencias:** [Dagger Hilt](https://dagger.dev/hilt/) (v2.57.2)
- **Navegación:** [Navigation Compose](https://developer.android.com/jetpack/compose/navigation) (v2.9.6)
- **Ciclo de Vida:** Lifecycle Runtime Compose (v2.7.0) para observación de estados.
- **Animaciones:** [Lottie Compose](https://github.com/airbnb/lottie-android) (v6.7.0)
- **Layouts:** ConstraintLayout Compose (v1.1.1)
- **Lenguaje:** Kotlin con Corrutinas y Flow.

## Arquitectura

El proyecto sigue el patrón **MVVM (Model-View-ViewModel)** adaptado a Compose:

1.  **UI Layer:** Componentes `@Composable` que reaccionan a cambios de estado.
2.  **State Management:** Clases de estado inmutables para representar la UI y eventos para las acciones del usuario.
3.  **ViewModel Layer:** Encargado de la lógica de negocio y de transformar datos en estados observables.
4.  **Data Layer:** Repositorios que centralizan el acceso a las fuentes de datos.


## Vista de Ejecución

**Listado de People**
![Listado de People](docs/VistaListadoPersonajes.jpeg)

**Creación de People**
![Creacion de People](docs/VistaCreacionPersonaje.jpeg)

**Edición de People**
![Edicion de People](docs/VistaEdicionPersonaje.jpeg)

## Instalación
1.  Asegúrate de tener instalado **Android Studio Ladybug** o superior.
2.  Clona este repositorio:
