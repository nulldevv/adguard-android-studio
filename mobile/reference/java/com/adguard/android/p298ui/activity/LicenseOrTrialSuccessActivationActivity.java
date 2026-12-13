package com.adguard.android.p298ui.activity;

import android.R;
import android.os.Bundle;
import p255Z4.NavigationFragmentActivity;
import p315e.C7991g;
import p315e.C7993i;
import p568kotlin.Metadata;
import p568kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: LicenseOrTrialSuccessActivationActivity.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m34208d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0007\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0014¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\t\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\t\u0010\u0003R\u001a\u0010\u000f\u001a\u00020\n8\u0014X\u0094D¢\u0006\f\n\u0004\b\u000b\u0010\f\u001a\u0004\b\r\u0010\u000e¨\u0006\u0010"}, m34209d2 = {"Lcom/adguard/android/ui/activity/LicenseOrTrialSuccessActivationActivity;", "LZ4/l;", "<init>", "()V", "Landroid/os/Bundle;", "savedInstanceState", "Le7/E;", "r", "(Landroid/os/Bundle;)V", "finish", "", "v", "Z", "D", "()Z", "shouldConfigureEdgeToEdge", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
public final class LicenseOrTrialSuccessActivationActivity extends NavigationFragmentActivity {

    /* JADX INFO: renamed from: v, reason: from kotlin metadata */
    public final boolean shouldConfigureEdgeToEdge;

    public LicenseOrTrialSuccessActivationActivity() {
        super(C7993i.f28503c, 0, 2, (DefaultConstructorMarker) null);
    }

    @Override // p195T4.SymbioticActivity
    /* JADX INFO: renamed from: D, reason: from getter */
    public boolean getShouldConfigureEdgeToEdge() {
        return this.shouldConfigureEdgeToEdge;
    }

    @Override // android.app.Activity
    public void finish() {
        super.finish();
        overridePendingTransition(0, R.anim.fade_out);
    }

    @Override // p195T4.SymbioticActivity
    /* JADX INFO: renamed from: r */
    public void mo11517r(Bundle savedInstanceState) {
        super.mo11517r(savedInstanceState);
        setContentView(C7991g.f28315d);
        overridePendingTransition(R.anim.fade_in, 0);
    }
}
