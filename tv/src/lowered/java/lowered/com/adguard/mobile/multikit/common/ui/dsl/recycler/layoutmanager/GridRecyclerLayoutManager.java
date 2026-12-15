package lowered.com.adguard.mobile.multikit.common.ui.dsl.recycler.layoutmanager;

/** GridRecyclerLayoutManager.kt (com.adguard.mobile.multikit.common.ui.dsl.recycler.layoutmanager.GridRecyclerLayoutManager) */
public final class GridRecyclerLayoutManager {
    public boolean immediateScrollOnFocus;
    /** Ljava/util/ArrayList; */
    public Object onAttachedToWindowListeners;
    /** Ljava/util/ArrayList; */
    public Object onDetachedFromWindowListeners;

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
        o0 = ((api.com.adguard.mobile.multikit.common.ui.dsl.recycler.layoutmanager.GridRecyclerLayoutManager) self).onAttachedToWindowListeners;
        return o0;
    }

    /** d()Ljava/util/ArrayList; */
    public static Object getOnDetachedFromWindowListeners(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.adguard.mobile.multikit.common.ui.dsl.recycler.layoutmanager.GridRecyclerLayoutManager) self).onDetachedFromWindowListeners;
        return o0;
    }

    /** e(I)I */
    public static int e(Object self, int direction) throws Throwable {
        Object o6 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.androidx.recyclerview.widget.LinearLayoutManager) self).getOrientation();
                    i1 = -1;
                    i2 = 130;
                    i3 = 66;
                    i4 = 33;
                    i5 = 17;
                    i6 = 0;
                    o6 = null;
                    i7 = 1;
                    if (i0 != i7) { block = 10; continue; }
                case 1:
                    if (direction == i5) { block = 9; continue; }
                case 2:
                    if (direction == i4) { block = 8; continue; }
                case 3:
                    if (direction == i3) { block = 7; continue; }
                case 4:
                    if (direction == i2) { block = 6; continue; }
                case 5:
                    i1 = i6;
                    block = 9; continue;
                case 6:
                    i1 = ((api.androidx.recyclerview.widget.GridLayoutManager) self).getSpanCount();
                    block = 9; continue;
                case 7:
                    i1 = i7;
                    block = 9; continue;
                case 8:
                    direction = ((api.androidx.recyclerview.widget.GridLayoutManager) self).getSpanCount();
                    i1 = -direction;
                case 9:
                    return i1;
                case 10:
                    i0 = ((api.androidx.recyclerview.widget.LinearLayoutManager) self).getOrientation();
                    if (i0 != 0) { block = 20; continue; }
                case 11:
                    if (direction == i5) { block = 18; continue; }
                case 12:
                    if (direction == i4) { block = 19; continue; }
                case 13:
                    if (direction == i3) { block = 17; continue; }
                case 14:
                    if (direction == i2) { block = 16; continue; }
                case 15:
                    i1 = i6;
                    block = 19; continue;
                case 16:
                    i1 = i7;
                    block = 19; continue;
                case 17:
                    i1 = ((api.androidx.recyclerview.widget.GridLayoutManager) self).getSpanCount();
                    block = 19; continue;
                case 18:
                    direction = ((api.androidx.recyclerview.widget.GridLayoutManager) self).getSpanCount();
                    i1 = -direction;
                case 19:
                    return i1;
                case 20:
                    return i6;
            }
        }
    }

    /** f(II)I */
    public static int f(Object self, int fromPos, int direction) throws Throwable {
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    direction = ((api.com.adguard.mobile.multikit.common.ui.dsl.recycler.layoutmanager.GridRecyclerLayoutManager) self).e(direction);
                    i0 = ((api.com.adguard.mobile.multikit.common.ui.dsl.recycler.layoutmanager.GridRecyclerLayoutManager) self).g(fromPos, direction);
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    block = 3; continue;
                case 2:
                    fromPos = fromPos + direction;
                case 3:
                    return fromPos;
            }
        }
    }

    /** g(II)Z */
    public static int g(Object self, int from, int offset) throws Throwable {
        Object o1 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = api.java.lang.Math.abs(offset);
                    i1 = 0;
                    o1 = null;
                    i2 = 1;
                    if (i0 != i2) { block = 4; continue; }
                case 1:
                    i0 = ((api.androidx.recyclerview.widget.GridLayoutManager) self).getSpanCount();
                    from = from % i0;
                    from = from + offset;
                    if (from < 0) { block = 3; continue; }
                case 2:
                    offset = ((api.androidx.recyclerview.widget.GridLayoutManager) self).getSpanCount();
                    if (from < offset) { block = 7; continue; }
                case 3:
                    i1 = i2;
                    block = 7; continue;
                case 4:
                    from = from + offset;
                    if (from >= 0) { block = 7; continue; }
                case 5:
                    offset = ((api.androidx.recyclerview.widget.GridLayoutManager) self).getSpanCount();
                    if (from < offset) { block = 7; continue; }
                case 6:
                    block = 3; continue;
                case 7:
                    return i1;
            }
        }
    }

    /** h(Z)V */
    public static void setImmediateScrollOnFocus(Object self, int arg1) throws Throwable {
        ((api.com.adguard.mobile.multikit.common.ui.dsl.recycler.layoutmanager.GridRecyclerLayoutManager) self).immediateScrollOnFocus = arg1;
        return;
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
                    view = ((api.com.adguard.mobile.multikit.common.ui.dsl.recycler.layoutmanager.GridRecyclerLayoutManager) self).getOnAttachedToWindowListeners();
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
                    view = ((api.com.adguard.mobile.multikit.common.ui.dsl.recycler.layoutmanager.GridRecyclerLayoutManager) self).getOnDetachedFromWindowListeners();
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

    /** onFocusSearchFailed(Landroid/view/View;ILandroidx/recyclerview/widget/RecyclerView$Recycler;Landroidx/recyclerview/widget/RecyclerView$State;)Landroid/view/View; */
    public static Object onFocusSearchFailed(Object self, Object focused, int focusDirection, Object recycler, Object state) throws Throwable {
        Object o0 = null, o2 = null, o3 = null;
        int i0 = 0, i1 = 0, i2 = 0, iA1 = 0, iA3 = 0, iA4 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "focused";
                    api.kotlin.jvm.internal.Intrinsics.f(focused, o0);
                    o0 = "recycler";
                    api.kotlin.jvm.internal.Intrinsics.f(recycler, o0);
                    o0 = "state";
                    api.kotlin.jvm.internal.Intrinsics.f(state, o0);
                    recycler = ((api.androidx.recyclerview.widget.GridLayoutManager) self).$parent$onFocusSearchFailed(focused, focusDirection, recycler, state);
                    if (recycler != null) { block = 2; continue; }
                case 1:
                    iA1 = 0;
                    focused = null;
                    return focused;
                case 2:
                    iA1 = ((api.androidx.recyclerview.widget.RecyclerView$LayoutManager) self).getPosition(focused);
                    focusDirection = ((api.com.adguard.mobile.multikit.common.ui.dsl.recycler.layoutmanager.GridRecyclerLayoutManager) self).f(iA1, focusDirection);
                    recycler = api.H6.PrimitiveRanges$h.$allocate();
                    iA4 = api.java.lang.Math.min(iA1, focusDirection);
                    i0 = api.java.lang.Math.max(iA1, focusDirection);
                    ((api.H6.PrimitiveRanges$h) recycler).$init(iA4, i0);
                    state = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) state).$init();
                    recycler = ((api.java.lang.Iterable) recycler).iterator();
                case 3:
                    i0 = ((api.java.util.Iterator) recycler).hasNext();
                    i1 = 1;
                    if (i0 == 0) { block = 6; continue; }
                case 4:
                    o0 = ((api.java.util.Iterator) recycler).next();
                    o2 = o0;
                    o2 = bridge.Runtime.cast(o2, api.java.lang.Number.class);
                    i2 = ((api.java.lang.Number) o2).intValue();
                    o3 = ((api.androidx.recyclerview.widget.GridLayoutManager) self).getSpanSizeLookup();
                    i2 = ((api.androidx.recyclerview.widget.GridLayoutManager$SpanSizeLookup) o3).getSpanSize(i2);
                    if (i2 == i1) { block = 3; continue; }
                case 5:
                    ((api.java.util.Collection) state).add(o0);
                    block = 3; continue;
                case 6:
                    iA3 = ((api.java.util.List) state).size();
                    if (iA1 <= focusDirection) { block = 8; continue; }
                case 7:
                    focusDirection = focusDirection - iA3;
                    block = 9; continue;
                case 8:
                    focusDirection = focusDirection + iA3;
                case 9:
                    focused = ((api.androidx.recyclerview.widget.LinearLayoutManager) self).findViewByPosition(focusDirection);
                    if (focused == null) { block = 12; continue; }
                case 10:
                    iA1 = ((api.android.view.View) focused).isFocusable();
                    if (iA1 != i1) { block = 12; continue; }
                case 11:
                    focused = ((api.androidx.recyclerview.widget.LinearLayoutManager) self).findViewByPosition(focusDirection);
                    block = 13; continue;
                case 12:
                    focusDirection = focusDirection - i1;
                    block = 11; continue;
                case 13:
                    return focused;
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
                    immediate = ((api.com.adguard.mobile.multikit.common.ui.dsl.recycler.layoutmanager.GridRecyclerLayoutManager) self).immediateScrollOnFocus;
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
