# Tarea #1: Análisis de Complejidad Algorítmica y Estructuras de Datos

![Java](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=java&logoColor=white)
![Status](https://img.shields.io/badge/Status-Completado-green?style=for-the-badge)
![University](https://img.shields.io/badge/UPS-Universidad_Politécnica_Salesiana-blue?style=for-the-badge)

Este repositorio contiene la solución a la **Tarea #1 de la Unidad 4** de la asignatura de **Algoritmos y Estructura de Datos**. El proyecto se centra en la medición empírica de la complejidad temporal (Time Complexity) y espacial (Space Complexity) mediante la manipulación de grandes volúmenes de datos y la optimización de algoritmos recursivos.

---

## Tabla de Contenidos

1. [Descripción del Proyecto](#descripción-del-proyecto)
2. [Actividad 1: Matriz y Ordenamiento](#actividad-1-matriz-y-ordenamiento)
3. [Actividad 2: Optimización (Caso Fibonacci)](#actividad-2-optimización-caso-fibonacci)
4. [Análisis de Complejidad (Big O)](#análisis-de-complejidad-big-o)
5. [Instrucciones de Ejecución](#instrucciones-de-ejecución)
6. [Bibliografía](#bibliografía)

---

## Descripción del Proyecto

El objetivo principal es evidenciar la diferencia de rendimiento entre distintos algoritmos al procesar:
1.  **Una matriz de 1000 x 1000 (1 millón de elementos)** generada con números aleatorios.
2.  **Cálculos matemáticos recursivos** (Sucesión de Fibonacci).

Se implementó una solución unificada en **Java** (Consola) que permite ejecutar ambas actividades secuencialmente, comparando tiempos de ejecución en nanosegundos y milisegundos, demostrando por qué algoritmos de orden O(n^2) son inviables para grandes conjuntos de datos frente a opciones O(n log n) o O(n).

---

## Actividad 1: Matriz y Ordenamiento

Se genera una matriz de `1000x1000` poblada con enteros aleatorios entre -50,000 y 50,000. Posteriormente, la matriz se aplana (flatten) a un arreglo unidimensional para aplicar los algoritmos.

### Algoritmos de Búsqueda Implementados
| Algoritmo | Pre-condición | Descripción |
|-----------|---------------|-------------|
| **Secuencial** | Ninguna | Recorre todo el arreglo. Ineficiente para n = 1,000,000. |
| **Binaria** | Datos Ordenados | Divide el espacio de búsqueda a la mitad. Extremadamente rápida. |
| **Interpolación** | Ordenados + Distribución Uniforme | Estima la posición basada en el valor buscado. |

### Algoritmos de Ordenamiento
Dada la magnitud de los datos (1 millón), se priorizaron algoritmos eficientes, aunque se incluyeron algoritmos clásicos para comparación:

*   **Merge Sort:** Algoritmo *Divide y Vencerás*. Estable y garantiza O(n log n).
*   **Shell Sort:** Mejora del Insertion Sort comparando elementos distantes.
*   **Counting Sort:** Algoritmo no comparativo, muy eficiente para rangos de enteros conocidos.
*   **Radix Sort:** Ordena procesando dígitos individuales.
*   **Bubble Sort e Insertion Sort:** Se ejecutan **solo sobre una muestra de 10,000 elementos** para evitar congelar el sistema, ya que su complejidad cuadrática O(n^2) es inviable para el millón de datos completo.

### Fragmentos de Código Relevantes

**Implementación de Merge Sort:**
Este algoritmo divide recursivamente el arreglo en mitades hasta llegar a sub-arreglos de un solo elemento, para luego fusionarlos (merge) ordenadamente.

```java
public static void mergeSort(int[] arr, int l, int r) {
    if (l < r) {
        // Encuentra el punto medio para dividir el array en dos mitades
        int m = l + (r - l) / 2;
        
        // Llamada recursiva para la primera mitad
        mergeSort(arr, l, m);
        // Llamada recursiva para la segunda mitad
        mergeSort(arr, m + 1, r);
        
        // Fusión de las dos mitades ordenadas
        merge(arr, l, m, r);
    }
}
```

**Búsqueda Binaria:**
A diferencia de la búsqueda secuencial que revisa elemento por elemento, la búsqueda binaria descarta la mitad de los datos en cada iteración. Requiere que el arreglo `arr` esté previamente ordenado.

```java
public static int busquedaBinaria(int[] arr, int x) {
    int inicio = 0, fin = arr.length - 1;
    while (inicio <= fin) {
        int medio = inicio + (fin - inicio) / 2;
        
        if (arr[medio] == x) return medio;
        
        if (arr[medio] < x) inicio = medio + 1;
        else fin = medio - 1;
    }
    return -1; // Elemento no encontrado
}
```

---

## Actividad 2: Optimización (Caso Fibonacci)

Se plantea un problema de cálculo de la serie de Fibonacci para simular una carga de procesamiento alta y demostrar la optimización de algoritmos. El usuario puede ingresar el número `n` a calcular.

### 1. Solución Genérica (No Optimizada)
Utiliza recursividad directa.
*   **Complejidad:** O(2^n) (Exponencial).
*   **Problema:** Para calcular `fib(50)`, el sistema realiza cuatrillones de operaciones redundantes.

```java
// Código ineficiente
public static long fibonacciRecursivo(int n) {
    if (n <= 1) return n;
    // Doble llamada recursiva: Causa del crecimiento exponencial
    return fibonacciRecursivo(n - 1) + fibonacciRecursivo(n - 2);
}
```

### 2. Solución Optimizada
Utiliza un enfoque iterativo, almacenando solo los dos últimos valores necesarios.
*   **Complejidad:** O(n) (Lineal).
*   **Mejora:** Reduce el tiempo de ejecución drásticamente (de minutos/años a nanosegundos).

```java
// Código optimizado
public static long fibonacciOptimizado(int n) {
    if (n <= 1) return n;
    long a = 0, b = 1, c;
    for (int i = 2; i <= n; i++) {
        c = a + b; // Calcula el siguiente valor
        a = b;     // Desplaza los valores
        b = c;
    }
    return b;
}
```

---

## Análisis de Complejidad (Big O)

Tabla resumen de los algoritmos utilizados en este proyecto:

| Algoritmo | Mejor Caso | Caso Promedio | Peor Caso | Complejidad Espacial |
| :--- | :---: | :---: | :---: | :---: |
| **Búsqueda Secuencial** | O(1) | O(n) | O(n) | O(1) |
| **Búsqueda Binaria** | O(1) | O(log n) | O(log n) | O(1) |
| **Merge Sort** | O(n log n) | O(n log n) | O(n log n) | O(n) |
| **Shell Sort** | O(n log n) | O(n log^2 n) | O(n log^2 n) | O(1) |
| **Radix Sort** | O(nk) | O(nk) | O(nk) | O(n+k) |
| **Insertion Sort** | O(n) | O(n^2) | O(n^2) | O(1) |
| **Bubble Sort** | O(n) | O(n^2) | O(n^2) | O(1) |
| **Fibonacci Recursivo** | - | O(2^n) | O(2^n) | O(n) (Stack) |
| **Fibonacci Iterativo** | - | O(n) | O(n) | O(1) |

---

## Instrucciones de Ejecución

### Prerrequisitos
*   Java Development Kit (JDK) 8 o superior.
*   Cualquier IDE (IntelliJ IDEA, Eclipse, NetBeans) o terminal.

### Ejecución desde Terminal

1.  **Clonar el repositorio:**
    ```bash
    git clone https://github.com/nohemice/AlgoritmoU4.git

    ```

2.  **Compilar el archivo principal:**
    ```bash
    javac TareaComplejidad.java
    ```

3.  **Ejecutar el programa:**
    ```bash
    java TareaComplejidad
    ```

4.  **Interacción:**
    *   El programa ejecutará automáticamente el análisis de la matriz.
    *   Presione ENTER cuando se le solicite.
    *   Ingrese el número para calcular Fibonacci (ej. 45) y observe la diferencia de tiempos.

---

## Bibliografía

*   **Allen, M.** (2013). *Estructura de datos en Java* (4.a ed.). Pearson.
*   **Cutajar, J.** (2018). *Beginning Java Data Structures and Algorithms*. ProQuest Ebook Central.
*   **Lewis, J., & Chase.** (2006). *Estructura de datos con Java. Diseño de estructuras y algoritmos* (2.a ed.). Pearson.

---
**Autor:** Nohelia Brune - Universidad Politécnica Salesiana - 2026
```