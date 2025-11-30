// EditarTarefaDialogFragment.kt
import android.app.AlertDialog
import android.app.Dialog
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.SeekBar
import android.widget.TextView
import android.widget.Toast
import androidx.fragment.app.DialogFragment

class EditarTarefaDialogFragment(
    private val tarefaOriginal: Tarefa,
    private val onUpdateCallback: () -> Unit // Função para notificar a lista principal
) : DialogFragment() {

    private lateinit var helper: TarefaHelper

    override fun onCreateDialog(savedInstanceState: Bundle?): Dialog {
        helper = TarefaHelper(requireContext())
        val builder = AlertDialog.Builder(requireActivity())
        // Infla o layout customizado para o dialog
        val inflater = requireActivity().layoutInflater
        val view = inflater.inflate(R.layout.dialog_editar, null)

        val editDescricao = view.findViewById<EditText>(R.id.edit_dialog_descricao)
        val editResponsavel = view.findViewById<EditText>(R.id.edit_dialog_responsavel)
        val seekPorcentagem = view.findViewById<SeekBar>(R.id.seek_dialog_porcentagem)
        val textPorcentagemLabel = view.findViewById<TextView>(R.id.text_dialog_porcentagem_label)

        // Preenche os campos com os dados da tarefa original
        editDescricao.setText(tarefaOriginal.descricao)
        editResponsavel.setText(tarefaOriginal.responsavel)
        seekPorcentagem.progress = tarefaOriginal.porcentagem
        textPorcentagemLabel.text = "Progresso: ${tarefaOriginal.porcentagem}%"

        seekPorcentagem.setOnSeekBarChangeListener(object : SeekBar.OnSeekBarChangeListener {
            override fun onProgressChanged(seekBar: SeekBar?, progress: Int, fromUser: Boolean) {
                textPorcentagemLabel.text = "Progresso: $progress%"
            }
            override fun onStartTrackingTouch(seekBar: SeekBar?) {}
            override fun onStopTrackingTouch(seekBar: SeekBar?) {}
        })

        builder.setView(view)
            .setTitle("Editar Tarefa")
            // Botão Positivo (Atualizar)
            .setPositiveButton("Atualizar") { dialog, id ->
                val descricao = editDescricao.text.toString()
                val responsavel = editResponsavel.text.toString()
                val porcentagem = seekPorcentagem.progress

                val tarefaAtualizada = Tarefa(
                    id = tarefaOriginal.id, // Mantém o ID original
                    descricao = descricao,
                    responsavel = responsavel,
                    porcentagem = porcentagem
                )

                if (helper.atualizar(tarefaAtualizada)) {
                    Toast.makeText(context, "Tarefa atualizada!", Toast.LENGTH_SHORT).show()
                    onUpdateCallback() // Notifica a lista para recarregar
                } else {
                    Toast.makeText(context, "Erro ao atualizar.", Toast.LENGTH_SHORT).show()
                }
            }
            // Botão Neutro (Excluir)
            .setNeutralButton("Excluir") { dialog, id ->
                if (helper.deletar(tarefaOriginal.id)) {
                    Toast.makeText(context, "Tarefa excluída!", Toast.LENGTH_SHORT).show()
                    onUpdateCallback() // Notifica a lista para recarregar
                } else {
                    Toast.makeText(context, "Erro ao excluir.", Toast.LENGTH_SHORT).show()
                }
            }
            .setNegativeButton("Cancelar") { dialog, id ->
                getDialog()?.cancel()
            }

        return builder.create()
    }
}
