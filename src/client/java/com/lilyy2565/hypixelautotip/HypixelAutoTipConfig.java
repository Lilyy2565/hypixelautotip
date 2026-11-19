package com.lilyy2565.hypixelautotip;

import java.util.List;
import java.util.ArrayList;

public class HypixelAutoTipConfig {
    // Default value of 20000 ticks
    public int intervalTicks = 20000;

    // Whether the Enable AutoTip toggle should be persisted on restart
    public boolean persistAutoTipEnabled = true;

    // Last saved state of the Enable AutoTip toggle
    public boolean autoTipEnabled = true;

    // Track rewards
    public boolean trackRewards = true;

    // [AT] prefix color for autotip messages
    public ChatColor autoTipPrefixColor = ChatColor.LIGHT_PURPLE;

    // Enable custom domains
    public boolean allowCustomDomains = false;

    // Custom domain list
    List<String> customDomains = new ArrayList<>();
}