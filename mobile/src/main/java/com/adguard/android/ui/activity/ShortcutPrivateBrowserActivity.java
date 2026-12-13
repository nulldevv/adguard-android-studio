package com.adguard.android.ui.activity;

import android.content.Intent;

public final class ShortcutPrivateBrowserActivity extends PrivateBrowserActivity {
    @Override
    public void o0(Intent intent) {
        if (intent == null) return;
        String sessionId = intent.getStringExtra("SESSION_ID");
        if (sessionId == null) return;
        String initialInput = intent.getStringExtra("INITIAL_INPUT");
        if (initialInput != null) d0().Q0(sessionId, initialInput);
    }
}
