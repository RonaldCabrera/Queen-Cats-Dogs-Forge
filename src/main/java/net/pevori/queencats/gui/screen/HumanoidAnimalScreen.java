package net.pevori.queencats.gui.screen;

import com.mojang.blaze3d.systems.RenderSystem;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.screens.inventory.AbstractContainerScreen;
import net.minecraft.client.gui.screens.inventory.InventoryScreen;
import net.minecraft.client.renderer.GameRenderer;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.player.Inventory;
import net.pevori.queencats.QueenCats;
import net.pevori.queencats.entity.custom.HumanoidAnimalEntity;
import net.pevori.queencats.gui.menu.HumanoidAnimalMenu;

public class HumanoidAnimalScreen extends AbstractContainerScreen<HumanoidAnimalMenu> {
    public static final ResourceLocation TEXTURE = ResourceLocation.fromNamespaceAndPath(QueenCats.MOD_ID, "textures/gui/container/humanoid_animal.png");
    private final HumanoidAnimalEntity entity;

    public HumanoidAnimalScreen(HumanoidAnimalMenu handler, Inventory inventory, Component text) {
        super(handler, inventory, text);
        this.entity = handler.getEntity();
    }

    @Override
    protected void renderBg(GuiGraphics guiGraphics, float partialTick, int mouseX, int mouseY) {
        RenderSystem.setShader(GameRenderer::getPositionTexShader);
        RenderSystem.setShaderColor(1.0F, 1.0F, 1.0F, 1.0F);
        RenderSystem.setShaderTexture(0, TEXTURE);
        int x = (width - imageWidth) / 2;
        int y = (height - imageHeight) / 2;

        // TODO: Add weapon slot eventually.
        /*if (this.entity.hasWeaponSlot()) {
            this.drawTexture(matrices, i + 7, j + 35 - 18, 18, this.backgroundHeight + 54, 18, 18);
        }*/

        // Draws the background of the inventory.
        guiGraphics.blit(TEXTURE, x, y, 0,0, imageWidth, imageHeight);

        // Draws the entity inventory slots.
        guiGraphics.blit(TEXTURE,x + 61, y + 17, 0, this.imageHeight, 6 * 18, 54);

        // Draws the player inventory and hotbar slots.
        guiGraphics.blit(TEXTURE,x + 7, y + 35, 0, this.imageHeight + 54, 18, 18);

        // Draws the entity render in the black box.
        InventoryScreen.renderEntityInInventoryFollowsMouse(
                guiGraphics,
                x + 12,
                y + 8,
                x + 72,
                y + 74,
                20,
                0.0625F,
                mouseX,
                mouseY,
                this.entity
        );    }

    @Override
    public void render(GuiGraphics guiGraphics, int mouseX, int mouseY, float partialTick) {
        renderBackground(guiGraphics, mouseX, mouseY, partialTick);
        super.render(guiGraphics, mouseX, mouseY, partialTick);
        renderTooltip(guiGraphics, mouseX, mouseY);
    }

    @Override
    protected void init() {
        super.init();
    }
}