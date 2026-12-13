package com.adguard.android.p298ui.view;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.core.view.ViewGroup2;
import ch.qos.logback.core.CoreConstants;
import com.adguard.mobile.multikit.common.p300ui.view.collapsing.CollapsingView;
import com.google.android.material.appbar.AppBarLayout;
import java.util.HashSet;
import p334f7._Arrays;
import p568kotlin.Metadata;
import p568kotlin.jvm.internal.DefaultConstructorMarker;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: compiled from: BottomAppBarBehavior.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m34208d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u0015\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B!\b\u0007\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0007\u0010\bJ'\u0010\u000e\u001a\u00020\r2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\u00022\u0006\u0010\f\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ'\u0010\u0010\u001a\u00020\r2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\u00022\u0006\u0010\f\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0010\u0010\u000fJ\u0019\u0010\u0015\u001a\u00020\u00142\n\u0010\u0013\u001a\u00020\u0011\"\u00020\u0012¢\u0006\u0004\b\u0015\u0010\u0016R$\u0010\u001a\u001a\u0012\u0012\u0004\u0012\u00020\u00120\u0017j\b\u0012\u0004\u0012\u00020\u0012`\u00188\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u0019¨\u0006\u001b"}, m34209d2 = {"Lcom/adguard/android/ui/view/BottomAppBarBehavior;", "Landroidx/coordinatorlayout/widget/CoordinatorLayout$Behavior;", "Landroid/view/View;", "Landroid/content/Context;", CoreConstants.CONTEXT_SCOPE_VALUE, "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "Landroidx/coordinatorlayout/widget/CoordinatorLayout;", "parent", "child", "dependency", "", "layoutDependsOn", "(Landroidx/coordinatorlayout/widget/CoordinatorLayout;Landroid/view/View;Landroid/view/View;)Z", "onDependentViewChanged", "", "", "ids", "Le7/E;", "a", "([I)V", "Ljava/util/HashSet;", "Lkotlin/collections/HashSet;", "Ljava/util/HashSet;", "ignoredViewIds", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
public final class BottomAppBarBehavior extends CoordinatorLayout.Behavior<View> {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final HashSet<Integer> ignoredViewIds;

    /* JADX WARN: Multi-variable type inference failed */
    public BottomAppBarBehavior() {
        this(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0);
    }

    /* JADX INFO: renamed from: a */
    public final void m23389a(int... ids) {
        Intrinsics3.m34267g(ids, "ids");
        this.ignoredViewIds.addAll(_Arrays.m28473K0(ids));
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
    public boolean layoutDependsOn(CoordinatorLayout parent, View child, View dependency) {
        Intrinsics3.m34267g(parent, "parent");
        Intrinsics3.m34267g(child, "child");
        Intrinsics3.m34267g(dependency, "dependency");
        return dependency instanceof AppBarLayout;
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
    public boolean onDependentViewChanged(CoordinatorLayout parent, View child, View dependency) {
        Intrinsics3.m34267g(parent, "parent");
        Intrinsics3.m34267g(child, "child");
        Intrinsics3.m34267g(dependency, "dependency");
        CollapsingView collapsingView = dependency instanceof CollapsingView ? (CollapsingView) dependency : null;
        if (collapsingView == null) {
            return super.onDependentViewChanged(parent, child, dependency);
        }
        int height = collapsingView.getHeight();
        collapsingView.setY(Math.max(0, parent.getHeight() - height));
        collapsingView.requestLayout();
        for (View view : ViewGroup2.getChildren(parent)) {
            if (!Intrinsics3.m34262b(view, child) && !Intrinsics3.m34262b(view, dependency) && !this.ignoredViewIds.contains(Integer.valueOf(view.getId()))) {
                ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
                ViewGroup.MarginLayoutParams marginLayoutParams = layoutParams instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams : null;
                if (marginLayoutParams != null) {
                    marginLayoutParams.bottomMargin = height;
                }
                view.setNestedScrollingEnabled(false);
                view.requestLayout();
            }
        }
        ViewGroup.LayoutParams layoutParams2 = child.getLayoutParams();
        ViewGroup.MarginLayoutParams marginLayoutParams2 = layoutParams2 instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams2 : null;
        if (marginLayoutParams2 != null) {
            marginLayoutParams2.bottomMargin = height - collapsingView.getOffset();
        }
        child.requestLayout();
        return false;
    }

    public BottomAppBarBehavior(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.ignoredViewIds = new HashSet<>();
    }

    public /* synthetic */ BottomAppBarBehavior(Context context, AttributeSet attributeSet, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? null : context, (i10 & 2) != 0 ? null : attributeSet);
    }
}
