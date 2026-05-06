package com.example.week12_2026_myo_01;

import android.graphics.Color;
import android.hardware.Sensor;
import android.hardware.SensorEvent;
import android.hardware.SensorEventListener;
import android.hardware.SensorManager;
import android.os.Bundle;
import android.util.Log;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity implements SensorEventListener {

    TextView  tvX;
    Boolean color=true;
    TextView  tvY;
    TextView  tvZ;
    SensorManager mSensorManager;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
        mSensorManager=(SensorManager) getSystemService(SENSOR_SERVICE);
        //list all sensor and vendors

        for(Sensor s:mSensorManager.getSensorList(Sensor.TYPE_ALL)){

            Log.d("SENSOR","Type: "+ s.getStringType()+", TypeNumber "+s.getType()+", Name: "+s.getName()+", Vendor:" +s.getVendor()+", Version: "+s.getVersion());

        }
        tvX = (TextView) findViewById(R.id.tvX);
        tvY=(TextView) findViewById(R.id.tvY);
        tvZ=(TextView) findViewById(R.id.tvZ);


    }

    @Override
    public void onAccuracyChanged(Sensor sensor, int accuracy) {

    }

    long lastUpdate = 0;
    @Override
    public void onSensorChanged(SensorEvent event) {
        float x=event.values[0];
        float y=event.values[1];
        float z=event.values[2];



       float accelerationSquareRoot = (float) Math.sqrt((x * x + y * y + z * z)/
               (SensorManager.GRAVITY_EARTH * SensorManager.GRAVITY_EARTH));
        tvX.setText(accelerationSquareRoot+" X: "+event.values[0]);
        tvY.setText(accelerationSquareRoot+"Y: "+event.values[1]);
        tvZ.setText(accelerationSquareRoot+"Z: "+event.values[2]);
        long actualTime = event.timestamp;

        if(accelerationSquareRoot>=2){

            if (actualTime - lastUpdate < 200) {
                return;
            }
            lastUpdate = actualTime;
            Toast.makeText(this, "Device was shuffed", Toast.LENGTH_SHORT)
                    .show();
            if (color) {
                tvX.setBackgroundColor(Color.GREEN);
                tvY.setBackgroundColor(Color.GREEN);
                tvZ.setBackgroundColor(Color.GREEN);
            } else {
                tvX.setBackgroundColor(Color.RED);
                tvY.setBackgroundColor(Color.RED);
                tvZ.setBackgroundColor(Color.RED);
            }
            color = !color;



        }

    }

    @Override
    protected void onPause() {
        super.onPause();
        mSensorManager.unregisterListener(this);
    }

    @Override
    protected void onResume() {
        super.onResume();
        mSensorManager.registerListener(this,
                mSensorManager.getDefaultSensor(Sensor.TYPE_ACCELEROMETER),
                SensorManager.SENSOR_DELAY_NORMAL);



    }
}