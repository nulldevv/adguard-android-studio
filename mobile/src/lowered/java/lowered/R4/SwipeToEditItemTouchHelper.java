package lowered.R4;

/** SwipeToEditItemTouchHelper.kt (R4.j) */
public final class SwipeToEditItemTouchHelper {
    /** Lkotlin/jvm/functions/Function1; */
    public Object backgroundColorProvider;
    /** Li5/d; */
    public Object snackMessageText;
    public int snackActionText;
    /** LC5/a; */
    public Object isItemViewSwipeEnabledHolder;

    /** <init>(Landroidx/recyclerview/widget/RecyclerView;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Li5/d;LR4/e;ILN4/Z;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;)V */
    public static void initialize(Object self, Object recyclerView, Object backgroundColorProvider, Object swipeContentProvider, Object snackMessageText, Object snackMessageFutureTextHandler, int snackActionText, Object direction, Object processOnSwiped, Object processOnSwipedUndo, Object canSwipe, Object snackCreated) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o8 = null, o9 = null, o10 = null, o11 = null, o12 = null, o13 = null;
        int i7 = 0;
        o0 = "recyclerView";
        o2 = recyclerView;
        api.kotlin.jvm.internal.Intrinsics.g(recyclerView, o0);
        o0 = "backgroundColorProvider";
        o3 = backgroundColorProvider;
        api.kotlin.jvm.internal.Intrinsics.g(o3, o0);
        o0 = "swipeContentProvider";
        o4 = swipeContentProvider;
        api.kotlin.jvm.internal.Intrinsics.g(o4, o0);
        o0 = "snackMessageText";
        o5 = snackMessageText;
        api.kotlin.jvm.internal.Intrinsics.g(o5, o0);
        o0 = "direction";
        o8 = direction;
        api.kotlin.jvm.internal.Intrinsics.g(o8, o0);
        o0 = "processOnSwiped";
        o9 = processOnSwiped;
        api.kotlin.jvm.internal.Intrinsics.g(o9, o0);
        o0 = "canSwipe";
        o11 = canSwipe;
        api.kotlin.jvm.internal.Intrinsics.g(o11, o0);
        o0 = "snackCreated";
        o12 = snackCreated;
        api.kotlin.jvm.internal.Intrinsics.g(o12, o0);
        o13 = api.C5.Holder.$allocate();
        o0 = api.java.lang.Boolean.TRUE;
        ((api.C5.Holder) o13).$init(o0);
        o1 = self;
        o6 = snackMessageFutureTextHandler;
        i7 = snackActionText;
        o10 = processOnSwipedUndo;
        ((api.R4.SwipeToEditItemTouchHelper) o1).$init(o2, o3, o4, o5, o6, i7, o8, o9, o10, o11, o12, o13);
        return;
    }

    /** <init>(Landroidx/recyclerview/widget/RecyclerView;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Li5/d;LR4/e;ILN4/Z;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;LC5/a;)V */
    public static void initialize$2(Object self, Object recyclerView, Object backgroundColorProvider, Object swipeContentProvider, Object snackMessageText, Object snackMessageFutureTextHandler, int snackActionText, Object direction, Object processOnSwiped, Object processOnSwipedUndo, Object canSwipe, Object snackCreated, Object isItemViewSwipeEnabledHolder) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o8 = null, o9 = null, o10 = null, o11 = null, o12 = null, o13 = null, o14 = null, o15 = null, o17 = null, o18 = null;
        int i1 = 0, i7 = 0, i16 = 0, i17 = 0;
        long l9 = 0L;
        o0 = self;
        o3 = backgroundColorProvider;
        o4 = swipeContentProvider;
        o5 = snackMessageText;
        o6 = snackMessageFutureTextHandler;
        i7 = snackActionText;
        o8 = direction;
        o11 = processOnSwiped;
        o12 = processOnSwipedUndo;
        o13 = canSwipe;
        o14 = snackCreated;
        o15 = isItemViewSwipeEnabledHolder;
        o9 = api.R4.CustomThresholdSwipeCallback.$allocate();
        o1 = o9;
        o10 = ((api.android.view.View) recyclerView).getContext();
        o2 = o10;
        swipeContentProvider = o9;
        o9 = "getContext(...)";
        api.kotlin.jvm.internal.Intrinsics.f(o10, o9);
        i16 = 128;
        i17 = 0;
        o17 = null;
        l9 = 0L;
        o18 = swipeContentProvider;
        ((api.R4.CustomThresholdSwipeCallback) o1).$init(o2, o3, o4, o5, o6, i7, o8, Double.longBitsToDouble(l9), o11, o12, o13, o14, o15, i16, o17);
        o1 = o18;
        ((api.androidx.recyclerview.widget.ItemTouchHelper) o0).$init(o1);
        o1 = backgroundColorProvider;
        ((api.R4.SwipeToEditItemTouchHelper) o0).backgroundColorProvider = o1;
        o1 = snackMessageText;
        ((api.R4.SwipeToEditItemTouchHelper) o0).snackMessageText = o1;
        i1 = snackActionText;
        ((api.R4.SwipeToEditItemTouchHelper) o0).snackActionText = i1;
        o1 = isItemViewSwipeEnabledHolder;
        ((api.R4.SwipeToEditItemTouchHelper) o0).isItemViewSwipeEnabledHolder = o1;
        ((api.androidx.recyclerview.widget.ItemTouchHelper) self).attachToRecyclerView(recyclerView);
        return;
    }

    /** a(Z)V */
    public static void a(Object self, int enabled) throws Throwable {
        Object o0 = null, oA1 = null;
        o0 = ((api.R4.SwipeToEditItemTouchHelper) self).isItemViewSwipeEnabledHolder;
        oA1 = api.java.lang.Boolean.valueOf(enabled);
        ((api.C5.Holder) o0).b(oA1);
        return;
    }
}
