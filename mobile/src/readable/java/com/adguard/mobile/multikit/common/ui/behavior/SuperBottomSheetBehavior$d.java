package com.adguard.mobile.multikit.common.ui.behavior;

import android.view.View;
import com.adguard.mobile.multikit.common.ui.behavior.SuperBottomSheetBehavior$f;
import kotlin.jvm.internal.p;

/** SuperBottomSheetBehavior.kt */
@kotlin.Metadata(
    d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0082\u0004\u0018\u00002\u00180\u0001R\u0014\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u0001\u0012\u0004\u0012\u00028\u00020\u0002B\u0007\u00a2\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\n\u001a\u00020\t2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016\u00a2\u0006\u0004\b\n\u0010\u000b\u00a8\u0006\f"},
    d2 = {"Lcom/adguard/mobile/multikit/common/ui/behavior/SuperBottomSheetBehavior$d;", "Lcom/adguard/mobile/multikit/common/ui/behavior/SuperBottomSheetBehavior$f;", "Lcom/adguard/mobile/multikit/common/ui/behavior/SuperBottomSheetBehavior;", "<init>", "(Lcom/adguard/mobile/multikit/common/ui/behavior/SuperBottomSheetBehavior;)V", "Landroid/view/View;", "bottomSheet", "", "slideOffset", "Le7/E;", "onSlide", "(Landroid/view/View;F)V", "common_release"},
    k = 1,
    mv = {1, 9, 0}
)
public final class SuperBottomSheetBehavior$d extends SuperBottomSheetBehavior$f {
    public final SuperBottomSheetBehavior b;

    public SuperBottomSheetBehavior$d(SuperBottomSheetBehavior superBottomSheetBehavior) {
        super(superBottomSheetBehavior);
        this.b = superBottomSheetBehavior;
    }

    public void onSlide(View bottomSheet, float slideOffset) {
        p.g(bottomSheet, "bottomSheet");
        float amount = this.b.l();
        Object value = null;
        Object value2 = null;
        if (slideOffset > amount) {
            value = SuperBottomSheetBehavior.d(this.b);
            bottomSheet = (View)value;
            if (value == null) {
                p.x("preview");
                bottomSheet = null;
            }

            bottomSheet.setAlpha(0.0F);
            value = SuperBottomSheetBehavior.b(this.b);
            bottomSheet = (View)value;
            if (value == null) {
                p.x("content");
                bottomSheet = null;
            }

            bottomSheet.setAlpha((slideOffset - this.b.l()) / (1.0F - this.b.l()));
            value = SuperBottomSheetBehavior.d(this.b);
            bottomSheet = (View)value;
            if (value == null) {
                p.x("preview");
                bottomSheet = null;
            }

            bottomSheet.setVisibility(4);
            bottomSheet = SuperBottomSheetBehavior.b(this.b);
            if (bottomSheet == null) {
                p.x("content");
                bottomSheet = (View)value2;
            }

            bottomSheet.setVisibility(0);
        } else {
            value2 = SuperBottomSheetBehavior.b(this.b);
            bottomSheet = (View)value2;
            if (value2 == null) {
                p.x("content");
                bottomSheet = null;
            }

            bottomSheet.setAlpha(0.0F);
            value2 = SuperBottomSheetBehavior.d(this.b);
            bottomSheet = (View)value2;
            if (value2 == null) {
                p.x("preview");
                bottomSheet = null;
            }

            bottomSheet.setAlpha(Math.abs(slideOffset - this.b.l()) / this.b.l());
            value2 = SuperBottomSheetBehavior.d(this.b);
            bottomSheet = (View)value2;
            if (value2 == null) {
                p.x("preview");
                bottomSheet = null;
            }

            bottomSheet.setVisibility(0);
            bottomSheet = SuperBottomSheetBehavior.b(this.b);
            if (bottomSheet == null) {
                p.x("content");
                bottomSheet = (View)value;
            }

            bottomSheet.setVisibility(4);
        }
    }
}
