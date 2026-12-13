package com.adguard.app;

import com.adguard.android.AdguardApplication;
import g2.c;

public final class AdGuardApplication extends AdguardApplication {
    private final c respawnConfigurator = new c(this, getThreading());

    @Override
    public c getRespawnConfigurator() {
        return this.respawnConfigurator;
    }
}
