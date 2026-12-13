package com.adguard.android.p269ui.fragment.p271tv.onboarding;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ScrollView;
import com.adguard.mobile.multikit.common.p274ui.extension.TvExtensions;
import p202W3.NavigationFragment;
import p289e.C5310e;
import p289e.C5311f;
import p522kotlin.Metadata;
import p522kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: TvOnboardingTechnicalDataFragment.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m19801d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J-\u0010\u000b\u001a\u0004\u0018\u00010\n2\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0016¢\u0006\u0004\b\u000b\u0010\fJ!\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\n2\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u0018\u0010\u0013\u001a\u0004\u0018\u00010\n8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012R\u0018\u0010\u0015\u001a\u0004\u0018\u00010\n8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0014\u0010\u0012R\u0018\u0010\u0019\u001a\u0004\u0018\u00010\u00168\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018¨\u0006\u001a"}, m19802d2 = {"Lcom/adguard/android/ui/fragment/tv/onboarding/TvOnboardingTechnicalDataFragment;", "LW3/e;", "<init>", "()V", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/os/Bundle;", "savedInstanceState", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "view", "Lm6/E;", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "j", "Landroid/view/View;", "topShadow", "k", "bottomShadow", "Landroid/widget/ScrollView;", "l", "Landroid/widget/ScrollView;", "scrollView", "base_tvRelease"}, m19803k = 1, m19804mv = {1, 9, 0})
public final class TvOnboardingTechnicalDataFragment extends NavigationFragment {

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    public View topShadow;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    public View bottomShadow;

    /* JADX INFO: renamed from: l, reason: from kotlin metadata */
    public ScrollView scrollView;

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        Intrinsics.m19859f(inflater, "inflater");
        return inflater.inflate(C5311f.f12420a0, container, false);
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle savedInstanceState) {
        Intrinsics.m19859f(view, "view");
        super.onViewCreated(view, savedInstanceState);
        this.topShadow = view.findViewById(C5310e.f12253G1);
        this.bottomShadow = view.findViewById(C5310e.f12266L);
        ScrollView scrollView = (ScrollView) view.findViewById(C5310e.f12362q1);
        this.scrollView = scrollView;
        if (scrollView != null) {
            TvExtensions.m12069k(scrollView, this.topShadow, this.bottomShadow);
        }
        ScrollView scrollView2 = this.scrollView;
        if (scrollView2 != null) {
            TvExtensions.m12064f(scrollView2, 22, 21);
        }
    }
}
