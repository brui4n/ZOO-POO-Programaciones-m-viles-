package zoo

class Zoologico {
    private val animales = mutableListOf<AccionAnimal>()

    fun agregarAnimal(animal: AccionAnimal) {
        animales.add(animal)
    }

    fun mostrarAnimales() {
        println("\nAnimales en el zoologico: ")
        for (animal in animales) {
            if (animal is Animal) {
                animal.mostrainfo()
                animal.comer()
                animal.hacerSonido()
                println("----")
            }
        }
    }
}