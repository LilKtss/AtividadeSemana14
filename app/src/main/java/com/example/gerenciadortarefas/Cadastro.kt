// CadastroFragment.kt
import android.R
import android.os.Bundle
import android.view.View
import android.widget.*
import androidx.fragment.app.Fragment
import fragment_cadastro

private val Unit.edit_descricao: Int
private val Unit.fragment_cadastro: Int

class CadastroFragment : Fragment(R.layout.fragment_cadastro) {

    private lateinit var helper: TarefaHelper

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        helper = TarefaHelper(requireContext())

        val editDescricao = view.findViewById<EditText>(R.id.edit_descricao)
        val editResponsavel = view.findViewById<EditText>(R.id.edit_responsavel)
        val seekPorcentagem = view.findViewById<SeekBar>(R.id.seek_porcentagem)
        val textPorcentagemLabel = view.findViewById<TextView>(R.id.text_porcentagem_label)
        val buttonSalvar = view.findViewById<Button>(R.id.button_salvar)

        seekPorcentagem.setOnSeekBarChangeListener(object : SeekBar.OnSeekBarChangeListener {
            override fun onProgressChanged(seekBar: SeekBar?, progress: Int, fromUser: Boolean) {
                textPorcentagemLabel.text = "Progresso: $progress%"
            }
            override fun onStartTrackingTouch(seekBar: SeekBar?) {}
            override fun onStopTrackingTouch(seekBar: SeekBar?) {}
        })

        buttonSalvar.setOnClickListener {
            val descricao = editDescricao.text.toString()
            val responsavel = editResponsavel.text.toString()
            val porcentagem = seekPorcentagem.progress

            if (descricao.isNotEmpty() && responsavel.isNotEmpty()) {
                val novaTarefa = Tarefa(
                    descricao = descricao,
                    responsavel = responsavel,
                    porcentagem = porcentagem
                )
                if (helper.inserir(novaTarefa)) {
                    Toast.makeText(context, "Tarefa salva com sucesso!", Toast.LENGTH_SHORT).show()
                    // Limpar campos
                    editDescricao.text.clear()
                    editResponsavel.text.clear()
                    seekPorcentagem.progress = 0
                } else {
                    Toast.makeText(context, "Erro ao salvar tarefa.", Toast.LENGTH_SHORT).show()
                }
            } else {
                Toast.makeText(context, "Preencha todos os campos.", Toast.LENGTH_SHORT).show()
            }
        }
    }
}
