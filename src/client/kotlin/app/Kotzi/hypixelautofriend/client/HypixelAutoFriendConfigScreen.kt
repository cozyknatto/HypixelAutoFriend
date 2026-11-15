package app.Kotzi.hypixelautofriend.client

import net.minecraft.client.gui.GuiGraphicsExtractor
import net.minecraft.client.gui.components.Button
import net.minecraft.client.gui.components.Checkbox
import net.minecraft.client.gui.screens.Screen
import net.minecraft.network.chat.Component

class HypixelAutoFriendConfigScreen(parent: Screen?) : Screen(Component.literal("Hypixel Auto Friend")) {

    companion object {
        fun create(parent: Screen?): Screen = HypixelAutoFriendConfigScreen(parent)
    }

    private val parentScreen: Screen? = parent

    override fun init() {
        super.init()
        val centerX = width / 2
        val startY = height / 4

        // Auto Friend Enabled
        addRenderableWidget(
            Checkbox.builder(
                Component.literal("Automatically accept friend requests"),
                font
            )
                .pos(centerX - 155, startY)
                .selected(HypixelAutoFriendConfig.autoFriendEnabled)
                .onValueChange { _, value ->
                    HypixelAutoFriendConfig.autoFriendEnabled = value
                }
                .build()
        )

        // Hide Friend Request Message
        addRenderableWidget(
            Checkbox.builder(
                Component.literal("Hide friend request message in chat"),
                font
            )
                .pos(centerX - 155, startY + 24)
                .selected(HypixelAutoFriendConfig.hideFriendRequestMessage)
                .onValueChange { _, value ->
                    HypixelAutoFriendConfig.hideFriendRequestMessage = value
                }
                .build()
        )

        // Only on Hypixel
        addRenderableWidget(
            Checkbox.builder(
                Component.literal("Only when connected to Hypixel (recommended)"),
                font
            )
                .pos(centerX - 155, startY + 48)
                .selected(HypixelAutoFriendConfig.onlyOnHypixel)
                .onValueChange { _, value ->
                    HypixelAutoFriendConfig.onlyOnHypixel = value
                }
                .build()
        )

        // Done button
        addRenderableWidget(
            Button.builder(Component.literal("Done")) { _ ->
                minecraft.gui.setScreen(parentScreen)
            }.bounds(centerX - 100, startY + 84, 200, 20).build()
        )
    }

    override fun extractBackground(context: GuiGraphicsExtractor, mouseX: Int, mouseY: Int, delta: Float) {
        context.fill(0, 0, width, height, 0xC0_10_10_10.toInt())
    }

    override fun extractRenderState(context: GuiGraphicsExtractor, mouseX: Int, mouseY: Int, delta: Float) {
        super.extractRenderState(context, mouseX, mouseY, delta)
        context.centeredText(font, title, width / 2, 20, 0xFFFFFF)
    }

    override fun removed() {
        HypixelAutoFriendConfig.save()
    }

    override fun onClose() {
        minecraft.gui.setScreen(parentScreen)
    }
}
