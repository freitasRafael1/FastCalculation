package com.example.fastcalculation

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import com.example.fastcalculation.databinding.FragmentResultBinding

class ResultFragment : Fragment() {
    private lateinit var binding: FragmentResultBinding
    private var score: Int = 0

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        arguments?.let {
            score = it.getInt(ARG_SCORE, 0)
        }
    }

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        binding = FragmentResultBinding.inflate(inflater, container, false)


        "Sua pontuação: $score".also { binding.resultTv.text = it }


        binding.restartGameBt.setOnClickListener {
            (context as? OnPlayGame)?.onPlayGame()
        }

        return binding.root
    }

    companion object {
        private const val ARG_SCORE = "ARG_SCORE"


        @JvmStatic
        fun newInstance(score: Int) =
            ResultFragment().apply {
                arguments = Bundle().apply {
                    putInt(ARG_SCORE, score)
                }
            }
    }
}