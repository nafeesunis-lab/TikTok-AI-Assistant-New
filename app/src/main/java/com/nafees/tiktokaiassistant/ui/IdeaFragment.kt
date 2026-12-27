package com.nafees.tiktokaiassistant.ui

import android.os.Bundle
import android.os.Handler
import android.os.Looper
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ArrayAdapter
import androidx.fragment.app.Fragment
import com.google.android.material.snackbar.Snackbar
import com.nafees.tiktokaiassistant.data.ContentGenerator
import com.nafees.tiktokaiassistant.databinding.FragmentIdeaBinding
import com.nafees.tiktokaiassistant.util.ClipboardHelper

class IdeaFragment : Fragment() {

    private var _binding: FragmentIdeaBinding? = null
    private val binding get() = _binding!!

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?
    ): View {
        _binding = FragmentIdeaBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        val categories = ContentGenerator.ideaCategories
        binding.dropdownCategory.setAdapter(
            ArrayAdapter(requireContext(), android.R.layout.simple_list_item_1, categories)
        )
        binding.dropdownCategory.setText(categories[0], false)

        binding.buttonGenerate.setOnClickListener { generate() }

        binding.buttonCopy.setOnClickListener {
            ClipboardHelper.copy(requireContext(), binding.textResult.text.toString())
            Snackbar.make(binding.root, "Idea copy ho gaya ✅", Snackbar.LENGTH_SHORT).show()
        }
        binding.buttonShare.setOnClickListener {
            ClipboardHelper.share(requireContext(), binding.textResult.text.toString())
        }
    }

    private fun generate() {
        val category = binding.dropdownCategory.text.toString()
            .ifBlank { ContentGenerator.ideaCategories[0] }

        binding.progressBar.visibility = View.VISIBLE
        binding.buttonGenerate.isEnabled = false

        Handler(Looper.getMainLooper()).postDelayed({
            if (_binding == null) return@postDelayed
            binding.textResult.text = ContentGenerator.generateIdea(category)
            binding.cardResult.visibility = View.VISIBLE
            binding.progressBar.visibility = View.GONE
            binding.buttonGenerate.isEnabled = true
            binding.buttonGenerate.text = "Ek Aur Idea Dein"
        }, 600)
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
