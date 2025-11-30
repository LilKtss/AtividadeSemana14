// TarefaAdapter.kt
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ProgressBar
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView

class TarefaAdapter(
    private var listaTarefas: List<Tarefa>,
    private val onClick: (Tarefa) -> Unit // Callback para o clique
) : RecyclerView.Adapter<TarefaAdapter.TarefaViewHolder>() {

    inner class TarefaViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        val descricao: TextView = itemView.findViewById(R.id.text_item_descricao)
        val responsavel: TextView = itemView.findViewById(R.id.text_item_responsavel)
        val porcentagemText: TextView = itemView.findViewById(R.id.text_item_porcentagem_text)
        val progressBar: ProgressBar = itemView.findViewById(R.id.progress_item_tarefa)

        init {
            itemView.setOnClickListener {
                onClick(listaTarefas[adapterPosition])
            }
        }
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): TarefaViewHolder {
        val view = LayoutInflater.from(parent.context).inflate(R.layout.item_tarefa, parent, false)
        return TarefaViewHolder(view)
    }

    override fun onBindViewHolder(holder: TarefaViewHolder, position: Int) {
        val currentItem = listaTarefas[position]
        holder.descricao.text = currentItem.descricao
        holder.responsavel.text = "Responsável: ${currentItem.responsavel}"
        holder.porcentagemText.text = "${currentItem.porcentagem}%"
        holder.progressBar.progress = currentItem.porcentagem
    }

    override fun getItemCount(): Int = listaTarefas.size

    // Função para atualizar a lista no adapter (útil após CRUD)
    fun atualizarLista(novaLista: List<Tarefa>) {
        listaTarefas = novaLista
        notifyDataSetChanged()
    }
}
