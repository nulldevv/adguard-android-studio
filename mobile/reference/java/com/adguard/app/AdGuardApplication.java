package com.adguard.app;

import com.adguard.android.AdguardApplication;
import p279b3.AppRespawnConfigurator;
import p568kotlin.Metadata;

/* JADX INFO: compiled from: AdGuardApplication.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m34208d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\u0005\u001a\u00020\u00048\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\b¨\u0006\t"}, m34209d2 = {"Lcom/adguard/app/AdGuardApplication;", "Lcom/adguard/android/AdguardApplication;", "<init>", "()V", "Lb3/c;", "respawnConfigurator", "Lb3/c;", "getRespawnConfigurator", "()Lb3/c;", "app_productionProdBackendMobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
public final class AdGuardApplication extends AdguardApplication {
    private final AppRespawnConfigurator respawnConfigurator = new AppRespawnConfigurator(this, getThreading());

    @Override // com.adguard.android.AdguardApplication
    public AppRespawnConfigurator getRespawnConfigurator() {
        return this.respawnConfigurator;
    }
}
