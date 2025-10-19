package ca.gbc.comp3074.comp3074_assignment1

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import java.text.NumberFormat
import java.util.Locale

class MainActivity : AppCompatActivity() {

    private lateinit var etHoursWorked: EditText
    private lateinit var etHourlyRate: EditText
    private lateinit var etTaxRate: EditText

    private lateinit var tvPay: TextView
    private lateinit var tvOvertimePay: TextView
    private lateinit var tvTotalPay: TextView
    private lateinit var tvTax: TextView

    private lateinit var btnCalculate: Button
    private lateinit var btnReset: Button

    private val currency: NumberFormat by lazy {
        NumberFormat.getCurrencyInstance(Locale.CANADA)
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        etHoursWorked = findViewById(R.id.hours_worked)
        etHourlyRate = findViewById(R.id.hourly_rate)
        etTaxRate = findViewById(R.id.tax_rate)

        btnCalculate = findViewById(R.id.calculate_pay)

        tvPay = findViewById(R.id.pay)
        tvOvertimePay = findViewById(R.id.overtime_pay)
        tvTotalPay = findViewById(R.id.total_pay)
        tvTax = findViewById(R.id.tax)

        btnCalculate.setOnClickListener { calculateAndShow() }

        val btnAbout = findViewById<Button>(R.id.About)
        btnAbout.setOnClickListener {
            startActivity(Intent(this, AboutActivity::class.java))
        }


    }

    private fun calculateAndShow() {
        val hours = etHoursWorked.text.toString().toDoubleOrNull()
        val rate = etHourlyRate.text.toString().toDoubleOrNull()
        val taxRate = etTaxRate.text.toString().toDoubleOrNull()

        if (hours == null || rate == null || taxRate == null) {
            Toast.makeText(this, "Please enter valid numbers in all fields.", Toast.LENGTH_SHORT).show()
            return
        }

        val pay: Double
        val overtimePay: Double

        if (hours <= 40) {
            pay = hours * rate
            overtimePay = 0.0
        } else {
            pay = 40 * rate
            overtimePay = (hours - 40) * rate * 1.5
        }

        val totalPay = pay + overtimePay
        val tax = pay * taxRate

        tvPay.text = getString(R.string.pay, pay)
        tvOvertimePay.text = getString(R.string.overtime_pay, overtimePay)
        tvTotalPay.text = getString(R.string.total_pay, totalPay)
        tvTax.text = getString(R.string.tax, tax)

    }
}