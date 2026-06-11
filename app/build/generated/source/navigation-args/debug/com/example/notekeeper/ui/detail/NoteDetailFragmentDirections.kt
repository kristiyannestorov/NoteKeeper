package com.example.notekeeper.ui.detail

import android.os.Bundle
import androidx.navigation.NavDirections
import com.example.notekeeper.R
import kotlin.Int
import kotlin.Long

public class NoteDetailFragmentDirections private constructor() {
  private data class ActionDetailToAddEdit(
    public val noteId: Long = -1L,
  ) : NavDirections {
    public override val actionId: Int = R.id.action_detail_to_add_edit

    public override val arguments: Bundle
      get() {
        val result = Bundle()
        result.putLong("noteId", this.noteId)
        return result
      }
  }

  public companion object {
    public fun actionDetailToAddEdit(noteId: Long = -1L): NavDirections =
        ActionDetailToAddEdit(noteId)
  }
}
