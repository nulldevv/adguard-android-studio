package com.adguard.mobile.multikit.common.ui.behavior.dialog;

import android.view.View;
import android.view.ViewParent;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.p;
import kotlin.jvm.internal.r;
import m6.E;
import w3.a;

/** BottomDialogBehavior.kt */
@kotlin.Metadata(
    d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u0003\"\b\b\u0000\u0010\u0001*\u00020\u00002\u0006\u0010\u0002\u001a\u00028\u0000H\n\u00a2\u0006\u0004\b\u0004\u0010\u0005"},
    d2 = {"Landroid/view/View;", "V", "it", "Lm6/E;", "b", "(Landroid/view/View;)V"},
    k = 3,
    mv = {1, 9, 0}
)
public final class BottomDialogBehavior$c extends r implements Function1 {
    public final View e;

    public BottomDialogBehavior$c(View view) {
        super(1);
        this.e = view;
    }

    public static void a(float amount, View view) {
        c(amount, view);
    }

    public static final void c(float amount, View view) {
        p.f(view, "$dialogView");
        view.offsetTopAndBottom((int)(amount - view.getTop()));
        view.setTranslationY(0.0F);
    }

    public final void b(View it) {
        p.f(it, "it");
        float measuredHeight = this.e.getMeasuredHeight();
        ViewParent parent = this.e.getParent();
        if (parent instanceof View) {
            it = (View)parent;
        } else {
            it = null;
        }

        if (it != null) {
            float height = it.getHeight();
            float amount = this.e.getY();
            measuredHeight = height - measuredHeight;
            this.e.setTranslationY(height - amount);
            this.e.animate().setStartDelay(200L).setDuration(300L).translationY(measuredHeight - amount).withEndAction(new a(measuredHeight, this.e)).start();
        }
    }

    public Object invoke(Object value) {
        this.b((View)value);
        return E.a;
    }
}
