package com.example.cowork.gate

import android.app.Application
import android.util.Log

class App : Application() {
    override fun onCreate() {
        super.onCreate()
        FaceSdk.start(this) { ok, message -> Log.i("door-face-reader", "engine ready=$ok ($message)") }
    }
}
