package com.example.ac_basic_map;

import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.preference.PreferenceManager;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.content.ContextCompat;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import org.osmdroid.config.Configuration;
import org.osmdroid.tileprovider.tilesource.TileSourceFactory;
import org.osmdroid.util.GeoPoint;
import org.osmdroid.views.MapView;
import org.osmdroid.views.overlay.Marker;

import java.util.ArrayList;
import java.util.List;

public class MainActivity extends AppCompatActivity {
    private MapView mapView;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        Configuration.getInstance().load(this, PreferenceManager.getDefaultSharedPreferences(this));
        setContentView(R.layout.activity_main);

        mapView = findViewById(R.id.mapView);
        setupMap();
        addCustomMarkers();
    }

    private void setupMap() {
        mapView.setTileSource(TileSourceFactory.MAPNIK);
        mapView.setBuiltInZoomControls(true);
        mapView.setMultiTouchControls(true);
        GeoPoint startPoint = new GeoPoint(-17.783327, -63.182140);
        mapView.getController().setZoom(13.0);
        mapView.getController().setCenter(startPoint);
    }

    private void addCustomMarkers() {
        List<MarkerData> locations = new ArrayList<>();
        locations.add(new MarkerData(-17.783327, -63.182140, "Plaza 24 de Septiembre"));
        locations.add(new MarkerData(-17.768005, -63.089422, "Casa Flia. Mendieta"));
        locations.add(new MarkerData(-17.805097, -63.072345, "Casa Tia Magaly"));
        locations.add(new MarkerData(-17.817545, -63.105706, "Casa Tia Jhanet"));
        locations.add(new MarkerData(-17.777794, -63.093285, "Casa Sra. Enamorada"));
        locations.add(new MarkerData(-17.782983, -63.009483, "Casa Tio Freddy"));
        locations.add(new MarkerData(-17.773389, -63.164845, "Casa Tio Herlan"));
        locations.add(new MarkerData(-17.801050, -63.222440, "Casa Tia Edith"));
        locations.add(new MarkerData(-17.876628, -63.169566, "Casa Tia Amalia"));
        locations.add(new MarkerData(-17.819379, -63.199440, "Casa Primo Saul"));
        locations.add(new MarkerData(-18.246027, -63.192047, "Casa Tia Josefa"));
        Drawable customIcon = resizeMarkerIcon(R.drawable.marker, 90, 90);
        for (MarkerData location : locations) {
            Marker marker = new Marker(mapView);

            // Establecer la posición
            marker.setPosition(new GeoPoint(location.latitude, location.longitude));

            // Establecer el icono personalizado
            if (customIcon != null) {
                marker.setIcon(customIcon);
            }

            // Establecer título y descripción
            marker.setTitle(location.title);

            // Configurar el punto de anclaje del icono
            // (0.5f, 1.0f) significa centrado horizontalmente y en la parte inferior
            marker.setAnchor(Marker.ANCHOR_CENTER, Marker.ANCHOR_BOTTOM);

            // Agregar el marcador al mapa
            mapView.getOverlays().add(marker);
        }
        // Actualizar el mapa
        mapView.invalidate();
    }

    private Drawable resizeMarkerIcon(int drawableId, int width, int height) {
        Drawable drawable = ContextCompat.getDrawable(this, drawableId);
        if (drawable != null) {
            android.graphics.Bitmap bitmap = android.graphics.Bitmap.createBitmap(
                    drawable.getIntrinsicWidth(),
                    drawable.getIntrinsicHeight(),
                    android.graphics.Bitmap.Config.ARGB_8888
            );
            android.graphics.Canvas canvas = new android.graphics.Canvas(bitmap);
            drawable.setBounds(0, 0, canvas.getWidth(), canvas.getHeight());
            drawable.draw(canvas);

            // Redimensionar el bitmap
            android.graphics.Bitmap resizedBitmap = android.graphics.Bitmap.createScaledBitmap(
                    bitmap, width, height, false
            );

            return new android.graphics.drawable.BitmapDrawable(getResources(), resizedBitmap);
        }
        return null;
    }

    @Override
    protected void onResume() {
        super.onResume();
        if (mapView != null) {
            mapView.onResume();
        }
    }

    @Override
    protected void onPause() {
        super.onPause();
        if (mapView != null) {
            mapView.onPause();
        }
    }

    // Clase auxiliar para almacenar datos de marcadores
    private static class MarkerData {
        double latitude;
        double longitude;
        String title;


        MarkerData(double lat, double lon, String title) {
            this.latitude = lat;
            this.longitude = lon;
            this.title = title;
        }
    }
}