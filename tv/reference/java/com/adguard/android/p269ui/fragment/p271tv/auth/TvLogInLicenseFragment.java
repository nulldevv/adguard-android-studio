package com.adguard.android.p269ui.fragment.p271tv.auth;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import androidx.fragment.app.FragmentActivity;
import androidx.p516lifecycle.Lifecycle;
import com.adguard.android.p269ui.fragment.p271tv.auth.TvLogInLicenseFragment;
import p056G1.RelatedToTvLicense;
import p056G1.RelatedToTvLicenseExtensions;
import p202W3.NavigationFragment;
import p289e.C5310e;
import p289e.C5311f;
import p522kotlin.Metadata;
import p522kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: TvLogInLicenseFragment.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m19801d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u00012\u00020\u0002B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J-\u0010\f\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\u0006\u001a\u00020\u00052\b\u0010\b\u001a\u0004\u0018\u00010\u00072\b\u0010\n\u001a\u0004\u0018\u00010\tH\u0016¢\u0006\u0004\b\f\u0010\rJ!\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u000e\u001a\u00020\u000b2\b\u0010\n\u001a\u0004\u0018\u00010\tH\u0016¢\u0006\u0004\b\u0010\u0010\u0011¨\u0006\u0012"}, m19802d2 = {"Lcom/adguard/android/ui/fragment/tv/auth/TvLogInLicenseFragment;", "LW3/e;", "LG1/a;", "<init>", "()V", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/os/Bundle;", "savedInstanceState", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "view", "Lm6/E;", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "base_tvRelease"}, m19803k = 1, m19804mv = {1, 9, 0})
public final class TvLogInLicenseFragment extends NavigationFragment implements RelatedToTvLicense {
    /* JADX INFO: renamed from: o */
    public static final void m11508o(TvLogInLicenseFragment this$0, View view) {
        Intrinsics.m19859f(this$0, "this$0");
        FragmentActivity activity = this$0.getActivity();
        if (activity == null) {
            return;
        }
        Lifecycle lifecycle = this$0.getLifecycle();
        Intrinsics.m19858e(lifecycle, "<get-lifecycle>(...)");
        Intrinsics.m19856c(view);
        RelatedToTvLicenseExtensions.m1675b(this$0, activity, lifecycle, view);
    }

    /* JADX INFO: renamed from: p */
    public static final void m11509p(TvLogInLicenseFragment this$0, View view) {
        Intrinsics.m19859f(this$0, "this$0");
        FragmentActivity activity = this$0.getActivity();
        if (activity == null) {
            return;
        }
        Lifecycle lifecycle = this$0.getLifecycle();
        Intrinsics.m19858e(lifecycle, "<get-lifecycle>(...)");
        Intrinsics.m19856c(view);
        RelatedToTvLicenseExtensions.m1676c(this$0, activity, lifecycle, view);
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        Intrinsics.m19859f(inflater, "inflater");
        return inflater.inflate(C5311f.f12468y0, container, false);
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle savedInstanceState) {
        Intrinsics.m19859f(view, "view");
        super.onViewCreated(view, savedInstanceState);
        Button button = (Button) view.findViewById(C5310e.f12299W);
        if (button != null) {
            button.setOnClickListener(new View.OnClickListener() { // from class: H1.a
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    TvLogInLicenseFragment.m11508o(this.f1857e, view2);
                }
            });
        }
        Button button2 = (Button) view.findViewById(C5310e.f12282Q0);
        if (button2 != null) {
            button2.setOnClickListener(new View.OnClickListener() { // from class: H1.b
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    TvLogInLicenseFragment.m11509p(this.f1858e, view2);
                }
            });
        }
    }
}
