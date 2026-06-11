package com.example.notekeeper.ui.list

import android.os.Bundle
import androidx.navigation.NavDirections
import com.example.notekeeper.R
import kotlin.Int
import kotlin.Long

public class NoteListFragmentDirections private constructor() {
  private data class ActionListToDetail(
    public val noteId: Long,
  ) : NavDirections {
    public override val actionId: Int = R.id.action_list_to_detail

    public override val arguments: Bundle
      get() {
        val result = Bundle()
        result.putLong("noteId", this.noteId)
        return result
      }
  }

  private data class ActionListToAddEdit(
    public val noteId: Long = -1L,
  ) : NavDirections {
    public override val actionId: Int = R.id.action_list_to_add_edit

    public override val arguments: Bundle
      get() {
        val result = Bundle()
        result.putLong("noteId", this.noteId)
        return result
      }
  }

  public companion object {
    public fun actionListToDetail(noteId: Long): NavDirections = ActionListToDetail(noteId)

    public fun actionListToAddEdit(noteId: Long = -1L): NavDirections = ActionListToAddEdit(noteId)
  }
}
