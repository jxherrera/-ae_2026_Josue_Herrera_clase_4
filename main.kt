//ae_2026_Josue_Herrera_clase_4
data class Student(
    val id: Long,
    val name: String,
    val email: String,
    val grade: Int,
    val isActive: Boolean
)

fun getStudents(): List<Student> {
    val jorge = Student(
        name = "Jorge",
        email = "jorge@puce.com",
        grade = 8,
        id = 1,
        isActive = true
    )
    val ana = Student(
        name = "Ana",
        email = "ana@puce.com",
        grade = 6,
        id = 2,
        isActive = true
    )
    val juan = Student(
        name = "Juan",
        email = "juan@puce.com",
        grade = 9,
        id = 3,
        isActive = true
    )
    return listOf(jorge, ana, juan)
}

fun getResult(grade: Int): String {
    return if (grade > 7) "Aprobado" else "Reprobado"
}

fun main() {
    for (student in getStudents()) {
        println("${student.name} está ${getResult(student.grade)}") 

    }
}
