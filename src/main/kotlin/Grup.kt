package practica.grup.estudiants

class Grup {
    var nom: String = "Grup"
    var llistaEstudiants: MutableList<Estudiant> = mutableListOf()
    var tutor : String = "Manuel"

    constructor()

    constructor(nom: String, llistaEstudiants: MutableList<Estudiant>) : this() {
        this.nom = nom
        this.llistaEstudiants = llistaEstudiants
    }

    constructor(nom: String, llistaEstudiants: MutableList<Estudiant>, tutor : String) : this() {
        this.nom = nom
        this.llistaEstudiants = llistaEstudiants
        this.tutor = tutor
    }

    fun getNomGrup(): String{
        return nom
    }

    fun setNomGrup(nom: String){
        this.nom = nom
    }

    fun getLlistaEstudiants(): List<Estudiant>{
        return llistaEstudiants
    }

    fun setLlistaEstudiants(estudiants: MutableList<Estudiant>){
        this.llistaEstudiants = estudiants
    }

    fun getTutor(): String{
        return tutor
    }

    fun setTutor(tutor: String){
        this.tutor = tutor
    }


    public fun numAprovats() : Int{
        var aprovats = 0
        for(estudiant in llistaEstudiants){
            var nota = estudiant.getNotaFinal()
            if(nota >=5){
                aprovats++
            }
        }

        return aprovats
    }

    public fun estudiantsAprovats() : List<Estudiant>{
        var llistaAprovats : MutableList<Estudiant> = mutableListOf()
        for(estudiant in llistaEstudiants){
            var nota = estudiant.getNotaFinal()
            if(nota >=5){
                llistaAprovats.add(estudiant)
            }
        }
        return llistaAprovats
    }



}