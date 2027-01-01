package com.dmystery.client;

import com.dmystery.mixin.AdvancementTabAccessor;
import com.dmystery.mixin.AdvancementTabTypeAccessor;
import net.minecraft.client.gui.screens.advancements.AdvancementTab;
import net.minecraft.client.gui.screens.advancements.AdvancementTabType;

import java.util.Collection;

public class AdvancementScreenLayout {
    private static int windowWidth = 252;
    private static int windowHeight = 140;
    private static int topPos = 48;
    private static int tabWidth = 28;
    private static int tabCount;

    public static void update(int screenWidth, int screenHeight, Collection<AdvancementTab> tabs) {
        // Keep the window inside the usable screen area, even at small GUI resolutions.
        int topMargin = Math.min(48, Math.max(8, screenHeight / 8));
        topPos = topMargin;
        windowWidth = Math.max(1, screenWidth - 24);
        windowHeight = Math.max(1, screenHeight - topMargin - 8);

        // Convert every tab to the actual ABOVE type, not merely ABOVE coordinates.
        // This makes Minecraft use the top-tab texture and top-tab hitbox for every category.
        int index = 0;
        for (AdvancementTab tab : tabs) {
            if (tab instanceof AdvancementTabAccessor accessor) {
                accessor.modernAdvancements$setType(AdvancementTabType.ABOVE);
                accessor.modernAdvancements$setIndex(index++);
            }
        }
        tabCount = index;

        int availableWidth = Math.max(1, screenWidth - 24);
        tabWidth = tabCount == 0 ? 28 : Math.max(1, Math.min(28, availableWidth / tabCount));

        // The ABOVE tab type now owns every tab, so only its width controls the row.
        ((AdvancementTabTypeAccessor) (Object) AdvancementTabType.ABOVE)
                .modernAdvancements$setWidth(tabWidth);
    }

    public static int getWindowWidth() {
        return windowWidth;
    }

    public static int getWindowHeight() {
        return windowHeight;
    }

    public static int getTopPos() {
        return topPos;
    }

    public static int getInsideWidth() {
        return Math.max(1, windowWidth - 18);
    }

    public static int getInsideHeight() {
        return Math.max(1, windowHeight - 27);
    }

    public static int getTabWidth() {
        return tabWidth;
    }

    public static int getTabX(AdvancementTabType type, int index) {
        return index * tabWidth;
    }

    public static int getTabY(AdvancementTabType type) {
        return -((AdvancementTabTypeAccessor) (Object) AdvancementTabType.ABOVE)
                .modernAdvancements$getHeight();
    }

    public static float getZoom() {
        return ModernAdvancementsConfig.getInstance().treeZoom;
    }
}
