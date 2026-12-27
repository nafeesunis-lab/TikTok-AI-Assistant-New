package com.nafees.tiktokaiassistant.ui

import android.os.Bundle
import android.os.Handler
import android.os.Looper
import android.view.View
import android.widget.ArrayAdapter
import androidx.appcompat.app.AppCompatActivity
import androidx.core.widget.doOnTextChanged
import com.google.android.material.snackbar.Snackbar
import com.nafees.tiktokaiassistant.data.ContentGenerator
import com.nafees.tiktokaiassistant.databinding.ActivityDescriptionBinding
import com.nafees.tiktokaiassistant.util.ClipboardHelper

class DescriptionActivity : AppCompatActivity() {

    private lateinit var binding: ActivityDescriptionBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityDescriptionBinding.inflate(layoutInflater)
        setContentView(binding.root)

        binding.toolbar.setNavigationOnClickListener { finish() }

        val tones = ContentGenerator.captionTones
        binding.dropdownTone.setAdapter(
            ArrayAdapter(this, android.R.layout.simple_list_item_1, tones)
        )
        binding.dropdownTone.setText(tones[0], false)

        binding.editTopic.doOnTextChanged { _, _, _, _ ->
            binding.layoutTopic.error = null
        }

        binding.buttonGenerate.setOnClickListener { generate() }

        binding.buttonCopy.setOnClickListener {
            ClipboardHelper.copy(this, binding.textResult.text.toString())
            Snackbar.make(binding.root, "Description copy ho gayi ✅", Snackbar.LENGTH_SHORT).show()
        }
        binding.buttonShare.setOnClickListener {
            ClipboardHelper.share(this, binding.textResult.text.toString())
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
            binding.textResult.text = ContentGenerator.generateDescription(topic, tone)
            binding.cardResult.visibility = View.VISIBLE
            binding.progressBar.visibility = View.GONE
            binding.buttonGenerate.isEnabled = true
        }, 600)
    }
}
