import kotlin.random.Random

fun main() { //Victor Varela Jeremias
    val tabuleiro = Array(10) { Array(10) { "🌊" } }
    val tabuleiro2 =  Array(10) { Array(10) { "🌊" } }
    val letras = listOf("A","B","C","D","E","F","G","H","I","J")

    var i = 0
    while (i < 13) {
        val l = Random.nextInt(10)
        val c = Random.nextInt(10)

        if (tabuleiro[l][c] == "🌊") {
            when {
                i < 10 -> tabuleiro[l][c] = "✈️" //porta aviões
                i < 12 -> tabuleiro[l][c] = "🚤" //rebocador
                i < 13 -> tabuleiro[l][c] = "🛳️" //cruzador
            }
            i++
        }
    }

    fun printTabuleiro(tab: Array<Array<String>>) {
        print("   ")
        for (c in 1..10) print("$c  ")
        println()
        for (r in tab.indices) {
            print("${letras[r]}  ")
            for (c in tab[r].indices) {
                print("${tab[r][c]} ")
            }
            println()
        }
    }

    println("Tabuleiro do inimigo:")
    printTabuleiro(tabuleiro2)

    var pontuaçao = 0
    var porta_aviões = 0
    var rebocador = 0
    var cruzador = 0

    for (i in 1..15) {
        println("\nDigite o local do tiro (ex: a 2): ")
        val controle = readln().trim().split(" ")

        if (controle.size != 2) {
            println("Entrada inválida!")
            continue
        }
        val letra = controle[0].uppercase()
        val l = letras.indexOf(letra)
        val c = controle[1].toInt() - 1

        if (l !in 0..9 || c !in 0..9) {
            println("Coordenadas fora do tabuleiro!")
            continue
        }

        val alvo = tabuleiro[l][c]

        if (alvo != "🌊" && alvo != "\uD83D\uDCA6") {
            val tipo = when (alvo) {
                "✈️" -> {
                    pontuaçao += 5
                    porta_aviões++
                    "Porta-aviões"
                }

                "🚤" -> {
                    pontuaçao += 10
                    rebocador++
                    "Rebocador"
                }

                "🛳️" -> {
                    pontuaçao += 15
                    cruzador++
                    "Cruzador"
                }

                else -> {
                    "Navio"
                }
            }
            println("alvo atingido $tipo abatido! 💥")
            tabuleiro2[l][c] = "\uD83D\uDCA3"
            tabuleiro[l][c] = "\uD83D\uDCA3"
        } else if (alvo == "🌊") {
            tabuleiro2[l][c] = "\uD83D\uDCA6"

            var minDist = 10
            for (r in 0 until 10) {
                for (cc in 0 until 10) {
                    if (tabuleiro[r][cc] in listOf("✈️", "🚤", "🛳️")) {
                        val distl = if (l > r) l - r else r - l
                        val distc = if (c > cc) c - cc else cc - c
                        val dist = distl + distc
                        if (dist < minDist) {
                            minDist = dist
                        }
                    }
                }
            }

            val dica = when {
                minDist == 1 -> "errou, mas está a 1 casa de distância"
                minDist == 2 -> "errou, mas está a 2 casas de distância"
                minDist == 3 -> "errou, mas está a 3 casas de distância"
                else -> "errou por muito"
            }

            println("Água! 🌊 $dica")
        } else {
            println("Você já atirou aqui!")
        }

        println("\nTentativa : ${i + 1} ")
        println("\nTabuleiro atualizado:")
        printTabuleiro(tabuleiro2)


    }
    println("\n\n vc atingiu o limite de tentativas\n\n pontuação: $pontuaçao \n\nporta-aviões atingidos: $porta_aviões\n\nrebocadores atingidos: $rebocador \n\ncruzadores atingidos: $cruzador")

    println("\nTabuleiro com suas tentativas:")
    printTabuleiro(tabuleiro2)

    println("\nTabuleiro com resposta:")
    printTabuleiro(tabuleiro)
}