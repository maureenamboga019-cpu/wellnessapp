package com.example.twiga_wellnessapp

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.google.android.gms.ads.AdRequest
import com.google.android.gms.ads.AdView
import com.google.android.gms.ads.LoadAdError
import com.google.android.gms.ads.MobileAds
import com.google.android.gms.ads.interstitial.InterstitialAd
import com.google.android.gms.ads.interstitial.InterstitialAdLoadCallback

class MainActivity : AppCompatActivity() {
//    CREATE A PRIVATE VARIABLE (make it global so write it outside the onCreate function)
//    make the interstitial ad to null because  we are expecting an ad from admob
//    use var because it can be updated
    private var mInterstitialAd : InterstitialAd? = null
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)
//        initialise admob ads(pick from suggestions)
        MobileAds.initialize(this)
        val adview =findViewById<AdView>(R.id.adview)
        val adRequest = AdRequest.Builder().build()  //request ad from admob
        //display the ad(adview is the variable above and so is adRequest)
        adview.loadAd(adRequest)
//        load the interstitial ad(pending)
        loadInterstitialAd()
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
//        intents=allow functioning of the buttons
//        find views by id
        val health_tips =findViewById<Button>(R.id.heath_tips)
        val nutrition_advice=findViewById<Button>(R.id.nutrition_advice)
        val medication = findViewById<Button>(R.id.medication)
        val hydration = findViewById<Button>(R.id.hydration)
        val start_alert = findViewById<Button>(R.id.start_alert)
        val weekly_goals = findViewById<Button>(R.id.weekly_goals)
        val daily_motivation = findViewById<Button>(R.id.daily_motivation)
        val check_progress = findViewById<Button>(R.id.check_progress)
//        set event listeners because the user will click on the buttons
//        health-tips event-listener
        health_tips.setOnClickListener {
//            intent is a class in java that is why the id is converted to java
            val intent= Intent(applicationContext, Health_Tips::class.java)
            startActivity(intent)
        showInterstitialAd()}
//        nutrition advice event-listener
        nutrition_advice.setOnClickListener {
            val intent = Intent(applicationContext,Nutrition_Advice::class.java)
            startActivity(intent)
            showInterstitialAd()
        }
//        medication event-listener
        medication.setOnClickListener {
            val intent = Intent(applicationContext, Medication::class.java)
            startActivity(intent)
            showInterstitialAd()
        }
//        hydration event listener
        hydration.setOnClickListener {
            val intent = Intent(applicationContext,Hydration::class.java)
            startActivity(intent)
        }
//        start alert event listener
        start_alert.setOnClickListener {
            val intent = Intent(applicationContext,Start_Alert::class.java)
            startActivity(intent)
        }
//        weekly goals event listener
        weekly_goals.setOnClickListener {
            val intent= Intent(applicationContext, Weekly_Goals::class.java)
            startActivity(intent)
        }
//        daily motivation event listener
        daily_motivation.setOnClickListener {
            val intent = Intent(applicationContext, Daily_Motivation::class.java)
            startActivity(intent)
        }
//     check progress event listener
check_progress.setOnClickListener {
    val intent = Intent(applicationContext, Weekly_Goals::class.java)
    startActivity(intent)
}

    }
//    load interstitial ad(we are creating a function) requesting an ad from admob
fun loadInterstitialAd() {  //the function name will be used above to load it
    val adRequest = AdRequest.Builder().build()  //request an ad
    InterstitialAd.load( //
        this,
        "ca-app-pub-3940256099942544/1033173712",
        adRequest,   //the variable-name above
//        the callback function run when the ad arrives later on
//        you override a function in the curly-braces below
        object : InterstitialAdLoadCallback() {
            override fun onAdLoaded(ad: InterstitialAd) { //load the ad and store it in the member variable(th private one above)
                mInterstitialAd = ad
            }
            override fun onAdFailedToLoad(error: LoadAdError) {  //setting the ad to null if it fails eg:incase of network error
                mInterstitialAd = null
            }
        }
    )
}
//    display the ad in this activity
fun showInterstitialAd(){
    if(mInterstitialAd != null){
        mInterstitialAd?.show(this)
    }

}
}