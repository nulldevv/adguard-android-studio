package com.adguard.mobile.multikit.common.ui.dsl.recycler.layoutmanager;

/** LinearRecyclerLayoutManager.kt */
public final class LinearRecyclerLayoutManager$a extends kotlin.jvm.internal.r implements t7.a {
    public final com.adguard.mobile.multikit.common.ui.dsl.recycler.layoutmanager.LinearRecyclerLayoutManager e;
    public final int i;

    public LinearRecyclerLayoutManager$a(com.adguard.mobile.multikit.common.ui.dsl.recycler.layoutmanager.LinearRecyclerLayoutManager linearRecyclerLayoutManager, int value) {
        super(0);
        this.e = linearRecyclerLayoutManager;
        this.i = value;
    }

    public final androidx.recyclerview.widget.OrientationHelper a() {
        com.adguard.mobile.multikit.common.ui.dsl.recycler.layoutmanager.LinearRecyclerLayoutManager linearRecyclerLayoutManager = this.e;
        int value = this.i;
        return androidx.recyclerview.widget.OrientationHelper.createOrientationHelper((androidx.recyclerview.widget.RecyclerView$LayoutManager) linearRecyclerLayoutManager, value);
    }

    public Object invoke() {
        androidx.recyclerview.widget.OrientationHelper orientationHelper = this.a();
        return orientationHelper;
    }
}
