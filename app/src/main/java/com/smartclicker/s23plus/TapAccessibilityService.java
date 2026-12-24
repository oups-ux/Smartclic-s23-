package com.smartclicker.s23plus;

import android.accessibilityservice.AccessibilityService;
import android.view.accessibility.AccessibilityEvent;

public class TapAccessibilityService extends AccessibilityService {
    @Override
    public void onAccessibilityEvent(AccessibilityEvent event) {
        // Reserved for the future game-state detection and tap controller.
    }

    @Override
    public void onInterrupt() {
        // No ongoing gesture is started in this prototype.
    }
}
