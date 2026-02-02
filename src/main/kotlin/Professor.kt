package practica.grup.estudiants

class Professor {
    private var nom: String = "Anonim"
    private var cognoms: String = "Anonimez"
    private var formacio : String = "Enginyeria Informatica"

    constructor()

    constructor(nom: String, cognoms: String) : this() {
        this.nom = nom
        this.cognoms = cognoms
    }

    constructor(nom: String, cognoms: String, formacio : String) : this() {
        this.nom = nom
        this.cognoms = cognoms
        this.formacio = formacio
    }

    fun getNom(): String {
        return nom
    }

    fun setNom(nom : String) {
        this.nom = nom
    }

    fun getCognoms(): String {
        return cognoms
    }

    fun setCognoms(cognoms: String) {
        this.cognoms = cognoms
    }

    fun getFormacio(): String {
        return formacio
    }

    fun setFormacio(formacio: String) {
        this.formacio = formacio
    }


}