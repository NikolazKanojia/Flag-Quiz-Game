package com.nikolazkanojia.flagquiz.view

import android.graphics.Color
import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.navigation.fragment.findNavController
import com.github.mikephil.charting.data.BarData
import com.github.mikephil.charting.data.BarDataSet
import com.github.mikephil.charting.data.BarEntry
import com.nikolazkanojia.flagquiz.R
import com.nikolazkanojia.flagquiz.databinding.FragmentResultBinding


class FragmentResult : Fragment() {

    lateinit var binding: FragmentResultBinding
    var correctNumber = 0F
    var wrongNumber = 0F
    var emptyNumber = 0F
    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        binding = FragmentResultBinding.inflate(layoutInflater, container, false)
        onClick()

        val args = arguments.let {
            FragmentResultArgs.fromBundle(it)
        }
        args.let {
            correctNumber = it.correct.toFloat()
            wrongNumber = it.wrong.toFloat()
            emptyNumber = it.empty.toFloat()
        }

        var barEntriesArrayListCorrect = ArrayList<BarEntry>()
        var barEntriesArrayListWrong = ArrayList<BarEntry>()
        var barEntriesArrayListEmpty = ArrayList<BarEntry>()

        barEntriesArrayListCorrect.add(BarEntry(0F, correctNumber))
        barEntriesArrayListWrong.add(BarEntry(1F, wrongNumber))
        barEntriesArrayListEmpty.add(BarEntry(2F, emptyNumber))

        val barDataSetCorrect = BarDataSet(barEntriesArrayListCorrect, "CorrectNumber").apply {
            color = Color.GREEN
            valueTextSize=24F
            setValueTextColors(arrayListOf(Color.BLACK))
        }
        val barDataSetWrong = BarDataSet(barEntriesArrayListWrong, "WrongNumber").apply {
            color = Color.RED
            valueTextSize=24F
            setValueTextColors(arrayListOf(Color.BLACK))
        }
        val barDataSetEmpty = BarDataSet(barEntriesArrayListEmpty, "EmptyNumber").apply {
            color = Color.BLUE
            valueTextSize=24F
            setValueTextColors(arrayListOf(Color.BLACK))
        }
        var barData = BarData(barDataSetCorrect, barDataSetWrong, barDataSetEmpty)
        binding.resultChartBar.data = barData

        return binding.root
    }

    fun onClick() {
        binding.btnNewQuiz.setOnClickListener {
            this.findNavController().popBackStack(R.id.fragmentHome, inclusive = false)
        }
        binding.btnExit.setOnClickListener {
            requireActivity().finish()
        }

    }
}