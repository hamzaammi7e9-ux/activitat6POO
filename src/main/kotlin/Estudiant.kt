package practica.grup.estudiants

class Estudiant {
    private var dni: String = "5582013F"
    private var nom: String = "Anonim"
    private var cognoms: String = "Anonimez"
    private var notaFinal : Double = 0.0

    constructor()

    constructor(nom: String, cognoms: String) : this() {
        this.nom = nom
        this.cognoms = cognoms
    }

    constructor(nom: String, cognoms: String, notaFinal : Double) : this() {
        this.nom = nom
        this.cognoms = cognoms
        this.notaFinal = notaFinal
    }

    fun getDniEstudiant(): String{
        return dni
    }

    fun setDniEstudiant(dni: String){
        this.dni =  dni
    }

    fun getNomEstudiant(): String {
        return nom
    }

    fun setNomEstudiant(nom : String) {
        this.nom = nom
    }

    fun getCognomsEstudiant(): String {
        return cognoms
    }

    fun setCognomsEstudiant(cognoms: String) {
        this.cognoms = cognoms
    }

    fun getNotaFinalEstudiant() : Double {
        return notaFinal
    }

    fun setNotaFinalEstudiant(nota : Double){
        this.notaFinal = nota
    }

    override fun toString(): String {
        return "Estudiant: dni= $dni, nom= $nom, cognoms= $cognoms, Nota Final= $notaFinal"
    }


}