package com.example.notekeeper.ui.detail
import android.content.Intent
import android.os.Bundle
import android.view.*
import androidx.fragment.app.Fragment
import androidx.fragment.app.viewModels
import androidx.navigation.fragment.findNavController
import androidx.navigation.fragment.navArgs
import coil.load
import com.example.notekeeper.databinding.FragmentNoteDetailBinding
import dagger.hilt.android.AndroidEntryPoint
import java.io.File
import java.text.SimpleDateFormat
import java.util.*

@AndroidEntryPoint
class NoteDetailFragment : Fragment() {
    private var _binding: FragmentNoteDetailBinding? = null
    private val binding get() = _binding!!
    private val viewModel: NoteDetailViewModel by viewModels()
    private val args: NoteDetailFragmentArgs by navArgs()

    override fun onCreateView(inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?): View {
        _binding = FragmentNoteDetailBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        viewModel.loadNote(args.noteId)
        binding.toolbar.setNavigationOnClickListener { findNavController().navigateUp() }

        viewModel.note.observe(viewLifecycleOwner) { note ->
            note ?: return@observe
            binding.tvTitle.text = note.title
            binding.tvContent.text = note.content
            binding.tvDate.text = SimpleDateFormat("dd MMMM yyyy, HH:mm", Locale.getDefault()).format(Date(note.updatedAt))
            if (note.photoPath != null) {
                binding.ivPhoto.visibility = View.VISIBLE
                binding.ivPhoto.load(File(note.photoPath)) { crossfade(true) }
            }
        }
        viewModel.deleteComplete.observe(viewLifecycleOwner) { if (it) findNavController().navigateUp() }

        binding.btnEdit.setOnClickListener { findNavController().navigate(NoteDetailFragmentDirections.actionDetailToAddEdit(args.noteId)) }
        binding.btnDelete.setOnClickListener { viewModel.deleteNote() }

        // SHARE INTENT
        binding.btnShare.setOnClickListener {
            val note = viewModel.note.value ?: return@setOnClickListener
            val shareIntent = Intent(Intent.ACTION_SEND).apply {
                type = "text/plain"
                putExtra(Intent.EXTRA_SUBJECT, note.title)
                putExtra(Intent.EXTRA_TEXT, "${note.title}\n\n${note.content}")
            }
            startActivity(Intent.createChooser(shareIntent, "Сподели бележка"))
        }
    }

    override fun onDestroyView() { super.onDestroyView(); _binding = null }
}