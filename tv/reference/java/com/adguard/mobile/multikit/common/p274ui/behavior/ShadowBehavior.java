package com.adguard.mobile.multikit.common.p274ui.behavior;

import android.view.View;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import p522kotlin.Metadata;
import p522kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ShadowBehavior.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m19801d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0000\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001\u000eB\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J'\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\u00022\u0006\u0010\n\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\f\u0010\rR\u0014\u0010\u0004\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, m19802d2 = {"Lcom/adguard/mobile/multikit/common/ui/behavior/ShadowBehavior;", "Landroidx/coordinatorlayout/widget/CoordinatorLayout$Behavior;", "Landroid/view/View;", "", "shadowAlphaFactor", "<init>", "(F)V", "Landroidx/coordinatorlayout/widget/CoordinatorLayout;", "parent", "child", "dependency", "", "layoutDependsOn", "(Landroidx/coordinatorlayout/widget/CoordinatorLayout;Landroid/view/View;Landroid/view/View;)Z", "a", "F", "common_release"}, m19803k = 1, m19804mv = {1, 9, 0})
public final class ShadowBehavior extends CoordinatorLayout.Behavior<View> {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final float shadowAlphaFactor;

    /* JADX INFO: renamed from: com.adguard.mobile.multikit.common.ui.behavior.ShadowBehavior$a */
    /* JADX INFO: compiled from: ShadowBehavior.kt */
    @Metadata(m19801d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0006\b\u0082\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001f\u0010\n\u001a\u00020\t2\u0006\u0010\u0006\u001a\u00020\u00022\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u001f\u0010\u000e\u001a\u00020\t2\u0006\u0010\u0006\u001a\u00020\u00022\u0006\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b\u000e\u0010\u000fR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\u0011¨\u0006\u0012"}, m19802d2 = {"Lcom/adguard/mobile/multikit/common/ui/behavior/ShadowBehavior$a;", "Lcom/google/android/material/bottomsheet/BottomSheetBehavior$BottomSheetCallback;", "Landroid/view/View;", "child", "<init>", "(Lcom/adguard/mobile/multikit/common/ui/behavior/ShadowBehavior;Landroid/view/View;)V", "bottomSheet", "", "slideOffset", "Lm6/E;", "onSlide", "(Landroid/view/View;F)V", "", "newState", "onStateChanged", "(Landroid/view/View;I)V", "a", "Landroid/view/View;", "common_release"}, m19803k = 1, m19804mv = {1, 9, 0})
    public final class C4218a extends BottomSheetBehavior.BottomSheetCallback {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        public final View child;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ ShadowBehavior f10796b;

        public C4218a(ShadowBehavior shadowBehavior, View child) {
            Intrinsics.m19859f(child, "child");
            this.f10796b = shadowBehavior;
            this.child = child;
        }

        @Override // com.google.android.material.bottomsheet.BottomSheetBehavior.BottomSheetCallback
        public void onSlide(View bottomSheet, float slideOffset) {
            Intrinsics.m19859f(bottomSheet, "bottomSheet");
            this.child.setAlpha(Math.abs(slideOffset) * this.f10796b.shadowAlphaFactor);
        }

        @Override // com.google.android.material.bottomsheet.BottomSheetBehavior.BottomSheetCallback
        public void onStateChanged(View bottomSheet, int newState) {
            Intrinsics.m19859f(bottomSheet, "bottomSheet");
        }
    }

    public ShadowBehavior(float f9) {
        this.shadowAlphaFactor = f9;
        if (0.0f > f9 || f9 > 1.0f) {
            throw new IllegalArgumentException("Failed requirement.".toString());
        }
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
    public boolean layoutDependsOn(CoordinatorLayout parent, View child, View dependency) {
        Intrinsics.m19859f(parent, "parent");
        Intrinsics.m19859f(child, "child");
        Intrinsics.m19859f(dependency, "dependency");
        try {
            SuperBottomSheetBehavior superBottomSheetBehavior = (SuperBottomSheetBehavior) C4233a.m11932a(dependency);
            if (superBottomSheetBehavior == null) {
                return false;
            }
            superBottomSheetBehavior.addBottomSheetCallback(new C4218a(this, child));
            return true;
        } catch (Throwable unused) {
            return false;
        }
    }
}
