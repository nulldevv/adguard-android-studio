package com.adguard.android.ui.activity.tv;

import android.os.Bundle;
import androidx.navigation.ActivityKt;
import com.adguard.android.R;

public final class TvOnboardingActivity extends Q3.g {
    public TvOnboardingActivity() {
        super(R.id.nav_host_fragment);
    }

    @Override
    public void k(Bundle savedState) {
        super.k(savedState);
        setContentView(R.layout.tv__fragment_onboarding);
        ActivityKt.findNavController(this, R.id.nav_host_fragment)
                .setGraph(R.navigation.tv__onboarding);
    }
}
