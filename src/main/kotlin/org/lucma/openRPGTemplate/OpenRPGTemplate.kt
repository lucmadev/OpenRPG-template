package org.lucma.openRPGTemplate

import org.bukkit.Bukkit
import org.bukkit.plugin.java.JavaPlugin
import org.lucma.openRPG.api.OpenRPGAPI

class OpenRPGTemplate : JavaPlugin() {

    override fun onEnable() {
        val api = Bukkit.getServicesManager().load(OpenRPGAPI::class.java)

        if (api == null) {
            logger.warning("openRPG not found — addon disabled")
            Bukkit.getPluginManager().disablePlugin(this)
            return
        }

        logger.info("OpenRPG-Template addon enabled!")
        registerAddonContent(api)
    }

    override fun onDisable() {
        logger.info("OpenRPG-Template addon disabled!")
    }

    private fun registerAddonContent(api: OpenRPGAPI) {
        // ─── Register your classes, conditions, effects & skills here ───
        //
        // Example:
        //
        //   api.registerClass(MyClass())
        //   api.registerCondition("my_condition") { MyCondition(it) }
        //   api.registerEffect("my_effect") { MyEffect(it) }
        //   api.registerSkill(mySkillNode)
    }
}
