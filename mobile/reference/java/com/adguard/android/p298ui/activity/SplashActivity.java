package com.adguard.android.p298ui.activity;

import android.content.Intent;
import android.os.Bundle;
import p132N1.BaseSplashActivity;
import p262a1.SettingsManager;
import p506v3.DI;
import p568kotlin.Metadata;
import p568kotlin.jvm.internal.Intrinsics3;
import p568kotlin.jvm.internal.Reflection;

/* JADX INFO: compiled from: SplashActivity.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m34208d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0011\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0014¢\u0006\u0004\b\u0005\u0010\u0006R\u001a\u0010\f\u001a\u00020\u00078\u0014X\u0094D¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\n\u0010\u000b¨\u0006\r"}, m34209d2 = {"Lcom/adguard/android/ui/activity/SplashActivity;", "LN1/c;", "<init>", "()V", "Landroid/os/Bundle;", "D", "()Landroid/os/Bundle;", "", "n", "Z", "A", "()Z", "systemSplashShown", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
public final class SplashActivity extends BaseSplashActivity {

    /* JADX INFO: renamed from: n, reason: from kotlin metadata */
    public final boolean systemSplashShown = true;

    @Override // p132N1.BaseSplashActivity
    /* JADX INFO: renamed from: A, reason: from getter */
    public boolean getSystemSplashShown() {
        return this.systemSplashShown;
    }

    @Override // p132N1.BaseSplashActivity
    /* JADX INFO: renamed from: D */
    public Bundle mo8431D() {
        Intent intent = getIntent();
        if (!Intrinsics3.m34262b(intent != null ? intent.getAction() : null, "android.intent.action.MAIN") || !getIntent().hasCategory("android.intent.category.LAUNCHER") || !((SettingsManager) DI.f41138a.m39276f(Reflection.m34216b(SettingsManager.class), null)).mo14266a0()) {
            return null;
        }
        Bundle bundle = new Bundle();
        bundle.putBoolean("navigate to updates fragment", true);
        return bundle;
    }
}
