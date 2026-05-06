package com.example.week12_2026_myo_01;

import android.hardware.Sensor;
import android.hardware.SensorManager;
import android.os.Bundle;
import android.util.Log;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {

    TextView  tvX;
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

            Log.d("SENSOR","Type: "+ s.getType()+", Name: "+s.getName()+", Vendor:" +s.getVendor()+", Version: "+s.getVersion());

        }
        tvX = (TextView) findViewById(R.id.tvX);
        tvY=(TextView) findViewById(R.id.tvY);
        tvZ=(TextView) findViewById(R.id.tvZ);


    }
}