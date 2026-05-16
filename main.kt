//ae_2026_Josue_Herrera_clase_4
data class Student (
    val id: Long,
    val name: String,
    val email: String,
    val grade: Int,
    val isActive: Boolean
)

fun main() {
	val jorge = Student(
		name = "Jorge",
   		email = "jorge@puce.com",
    	grade = 8,
        id = 1,
    	isActive = true
    )
    
    println(jorge)
}