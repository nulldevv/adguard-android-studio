package com.adguard.android.p269ui.fragment.p271tv;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.FragmentActivity;
import androidx.p516lifecycle.Lifecycle;
import com.adguard.android.p269ui.fragment.p271tv.TvSettingsFragment;
import com.adguard.mobile.multikit.common.p274ui.view.construct.ConstructITI;
import p056G1.TvFocusableNavigationFragment;
import p058G3.TvDialog3;
import p202W3.NavigationFragment;
import p289e.C5310e;
import p289e.C5311f;
import p289e.C5312g;
import p522kotlin.Metadata;
import p522kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: TvSettingsFragment.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m19801d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J-\u0010\u000b\u001a\u0004\u0018\u00010\n2\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0016¢\u0006\u0004\b\u000b\u0010\fJ!\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\n2\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u0011\u0010\u0011\u001a\u0004\u0018\u00010\nH\u0016¢\u0006\u0004\b\u0011\u0010\u0012R\u0018\u0010\u0016\u001a\u0004\u0018\u00010\u00138\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, m19802d2 = {"Lcom/adguard/android/ui/fragment/tv/TvSettingsFragment;", "LG1/J;", "<init>", "()V", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/os/Bundle;", "savedInstanceState", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "view", "Lm6/E;", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "m", "()Landroid/view/View;", "Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITI;", "j", "Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITI;", "generalSettings", "base_tvRelease"}, m19803k = 1, m19804mv = {1, 9, 0})
public final class TvSettingsFragment extends TvFocusableNavigationFragment {

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    public ConstructITI generalSettings;

    /* JADX INFO: renamed from: o */
    public static final void m11445o(TvSettingsFragment this$0, View view) {
        Intrinsics.m19859f(this$0, "this$0");
        FragmentActivity activity = this$0.getActivity();
        if (activity == null) {
            return;
        }
        Lifecycle lifecycle = this$0.getLifecycle();
        Intrinsics.m19858e(lifecycle, "<get-lifecycle>(...)");
        TvDialog3.m1732d("Quit app", activity, lifecycle, C5312g.f12496s, 0, null, view, 48, null);
    }

    @Override // p056G1.TvFocusableNavigationFragment
    /* JADX INFO: renamed from: m */
    public View mo1672m() {
        return this.generalSettings;
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        Intrinsics.m19859f(inflater, "inflater");
        return inflater.inflate(C5311f.f12432g0, container, false);
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle savedInstanceState) {
        Intrinsics.m19859f(view, "view");
        super.onViewCreated(view, savedInstanceState);
        this.generalSettings = (ConstructITI) NavigationFragment.m7329f(this, view, C5310e.f12388z0, C5310e.f12369t, null, null, 12, null);
        NavigationFragment.m7329f(this, view, C5310e.f12315b, C5310e.f12372u, null, null, 12, null);
        NavigationFragment.m7329f(this, view, C5310e.f12235A1, C5310e.f12363r, null, null, 12, null);
        NavigationFragment.m7329f(this, view, C5310e.f12311a, C5310e.f12366s, null, null, 12, null);
        ((ConstructITI) view.findViewById(C5310e.f12248F)).setOnClickListener(new View.OnClickListener() { // from class: G1.N
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                TvSettingsFragment.m11445o(this.f1379e, view2);
            }
        });
    }
}
