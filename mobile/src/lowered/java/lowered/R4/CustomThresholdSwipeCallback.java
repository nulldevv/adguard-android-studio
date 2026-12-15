package lowered.R4;

/** CustomThresholdSwipeCallback.kt (R4.d) */
public final class CustomThresholdSwipeCallback {
    /** LR4/d$a; */
    public static Object v;
    /** Lkotlin/jvm/functions/Function1; */
    public Object backgroundColorProvider;
    /** Li5/d; */
    public Object message;
    public int actionId;
    public double onSwipedInvokedWidthRatio;
    /** Lkotlin/jvm/functions/Function1; */
    public Object processOnSwiped;
    /** Lkotlin/jvm/functions/Function2; */
    public Object processOnSwipedUndo;
    /** Lkotlin/jvm/functions/Function1; */
    public Object canSwipe;
    /** Lkotlin/jvm/functions/Function1; */
    public Object snackCreated;
    /** LC5/a; */
    public Object isItemViewSwipeEnabledHolder;
    public boolean swipeShouldBeHandled;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = api.R4.CustomThresholdSwipeCallback$a.$allocate();
        i1 = 0;
        o1 = null;
        ((api.R4.CustomThresholdSwipeCallback$a) o0).$init(o1);
        api.R4.CustomThresholdSwipeCallback.v = o0;
        return;
    }

    /** <init>(Landroid/content/Context;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Li5/d;LR4/e;ILN4/Z;DLkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;LC5/a;)V */
    public static void initialize(Object self, Object context, Object backgroundColorProvider, Object swipeContentProvider, Object message, Object futureMessageHandler, int actionId, Object direction, double onSwipedInvokedWidthRatio, Object processOnSwiped, Object processOnSwipedUndo, Object canSwipe, Object snackCreated, Object isItemViewSwipeEnabledHolder) throws Throwable {
        long bits8 = Double.doubleToRawLongBits(onSwipedInvokedWidthRatio);
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null, o10 = null, o11 = null, o12 = null, o13 = null;
        int i0 = 0;
        long l0 = 0L;
        o7 = self;
        o8 = backgroundColorProvider;
        o9 = message;
        o10 = processOnSwiped;
        o11 = canSwipe;
        o12 = snackCreated;
        o13 = isItemViewSwipeEnabledHolder;
        o0 = "context";
        o1 = context;
        api.kotlin.jvm.internal.Intrinsics.g(context, o0);
        o0 = "backgroundColorProvider";
        api.kotlin.jvm.internal.Intrinsics.g(o8, o0);
        o0 = "swipeContentProvider";
        o3 = swipeContentProvider;
        api.kotlin.jvm.internal.Intrinsics.g(o3, o0);
        o0 = "message";
        api.kotlin.jvm.internal.Intrinsics.g(o9, o0);
        o0 = "direction";
        o4 = direction;
        api.kotlin.jvm.internal.Intrinsics.g(o4, o0);
        o0 = "processOnSwiped";
        api.kotlin.jvm.internal.Intrinsics.g(o10, o0);
        o0 = "canSwipe";
        api.kotlin.jvm.internal.Intrinsics.g(o11, o0);
        o0 = "snackCreated";
        api.kotlin.jvm.internal.Intrinsics.g(o12, o0);
        o0 = "isItemViewSwipeEnabledHolder";
        api.kotlin.jvm.internal.Intrinsics.g(o13, o0);
        o0 = self;
        o2 = backgroundColorProvider;
        o5 = canSwipe;
        o6 = isItemViewSwipeEnabledHolder;
        ((api.R4.AbstractSwipeCallback) o0).$init(o1, o2, o3, o4, o5, o6);
        ((api.R4.CustomThresholdSwipeCallback) o7).backgroundColorProvider = o8;
        ((api.R4.CustomThresholdSwipeCallback) o7).message = o9;
        i0 = actionId;
        ((api.R4.CustomThresholdSwipeCallback) o7).actionId = i0;
        l0 = bits8;
        ((api.R4.CustomThresholdSwipeCallback) o7).onSwipedInvokedWidthRatio = Double.longBitsToDouble(l0);
        ((api.R4.CustomThresholdSwipeCallback) o7).processOnSwiped = o10;
        o0 = processOnSwipedUndo;
        ((api.R4.CustomThresholdSwipeCallback) o7).processOnSwipedUndo = o0;
        ((api.R4.CustomThresholdSwipeCallback) o7).canSwipe = o11;
        ((api.R4.CustomThresholdSwipeCallback) o7).snackCreated = o12;
        ((api.R4.CustomThresholdSwipeCallback) o7).isItemViewSwipeEnabledHolder = o13;
        return;
    }

    /** <init>(Landroid/content/Context;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Li5/d;LR4/e;ILN4/Z;DLkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;LC5/a;ILkotlin/jvm/internal/h;)V */
    public static void initialize$2(Object self, Object arg1, Object arg2, Object arg3, Object arg4, Object arg5, int arg6, Object arg7, double arg8, Object arg9, Object arg10, Object arg11, Object arg12, Object arg13, int arg14, Object arg15) throws Throwable {
        long bits8 = Double.doubleToRawLongBits(arg8);
        Object o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o9 = null, o12 = null, o13 = null, o14 = null, o15 = null, o16 = null;
        int i0 = 0, i8 = 0;
        long l0 = 0L, l10 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = arg14;
                    i0 = i0 & 128;
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    l0 = 4600877379321698714L;
                    l10 = l0;
                    block = 3; continue;
                case 2:
                    l10 = bits8;
                case 3:
                    o2 = self;
                    o3 = arg1;
                    o4 = arg2;
                    o5 = arg3;
                    o6 = arg4;
                    o7 = arg5;
                    i8 = arg6;
                    o9 = arg7;
                    o12 = arg9;
                    o13 = arg10;
                    o14 = arg11;
                    o15 = arg12;
                    o16 = arg13;
                    ((api.R4.CustomThresholdSwipeCallback) o2).$init(o3, o4, o5, o6, o7, i8, o9, Double.longBitsToDouble(l10), o12, o13, o14, o15, o16);
                    return;
            }
        }
    }

    /** b(Landroid/view/View;Landroid/graphics/Canvas;Landroidx/recyclerview/widget/RecyclerView;Landroidx/recyclerview/widget/RecyclerView$ViewHolder;FZ)V */
    public static void b(Object self, Object itemView, Object canvas, Object recyclerView, Object viewHolder, float dX, int isCurrentlyActive) throws Throwable {
        int bits5 = Float.floatToRawIntBits(dX);
        Object o0 = null;
        int iA3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "itemView";
                    api.kotlin.jvm.internal.Intrinsics.g(itemView, o0);
                    o0 = "canvas";
                    api.kotlin.jvm.internal.Intrinsics.g(canvas, o0);
                    o0 = "recyclerView";
                    api.kotlin.jvm.internal.Intrinsics.g(recyclerView, o0);
                    recyclerView = "viewHolder";
                    api.kotlin.jvm.internal.Intrinsics.g(viewHolder, recyclerView);
                    iA3 = 0;
                    recyclerView = null;
                    iA3 = bridge.Runtime.cmpg(Float.intBitsToFloat(bits5), Float.intBitsToFloat(iA3));
                    if (iA3 != 0) { block = 4; continue; }
                case 1:
                    if (isCurrentlyActive != 0) { block = 5; continue; }
                case 2:
                    iA3 = ((api.R4.CustomThresholdSwipeCallback) self).swipeShouldBeHandled;
                    if (iA3 == 0) { block = 5; continue; }
                case 3:
                    ((api.R4.CustomThresholdSwipeCallback) self).g(viewHolder);
                    block = 5; continue;
                case 4:
                    ((api.R4.CustomThresholdSwipeCallback) self).h(isCurrentlyActive, Float.intBitsToFloat(bits5), itemView);
                case 5:
                    ((api.R4.AbstractSwipeCallback) self).a(canvas, viewHolder, itemView, Float.intBitsToFloat(bits5));
                    ((api.R4.AbstractSwipeCallback) self).c(canvas, viewHolder, itemView, Float.intBitsToFloat(bits5));
                    return;
            }
        }
    }

    /** g(Landroidx/recyclerview/widget/RecyclerView$ViewHolder;)V */
    public static void g(Object self, Object viewHolder) throws Throwable {
        Object o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null;
        int i0 = 0, i4 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.R4.CustomThresholdSwipeCallback) self).swipeShouldBeHandled;
                    if (i0 != 0) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    o3 = ((api.R4.CustomThresholdSwipeCallback) self).message;
                    i0 = ((api.R4.CustomThresholdSwipeCallback) self).actionId;
                    o5 = api.java.lang.Integer.valueOf(i0);
                    o6 = ((api.R4.CustomThresholdSwipeCallback) self).processOnSwiped;
                    o7 = ((api.R4.CustomThresholdSwipeCallback) self).processOnSwipedUndo;
                    o8 = ((api.R4.CustomThresholdSwipeCallback) self).snackCreated;
                    i4 = 0;
                    o4 = null;
                    o1 = self;
                    o2 = viewHolder;
                    ((api.R4.AbstractSwipeCallback) o1).f(o2, o3, o4, o5, o6, o7, o8);
                    iA1 = 0;
                    viewHolder = null;
                    ((api.R4.CustomThresholdSwipeCallback) self).swipeShouldBeHandled = iA1;
                    return;
            }
        }
    }

    /** getSwipeThreshold(Landroidx/recyclerview/widget/RecyclerView$ViewHolder;)F */
    public static float getSwipeThreshold(Object self, Object viewHolder) throws Throwable {
        Object o0 = null;
        int iA1 = 0;
        o0 = "viewHolder";
        api.kotlin.jvm.internal.Intrinsics.g(viewHolder, o0);
        iA1 = 0x3f800000;
        return Float.intBitsToFloat(iA1);
    }

    /** getSwipeVelocityThreshold(F)F */
    public static float getSwipeVelocityThreshold(Object self, float defaultValue) throws Throwable {
        int bits1 = Float.floatToRawIntBits(defaultValue);
        Object oA1 = null;
        bits1 = 0;
        oA1 = null;
        bits1 = Float.floatToRawIntBits(((api.androidx.recyclerview.widget.ItemTouchHelper$Callback) self).$parent$getSwipeVelocityThreshold(Float.intBitsToFloat(bits1)));
        return Float.intBitsToFloat(bits1);
    }

    /** h(ZFLandroid/view/View;)V */
    public static void h(Object self, int currentlyActive, float dX, Object itemView) throws Throwable {
        int bits2 = Float.floatToRawIntBits(dX);
        Object oA1 = null;
        int iA3 = 0;
        long l0 = 0L, l2 = 0L, lA1 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (currentlyActive == 0) { block = 5; continue; }
                case 1:
                    currentlyActive = (int) Float.intBitsToFloat(bits2);
                    currentlyActive = api.java.lang.Math.abs(currentlyActive);
                    lA1 = Double.doubleToRawLongBits((double) currentlyActive);
                    iA3 = ((api.android.view.View) itemView).getWidth();
                    l0 = Double.doubleToRawLongBits((double) iA3);
                    l2 = Double.doubleToRawLongBits(((api.R4.CustomThresholdSwipeCallback) self).onSwipedInvokedWidthRatio);
                    l0 = Double.doubleToRawLongBits(Double.longBitsToDouble(l0) * Double.longBitsToDouble(l2));
                    currentlyActive = bridge.Runtime.cmpl(Double.longBitsToDouble(lA1), Double.longBitsToDouble(l0));
                    if (currentlyActive <= 0) { block = 3; continue; }
                case 2:
                    currentlyActive = 1;
                    block = 4; continue;
                case 3:
                    currentlyActive = 0;
                    oA1 = null;
                case 4:
                    ((api.R4.CustomThresholdSwipeCallback) self).swipeShouldBeHandled = currentlyActive;
                case 5:
                    return;
            }
        }
    }

    /** onSwiped(Landroidx/recyclerview/widget/RecyclerView$ViewHolder;I)V */
    public static void onSwiped(Object self, Object viewHolder, int direction) throws Throwable {
        Object oA2 = null;
        oA2 = "viewHolder";
        api.kotlin.jvm.internal.Intrinsics.g(viewHolder, oA2);
        ((api.R4.CustomThresholdSwipeCallback) self).g(viewHolder);
        return;
    }
}
