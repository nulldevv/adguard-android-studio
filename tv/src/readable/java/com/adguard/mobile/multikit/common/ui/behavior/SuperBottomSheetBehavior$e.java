package com.adguard.mobile.multikit.common.ui.behavior;

import android.view.View;
import com.adguard.mobile.multikit.common.ui.behavior.SuperBottomSheetBehavior;
import com.adguard.mobile.multikit.common.ui.behavior.SuperBottomSheetBehavior$f;
import kotlin.jvm.internal.p;

/** SuperBottomSheetBehavior.kt */
@kotlin.Metadata(
    d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0082\u0004\u0018\u00002\u00180\u0001R\u0014\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u0001\u0012\u0004\u0012\u00028\u00020\u0002B\u0007\u00a2\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\n\u001a\u00020\t2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016\u00a2\u0006\u0004\b\n\u0010\u000b\u00a8\u0006\f"},
    d2 = {"Lcom/adguard/mobile/multikit/common/ui/behavior/SuperBottomSheetBehavior$e;", "Lcom/adguard/mobile/multikit/common/ui/behavior/SuperBottomSheetBehavior$f;", "Lcom/adguard/mobile/multikit/common/ui/behavior/SuperBottomSheetBehavior;", "<init>", "(Lcom/adguard/mobile/multikit/common/ui/behavior/SuperBottomSheetBehavior;)V", "Landroid/view/View;", "bottomSheet", "", "slideOffset", "Lm6/E;", "onSlide", "(Landroid/view/View;F)V", "common_release"},
    k = 1,
    mv = {1, 9, 0}
)
public final class SuperBottomSheetBehavior$e extends SuperBottomSheetBehavior$f {
    public final SuperBottomSheetBehavior b;

    public SuperBottomSheetBehavior$e(SuperBottomSheetBehavior superBottomSheetBehavior) {
        super(superBottomSheetBehavior);
        this.b = superBottomSheetBehavior;
    }

    public void onSlide(View view, float f3) {
        p.f(view, "bottomSheet");
        float f4 = this.b.l();
        View view2 = null;
        View view3 = null;
        if (f3 > f4) {
            View view4;
            view = view2 = SuperBottomSheetBehavior.b(this.b);
            if (view2 == null) {
                p.w("content");
                view = null;
            }
            view2 = view4 = SuperBottomSheetBehavior.d(this.b);
            if (view4 == null) {
                p.w("preview");
                view2 = null;
            }
            view.setTranslationY(-((float)view2.getHeight()));
            view = view2 = SuperBottomSheetBehavior.d(this.b);
            if (view2 == null) {
                p.w("preview");
                view = null;
            }
            view2 = view4 = SuperBottomSheetBehavior.d(this.b);
            if (view4 == null) {
                p.w("preview");
                view2 = null;
            }
            view.setTranslationY(-((float)view2.getHeight()));
            view = view2 = SuperBottomSheetBehavior.d(this.b);
            if (view2 == null) {
                p.w("preview");
                view = null;
            }
            view.setAlpha(0.0f);
            view = view2 = SuperBottomSheetBehavior.b(this.b);
            if (view2 == null) {
                p.w("content");
                view = null;
            }
            view.setAlpha((f3 - this.b.l()) / (1.0f - this.b.l()));
            view = view2 = SuperBottomSheetBehavior.d(this.b);
            if (view2 == null) {
                p.w("preview");
                view = null;
            }
            view.setVisibility(4);
            view = SuperBottomSheetBehavior.b(this.b);
            if (view == null) {
                p.w("content");
                view = view3;
            }
            view.setVisibility(0);
        } else {
            view = view3 = SuperBottomSheetBehavior.b(this.b);
            if (view3 == null) {
                p.w("content");
                view = null;
            }
            view.setTranslationY(0.0f);
            view = view3 = SuperBottomSheetBehavior.d(this.b);
            if (view3 == null) {
                p.w("preview");
                view = null;
            }
            view.setTranslationY(0.0f);
            view = view3 = SuperBottomSheetBehavior.b(this.b);
            if (view3 == null) {
                p.w("content");
                view = null;
            }
            view.setAlpha(0.0f);
            view = view3 = SuperBottomSheetBehavior.d(this.b);
            if (view3 == null) {
                p.w("preview");
                view = null;
            }
            view.setAlpha(Math.abs(f3 - this.b.l()) / this.b.l());
            view = view3 = SuperBottomSheetBehavior.d(this.b);
            if (view3 == null) {
                p.w("preview");
                view = null;
            }
            view.setVisibility(0);
            view = SuperBottomSheetBehavior.b(this.b);
            if (view == null) {
                p.w("content");
                view = view2;
            }
            view.setVisibility(4);
        }
    }
}
