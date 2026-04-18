package app.Kotzi.hypixelautofriend.client

import com.terraformersmc.modmenu.api.ConfigScreenFactory
import com.terraformersmc.modmenu.api.ModMenuApi
import net.minecraft.client.gui.screens.Screen

class HypixelAutoFriendModMenuApi : ModMenuApi {

    override fun getModConfigScreenFactory(): ConfigScreenFactory<Screen> {
        return ConfigScreenFactory { parent -> HypixelAutoFriendConfigScreen.create(parent) }
    }
}
