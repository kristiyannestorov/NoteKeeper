package com.example.notekeeper.ui.addedit
import android.content.Intent
import android.net.Uri
import android.os.Bundle
import android.os.Environment
import android.provider.MediaStore
import android.view.*
import android.widget.Toast
import androidx.activity.result.contract.ActivityResultContracts
import androidx.core.content.FileProvider
import androidx.fragment.app.Fragment
import androidx.fragment.app.viewModels
import androidx.navigation.fragment.findNavController
import androidx.navigation.fragment.navArgs
import coil.load
import com.example.notekeeper.R
import com.example.notekeeper.databinding.FragmentAddEditNoteBinding
import dagger.hilt.android.AndroidEntryPoint
import java.io.File
import java.text.SimpleDateFormat
import java.util.*

@AndroidEntryPoint
class AddEditNoteFragment : Fragment() {
    private var _binding: FragmentAddEditNoteBinding? = null
    private val binding get() = _binding!!
    private val viewModel: AddEditNoteViewModel by viewModels()
    private val args: AddEditNoteFragmentArgs by navArgs()
    private var currentPhotoPath: String? = null

    private val takePictureLauncher = registerForActivityResult(ActivityResultContracts.StartActivityForResult()) { result ->
        if (result.resultCode == android.app.Activity.RESULT_OK) {
            currentPhotoPath?.let { path ->
                viewModel.setPhotoPath(path)
                binding.ivPhoto.load(File(path)) { crossfade(true) }
                binding.ivPhoto.visibility = View.VISIBLE
            }
        }
    }

    override fun onCreateView(inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?): View {
        _binding = FragmentAddEditNoteBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        viewModel.loadNote(args.noteId)
        binding.toolbar.title = if (args.noteId == -1L) getString(R.string.add_note) else getString(R.string.edit_note)
        binding.toolbar.setNavigationOnClickListener { findNavController().navigateUp() }

        viewModel.note.observe(viewLifecycleOwner) { note ->
            note ?: return@observe
            binding.etTitle.setText(note.title)
            binding.etContent.setText(note.content)
        }
        viewModel.photoPath.observe(viewLifecycleOwner) { path ->
            if (path != null) { binding.ivPhoto.load(File(path)) { crossfade(true) }; binding.ivPhoto.visibility = View.VISIBLE }
        }
        viewModel.saveComplete.observe(viewLifecycleOwner) { if (it) findNavController().navigateUp() }

        binding.btnCamera.setOnClickListener { openCamera() }
        binding.btnSave.setOnClickListener {
            val title = binding.etTitle.text.toString()
            if (title.isBlank()) { Toast.makeText(requireContext(), R.string.title_required, Toast.LENGTH_SHORT).show(); return@setOnClickListener }
            viewModel.saveNote(title, binding.etContent.text.toString())
        }
    }

    private fun openCamera() {
        val file = File.createTempFile("NOTE_${SimpleDateFormat("yyyyMMdd_HHmmss", Locale.getDefault()).format(Date())}_", ".jpg",
            requireContext().getExternalFilesDir(Environment.DIRECTORY_PICTURES))
        currentPhotoPath = file.absolutePath
        val uri: Uri = FileProvider.getUriForFile(requireContext(), "${requireContext().packageName}.provider", file)
        val intent = Intent(MediaStore.ACTION_IMAGE_CAPTURE).apply { putExtra(MediaStore.EXTRA_OUTPUT, uri) }
        if (intent.resolveActivity(requireContext().packageManager) != null) takePictureLauncher.launch(intent)
        else Toast.makeText(requireContext(), R.string.no_camera, Toast.LENGTH_SHORT).show()
    }

    override fun onDestroyView() { super.onDestroyView(); _binding = null }
}
