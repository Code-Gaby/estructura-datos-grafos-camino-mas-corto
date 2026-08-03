# Camino Más Corto con el Algoritmo de Dijkstra

Proyecto universitario desarrollado en Java como parte de la asignatura de Estructuras de Datos.

## Descripción

Aplicación gráfica que implementa el algoritmo de Dijkstra para encontrar el camino más corto entre dos nodos de un grafo ponderado.

El programa permite seleccionar un nodo de origen y un nodo de destino mediante una interfaz gráfica desarrollada con Java Swing. Posteriormente calcula el camino mínimo, muestra el recorrido paso a paso junto con el costo acumulado y resalta visualmente el camino encontrado sobre el grafo.

---

## Funcionalidades

- Representación de un grafo ponderado no dirigido.
- Implementación del algoritmo de Dijkstra.
- Selección interactiva del nodo origen y destino.
- Cálculo del camino mínimo entre dos vértices.
- Visualización del recorrido paso a paso.
- Cálculo de la distancia acumulada.
- Resaltado gráfico del camino encontrado.
- Representación de los pesos de cada arista.

---

## Tecnologías utilizadas

- Java
- Java Swing
- Java AWT
- Java Collections Framework

---

## Requisitos

Antes de ejecutar el proyecto asegúrate de tener instalado:

- Java Development Kit (JDK) 8 o superior.
- NetBeans, IntelliJ IDEA, Eclipse o Visual Studio Code con soporte para Java.

---

## Instalación

### Opción 1: Descargar el proyecto

1. Presiona el botón **Code** del repositorio.
2. Selecciona **Download ZIP**.
3. Extrae el contenido del archivo descargado.
4. Abre el proyecto desde tu IDE favorito.

### Opción 2: Clonar el repositorio

```bash
git clone git@github.com:TU_USUARIO/estructuras-datos-proyecto2-camino-mas-corto-dijkstra.git
```

---

## Cómo ejecutar el proyecto

### Desde NetBeans

1. Abrir NetBeans.
2. Seleccionar **File > Open Project**.
3. Buscar la carpeta del proyecto.
4. Seleccionar el proyecto y presionar **Open Project**.
5. Ejecutar el proyecto con **Run Project (F6)** o haciendo clic en el botón **Run**.

### Desde IntelliJ IDEA

1. Abrir IntelliJ IDEA.
2. Seleccionar **Open**.
3. Elegir la carpeta del proyecto.
4. Esperar a que el IDE configure el proyecto.
5. Ejecutar la clase principal `CaminoCorto.java`.

### Desde Visual Studio Code

1. Instalar la extensión **Extension Pack for Java**.
2. Abrir la carpeta del proyecto.
3. Ejecutar la clase principal `CaminoCorto.java`.

### Desde la terminal

Ubícate en la carpeta donde se encuentra el archivo y ejecuta:

```bash
javac CaminoCorto.java
java CaminoCorto
```

---

## Estructura del proyecto

```text
CaminoCorto/
│
├── src/
│   └── com/
│       └── mycompany/
│           └── caminocorto/
│               └── CaminoCorto.java
│
├── nbproject/
├── build.xml
├── manifest.mf
└── README.md
```

> Si el proyecto fue creado con NetBeans, se recomienda conservar la estructura completa del proyecto para facilitar su ejecución.

---

## Conceptos aplicados

- Programación Orientada a Objetos.
- Grafos ponderados.
- Algoritmo de Dijkstra.
- Camino mínimo.
- Cola de prioridad (Priority Queue).
- Listas de adyacencia.
- Java Collections Framework.
- Interfaces gráficas con Java Swing.
- Manejo de eventos.
- Renderizado gráfico.

---

## Posibles mejoras

- Permitir agregar y eliminar nodos desde la interfaz.
- Cargar grafos desde archivos externos.
- Guardar grafos creados por el usuario.
- Mostrar una animación del recorrido del algoritmo.
- Implementar otros algoritmos como Bellman-Ford, Floyd-Warshall o A*.
- Permitir grafos dirigidos además de no dirigidos.

---

## Licencia

Este proyecto fue desarrollado con fines académicos y educativos.

---

## Estado del proyecto

✅ Proyecto académico finalizado.