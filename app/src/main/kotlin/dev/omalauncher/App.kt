package dev.omalauncher

import android.app.Application
import dev.omalauncher.nav.GestureNav
import dev.omalauncher.nav.PhoneNavBar
import android.content.Context
import android.content.res.Configuration
import android.content.res.Resources
import dev.omalauncher.system.AppLanguage
import dev.omalauncher.widgets.lang.MeshKernels
import dev.omalauncher.widgets.render.NativeMeshKernel

class App : Application() {
    val runtime by lazy { Runtime(this) }

    val gestureNav by lazy { GestureNav(this) }

    override fun onCreate() {
        super.onCreate()
        PhoneNavBar.repair(this)
        MeshKernels.kernel = NativeMeshKernel
    }

    override fun attachBaseContext(base: Context) {
        super.attachBaseContext(base)
        AppLanguage.load(this, base)
    }

    override fun getResources(): Resources = AppLanguage.resources(baseContext, super.getResources())

    override fun onConfigurationChanged(newConfig: Configuration) {
        // Android has set the default Locale back to the phone's.
        AppLanguage.applyDefault()
        super.onConfigurationChanged(newConfig)
    }
}
