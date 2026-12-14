package com.adguard.android.ui.fragment.statistics;

/** RecentActivityFragment.kt */
public final class RecentActivityFragment$e$a extends kotlin.jvm.internal.r implements t7.a {
    public final com.adguard.mobile.multikit.common.ui.view.construct.ConstructLEIT e;
    public final android.os.Parcelable i;
    public final androidx.recyclerview.widget.RecyclerView j;
    public final com.adguard.android.ui.fragment.statistics.RecentActivityFragment k;
    public final com.adguard.mobile.multikit.common.ui.view.collapsing.CollapsingView l;

    public RecentActivityFragment$e$a(com.adguard.mobile.multikit.common.ui.view.construct.ConstructLEIT constructLEIT, android.os.Parcelable parcelable, androidx.recyclerview.widget.RecyclerView recyclerView, com.adguard.android.ui.fragment.statistics.RecentActivityFragment recentActivityFragment, com.adguard.mobile.multikit.common.ui.view.collapsing.CollapsingView collapsingView) {
        super(0);
        this.e = constructLEIT;
        this.i = parcelable;
        this.j = recyclerView;
        this.k = recentActivityFragment;
        this.l = collapsingView;
    }

    public Object invoke() {
        this.invokeTyped();
        e7.E item = e7.E.a;
        return item;
    }

    public final void invokeTyped() {
        com.adguard.mobile.multikit.common.ui.view.construct.ConstructLEIT constructLEIT = this.e;
        constructLEIT.setEnabled(true);
        android.os.Parcelable parcelable = this.i;
        if (parcelable == null) {
            return;
        }
        androidx.recyclerview.widget.RecyclerView recyclerView = this.j;
        androidx.recyclerview.widget.RecyclerView$LayoutManager layoutManager = recyclerView.getLayoutManager();
        if (layoutManager == null) {
            com.adguard.android.ui.fragment.statistics.RecentActivityFragment recentActivityFragment = this.k;
            androidx.navigation.NavController navController = com.adguard.mobile.multikit.common.ui.extension.i.c((androidx.fragment.app.Fragment) recentActivityFragment);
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
            com.adguard.mobile.multikit.common.ui.view.collapsing.CollapsingView collapsingView = this.l;
            if (collapsingView == null) {
                return;
            }
            ((com.google.android.material.appbar.AppBarLayout) collapsingView).setExpanded(false);
            return;
        }
        android.os.Parcelable parcelable2 = this.i;
        layoutManager.onRestoreInstanceState(parcelable2);
        com.adguard.android.ui.fragment.statistics.RecentActivityFragment recentActivityFragment2 = this.k;
        androidx.navigation.NavController navController2 = com.adguard.mobile.multikit.common.ui.extension.i.c((androidx.fragment.app.Fragment) recentActivityFragment2);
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
        com.adguard.mobile.multikit.common.ui.view.collapsing.CollapsingView collapsingView2 = this.l;
        if (collapsingView2 == null) {
            return;
        }
        ((com.google.android.material.appbar.AppBarLayout) collapsingView2).setExpanded(false);
    }
}
