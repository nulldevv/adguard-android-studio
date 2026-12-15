package lowered.com.adguard.mobile.multikit.common.ui.behavior.dialog;

/** BottomDialogBehavior.kt (com.adguard.mobile.multikit.common.ui.behavior.dialog.BottomDialogBehavior) */
public final class BottomDialogBehavior {
    public boolean dialogViewConfigured;

    /** <init>(Landroid/content/Context;Landroid/util/AttributeSet;)V */
    public static void initialize(Object self, Object context, Object attrs) throws Throwable {
        Object o0 = null;
        int iA1 = 0;
        o0 = "context";
        api.kotlin.jvm.internal.Intrinsics.g(context, o0);
        ((api.com.google.android.material.bottomsheet.BottomSheetBehavior) self).$init(context, attrs);
        iA1 = 1;
        ((api.com.google.android.material.bottomsheet.BottomSheetBehavior) self).setHideable(iA1);
        ((api.com.google.android.material.bottomsheet.BottomSheetBehavior) self).setSkipCollapsed(iA1);
        iA1 = 3;
        ((api.com.google.android.material.bottomsheet.BottomSheetBehavior) self).setState(iA1);
        return;
    }

    /** a(Landroid/view/View;II)Landroid/widget/ScrollView; */
    public static Object a(Object self, Object view, int arg2, int arg3) throws Throwable {
        Object o1 = null, o2 = null, o3 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.com.adguard.mobile.multikit.common.ui.behavior.dialog.BottomDialogBehavior) self).b(view, arg2, arg3);
                    i1 = 0;
                    o1 = null;
                    if (i0 != 0) { block = 2; continue; }
                case 1:
                    return o1;
                case 2:
                    i0 = (view instanceof api.android.widget.ScrollView ? 1 : 0);
                    if (i0 == 0) { block = 4; continue; }
                case 3:
                    view = bridge.Runtime.cast(view, api.android.widget.ScrollView.class);
                    return view;
                case 4:
                    i0 = (view instanceof api.android.view.ViewGroup ? 1 : 0);
                    if (i0 == 0) { block = 10; continue; }
                case 5:
                    view = bridge.Runtime.cast(view, api.android.view.ViewGroup.class);
                    i0 = ((api.android.view.ViewGroup) view).getChildCount();
                    i0 = i0 + -1;
                case 6:
                    i2 = -1;
                    if (i2 >= i0) { block = 10; continue; }
                case 7:
                    o2 = ((api.android.view.ViewGroup) view).getChildAt(i0);
                    o3 = "getChildAt(...)";
                    api.kotlin.jvm.internal.Intrinsics.f(o2, o3);
                    o2 = ((api.com.adguard.mobile.multikit.common.ui.behavior.dialog.BottomDialogBehavior) self).a(o2, arg2, arg3);
                    if (o2 == null) { block = 9; continue; }
                case 8:
                    return o2;
                case 9:
                    i0 = i0 + -1;
                    block = 6; continue;
                case 10:
                    return o1;
            }
        }
    }

    /** b(Landroid/view/View;II)Z */
    public static int b(Object self, Object view, int arg2, int arg3) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 2;
                    o0 = new int[i0];
                    ((api.android.view.View) view).getLocationOnScreen(o0);
                    i1 = 0;
                    o1 = null;
                    i2 = ((int[]) o0)[i1];
                    i3 = 1;
                    i0 = ((int[]) o0)[i3];
                    if (arg2 < i2) { block = 5; continue; }
                case 1:
                    i4 = ((api.android.view.View) view).getWidth();
                    i2 = i2 + i4;
                    if (arg2 >= i2) { block = 5; continue; }
                case 2:
                    if (arg3 < i0) { block = 5; continue; }
                case 3:
                    iA1 = ((api.android.view.View) view).getHeight();
                    i0 = i0 + iA1;
                    if (arg3 >= i0) { block = 5; continue; }
                case 4:
                    i1 = i3;
                case 5:
                    return i1;
            }
        }
    }

    /** c(Landroid/view/View;)Lcom/adguard/mobile/multikit/common/ui/behavior/dialog/BottomDialogBehavior$a; */
    public static Object c(Object self, Object view) throws Throwable {
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.android.view.View) view).getHeight();
                    iA1 = ((api.android.view.View) view).getWidth();
                    if (i0 <= iA1) { block = 2; continue; }
                case 1:
                    view = api.com.adguard.mobile.multikit.common.ui.behavior.dialog.BottomDialogBehavior$a.Portrait;
                    block = 3; continue;
                case 2:
                    view = api.com.adguard.mobile.multikit.common.ui.behavior.dialog.BottomDialogBehavior$a.Landscape;
                case 3:
                    return view;
            }
        }
    }

    /** d(Landroidx/coordinatorlayout/widget/CoordinatorLayout;Landroid/view/View;I)Z */
    public static int d(Object self, Object parent, Object child, int layoutDirection) throws Throwable {
        Object o1 = null, oA3 = null;
        int i0 = 0, i1 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    iA1 = ((api.com.google.android.material.bottomsheet.BottomSheetBehavior) self).$parent$onLayoutChild(parent, child, layoutDirection);
                    layoutDirection = ((api.com.adguard.mobile.multikit.common.ui.behavior.dialog.BottomDialogBehavior) self).dialogViewConfigured;
                    if (layoutDirection != 0) { block = 2; continue; }
                case 1:
                    layoutDirection = 1;
                    ((api.com.adguard.mobile.multikit.common.ui.behavior.dialog.BottomDialogBehavior) self).dialogViewConfigured = layoutDirection;
                    ((api.com.adguard.mobile.multikit.common.ui.behavior.dialog.BottomDialogBehavior) self).f(child);
                    return iA1;
                case 2:
                    layoutDirection = ((api.com.google.android.material.bottomsheet.BottomSheetBehavior) self).getState();
                    i0 = 3;
                    if (layoutDirection != i0) { block = 9; continue; }
                case 3:
                    oA3 = ((api.android.view.View) child).getParent();
                    i0 = (oA3 instanceof api.android.view.View ? 1 : 0);
                    if (i0 == 0) { block = 5; continue; }
                case 4:
                    oA3 = bridge.Runtime.cast(oA3, api.android.view.View.class);
                    block = 6; continue;
                case 5:
                    layoutDirection = 0;
                    oA3 = null;
                case 6:
                    if (oA3 != null) { block = 8; continue; }
                case 7:
                    return iA1;
                case 8:
                    layoutDirection = ((api.android.view.View) oA3).getHeight();
                    i0 = ((api.android.view.View) child).getMeasuredHeight();
                    i1 = 0;
                    o1 = null;
                    layoutDirection = layoutDirection - i0;
                    layoutDirection = api.java.lang.Math.max(i1, layoutDirection);
                    i0 = ((api.android.view.View) child).getTop();
                    layoutDirection = layoutDirection - i0;
                    ((api.android.view.View) child).offsetTopAndBottom(layoutDirection);
                case 9:
                    return iA1;
            }
        }
    }

    /** e(Landroidx/coordinatorlayout/widget/CoordinatorLayout;Landroid/view/View;I)Z */
    public static int e(Object self, Object parent, Object child, int layoutDirection) throws Throwable {
        Object o1 = null, oA3 = null;
        int i0 = 0, i1 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    iA1 = ((api.com.google.android.material.bottomsheet.BottomSheetBehavior) self).$parent$onLayoutChild(parent, child, layoutDirection);
                    layoutDirection = ((api.com.adguard.mobile.multikit.common.ui.behavior.dialog.BottomDialogBehavior) self).dialogViewConfigured;
                    if (layoutDirection != 0) { block = 2; continue; }
                case 1:
                    layoutDirection = 1;
                    ((api.com.adguard.mobile.multikit.common.ui.behavior.dialog.BottomDialogBehavior) self).dialogViewConfigured = layoutDirection;
                    ((api.com.adguard.mobile.multikit.common.ui.behavior.dialog.BottomDialogBehavior) self).g(child);
                    return iA1;
                case 2:
                    layoutDirection = ((api.com.google.android.material.bottomsheet.BottomSheetBehavior) self).getState();
                    i0 = 3;
                    if (layoutDirection != i0) { block = 9; continue; }
                case 3:
                    oA3 = ((api.android.view.View) child).getParent();
                    i0 = (oA3 instanceof api.android.view.View ? 1 : 0);
                    if (i0 == 0) { block = 5; continue; }
                case 4:
                    oA3 = bridge.Runtime.cast(oA3, api.android.view.View.class);
                    block = 6; continue;
                case 5:
                    layoutDirection = 0;
                    oA3 = null;
                case 6:
                    if (oA3 != null) { block = 8; continue; }
                case 7:
                    return iA1;
                case 8:
                    layoutDirection = ((api.android.view.View) oA3).getHeight();
                    i0 = ((api.android.view.View) child).getMeasuredHeight();
                    i1 = 0;
                    o1 = null;
                    layoutDirection = layoutDirection - i0;
                    layoutDirection = api.java.lang.Math.max(i1, layoutDirection);
                    i0 = ((api.android.view.View) child).getTop();
                    layoutDirection = layoutDirection - i0;
                    ((api.android.view.View) child).offsetTopAndBottom(layoutDirection);
                case 9:
                    return iA1;
            }
        }
    }

    /** f(Landroid/view/View;)V */
    public static void f(Object self, Object dialogView) throws Throwable {
        Object o0 = null;
        o0 = api.com.adguard.mobile.multikit.common.ui.behavior.dialog.BottomDialogBehavior$c.$allocate();
        ((api.com.adguard.mobile.multikit.common.ui.behavior.dialog.BottomDialogBehavior$c) o0).$init(dialogView);
        api.W4.ListenerExtensions.b(dialogView, o0);
        return;
    }

    /** g(Landroid/view/View;)V */
    public static void g(Object self, Object dialogView) throws Throwable {
        Object o0 = null;
        o0 = api.com.adguard.mobile.multikit.common.ui.behavior.dialog.BottomDialogBehavior$d.$allocate();
        ((api.com.adguard.mobile.multikit.common.ui.behavior.dialog.BottomDialogBehavior$d) o0).$init(dialogView);
        api.W4.ListenerExtensions.b(dialogView, o0);
        return;
    }

    /** onInterceptTouchEvent(Landroidx/coordinatorlayout/widget/CoordinatorLayout;Landroid/view/View;Landroid/view/MotionEvent;)Z */
    public static int onInterceptTouchEvent(Object self, Object parent, Object child, Object event) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "parent";
                    api.kotlin.jvm.internal.Intrinsics.g(parent, o0);
                    o0 = "child";
                    api.kotlin.jvm.internal.Intrinsics.g(child, o0);
                    o0 = "event";
                    api.kotlin.jvm.internal.Intrinsics.g(event, o0);
                    i0 = ((api.android.view.MotionEvent) event).getAction();
                    if (i0 != 0) { block = 4; continue; }
                case 1:
                    i0 = Float.floatToRawIntBits(((api.android.view.MotionEvent) event).getRawX());
                    i0 = (int) Float.intBitsToFloat(i0);
                    i1 = Float.floatToRawIntBits(((api.android.view.MotionEvent) event).getRawY());
                    i1 = (int) Float.intBitsToFloat(i1);
                    o0 = ((api.com.adguard.mobile.multikit.common.ui.behavior.dialog.BottomDialogBehavior) self).a(child, i0, i1);
                    if (o0 == null) { block = 4; continue; }
                case 2:
                    i1 = -1;
                    i0 = ((api.android.view.View) o0).canScrollVertically(i1);
                    if (i0 == 0) { block = 4; continue; }
                case 3:
                    iA1 = 0;
                    parent = null;
                    return iA1;
                case 4:
                    iA1 = ((api.com.google.android.material.bottomsheet.BottomSheetBehavior) self).$parent$onInterceptTouchEvent(parent, child, event);
                    return iA1;
            }
        }
    }

    /** onLayoutChild(Landroidx/coordinatorlayout/widget/CoordinatorLayout;Landroid/view/View;I)Z */
    public static int onLayoutChild(Object self, Object parent, Object child, int layoutDirection) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "parent";
                    api.kotlin.jvm.internal.Intrinsics.g(parent, o0);
                    o0 = "child";
                    api.kotlin.jvm.internal.Intrinsics.g(child, o0);
                    o0 = ((api.com.adguard.mobile.multikit.common.ui.behavior.dialog.BottomDialogBehavior) self).c(parent);
                    o1 = api.com.adguard.mobile.multikit.common.ui.behavior.dialog.BottomDialogBehavior$b.a;
                    i0 = ((api.java.lang.Enum) o0).ordinal();
                    i0 = ((int[]) o1)[i0];
                    i1 = 1;
                    if (i0 == i1) { block = 4; continue; }
                case 1:
                    i1 = 2;
                    if (i0 != i1) { block = 3; continue; }
                case 2:
                    iA1 = ((api.com.adguard.mobile.multikit.common.ui.behavior.dialog.BottomDialogBehavior) self).d(parent, child, layoutDirection);
                    block = 5; continue;
                case 3:
                    parent = api.e7.NoWhenBranchMatchedException.$allocate();
                    ((api.e7.NoWhenBranchMatchedException) parent).$init();
                    throw (Throwable) parent;
                case 4:
                    iA1 = ((api.com.adguard.mobile.multikit.common.ui.behavior.dialog.BottomDialogBehavior) self).e(parent, child, layoutDirection);
                case 5:
                    return iA1;
            }
        }
    }
}
