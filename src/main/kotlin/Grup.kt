package practica.grup.estudiants

class Grup {
    private var nom: String = "Grup"
    private var llistaEstudiants: MutableList<Estudiant> = mutableListOf()
    private var tutor : Professor = Professor()

    constructor()

    constructor(nom: String, llistaEstudiants: MutableList<Estudiant>) : this() {
        this.nom = nom
        this.llistaEstudiants = llistaEstudiants
    }

    constructor(nom: String, llistaEstudiants: MutableList<Estudiant>, tutor : Professor) : this() {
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

    fun getLlistaEstudiants(): MutableList<Estudiant>{
        return llistaEstudiants
    }

    fun setLlistaEstudiants(estudiants: MutableList<Estudiant>){
        this.llistaEstudiants = estudiants
    }

    fun getTutor(): Professor{
        return tutor
    }

    fun setTutor(tutor: Professor){
        this.tutor = tutor
    }


    public fun numAprovats() : Int{
        var aprovats = 0
        for(estudiant in llistaEstudiants){
            var nota = estudiant.getNotaFinalEstudiant()
            if(nota >=5){
                aprovats++
            }
        }

        return aprovats
    }

    public fun estudiantsAprovats() : MutableList<Estudiant>{
        var llistaAprovats : MutableList<Estudiant> = mutableListOf()
        for(estudiant in llistaEstudiants){
            var nota = estudiant.getNotaFinalEstudiant()
            if(nota >=5){
                llistaAprovats.add(estudiant)
            }
        }
        return llistaAprovats
    }



}