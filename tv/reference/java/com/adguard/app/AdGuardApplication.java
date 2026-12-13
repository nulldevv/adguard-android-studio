package com.adguard.app;

import com.adguard.android.AdguardApplication;
import p312g2.AppRespawnConfigurator;
import p522kotlin.Metadata;

/* JADX INFO: compiled from: AdGuardApplication.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m19801d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\u0005\u001a\u00020\u00048\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\b¨\u0006\t"}, m19802d2 = {"Lcom/adguard/app/AdGuardApplication;", "Lcom/adguard/android/AdguardApplication;", "<init>", "()V", "Lg2/c;", "respawnConfigurator", "Lg2/c;", "getRespawnConfigurator", "()Lg2/c;", "app_productionProdBackendTvRelease"}, m19803k = 1, m19804mv = {1, 9, 0})
public final class AdGuardApplication extends AdguardApplication {
    private final AppRespawnConfigurator respawnConfigurator = new AppRespawnConfigurator(this, getThreading());

    @Override // com.adguard.android.AdguardApplication
    public AppRespawnConfigurator getRespawnConfigurator() {
        return this.respawnConfigurator;
    }
}
