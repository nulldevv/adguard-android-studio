package com.adguard.mobile.multikit.common.p274ui.behavior.dialog;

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
import com.adguard.mobile.multikit.common.p274ui.behavior.dialog.BottomDialogBehavior;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import p175T3.ListenerExtensions;
import p376m6.NoWhenBranchMatchedException;
import p376m6.Unit;
import p456u6.EnumEntries;
import p456u6.EnumEntries2;
import p522kotlin.Metadata;
import p522kotlin.jvm.functions.Function1;
import p522kotlin.jvm.internal.Intrinsics;
import p522kotlin.jvm.internal.Lambda;

/* JADX INFO: compiled from: BottomDialogBehavior.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m19801d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u0000*\b\b\u0000\u0010\u0002*\u00020\u00012\b\u0012\u0004\u0012\u00028\u00000\u0003:\u0001$B\u0019\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\b\u0010\tJ'\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\f\u001a\u00028\u00002\u0006\u0010\u000e\u001a\u00020\rH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J'\u0010\u0014\u001a\u00020\u000f2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\f\u001a\u00028\u00002\u0006\u0010\u0013\u001a\u00020\u0012H\u0016¢\u0006\u0004\b\u0014\u0010\u0015J'\u0010\u0016\u001a\u00020\u000f2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\f\u001a\u00028\u00002\u0006\u0010\u000e\u001a\u00020\rH\u0002¢\u0006\u0004\b\u0016\u0010\u0011J\u0017\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u0017\u001a\u00028\u0000H\u0002¢\u0006\u0004\b\u0019\u0010\u001aJ'\u0010\u001b\u001a\u00020\u000f2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\f\u001a\u00028\u00002\u0006\u0010\u000e\u001a\u00020\rH\u0002¢\u0006\u0004\b\u001b\u0010\u0011J\u0017\u0010\u001c\u001a\u00020\u00182\u0006\u0010\u0017\u001a\u00028\u0000H\u0002¢\u0006\u0004\b\u001c\u0010\u001aJ\u0017\u0010\u001f\u001a\u00020\u001e2\u0006\u0010\u001d\u001a\u00020\u0001H\u0002¢\u0006\u0004\b\u001f\u0010 J)\u0010$\u001a\u0004\u0018\u00010#2\u0006\u0010\u001d\u001a\u00020\u00012\u0006\u0010!\u001a\u00020\r2\u0006\u0010\"\u001a\u00020\rH\u0002¢\u0006\u0004\b$\u0010%J'\u0010&\u001a\u00020\u000f2\u0006\u0010\u001d\u001a\u00020\u00012\u0006\u0010!\u001a\u00020\r2\u0006\u0010\"\u001a\u00020\rH\u0002¢\u0006\u0004\b&\u0010'R\u0016\u0010)\u001a\u00020\u000f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b$\u0010(¨\u0006*"}, m19802d2 = {"Lcom/adguard/mobile/multikit/common/ui/behavior/dialog/BottomDialogBehavior;", "Landroid/view/View;", "V", "Lcom/google/android/material/bottomsheet/BottomSheetBehavior;", "Landroid/content/Context;", CoreConstants.CONTEXT_SCOPE_VALUE, "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "Landroidx/coordinatorlayout/widget/CoordinatorLayout;", "parent", "child", "", "layoutDirection", "", "onLayoutChild", "(Landroidx/coordinatorlayout/widget/CoordinatorLayout;Landroid/view/View;I)Z", "Landroid/view/MotionEvent;", NotificationCompat.CATEGORY_EVENT, "onInterceptTouchEvent", "(Landroidx/coordinatorlayout/widget/CoordinatorLayout;Landroid/view/View;Landroid/view/MotionEvent;)Z", "e", "dialogView", "Lm6/E;", "g", "(Landroid/view/View;)V", DateTokenConverter.CONVERTER_KEY, "f", "view", "Lcom/adguard/mobile/multikit/common/ui/behavior/dialog/BottomDialogBehavior$a;", "c", "(Landroid/view/View;)Lcom/adguard/mobile/multikit/common/ui/behavior/dialog/BottomDialogBehavior$a;", "x", "y", "Landroid/widget/ScrollView;", "a", "(Landroid/view/View;II)Landroid/widget/ScrollView;", "b", "(Landroid/view/View;II)Z", "Z", "dialogViewConfigured", "common_release"}, m19803k = 1, m19804mv = {1, 9, 0})
public final class BottomDialogBehavior<V extends View> extends BottomSheetBehavior<V> {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public boolean dialogViewConfigured;

    /* JADX INFO: renamed from: com.adguard.mobile.multikit.common.ui.behavior.dialog.BottomDialogBehavior$a */
    /* JADX INFO: compiled from: BottomDialogBehavior.kt */
    @Metadata(m19801d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0082\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, m19802d2 = {"Lcom/adguard/mobile/multikit/common/ui/behavior/dialog/BottomDialogBehavior$a;", "", "<init>", "(Ljava/lang/String;I)V", "Portrait", "Landscape", "common_release"}, m19803k = 1, m19804mv = {1, 9, 0})
    public enum EnumC4236a {
        Portrait,
        Landscape;

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntries2.m25252a(values());

        public static EnumEntries<EnumC4236a> getEntries() {
            return $ENTRIES;
        }
    }

    /* JADX INFO: renamed from: com.adguard.mobile.multikit.common.ui.behavior.dialog.BottomDialogBehavior$b */
    /* JADX INFO: compiled from: BottomDialogBehavior.kt */
    @Metadata(m19803k = 3, m19804mv = {1, 9, 0}, m19806xi = 48)
    public /* synthetic */ class C4237b {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f10844a;

        static {
            int[] iArr = new int[EnumC4236a.values().length];
            try {
                iArr[EnumC4236a.Portrait.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[EnumC4236a.Landscape.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            f10844a = iArr;
        }
    }

    /* JADX INFO: renamed from: com.adguard.mobile.multikit.common.ui.behavior.dialog.BottomDialogBehavior$c */
    /* JADX INFO: compiled from: BottomDialogBehavior.kt */
    @Metadata(m19801d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u0003\"\b\b\u0000\u0010\u0001*\u00020\u00002\u0006\u0010\u0002\u001a\u00028\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m19802d2 = {"Landroid/view/View;", "V", "it", "Lm6/E;", "b", "(Landroid/view/View;)V"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class C4238c extends Lambda implements Function1<V, Unit> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ V f10845e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C4238c(V v9) {
            super(1);
            this.f10845e = v9;
        }

        /* JADX INFO: renamed from: c */
        public static final void m11941c(float f9, View dialogView) {
            Intrinsics.m19859f(dialogView, "$dialogView");
            dialogView.offsetTopAndBottom((int) (f9 - dialogView.getTop()));
            dialogView.setTranslationY(0.0f);
        }

        /* JADX INFO: renamed from: b */
        public final void m11942b(V it) {
            Intrinsics.m19859f(it, "it");
            float measuredHeight = this.f10845e.getMeasuredHeight();
            Object parent = this.f10845e.getParent();
            View view = parent instanceof View ? (View) parent : null;
            if (view == null) {
                return;
            }
            float height = view.getHeight();
            float y9 = this.f10845e.getY();
            final float f9 = height - measuredHeight;
            this.f10845e.setTranslationY(height - y9);
            ViewPropertyAnimator viewPropertyAnimatorTranslationY = this.f10845e.animate().setStartDelay(200L).setDuration(300L).translationY(f9 - y9);
            final V v9 = this.f10845e;
            viewPropertyAnimatorTranslationY.withEndAction(new Runnable() { // from class: w3.a
                @Override // java.lang.Runnable
                public final void run() {
                    BottomDialogBehavior.C4238c.m11941c(f9, v9);
                }
            }).start();
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // p522kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(Object obj) {
            m11942b((View) obj);
            return Unit.f18551a;
        }
    }

    /* JADX INFO: renamed from: com.adguard.mobile.multikit.common.ui.behavior.dialog.BottomDialogBehavior$d */
    /* JADX INFO: compiled from: BottomDialogBehavior.kt */
    @Metadata(m19801d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u0003\"\b\b\u0000\u0010\u0001*\u00020\u00002\u0006\u0010\u0002\u001a\u00028\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m19802d2 = {"Landroid/view/View;", "V", "it", "Lm6/E;", "a", "(Landroid/view/View;)V"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class C4239d extends Lambda implements Function1<V, Unit> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ V f10846e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C4239d(V v9) {
            super(1);
            this.f10846e = v9;
        }

        /* JADX INFO: renamed from: a */
        public final void m11943a(V it) {
            Intrinsics.m19859f(it, "it");
            V v9 = this.f10846e;
            v9.setTranslationY(v9.getMeasuredHeight());
            this.f10846e.animate().setStartDelay(200L).setDuration(300L).translationY(0.0f).start();
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // p522kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(Object obj) {
            m11943a((View) obj);
            return Unit.f18551a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BottomDialogBehavior(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.m19859f(context, "context");
        setHideable(true);
        setSkipCollapsed(true);
        setState(3);
    }

    /* JADX INFO: renamed from: a */
    public final ScrollView m11933a(View view, int x9, int y9) {
        ScrollView scrollViewM11933a;
        if (!m11934b(view, x9, y9)) {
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
                    Intrinsics.m19858e(childAt, "getChildAt(...)");
                    scrollViewM11933a = m11933a(childAt, x9, y9);
                }
            } while (scrollViewM11933a == null);
            return scrollViewM11933a;
        }
        return null;
    }

    /* JADX INFO: renamed from: b */
    public final boolean m11934b(View view, int x9, int y9) {
        int[] iArr = new int[2];
        view.getLocationOnScreen(iArr);
        int i9 = iArr[0];
        int i10 = iArr[1];
        return x9 >= i9 && x9 < i9 + view.getWidth() && y9 >= i10 && y9 < i10 + view.getHeight();
    }

    /* JADX INFO: renamed from: c */
    public final EnumC4236a m11935c(View view) {
        return view.getHeight() > view.getWidth() ? EnumC4236a.Portrait : EnumC4236a.Landscape;
    }

    /* JADX INFO: renamed from: d */
    public final boolean m11936d(CoordinatorLayout parent, V child, int layoutDirection) {
        boolean zOnLayoutChild = super.onLayoutChild(parent, child, layoutDirection);
        if (!this.dialogViewConfigured) {
            this.dialogViewConfigured = true;
            m11938f(child);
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
    public final boolean m11937e(CoordinatorLayout parent, V child, int layoutDirection) {
        boolean zOnLayoutChild = super.onLayoutChild(parent, child, layoutDirection);
        if (!this.dialogViewConfigured) {
            this.dialogViewConfigured = true;
            m11939g(child);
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
    public final void m11938f(V dialogView) {
        ListenerExtensions.m6314b(dialogView, new C4238c(dialogView));
    }

    /* JADX INFO: renamed from: g */
    public final void m11939g(V dialogView) {
        ListenerExtensions.m6314b(dialogView, new C4239d(dialogView));
    }

    @Override // com.google.android.material.bottomsheet.BottomSheetBehavior, androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
    public boolean onInterceptTouchEvent(CoordinatorLayout parent, V child, MotionEvent event) {
        ScrollView scrollViewM11933a;
        Intrinsics.m19859f(parent, "parent");
        Intrinsics.m19859f(child, "child");
        Intrinsics.m19859f(event, "event");
        if (event.getAction() == 0 && (scrollViewM11933a = m11933a(child, (int) event.getRawX(), (int) event.getRawY())) != null && scrollViewM11933a.canScrollVertically(-1)) {
            return false;
        }
        return super.onInterceptTouchEvent(parent, child, event);
    }

    @Override // com.google.android.material.bottomsheet.BottomSheetBehavior, androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
    public boolean onLayoutChild(CoordinatorLayout parent, V child, int layoutDirection) {
        Intrinsics.m19859f(parent, "parent");
        Intrinsics.m19859f(child, "child");
        int i9 = C4237b.f10844a[m11935c(parent).ordinal()];
        if (i9 == 1) {
            return m11937e(parent, child, layoutDirection);
        }
        if (i9 == 2) {
            return m11936d(parent, child, layoutDirection);
        }
        throw new NoWhenBranchMatchedException();
    }
}
