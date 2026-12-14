package com.adguard.android.ui.fragment.protection;

/** TrackingProtectionFragment.kt */
public final class TrackingProtectionFragment$E$c extends kotlin.jvm.internal.r implements t7.a {
    public final com.adguard.mobile.multikit.common.ui.view.AnimationView e;
    public final android.os.Parcelable i;
    public final com.adguard.android.ui.fragment.protection.TrackingProtectionFragment j;
    public final com.adguard.mobile.multikit.common.ui.view.collapsing.CollapsingView k;

    public TrackingProtectionFragment$E$c(com.adguard.mobile.multikit.common.ui.view.AnimationView animationView, android.os.Parcelable parcelable, com.adguard.android.ui.fragment.protection.TrackingProtectionFragment trackingProtectionFragment, com.adguard.mobile.multikit.common.ui.view.collapsing.CollapsingView collapsingView) {
        super(0);
        this.e = animationView;
        this.i = parcelable;
        this.j = trackingProtectionFragment;
        this.k = collapsingView;
    }

    public Object invoke() {
        this.invokeTyped();
        e7.E item = e7.E.a;
        return item;
    }

    public final void invokeTyped() {
        com.adguard.mobile.multikit.common.ui.view.AnimationView animationView = this.e;
        animationView.e();
        android.os.Parcelable parcelable = this.i;
        if (parcelable == null) {
            return;
        }
        com.adguard.android.ui.fragment.protection.TrackingProtectionFragment trackingProtectionFragment = this.j;
        androidx.recyclerview.widget.RecyclerView recyclerView = com.adguard.android.ui.fragment.protection.TrackingProtectionFragment.K(trackingProtectionFragment);
        if (recyclerView == null) {
            com.adguard.android.ui.fragment.protection.TrackingProtectionFragment trackingProtectionFragment2 = this.j;
            androidx.navigation.NavController navController = com.adguard.mobile.multikit.common.ui.extension.i.c((androidx.fragment.app.Fragment) trackingProtectionFragment2);
            if (navController == null) {
                return;
            }
            androidx.navigation.NavBackStackEntry navBackStackEntry = navController.getCurrentBackStackEntry();
            if (navBackStackEntry == null) {
                return;
            }
            androidx.lifecycle.SavedStateHandle savedStateHandle = navBackStackEntry.getSavedStateHandle();
            if (savedStateHandle == null) {
                return;
            }
            Object object = savedStateHandle.get("is_collapsing_view_collapsed");
            Boolean item = Boolean.TRUE;
            boolean flag = kotlin.jvm.internal.p.b(object, (Object) item);
            if (!flag) {
                return;
            }
            com.adguard.mobile.multikit.common.ui.view.collapsing.CollapsingView collapsingView = this.k;
            collapsingView.setExpanded(false, false);
            return;
        }
        androidx.recyclerview.widget.RecyclerView$LayoutManager layoutManager = recyclerView.getLayoutManager();
        if (layoutManager == null) {
            com.adguard.android.ui.fragment.protection.TrackingProtectionFragment trackingProtectionFragment3 = this.j;
            androidx.navigation.NavController navController2 = com.adguard.mobile.multikit.common.ui.extension.i.c((androidx.fragment.app.Fragment) trackingProtectionFragment3);
            if (navController2 == null) {
                return;
            }
            androidx.navigation.NavBackStackEntry navBackStackEntry2 = navController2.getCurrentBackStackEntry();
            if (navBackStackEntry2 == null) {
                return;
            }
            androidx.lifecycle.SavedStateHandle savedStateHandle2 = navBackStackEntry2.getSavedStateHandle();
            if (savedStateHandle2 == null) {
                return;
            }
            Object object2 = savedStateHandle2.get("is_collapsing_view_collapsed");
            Boolean item2 = Boolean.TRUE;
            boolean flag2 = kotlin.jvm.internal.p.b(object2, (Object) item2);
            if (!flag2) {
                return;
            }
            com.adguard.mobile.multikit.common.ui.view.collapsing.CollapsingView collapsingView2 = this.k;
            collapsingView2.setExpanded(false, false);
            return;
        }
        android.os.Parcelable parcelable2 = this.i;
        layoutManager.onRestoreInstanceState(parcelable2);
        com.adguard.android.ui.fragment.protection.TrackingProtectionFragment trackingProtectionFragment4 = this.j;
        androidx.navigation.NavController navController3 = com.adguard.mobile.multikit.common.ui.extension.i.c((androidx.fragment.app.Fragment) trackingProtectionFragment4);
        if (navController3 == null) {
            return;
        }
        androidx.navigation.NavBackStackEntry navBackStackEntry3 = navController3.getCurrentBackStackEntry();
        if (navBackStackEntry3 == null) {
            return;
        }
        androidx.lifecycle.SavedStateHandle savedStateHandle3 = navBackStackEntry3.getSavedStateHandle();
        if (savedStateHandle3 == null) {
            return;
        }
        Object object3 = savedStateHandle3.get("is_collapsing_view_collapsed");
        Boolean item3 = Boolean.TRUE;
        boolean flag3 = kotlin.jvm.internal.p.b(object3, (Object) item3);
        if (!flag3) {
            return;
        }
        com.adguard.mobile.multikit.common.ui.view.collapsing.CollapsingView collapsingView3 = this.k;
        collapsingView3.setExpanded(false, false);
    }
}
