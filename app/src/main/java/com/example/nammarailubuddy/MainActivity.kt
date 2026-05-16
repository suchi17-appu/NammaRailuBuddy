package com.example.nammarailubuddy

import android.Manifest
import android.app.Activity
import android.app.NotificationChannel
import android.app.NotificationManager
import android.content.Context
import android.content.Intent
import android.content.pm.PackageManager
import android.location.Location
import android.location.LocationManager
import android.media.MediaPlayer
import android.net.Uri
import android.os.Build
import android.os.Bundle
import android.widget.*
import androidx.core.app.NotificationCompat
import androidx.core.app.NotificationManagerCompat

class MainActivity : Activity() {

    lateinit var spinner: Spinner
    lateinit var resultText: TextView
    lateinit var btnPlatform: Button
    lateinit var btnCoach: Button
    lateinit var btnAlarm: Button
    lateinit var btnLogout: Button
    lateinit var btnMap: Button
    lateinit var btnBookTicket: Button

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        if (checkSelfPermission(Manifest.permission.ACCESS_FINE_LOCATION)
            != PackageManager.PERMISSION_GRANTED
        ) {
            requestPermissions(arrayOf(Manifest.permission.ACCESS_FINE_LOCATION), 1)
        }

        if (Build.VERSION.SDK_INT >= 33) {
            requestPermissions(arrayOf(Manifest.permission.POST_NOTIFICATIONS), 2)
        }

        spinner = findViewById(R.id.stationSpinner)
        resultText = findViewById(R.id.resultText)
        btnPlatform = findViewById(R.id.btnPlatform)
        btnCoach = findViewById(R.id.btnCoach)
        btnAlarm = findViewById(R.id.btnAlarm)
        btnLogout = findViewById(R.id.btnLogout)
        btnMap = findViewById(R.id.btnMap)
        btnBookTicket = findViewById(R.id.btnBookTicket)

        val stations = arrayOf(
            "Bengaluru", "Mysuru", "Mandya", "Tumakuru", "Hassan",
            "Mangalore", "Hubli", "Dharwad", "Belagavi", "Davangere",
            "Shivamogga", "Ballari", "Raichur", "Bidar", "Kalaburagi",
            "Vijayapura", "Udupi", "Karwar", "Ramanagara", "Gadag"
        )

        val adapter = ArrayAdapter(
            this,
            android.R.layout.simple_spinner_dropdown_item,
            stations
        )
        spinner.adapter = adapter

        btnPlatform.setOnClickListener {
            val station = spinner.selectedItem.toString()

            val platform = when (station) {
                "Bengaluru" -> "Platform 5"
                "Mysuru" -> "Platform 3"
                "Mandya" -> "Platform 2"
                "Tumakuru" -> "Platform 1"
                "Hassan" -> "Platform 2"
                "Mangalore" -> "Platform 4"
                "Hubli" -> "Platform 3"
                "Dharwad" -> "Platform 1"
                "Belagavi" -> "Platform 2"
                "Davangere" -> "Platform 3"
                "Shivamogga" -> "Platform 1"
                "Ballari" -> "Platform 2"
                "Raichur" -> "Platform 1"
                "Bidar" -> "Platform 2"
                "Kalaburagi" -> "Platform 4"
                "Vijayapura" -> "Platform 2"
                "Udupi" -> "Platform 1"
                "Karwar" -> "Platform 1"
                "Ramanagara" -> "Platform 2"
                "Gadag" -> "Platform 1"
                else -> "Platform not available"
            }

            resultText.text = "Train arriving at $platform\nStation: $station"
        }

        btnCoach.setOnClickListener {
            resultText.text = "General Coach is at the front side"
        }

        btnAlarm.setOnClickListener {
            val selectedStation = spinner.selectedItem.toString()
            val locationManager =
                getSystemService(Context.LOCATION_SERVICE) as LocationManager

            if (checkSelfPermission(Manifest.permission.ACCESS_FINE_LOCATION)
                == PackageManager.PERMISSION_GRANTED
            ) {
                val currentLocation =
                    locationManager.getLastKnownLocation(LocationManager.GPS_PROVIDER)

                if (currentLocation != null) {
                    val destination = Location(selectedStation)

                    when (selectedStation) {
                        "Bengaluru" -> {
                            destination.latitude = 12.9716
                            destination.longitude = 77.5946
                        }
                        "Mysuru" -> {
                            destination.latitude = 12.2958
                            destination.longitude = 76.6394
                        }
                        "Mandya" -> {
                            destination.latitude = 12.5218
                            destination.longitude = 76.8951
                        }
                        "Tumakuru" -> {
                            destination.latitude = 13.3409
                            destination.longitude = 77.1010
                        }
                        "Hassan" -> {
                            destination.latitude = 13.0072
                            destination.longitude = 76.0962
                        }
                        "Mangalore" -> {
                            destination.latitude = 12.9141
                            destination.longitude = 74.8560
                        }
                        "Hubli" -> {
                            destination.latitude = 15.3647
                            destination.longitude = 75.1240
                        }
                        "Dharwad" -> {
                            destination.latitude = 15.4589
                            destination.longitude = 75.0078
                        }
                        "Belagavi" -> {
                            destination.latitude = 15.8497
                            destination.longitude = 74.4977
                        }
                        "Davangere" -> {
                            destination.latitude = 14.4644
                            destination.longitude = 75.9218
                        }
                        "Shivamogga" -> {
                            destination.latitude = 13.9299
                            destination.longitude = 75.5681
                        }
                        "Ballari" -> {
                            destination.latitude = 15.1394
                            destination.longitude = 76.9214
                        }
                        "Raichur" -> {
                            destination.latitude = 16.2076
                            destination.longitude = 77.3463
                        }
                        "Bidar" -> {
                            destination.latitude = 17.9133
                            destination.longitude = 77.5301
                        }
                        "Kalaburagi" -> {
                            destination.latitude = 17.3297
                            destination.longitude = 76.8343
                        }
                        "Vijayapura" -> {
                            destination.latitude = 16.8302
                            destination.longitude = 75.7100
                        }
                        "Udupi" -> {
                            destination.latitude = 13.3409
                            destination.longitude = 74.7421
                        }
                        "Karwar" -> {
                            destination.latitude = 14.8185
                            destination.longitude = 74.1416
                        }
                        "Ramanagara" -> {
                            destination.latitude = 12.7210
                            destination.longitude = 77.2812
                        }
                        "Gadag" -> {
                            destination.latitude = 15.4315
                            destination.longitude = 75.6355
                        }
                    }

                    val distance = currentLocation.distanceTo(destination)

                    if (distance <= 100000) {
                        resultText.text =
                            "You are near $selectedStation!\nDistance: ${distance.toInt()} meters"

                        val mediaPlayer = MediaPlayer.create(this, R.raw.alarm)
                        mediaPlayer.start()

                        showNotification()
                    } else {
                        resultText.text =
                            "Distance to $selectedStation:\n${distance.toInt()} meters"
                    }
                } else {
                    resultText.text = "Turn ON GPS and try again."
                }
            }
        }

        btnLogout.setOnClickListener {
            val sharedPreferences = getSharedPreferences("LoginData", MODE_PRIVATE)
            val editor = sharedPreferences.edit()
            editor.clear()
            editor.apply()

            val intent = Intent(this, LoginActivity::class.java)
            startActivity(intent)
            finish()
        }

        btnMap.setOnClickListener {
            val station = spinner.selectedItem.toString()
            val mapUri = Uri.parse("geo:0,0?q=$station Railway Station Karnataka")
            val intent = Intent(Intent.ACTION_VIEW, mapUri)
            intent.setPackage("com.google.android.apps.maps")
            startActivity(intent)
        }

        btnBookTicket.setOnClickListener {
            val intent = Intent(this, TicketBookingActivity::class.java)
            startActivity(intent)
        }
    }

    fun showNotification() {
        val channelId = "railubuddy_channel"

        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
            val channel = NotificationChannel(
                channelId,
                "RailuBuddy Alerts",
                NotificationManager.IMPORTANCE_HIGH
            )

            val manager = getSystemService(NotificationManager::class.java)
            manager.createNotificationChannel(channel)
        }

        val builder = NotificationCompat.Builder(this, channelId)
            .setSmallIcon(android.R.drawable.ic_dialog_info)
            .setContentTitle("Namma Railu Buddy 🚆")
            .setContentText("You are near your station!")
            .setPriority(NotificationCompat.PRIORITY_HIGH)
            .setAutoCancel(true)

        NotificationManagerCompat.from(this).notify(1, builder.build())
    }
}