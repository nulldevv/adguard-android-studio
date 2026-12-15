package com.adguard.mobile.multikit.common.ui.behavior;

import android.view.View;
import android.view.ViewGroup.LayoutParams;
import androidx.coordinatorlayout.widget.CoordinatorLayout$Behavior;
import kotlin.jvm.internal.p;

/** Extensions.kt */
@kotlin.Metadata(
    d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a-\u0010\u0004\u001a\u0004\u0018\u00018\u0001\"\b\b\u0000\u0010\u0001*\u00020\u0000\"\u000e\b\u0001\u0010\u0003*\b\u0012\u0004\u0012\u00028\u00000\u0002*\u00028\u0000\u00a2\u0006\u0004\b\u0004\u0010\u0005\u00a8\u0006\u0006"},
    d2 = {"Landroid/view/View;", "V", "Landroidx/coordinatorlayout/widget/CoordinatorLayout$Behavior;", "T", "a", "(Landroid/view/View;)Landroidx/coordinatorlayout/widget/CoordinatorLayout$Behavior;", "common_release"},
    k = 2,
    mv = {1, 9, 0}
)
public final class a {
    private a() {}

    public static final CoordinatorLayout$Behavior a(View view) {
        p.g(view, "<this>");
        LayoutParams layoutParams = view.getLayoutParams();
        boolean flag = layoutParams instanceof androidx.coordinatorlayout.widget.CoordinatorLayout$LayoutParams;
        Object value = null;
        androidx.coordinatorlayout.widget.CoordinatorLayout$LayoutParams layoutParams2;
        if (flag) {
            layoutParams2 = (androidx.coordinatorlayout.widget.CoordinatorLayout$LayoutParams)layoutParams;
        } else {
            layoutParams2 = null;
        }

        CoordinatorLayout$Behavior behavior = (CoordinatorLayout$Behavior)value;
        if (layoutParams2 != null) {
            CoordinatorLayout$Behavior behavior2 = layoutParams2.getBehavior();
            behavior = (CoordinatorLayout$Behavior)value;
            if (behavior2 instanceof CoordinatorLayout$Behavior) {
                behavior = behavior2;
            }
        }

        return behavior;
    }
}
