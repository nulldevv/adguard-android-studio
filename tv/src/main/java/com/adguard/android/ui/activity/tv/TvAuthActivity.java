package com.adguard.android.ui.activity.tv;

import android.os.Bundle;
import androidx.navigation.ActivityKt;
import c4.f;
import com.adguard.android.R;

public final class TvAuthActivity extends Q3.g {
    public TvAuthActivity() {
        super(R.id.tv__auth_nav_host_fragment);
    }

    @Override
    public void A() {
        f.i(f.a, this, TvOnboardingActivity.class, null, null, null, 0, 60, null);
        finish();
    }

    @Override
    public void k(Bundle savedState) {
        super.k(savedState);
        setContentView(R.layout.tv__auth_activity);
        ActivityKt.findNavController(this, R.id.tv__auth_nav_host_fragment)
                .setGraph(R.navigation.tv__auth);
    }
}
