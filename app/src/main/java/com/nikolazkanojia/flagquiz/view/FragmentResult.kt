package com.nikolazkanojia.flagquiz.view

import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import com.nikolazkanojia.flagquiz.R
import com.nikolazkanojia.flagquiz.databinding.FragmentResultBinding


class FragmentResult : Fragment() {

    lateinit var binding: FragmentResultBinding
    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        binding= FragmentResultBinding.inflate(layoutInflater,container,false)
       onClick()
        return binding.root
    }

    fun onClick()
    {
        binding.btnNewQuiz.setOnClickListener {

        }
        binding.btnExit.setOnClickListener {

        }

    }
}