package com.nafees.tiktokaiassistant.ui

import android.content.Intent
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import com.nafees.tiktokaiassistant.MainActivity
import com.nafees.tiktokaiassistant.R
import com.nafees.tiktokaiassistant.databinding.FragmentHomeBinding
import java.util.Calendar

class HomeFragment : Fragment() {

    private var _binding: FragmentHomeBinding? = null
    private val binding get() = _binding!!

    private val tips = listOf(
        "Video ke pehle 2 second sab se important hote hain. Hook mazboot rakhein!",
        "Roz ek hi time par post karein, audience ko aadat ho jayegi.",
        "Caption mein sawal poochhein, comments barhenge.",
        "Trending sound use karein lekin apna style bhi rakhein.",
        "Video vertical (9:16) rakhein aur roshni achhi rakhein.",
        "Hashtags 8 se 15 tak kaafi hain, zyada bharne se faida nahi.",
        "Comment ka jawab video se dein, engagement barhta hai."
    )

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?
    ): View {
        _binding = FragmentHomeBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        val dayOfYear = Calendar.getInstance().get(Calendar.DAY_OF_YEAR)
        binding.textTip.text = tips[dayOfYear % tips.size]

        binding.cardCaption.setOnClickListener {
            (activity as? MainActivity)?.selectTab(R.id.nav_caption)
        }
        binding.cardHashtags.setOnClickListener {
            (activity as? MainActivity)?.selectTab(R.id.nav_hashtags)
        }
        binding.cardIdeas.setOnClickListener {
            (activity as? MainActivity)?.selectTab(R.id.nav_ideas)
        }
        binding.cardDescription.setOnClickListener {
            startActivity(Intent(requireContext(), DescriptionActivity::class.java))
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
