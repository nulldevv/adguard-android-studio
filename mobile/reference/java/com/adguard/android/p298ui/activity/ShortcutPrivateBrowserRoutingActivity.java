package com.adguard.android.p298ui.activity;

import android.content.Intent;
import android.os.Bundle;
import p023C2.SymbioticConfiguration;
import p132N1.RoutingActivity;
import p343g5.Navigation2;
import p568kotlin.Metadata;

/* JADX INFO: compiled from: ShortcutPrivateBrowserRoutingActivity.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m34208d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0005\u0010\u0003R\u001a\u0010\u000b\u001a\u00020\u00068\u0014X\u0094\u0004¢\u0006\f\n\u0004\b\u0007\u0010\b\u001a\u0004\b\t\u0010\n¨\u0006\f"}, m34209d2 = {"Lcom/adguard/android/ui/activity/ShortcutPrivateBrowserRoutingActivity;", "LN1/t;", "<init>", "()V", "Le7/E;", "N", "LC2/g;", "v", "LC2/g;", "O", "()LC2/g;", "symbioticConfiguration", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
public final class ShortcutPrivateBrowserRoutingActivity extends RoutingActivity {

    /* JADX INFO: renamed from: v, reason: from kotlin metadata */
    public final SymbioticConfiguration symbioticConfiguration;

    public ShortcutPrivateBrowserRoutingActivity() {
        super("shortcut-private-browser-routing-activity");
        this.symbioticConfiguration = new SymbioticConfiguration(false, false, false, 6, null);
    }

    @Override // p474s4.RoutingActivity2
    /* JADX INFO: renamed from: N */
    public void mo17173N() {
        Navigation2 navigation2 = Navigation2.f32346a;
        Intent intent = getIntent();
        Bundle extras = intent != null ? intent.getExtras() : null;
        Intent intent2 = getIntent();
        Intent intent3 = getIntent();
        Navigation2.m29032x(navigation2, this, ShortcutPrivateBrowserActivity.class, extras, intent2, intent3 != null ? intent3.getData() : null, 0, 32, null);
        finishAndRemoveTask();
    }

    @Override // p195T4.SymbioticActivity
    /* JADX INFO: renamed from: O, reason: from getter */
    public SymbioticConfiguration getSymbioticConfiguration() {
        return this.symbioticConfiguration;
    }
}
