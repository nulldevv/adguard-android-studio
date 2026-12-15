package lowered.y4;

/** DialogViewExtensions.kt (y4.j) */
public final class DialogViewExtensions$j {

    /** a(Landroid/view/View;Landroid/view/View;Landroid/view/MotionEvent;)Z */
    public static int a(Object arg1, Object arg2, Object arg3) throws Throwable {
        int iA0 = 0;
        iA0 = api.y4.DialogViewExtensions$j.o(arg1, arg2, arg3);
        return iA0;
    }

    /** b(Lt7/a;Landroid/view/View;)V */
    public static void b(Object arg1, Object arg2) throws Throwable {
        api.y4.DialogViewExtensions$j.j(arg1, arg2);
        return;
    }

    /** c(Landroid/view/ViewGroup;Lt7/a;)V */
    public static void c(Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "<this>";
                    api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
                    o0 = "dismissImmediately";
                    api.kotlin.jvm.internal.Intrinsics.g(arg2, o0);
                    arg1 = api.com.adguard.mobile.multikit.common.ui.behavior.Extensions.a(arg1);
                    arg1 = bridge.Runtime.cast(arg1, api.com.google.android.material.bottomsheet.BottomSheetBehavior.class);
                    if (arg1 == null) { block = 2; continue; }
                case 1:
                    o0 = api.t4.DismissOnHideCallback.$allocate();
                    ((api.t4.DismissOnHideCallback) o0).$init(arg2);
                    ((api.com.google.android.material.bottomsheet.BottomSheetBehavior) arg1).addBottomSheetCallback(o0);
                case 2:
                    return;
            }
        }
    }

    /** d(Landroid/view/ViewGroup;IILjava/lang/CharSequence;Z)Landroid/widget/TextView; */
    public static Object d(Object parent, int containerId, int styleId, Object text, int linkMovementMethodEnabled) throws Throwable {
        Object o0 = null, oA1 = null;
        int i0 = 0, iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "parent";
                    api.kotlin.jvm.internal.Intrinsics.g(parent, o0);
                    if (text == null) { block = 6; continue; }
                case 1:
                    i0 = api.N8.o.y(text);
                    if (i0 == 0) { block = 3; continue; }
                case 2:
                    block = 6; continue;
                case 3:
                    o0 = api.y4.DialogViewExtensions$a.$allocate();
                    ((api.y4.DialogViewExtensions$a) o0).$init(parent, styleId);
                    parent = api.y4.DialogViewExtensions$j.f(parent, containerId, o0);
                    parent = bridge.Runtime.cast(parent, api.android.widget.TextView.class);
                    ((api.android.widget.TextView) parent).setText(text);
                    if (linkMovementMethodEnabled == 0) { block = 5; continue; }
                case 4:
                    oA1 = api.android.text.method.LinkMovementMethod.getInstance();
                    ((api.android.widget.TextView) parent).setMovementMethod(oA1);
                case 5:
                    api.W4.ApplyConfigExtensions.f(parent, styleId);
                    return parent;
                case 6:
                    iA0 = 0;
                    parent = null;
                    return parent;
            }
        }
    }

    /** e(Landroid/view/ViewGroup;IILjava/lang/CharSequence;ZILjava/lang/Object;)Landroid/widget/TextView; */
    public static Object e(Object arg1, int arg2, int arg3, Object arg4, int arg5, int arg6, Object arg7) throws Throwable {
        Object oA4 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg6 = arg6 & 16;
                    if (arg6 == 0) { block = 2; continue; }
                case 1:
                    arg5 = 0;
                    oA4 = null;
                case 2:
                    arg1 = api.y4.DialogViewExtensions$j.d(arg1, arg2, arg3, arg4, arg5);
                    return arg1;
            }
        }
    }

    /** f(Landroid/view/ViewGroup;ILt7/a;)Landroid/view/View; */
    public static Object f(Object parent, int containerId, Object viewSupplier) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0, i2 = 0, i3 = 0, i4 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "parent";
                    api.kotlin.jvm.internal.Intrinsics.g(parent, o0);
                    o0 = "viewSupplier";
                    api.kotlin.jvm.internal.Intrinsics.g(viewSupplier, o0);
                    viewSupplier = ((api.t7.Functions$a) viewSupplier).invoke();
                    viewSupplier = bridge.Runtime.cast(viewSupplier, api.android.view.View.class);
                    o0 = api.android.view.ViewGroup$MarginLayoutParams.$allocate();
                    i1 = -1;
                    i2 = -2;
                    ((api.android.view.ViewGroup$MarginLayoutParams) o0).$init(i1, i2);
                    o1 = ((api.android.view.View) viewSupplier).getLayoutParams();
                    i2 = (o1 instanceof api.android.view.ViewGroup$MarginLayoutParams ? 1 : 0);
                    if (i2 == 0) { block = 2; continue; }
                case 1:
                    o1 = bridge.Runtime.cast(o1, api.android.view.ViewGroup$MarginLayoutParams.class);
                    block = 3; continue;
                case 2:
                    i1 = 0;
                    o1 = null;
                case 3:
                    if (o1 == null) { block = 5; continue; }
                case 4:
                    i2 = ((api.android.view.ViewGroup$MarginLayoutParams) o1).leftMargin;
                    i3 = ((api.android.view.ViewGroup$MarginLayoutParams) o1).topMargin;
                    i4 = ((api.android.view.ViewGroup$MarginLayoutParams) o1).rightMargin;
                    i1 = ((api.android.view.ViewGroup$MarginLayoutParams) o1).bottomMargin;
                    ((api.android.view.ViewGroup$MarginLayoutParams) o0).setMargins(i2, i3, i4, i1);
                case 5:
                    parent = ((api.android.view.View) parent).findViewById(containerId);
                    parent = bridge.Runtime.cast(parent, api.android.view.ViewGroup.class);
                    if (parent == null) { block = 7; continue; }
                case 6:
                    ((api.android.view.ViewGroup) parent).addView(viewSupplier, o0);
                case 7:
                    return viewSupplier;
            }
        }
    }

    /** g(Landroid/view/View;I)V */
    public static void g(Object arg1, int arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null;
        int i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "<this>";
                    api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
                    if (arg2 != 0) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    o0 = ((api.android.view.View) arg1).getLayoutParams();
                    i1 = (o0 instanceof api.android.view.ViewGroup$MarginLayoutParams ? 1 : 0);
                    i2 = 0;
                    o2 = null;
                    if (i1 == 0) { block = 4; continue; }
                case 3:
                    o0 = bridge.Runtime.cast(o0, api.android.view.ViewGroup$MarginLayoutParams.class);
                    block = 5; continue;
                case 4:
                    o0 = o2;
                case 5:
                    if (o0 == null) { block = 17; continue; }
                case 6:
                    o1 = ((api.android.view.View) arg1).getLayoutParams();
                    i3 = (o1 instanceof api.android.view.ViewGroup$MarginLayoutParams ? 1 : 0);
                    i4 = 0;
                    o4 = null;
                    if (i3 == 0) { block = 8; continue; }
                case 7:
                    o1 = bridge.Runtime.cast(o1, api.android.view.ViewGroup$MarginLayoutParams.class);
                    i1 = ((api.android.view.ViewGroup$MarginLayoutParams) o1).getMarginStart();
                    block = 9; continue;
                case 8:
                    i1 = i4;
                case 9:
                    o3 = ((api.android.view.View) arg1).getLayoutParams();
                    i5 = (o3 instanceof api.android.view.ViewGroup$MarginLayoutParams ? 1 : 0);
                    if (i5 == 0) { block = 11; continue; }
                case 10:
                    o3 = bridge.Runtime.cast(o3, api.android.view.ViewGroup$MarginLayoutParams.class);
                    i3 = ((api.android.view.ViewGroup$MarginLayoutParams) o3).getMarginEnd();
                    block = 12; continue;
                case 11:
                    i3 = i4;
                case 12:
                    arg1 = ((api.android.view.View) arg1).getLayoutParams();
                    i5 = (arg1 instanceof api.android.view.ViewGroup$MarginLayoutParams ? 1 : 0);
                    if (i5 == 0) { block = 14; continue; }
                case 13:
                    o2 = arg1;
                    o2 = bridge.Runtime.cast(o2, api.android.view.ViewGroup$MarginLayoutParams.class);
                case 14:
                    if (o2 == null) { block = 16; continue; }
                case 15:
                    i4 = ((api.android.view.ViewGroup$MarginLayoutParams) o2).bottomMargin;
                case 16:
                    ((api.android.view.ViewGroup$MarginLayoutParams) o0).setMargins(i1, arg2, i3, i4);
                case 17:
                    return;
            }
        }
    }

    /** h(Landroid/view/View;)Z */
    public static int h(Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg1 = ((api.android.view.View) arg1).getContext();
                    arg1 = ((api.android.content.Context) arg1).getResources();
                    arg1 = ((api.android.content.res.Resources) arg1).getConfiguration();
                    iA0 = ((api.android.content.res.Configuration) arg1).orientation;
                    i0 = 1;
                    if (iA0 != i0) { block = 2; continue; }
                case 1:
                    block = 3; continue;
                case 2:
                    i0 = 0;
                    o0 = null;
                case 3:
                    return i0;
            }
        }
    }

    /** i(Landroid/view/ViewGroup;ZLt7/a;)V */
    public static void i(Object arg1, int arg2, Object arg3) throws Throwable {
        Object o0 = null, oA1 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "<this>";
                    api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
                    if (arg2 != 0) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    arg2 = api.i3.f.w;
                    arg1 = ((api.android.view.View) arg1).findViewById(arg2);
                    oA1 = api.y4.h.$allocate();
                    ((api.y4.h) oA1).$init(arg3);
                    ((api.android.view.View) arg1).setOnClickListener(oA1);
                    return;
            }
        }
    }

    /** j(Lt7/a;Landroid/view/View;)V */
    public static void j(Object arg1, Object arg2) throws Throwable {
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 == null) { block = 2; continue; }
                case 1:
                    ((api.t7.Functions$a) arg1).invoke();
                case 2:
                    return;
            }
        }
    }

    /** k(Landroid/view/ViewGroup;Z)V */
    public static void k(Object arg1, int arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, oA1 = null;
        int i0 = 0, i2 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "<this>";
                    api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
                    o0 = ((api.android.view.View) arg1).getContext();
                    o1 = "getContext(...)";
                    api.kotlin.jvm.internal.Intrinsics.f(o0, o1);
                    i2 = api.i3.b.P;
                    o0 = api.y3.StyleExtensions.c(o0, i2);
                    o2 = ((api.android.view.View) arg1).getContext();
                    api.kotlin.jvm.internal.Intrinsics.f(o2, o1);
                    i3 = api.i3.b.Q;
                    o0 = api.com.adguard.mobile.multikit.common.ui.extension.ContextExtensions.e(o0, o2, i3);
                    i2 = api.i3.b.x0;
                    i0 = api.y3.ResourceExtensions.a(o0, i2);
                    if (arg2 == 0) { block = 6; continue; }
                case 1:
                    if (i0 != 0) { block = 3; continue; }
                case 2:
                    block = 6; continue;
                case 3:
                    oA1 = ((api.android.view.View) arg1).getContext();
                    api.kotlin.jvm.internal.Intrinsics.f(oA1, o1);
                    arg2 = Float.floatToRawIntBits(api.y3.DimensionExtensions.a(oA1, i0));
                    i0 = 0;
                    o0 = null;
                    i0 = bridge.Runtime.cmpg(Float.intBitsToFloat(arg2), Float.intBitsToFloat(i0));
                    if (i0 != 0) { block = 5; continue; }
                case 4:
                    return;
                case 5:
                    o0 = api.W4.MakeRoundedExtensions$l.Top;
                    api.W4.MakeRoundedExtensions$g.b(arg1, Float.intBitsToFloat(arg2), o0);
                case 6:
                    return;
            }
        }
    }

    /** l(Landroid/view/ViewGroup;)Ly4/k; */
    public static Object l(Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null;
        int i0 = 0, i1 = 0, i2 = 0, i4 = 0, i5 = 0, iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "<this>";
                    api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
                    i0 = api.i3.f.z;
                    o0 = ((api.android.view.View) arg1).findViewById(i0);
                    o0 = bridge.Runtime.cast(o0, api.android.widget.LinearLayout.class);
                    if (o0 != null) { block = 3; continue; }
                case 1:
                    i0 = api.i3.f.x;
                    o0 = ((api.android.view.View) arg1).findViewById(i0);
                    o0 = bridge.Runtime.cast(o0, api.android.widget.LinearLayout.class);
                    if (o0 != null) { block = 3; continue; }
                case 2:
                    iA0 = 0;
                    arg1 = null;
                    return arg1;
                case 3:
                    o1 = api.android.widget.LinearLayout.$allocate();
                    o2 = ((api.android.view.View) arg1).getContext();
                    ((api.android.widget.LinearLayout) o1).$init(o2);
                    i2 = 0;
                    o2 = null;
                    ((api.android.widget.LinearLayout) o1).setOrientation(i2);
                    i2 = 16;
                    ((api.android.widget.LinearLayout) o1).setGravity(i2);
                    o3 = api.android.widget.FrameLayout.$allocate();
                    o4 = ((api.android.view.View) arg1).getContext();
                    ((api.android.widget.FrameLayout) o3).$init(o4);
                    i4 = api.android.view.View.generateViewId();
                    ((api.android.view.View) o3).setId(i4);
                    o4 = api.android.widget.LinearLayout.$allocate();
                    arg1 = ((api.android.view.View) arg1).getContext();
                    ((api.android.widget.LinearLayout) o4).$init(arg1);
                    iA0 = api.android.view.View.generateViewId();
                    ((api.android.view.View) o4).setId(iA0);
                    iA0 = 1;
                    ((api.android.widget.LinearLayout) o4).setOrientation(iA0);
                    ((api.android.widget.LinearLayout) o4).setGravity(i2);
                    arg1 = api.android.widget.FrameLayout$LayoutParams.$allocate();
                    i2 = -2;
                    ((api.android.widget.FrameLayout$LayoutParams) arg1).$init(i2, i2);
                    ((api.android.view.ViewGroup) o1).addView(o3, arg1);
                    arg1 = api.android.widget.LinearLayout$LayoutParams.$allocate();
                    i5 = 0x3f800000;
                    ((api.android.widget.LinearLayout$LayoutParams) arg1).$init(i2, i2, Float.intBitsToFloat(i5));
                    ((api.android.view.ViewGroup) o1).addView(o4, arg1);
                    arg1 = api.android.widget.LinearLayout$LayoutParams.$allocate();
                    i5 = -1;
                    ((api.android.widget.LinearLayout$LayoutParams) arg1).$init(i5, i2);
                    ((api.android.view.ViewGroup) o0).addView(o1, arg1);
                    arg1 = api.y4.DialogViewExtensions$k.$allocate();
                    i0 = ((api.android.view.View) o3).getId();
                    i1 = ((api.android.view.View) o4).getId();
                    ((api.y4.DialogViewExtensions$k) arg1).$init(i0, i1);
                    return arg1;
            }
        }
    }

    /** m(Landroid/view/ViewGroup;)V */
    public static void m(Object arg1) throws Throwable {
        Object o0 = null, o2 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "<this>";
                    api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
                    i0 = api.y4.DialogViewExtensions$j.h(arg1);
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    o0 = ((api.android.view.View) arg1).getLayoutParams();
                    i1 = (o0 instanceof api.androidx.coordinatorlayout.widget.CoordinatorLayout$LayoutParams ? 1 : 0);
                    i2 = 0;
                    o2 = null;
                    if (i1 == 0) { block = 4; continue; }
                case 3:
                    o0 = bridge.Runtime.cast(o0, api.androidx.coordinatorlayout.widget.CoordinatorLayout$LayoutParams.class);
                    block = 5; continue;
                case 4:
                    o0 = o2;
                case 5:
                    if (o0 == null) { block = 7; continue; }
                case 6:
                    i1 = 17;
                    ((api.androidx.coordinatorlayout.widget.CoordinatorLayout$LayoutParams) o0).gravity = i1;
                    i1 = -1;
                    ((api.android.view.ViewGroup$MarginLayoutParams) o0).width = i1;
                    i1 = -2;
                    ((api.android.view.ViewGroup$MarginLayoutParams) o0).height = i1;
                case 7:
                    arg1 = ((api.android.view.View) arg1).getParent();
                    i0 = (arg1 instanceof api.android.view.View ? 1 : 0);
                    if (i0 == 0) { block = 9; continue; }
                case 8:
                    o2 = arg1;
                    o2 = bridge.Runtime.cast(o2, api.android.view.View.class);
                case 9:
                    if (o2 == null) { block = 11; continue; }
                case 10:
                    iA0 = ((api.android.view.View) o2).getPaddingLeft();
                    i0 = ((api.android.view.View) o2).getWidth();
                    i0 = i0 / 10;
                    iA0 = iA0 + i0;
                    i0 = ((api.android.view.View) o2).getPaddingTop();
                    i1 = ((api.android.view.View) o2).getPaddingRight();
                    i3 = ((api.android.view.View) o2).getWidth();
                    i3 = i3 / 10;
                    i1 = i1 + i3;
                    i3 = ((api.android.view.View) o2).getPaddingBottom();
                    ((api.android.view.View) o2).setPadding(iA0, i0, i1, i3);
                case 11:
                    return;
            }
        }
    }

    /** n(Landroid/view/ViewGroup;Landroid/view/View;)V */
    public static void n(Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "<this>";
                    api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
                    o0 = "viewThatInterceptsClick";
                    api.kotlin.jvm.internal.Intrinsics.g(arg2, o0);
                    i0 = ((api.android.view.View) arg1).getPaddingTop();
                    if (i0 != 0) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    o0 = api.y4.i.$allocate();
                    ((api.y4.i) o0).$init(arg2);
                    ((api.android.view.View) arg1).setOnTouchListener(o0);
                    return;
            }
        }
    }

    /** o(Landroid/view/View;Landroid/view/View;Landroid/view/MotionEvent;)Z */
    public static int o(Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0, i2 = 0, iA1 = 0, iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "$viewThatInterceptsClick";
                    api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
                    i0 = ((api.android.view.MotionEvent) arg3).getAction();
                    i1 = 0;
                    o1 = null;
                    i2 = 1;
                    if (i0 == 0) { block = 3; continue; }
                case 1:
                    i0 = ((api.android.view.MotionEvent) arg3).getAction();
                    if (i0 == i2) { block = 3; continue; }
                case 2:
                    return i1;
                case 3:
                    iA2 = Float.floatToRawIntBits(((api.android.view.MotionEvent) arg3).getY());
                    iA1 = ((api.android.view.View) arg2).getPaddingTop();
                    iA1 = Float.floatToRawIntBits((float) iA1);
                    iA1 = bridge.Runtime.cmpl(Float.intBitsToFloat(iA2), Float.intBitsToFloat(iA1));
                    if (iA1 < 0) { block = 5; continue; }
                case 4:
                    return i1;
                case 5:
                    ((api.android.view.View) arg1).performClick();
                    return i2;
            }
        }
    }
}
