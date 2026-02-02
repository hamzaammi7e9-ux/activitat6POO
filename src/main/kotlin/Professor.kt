package practica.grup.estudiants

class Professor {
    var nom: String = "Anonim"
    var cognoms: String = "Anonimez"
    var formacio : String = "Enginyeria Informatica"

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