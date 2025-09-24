//Actividad algoritmos en kotlin
//Presentado por Alejandro Poveda


//Numero primo
fun esPrimo(n: Int): Boolean {
    if (n < 2) return false
    for (i in 2..Math.sqrt(n.toDouble()).toInt()) {
        if (n % i == 0) return false
    }
    return true
}
//Euclides
fun mcd(a: Int, b: Int): Int {
    return if (b == 0) a else mcd(b, a % b)
}
//Factorial
fun factorial(n: Int): Long {
    return if (n <= 1) 1 else n * factorial(n - 1)
}
//DFS
fun dfs(grafo: Map<Int, List<Int>>, inicio: Int): List<Int> {
    val visitados = mutableSetOf<Int>()
    val pila = ArrayDeque<Int>()
    val resultado = mutableListOf<Int>()

    pila.addFirst(inicio)

    while (pila.isNotEmpty()) {
        val nodo = pila.removeFirst()
        if (nodo !in visitados) {
            visitados.add(nodo)
            resultado.add(nodo)
            val vecinos = grafo[nodo] ?: emptyList()
            for (vecino in vecinos.reversed()) {
                if (vecino !in visitados) {
                    pila.addFirst(vecino)
                }
            }
        }
    }
    return resultado
}

fun main() {
    // Probar esPrimo
    val num = 31
    println("$num es primo? ${esPrimo(num)}")

    // Probar MCD
    val a = 56
    val b = 98
    println("MCD de $a y $b es: ${mcd(a, b)}")

    // Probar factorial
    val n = 8
    println("Factorial de $n es: ${factorial(n)}")

    // Probar DFS
    val grafo = mapOf(
        1 to listOf(2, 3),
        2 to listOf(4, 5),
        3 to listOf(6),
        4 to emptyList(),
        5 to listOf(6),
        6 to emptyList()
    )

    println("DFS desde el nodo 1: ${dfs(grafo, 1)}")
}
