package com.nikolazkanojia.flagquiz.view

import android.graphics.Color
import android.os.Bundle
import android.util.Log
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import android.widget.Toast
import androidx.navigation.NavOptions
import androidx.navigation.fragment.findNavController
import com.nikolazkanojia.flagquiz.R
import com.nikolazkanojia.flagquiz.database.FlagsDao
import com.nikolazkanojia.flagquiz.databinding.FragmentQuizBinding
import com.nikolazkanojia.flagquiz.model.FlagsModel
import com.techmania.flagquizwithsqlitedemo.DatabaseCopyHelper


class FragmentQuiz : Fragment() {


    lateinit var binding: FragmentQuizBinding
    var questionNumber = 0
    var correctNumber = 0
    var emptyNumber = 0
    var wrongNumber = 0
    val Dao = FlagsDao()
    lateinit var correctFlag: FlagsModel
    var wrongFlag = ArrayList<FlagsModel>()
    var optionControl = false


    var flagList = ArrayList<FlagsModel>()
    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        binding = FragmentQuizBinding.inflate(layoutInflater, container, false)
        // Inflate the layout for this fragment


        flagList = Dao.getRandomTenRecords(DatabaseCopyHelper(requireActivity()))
        for (flag in flagList) {
            Log.d("flag id", flag.id.toString())
            Log.d("flag countryName", flag.countryName)
            Log.d("flag flagName", flag.flagName)
            Log.d("flag id", "********************")
        }
        showData()
        onClick()
        return binding.root
    }

    fun onClick() {

        binding.btnOption1.setOnClickListener {
            answerController(binding.btnOption1)
        }
        binding.btnOption2.setOnClickListener {
            answerController(binding.btnOption2)
        }
        binding.btnOption3.setOnClickListener {
            answerController(binding.btnOption3)
        }
        binding.btnOption4.setOnClickListener {
            answerController(binding.btnOption4)
        }
        binding.btnNext.setOnClickListener {
            questionNumber++

            if (questionNumber > 9) {
                if (!optionControl) {
                    emptyNumber++
                    binding.emptyTextview.text = emptyNumber.toString()
                }
                // Toast.makeText(requireActivity(),"Quiz is over ", Toast.LENGTH_LONG).show()
//                val direction= FragmentQuizDirections.actionFragmentQuizToFragmentResult(
//                    correct = correctNumber,
//                    wrong = wrongNumber,
//                    empty = emptyNumber
//                )
//                this.findNavController().navigate(R.id.action_fragmentQuiz_to_fragmentResult,direction.arguments,
//                    NavOptions.Builder().setPopUpTo(R.id.fragmentHome,false).build())

                val Bundle = Bundle().apply {
                    putInt("correct", correctNumber)
                    putInt("wrong", wrongNumber)
                    putInt("empty", emptyNumber)
                }
                this.findNavController().navigate(
                    R.id.action_fragmentQuiz_to_fragmentResult,
                    Bundle,
                    NavOptions.Builder().setPopUpTo(R.id.fragmentHome, false).build()
                )


            } else {
                showData()
                if (!optionControl) {
                    emptyNumber++
                    binding.emptyTextview.text = emptyNumber.toString()

                } else {
                    setButtonToInitialState()
                }
            }
    optionControl=false
        }


    }

    private fun showData() {

        binding.textviewQuestion.text =
            getString(R.string.Question_number) + " " + (questionNumber + 1)

        correctFlag = flagList[questionNumber]

        binding.imageViewFlag.setImageResource(
            resources.getIdentifier(
                correctFlag.flagName,
                "drawable",
                requireActivity().packageName
            )
        )

        wrongFlag = Dao.getRandomThreeRecord(DatabaseCopyHelper(requireActivity()), correctFlag.id)

        val mixoptions = HashSet<FlagsModel>()
        mixoptions.clear()

        mixoptions.add(correctFlag)
        mixoptions.add(wrongFlag[0])
        mixoptions.add(wrongFlag[1])
        mixoptions.add(wrongFlag[2])


        val options = ArrayList<FlagsModel>()
        options.clear()

        for (eachflag in mixoptions) {
            options.add(eachflag)
        }

        binding.btnOption1.text = options[0].countryName
        binding.btnOption2.text = options[1].countryName
        binding.btnOption3.text = options[2].countryName
        binding.btnOption4.text = options[3].countryName

    }

    private fun answerController(button: Button) {
        val clickedButton = button.text.toString()
        val correctAnswer = correctFlag.countryName
        if (clickedButton == correctAnswer) {
            correctNumber++
            binding.correctTextview.text = correctNumber.toString()

            button.setBackgroundColor(Color.GREEN)

        } else {
            wrongNumber++
            binding.wrongTextview.text = correctNumber.toString()
            button.setBackgroundColor(Color.RED)
            button.setTextColor(Color.WHITE)
            when (correctAnswer) {
                binding.btnOption1.text -> binding.btnOption1.setBackgroundColor(Color.GREEN)
                binding.btnOption2.text -> binding.btnOption2.setBackgroundColor(Color.GREEN)
                binding.btnOption3.text -> binding.btnOption3.setBackgroundColor(Color.GREEN)
                binding.btnOption4.text -> binding.btnOption4.setBackgroundColor(Color.GREEN)

            }
        }
        binding.btnOption1.isClickable = false
        binding.btnOption2.isClickable = false
        binding.btnOption3.isClickable = false
        binding.btnOption4.isClickable = false
        optionControl = true

    }

    private fun setButtonToInitialState() {

        binding.btnOption1.apply {
            isClickable = true
            setBackgroundColor(Color.WHITE)
            setTextColor(resources.getColor(R.color.pink, requireActivity().theme))
        }
        binding.btnOption2.apply {
            isClickable = true
            setBackgroundColor(Color.WHITE)
            setTextColor(resources.getColor(R.color.pink, requireActivity().theme))
        }
        binding.btnOption3.apply {
            isClickable = true
            setBackgroundColor(Color.WHITE)
            setTextColor(resources.getColor(R.color.pink, requireActivity().theme))
        }
        binding.btnOption4.apply {
            isClickable = true
            setBackgroundColor(Color.WHITE)
            setTextColor(resources.getColor(R.color.pink, requireActivity().theme))
        }
    }

}