package com.example.notekeeper.ui.detail

import android.os.Bundle
import androidx.lifecycle.SavedStateHandle
import androidx.navigation.NavArgs
import java.lang.IllegalArgumentException
import kotlin.Long
import kotlin.jvm.JvmStatic

public data class NoteDetailFragmentArgs(
  public val noteId: Long,
) : NavArgs {
  public fun toBundle(): Bundle {
    val result = Bundle()
    result.putLong("noteId", this.noteId)
    return result
  }

  public fun toSavedStateHandle(): SavedStateHandle {
    val result = SavedStateHandle()
    result.set("noteId", this.noteId)
    return result
  }

  public companion object {
    @JvmStatic
    public fun fromBundle(bundle: Bundle): NoteDetailFragmentArgs {
      bundle.setClassLoader(NoteDetailFragmentArgs::class.java.classLoader)
      val __noteId : Long
      if (bundle.containsKey("noteId")) {
        __noteId = bundle.getLong("noteId")
      } else {
        throw IllegalArgumentException("Required argument \"noteId\" is missing and does not have an android:defaultValue")
      }
      return NoteDetailFragmentArgs(__noteId)
    }

    @JvmStatic
    public fun fromSavedStateHandle(savedStateHandle: SavedStateHandle): NoteDetailFragmentArgs {
      val __noteId : Long?
      if (savedStateHandle.contains("noteId")) {
        __noteId = savedStateHandle["noteId"]
        if (__noteId == null) {
          throw IllegalArgumentException("Argument \"noteId\" of type long does not support null values")
        }
      } else {
        throw IllegalArgumentException("Required argument \"noteId\" is missing and does not have an android:defaultValue")
      }
      return NoteDetailFragmentArgs(__noteId)
    }
  }
}
