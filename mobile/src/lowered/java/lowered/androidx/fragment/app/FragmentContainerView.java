package lowered.androidx.fragment.app;

/** FragmentContainerView.kt (androidx.fragment.app.FragmentContainerView) */
public final class FragmentContainerView {
    /** Landroid/view/View$OnApplyWindowInsetsListener; */
    public Object applyWindowInsetsListener;
    /** Ljava/util/List; */
    public Object disappearingFragmentChildren;
    public boolean drawDisappearingViewsFirst;
    /** Ljava/util/List; */
    public Object transitioningFragmentViews;

    /** <init>(Landroid/content/Context;)V */
    public static void initialize(Object self, Object context) throws Throwable {
        Object o0 = null;
        int iA1 = 0;
        o0 = "context";
        api.kotlin.jvm.internal.Intrinsics.g(context, o0);
        ((api.android.widget.FrameLayout) self).$init(context);
        context = api.java.util.ArrayList.$allocate();
        ((api.java.util.ArrayList) context).$init();
        ((api.androidx.fragment.app.FragmentContainerView) self).disappearingFragmentChildren = context;
        context = api.java.util.ArrayList.$allocate();
        ((api.java.util.ArrayList) context).$init();
        ((api.androidx.fragment.app.FragmentContainerView) self).transitioningFragmentViews = context;
        iA1 = 1;
        ((api.androidx.fragment.app.FragmentContainerView) self).drawDisappearingViewsFirst = iA1;
        return;
    }

    /** <init>(Landroid/content/Context;Landroid/util/AttributeSet;)V */
    public static void initialize$2(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o6 = null;
        int i4 = 0, i5 = 0, i6 = 0;
        o0 = "context";
        api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
        i5 = 4;
        i6 = 0;
        o6 = null;
        i4 = 0;
        o4 = null;
        o1 = self;
        o2 = arg1;
        o3 = arg2;
        ((api.androidx.fragment.app.FragmentContainerView) o1).$init(o2, o3, i4, i5, o6);
        return;
    }

    /** <init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V */
    public static void initialize$3(Object self, Object context, Object attrs, int defStyleAttr) throws Throwable {
        Object o0 = null, o1 = null, oA3 = null;
        int i1 = 0, iA1 = 0, iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "context";
                    api.kotlin.jvm.internal.Intrinsics.g(context, o0);
                    ((api.android.widget.FrameLayout) self).$init(context, attrs, defStyleAttr);
                    oA3 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) oA3).$init();
                    ((api.androidx.fragment.app.FragmentContainerView) self).disappearingFragmentChildren = oA3;
                    oA3 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) oA3).$init();
                    ((api.androidx.fragment.app.FragmentContainerView) self).transitioningFragmentViews = oA3;
                    defStyleAttr = 1;
                    ((api.androidx.fragment.app.FragmentContainerView) self).drawDisappearingViewsFirst = defStyleAttr;
                    if (attrs == null) { block = 8; continue; }
                case 1:
                    oA3 = ((api.android.util.AttributeSet) attrs).getClassAttribute();
                    o0 = api.androidx.fragment.R$styleable.FragmentContainerView;
                    o1 = "FragmentContainerView";
                    api.kotlin.jvm.internal.Intrinsics.f(o0, o1);
                    i1 = 0;
                    o1 = null;
                    context = ((api.android.content.Context) context).obtainStyledAttributes(attrs, o0, i1, i1);
                    if (oA3 != null) { block = 3; continue; }
                case 2:
                    iA2 = api.androidx.fragment.R$styleable.FragmentContainerView_android_name;
                    oA3 = ((api.android.content.res.TypedArray) context).getString(iA2);
                    attrs = "android:name";
                    block = 4; continue;
                case 3:
                    attrs = "class";
                case 4:
                    ((api.android.content.res.TypedArray) context).recycle();
                    if (oA3 == null) { block = 8; continue; }
                case 5:
                    iA1 = ((api.android.view.View) self).isInEditMode();
                    if (iA1 == 0) { block = 7; continue; }
                case 6:
                    block = 8; continue;
                case 7:
                    context = api.java.lang.UnsupportedOperationException.$allocate();
                    o0 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o0).$init();
                    o1 = "FragmentContainerView must be within a FragmentActivity to use ";
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    ((api.java.lang.StringBuilder) o0).append(attrs);
                    attrs = "=\"";
                    ((api.java.lang.StringBuilder) o0).append(attrs);
                    ((api.java.lang.StringBuilder) o0).append(oA3);
                    iA2 = 34;
                    ((api.java.lang.StringBuilder) o0).append$3(iA2);
                    attrs = ((api.java.lang.StringBuilder) o0).$toString();
                    ((api.java.lang.UnsupportedOperationException) context).$init(attrs);
                    throw (Throwable) context;
                case 8:
                    return;
            }
        }
    }

    /** <init>(Landroid/content/Context;Landroid/util/AttributeSet;IILkotlin/jvm/internal/h;)V */
    public static void initialize$4(Object self, Object arg1, Object arg2, int arg3, int arg4, Object arg5) throws Throwable {
        Object oA3 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg4 = arg4 & 4;
                    if (arg4 == 0) { block = 2; continue; }
                case 1:
                    arg3 = 0;
                    oA3 = null;
                case 2:
                    ((api.androidx.fragment.app.FragmentContainerView) self).$init(arg1, arg2, arg3);
                    return;
            }
        }
    }

    /** <init>(Landroid/content/Context;Landroid/util/AttributeSet;Landroidx/fragment/app/FragmentManager;)V */
    public static void initialize$5(Object self, Object context, Object attrs, Object arg3) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "context";
                    api.kotlin.jvm.internal.Intrinsics.g(context, o0);
                    o0 = "attrs";
                    api.kotlin.jvm.internal.Intrinsics.g(attrs, o0);
                    o0 = "fm";
                    api.kotlin.jvm.internal.Intrinsics.g(arg3, o0);
                    ((api.android.widget.FrameLayout) self).$init(context, attrs);
                    o0 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o0).$init();
                    ((api.androidx.fragment.app.FragmentContainerView) self).disappearingFragmentChildren = o0;
                    o0 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o0).$init();
                    ((api.androidx.fragment.app.FragmentContainerView) self).transitioningFragmentViews = o0;
                    i0 = 1;
                    ((api.androidx.fragment.app.FragmentContainerView) self).drawDisappearingViewsFirst = i0;
                    o1 = ((api.android.util.AttributeSet) attrs).getClassAttribute();
                    o2 = api.androidx.fragment.R$styleable.FragmentContainerView;
                    o3 = "FragmentContainerView";
                    api.kotlin.jvm.internal.Intrinsics.f(o2, o3);
                    i3 = 0;
                    o3 = null;
                    o2 = ((api.android.content.Context) context).obtainStyledAttributes(attrs, o2, i3, i3);
                    if (o1 != null) { block = 2; continue; }
                case 1:
                    i1 = api.androidx.fragment.R$styleable.FragmentContainerView_android_name;
                    o1 = ((api.android.content.res.TypedArray) o2).getString(i1);
                case 2:
                    i3 = api.androidx.fragment.R$styleable.FragmentContainerView_android_tag;
                    o3 = ((api.android.content.res.TypedArray) o2).getString(i3);
                    ((api.android.content.res.TypedArray) o2).recycle();
                    i2 = ((api.android.view.View) self).getId();
                    o4 = ((api.androidx.fragment.app.FragmentManager) arg3).findFragmentById(i2);
                    if (o1 == null) { block = 10; continue; }
                case 3:
                    if (o4 != null) { block = 10; continue; }
                case 4:
                    i4 = -1;
                    if (i2 != i4) { block = 9; continue; }
                case 5:
                    if (o3 == null) { block = 7; continue; }
                case 6:
                    context = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) context).$init();
                    attrs = " with tag ";
                    ((api.java.lang.StringBuilder) context).append(attrs);
                    ((api.java.lang.StringBuilder) context).append(o3);
                    context = ((api.java.lang.StringBuilder) context).$toString();
                    block = 8; continue;
                case 7:
                    context = "";
                case 8:
                    attrs = api.java.lang.IllegalStateException.$allocate();
                    arg3 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) arg3).$init();
                    o0 = "FragmentContainerView must have an android:id to add Fragment ";
                    ((api.java.lang.StringBuilder) arg3).append(o0);
                    ((api.java.lang.StringBuilder) arg3).append(o1);
                    ((api.java.lang.StringBuilder) arg3).append(context);
                    context = ((api.java.lang.StringBuilder) arg3).$toString();
                    ((api.java.lang.IllegalStateException) attrs).$init(context);
                    throw (Throwable) attrs;
                case 9:
                    o4 = ((api.androidx.fragment.app.FragmentManager) arg3).getFragmentFactory();
                    o5 = ((api.android.content.Context) context).getClassLoader();
                    o1 = ((api.androidx.fragment.app.FragmentFactory) o4).instantiate(o5, o1);
                    o4 = "fm.fragmentFactory.insta\u2026ontext.classLoader, name)";
                    api.kotlin.jvm.internal.Intrinsics.f(o1, o4);
                    ((api.androidx.fragment.app.Fragment) o1).mFragmentId = i2;
                    ((api.androidx.fragment.app.Fragment) o1).mContainerId = i2;
                    ((api.androidx.fragment.app.Fragment) o1).mTag = o3;
                    ((api.androidx.fragment.app.Fragment) o1).mFragmentManager = arg3;
                    o2 = ((api.androidx.fragment.app.FragmentManager) arg3).getHost();
                    ((api.androidx.fragment.app.Fragment) o1).mHost = o2;
                    i2 = 0;
                    o2 = null;
                    ((api.androidx.fragment.app.Fragment) o1).onInflate$2(context, attrs, o2);
                    context = ((api.androidx.fragment.app.FragmentManager) arg3).beginTransaction();
                    context = ((api.androidx.fragment.app.FragmentTransaction) context).setReorderingAllowed(i0);
                    context = ((api.androidx.fragment.app.FragmentTransaction) context).add(self, o1, o3);
                    ((api.androidx.fragment.app.FragmentTransaction) context).commitNowAllowingStateLoss();
                case 10:
                    ((api.androidx.fragment.app.FragmentManager) arg3).onContainerAvailable(self);
                    return;
            }
        }
    }

    /** addDisappearingFragmentView(Landroid/view/View;)V */
    public static void addDisappearingFragmentView(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.fragment.app.FragmentContainerView) self).transitioningFragmentViews;
                    i0 = ((api.java.util.List) o0).contains(arg1);
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    o0 = ((api.androidx.fragment.app.FragmentContainerView) self).disappearingFragmentChildren;
                    ((api.java.util.List) o0).add(arg1);
                case 2:
                    return;
            }
        }
    }

    /** addView(Landroid/view/View;ILandroid/view/ViewGroup$LayoutParams;)V */
    public static void addView(Object self, Object child, int index, Object params) throws Throwable {
        Object o0 = null, oA2 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "child";
                    api.kotlin.jvm.internal.Intrinsics.g(child, o0);
                    o0 = api.androidx.fragment.app.FragmentManager.getViewFragment(child);
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    ((api.android.view.ViewGroup) self).$parent$addView(child, index, params);
                    return;
                case 2:
                    oA2 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) oA2).$init();
                    params = "Views added to a FragmentContainerView must be associated with a Fragment. View ";
                    ((api.java.lang.StringBuilder) oA2).append(params);
                    ((api.java.lang.StringBuilder) oA2).append$2(child);
                    child = " is not associated with a Fragment.";
                    ((api.java.lang.StringBuilder) oA2).append(child);
                    child = ((api.java.lang.StringBuilder) oA2).$toString();
                    oA2 = api.java.lang.IllegalStateException.$allocate();
                    child = ((api.java.lang.Object) child).$toString();
                    ((api.java.lang.IllegalStateException) oA2).$init(child);
                    throw (Throwable) oA2;
            }
        }
    }

    /** dispatchApplyWindowInsets(Landroid/view/WindowInsets;)Landroid/view/WindowInsets; */
    public static Object dispatchApplyWindowInsets(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "insets";
                    api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
                    o0 = api.androidx.core.view.WindowInsetsCompat.toWindowInsetsCompat(arg1);
                    o1 = "toWindowInsetsCompat(insets)";
                    api.kotlin.jvm.internal.Intrinsics.f(o0, o1);
                    o1 = ((api.androidx.fragment.app.FragmentContainerView) self).applyWindowInsetsListener;
                    if (o1 == null) { block = 2; continue; }
                case 1:
                    o0 = api.androidx.fragment.app.FragmentContainerView$Api20Impl.INSTANCE;
                    api.kotlin.jvm.internal.Intrinsics.d(o1);
                    o0 = ((api.androidx.fragment.app.FragmentContainerView$Api20Impl) o0).onApplyWindowInsets(o1, self, arg1);
                    o0 = api.androidx.core.view.WindowInsetsCompat.toWindowInsetsCompat(o0);
                    block = 3; continue;
                case 2:
                    o0 = api.androidx.core.view.ViewCompat.onApplyWindowInsets(self, o0);
                case 3:
                    o1 = "if (applyWindowInsetsLis\u2026, insetsCompat)\n        }";
                    api.kotlin.jvm.internal.Intrinsics.f(o0, o1);
                    i1 = ((api.androidx.core.view.WindowInsetsCompat) o0).isConsumed();
                    if (i1 != 0) { block = 7; continue; }
                case 4:
                    i1 = ((api.android.view.ViewGroup) self).getChildCount();
                    i2 = 0;
                    o2 = null;
                case 5:
                    if (i2 >= i1) { block = 7; continue; }
                case 6:
                    o3 = ((api.android.view.ViewGroup) self).getChildAt(i2);
                    api.androidx.core.view.ViewCompat.dispatchApplyWindowInsets(o3, o0);
                    i2 = i2 + 1;
                    block = 5; continue;
                case 7:
                    return arg1;
            }
        }
    }

    /** dispatchDraw(Landroid/graphics/Canvas;)V */
    public static void dispatchDraw(Object self, Object canvas) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0;
        long l2 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "canvas";
                    api.kotlin.jvm.internal.Intrinsics.g(canvas, o0);
                    i0 = ((api.androidx.fragment.app.FragmentContainerView) self).drawDisappearingViewsFirst;
                    if (i0 == 0) { block = 4; continue; }
                case 1:
                    o0 = ((api.androidx.fragment.app.FragmentContainerView) self).disappearingFragmentChildren;
                    o0 = ((api.java.lang.Iterable) o0).iterator();
                case 2:
                    i1 = ((api.java.util.Iterator) o0).hasNext();
                    if (i1 == 0) { block = 4; continue; }
                case 3:
                    o1 = ((api.java.util.Iterator) o0).next();
                    o1 = bridge.Runtime.cast(o1, api.android.view.View.class);
                    l2 = ((api.android.view.View) self).getDrawingTime();
                    ((api.android.view.ViewGroup) self).$parent$drawChild(canvas, o1, l2);
                    block = 2; continue;
                case 4:
                    ((api.android.view.View) self).$parent$dispatchDraw(canvas);
                    return;
            }
        }
    }

    /** drawChild(Landroid/graphics/Canvas;Landroid/view/View;J)Z */
    public static int drawChild(Object self, Object canvas, Object child, long drawingTime) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "canvas";
                    api.kotlin.jvm.internal.Intrinsics.g(canvas, o0);
                    o0 = "child";
                    api.kotlin.jvm.internal.Intrinsics.g(child, o0);
                    i0 = ((api.androidx.fragment.app.FragmentContainerView) self).drawDisappearingViewsFirst;
                    if (i0 == 0) { block = 4; continue; }
                case 1:
                    o0 = ((api.androidx.fragment.app.FragmentContainerView) self).disappearingFragmentChildren;
                    i0 = ((api.java.util.Collection) o0).isEmpty();
                    i0 = i0 ^ 1;
                    if (i0 == 0) { block = 4; continue; }
                case 2:
                    o0 = ((api.androidx.fragment.app.FragmentContainerView) self).disappearingFragmentChildren;
                    i0 = ((api.java.util.List) o0).contains(child);
                    if (i0 == 0) { block = 4; continue; }
                case 3:
                    iA1 = 0;
                    canvas = null;
                    return iA1;
                case 4:
                    iA1 = ((api.android.view.ViewGroup) self).$parent$drawChild(canvas, child, drawingTime);
                    return iA1;
            }
        }
    }

    /** endViewTransition(Landroid/view/View;)V */
    public static void endViewTransition(Object self, Object view) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "view";
                    api.kotlin.jvm.internal.Intrinsics.g(view, o0);
                    o0 = ((api.androidx.fragment.app.FragmentContainerView) self).transitioningFragmentViews;
                    ((api.java.util.List) o0).remove(view);
                    o0 = ((api.androidx.fragment.app.FragmentContainerView) self).disappearingFragmentChildren;
                    i0 = ((api.java.util.List) o0).remove(view);
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    i0 = 1;
                    ((api.androidx.fragment.app.FragmentContainerView) self).drawDisappearingViewsFirst = i0;
                case 2:
                    ((api.android.view.ViewGroup) self).$parent$endViewTransition(view);
                    return;
            }
        }
    }

    /** getFragment()Landroidx/fragment/app/Fragment; */
    public static Object getFragment(Object self) throws Throwable {
        Object o0 = null;
        int i1 = 0;
        o0 = api.androidx.fragment.app.FragmentManager.findFragmentManager(self);
        i1 = ((api.android.view.View) self).getId();
        o0 = ((api.androidx.fragment.app.FragmentManager) o0).findFragmentById(i1);
        return o0;
    }

    /** onApplyWindowInsets(Landroid/view/WindowInsets;)Landroid/view/WindowInsets; */
    public static Object onApplyWindowInsets(Object self, Object insets) throws Throwable {
        Object o0 = null;
        o0 = "insets";
        api.kotlin.jvm.internal.Intrinsics.g(insets, o0);
        return insets;
    }

    /** removeAllViewsInLayout()V */
    public static void removeAllViewsInLayout(Object self) throws Throwable {
        Object o1 = null, o2 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.android.view.ViewGroup) self).getChildCount();
                    i0 = i0 + -1;
                case 1:
                    i1 = -1;
                    if (i1 >= i0) { block = 3; continue; }
                case 2:
                    o1 = ((api.android.view.ViewGroup) self).getChildAt(i0);
                    o2 = "view";
                    api.kotlin.jvm.internal.Intrinsics.f(o1, o2);
                    ((api.androidx.fragment.app.FragmentContainerView) self).addDisappearingFragmentView(o1);
                    i0 = i0 + -1;
                    block = 1; continue;
                case 3:
                    ((api.android.view.ViewGroup) self).$parent$removeAllViewsInLayout();
                    return;
            }
        }
    }

    /** removeView(Landroid/view/View;)V */
    public static void removeView(Object self, Object view) throws Throwable {
        Object o0 = null;
        o0 = "view";
        api.kotlin.jvm.internal.Intrinsics.g(view, o0);
        ((api.androidx.fragment.app.FragmentContainerView) self).addDisappearingFragmentView(view);
        ((api.android.view.ViewGroup) self).$parent$removeView(view);
        return;
    }

    /** removeViewAt(I)V */
    public static void removeViewAt(Object self, int index) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.android.view.ViewGroup) self).getChildAt(index);
        o1 = "view";
        api.kotlin.jvm.internal.Intrinsics.f(o0, o1);
        ((api.androidx.fragment.app.FragmentContainerView) self).addDisappearingFragmentView(o0);
        ((api.android.view.ViewGroup) self).$parent$removeViewAt(index);
        return;
    }

    /** removeViewInLayout(Landroid/view/View;)V */
    public static void removeViewInLayout(Object self, Object view) throws Throwable {
        Object o0 = null;
        o0 = "view";
        api.kotlin.jvm.internal.Intrinsics.g(view, o0);
        ((api.androidx.fragment.app.FragmentContainerView) self).addDisappearingFragmentView(view);
        ((api.android.view.ViewGroup) self).$parent$removeViewInLayout(view);
        return;
    }

    /** removeViews(II)V */
    public static void removeViews(Object self, int start, int count) throws Throwable {
        Object o2 = null, o3 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = start + count;
                    i1 = start;
                case 1:
                    if (i1 >= i0) { block = 3; continue; }
                case 2:
                    o2 = ((api.android.view.ViewGroup) self).getChildAt(i1);
                    o3 = "view";
                    api.kotlin.jvm.internal.Intrinsics.f(o2, o3);
                    ((api.androidx.fragment.app.FragmentContainerView) self).addDisappearingFragmentView(o2);
                    i1 = i1 + 1;
                    block = 1; continue;
                case 3:
                    ((api.android.view.ViewGroup) self).$parent$removeViews(start, count);
                    return;
            }
        }
    }

    /** removeViewsInLayout(II)V */
    public static void removeViewsInLayout(Object self, int start, int count) throws Throwable {
        Object o2 = null, o3 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = start + count;
                    i1 = start;
                case 1:
                    if (i1 >= i0) { block = 3; continue; }
                case 2:
                    o2 = ((api.android.view.ViewGroup) self).getChildAt(i1);
                    o3 = "view";
                    api.kotlin.jvm.internal.Intrinsics.f(o2, o3);
                    ((api.androidx.fragment.app.FragmentContainerView) self).addDisappearingFragmentView(o2);
                    i1 = i1 + 1;
                    block = 1; continue;
                case 3:
                    ((api.android.view.ViewGroup) self).$parent$removeViewsInLayout(start, count);
                    return;
            }
        }
    }

    /** setDrawDisappearingViewsLast(Z)V */
    public static void setDrawDisappearingViewsLast(Object self, int drawDisappearingViewsFirst) throws Throwable {
        ((api.androidx.fragment.app.FragmentContainerView) self).drawDisappearingViewsFirst = drawDisappearingViewsFirst;
        return;
    }

    /** setLayoutTransition(Landroid/animation/LayoutTransition;)V */
    public static void setLayoutTransition(Object self, Object transition) throws Throwable {
        Object o0 = null;
        transition = api.java.lang.UnsupportedOperationException.$allocate();
        o0 = "FragmentContainerView does not support Layout Transitions or animateLayoutChanges=\"true\".";
        ((api.java.lang.UnsupportedOperationException) transition).$init(o0);
        throw (Throwable) transition;
    }

    /** setOnApplyWindowInsetsListener(Landroid/view/View$OnApplyWindowInsetsListener;)V */
    public static void setOnApplyWindowInsetsListener(Object self, Object listener) throws Throwable {
        Object o0 = null;
        o0 = "listener";
        api.kotlin.jvm.internal.Intrinsics.g(listener, o0);
        ((api.androidx.fragment.app.FragmentContainerView) self).applyWindowInsetsListener = listener;
        return;
    }

    /** startViewTransition(Landroid/view/View;)V */
    public static void startViewTransition(Object self, Object view) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "view";
                    api.kotlin.jvm.internal.Intrinsics.g(view, o0);
                    o0 = ((api.android.view.View) view).getParent();
                    if (o0 != self) { block = 2; continue; }
                case 1:
                    o0 = ((api.androidx.fragment.app.FragmentContainerView) self).transitioningFragmentViews;
                    ((api.java.util.List) o0).add(view);
                case 2:
                    ((api.android.view.ViewGroup) self).$parent$startViewTransition(view);
                    return;
            }
        }
    }
}
