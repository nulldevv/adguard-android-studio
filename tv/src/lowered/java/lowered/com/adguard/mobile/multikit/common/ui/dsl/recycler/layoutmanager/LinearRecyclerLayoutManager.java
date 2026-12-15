package lowered.com.adguard.mobile.multikit.common.ui.dsl.recycler.layoutmanager;

/** LinearRecyclerLayoutManager.kt (com.adguard.mobile.multikit.common.ui.dsl.recycler.layoutmanager.LinearRecyclerLayoutManager) */
public final class LinearRecyclerLayoutManager {
    public boolean immediateScrollOnFocus;
    public boolean hasAnchor;
    /** Lm6/g; */
    public Object scrollbarOrientation;
    /** Ljava/util/ArrayList; */
    public Object onDetachedFromWindowListeners;
    /** Ljava/util/ArrayList; */
    public Object onAttachedToWindowListeners;

    /** <init>(Landroid/content/Context;I)V */
    public static void initialize(Object self, Object context, int orientation) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = "context";
        api.kotlin.jvm.internal.Intrinsics.f(context, o0);
        i0 = 0;
        o0 = null;
        ((api.androidx.recyclerview.widget.LinearLayoutManager) self).$init(context, orientation, i0);
        context = api.com.adguard.mobile.multikit.common.ui.dsl.recycler.layoutmanager.LinearRecyclerLayoutManager$a.$allocate();
        ((api.com.adguard.mobile.multikit.common.ui.dsl.recycler.layoutmanager.LinearRecyclerLayoutManager$a) context).$init(self, orientation);
        context = api.m6.h.a(context);
        ((api.com.adguard.mobile.multikit.common.ui.dsl.recycler.layoutmanager.LinearRecyclerLayoutManager) self).scrollbarOrientation = context;
        context = api.java.util.ArrayList.$allocate();
        ((api.java.util.ArrayList) context).$init();
        ((api.com.adguard.mobile.multikit.common.ui.dsl.recycler.layoutmanager.LinearRecyclerLayoutManager) self).onDetachedFromWindowListeners = context;
        context = api.java.util.ArrayList.$allocate();
        ((api.java.util.ArrayList) context).$init();
        ((api.com.adguard.mobile.multikit.common.ui.dsl.recycler.layoutmanager.LinearRecyclerLayoutManager) self).onAttachedToWindowListeners = context;
        return;
    }

    /** a(LB6/a;)V */
    public static void a(Object self, Object arg1) throws Throwable {
        api.com.adguard.mobile.multikit.common.ui.dsl.recycler.layoutmanager.RecyclerLayoutManager$a.a(self, arg1);
        return;
    }

    /** b(LB6/a;)V */
    public static void b(Object self, Object arg1) throws Throwable {
        api.com.adguard.mobile.multikit.common.ui.dsl.recycler.layoutmanager.RecyclerLayoutManager$a.b(self, arg1);
        return;
    }

    /** c()Ljava/util/ArrayList; */
    public static Object getOnAttachedToWindowListeners(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.adguard.mobile.multikit.common.ui.dsl.recycler.layoutmanager.LinearRecyclerLayoutManager) self).onAttachedToWindowListeners;
        return o0;
    }

    /** computeVerticalScrollExtent(Landroidx/recyclerview/widget/RecyclerView$State;)I */
    public static int computeVerticalScrollExtent(Object self, Object state) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "state";
                    api.kotlin.jvm.internal.Intrinsics.f(state, o0);
                    i0 = ((api.com.adguard.mobile.multikit.common.ui.dsl.recycler.layoutmanager.LinearRecyclerLayoutManager) self).hasAnchor;
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    iA1 = ((api.com.adguard.mobile.multikit.common.ui.dsl.recycler.layoutmanager.LinearRecyclerLayoutManager) self).f(state);
                    block = 3; continue;
                case 2:
                    iA1 = ((api.androidx.recyclerview.widget.LinearLayoutManager) self).$parent$computeVerticalScrollRange(state);
                case 3:
                    iA1 = iA1 / 3;
                    return iA1;
            }
        }
    }

    /** computeVerticalScrollOffset(Landroidx/recyclerview/widget/RecyclerView$State;)I */
    public static int computeVerticalScrollOffset(Object self, Object state) throws Throwable {
        Object o0 = null, o2 = null;
        int i0 = 0, i1 = 0, i2 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "state";
                    api.kotlin.jvm.internal.Intrinsics.f(state, o0);
                    i0 = ((api.com.adguard.mobile.multikit.common.ui.dsl.recycler.layoutmanager.LinearRecyclerLayoutManager) self).hasAnchor;
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    i0 = ((api.com.adguard.mobile.multikit.common.ui.dsl.recycler.layoutmanager.LinearRecyclerLayoutManager) self).e();
                    block = 3; continue;
                case 2:
                    i0 = ((api.androidx.recyclerview.widget.LinearLayoutManager) self).$parent$computeVerticalScrollOffset(state);
                case 3:
                    i1 = ((api.com.adguard.mobile.multikit.common.ui.dsl.recycler.layoutmanager.LinearRecyclerLayoutManager) self).computeVerticalScrollRange(state);
                    i2 = ((api.com.adguard.mobile.multikit.common.ui.dsl.recycler.layoutmanager.LinearRecyclerLayoutManager) self).k();
                    i1 = i1 - i2;
                    i2 = ((api.com.adguard.mobile.multikit.common.ui.dsl.recycler.layoutmanager.LinearRecyclerLayoutManager) self).computeVerticalScrollRange(state);
                    iA1 = ((api.com.adguard.mobile.multikit.common.ui.dsl.recycler.layoutmanager.LinearRecyclerLayoutManager) self).computeVerticalScrollExtent(state);
                    i2 = i2 - iA1;
                    iA1 = 0;
                    state = null;
                    if (i2 != 0) { block = 5; continue; }
                case 4:
                    return iA1;
                case 5:
                    i1 = Float.floatToRawIntBits((float) i1);
                    i2 = Float.floatToRawIntBits((float) i2);
                    i1 = Float.floatToRawIntBits(Float.intBitsToFloat(i1) / Float.intBitsToFloat(i2));
                    i2 = 0;
                    o2 = null;
                    i2 = bridge.Runtime.cmpg(Float.intBitsToFloat(i1), Float.intBitsToFloat(i2));
                    if (i2 != 0) { block = 7; continue; }
                case 6:
                    return iA1;
                case 7:
                    iA1 = Float.floatToRawIntBits((float) i0);
                    iA1 = Float.floatToRawIntBits(Float.intBitsToFloat(iA1) / Float.intBitsToFloat(i1));
                    iA1 = (int) Float.intBitsToFloat(iA1);
                    return iA1;
            }
        }
    }

    /** computeVerticalScrollRange(Landroidx/recyclerview/widget/RecyclerView$State;)I */
    public static int computeVerticalScrollRange(Object self, Object state) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "state";
                    api.kotlin.jvm.internal.Intrinsics.f(state, o0);
                    i0 = ((api.com.adguard.mobile.multikit.common.ui.dsl.recycler.layoutmanager.LinearRecyclerLayoutManager) self).hasAnchor;
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    iA1 = ((api.com.adguard.mobile.multikit.common.ui.dsl.recycler.layoutmanager.LinearRecyclerLayoutManager) self).f(state);
                    block = 3; continue;
                case 2:
                    iA1 = ((api.androidx.recyclerview.widget.LinearLayoutManager) self).$parent$computeVerticalScrollRange(state);
                case 3:
                    i0 = ((api.com.adguard.mobile.multikit.common.ui.dsl.recycler.layoutmanager.LinearRecyclerLayoutManager) self).k();
                    if (iA1 > i0) { block = 5; continue; }
                case 4:
                    iA1 = 0;
                    state = null;
                case 5:
                    return iA1;
            }
        }
    }

    /** d()Ljava/util/ArrayList; */
    public static Object getOnDetachedFromWindowListeners(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.adguard.mobile.multikit.common.ui.dsl.recycler.layoutmanager.LinearRecyclerLayoutManager) self).onDetachedFromWindowListeners;
        return o0;
    }

    /** e()I */
    public static int e(Object self) throws Throwable {
        Object o0 = null, o1 = null, o3 = null, o4 = null;
        int i0 = 0, i1 = 0, i2 = 0, i5 = 0, i6 = 0, i7 = 0, i8 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 0;
                    o0 = null;
                    o1 = ((api.com.adguard.mobile.multikit.common.ui.dsl.recycler.layoutmanager.LinearRecyclerLayoutManager) self).g(i0);
                    if (o1 != null) { block = 2; continue; }
                case 1:
                    return i0;
                case 2:
                    i2 = 1;
                    o3 = ((api.com.adguard.mobile.multikit.common.ui.dsl.recycler.layoutmanager.LinearRecyclerLayoutManager) self).g(i2);
                    if (o3 != null) { block = 4; continue; }
                case 3:
                    return i0;
                case 4:
                    o4 = ((api.com.adguard.mobile.multikit.common.ui.dsl.recycler.layoutmanager.LinearRecyclerLayoutManager) self).getScrollbarOrientation();
                    i5 = ((api.androidx.recyclerview.widget.RecyclerView$LayoutManager) self).getPosition(o1);
                    i6 = ((api.androidx.recyclerview.widget.RecyclerView$LayoutManager) self).getPosition(o3);
                    i5 = api.java.lang.Math.min(i5, i6);
                    i5 = i5 - i2;
                    i5 = api.H6.l.c(i5, i0);
                    i6 = ((api.androidx.recyclerview.widget.RecyclerView$LayoutManager) self).getPosition(o1);
                    if (i6 != 0) { block = 6; continue; }
                case 5:
                    i6 = i2;
                    block = 7; continue;
                case 6:
                    i6 = i0;
                case 7:
                    i7 = ((api.androidx.recyclerview.widget.RecyclerView$LayoutManager) self).getPosition(o1);
                    i8 = ((api.androidx.recyclerview.widget.RecyclerView$LayoutManager) self).getPosition(o3);
                    i7 = i7 - i8;
                    i7 = api.java.lang.Math.abs(i7);
                    i7 = i7 + i2;
                    i7 = i7 - i6;
                    if (i7 > 0) { block = 9; continue; }
                case 8:
                    return i0;
                case 9:
                    i0 = ((api.androidx.recyclerview.widget.OrientationHelper) o4).getDecoratedEnd(o3);
                    i2 = ((api.androidx.recyclerview.widget.OrientationHelper) o4).getDecoratedStart(o1);
                    i0 = i0 - i2;
                    i0 = api.java.lang.Math.abs(i0);
                    i2 = ((api.androidx.recyclerview.widget.OrientationHelper) o4).getStartAfterPadding();
                    i1 = ((api.androidx.recyclerview.widget.OrientationHelper) o4).getDecoratedStart(o1);
                    i2 = i2 - i1;
                    i0 = Float.floatToRawIntBits((float) i0);
                    i1 = Float.floatToRawIntBits((float) i7);
                    i0 = Float.floatToRawIntBits(Float.intBitsToFloat(i0) / Float.intBitsToFloat(i1));
                    i1 = Float.floatToRawIntBits((float) i5);
                    i1 = Float.floatToRawIntBits(Float.intBitsToFloat(i1) * Float.intBitsToFloat(i0));
                    i0 = Float.floatToRawIntBits((float) i2);
                    i1 = Float.floatToRawIntBits(Float.intBitsToFloat(i1) + Float.intBitsToFloat(i0));
                    i0 = api.D6.a.d(Float.intBitsToFloat(i1));
                    return i0;
            }
        }
    }

    /** f(Landroidx/recyclerview/widget/RecyclerView$State;)I */
    public static int f(Object self, Object state) throws Throwable {
        Object o0 = null, o1 = null, o3 = null, o4 = null;
        int i0 = 0, i1 = 0, i2 = 0, i5 = 0, i6 = 0, i7 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.androidx.recyclerview.widget.RecyclerView$State) state).getItemCount();
                    i1 = 0;
                    o1 = null;
                    if (i0 != 0) { block = 2; continue; }
                case 1:
                    return i1;
                case 2:
                    o0 = ((api.com.adguard.mobile.multikit.common.ui.dsl.recycler.layoutmanager.LinearRecyclerLayoutManager) self).g(i1);
                    if (o0 != null) { block = 4; continue; }
                case 3:
                    return i1;
                case 4:
                    i2 = 1;
                    o3 = ((api.com.adguard.mobile.multikit.common.ui.dsl.recycler.layoutmanager.LinearRecyclerLayoutManager) self).g(i2);
                    if (o3 != null) { block = 6; continue; }
                case 5:
                    return i1;
                case 6:
                    o4 = ((api.com.adguard.mobile.multikit.common.ui.dsl.recycler.layoutmanager.LinearRecyclerLayoutManager) self).getScrollbarOrientation();
                    i5 = ((api.androidx.recyclerview.widget.RecyclerView$LayoutManager) self).getPosition(o0);
                    if (i5 != 0) { block = 8; continue; }
                case 7:
                    i5 = i2;
                    block = 9; continue;
                case 8:
                    i5 = i1;
                case 9:
                    i6 = ((api.androidx.recyclerview.widget.RecyclerView$LayoutManager) self).getPosition(o0);
                    i7 = ((api.androidx.recyclerview.widget.RecyclerView$LayoutManager) self).getPosition(o3);
                    i6 = i6 - i7;
                    i6 = api.java.lang.Math.abs(i6);
                    i6 = i6 + i2;
                    i6 = i6 - i5;
                    iA1 = ((api.androidx.recyclerview.widget.RecyclerView$State) state).getItemCount();
                    iA1 = iA1 - i2;
                    if (i6 <= 0) { block = 13; continue; }
                case 10:
                    if (iA1 > 0) { block = 12; continue; }
                case 11:
                    block = 13; continue;
                case 12:
                    i1 = ((api.androidx.recyclerview.widget.OrientationHelper) o4).getDecoratedEnd(o3);
                    i0 = ((api.androidx.recyclerview.widget.OrientationHelper) o4).getDecoratedStart(o0);
                    i1 = i1 - i0;
                    i0 = Float.floatToRawIntBits((float) i1);
                    i1 = Float.floatToRawIntBits((float) i6);
                    i0 = Float.floatToRawIntBits(Float.intBitsToFloat(i0) / Float.intBitsToFloat(i1));
                    iA1 = Float.floatToRawIntBits((float) iA1);
                    i0 = Float.floatToRawIntBits(Float.intBitsToFloat(i0) * Float.intBitsToFloat(iA1));
                    iA1 = (int) Float.intBitsToFloat(i0);
                    return iA1;
                case 13:
                    return i1;
            }
        }
    }

    /** g(Z)Landroid/view/View; */
    public static Object g(Object self, int fromEnd) throws Throwable {
        Object o0 = null, o3 = null, o5 = null, oA1 = null;
        int i1 = 0, i2 = 0, i3 = 0, i4 = 0, i6 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.adguard.mobile.multikit.common.ui.dsl.recycler.layoutmanager.LinearRecyclerLayoutManager) self).getScrollbarOrientation();
                    i1 = ((api.androidx.recyclerview.widget.OrientationHelper) o0).getStartAfterPadding();
                    i2 = ((api.androidx.recyclerview.widget.OrientationHelper) o0).getEndAfterPadding();
                    i3 = 0;
                    o3 = null;
                    if (fromEnd == 0) { block = 2; continue; }
                case 1:
                    fromEnd = ((api.androidx.recyclerview.widget.RecyclerView$LayoutManager) self).getChildCount();
                    fromEnd = fromEnd + -1;
                    oA1 = api.H6.l.m(fromEnd, i3);
                    block = 3; continue;
                case 2:
                    fromEnd = ((api.androidx.recyclerview.widget.RecyclerView$LayoutManager) self).getChildCount();
                    oA1 = api.H6.l.o(i3, fromEnd);
                case 3:
                    i3 = ((api.H6.Progressions$f) oA1).getFirst();
                    i4 = ((api.H6.Progressions$f) oA1).getLast();
                    fromEnd = ((api.H6.Progressions$f) oA1).getStep();
                    if (fromEnd <= 0) { block = 5; continue; }
                case 4:
                    if (i3 <= i4) { block = 7; continue; }
                case 5:
                    if (fromEnd >= 0) { block = 15; continue; }
                case 6:
                    if (i4 > i3) { block = 15; continue; }
                case 7:
                    o5 = ((api.androidx.recyclerview.widget.RecyclerView$LayoutManager) self).getChildAt(i3);
                    if (o5 != null) { block = 9; continue; }
                case 8:
                    block = 13; continue;
                case 9:
                    i6 = ((api.androidx.recyclerview.widget.OrientationHelper) o0).getDecoratedEnd(o5);
                    if (i6 < i1) { block = 13; continue; }
                case 10:
                    i6 = ((api.androidx.recyclerview.widget.OrientationHelper) o0).getDecoratedStart(o5);
                    if (i6 <= i2) { block = 12; continue; }
                case 11:
                    block = 13; continue;
                case 12:
                    return o5;
                case 13:
                    if (i3 == i4) { block = 15; continue; }
                case 14:
                    i3 = i3 + fromEnd;
                    block = 7; continue;
                case 15:
                    fromEnd = 0;
                    oA1 = null;
                    return oA1;
            }
        }
    }

    /** h()Landroidx/recyclerview/widget/OrientationHelper; */
    public static Object getScrollbarOrientation(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.com.adguard.mobile.multikit.common.ui.dsl.recycler.layoutmanager.LinearRecyclerLayoutManager) self).scrollbarOrientation;
        o0 = ((api.m6.Lazy$g) o0).getValue();
        o1 = "getValue(...)";
        api.kotlin.jvm.internal.Intrinsics.e(o0, o1);
        o0 = bridge.Runtime.cast(o0, api.androidx.recyclerview.widget.OrientationHelper.class);
        return o0;
    }

    /** i(Z)V */
    public static void i(Object self, int exist) throws Throwable {
        ((api.com.adguard.mobile.multikit.common.ui.dsl.recycler.layoutmanager.LinearRecyclerLayoutManager) self).hasAnchor = exist;
        return;
    }

    /** j(Z)V */
    public static void setImmediateScrollOnFocus(Object self, int arg1) throws Throwable {
        ((api.com.adguard.mobile.multikit.common.ui.dsl.recycler.layoutmanager.LinearRecyclerLayoutManager) self).immediateScrollOnFocus = arg1;
        return;
    }

    /** k()I */
    public static int k(Object self) throws Throwable {
        int i0 = 0, i1 = 0;
        i0 = ((api.androidx.recyclerview.widget.RecyclerView$LayoutManager) self).getHeight();
        i1 = ((api.androidx.recyclerview.widget.RecyclerView$LayoutManager) self).getPaddingTop();
        i0 = i0 - i1;
        i1 = ((api.androidx.recyclerview.widget.RecyclerView$LayoutManager) self).getPaddingBottom();
        i0 = i0 - i1;
        return i0;
    }

    /** onAttachedToWindow(Landroidx/recyclerview/widget/RecyclerView;)V */
    public static void onAttachedToWindow(Object self, Object view) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.androidx.recyclerview.widget.RecyclerView$LayoutManager) self).$parent$onAttachedToWindow(view);
                    view = ((api.com.adguard.mobile.multikit.common.ui.dsl.recycler.layoutmanager.LinearRecyclerLayoutManager) self).getOnAttachedToWindowListeners();
                    view = ((api.java.lang.Iterable) view).iterator();
                case 1:
                    i0 = ((api.java.util.Iterator) view).hasNext();
                    if (i0 == 0) { block = 3; continue; }
                case 2:
                    o0 = ((api.java.util.Iterator) view).next();
                    o0 = bridge.Runtime.cast(o0, api.B6.Functions$a.class);
                    ((api.B6.Functions$a) o0).invoke();
                    block = 1; continue;
                case 3:
                    return;
            }
        }
    }

    /** onDetachedFromWindow(Landroidx/recyclerview/widget/RecyclerView;Landroidx/recyclerview/widget/RecyclerView$Recycler;)V */
    public static void onDetachedFromWindow(Object self, Object view, Object recycler) throws Throwable {
        int iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.androidx.recyclerview.widget.LinearLayoutManager) self).$parent$onDetachedFromWindow(view, recycler);
                    view = ((api.com.adguard.mobile.multikit.common.ui.dsl.recycler.layoutmanager.LinearRecyclerLayoutManager) self).getOnDetachedFromWindowListeners();
                    view = ((api.java.lang.Iterable) view).iterator();
                case 1:
                    iA2 = ((api.java.util.Iterator) view).hasNext();
                    if (iA2 == 0) { block = 3; continue; }
                case 2:
                    recycler = ((api.java.util.Iterator) view).next();
                    recycler = bridge.Runtime.cast(recycler, api.B6.Functions$a.class);
                    ((api.B6.Functions$a) recycler).invoke();
                    block = 1; continue;
                case 3:
                    return;
            }
        }
    }

    /** requestChildRectangleOnScreen(Landroidx/recyclerview/widget/RecyclerView;Landroid/view/View;Landroid/graphics/Rect;ZZ)Z */
    public static int requestChildRectangleOnScreen(Object self, Object parent, Object child, Object rect, int immediate, int focusedChildVisible) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, oA4 = null;
        int i4 = 0, i5 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "parent";
                    api.kotlin.jvm.internal.Intrinsics.f(parent, o0);
                    o0 = "child";
                    api.kotlin.jvm.internal.Intrinsics.f(child, o0);
                    o0 = "rect";
                    api.kotlin.jvm.internal.Intrinsics.f(rect, o0);
                    if (immediate != 0) { block = 5; continue; }
                case 1:
                    immediate = ((api.com.adguard.mobile.multikit.common.ui.dsl.recycler.layoutmanager.LinearRecyclerLayoutManager) self).immediateScrollOnFocus;
                    if (immediate == 0) { block = 3; continue; }
                case 2:
                    block = 5; continue;
                case 3:
                    immediate = 0;
                    oA4 = null;
                case 4:
                    i4 = immediate;
                    block = 6; continue;
                case 5:
                    immediate = 1;
                    block = 4; continue;
                case 6:
                    o0 = self;
                    o1 = parent;
                    o2 = child;
                    o3 = rect;
                    i5 = focusedChildVisible;
                    iA1 = ((api.androidx.recyclerview.widget.RecyclerView$LayoutManager) o0).$parent$requestChildRectangleOnScreen(o1, o2, o3, i4, i5);
                    return iA1;
            }
        }
    }
}
