class Descuento {

    // Atributo
    var monto: Double = 0.0

    // Método para calcular el descuento
    fun calcularDescuento(): Double {

        return when {
            monto < 1000 -> 0.0
            monto in 1000.0..2999.99 -> monto * 0.10
            else -> monto * 0.20
        }
    }

    // Método para calcular el total a pagar
    fun totalAPagar(): Double {
        return monto - calcularDescuento()
    }
}



class Evaluador {

    // Atributo
    var calificacion: Int = 0

    // Método
    fun resultado(): String {

        return when {
            calificacion < 6 -> "Reprobado"
            calificacion in 6..7 -> "Suficiente"
            calificacion in 8..9 -> "Bueno"
            calificacion == 10 -> "Excelente"
            else -> "Calificación inválida"
        }
    }
}


class Propina {

    // Atributo
    var consumo: Double = 0.0

    // Método
    fun calcularPropina(): Double {

        return when {
            consumo < 500 -> consumo * 0.05
            consumo in 500.0..999.99 -> consumo * 0.10
            else -> consumo * 0.15
        }
    }

    fun totalConPropina(): Double {
        return consumo + calcularPropina()
    }
}
class ValidadorEdad {

    // Atributo
    var edad: Int = 0

    // Método
    fun categoria(): String {

        return when {
            edad < 18 -> "Menor de edad"
            edad in 18..64 -> "Adulto"
            else -> "Adulto mayor"
        }
    }
}
class Comparador {

    // Atributos
    var numero1: Int = 0
    var numero2: Int = 0

    // Método
    fun comparar(): String {

        return when {
            numero1 > numero2 -> "El número 1 es mayor"
            numero2 > numero1 -> "El número 2 es mayor"
            else -> "Son iguales"
        }
    }
}fun main() {
    val compra = Descuento()
    compra.monto = 3200.0

    println(compra.calcularDescuento()) // 640.0
    println(compra.totalAPagar())       // 2560.0



    val eval = Evaluador()
    eval.calificacion =10
    println(eval.resultado()) // Bueno

    val cuenta = Propina()
    cuenta.consumo = 800.0
    println(cuenta.calcularPropina())   // 80.0
    println(cuenta.totalConPropina())   // 880.0



    val persona = ValidadorEdad()
    persona.edad = 70
    println(persona.categoria()) // Adulto mayor

    val comp = Comparador()
    comp.numero1 = 10
    comp.numero2 = 10
    println(comp.comparar()) // Son iguales

}