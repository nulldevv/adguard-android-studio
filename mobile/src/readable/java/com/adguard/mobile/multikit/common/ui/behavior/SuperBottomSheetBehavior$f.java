package com.adguard.mobile.multikit.common.ui.behavior;

import android.view.View;
import com.google.android.material.bottomsheet.BottomSheetBehavior$BottomSheetCallback;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.p;

/** SuperBottomSheetBehavior.kt */
@kotlin.Metadata(
    d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u00a2\u0004\u0018\u00002\u00020\u0001B\u0007\u00a2\u0006\u0004\b\u0002\u0010\u0003J\u001f\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0016\u00a2\u0006\u0004\b\t\u0010\n\u00a8\u0006\u000b"},
    d2 = {"Lcom/adguard/mobile/multikit/common/ui/behavior/SuperBottomSheetBehavior$f;", "Lcom/google/android/material/bottomsheet/BottomSheetBehavior$BottomSheetCallback;", "<init>", "(Lcom/adguard/mobile/multikit/common/ui/behavior/SuperBottomSheetBehavior;)V", "Landroid/view/View;", "bottomSheet", "", "newState", "Le7/E;", "onStateChanged", "(Landroid/view/View;I)V", "common_release"},
    k = 1,
    mv = {1, 9, 0}
)
public abstract class SuperBottomSheetBehavior$f extends BottomSheetBehavior$BottomSheetCallback {
    public final SuperBottomSheetBehavior a;

    public SuperBottomSheetBehavior$f(SuperBottomSheetBehavior superBottomSheetBehavior) {
        this.a = superBottomSheetBehavior;
    }

    public static void a(Function1 action, View view) {
        b(action, view);
    }

    public static final void b(Function1 action, View view) {
        action.invoke(view);
    }

    public void onStateChanged(View bottomSheet, int newState) {
        p.g(bottomSheet, "bottomSheet");
        Object value = null;
        if (newState != 3) {
            if (newState == 4) {
                Function1 action = this.a.m();
                if (action != null) {
                    value = SuperBottomSheetBehavior.d(this.a);
                    bottomSheet = (View)value;
                    if (value == null) {
                        p.x("preview");
                        bottomSheet = null;
                    }

                    action.invoke(bottomSheet);
                }

                action = this.a.j();
                if (action != null) {
                    value = SuperBottomSheetBehavior.b(this.a);
                    bottomSheet = (View)value;
                    if (value == null) {
                        p.x("content");
                        bottomSheet = null;
                    }

                    action.invoke(bottomSheet);
                }

                bottomSheet = SuperBottomSheetBehavior.e(this.a);
                if (bottomSheet != null) {
                    bottomSheet.setOnClickListener(null);
                    bottomSheet.setClickable(false);
                }
            }
        } else {
            Function1 action2 = this.a.n();
            if (action2 != null) {
                View view = SuperBottomSheetBehavior.d(this.a);
                bottomSheet = view;
                if (view == null) {
                    p.x("preview");
                    bottomSheet = null;
                }

                action2.invoke(bottomSheet);
            }

            action2 = this.a.k();
            if (action2 != null) {
                View view2 = SuperBottomSheetBehavior.b(this.a);
                bottomSheet = view2;
                if (view2 == null) {
                    p.x("content");
                    bottomSheet = null;
                }

                action2.invoke(bottomSheet);
            }

            if (this.a.o() != null) {
                SuperBottomSheetBehavior superBottomSheetBehavior = this.a;
                View view3 = SuperBottomSheetBehavior.e(superBottomSheetBehavior);
                if (view3 != null) {
                    action2 = superBottomSheetBehavior.o();
                    c value2 = (c)value;
                    if (action2 != null) {
                        value2 = new c(action2);
                    }

                    view3.setOnClickListener(value2);
                }
            }
        }
    }
}
