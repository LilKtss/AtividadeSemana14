// Tarefa.kt
data class Tarefa(
    val id: Long = 0, // Valor padrão 0 para novas tarefas
    val descricao: String,
    val responsavel: String,
    val porcentagem: Int
)
