# GymTracker Pro - Mejoras Gemini 

Este proyecto es una aplicación de seguimiento de gimnasio 

---

## 🚀 Evolución del Proyecto

### ✨ ETAPA 2: Experiencia de Usuario (UI/UX Premium)
En esta etapa, transformamos una app funcional en una herramienta profesional con la ayuda de **Gemini** como asesor de diseño.

**Mejoras implementadas:**
- **Rediseño de Cards:** Implementación de tarjetas modernas con elevación sutil y bordes definidos.
- **Jerarquía Visual:** Organización de etiquetas y campos en formularios para una lectura más natural.
- **Sistema de Colores:** Creación de una paleta personalizada con soporte completo para **Modo Oscuro (Dark Mode)**.
- **Chips Dinámicos:** Etiquetas de colores automáticas según el grupo muscular (Pecho, Pierna, Brazo).
- **Consistencia Material 3:** Uso de componentes modernos y espaciados optimizados.
- **Manejo de Migraciones:** Actualización del esquema de base de datos para incluir Series, Repeticiones y Peso.

---

## 🤖 El Prompt de la Etapa 2
Aquí está el prompt base utilizado para elevar el nivel visual del proyecto:

> *"Actúa como un experto en UI/UX de Android. Tengo una aplicación funcional de gimnasio pero 
> el diseño es muy básico. Ayúdame a transformar las pantallas de 'Mis Rutinas' y 'Agregar Rutina' 
> usando Material 3. Quiero que las tarjetas se vean profesionales, con chips de colores dinámicos 
> para los grupos musculares, una jerarquía de texto clara y que el diseño sea totalmente compatible 
> con Modo Oscuro sin que los colores choquen. Prioriza el uso de 'Surface' y colores del tema en 
> lugar de colores fijos."*

---
## ANTES:


## DESPUES:
![img.png](img.png)
![img_1.png](img_1.png)
![img_2.png](img_2.png)
![img_3.png](img_3.png)
## 🛠️ Solución de Problemas Comunes

Si al compilar encuentras errores de **JDK** o **Room**:
1. **Error de jlink:** Se configuró `jvmToolchain(17)` en `build.gradle.kts` para independizar el proyecto de rutas externas de extensiones.
2. **Cierre de la app (Schema Error):** Se habilitó `fallbackToDestructiveMigration()` en `AppDatabase`. Si la app se cierra tras actualizar, **desinstálala y vuélvela a instalar** para limpiar los datos antiguos.

---
*Desarrollado con ❤️ y Android Studio.*
