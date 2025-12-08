package avd.fsa.inventoryapp

import android.app.Application
import avd.fsa.inventoryapp.data.AppContainer
import avd.fsa.inventoryapp.data.AppDataContainer

class InventoryApplication : Application() {

    /**
     * AppContainer instance used by the rest of classes to obtain dependencies
     */
    lateinit var container: AppContainer

    override fun onCreate() {
        super.onCreate()
        container = AppDataContainer(this)
    }
}