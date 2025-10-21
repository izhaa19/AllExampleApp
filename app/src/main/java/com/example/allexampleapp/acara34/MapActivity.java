package com.example.allexampleapp.acara34;

import android.Manifest;
import android.annotation.SuppressLint;
import android.content.pm.PackageManager;
import android.location.Location;
import android.os.Bundle;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.core.app.ActivityCompat;
import androidx.fragment.app.FragmentActivity;

import com.example.allexampleapp.R;
import com.google.android.gms.location.FusedLocationProviderClient;
import com.google.android.gms.location.LocationCallback;
import com.google.android.gms.location.LocationRequest;
import com.google.android.gms.location.LocationResult;
import com.google.android.gms.location.LocationServices;
import com.google.android.gms.maps.CameraUpdateFactory;
import com.google.android.gms.maps.GoogleMap;
import com.google.android.gms.maps.OnMapReadyCallback;
import com.google.android.gms.maps.SupportMapFragment;
import com.google.android.gms.maps.model.LatLng;
import com.google.android.gms.maps.model.Marker;
import com.google.android.gms.maps.model.MarkerOptions;

public class MapActivity extends FragmentActivity implements OnMapReadyCallback {

    private GoogleMap mMap;
    private Marker currentMarker = null;
    private FusedLocationProviderClient fusedLocationClient;
    private LocationCallback locationCallback;
    private Location lastLocation;

    private static final int LOCATION_PERMISSION_REQUEST_CODE = 1;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.acara34_activitymaps);

        SupportMapFragment mapFragment = (SupportMapFragment) getSupportFragmentManager()
                .findFragmentById(R.id.map);
        if (mapFragment != null) {
            mapFragment.getMapAsync(this);
        }

        fusedLocationClient = LocationServices.getFusedLocationProviderClient(this);
    }

    @Override
    public void onMapReady(GoogleMap googleMap) {
        mMap = googleMap;

        mMap.getUiSettings().setZoomControlsEnabled(true);

        // Listener klik di map untuk pindahkan marker manual
        mMap.setOnMapClickListener(latLng -> {
            if (currentMarker != null) currentMarker.remove();

            currentMarker = mMap.addMarker(new MarkerOptions()
                    .position(latLng)
                    .title("Lokasi dipilih"));

            mMap.animateCamera(CameraUpdateFactory.newLatLngZoom(latLng, 15));

            Toast.makeText(
                    MapActivity.this,
                    "Changed Location!\nLat: " + latLng.latitude + ", Lng: " + latLng.longitude,
                    Toast.LENGTH_SHORT
            ).show();
        });

        startLocationUpdates();
    }

    @SuppressLint("MissingPermission")
    private void startLocationUpdates() {
        if (ActivityCompat.checkSelfPermission(this, Manifest.permission.ACCESS_FINE_LOCATION) != PackageManager.PERMISSION_GRANTED &&
                ActivityCompat.checkSelfPermission(this, Manifest.permission.ACCESS_COARSE_LOCATION) != PackageManager.PERMISSION_GRANTED) {
            ActivityCompat.requestPermissions(
                    this,
                    new String[]{Manifest.permission.ACCESS_FINE_LOCATION, Manifest.permission.ACCESS_COARSE_LOCATION},
                    LOCATION_PERMISSION_REQUEST_CODE
            );
            return;
        }

        LocationRequest locationRequest = LocationRequest.create()
                .setInterval(5000) // update tiap 5 detik
                .setFastestInterval(2000)
                .setPriority(LocationRequest.PRIORITY_HIGH_ACCURACY);

        locationCallback = new LocationCallback() {
            @Override
            public void onLocationResult(@NonNull LocationResult locationResult) {
                if (locationResult == null) return;

                for (Location location : locationResult.getLocations()) {
                    LatLng newLoc = new LatLng(location.getLatitude(), location.getLongitude());

                    // Jika marker belum ada → pertama kali
                    if (currentMarker == null) {
                        currentMarker = mMap.addMarker(new MarkerOptions()
                                .position(newLoc)
                                .title("Lokasi Saat Ini"));
                        mMap.moveCamera(CameraUpdateFactory.newLatLngZoom(newLoc, 15));

                        Toast.makeText(
                                MapActivity.this,
                                "Changed Location!\nLat: " + location.getLatitude() +
                                        ", Lng: " + location.getLongitude(),
                                Toast.LENGTH_SHORT
                        ).show();

                        lastLocation = location;
                    } else {
                        // Jika pindah lebih dari 50 meter
                        if (lastLocation == null || location.distanceTo(lastLocation) > 50) {
                            lastLocation = location;
                            Toast.makeText(
                                    MapActivity.this,
                                    "Changed Location!\nLat: " + location.getLatitude() +
                                            ", Lng: " + location.getLongitude(),
                                    Toast.LENGTH_SHORT
                            ).show();
                        }
                    }
                }
            }
        };

        fusedLocationClient.requestLocationUpdates(locationRequest, locationCallback, null);
    }

    @Override
    protected void onPause() {
        super.onPause();
        if (fusedLocationClient != null && locationCallback != null) {
            fusedLocationClient.removeLocationUpdates(locationCallback);
        }
    }

    @Override
    protected void onResume() {
        super.onResume();
        startLocationUpdates();
    }

    // Handle permission result
    @Override
    public void onRequestPermissionsResult(int requestCode, @NonNull String[] permissions, @NonNull int[] grantResults) {
        super.onRequestPermissionsResult(requestCode, permissions, grantResults);
        if (requestCode == LOCATION_PERMISSION_REQUEST_CODE) {
            if (grantResults.length > 0 && grantResults[0] == PackageManager.PERMISSION_GRANTED) {
                startLocationUpdates();
            } else {
                Toast.makeText(this, "Permission lokasi diperlukan", Toast.LENGTH_SHORT).show();
            }
        }
    }
}
