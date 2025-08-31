package zoo

fun main(){
    val zoologico = Zoologico()
    var opcion: Int

    do {
        println("\n===== MENU DEL ZOOLOGICO =====")
        println("1 --> Agregar leon")
        println("2 --> Agregar elefante")
        println("3 --> Agregar mono")
        println("4 --> Mostrar animales")
        println("5 --> salir")
        print("Elige una opcion: ")

        opcion = readln().toIntOrNull() ?: -1

        when (opcion) {
            1 -> {
                print("Nombre del leon: ")
                val nombre = readln()
                print("Edad del leon: ")
                val edad = readln().toInt()
                zoologico.agregarAnimal(Leon(nombre, edad))
            }

            2 -> {
                print("Nombre del elefante: ")
                val nombre = readln()
                print("Edad del elefante: ")
                val edad = readln().toInt()
                zoologico.agregarAnimal(Elefante(nombre, edad))
            }
            3 -> {
                print("Nombre del mono: ")
                val nombre = readln()
                print("Edad del mono: ")
                val edad = readln().toInt()
                zoologico.agregarAnimal(Mono(nombre, edad))
            }

            4 -> zoologico.mostrarAnimales()
            5 -> println("Saliendo del zoologico...")
            else -> println("Opcion no valida, intenta de nuevo")
        }


    } while (opcion != 5)

}