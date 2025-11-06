package id.ac.stmiklombok.nuranii

import android.os.Bundle
import android.widget.*
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        val etInputTemp = findViewById<EditText>(R.id.etInputTemp)
        val tvResult = findViewById<TextView>(R.id.tvResult)
        val btnConvert = findViewById<Button>(R.id.btnConvert)
        val btnReset = findViewById<Button>(R.id.btnReset)
        val rbFtoC = findViewById<RadioButton>(R.id.rbFtoC)
        val rbCtoF = findViewById<RadioButton>(R.id.rbCtoF)

        btnConvert.setOnClickListener {
            val inputText = etInputTemp.text.toString()
            if (inputText.isEmpty()) {
                tvResult.text = "Masukkan suhu terlebih dahulu!"
                return@setOnClickListener
            }

            val input = inputText.toDouble()
            val result = if (rbFtoC.isChecked) {
                val celsius = (input - 32) * 5 / 9
                "%.2f °C".format(celsius)
            } else {
                val fahrenheit = (input * 9 / 5) + 32
                "%.2f °F".format(fahrenheit)
            }

            tvResult.text = "Hasil: $result"
        }

        btnReset.setOnClickListener {
            etInputTemp.text.clear()
            tvResult.text = "Hasil: -"
            rbFtoC.isChecked = true
        }
    }
}