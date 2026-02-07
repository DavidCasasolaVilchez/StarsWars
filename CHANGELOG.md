# Changelog

## [1.0.0] - 04/01/2026

### Añadido
- **Arquitectura Base**: Configuración inicial de Hilt para inyección de dependencias.
- **Navegación**: Implementación de `Navigation Compose` con rutas para el listado y creación de personajes.
- **Pantalla de Listado**: Vista principal con `LazyColumn` para mostrar personajes de Star Wars.
- **Pantalla de Creación**: Formulario con validaciones en tiempo real para añadir nuevos personajes.
- **Gestión de Estados**: Implementación de clases `State` y `Events` para manejar la UI de forma reactiva (UDF).
- **Componentes UI**:
    - Uso de `Card` y `Material3` para los ítems de la lista.
    - Integración de diálogos de confirmación (`AlertDialogOK`).
    - Animaciones de carga y errores mediante `Lottie`.
- **Tema Personalizado**: Configuración de `StarWarsTheme` con colores específicos del universo Star Wars (Amarillo Oro, fondos oscuros).

## [2.0.0] - 07/02/2026

### Añadido
- **Gestión de Bases de Datos**: Gestión de los datos a través de bases de datos con room.
- **UI**: Añadir LoadingScreen , NoDataScreen, Drawer y TopAppBar.
- **Permisos y Notificaciones**: Se piden permisos y se utilizan las notificaciones para la confirmación de la creación/edición de personajes.
- **Pantalla de Edición**: Formulario con validaciones en tiempo real para editar personajes.
- **Gestión de Introducción Datos**: Implementación de reglas de negocio.