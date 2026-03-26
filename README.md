# 🛒 Ejercicio 1: Lista de Compras del Supermercado

Este proyecto es una aplicación de consola en Java que gestiona una lista de compras. Permite agregar productos evitando duplicados, eliminar artículos, consultar la lista completa y buscar elementos específicos.

## 🚀 Tecnologías Utilizadas
* **Lenguaje:** Java 17
* **Gestor de dependencias y construcción:** Maven
* **Análisis de Código Estático:** SonarQube / SonarLint

## 🛠️ Estructura del Código
El núcleo del proyecto es la clase `ListaCompras`, la cual implementa buenas prácticas de programación:
* Uso de la interfaz `List` para la declaración de colecciones.
* Implementación de la librería `java.util.logging.Logger` en lugar del estándar `System.out.println` para registrar eventos en consola.
* Validaciones de seguridad (prevención de nulos y cadenas vacías).

## 📊 Análisis de Calidad (SonarQube)
El código fue sometido a un análisis estático estricto utilizando un servidor local de SonarQube. Se superó el *Quality Gate* con la máxima calificación (A), asegurando cero *Bugs*, cero *Vulnerabilidades* y cero *Code Smells*.

![Reporte de SonarQube](img/sonarqube-report.png)

## ⚙️ Cómo ejecutar el análisis local
Si deseas reproducir el análisis de SonarQube en tu entorno, ejecuta el siguiente comando en la raíz del proyecto (requiere un servidor SonarQube activo y Maven instalado):

```bash
mvn clean verify org.sonarsource.scanner.maven:sonar-maven-plugin:sonar -Dsonar.projectKey=ListaCompras