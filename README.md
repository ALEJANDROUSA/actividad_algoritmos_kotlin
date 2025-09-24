# Actividad Algoritmos en Kotlin

**Presentado por:** Alejandro Poveda  

Este proyecto contiene la implementación de cuatro algoritmos fundamentales en programación utilizando el lenguaje **Kotlin**.  

---

## 🎯 Objetivos de la actividad
- Comprender e implementar algoritmos básicos en Kotlin.  
- Aplicar conceptos de **matemática discreta** y **estructuras de datos** en código.  
- Probar el correcto funcionamiento de los algoritmos mediante ejemplos prácticos.  
- Desarrollar buenas prácticas de programación utilizando funciones modulares.  

---

## ⚙️ Algoritmos implementados

### 1. Verificar si un número es primo
**Función:** `esPrimo(n: Int): Boolean`  
- Determina si un número entero es primo.  
- Recorre desde 2 hasta la raíz cuadrada del número para verificar si tiene divisores.  

✅ **Ejemplo esperado:**  
```text
31 es primo? true
```

---

### 2. Algoritmo de Euclides (Máximo Común Divisor - MCD)
**Función:** `mcd(a: Int, b: Int): Int`  
- Implementado de manera recursiva.  
- Si `b = 0`, el resultado es `a`. De lo contrario, se llama a la función con los parámetros `(b, a % b)`.  

✅ **Ejemplo esperado:**  
```text
MCD de 56 y 98 es: 14
```

---

### 3. Factorial de un número
**Función:** `factorial(n: Int): Long`  
- Implementación recursiva del cálculo del factorial.  
- Caso base: `n <= 1` retorna `1`.  
- Caso recursivo: `n * factorial(n - 1)`.  

✅ **Ejemplo esperado:**  
```text
Factorial de 8 es: 40320
```

---

### 4. DFS (Búsqueda en profundidad)
**Función:** `dfs(grafo: Map<Int, List<Int>>, inicio: Int): List<Int>`  
- Implementación de **DFS (Depth-First Search)** usando una **pila (`ArrayDeque`)**.  
- Recorre los nodos de un grafo de forma LIFO (último en entrar, primero en salir).  
- Los vecinos se agregan en orden inverso para mantener la lógica de pila.  

✅ **Ejemplo esperado:**  
```text
DFS desde el nodo 1: [1, 2, 4, 5, 6, 3]
```

---

## 📌 Resultados esperados al ejecutar `main()`

```text
31 es primo? true
MCD de 56 y 98 es: 14
Factorial de 8 es: 40320
DFS desde el nodo 1: [1, 2, 4, 5, 6, 3]
```

---

## 🚀 Cómo ejecutar
1. Guardar el archivo con el nombre `actividad_algoritmos.kt`.  
2. Compilar y ejecutar en un entorno de Kotlin, por ejemplo:  
   - [Kotlin Playground](https://play.kotlinlang.org/)  
   - IntelliJ IDEA  
   - Visual Studio Code con plugin de Kotlin  
3. Revisar en la consola los resultados de las funciones probadas en `main()`.  

---
