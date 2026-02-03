package com.bongdev.counterapp

import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.activity.viewModels
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.lifecycle.ViewModel

class MainActivity : AppCompatActivity() {
    lateinit var countTxt: TextView
    lateinit var countTxtViewModel: TextView
    lateinit var countTxtLive: TextView
    lateinit var increaseBtn: Button

    private val counterViewModel: CounterViewModel by viewModels()

    var count: Int = 0
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        countTxt = findViewById(R.id.countTxt)
        increaseBtn = findViewById(R.id.increaseBtn)
        countTxtViewModel = findViewById(R.id.countTxtViewModel)
        countTxtLive = findViewById(R.id.countTxtLive)

        countTxt.text="Normal count $count"
        countTxtViewModel.text = "ViewModel Count ${counterViewModel.count}"

            //we are creating observer
        counterViewModel.countNumber.observe(this){
           count -> countTxtLive.text="Live Count $count"

        }




        increaseBtn.setOnClickListener {
            count++
            counterViewModel.count++
            counterViewModel.increment()
            countTxt.text= "Normal count $count"
            countTxtViewModel.text="ViewModel Count ${counterViewModel.count}"
        }

    }
}