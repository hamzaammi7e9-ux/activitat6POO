package practica.grup.estudiants

import java.util.LinkedList
import java.util.Scanner

val sc = Scanner(System.`in`)


fun main() {
    crearGrup()
}

fun crearGrup(){
    val nouGrup = Grup()
    val llistaEstudiants = nouGrup.llistaEstudiants
    println("Introdueix el nom del grup que vols crear")
    nouGrup.setNomGrup(sc.next())
    println("Introdueix el nom del professor que vols afegir al grup")
    nouGrup.setTutor(sc.next())
    println("A continuació afegeix estudiants al grup (enter en blanc per acabar): ")
    afegirEstudiants(llistaEstudiants)
    println("Grup creat!")
    gestionarGrup(nouGrup)
}

fun afegirEstudiants(llistaEstudiants: MutableList<Estudiant>) {
    while(sc.hasNext()) {
        var nouEstudiant = crearEstudiant()
        llistaEstudiants.add(nouEstudiant)
    }
}
fun gestionarGrup(grup : Grup){

    do{
        mostrarMenu()
        var opcio = sc.nextInt()
        when(opcio) {
            1 -> println("El nombre de aprovats al grup es: ${grup.numAprovats()}")
            2 -> {
                for(estudiant in grup.estudiantsAprovats()){
                    println(estudiant.toString())
                }
            }
        }
    }while(opcio in 1..2)
    println("Programa finalitzat.")
}


fun crearEstudiant() : Estudiant{
    val estudiant = Estudiant()
    println("Introdueix el DNI de l'estudiant")
    estudiant.setDniEstudiant(sc.next())
    println("Introdeuix el nom de l'estudiant")
    estudiant.setNomEstudiant(sc.next())
    println("Introdueix el cognom de l'estudiant")
    estudiant.setCognomsEstudiant(sc.next())
    println("Introdueix la nota final de l'estudiant: ")
    estudiant.setNotaFinal(sc.nextDouble())

    return estudiant

}







private fun mostrarMenu() {
    println(
        """
        ----------------- MENU -------------------
        (1) - Veure nombre d'aprovats.
        (2) - Veure tots els estudiants aprovats.
        (0) - Sortir
    """.trimIndent()
    )
}