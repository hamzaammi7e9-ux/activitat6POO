package practica.grup.estudiants

import org.intellij.lang.annotations.PrintFormat
import java.util.LinkedList
import java.util.Scanner
import javax.sound.sampled.Port

val sc = Scanner(System.`in`)


fun main() {
    crearGrup()
}

fun crearGrup(){
    val nouGrup = Grup()
    val llistaEstudiants = nouGrup.getLlistaEstudiants()
    println("Introdueix el nom del grup que vols crear")
    nouGrup.setNomGrup(sc.next())
    val tutor = crearTutor()
    nouGrup.setTutor(tutor)
    println("A continuació afegeix estudiants al grup (enter en blanc per acabar): ")
    afegirEstudiants(llistaEstudiants)
    println("Grup creat!")
    gestionarGrup(nouGrup)
}

fun crearTutor() : Professor {
    val tutor: Professor = Professor()
    println("A continuació introdueix les dades del tutor del grup: ")

    println("Nom del tutor:")
    tutor.setNom(sc.next())

    println("Cognoms del tutor:")
    tutor.setCognoms(sc.next())

    println("Formació del tutor:")
    tutor.setFormacio(sc.next())

    return tutor
}

fun afegirEstudiants(llistaEstudiants: MutableList<Estudiant>) {
    var continuar = "s"
    while(continuar == "s") {
        var nouEstudiant = crearEstudiant()
        llistaEstudiants.add(nouEstudiant)
        println("Estudiant afegit correctament.")
        println("Vols afegir-ne un altre? (s/n):")
        continuar = sc.next()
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
    estudiant.setNotaFinalEstudiant(sc.nextDouble())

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