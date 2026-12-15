package lowered.androidx.recyclerview.widget;

/** ItemTouchHelper.java (androidx.recyclerview.widget.ItemTouchHelper$Callback) */
public abstract class ItemTouchHelper$Callback {
    public static final int ABS_HORIZONTAL_DIR_FLAGS = 789516;
    public static final int DEFAULT_DRAG_ANIMATION_DURATION = 200;
    public static final int DEFAULT_SWIPE_ANIMATION_DURATION = 250;
    public static final long DRAG_SCROLL_ACCELERATION_LIMIT_TIME_MS = 2000L;
    public static final int RELATIVE_DIR_FLAGS = 3158064;
    /** Landroid/view/animation/Interpolator; */
    public static Object sDragScrollInterpolator;
    /** Landroid/view/animation/Interpolator; */
    public static Object sDragViewScrollCapInterpolator;
    public int mCachedMaxScrollSpeed;

    /** getMovementFlags(Landroidx/recyclerview/widget/RecyclerView;Landroidx/recyclerview/widget/RecyclerView$ViewHolder;)I */
    public abstract int getMovementFlags(Object arg1, Object arg2);

    /** onMove(Landroidx/recyclerview/widget/RecyclerView;Landroidx/recyclerview/widget/RecyclerView$ViewHolder;Landroidx/recyclerview/widget/RecyclerView$ViewHolder;)Z */
    public abstract boolean onMove(Object arg1, Object arg2, Object arg3);

    /** onSwiped(Landroidx/recyclerview/widget/RecyclerView$ViewHolder;I)V */
    public abstract void onSwiped(Object arg1, int arg2);

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null;
        o0 = api.androidx.recyclerview.widget.ItemTouchHelper$Callback$1.$allocate();
        ((api.androidx.recyclerview.widget.ItemTouchHelper$Callback$1) o0).$init();
        api.androidx.recyclerview.widget.ItemTouchHelper$Callback.sDragScrollInterpolator = o0;
        o0 = api.androidx.recyclerview.widget.ItemTouchHelper$Callback$2.$allocate();
        ((api.androidx.recyclerview.widget.ItemTouchHelper$Callback$2) o0).$init();
        api.androidx.recyclerview.widget.ItemTouchHelper$Callback.sDragViewScrollCapInterpolator = o0;
        return;
    }

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        int i0 = 0;
        ((api.java.lang.Object) self).$init();
        i0 = -1;
        ((api.androidx.recyclerview.widget.ItemTouchHelper$Callback) self).mCachedMaxScrollSpeed = i0;
        return;
    }

    /** convertToRelativeDirection(II)I */
    public static int convertToRelativeDirection(int arg1, int arg2) throws Throwable {
        int i0 = 0, i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 0xc0c0c;
                    i1 = arg1 & i0;
                    if (i1 != 0) { block = 2; continue; }
                case 1:
                    return arg1;
                case 2:
                    i2 = ~i1;
                    arg1 = arg1 & i2;
                    if (arg2 != 0) { block = 5; continue; }
                case 3:
                    arg2 = i1 << 2;
                case 4:
                    arg1 = arg1 | arg2;
                    return arg1;
                case 5:
                    arg2 = i1 << 1;
                    i1 = -789517;
                    i1 = i1 & arg2;
                    arg1 = arg1 | i1;
                    arg2 = arg2 & i0;
                    arg2 = arg2 << 2;
                    block = 4; continue;
            }
        }
    }

    /** getDefaultUIUtil()Landroidx/recyclerview/widget/ItemTouchUIUtil; */
    public static Object getDefaultUIUtil() throws Throwable {
        Object o0 = null;
        o0 = api.androidx.recyclerview.widget.ItemTouchUIUtilImpl.INSTANCE;
        return o0;
    }

    /** getMaxDragScroll(Landroidx/recyclerview/widget/RecyclerView;)I */
    public static int getMaxDragScroll(Object self, Object arg1) throws Throwable {
        int i0 = 0, i1 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.androidx.recyclerview.widget.ItemTouchHelper$Callback) self).mCachedMaxScrollSpeed;
                    i1 = -1;
                    if (i0 != i1) { block = 2; continue; }
                case 1:
                    arg1 = ((api.android.view.View) arg1).getResources();
                    i0 = api.androidx.recyclerview.R$dimen.item_touch_helper_max_drag_scroll_per_frame;
                    iA1 = ((api.android.content.res.Resources) arg1).getDimensionPixelSize(i0);
                    ((api.androidx.recyclerview.widget.ItemTouchHelper$Callback) self).mCachedMaxScrollSpeed = iA1;
                case 2:
                    iA1 = ((api.androidx.recyclerview.widget.ItemTouchHelper$Callback) self).mCachedMaxScrollSpeed;
                    return iA1;
            }
        }
    }

    /** makeFlag(II)I */
    public static int makeFlag(int arg1, int arg2) throws Throwable {
        arg1 = arg1 * 8;
        arg1 = arg2 << arg1;
        return arg1;
    }

    /** makeMovementFlags(II)I */
    public static int makeMovementFlags(int arg1, int arg2) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0;
        i0 = 0;
        o0 = null;
        i1 = arg2 | arg1;
        i0 = api.androidx.recyclerview.widget.ItemTouchHelper$Callback.makeFlag(i0, i1);
        i1 = 1;
        arg2 = api.androidx.recyclerview.widget.ItemTouchHelper$Callback.makeFlag(i1, arg2);
        arg2 = arg2 | i0;
        i0 = 2;
        arg1 = api.androidx.recyclerview.widget.ItemTouchHelper$Callback.makeFlag(i0, arg1);
        arg1 = arg1 | arg2;
        return arg1;
    }

    /** canDropOver(Landroidx/recyclerview/widget/RecyclerView;Landroidx/recyclerview/widget/RecyclerView$ViewHolder;Landroidx/recyclerview/widget/RecyclerView$ViewHolder;)Z */
    public static int canDropOver(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        int iA1 = 0;
        iA1 = 1;
        return iA1;
    }

    /** chooseDropTarget(Landroidx/recyclerview/widget/RecyclerView$ViewHolder;Ljava/util/List;II)Landroidx/recyclerview/widget/RecyclerView$ViewHolder; */
    public static Object chooseDropTarget(Object self, Object arg1, Object arg2, int arg3, int arg4) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o6 = null, o8 = null, o9 = null, o10 = null, o11 = null, o12 = null, o13 = null;
        int i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0, i8 = 0, i11 = 0, i12 = 0, i13 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = arg1;
                    o1 = ((api.androidx.recyclerview.widget.RecyclerView$ViewHolder) o0).itemView;
                    i1 = ((api.android.view.View) o1).getWidth();
                    i1 = arg3 + i1;
                    o2 = ((api.androidx.recyclerview.widget.RecyclerView$ViewHolder) o0).itemView;
                    i2 = ((api.android.view.View) o2).getHeight();
                    i2 = arg4 + i2;
                    o3 = ((api.androidx.recyclerview.widget.RecyclerView$ViewHolder) o0).itemView;
                    i3 = ((api.android.view.View) o3).getLeft();
                    i3 = arg3 - i3;
                    o4 = ((api.androidx.recyclerview.widget.RecyclerView$ViewHolder) o0).itemView;
                    i4 = ((api.android.view.View) o4).getTop();
                    i4 = arg4 - i4;
                    i5 = ((api.java.util.List) arg2).size();
                    i6 = 0;
                    o6 = null;
                    i7 = -1;
                    i8 = 0;
                    o8 = null;
                case 1:
                    if (i8 >= i5) { block = 23; continue; }
                case 2:
                    o9 = arg2;
                    o10 = ((api.java.util.List) o9).get(i8);
                    o10 = bridge.Runtime.cast(o10, api.androidx.recyclerview.widget.RecyclerView$ViewHolder.class);
                    if (i3 <= 0) { block = 7; continue; }
                case 3:
                    o11 = ((api.androidx.recyclerview.widget.RecyclerView$ViewHolder) o10).itemView;
                    i11 = ((api.android.view.View) o11).getRight();
                    i11 = i11 - i1;
                    if (i11 >= 0) { block = 7; continue; }
                case 4:
                    o12 = ((api.androidx.recyclerview.widget.RecyclerView$ViewHolder) o10).itemView;
                    i12 = ((api.android.view.View) o12).getRight();
                    o13 = ((api.androidx.recyclerview.widget.RecyclerView$ViewHolder) o0).itemView;
                    i13 = ((api.android.view.View) o13).getRight();
                    if (i12 <= i13) { block = 7; continue; }
                case 5:
                    i11 = api.java.lang.Math.abs(i11);
                    if (i11 <= i7) { block = 7; continue; }
                case 6:
                    o6 = o10;
                    i7 = i11;
                case 7:
                    if (i3 >= 0) { block = 12; continue; }
                case 8:
                    o11 = ((api.androidx.recyclerview.widget.RecyclerView$ViewHolder) o10).itemView;
                    i11 = ((api.android.view.View) o11).getLeft();
                    i11 = i11 - arg3;
                    if (i11 <= 0) { block = 12; continue; }
                case 9:
                    o12 = ((api.androidx.recyclerview.widget.RecyclerView$ViewHolder) o10).itemView;
                    i12 = ((api.android.view.View) o12).getLeft();
                    o13 = ((api.androidx.recyclerview.widget.RecyclerView$ViewHolder) o0).itemView;
                    i13 = ((api.android.view.View) o13).getLeft();
                    if (i12 >= i13) { block = 12; continue; }
                case 10:
                    i11 = api.java.lang.Math.abs(i11);
                    if (i11 <= i7) { block = 12; continue; }
                case 11:
                    o6 = o10;
                    i7 = i11;
                case 12:
                    if (i4 >= 0) { block = 17; continue; }
                case 13:
                    o11 = ((api.androidx.recyclerview.widget.RecyclerView$ViewHolder) o10).itemView;
                    i11 = ((api.android.view.View) o11).getTop();
                    i11 = i11 - arg4;
                    if (i11 <= 0) { block = 17; continue; }
                case 14:
                    o12 = ((api.androidx.recyclerview.widget.RecyclerView$ViewHolder) o10).itemView;
                    i12 = ((api.android.view.View) o12).getTop();
                    o13 = ((api.androidx.recyclerview.widget.RecyclerView$ViewHolder) o0).itemView;
                    i13 = ((api.android.view.View) o13).getTop();
                    if (i12 >= i13) { block = 17; continue; }
                case 15:
                    i11 = api.java.lang.Math.abs(i11);
                    if (i11 <= i7) { block = 17; continue; }
                case 16:
                    o6 = o10;
                    i7 = i11;
                case 17:
                    if (i4 <= 0) { block = 22; continue; }
                case 18:
                    o11 = ((api.androidx.recyclerview.widget.RecyclerView$ViewHolder) o10).itemView;
                    i11 = ((api.android.view.View) o11).getBottom();
                    i11 = i11 - i2;
                    if (i11 >= 0) { block = 22; continue; }
                case 19:
                    o12 = ((api.androidx.recyclerview.widget.RecyclerView$ViewHolder) o10).itemView;
                    i12 = ((api.android.view.View) o12).getBottom();
                    o13 = ((api.androidx.recyclerview.widget.RecyclerView$ViewHolder) o0).itemView;
                    i13 = ((api.android.view.View) o13).getBottom();
                    if (i12 <= i13) { block = 22; continue; }
                case 20:
                    i11 = api.java.lang.Math.abs(i11);
                    if (i11 <= i7) { block = 22; continue; }
                case 21:
                    o6 = o10;
                    i7 = i11;
                case 22:
                    i8 = i8 + 1;
                    block = 1; continue;
                case 23:
                    return o6;
            }
        }
    }

    /** clearView(Landroidx/recyclerview/widget/RecyclerView;Landroidx/recyclerview/widget/RecyclerView$ViewHolder;)V */
    public static void clearView(Object self, Object arg1, Object arg2) throws Throwable {
        arg1 = api.androidx.recyclerview.widget.ItemTouchUIUtilImpl.INSTANCE;
        arg2 = ((api.androidx.recyclerview.widget.RecyclerView$ViewHolder) arg2).itemView;
        ((api.androidx.recyclerview.widget.ItemTouchUIUtil) arg1).clearView(arg2);
        return;
    }

    /** convertToAbsoluteDirection(II)I */
    public static int convertToAbsoluteDirection(Object self, int arg1, int arg2) throws Throwable {
        int i0 = 0, i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 0x303030;
                    i1 = arg1 & i0;
                    if (i1 != 0) { block = 2; continue; }
                case 1:
                    return arg1;
                case 2:
                    i2 = ~i1;
                    arg1 = arg1 & i2;
                    if (arg2 != 0) { block = 5; continue; }
                case 3:
                    arg2 = i1 >> 2;
                case 4:
                    arg1 = arg1 | arg2;
                    return arg1;
                case 5:
                    arg2 = i1 >> 1;
                    i1 = -3158065;
                    i1 = i1 & arg2;
                    arg1 = arg1 | i1;
                    arg2 = arg2 & i0;
                    arg2 = arg2 >> 2;
                    block = 4; continue;
            }
        }
    }

    /** getAbsoluteMovementFlags(Landroidx/recyclerview/widget/RecyclerView;Landroidx/recyclerview/widget/RecyclerView$ViewHolder;)I */
    public static int getAbsoluteMovementFlags(Object self, Object arg1, Object arg2) throws Throwable {
        int iA1 = 0, iA2 = 0;
        iA2 = ((api.androidx.recyclerview.widget.ItemTouchHelper$Callback) self).getMovementFlags(arg1, arg2);
        iA1 = api.androidx.core.view.ViewCompat.getLayoutDirection(arg1);
        iA1 = ((api.androidx.recyclerview.widget.ItemTouchHelper$Callback) self).convertToAbsoluteDirection(iA2, iA1);
        return iA1;
    }

    /** getAnimationDuration(Landroidx/recyclerview/widget/RecyclerView;IFF)J */
    public static long getAnimationDuration(Object self, Object arg1, int arg2, float arg3, float arg4) throws Throwable {
        int bits3 = Float.floatToRawIntBits(arg3);
        int bits4 = Float.floatToRawIntBits(arg4);
        long lA1 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg1 = ((api.androidx.recyclerview.widget.RecyclerView) arg1).getItemAnimator();
                    bits3 = 8;
                    if (arg1 != null) { block = 5; continue; }
                case 1:
                    if (arg2 != bits3) { block = 3; continue; }
                case 2:
                    lA1 = 200L;
                    block = 4; continue;
                case 3:
                    lA1 = 250L;
                case 4:
                    return lA1;
                case 5:
                    if (arg2 != bits3) { block = 7; continue; }
                case 6:
                    lA1 = ((api.androidx.recyclerview.widget.RecyclerView$ItemAnimator) arg1).getMoveDuration();
                    block = 8; continue;
                case 7:
                    lA1 = ((api.androidx.recyclerview.widget.RecyclerView$ItemAnimator) arg1).getRemoveDuration();
                case 8:
                    return lA1;
            }
        }
    }

    /** getBoundingBoxMargin()I */
    public static int getBoundingBoxMargin(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        return i0;
    }

    /** getMoveThreshold(Landroidx/recyclerview/widget/RecyclerView$ViewHolder;)F */
    public static float getMoveThreshold(Object self, Object arg1) throws Throwable {
        int iA1 = 0;
        iA1 = 0x3f000000;
        return Float.intBitsToFloat(iA1);
    }

    /** getSwipeEscapeVelocity(F)F */
    public static float getSwipeEscapeVelocity(Object self, float arg1) throws Throwable {
        int bits1 = Float.floatToRawIntBits(arg1);
        return Float.intBitsToFloat(bits1);
    }

    /** getSwipeThreshold(Landroidx/recyclerview/widget/RecyclerView$ViewHolder;)F */
    public static float getSwipeThreshold(Object self, Object arg1) throws Throwable {
        int iA1 = 0;
        iA1 = 0x3f000000;
        return Float.intBitsToFloat(iA1);
    }

    /** getSwipeVelocityThreshold(F)F */
    public static float getSwipeVelocityThreshold(Object self, float arg1) throws Throwable {
        int bits1 = Float.floatToRawIntBits(arg1);
        return Float.intBitsToFloat(bits1);
    }

    /** hasDragFlag(Landroidx/recyclerview/widget/RecyclerView;Landroidx/recyclerview/widget/RecyclerView$ViewHolder;)Z */
    public static int hasDragFlag(Object self, Object arg1, Object arg2) throws Throwable {
        int iA1 = 0, iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    iA1 = ((api.androidx.recyclerview.widget.ItemTouchHelper$Callback) self).getAbsoluteMovementFlags(arg1, arg2);
                    iA2 = 0xff0000;
                    iA1 = iA1 & iA2;
                    if (iA1 == 0) { block = 2; continue; }
                case 1:
                    iA1 = 1;
                    block = 3; continue;
                case 2:
                    iA1 = 0;
                    arg1 = null;
                case 3:
                    return iA1;
            }
        }
    }

    /** hasSwipeFlag(Landroidx/recyclerview/widget/RecyclerView;Landroidx/recyclerview/widget/RecyclerView$ViewHolder;)Z */
    public static int hasSwipeFlag(Object self, Object arg1, Object arg2) throws Throwable {
        int iA1 = 0, iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    iA1 = ((api.androidx.recyclerview.widget.ItemTouchHelper$Callback) self).getAbsoluteMovementFlags(arg1, arg2);
                    iA2 = 65280;
                    iA1 = iA1 & iA2;
                    if (iA1 == 0) { block = 2; continue; }
                case 1:
                    iA1 = 1;
                    block = 3; continue;
                case 2:
                    iA1 = 0;
                    arg1 = null;
                case 3:
                    return iA1;
            }
        }
    }

    /** interpolateOutOfBoundsScroll(Landroidx/recyclerview/widget/RecyclerView;IIIJ)I */
    public static int interpolateOutOfBoundsScroll(Object self, Object arg1, int arg2, int arg3, int arg4, long arg5) throws Throwable {
        Object oA2 = null, oA4 = null;
        int i0 = 0, i1 = 0, iA1 = 0;
        long l2 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    iA1 = ((api.androidx.recyclerview.widget.ItemTouchHelper$Callback) self).getMaxDragScroll(arg1);
                    arg4 = api.java.lang.Math.abs(arg3);
                    i0 = Float.floatToRawIntBits((float) arg3);
                    i0 = Float.floatToRawIntBits(api.java.lang.Math.signum(Float.intBitsToFloat(i0)));
                    i0 = (int) Float.intBitsToFloat(i0);
                    arg4 = Float.floatToRawIntBits((float) arg4);
                    i1 = 0x3f800000;
                    arg4 = Float.floatToRawIntBits(Float.intBitsToFloat(arg4) * Float.intBitsToFloat(i1));
                    arg2 = Float.floatToRawIntBits((float) arg2);
                    arg4 = Float.floatToRawIntBits(Float.intBitsToFloat(arg4) / Float.intBitsToFloat(arg2));
                    arg2 = Float.floatToRawIntBits(api.java.lang.Math.min(Float.intBitsToFloat(i1), Float.intBitsToFloat(arg4)));
                    i0 = i0 * iA1;
                    iA1 = Float.floatToRawIntBits((float) i0);
                    oA4 = api.androidx.recyclerview.widget.ItemTouchHelper$Callback.sDragViewScrollCapInterpolator;
                    arg2 = Float.floatToRawIntBits(((api.android.animation.TimeInterpolator) oA4).getInterpolation(Float.intBitsToFloat(arg2)));
                    iA1 = Float.floatToRawIntBits(Float.intBitsToFloat(iA1) * Float.intBitsToFloat(arg2));
                    iA1 = (int) Float.intBitsToFloat(iA1);
                    l2 = 2000L;
                    arg2 = Long.compare(arg5, l2);
                    if (arg2 <= 0) { block = 2; continue; }
                case 1:
                    block = 3; continue;
                case 2:
                    arg2 = Float.floatToRawIntBits((float) arg5);
                    arg4 = 0x44fa0000;
                    i1 = Float.floatToRawIntBits(Float.intBitsToFloat(arg2) / Float.intBitsToFloat(arg4));
                case 3:
                    iA1 = Float.floatToRawIntBits((float) iA1);
                    oA2 = api.androidx.recyclerview.widget.ItemTouchHelper$Callback.sDragScrollInterpolator;
                    arg2 = Float.floatToRawIntBits(((api.android.animation.TimeInterpolator) oA2).getInterpolation(Float.intBitsToFloat(i1)));
                    iA1 = Float.floatToRawIntBits(Float.intBitsToFloat(iA1) * Float.intBitsToFloat(arg2));
                    iA1 = (int) Float.intBitsToFloat(iA1);
                    if (iA1 != 0) { block = 7; continue; }
                case 4:
                    if (arg3 <= 0) { block = 6; continue; }
                case 5:
                    iA1 = 1;
                    block = 7; continue;
                case 6:
                    iA1 = -1;
                case 7:
                    return iA1;
            }
        }
    }

    /** isItemViewSwipeEnabled()Z */
    public static int isItemViewSwipeEnabled(Object self) throws Throwable {
        int i0 = 0;
        i0 = 1;
        return i0;
    }

    /** isLongPressDragEnabled()Z */
    public static int isLongPressDragEnabled(Object self) throws Throwable {
        int i0 = 0;
        i0 = 1;
        return i0;
    }

    /** onChildDraw(Landroid/graphics/Canvas;Landroidx/recyclerview/widget/RecyclerView;Landroidx/recyclerview/widget/RecyclerView$ViewHolder;FFIZ)V */
    public static void onChildDraw(Object self, Object arg1, Object arg2, Object arg3, float arg4, float arg5, int arg6, int arg7) throws Throwable {
        int bits4 = Float.floatToRawIntBits(arg4);
        int bits5 = Float.floatToRawIntBits(arg5);
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i4 = 0, i5 = 0, i6 = 0, i7 = 0;
        o0 = api.androidx.recyclerview.widget.ItemTouchUIUtilImpl.INSTANCE;
        o3 = ((api.androidx.recyclerview.widget.RecyclerView$ViewHolder) arg3).itemView;
        o1 = arg1;
        o2 = arg2;
        i4 = bits4;
        i5 = bits5;
        i6 = arg6;
        i7 = arg7;
        ((api.androidx.recyclerview.widget.ItemTouchUIUtil) o0).onDraw(o1, o2, o3, Float.intBitsToFloat(i4), Float.intBitsToFloat(i5), i6, i7);
        return;
    }

    /** onChildDrawOver(Landroid/graphics/Canvas;Landroidx/recyclerview/widget/RecyclerView;Landroidx/recyclerview/widget/RecyclerView$ViewHolder;FFIZ)V */
    public static void onChildDrawOver(Object self, Object arg1, Object arg2, Object arg3, float arg4, float arg5, int arg6, int arg7) throws Throwable {
        int bits4 = Float.floatToRawIntBits(arg4);
        int bits5 = Float.floatToRawIntBits(arg5);
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i4 = 0, i5 = 0, i6 = 0, i7 = 0;
        o0 = api.androidx.recyclerview.widget.ItemTouchUIUtilImpl.INSTANCE;
        o3 = ((api.androidx.recyclerview.widget.RecyclerView$ViewHolder) arg3).itemView;
        o1 = arg1;
        o2 = arg2;
        i4 = bits4;
        i5 = bits5;
        i6 = arg6;
        i7 = arg7;
        ((api.androidx.recyclerview.widget.ItemTouchUIUtil) o0).onDrawOver(o1, o2, o3, Float.intBitsToFloat(i4), Float.intBitsToFloat(i5), i6, i7);
        return;
    }

    /** onDraw(Landroid/graphics/Canvas;Landroidx/recyclerview/widget/RecyclerView;Landroidx/recyclerview/widget/RecyclerView$ViewHolder;Ljava/util/List;IFF)V */
    public static void onDraw(Object self, Object arg1, Object arg2, Object arg3, Object arg4, int arg5, float arg6, float arg7) throws Throwable {
        int bits6 = Float.floatToRawIntBits(arg6);
        int bits7 = Float.floatToRawIntBits(arg7);
        Object o0 = null, o1 = null, o2 = null, o3 = null, o7 = null, o8 = null, o11 = null;
        int i0 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0, i9 = 0, i10 = 0, i12 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o8 = arg1;
                    i9 = ((api.java.util.List) arg4).size();
                    i0 = 0;
                    o0 = null;
                    i10 = i0;
                case 1:
                    if (i10 >= i9) { block = 3; continue; }
                case 2:
                    o11 = arg4;
                    o0 = ((api.java.util.List) o11).get(i10);
                    o0 = bridge.Runtime.cast(o0, api.androidx.recyclerview.widget.ItemTouchHelper$RecoverAnimation.class);
                    ((api.androidx.recyclerview.widget.ItemTouchHelper$RecoverAnimation) o0).update();
                    i12 = ((api.android.graphics.Canvas) arg1).save();
                    o3 = ((api.androidx.recyclerview.widget.ItemTouchHelper$RecoverAnimation) o0).mViewHolder;
                    i4 = Float.floatToRawIntBits(((api.androidx.recyclerview.widget.ItemTouchHelper$RecoverAnimation) o0).mX);
                    i5 = Float.floatToRawIntBits(((api.androidx.recyclerview.widget.ItemTouchHelper$RecoverAnimation) o0).mY);
                    i6 = ((api.androidx.recyclerview.widget.ItemTouchHelper$RecoverAnimation) o0).mActionState;
                    i7 = 0;
                    o7 = null;
                    o0 = self;
                    o1 = arg1;
                    o2 = arg2;
                    ((api.androidx.recyclerview.widget.ItemTouchHelper$Callback) o0).onChildDraw(o1, o2, o3, Float.intBitsToFloat(i4), Float.intBitsToFloat(i5), i6, i7);
                    ((api.android.graphics.Canvas) arg1).restoreToCount(i12);
                    i10 = i10 + 1;
                    block = 1; continue;
                case 3:
                    if (arg3 == null) { block = 5; continue; }
                case 4:
                    i9 = ((api.android.graphics.Canvas) arg1).save();
                    i7 = 1;
                    o0 = self;
                    o1 = arg1;
                    o2 = arg2;
                    o3 = arg3;
                    i4 = bits6;
                    i5 = bits7;
                    i6 = arg5;
                    ((api.androidx.recyclerview.widget.ItemTouchHelper$Callback) o0).onChildDraw(o1, o2, o3, Float.intBitsToFloat(i4), Float.intBitsToFloat(i5), i6, i7);
                    ((api.android.graphics.Canvas) arg1).restoreToCount(i9);
                case 5:
                    return;
            }
        }
    }

    /** onDrawOver(Landroid/graphics/Canvas;Landroidx/recyclerview/widget/RecyclerView;Landroidx/recyclerview/widget/RecyclerView$ViewHolder;Ljava/util/List;IFF)V */
    public static void onDrawOver(Object self, Object arg1, Object arg2, Object arg3, Object arg4, int arg5, float arg6, float arg7) throws Throwable {
        int bits6 = Float.floatToRawIntBits(arg6);
        int bits7 = Float.floatToRawIntBits(arg7);
        Object o0 = null, o1 = null, o2 = null, o3 = null, o7 = null, o8 = null, o9 = null, o11 = null;
        int i0 = 0, i1 = 0, i2 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0, i10 = 0, i11 = 0, i12 = 0, i13 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o8 = arg1;
                    o9 = arg4;
                    i10 = ((api.java.util.List) arg4).size();
                    i11 = 0;
                    o11 = null;
                    i12 = i11;
                case 1:
                    if (i12 >= i10) { block = 3; continue; }
                case 2:
                    o0 = ((api.java.util.List) o9).get(i12);
                    o0 = bridge.Runtime.cast(o0, api.androidx.recyclerview.widget.ItemTouchHelper$RecoverAnimation.class);
                    i13 = ((api.android.graphics.Canvas) arg1).save();
                    o3 = ((api.androidx.recyclerview.widget.ItemTouchHelper$RecoverAnimation) o0).mViewHolder;
                    i4 = Float.floatToRawIntBits(((api.androidx.recyclerview.widget.ItemTouchHelper$RecoverAnimation) o0).mX);
                    i5 = Float.floatToRawIntBits(((api.androidx.recyclerview.widget.ItemTouchHelper$RecoverAnimation) o0).mY);
                    i6 = ((api.androidx.recyclerview.widget.ItemTouchHelper$RecoverAnimation) o0).mActionState;
                    i7 = 0;
                    o7 = null;
                    o0 = self;
                    o1 = arg1;
                    o2 = arg2;
                    ((api.androidx.recyclerview.widget.ItemTouchHelper$Callback) o0).onChildDrawOver(o1, o2, o3, Float.intBitsToFloat(i4), Float.intBitsToFloat(i5), i6, i7);
                    ((api.android.graphics.Canvas) arg1).restoreToCount(i13);
                    i12 = i12 + 1;
                    block = 1; continue;
                case 3:
                    if (arg3 == null) { block = 5; continue; }
                case 4:
                    i12 = ((api.android.graphics.Canvas) arg1).save();
                    i7 = 1;
                    o0 = self;
                    o1 = arg1;
                    o2 = arg2;
                    o3 = arg3;
                    i4 = bits6;
                    i5 = bits7;
                    i6 = arg5;
                    ((api.androidx.recyclerview.widget.ItemTouchHelper$Callback) o0).onChildDrawOver(o1, o2, o3, Float.intBitsToFloat(i4), Float.intBitsToFloat(i5), i6, i7);
                    ((api.android.graphics.Canvas) arg1).restoreToCount(i12);
                case 5:
                    i0 = 1;
                    i10 = i10 - i0;
                case 6:
                    if (i10 < 0) { block = 13; continue; }
                case 7:
                    o1 = ((api.java.util.List) o9).get(i10);
                    o1 = bridge.Runtime.cast(o1, api.androidx.recyclerview.widget.ItemTouchHelper$RecoverAnimation.class);
                    i2 = ((api.androidx.recyclerview.widget.ItemTouchHelper$RecoverAnimation) o1).mEnded;
                    if (i2 == 0) { block = 10; continue; }
                case 8:
                    i1 = ((api.androidx.recyclerview.widget.ItemTouchHelper$RecoverAnimation) o1).mIsPendingCleanup;
                    if (i1 != 0) { block = 10; continue; }
                case 9:
                    ((api.java.util.List) o9).remove(i10);
                    block = 12; continue;
                case 10:
                    if (i2 != 0) { block = 12; continue; }
                case 11:
                    i11 = i0;
                case 12:
                    i10 = i10 + -1;
                    block = 6; continue;
                case 13:
                    if (i11 == 0) { block = 15; continue; }
                case 14:
                    ((api.android.view.View) arg2).invalidate();
                case 15:
                    return;
            }
        }
    }

    /** onMoved(Landroidx/recyclerview/widget/RecyclerView;Landroidx/recyclerview/widget/RecyclerView$ViewHolder;ILandroidx/recyclerview/widget/RecyclerView$ViewHolder;III)V */
    public static void onMoved(Object self, Object arg1, Object arg2, int arg3, Object arg4, int arg5, int arg6, int arg7) throws Throwable {
        Object oA3 = null;
        int i0 = 0, iA2 = 0, iA4 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    oA3 = ((api.androidx.recyclerview.widget.RecyclerView) arg1).getLayoutManager();
                    i0 = (oA3 instanceof api.androidx.recyclerview.widget.ItemTouchHelper$ViewDropHandler ? 1 : 0);
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    oA3 = bridge.Runtime.cast(oA3, api.androidx.recyclerview.widget.ItemTouchHelper$ViewDropHandler.class);
                    arg1 = ((api.androidx.recyclerview.widget.RecyclerView$ViewHolder) arg2).itemView;
                    arg2 = ((api.androidx.recyclerview.widget.RecyclerView$ViewHolder) arg4).itemView;
                    ((api.androidx.recyclerview.widget.ItemTouchHelper$ViewDropHandler) oA3).prepareForDrop(arg1, arg2, arg6, arg7);
                    return;
                case 2:
                    iA2 = ((api.androidx.recyclerview.widget.RecyclerView$LayoutManager) oA3).canScrollHorizontally();
                    if (iA2 == 0) { block = 7; continue; }
                case 3:
                    arg2 = ((api.androidx.recyclerview.widget.RecyclerView$ViewHolder) arg4).itemView;
                    iA2 = ((api.androidx.recyclerview.widget.RecyclerView$LayoutManager) oA3).getDecoratedLeft(arg2);
                    arg6 = ((api.android.view.View) arg1).getPaddingLeft();
                    if (iA2 > arg6) { block = 5; continue; }
                case 4:
                    ((api.androidx.recyclerview.widget.RecyclerView) arg1).scrollToPosition(arg5);
                case 5:
                    arg2 = ((api.androidx.recyclerview.widget.RecyclerView$ViewHolder) arg4).itemView;
                    iA2 = ((api.androidx.recyclerview.widget.RecyclerView$LayoutManager) oA3).getDecoratedRight(arg2);
                    arg6 = ((api.android.view.View) arg1).getWidth();
                    arg7 = ((api.android.view.View) arg1).getPaddingRight();
                    arg6 = arg6 - arg7;
                    if (iA2 < arg6) { block = 7; continue; }
                case 6:
                    ((api.androidx.recyclerview.widget.RecyclerView) arg1).scrollToPosition(arg5);
                case 7:
                    iA2 = ((api.androidx.recyclerview.widget.RecyclerView$LayoutManager) oA3).canScrollVertically();
                    if (iA2 == 0) { block = 12; continue; }
                case 8:
                    arg2 = ((api.androidx.recyclerview.widget.RecyclerView$ViewHolder) arg4).itemView;
                    iA2 = ((api.androidx.recyclerview.widget.RecyclerView$LayoutManager) oA3).getDecoratedTop(arg2);
                    arg6 = ((api.android.view.View) arg1).getPaddingTop();
                    if (iA2 > arg6) { block = 10; continue; }
                case 9:
                    ((api.androidx.recyclerview.widget.RecyclerView) arg1).scrollToPosition(arg5);
                case 10:
                    arg2 = ((api.androidx.recyclerview.widget.RecyclerView$ViewHolder) arg4).itemView;
                    iA2 = ((api.androidx.recyclerview.widget.RecyclerView$LayoutManager) oA3).getDecoratedBottom(arg2);
                    arg3 = ((api.android.view.View) arg1).getHeight();
                    iA4 = ((api.android.view.View) arg1).getPaddingBottom();
                    arg3 = arg3 - iA4;
                    if (iA2 < arg3) { block = 12; continue; }
                case 11:
                    ((api.androidx.recyclerview.widget.RecyclerView) arg1).scrollToPosition(arg5);
                case 12:
                    return;
            }
        }
    }

    /** onSelectedChanged(Landroidx/recyclerview/widget/RecyclerView$ViewHolder;I)V */
    public static void onSelectedChanged(Object self, Object arg1, int arg2) throws Throwable {
        Object oA2 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 == null) { block = 2; continue; }
                case 1:
                    oA2 = api.androidx.recyclerview.widget.ItemTouchUIUtilImpl.INSTANCE;
                    arg1 = ((api.androidx.recyclerview.widget.RecyclerView$ViewHolder) arg1).itemView;
                    ((api.androidx.recyclerview.widget.ItemTouchUIUtil) oA2).onSelected(arg1);
                case 2:
                    return;
            }
        }
    }
}
