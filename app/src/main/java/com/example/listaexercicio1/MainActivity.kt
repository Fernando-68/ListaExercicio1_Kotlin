package com.example.listaexercicio1

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.material3.Text

class MainActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        // Executa os 11 exercícios
        executarTodosExercicios()

        }
    }

// ==========================================
// EXERCÍCIO 1 - VERIFICAR SE O NÚMERO É PAR OU ÍMPAR
// ==========================================

fun exercicio1() {

    val numero = 10

    if (numero % 2 == 0) {
        println("O número $numero é par.")
    } else {
        println("O número $numero é ímpar.")
    }
}


// ==========================================
// EXERCÍCIO 2 - VERIFICAR SE O NÚMERO É POSITIVO, NEGATIVO OU ZERO
// ==========================================

fun exercicio2() {

    val numero = -5

    if (numero > 0) {
        println("O número é positivo.")
    } else if (numero < 0) {
        println("O número é negativo.")
    } else {
        println("O número é zero.")
    }
}


// ==========================================
// EXERCÍCIO 3 - CLASSIFICAR A IDADE
// ==========================================

fun exercicio3() {

    val idade = 20

    when {
        idade < 12 -> println("Criança")
        idade in 12..17 -> println("Adolescente")
        idade in 18..59 -> println("Adulto")
        idade >= 60 -> println("Idoso")
    }
}


// ==========================================
// EXERCÍCIO 4 - EXIBIR A TABUADA DE 1 A 10
// ==========================================

fun exercicio4() {

    val numero = 5

    for (i in 1..10) {
        println("$numero x $i = ${numero * i}")
    }
}


// ==========================================
// EXERCÍCIO 5 - SOMAR TODOS OS NÚMEROS DE UM ARRAY
// ==========================================

fun exercicio5() {

    val numeros = arrayOf(1, 2, 3, 4)

    var soma = 0

    for (numero in numeros) {
        soma += numero
    }

    println("A soma dos números é: $soma")
}


// ==========================================
// EXERCÍCIO 6 - ENCONTRAR O MAIOR NÚMERO DE UM ARRAY
// ==========================================

fun exercicio6() {

    val numeros = arrayOf(5, 8, 2, 10, 3)

    var maior = numeros[0]

    for (numero in numeros) {
        if (numero > maior) {
            maior = numero
        }
    }

    println("O maior número é: $maior")
}


// ==========================================
// EXERCÍCIO 7 - CONTAGEM REGRESSIVA ATÉ ZERO
// ==========================================

fun exercicio7() {

    val numero = 10

    for (i in numero downTo 0) {
        println(i)
    }

    println("Fim da contagem!")
}


// ==========================================
// EXERCÍCIO 8 - SOMAR SOMENTE OS NÚMEROS PARES DE UM ARRAY
// ==========================================

fun exercicio8() {

    val numeros = arrayOf(1, 2, 3, 4)

    var soma = 0

    for (numero in numeros) {
        if (numero % 2 == 0) {
            soma += numero
        }
    }

    println("A soma dos números pares é: $soma")
}


// ==========================================
// EXERCÍCIO 9 - FUNÇÃO QUE RETORNA O DOBRO DE UM NÚMERO
// ==========================================

fun dobro(numero: Int): Int {

    return numero * 2
}

fun exercicio9() {

    val resultado = dobro(5)

    println("O dobro do número é: $resultado")
}


// ==========================================
// EXERCÍCIO 10 - CALCULAR A MÉDIA DE TRÊS NOTAS
// ==========================================

fun calcularMedia(
    nota1: Double,
    nota2: Double,
    nota3: Double
): Double {

    return (nota1 + nota2 + nota3) / 3
}

fun exercicio10() {

    val media = calcularMedia(8.0, 7.0, 9.0)

    println("A média do aluno é: $media")
}


// ==========================================
// EXERCÍCIO 11 - CONVERTER CELSIUS PARA FAHRENHEIT
// ==========================================

fun converterTemperatura(celsius: Double): Double {

    return celsius * 1.8 + 32
}

fun exercicio11() {

    val temperatura = converterTemperatura(25.0)

    println("Temperatura em Fahrenheit: $temperatura °F")
}


// ==========================================
// EXECUTAR TODOS OS EXERCÍCIOS
// ==========================================

fun executarTodosExercicios() {

    println("========== EXERCÍCIO 1 ==========")
    exercicio1()

    println("\n========== EXERCÍCIO 2 ==========")
    exercicio2()

    println("\n========== EXERCÍCIO 3 ==========")
    exercicio3()

    println("\n========== EXERCÍCIO 4 ==========")
    exercicio4()

    println("\n========== EXERCÍCIO 5 ==========")
    exercicio5()

    println("\n========== EXERCÍCIO 6 ==========")
    exercicio6()

    println("\n========== EXERCÍCIO 7 ==========")
    exercicio7()

    println("\n========== EXERCÍCIO 8 ==========")
    exercicio8()

    println("\n========== EXERCÍCIO 9 ==========")
    exercicio9()

    println("\n========== EXERCÍCIO 10 ==========")
    exercicio10()

    println("\n========== EXERCÍCIO 11 ==========")
    exercicio11()
}
