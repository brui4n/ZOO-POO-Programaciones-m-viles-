package zoo

interface AccionAnimal {
    fun comer()
    fun hacerSonido()
}
// Clase padre (Animal)
abstract class Animal (open val nombre: String, open val edad: Int) {
    abstract fun mostrainfo()
}


// Clases hijas:

class Leon(override val nombre: String, override val edad: Int) : Animal(nombre, edad), AccionAnimal {

    override fun mostrainfo() {
        println("Leon -> Nombre: $nombre, Edad: $edad")
    }

    override fun hacerSonido() {
        println("$nombre ruge fuertemente: ¡RAWR!")
    }

    override fun comer(){
        println("$nombre Esta cazando y comiendo carne")
    }
}

class Elefante(
    override val nombre: String,
    override val edad: Int) : Animal(nombre, edad), AccionAnimal{

    override fun mostrainfo() {
        println("Elefante -> Nombre: $nombre, Edad: $edad")
    }

    override fun hacerSonido() {
        println("$nombre trompetea fuertemente: PRUU")
    }

    override fun comer(){
        println("$nombre arranca y come las hojas ")
    }
}
class Mono(
    override val nombre: String,
    override val edad: Int
) : Animal(nombre, edad), AccionAnimal {

    override fun mostrainfo() {
        println("Momo -> Nombre: $nombre, Edad: $edad")
    }

    override fun hacerSonido() {
        println("$nombre grita: ¡Uuuh uuuh aaah!")
    }

    override fun comer(){
        println("$nombre come platanos")
    }
}