package lowered.g5;

/** SoftInputModeAssistant.kt (g5.q) */
public final class SoftInputModeAssistant {
    /** LC5/c; */
    public Object fragmentHolder;
    public int originalSoftInputMode;
    /** Landroid/view/ViewTreeObserver$OnGlobalLayoutListener; */
    public Object globalLayoutListener;
    /** Landroid/view/View; */
    public Object listenerRootView;

    /** <init>(Landroidx/fragment/app/Fragment;)V */
    public static void initialize(Object self, Object fragment) throws Throwable {
        Object o0 = null;
        o0 = "fragment";
        api.kotlin.jvm.internal.Intrinsics.g(fragment, o0);
        ((api.java.lang.Object) self).$init();
        o0 = api.C5.WeakHolder.$allocate();
        ((api.C5.WeakHolder) o0).$init(fragment);
        ((api.g5.SoftInputModeAssistant) self).fragmentHolder = o0;
        return;
    }

    /** a(Lkotlin/jvm/functions/Function1;Lg5/q;Landroid/view/View;Landroidx/core/view/WindowInsetsCompat;)Landroidx/core/view/WindowInsetsCompat; */
    public static Object a(Object arg1, Object arg2, Object arg3, Object arg4) throws Throwable {
        arg1 = api.g5.SoftInputModeAssistant.z(arg1, arg2, arg3, arg4);
        return arg1;
    }

    /** b(Landroid/view/View;Landroid/graphics/Rect;Lt7/a;Lkotlin/jvm/internal/E;Lkotlin/jvm/functions/Function1;)V */
    public static void b(Object arg1, Object arg2, Object arg3, Object arg4, Object arg5) throws Throwable {
        api.g5.SoftInputModeAssistant.x(arg1, arg2, arg3, arg4, arg5);
        return;
    }

    /** c(Lg5/q;IZLandroid/view/View;Landroid/view/View;Landroidx/core/view/WindowInsetsCompat;)Landroidx/core/view/WindowInsetsCompat; */
    public static Object c(Object arg1, int arg2, int arg3, Object arg4, Object arg5, Object arg6) throws Throwable {
        arg1 = api.g5.SoftInputModeAssistant.s(arg1, arg2, arg3, arg4, arg5, arg6);
        return arg1;
    }

    /** d(Lg5/q;Landroid/view/View;)V */
    public static void d(Object arg1, Object arg2) throws Throwable {
        api.g5.SoftInputModeAssistant.t(arg1, arg2);
        return;
    }

    /** e(Lg5/q;)Landroid/view/ViewTreeObserver$OnGlobalLayoutListener; */
    public static Object e(Object arg1) throws Throwable {
        arg1 = ((api.g5.SoftInputModeAssistant) arg1).globalLayoutListener;
        return arg1;
    }

    /** f(Lg5/q;)Landroid/view/View; */
    public static Object f(Object arg1) throws Throwable {
        arg1 = ((api.g5.SoftInputModeAssistant) arg1).listenerRootView;
        return arg1;
    }

    /** g(Lg5/q;Landroid/view/View;)I */
    public static int g(Object arg1, Object arg2) throws Throwable {
        int iA0 = 0;
        iA0 = ((api.g5.SoftInputModeAssistant) arg1).m(arg2);
        return iA0;
    }

    /** h(Lg5/q;Landroidx/recyclerview/widget/RecyclerView;)V */
    public static void h(Object arg1, Object arg2) throws Throwable {
        ((api.g5.SoftInputModeAssistant) arg1).u(arg2);
        return;
    }

    /** i(Lg5/q;Landroid/view/ViewTreeObserver$OnGlobalLayoutListener;)V */
    public static void i(Object arg1, Object arg2) throws Throwable {
        ((api.g5.SoftInputModeAssistant) arg1).globalLayoutListener = arg2;
        return;
    }

    /** j(Lg5/q;Landroid/view/View;)V */
    public static void j(Object arg1, Object arg2) throws Throwable {
        ((api.g5.SoftInputModeAssistant) arg1).listenerRootView = arg2;
        return;
    }

    /** r(Lg5/q;Landroid/view/View;ILjava/lang/Object;)V */
    public static void r(Object arg1, Object arg2, int arg3, Object arg4) throws Throwable {
        int iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg3 = arg3 & 1;
                    if (arg3 == 0) { block = 2; continue; }
                case 1:
                    iA1 = 0;
                    arg2 = null;
                case 2:
                    ((api.g5.SoftInputModeAssistant) arg1).q(arg2);
                    return;
            }
        }
    }

    /** s(Lg5/q;IZLandroid/view/View;Landroid/view/View;Landroidx/core/view/WindowInsetsCompat;)Landroidx/core/view/WindowInsetsCompat; */
    public static Object s(Object arg1, int arg2, int arg3, Object arg4, Object arg5, Object arg6) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, oA1 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "this$0";
                    api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
                    o0 = "$targetView";
                    api.kotlin.jvm.internal.Intrinsics.g(arg4, o0);
                    o0 = "view";
                    api.kotlin.jvm.internal.Intrinsics.g(arg5, o0);
                    o0 = "windowInsets";
                    api.kotlin.jvm.internal.Intrinsics.g(arg6, o0);
                    i0 = api.androidx.core.view.WindowInsetsCompat$Type.ime();
                    o0 = ((api.androidx.core.view.WindowInsetsCompat) arg6).getInsets(i0);
                    o1 = "getInsets(...)";
                    api.kotlin.jvm.internal.Intrinsics.f(o0, o1);
                    i1 = ((api.androidx.core.graphics.Insets) o0).bottom;
                    i2 = ((api.g5.SoftInputModeAssistant) arg1).l(arg5);
                    i1 = i1 - i2;
                    i2 = 0;
                    o2 = null;
                    i1 = api.java.lang.Math.max(i1, i2);
                    if (i1 <= 0) { block = 2; continue; }
                case 1:
                    arg2 = i1;
                case 2:
                    i1 = ((api.android.view.View) arg5).getPaddingLeft();
                    i2 = ((api.android.view.View) arg5).getPaddingTop();
                    i3 = ((api.android.view.View) arg5).getPaddingRight();
                    ((api.android.view.View) arg5).setPadding(i1, i2, i3, arg2);
                    if (arg3 == 0) { block = 5; continue; }
                case 3:
                    arg2 = ((api.androidx.core.graphics.Insets) o0).bottom;
                    if (arg2 <= 0) { block = 5; continue; }
                case 4:
                    oA1 = api.g5.o.$allocate();
                    ((api.g5.o) oA1).$init(arg1, arg4);
                    ((api.android.view.View) arg4).post(oA1);
                case 5:
                    return arg6;
            }
        }
    }

    /** t(Lg5/q;Landroid/view/View;)V */
    public static void t(Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        o0 = "this$0";
        api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
        o0 = "$targetView";
        api.kotlin.jvm.internal.Intrinsics.g(arg2, o0);
        arg2 = bridge.Runtime.cast(arg2, api.androidx.recyclerview.widget.RecyclerView.class);
        ((api.g5.SoftInputModeAssistant) arg1).u(arg2);
        return;
    }

    /** x(Landroid/view/View;Landroid/graphics/Rect;Lt7/a;Lkotlin/jvm/internal/E;Lkotlin/jvm/functions/Function1;)V */
    public static void x(Object arg1, Object arg2, Object arg3, Object arg4, Object arg5) throws Throwable {
        Object o0 = null;
        int iA0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "$rootView";
                    api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
                    o0 = "$visibleFrame";
                    api.kotlin.jvm.internal.Intrinsics.g(arg2, o0);
                    o0 = "$getBottomEdge";
                    api.kotlin.jvm.internal.Intrinsics.g(arg3, o0);
                    o0 = "$lastAppliedHeight";
                    api.kotlin.jvm.internal.Intrinsics.g(arg4, o0);
                    o0 = "$onKeyboardHeightChanged";
                    api.kotlin.jvm.internal.Intrinsics.g(arg5, o0);
                    ((api.android.view.View) arg1).getWindowVisibleDisplayFrame(arg2);
                    arg1 = ((api.t7.Functions$a) arg3).invoke();
                    arg1 = bridge.Runtime.cast(arg1, api.java.lang.Number.class);
                    iA0 = ((api.java.lang.Number) arg1).intValue();
                    iA1 = ((api.android.graphics.Rect) arg2).bottom;
                    iA0 = iA0 - iA1;
                    iA1 = 0;
                    arg2 = null;
                    iA0 = api.java.lang.Math.max(iA0, iA1);
                    iA1 = ((api.kotlin.jvm.internal.Ref$E) arg4).e;
                    if (iA0 != iA1) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    ((api.kotlin.jvm.internal.Ref$E) arg4).e = iA0;
                    arg1 = api.java.lang.Integer.valueOf(iA0);
                    ((api.kotlin.jvm.functions.Function1) arg5).invoke(arg1);
                    return;
            }
        }
    }

    /** z(Lkotlin/jvm/functions/Function1;Lg5/q;Landroid/view/View;Landroidx/core/view/WindowInsetsCompat;)Landroidx/core/view/WindowInsetsCompat; */
    public static Object z(Object arg1, Object arg2, Object arg3, Object arg4) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, iA1 = 0;
        o0 = "$onKeyboardHeightChanged";
        api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
        o0 = "this$0";
        api.kotlin.jvm.internal.Intrinsics.g(arg2, o0);
        o0 = "view";
        api.kotlin.jvm.internal.Intrinsics.g(arg3, o0);
        o0 = "windowInsets";
        api.kotlin.jvm.internal.Intrinsics.g(arg4, o0);
        i0 = api.androidx.core.view.WindowInsetsCompat$Type.ime();
        o0 = ((api.androidx.core.view.WindowInsetsCompat) arg4).getInsets(i0);
        o1 = "getInsets(...)";
        api.kotlin.jvm.internal.Intrinsics.f(o0, o1);
        i0 = ((api.androidx.core.graphics.Insets) o0).bottom;
        iA1 = ((api.g5.SoftInputModeAssistant) arg2).l(arg3);
        i0 = i0 - iA1;
        iA1 = 0;
        arg2 = null;
        iA1 = api.java.lang.Math.max(i0, iA1);
        arg2 = api.java.lang.Integer.valueOf(iA1);
        ((api.kotlin.jvm.functions.Function1) arg1).invoke(arg2);
        return arg4;
    }

    /** A(Landroidx/recyclerview/widget/RecyclerView;)V */
    public static void A(Object self, Object recyclerView) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "recyclerView";
                    api.kotlin.jvm.internal.Intrinsics.g(recyclerView, o0);
                    o0 = ((api.g5.SoftInputModeAssistant) self).fragmentHolder;
                    o0 = ((api.C5.WeakHolder) o0).a();
                    o0 = bridge.Runtime.cast(o0, api.androidx.fragment.app.Fragment.class);
                    if (o0 == null) { block = 6; continue; }
                case 1:
                    o0 = ((api.androidx.fragment.app.Fragment) o0).getView();
                    if (o0 != null) { block = 3; continue; }
                case 2:
                    block = 6; continue;
                case 3:
                    i0 = ((api.g5.SoftInputModeAssistant) self).n(o0);
                    if (i0 != 0) { block = 5; continue; }
                case 4:
                    return;
                case 5:
                    i0 = ((api.android.view.View) recyclerView).getPaddingBottom();
                    i1 = 0;
                    o1 = null;
                    ((api.androidx.recyclerview.widget.RecyclerView) recyclerView).setClipToPadding(i1);
                    o1 = api.g5.SoftInputModeAssistant$e.$allocate();
                    ((api.g5.SoftInputModeAssistant$e) o1).$init(recyclerView, i0);
                    ((api.g5.SoftInputModeAssistant) self).y(o1);
                case 6:
                    return;
            }
        }
    }

    /** k()V */
    public static void k(Object self) throws Throwable {
        Object o0 = null;
        int i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.g5.SoftInputModeAssistant) self).fragmentHolder;
                    o0 = ((api.C5.WeakHolder) o0).a();
                    o0 = bridge.Runtime.cast(o0, api.androidx.fragment.app.Fragment.class);
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    i1 = 36;
                    ((api.g5.SoftInputModeAssistant) self).v(o0, i1);
                    return;
            }
        }
    }

    /** l(Landroid/view/View;)I */
    public static int l(Object self, Object view) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA1 = 0;
        o0 = ((api.android.view.View) view).getRootView();
        i0 = ((api.android.view.View) o0).getHeight();
        iA1 = ((api.g5.SoftInputModeAssistant) self).m(view);
        i0 = i0 - iA1;
        iA1 = 0;
        view = null;
        iA1 = api.z7.l.c(i0, iA1);
        return iA1;
    }

    /** m(Landroid/view/View;)I */
    public static int m(Object self, Object view) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0, i2 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 0;
                    o0 = null;
                    o1 = view;
                case 1:
                    if (o1 == null) { block = 6; continue; }
                case 2:
                    o2 = ((api.android.view.View) view).getRootView();
                    i2 = api.kotlin.jvm.internal.Intrinsics.b(o1, o2);
                    if (i2 != 0) { block = 6; continue; }
                case 3:
                    i2 = ((api.android.view.View) o1).getTop();
                    i0 = i0 + i2;
                    o1 = ((api.android.view.View) o1).getParent();
                    i2 = (o1 instanceof api.android.view.View ? 1 : 0);
                    if (i2 == 0) { block = 5; continue; }
                case 4:
                    o1 = bridge.Runtime.cast(o1, api.android.view.View.class);
                    block = 1; continue;
                case 5:
                    i1 = 0;
                    o1 = null;
                    block = 1; continue;
                case 6:
                    iA1 = ((api.android.view.View) view).getHeight();
                    i0 = i0 + iA1;
                    return i0;
            }
        }
    }

    /** n(Landroid/view/View;)Z */
    public static int n(Object self, Object view) throws Throwable {
        int iA1 = 0;
        iA1 = (view instanceof api.android.widget.ScrollView ? 1 : 0);
        iA1 = iA1 ^ 1;
        return iA1;
    }

    /** o(Landroid/view/View;)V */
    public static void o(Object self, Object view) throws Throwable {
        Object o0 = null;
        o0 = api.g5.SoftInputModeAssistant$a.$allocate();
        ((api.g5.SoftInputModeAssistant$a) o0).$init(self, view);
        ((api.android.view.View) view).addOnAttachStateChangeListener(o0);
        return;
    }

    /** p()V */
    public static void p(Object self) throws Throwable {
        Object o0 = null;
        int i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.g5.SoftInputModeAssistant) self).fragmentHolder;
                    o0 = ((api.C5.WeakHolder) o0).a();
                    o0 = bridge.Runtime.cast(o0, api.androidx.fragment.app.Fragment.class);
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    i1 = ((api.g5.SoftInputModeAssistant) self).originalSoftInputMode;
                    ((api.g5.SoftInputModeAssistant) self).v(o0, i1);
                    return;
            }
        }
    }

    /** q(Landroid/view/View;)V */
    public static void q(Object self, Object customView) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o6 = null, o7 = null;
        int i1 = 0, i4 = 0, i5 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.g5.SoftInputModeAssistant) self).fragmentHolder;
                    o0 = ((api.C5.WeakHolder) o0).a();
                    o0 = bridge.Runtime.cast(o0, api.androidx.fragment.app.Fragment.class);
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    o1 = ((api.androidx.fragment.app.Fragment) o0).getActivity();
                    if (o1 != null) { block = 4; continue; }
                case 3:
                    return;
                case 4:
                    o0 = ((api.androidx.fragment.app.Fragment) o0).getView();
                    if (o0 != null) { block = 6; continue; }
                case 5:
                    return;
                case 6:
                    o1 = ((api.android.app.Activity) o1).getWindow();
                    o1 = ((api.android.view.Window) o1).getAttributes();
                    i1 = ((api.android.view.WindowManager$LayoutParams) o1).softInputMode;
                    ((api.g5.SoftInputModeAssistant) self).originalSoftInputMode = i1;
                    i1 = ((api.g5.SoftInputModeAssistant) self).n(o0);
                    if (i1 != 0) { block = 8; continue; }
                case 7:
                    return;
                case 8:
                    if (customView != null) { block = 10; continue; }
                case 9:
                    o6 = o0;
                    block = 11; continue;
                case 10:
                    o6 = customView;
                case 11:
                    i5 = (o6 instanceof api.androidx.recyclerview.widget.RecyclerView ? 1 : 0);
                    if (i5 == 0) { block = 13; continue; }
                case 12:
                    o3 = o0;
                    block = 14; continue;
                case 13:
                    o3 = o6;
                case 14:
                    i4 = ((api.android.view.View) o3).getPaddingBottom();
                    customView = api.k3.AndroidVersion.a;
                    iA1 = ((api.k3.AndroidVersion) customView).isAndroidVOrNewer();
                    if (iA1 != 0) { block = 16; continue; }
                case 15:
                    customView = api.g5.SoftInputModeAssistant$b.$allocate();
                    ((api.g5.SoftInputModeAssistant$b) customView).$init(self, o0);
                    o1 = api.g5.SoftInputModeAssistant$c.$allocate();
                    o2 = o1;
                    o7 = self;
                    ((api.g5.SoftInputModeAssistant$c) o2).$init(o3, i4, i5, o6, o7);
                    ((api.g5.SoftInputModeAssistant) self).w(o0, customView, o1);
                    return;
                case 16:
                    customView = api.g5.n.$allocate();
                    ((api.g5.n) customView).$init(self, i4, i5, o6);
                    api.androidx.core.view.ViewCompat.setOnApplyWindowInsetsListener(o3, customView);
                    return;
            }
        }
    }

    /** u(Landroidx/recyclerview/widget/RecyclerView;)V */
    public static void u(Object self, Object recyclerView) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    recyclerView = ((api.android.view.View) recyclerView).findFocus();
                    i0 = (recyclerView instanceof api.android.widget.EditText ? 1 : 0);
                    i1 = 0;
                    o1 = null;
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    recyclerView = bridge.Runtime.cast(recyclerView, api.android.widget.EditText.class);
                    block = 3; continue;
                case 2:
                    recyclerView = o1;
                case 3:
                    if (recyclerView != null) { block = 5; continue; }
                case 4:
                    return;
                case 5:
                    o0 = ((api.android.widget.TextView) recyclerView).getLayout();
                    if (o0 != null) { block = 7; continue; }
                case 6:
                    return;
                case 7:
                    i2 = ((api.android.widget.TextView) recyclerView).getSelectionEnd();
                    o2 = api.java.lang.Integer.valueOf(i2);
                    i3 = ((api.java.lang.Number) o2).intValue();
                    if (i3 < 0) { block = 9; continue; }
                case 8:
                    o1 = o2;
                case 9:
                    if (o1 == null) { block = 13; continue; }
                case 10:
                    i1 = ((api.java.lang.Integer) o1).intValue();
                    i1 = ((api.android.text.Layout) o0).getLineForOffset(i1);
                    i2 = ((api.android.text.Layout) o0).getLineTop(i1);
                    i3 = ((api.android.text.Layout) o0).getLineBottom(i1);
                    i0 = ((api.android.text.Layout) o0).getLineCount();
                    i0 = i0 + -1;
                    if (i1 < i0) { block = 12; continue; }
                case 11:
                    i3 = ((api.android.view.View) recyclerView).getHeight();
                case 12:
                    i0 = ((api.android.widget.TextView) recyclerView).getCompoundPaddingBottom();
                    i3 = i3 + i0;
                    o0 = api.android.graphics.Rect.$allocate();
                    i1 = 0;
                    o1 = null;
                    i4 = ((api.android.view.View) recyclerView).getWidth();
                    ((api.android.graphics.Rect) o0).$init(i1, i2, i4, i3);
                    ((api.android.view.View) recyclerView).requestRectangleOnScreen(o0);
                case 13:
                    return;
            }
        }
    }

    /** v(Landroidx/fragment/app/Fragment;I)V */
    public static void v(Object self, Object arg1, int arg2) throws Throwable {
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg1 = ((api.androidx.fragment.app.Fragment) arg1).getActivity();
                    if (arg1 == null) { block = 3; continue; }
                case 1:
                    arg1 = ((api.android.app.Activity) arg1).getWindow();
                    if (arg1 == null) { block = 3; continue; }
                case 2:
                    ((api.android.view.Window) arg1).setSoftInputMode(arg2);
                case 3:
                    return;
            }
        }
    }

    /** w(Landroid/view/View;Lt7/a;Lkotlin/jvm/functions/Function1;)V */
    public static void w(Object self, Object rootView, Object getBottomEdge, Object onKeyboardHeightChanged) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null;
        int i0 = 0;
        o2 = api.android.graphics.Rect.$allocate();
        ((api.android.graphics.Rect) o2).$init();
        o4 = api.kotlin.jvm.internal.Ref$E.$allocate();
        ((api.kotlin.jvm.internal.Ref$E) o4).$init();
        i0 = -1;
        ((api.kotlin.jvm.internal.Ref$E) o4).e = i0;
        ((api.g5.SoftInputModeAssistant) self).o(rootView);
        o6 = api.g5.p.$allocate();
        o0 = o6;
        o1 = rootView;
        o3 = getBottomEdge;
        o5 = onKeyboardHeightChanged;
        ((api.g5.p) o0).$init(o1, o2, o3, o4, o5);
        ((api.g5.SoftInputModeAssistant) self).globalLayoutListener = o6;
        ((api.g5.SoftInputModeAssistant) self).listenerRootView = rootView;
        rootView = ((api.android.view.View) rootView).getViewTreeObserver();
        ((api.android.view.ViewTreeObserver) rootView).addOnGlobalLayoutListener(o6);
        return;
    }

    /** y(Lkotlin/jvm/functions/Function1;)V */
    public static void y(Object self, Object onKeyboardHeightChanged) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "onKeyboardHeightChanged";
                    api.kotlin.jvm.internal.Intrinsics.g(onKeyboardHeightChanged, o0);
                    o0 = ((api.g5.SoftInputModeAssistant) self).fragmentHolder;
                    o0 = ((api.C5.WeakHolder) o0).a();
                    o0 = bridge.Runtime.cast(o0, api.androidx.fragment.app.Fragment.class);
                    if (o0 == null) { block = 8; continue; }
                case 1:
                    o0 = ((api.androidx.fragment.app.Fragment) o0).getView();
                    if (o0 != null) { block = 3; continue; }
                case 2:
                    block = 8; continue;
                case 3:
                    i1 = ((api.g5.SoftInputModeAssistant) self).n(o0);
                    if (i1 != 0) { block = 5; continue; }
                case 4:
                    return;
                case 5:
                    o1 = api.k3.AndroidVersion.a;
                    i1 = ((api.k3.AndroidVersion) o1).isAndroidVOrNewer();
                    if (i1 != 0) { block = 7; continue; }
                case 6:
                    o1 = api.g5.SoftInputModeAssistant$d.$allocate();
                    ((api.g5.SoftInputModeAssistant$d) o1).$init(self, o0);
                    ((api.g5.SoftInputModeAssistant) self).w(o0, o1, onKeyboardHeightChanged);
                    return;
                case 7:
                    o1 = api.g5.m.$allocate();
                    ((api.g5.m) o1).$init(onKeyboardHeightChanged, self);
                    api.androidx.core.view.ViewCompat.setOnApplyWindowInsetsListener(o0, o1);
                case 8:
                    return;
            }
        }
    }
}
