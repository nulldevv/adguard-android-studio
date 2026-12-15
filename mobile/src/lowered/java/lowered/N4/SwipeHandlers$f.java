package lowered.N4;

/** SwipeHandlers.kt (N4.f) */
public final class SwipeHandlers$f {
    /** LR4/c; */
    public Object customSwipeStrategy;
    public double customSwipeThresholdRatio;
    /** Lkotlin/jvm/functions/Function1; */
    public Object backgroundColorProvider;
    /** Lkotlin/jvm/functions/Function1; */
    public Object swipeContentProvider;

    /** k(Landroidx/recyclerview/widget/RecyclerView;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;)LR4/b; */
    public static Object k(Object self, Object recycler, Object processOnSwiped, Object processOnSwipedUndo, Object processSwipeIf, Object snackCreated) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o9 = null, o10 = null, o11 = null, o12 = null, o13 = null, o14 = null, o15 = null;
        int i8 = 0, i11 = 0, i15 = 0;
        long l7 = 0L, l15 = 0L, l16 = 0L;
        o0 = self;
        o1 = "recycler";
        o3 = recycler;
        api.kotlin.jvm.internal.Intrinsics.g(o3, o1);
        o1 = "processOnSwiped";
        o10 = processOnSwiped;
        api.kotlin.jvm.internal.Intrinsics.g(o10, o1);
        o1 = "processSwipeIf";
        o12 = processSwipeIf;
        api.kotlin.jvm.internal.Intrinsics.g(o12, o1);
        o1 = "snackCreated";
        o13 = snackCreated;
        api.kotlin.jvm.internal.Intrinsics.g(o13, o1);
        o1 = api.R4.CustomSwipeItemTouchHelper.$allocate();
        o4 = ((api.N4.SwipeHandlers$f) self).getBackgroundColorProvider();
        o5 = ((api.N4.SwipeHandlers$f) self).getSwipeContentProvider();
        o6 = ((api.N4.SwipeHandlers$a0) self).f();
        ((api.N4.SwipeHandlers$a0) self).e();
        i8 = ((api.N4.SwipeHandlers$a0) self).d();
        o9 = ((api.N4.SwipeHandlers$a0) self).c();
        o14 = ((api.N4.SwipeHandlers$f) o0).customSwipeStrategy;
        i11 = i8;
        l7 = Double.doubleToRawLongBits(((api.N4.SwipeHandlers$f) o0).customSwipeThresholdRatio);
        i15 = 0;
        o15 = null;
        o2 = o1;
        l16 = l7;
        o7 = o15;
        i8 = i11;
        o11 = processOnSwipedUndo;
        l15 = l16;
        ((api.R4.CustomSwipeItemTouchHelper) o2).$init(o3, o4, o5, o6, o7, i8, o9, o10, o11, o12, o13, o14, Double.longBitsToDouble(l15));
        return o1;
    }

    /** l()Lkotlin/jvm/functions/Function1; */
    public static Object getAction(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.N4.SwipeHandlers$a0) self).b();
        return o0;
    }

    /** m()Lkotlin/jvm/functions/Function1; */
    public static Object getBackgroundColorProvider(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.N4.SwipeHandlers$f) self).backgroundColorProvider;
        return o0;
    }

    /** n()LR4/c; */
    public static Object getCustomSwipeStrategy(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.N4.SwipeHandlers$f) self).customSwipeStrategy;
        return o0;
    }

    /** o()Lkotlin/jvm/functions/Function1; */
    public static Object getSwipeContentProvider(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.N4.SwipeHandlers$f) self).swipeContentProvider;
        return o0;
    }

    /** p()Lkotlin/jvm/functions/Function1; */
    public static Object getSwipeIf(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.N4.SwipeHandlers$a0) self).g();
        return o0;
    }

    /** q()Lkotlin/jvm/functions/Function1; */
    public static Object getUndo(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.N4.SwipeHandlers$a0) self).h();
        return o0;
    }
}
