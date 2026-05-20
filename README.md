# Carga Dinámica de Datos y Localización (Ejercicio 12)

Este proyecto demuestra cómo poblar controles de selección utilizando APIs estándar del sistema, permitiendo crear interfaces internacionales y dinámicas que se adaptan automáticamente al entorno del usuario.

## 🚀 Funcionalidades
* **Carga Automatizada de Datos:** Utiliza `Locale.getISOCountries()` para obtener todos los códigos de países del mundo y cargarlos en el `ComboBox`.
* **Localización Automática (i18n/l10n):** Mediante el uso de `locale.getDisplayCountry()`, la aplicación es **multilingüe por defecto**. Los nombres de los países se renderizarán automáticamente en el idioma configurado en el Sistema Operativo del usuario (ej. "Spain" en inglés, "España" en español o "西班牙" en chino).
* **Validación de Selección:** Implementa una lógica de control que detecta si el usuario intenta enviar el formulario sin haber elegido una opción, mostrando una `Alert` de error.
* **Modelo de Selección:** Utiliza `getSelectionModel().getSelectedItem()` para recuperar de forma precisa el elemento activo en la interfaz.

## 🛠️ Estructura técnica
El código destaca por la integración de lógica de backend en la construcción de la GUI:
* **`java.util.Locale`**: Uso de metadatos del sistema para generar contenido dinámico, lo que reduce errores de escritura y facilita el mantenimiento internacional.
* **Tipado Genérico (`ComboBox<String>`)**: Asegura que el control maneje exclusivamente cadenas de texto, mejorando la robustez del código.
* **Bucle de Población**: Implementa una estructura `for` que itera sobre los códigos ISO y añade los nombres visuales al modelo de ítems del combo.
* **Arquitectura BorderPane**: Mantiene la coherencia visual colocando la lista de selección a la izquierda y las acciones de confirmación en la esquina inferior derecha.