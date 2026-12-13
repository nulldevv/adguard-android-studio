package com.adguard.android.ui.activity;

import android.os.Bundle;
import androidx.navigation.NavController;
import androidx.navigation.NavGraph;
import com.adguard.android.R;

public final class PrivateBrowserOnboardingActivity extends Z4.l {
    public PrivateBrowserOnboardingActivity() {
        super(R.navigation.private_browser_onboarding, 0, 2, (kotlin.jvm.internal.h) null);
    }

    @Override
    public void Q(int navigationId) {
        NavController controller = K();
        if (controller == null) return;
        NavGraph graph = controller.getNavInflater().inflate(navigationId);
        graph.setStartDestination(R.id.fragment_private_browser_onboarding_incognito);
        controller.setGraph(graph);
    }

    @Override
    public void r(Bundle savedState) {
        super.r(savedState);
        setContentView(R.layout.kit_layout_navigation_base);
    }
}
