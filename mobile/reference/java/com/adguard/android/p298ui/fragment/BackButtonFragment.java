package com.adguard.android.p298ui.fragment;

import android.os.Bundle;
import android.view.View;
import androidx.annotation.CallSuper;
import androidx.navigation.NavBackStackEntry;
import androidx.navigation.NavController;
import androidx.p562lifecycle.SavedStateHandle;
import com.adguard.android.p298ui.fragment.BackButtonFragment;
import com.adguard.mobile.multikit.common.p300ui.extension.FragmentExtensions;
import p255Z4.NavigationFragment;
import p315e.C7990f;
import p315e.C7996l;
import p568kotlin.Metadata;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: com.adguard.android.ui.fragment.a, reason: use source file name */
/* JADX INFO: compiled from: BackButtonFragment.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m34208d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\b&\u0018\u0000 \u00132\u00020\u0001:\u0001\u0014B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J!\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0016¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\u000b\u001a\u00020\bH\u0015¢\u0006\u0004\b\u000b\u0010\u0003R$\u0010\u0012\u001a\u0004\u0018\u00010\u00048\u0004@\u0004X\u0084\u000e¢\u0006\u0012\n\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011¨\u0006\u0015"}, m34209d2 = {"Lcom/adguard/android/ui/fragment/a;", "LZ4/k;", "<init>", "()V", "Landroid/view/View;", "view", "Landroid/os/Bundle;", "savedInstanceState", "Le7/E;", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "y", "j", "Landroid/view/View;", "x", "()Landroid/view/View;", "setBackButton", "(Landroid/view/View;)V", "backButton", "k", "a", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
public abstract class BackButtonFragment extends NavigationFragment {

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    public View backButton;

    /* JADX INFO: renamed from: z */
    public static final void m18053z(BackButtonFragment this$0, View view) {
        Intrinsics3.m34267g(this$0, "this$0");
        this$0.mo18055y();
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle savedInstanceState) {
        Intrinsics3.m34267g(view, "view");
        super.onViewCreated(view, savedInstanceState);
        View viewFindViewById = view.findViewById(C7990f.f27993n1);
        if (viewFindViewById != null) {
            viewFindViewById.setOnClickListener(new View.OnClickListener() { // from class: P1.i
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    BackButtonFragment.m18053z(this.f8088e, view2);
                }
            });
            viewFindViewById.setContentDescription(FragmentExtensions.m23996e(this, C7996l.f29639a4, new Object[0], null, 4, null));
        } else {
            viewFindViewById = null;
        }
        this.backButton = viewFindViewById;
    }

    /* JADX INFO: renamed from: x, reason: from getter */
    public final View getBackButton() {
        return this.backButton;
    }

    @CallSuper
    /* JADX INFO: renamed from: y */
    public void mo18055y() {
        NavBackStackEntry previousBackStackEntry;
        SavedStateHandle savedStateHandle;
        NavController navControllerM23994c = FragmentExtensions.m23994c(this);
        if (navControllerM23994c != null && (previousBackStackEntry = navControllerM23994c.getPreviousBackStackEntry()) != null && (savedStateHandle = previousBackStackEntry.getSavedStateHandle()) != null) {
        }
        FragmentExtensions.m23999h(this);
    }
}
