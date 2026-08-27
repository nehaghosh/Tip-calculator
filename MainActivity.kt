package com.example.tipcalculator

import android.os.Bundle
import android.widget.EditText
import android.widget.SeekBar
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.google.android.material.button.MaterialButton
import com.google.android.material.switchmaterial.SwitchMaterial
import kotlin.math.ceil

class MainActivity : AppCompatActivity() {
    private lateinit var billAmountInput: EditText
    private lateinit var tipSeekBar: SeekBar
    private lateinit var tipPercentLabel: TextView
    private lateinit var tipAmountResult: TextView
    private lateinit var totalAmountResult: TextView
    private lateinit var perPersonResult: TextView
    private lateinit var calculateButton: MaterialButton
    private lateinit var decreasePeopleButton: MaterialButton
    private lateinit var increasePeopleButton: MaterialButton
    private lateinit var peopleCountText: TextView
    private lateinit var roundUpSwitch: SwitchMaterial
    private lateinit var tip10Button: MaterialButton
    private lateinit var tip15Button: MaterialButton
    private lateinit var tip20Button: MaterialButton

    private var currentTipPercent = 15
    private var peopleCount = 1

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        billAmountInput = findViewById(R.id.billAmountInput)
        tipSeekBar = findViewById(R.id.tipSeekBar)
        tipPercentLabel = findViewById(R.id.tipPercentLabel)
        tipAmountResult = findViewById(R.id.tipAmountResult)
        totalAmountResult = findViewById(R.id.totalAmountResult)
        perPersonResult = findViewById(R.id.perPersonResult)
        calculateButton = findViewById(R.id.calculateButton)
        decreasePeopleButton = findViewById(R.id.decreasePeopleButton)
        increasePeopleButton = findViewById(R.id.increasePeopleButton)
        peopleCountText = findViewById(R.id.peopleCountText)
        roundUpSwitch = findViewById(R.id.roundUpSwitch)
        tip10Button = findViewById(R.id.tip10Button)
        tip15Button = findViewById(R.id.tip15Button)
        tip20Button = findViewById(R.id.tip20Button)

        tipSeekBar.progress = currentTipPercent

        // Quick tip select buttons
        tip10Button.setOnClickListener { selectQuickTip(10) }
        tip15Button.setOnClickListener { selectQuickTip(15) }
        tip20Button.setOnClickListener { selectQuickTip(20) }

        // Manual slider
        tipSeekBar.setOnSeekBarChangeListener(object : SeekBar.OnSeekBarChangeListener {
            override fun onProgressChanged(
                seekBar: SeekBar?,
                progress: Int,
                fromUser: Boolean
            ) {
                currentTipPercent = progress
                tipPercentLabel.text = "Tip: $progress%"
                if (fromUser) highlightQuickButton(progress)
            }

            override fun onStartTrackingTouch(seekBar: SeekBar?) {}
            override fun onStopTrackingTouch(seekBar: SeekBar?) {}
        })

        // Split between people
        decreasePeopleButton.setOnClickListener {
            if (peopleCount > 1) {
                peopleCount--
                peopleCountText.text = peopleCount.toString()
            }
        }

        increasePeopleButton.setOnClickListener {
            peopleCount++
            peopleCountText.text = peopleCount.toString()
        }

        calculateButton.setOnClickListener {
            calculateTip()
        }
    }

    private fun selectQuickTip(percent: Int) {
        currentTipPercent = percent
        tipSeekBar.progress = percent
        tipPercentLabel.text = "Tip: $percent%"
        highlightQuickButton(percent)
    }

    private fun highlightQuickButton(percent: Int) {
        val activeColor = getColor(R.color.purple_primary)
        val inactiveColor = getColor(R.color.background_light)
        val activeText = getColor(R.color.white)
        val inactiveText = getColor(R.color.text_dark)

        tip10Button.setBackgroundColor(if (percent == 10) activeColor else inactiveColor)
        tip10Button.setTextColor(if (percent == 10) activeText else inactiveText)
        tip15Button.setBackgroundColor(if (percent == 15) activeColor else inactiveColor)
        tip15Button.setTextColor(if (percent == 15) activeText else inactiveText)
        tip20Button.setBackgroundColor(if (percent == 20) activeColor else inactiveColor)
        tip20Button.setTextColor(if (percent == 20) activeText else inactiveText)
    }

    private fun calculateTip() {
        val billText = billAmountInput.text.toString()

        if (billText.isBlank()) {
            billAmountInput.error = "Enter a bill amount"
            return
        }

        val billAmount = billText.toDoubleOrNull()
        if (billAmount == null || billAmount <= 0) {
            billAmountInput.error = "Enter a valid amount"
            return
        }

        var tipAmount = billAmount * (currentTipPercent / 100.0)
        var totalAmount = billAmount + tipAmount

        if (roundUpSwitch.isChecked) {
            val roundedTotal = ceil(totalAmount)
            tipAmount += (roundedTotal - totalAmount)
            totalAmount = roundedTotal
        }

        val perPerson = totalAmount / peopleCount

        tipAmountResult.text = "₹%.2f".format(tipAmount)
        totalAmountResult.text = "₹%.2f".format(totalAmount)
        perPersonResult.text = "₹%.2f".format(perPerson)

        Toast.makeText(this, "Calculated!", Toast.LENGTH_SHORT).show()
    }
}
