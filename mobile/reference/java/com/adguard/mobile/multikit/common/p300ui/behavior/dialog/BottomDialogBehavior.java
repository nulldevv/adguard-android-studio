package com.adguard.mobile.multikit.common.p300ui.behavior.dialog;

import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewPropertyAnimator;
import android.widget.ScrollView;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.core.app.NotificationCompat;
import ch.qos.logback.core.CoreConstants;
import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import com.adguard.mobile.multikit.common.p300ui.behavior.dialog.BottomDialogBehavior;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import p225W4.ListenerExtensions;
import p323e7.NoWhenBranchMatchedException;
import p323e7.Unit;
import p411m7.EnumEntries;
import p411m7.EnumEntries2;
import p568kotlin.Metadata;
import p568kotlin.jvm.functions.Function1;
import p568kotlin.jvm.internal.Intrinsics3;
import p568kotlin.jvm.internal.Lambda;

/* JADX INFO: compiled from: BottomDialogBehavior.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m34208d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u0000*\b\b\u0000\u0010\u0002*\u00020\u00012\b\u0012\u0004\u0012\u00028\u00000\u0003:\u0001$B\u0019\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\b\u0010\tJ'\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\f\u001a\u00028\u00002\u0006\u0010\u000e\u001a\u00020\rH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J'\u0010\u0014\u001a\u00020\u000f2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\f\u001a\u00028\u00002\u0006\u0010\u0013\u001a\u00020\u0012H\u0016¢\u0006\u0004\b\u0014\u0010\u0015J'\u0010\u0016\u001a\u00020\u000f2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\f\u001a\u00028\u00002\u0006\u0010\u000e\u001a\u00020\rH\u0002¢\u0006\u0004\b\u0016\u0010\u0011J\u0017\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u0017\u001a\u00028\u0000H\u0002¢\u0006\u0004\b\u0019\u0010\u001aJ'\u0010\u001b\u001a\u00020\u000f2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\f\u001a\u00028\u00002\u0006\u0010\u000e\u001a\u00020\rH\u0002¢\u0006\u0004\b\u001b\u0010\u0011J\u0017\u0010\u001c\u001a\u00020\u00182\u0006\u0010\u0017\u001a\u00028\u0000H\u0002¢\u0006\u0004\b\u001c\u0010\u001aJ\u0017\u0010\u001f\u001a\u00020\u001e2\u0006\u0010\u001d\u001a\u00020\u0001H\u0002¢\u0006\u0004\b\u001f\u0010 J)\u0010$\u001a\u0004\u0018\u00010#2\u0006\u0010\u001d\u001a\u00020\u00012\u0006\u0010!\u001a\u00020\r2\u0006\u0010\"\u001a\u00020\rH\u0002¢\u0006\u0004\b$\u0010%J'\u0010&\u001a\u00020\u000f2\u0006\u0010\u001d\u001a\u00020\u00012\u0006\u0010!\u001a\u00020\r2\u0006\u0010\"\u001a\u00020\rH\u0002¢\u0006\u0004\b&\u0010'R\u0016\u0010)\u001a\u00020\u000f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b$\u0010(¨\u0006*"}, m34209d2 = {"Lcom/adguard/mobile/multikit/common/ui/behavior/dialog/BottomDialogBehavior;", "Landroid/view/View;", "V", "Lcom/google/android/material/bottomsheet/BottomSheetBehavior;", "Landroid/content/Context;", CoreConstants.CONTEXT_SCOPE_VALUE, "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "Landroidx/coordinatorlayout/widget/CoordinatorLayout;", "parent", "child", "", "layoutDirection", "", "onLayoutChild", "(Landroidx/coordinatorlayout/widget/CoordinatorLayout;Landroid/view/View;I)Z", "Landroid/view/MotionEvent;", NotificationCompat.CATEGORY_EVENT, "onInterceptTouchEvent", "(Landroidx/coordinatorlayout/widget/CoordinatorLayout;Landroid/view/View;Landroid/view/MotionEvent;)Z", "e", "dialogView", "Le7/E;", "g", "(Landroid/view/View;)V", DateTokenConverter.CONVERTER_KEY, "f", "view", "Lcom/adguard/mobile/multikit/common/ui/behavior/dialog/BottomDialogBehavior$a;", "c", "(Landroid/view/View;)Lcom/adguard/mobile/multikit/common/ui/behavior/dialog/BottomDialogBehavior$a;", "x", "y", "Landroid/widget/ScrollView;", "a", "(Landroid/view/View;II)Landroid/widget/ScrollView;", "b", "(Landroid/view/View;II)Z", "Z", "dialogViewConfigured", "common_release"}, m34210k = 1, m34211mv = {1, 9, 0})
public final class BottomDialogBehavior<V extends View> extends BottomSheetBehavior<V> {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public boolean dialogViewConfigured;

    /* JADX INFO: renamed from: com.adguard.mobile.multikit.common.ui.behavior.dialog.BottomDialogBehavior$a */
    /* JADX INFO: compiled from: BottomDialogBehavior.kt */
    @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0082\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, m34209d2 = {"Lcom/adguard/mobile/multikit/common/ui/behavior/dialog/BottomDialogBehavior$a;", "", "<init>", "(Ljava/lang/String;I)V", "Portrait", "Landscape", "common_release"}, m34210k = 1, m34211mv = {1, 9, 0})
    public enum EnumC6826a {
        Portrait,
        Landscape;

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntries2.m35125a(values());

        public static EnumEntries<EnumC6826a> getEntries() {
            return $ENTRIES;
        }
    }

    /* JADX INFO: renamed from: com.adguard.mobile.multikit.common.ui.behavior.dialog.BottomDialogBehavior$b */
    /* JADX INFO: compiled from: BottomDialogBehavior.kt */
    @Metadata(m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
    public /* synthetic */ class C6827b {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f25163a;

        static {
            int[] iArr = new int[EnumC6826a.values().length];
            try {
                iArr[EnumC6826a.Portrait.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[EnumC6826a.Landscape.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            f25163a = iArr;
        }
    }

    /* JADX INFO: renamed from: com.adguard.mobile.multikit.common.ui.behavior.dialog.BottomDialogBehavior$c */
    /* JADX INFO: compiled from: BottomDialogBehavior.kt */
    @Metadata(m34208d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u0003\"\b\b\u0000\u0010\u0001*\u00020\u00002\u0006\u0010\u0002\u001a\u00028\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m34209d2 = {"Landroid/view/View;", "V", "it", "Le7/E;", "b", "(Landroid/view/View;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C6828c extends Lambda implements Function1<V, Unit> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ V f25164e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C6828c(V v10) {
            super(1);
            this.f25164e = v10;
        }

        /* JADX INFO: renamed from: c */
        public static final void m23872c(float f10, View dialogView) {
            Intrinsics3.m34267g(dialogView, "$dialogView");
            dialogView.offsetTopAndBottom((int) (f10 - dialogView.getTop()));
            dialogView.setTranslationY(0.0f);
        }

        /* JADX INFO: renamed from: b */
        public final void m23873b(V it) {
            Intrinsics3.m34267g(it, "it");
            float measuredHeight = this.f25164e.getMeasuredHeight();
            Object parent = this.f25164e.getParent();
            View view = parent instanceof View ? (View) parent : null;
            if (view == null) {
                return;
            }
            float height = view.getHeight();
            float y9 = this.f25164e.getY();
            final float f10 = height - measuredHeight;
            this.f25164e.setTranslationY(height - y9);
            ViewPropertyAnimator viewPropertyAnimatorTranslationY = this.f25164e.animate().setStartDelay(200L).setDuration(300L).translationY(f10 - y9);
            final V v10 = this.f25164e;
            viewPropertyAnimatorTranslationY.withEndAction(new Runnable() { // from class: t4.a
                @Override // java.lang.Runnable
                public final void run() {
                    BottomDialogBehavior.C6828c.m23872c(f10, v10);
                }
            }).start();
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(Object obj) {
            m23873b((View) obj);
            return Unit.f31232a;
        }
    }

    /* JADX INFO: renamed from: com.adguard.mobile.multikit.common.ui.behavior.dialog.BottomDialogBehavior$d */
    /* JADX INFO: compiled from: BottomDialogBehavior.kt */
    @Metadata(m34208d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u0003\"\b\b\u0000\u0010\u0001*\u00020\u00002\u0006\u0010\u0002\u001a\u00028\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m34209d2 = {"Landroid/view/View;", "V", "it", "Le7/E;", "a", "(Landroid/view/View;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C6829d extends Lambda implements Function1<V, Unit> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ V f25165e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C6829d(V v10) {
            super(1);
            this.f25165e = v10;
        }

        /* JADX INFO: renamed from: a */
        public final void m23874a(V it) {
            Intrinsics3.m34267g(it, "it");
            V v10 = this.f25165e;
            v10.setTranslationY(v10.getMeasuredHeight());
            this.f25165e.animate().setStartDelay(200L).setDuration(300L).translationY(0.0f).start();
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(Object obj) {
            m23874a((View) obj);
            return Unit.f31232a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BottomDialogBehavior(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics3.m34267g(context, "context");
        setHideable(true);
        setSkipCollapsed(true);
        setState(3);
    }

    /* JADX INFO: renamed from: a */
    public final ScrollView m23864a(View view, int x9, int y9) {
        ScrollView scrollViewM23864a;
        if (!m23865b(view, x9, y9)) {
            return null;
        }
        if (view instanceof ScrollView) {
            return (ScrollView) view;
        }
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            int childCount = viewGroup.getChildCount();
            do {
                childCount--;
                if (-1 < childCount) {
                    View childAt = viewGroup.getChildAt(childCount);
                    Intrinsics3.m34266f(childAt, "getChildAt(...)");
                    scrollViewM23864a = m23864a(childAt, x9, y9);
                }
            } while (scrollViewM23864a == null);
            return scrollViewM23864a;
        }
        return null;
    }

    /* JADX INFO: renamed from: b */
    public final boolean m23865b(View view, int x9, int y9) {
        int[] iArr = new int[2];
        view.getLocationOnScreen(iArr);
        int i10 = iArr[0];
        int i11 = iArr[1];
        return x9 >= i10 && x9 < i10 + view.getWidth() && y9 >= i11 && y9 < i11 + view.getHeight();
    }

    /* JADX INFO: renamed from: c */
    public final EnumC6826a m23866c(View view) {
        return view.getHeight() > view.getWidth() ? EnumC6826a.Portrait : EnumC6826a.Landscape;
    }

    /* JADX INFO: renamed from: d */
    public final boolean m23867d(CoordinatorLayout parent, V child, int layoutDirection) {
        boolean zOnLayoutChild = super.onLayoutChild(parent, child, layoutDirection);
        if (!this.dialogViewConfigured) {
            this.dialogViewConfigured = true;
            m23869f(child);
            return zOnLayoutChild;
        }
        if (getState() == 3) {
            Object parent2 = child.getParent();
            View view = parent2 instanceof View ? (View) parent2 : null;
            if (view == null) {
                return zOnLayoutChild;
            }
            child.offsetTopAndBottom(Math.max(0, view.getHeight() - child.getMeasuredHeight()) - child.getTop());
        }
        return zOnLayoutChild;
    }

    /* JADX INFO: renamed from: e */
    public final boolean m23868e(CoordinatorLayout parent, V child, int layoutDirection) {
        boolean zOnLayoutChild = super.onLayoutChild(parent, child, layoutDirection);
        if (!this.dialogViewConfigured) {
            this.dialogViewConfigured = true;
            m23870g(child);
            return zOnLayoutChild;
        }
        if (getState() == 3) {
            Object parent2 = child.getParent();
            View view = parent2 instanceof View ? (View) parent2 : null;
            if (view == null) {
                return zOnLayoutChild;
            }
            child.offsetTopAndBottom(Math.max(0, view.getHeight() - child.getMeasuredHeight()) - child.getTop());
        }
        return zOnLayoutChild;
    }

    /* JADX INFO: renamed from: f */
    public final void m23869f(V dialogView) {
        ListenerExtensions.m13000b(dialogView, new C6828c(dialogView));
    }

    /* JADX INFO: renamed from: g */
    public final void m23870g(V dialogView) {
        ListenerExtensions.m13000b(dialogView, new C6829d(dialogView));
    }

    @Override // com.google.android.material.bottomsheet.BottomSheetBehavior, androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
    public boolean onInterceptTouchEvent(CoordinatorLayout parent, V child, MotionEvent event) {
        ScrollView scrollViewM23864a;
        Intrinsics3.m34267g(parent, "parent");
        Intrinsics3.m34267g(child, "child");
        Intrinsics3.m34267g(event, "event");
        if (event.getAction() == 0 && (scrollViewM23864a = m23864a(child, (int) event.getRawX(), (int) event.getRawY())) != null && scrollViewM23864a.canScrollVertically(-1)) {
            return false;
        }
        return super.onInterceptTouchEvent(parent, child, event);
    }

    @Override // com.google.android.material.bottomsheet.BottomSheetBehavior, androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
    public boolean onLayoutChild(CoordinatorLayout parent, V child, int layoutDirection) {
        Intrinsics3.m34267g(parent, "parent");
        Intrinsics3.m34267g(child, "child");
        int i10 = C6827b.f25163a[m23866c(parent).ordinal()];
        if (i10 == 1) {
            return m23868e(parent, child, layoutDirection);
        }
        if (i10 == 2) {
            return m23867d(parent, child, layoutDirection);
        }
        throw new NoWhenBranchMatchedException();
    }
}
