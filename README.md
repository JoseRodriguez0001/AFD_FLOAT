
# AFD_FLOAT

> Implementación de un autómata finito determinista (AFD) que opera con números de punto flotante

---

## 📋 Tabla de contenido

1. [Descripción](#descripción)
2. [Características](#características)
3. [Estructura del proyecto](#estructura-del-proyecto)
4. [Instalación / compilación](#instalación--compilación)
5. [Uso / Ejemplos](#uso--ejemplos)
6. [Cómo contribuir](#cómo-contribuir)
7. [Licencia](#licencia)
8. [Contacto](#contacto)

---

## Descripción

Este proyecto implementa un **Autómata Finito Determinista (AFD)** capaz de procesar cadenas que contienen **números en representación de punto flotante** (floats). El objetivo es que el AFD reconozca correctamente formatos validos de números flotantes (por ejemplo, con parte entera, decimal, signo, etc.).

Se puede utilizar como base para prácticas de teoría de lenguajes, validación de formatos numéricos, o como componente en sistemas que requieran reconocer literales flotantes.

---

## Características

* Reconocimiento de números flotantes con parte entera y decimal.
* Soporte para signo positivo/negativo (opcional).
* Validación de formatos aceptados (por ejemplo: `123.456`, `0.1`, `-3.14`).
* Estructura modular: separación entre definición del autómata y lógica de verificación.

---

## Estructura del proyecto

```
/
├── src/                # Código fuente en Java
│   ├── …               # Clases que definen estados, transiciones, lógica del AFD  
├── .gitignore  
├── puntoFlotante.iml   # Archivo de configuración del proyecto (IDE)  
```

## Instalación / compilación

Para compilar y ejecutar el proyecto, puedes seguir estos pasos (asumiendo que usas Java y alguna IDE como IntelliJ Idea):

1. Clona el repositorio:

   ```bash
   git clone https://github.com/JoseRodriguez0001/AFD_FLOAT.git
   cd AFD_FLOAT
   ```

2. Abre el proyecto en tu IDE (por ejemplo, IntelliJ, Eclipse) como proyecto Java.

3. Asegúrate de que el JDK esté configurado (versión mínima requerida, por ejemplo Java 8 o superior).

4. Compila el proyecto desde el IDE o usando línea de comandos:

   ```bash
   javac -d bin src/**/*.java
   ```

5. Ejecuta la clase principal (si existe) o alguna clase de prueba:

   ```bash
   java -cp bin <paquete>.Main
   ```

---

## Uso / Ejemplos

Aquí unos ejemplos de cómo debería comportarse el AFD (o cómo usarlo programáticamente):

| Cadena de entrada | ¿Válido?      | Comentarios                        |
| ----------------- | ------------- | ---------------------------------- |
| `123.456`         | Sí            | Entero + punto + decimal           |
| `0.0`             | Sí            | Representación mínima              |
| `-3.14`           |  Sí           |  soporta signo                     |


## Cómo contribuir

¡Las contribuciones son bienvenidas! Si quieres sugerir mejoras, reportar errores, o agregar nuevas funcionalidades:

1. Haz un fork del repositorio.
2. Crea una rama con tu feature: `git checkout -b feature/nombre`.
3. Realiza tus cambios, asegúrate de que todo compile y que tu código esté probado.
4. Haz un *pull request* describiendo qué hiciste.

Algunas ideas de mejoras:

* Manejar constantes especiales (`NaN`, `Infinity`).
* Más validaciones robustas (límites de tamaño, overflow).
* Generar un diagrama visual del autómata.

---

## Licencia

Este proyecto no tiene licencia especificada actualmente en el repositorio.
---

## Contacto

* Autor / mantenedor: **José Rodríguez**
* Repositorio: [https://github.com/JoseRodriguez0001/AFD_FLOAT](https://github.com/JoseRodriguez0001/AFD_FLOAT)
* Si tienes dudas, mejoras o ideas, ¡házmelo saber!

---

