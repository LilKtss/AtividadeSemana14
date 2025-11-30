// TarefaHelper.kt
import android.content.ContentValues
import android.content.Context
import android.database.Cursor
import android.database.sqlite.SQLiteDatabase
import android.database.sqlite.SQLiteOpenHelper
import java.util.ArrayList

class TarefaHelper(context: Context) : SQLiteOpenHelper(context, DATABASE_NAME, null, DATABASE_VERSION) {

    companion object {
        private const val DATABASE_NAME = "tarefas.db"
        private const val DATABASE_VERSION = 1
        private const val TABLE_NAME = "tarefas"
        private const val COL_ID = "id"
        private const val COL_DESCRICAO = "descricao"
        private const val COL_RESPONSAVEL = "responsavel"
        private const val COL_PORCENTAGEM = "porcentagem"
    }

    override fun onCreate(db: SQLiteDatabase) {
        val CREATE_TABLE_QUERY = ("CREATE TABLE $TABLE_NAME ("
                + "$COL_ID INTEGER PRIMARY KEY AUTOINCREMENT,"
                + "$COL_DESCRICAO TEXT,"
                + "$COL_RESPONSAVEL TEXT,"
                + "$COL_PORCENTAGEM INTEGER)")
        db.execSQL(CREATE_TABLE_QUERY)
    }

    override fun onUpgrade(db: SQLiteDatabase, oldVersion: Int, newVersion: Int) {
        db.execSQL("DROP TABLE IF EXISTS $TABLE_NAME")
        onCreate(db)
    }

    // --- Métodos CRUD ---

    fun inserir(tarefa: Tarefa): Boolean {
        val db = this.writableDatabase
        val values = ContentValues()
        values.put(COL_DESCRICAO, tarefa.descricao)
        values.put(COL_RESPONSAVEL, tarefa.responsavel)
        values.put(COL_PORCENTAGEM, tarefa.porcentagem)
        val success = db.insert(TABLE_NAME, null, values)
        db.close()
        return success != -1L
    }

    fun listar(): ArrayList<Tarefa> {
        val listaTarefas = ArrayList<Tarefa>()
        val selectQuery = "SELECT * FROM $TABLE_NAME"
        val db = this.readableDatabase
        val cursor: Cursor?
        try {
            cursor = db.rawQuery(selectQuery, null)
        } catch (e: Exception) {
            e.printStackTrace()
            db.execSQL(selectQuery)
            return listaTarefas
        }

        if (cursor != null && cursor.moveToFirst()) {
            val idIndex = cursor.getColumnIndex(COL_ID)
            val descIndex = cursor.getColumnIndex(COL_DESCRICAO)
            val respIndex = cursor.getColumnIndex(COL_RESPONSAVEL)
            val percIndex = cursor.getColumnIndex(COL_PORCENTAGEM)

            do {
                val tarefa = Tarefa(
                    id = cursor.getLong(idIndex),
                    descricao = cursor.getString(descIndex),
                    responsavel = cursor.getString(respIndex),
                    porcentagem = cursor.getInt(percIndex)
                )
                listaTarefas.add(tarefa)
            } while (cursor.moveToNext())
            cursor.close()
        }
        db.close()
        return listaTarefas
    }

    fun atualizar(tarefa: Tarefa): Boolean {
        val db = this.writableDatabase
        val values = ContentValues()
        values.put(COL_DESCRICAO, tarefa.descricao)
        values.put(COL_RESPONSAVEL, tarefa.responsavel)
        values.put(COL_PORCENTAGEM, tarefa.porcentagem)
        val success = db.update(TABLE_NAME, values, "$COL_ID=?", arrayOf(tarefa.id.toString()))
        db.close()
        return success != -1
    }

    fun deletar(id: Long): Boolean {
        val db = this.writableDatabase
        val success = db.delete(TABLE_NAME, "$COL_ID=?", arrayOf(id.toString()))
        db.close()
        return success != -1
    }
}
