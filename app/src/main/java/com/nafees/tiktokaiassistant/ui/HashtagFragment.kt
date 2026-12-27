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
import com.nafees.tiktokaiassistant.databinding.FragmentHashtagBinding
import com.nafees.tiktokaiassistant.util.ClipboardHelper

class HashtagFragment : Fragment() {

    private var _binding: FragmentHashtagBinding? = null
    private val binding get() = _binding!!

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?
    ): View {
        _binding = FragmentHashtagBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        val categories = ContentGenerator.hashtagCategories
        binding.dropdownCategory.setAdapter(
            ArrayAdapter(requireContext(), android.R.layout.simple_list_item_1, categories)
        )
        binding.dropdownCategory.setText(categories[0], false)

        binding.buttonGenerate.setOnClickListener { generate() }

        binding.buttonCopy.setOnClickListener {
            ClipboardHelper.copy(requireContext(), binding.textResult.text.toString())
            Snackbar.make(binding.root, "Hashtags copy ho gaye ✅", Snackbar.LENGTH_SHORT).show()
        }
        binding.buttonShare.setOnClickListener {
            ClipboardHelper.share(requireContext(), binding.textResult.text.toString())
        }
    }

    private fun generate() {
        val category = binding.dropdownCategory.text.toString()
            .ifBlank { ContentGenerator.hashtagCategories[0] }
        val keyword = binding.editKeyword.text?.toString()?.trim().orEmpty()

        binding.progressBar.visibility = View.VISIBLE
        binding.buttonGenerate.isEnabled = false

        Handler(Looper.getMainLooper()).postDelayed({
            if (_binding == null) return@postDelayed
            binding.textResult.text = ContentGenerator.generateHashtags(category, keyword)
            binding.cardResult.visibility = View.VISIBLE
            binding.progressBar.visibility = View.GONE
            binding.buttonGenerate.isEnabled = true
        }, 600)
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
