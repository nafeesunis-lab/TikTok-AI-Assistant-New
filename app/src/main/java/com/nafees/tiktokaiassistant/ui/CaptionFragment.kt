package com.nafees.tiktokaiassistant.ui

import android.os.Bundle
import android.os.Handler
import android.os.Looper
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ArrayAdapter
import androidx.core.widget.doOnTextChanged
import androidx.fragment.app.Fragment
import com.google.android.material.snackbar.Snackbar
import com.nafees.tiktokaiassistant.data.ContentGenerator
import com.nafees.tiktokaiassistant.databinding.FragmentCaptionBinding
import com.nafees.tiktokaiassistant.util.ClipboardHelper

class CaptionFragment : Fragment() {

    private var _binding: FragmentCaptionBinding? = null
    private val binding get() = _binding!!

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?
    ): View {
        _binding = FragmentCaptionBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        val tones = ContentGenerator.captionTones
        binding.dropdownTone.setAdapter(
            ArrayAdapter(requireContext(), android.R.layout.simple_list_item_1, tones)
        )
        binding.dropdownTone.setText(tones[0], false)

        binding.editTopic.doOnTextChanged { _, _, _, _ ->
            binding.layoutTopic.error = null
        }

        binding.buttonGenerate.setOnClickListener { generate() }

        binding.buttonCopy.setOnClickListener {
            ClipboardHelper.copy(requireContext(), binding.textResult.text.toString())
            Snackbar.make(binding.root, "Caption copy ho gaya ✅", Snackbar.LENGTH_SHORT).show()
        }
        binding.buttonShare.setOnClickListener {
            ClipboardHelper.share(requireContext(), binding.textResult.text.toString())
        }
    }

    private fun generate() {
        val topic = binding.editTopic.text?.toString()?.trim().orEmpty()
        if (topic.isEmpty()) {
            binding.layoutTopic.error = "Pehle video ka topic likhein"
            binding.editTopic.requestFocus()
            return
        }
        val tone = binding.dropdownTone.text.toString()
            .ifBlank { ContentGenerator.captionTones[0] }

        binding.progressBar.visibility = View.VISIBLE
        binding.buttonGenerate.isEnabled = false

        Handler(Looper.getMainLooper()).postDelayed({
            if (_binding == null) return@postDelayed
            binding.textResult.text = ContentGenerator.generateCaption(topic, tone)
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
