package ca.gbc.comp3074.comp3074_assignment1

import android.os.Bundle
import android.widget.Button
import androidx.appcompat.app.AppCompatActivity

class AboutActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_about)

        // Find Back button
        val btnBack = findViewById<Button>(R.id.btn_back)

        // When clicked, finish this activity and go back to MainActivity
        btnBack.setOnClickListener {
            finish()  // closes AboutActivity, returns to MainActivity (no new instance)
        }
    }
}
