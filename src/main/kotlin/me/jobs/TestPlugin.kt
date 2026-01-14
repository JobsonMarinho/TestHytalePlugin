package me.jobs

import com.hypixel.hytale.server.core.plugin.JavaPlugin
import com.hypixel.hytale.server.core.plugin.JavaPluginInit

class TestPlugin(init: JavaPluginInit) : JavaPlugin(init) {

    override fun setup() {
        entityStoreRegistry.registerSystem(BreakBlockEventSystem()) // Register "Break Block Event" casted by players
    }

    override fun shutdown() {
        // If you need to do any cleanup on plugin shutdown, do it here
    }

}