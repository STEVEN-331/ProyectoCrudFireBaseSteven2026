package com.example.proyectosteven2026;

import android.app.Application;
import com.google.firebase.database.FirebaseDatabase;

public class MyApplication extends Application {

    @Override
    public void onCreate() {
        super.onCreate();

        // ACTIVAR PERSISTENCIA LOCAL (OFFLINE)
        FirebaseDatabase.getInstance().setPersistenceEnabled(true);
    }
}