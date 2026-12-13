package com.axiom.durakmod

import android.app.Application

class ModApp : Application() {
    var modMenuService: ModMenuService? = null
    var screenCaptureService: ScreenCaptureService? = null

    fun requestScan() {
        screenCaptureService?.captureOnce { bitmap ->
            OcrHelper().processBitmap(bitmap) { text ->
                modMenuService?.updateResult(text)
            }
        }
    }
}
