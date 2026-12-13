package com.adguard.app;

import b3.c;
import com.adguard.android.AdguardApplication;

public final class AdGuardApplication extends AdguardApplication {
    private final c respawnConfigurator = new c(this, getThreading());

    @Override
    public c getRespawnConfigurator() {
        return this.respawnConfigurator;
    }
}
