package com.example.allexampleapp.acara33;

import android.os.Bundle;
import androidx.fragment.app.FragmentActivity;
import com.google.android.gms.maps.CameraUpdateFactory;
import com.google.android.gms.maps.GoogleMap;
import com.google.android.gms.maps.OnMapReadyCallback;
import com.google.android.gms.maps.SupportMapFragment;
import com.google.android.gms.maps.model.LatLng;
import com.google.android.gms.maps.model.MarkerOptions;
import com.example.allexampleapp.R;

public class MapsActivity extends FragmentActivity implements OnMapReadyCallback {

    private GoogleMap mMap;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_maps);

        SupportMapFragment mapFragment = (SupportMapFragment) getSupportFragmentManager()
                .findFragmentById(R.id.map);
        if (mapFragment != null) {
            mapFragment.getMapAsync(this);
        }
    }

    @Override
    public void onMapReady(GoogleMap googleMap) {
        mMap = googleMap;

        // Lokasi BKPM Jakarta
        LatLng jakarta = new LatLng(-6.2088, 106.8456);
        mMap.addMarker(new MarkerOptions()
                .position(jakarta)
                .title("Kantor BKPM Jakarta"));

        // Set camera awal dengan zoom level 12
        mMap.moveCamera(CameraUpdateFactory.newLatLngZoom(jakarta, 12));

        // Aktifkan kontrol UI
        mMap.getUiSettings().setZoomControlsEnabled(true);   // tombol + dan -
        mMap.getUiSettings().setZoomGesturesEnabled(true);    // pinch/double-tap zoom
        mMap.getUiSettings().setScrollGesturesEnabled(true);  // geser peta

        // Batasi zoom agar tidak terlalu dekat atau jauh
        mMap.setMinZoomPreference(10);  // zoom paling jauh keluar
        mMap.setMaxZoomPreference(18);  // zoom paling dekat
    }
}
