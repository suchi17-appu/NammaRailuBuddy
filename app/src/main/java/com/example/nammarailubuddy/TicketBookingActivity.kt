package com.example.nammarailubuddy

import android.app.Activity
import android.os.Bundle
import android.widget.*

class TicketBookingActivity : Activity() {

    lateinit var passengerNameInput: EditText
    lateinit var fromStationSpinner: Spinner
    lateinit var toStationSpinner: Spinner
    lateinit var dateInput: EditText
    lateinit var trainTypeSpinner: Spinner
    lateinit var btnConfirmBooking: Button
    lateinit var ticketResultText: TextView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_ticket_booking)

        passengerNameInput = findViewById(R.id.passengerNameInput)
        fromStationSpinner = findViewById(R.id.fromStationSpinner)
        toStationSpinner = findViewById(R.id.toStationSpinner)
        dateInput = findViewById(R.id.dateInput)
        trainTypeSpinner = findViewById(R.id.trainTypeSpinner)
        btnConfirmBooking = findViewById(R.id.btnConfirmBooking)
        ticketResultText = findViewById(R.id.ticketResultText)

        val stations = arrayOf(
            "Bengaluru", "Mysuru", "Mandya", "Tumakuru", "Hassan",
            "Mangalore", "Hubli", "Dharwad", "Belagavi", "Davangere"
        )

        val trainTypes = arrayOf(
            "Express", "Superfast", "Passenger", "Intercity"
        )

        fromStationSpinner.adapter =
            ArrayAdapter(this, android.R.layout.simple_spinner_dropdown_item, stations)

        toStationSpinner.adapter =
            ArrayAdapter(this, android.R.layout.simple_spinner_dropdown_item, stations)

        trainTypeSpinner.adapter =
            ArrayAdapter(this, android.R.layout.simple_spinner_dropdown_item, trainTypes)

        btnConfirmBooking.setOnClickListener {
            val name = passengerNameInput.text.toString()
            val from = fromStationSpinner.selectedItem.toString()
            val to = toStationSpinner.selectedItem.toString()
            val date = dateInput.text.toString()
            val trainType = trainTypeSpinner.selectedItem.toString()

            if (name.isEmpty() || date.isEmpty()) {
                Toast.makeText(this, "Please enter name and date", Toast.LENGTH_SHORT).show()
            } else if (from == to) {
                Toast.makeText(this, "From and To station cannot be same", Toast.LENGTH_SHORT).show()
            } else {
                ticketResultText.text =
                    "✅ Ticket Booked Successfully\n\n" +
                            "Passenger: $name\n" +
                            "From: $from\n" +
                            "To: $to\n" +
                            "Date: $date\n" +
                            "Train Type: $trainType\n" +
                            "Status: Confirmed"
            }
        }
    }
}