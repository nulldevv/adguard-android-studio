package lowered.R4;

/** SwipeToRemoveItemTouchHelper.kt (R4.k) */
public final class SwipeToRemoveItemTouchHelper {
    /** Lkotlin/jvm/functions/Function1; */
    public Object backgroundColorProvider;
    /** Li5/d; */
    public Object snackMessageText;
    public int snackActionText;
    /** Lkotlin/jvm/functions/Function1; */
    public Object canSwipe;
    /** LC5/a; */
    public Object isItemViewSwipeEnabledHolder;
    /** LC5/b; */
    public Object swipeBackgroundHolder;
    /** LR4/i; */
    public Object drawContext;

    /** <init>(Landroidx/recyclerview/widget/RecyclerView;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Li5/d;LR4/e;ILN4/Z;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;)V */
    public static void initialize(Object self, Object recyclerView, Object backgroundColorProvider, Object swipeContentProvider, Object snackMessageText, Object snackMessageFutureTextHandler, int snackActionText, Object direction, Object processOnSwiped, Object processOnSwipedUndo, Object canSwipe, Object snackCreated) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o8 = null, o9 = null, o10 = null, o11 = null, o12 = null, o13 = null, o14 = null;
        int i0 = 0, i1 = 0, i7 = 0;
        o0 = "recyclerView";
        o2 = recyclerView;
        api.kotlin.jvm.internal.Intrinsics.g(o2, o0);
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
        o12 = canSwipe;
        api.kotlin.jvm.internal.Intrinsics.g(o12, o0);
        o0 = "snackCreated";
        o11 = snackCreated;
        api.kotlin.jvm.internal.Intrinsics.g(o11, o0);
        o13 = api.C5.Holder.$allocate();
        o0 = api.java.lang.Boolean.TRUE;
        ((api.C5.Holder) o13).$init(o0);
        o14 = api.C5.OptionalHolder.$allocate();
        i0 = 0;
        o0 = null;
        i1 = 1;
        ((api.C5.OptionalHolder) o14).$init(o0, i1, o0);
        o1 = self;
        o6 = snackMessageFutureTextHandler;
        i7 = snackActionText;
        o10 = processOnSwipedUndo;
        ((api.R4.SwipeToRemoveItemTouchHelper) o1).$init(o2, o3, o4, o5, o6, i7, o8, o9, o10, o11, o12, o13, o14);
        return;
    }

    /** <init>(Landroidx/recyclerview/widget/RecyclerView;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Li5/d;LR4/e;ILN4/Z;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;LC5/a;LC5/b;)V */
    public static void initialize$2(Object self, Object recyclerView, Object backgroundColorProvider, Object swipeContentProvider, Object snackMessageText, Object snackMessageFutureTextHandler, int snackActionText, Object direction, Object processOnSwiped, Object processOnSwipedUndo, Object snackCreated, Object canSwipe, Object isItemViewSwipeEnabledHolder, Object swipeBackgroundHolder) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o9 = null, o10 = null, o11 = null, o12 = null, o13 = null, o14 = null, o15 = null, o16 = null, o17 = null;
        int i1 = 0, i8 = 0;
        o0 = self;
        o1 = swipeBackgroundHolder;
        o15 = api.R4.SwipeCallback.$allocate();
        o3 = ((api.android.view.View) recyclerView).getContext();
        o14 = "getContext(...)";
        api.kotlin.jvm.internal.Intrinsics.f(o3, o14);
        o13 = api.R4.SwipeToRemoveItemTouchHelper$a.$allocate();
        ((api.R4.SwipeToRemoveItemTouchHelper$a) o13).$init(o1);
        o2 = o15;
        o4 = backgroundColorProvider;
        o5 = swipeContentProvider;
        o6 = snackMessageText;
        o7 = snackMessageFutureTextHandler;
        i8 = snackActionText;
        o9 = direction;
        o10 = processOnSwiped;
        o11 = processOnSwipedUndo;
        o12 = canSwipe;
        o16 = o13;
        o13 = snackCreated;
        o17 = o14;
        o14 = isItemViewSwipeEnabledHolder;
        o1 = o15;
        o15 = o16;
        ((api.R4.SwipeCallback) o2).$init(o3, o4, o5, o6, o7, i8, o9, o10, o11, o12, o13, o14, o15);
        ((api.androidx.recyclerview.widget.ItemTouchHelper) o0).$init(o1);
        o1 = backgroundColorProvider;
        ((api.R4.SwipeToRemoveItemTouchHelper) o0).backgroundColorProvider = o1;
        o1 = snackMessageText;
        ((api.R4.SwipeToRemoveItemTouchHelper) o0).snackMessageText = o1;
        i1 = snackActionText;
        ((api.R4.SwipeToRemoveItemTouchHelper) o0).snackActionText = i1;
        o1 = canSwipe;
        ((api.R4.SwipeToRemoveItemTouchHelper) o0).canSwipe = o1;
        o1 = isItemViewSwipeEnabledHolder;
        ((api.R4.SwipeToRemoveItemTouchHelper) o0).isItemViewSwipeEnabledHolder = o1;
        o1 = swipeBackgroundHolder;
        ((api.R4.SwipeToRemoveItemTouchHelper) o0).swipeBackgroundHolder = o1;
        o1 = api.R4.SwipeContent$i.$allocate();
        o2 = ((api.android.view.View) recyclerView).getContext();
        o3 = o17;
        api.kotlin.jvm.internal.Intrinsics.f(o2, o3);
        ((api.R4.SwipeContent$i) o1).$init(o2);
        ((api.R4.SwipeToRemoveItemTouchHelper) o0).drawContext = o1;
        ((api.androidx.recyclerview.widget.ItemTouchHelper) self).attachToRecyclerView(recyclerView);
        return;
    }

    /** a(Landroidx/recyclerview/widget/RecyclerView;)Le7/n; */
    public static Object a(Object self, Object recyclerView) throws Throwable {
        Object o0 = null, o1 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null;
        int i1 = 0, i2 = 0, i3 = 0, i7 = 0, i8 = 0, i9 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.recyclerview.widget.RecyclerView) recyclerView).getLayoutManager();
                    i1 = 0;
                    o1 = null;
                    if (o0 == null) { block = 17; continue; }
                case 1:
                    i2 = ((api.androidx.recyclerview.widget.RecyclerView$LayoutManager) o0).getChildCount();
                    i3 = 0;
                    o3 = null;
                    o4 = o1;
                    o5 = o4;
                case 2:
                    if (i3 >= i2) { block = 16; continue; }
                case 3:
                    o6 = ((api.androidx.recyclerview.widget.RecyclerView$LayoutManager) o0).getChildAt(i3);
                    if (o6 != null) { block = 5; continue; }
                case 4:
                    block = 15; continue;
                case 5:
                    api.kotlin.jvm.internal.Intrinsics.d(o6);
                    i7 = ((api.androidx.recyclerview.widget.RecyclerView) recyclerView).getChildAdapterPosition(o6);
                    o7 = api.java.lang.Integer.valueOf(i7);
                    i8 = ((api.java.lang.Number) o7).intValue();
                    i9 = -1;
                    if (i8 == i9) { block = 8; continue; }
                case 6:
                    o9 = ((api.R4.SwipeToRemoveItemTouchHelper) self).canSwipe;
                    o8 = api.java.lang.Integer.valueOf(i8);
                    o8 = ((api.kotlin.jvm.functions.Function1) o9).invoke(o8);
                    o8 = bridge.Runtime.cast(o8, api.java.lang.Boolean.class);
                    i8 = ((api.java.lang.Boolean) o8).booleanValue();
                    if (i8 == 0) { block = 8; continue; }
                case 7:
                    block = 9; continue;
                case 8:
                    o7 = o1;
                case 9:
                    if (o7 == null) { block = 15; continue; }
                case 10:
                    i7 = Float.floatToRawIntBits(((api.android.view.View) o6).getTranslationY());
                    i8 = 0;
                    o8 = null;
                    i7 = bridge.Runtime.cmpg(Float.intBitsToFloat(i7), Float.intBitsToFloat(i8));
                    if (i7 >= 0) { block = 12; continue; }
                case 11:
                    o4 = o6;
                    block = 15; continue;
                case 12:
                    i7 = Float.floatToRawIntBits(((api.android.view.View) o6).getTranslationY());
                    i7 = bridge.Runtime.cmpl(Float.intBitsToFloat(i7), Float.intBitsToFloat(i8));
                    if (i7 <= 0) { block = 15; continue; }
                case 13:
                    if (o5 != null) { block = 15; continue; }
                case 14:
                    o5 = o6;
                case 15:
                    i3 = i3 + 1;
                    block = 2; continue;
                case 16:
                    o1 = o4;
                    block = 18; continue;
                case 17:
                    o5 = o1;
                case 18:
                    recyclerView = api.e7.Tuples$n.$allocate();
                    ((api.e7.Tuples$n) recyclerView).$init(o1, o5);
                    return recyclerView;
            }
        }
    }

    /** b(Landroidx/recyclerview/widget/RecyclerView;)Le7/n; */
    public static Object b(Object self, Object parent) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    parent = ((api.R4.SwipeToRemoveItemTouchHelper) self).a(parent);
                    o0 = ((api.e7.Tuples$n) parent).a();
                    o0 = bridge.Runtime.cast(o0, api.android.view.View.class);
                    parent = ((api.e7.Tuples$n) parent).b();
                    parent = bridge.Runtime.cast(parent, api.android.view.View.class);
                    i1 = 0;
                    o1 = null;
                    i2 = 0;
                    o2 = null;
                    if (o0 == null) { block = 13; continue; }
                case 1:
                    if (parent == null) { block = 13; continue; }
                case 2:
                    i3 = ((api.android.view.View) o0).getBottom();
                    i4 = Float.floatToRawIntBits(((api.android.view.View) o0).getTranslationY());
                    i4 = (int) Float.intBitsToFloat(i4);
                    i3 = i3 + i4;
                    o0 = ((api.android.view.View) o0).getLayoutParams();
                    i4 = (o0 instanceof api.android.view.ViewGroup$MarginLayoutParams ? 1 : 0);
                    if (i4 == 0) { block = 4; continue; }
                case 3:
                    o0 = bridge.Runtime.cast(o0, api.android.view.ViewGroup$MarginLayoutParams.class);
                    block = 5; continue;
                case 4:
                    o0 = o1;
                case 5:
                    if (o0 == null) { block = 7; continue; }
                case 6:
                    i0 = ((api.android.view.ViewGroup$MarginLayoutParams) o0).bottomMargin;
                    block = 8; continue;
                case 7:
                    i0 = i2;
                case 8:
                    i3 = i3 + i0;
                    i0 = ((api.android.view.View) parent).getTop();
                    i4 = Float.floatToRawIntBits(((api.android.view.View) parent).getTranslationY());
                    i4 = (int) Float.intBitsToFloat(i4);
                    i0 = i0 + i4;
                    parent = ((api.android.view.View) parent).getLayoutParams();
                    i4 = (parent instanceof api.android.view.ViewGroup$MarginLayoutParams ? 1 : 0);
                    if (i4 == 0) { block = 10; continue; }
                case 9:
                    o1 = parent;
                    o1 = bridge.Runtime.cast(o1, api.android.view.ViewGroup$MarginLayoutParams.class);
                case 10:
                    if (o1 == null) { block = 12; continue; }
                case 11:
                    i2 = ((api.android.view.ViewGroup$MarginLayoutParams) o1).topMargin;
                case 12:
                    i2 = i0 - i2;
                    iA1 = i2;
                    i2 = i3;
                    block = 38; continue;
                case 13:
                    if (o0 == null) { block = 25; continue; }
                case 14:
                    iA1 = ((api.android.view.View) o0).getBottom();
                    i3 = Float.floatToRawIntBits(((api.android.view.View) o0).getTranslationY());
                    i3 = (int) Float.intBitsToFloat(i3);
                    iA1 = iA1 + i3;
                    o3 = ((api.android.view.View) o0).getLayoutParams();
                    i4 = (o3 instanceof api.android.view.ViewGroup$MarginLayoutParams ? 1 : 0);
                    if (i4 == 0) { block = 16; continue; }
                case 15:
                    o3 = bridge.Runtime.cast(o3, api.android.view.ViewGroup$MarginLayoutParams.class);
                    block = 17; continue;
                case 16:
                    o3 = o1;
                case 17:
                    if (o3 == null) { block = 19; continue; }
                case 18:
                    i3 = ((api.android.view.ViewGroup$MarginLayoutParams) o3).bottomMargin;
                    block = 20; continue;
                case 19:
                    i3 = i2;
                case 20:
                    iA1 = iA1 + i3;
                    i3 = ((api.android.view.View) o0).getBottom();
                    o0 = ((api.android.view.View) o0).getLayoutParams();
                    i4 = (o0 instanceof api.android.view.ViewGroup$MarginLayoutParams ? 1 : 0);
                    if (i4 == 0) { block = 22; continue; }
                case 21:
                    o1 = o0;
                    o1 = bridge.Runtime.cast(o1, api.android.view.ViewGroup$MarginLayoutParams.class);
                case 22:
                    if (o1 == null) { block = 24; continue; }
                case 23:
                    i2 = ((api.android.view.ViewGroup$MarginLayoutParams) o1).bottomMargin;
                case 24:
                    i2 = i2 + i3;
                    i5 = i2;
                    i2 = iA1;
                    iA1 = i5;
                    block = 38; continue;
                case 25:
                    if (parent == null) { block = 37; continue; }
                case 26:
                    i0 = ((api.android.view.View) parent).getTop();
                    o3 = ((api.android.view.View) parent).getLayoutParams();
                    i4 = (o3 instanceof api.android.view.ViewGroup$MarginLayoutParams ? 1 : 0);
                    if (i4 == 0) { block = 28; continue; }
                case 27:
                    o3 = bridge.Runtime.cast(o3, api.android.view.ViewGroup$MarginLayoutParams.class);
                    block = 29; continue;
                case 28:
                    o3 = o1;
                case 29:
                    if (o3 == null) { block = 31; continue; }
                case 30:
                    i3 = ((api.android.view.ViewGroup$MarginLayoutParams) o3).topMargin;
                    block = 32; continue;
                case 31:
                    i3 = i2;
                case 32:
                    i0 = i0 - i3;
                    i3 = ((api.android.view.View) parent).getTop();
                    i4 = Float.floatToRawIntBits(((api.android.view.View) parent).getTranslationY());
                    i4 = (int) Float.intBitsToFloat(i4);
                    i3 = i3 + i4;
                    parent = ((api.android.view.View) parent).getLayoutParams();
                    i4 = (parent instanceof api.android.view.ViewGroup$MarginLayoutParams ? 1 : 0);
                    if (i4 == 0) { block = 34; continue; }
                case 33:
                    o1 = parent;
                    o1 = bridge.Runtime.cast(o1, api.android.view.ViewGroup$MarginLayoutParams.class);
                case 34:
                    if (o1 == null) { block = 36; continue; }
                case 35:
                    i2 = ((api.android.view.ViewGroup$MarginLayoutParams) o1).topMargin;
                case 36:
                    i2 = i3 - i2;
                    iA1 = i2;
                    i2 = i0;
                    block = 38; continue;
                case 37:
                    iA1 = i2;
                case 38:
                    o0 = api.e7.Tuples$n.$allocate();
                    o1 = api.java.lang.Integer.valueOf(i2);
                    parent = api.java.lang.Integer.valueOf(iA1);
                    ((api.e7.Tuples$n) o0).$init(o1, parent);
                    return o0;
            }
        }
    }

    /** c(Z)V */
    public static void c(Object self, int enabled) throws Throwable {
        Object o0 = null, oA1 = null;
        o0 = ((api.R4.SwipeToRemoveItemTouchHelper) self).isItemViewSwipeEnabledHolder;
        oA1 = api.java.lang.Boolean.valueOf(enabled);
        ((api.C5.Holder) o0).b(oA1);
        return;
    }

    /** d(Landroid/graphics/drawable/Drawable;Landroid/graphics/Canvas;II)V */
    public static void d(Object self, Object arg1, Object arg2, int arg3, int arg4) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0;
        o0 = ((api.android.graphics.drawable.Drawable) arg1).getBounds();
        i0 = ((api.android.graphics.Rect) o0).left;
        o1 = ((api.android.graphics.drawable.Drawable) arg1).getBounds();
        i1 = ((api.android.graphics.Rect) o1).right;
        ((api.android.graphics.drawable.Drawable) arg1).setBounds(i0, arg3, i1, arg4);
        ((api.android.graphics.drawable.Drawable) arg1).draw(arg2);
        return;
    }

    /** onDraw(Landroid/graphics/Canvas;Landroidx/recyclerview/widget/RecyclerView;Landroidx/recyclerview/widget/RecyclerView$State;)V */
    public static void onDraw(Object self, Object arg1, Object parent, Object state) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o5 = null, o6 = null;
        int i0 = 0, i1 = 0, i2 = 0, i4 = 0, i5 = 0, i6 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "c";
                    api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
                    o0 = "parent";
                    api.kotlin.jvm.internal.Intrinsics.g(parent, o0);
                    o0 = "state";
                    api.kotlin.jvm.internal.Intrinsics.g(state, o0);
                    o0 = ((api.androidx.recyclerview.widget.RecyclerView) parent).getItemAnimator();
                    if (o0 == null) { block = 11; continue; }
                case 1:
                    o1 = ((api.R4.SwipeToRemoveItemTouchHelper) self).swipeBackgroundHolder;
                    o1 = ((api.C5.OptionalHolder) o1).a();
                    o1 = bridge.Runtime.cast(o1, api.R4.SwipeBackground.class);
                    if (o1 == null) { block = 10; continue; }
                case 2:
                    i0 = ((api.androidx.recyclerview.widget.RecyclerView$ItemAnimator) o0).isRunning();
                    if (i0 == 0) { block = 10; continue; }
                case 3:
                    o0 = ((api.R4.SwipeToRemoveItemTouchHelper) self).b(parent);
                    o2 = ((api.e7.Tuples$n) o0).a();
                    o2 = bridge.Runtime.cast(o2, api.java.lang.Number.class);
                    i2 = ((api.java.lang.Number) o2).intValue();
                    o0 = ((api.e7.Tuples$n) o0).b();
                    o0 = bridge.Runtime.cast(o0, api.java.lang.Number.class);
                    i0 = ((api.java.lang.Number) o0).intValue();
                    o3 = ((api.R4.SwipeBackground) o1).a();
                    if (o3 == null) { block = 5; continue; }
                case 4:
                    ((api.R4.SwipeToRemoveItemTouchHelper) self).d(o3, arg1, i2, i0);
                case 5:
                    o3 = ((api.R4.SwipeBackground) o1).b();
                    if (o3 == null) { block = 11; continue; }
                case 6:
                    i4 = ((api.android.graphics.Canvas) arg1).save();
                case 7:
                    try {
                        o5 = ((api.R4.SwipeBackground) o1).c();
                        i5 = ((api.android.graphics.Rect) o5).left;
                        o6 = ((api.R4.SwipeBackground) o1).c();
                        i6 = ((api.android.graphics.Rect) o6).right;
                        ((api.android.graphics.Canvas) arg1).clipRect(i5, i2, i6, i0);
                        o0 = ((api.R4.SwipeBackground) o1).c();
                        i1 = ((api.R4.SwipeBackground) o1).d();
                        o2 = ((api.R4.SwipeToRemoveItemTouchHelper) self).drawContext;
                        ((api.R4.SwipeContent$h) o3).a(arg1, o0, i1, o2);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 9; continue;
                    }
                case 8:
                    ((api.android.graphics.Canvas) arg1).restoreToCount(i4);
                    block = 11; continue;
                case 9:
                    parent = caughtError;
                    ((api.android.graphics.Canvas) arg1).restoreToCount(i4);
                    throw (Throwable) parent;
                case 10:
                    o0 = ((api.R4.SwipeToRemoveItemTouchHelper) self).swipeBackgroundHolder;
                    ((api.C5.OptionalHolder) o0).d();
                case 11:
                    ((api.androidx.recyclerview.widget.ItemTouchHelper) self).$parent$onDraw(arg1, parent, state);
                    return;
            }
        }
    }
}
