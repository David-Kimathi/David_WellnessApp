package com.example.david_wellnessapp

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.google.android.gms.ads.AdRequest
import com.google.android.gms.ads.AdView
import com.google.android.gms.ads.MobileAds
import com.google.android.gms.ads.interstitial.InterstitialAd
import com.google.android.gms.ads.interstitial.InterstitialAdLoadCallback

class MainActivity : AppCompatActivity() {

private var myInterstitialAd : InterstitialAd? = null
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

//         code comes here

//        initialize mobile ads
        MobileAds.initialize(this)

//        load intestirial ad
        loadInterstitialAd()
        val adView : AdView = findViewById(R.id.adview1)
//
        val adRequest = AdRequest.Builder().build()
//
        val healthy_recipe_btn : Button = findViewById(R.id.Healthy_recipes)
        val nutriation_advice_btn : Button = findViewById(R.id.nutriation_advice)

        healthy_recipe_btn.setOnClickListener {
            val intent = Intent(applicationContext, HealthyRecipesActivity::class.java)
            startActivity(intent)
            // show intestial ad


        }
//        end of healthy_recipe_btn
        nutriation_advice_btn.setOnClickListener {
            val intent = Intent(applicationContext, NutritionAdviceActivity::class.java)
            startActivity(intent)
        }
//            end of nutriation_advice_btn

        val meditationBtn : Button = findViewById(R.id.meditation)
        meditationBtn.setOnClickListener {
            val intent = Intent(applicationContext, MeditationActivity::class.java)
            startActivity(intent)
        }
//            end of meditation
        val hydrationAlertBtn : Button = findViewById(R.id.hydration_alert)
        hydrationAlertBtn.setOnClickListener {
            val intent = Intent(applicationContext, HydrationAlertActivity::class.java)
            startActivity(intent)
        }

        val startExerciseBtn : Button = findViewById(R.id.start_exesice)
        startExerciseBtn.setOnClickListener {
            val intent= Intent(applicationContext, StartExersiceActivity::class.java)
            startActivity(intent)
        }
        val dailyMotivationBtn : Button = findViewById(R.id.daily_motivation)
        dailyMotivationBtn.setOnClickListener {
            val intent = Intent(applicationContext, DailyMotivationActivity::class.java)
            startActivity(intent)
        }
        val weeklyGoalsBtn : Button = findViewById(R.id.weekly_goals)
        weeklyGoalsBtn.setOnClickListener {
            val intent = Intent(applicationContext, WeeklyGoalsActivity::class.java)
            startActivity(intent)
        }
        val checkProgressBtn : Button = findViewById(R.id.check_progress)
        checkProgressBtn.setOnClickListener {
            val intent = Intent(applicationContext, CheckProgressActivity::class.java)
            startActivity(intent)
        }

        val contactBtn : Button = findViewById(R.id.contact_us)
        contactBtn.setOnClickListener {
            val intent = Intent(applicationContext, ContactUsActivity::class.java)
            startActivity(intent)
        }
    }

    // function to load interstirial ad
    fun loadInterstitialAd () {
        val adRequest = AdRequest.Builder().build()

        InterstitialAd.load(
            this,
            "ca- app-pub-3940256099942544/1033173712",
            adRequest,
            object : InterstitialAdLoadCallback() {
                override fun onAdLoaded(ad: InterstitialAd) {
                    myInterstitialAd = ad
                }
            }

//        function to show the intestirial ad

        )
    }

    fun showIntestitialAd(){
        if (myInterstitialAd != null){
            myInterstitialAd?.show(this)
        }else {
            Toast.makeText(this,"Ad not loaded", Toast.LENGTH_SHORT).show()
        }
    }
}