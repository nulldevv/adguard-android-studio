package com.adguard.android.p298ui.activity;

import android.net.Uri;
import android.os.Bundle;
import com.adguard.mobile.multikit.common.p300ui.view.animation.LottieAnimationView;
import p023C2.SymbioticConfiguration;
import p063G2.ContextExtensions;
import p076H5.RegexPattern;
import p132N1.RoutingActivity;
import p224W3.Respawner;
import p315e.C7990f;
import p315e.C7995k;
import p323e7.Unit;
import p343g5.Navigation2;
import p568kotlin.Metadata;

/* JADX INFO: compiled from: PrivateBrowserRoutingActivity.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m34208d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0011\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0019\u0010\n\u001a\u00020\t2\b\u0010\b\u001a\u0004\u0018\u00010\u0007H\u0014¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\f\u001a\u00020\tH\u0016¢\u0006\u0004\b\f\u0010\u0003R\u001a\u0010\u0012\u001a\u00020\r8\u0014X\u0094D¢\u0006\f\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011R\u001a\u0010\u0015\u001a\u00020\r8\u0014X\u0094D¢\u0006\f\n\u0004\b\u0013\u0010\u000f\u001a\u0004\b\u0014\u0010\u0011R\u001a\u0010\u001b\u001a\u00020\u00168\u0014X\u0094\u0004¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u001a¨\u0006\u001c"}, m34209d2 = {"Lcom/adguard/android/ui/activity/PrivateBrowserRoutingActivity;", "LN1/t;", "<init>", "()V", "", "P", "()Ljava/lang/String;", "Landroid/os/Bundle;", "savedInstanceState", "Le7/E;", "r", "(Landroid/os/Bundle;)V", "N", "", "v", "Z", "J", "()Z", "needInstallSplash", "w", "D", "shouldConfigureEdgeToEdge", "LC2/g;", "x", "LC2/g;", "O", "()LC2/g;", "symbioticConfiguration", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
public final class PrivateBrowserRoutingActivity extends RoutingActivity {

    /* JADX INFO: renamed from: v, reason: from kotlin metadata */
    public final boolean needInstallSplash;

    /* JADX INFO: renamed from: w, reason: from kotlin metadata */
    public final boolean shouldConfigureEdgeToEdge;

    /* JADX INFO: renamed from: x, reason: from kotlin metadata */
    public final SymbioticConfiguration symbioticConfiguration;

    public PrivateBrowserRoutingActivity() {
        super("private-browser-routing-activity");
        this.symbioticConfiguration = new SymbioticConfiguration(false, false, false, 6, null);
    }

    /* JADX INFO: renamed from: P */
    private final String m17364P() {
        String string;
        Uri data = getIntent().getData();
        return (data == null || (string = data.toString()) == null) ? RegexPattern.f3248a.m4410a(getIntent().getStringExtra("android.intent.extra.TEXT")) : string;
    }

    @Override // p195T4.SymbioticActivity
    /* JADX INFO: renamed from: D, reason: from getter */
    public boolean getShouldConfigureEdgeToEdge() {
        return this.shouldConfigureEdgeToEdge;
    }

    @Override // p474s4.RoutingActivity2
    /* JADX INFO: renamed from: J, reason: from getter */
    public boolean getNeedInstallSplash() {
        return this.needInstallSplash;
    }

    @Override // p474s4.RoutingActivity2
    /* JADX INFO: renamed from: N */
    public void mo17173N() {
        Navigation2 navigation2 = Navigation2.f32346a;
        Bundle bundle = new Bundle();
        bundle.putString("browser_url", m17364P());
        Unit unit = Unit.f31232a;
        Navigation2.m29032x(navigation2, this, PrivateBrowserActivity.class, bundle, null, null, 0, 56, null);
        finish();
    }

    @Override // p195T4.SymbioticActivity
    /* JADX INFO: renamed from: O, reason: from getter */
    public SymbioticConfiguration getSymbioticConfiguration() {
        return this.symbioticConfiguration;
    }

    @Override // p474s4.RoutingActivity2, p195T4.SymbioticActivity
    /* JADX INFO: renamed from: r */
    public void mo11517r(Bundle savedInstanceState) {
        if (Respawner.f11701a.m12970g(ContextExtensions.m3748a(this)) == null) {
            mo17173N();
            return;
        }
        super.mo11517r(savedInstanceState);
        LottieAnimationView lottieAnimationView = (LottieAnimationView) findViewById(C7990f.f28119y6);
        if (lottieAnimationView != null) {
            lottieAnimationView.setAnimation(C7995k.f28532o);
            lottieAnimationView.m24600u();
        }
    }
}
