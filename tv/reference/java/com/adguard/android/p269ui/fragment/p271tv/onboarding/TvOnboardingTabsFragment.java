package com.adguard.android.p269ui.fragment.p271tv.onboarding;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.navigation.NavController;
import com.adguard.mobile.multikit.common.p274ui.view.p277tv.TvNavigationTabView;
import p056G1.TvFocusableNavigationFragment;
import p175T3.NavigationExtensions;
import p289e.C5310e;
import p289e.C5311f;
import p289e.C5312g;
import p522kotlin.Metadata;
import p522kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: TvOnboardingTabsFragment.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m19801d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J-\u0010\u000b\u001a\u0004\u0018\u00010\n2\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0016¢\u0006\u0004\b\u000b\u0010\fJ!\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\n2\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u0011\u0010\u0011\u001a\u0004\u0018\u00010\nH\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0014\u001a\u00020\u0013H\u0016¢\u0006\u0004\b\u0014\u0010\u0015R\u0018\u0010\u0019\u001a\u0004\u0018\u00010\u00168\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018¨\u0006\u001a"}, m19802d2 = {"Lcom/adguard/android/ui/fragment/tv/onboarding/TvOnboardingTabsFragment;", "LG1/J;", "<init>", "()V", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/os/Bundle;", "savedInstanceState", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "view", "Lm6/E;", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "m", "()Landroid/view/View;", "", "l", "()Z", "Lcom/adguard/mobile/multikit/common/ui/view/tv/TvNavigationTabView;", "j", "Lcom/adguard/mobile/multikit/common/ui/view/tv/TvNavigationTabView;", "tabNavigation", "base_tvRelease"}, m19803k = 1, m19804mv = {1, 9, 0})
public final class TvOnboardingTabsFragment extends TvFocusableNavigationFragment {

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    public TvNavigationTabView tabNavigation;

    @Override // p202W3.NavigationFragment
    /* JADX INFO: renamed from: l */
    public boolean mo7336l() {
        TvNavigationTabView tvNavigationTabView = this.tabNavigation;
        return tvNavigationTabView != null && tvNavigationTabView.m12458y();
    }

    @Override // p056G1.TvFocusableNavigationFragment
    /* JADX INFO: renamed from: m */
    public View mo1672m() {
        return this.tabNavigation;
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        Intrinsics.m19859f(inflater, "inflater");
        return inflater.inflate(C5311f.f12418Z, container, false);
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle savedInstanceState) {
        NavController navControllerM6318a;
        Intrinsics.m19859f(view, "view");
        super.onViewCreated(view, savedInstanceState);
        TvNavigationTabView tvNavigationTabView = (TvNavigationTabView) view.findViewById(C5310e.f12241C1);
        if (tvNavigationTabView == null) {
            return;
        }
        this.tabNavigation = tvNavigationTabView;
        View viewFindViewById = view.findViewById(C5310e.f12306Y0);
        if (viewFindViewById == null || (navControllerM6318a = NavigationExtensions.m6318a(viewFindViewById)) == null) {
            return;
        }
        navControllerM6318a.setGraph(C5312g.f12472B);
        TvNavigationTabView tvNavigationTabView2 = this.tabNavigation;
        if (tvNavigationTabView2 != null) {
            tvNavigationTabView2.m12457x(navControllerM6318a);
        }
        TvNavigationTabView tvNavigationTabView3 = this.tabNavigation;
        if (tvNavigationTabView3 != null) {
            tvNavigationTabView3.requestFocus();
        }
    }
}
