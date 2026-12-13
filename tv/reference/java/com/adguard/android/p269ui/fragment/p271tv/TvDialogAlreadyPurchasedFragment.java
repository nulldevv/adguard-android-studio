package com.adguard.android.p269ui.fragment.p271tv;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.adguard.android.p269ui.fragment.p271tv.TvDialogAlreadyPurchasedFragment;
import p058G3.TvDialogFragment;
import p137P1.LoginStrategy;
import p202W3.NavigationFragment;
import p289e.C5310e;
import p289e.C5311f;
import p376m6.Unit;
import p522kotlin.Metadata;
import p522kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: TvDialogAlreadyPurchasedFragment.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m19801d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J-\u0010\u000b\u001a\u0004\u0018\u00010\n2\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0016¢\u0006\u0004\b\u000b\u0010\fJ!\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\n2\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u0011\u0010\u0011\u001a\u0004\u0018\u00010\nH\u0016¢\u0006\u0004\b\u0011\u0010\u0012R\u0018\u0010\u0015\u001a\u0004\u0018\u00010\n8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014¨\u0006\u0016"}, m19802d2 = {"Lcom/adguard/android/ui/fragment/tv/TvDialogAlreadyPurchasedFragment;", "LG3/b;", "<init>", "()V", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/os/Bundle;", "savedInstanceState", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "view", "Lm6/E;", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "m", "()Landroid/view/View;", "j", "Landroid/view/View;", "login", "base_tvRelease"}, m19803k = 1, m19804mv = {1, 9, 0})
public final class TvDialogAlreadyPurchasedFragment extends TvDialogFragment {

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    public View login;

    /* JADX INFO: renamed from: t */
    public static final void m11239t(TvDialogAlreadyPurchasedFragment this$0, View view) {
        Intrinsics.m19859f(this$0, "this$0");
        int i9 = C5310e.f12333h;
        Bundle bundle = new Bundle();
        bundle.putSerializable("STRATEGY_KEY", LoginStrategy.LicenseOnly);
        Unit unit = Unit.f18551a;
        this$0.m7334h(i9, bundle);
    }

    /* JADX INFO: renamed from: u */
    public static final void m11240u(TvDialogAlreadyPurchasedFragment this$0, View view) {
        Intrinsics.m19859f(this$0, "this$0");
        NavigationFragment.m7331i(this$0, C5310e.f12330g, null, 2, null);
    }

    @Override // p193V3.TvFocusableNavigationFragment2
    /* JADX INFO: renamed from: m, reason: from getter */
    public View getLogin() {
        return this.login;
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        Intrinsics.m19859f(inflater, "inflater");
        return inflater.inflate(C5311f.f12437j, container, false);
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle savedInstanceState) {
        Intrinsics.m19859f(view, "view");
        super.onViewCreated(view, savedInstanceState);
        View viewFindViewById = view.findViewById(C5310e.f12279P0);
        this.login = viewFindViewById;
        if (viewFindViewById != null) {
            viewFindViewById.setOnClickListener(new View.OnClickListener() { // from class: G1.m
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    TvDialogAlreadyPurchasedFragment.m11239t(this.f1418e, view2);
                }
            });
        }
        View viewFindViewById2 = view.findViewById(C5310e.f12379w0);
        if (viewFindViewById2 != null) {
            viewFindViewById2.setOnClickListener(new View.OnClickListener() { // from class: G1.n
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    TvDialogAlreadyPurchasedFragment.m11240u(this.f1419e, view2);
                }
            });
        }
    }
}
