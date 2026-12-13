package com.adguard.android.ui.activity;

import N1.c;
import a1.a;
import android.content.Intent;
import android.os.Bundle;
import kotlin.jvm.internal.H;
import v3.d;

public final class SplashActivity extends c {
    private static final String OPEN_UPDATES = "navigate to updates fragment";
    public final boolean n = true;

    // The base activity in the runtime calls these two methods by their DEX names.
    @Override public boolean A() { return n; }

    @Override public Bundle D() {
        Intent intent = getIntent();
        if (intent == null || !Intent.ACTION_MAIN.equals(intent.getAction())
                || !intent.hasCategory(Intent.CATEGORY_LAUNCHER)) {
            return null;
        }
        if (!shouldOpenUpdates()) {
            return null;
        }
        Bundle navigation = new Bundle();
        navigation.putBoolean(OPEN_UPDATES, true);
        return navigation;
    }

    private boolean shouldOpenUpdates() {
        a settings = (a) d.a.f(H.b(a.class), null);
        return settings.a0();
    }
}
