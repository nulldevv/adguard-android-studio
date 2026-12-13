package com.adguard.android.p298ui.activity;

import android.os.Bundle;
import androidx.navigation.NavController;
import androidx.navigation.NavGraph;
import p255Z4.NavigationFragmentActivity;
import p315e.C7990f;
import p315e.C7991g;
import p315e.C7993i;
import p568kotlin.Metadata;
import p568kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: PrivateBrowserOnboardingActivity.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m34208d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0007\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0014¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\u000b\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\tH\u0014¢\u0006\u0004\b\u000b\u0010\f¨\u0006\r"}, m34209d2 = {"Lcom/adguard/android/ui/activity/PrivateBrowserOnboardingActivity;", "LZ4/l;", "<init>", "()V", "Landroid/os/Bundle;", "savedInstanceState", "Le7/E;", "r", "(Landroid/os/Bundle;)V", "", "navGraphId", "Q", "(I)V", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
public final class PrivateBrowserOnboardingActivity extends NavigationFragmentActivity {
    public PrivateBrowserOnboardingActivity() {
        super(C7993i.f28506f, 0, 2, (DefaultConstructorMarker) null);
    }

    @Override // p255Z4.NavigationFragmentActivity
    /* JADX INFO: renamed from: Q */
    public void mo14060Q(int navGraphId) {
        NavController navController = getNavController();
        if (navController != null) {
            NavGraph navGraphInflate = navController.getNavInflater().inflate(navGraphId);
            navGraphInflate.setStartDestination(C7990f.f27931h5);
            navController.setGraph(navGraphInflate);
        }
    }

    @Override // p195T4.SymbioticActivity
    /* JADX INFO: renamed from: r */
    public void mo11517r(Bundle savedInstanceState) {
        super.mo11517r(savedInstanceState);
        setContentView(C7991g.f28227O4);
    }
}
