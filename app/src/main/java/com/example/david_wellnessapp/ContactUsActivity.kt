package com.example.david_wellnessapp

import android.content.Intent
import android.net.Uri
import android.os.Bundle
import android.widget.Button
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class ContactUsActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_contact_us)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

//        code comes here

        val callBtn : Button = findViewById(R.id.callus_btn)
        callBtn.setOnClickListener {
            val intent = Intent(Intent.ACTION_DIAL, Uri.parse("tel:0714352301"))
            startActivity(intent)
            // end of call btn
            val smsBtn : Button= findViewById(R.id.sms_btn)
            smsBtn.setOnClickListener {
                val intent = Intent(Intent.ACTION_SENDTO).apply {
                    data = Uri.parse("smsto:0714352301")
                    putExtra("sms_body", "Hello thi si a button")
                }
                startActivity(intent)
            }
            //end of smsBtn

            val whatsapBtn : Button = findViewById(R.id.whatsapp_btn)
            whatsapBtn.setOnClickListener {
                val  intent = Intent(Intent.ACTION_VIEW, Uri.parse("https://wa.me/254714352301"))
                startActivity(intent)
            }
        }
    }
}