package com.dmystery.client;

import com.dmystery.mixin.AdvancementTabTypeAccessor;
import net.minecraft.client.gui.screens.advancements.AdvancementTab;
import net.minecraft.client.gui.screens.advancements.AdvancementTabType;

import java.util.Collection;
import java.util.IdentityHashMap;
import java.util.Map;

public class AdvancementScreenLayout {
    private static int windowWidth = 252;
    private static int windowHeight = 140;
    private static int topPos = 48;
    private static int tabWidth = 28;
    private static int tabCount;

    // Keep a separate visual index. AdvancementTab.index is final and must not be rewritten.
    private static final Map<AdvancementTab, Integer> TAB_INDICES = new IdentityHashMap<>();

    public static void update(int screenWidth, int screenHeight, Collection<AdvancementTab> tabs) {
        int topMargin = Math.min(48, Math.max(8, screenHeight / 8));
        topPos = topMargin;
        windowWidth = Math.max(1, screenWidth - 24);
        windowHeight = Math.max(1, screenHeight - topMargin - 8);

        TAB_INDICES.clear();
        int index = 0;
        for (AdvancementTab tab : tabs) {
            TAB_INDICES.put(tab, index++);
        }
        tabCount = index;

        int availableWidth = Math.max(1, screenWidth - 24);
        tabWidth = tabCount == 0 ? 28 : Math.max(1, Math.min(28, availableWidth / tabCount));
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

    public static int getTabIndex(AdvancementTab tab) {
        return TAB_INDICES.getOrDefault(tab, tab.getIndex());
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
