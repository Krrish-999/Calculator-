package com.example.calculator2

import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.view.View
import android.widget.Button
import com.example.calculator2.databinding.ActivityMainBinding
import net.objecthunter.exp4j.Expression
import net.objecthunter.exp4j.ExpressionBuilder

class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding
    private var lastNumeric: Boolean = false
    private var stateError: Boolean = false
    private  var lastDot: Boolean = false

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        supportActionBar?.hide()

        //for 0-9 button
        val numericButton = arrayOf(
            binding.btn0,
            binding.btn1,
            binding.btn2,
            binding.btn3,
            binding.btn4,
            binding.btn5,
            binding.btn6,
            binding.btn7,
            binding.btn8,
            binding.btn9,
        )
        for (btn in numericButton){
            btn.setOnClickListener {
                onDigit(it)
            }
        }

        //For mathematical operations
        val operationButton = arrayOf(
            binding.btnadd,
            binding.btnsub,
            binding.btnmul,
            binding.btnDiv,
        )
        for (btn in operationButton){
            btn.setOnClickListener {
                onOperator(it)
            }
        }

        //For Dot Button
        binding.btndot.setOnClickListener {
            onDecimalPoint(it)
        }

        //For Clearing the Number
        binding.btnClear.setOnClickListener {
            onClear(it)
        }

        //For EqualsTo Button
        binding.btnequal.setOnClickListener {
            onEqual(it)
        }

        //For Bracket Button
        binding.btnOpenBracket.setOnClickListener {
            binding.tvInput.append("(")
            lastNumeric = false
        }
        binding.btnCloseBracket.setOnClickListener {
            binding.tvInput.append(")")
            lastNumeric = true
        }

        //For Backspace Button
        binding.btnback.setOnClickListener {
            val str = binding.tvInput.text.toString()
            if(str.isNotEmpty()){
                binding.tvInput.text = str.substring(0,str.length - 1)
            }
            binding.tvOutput.text = ""
            stateError = false
        }
    }


    private fun onDigit(view: View){
        if (stateError){
            binding.tvInput.text = (view as Button).text
            stateError = false
        }else{
            binding.tvInput.append((view as Button).text)
        }
        lastNumeric = true
    }

    private fun onDecimalPoint(view: View){
        if(lastNumeric && !stateError&& !lastDot){
            binding.tvInput.append(".")
            lastNumeric = false
            lastDot = true
        }
    }

    private fun onOperator(view: View){
        if(lastNumeric && !stateError){
            binding.tvInput.append((view as Button).text)
            lastNumeric = false
            lastDot = false
        }
    }

    private fun onClear(view: View){
        binding.tvInput.text = ""
        binding.tvOutput.text = ""
        lastNumeric = false
        stateError = false
        lastDot = false
    }

    private fun onEqual(view: View){
        if (lastNumeric && !stateError){
            var txt = binding.tvInput.text.toString()
            txt = txt.replace("x","*")
            txt = txt.replace("÷","/")
            try {
                val  expression = ExpressionBuilder(txt).build()
                val result = expression.evaluate()

                if (result % 1 == 0.0){
                    binding.tvOutput.text = result.toLong().toString()
                }else{
                    binding.tvOutput.text = result.toString()
                }

                lastDot = true
            }catch (ex: Exception){
                binding.tvOutput.text = "Error"
                stateError = true
                lastNumeric = false
            }
        }
    }
}