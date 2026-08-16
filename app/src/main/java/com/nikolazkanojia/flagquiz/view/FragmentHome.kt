package com.nikolazkanojia.flagquiz.view

import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.navigation.fragment.findNavController
import com.nikolazkanojia.flagquiz.R
import com.nikolazkanojia.flagquiz.databinding.FragmentHomeBinding
import com.techmania.flagquizwithsqlitedemo.DatabaseCopyHelper

class FragmentHome : Fragment() {

lateinit var binding: FragmentHomeBinding
    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        binding= FragmentHomeBinding.inflate(layoutInflater,container,false)
        createAndOpenDatabase()
        onClick()
        // Inflate the layout for this fragment
        return binding.root
    }

    fun onClick(){

        binding.startbutton.setOnClickListener {

            val direction= FragmentHomeDirections.actionFragmentHomeToFragmentQuiz()
            this.findNavController().navigate(direction)

        }
    }

    fun createAndOpenDatabase(){
        try {
            val helper= DatabaseCopyHelper(requireActivity())
            helper.createDataBase()
            helper.openDataBase()
        }
        catch(e: Exception)
        {
            e.printStackTrace()
        }


    }


}