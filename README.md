# 🧪 Serenity BDD Automation Project

Proyecto de automatización de pruebas **E2E (End to End)** utilizando **Serenity BDD**, **Cucumber**,**POM**, **Selenium WebDriver** y **Java**, orientado a validar flujos funcionales de compra en aplicaciones web.

---
## 📌 Heramientas
- **Intellij
- **git

## 📌 Tecnologías utilizadas

- **Java 17**
- **Serenity BDD 4.x**
- **Cucumber (BDD)**
- **Selenium WebDriver**
- **Maven**
- **JUnit**
- **Chrome**
- **Selenium Manager (gestión automática de drivers)**

## 📌 Plugin
- **Ccumber for java**
- **Gherkin**
---

## 🌐 Aplicación bajo prueba

- URL:  http://opencart.abstracta.us/

---


---

## 🧾 Escenario automatizado (E2E)

El proyecto cubre el siguiente flujo:

1. Ingreso Web
2. Agregar productos al carrito
3. Visualizar carrito
4. Completar formulario de compra
5. Finalizar compra
6. Validar mensaje de confirmación

---

## 🧠 Patrón utilizado

- **Page Object Model (POM)**
- **BDD (Behavior Driven Development)**

---

## ⚙️ Configuración (`serenity.properties`)

## **Running Test:**
Ejecución por comando

```
mvn serenity:aggregate verify
```
## 🧾 Reporte
Una vez que se complete la ejecución de los scripts, se generará un informe en la carpeta *target/site/serenity/index.html*. O en la consola en la finalizacion de la ejecucion 
![img.png](img.png)
Creado por: Alexis Alayo
