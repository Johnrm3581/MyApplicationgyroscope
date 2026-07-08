package com.example.myapplicationgyroscope

import android.content.Context
import android.hardware.Sensor
import android.hardware.SensorEvent
import android.hardware.SensorEventListener
import android.hardware.SensorManager
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import android.widget.TextView

class GyroscopeDemo : AppCompatActivity(), SensorEventListener {

    private lateinit var sensorManager: SensorManager
    private var gyroscope: Sensor? = null

    private lateinit var xAxisTextView: TextView
    private lateinit var yAxisTextView: TextView
    private lateinit var zAxisTextView: TextView
    private lateinit var statusTextView: TextView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_gyroscope)

        // Initialize TextViews
        xAxisTextView = findViewById(R.id.xAxisValue)
        yAxisTextView = findViewById(R.id.yAxisValue)
        zAxisTextView = findViewById(R.id.zAxisValue)
        statusTextView = findViewById(R.id.statusText)

        // Get SensorManager
        sensorManager = getSystemService(Context.SENSOR_SERVICE) as SensorManager

        // Get gyroscope sensor
        gyroscope = sensorManager.getDefaultSensor(Sensor.TYPE_GYROSCOPE)

        // Check if gyroscope exists
        if (gyroscope == null) {
            statusTextView.text = "Gyroscope sensor not available on this device"
        } else {
            statusTextView.text = "Gyroscope sensor found: ${gyroscope!!.name}"
        }
    }

    // Called when activity resumes - start listening to sensor
    override fun onResume() {
        super.onResume()
        gyroscope?.let {
            sensorManager.registerListener(this, it, SensorManager.SENSOR_DELAY_NORMAL)
            statusTextView.text = "Listening to gyroscope..."
        }
    }

    // Called when activity pauses - stop listening to save battery
    override fun onPause() {
        super.onPause()
        sensorManager.unregisterListener(this)
        statusTextView.text = "Sensor paused"
    }

    // Called when sensor values change
    override fun onSensorChanged(event: SensorEvent?) {
        if (event?.sensor?.type == Sensor.TYPE_GYROSCOPE) {
            // Gyroscope values are in radians per second
            val xAxis = event.values[0]
            val yAxis = event.values[1]
            val zAxis = event.values[2]

            // Update UI with sensor values (rounded to 2 decimal places)
            xAxisTextView.text = "X-Axis: %.2f rad/s".format(xAxis)
            yAxisTextView.text = "Y-Axis: %.2f rad/s".format(yAxis)
            zAxisTextView.text = "Z-Axis: %.2f rad/s".format(zAxis)
        }
    }

    // Required by SensorEventListener - not used in this demo
    override fun onAccuracyChanged(sensor: Sensor?, accuracy: Int) {
        // Can log accuracy changes here if needed
    }
}
