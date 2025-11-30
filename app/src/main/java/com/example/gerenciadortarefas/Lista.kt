// ListaFragment.kt
import android.os.Bundle
import android.view.View
import androidx.fragment.app.Fragment
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView

class ListaFragment : Fragment(R.layout.fragment_lista) {

    private lateinit var helper: TarefaHelper
    private lateinit var recyclerView: RecyclerView
    private lateinit var adapter: TarefaAdapter

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        helper = TarefaHelper(requireContext())
        recyclerView = view.findViewById(R.id.recycler_tarefas)

        // Inicializa o adapter com uma lista vazia e a função de clique
        adapter = TarefaAdapter(emptyList()) { clickedTarefa ->
            // Abre o Dialog de Edição ao clicar
            val dialog = EditarTarefaDialogFragment(clickedTarefa) {
                // Callback que é executado após a edição/exclusão no dialog
                atualizarListaDeTarefas()
            }
            dialog.show(parentFragmentManager, "EditarTarefaDialog")
        }

        recyclerView.layoutManager = LinearLayoutManager(context)
        recyclerView.adapter = adapter
    }

    override fun onResume() {
        super.onResume()
        atualizarListaDeTarefas()
    }

    private fun atualizarListaDeTarefas() {
        val listaAtualizada = helper.listar()
        adapter.atualizarLista(listaAtualizada)
    }
}
