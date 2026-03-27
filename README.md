# Art Space 🎨

**Art Space** es una aplicación de galería de arte moderna para Android, desarrollada con **Jetpack Compose** como parte del curso **Android Basics with Compose**. La aplicación permite a los usuarios explorar una colección de obras maestras, mostrando información detallada de cada una con una interfaz elegante y minimalista.

## ✨ Características

- **Galería Interactiva**: Navegación fluida entre 10 obras de arte diferentes mediante botones de "Anterior" y "Siguiente".
- **Diseño Responsivo**: Interfaz construida íntegramente con Material 3, adaptándose a diferentes tamaños de pantalla.
- **Fondo Dinámico**: El fondo de la aplicación cambia sutilmente para coincidir con la obra que se está visualizando, mejorando la inmersión.
- **Efecto de Marco Real**: Las obras se presentan sobre superficies elevadas (`Surface`) con sombras proyectadas para simular un cuadro en una galería física.
- **Estado Centralizado**: Implementación de *State Hoisting* para una lógica de navegación limpia y mantenible.

## 🛠️ Tech Stack

- **Lenguaje**: [Kotlin](https://kotlinlang.org/)
- **UI Framework**: [Jetpack Compose](https://developer.android.com/jetpack/compose)
- **Diseño**: Material Design 3 (M3)
- **Gestión de Recursos**: Uso de recursos `drawable` para imágenes y `strings.xml` para una fácil localización y mantenimiento del contenido.

## 📐 Arquitectura de Componentes

La aplicación sigue los principios modernos de Compose, dividiéndose en componentes reutilizables:

1. **`PaintingLayout`**: El contenedor principal que gestiona el estado (`paintingId`) y las capas de la interfaz (Fondo + Contenido).
2. **`PaintingHolder`**: Componente encargado de renderizar la obra de arte con su respectivo "marco" y elevación.
3. **`PaintingInfoCard`**: Una tarjeta translúcida que presenta el título de la obra y la información del artista.
4. **`MovementButtons`**: Controladores de navegación con pesos equilibrados para una mejor experiencia táctil.

## 🚀 Cómo ejecutar el proyecto

1. Clona este repositorio.
2. Abre el proyecto en **Android Studio (Ladybug o superior)**.
3. Asegúrate de que los archivos de imagen (`art_1.jpg` a `art_10.jpg`) estén en la carpeta `app/src/main/res/drawable`.
4. Sincroniza el proyecto con Gradle.
5. Ejecuta la aplicación en un emulador o dispositivo físico con Android 8.0+.

---
*Proyecto desarrollado como parte del curso **Android Basics with Compose** de Google, enfocado en el aprendizaje de desarrollo nativo con Kotlin y Jetpack Compose.*
