package com.adguard.mobile.multikit.common.ui.behavior;

import android.view.View;
import com.google.android.material.bottomsheet.BottomSheetBehavior$BottomSheetCallback;
import kotlin.jvm.internal.p;

/** ShadowBehavior.kt */
@kotlin.Metadata(
    d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0006\b\u0082\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u00a2\u0006\u0004\b\u0004\u0010\u0005J\u001f\u0010\n\u001a\u00020\t2\u0006\u0010\u0006\u001a\u00020\u00022\u0006\u0010\b\u001a\u00020\u0007H\u0016\u00a2\u0006\u0004\b\n\u0010\u000bJ\u001f\u0010\u000e\u001a\u00020\t2\u0006\u0010\u0006\u001a\u00020\u00022\u0006\u0010\r\u001a\u00020\fH\u0016\u00a2\u0006\u0004\b\u000e\u0010\u000fR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\b\u0010\u0010\u0011\u00a8\u0006\u0012"},
    d2 = {"Lcom/adguard/mobile/multikit/common/ui/behavior/ShadowBehavior$a;", "Lcom/google/android/material/bottomsheet/BottomSheetBehavior$BottomSheetCallback;", "Landroid/view/View;", "child", "<init>", "(Lcom/adguard/mobile/multikit/common/ui/behavior/ShadowBehavior;Landroid/view/View;)V", "bottomSheet", "", "slideOffset", "Lm6/E;", "onSlide", "(Landroid/view/View;F)V", "", "newState", "onStateChanged", "(Landroid/view/View;I)V", "child", "Landroid/view/View;", "common_release"},
    k = 1,
    mv = {1, 9, 0}
)
public final class ShadowBehavior$a extends BottomSheetBehavior$BottomSheetCallback {
    public final View child;
    public final ShadowBehavior b;

    public ShadowBehavior$a(ShadowBehavior shadowBehavior, View child) {
        p.f(child, "child");
        this.b = shadowBehavior;
        this.child = child;
    }

    public void onSlide(View bottomSheet, float slideOffset) {
        p.f(bottomSheet, "bottomSheet");
        this.child.setAlpha(Math.abs(slideOffset) * ShadowBehavior.a(this.b));
    }

    public void onStateChanged(View bottomSheet, int newState) {
        p.f(bottomSheet, "bottomSheet");
    }
}
