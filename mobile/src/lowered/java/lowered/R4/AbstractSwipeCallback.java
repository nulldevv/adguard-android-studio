package lowered.R4;

/** AbstractSwipeCallback.kt (R4.a) */
public abstract class AbstractSwipeCallback {
    /** Landroid/content/Context; */
    public Object context;
    /** Lkotlin/jvm/functions/Function1; */
    public Object backgroundColorProvider;
    /** Lkotlin/jvm/functions/Function1; */
    public Object swipeContentProvider;
    /** Lkotlin/jvm/functions/Function1; */
    public Object canSwipe;
    /** LC5/a; */
    public Object isItemViewSwipeEnabledHolder;
    /** Landroid/graphics/drawable/ColorDrawable; */
    public Object background;
    /** LR4/h; */
    public Object drawnContent;
    /** LN4/S; */
    public Object cachedContentEntity;
    public float elevation;
    /** Le7/g; */
    public Object serialToGetFutureResult;
    /** LR4/i; */
    public Object drawContext;

    /** b(Landroid/view/View;Landroid/graphics/Canvas;Landroidx/recyclerview/widget/RecyclerView;Landroidx/recyclerview/widget/RecyclerView$ViewHolder;FZ)V */
    public abstract void b(Object itemView, Object canvas, Object recyclerView, Object viewHolder, float dX, boolean isCurrentlyActive);

    /** <init>(Landroid/content/Context;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;LN4/Z;Lkotlin/jvm/functions/Function1;LC5/a;)V */
    public static void initialize(Object self, Object context, Object backgroundColorProvider, Object swipeContentProvider, Object direction, Object canSwipe, Object isItemViewSwipeEnabledHolder) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA2 = 0, iA4 = 0;
        o0 = "context";
        api.kotlin.jvm.internal.Intrinsics.g(context, o0);
        o0 = "backgroundColorProvider";
        api.kotlin.jvm.internal.Intrinsics.g(backgroundColorProvider, o0);
        o0 = "swipeContentProvider";
        api.kotlin.jvm.internal.Intrinsics.g(swipeContentProvider, o0);
        o0 = "direction";
        api.kotlin.jvm.internal.Intrinsics.g(direction, o0);
        o0 = "canSwipe";
        api.kotlin.jvm.internal.Intrinsics.g(canSwipe, o0);
        o0 = "isItemViewSwipeEnabledHolder";
        api.kotlin.jvm.internal.Intrinsics.g(isItemViewSwipeEnabledHolder, o0);
        i0 = 0;
        o0 = null;
        iA4 = ((api.N4.SwipeHandlers$Z) direction).getValue();
        ((api.androidx.recyclerview.widget.ItemTouchHelper$SimpleCallback) self).$init(i0, iA4);
        ((api.R4.AbstractSwipeCallback) self).context = context;
        ((api.R4.AbstractSwipeCallback) self).backgroundColorProvider = backgroundColorProvider;
        ((api.R4.AbstractSwipeCallback) self).swipeContentProvider = swipeContentProvider;
        ((api.R4.AbstractSwipeCallback) self).canSwipe = canSwipe;
        ((api.R4.AbstractSwipeCallback) self).isItemViewSwipeEnabledHolder = isItemViewSwipeEnabledHolder;
        backgroundColorProvider = api.android.graphics.drawable.ColorDrawable.$allocate();
        ((api.android.graphics.drawable.ColorDrawable) backgroundColorProvider).$init();
        ((api.R4.AbstractSwipeCallback) self).background = backgroundColorProvider;
        iA2 = api.i3.b.g1;
        iA2 = Float.floatToRawIntBits(api.y3.DimensionExtensions.b(context, iA2));
        ((api.R4.AbstractSwipeCallback) self).elevation = Float.intBitsToFloat(iA2);
        backgroundColorProvider = api.R4.AbstractSwipeCallback$b.e;
        backgroundColorProvider = api.e7.h.b(backgroundColorProvider);
        ((api.R4.AbstractSwipeCallback) self).serialToGetFutureResult = backgroundColorProvider;
        backgroundColorProvider = api.R4.SwipeContent$i.$allocate();
        ((api.R4.SwipeContent$i) backgroundColorProvider).$init(context);
        ((api.R4.AbstractSwipeCallback) self).drawContext = backgroundColorProvider;
        return;
    }

    /** a(Landroid/graphics/Canvas;Landroidx/recyclerview/widget/RecyclerView$ViewHolder;Landroid/view/View;F)V */
    public static void a(Object self, Object canvas, Object viewHolder, Object itemView, float dX) throws Throwable {
        int bits4 = Float.floatToRawIntBits(dX);
        Object o0 = null, o1 = null, oA4 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, iA2 = 0, iA3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "canvas";
                    api.kotlin.jvm.internal.Intrinsics.g(canvas, o0);
                    o0 = "viewHolder";
                    api.kotlin.jvm.internal.Intrinsics.g(viewHolder, o0);
                    o0 = "itemView";
                    api.kotlin.jvm.internal.Intrinsics.g(itemView, o0);
                    i0 = 0;
                    o0 = null;
                    i1 = bridge.Runtime.cmpl(Float.intBitsToFloat(bits4), Float.intBitsToFloat(i0));
                    if (i1 <= 0) { block = 2; continue; }
                case 1:
                    i0 = Float.floatToRawIntBits(((api.R4.AbstractSwipeCallback) self).elevation);
                    ((api.android.view.View) itemView).setElevation(Float.intBitsToFloat(i0));
                    o0 = ((api.R4.AbstractSwipeCallback) self).background;
                    i1 = ((api.android.view.View) itemView).getLeft();
                    i2 = ((api.android.view.View) itemView).getTop();
                    i3 = ((api.android.view.View) itemView).getLeft();
                    bits4 = (int) Float.intBitsToFloat(bits4);
                    i3 = i3 + bits4;
                    iA3 = ((api.android.view.View) itemView).getBottom();
                    ((api.android.graphics.drawable.Drawable) o0).setBounds(i1, i2, i3, iA3);
                    block = 5; continue;
                case 2:
                    i1 = bridge.Runtime.cmpg(Float.intBitsToFloat(bits4), Float.intBitsToFloat(i0));
                    if (i1 >= 0) { block = 4; continue; }
                case 3:
                    i0 = Float.floatToRawIntBits(((api.R4.AbstractSwipeCallback) self).elevation);
                    ((api.android.view.View) itemView).setElevation(Float.intBitsToFloat(i0));
                    o0 = ((api.R4.AbstractSwipeCallback) self).background;
                    i1 = ((api.android.view.View) itemView).getRight();
                    bits4 = (int) Float.intBitsToFloat(bits4);
                    i1 = i1 + bits4;
                    bits4 = ((api.android.view.View) itemView).getTop();
                    i2 = ((api.android.view.View) itemView).getRight();
                    iA3 = ((api.android.view.View) itemView).getBottom();
                    ((api.android.graphics.drawable.Drawable) o0).setBounds(i1, bits4, i2, iA3);
                    block = 5; continue;
                case 4:
                    oA4 = ((api.R4.AbstractSwipeCallback) self).background;
                    i1 = 0;
                    o1 = null;
                    ((api.android.graphics.drawable.Drawable) oA4).setBounds(i1, i1, i1, i1);
                    ((api.android.view.View) itemView).setElevation(Float.intBitsToFloat(i0));
                case 5:
                    iA3 = (viewHolder instanceof api.N4.UniversalViewHolder ? 1 : 0);
                    if (iA3 == 0) { block = 7; continue; }
                case 6:
                    viewHolder = bridge.Runtime.cast(viewHolder, api.N4.UniversalViewHolder.class);
                    block = 8; continue;
                case 7:
                    iA2 = 0;
                    viewHolder = null;
                case 8:
                    if (viewHolder == null) { block = 12; continue; }
                case 9:
                    viewHolder = ((api.N4.UniversalViewHolder) viewHolder).getBoundEntityHolder();
                    if (viewHolder == null) { block = 12; continue; }
                case 10:
                    viewHolder = ((api.C5.WeakHolder) viewHolder).a();
                    viewHolder = bridge.Runtime.cast(viewHolder, api.N4.RecyclerEntities$S.class);
                    if (viewHolder == null) { block = 12; continue; }
                case 11:
                    itemView = ((api.R4.AbstractSwipeCallback) self).background;
                    oA4 = ((api.R4.AbstractSwipeCallback) self).backgroundColorProvider;
                    viewHolder = ((api.kotlin.jvm.functions.Function1) oA4).invoke(viewHolder);
                    viewHolder = bridge.Runtime.cast(viewHolder, api.java.lang.Number.class);
                    iA2 = ((api.java.lang.Number) viewHolder).intValue();
                    ((api.android.graphics.drawable.ColorDrawable) itemView).setColor(iA2);
                case 12:
                    viewHolder = ((api.R4.AbstractSwipeCallback) self).background;
                    ((api.android.graphics.drawable.ColorDrawable) viewHolder).draw(canvas);
                    return;
            }
        }
    }

    /** c(Landroid/graphics/Canvas;Landroidx/recyclerview/widget/RecyclerView$ViewHolder;Landroid/view/View;F)V */
    public static void c(Object self, Object canvas, Object viewHolder, Object itemView, float dX) throws Throwable {
        int bits4 = Float.floatToRawIntBits(dX);
        Object o0 = null, o1 = null, oA4 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, iA3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "canvas";
                    api.kotlin.jvm.internal.Intrinsics.g(canvas, o0);
                    o0 = "viewHolder";
                    api.kotlin.jvm.internal.Intrinsics.g(viewHolder, o0);
                    o0 = "itemView";
                    api.kotlin.jvm.internal.Intrinsics.g(itemView, o0);
                    i0 = 0;
                    o0 = null;
                    bits4 = bridge.Runtime.cmpg(Float.intBitsToFloat(bits4), Float.intBitsToFloat(i0));
                    if (bits4 != 0) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    i0 = (viewHolder instanceof api.N4.UniversalViewHolder ? 1 : 0);
                    i1 = 0;
                    o1 = null;
                    if (i0 == 0) { block = 4; continue; }
                case 3:
                    viewHolder = bridge.Runtime.cast(viewHolder, api.N4.UniversalViewHolder.class);
                    block = 5; continue;
                case 4:
                    viewHolder = o1;
                case 5:
                    if (viewHolder == null) { block = 18; continue; }
                case 6:
                    viewHolder = ((api.N4.UniversalViewHolder) viewHolder).getBoundEntityHolder();
                    if (viewHolder == null) { block = 18; continue; }
                case 7:
                    viewHolder = ((api.C5.WeakHolder) viewHolder).a();
                    viewHolder = bridge.Runtime.cast(viewHolder, api.N4.RecyclerEntities$S.class);
                    if (viewHolder != null) { block = 9; continue; }
                case 8:
                    block = 18; continue;
                case 9:
                    o0 = ((api.R4.AbstractSwipeCallback) self).drawnContent;
                    if (o0 == null) { block = 11; continue; }
                case 10:
                    o0 = ((api.R4.AbstractSwipeCallback) self).cachedContentEntity;
                    if (viewHolder == o0) { block = 12; continue; }
                case 11:
                    o0 = ((api.R4.AbstractSwipeCallback) self).swipeContentProvider;
                    o0 = ((api.kotlin.jvm.functions.Function1) o0).invoke(viewHolder);
                    o0 = bridge.Runtime.cast(o0, api.R4.SwipeContent$h.class);
                    ((api.R4.AbstractSwipeCallback) self).drawnContent = o0;
                    ((api.R4.AbstractSwipeCallback) self).cachedContentEntity = viewHolder;
                case 12:
                    viewHolder = ((api.R4.AbstractSwipeCallback) self).drawnContent;
                    if (viewHolder == null) { block = 17; continue; }
                case 13:
                    o0 = api.android.graphics.Rect.$allocate();
                    i1 = ((api.android.view.View) itemView).getLeft();
                    i2 = ((api.android.view.View) itemView).getTop();
                    i3 = ((api.android.view.View) itemView).getRight();
                    iA3 = ((api.android.view.View) itemView).getBottom();
                    ((api.android.graphics.Rect) o0).$init(i1, i2, i3, iA3);
                    if (bits4 >= 0) { block = 15; continue; }
                case 14:
                    iA3 = 1;
                    block = 16; continue;
                case 15:
                    iA3 = 0;
                    itemView = null;
                case 16:
                    oA4 = ((api.R4.AbstractSwipeCallback) self).drawContext;
                    ((api.R4.SwipeContent$h) viewHolder).a(canvas, o0, iA3, oA4);
                case 17:
                    return;
                case 18:
                    ((api.R4.AbstractSwipeCallback) self).drawnContent = o1;
                    ((api.R4.AbstractSwipeCallback) self).cachedContentEntity = o1;
                    return;
            }
        }
    }

    /** d()Landroid/graphics/drawable/ColorDrawable; */
    public static Object getBackground(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.R4.AbstractSwipeCallback) self).background;
        return o0;
    }

    /** e()LR4/h; */
    public static Object getDrawnContent(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.R4.AbstractSwipeCallback) self).drawnContent;
        return o0;
    }

    /** f(Landroidx/recyclerview/widget/RecyclerView$ViewHolder;Li5/d;LR4/e;Ljava/lang/Integer;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function1;)V */
    public static void f(Object self, Object viewHolder, Object message, Object futureMessageHandler, Object actionId, Object processOnSwiped, Object processOnSwipedUndo, Object snackCreated) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, iA2 = 0, iA3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    futureMessageHandler = "viewHolder";
                    api.kotlin.jvm.internal.Intrinsics.g(viewHolder, futureMessageHandler);
                    futureMessageHandler = "message";
                    api.kotlin.jvm.internal.Intrinsics.g(message, futureMessageHandler);
                    futureMessageHandler = "processOnSwiped";
                    api.kotlin.jvm.internal.Intrinsics.g(processOnSwiped, futureMessageHandler);
                    iA3 = (viewHolder instanceof api.N4.UniversalViewHolder ? 1 : 0);
                    if (iA3 == 0) { block = 2; continue; }
                case 1:
                    futureMessageHandler = viewHolder;
                    futureMessageHandler = bridge.Runtime.cast(futureMessageHandler, api.N4.UniversalViewHolder.class);
                    block = 3; continue;
                case 2:
                    iA3 = 0;
                    futureMessageHandler = null;
                case 3:
                    if (futureMessageHandler != null) { block = 5; continue; }
                case 4:
                    return;
                case 5:
                    processOnSwiped = ((api.kotlin.jvm.functions.Function1) processOnSwiped).invoke(futureMessageHandler);
                    processOnSwiped = bridge.Runtime.cast(processOnSwiped, api.N4.EntityPositionInfo.class);
                    message = ((api.i5.TextLambdaHolder) message).k();
                    if (message == null) { block = 17; continue; }
                case 6:
                    i0 = ((api.java.lang.CharSequence) message).length();
                    if (i0 != 0) { block = 8; continue; }
                case 7:
                    block = 17; continue;
                case 8:
                    o0 = api.a5.Snack$h.$allocate();
                    viewHolder = ((api.androidx.recyclerview.widget.RecyclerView$ViewHolder) viewHolder).itemView;
                    o1 = "itemView";
                    api.kotlin.jvm.internal.Intrinsics.f(viewHolder, o1);
                    ((api.a5.Snack$h) o0).$init(viewHolder);
                    viewHolder = ((api.a5.AbstractSnackBuilder) o0).t(message);
                    viewHolder = bridge.Runtime.cast(viewHolder, api.a5.Snack$h.class);
                    if (processOnSwiped == null) { block = 12; continue; }
                case 9:
                    if (processOnSwipedUndo == null) { block = 12; continue; }
                case 10:
                    if (actionId == null) { block = 12; continue; }
                case 11:
                    iA2 = ((api.java.lang.Number) actionId).intValue();
                    actionId = api.R4.AbstractSwipeCallback$a.$allocate();
                    ((api.R4.AbstractSwipeCallback$a) actionId).$init(processOnSwipedUndo, futureMessageHandler, processOnSwiped);
                    ((api.a5.DefaultSnackBuilder) viewHolder).D(iA2, actionId);
                case 12:
                    viewHolder = ((api.a5.AbstractSnackBuilder) viewHolder).j();
                    viewHolder = bridge.Runtime.cast(viewHolder, api.b5.DefaultSnackbarWrapper.class);
                    if (viewHolder == null) { block = 15; continue; }
                case 13:
                    if (snackCreated == null) { block = 15; continue; }
                case 14:
                    message = ((api.b5.SnackbarWrapper) viewHolder).b();
                    ((api.kotlin.jvm.functions.Function1) snackCreated).invoke(message);
                case 15:
                    if (viewHolder == null) { block = 17; continue; }
                case 16:
                    ((api.b5.SnackbarWrapper) viewHolder).d();
                case 17:
                    return;
            }
        }
    }

    /** getSwipeDirs(Landroidx/recyclerview/widget/RecyclerView;Landroidx/recyclerview/widget/RecyclerView$ViewHolder;)I */
    public static int getSwipeDirs(Object self, Object recyclerView, Object viewHolder) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "recyclerView";
                    api.kotlin.jvm.internal.Intrinsics.g(recyclerView, o0);
                    o0 = "viewHolder";
                    api.kotlin.jvm.internal.Intrinsics.g(viewHolder, o0);
                    o0 = ((api.R4.AbstractSwipeCallback) self).isItemViewSwipeEnabledHolder;
                    o0 = ((api.C5.Holder) o0).a();
                    o0 = bridge.Runtime.cast(o0, api.java.lang.Boolean.class);
                    i0 = ((api.java.lang.Boolean) o0).booleanValue();
                    i1 = 0;
                    o1 = null;
                    if (i0 != 0) { block = 2; continue; }
                case 1:
                    block = 4; continue;
                case 2:
                    o0 = ((api.R4.AbstractSwipeCallback) self).canSwipe;
                    i2 = ((api.androidx.recyclerview.widget.RecyclerView$ViewHolder) viewHolder).getAdapterPosition();
                    o2 = api.java.lang.Integer.valueOf(i2);
                    o0 = ((api.kotlin.jvm.functions.Function1) o0).invoke(o2);
                    o0 = bridge.Runtime.cast(o0, api.java.lang.Boolean.class);
                    i0 = ((api.java.lang.Boolean) o0).booleanValue();
                    if (i0 == 0) { block = 4; continue; }
                case 3:
                    i1 = ((api.androidx.recyclerview.widget.ItemTouchHelper$SimpleCallback) self).$parent$getSwipeDirs(recyclerView, viewHolder);
                case 4:
                    return i1;
            }
        }
    }

    /** isItemViewSwipeEnabled()Z */
    public static int isItemViewSwipeEnabled(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = ((api.R4.AbstractSwipeCallback) self).isItemViewSwipeEnabledHolder;
        o0 = ((api.C5.Holder) o0).a();
        o0 = bridge.Runtime.cast(o0, api.java.lang.Boolean.class);
        i0 = ((api.java.lang.Boolean) o0).booleanValue();
        return i0;
    }

    /** onChildDraw(Landroid/graphics/Canvas;Landroidx/recyclerview/widget/RecyclerView;Landroidx/recyclerview/widget/RecyclerView$ViewHolder;FFIZ)V */
    public static void onChildDraw(Object self, Object canvas, Object recyclerView, Object viewHolder, float dX, float dY, int actionState, int isCurrentlyActive) throws Throwable {
        int bits4 = Float.floatToRawIntBits(dX);
        int bits5 = Float.floatToRawIntBits(dY);
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, oA5 = null, oA6 = null;
        int i0 = 0, i1 = 0, i3 = 0, i6 = 0, i7 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "canvas";
                    api.kotlin.jvm.internal.Intrinsics.g(canvas, o0);
                    o0 = "recyclerView";
                    api.kotlin.jvm.internal.Intrinsics.g(recyclerView, o0);
                    o0 = "viewHolder";
                    api.kotlin.jvm.internal.Intrinsics.g(viewHolder, o0);
                    ((api.androidx.recyclerview.widget.ItemTouchHelper$Callback) self).$parent$onChildDraw(canvas, recyclerView, viewHolder, Float.intBitsToFloat(bits4), Float.intBitsToFloat(bits5), actionState, isCurrentlyActive);
                    o2 = ((api.androidx.recyclerview.widget.RecyclerView$ViewHolder) viewHolder).itemView;
                    oA5 = "itemView";
                    api.kotlin.jvm.internal.Intrinsics.f(o2, oA5);
                    bits5 = ((api.android.graphics.Canvas) canvas).save();
                    actionState = 0;
                    oA6 = null;
                    i0 = bridge.Runtime.cmpl(Float.intBitsToFloat(bits4), Float.intBitsToFloat(actionState));
                    if (i0 <= 0) { block = 3; continue; }
                case 1:
                    try {
                        actionState = ((api.android.view.View) o2).getLeft();
                        actionState = Float.floatToRawIntBits((float) actionState);
                        i0 = ((api.android.view.View) o2).getTop();
                        i0 = Float.floatToRawIntBits((float) i0);
                        i1 = ((api.android.view.View) o2).getLeft();
                        i1 = Float.floatToRawIntBits((float) i1);
                        i1 = Float.floatToRawIntBits(Float.intBitsToFloat(i1) + Float.intBitsToFloat(bits4));
                        i3 = ((api.android.view.View) o2).getBottom();
                        i3 = Float.floatToRawIntBits((float) i3);
                        ((api.android.graphics.Canvas) canvas).clipRect(Float.intBitsToFloat(actionState), Float.intBitsToFloat(i0), Float.intBitsToFloat(i1), Float.intBitsToFloat(i3));
                        block = 5; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 2; continue;
                    }
                case 2:
                    try {
                        recyclerView = caughtError;
                        block = 7; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 2; continue;
                    }
                case 3:
                    try {
                        actionState = bridge.Runtime.cmpg(Float.intBitsToFloat(bits4), Float.intBitsToFloat(actionState));
                        if (actionState >= 0) { block = 5; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 2; continue;
                    }
                case 4:
                    try {
                        actionState = ((api.android.view.View) o2).getRight();
                        actionState = Float.floatToRawIntBits((float) actionState);
                        actionState = Float.floatToRawIntBits(Float.intBitsToFloat(actionState) + Float.intBitsToFloat(bits4));
                        i0 = ((api.android.view.View) o2).getTop();
                        i0 = Float.floatToRawIntBits((float) i0);
                        i1 = ((api.android.view.View) o2).getRight();
                        i1 = Float.floatToRawIntBits((float) i1);
                        i3 = ((api.android.view.View) o2).getBottom();
                        i3 = Float.floatToRawIntBits((float) i3);
                        ((api.android.graphics.Canvas) canvas).clipRect(Float.intBitsToFloat(actionState), Float.intBitsToFloat(i0), Float.intBitsToFloat(i1), Float.intBitsToFloat(i3));
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 2; continue;
                    }
                case 5:
                    try {
                        o1 = self;
                        o3 = canvas;
                        o4 = recyclerView;
                        o5 = viewHolder;
                        i6 = bits4;
                        i7 = isCurrentlyActive;
                        ((api.R4.AbstractSwipeCallback) o1).b(o2, o3, o4, o5, Float.intBitsToFloat(i6), i7);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 2; continue;
                    }
                case 6:
                    ((api.android.graphics.Canvas) canvas).restoreToCount(bits5);
                    return;
                case 7:
                    ((api.android.graphics.Canvas) canvas).restoreToCount(bits5);
                    throw (Throwable) recyclerView;
            }
        }
    }

    /** onMove(Landroidx/recyclerview/widget/RecyclerView;Landroidx/recyclerview/widget/RecyclerView$ViewHolder;Landroidx/recyclerview/widget/RecyclerView$ViewHolder;)Z */
    public static int onMove(Object self, Object recyclerView, Object viewHolder, Object target) throws Throwable {
        Object o0 = null;
        int iA1 = 0;
        o0 = "recyclerView";
        api.kotlin.jvm.internal.Intrinsics.g(recyclerView, o0);
        recyclerView = "viewHolder";
        api.kotlin.jvm.internal.Intrinsics.g(viewHolder, recyclerView);
        recyclerView = "target";
        api.kotlin.jvm.internal.Intrinsics.g(target, recyclerView);
        iA1 = 1;
        return iA1;
    }
}
