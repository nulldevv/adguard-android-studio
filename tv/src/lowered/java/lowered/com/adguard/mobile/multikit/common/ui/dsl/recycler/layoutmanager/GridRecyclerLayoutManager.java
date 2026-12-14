package lowered.com.adguard.mobile.multikit.common.ui.dsl.recycler.layoutmanager;

/** com.adguard.mobile.multikit.common.ui.dsl.recycler.layoutmanager.GridRecyclerLayoutManager */
public final class GridRecyclerLayoutManager {
    public boolean a;
    /** Ljava/util/ArrayList; */
    public Object b;
    /** Ljava/util/ArrayList; */
    public Object c;

    /** a(LB6/a;)V */
    public static void a(Object self, Object arg1) throws Throwable {
        api.com.adguard.mobile.multikit.common.ui.dsl.recycler.layoutmanager.a$a.a(self, arg1);
        return;
    }

    /** b(LB6/a;)V */
    public static void b(Object self, Object arg1) throws Throwable {
        api.com.adguard.mobile.multikit.common.ui.dsl.recycler.layoutmanager.a$a.b(self, arg1);
        return;
    }

    /** c()Ljava/util/ArrayList; */
    public static Object c(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.adguard.mobile.multikit.common.ui.dsl.recycler.layoutmanager.GridRecyclerLayoutManager) self).b;
        return o0;
    }

    /** d()Ljava/util/ArrayList; */
    public static Object d(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.adguard.mobile.multikit.common.ui.dsl.recycler.layoutmanager.GridRecyclerLayoutManager) self).c;
        return o0;
    }

    /** e(I)I */
    public static int e(Object self, int arg1) throws Throwable {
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
                    if (arg1 == i5) { block = 9; continue; }
                case 2:
                    if (arg1 == i4) { block = 8; continue; }
                case 3:
                    if (arg1 == i3) { block = 7; continue; }
                case 4:
                    if (arg1 == i2) { block = 6; continue; }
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
                    arg1 = ((api.androidx.recyclerview.widget.GridLayoutManager) self).getSpanCount();
                    i1 = -arg1;
                case 9:
                    return i1;
                case 10:
                    i0 = ((api.androidx.recyclerview.widget.LinearLayoutManager) self).getOrientation();
                    if (i0 != 0) { block = 20; continue; }
                case 11:
                    if (arg1 == i5) { block = 18; continue; }
                case 12:
                    if (arg1 == i4) { block = 19; continue; }
                case 13:
                    if (arg1 == i3) { block = 17; continue; }
                case 14:
                    if (arg1 == i2) { block = 16; continue; }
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
                    arg1 = ((api.androidx.recyclerview.widget.GridLayoutManager) self).getSpanCount();
                    i1 = -arg1;
                case 19:
                    return i1;
                case 20:
                    return i6;
            }
        }
    }

    /** f(II)I */
    public static int f(Object self, int arg1, int arg2) throws Throwable {
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg2 = ((api.com.adguard.mobile.multikit.common.ui.dsl.recycler.layoutmanager.GridRecyclerLayoutManager) self).e(arg2);
                    i0 = ((api.com.adguard.mobile.multikit.common.ui.dsl.recycler.layoutmanager.GridRecyclerLayoutManager) self).g(arg1, arg2);
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    block = 3; continue;
                case 2:
                    arg1 = arg1 + arg2;
                case 3:
                    return arg1;
            }
        }
    }

    /** g(II)Z */
    public static int g(Object self, int arg1, int arg2) throws Throwable {
        Object o1 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = api.java.lang.Math.abs(arg2);
                    i1 = 0;
                    o1 = null;
                    i2 = 1;
                    if (i0 != i2) { block = 4; continue; }
                case 1:
                    i0 = ((api.androidx.recyclerview.widget.GridLayoutManager) self).getSpanCount();
                    arg1 = arg1 % i0;
                    arg1 = arg1 + arg2;
                    if (arg1 < 0) { block = 3; continue; }
                case 2:
                    arg2 = ((api.androidx.recyclerview.widget.GridLayoutManager) self).getSpanCount();
                    if (arg1 < arg2) { block = 7; continue; }
                case 3:
                    i1 = i2;
                    block = 7; continue;
                case 4:
                    arg1 = arg1 + arg2;
                    if (arg1 >= 0) { block = 7; continue; }
                case 5:
                    arg2 = ((api.androidx.recyclerview.widget.GridLayoutManager) self).getSpanCount();
                    if (arg1 < arg2) { block = 7; continue; }
                case 6:
                    block = 3; continue;
                case 7:
                    return i1;
            }
        }
    }

    /** h(Z)V */
    public static void h(Object self, int arg1) throws Throwable {
        ((api.com.adguard.mobile.multikit.common.ui.dsl.recycler.layoutmanager.GridRecyclerLayoutManager) self).a = arg1;
        return;
    }

    /** onAttachedToWindow(Landroidx/recyclerview/widget/RecyclerView;)V */
    public static void onAttachedToWindow(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.androidx.recyclerview.widget.RecyclerView$LayoutManager) self).$parent$onAttachedToWindow(arg1);
                    arg1 = ((api.com.adguard.mobile.multikit.common.ui.dsl.recycler.layoutmanager.GridRecyclerLayoutManager) self).c();
                    arg1 = ((api.java.lang.Iterable) arg1).iterator();
                case 1:
                    i0 = ((api.java.util.Iterator) arg1).hasNext();
                    if (i0 == 0) { block = 3; continue; }
                case 2:
                    o0 = ((api.java.util.Iterator) arg1).next();
                    o0 = bridge.Runtime.cast(o0, api.B6.a.class);
                    ((api.B6.a) o0).invoke();
                    block = 1; continue;
                case 3:
                    return;
            }
        }
    }

    /** onDetachedFromWindow(Landroidx/recyclerview/widget/RecyclerView;Landroidx/recyclerview/widget/RecyclerView$Recycler;)V */
    public static void onDetachedFromWindow(Object self, Object arg1, Object arg2) throws Throwable {
        int iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.androidx.recyclerview.widget.LinearLayoutManager) self).$parent$onDetachedFromWindow(arg1, arg2);
                    arg1 = ((api.com.adguard.mobile.multikit.common.ui.dsl.recycler.layoutmanager.GridRecyclerLayoutManager) self).d();
                    arg1 = ((api.java.lang.Iterable) arg1).iterator();
                case 1:
                    iA2 = ((api.java.util.Iterator) arg1).hasNext();
                    if (iA2 == 0) { block = 3; continue; }
                case 2:
                    arg2 = ((api.java.util.Iterator) arg1).next();
                    arg2 = bridge.Runtime.cast(arg2, api.B6.a.class);
                    ((api.B6.a) arg2).invoke();
                    block = 1; continue;
                case 3:
                    return;
            }
        }
    }

    /** onFocusSearchFailed(Landroid/view/View;ILandroidx/recyclerview/widget/RecyclerView$Recycler;Landroidx/recyclerview/widget/RecyclerView$State;)Landroid/view/View; */
    public static Object onFocusSearchFailed(Object self, Object arg1, int arg2, Object arg3, Object arg4) throws Throwable {
        Object o0 = null, o2 = null, o3 = null;
        int i0 = 0, i1 = 0, i2 = 0, iA1 = 0, iA3 = 0, iA4 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "focused";
                    api.kotlin.jvm.internal.p.f(arg1, o0);
                    o0 = "recycler";
                    api.kotlin.jvm.internal.p.f(arg3, o0);
                    o0 = "state";
                    api.kotlin.jvm.internal.p.f(arg4, o0);
                    arg3 = ((api.androidx.recyclerview.widget.GridLayoutManager) self).$parent$onFocusSearchFailed(arg1, arg2, arg3, arg4);
                    if (arg3 != null) { block = 2; continue; }
                case 1:
                    iA1 = 0;
                    arg1 = null;
                    return arg1;
                case 2:
                    iA1 = ((api.androidx.recyclerview.widget.RecyclerView$LayoutManager) self).getPosition(arg1);
                    arg2 = ((api.com.adguard.mobile.multikit.common.ui.dsl.recycler.layoutmanager.GridRecyclerLayoutManager) self).f(iA1, arg2);
                    arg3 = api.H6.h.$allocate();
                    iA4 = api.java.lang.Math.min(iA1, arg2);
                    i0 = api.java.lang.Math.max(iA1, arg2);
                    ((api.H6.h) arg3).$init(iA4, i0);
                    arg4 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) arg4).$init();
                    arg3 = ((api.java.lang.Iterable) arg3).iterator();
                case 3:
                    i0 = ((api.java.util.Iterator) arg3).hasNext();
                    i1 = 1;
                    if (i0 == 0) { block = 6; continue; }
                case 4:
                    o0 = ((api.java.util.Iterator) arg3).next();
                    o2 = o0;
                    o2 = bridge.Runtime.cast(o2, api.java.lang.Number.class);
                    i2 = ((api.java.lang.Number) o2).intValue();
                    o3 = ((api.androidx.recyclerview.widget.GridLayoutManager) self).getSpanSizeLookup();
                    i2 = ((api.androidx.recyclerview.widget.GridLayoutManager$SpanSizeLookup) o3).getSpanSize(i2);
                    if (i2 == i1) { block = 3; continue; }
                case 5:
                    ((api.java.util.Collection) arg4).add(o0);
                    block = 3; continue;
                case 6:
                    iA3 = ((api.java.util.List) arg4).size();
                    if (iA1 <= arg2) { block = 8; continue; }
                case 7:
                    arg2 = arg2 - iA3;
                    block = 9; continue;
                case 8:
                    arg2 = arg2 + iA3;
                case 9:
                    arg1 = ((api.androidx.recyclerview.widget.LinearLayoutManager) self).findViewByPosition(arg2);
                    if (arg1 == null) { block = 12; continue; }
                case 10:
                    iA1 = ((api.android.view.View) arg1).isFocusable();
                    if (iA1 != i1) { block = 12; continue; }
                case 11:
                    arg1 = ((api.androidx.recyclerview.widget.LinearLayoutManager) self).findViewByPosition(arg2);
                    block = 13; continue;
                case 12:
                    arg2 = arg2 - i1;
                    block = 11; continue;
                case 13:
                    return arg1;
            }
        }
    }

    /** requestChildRectangleOnScreen(Landroidx/recyclerview/widget/RecyclerView;Landroid/view/View;Landroid/graphics/Rect;ZZ)Z */
    public static int requestChildRectangleOnScreen(Object self, Object arg1, Object arg2, Object arg3, int arg4, int arg5) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, oA4 = null;
        int i4 = 0, i5 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "parent";
                    api.kotlin.jvm.internal.p.f(arg1, o0);
                    o0 = "child";
                    api.kotlin.jvm.internal.p.f(arg2, o0);
                    o0 = "rect";
                    api.kotlin.jvm.internal.p.f(arg3, o0);
                    if (arg4 != 0) { block = 5; continue; }
                case 1:
                    arg4 = ((api.com.adguard.mobile.multikit.common.ui.dsl.recycler.layoutmanager.GridRecyclerLayoutManager) self).a;
                    if (arg4 == 0) { block = 3; continue; }
                case 2:
                    block = 5; continue;
                case 3:
                    arg4 = 0;
                    oA4 = null;
                case 4:
                    i4 = arg4;
                    block = 6; continue;
                case 5:
                    arg4 = 1;
                    block = 4; continue;
                case 6:
                    o0 = self;
                    o1 = arg1;
                    o2 = arg2;
                    o3 = arg3;
                    i5 = arg5;
                    iA1 = ((api.androidx.recyclerview.widget.RecyclerView$LayoutManager) o0).$parent$requestChildRectangleOnScreen(o1, o2, o3, i4, i5);
                    return iA1;
            }
        }
    }
}
