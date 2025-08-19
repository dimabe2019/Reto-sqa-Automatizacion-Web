👨‍💻 Autor: Diego Martinez - QA Engineer
📅 Proyecto: Automatización Floristería Mundo Flor

# 🌸 Automatización E2E - Floristería Mundo Flor

Este proyecto contiene la automatización de pruebas funcionales sobre la página web [Floristería Mundo Flor](https://www.floristeriamundoflor.com), utilizando **Java, Cucumber, Screenplay y SerenityBDD**.

## 📌 Descripción

El objetivo de esta automatización es validar el flujo de compra en la tienda online, específicamente:

- Navegar a la categoría **"Agradecimientos"**
- Seleccionar dos productos de la categoría
- Agregarlos al carrito de compras
- Validar que ambos productos aparezcan listados en el carrito

## 🛠️ Tecnologías utilizadas

- **Java 11+**
- **Gradle/Maven** (Gestor de dependencias)
- **Cucumber** (Definición de escenarios Gherkin)
- **SerenityBDD** (Generación de reportes y gestión de pruebas)
- **Screenplay Pattern** (Modelo de interacción con la UI)
- **Selenium WebDriver** (Automatización de navegador)

## 📂 Estructura del proyecto

📦 src
┣ 📂 main
┃ ┗ 📂 java
┃ ┗ 📂 com.floristeria.automation
┃ ┣ 📂 tasks
┃ ┣ 📂 userinterfaces
┃ ┣ 📂 interactions
┃ ┗ 📂 questions
┣ 📂 test
┃ ┣ 📂 java
┃ ┃ ┗ 📂 com.floristeria.automation
┃ ┃ ┣ 📂 stepdefinitions
┃ ┃ ┗ 📂 runners
┃ ┗ 📂 resources
┃ ┗ 📂 features
┃ ┗ agregar_productos.feature