package lowered.androidx.coordinatorlayout.widget;

/** CoordinatorLayout.java (androidx.coordinatorlayout.widget.CoordinatorLayout) */
public final class CoordinatorLayout {
    /** [Ljava/lang/Class; */
    public static Object[] CONSTRUCTOR_PARAMS;
    public static final int EVENT_NESTED_SCROLL = 1;
    public static final int EVENT_PRE_DRAW = 0;
    public static final int EVENT_VIEW_REMOVED = 2;
    public static final String TAG = "CoordinatorLayout";
    /** Ljava/util/Comparator; */
    public static Object TOP_SORTED_CHILDREN_COMPARATOR;
    public static final int TYPE_ON_INTERCEPT = 0;
    public static final int TYPE_ON_TOUCH = 1;
    public static String WIDGET_PACKAGE_NAME;
    /** Ljava/lang/ThreadLocal; */
    public static Object sConstructors;
    /** Landroidx/core/util/Pools$Pool; */
    public static Object sRectPool;
    /** Landroidx/core/view/OnApplyWindowInsetsListener; */
    public Object mApplyWindowInsetsListener;
    /** [I */
    public int[] mBehaviorConsumed;
    /** Landroid/view/View; */
    public Object mBehaviorTouchView;
    /** Landroidx/coordinatorlayout/widget/DirectedAcyclicGraph; */
    public Object mChildDag;
    /** Ljava/util/List; */
    public Object mDependencySortedChildren;
    public boolean mDisallowInterceptReset;
    public boolean mDrawStatusBarBackground;
    public boolean mIsAttachedToWindow;
    /** [I */
    public int[] mKeylines;
    /** Landroidx/core/view/WindowInsetsCompat; */
    public Object mLastInsets;
    public boolean mNeedsPreDrawListener;
    /** Landroidx/core/view/NestedScrollingParentHelper; */
    public Object mNestedScrollingParentHelper;
    /** Landroid/view/View; */
    public Object mNestedScrollingTarget;
    /** [I */
    public int[] mNestedScrollingV2ConsumedCompat;
    /** Landroid/view/ViewGroup$OnHierarchyChangeListener; */
    public Object mOnHierarchyChangeListener;
    /** Landroidx/coordinatorlayout/widget/CoordinatorLayout$OnPreDrawListener; */
    public Object mOnPreDrawListener;
    /** Landroid/graphics/Paint; */
    public Object mScrimPaint;
    /** Landroid/graphics/drawable/Drawable; */
    public Object mStatusBarBackground;
    /** Ljava/util/List; */
    public Object mTempDependenciesList;
    /** Ljava/util/List; */
    public Object mTempList1;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.androidx.coordinatorlayout.widget.CoordinatorLayout.class;
                    o0 = ((api.java.lang.Class) o0).getPackage();
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    o0 = ((api.java.lang.Package) o0).getName();
                    block = 3; continue;
                case 2:
                    i0 = 0;
                    o0 = null;
                case 3:
                    api.androidx.coordinatorlayout.widget.CoordinatorLayout.WIDGET_PACKAGE_NAME = o0;
                    o0 = api.androidx.coordinatorlayout.widget.CoordinatorLayout$ViewElevationComparator.$allocate();
                    ((api.androidx.coordinatorlayout.widget.CoordinatorLayout$ViewElevationComparator) o0).$init();
                    api.androidx.coordinatorlayout.widget.CoordinatorLayout.TOP_SORTED_CHILDREN_COMPARATOR = o0;
                    o0 = api.android.content.Context.class;
                    o1 = api.android.util.AttributeSet.class;
                    o0 = new api.java.lang.Class[] {(api.java.lang.Class) o0, (api.java.lang.Class) o1};
                    api.androidx.coordinatorlayout.widget.CoordinatorLayout.CONSTRUCTOR_PARAMS = o0;
                    o0 = api.java.lang.ThreadLocal.$allocate();
                    ((api.java.lang.ThreadLocal) o0).$init();
                    api.androidx.coordinatorlayout.widget.CoordinatorLayout.sConstructors = o0;
                    o0 = api.androidx.core.util.Pools$SynchronizedPool.$allocate();
                    i1 = 12;
                    ((api.androidx.core.util.Pools$SynchronizedPool) o0).$init(i1);
                    api.androidx.coordinatorlayout.widget.CoordinatorLayout.sRectPool = o0;
                    return;
            }
        }
    }

    /** <init>(Landroid/content/Context;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        ((api.androidx.coordinatorlayout.widget.CoordinatorLayout) self).$init(arg1, o0);
        return;
    }

    /** <init>(Landroid/content/Context;Landroid/util/AttributeSet;)V */
    public static void initialize$2(Object self, Object arg1, Object arg2) throws Throwable {
        int i0 = 0;
        i0 = api.androidx.coordinatorlayout.R$attr.coordinatorLayoutStyle;
        ((api.androidx.coordinatorlayout.widget.CoordinatorLayout) self).$init(arg1, arg2, i0);
        return;
    }

    /** <init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V */
    public static void initialize$3(Object self, Object arg1, Object arg2, int arg3) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, oA3 = null;
        int i0 = 0, i2 = 0, i3 = 0, i7 = 0, i8 = 0, iA1 = 0, iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.android.view.ViewGroup) self).$init(arg1, arg2, arg3);
                    o0 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o0).$init();
                    ((api.androidx.coordinatorlayout.widget.CoordinatorLayout) self).mDependencySortedChildren = o0;
                    o0 = api.androidx.coordinatorlayout.widget.DirectedAcyclicGraph.$allocate();
                    ((api.androidx.coordinatorlayout.widget.DirectedAcyclicGraph) o0).$init();
                    ((api.androidx.coordinatorlayout.widget.CoordinatorLayout) self).mChildDag = o0;
                    o0 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o0).$init();
                    ((api.androidx.coordinatorlayout.widget.CoordinatorLayout) self).mTempList1 = o0;
                    o0 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o0).$init();
                    ((api.androidx.coordinatorlayout.widget.CoordinatorLayout) self).mTempDependenciesList = o0;
                    i0 = 2;
                    o1 = new int[i0];
                    ((api.androidx.coordinatorlayout.widget.CoordinatorLayout) self).mBehaviorConsumed = o1;
                    o0 = new int[i0];
                    ((api.androidx.coordinatorlayout.widget.CoordinatorLayout) self).mNestedScrollingV2ConsumedCompat = o0;
                    o0 = api.androidx.core.view.NestedScrollingParentHelper.$allocate();
                    ((api.androidx.core.view.NestedScrollingParentHelper) o0).$init(self);
                    ((api.androidx.coordinatorlayout.widget.CoordinatorLayout) self).mNestedScrollingParentHelper = o0;
                    i0 = 0;
                    o0 = null;
                    if (arg3 != 0) { block = 2; continue; }
                case 1:
                    o1 = api.androidx.coordinatorlayout.R$styleable.CoordinatorLayout;
                    i2 = api.androidx.coordinatorlayout.R$style.Widget_Support_CoordinatorLayout;
                    o1 = ((api.android.content.Context) arg1).obtainStyledAttributes(arg2, o1, i0, i2);
                    block = 3; continue;
                case 2:
                    o1 = api.androidx.coordinatorlayout.R$styleable.CoordinatorLayout;
                    o1 = ((api.android.content.Context) arg1).obtainStyledAttributes(arg2, o1, arg3, i0);
                case 3:
                    i2 = api.android.os.Build$VERSION.SDK_INT;
                    i3 = 29;
                    if (i2 < i3) { block = 7; continue; }
                case 4:
                    if (arg3 != 0) { block = 6; continue; }
                case 5:
                    o4 = api.androidx.coordinatorlayout.R$styleable.CoordinatorLayout;
                    i7 = 0;
                    o7 = null;
                    i8 = api.androidx.coordinatorlayout.R$style.Widget_Support_CoordinatorLayout;
                    o2 = self;
                    o3 = arg1;
                    o5 = arg2;
                    o6 = o1;
                    api.androidx.coordinatorlayout.widget.a.a(o2, o3, o4, o5, o6, i7, i8);
                    block = 7; continue;
                case 6:
                    o4 = api.androidx.coordinatorlayout.R$styleable.CoordinatorLayout;
                    i8 = 0;
                    o8 = null;
                    o2 = self;
                    o3 = arg1;
                    o5 = arg2;
                    o6 = o1;
                    i7 = arg3;
                    api.androidx.coordinatorlayout.widget.a.a(o2, o3, o4, o5, o6, i7, i8);
                case 7:
                    iA2 = api.androidx.coordinatorlayout.R$styleable.CoordinatorLayout_keylines;
                    iA2 = ((api.android.content.res.TypedArray) o1).getResourceId(iA2, i0);
                    if (iA2 == 0) { block = 11; continue; }
                case 8:
                    arg1 = ((api.android.content.Context) arg1).getResources();
                    arg2 = ((api.android.content.res.Resources) arg1).getIntArray(iA2);
                    ((api.androidx.coordinatorlayout.widget.CoordinatorLayout) self).mKeylines = arg2;
                    arg1 = ((api.android.content.res.Resources) arg1).getDisplayMetrics();
                    iA1 = Float.floatToRawIntBits(((api.android.util.DisplayMetrics) arg1).density);
                    arg2 = ((api.androidx.coordinatorlayout.widget.CoordinatorLayout) self).mKeylines;
                    iA2 = java.lang.reflect.Array.getLength(arg2);
                case 9:
                    if (i0 >= iA2) { block = 11; continue; }
                case 10:
                    oA3 = ((api.androidx.coordinatorlayout.widget.CoordinatorLayout) self).mKeylines;
                    i2 = ((int[]) oA3)[i0];
                    i2 = Float.floatToRawIntBits((float) i2);
                    i2 = Float.floatToRawIntBits(Float.intBitsToFloat(i2) * Float.intBitsToFloat(iA1));
                    i2 = (int) Float.intBitsToFloat(i2);
                    ((int[]) oA3)[i0] = i2;
                    i0 = i0 + 1;
                    block = 9; continue;
                case 11:
                    iA1 = api.androidx.coordinatorlayout.R$styleable.CoordinatorLayout_statusBarBackground;
                    arg1 = ((api.android.content.res.TypedArray) o1).getDrawable(iA1);
                    ((api.androidx.coordinatorlayout.widget.CoordinatorLayout) self).mStatusBarBackground = arg1;
                    ((api.android.content.res.TypedArray) o1).recycle();
                    ((api.androidx.coordinatorlayout.widget.CoordinatorLayout) self).setupForInsets();
                    arg1 = api.androidx.coordinatorlayout.widget.CoordinatorLayout$HierarchyChangeListener.$allocate();
                    ((api.androidx.coordinatorlayout.widget.CoordinatorLayout$HierarchyChangeListener) arg1).$init(self);
                    ((api.android.view.ViewGroup) self).$parent$setOnHierarchyChangeListener(arg1);
                    iA1 = api.androidx.core.view.ViewCompat.getImportantForAccessibility(self);
                    if (iA1 != 0) { block = 13; continue; }
                case 12:
                    iA1 = 1;
                    api.androidx.core.view.ViewCompat.setImportantForAccessibility(self, iA1);
                case 13:
                    return;
            }
        }
    }

    /** acquireTempRect()Landroid/graphics/Rect; */
    public static Object acquireTempRect() throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.androidx.coordinatorlayout.widget.CoordinatorLayout.sRectPool;
                    o0 = ((api.androidx.core.util.Pools$Pool) o0).acquire();
                    o0 = bridge.Runtime.cast(o0, api.android.graphics.Rect.class);
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    o0 = api.android.graphics.Rect.$allocate();
                    ((api.android.graphics.Rect) o0).$init();
                case 2:
                    return o0;
            }
        }
    }

    /** clamp(III)I */
    public static int clamp(int arg1, int arg2, int arg3) throws Throwable {
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 >= arg2) { block = 2; continue; }
                case 1:
                    return arg2;
                case 2:
                    if (arg1 <= arg3) { block = 4; continue; }
                case 3:
                    return arg3;
                case 4:
                    return arg1;
            }
        }
    }

    /** constrainChildRect(Landroidx/coordinatorlayout/widget/CoordinatorLayout$LayoutParams;Landroid/graphics/Rect;II)V */
    public static void constrainChildRect(Object self, Object arg1, Object arg2, int arg3, int arg4) throws Throwable {
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, iA1 = 0;
        i0 = ((api.android.view.View) self).getWidth();
        i1 = ((api.android.view.View) self).getHeight();
        i2 = ((api.android.view.View) self).getPaddingLeft();
        i3 = ((api.android.view.ViewGroup$MarginLayoutParams) arg1).leftMargin;
        i2 = i2 + i3;
        i3 = ((api.android.graphics.Rect) arg2).left;
        i4 = ((api.android.view.View) self).getPaddingRight();
        i0 = i0 - i4;
        i0 = i0 - arg3;
        i4 = ((api.android.view.ViewGroup$MarginLayoutParams) arg1).rightMargin;
        i0 = i0 - i4;
        i0 = api.java.lang.Math.min(i3, i0);
        i0 = api.java.lang.Math.max(i2, i0);
        i2 = ((api.android.view.View) self).getPaddingTop();
        i3 = ((api.android.view.ViewGroup$MarginLayoutParams) arg1).topMargin;
        i2 = i2 + i3;
        i3 = ((api.android.graphics.Rect) arg2).top;
        i4 = ((api.android.view.View) self).getPaddingBottom();
        i1 = i1 - i4;
        i1 = i1 - arg4;
        iA1 = ((api.android.view.ViewGroup$MarginLayoutParams) arg1).bottomMargin;
        i1 = i1 - iA1;
        iA1 = api.java.lang.Math.min(i3, i1);
        iA1 = api.java.lang.Math.max(i2, iA1);
        arg3 = arg3 + i0;
        arg4 = arg4 + iA1;
        ((api.android.graphics.Rect) arg2).set(i0, iA1, arg3, arg4);
        return;
    }

    /** dispatchApplyWindowInsetsToBehaviors(Landroidx/core/view/WindowInsetsCompat;)Landroidx/core/view/WindowInsetsCompat; */
    public static Object dispatchApplyWindowInsetsToBehaviors(Object self, Object arg1) throws Throwable {
        Object o1 = null, o2 = null, o3 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.androidx.core.view.WindowInsetsCompat) arg1).isConsumed();
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    return arg1;
                case 2:
                    i0 = ((api.android.view.ViewGroup) self).getChildCount();
                    i1 = 0;
                    o1 = null;
                case 3:
                    if (i1 >= i0) { block = 9; continue; }
                case 4:
                    o2 = ((api.android.view.ViewGroup) self).getChildAt(i1);
                    i3 = api.androidx.core.view.ViewCompat.getFitsSystemWindows(o2);
                    if (i3 == 0) { block = 8; continue; }
                case 5:
                    o3 = ((api.android.view.View) o2).getLayoutParams();
                    o3 = bridge.Runtime.cast(o3, api.androidx.coordinatorlayout.widget.CoordinatorLayout$LayoutParams.class);
                    o3 = ((api.androidx.coordinatorlayout.widget.CoordinatorLayout$LayoutParams) o3).getBehavior();
                    if (o3 == null) { block = 8; continue; }
                case 6:
                    arg1 = ((api.androidx.coordinatorlayout.widget.CoordinatorLayout$Behavior) o3).onApplyWindowInsets(self, o2, arg1);
                    i2 = ((api.androidx.core.view.WindowInsetsCompat) arg1).isConsumed();
                    if (i2 == 0) { block = 8; continue; }
                case 7:
                    block = 9; continue;
                case 8:
                    i1 = i1 + 1;
                    block = 3; continue;
                case 9:
                    return arg1;
            }
        }
    }

    /** getDesiredAnchoredChildRectWithoutConstraints(Landroid/view/View;ILandroid/graphics/Rect;Landroid/graphics/Rect;Landroidx/coordinatorlayout/widget/CoordinatorLayout$LayoutParams;II)V */
    public static void getDesiredAnchoredChildRectWithoutConstraints(Object self, Object arg1, int arg2, Object arg3, Object arg4, Object arg5, int arg6, int arg7) throws Throwable {
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, iA1 = 0, iA3 = 0, iA5 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    iA1 = ((api.androidx.coordinatorlayout.widget.CoordinatorLayout$LayoutParams) arg5).gravity;
                    iA1 = api.androidx.coordinatorlayout.widget.CoordinatorLayout.resolveAnchoredChildGravity(iA1);
                    iA1 = api.androidx.core.view.GravityCompat.getAbsoluteGravity(iA1, arg2);
                    iA5 = ((api.androidx.coordinatorlayout.widget.CoordinatorLayout$LayoutParams) arg5).anchorGravity;
                    iA5 = api.androidx.coordinatorlayout.widget.CoordinatorLayout.resolveGravity(iA5);
                    arg2 = api.androidx.core.view.GravityCompat.getAbsoluteGravity(iA5, arg2);
                    iA5 = iA1 & 7;
                    iA1 = iA1 & 112;
                    i0 = arg2 & 7;
                    arg2 = arg2 & 112;
                    i1 = 5;
                    i2 = 1;
                    if (i0 == i2) { block = 4; continue; }
                case 1:
                    if (i0 == i1) { block = 3; continue; }
                case 2:
                    i0 = ((api.android.graphics.Rect) arg3).left;
                    block = 5; continue;
                case 3:
                    i0 = ((api.android.graphics.Rect) arg3).right;
                    block = 5; continue;
                case 4:
                    i0 = ((api.android.graphics.Rect) arg3).left;
                    i3 = ((api.android.graphics.Rect) arg3).width();
                    i3 = i3 / 2;
                    i0 = i0 + i3;
                case 5:
                    i3 = 80;
                    i4 = 16;
                    if (arg2 == i4) { block = 9; continue; }
                case 6:
                    if (arg2 == i3) { block = 8; continue; }
                case 7:
                    arg2 = ((api.android.graphics.Rect) arg3).top;
                    block = 10; continue;
                case 8:
                    arg2 = ((api.android.graphics.Rect) arg3).bottom;
                    block = 10; continue;
                case 9:
                    arg2 = ((api.android.graphics.Rect) arg3).top;
                    iA3 = ((api.android.graphics.Rect) arg3).height();
                    iA3 = iA3 / 2;
                    arg2 = arg2 + iA3;
                case 10:
                    if (iA5 == i2) { block = 13; continue; }
                case 11:
                    if (iA5 == i1) { block = 14; continue; }
                case 12:
                    i0 = i0 - arg6;
                    block = 14; continue;
                case 13:
                    iA3 = arg6 / 2;
                    i0 = i0 - iA3;
                case 14:
                    if (iA1 == i4) { block = 17; continue; }
                case 15:
                    if (iA1 == i3) { block = 18; continue; }
                case 16:
                    arg2 = arg2 - arg7;
                    block = 18; continue;
                case 17:
                    iA1 = arg7 / 2;
                    arg2 = arg2 - iA1;
                case 18:
                    arg6 = arg6 + i0;
                    arg7 = arg7 + arg2;
                    ((api.android.graphics.Rect) arg4).set(i0, arg2, arg6, arg7);
                    return;
            }
        }
    }

    /** getKeyline(I)I */
    public static int getKeyline(Object self, int arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, oA1 = null;
        int i1 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.coordinatorlayout.widget.CoordinatorLayout) self).mKeylines;
                    i1 = 0;
                    o1 = null;
                    o2 = "CoordinatorLayout";
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    o0 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o0).$init();
                    o3 = "No keylines defined for ";
                    ((api.java.lang.StringBuilder) o0).append(o3);
                    ((api.java.lang.StringBuilder) o0).append$2(self);
                    o3 = " - attempted index lookup ";
                    ((api.java.lang.StringBuilder) o0).append(o3);
                    ((api.java.lang.StringBuilder) o0).append(arg1);
                    oA1 = ((api.java.lang.StringBuilder) o0).$toString();
                    api.io.sentry.android.core.SentryLogcatAdapter.d(o2, oA1);
                    return i1;
                case 2:
                    if (arg1 < 0) { block = 6; continue; }
                case 3:
                    i3 = java.lang.reflect.Array.getLength(o0);
                    if (arg1 < i3) { block = 5; continue; }
                case 4:
                    block = 6; continue;
                case 5:
                    arg1 = ((int[]) o0)[arg1];
                    return arg1;
                case 6:
                    o0 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o0).$init();
                    o3 = "Keyline index ";
                    ((api.java.lang.StringBuilder) o0).append(o3);
                    ((api.java.lang.StringBuilder) o0).append(arg1);
                    oA1 = " out of range for ";
                    ((api.java.lang.StringBuilder) o0).append(oA1);
                    ((api.java.lang.StringBuilder) o0).append$2(self);
                    oA1 = ((api.java.lang.StringBuilder) o0).$toString();
                    api.io.sentry.android.core.SentryLogcatAdapter.d(o2, oA1);
                    return i1;
            }
        }
    }

    /** getTopSortedChildren(Ljava/util/List;)V */
    public static void getTopSortedChildren(Object self, Object arg1) throws Throwable {
        Object o0 = null, o3 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.java.util.List) arg1).clear();
                    i0 = ((api.android.view.ViewGroup) self).isChildrenDrawingOrderEnabled();
                    i1 = ((api.android.view.ViewGroup) self).getChildCount();
                    i2 = i1 + -1;
                case 1:
                    if (i2 < 0) { block = 6; continue; }
                case 2:
                    if (i0 == 0) { block = 4; continue; }
                case 3:
                    i3 = ((api.android.view.ViewGroup) self).getChildDrawingOrder(i1, i2);
                    block = 5; continue;
                case 4:
                    i3 = i2;
                case 5:
                    o3 = ((api.android.view.ViewGroup) self).getChildAt(i3);
                    ((api.java.util.List) arg1).add(o3);
                    i2 = i2 + -1;
                    block = 1; continue;
                case 6:
                    o0 = api.androidx.coordinatorlayout.widget.CoordinatorLayout.TOP_SORTED_CHILDREN_COMPARATOR;
                    if (o0 == null) { block = 8; continue; }
                case 7:
                    api.java.util.Collections.sort(arg1, o0);
                case 8:
                    return;
            }
        }
    }

    /** hasDependencies(Landroid/view/View;)Z */
    public static int hasDependencies(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int iA1 = 0;
        o0 = ((api.androidx.coordinatorlayout.widget.CoordinatorLayout) self).mChildDag;
        iA1 = ((api.androidx.coordinatorlayout.widget.DirectedAcyclicGraph) o0).hasOutgoingEdges(arg1);
        return iA1;
    }

    /** layoutChild(Landroid/view/View;I)V */
    public static void layoutChild(Object self, Object arg1, int arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o4 = null, o5 = null, o7 = null, o8 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.android.view.View) arg1).getLayoutParams();
                    o0 = bridge.Runtime.cast(o0, api.androidx.coordinatorlayout.widget.CoordinatorLayout$LayoutParams.class);
                    o7 = api.androidx.coordinatorlayout.widget.CoordinatorLayout.acquireTempRect();
                    i1 = ((api.android.view.View) self).getPaddingLeft();
                    i2 = ((api.android.view.ViewGroup$MarginLayoutParams) o0).leftMargin;
                    i1 = i1 + i2;
                    i2 = ((api.android.view.View) self).getPaddingTop();
                    i3 = ((api.android.view.ViewGroup$MarginLayoutParams) o0).topMargin;
                    i2 = i2 + i3;
                    i3 = ((api.android.view.View) self).getWidth();
                    i4 = ((api.android.view.View) self).getPaddingRight();
                    i3 = i3 - i4;
                    i4 = ((api.android.view.ViewGroup$MarginLayoutParams) o0).rightMargin;
                    i3 = i3 - i4;
                    i4 = ((api.android.view.View) self).getHeight();
                    i5 = ((api.android.view.View) self).getPaddingBottom();
                    i4 = i4 - i5;
                    i5 = ((api.android.view.ViewGroup$MarginLayoutParams) o0).bottomMargin;
                    i4 = i4 - i5;
                    ((api.android.graphics.Rect) o7).set(i1, i2, i3, i4);
                    o1 = ((api.androidx.coordinatorlayout.widget.CoordinatorLayout) self).mLastInsets;
                    if (o1 == null) { block = 4; continue; }
                case 1:
                    i1 = api.androidx.core.view.ViewCompat.getFitsSystemWindows(self);
                    if (i1 == 0) { block = 4; continue; }
                case 2:
                    i1 = api.androidx.core.view.ViewCompat.getFitsSystemWindows(arg1);
                    if (i1 != 0) { block = 4; continue; }
                case 3:
                    i1 = ((api.android.graphics.Rect) o7).left;
                    o2 = ((api.androidx.coordinatorlayout.widget.CoordinatorLayout) self).mLastInsets;
                    i2 = ((api.androidx.core.view.WindowInsetsCompat) o2).getSystemWindowInsetLeft();
                    i1 = i1 + i2;
                    ((api.android.graphics.Rect) o7).left = i1;
                    i1 = ((api.android.graphics.Rect) o7).top;
                    o2 = ((api.androidx.coordinatorlayout.widget.CoordinatorLayout) self).mLastInsets;
                    i2 = ((api.androidx.core.view.WindowInsetsCompat) o2).getSystemWindowInsetTop();
                    i1 = i1 + i2;
                    ((api.android.graphics.Rect) o7).top = i1;
                    i1 = ((api.android.graphics.Rect) o7).right;
                    o2 = ((api.androidx.coordinatorlayout.widget.CoordinatorLayout) self).mLastInsets;
                    i2 = ((api.androidx.core.view.WindowInsetsCompat) o2).getSystemWindowInsetRight();
                    i1 = i1 - i2;
                    ((api.android.graphics.Rect) o7).right = i1;
                    i1 = ((api.android.graphics.Rect) o7).bottom;
                    o2 = ((api.androidx.coordinatorlayout.widget.CoordinatorLayout) self).mLastInsets;
                    i2 = ((api.androidx.core.view.WindowInsetsCompat) o2).getSystemWindowInsetBottom();
                    i1 = i1 - i2;
                    ((api.android.graphics.Rect) o7).bottom = i1;
                case 4:
                    o8 = api.androidx.coordinatorlayout.widget.CoordinatorLayout.acquireTempRect();
                    i0 = ((api.androidx.coordinatorlayout.widget.CoordinatorLayout$LayoutParams) o0).gravity;
                    i1 = api.androidx.coordinatorlayout.widget.CoordinatorLayout.resolveGravity(i0);
                    i2 = ((api.android.view.View) arg1).getMeasuredWidth();
                    i3 = ((api.android.view.View) arg1).getMeasuredHeight();
                    o4 = o7;
                    o5 = o8;
                    i6 = arg2;
                    api.androidx.core.view.GravityCompat.apply(i1, i2, i3, o4, o5, i6);
                    arg2 = ((api.android.graphics.Rect) o8).left;
                    i0 = ((api.android.graphics.Rect) o8).top;
                    i1 = ((api.android.graphics.Rect) o8).right;
                    i2 = ((api.android.graphics.Rect) o8).bottom;
                    ((api.android.view.View) arg1).layout(arg2, i0, i1, i2);
                    api.androidx.coordinatorlayout.widget.CoordinatorLayout.releaseTempRect(o7);
                    api.androidx.coordinatorlayout.widget.CoordinatorLayout.releaseTempRect(o8);
                    return;
            }
        }
    }

    /** layoutChildWithAnchor(Landroid/view/View;Landroid/view/View;I)V */
    public static void layoutChildWithAnchor(Object self, Object arg1, Object arg2, int arg3) throws Throwable {
        Object o0 = null, o1 = null;
        int i2 = 0, i3 = 0, iA2 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.androidx.coordinatorlayout.widget.CoordinatorLayout.acquireTempRect();
                    o1 = api.androidx.coordinatorlayout.widget.CoordinatorLayout.acquireTempRect();
                case 1:
                    try {
                        ((api.androidx.coordinatorlayout.widget.CoordinatorLayout) self).getDescendantRect(arg2, o0);
                        ((api.androidx.coordinatorlayout.widget.CoordinatorLayout) self).getDesiredAnchoredChildRect(arg1, arg3, o0, o1);
                        iA2 = ((api.android.graphics.Rect) o1).left;
                        arg3 = ((api.android.graphics.Rect) o1).top;
                        i2 = ((api.android.graphics.Rect) o1).right;
                        i3 = ((api.android.graphics.Rect) o1).bottom;
                        ((api.android.view.View) arg1).layout(iA2, arg3, i2, i3);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 2:
                    api.androidx.coordinatorlayout.widget.CoordinatorLayout.releaseTempRect(o0);
                    api.androidx.coordinatorlayout.widget.CoordinatorLayout.releaseTempRect(o1);
                    return;
                case 3:
                    arg1 = caughtError;
                    api.androidx.coordinatorlayout.widget.CoordinatorLayout.releaseTempRect(o0);
                    api.androidx.coordinatorlayout.widget.CoordinatorLayout.releaseTempRect(o1);
                    throw (Throwable) arg1;
            }
        }
    }

    /** layoutChildWithKeyline(Landroid/view/View;II)V */
    public static void layoutChildWithKeyline(Object self, Object arg1, int arg2, int arg3) throws Throwable {
        Object o0 = null, oA3 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.android.view.View) arg1).getLayoutParams();
                    o0 = bridge.Runtime.cast(o0, api.androidx.coordinatorlayout.widget.CoordinatorLayout$LayoutParams.class);
                    i1 = ((api.androidx.coordinatorlayout.widget.CoordinatorLayout$LayoutParams) o0).gravity;
                    i1 = api.androidx.coordinatorlayout.widget.CoordinatorLayout.resolveKeylineGravity(i1);
                    i1 = api.androidx.core.view.GravityCompat.getAbsoluteGravity(i1, arg3);
                    i2 = i1 & 7;
                    i1 = i1 & 112;
                    i3 = ((api.android.view.View) self).getWidth();
                    i4 = ((api.android.view.View) self).getHeight();
                    i5 = ((api.android.view.View) arg1).getMeasuredWidth();
                    i6 = ((api.android.view.View) arg1).getMeasuredHeight();
                    i7 = 1;
                    if (arg3 != i7) { block = 2; continue; }
                case 1:
                    arg2 = i3 - arg2;
                case 2:
                    arg2 = ((api.androidx.coordinatorlayout.widget.CoordinatorLayout) self).getKeyline(arg2);
                    arg2 = arg2 - i5;
                    if (i2 == i7) { block = 6; continue; }
                case 3:
                    arg3 = 5;
                    if (i2 == arg3) { block = 5; continue; }
                case 4:
                    block = 7; continue;
                case 5:
                    arg2 = arg2 + i5;
                    block = 7; continue;
                case 6:
                    arg3 = i5 / 2;
                    arg2 = arg2 + arg3;
                case 7:
                    arg3 = 16;
                    if (i1 == arg3) { block = 11; continue; }
                case 8:
                    arg3 = 80;
                    if (i1 == arg3) { block = 10; continue; }
                case 9:
                    arg3 = 0;
                    oA3 = null;
                    block = 12; continue;
                case 10:
                    arg3 = i6;
                    block = 12; continue;
                case 11:
                    arg3 = i6 / 2;
                case 12:
                    i1 = ((api.android.view.View) self).getPaddingLeft();
                    i2 = ((api.android.view.ViewGroup$MarginLayoutParams) o0).leftMargin;
                    i1 = i1 + i2;
                    i2 = ((api.android.view.View) self).getPaddingRight();
                    i3 = i3 - i2;
                    i3 = i3 - i5;
                    i2 = ((api.android.view.ViewGroup$MarginLayoutParams) o0).rightMargin;
                    i3 = i3 - i2;
                    arg2 = api.java.lang.Math.min(arg2, i3);
                    arg2 = api.java.lang.Math.max(i1, arg2);
                    i1 = ((api.android.view.View) self).getPaddingTop();
                    i2 = ((api.android.view.ViewGroup$MarginLayoutParams) o0).topMargin;
                    i1 = i1 + i2;
                    i2 = ((api.android.view.View) self).getPaddingBottom();
                    i4 = i4 - i2;
                    i4 = i4 - i6;
                    i0 = ((api.android.view.ViewGroup$MarginLayoutParams) o0).bottomMargin;
                    i4 = i4 - i0;
                    arg3 = api.java.lang.Math.min(arg3, i4);
                    arg3 = api.java.lang.Math.max(i1, arg3);
                    i5 = i5 + arg2;
                    i6 = i6 + arg3;
                    ((api.android.view.View) arg1).layout(arg2, arg3, i5, i6);
                    return;
            }
        }
    }

    /** offsetChildByInset(Landroid/view/View;Landroid/graphics/Rect;I)V */
    public static void offsetChildByInset(Object self, Object arg1, Object arg2, int arg3) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o5 = null, oA3 = null;
        int i0 = 0, i1 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0, iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = api.androidx.core.view.ViewCompat.isLaidOut(arg1);
                    if (i0 != 0) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    i0 = ((api.android.view.View) arg1).getWidth();
                    if (i0 <= 0) { block = 32; continue; }
                case 3:
                    i0 = ((api.android.view.View) arg1).getHeight();
                    if (i0 > 0) { block = 5; continue; }
                case 4:
                    block = 32; continue;
                case 5:
                    o0 = ((api.android.view.View) arg1).getLayoutParams();
                    o0 = bridge.Runtime.cast(o0, api.androidx.coordinatorlayout.widget.CoordinatorLayout$LayoutParams.class);
                    o1 = ((api.androidx.coordinatorlayout.widget.CoordinatorLayout$LayoutParams) o0).getBehavior();
                    o2 = api.androidx.coordinatorlayout.widget.CoordinatorLayout.acquireTempRect();
                    o3 = api.androidx.coordinatorlayout.widget.CoordinatorLayout.acquireTempRect();
                    i4 = ((api.android.view.View) arg1).getLeft();
                    i5 = ((api.android.view.View) arg1).getTop();
                    i6 = ((api.android.view.View) arg1).getRight();
                    i7 = ((api.android.view.View) arg1).getBottom();
                    ((api.android.graphics.Rect) o3).set(i4, i5, i6, i7);
                    if (o1 == null) { block = 10; continue; }
                case 6:
                    i1 = ((api.androidx.coordinatorlayout.widget.CoordinatorLayout$Behavior) o1).getInsetDodgeRect(self, arg1, o2);
                    if (i1 == 0) { block = 10; continue; }
                case 7:
                    i1 = ((api.android.graphics.Rect) o3).contains(o2);
                    if (i1 == 0) { block = 9; continue; }
                case 8:
                    block = 11; continue;
                case 9:
                    arg1 = api.java.lang.IllegalArgumentException.$allocate();
                    arg2 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) arg2).$init();
                    oA3 = "Rect should be within the child\'s bounds. Rect:";
                    ((api.java.lang.StringBuilder) arg2).append(oA3);
                    oA3 = ((api.android.graphics.Rect) o2).toShortString();
                    ((api.java.lang.StringBuilder) arg2).append(oA3);
                    oA3 = " | Bounds:";
                    ((api.java.lang.StringBuilder) arg2).append(oA3);
                    oA3 = ((api.android.graphics.Rect) o3).toShortString();
                    ((api.java.lang.StringBuilder) arg2).append(oA3);
                    arg2 = ((api.java.lang.StringBuilder) arg2).$toString();
                    ((api.java.lang.IllegalArgumentException) arg1).$init(arg2);
                    throw (Throwable) arg1;
                case 10:
                    ((api.android.graphics.Rect) o2).set(o3);
                case 11:
                    api.androidx.coordinatorlayout.widget.CoordinatorLayout.releaseTempRect(o3);
                    i1 = ((api.android.graphics.Rect) o2).isEmpty();
                    if (i1 == 0) { block = 13; continue; }
                case 12:
                    api.androidx.coordinatorlayout.widget.CoordinatorLayout.releaseTempRect(o2);
                    return;
                case 13:
                    i1 = ((api.androidx.coordinatorlayout.widget.CoordinatorLayout$LayoutParams) o0).dodgeInsetEdges;
                    arg3 = api.androidx.core.view.GravityCompat.getAbsoluteGravity(i1, arg3);
                    i1 = arg3 & 48;
                    i3 = 1;
                    i4 = 48;
                    i5 = 0;
                    o5 = null;
                    if (i1 != i4) { block = 16; continue; }
                case 14:
                    i1 = ((api.android.graphics.Rect) o2).top;
                    i4 = ((api.android.view.ViewGroup$MarginLayoutParams) o0).topMargin;
                    i1 = i1 - i4;
                    i4 = ((api.androidx.coordinatorlayout.widget.CoordinatorLayout$LayoutParams) o0).mInsetOffsetY;
                    i1 = i1 - i4;
                    i4 = ((api.android.graphics.Rect) arg2).top;
                    if (i1 >= i4) { block = 16; continue; }
                case 15:
                    i4 = i4 - i1;
                    ((api.androidx.coordinatorlayout.widget.CoordinatorLayout) self).setInsetOffsetY(arg1, i4);
                    i1 = i3;
                    block = 17; continue;
                case 16:
                    i1 = i5;
                case 17:
                    i4 = arg3 & 80;
                    i6 = 80;
                    if (i4 != i6) { block = 20; continue; }
                case 18:
                    i4 = ((api.android.view.View) self).getHeight();
                    i6 = ((api.android.graphics.Rect) o2).bottom;
                    i4 = i4 - i6;
                    i6 = ((api.android.view.ViewGroup$MarginLayoutParams) o0).bottomMargin;
                    i4 = i4 - i6;
                    i6 = ((api.androidx.coordinatorlayout.widget.CoordinatorLayout$LayoutParams) o0).mInsetOffsetY;
                    i4 = i4 + i6;
                    i6 = ((api.android.graphics.Rect) arg2).bottom;
                    if (i4 >= i6) { block = 20; continue; }
                case 19:
                    i4 = i4 - i6;
                    ((api.androidx.coordinatorlayout.widget.CoordinatorLayout) self).setInsetOffsetY(arg1, i4);
                    block = 22; continue;
                case 20:
                    if (i1 != 0) { block = 22; continue; }
                case 21:
                    ((api.androidx.coordinatorlayout.widget.CoordinatorLayout) self).setInsetOffsetY(arg1, i5);
                case 22:
                    i1 = arg3 & 3;
                    i4 = 3;
                    if (i1 != i4) { block = 25; continue; }
                case 23:
                    i1 = ((api.android.graphics.Rect) o2).left;
                    i4 = ((api.android.view.ViewGroup$MarginLayoutParams) o0).leftMargin;
                    i1 = i1 - i4;
                    i4 = ((api.androidx.coordinatorlayout.widget.CoordinatorLayout$LayoutParams) o0).mInsetOffsetX;
                    i1 = i1 - i4;
                    i4 = ((api.android.graphics.Rect) arg2).left;
                    if (i1 >= i4) { block = 25; continue; }
                case 24:
                    i4 = i4 - i1;
                    ((api.androidx.coordinatorlayout.widget.CoordinatorLayout) self).setInsetOffsetX(arg1, i4);
                    block = 26; continue;
                case 25:
                    i3 = i5;
                case 26:
                    i1 = 5;
                    arg3 = arg3 & i1;
                    if (arg3 != i1) { block = 29; continue; }
                case 27:
                    arg3 = ((api.android.view.View) self).getWidth();
                    i1 = ((api.android.graphics.Rect) o2).right;
                    arg3 = arg3 - i1;
                    i1 = ((api.android.view.ViewGroup$MarginLayoutParams) o0).rightMargin;
                    arg3 = arg3 - i1;
                    i0 = ((api.androidx.coordinatorlayout.widget.CoordinatorLayout$LayoutParams) o0).mInsetOffsetX;
                    arg3 = arg3 + i0;
                    iA2 = ((api.android.graphics.Rect) arg2).right;
                    if (arg3 >= iA2) { block = 29; continue; }
                case 28:
                    arg3 = arg3 - iA2;
                    ((api.androidx.coordinatorlayout.widget.CoordinatorLayout) self).setInsetOffsetX(arg1, arg3);
                    block = 31; continue;
                case 29:
                    if (i3 != 0) { block = 31; continue; }
                case 30:
                    ((api.androidx.coordinatorlayout.widget.CoordinatorLayout) self).setInsetOffsetX(arg1, i5);
                case 31:
                    api.androidx.coordinatorlayout.widget.CoordinatorLayout.releaseTempRect(o2);
                case 32:
                    return;
            }
        }
    }

    /** parseBehavior(Landroid/content/Context;Landroid/util/AttributeSet;Ljava/lang/String;)Landroidx/coordinatorlayout/widget/CoordinatorLayout$Behavior; */
    public static Object parseBehavior(Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0, i2 = 0, iA0 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = api.android.text.TextUtils.isEmpty(arg3);
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    iA0 = 0;
                    arg1 = null;
                    return arg1;
                case 2:
                    o0 = ".";
                    i0 = ((api.java.lang.String) arg3).startsWith(o0);
                    if (i0 == 0) { block = 4; continue; }
                case 3:
                    o0 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o0).$init();
                    o1 = ((api.android.content.Context) arg1).getPackageName();
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    ((api.java.lang.StringBuilder) o0).append(arg3);
                    arg3 = ((api.java.lang.StringBuilder) o0).$toString();
                    block = 8; continue;
                case 4:
                    i0 = 46;
                    i1 = ((api.java.lang.String) arg3).indexOf(i0);
                    if (i1 < 0) { block = 6; continue; }
                case 5:
                    block = 8; continue;
                case 6:
                    o1 = api.androidx.coordinatorlayout.widget.CoordinatorLayout.WIDGET_PACKAGE_NAME;
                    i2 = api.android.text.TextUtils.isEmpty(o1);
                    if (i2 != 0) { block = 8; continue; }
                case 7:
                    o2 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o2).$init();
                    ((api.java.lang.StringBuilder) o2).append(o1);
                    ((api.java.lang.StringBuilder) o2).append$2(i0);
                    ((api.java.lang.StringBuilder) o2).append(arg3);
                    arg3 = ((api.java.lang.StringBuilder) o2).$toString();
                case 8:
                    try {
                        o0 = api.androidx.coordinatorlayout.widget.CoordinatorLayout.sConstructors;
                        o1 = ((api.java.lang.ThreadLocal) o0).get();
                        o1 = bridge.Runtime.cast(o1, api.java.util.Map.class);
                        if (o1 != null) { block = 11; continue; }
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 10; continue;
                    }
                case 9:
                    try {
                        o1 = api.java.util.HashMap.$allocate();
                        ((api.java.util.HashMap) o1).$init();
                        ((api.java.lang.ThreadLocal) o0).set(o1);
                        block = 11; continue;
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 10; continue;
                    }
                case 10:
                    try {
                        arg1 = caughtError;
                        block = 15; continue;
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 10; continue;
                    }
                case 11:
                    try {
                        o0 = ((api.java.util.Map) o1).get(arg3);
                        o0 = bridge.Runtime.cast(o0, api.java.lang.reflect.Constructor.class);
                        if (o0 != null) { block = 13; continue; }
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 10; continue;
                    }
                case 12:
                    try {
                        o0 = ((api.android.content.Context) arg1).getClassLoader();
                        i2 = 0;
                        o2 = null;
                        o0 = api.java.lang.Class.forName(arg3, i2, o0);
                        o2 = api.androidx.coordinatorlayout.widget.CoordinatorLayout.CONSTRUCTOR_PARAMS;
                        o0 = ((api.java.lang.Class) o0).getConstructor(o2);
                        i2 = 1;
                        ((api.java.lang.reflect.AccessibleObject) o0).setAccessible(i2);
                        ((api.java.util.Map) o1).put(arg3, o0);
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 10; continue;
                    }
                case 13:
                    try {
                        arg1 = new api.java.lang.Object[] {(api.java.lang.Object) arg1, (api.java.lang.Object) arg2};
                        arg1 = ((api.java.lang.reflect.Constructor) o0).newInstance(arg1);
                        arg1 = bridge.Runtime.cast(arg1, api.androidx.coordinatorlayout.widget.CoordinatorLayout$Behavior.class);
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 10; continue;
                    }
                case 14:
                    return arg1;
                case 15:
                    arg2 = api.java.lang.RuntimeException.$allocate();
                    o0 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o0).$init();
                    o1 = "Could not inflate Behavior subclass ";
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    ((api.java.lang.StringBuilder) o0).append(arg3);
                    arg3 = ((api.java.lang.StringBuilder) o0).$toString();
                    ((api.java.lang.RuntimeException) arg2).$init(arg3, arg1);
                    throw (Throwable) arg2;
            }
        }
    }

    /** performIntercept(Landroid/view/MotionEvent;I)Z */
    public static int performIntercept(Object self, Object arg1, int arg2) throws Throwable {
        Object o0 = null, o1 = null, o4 = null, o6 = null, o7 = null, o11 = null, o12 = null, o13 = null, o20 = null, o21 = null, o22 = null;
        int i2 = 0, i3 = 0, i5 = 0, i6 = 0, i7 = 0, i8 = 0, i9 = 0, i10 = 0, i11 = 0, i14 = 0, i19 = 0, i20 = 0, i21 = 0, i22 = 0;
        long l15 = 0L, l17 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = self;
                    o1 = arg1;
                    i2 = arg2;
                    i3 = ((api.android.view.MotionEvent) arg1).getActionMasked();
                    o4 = ((api.androidx.coordinatorlayout.widget.CoordinatorLayout) o0).mTempList1;
                    ((api.androidx.coordinatorlayout.widget.CoordinatorLayout) o0).getTopSortedChildren(o4);
                    i5 = ((api.java.util.List) o4).size();
                    i6 = 0;
                    o6 = null;
                    i7 = 0;
                    o7 = null;
                    i8 = i6;
                    i9 = i8;
                    i10 = i9;
                case 1:
                    if (i8 >= i5) { block = 30; continue; }
                case 2:
                    o11 = ((api.java.util.List) o4).get(i8);
                    o11 = bridge.Runtime.cast(o11, api.android.view.View.class);
                    o12 = ((api.android.view.View) o11).getLayoutParams();
                    o12 = bridge.Runtime.cast(o12, api.androidx.coordinatorlayout.widget.CoordinatorLayout$LayoutParams.class);
                    o13 = ((api.androidx.coordinatorlayout.widget.CoordinatorLayout$LayoutParams) o12).getBehavior();
                    i14 = 1;
                    if (i9 != 0) { block = 4; continue; }
                case 3:
                    if (i10 == 0) { block = 13; continue; }
                case 4:
                    if (i3 == 0) { block = 13; continue; }
                case 5:
                    if (o13 == null) { block = 29; continue; }
                case 6:
                    if (o7 != null) { block = 8; continue; }
                case 7:
                    l17 = api.android.os.SystemClock.uptimeMillis();
                    i21 = 0;
                    o21 = null;
                    i22 = 0;
                    o22 = null;
                    i19 = 3;
                    i20 = 0;
                    o20 = null;
                    l15 = l17;
                    o7 = api.android.view.MotionEvent.obtain(l15, l17, i19, Float.intBitsToFloat(i20), Float.intBitsToFloat(i21), i22);
                case 8:
                    if (i2 == 0) { block = 12; continue; }
                case 9:
                    if (i2 == i14) { block = 11; continue; }
                case 10:
                    block = 29; continue;
                case 11:
                    ((api.androidx.coordinatorlayout.widget.CoordinatorLayout$Behavior) o13).onTouchEvent(o0, o11, o7);
                    block = 29; continue;
                case 12:
                    ((api.androidx.coordinatorlayout.widget.CoordinatorLayout$Behavior) o13).onInterceptTouchEvent(o0, o11, o7);
                    block = 29; continue;
                case 13:
                    if (i9 != 0) { block = 22; continue; }
                case 14:
                    if (o13 == null) { block = 22; continue; }
                case 15:
                    if (i2 == 0) { block = 19; continue; }
                case 16:
                    if (i2 == i14) { block = 18; continue; }
                case 17:
                    block = 20; continue;
                case 18:
                    i9 = ((api.androidx.coordinatorlayout.widget.CoordinatorLayout$Behavior) o13).onTouchEvent(o0, o11, o1);
                    block = 20; continue;
                case 19:
                    i9 = ((api.androidx.coordinatorlayout.widget.CoordinatorLayout$Behavior) o13).onInterceptTouchEvent(o0, o11, o1);
                case 20:
                    if (i9 == 0) { block = 22; continue; }
                case 21:
                    ((api.androidx.coordinatorlayout.widget.CoordinatorLayout) o0).mBehaviorTouchView = o11;
                case 22:
                    i10 = ((api.androidx.coordinatorlayout.widget.CoordinatorLayout$LayoutParams) o12).didBlockInteraction();
                    i11 = ((api.androidx.coordinatorlayout.widget.CoordinatorLayout$LayoutParams) o12).isBlockingInteractionBelow(o0, o11);
                    if (i11 == 0) { block = 25; continue; }
                case 23:
                    if (i10 != 0) { block = 25; continue; }
                case 24:
                    i10 = i14;
                    block = 26; continue;
                case 25:
                    i10 = i6;
                case 26:
                    if (i11 == 0) { block = 29; continue; }
                case 27:
                    if (i10 != 0) { block = 29; continue; }
                case 28:
                    block = 30; continue;
                case 29:
                    i8 = i8 + 1;
                    block = 1; continue;
                case 30:
                    ((api.java.util.List) o4).clear();
                    return i9;
            }
        }
    }

    /** prepareChildren()V */
    public static void prepareChildren(Object self) throws Throwable {
        Object o0 = null, o1 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null;
        int i0 = 0, i1 = 0, i2 = 0, i5 = 0, i7 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.coordinatorlayout.widget.CoordinatorLayout) self).mDependencySortedChildren;
                    ((api.java.util.List) o0).clear();
                    o0 = ((api.androidx.coordinatorlayout.widget.CoordinatorLayout) self).mChildDag;
                    ((api.androidx.coordinatorlayout.widget.DirectedAcyclicGraph) o0).clear();
                    i0 = ((api.android.view.ViewGroup) self).getChildCount();
                    i1 = 0;
                    o1 = null;
                    i2 = i1;
                case 1:
                    if (i2 >= i0) { block = 12; continue; }
                case 2:
                    o3 = ((api.android.view.ViewGroup) self).getChildAt(i2);
                    o4 = ((api.androidx.coordinatorlayout.widget.CoordinatorLayout) self).getResolvedLayoutParams(o3);
                    ((api.androidx.coordinatorlayout.widget.CoordinatorLayout$LayoutParams) o4).findAnchorView(self, o3);
                    o5 = ((api.androidx.coordinatorlayout.widget.CoordinatorLayout) self).mChildDag;
                    ((api.androidx.coordinatorlayout.widget.DirectedAcyclicGraph) o5).addNode(o3);
                    i5 = i1;
                case 3:
                    if (i5 >= i0) { block = 11; continue; }
                case 4:
                    if (i5 != i2) { block = 6; continue; }
                case 5:
                    block = 10; continue;
                case 6:
                    o6 = ((api.android.view.ViewGroup) self).getChildAt(i5);
                    i7 = ((api.androidx.coordinatorlayout.widget.CoordinatorLayout$LayoutParams) o4).dependsOn(self, o3, o6);
                    if (i7 == 0) { block = 10; continue; }
                case 7:
                    o7 = ((api.androidx.coordinatorlayout.widget.CoordinatorLayout) self).mChildDag;
                    i7 = ((api.androidx.coordinatorlayout.widget.DirectedAcyclicGraph) o7).contains(o6);
                    if (i7 != 0) { block = 9; continue; }
                case 8:
                    o7 = ((api.androidx.coordinatorlayout.widget.CoordinatorLayout) self).mChildDag;
                    ((api.androidx.coordinatorlayout.widget.DirectedAcyclicGraph) o7).addNode(o6);
                case 9:
                    o7 = ((api.androidx.coordinatorlayout.widget.CoordinatorLayout) self).mChildDag;
                    ((api.androidx.coordinatorlayout.widget.DirectedAcyclicGraph) o7).addEdge(o6, o3);
                case 10:
                    i5 = i5 + 1;
                    block = 3; continue;
                case 11:
                    i2 = i2 + 1;
                    block = 1; continue;
                case 12:
                    o0 = ((api.androidx.coordinatorlayout.widget.CoordinatorLayout) self).mDependencySortedChildren;
                    o1 = ((api.androidx.coordinatorlayout.widget.CoordinatorLayout) self).mChildDag;
                    o1 = ((api.androidx.coordinatorlayout.widget.DirectedAcyclicGraph) o1).getSortedList();
                    ((api.java.util.List) o0).addAll(o1);
                    o0 = ((api.androidx.coordinatorlayout.widget.CoordinatorLayout) self).mDependencySortedChildren;
                    api.java.util.Collections.reverse(o0);
                    return;
            }
        }
    }

    /** releaseTempRect(Landroid/graphics/Rect;)V */
    public static void releaseTempRect(Object arg1) throws Throwable {
        Object o0 = null;
        ((api.android.graphics.Rect) arg1).setEmpty();
        o0 = api.androidx.coordinatorlayout.widget.CoordinatorLayout.sRectPool;
        ((api.androidx.core.util.Pools$Pool) o0).release(arg1);
        return;
    }

    /** resetTouchBehaviors(Z)V */
    public static void resetTouchBehaviors(Object self, int arg1) throws Throwable {
        Object o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o10 = null, o11 = null, o12 = null, oA1 = null;
        int i0 = 0, i1 = 0, i2 = 0, i9 = 0, i10 = 0, i11 = 0, i12 = 0;
        long l5 = 0L, l7 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.android.view.ViewGroup) self).getChildCount();
                    i1 = 0;
                    o1 = null;
                    i2 = i1;
                case 1:
                    if (i2 >= i0) { block = 8; continue; }
                case 2:
                    o3 = ((api.android.view.ViewGroup) self).getChildAt(i2);
                    o4 = ((api.android.view.View) o3).getLayoutParams();
                    o4 = bridge.Runtime.cast(o4, api.androidx.coordinatorlayout.widget.CoordinatorLayout$LayoutParams.class);
                    o4 = ((api.androidx.coordinatorlayout.widget.CoordinatorLayout$LayoutParams) o4).getBehavior();
                    if (o4 == null) { block = 7; continue; }
                case 3:
                    l7 = api.android.os.SystemClock.uptimeMillis();
                    i11 = 0;
                    o11 = null;
                    i12 = 0;
                    o12 = null;
                    i9 = 3;
                    i10 = 0;
                    o10 = null;
                    l5 = l7;
                    o5 = api.android.view.MotionEvent.obtain(l5, l7, i9, Float.intBitsToFloat(i10), Float.intBitsToFloat(i11), i12);
                    if (arg1 == 0) { block = 5; continue; }
                case 4:
                    ((api.androidx.coordinatorlayout.widget.CoordinatorLayout$Behavior) o4).onInterceptTouchEvent(self, o3, o5);
                    block = 6; continue;
                case 5:
                    ((api.androidx.coordinatorlayout.widget.CoordinatorLayout$Behavior) o4).onTouchEvent(self, o3, o5);
                case 6:
                    ((api.android.view.MotionEvent) o5).recycle();
                case 7:
                    i2 = i2 + 1;
                    block = 1; continue;
                case 8:
                    arg1 = i1;
                case 9:
                    if (arg1 >= i0) { block = 11; continue; }
                case 10:
                    o2 = ((api.android.view.ViewGroup) self).getChildAt(arg1);
                    o2 = ((api.android.view.View) o2).getLayoutParams();
                    o2 = bridge.Runtime.cast(o2, api.androidx.coordinatorlayout.widget.CoordinatorLayout$LayoutParams.class);
                    ((api.androidx.coordinatorlayout.widget.CoordinatorLayout$LayoutParams) o2).resetTouchBehaviorTracking();
                    arg1 = arg1 + 1;
                    block = 9; continue;
                case 11:
                    arg1 = 0;
                    oA1 = null;
                    ((api.androidx.coordinatorlayout.widget.CoordinatorLayout) self).mBehaviorTouchView = oA1;
                    ((api.androidx.coordinatorlayout.widget.CoordinatorLayout) self).mDisallowInterceptReset = i1;
                    return;
            }
        }
    }

    /** resolveAnchoredChildGravity(I)I */
    public static int resolveAnchoredChildGravity(int arg1) throws Throwable {
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 != 0) { block = 2; continue; }
                case 1:
                    arg1 = 17;
                case 2:
                    return arg1;
            }
        }
    }

    /** resolveGravity(I)I */
    public static int resolveGravity(int arg1) throws Throwable {
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = arg1 & 7;
                    if (i0 != 0) { block = 2; continue; }
                case 1:
                    i0 = 0x800003;
                    arg1 = arg1 | i0;
                case 2:
                    i0 = arg1 & 112;
                    if (i0 != 0) { block = 4; continue; }
                case 3:
                    arg1 = arg1 | 48;
                case 4:
                    return arg1;
            }
        }
    }

    /** resolveKeylineGravity(I)I */
    public static int resolveKeylineGravity(int arg1) throws Throwable {
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 != 0) { block = 2; continue; }
                case 1:
                    arg1 = 0x800035;
                case 2:
                    return arg1;
            }
        }
    }

    /** setInsetOffsetX(Landroid/view/View;I)V */
    public static void setInsetOffsetX(Object self, Object arg1, int arg2) throws Throwable {
        Object o0 = null;
        int i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.android.view.View) arg1).getLayoutParams();
                    o0 = bridge.Runtime.cast(o0, api.androidx.coordinatorlayout.widget.CoordinatorLayout$LayoutParams.class);
                    i1 = ((api.androidx.coordinatorlayout.widget.CoordinatorLayout$LayoutParams) o0).mInsetOffsetX;
                    if (i1 == arg2) { block = 2; continue; }
                case 1:
                    i1 = arg2 - i1;
                    api.androidx.core.view.ViewCompat.offsetLeftAndRight(arg1, i1);
                    ((api.androidx.coordinatorlayout.widget.CoordinatorLayout$LayoutParams) o0).mInsetOffsetX = arg2;
                case 2:
                    return;
            }
        }
    }

    /** setInsetOffsetY(Landroid/view/View;I)V */
    public static void setInsetOffsetY(Object self, Object arg1, int arg2) throws Throwable {
        Object o0 = null;
        int i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.android.view.View) arg1).getLayoutParams();
                    o0 = bridge.Runtime.cast(o0, api.androidx.coordinatorlayout.widget.CoordinatorLayout$LayoutParams.class);
                    i1 = ((api.androidx.coordinatorlayout.widget.CoordinatorLayout$LayoutParams) o0).mInsetOffsetY;
                    if (i1 == arg2) { block = 2; continue; }
                case 1:
                    i1 = arg2 - i1;
                    api.androidx.core.view.ViewCompat.offsetTopAndBottom(arg1, i1);
                    ((api.androidx.coordinatorlayout.widget.CoordinatorLayout$LayoutParams) o0).mInsetOffsetY = arg2;
                case 2:
                    return;
            }
        }
    }

    /** setupForInsets()V */
    public static void setupForInsets(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = api.androidx.core.view.ViewCompat.getFitsSystemWindows(self);
                    if (i0 == 0) { block = 4; continue; }
                case 1:
                    o0 = ((api.androidx.coordinatorlayout.widget.CoordinatorLayout) self).mApplyWindowInsetsListener;
                    if (o0 != null) { block = 3; continue; }
                case 2:
                    o0 = api.androidx.coordinatorlayout.widget.CoordinatorLayout$1.$allocate();
                    ((api.androidx.coordinatorlayout.widget.CoordinatorLayout$1) o0).$init(self);
                    ((api.androidx.coordinatorlayout.widget.CoordinatorLayout) self).mApplyWindowInsetsListener = o0;
                case 3:
                    o0 = ((api.androidx.coordinatorlayout.widget.CoordinatorLayout) self).mApplyWindowInsetsListener;
                    api.androidx.core.view.ViewCompat.setOnApplyWindowInsetsListener(self, o0);
                    i0 = 1280;
                    ((api.android.view.View) self).setSystemUiVisibility(i0);
                    block = 5; continue;
                case 4:
                    i0 = 0;
                    o0 = null;
                    api.androidx.core.view.ViewCompat.setOnApplyWindowInsetsListener(self, o0);
                case 5:
                    return;
            }
        }
    }

    /** addPreDrawListener()V */
    public static void addPreDrawListener(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.androidx.coordinatorlayout.widget.CoordinatorLayout) self).mIsAttachedToWindow;
                    if (i0 == 0) { block = 4; continue; }
                case 1:
                    o0 = ((api.androidx.coordinatorlayout.widget.CoordinatorLayout) self).mOnPreDrawListener;
                    if (o0 != null) { block = 3; continue; }
                case 2:
                    o0 = api.androidx.coordinatorlayout.widget.CoordinatorLayout$OnPreDrawListener.$allocate();
                    ((api.androidx.coordinatorlayout.widget.CoordinatorLayout$OnPreDrawListener) o0).$init(self);
                    ((api.androidx.coordinatorlayout.widget.CoordinatorLayout) self).mOnPreDrawListener = o0;
                case 3:
                    o0 = ((api.android.view.View) self).getViewTreeObserver();
                    o1 = ((api.androidx.coordinatorlayout.widget.CoordinatorLayout) self).mOnPreDrawListener;
                    ((api.android.view.ViewTreeObserver) o0).addOnPreDrawListener(o1);
                case 4:
                    i0 = 1;
                    ((api.androidx.coordinatorlayout.widget.CoordinatorLayout) self).mNeedsPreDrawListener = i0;
                    return;
            }
        }
    }

    /** checkLayoutParams(Landroid/view/ViewGroup$LayoutParams;)Z */
    public static int checkLayoutParams(Object self, Object arg1) throws Throwable {
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = (arg1 instanceof api.androidx.coordinatorlayout.widget.CoordinatorLayout$LayoutParams ? 1 : 0);
                    if (i0 == 0) { block = 3; continue; }
                case 1:
                    iA1 = ((api.android.view.ViewGroup) self).$parent$checkLayoutParams(arg1);
                    if (iA1 == 0) { block = 3; continue; }
                case 2:
                    iA1 = 1;
                    block = 4; continue;
                case 3:
                    iA1 = 0;
                    arg1 = null;
                case 4:
                    return iA1;
            }
        }
    }

    /** dispatchDependentViewsChanged(Landroid/view/View;)V */
    public static void dispatchDependentViewsChanged(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.coordinatorlayout.widget.CoordinatorLayout) self).mChildDag;
                    o0 = ((api.androidx.coordinatorlayout.widget.DirectedAcyclicGraph) o0).getIncomingEdges(arg1);
                    if (o0 == null) { block = 7; continue; }
                case 1:
                    i1 = ((api.java.util.List) o0).isEmpty();
                    if (i1 != 0) { block = 7; continue; }
                case 2:
                    i1 = 0;
                    o1 = null;
                case 3:
                    i2 = ((api.java.util.List) o0).size();
                    if (i1 >= i2) { block = 7; continue; }
                case 4:
                    o2 = ((api.java.util.List) o0).get(i1);
                    o2 = bridge.Runtime.cast(o2, api.android.view.View.class);
                    o3 = ((api.android.view.View) o2).getLayoutParams();
                    o3 = bridge.Runtime.cast(o3, api.androidx.coordinatorlayout.widget.CoordinatorLayout$LayoutParams.class);
                    o3 = ((api.androidx.coordinatorlayout.widget.CoordinatorLayout$LayoutParams) o3).getBehavior();
                    if (o3 == null) { block = 6; continue; }
                case 5:
                    ((api.androidx.coordinatorlayout.widget.CoordinatorLayout$Behavior) o3).onDependentViewChanged(self, o2, arg1);
                case 6:
                    i1 = i1 + 1;
                    block = 3; continue;
                case 7:
                    return;
            }
        }
    }

    /** doViewsOverlap(Landroid/view/View;Landroid/view/View;)Z */
    public static int doViewsOverlap(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, iA2 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.android.view.View) arg1).getVisibility();
                    i1 = 0;
                    o1 = null;
                    if (i0 != 0) { block = 18; continue; }
                case 1:
                    i0 = ((api.android.view.View) arg2).getVisibility();
                    if (i0 != 0) { block = 18; continue; }
                case 2:
                    o0 = api.androidx.coordinatorlayout.widget.CoordinatorLayout.acquireTempRect();
                    o2 = ((api.android.view.View) arg1).getParent();
                    i3 = 1;
                    if (o2 == self) { block = 4; continue; }
                case 3:
                    i2 = i3;
                    block = 5; continue;
                case 4:
                    i2 = i1;
                case 5:
                    ((api.androidx.coordinatorlayout.widget.CoordinatorLayout) self).getChildRect(arg1, i2, o0);
                    arg1 = api.androidx.coordinatorlayout.widget.CoordinatorLayout.acquireTempRect();
                    o2 = ((api.android.view.View) arg2).getParent();
                    if (o2 == self) { block = 7; continue; }
                case 6:
                    i2 = i3;
                    block = 8; continue;
                case 7:
                    i2 = i1;
                case 8:
                    ((api.androidx.coordinatorlayout.widget.CoordinatorLayout) self).getChildRect(arg2, i2, arg1);
                case 9:
                    try {
                        iA2 = ((api.android.graphics.Rect) o0).left;
                        i2 = ((api.android.graphics.Rect) arg1).right;
                        if (iA2 > i2) { block = 16; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 15; continue;
                    }
                case 10:
                    try {
                        iA2 = ((api.android.graphics.Rect) o0).top;
                        i2 = ((api.android.graphics.Rect) arg1).bottom;
                        if (iA2 > i2) { block = 16; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 15; continue;
                    }
                case 11:
                    try {
                        iA2 = ((api.android.graphics.Rect) o0).right;
                        i2 = ((api.android.graphics.Rect) arg1).left;
                        if (iA2 < i2) { block = 16; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 15; continue;
                    }
                case 12:
                    try {
                        iA2 = ((api.android.graphics.Rect) o0).bottom;
                        i2 = ((api.android.graphics.Rect) arg1).top;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 15; continue;
                    }
                case 13:
                    if (iA2 < i2) { block = 16; continue; }
                case 14:
                    i1 = i3;
                    block = 16; continue;
                case 15:
                    arg2 = caughtError;
                    block = 17; continue;
                case 16:
                    api.androidx.coordinatorlayout.widget.CoordinatorLayout.releaseTempRect(o0);
                    api.androidx.coordinatorlayout.widget.CoordinatorLayout.releaseTempRect(arg1);
                    return i1;
                case 17:
                    api.androidx.coordinatorlayout.widget.CoordinatorLayout.releaseTempRect(o0);
                    api.androidx.coordinatorlayout.widget.CoordinatorLayout.releaseTempRect(arg1);
                    throw (Throwable) arg2;
                case 18:
                    return i1;
            }
        }
    }

    /** drawChild(Landroid/graphics/Canvas;Landroid/view/View;J)Z */
    public static int drawChild(Object self, Object arg1, Object arg2, long arg3) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o7 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.android.view.View) arg2).getLayoutParams();
                    o0 = bridge.Runtime.cast(o0, api.androidx.coordinatorlayout.widget.CoordinatorLayout$LayoutParams.class);
                    o1 = ((api.androidx.coordinatorlayout.widget.CoordinatorLayout$LayoutParams) o0).mBehavior;
                    if (o1 == null) { block = 7; continue; }
                case 1:
                    i1 = Float.floatToRawIntBits(((api.androidx.coordinatorlayout.widget.CoordinatorLayout$Behavior) o1).getScrimOpacity(self, arg2));
                    i2 = 0;
                    o2 = null;
                    i2 = bridge.Runtime.cmpl(Float.intBitsToFloat(i1), Float.intBitsToFloat(i2));
                    if (i2 <= 0) { block = 7; continue; }
                case 2:
                    o2 = ((api.androidx.coordinatorlayout.widget.CoordinatorLayout) self).mScrimPaint;
                    if (o2 != null) { block = 4; continue; }
                case 3:
                    o2 = api.android.graphics.Paint.$allocate();
                    ((api.android.graphics.Paint) o2).$init();
                    ((api.androidx.coordinatorlayout.widget.CoordinatorLayout) self).mScrimPaint = o2;
                case 4:
                    o2 = ((api.androidx.coordinatorlayout.widget.CoordinatorLayout) self).mScrimPaint;
                    o0 = ((api.androidx.coordinatorlayout.widget.CoordinatorLayout$LayoutParams) o0).mBehavior;
                    i0 = ((api.androidx.coordinatorlayout.widget.CoordinatorLayout$Behavior) o0).getScrimColor(self, arg2);
                    ((api.android.graphics.Paint) o2).setColor(i0);
                    o0 = ((api.androidx.coordinatorlayout.widget.CoordinatorLayout) self).mScrimPaint;
                    i2 = 0x437f0000;
                    i1 = Float.floatToRawIntBits(Float.intBitsToFloat(i1) * Float.intBitsToFloat(i2));
                    i1 = api.java.lang.Math.round(Float.intBitsToFloat(i1));
                    i2 = 0;
                    o2 = null;
                    i3 = 255;
                    i1 = api.androidx.coordinatorlayout.widget.CoordinatorLayout.clamp(i1, i2, i3);
                    ((api.android.graphics.Paint) o0).setAlpha(i1);
                    i0 = ((api.android.graphics.Canvas) arg1).save();
                    i1 = ((api.android.view.View) arg2).isOpaque();
                    if (i1 == 0) { block = 6; continue; }
                case 5:
                    i1 = ((api.android.view.View) arg2).getLeft();
                    i3 = Float.floatToRawIntBits((float) i1);
                    i1 = ((api.android.view.View) arg2).getTop();
                    i4 = Float.floatToRawIntBits((float) i1);
                    i1 = ((api.android.view.View) arg2).getRight();
                    i5 = Float.floatToRawIntBits((float) i1);
                    i1 = ((api.android.view.View) arg2).getBottom();
                    i6 = Float.floatToRawIntBits((float) i1);
                    o7 = api.android.graphics.Region$Op.DIFFERENCE;
                    o2 = arg1;
                    ((api.android.graphics.Canvas) o2).clipRect(Float.intBitsToFloat(i3), Float.intBitsToFloat(i4), Float.intBitsToFloat(i5), Float.intBitsToFloat(i6), o7);
                case 6:
                    i1 = ((api.android.view.View) self).getPaddingLeft();
                    i3 = Float.floatToRawIntBits((float) i1);
                    i1 = ((api.android.view.View) self).getPaddingTop();
                    i4 = Float.floatToRawIntBits((float) i1);
                    i1 = ((api.android.view.View) self).getWidth();
                    i2 = ((api.android.view.View) self).getPaddingRight();
                    i1 = i1 - i2;
                    i5 = Float.floatToRawIntBits((float) i1);
                    i1 = ((api.android.view.View) self).getHeight();
                    i2 = ((api.android.view.View) self).getPaddingBottom();
                    i1 = i1 - i2;
                    i6 = Float.floatToRawIntBits((float) i1);
                    o7 = ((api.androidx.coordinatorlayout.widget.CoordinatorLayout) self).mScrimPaint;
                    o2 = arg1;
                    ((api.android.graphics.Canvas) o2).drawRect(Float.intBitsToFloat(i3), Float.intBitsToFloat(i4), Float.intBitsToFloat(i5), Float.intBitsToFloat(i6), o7);
                    ((api.android.graphics.Canvas) arg1).restoreToCount(i0);
                case 7:
                    iA1 = ((api.android.view.ViewGroup) self).$parent$drawChild(arg1, arg2, arg3);
                    return iA1;
            }
        }
    }

    /** drawableStateChanged()V */
    public static void drawableStateChanged(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.android.view.ViewGroup) self).$parent$drawableStateChanged();
                    o0 = ((api.android.view.View) self).getDrawableState();
                    o1 = ((api.androidx.coordinatorlayout.widget.CoordinatorLayout) self).mStatusBarBackground;
                    if (o1 == null) { block = 4; continue; }
                case 1:
                    i2 = ((api.android.graphics.drawable.Drawable) o1).isStateful();
                    if (i2 == 0) { block = 4; continue; }
                case 2:
                    i0 = ((api.android.graphics.drawable.Drawable) o1).setState(o0);
                    if (i0 == 0) { block = 4; continue; }
                case 3:
                    ((api.android.view.View) self).invalidate();
                case 4:
                    return;
            }
        }
    }

    /** ensurePreDrawListener()V */
    public static void ensurePreDrawListener(Object self) throws Throwable {
        Object o1 = null, o3 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.android.view.ViewGroup) self).getChildCount();
                    i1 = 0;
                    o1 = null;
                    i2 = i1;
                case 1:
                    if (i2 >= i0) { block = 5; continue; }
                case 2:
                    o3 = ((api.android.view.ViewGroup) self).getChildAt(i2);
                    i3 = ((api.androidx.coordinatorlayout.widget.CoordinatorLayout) self).hasDependencies(o3);
                    if (i3 == 0) { block = 4; continue; }
                case 3:
                    i1 = 1;
                    block = 5; continue;
                case 4:
                    i2 = i2 + 1;
                    block = 1; continue;
                case 5:
                    i0 = ((api.androidx.coordinatorlayout.widget.CoordinatorLayout) self).mNeedsPreDrawListener;
                    if (i1 == i0) { block = 9; continue; }
                case 6:
                    if (i1 == 0) { block = 8; continue; }
                case 7:
                    ((api.androidx.coordinatorlayout.widget.CoordinatorLayout) self).addPreDrawListener();
                    block = 9; continue;
                case 8:
                    ((api.androidx.coordinatorlayout.widget.CoordinatorLayout) self).removePreDrawListener();
                case 9:
                    return;
            }
        }
    }

    /** generateDefaultLayoutParams()Landroid/view/ViewGroup$LayoutParams; */
    public static Object generateDefaultLayoutParams(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.coordinatorlayout.widget.CoordinatorLayout) self).generateDefaultLayoutParams();
        return o0;
    }

    /** generateDefaultLayoutParams()Landroidx/coordinatorlayout/widget/CoordinatorLayout$LayoutParams; */
    public static Object generateDefaultLayoutParams$2(Object self) throws Throwable {
        Object o0 = null;
        int i1 = 0;
        o0 = api.androidx.coordinatorlayout.widget.CoordinatorLayout$LayoutParams.$allocate();
        i1 = -2;
        ((api.androidx.coordinatorlayout.widget.CoordinatorLayout$LayoutParams) o0).$init(i1, i1);
        return o0;
    }

    /** generateLayoutParams(Landroid/util/AttributeSet;)Landroid/view/ViewGroup$LayoutParams; */
    public static Object generateLayoutParams(Object self, Object arg1) throws Throwable {
        arg1 = ((api.androidx.coordinatorlayout.widget.CoordinatorLayout) self).generateLayoutParams(arg1);
        return arg1;
    }

    /** generateLayoutParams(Landroid/view/ViewGroup$LayoutParams;)Landroid/view/ViewGroup$LayoutParams; */
    public static Object generateLayoutParams$2(Object self, Object arg1) throws Throwable {
        arg1 = ((api.androidx.coordinatorlayout.widget.CoordinatorLayout) self).generateLayoutParams$2(arg1);
        return arg1;
    }

    /** generateLayoutParams(Landroid/util/AttributeSet;)Landroidx/coordinatorlayout/widget/CoordinatorLayout$LayoutParams; */
    public static Object generateLayoutParams$3(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = api.androidx.coordinatorlayout.widget.CoordinatorLayout$LayoutParams.$allocate();
        o1 = ((api.android.view.View) self).getContext();
        ((api.androidx.coordinatorlayout.widget.CoordinatorLayout$LayoutParams) o0).$init(o1, arg1);
        return o0;
    }

    /** generateLayoutParams(Landroid/view/ViewGroup$LayoutParams;)Landroidx/coordinatorlayout/widget/CoordinatorLayout$LayoutParams; */
    public static Object generateLayoutParams$4(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = (arg1 instanceof api.androidx.coordinatorlayout.widget.CoordinatorLayout$LayoutParams ? 1 : 0);
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    o0 = api.androidx.coordinatorlayout.widget.CoordinatorLayout$LayoutParams.$allocate();
                    arg1 = bridge.Runtime.cast(arg1, api.androidx.coordinatorlayout.widget.CoordinatorLayout$LayoutParams.class);
                    ((api.androidx.coordinatorlayout.widget.CoordinatorLayout$LayoutParams) o0).$init(arg1);
                    return o0;
                case 2:
                    i0 = (arg1 instanceof api.android.view.ViewGroup$MarginLayoutParams ? 1 : 0);
                    if (i0 == 0) { block = 4; continue; }
                case 3:
                    o0 = api.androidx.coordinatorlayout.widget.CoordinatorLayout$LayoutParams.$allocate();
                    arg1 = bridge.Runtime.cast(arg1, api.android.view.ViewGroup$MarginLayoutParams.class);
                    ((api.androidx.coordinatorlayout.widget.CoordinatorLayout$LayoutParams) o0).$init$2(arg1);
                    return o0;
                case 4:
                    o0 = api.androidx.coordinatorlayout.widget.CoordinatorLayout$LayoutParams.$allocate();
                    ((api.androidx.coordinatorlayout.widget.CoordinatorLayout$LayoutParams) o0).$init$3(arg1);
                    return o0;
            }
        }
    }

    /** getChildRect(Landroid/view/View;ZLandroid/graphics/Rect;)V */
    public static void getChildRect(Object self, Object arg1, int arg2, Object arg3) throws Throwable {
        int i0 = 0, i1 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.android.view.View) arg1).isLayoutRequested();
                    if (i0 != 0) { block = 7; continue; }
                case 1:
                    i0 = ((api.android.view.View) arg1).getVisibility();
                    i1 = 8;
                    if (i0 != i1) { block = 3; continue; }
                case 2:
                    block = 7; continue;
                case 3:
                    if (arg2 == 0) { block = 5; continue; }
                case 4:
                    ((api.androidx.coordinatorlayout.widget.CoordinatorLayout) self).getDescendantRect(arg1, arg3);
                    block = 6; continue;
                case 5:
                    arg2 = ((api.android.view.View) arg1).getLeft();
                    i0 = ((api.android.view.View) arg1).getTop();
                    i1 = ((api.android.view.View) arg1).getRight();
                    iA1 = ((api.android.view.View) arg1).getBottom();
                    ((api.android.graphics.Rect) arg3).set(arg2, i0, i1, iA1);
                case 6:
                    return;
                case 7:
                    ((api.android.graphics.Rect) arg3).setEmpty();
                    return;
            }
        }
    }

    /** getDependencies(Landroid/view/View;)Ljava/util/List; */
    public static Object getDependencies(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.coordinatorlayout.widget.CoordinatorLayout) self).mChildDag;
                    arg1 = ((api.androidx.coordinatorlayout.widget.DirectedAcyclicGraph) o0).getOutgoingEdges(arg1);
                    o0 = ((api.androidx.coordinatorlayout.widget.CoordinatorLayout) self).mTempDependenciesList;
                    ((api.java.util.List) o0).clear();
                    if (arg1 == null) { block = 2; continue; }
                case 1:
                    o0 = ((api.androidx.coordinatorlayout.widget.CoordinatorLayout) self).mTempDependenciesList;
                    ((api.java.util.List) o0).addAll(arg1);
                case 2:
                    arg1 = ((api.androidx.coordinatorlayout.widget.CoordinatorLayout) self).mTempDependenciesList;
                    return arg1;
            }
        }
    }

    /** getDependencySortedChildren()Ljava/util/List; */
    public static Object getDependencySortedChildren(Object self) throws Throwable {
        Object o0 = null;
        ((api.androidx.coordinatorlayout.widget.CoordinatorLayout) self).prepareChildren();
        o0 = ((api.androidx.coordinatorlayout.widget.CoordinatorLayout) self).mDependencySortedChildren;
        o0 = api.java.util.Collections.unmodifiableList(o0);
        return o0;
    }

    /** getDependents(Landroid/view/View;)Ljava/util/List; */
    public static Object getDependents(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.coordinatorlayout.widget.CoordinatorLayout) self).mChildDag;
                    arg1 = ((api.androidx.coordinatorlayout.widget.DirectedAcyclicGraph) o0).getIncomingEdges(arg1);
                    o0 = ((api.androidx.coordinatorlayout.widget.CoordinatorLayout) self).mTempDependenciesList;
                    ((api.java.util.List) o0).clear();
                    if (arg1 == null) { block = 2; continue; }
                case 1:
                    o0 = ((api.androidx.coordinatorlayout.widget.CoordinatorLayout) self).mTempDependenciesList;
                    ((api.java.util.List) o0).addAll(arg1);
                case 2:
                    arg1 = ((api.androidx.coordinatorlayout.widget.CoordinatorLayout) self).mTempDependenciesList;
                    return arg1;
            }
        }
    }

    /** getDescendantRect(Landroid/view/View;Landroid/graphics/Rect;)V */
    public static void getDescendantRect(Object self, Object arg1, Object arg2) throws Throwable {
        api.androidx.coordinatorlayout.widget.ViewGroupUtils.getDescendantRect(self, arg1, arg2);
        return;
    }

    /** getDesiredAnchoredChildRect(Landroid/view/View;ILandroid/graphics/Rect;Landroid/graphics/Rect;)V */
    public static void getDesiredAnchoredChildRect(Object self, Object arg1, int arg2, Object arg3, Object arg4) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o4 = null, o5 = null, o6 = null;
        int i3 = 0, i7 = 0, i8 = 0, i9 = 0, i10 = 0;
        o0 = ((api.android.view.View) arg1).getLayoutParams();
        o0 = bridge.Runtime.cast(o0, api.androidx.coordinatorlayout.widget.CoordinatorLayout$LayoutParams.class);
        i9 = ((api.android.view.View) arg1).getMeasuredWidth();
        i10 = ((api.android.view.View) arg1).getMeasuredHeight();
        o1 = self;
        o2 = arg1;
        i3 = arg2;
        o4 = arg3;
        o5 = arg4;
        o6 = o0;
        i7 = i9;
        i8 = i10;
        ((api.androidx.coordinatorlayout.widget.CoordinatorLayout) o1).getDesiredAnchoredChildRectWithoutConstraints(o2, i3, o4, o5, o6, i7, i8);
        ((api.androidx.coordinatorlayout.widget.CoordinatorLayout) self).constrainChildRect(o0, arg4, i9, i10);
        return;
    }

    /** getLastChildRect(Landroid/view/View;Landroid/graphics/Rect;)V */
    public static void getLastChildRect(Object self, Object arg1, Object arg2) throws Throwable {
        arg1 = ((api.android.view.View) arg1).getLayoutParams();
        arg1 = bridge.Runtime.cast(arg1, api.androidx.coordinatorlayout.widget.CoordinatorLayout$LayoutParams.class);
        arg1 = ((api.androidx.coordinatorlayout.widget.CoordinatorLayout$LayoutParams) arg1).getLastChildRect();
        ((api.android.graphics.Rect) arg2).set(arg1);
        return;
    }

    /** getLastWindowInsets()Landroidx/core/view/WindowInsetsCompat; */
    public static Object getLastWindowInsets(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.coordinatorlayout.widget.CoordinatorLayout) self).mLastInsets;
        return o0;
    }

    /** getNestedScrollAxes()I */
    public static int getNestedScrollAxes(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = ((api.androidx.coordinatorlayout.widget.CoordinatorLayout) self).mNestedScrollingParentHelper;
        i0 = ((api.androidx.core.view.NestedScrollingParentHelper) o0).getNestedScrollAxes();
        return i0;
    }

    /** getResolvedLayoutParams(Landroid/view/View;)Landroidx/coordinatorlayout/widget/CoordinatorLayout$LayoutParams; */
    public static Object getResolvedLayoutParams(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o3 = null, o4 = null, o5 = null;
        int i1 = 0, i2 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.android.view.View) arg1).getLayoutParams();
                    o0 = bridge.Runtime.cast(o0, api.androidx.coordinatorlayout.widget.CoordinatorLayout$LayoutParams.class);
                    i1 = ((api.androidx.coordinatorlayout.widget.CoordinatorLayout$LayoutParams) o0).mBehaviorResolved;
                    if (i1 != 0) { block = 14; continue; }
                case 1:
                    i1 = (arg1 instanceof api.androidx.coordinatorlayout.widget.CoordinatorLayout$AttachedBehavior ? 1 : 0);
                    i2 = 1;
                    o3 = "CoordinatorLayout";
                    if (i1 == 0) { block = 5; continue; }
                case 2:
                    arg1 = bridge.Runtime.cast(arg1, api.androidx.coordinatorlayout.widget.CoordinatorLayout$AttachedBehavior.class);
                    arg1 = ((api.androidx.coordinatorlayout.widget.CoordinatorLayout$AttachedBehavior) arg1).getBehavior();
                    if (arg1 != null) { block = 4; continue; }
                case 3:
                    o1 = "Attached behavior class is null";
                    api.io.sentry.android.core.SentryLogcatAdapter.d(o3, o1);
                case 4:
                    ((api.androidx.coordinatorlayout.widget.CoordinatorLayout$LayoutParams) o0).setBehavior(arg1);
                    ((api.androidx.coordinatorlayout.widget.CoordinatorLayout$LayoutParams) o0).mBehaviorResolved = i2;
                    block = 14; continue;
                case 5:
                    arg1 = ((api.java.lang.Object) arg1).$getClass();
                    i1 = 0;
                    o1 = null;
                    o4 = o1;
                case 6:
                    if (arg1 == null) { block = 9; continue; }
                case 7:
                    o4 = api.androidx.coordinatorlayout.widget.CoordinatorLayout$DefaultBehavior.class;
                    o4 = ((api.java.lang.Class) arg1).getAnnotation(o4);
                    o4 = bridge.Runtime.cast(o4, api.androidx.coordinatorlayout.widget.CoordinatorLayout$DefaultBehavior.class);
                    if (o4 != null) { block = 9; continue; }
                case 8:
                    arg1 = ((api.java.lang.Class) arg1).getSuperclass();
                    block = 6; continue;
                case 9:
                    if (o4 == null) { block = 13; continue; }
                case 10:
                    try {
                        arg1 = ((api.androidx.coordinatorlayout.widget.CoordinatorLayout$DefaultBehavior) o4).value();
                        arg1 = ((api.java.lang.Class) arg1).getDeclaredConstructor(o1);
                        arg1 = ((api.java.lang.reflect.Constructor) arg1).newInstance(o1);
                        arg1 = bridge.Runtime.cast(arg1, api.androidx.coordinatorlayout.widget.CoordinatorLayout$Behavior.class);
                        ((api.androidx.coordinatorlayout.widget.CoordinatorLayout$LayoutParams) o0).setBehavior(arg1);
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 12; continue;
                    }
                case 11:
                    block = 13; continue;
                case 12:
                    arg1 = caughtError;
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    o5 = "Default behavior class ";
                    ((api.java.lang.StringBuilder) o1).append(o5);
                    o4 = ((api.androidx.coordinatorlayout.widget.CoordinatorLayout$DefaultBehavior) o4).value();
                    o4 = ((api.java.lang.Class) o4).getName();
                    ((api.java.lang.StringBuilder) o1).append(o4);
                    o4 = " could not be instantiated. Did you forget a default constructor?";
                    ((api.java.lang.StringBuilder) o1).append(o4);
                    o1 = ((api.java.lang.StringBuilder) o1).$toString();
                    api.io.sentry.android.core.SentryLogcatAdapter.e(o3, o1, arg1);
                case 13:
                    ((api.androidx.coordinatorlayout.widget.CoordinatorLayout$LayoutParams) o0).mBehaviorResolved = i2;
                case 14:
                    return o0;
            }
        }
    }

    /** getStatusBarBackground()Landroid/graphics/drawable/Drawable; */
    public static Object getStatusBarBackground(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.coordinatorlayout.widget.CoordinatorLayout) self).mStatusBarBackground;
        return o0;
    }

    /** getSuggestedMinimumHeight()I */
    public static int getSuggestedMinimumHeight(Object self) throws Throwable {
        int i0 = 0, i1 = 0, i2 = 0;
        i0 = ((api.android.view.View) self).$parent$getSuggestedMinimumHeight();
        i1 = ((api.android.view.View) self).getPaddingTop();
        i2 = ((api.android.view.View) self).getPaddingBottom();
        i1 = i1 + i2;
        i0 = api.java.lang.Math.max(i0, i1);
        return i0;
    }

    /** getSuggestedMinimumWidth()I */
    public static int getSuggestedMinimumWidth(Object self) throws Throwable {
        int i0 = 0, i1 = 0, i2 = 0;
        i0 = ((api.android.view.View) self).$parent$getSuggestedMinimumWidth();
        i1 = ((api.android.view.View) self).getPaddingLeft();
        i2 = ((api.android.view.View) self).getPaddingRight();
        i1 = i1 + i2;
        i0 = api.java.lang.Math.max(i0, i1);
        return i0;
    }

    /** isPointInChildBounds(Landroid/view/View;II)Z */
    public static int isPointInChildBounds(Object self, Object arg1, int arg2, int arg3) throws Throwable {
        Object o0 = null;
        int iA1 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.androidx.coordinatorlayout.widget.CoordinatorLayout.acquireTempRect();
                    ((api.androidx.coordinatorlayout.widget.CoordinatorLayout) self).getDescendantRect(arg1, o0);
                case 1:
                    try {
                        iA1 = ((api.android.graphics.Rect) o0).contains(arg2, arg3);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 2:
                    api.androidx.coordinatorlayout.widget.CoordinatorLayout.releaseTempRect(o0);
                    return iA1;
                case 3:
                    arg1 = caughtError;
                    api.androidx.coordinatorlayout.widget.CoordinatorLayout.releaseTempRect(o0);
                    throw (Throwable) arg1;
            }
        }
    }

    /** offsetChildToAnchor(Landroid/view/View;I)V */
    public static void offsetChildToAnchor(Object self, Object arg1, int arg2) throws Throwable {
        Object o0 = null, o1 = null, o3 = null, o4 = null, o5 = null, o8 = null, o9 = null, o10 = null, o11 = null, o12 = null, o13 = null, o14 = null;
        int i0 = 0, i1 = 0, i2 = 0, i6 = 0, i7 = 0, i14 = 0, i15 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o8 = self;
                    o9 = arg1;
                    o0 = ((api.android.view.View) arg1).getLayoutParams();
                    o10 = o0;
                    o10 = bridge.Runtime.cast(o10, api.androidx.coordinatorlayout.widget.CoordinatorLayout$LayoutParams.class);
                    o0 = ((api.androidx.coordinatorlayout.widget.CoordinatorLayout$LayoutParams) o10).mAnchorView;
                    if (o0 == null) { block = 14; continue; }
                case 1:
                    o11 = api.androidx.coordinatorlayout.widget.CoordinatorLayout.acquireTempRect();
                    o12 = api.androidx.coordinatorlayout.widget.CoordinatorLayout.acquireTempRect();
                    o13 = api.androidx.coordinatorlayout.widget.CoordinatorLayout.acquireTempRect();
                    o0 = ((api.androidx.coordinatorlayout.widget.CoordinatorLayout$LayoutParams) o10).mAnchorView;
                    ((api.androidx.coordinatorlayout.widget.CoordinatorLayout) o8).getDescendantRect(o0, o11);
                    i14 = 0;
                    o14 = null;
                    ((api.androidx.coordinatorlayout.widget.CoordinatorLayout) o8).getChildRect(o9, i14, o12);
                    i15 = ((api.android.view.View) arg1).getMeasuredWidth();
                    i7 = ((api.android.view.View) arg1).getMeasuredHeight();
                    o0 = self;
                    o1 = arg1;
                    i2 = arg2;
                    o3 = o11;
                    o4 = o13;
                    o5 = o10;
                    i6 = i15;
                    arg2 = i7;
                    ((api.androidx.coordinatorlayout.widget.CoordinatorLayout) o0).getDesiredAnchoredChildRectWithoutConstraints(o1, i2, o3, o4, o5, i6, i7);
                    i0 = ((api.android.graphics.Rect) o13).left;
                    i1 = ((api.android.graphics.Rect) o12).left;
                    if (i0 != i1) { block = 5; continue; }
                case 2:
                    i0 = ((api.android.graphics.Rect) o13).top;
                    i1 = ((api.android.graphics.Rect) o12).top;
                    if (i0 == i1) { block = 4; continue; }
                case 3:
                    block = 5; continue;
                case 4:
                    i0 = arg2;
                    block = 6; continue;
                case 5:
                    i14 = 1;
                    block = 4; continue;
                case 6:
                    ((api.androidx.coordinatorlayout.widget.CoordinatorLayout) o8).constrainChildRect(o10, o13, i15, i0);
                    i0 = ((api.android.graphics.Rect) o13).left;
                    i1 = ((api.android.graphics.Rect) o12).left;
                    i0 = i0 - i1;
                    i1 = ((api.android.graphics.Rect) o13).top;
                    i2 = ((api.android.graphics.Rect) o12).top;
                    i1 = i1 - i2;
                    if (i0 == 0) { block = 8; continue; }
                case 7:
                    api.androidx.core.view.ViewCompat.offsetLeftAndRight(o9, i0);
                case 8:
                    if (i1 == 0) { block = 10; continue; }
                case 9:
                    api.androidx.core.view.ViewCompat.offsetTopAndBottom(o9, i1);
                case 10:
                    if (i14 == 0) { block = 13; continue; }
                case 11:
                    o0 = ((api.androidx.coordinatorlayout.widget.CoordinatorLayout$LayoutParams) o10).getBehavior();
                    if (o0 == null) { block = 13; continue; }
                case 12:
                    o1 = ((api.androidx.coordinatorlayout.widget.CoordinatorLayout$LayoutParams) o10).mAnchorView;
                    ((api.androidx.coordinatorlayout.widget.CoordinatorLayout$Behavior) o0).onDependentViewChanged(o8, o9, o1);
                case 13:
                    api.androidx.coordinatorlayout.widget.CoordinatorLayout.releaseTempRect(o11);
                    api.androidx.coordinatorlayout.widget.CoordinatorLayout.releaseTempRect(o12);
                    api.androidx.coordinatorlayout.widget.CoordinatorLayout.releaseTempRect(o13);
                case 14:
                    return;
            }
        }
    }

    /** onAttachedToWindow()V */
    public static void onAttachedToWindow(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.android.view.ViewGroup) self).$parent$onAttachedToWindow();
                    i0 = 0;
                    o0 = null;
                    ((api.androidx.coordinatorlayout.widget.CoordinatorLayout) self).resetTouchBehaviors(i0);
                    i0 = ((api.androidx.coordinatorlayout.widget.CoordinatorLayout) self).mNeedsPreDrawListener;
                    if (i0 == 0) { block = 4; continue; }
                case 1:
                    o0 = ((api.androidx.coordinatorlayout.widget.CoordinatorLayout) self).mOnPreDrawListener;
                    if (o0 != null) { block = 3; continue; }
                case 2:
                    o0 = api.androidx.coordinatorlayout.widget.CoordinatorLayout$OnPreDrawListener.$allocate();
                    ((api.androidx.coordinatorlayout.widget.CoordinatorLayout$OnPreDrawListener) o0).$init(self);
                    ((api.androidx.coordinatorlayout.widget.CoordinatorLayout) self).mOnPreDrawListener = o0;
                case 3:
                    o0 = ((api.android.view.View) self).getViewTreeObserver();
                    o1 = ((api.androidx.coordinatorlayout.widget.CoordinatorLayout) self).mOnPreDrawListener;
                    ((api.android.view.ViewTreeObserver) o0).addOnPreDrawListener(o1);
                case 4:
                    o0 = ((api.androidx.coordinatorlayout.widget.CoordinatorLayout) self).mLastInsets;
                    if (o0 != null) { block = 7; continue; }
                case 5:
                    i0 = api.androidx.core.view.ViewCompat.getFitsSystemWindows(self);
                    if (i0 == 0) { block = 7; continue; }
                case 6:
                    api.androidx.core.view.ViewCompat.requestApplyInsets(self);
                case 7:
                    i0 = 1;
                    ((api.androidx.coordinatorlayout.widget.CoordinatorLayout) self).mIsAttachedToWindow = i0;
                    return;
            }
        }
    }

    /** onChildViewsChanged(I)V */
    public static void onChildViewsChanged(Object self, int arg1) throws Throwable {
        Object o0 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o9 = null, o10 = null, o12 = null, o13 = null, o14 = null, o15 = null;
        int i1 = 0, i2 = 0, i3 = 0, i7 = 0, i8 = 0, i10 = 0, i11 = 0, i12 = 0, i13 = 0, i14 = 0, i15 = 0, i16 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = self;
                    i1 = arg1;
                    i2 = api.androidx.core.view.ViewCompat.getLayoutDirection(self);
                    o3 = ((api.androidx.coordinatorlayout.widget.CoordinatorLayout) o0).mDependencySortedChildren;
                    i3 = ((api.java.util.List) o3).size();
                    o4 = api.androidx.coordinatorlayout.widget.CoordinatorLayout.acquireTempRect();
                    o5 = api.androidx.coordinatorlayout.widget.CoordinatorLayout.acquireTempRect();
                    o6 = api.androidx.coordinatorlayout.widget.CoordinatorLayout.acquireTempRect();
                    i7 = 0;
                    o7 = null;
                    i8 = i7;
                case 1:
                    if (i8 >= i3) { block = 43; continue; }
                case 2:
                    o9 = ((api.androidx.coordinatorlayout.widget.CoordinatorLayout) o0).mDependencySortedChildren;
                    o9 = ((api.java.util.List) o9).get(i8);
                    o9 = bridge.Runtime.cast(o9, api.android.view.View.class);
                    o10 = ((api.android.view.View) o9).getLayoutParams();
                    o10 = bridge.Runtime.cast(o10, api.androidx.coordinatorlayout.widget.CoordinatorLayout$LayoutParams.class);
                    if (i1 != 0) { block = 5; continue; }
                case 3:
                    i11 = ((api.android.view.View) o9).getVisibility();
                    i12 = 8;
                    if (i11 != i12) { block = 5; continue; }
                case 4:
                    block = 42; continue;
                case 5:
                    i11 = i7;
                case 6:
                    if (i11 >= i8) { block = 10; continue; }
                case 7:
                    o12 = ((api.androidx.coordinatorlayout.widget.CoordinatorLayout) o0).mDependencySortedChildren;
                    o12 = ((api.java.util.List) o12).get(i11);
                    o12 = bridge.Runtime.cast(o12, api.android.view.View.class);
                    o13 = ((api.androidx.coordinatorlayout.widget.CoordinatorLayout$LayoutParams) o10).mAnchorDirectChild;
                    if (o13 != o12) { block = 9; continue; }
                case 8:
                    ((api.androidx.coordinatorlayout.widget.CoordinatorLayout) o0).offsetChildToAnchor(o9, i2);
                case 9:
                    i11 = i11 + 1;
                    block = 6; continue;
                case 10:
                    i11 = 1;
                    ((api.androidx.coordinatorlayout.widget.CoordinatorLayout) o0).getChildRect(o9, i11, o5);
                    i12 = ((api.androidx.coordinatorlayout.widget.CoordinatorLayout$LayoutParams) o10).insetEdge;
                    if (i12 == 0) { block = 22; continue; }
                case 11:
                    i12 = ((api.android.graphics.Rect) o5).isEmpty();
                    if (i12 != 0) { block = 22; continue; }
                case 12:
                    i12 = ((api.androidx.coordinatorlayout.widget.CoordinatorLayout$LayoutParams) o10).insetEdge;
                    i12 = api.androidx.core.view.GravityCompat.getAbsoluteGravity(i12, i2);
                    i13 = i12 & 112;
                    i14 = 48;
                    if (i13 == i14) { block = 16; continue; }
                case 13:
                    i14 = 80;
                    if (i13 == i14) { block = 15; continue; }
                case 14:
                    block = 17; continue;
                case 15:
                    i13 = ((api.android.graphics.Rect) o4).bottom;
                    i14 = ((api.android.view.View) self).getHeight();
                    i15 = ((api.android.graphics.Rect) o5).top;
                    i14 = i14 - i15;
                    i13 = api.java.lang.Math.max(i13, i14);
                    ((api.android.graphics.Rect) o4).bottom = i13;
                    block = 17; continue;
                case 16:
                    i13 = ((api.android.graphics.Rect) o4).top;
                    i14 = ((api.android.graphics.Rect) o5).bottom;
                    i13 = api.java.lang.Math.max(i13, i14);
                    ((api.android.graphics.Rect) o4).top = i13;
                case 17:
                    i12 = i12 & 7;
                    i13 = 3;
                    if (i12 == i13) { block = 21; continue; }
                case 18:
                    i13 = 5;
                    if (i12 == i13) { block = 20; continue; }
                case 19:
                    block = 22; continue;
                case 20:
                    i12 = ((api.android.graphics.Rect) o4).right;
                    i13 = ((api.android.view.View) self).getWidth();
                    i14 = ((api.android.graphics.Rect) o5).left;
                    i13 = i13 - i14;
                    i12 = api.java.lang.Math.max(i12, i13);
                    ((api.android.graphics.Rect) o4).right = i12;
                    block = 22; continue;
                case 21:
                    i12 = ((api.android.graphics.Rect) o4).left;
                    i13 = ((api.android.graphics.Rect) o5).right;
                    i12 = api.java.lang.Math.max(i12, i13);
                    ((api.android.graphics.Rect) o4).left = i12;
                case 22:
                    i10 = ((api.androidx.coordinatorlayout.widget.CoordinatorLayout$LayoutParams) o10).dodgeInsetEdges;
                    if (i10 == 0) { block = 25; continue; }
                case 23:
                    i10 = ((api.android.view.View) o9).getVisibility();
                    if (i10 != 0) { block = 25; continue; }
                case 24:
                    ((api.androidx.coordinatorlayout.widget.CoordinatorLayout) o0).offsetChildByInset(o9, o4, i2);
                case 25:
                    i10 = 2;
                    if (i1 == i10) { block = 29; continue; }
                case 26:
                    ((api.androidx.coordinatorlayout.widget.CoordinatorLayout) o0).getLastChildRect(o9, o6);
                    i12 = ((api.android.graphics.Rect) o6).$equals(o5);
                    if (i12 == 0) { block = 28; continue; }
                case 27:
                    block = 42; continue;
                case 28:
                    ((api.androidx.coordinatorlayout.widget.CoordinatorLayout) o0).recordLastChildRect(o9, o5);
                case 29:
                    i12 = i8 + 1;
                case 30:
                    if (i12 >= i3) { block = 42; continue; }
                case 31:
                    o13 = ((api.androidx.coordinatorlayout.widget.CoordinatorLayout) o0).mDependencySortedChildren;
                    o13 = ((api.java.util.List) o13).get(i12);
                    o13 = bridge.Runtime.cast(o13, api.android.view.View.class);
                    o14 = ((api.android.view.View) o13).getLayoutParams();
                    o14 = bridge.Runtime.cast(o14, api.androidx.coordinatorlayout.widget.CoordinatorLayout$LayoutParams.class);
                    o15 = ((api.androidx.coordinatorlayout.widget.CoordinatorLayout$LayoutParams) o14).getBehavior();
                    if (o15 == null) { block = 41; continue; }
                case 32:
                    i16 = ((api.androidx.coordinatorlayout.widget.CoordinatorLayout$Behavior) o15).layoutDependsOn(o0, o13, o9);
                    if (i16 == 0) { block = 41; continue; }
                case 33:
                    if (i1 != 0) { block = 36; continue; }
                case 34:
                    i16 = ((api.androidx.coordinatorlayout.widget.CoordinatorLayout$LayoutParams) o14).getChangedAfterNestedScroll();
                    if (i16 == 0) { block = 36; continue; }
                case 35:
                    ((api.androidx.coordinatorlayout.widget.CoordinatorLayout$LayoutParams) o14).resetChangedAfterNestedScroll();
                    block = 41; continue;
                case 36:
                    if (i1 == i10) { block = 38; continue; }
                case 37:
                    i13 = ((api.androidx.coordinatorlayout.widget.CoordinatorLayout$Behavior) o15).onDependentViewChanged(o0, o13, o9);
                    block = 39; continue;
                case 38:
                    ((api.androidx.coordinatorlayout.widget.CoordinatorLayout$Behavior) o15).onDependentViewRemoved(o0, o13, o9);
                    i13 = i11;
                case 39:
                    if (i1 != i11) { block = 41; continue; }
                case 40:
                    ((api.androidx.coordinatorlayout.widget.CoordinatorLayout$LayoutParams) o14).setChangedAfterNestedScroll(i13);
                case 41:
                    i12 = i12 + 1;
                    block = 30; continue;
                case 42:
                    i8 = i8 + 1;
                    block = 1; continue;
                case 43:
                    api.androidx.coordinatorlayout.widget.CoordinatorLayout.releaseTempRect(o4);
                    api.androidx.coordinatorlayout.widget.CoordinatorLayout.releaseTempRect(o5);
                    api.androidx.coordinatorlayout.widget.CoordinatorLayout.releaseTempRect(o6);
                    return;
            }
        }
    }

    /** onDetachedFromWindow()V */
    public static void onDetachedFromWindow(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.android.view.ViewGroup) self).$parent$onDetachedFromWindow();
                    i0 = 0;
                    o0 = null;
                    ((api.androidx.coordinatorlayout.widget.CoordinatorLayout) self).resetTouchBehaviors(i0);
                    i1 = ((api.androidx.coordinatorlayout.widget.CoordinatorLayout) self).mNeedsPreDrawListener;
                    if (i1 == 0) { block = 3; continue; }
                case 1:
                    o1 = ((api.androidx.coordinatorlayout.widget.CoordinatorLayout) self).mOnPreDrawListener;
                    if (o1 == null) { block = 3; continue; }
                case 2:
                    o1 = ((api.android.view.View) self).getViewTreeObserver();
                    o2 = ((api.androidx.coordinatorlayout.widget.CoordinatorLayout) self).mOnPreDrawListener;
                    ((api.android.view.ViewTreeObserver) o1).removeOnPreDrawListener(o2);
                case 3:
                    o1 = ((api.androidx.coordinatorlayout.widget.CoordinatorLayout) self).mNestedScrollingTarget;
                    if (o1 == null) { block = 5; continue; }
                case 4:
                    ((api.androidx.coordinatorlayout.widget.CoordinatorLayout) self).onStopNestedScroll(o1);
                case 5:
                    ((api.androidx.coordinatorlayout.widget.CoordinatorLayout) self).mIsAttachedToWindow = i0;
                    return;
            }
        }
    }

    /** onDraw(Landroid/graphics/Canvas;)V */
    public static void onDraw(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.android.view.View) self).$parent$onDraw(arg1);
                    i0 = ((api.androidx.coordinatorlayout.widget.CoordinatorLayout) self).mDrawStatusBarBackground;
                    if (i0 == 0) { block = 7; continue; }
                case 1:
                    o0 = ((api.androidx.coordinatorlayout.widget.CoordinatorLayout) self).mStatusBarBackground;
                    if (o0 == null) { block = 7; continue; }
                case 2:
                    o0 = ((api.androidx.coordinatorlayout.widget.CoordinatorLayout) self).mLastInsets;
                    i1 = 0;
                    o1 = null;
                    if (o0 == null) { block = 4; continue; }
                case 3:
                    i0 = ((api.androidx.core.view.WindowInsetsCompat) o0).getSystemWindowInsetTop();
                    block = 5; continue;
                case 4:
                    i0 = i1;
                case 5:
                    if (i0 <= 0) { block = 7; continue; }
                case 6:
                    o2 = ((api.androidx.coordinatorlayout.widget.CoordinatorLayout) self).mStatusBarBackground;
                    i3 = ((api.android.view.View) self).getWidth();
                    ((api.android.graphics.drawable.Drawable) o2).setBounds(i1, i1, i3, i0);
                    o0 = ((api.androidx.coordinatorlayout.widget.CoordinatorLayout) self).mStatusBarBackground;
                    ((api.android.graphics.drawable.Drawable) o0).draw(arg1);
                case 7:
                    return;
            }
        }
    }

    /** onInterceptTouchEvent(Landroid/view/MotionEvent;)Z */
    public static int onInterceptTouchEvent(Object self, Object arg1) throws Throwable {
        Object o2 = null;
        int i0 = 0, i1 = 0, i2 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.android.view.MotionEvent) arg1).getActionMasked();
                    i1 = 1;
                    if (i0 != 0) { block = 2; continue; }
                case 1:
                    ((api.androidx.coordinatorlayout.widget.CoordinatorLayout) self).resetTouchBehaviors(i1);
                case 2:
                    i2 = 0;
                    o2 = null;
                    iA1 = ((api.androidx.coordinatorlayout.widget.CoordinatorLayout) self).performIntercept(arg1, i2);
                    if (i0 == i1) { block = 4; continue; }
                case 3:
                    i2 = 3;
                    if (i0 != i2) { block = 5; continue; }
                case 4:
                    ((api.androidx.coordinatorlayout.widget.CoordinatorLayout) self).resetTouchBehaviors(i1);
                case 5:
                    return iA1;
            }
        }
    }

    /** onLayout(ZIIII)V */
    public static void onLayout(Object self, int arg1, int arg2, int arg3, int arg4, int arg5) throws Throwable {
        Object oA2 = null, oA3 = null, oA4 = null, oA5 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg1 = api.androidx.core.view.ViewCompat.getLayoutDirection(self);
                    oA2 = ((api.androidx.coordinatorlayout.widget.CoordinatorLayout) self).mDependencySortedChildren;
                    arg2 = ((api.java.util.List) oA2).size();
                    arg3 = 0;
                    oA3 = null;
                case 1:
                    if (arg3 >= arg2) { block = 8; continue; }
                case 2:
                    oA4 = ((api.androidx.coordinatorlayout.widget.CoordinatorLayout) self).mDependencySortedChildren;
                    oA4 = ((api.java.util.List) oA4).get(arg3);
                    oA4 = bridge.Runtime.cast(oA4, api.android.view.View.class);
                    arg5 = ((api.android.view.View) oA4).getVisibility();
                    i0 = 8;
                    if (arg5 != i0) { block = 4; continue; }
                case 3:
                    block = 7; continue;
                case 4:
                    oA5 = ((api.android.view.View) oA4).getLayoutParams();
                    oA5 = bridge.Runtime.cast(oA5, api.androidx.coordinatorlayout.widget.CoordinatorLayout$LayoutParams.class);
                    oA5 = ((api.androidx.coordinatorlayout.widget.CoordinatorLayout$LayoutParams) oA5).getBehavior();
                    if (oA5 == null) { block = 6; continue; }
                case 5:
                    arg5 = ((api.androidx.coordinatorlayout.widget.CoordinatorLayout$Behavior) oA5).onLayoutChild(self, oA4, arg1);
                    if (arg5 != 0) { block = 7; continue; }
                case 6:
                    ((api.androidx.coordinatorlayout.widget.CoordinatorLayout) self).onLayoutChild(oA4, arg1);
                case 7:
                    arg3 = arg3 + 1;
                    block = 1; continue;
                case 8:
                    return;
            }
        }
    }

    /** onLayoutChild(Landroid/view/View;I)V */
    public static void onLayoutChild(Object self, Object arg1, int arg2) throws Throwable {
        Object o0 = null, o1 = null, oA2 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.android.view.View) arg1).getLayoutParams();
                    o0 = bridge.Runtime.cast(o0, api.androidx.coordinatorlayout.widget.CoordinatorLayout$LayoutParams.class);
                    i1 = ((api.androidx.coordinatorlayout.widget.CoordinatorLayout$LayoutParams) o0).checkAnchorChanged();
                    if (i1 != 0) { block = 7; continue; }
                case 1:
                    o1 = ((api.androidx.coordinatorlayout.widget.CoordinatorLayout$LayoutParams) o0).mAnchorView;
                    if (o1 == null) { block = 3; continue; }
                case 2:
                    ((api.androidx.coordinatorlayout.widget.CoordinatorLayout) self).layoutChildWithAnchor(arg1, o1, arg2);
                    block = 6; continue;
                case 3:
                    i0 = ((api.androidx.coordinatorlayout.widget.CoordinatorLayout$LayoutParams) o0).keyline;
                    if (i0 < 0) { block = 5; continue; }
                case 4:
                    ((api.androidx.coordinatorlayout.widget.CoordinatorLayout) self).layoutChildWithKeyline(arg1, i0, arg2);
                    block = 6; continue;
                case 5:
                    ((api.androidx.coordinatorlayout.widget.CoordinatorLayout) self).layoutChild(arg1, arg2);
                case 6:
                    return;
                case 7:
                    arg1 = api.java.lang.IllegalStateException.$allocate();
                    oA2 = "An anchor may not be changed after CoordinatorLayout measurement begins before layout is complete.";
                    ((api.java.lang.IllegalStateException) arg1).$init(oA2);
                    throw (Throwable) arg1;
            }
        }
    }

    /** onMeasure(II)V */
    public static void onMeasure(Object self, int arg1, int arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o5 = null, o7 = null, o11 = null, o12 = null, o19 = null, o20 = null, o24 = null, o26 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i8 = 0, i9 = 0, i10 = 0, i11 = 0, i12 = 0, i13 = 0, i14 = 0, i15 = 0, i16 = 0, i17 = 0, i18 = 0, i19 = 0, i21 = 0, i22 = 0, i23 = 0, i24 = 0, i25 = 0, i27 = 0, i28 = 0, i29 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o7 = self;
                    ((api.androidx.coordinatorlayout.widget.CoordinatorLayout) self).prepareChildren();
                    ((api.androidx.coordinatorlayout.widget.CoordinatorLayout) self).ensurePreDrawListener();
                    i8 = ((api.android.view.View) self).getPaddingLeft();
                    i0 = ((api.android.view.View) self).getPaddingTop();
                    i9 = ((api.android.view.View) self).getPaddingRight();
                    i1 = ((api.android.view.View) self).getPaddingBottom();
                    i10 = api.androidx.core.view.ViewCompat.getLayoutDirection(self);
                    i2 = 1;
                    if (i10 != i2) { block = 2; continue; }
                case 1:
                    i12 = i2;
                    block = 3; continue;
                case 2:
                    i12 = 0;
                    o12 = null;
                case 3:
                    i13 = api.android.view.View$MeasureSpec.getMode(arg1);
                    i14 = api.android.view.View$MeasureSpec.getSize(arg1);
                    i15 = api.android.view.View$MeasureSpec.getMode(arg2);
                    i16 = api.android.view.View$MeasureSpec.getSize(arg2);
                    i17 = i8 + i9;
                    i18 = i0 + i1;
                    i0 = ((api.androidx.coordinatorlayout.widget.CoordinatorLayout) self).getSuggestedMinimumWidth();
                    i1 = ((api.androidx.coordinatorlayout.widget.CoordinatorLayout) self).getSuggestedMinimumHeight();
                    o3 = ((api.androidx.coordinatorlayout.widget.CoordinatorLayout) o7).mLastInsets;
                    if (o3 == null) { block = 6; continue; }
                case 4:
                    i3 = api.androidx.core.view.ViewCompat.getFitsSystemWindows(self);
                    if (i3 == 0) { block = 6; continue; }
                case 5:
                    i19 = i2;
                    block = 7; continue;
                case 6:
                    i19 = 0;
                    o19 = null;
                case 7:
                    o2 = ((api.androidx.coordinatorlayout.widget.CoordinatorLayout) o7).mDependencySortedChildren;
                    i6 = ((api.java.util.List) o2).size();
                    i5 = i0;
                    i4 = i1;
                    i2 = 0;
                    o2 = null;
                    i3 = 0;
                    o3 = null;
                case 8:
                    if (i3 >= i6) { block = 37; continue; }
                case 9:
                    o0 = ((api.androidx.coordinatorlayout.widget.CoordinatorLayout) o7).mDependencySortedChildren;
                    o0 = ((api.java.util.List) o0).get(i3);
                    o20 = o0;
                    o20 = bridge.Runtime.cast(o20, api.android.view.View.class);
                    i0 = ((api.android.view.View) o20).getVisibility();
                    i1 = 8;
                    if (i0 != i1) { block = 11; continue; }
                case 10:
                    i22 = i3;
                    i29 = i6;
                    i28 = i8;
                    block = 36; continue;
                case 11:
                    o0 = ((api.android.view.View) o20).getLayoutParams();
                    o1 = o0;
                    o1 = bridge.Runtime.cast(o1, api.androidx.coordinatorlayout.widget.CoordinatorLayout$LayoutParams.class);
                    i0 = ((api.androidx.coordinatorlayout.widget.CoordinatorLayout$LayoutParams) o1).keyline;
                    if (i0 < 0) { block = 24; continue; }
                case 12:
                    if (i13 == 0) { block = 24; continue; }
                case 13:
                    i0 = ((api.androidx.coordinatorlayout.widget.CoordinatorLayout) o7).getKeyline(i0);
                    i11 = ((api.androidx.coordinatorlayout.widget.CoordinatorLayout$LayoutParams) o1).gravity;
                    i11 = api.androidx.coordinatorlayout.widget.CoordinatorLayout.resolveKeylineGravity(i11);
                    i11 = api.androidx.core.view.GravityCompat.getAbsoluteGravity(i11, i10);
                    i11 = i11 & 7;
                    i22 = i2;
                    i2 = 3;
                    if (i11 != i2) { block = 15; continue; }
                case 14:
                    if (i12 == 0) { block = 17; continue; }
                case 15:
                    i2 = 5;
                    if (i11 != i2) { block = 18; continue; }
                case 16:
                    if (i12 == 0) { block = 18; continue; }
                case 17:
                    i2 = i14 - i9;
                    i2 = i2 - i0;
                    i0 = 0;
                    o0 = null;
                    i2 = api.java.lang.Math.max(i0, i2);
                    i11 = i0;
                    i21 = i2;
                    block = 26; continue;
                case 18:
                    if (i11 != i2) { block = 20; continue; }
                case 19:
                    if (i12 == 0) { block = 22; continue; }
                case 20:
                    i2 = 3;
                    if (i11 != i2) { block = 23; continue; }
                case 21:
                    if (i12 == 0) { block = 23; continue; }
                case 22:
                    i0 = i0 - i8;
                    i11 = 0;
                    o11 = null;
                    i0 = api.java.lang.Math.max(i11, i0);
                    i21 = i0;
                    block = 26; continue;
                case 23:
                    i11 = 0;
                    o11 = null;
                    block = 25; continue;
                case 24:
                    i22 = i2;
                    block = 23; continue;
                case 25:
                    i21 = i11;
                case 26:
                    if (i19 == 0) { block = 29; continue; }
                case 27:
                    i0 = api.androidx.core.view.ViewCompat.getFitsSystemWindows(o20);
                    if (i0 != 0) { block = 29; continue; }
                case 28:
                    o0 = ((api.androidx.coordinatorlayout.widget.CoordinatorLayout) o7).mLastInsets;
                    i0 = ((api.androidx.core.view.WindowInsetsCompat) o0).getSystemWindowInsetLeft();
                    o2 = ((api.androidx.coordinatorlayout.widget.CoordinatorLayout) o7).mLastInsets;
                    i2 = ((api.androidx.core.view.WindowInsetsCompat) o2).getSystemWindowInsetRight();
                    i0 = i0 + i2;
                    o2 = ((api.androidx.coordinatorlayout.widget.CoordinatorLayout) o7).mLastInsets;
                    i2 = ((api.androidx.core.view.WindowInsetsCompat) o2).getSystemWindowInsetTop();
                    o11 = ((api.androidx.coordinatorlayout.widget.CoordinatorLayout) o7).mLastInsets;
                    i11 = ((api.androidx.core.view.WindowInsetsCompat) o11).getSystemWindowInsetBottom();
                    i2 = i2 + i11;
                    i0 = i14 - i0;
                    i0 = api.android.view.View$MeasureSpec.makeMeasureSpec(i0, i13);
                    i2 = i16 - i2;
                    i2 = api.android.view.View$MeasureSpec.makeMeasureSpec(i2, i15);
                    i11 = i0;
                    i23 = i2;
                    block = 30; continue;
                case 29:
                    i11 = arg1;
                    i23 = arg2;
                case 30:
                    o0 = ((api.androidx.coordinatorlayout.widget.CoordinatorLayout$LayoutParams) o1).getBehavior();
                    if (o0 == null) { block = 33; continue; }
                case 31:
                    i24 = 0;
                    o24 = null;
                    o2 = o1;
                    o1 = self;
                    o26 = o2;
                    i25 = i22;
                    o2 = o20;
                    i22 = i3;
                    i3 = i11;
                    i27 = i4;
                    i4 = i21;
                    i28 = i8;
                    i8 = i5;
                    i5 = i23;
                    i29 = i6;
                    i6 = i24;
                    i0 = ((api.androidx.coordinatorlayout.widget.CoordinatorLayout$Behavior) o0).onMeasureChild(o1, o2, i3, i4, i5, i6);
                    if (i0 != 0) { block = 35; continue; }
                case 32:
                    block = 34; continue;
                case 33:
                    o26 = o1;
                    i27 = i4;
                    i29 = i6;
                    i28 = i8;
                    i25 = i22;
                    i22 = i3;
                    i8 = i5;
                case 34:
                    i5 = 0;
                    o5 = null;
                    o0 = self;
                    o1 = o20;
                    i2 = i11;
                    i3 = i21;
                    i4 = i23;
                    ((api.androidx.coordinatorlayout.widget.CoordinatorLayout) o0).onMeasureChild(o1, i2, i3, i4, i5);
                case 35:
                    i0 = ((api.android.view.View) o20).getMeasuredWidth();
                    i0 = i17 + i0;
                    o1 = o26;
                    i2 = ((api.android.view.ViewGroup$MarginLayoutParams) o1).leftMargin;
                    i0 = i0 + i2;
                    i2 = ((api.android.view.ViewGroup$MarginLayoutParams) o1).rightMargin;
                    i0 = i0 + i2;
                    i0 = api.java.lang.Math.max(i8, i0);
                    i2 = ((api.android.view.View) o20).getMeasuredHeight();
                    i2 = i18 + i2;
                    i3 = ((api.android.view.ViewGroup$MarginLayoutParams) o1).topMargin;
                    i2 = i2 + i3;
                    i1 = ((api.android.view.ViewGroup$MarginLayoutParams) o1).bottomMargin;
                    i2 = i2 + i1;
                    i1 = i27;
                    i1 = api.java.lang.Math.max(i1, i2);
                    i2 = ((api.android.view.View) o20).getMeasuredState();
                    i11 = i25;
                    i2 = api.android.view.View.combineMeasuredStates(i11, i2);
                    i5 = i0;
                    i4 = i1;
                case 36:
                    i3 = i22 + 1;
                    i8 = i28;
                    i6 = i29;
                    block = 8; continue;
                case 37:
                    i11 = i2;
                    i1 = i4;
                    i8 = i5;
                    i0 = -16777216;
                    i0 = i0 & i11;
                    i2 = arg1;
                    i0 = api.android.view.View.resolveSizeAndState(i8, i2, i0);
                    i2 = i11 << 16;
                    i3 = arg2;
                    i1 = api.android.view.View.resolveSizeAndState(i1, i3, i2);
                    ((api.android.view.View) o7).setMeasuredDimension(i0, i1);
                    return;
            }
        }
    }

    /** onMeasureChild(Landroid/view/View;IIII)V */
    public static void onMeasureChild(Object self, Object arg1, int arg2, int arg3, int arg4, int arg5) throws Throwable {
        ((api.android.view.ViewGroup) self).measureChildWithMargins(arg1, arg2, arg3, arg4, arg5);
        return;
    }

    /** onNestedFling(Landroid/view/View;FFZ)Z */
    public static int onNestedFling(Object self, Object arg1, float arg2, float arg3, int arg4) throws Throwable {
        int bits2 = Float.floatToRawIntBits(arg2);
        int bits3 = Float.floatToRawIntBits(arg3);
        Object o1 = null, o4 = null, o5 = null, o6 = null, o7 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i8 = 0, i9 = 0, i10 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.android.view.ViewGroup) self).getChildCount();
                    i1 = 0;
                    o1 = null;
                    i2 = i1;
                    i3 = i2;
                case 1:
                    if (i2 >= i0) { block = 9; continue; }
                case 2:
                    o6 = ((api.android.view.ViewGroup) self).getChildAt(i2);
                    i4 = ((api.android.view.View) o6).getVisibility();
                    i5 = 8;
                    if (i4 != i5) { block = 4; continue; }
                case 3:
                    block = 8; continue;
                case 4:
                    o4 = ((api.android.view.View) o6).getLayoutParams();
                    o4 = bridge.Runtime.cast(o4, api.androidx.coordinatorlayout.widget.CoordinatorLayout$LayoutParams.class);
                    i5 = ((api.androidx.coordinatorlayout.widget.CoordinatorLayout$LayoutParams) o4).isNestedScrollAccepted(i1);
                    if (i5 != 0) { block = 6; continue; }
                case 5:
                    block = 8; continue;
                case 6:
                    o4 = ((api.androidx.coordinatorlayout.widget.CoordinatorLayout$LayoutParams) o4).getBehavior();
                    if (o4 == null) { block = 8; continue; }
                case 7:
                    o5 = self;
                    o7 = arg1;
                    i8 = bits2;
                    i9 = bits3;
                    i10 = arg4;
                    i4 = ((api.androidx.coordinatorlayout.widget.CoordinatorLayout$Behavior) o4).onNestedFling(o5, o6, o7, Float.intBitsToFloat(i8), Float.intBitsToFloat(i9), i10);
                    i3 = i3 | i4;
                case 8:
                    i2 = i2 + 1;
                    block = 1; continue;
                case 9:
                    if (i3 == 0) { block = 11; continue; }
                case 10:
                    iA1 = 1;
                    ((api.androidx.coordinatorlayout.widget.CoordinatorLayout) self).onChildViewsChanged(iA1);
                case 11:
                    return i3;
            }
        }
    }

    /** onNestedPreFling(Landroid/view/View;FF)Z */
    public static int onNestedPreFling(Object self, Object arg1, float arg2, float arg3) throws Throwable {
        int bits2 = Float.floatToRawIntBits(arg2);
        int bits3 = Float.floatToRawIntBits(arg3);
        Object o1 = null, o4 = null, o5 = null, o6 = null, o7 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i8 = 0, i9 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.android.view.ViewGroup) self).getChildCount();
                    i1 = 0;
                    o1 = null;
                    i2 = i1;
                    i3 = i2;
                case 1:
                    if (i2 >= i0) { block = 9; continue; }
                case 2:
                    o6 = ((api.android.view.ViewGroup) self).getChildAt(i2);
                    i4 = ((api.android.view.View) o6).getVisibility();
                    i5 = 8;
                    if (i4 != i5) { block = 4; continue; }
                case 3:
                    block = 8; continue;
                case 4:
                    o4 = ((api.android.view.View) o6).getLayoutParams();
                    o4 = bridge.Runtime.cast(o4, api.androidx.coordinatorlayout.widget.CoordinatorLayout$LayoutParams.class);
                    i5 = ((api.androidx.coordinatorlayout.widget.CoordinatorLayout$LayoutParams) o4).isNestedScrollAccepted(i1);
                    if (i5 != 0) { block = 6; continue; }
                case 5:
                    block = 8; continue;
                case 6:
                    o4 = ((api.androidx.coordinatorlayout.widget.CoordinatorLayout$LayoutParams) o4).getBehavior();
                    if (o4 == null) { block = 8; continue; }
                case 7:
                    o5 = self;
                    o7 = arg1;
                    i8 = bits2;
                    i9 = bits3;
                    i4 = ((api.androidx.coordinatorlayout.widget.CoordinatorLayout$Behavior) o4).onNestedPreFling(o5, o6, o7, Float.intBitsToFloat(i8), Float.intBitsToFloat(i9));
                    i3 = i3 | i4;
                case 8:
                    i2 = i2 + 1;
                    block = 1; continue;
                case 9:
                    return i3;
            }
        }
    }

    /** onNestedPreScroll(Landroid/view/View;II[I)V */
    public static void onNestedPreScroll(Object self, Object arg1, int arg2, int arg3, Object arg4) throws Throwable {
        Object o0 = null, o1 = null, o4 = null, o5 = null;
        int i2 = 0, i3 = 0, i5 = 0;
        i5 = 0;
        o5 = null;
        o0 = self;
        o1 = arg1;
        i2 = arg2;
        i3 = arg3;
        o4 = arg4;
        ((api.androidx.coordinatorlayout.widget.CoordinatorLayout) o0).onNestedPreScroll(o1, i2, i3, o4, i5);
        return;
    }

    /** onNestedPreScroll(Landroid/view/View;II[II)V */
    public static void onNestedPreScroll$2(Object self, Object arg1, int arg2, int arg3, Object arg4, int arg5) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o6 = null, o8 = null, o10 = null;
        int i0 = 0, i1 = 0, i3 = 0, i4 = 0, i5 = 0, i7 = 0, i9 = 0, i10 = 0, i11 = 0, i12 = 0, i13 = 0, i14 = 0, i15 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o8 = self;
                    i9 = ((api.android.view.ViewGroup) self).getChildCount();
                    i10 = 0;
                    o10 = null;
                    i0 = i10;
                    i11 = i0;
                    i12 = i11;
                    i13 = i12;
                case 1:
                    i14 = 1;
                    if (i11 >= i9) { block = 17; continue; }
                case 2:
                    o2 = ((api.android.view.ViewGroup) o8).getChildAt(i11);
                    i1 = ((api.android.view.View) o2).getVisibility();
                    i3 = 8;
                    if (i1 != i3) { block = 4; continue; }
                case 3:
                    i15 = arg5;
                    block = 16; continue;
                case 4:
                    o1 = ((api.android.view.View) o2).getLayoutParams();
                    o1 = bridge.Runtime.cast(o1, api.androidx.coordinatorlayout.widget.CoordinatorLayout$LayoutParams.class);
                    i15 = arg5;
                    i3 = ((api.androidx.coordinatorlayout.widget.CoordinatorLayout$LayoutParams) o1).isNestedScrollAccepted(i15);
                    if (i3 != 0) { block = 6; continue; }
                case 5:
                    block = 16; continue;
                case 6:
                    o1 = ((api.androidx.coordinatorlayout.widget.CoordinatorLayout$LayoutParams) o1).getBehavior();
                    if (o1 == null) { block = 16; continue; }
                case 7:
                    o6 = ((api.androidx.coordinatorlayout.widget.CoordinatorLayout) o8).mBehaviorConsumed;
                    ((int[]) o6)[i10] = i10;
                    ((int[]) o6)[i14] = i10;
                    o0 = o1;
                    o1 = self;
                    o3 = arg1;
                    i4 = arg2;
                    i5 = arg3;
                    i7 = arg5;
                    ((api.androidx.coordinatorlayout.widget.CoordinatorLayout$Behavior) o0).onNestedPreScroll(o1, o2, o3, i4, i5, o6, i7);
                    o0 = ((api.androidx.coordinatorlayout.widget.CoordinatorLayout) o8).mBehaviorConsumed;
                    if (arg2 <= 0) { block = 10; continue; }
                case 8:
                    i0 = ((int[]) o0)[i10];
                    i0 = api.java.lang.Math.max(i12, i0);
                case 9:
                    i12 = i0;
                    block = 11; continue;
                case 10:
                    i0 = ((int[]) o0)[i10];
                    i0 = api.java.lang.Math.min(i12, i0);
                    block = 9; continue;
                case 11:
                    o0 = ((api.androidx.coordinatorlayout.widget.CoordinatorLayout) o8).mBehaviorConsumed;
                    if (arg3 <= 0) { block = 14; continue; }
                case 12:
                    i0 = ((int[]) o0)[i14];
                    i0 = api.java.lang.Math.max(i13, i0);
                case 13:
                    i13 = i0;
                    block = 15; continue;
                case 14:
                    i0 = ((int[]) o0)[i14];
                    i0 = api.java.lang.Math.min(i13, i0);
                    block = 13; continue;
                case 15:
                    i0 = i14;
                case 16:
                    i11 = i11 + 1;
                    block = 1; continue;
                case 17:
                    ((int[]) arg4)[i10] = i12;
                    ((int[]) arg4)[i14] = i13;
                    if (i0 == 0) { block = 19; continue; }
                case 18:
                    ((api.androidx.coordinatorlayout.widget.CoordinatorLayout) o8).onChildViewsChanged(i14);
                case 19:
                    return;
            }
        }
    }

    /** onNestedScroll(Landroid/view/View;IIII)V */
    public static void onNestedScroll(Object self, Object arg1, int arg2, int arg3, int arg4, int arg5) throws Throwable {
        Object o0 = null, o1 = null, o6 = null;
        int i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0;
        i6 = 0;
        o6 = null;
        o0 = self;
        o1 = arg1;
        i2 = arg2;
        i3 = arg3;
        i4 = arg4;
        i5 = arg5;
        ((api.androidx.coordinatorlayout.widget.CoordinatorLayout) o0).onNestedScroll(o1, i2, i3, i4, i5, i6);
        return;
    }

    /** onNestedScroll(Landroid/view/View;IIIII)V */
    public static void onNestedScroll$2(Object self, Object arg1, int arg2, int arg3, int arg4, int arg5, int arg6) throws Throwable {
        Object o0 = null, o1 = null, o6 = null, o7 = null;
        int i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0;
        i6 = 0;
        o6 = null;
        o7 = ((api.androidx.coordinatorlayout.widget.CoordinatorLayout) self).mNestedScrollingV2ConsumedCompat;
        o0 = self;
        o1 = arg1;
        i2 = arg2;
        i3 = arg3;
        i4 = arg4;
        i5 = arg5;
        ((api.androidx.coordinatorlayout.widget.CoordinatorLayout) o0).onNestedScroll(o1, i2, i3, i4, i5, i6, o7);
        return;
    }

    /** onNestedScroll(Landroid/view/View;IIIII[I)V */
    public static void onNestedScroll$3(Object self, Object arg1, int arg2, int arg3, int arg4, int arg5, int arg6, Object arg7) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o7 = null, o9 = null, o10 = null, o12 = null, o16 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0, i8 = 0, i9 = 0, i11 = 0, i12 = 0, i13 = 0, i14 = 0, i15 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o10 = self;
                    i11 = ((api.android.view.ViewGroup) self).getChildCount();
                    i12 = 0;
                    o12 = null;
                    i0 = i12;
                    i13 = i0;
                    i14 = i13;
                    i15 = i14;
                case 1:
                    i9 = 1;
                    if (i13 >= i11) { block = 17; continue; }
                case 2:
                    o2 = ((api.android.view.ViewGroup) o10).getChildAt(i13);
                    i1 = ((api.android.view.View) o2).getVisibility();
                    i3 = 8;
                    if (i1 != i3) { block = 4; continue; }
                case 3:
                    block = 16; continue;
                case 4:
                    o1 = ((api.android.view.View) o2).getLayoutParams();
                    o1 = bridge.Runtime.cast(o1, api.androidx.coordinatorlayout.widget.CoordinatorLayout$LayoutParams.class);
                    i8 = arg6;
                    i3 = ((api.androidx.coordinatorlayout.widget.CoordinatorLayout$LayoutParams) o1).isNestedScrollAccepted(i8);
                    if (i3 != 0) { block = 6; continue; }
                case 5:
                    block = 16; continue;
                case 6:
                    o1 = ((api.androidx.coordinatorlayout.widget.CoordinatorLayout$LayoutParams) o1).getBehavior();
                    if (o1 == null) { block = 16; continue; }
                case 7:
                    o7 = ((api.androidx.coordinatorlayout.widget.CoordinatorLayout) o10).mBehaviorConsumed;
                    ((int[]) o7)[i12] = i12;
                    ((int[]) o7)[i9] = i12;
                    o0 = o1;
                    o1 = self;
                    o3 = arg1;
                    i4 = arg2;
                    i5 = arg3;
                    i6 = arg4;
                    o16 = o7;
                    i7 = arg5;
                    i8 = arg6;
                    o9 = o16;
                    ((api.androidx.coordinatorlayout.widget.CoordinatorLayout$Behavior) o0).onNestedScroll(o1, o2, o3, i4, i5, i6, i7, i8, o9);
                    o0 = ((api.androidx.coordinatorlayout.widget.CoordinatorLayout) o10).mBehaviorConsumed;
                    if (arg4 <= 0) { block = 10; continue; }
                case 8:
                    i0 = ((int[]) o0)[i12];
                    i0 = api.java.lang.Math.max(i14, i0);
                case 9:
                    i14 = i0;
                    block = 11; continue;
                case 10:
                    i0 = ((int[]) o0)[i12];
                    i0 = api.java.lang.Math.min(i14, i0);
                    block = 9; continue;
                case 11:
                    if (arg5 <= 0) { block = 14; continue; }
                case 12:
                    o0 = ((api.androidx.coordinatorlayout.widget.CoordinatorLayout) o10).mBehaviorConsumed;
                    i1 = 1;
                    i0 = ((int[]) o0)[i1];
                    i0 = api.java.lang.Math.max(i15, i0);
                case 13:
                    i15 = i0;
                    block = 15; continue;
                case 14:
                    i1 = 1;
                    o0 = ((api.androidx.coordinatorlayout.widget.CoordinatorLayout) o10).mBehaviorConsumed;
                    i0 = ((int[]) o0)[i1];
                    i0 = api.java.lang.Math.min(i15, i0);
                    block = 13; continue;
                case 15:
                    i0 = i1;
                case 16:
                    i13 = i13 + 1;
                    block = 1; continue;
                case 17:
                    i1 = i9;
                    i2 = ((int[]) arg7)[i12];
                    i2 = i2 + i14;
                    ((int[]) arg7)[i12] = i2;
                    i2 = ((int[]) arg7)[i1];
                    i2 = i2 + i15;
                    ((int[]) arg7)[i1] = i2;
                    if (i0 == 0) { block = 19; continue; }
                case 18:
                    ((api.androidx.coordinatorlayout.widget.CoordinatorLayout) o10).onChildViewsChanged(i1);
                case 19:
                    return;
            }
        }
    }

    /** onNestedScrollAccepted(Landroid/view/View;Landroid/view/View;I)V */
    public static void onNestedScrollAccepted(Object self, Object arg1, Object arg2, int arg3) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        ((api.androidx.coordinatorlayout.widget.CoordinatorLayout) self).onNestedScrollAccepted(arg1, arg2, arg3, i0);
        return;
    }

    /** onNestedScrollAccepted(Landroid/view/View;Landroid/view/View;II)V */
    public static void onNestedScrollAccepted$2(Object self, Object arg1, Object arg2, int arg3, int arg4) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null;
        int i0 = 0, i1 = 0, i3 = 0, i7 = 0, i8 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.coordinatorlayout.widget.CoordinatorLayout) self).mNestedScrollingParentHelper;
                    ((api.androidx.core.view.NestedScrollingParentHelper) o0).onNestedScrollAccepted(arg1, arg2, arg3, arg4);
                    ((api.androidx.coordinatorlayout.widget.CoordinatorLayout) self).mNestedScrollingTarget = arg2;
                    i0 = ((api.android.view.ViewGroup) self).getChildCount();
                    i1 = 0;
                    o1 = null;
                case 1:
                    if (i1 >= i0) { block = 7; continue; }
                case 2:
                    o4 = ((api.android.view.ViewGroup) self).getChildAt(i1);
                    o2 = ((api.android.view.View) o4).getLayoutParams();
                    o2 = bridge.Runtime.cast(o2, api.androidx.coordinatorlayout.widget.CoordinatorLayout$LayoutParams.class);
                    i3 = ((api.androidx.coordinatorlayout.widget.CoordinatorLayout$LayoutParams) o2).isNestedScrollAccepted(arg4);
                    if (i3 != 0) { block = 4; continue; }
                case 3:
                    block = 6; continue;
                case 4:
                    o2 = ((api.androidx.coordinatorlayout.widget.CoordinatorLayout$LayoutParams) o2).getBehavior();
                    if (o2 == null) { block = 6; continue; }
                case 5:
                    o3 = self;
                    o5 = arg1;
                    o6 = arg2;
                    i7 = arg3;
                    i8 = arg4;
                    ((api.androidx.coordinatorlayout.widget.CoordinatorLayout$Behavior) o2).onNestedScrollAccepted(o3, o4, o5, o6, i7, i8);
                case 6:
                    i1 = i1 + 1;
                    block = 1; continue;
                case 7:
                    return;
            }
        }
    }

    /** onRestoreInstanceState(Landroid/os/Parcelable;)V */
    public static void onRestoreInstanceState(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null;
        int i0 = 0, i1 = 0, i3 = 0, i5 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = (arg1 instanceof api.androidx.coordinatorlayout.widget.CoordinatorLayout$SavedState ? 1 : 0);
                    if (i0 != 0) { block = 2; continue; }
                case 1:
                    ((api.android.view.View) self).$parent$onRestoreInstanceState(arg1);
                    return;
                case 2:
                    arg1 = bridge.Runtime.cast(arg1, api.androidx.coordinatorlayout.widget.CoordinatorLayout$SavedState.class);
                    o0 = ((api.androidx.customview.view.AbsSavedState) arg1).getSuperState();
                    ((api.android.view.View) self).$parent$onRestoreInstanceState(o0);
                    arg1 = ((api.androidx.coordinatorlayout.widget.CoordinatorLayout$SavedState) arg1).behaviorStates;
                    i0 = ((api.android.view.ViewGroup) self).getChildCount();
                    i1 = 0;
                    o1 = null;
                case 3:
                    if (i1 >= i0) { block = 9; continue; }
                case 4:
                    o2 = ((api.android.view.ViewGroup) self).getChildAt(i1);
                    i3 = ((api.android.view.View) o2).getId();
                    o4 = ((api.androidx.coordinatorlayout.widget.CoordinatorLayout) self).getResolvedLayoutParams(o2);
                    o4 = ((api.androidx.coordinatorlayout.widget.CoordinatorLayout$LayoutParams) o4).getBehavior();
                    i5 = -1;
                    if (i3 == i5) { block = 8; continue; }
                case 5:
                    if (o4 == null) { block = 8; continue; }
                case 6:
                    o3 = ((api.android.util.SparseArray) arg1).get(i3);
                    o3 = bridge.Runtime.cast(o3, api.android.os.Parcelable.class);
                    if (o3 == null) { block = 8; continue; }
                case 7:
                    ((api.androidx.coordinatorlayout.widget.CoordinatorLayout$Behavior) o4).onRestoreInstanceState(self, o2, o3);
                case 8:
                    i1 = i1 + 1;
                    block = 3; continue;
                case 9:
                    return;
            }
        }
    }

    /** onSaveInstanceState()Landroid/os/Parcelable; */
    public static Object onSaveInstanceState(Object self) throws Throwable {
        Object o0 = null, o1 = null, o3 = null, o4 = null, o6 = null;
        int i2 = 0, i3 = 0, i5 = 0, i7 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.androidx.coordinatorlayout.widget.CoordinatorLayout$SavedState.$allocate();
                    o1 = ((api.android.view.View) self).$parent$onSaveInstanceState();
                    ((api.androidx.coordinatorlayout.widget.CoordinatorLayout$SavedState) o0).$init(o1);
                    o1 = api.android.util.SparseArray.$allocate();
                    ((api.android.util.SparseArray) o1).$init();
                    i2 = ((api.android.view.ViewGroup) self).getChildCount();
                    i3 = 0;
                    o3 = null;
                case 1:
                    if (i3 >= i2) { block = 7; continue; }
                case 2:
                    o4 = ((api.android.view.ViewGroup) self).getChildAt(i3);
                    i5 = ((api.android.view.View) o4).getId();
                    o6 = ((api.android.view.View) o4).getLayoutParams();
                    o6 = bridge.Runtime.cast(o6, api.androidx.coordinatorlayout.widget.CoordinatorLayout$LayoutParams.class);
                    o6 = ((api.androidx.coordinatorlayout.widget.CoordinatorLayout$LayoutParams) o6).getBehavior();
                    i7 = -1;
                    if (i5 == i7) { block = 6; continue; }
                case 3:
                    if (o6 == null) { block = 6; continue; }
                case 4:
                    o4 = ((api.androidx.coordinatorlayout.widget.CoordinatorLayout$Behavior) o6).onSaveInstanceState(self, o4);
                    if (o4 == null) { block = 6; continue; }
                case 5:
                    ((api.android.util.SparseArray) o1).append(i5, o4);
                case 6:
                    i3 = i3 + 1;
                    block = 1; continue;
                case 7:
                    ((api.androidx.coordinatorlayout.widget.CoordinatorLayout$SavedState) o0).behaviorStates = o1;
                    return o0;
            }
        }
    }

    /** onStartNestedScroll(Landroid/view/View;Landroid/view/View;I)Z */
    public static int onStartNestedScroll(Object self, Object arg1, Object arg2, int arg3) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA1 = 0;
        i0 = 0;
        o0 = null;
        iA1 = ((api.androidx.coordinatorlayout.widget.CoordinatorLayout) self).onStartNestedScroll(arg1, arg2, arg3, i0);
        return iA1;
    }

    /** onStartNestedScroll(Landroid/view/View;Landroid/view/View;II)Z */
    public static int onStartNestedScroll$2(Object self, Object arg1, Object arg2, int arg3, int arg4) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o9 = null, o12 = null, o13 = null;
        int i0 = 0, i1 = 0, i5 = 0, i6 = 0, i7 = 0, i8 = 0, i9 = 0, i10 = 0, i11 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i7 = arg4;
                    i8 = ((api.android.view.ViewGroup) self).getChildCount();
                    i9 = 0;
                    o9 = null;
                    i10 = i9;
                    i11 = i10;
                case 1:
                    if (i10 >= i8) { block = 8; continue; }
                case 2:
                    o12 = self;
                    o2 = ((api.android.view.ViewGroup) self).getChildAt(i10);
                    i0 = ((api.android.view.View) o2).getVisibility();
                    i1 = 8;
                    if (i0 != i1) { block = 4; continue; }
                case 3:
                    block = 7; continue;
                case 4:
                    o0 = ((api.android.view.View) o2).getLayoutParams();
                    o13 = o0;
                    o13 = bridge.Runtime.cast(o13, api.androidx.coordinatorlayout.widget.CoordinatorLayout$LayoutParams.class);
                    o0 = ((api.androidx.coordinatorlayout.widget.CoordinatorLayout$LayoutParams) o13).getBehavior();
                    if (o0 == null) { block = 6; continue; }
                case 5:
                    o1 = self;
                    o3 = arg1;
                    o4 = arg2;
                    i5 = arg3;
                    i6 = arg4;
                    i0 = ((api.androidx.coordinatorlayout.widget.CoordinatorLayout$Behavior) o0).onStartNestedScroll(o1, o2, o3, o4, i5, i6);
                    i11 = i11 | i0;
                    ((api.androidx.coordinatorlayout.widget.CoordinatorLayout$LayoutParams) o13).setNestedScrollAccepted(i7, i0);
                    block = 7; continue;
                case 6:
                    ((api.androidx.coordinatorlayout.widget.CoordinatorLayout$LayoutParams) o13).setNestedScrollAccepted(i7, i9);
                case 7:
                    i10 = i10 + 1;
                    block = 1; continue;
                case 8:
                    o12 = self;
                    return i11;
            }
        }
    }

    /** onStopNestedScroll(Landroid/view/View;)V */
    public static void onStopNestedScroll(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        ((api.androidx.coordinatorlayout.widget.CoordinatorLayout) self).onStopNestedScroll(arg1, i0);
        return;
    }

    /** onStopNestedScroll(Landroid/view/View;I)V */
    public static void onStopNestedScroll$2(Object self, Object arg1, int arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null;
        int i0 = 0, i1 = 0, i4 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.coordinatorlayout.widget.CoordinatorLayout) self).mNestedScrollingParentHelper;
                    ((api.androidx.core.view.NestedScrollingParentHelper) o0).onStopNestedScroll(arg1, arg2);
                    i0 = ((api.android.view.ViewGroup) self).getChildCount();
                    i1 = 0;
                    o1 = null;
                case 1:
                    if (i1 >= i0) { block = 8; continue; }
                case 2:
                    o2 = ((api.android.view.ViewGroup) self).getChildAt(i1);
                    o3 = ((api.android.view.View) o2).getLayoutParams();
                    o3 = bridge.Runtime.cast(o3, api.androidx.coordinatorlayout.widget.CoordinatorLayout$LayoutParams.class);
                    i4 = ((api.androidx.coordinatorlayout.widget.CoordinatorLayout$LayoutParams) o3).isNestedScrollAccepted(arg2);
                    if (i4 != 0) { block = 4; continue; }
                case 3:
                    block = 7; continue;
                case 4:
                    o4 = ((api.androidx.coordinatorlayout.widget.CoordinatorLayout$LayoutParams) o3).getBehavior();
                    if (o4 == null) { block = 6; continue; }
                case 5:
                    ((api.androidx.coordinatorlayout.widget.CoordinatorLayout$Behavior) o4).onStopNestedScroll(self, o2, arg1, arg2);
                case 6:
                    ((api.androidx.coordinatorlayout.widget.CoordinatorLayout$LayoutParams) o3).resetNestedScroll(arg2);
                    ((api.androidx.coordinatorlayout.widget.CoordinatorLayout$LayoutParams) o3).resetChangedAfterNestedScroll();
                case 7:
                    i1 = i1 + 1;
                    block = 1; continue;
                case 8:
                    iA1 = 0;
                    arg1 = null;
                    ((api.androidx.coordinatorlayout.widget.CoordinatorLayout) self).mNestedScrollingTarget = arg1;
                    return;
            }
        }
    }

    /** onTouchEvent(Landroid/view/MotionEvent;)Z */
    public static int onTouchEvent(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o3 = null, o5 = null, o6 = null, o7 = null, o8 = null, o14 = null, o15 = null, o16 = null;
        int i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i8 = 0, i13 = 0, i14 = 0, i15 = 0, i16 = 0;
        long l9 = 0L, l11 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = self;
                    o1 = arg1;
                    i2 = ((api.android.view.MotionEvent) arg1).getActionMasked();
                    o3 = ((api.androidx.coordinatorlayout.widget.CoordinatorLayout) o0).mBehaviorTouchView;
                    i4 = 1;
                    i5 = 0;
                    o5 = null;
                    if (o3 != null) { block = 4; continue; }
                case 1:
                    i3 = ((api.androidx.coordinatorlayout.widget.CoordinatorLayout) o0).performIntercept(o1, i4);
                    if (i3 == 0) { block = 3; continue; }
                case 2:
                    block = 5; continue;
                case 3:
                    i6 = i5;
                    block = 7; continue;
                case 4:
                    i3 = i5;
                case 5:
                    o6 = ((api.androidx.coordinatorlayout.widget.CoordinatorLayout) o0).mBehaviorTouchView;
                    o6 = ((api.android.view.View) o6).getLayoutParams();
                    o6 = bridge.Runtime.cast(o6, api.androidx.coordinatorlayout.widget.CoordinatorLayout$LayoutParams.class);
                    o6 = ((api.androidx.coordinatorlayout.widget.CoordinatorLayout$LayoutParams) o6).getBehavior();
                    if (o6 == null) { block = 3; continue; }
                case 6:
                    o7 = ((api.androidx.coordinatorlayout.widget.CoordinatorLayout) o0).mBehaviorTouchView;
                    i6 = ((api.androidx.coordinatorlayout.widget.CoordinatorLayout$Behavior) o6).onTouchEvent(o0, o7, o1);
                case 7:
                    o7 = ((api.androidx.coordinatorlayout.widget.CoordinatorLayout) o0).mBehaviorTouchView;
                    i8 = 0;
                    o8 = null;
                    if (o7 != null) { block = 9; continue; }
                case 8:
                    i1 = ((api.android.view.View) self).$parent$onTouchEvent(arg1);
                    i6 = i6 | i1;
                    block = 11; continue;
                case 9:
                    if (i3 == 0) { block = 11; continue; }
                case 10:
                    l11 = api.android.os.SystemClock.uptimeMillis();
                    i15 = 0;
                    o15 = null;
                    i16 = 0;
                    o16 = null;
                    i13 = 3;
                    i14 = 0;
                    o14 = null;
                    l9 = l11;
                    o8 = api.android.view.MotionEvent.obtain(l9, l11, i13, Float.intBitsToFloat(i14), Float.intBitsToFloat(i15), i16);
                    ((api.android.view.View) o0).$parent$onTouchEvent(o8);
                case 11:
                    if (o8 == null) { block = 13; continue; }
                case 12:
                    ((api.android.view.MotionEvent) o8).recycle();
                case 13:
                    if (i2 == i4) { block = 15; continue; }
                case 14:
                    i1 = 3;
                    if (i2 != i1) { block = 16; continue; }
                case 15:
                    ((api.androidx.coordinatorlayout.widget.CoordinatorLayout) o0).resetTouchBehaviors(i5);
                case 16:
                    return i6;
            }
        }
    }

    /** recordLastChildRect(Landroid/view/View;Landroid/graphics/Rect;)V */
    public static void recordLastChildRect(Object self, Object arg1, Object arg2) throws Throwable {
        arg1 = ((api.android.view.View) arg1).getLayoutParams();
        arg1 = bridge.Runtime.cast(arg1, api.androidx.coordinatorlayout.widget.CoordinatorLayout$LayoutParams.class);
        ((api.androidx.coordinatorlayout.widget.CoordinatorLayout$LayoutParams) arg1).setLastChildRect(arg2);
        return;
    }

    /** removePreDrawListener()V */
    public static void removePreDrawListener(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.androidx.coordinatorlayout.widget.CoordinatorLayout) self).mIsAttachedToWindow;
                    if (i0 == 0) { block = 3; continue; }
                case 1:
                    o0 = ((api.androidx.coordinatorlayout.widget.CoordinatorLayout) self).mOnPreDrawListener;
                    if (o0 == null) { block = 3; continue; }
                case 2:
                    o0 = ((api.android.view.View) self).getViewTreeObserver();
                    o1 = ((api.androidx.coordinatorlayout.widget.CoordinatorLayout) self).mOnPreDrawListener;
                    ((api.android.view.ViewTreeObserver) o0).removeOnPreDrawListener(o1);
                case 3:
                    i0 = 0;
                    o0 = null;
                    ((api.androidx.coordinatorlayout.widget.CoordinatorLayout) self).mNeedsPreDrawListener = i0;
                    return;
            }
        }
    }

    /** requestChildRectangleOnScreen(Landroid/view/View;Landroid/graphics/Rect;Z)Z */
    public static int requestChildRectangleOnScreen(Object self, Object arg1, Object arg2, int arg3) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.android.view.View) arg1).getLayoutParams();
                    o0 = bridge.Runtime.cast(o0, api.androidx.coordinatorlayout.widget.CoordinatorLayout$LayoutParams.class);
                    o0 = ((api.androidx.coordinatorlayout.widget.CoordinatorLayout$LayoutParams) o0).getBehavior();
                    if (o0 == null) { block = 3; continue; }
                case 1:
                    i0 = ((api.androidx.coordinatorlayout.widget.CoordinatorLayout$Behavior) o0).onRequestChildRectangleOnScreen(self, arg1, arg2, arg3);
                    if (i0 == 0) { block = 3; continue; }
                case 2:
                    iA1 = 1;
                    return iA1;
                case 3:
                    iA1 = ((api.android.view.ViewGroup) self).$parent$requestChildRectangleOnScreen(arg1, arg2, arg3);
                    return iA1;
            }
        }
    }

    /** requestDisallowInterceptTouchEvent(Z)V */
    public static void requestDisallowInterceptTouchEvent(Object self, int arg1) throws Throwable {
        Object oA1 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.android.view.ViewGroup) self).$parent$requestDisallowInterceptTouchEvent(arg1);
                    if (arg1 == 0) { block = 3; continue; }
                case 1:
                    arg1 = ((api.androidx.coordinatorlayout.widget.CoordinatorLayout) self).mDisallowInterceptReset;
                    if (arg1 != 0) { block = 3; continue; }
                case 2:
                    arg1 = 0;
                    oA1 = null;
                    ((api.androidx.coordinatorlayout.widget.CoordinatorLayout) self).resetTouchBehaviors(arg1);
                    arg1 = 1;
                    ((api.androidx.coordinatorlayout.widget.CoordinatorLayout) self).mDisallowInterceptReset = arg1;
                case 3:
                    return;
            }
        }
    }

    /** setFitsSystemWindows(Z)V */
    public static void setFitsSystemWindows(Object self, int arg1) throws Throwable {
        ((api.android.view.View) self).$parent$setFitsSystemWindows(arg1);
        ((api.androidx.coordinatorlayout.widget.CoordinatorLayout) self).setupForInsets();
        return;
    }

    /** setOnHierarchyChangeListener(Landroid/view/ViewGroup$OnHierarchyChangeListener;)V */
    public static void setOnHierarchyChangeListener(Object self, Object arg1) throws Throwable {
        ((api.androidx.coordinatorlayout.widget.CoordinatorLayout) self).mOnHierarchyChangeListener = arg1;
        return;
    }

    /** setStatusBarBackground(Landroid/graphics/drawable/Drawable;)V */
    public static void setStatusBarBackground(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.coordinatorlayout.widget.CoordinatorLayout) self).mStatusBarBackground;
                    if (o0 == arg1) { block = 13; continue; }
                case 1:
                    i1 = 0;
                    o1 = null;
                    if (o0 == null) { block = 3; continue; }
                case 2:
                    ((api.android.graphics.drawable.Drawable) o0).setCallback(o1);
                case 3:
                    if (arg1 == null) { block = 5; continue; }
                case 4:
                    o1 = ((api.android.graphics.drawable.Drawable) arg1).mutate();
                case 5:
                    ((api.androidx.coordinatorlayout.widget.CoordinatorLayout) self).mStatusBarBackground = o1;
                    if (o1 == null) { block = 12; continue; }
                case 6:
                    iA1 = ((api.android.graphics.drawable.Drawable) o1).isStateful();
                    if (iA1 == 0) { block = 8; continue; }
                case 7:
                    arg1 = ((api.androidx.coordinatorlayout.widget.CoordinatorLayout) self).mStatusBarBackground;
                    o0 = ((api.android.view.View) self).getDrawableState();
                    ((api.android.graphics.drawable.Drawable) arg1).setState(o0);
                case 8:
                    arg1 = ((api.androidx.coordinatorlayout.widget.CoordinatorLayout) self).mStatusBarBackground;
                    i0 = api.androidx.core.view.ViewCompat.getLayoutDirection(self);
                    api.androidx.core.graphics.drawable.DrawableCompat.setLayoutDirection(arg1, i0);
                    arg1 = ((api.androidx.coordinatorlayout.widget.CoordinatorLayout) self).mStatusBarBackground;
                    i0 = ((api.android.view.View) self).getVisibility();
                    i1 = 0;
                    o1 = null;
                    if (i0 != 0) { block = 10; continue; }
                case 9:
                    i0 = 1;
                    block = 11; continue;
                case 10:
                    i0 = i1;
                case 11:
                    ((api.android.graphics.drawable.Drawable) arg1).setVisible(i0, i1);
                    arg1 = ((api.androidx.coordinatorlayout.widget.CoordinatorLayout) self).mStatusBarBackground;
                    ((api.android.graphics.drawable.Drawable) arg1).setCallback(self);
                case 12:
                    api.androidx.core.view.ViewCompat.postInvalidateOnAnimation(self);
                case 13:
                    return;
            }
        }
    }

    /** setStatusBarBackgroundColor(I)V */
    public static void setStatusBarBackgroundColor(Object self, int arg1) throws Throwable {
        Object o0 = null;
        o0 = api.android.graphics.drawable.ColorDrawable.$allocate();
        ((api.android.graphics.drawable.ColorDrawable) o0).$init(arg1);
        ((api.androidx.coordinatorlayout.widget.CoordinatorLayout) self).setStatusBarBackground(o0);
        return;
    }

    /** setStatusBarBackgroundResource(I)V */
    public static void setStatusBarBackgroundResource(Object self, int arg1) throws Throwable {
        Object o0 = null, oA1 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 == 0) { block = 2; continue; }
                case 1:
                    o0 = ((api.android.view.View) self).getContext();
                    oA1 = api.androidx.core.content.ContextCompat.getDrawable(o0, arg1);
                    block = 3; continue;
                case 2:
                    arg1 = 0;
                    oA1 = null;
                case 3:
                    ((api.androidx.coordinatorlayout.widget.CoordinatorLayout) self).setStatusBarBackground(oA1);
                    return;
            }
        }
    }

    /** setVisibility(I)V */
    public static void setVisibility(Object self, int arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.android.view.View) self).$parent$setVisibility(arg1);
                    i0 = 0;
                    o0 = null;
                    if (arg1 != 0) { block = 2; continue; }
                case 1:
                    arg1 = 1;
                    block = 3; continue;
                case 2:
                    arg1 = i0;
                case 3:
                    o1 = ((api.androidx.coordinatorlayout.widget.CoordinatorLayout) self).mStatusBarBackground;
                    if (o1 == null) { block = 6; continue; }
                case 4:
                    i1 = ((api.android.graphics.drawable.Drawable) o1).isVisible();
                    if (i1 == arg1) { block = 6; continue; }
                case 5:
                    o1 = ((api.androidx.coordinatorlayout.widget.CoordinatorLayout) self).mStatusBarBackground;
                    ((api.android.graphics.drawable.Drawable) o1).setVisible(arg1, i0);
                case 6:
                    return;
            }
        }
    }

    /** setWindowInsets(Landroidx/core/view/WindowInsetsCompat;)Landroidx/core/view/WindowInsetsCompat; */
    public static Object setWindowInsets(Object self, Object arg1) throws Throwable {
        Object o0 = null, o2 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.coordinatorlayout.widget.CoordinatorLayout) self).mLastInsets;
                    i0 = api.androidx.core.util.ObjectsCompat.$equals(o0, arg1);
                    if (i0 != 0) { block = 9; continue; }
                case 1:
                    ((api.androidx.coordinatorlayout.widget.CoordinatorLayout) self).mLastInsets = arg1;
                    i0 = 0;
                    o0 = null;
                    i1 = 1;
                    if (arg1 == null) { block = 4; continue; }
                case 2:
                    i2 = ((api.androidx.core.view.WindowInsetsCompat) arg1).getSystemWindowInsetTop();
                    if (i2 <= 0) { block = 4; continue; }
                case 3:
                    i2 = i1;
                    block = 5; continue;
                case 4:
                    i2 = i0;
                case 5:
                    ((api.androidx.coordinatorlayout.widget.CoordinatorLayout) self).mDrawStatusBarBackground = i2;
                    if (i2 != 0) { block = 8; continue; }
                case 6:
                    o2 = ((api.android.view.View) self).getBackground();
                    if (o2 != null) { block = 8; continue; }
                case 7:
                    i0 = i1;
                case 8:
                    ((api.android.view.View) self).setWillNotDraw(i0);
                    arg1 = ((api.androidx.coordinatorlayout.widget.CoordinatorLayout) self).dispatchApplyWindowInsetsToBehaviors(arg1);
                    ((api.android.view.View) self).requestLayout();
                case 9:
                    return arg1;
            }
        }
    }

    /** verifyDrawable(Landroid/graphics/drawable/Drawable;)Z */
    public static int verifyDrawable(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.android.view.View) self).$parent$verifyDrawable(arg1);
                    if (i0 != 0) { block = 4; continue; }
                case 1:
                    o0 = ((api.androidx.coordinatorlayout.widget.CoordinatorLayout) self).mStatusBarBackground;
                    if (arg1 != o0) { block = 3; continue; }
                case 2:
                    block = 4; continue;
                case 3:
                    iA1 = 0;
                    arg1 = null;
                    block = 5; continue;
                case 4:
                    iA1 = 1;
                case 5:
                    return iA1;
            }
        }
    }
}
