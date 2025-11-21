import android.R
import androidx.room.*
import com.main.assignment.Note
import kotlinx.coroutines.flow.Flow

@Dao
interface NoteDao {

    @Insert
    suspend fun insert(note: Note)

    //show all
    @Query("SELECT * FROM notes")
    fun getAllNotes(): List<Note>

    @Query("SELECT DISTINCT  category FROM notes")
    fun getCategories(): List<String>

    //filter
    @Query("SELECT * FROM notes WHERE category = :category")
    fun getNotesByCategory(category: String): List<Note>

    //get specific note
    @Query("SELECT * FROM notes WHERE id = :id")
    suspend fun getNoteById(id: Int): Note?

}