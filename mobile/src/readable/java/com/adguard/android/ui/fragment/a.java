package com.adguard.android.ui.fragment;

import P1.i;
import Z4.k;
import android.os.Bundle;
import android.os.Parcelable;
import android.view.View;
import androidx.lifecycle.SavedStateHandle;
import androidx.navigation.NavBackStackEntry;
import androidx.navigation.NavController;
import e.f;
import e.l;
import kotlin.jvm.internal.p;

/** BackButtonFragment.kt */
@kotlin.Metadata(
    d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\b&\u0018\u0000 \u00132\u00020\u0001:\u0001\u0014B\u0007\u00a2\u0006\u0004\b\u0002\u0010\u0003J!\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0016\u00a2\u0006\u0004\b\t\u0010\nJ\u000f\u0010\u000b\u001a\u00020\bH\u0015\u00a2\u0006\u0004\b\u000b\u0010\u0003R$\u0010\u0012\u001a\u0004\u0018\u00010\u00048\u0004@\u0004X\u0084\u000e\u00a2\u0006\u0012\n\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011\u00a8\u0006\u0015"},
    d2 = {"Lcom/adguard/android/ui/fragment/a;", "LZ4/k;", "<init>", "()V", "Landroid/view/View;", "view", "Landroid/os/Bundle;", "savedInstanceState", "Le7/E;", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "y", "backButton", "Landroid/view/View;", "x", "()Landroid/view/View;", "setBackButton", "(Landroid/view/View;)V", "backButton", "k", "a", "base_mobileRelease"},
    k = 1,
    mv = {1, 9, 0}
)
public abstract class a extends k {
    public static final com.adguard.android.ui.fragment.a$a k = new com.adguard.android.ui.fragment.a$a(null);
    public View backButton;

    public static void w(a value, View view) {
        z(value, view);
    }

    public static final void z(a value, View view) {
        p.g(value, "this$0");
        value.y();
    }

    public void onViewCreated(View view, Bundle savedInstanceState) {
        p.g(view, "view");
        super.onViewCreated(view, savedInstanceState);
        view = view.findViewById(f.n1);
        if (view != null) {
            view.setOnClickListener(new i(this));
            view.setContentDescription(com.adguard.mobile.multikit.common.ui.extension.i.e(this, l.a4, new Object[0], null, 4, null));
        } else {
            view = null;
        }

        this.backButton = view;
    }

    public final View x() {
        return this.backButton;
    }

    public void y() {
        NavController navController = com.adguard.mobile.multikit.common.ui.extension.i.c(this);
        if (navController != null) {
            NavBackStackEntry previousBackStackEntry = navController.getPreviousBackStackEntry();
            if (previousBackStackEntry != null) {
                SavedStateHandle savedStateHandle = previousBackStackEntry.getSavedStateHandle();
                if (savedStateHandle != null) {
                    Parcelable parcelable = (Parcelable)savedStateHandle.remove("recent_list_state");
                }
            }
        }

        com.adguard.mobile.multikit.common.ui.extension.i.h(this);
    }
}
