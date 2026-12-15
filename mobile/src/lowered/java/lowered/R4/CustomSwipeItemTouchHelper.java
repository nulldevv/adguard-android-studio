package lowered.R4;

/** CustomSwipeItemTouchHelper.kt (R4.b) */
public final class CustomSwipeItemTouchHelper {
    /** Lkotlin/jvm/functions/Function1; */
    public Object backgroundColorProvider;
    /** Li5/d; */
    public Object snackMessageText;
    public int snackActionText;
    /** LC5/a; */
    public Object isItemViewSwipeEnabledHolder;
    /** LC5/b; */
    public Object swipeBackgroundHolder;

    /** <init>(Landroidx/recyclerview/widget/RecyclerView;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Li5/d;LR4/e;ILN4/Z;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;LC5/a;LC5/b;LR4/c;D)V */
    public static void initialize(Object self, Object recyclerView, Object backgroundColorProvider, Object swipeContentProvider, Object snackMessageText, Object snackMessageFutureTextHandler, int snackActionText, Object direction, Object processOnSwiped, Object processOnSwipedUndo, Object canSwipe, Object snackCreated, Object isItemViewSwipeEnabledHolder, Object swipeBackgroundHolder, Object swipeStrategy, double customSwipeThresholdRatio) throws Throwable {
        long bits15 = Double.doubleToRawLongBits(customSwipeThresholdRatio);
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null, o10 = null, o11 = null, o12 = null, o13 = null, o14 = null, o15 = null, o16 = null, o17 = null, o18 = null;
        int i2 = 0, i3 = 0, i8 = 0, i10 = 0;
        long l12 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = self;
                    o1 = swipeBackgroundHolder;
                    o2 = api.R4.CustomSwipeItemTouchHelper$b.a;
                    i3 = ((api.java.lang.Enum) swipeStrategy).ordinal();
                    i2 = ((int[]) o2)[i3];
                    i3 = 1;
                    if (i2 == i3) { block = 4; continue; }
                case 1:
                    i3 = 2;
                    if (i2 != i3) { block = 3; continue; }
                case 2:
                    o5 = ((api.android.view.View) recyclerView).getContext();
                    o2 = api.R4.CustomThresholdSwipeCallback.$allocate();
                    api.kotlin.jvm.internal.Intrinsics.d(o5);
                    o4 = o2;
                    o6 = backgroundColorProvider;
                    o7 = swipeContentProvider;
                    o8 = snackMessageText;
                    o9 = snackMessageFutureTextHandler;
                    i10 = snackActionText;
                    o11 = direction;
                    l12 = bits15;
                    o14 = processOnSwiped;
                    o15 = processOnSwipedUndo;
                    o16 = canSwipe;
                    o17 = snackCreated;
                    o18 = isItemViewSwipeEnabledHolder;
                    ((api.R4.CustomThresholdSwipeCallback) o4).$init(o5, o6, o7, o8, o9, i10, o11, Double.longBitsToDouble(l12), o14, o15, o16, o17, o18);
                    block = 5; continue;
                case 3:
                    o1 = api.e7.NoWhenBranchMatchedException.$allocate();
                    ((api.e7.NoWhenBranchMatchedException) o1).$init();
                    throw (Throwable) o1;
                case 4:
                    o16 = api.R4.SwipeCallback.$allocate();
                    o3 = ((api.android.view.View) recyclerView).getContext();
                    o2 = "getContext(...)";
                    api.kotlin.jvm.internal.Intrinsics.f(o3, o2);
                    o15 = api.R4.CustomSwipeItemTouchHelper$a.$allocate();
                    ((api.R4.CustomSwipeItemTouchHelper$a) o15).$init(o1);
                    o2 = o16;
                    o4 = backgroundColorProvider;
                    o5 = swipeContentProvider;
                    o6 = snackMessageText;
                    o7 = snackMessageFutureTextHandler;
                    i8 = snackActionText;
                    o9 = direction;
                    o10 = processOnSwiped;
                    o11 = processOnSwipedUndo;
                    o12 = canSwipe;
                    o13 = snackCreated;
                    o14 = isItemViewSwipeEnabledHolder;
                    ((api.R4.SwipeCallback) o2).$init(o3, o4, o5, o6, o7, i8, o9, o10, o11, o12, o13, o14, o15);
                case 5:
                    ((api.androidx.recyclerview.widget.ItemTouchHelper) o0).$init(o2);
                    o2 = backgroundColorProvider;
                    ((api.R4.CustomSwipeItemTouchHelper) o0).backgroundColorProvider = o2;
                    o2 = snackMessageText;
                    ((api.R4.CustomSwipeItemTouchHelper) o0).snackMessageText = o2;
                    i2 = snackActionText;
                    ((api.R4.CustomSwipeItemTouchHelper) o0).snackActionText = i2;
                    o2 = isItemViewSwipeEnabledHolder;
                    ((api.R4.CustomSwipeItemTouchHelper) o0).isItemViewSwipeEnabledHolder = o2;
                    ((api.R4.CustomSwipeItemTouchHelper) o0).swipeBackgroundHolder = o1;
                    ((api.androidx.recyclerview.widget.ItemTouchHelper) self).attachToRecyclerView(recyclerView);
                    return;
            }
        }
    }

    /** <init>(Landroidx/recyclerview/widget/RecyclerView;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Li5/d;LR4/e;ILN4/Z;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;LR4/c;D)V */
    public static void initialize$2(Object self, Object recyclerView, Object backgroundColorProvider, Object swipeContentProvider, Object snackMessageText, Object snackMessageFutureTextHandler, int snackActionText, Object direction, Object processOnSwiped, Object processOnSwipedUndo, Object canSwipe, Object snackCreated, Object swipeStrategy, double customSwipeThresholdRatio) throws Throwable {
        long bits13 = Double.doubleToRawLongBits(customSwipeThresholdRatio);
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o7 = null, o8 = null, o9 = null, o10 = null, o11 = null, o12 = null, o13 = null, o14 = null, o17 = null, o18 = null, o19 = null;
        int i1 = 0, i2 = 0, i6 = 0;
        long l15 = 0L;
        o0 = self;
        o1 = recyclerView;
        o2 = backgroundColorProvider;
        o3 = swipeContentProvider;
        o4 = snackMessageText;
        o5 = snackMessageFutureTextHandler;
        i6 = snackActionText;
        o7 = direction;
        o8 = processOnSwiped;
        o9 = processOnSwipedUndo;
        o10 = canSwipe;
        o11 = snackCreated;
        o14 = swipeStrategy;
        l15 = bits13;
        o12 = "recyclerView";
        o13 = recyclerView;
        api.kotlin.jvm.internal.Intrinsics.g(o13, o12);
        o12 = "backgroundColorProvider";
        o13 = backgroundColorProvider;
        api.kotlin.jvm.internal.Intrinsics.g(o13, o12);
        o12 = "swipeContentProvider";
        o13 = swipeContentProvider;
        api.kotlin.jvm.internal.Intrinsics.g(o13, o12);
        o12 = "snackMessageText";
        o13 = snackMessageText;
        api.kotlin.jvm.internal.Intrinsics.g(o13, o12);
        o12 = "direction";
        o13 = direction;
        api.kotlin.jvm.internal.Intrinsics.g(o13, o12);
        o12 = "processOnSwiped";
        o13 = processOnSwiped;
        api.kotlin.jvm.internal.Intrinsics.g(o13, o12);
        o12 = "canSwipe";
        o13 = canSwipe;
        api.kotlin.jvm.internal.Intrinsics.g(o13, o12);
        o12 = "snackCreated";
        o13 = snackCreated;
        api.kotlin.jvm.internal.Intrinsics.g(o13, o12);
        o12 = "swipeStrategy";
        o13 = swipeStrategy;
        api.kotlin.jvm.internal.Intrinsics.g(o13, o12);
        o13 = api.C5.Holder.$allocate();
        o12 = o13;
        o17 = o0;
        o0 = api.java.lang.Boolean.TRUE;
        ((api.C5.Holder) o13).$init(o0);
        o0 = api.C5.OptionalHolder.$allocate();
        o13 = o0;
        o18 = o1;
        i1 = 0;
        o1 = null;
        o19 = o2;
        i2 = 1;
        ((api.C5.OptionalHolder) o0).$init(o1, i2, o1);
        o0 = o17;
        o1 = o18;
        o2 = o19;
        ((api.R4.CustomSwipeItemTouchHelper) o0).$init(o1, o2, o3, o4, o5, i6, o7, o8, o9, o10, o11, o12, o13, o14, Double.longBitsToDouble(l15));
        return;
    }

    /** a(Z)V */
    public static void a(Object self, int enabled) throws Throwable {
        Object o0 = null, oA1 = null;
        o0 = ((api.R4.CustomSwipeItemTouchHelper) self).isItemViewSwipeEnabledHolder;
        oA1 = api.java.lang.Boolean.valueOf(enabled);
        ((api.C5.Holder) o0).b(oA1);
        return;
    }
}
