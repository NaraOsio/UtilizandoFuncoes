
fun calcularMedia(numeros: List<Double>): Double {
    return if (numeros.isEmpty()) 0.0 else numeros.sum() / numeros.size
}

fun filtrarPares(numeros: List<Int>): List<Int> {
    return numeros.filter { it % 2 == 0 }
}

fun removerDuplicados(numeros: List<Int>): List<Int> {
    return numeros.distinct()
}

fun encontrarUltimoImpar(numeros: List<Int>): Int? {
    return numeros.lastOrNull { it % 2 != 0 }
}

fun converterParaMaiusculas(lista: List<String>): List<String> {
    return lista.map { it.uppercase() }
}

fun String.paraMaiusculas(): String {
    return this.uppercase()
}

fun Number.formatarMoeda(): String {
    return "R$ ${"%.2f".format(this.toDouble())}"
}

fun main() {
    println("Resultado")

    val listaNums = listOf(10.0, 20.0, 30.0)
    val listaInts = listOf(1, 2, 2, 3, 5, 5, 6, 7)
    val listaTextos = listOf("kotlin", "java", "intelij")

    println(" Média: ${calcularMedia(listaNums)}")
    println(" Pares: ${filtrarPares(listaInts)}")
    println(" Sem duplicados: ${removerDuplicados(listaInts)}")
    println(" Último ímpar: ${encontrarUltimoImpar(listaInts)}")
    println(" Lista Maiúscula: ${converterParaMaiusculas(listaTextos)}")
    println(" Extensão String: ${"teste".paraMaiusculas()}")
    println(" Extensão Moeda: ${150.formatarMoeda()}")
}