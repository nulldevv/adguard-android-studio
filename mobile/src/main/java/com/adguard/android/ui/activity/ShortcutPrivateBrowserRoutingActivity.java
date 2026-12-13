package com.adguard.android.ui.activity;

import android.content.Intent;
import android.os.Bundle;

public final class ShortcutPrivateBrowserRoutingActivity extends N1.t {
    public final C2.g v = new C2.g(false, false, false, 6, null);

    public ShortcutPrivateBrowserRoutingActivity() {
        super("shortcut-private-browser-routing-activity");
    }

    @Override
    public T4.f G() {
        return O();
    }

    @Override
    public void N() {
        Intent intent = getIntent();
        Bundle extras = intent == null ? null : intent.getExtras();
        g5.k.x(g5.k.a, this, ShortcutPrivateBrowserActivity.class, extras, intent,
                intent == null ? null : intent.getData(), 0, 32, null);
        finishAndRemoveTask();
    }

    public C2.g O() {
        return v;
    }
}
