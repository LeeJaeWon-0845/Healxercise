package com.example.healxercise;

import android.Manifest;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.location.Address;
import android.location.Geocoder;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.app.ActivityCompat;
import androidx.core.content.ContextCompat;

import com.google.android.gms.maps.CameraUpdateFactory;
import com.google.android.gms.maps.GoogleMap;
import com.google.android.gms.maps.MapFragment;
import com.google.android.gms.maps.OnMapReadyCallback;
import com.google.android.gms.maps.model.LatLng;
import com.google.android.gms.maps.model.Marker;
import com.google.android.gms.maps.model.MarkerOptions;

import java.io.IOException;
import java.util.List;

public class Googlemap_matching extends AppCompatActivity implements OnMapReadyCallback {
    MapFragment mapFragment;
    GoogleMap gMap;
    EditText search;
    Button searchbtn;
    private Marker selectedMarker;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.google_matching);
        ActivityCompat.requestPermissions(this, new String[]{Manifest.permission.ACCESS_FINE_LOCATION}, MODE_PRIVATE);


        search = findViewById(R.id.searchaddress);
        searchbtn = findViewById(R.id.set_btn);
        mapFragment = (MapFragment) getFragmentManager().findFragmentById(R.id.map);
        mapFragment.getMapAsync(this);
    }

    private void searchAddress() {
        String address = search.getText().toString();

        Geocoder geocoder = new Geocoder(this);
        try {
            List<Address> addressList = geocoder.getFromLocationName(address, 1);
            if (addressList != null && !addressList.isEmpty()) {
                Address foundaddress = addressList.get(0);

                String detailedAddress = foundaddress.getAddressLine(0);

                double latitude = foundaddress.getLatitude();
                double longitude = foundaddress.getLongitude();
                LatLng latLng = new LatLng(latitude, longitude);

                gMap.moveCamera(CameraUpdateFactory.newLatLngZoom(latLng, 15f));
                Marker marker = gMap.addMarker(new MarkerOptions().position(latLng).title(detailedAddress));
                marker.showInfoWindow();
                marker.setTag(detailedAddress);
                selectedMarker = marker;

                Toast.makeText(Googlemap_matching.this, "마커를 누르면 주소가 지정됩니다!", Toast.LENGTH_LONG).show();

            } else {
                Toast.makeText(this, "주소를 찾을 수 없습니다.", Toast.LENGTH_LONG).show();
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    @Override
    public void onMapReady(@NonNull GoogleMap googleMap) {
        gMap = googleMap;
        LatLng location = new LatLng(37.584, 126.925);
        gMap.moveCamera(CameraUpdateFactory.newLatLngZoom(location, 15));
        gMap.getUiSettings().setZoomControlsEnabled(true);

        //현재위치 핸들링을 위한 동적 권한 수락 요청
        if (ActivityCompat.checkSelfPermission(this, Manifest.permission.ACCESS_FINE_LOCATION) != PackageManager.PERMISSION_GRANTED) {
            ActivityCompat.requestPermissions(this, new String[]{Manifest.permission.ACCESS_FINE_LOCATION}, MODE_PRIVATE);
        } else {
            gMap.setMyLocationEnabled(true);
            gMap.getUiSettings().setMyLocationButtonEnabled(true);
        }

        gMap.setOnMarkerClickListener(new GoogleMap.OnMarkerClickListener() {
            @Override
            public boolean onMarkerClick(@NonNull Marker marker) {
                String address = (String) marker.getTag();

                if (address != null) {
                    Intent intent = new Intent();
                    intent.putExtra("selected_address", address);
                    setResult(RESULT_OK, intent);
                    finish();
                }

                return true;
            }
        });
        gMap.setOnMapClickListener(new GoogleMap.OnMapClickListener() {
            @Override
            public void onMapClick(LatLng latLng) {
                if (selectedMarker != null) {
                    selectedMarker.remove();
                    selectedMarker = null;
                }
                Geocoder geocoder = new Geocoder(Googlemap_matching.this);
                try {
                    List<Address> addressList = geocoder.getFromLocation(latLng.latitude, latLng.longitude, 1);
                    if (addressList != null && !addressList.isEmpty()) {
                        Address foundaddress = addressList.get(0);

                        String detailedAddress = foundaddress.getAddressLine(0);

                        MarkerOptions markerOptions = new MarkerOptions().position(latLng)
                                .title(detailedAddress)
                                .alpha(0.7f);
                        Marker marker = gMap.addMarker(markerOptions);
                        marker.showInfoWindow();
                        marker.setTag(detailedAddress);
                        selectedMarker = marker;

                        Toast.makeText(Googlemap_matching.this, "마커를 누르면 주소가 지정됩니다!", Toast.LENGTH_LONG).show();
                    }
                } catch (IOException e) {
                    e.printStackTrace();
                }
            }
        });
        searchbtn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                searchAddress();
            }
        });
    }
}


