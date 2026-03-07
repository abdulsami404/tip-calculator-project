package com.example.tippy

import android.health.connect.datatypes.units.Percentage
import android.os.Bundle
import android.text.Editable
import android.text.TextWatcher
import android.util.Log
import android.widget.EditText
import android.widget.SeekBar
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import java.time.temporal.TemporalAmount
private const val TAG = "myActivity"
private const val INITIAL_TIP_BAR_PERCENTAGE = 15
class MainActivity : AppCompatActivity() {
    private lateinit var etBaseAmount: EditText
    private lateinit var seekBarTip: SeekBar
    private lateinit var tvTipPercentLabel: TextView
    private lateinit var tvTipAmount: TextView
    private lateinit var tvTotalAmount:TextView
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContentView(R.layout.activity_main)
        etBaseAmount = findViewById(R.id.etBaseAmount)
        seekBarTip = findViewById(R.id.seekBarTip)
        tvTipPercentLabel=findViewById(R.id.tvTipPercentLabel)
        tvTipAmount=findViewById(R.id.tvTipAmount)
        tvTotalAmount=findViewById(R.id.tvTotalAmount)
        seekBarTip.progress=INITIAL_TIP_BAR_PERCENTAGE
        tvTipPercentLabel.text = "$INITIAL_TIP_BAR_PERCENTAGE%"
        seekBarTip.setOnSeekBarChangeListener(object : SeekBar.OnSeekBarChangeListener{
            override fun onProgressChanged(seekBar: SeekBar?, progress: Int, fromUser: Boolean) {
                Log.i(TAG, "onProgressChanged:$progress ")
                tvTipPercentLabel.text = "$progress%"
            }

            override fun onStartTrackingTouch(seekBar: SeekBar?) {

            }

            override fun onStopTrackingTouch(seekBar: SeekBar?) {

            }

        })
        etBaseAmount.addTextChangedListener(object : TextWatcher{
            override fun afterTextChanged(s: Editable?) {
                Log.i(TAG, "afterTextChanged: $s")
                ComputeTipAndTotal()
            }

            private fun ComputeTipAndTotal() {
                if (etBaseAmount.text.isEmpty()){
                    tvTipAmount.text = ""
                    tvTotalAmount.text = ""
                    return
                }
                val BaseAmount = etBaseAmount.text.toString().toDouble()
                val TipPercent = seekBarTip.progress
                val TipAmount = BaseAmount * TipPercent / 100
                val TotalAmount = BaseAmount + TipAmount
                tvTipAmount.text = "%.2f".format(TipAmount)
                tvTotalAmount.text = "%.2f".format(TotalAmount)

            }

            override fun beforeTextChanged(
                s: CharSequence?,
                start: Int,
                count: Int,
                after: Int
            ) {

            }

            override fun onTextChanged(
                s: CharSequence?,
                start: Int,
                before: Int,
                count: Int
            ) {

            }

        })

    }
}