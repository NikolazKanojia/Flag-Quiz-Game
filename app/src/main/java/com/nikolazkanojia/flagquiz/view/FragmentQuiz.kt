package com.nikolazkanojia.flagquiz.view

import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import com.nikolazkanojia.flagquiz.R
import com.nikolazkanojia.flagquiz.databinding.FragmentQuizBinding


class FragmentQuiz : Fragment() {


    lateinit var binding: FragmentQuizBinding

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        binding= FragmentQuizBinding.inflate(layoutInflater,container,false)
        // Inflate the layout for this fragment
        onClick()
        return binding.root
    }
    fun onClick()
    {

        binding.btnOption1.setOnClickListener {

        }
        binding.btnOption2.setOnClickListener {

        }
        binding.btnOption3.setOnClickListener {

        }
        binding.btnOption4.setOnClickListener {

        }
        binding.btnNext.setOnClickListener {

        }


    }

}