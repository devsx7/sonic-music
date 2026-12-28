package com.metrolist.shared.utils

import com.metrolist.shared.BuildConfig

// SONIC: crash reporting is switched off. Re-enable only with your own reporting account.
fun isCrashReportingAvailable(appVersion: String = BuildConfig.APP_VERSION): Boolean = false
