package p505v2;

import android.view.View;
import android.view.ViewGroup;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import p568kotlin.Metadata;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: v2.d, reason: use source file name */
/* JADX INFO: compiled from: CoordinatorLayoutChildHelper.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m34208d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u0015\u0010\u000b\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u000b\u0010\fJ\r\u0010\r\u001a\u00020\u0006¢\u0006\u0004\b\r\u0010\u0003J\u000f\u0010\u000e\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u000e\u0010\u0003R\u0018\u0010\u0011\u001a\u0004\u0018\u00010\u000f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\r\u0010\u0010R\u0018\u0010\u0013\u001a\u0004\u0018\u00010\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0007\u0010\u0012R\u0018\u0010\u0016\u001a\u0004\u0018\u00010\u00148\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000e\u0010\u0015R\u0016\u0010\u0018\u001a\u00020\t8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000b\u0010\u0017¨\u0006\u0019"}, m34209d2 = {"Lv2/d;", "", "<init>", "()V", "Landroid/view/View;", "view", "Le7/E;", "b", "(Landroid/view/View;)V", "", "enabled", DateTokenConverter.CONVERTER_KEY, "(Z)V", "a", "c", "", "Ljava/lang/Integer;", "lastYPosition", "Landroid/view/View;", "coordinatorChildView", "Landroidx/coordinatorlayout/widget/CoordinatorLayout;", "Landroidx/coordinatorlayout/widget/CoordinatorLayout;", "coordinatorParentView", "Z", "isBottomMatchingBehaviourEnabled", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
public final class CoordinatorLayoutChildHelper {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public Integer lastYPosition;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public View coordinatorChildView;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public CoordinatorLayout coordinatorParentView;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public boolean isBottomMatchingBehaviourEnabled;

    /* JADX INFO: renamed from: a */
    public final void m39182a() {
        View view;
        CoordinatorLayout coordinatorLayout;
        if (!this.isBottomMatchingBehaviourEnabled || (view = this.coordinatorChildView) == null || (coordinatorLayout = this.coordinatorParentView) == null) {
            return;
        }
        int[] iArr = new int[2];
        view.getLocationOnScreen(iArr);
        int i10 = iArr[1];
        Integer num = this.lastYPosition;
        if (num != null && i10 == num.intValue()) {
            return;
        }
        int height = iArr[1] + view.getHeight();
        this.lastYPosition = Integer.valueOf(iArr[1]);
        int[] iArr2 = new int[2];
        coordinatorLayout.getLocationOnScreen(iArr2);
        int height2 = height - (iArr2[1] + coordinatorLayout.getHeight());
        if (height2 != 0) {
            ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
            CoordinatorLayout.LayoutParams layoutParams2 = layoutParams instanceof CoordinatorLayout.LayoutParams ? (CoordinatorLayout.LayoutParams) layoutParams : null;
            if (layoutParams2 != null) {
                ((ViewGroup.MarginLayoutParams) layoutParams2).bottomMargin += height2;
                view.setLayoutParams(layoutParams2);
            }
        }
    }

    /* JADX INFO: renamed from: b */
    public final void m39183b(View view) {
        Intrinsics3.m34267g(view, "view");
        this.lastYPosition = null;
        this.coordinatorChildView = null;
        this.coordinatorParentView = null;
        while (true) {
            if (!((view != null ? view.getParent() : null) instanceof View) || this.coordinatorParentView != null) {
                return;
            }
            Object parent = view.getParent();
            Intrinsics3.m34266f(parent, "getParent(...)");
            if (parent instanceof CoordinatorLayout) {
                this.coordinatorParentView = (CoordinatorLayout) parent;
                this.coordinatorChildView = view;
            } else {
                view = parent instanceof View ? (View) parent : null;
            }
        }
    }

    /* JADX INFO: renamed from: c */
    public final void m39184c() {
        CoordinatorLayout.LayoutParams layoutParams;
        View view = this.coordinatorChildView;
        if (view == null || (layoutParams = (CoordinatorLayout.LayoutParams) view.getLayoutParams()) == null) {
            return;
        }
        ((ViewGroup.MarginLayoutParams) layoutParams).bottomMargin = 0;
        view.setLayoutParams(layoutParams);
    }

    /* JADX INFO: renamed from: d */
    public final void m39185d(boolean enabled) {
        if (this.isBottomMatchingBehaviourEnabled && !enabled) {
            this.lastYPosition = null;
            m39184c();
        }
        this.isBottomMatchingBehaviourEnabled = enabled;
        m39182a();
    }
}
