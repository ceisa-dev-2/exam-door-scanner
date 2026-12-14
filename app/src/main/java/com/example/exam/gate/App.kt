package com.example.exam.gate

import android.app.Application
import android.util.Log

class App : Application() {
    override fun onCreate() {
        super.onCreate()
        FaceSdk.start(this) { ok, message -> Log.i("exam-door-scanner", "engine ready=$ok ($message)") }
    }
}
