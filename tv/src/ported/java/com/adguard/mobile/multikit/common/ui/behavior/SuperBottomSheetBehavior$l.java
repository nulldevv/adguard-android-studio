package com.adguard.mobile.multikit.common.ui.behavior;

/** SuperBottomSheetBehavior.kt */
public final class SuperBottomSheetBehavior$l extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final com.adguard.mobile.multikit.common.ui.behavior.SuperBottomSheetBehavior e;
    public final androidx.coordinatorlayout.widget.CoordinatorLayout i;

    public SuperBottomSheetBehavior$l(com.adguard.mobile.multikit.common.ui.behavior.SuperBottomSheetBehavior superBottomSheetBehavior, androidx.coordinatorlayout.widget.CoordinatorLayout coordinatorLayout) {
        super(1);
        this.e = superBottomSheetBehavior;
        this.i = coordinatorLayout;
    }

    public final void a(int value) {
        com.adguard.mobile.multikit.common.ui.behavior.SuperBottomSheetBehavior superBottomSheetBehavior = this.e;
        androidx.coordinatorlayout.widget.CoordinatorLayout coordinatorLayout = this.i;
        int value2 = ((android.view.View) coordinatorLayout).getHeight();
        com.adguard.mobile.multikit.common.ui.behavior.SuperBottomSheetBehavior.g(superBottomSheetBehavior, value, value2);
    }

    public Object invoke(Object object) {
        Number number = (Number) object;
        int value = number.intValue();
        this.a(value);
        m6.E item = m6.E.a;
        return item;
    }
}
