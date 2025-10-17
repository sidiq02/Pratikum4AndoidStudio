package id.ac.polbeng.depandienda.androidkotlinapp

import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.view.View
import android.widget.Button
import android.widget.TextView
import id.ac.polbeng.depandienda.androidkotlinapp.databinding.ActivityMainBinding

class MainActivity : AppCompatActivity() {

    private lateinit var btnResetNumber: Any
    private lateinit var btnSubtractNumber: Any
    private lateinit var tvCounter: TextView
    private lateinit var btnAddNumber: Button

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        tvCounter = findViewById(R.id.tvCounter)
        btnAddNumber = findViewById(R.id.btnAddNumber)
        btnSubtractNumber = findViewById(R.id.btnSubtractNumber)
        btnResetNumber = findViewById(R.id.btnResetNumber)
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)
        tvCounter.text = "1"

    }

    fun addNumber(v: View){
        val currVal = binding.tvCounter.text.toString().toInt()
        val nextVal = currVal + 1
        binding.tvCounter.text = nextVal.toString()
    }
    // ➕ Tambahkan fungsi ini
    fun subtractNumber(v: View) {
        val currVal = binding.tvCounter.text.toString().toInt()
        val nextVal = currVal - 1
            binding.tvCounter.text = nextVal.toString()
    }
    // ➕ Fungsi baru untuk reset counter
    fun resetNumber(v: View) {
        binding.tvCounter.text = "0"
    }
}