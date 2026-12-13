package com.adguard.android.p269ui.fragment.p271tv.dev_only;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import com.adguard.android.p269ui.fragment.p271tv.dev_only.TvCrashAppFragment;
import p058G3.TvDialogFragment;
import p289e.C5310e;
import p289e.C5311f;
import p522kotlin.Metadata;
import p522kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: TvCrashAppFragment.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m19801d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001:\u0001\u0017B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J-\u0010\u000b\u001a\u0004\u0018\u00010\n2\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0016¢\u0006\u0004\b\u000b\u0010\fJ!\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\n2\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u0011\u0010\u0011\u001a\u0004\u0018\u00010\nH\u0016¢\u0006\u0004\b\u0011\u0010\u0012R\u0018\u0010\u0016\u001a\u0004\u0018\u00010\u00138\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015¨\u0006\u0018"}, m19802d2 = {"Lcom/adguard/android/ui/fragment/tv/dev_only/TvCrashAppFragment;", "LG3/b;", "<init>", "()V", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/os/Bundle;", "savedInstanceState", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "view", "Lm6/E;", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "m", "()Landroid/view/View;", "Landroid/widget/Button;", "j", "Landroid/widget/Button;", "button", "a", "base_tvRelease"}, m19803k = 1, m19804mv = {1, 9, 0})
public final class TvCrashAppFragment extends TvDialogFragment {

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    public Button button;

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.tv.dev_only.TvCrashAppFragment$a */
    /* JADX INFO: compiled from: TvCrashAppFragment.kt */
    @Metadata(m19801d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0002\u0018\u00002\u00060\u0001j\u0002`\u0002B\u0007¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, m19802d2 = {"Lcom/adguard/android/ui/fragment/tv/dev_only/TvCrashAppFragment$a;", "Ljava/lang/Exception;", "Lkotlin/Exception;", "<init>", "()V", "base_tvRelease"}, m19803k = 1, m19804mv = {1, 9, 0})
    public static final class C3976a extends Exception {
        public C3976a() {
            super("Special test tv crash");
        }
    }

    /* JADX INFO: renamed from: s */
    public static final void m11526s(View view) throws C3976a {
        throw new C3976a();
    }

    @Override // p193V3.TvFocusableNavigationFragment2
    /* JADX INFO: renamed from: m */
    public View getUpdate() {
        return this.button;
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        Intrinsics.m19859f(inflater, "inflater");
        return inflater.inflate(C5311f.f12406N, container, false);
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle savedInstanceState) {
        Intrinsics.m19859f(view, "view");
        super.onViewCreated(view, savedInstanceState);
        Button button = (Button) view.findViewById(C5310e.f12272N);
        this.button = button;
        if (button != null) {
            button.setOnClickListener(new View.OnClickListener() { // from class: I1.a
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) throws TvCrashAppFragment.C3976a {
                    TvCrashAppFragment.m11526s(view2);
                }
            });
        }
    }
}
