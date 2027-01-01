package com.dmystery.client;

import com.dmystery.mixin.AdvancementTabTypeAccessor;
import net.minecraft.client.gui.screens.advancements.AdvancementTab;
import net.minecraft.client.gui.screens.advancements.AdvancementTabType;

import java.util.Collection;

public class AdvancementScreenLayout {
    private static int windowWidth = 252;
    private static int windowHeight = 140;
    private static int topPos = 48;
    private static int tabWidth = 28;
    private static final int[] tabCounts = new int[AdvancementTabType.values().length];

    public static void update(int screenWidth, int screenHeight, Collection<AdvancementTab> tabs) {
        // Keep the window inside the usable screen area, even at small GUI resolutions.
        int topMargin = Math.min(48, Math.max(8, screenHeight / 8));
        topPos = topMargin;
        windowWidth = Math.max(1, screenWidth - 24);
        windowHeight = Math.max(1, screenHeight - topMargin - 8);

        java.util.Arrays.fill(tabCounts, 0);
        for (AdvancementTab tab : tabs) {
            tabCounts[tab.getType().ordinal()]++;
        }

        int totalTabs = tabs.size();
        int availableWidth = Math.max(1, screenWidth - 24);
        tabWidth = totalTabs == 0 ? 28 : Math.max(12, Math.min(28, availableWidth / totalTabs));

        // All tab types share one compact width so their hitboxes match the new top-row layout.
        for (AdvancementTabType type : AdvancementTabType.values()) {
            ((AdvancementTabTypeAccessor) (Object) type).modernAdvancements$setWidth(tabWidth);
        }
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
        int offset = 0;
        for (int i = 0; i < type.ordinal(); i++) {
            offset += tabCounts[i] * tabWidth;
        }
        return offset + index * tabWidth;
    }

    public static int getTabY(AdvancementTabType type) {
        return -((AdvancementTabTypeAccessor) (Object) type).modernAdvancements$getHeight();
    }

    public static float getZoom() {
        return ModernAdvancementsConfig.getInstance().treeZoom;
    }
}
