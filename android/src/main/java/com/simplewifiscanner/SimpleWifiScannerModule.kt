package com.simplewifiscanner

import com.facebook.react.bridge.ReactApplicationContext

class SimpleWifiScannerModule(reactContext: ReactApplicationContext) :
  NativeSimpleWifiScannerSpec(reactContext) {

  override fun multiply(a: Double, b: Double): Double {
    return a * b
  }

  companion object {
    const val NAME = NativeSimpleWifiScannerSpec.NAME
  }
}
