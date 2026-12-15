package lowered.androidx.recyclerview.widget;

/** ItemTouchHelper.java (androidx.recyclerview.widget.ItemTouchHelper) */
public final class ItemTouchHelper {
    public static final int ACTION_MODE_DRAG_MASK = 16711680;
    public static final int ACTION_MODE_IDLE_MASK = 255;
    public static final int ACTION_MODE_SWIPE_MASK = 65280;
    public static final int ACTION_STATE_DRAG = 2;
    public static final int ACTION_STATE_IDLE = 0;
    public static final int ACTION_STATE_SWIPE = 1;
    public static final int ACTIVE_POINTER_ID_NONE = -1;
    public static final int ANIMATION_TYPE_DRAG = 8;
    public static final int ANIMATION_TYPE_SWIPE_CANCEL = 4;
    public static final int ANIMATION_TYPE_SWIPE_SUCCESS = 2;
    public static final boolean DEBUG = false;
    public static final int DIRECTION_FLAG_COUNT = 8;
    public static final int DOWN = 2;
    public static final int END = 32;
    public static final int LEFT = 4;
    public static final int PIXELS_PER_SECOND = 1000;
    public static final int RIGHT = 8;
    public static final int START = 16;
    public static final String TAG = "ItemTouchHelper";
    public static final int UP = 1;
    public int mActionState;
    public int mActivePointerId;
    /** Landroidx/recyclerview/widget/ItemTouchHelper$Callback; */
    public Object mCallback;
    /** Landroidx/recyclerview/widget/RecyclerView$ChildDrawingOrderCallback; */
    public Object mChildDrawingOrderCallback;
    /** Ljava/util/List; */
    public Object mDistances;
    public long mDragScrollStartTimeInMs;
    public float mDx;
    public float mDy;
    /** Landroidx/core/view/GestureDetectorCompat; */
    public Object mGestureDetector;
    public float mInitialTouchX;
    public float mInitialTouchY;
    /** Landroidx/recyclerview/widget/ItemTouchHelper$ItemTouchHelperGestureListener; */
    public Object mItemTouchHelperGestureListener;
    public float mMaxSwipeVelocity;
    /** Landroidx/recyclerview/widget/RecyclerView$OnItemTouchListener; */
    public Object mOnItemTouchListener;
    /** Landroid/view/View; */
    public Object mOverdrawChild;
    public int mOverdrawChildPosition;
    /** Ljava/util/List; */
    public Object mPendingCleanup;
    /** Ljava/util/List; */
    public Object mRecoverAnimations;
    /** Landroidx/recyclerview/widget/RecyclerView; */
    public Object mRecyclerView;
    /** Ljava/lang/Runnable; */
    public Object mScrollRunnable;
    /** Landroidx/recyclerview/widget/RecyclerView$ViewHolder; */
    public Object mSelected;
    public int mSelectedFlags;
    public float mSelectedStartX;
    public float mSelectedStartY;
    public int mSlop;
    /** Ljava/util/List; */
    public Object mSwapTargets;
    public float mSwipeEscapeVelocity;
    /** [F */
    public float[] mTmpPosition;
    /** Landroid/graphics/Rect; */
    public Object mTmpRect;
    /** Landroid/view/VelocityTracker; */
    public Object mVelocityTracker;

    /** <init>(Landroidx/recyclerview/widget/ItemTouchHelper$Callback;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        Object o0 = null, o2 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        ((api.androidx.recyclerview.widget.RecyclerView$ItemDecoration) self).$init();
        o0 = api.java.util.ArrayList.$allocate();
        ((api.java.util.ArrayList) o0).$init();
        ((api.androidx.recyclerview.widget.ItemTouchHelper) self).mPendingCleanup = o0;
        i0 = 2;
        o0 = new float[i0];
        ((api.androidx.recyclerview.widget.ItemTouchHelper) self).mTmpPosition = o0;
        i0 = 0;
        o0 = null;
        ((api.androidx.recyclerview.widget.ItemTouchHelper) self).mSelected = o0;
        i1 = -1;
        ((api.androidx.recyclerview.widget.ItemTouchHelper) self).mActivePointerId = i1;
        i2 = 0;
        o2 = null;
        ((api.androidx.recyclerview.widget.ItemTouchHelper) self).mActionState = i2;
        o2 = api.java.util.ArrayList.$allocate();
        ((api.java.util.ArrayList) o2).$init();
        ((api.androidx.recyclerview.widget.ItemTouchHelper) self).mRecoverAnimations = o2;
        o2 = api.androidx.recyclerview.widget.ItemTouchHelper$1.$allocate();
        ((api.androidx.recyclerview.widget.ItemTouchHelper$1) o2).$init(self);
        ((api.androidx.recyclerview.widget.ItemTouchHelper) self).mScrollRunnable = o2;
        ((api.androidx.recyclerview.widget.ItemTouchHelper) self).mChildDrawingOrderCallback = o0;
        ((api.androidx.recyclerview.widget.ItemTouchHelper) self).mOverdrawChild = o0;
        ((api.androidx.recyclerview.widget.ItemTouchHelper) self).mOverdrawChildPosition = i1;
        o0 = api.androidx.recyclerview.widget.ItemTouchHelper$2.$allocate();
        ((api.androidx.recyclerview.widget.ItemTouchHelper$2) o0).$init(self);
        ((api.androidx.recyclerview.widget.ItemTouchHelper) self).mOnItemTouchListener = o0;
        ((api.androidx.recyclerview.widget.ItemTouchHelper) self).mCallback = arg1;
        return;
    }

    /** addChildDrawingOrderCallback()V */
    public static void addChildDrawingOrderCallback(Object self) throws Throwable {
        return;
    }

    /** checkHorizontalSwipe(Landroidx/recyclerview/widget/RecyclerView$ViewHolder;I)I */
    public static int checkHorizontalSwipe(Object self, Object arg1, int arg2) throws Throwable {
        Object o1 = null, o2 = null, o3 = null, o4 = null, o5 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = arg2 & 12;
                    if (i0 == 0) { block = 16; continue; }
                case 1:
                    i0 = Float.floatToRawIntBits(((api.androidx.recyclerview.widget.ItemTouchHelper) self).mDx);
                    i1 = 0;
                    o1 = null;
                    i0 = bridge.Runtime.cmpl(Float.intBitsToFloat(i0), Float.intBitsToFloat(i1));
                    i2 = 4;
                    i3 = 8;
                    if (i0 <= 0) { block = 3; continue; }
                case 2:
                    i0 = i3;
                    block = 4; continue;
                case 3:
                    i0 = i2;
                case 4:
                    o4 = ((api.androidx.recyclerview.widget.ItemTouchHelper) self).mVelocityTracker;
                    if (o4 == null) { block = 13; continue; }
                case 5:
                    i5 = ((api.androidx.recyclerview.widget.ItemTouchHelper) self).mActivePointerId;
                    i6 = -1;
                    if (i5 <= i6) { block = 13; continue; }
                case 6:
                    o5 = ((api.androidx.recyclerview.widget.ItemTouchHelper) self).mCallback;
                    i6 = Float.floatToRawIntBits(((api.androidx.recyclerview.widget.ItemTouchHelper) self).mMaxSwipeVelocity);
                    i5 = Float.floatToRawIntBits(((api.androidx.recyclerview.widget.ItemTouchHelper$Callback) o5).getSwipeVelocityThreshold(Float.intBitsToFloat(i6)));
                    i6 = 1000;
                    ((api.android.view.VelocityTracker) o4).computeCurrentVelocity(i6, Float.intBitsToFloat(i5));
                    o4 = ((api.androidx.recyclerview.widget.ItemTouchHelper) self).mVelocityTracker;
                    i5 = ((api.androidx.recyclerview.widget.ItemTouchHelper) self).mActivePointerId;
                    i4 = Float.floatToRawIntBits(((api.android.view.VelocityTracker) o4).getXVelocity(i5));
                    o5 = ((api.androidx.recyclerview.widget.ItemTouchHelper) self).mVelocityTracker;
                    i6 = ((api.androidx.recyclerview.widget.ItemTouchHelper) self).mActivePointerId;
                    i5 = Float.floatToRawIntBits(((api.android.view.VelocityTracker) o5).getYVelocity(i6));
                    i1 = bridge.Runtime.cmpl(Float.intBitsToFloat(i4), Float.intBitsToFloat(i1));
                    if (i1 <= 0) { block = 8; continue; }
                case 7:
                    i2 = i3;
                case 8:
                    i1 = Float.floatToRawIntBits(api.java.lang.Math.abs(Float.intBitsToFloat(i4)));
                    i3 = i2 & arg2;
                    if (i3 == 0) { block = 13; continue; }
                case 9:
                    if (i0 != i2) { block = 13; continue; }
                case 10:
                    o3 = ((api.androidx.recyclerview.widget.ItemTouchHelper) self).mCallback;
                    i4 = Float.floatToRawIntBits(((api.androidx.recyclerview.widget.ItemTouchHelper) self).mSwipeEscapeVelocity);
                    i3 = Float.floatToRawIntBits(((api.androidx.recyclerview.widget.ItemTouchHelper$Callback) o3).getSwipeEscapeVelocity(Float.intBitsToFloat(i4)));
                    i3 = bridge.Runtime.cmpl(Float.intBitsToFloat(i1), Float.intBitsToFloat(i3));
                    if (i3 < 0) { block = 13; continue; }
                case 11:
                    i3 = Float.floatToRawIntBits(api.java.lang.Math.abs(Float.intBitsToFloat(i5)));
                    i1 = bridge.Runtime.cmpl(Float.intBitsToFloat(i1), Float.intBitsToFloat(i3));
                    if (i1 <= 0) { block = 13; continue; }
                case 12:
                    return i2;
                case 13:
                    o1 = ((api.androidx.recyclerview.widget.ItemTouchHelper) self).mRecyclerView;
                    i1 = ((api.android.view.View) o1).getWidth();
                    i1 = Float.floatToRawIntBits((float) i1);
                    o2 = ((api.androidx.recyclerview.widget.ItemTouchHelper) self).mCallback;
                    iA1 = Float.floatToRawIntBits(((api.androidx.recyclerview.widget.ItemTouchHelper$Callback) o2).getSwipeThreshold(arg1));
                    i1 = Float.floatToRawIntBits(Float.intBitsToFloat(i1) * Float.intBitsToFloat(iA1));
                    iA1 = arg2 & i0;
                    if (iA1 == 0) { block = 16; continue; }
                case 14:
                    iA1 = Float.floatToRawIntBits(((api.androidx.recyclerview.widget.ItemTouchHelper) self).mDx);
                    iA1 = Float.floatToRawIntBits(api.java.lang.Math.abs(Float.intBitsToFloat(iA1)));
                    iA1 = bridge.Runtime.cmpl(Float.intBitsToFloat(iA1), Float.intBitsToFloat(i1));
                    if (iA1 <= 0) { block = 16; continue; }
                case 15:
                    return i0;
                case 16:
                    iA1 = 0;
                    arg1 = null;
                    return iA1;
            }
        }
    }

    /** checkVerticalSwipe(Landroidx/recyclerview/widget/RecyclerView$ViewHolder;I)I */
    public static int checkVerticalSwipe(Object self, Object arg1, int arg2) throws Throwable {
        Object o1 = null, o2 = null, o3 = null, o4 = null, o5 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = arg2 & 3;
                    if (i0 == 0) { block = 16; continue; }
                case 1:
                    i0 = Float.floatToRawIntBits(((api.androidx.recyclerview.widget.ItemTouchHelper) self).mDy);
                    i1 = 0;
                    o1 = null;
                    i0 = bridge.Runtime.cmpl(Float.intBitsToFloat(i0), Float.intBitsToFloat(i1));
                    i2 = 1;
                    i3 = 2;
                    if (i0 <= 0) { block = 3; continue; }
                case 2:
                    i0 = i3;
                    block = 4; continue;
                case 3:
                    i0 = i2;
                case 4:
                    o4 = ((api.androidx.recyclerview.widget.ItemTouchHelper) self).mVelocityTracker;
                    if (o4 == null) { block = 13; continue; }
                case 5:
                    i5 = ((api.androidx.recyclerview.widget.ItemTouchHelper) self).mActivePointerId;
                    i6 = -1;
                    if (i5 <= i6) { block = 13; continue; }
                case 6:
                    o5 = ((api.androidx.recyclerview.widget.ItemTouchHelper) self).mCallback;
                    i6 = Float.floatToRawIntBits(((api.androidx.recyclerview.widget.ItemTouchHelper) self).mMaxSwipeVelocity);
                    i5 = Float.floatToRawIntBits(((api.androidx.recyclerview.widget.ItemTouchHelper$Callback) o5).getSwipeVelocityThreshold(Float.intBitsToFloat(i6)));
                    i6 = 1000;
                    ((api.android.view.VelocityTracker) o4).computeCurrentVelocity(i6, Float.intBitsToFloat(i5));
                    o4 = ((api.androidx.recyclerview.widget.ItemTouchHelper) self).mVelocityTracker;
                    i5 = ((api.androidx.recyclerview.widget.ItemTouchHelper) self).mActivePointerId;
                    i4 = Float.floatToRawIntBits(((api.android.view.VelocityTracker) o4).getXVelocity(i5));
                    o5 = ((api.androidx.recyclerview.widget.ItemTouchHelper) self).mVelocityTracker;
                    i6 = ((api.androidx.recyclerview.widget.ItemTouchHelper) self).mActivePointerId;
                    i5 = Float.floatToRawIntBits(((api.android.view.VelocityTracker) o5).getYVelocity(i6));
                    i1 = bridge.Runtime.cmpl(Float.intBitsToFloat(i5), Float.intBitsToFloat(i1));
                    if (i1 <= 0) { block = 8; continue; }
                case 7:
                    i2 = i3;
                case 8:
                    i1 = Float.floatToRawIntBits(api.java.lang.Math.abs(Float.intBitsToFloat(i5)));
                    i3 = i2 & arg2;
                    if (i3 == 0) { block = 13; continue; }
                case 9:
                    if (i2 != i0) { block = 13; continue; }
                case 10:
                    o3 = ((api.androidx.recyclerview.widget.ItemTouchHelper) self).mCallback;
                    i5 = Float.floatToRawIntBits(((api.androidx.recyclerview.widget.ItemTouchHelper) self).mSwipeEscapeVelocity);
                    i3 = Float.floatToRawIntBits(((api.androidx.recyclerview.widget.ItemTouchHelper$Callback) o3).getSwipeEscapeVelocity(Float.intBitsToFloat(i5)));
                    i3 = bridge.Runtime.cmpl(Float.intBitsToFloat(i1), Float.intBitsToFloat(i3));
                    if (i3 < 0) { block = 13; continue; }
                case 11:
                    i3 = Float.floatToRawIntBits(api.java.lang.Math.abs(Float.intBitsToFloat(i4)));
                    i1 = bridge.Runtime.cmpl(Float.intBitsToFloat(i1), Float.intBitsToFloat(i3));
                    if (i1 <= 0) { block = 13; continue; }
                case 12:
                    return i2;
                case 13:
                    o1 = ((api.androidx.recyclerview.widget.ItemTouchHelper) self).mRecyclerView;
                    i1 = ((api.android.view.View) o1).getHeight();
                    i1 = Float.floatToRawIntBits((float) i1);
                    o2 = ((api.androidx.recyclerview.widget.ItemTouchHelper) self).mCallback;
                    iA1 = Float.floatToRawIntBits(((api.androidx.recyclerview.widget.ItemTouchHelper$Callback) o2).getSwipeThreshold(arg1));
                    i1 = Float.floatToRawIntBits(Float.intBitsToFloat(i1) * Float.intBitsToFloat(iA1));
                    iA1 = arg2 & i0;
                    if (iA1 == 0) { block = 16; continue; }
                case 14:
                    iA1 = Float.floatToRawIntBits(((api.androidx.recyclerview.widget.ItemTouchHelper) self).mDy);
                    iA1 = Float.floatToRawIntBits(api.java.lang.Math.abs(Float.intBitsToFloat(iA1)));
                    iA1 = bridge.Runtime.cmpl(Float.intBitsToFloat(iA1), Float.intBitsToFloat(i1));
                    if (iA1 <= 0) { block = 16; continue; }
                case 15:
                    return i0;
                case 16:
                    iA1 = 0;
                    arg1 = null;
                    return iA1;
            }
        }
    }

    /** destroyCallbacks()V */
    public static void destroyCallbacks(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i0 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.recyclerview.widget.ItemTouchHelper) self).mRecyclerView;
                    ((api.androidx.recyclerview.widget.RecyclerView) o0).removeItemDecoration(self);
                    o0 = ((api.androidx.recyclerview.widget.ItemTouchHelper) self).mRecyclerView;
                    o1 = ((api.androidx.recyclerview.widget.ItemTouchHelper) self).mOnItemTouchListener;
                    ((api.androidx.recyclerview.widget.RecyclerView) o0).removeOnItemTouchListener(o1);
                    o0 = ((api.androidx.recyclerview.widget.ItemTouchHelper) self).mRecyclerView;
                    ((api.androidx.recyclerview.widget.RecyclerView) o0).removeOnChildAttachStateChangeListener(self);
                    o0 = ((api.androidx.recyclerview.widget.ItemTouchHelper) self).mRecoverAnimations;
                    i0 = ((api.java.util.List) o0).size();
                    i0 = i0 + -1;
                case 1:
                    if (i0 < 0) { block = 3; continue; }
                case 2:
                    o1 = ((api.androidx.recyclerview.widget.ItemTouchHelper) self).mRecoverAnimations;
                    i2 = 0;
                    o2 = null;
                    o1 = ((api.java.util.List) o1).get(i2);
                    o1 = bridge.Runtime.cast(o1, api.androidx.recyclerview.widget.ItemTouchHelper$RecoverAnimation.class);
                    o2 = ((api.androidx.recyclerview.widget.ItemTouchHelper) self).mCallback;
                    o3 = ((api.androidx.recyclerview.widget.ItemTouchHelper) self).mRecyclerView;
                    o1 = ((api.androidx.recyclerview.widget.ItemTouchHelper$RecoverAnimation) o1).mViewHolder;
                    ((api.androidx.recyclerview.widget.ItemTouchHelper$Callback) o2).clearView(o3, o1);
                    i0 = i0 + -1;
                    block = 1; continue;
                case 3:
                    o0 = ((api.androidx.recyclerview.widget.ItemTouchHelper) self).mRecoverAnimations;
                    ((api.java.util.List) o0).clear();
                    i0 = 0;
                    o0 = null;
                    ((api.androidx.recyclerview.widget.ItemTouchHelper) self).mOverdrawChild = o0;
                    i0 = -1;
                    ((api.androidx.recyclerview.widget.ItemTouchHelper) self).mOverdrawChildPosition = i0;
                    ((api.androidx.recyclerview.widget.ItemTouchHelper) self).releaseVelocityTracker();
                    ((api.androidx.recyclerview.widget.ItemTouchHelper) self).stopGestureDetection();
                    return;
            }
        }
    }

    /** findSwapTargets(Landroidx/recyclerview/widget/RecyclerView$ViewHolder;)Ljava/util/List; */
    public static Object findSwapTargets(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o5 = null, o6 = null, o8 = null, o10 = null, o11 = null, o12 = null, o13 = null, o14 = null, o15 = null;
        int i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0, i9 = 0, i10 = 0, i11 = 0, i12 = 0, i13 = 0, i14 = 0, i15 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = self;
                    o1 = arg1;
                    o2 = ((api.androidx.recyclerview.widget.ItemTouchHelper) o0).mSwapTargets;
                    if (o2 != null) { block = 2; continue; }
                case 1:
                    o2 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o2).$init();
                    ((api.androidx.recyclerview.widget.ItemTouchHelper) o0).mSwapTargets = o2;
                    o2 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o2).$init();
                    ((api.androidx.recyclerview.widget.ItemTouchHelper) o0).mDistances = o2;
                    block = 3; continue;
                case 2:
                    ((api.java.util.List) o2).clear();
                    o2 = ((api.androidx.recyclerview.widget.ItemTouchHelper) o0).mDistances;
                    ((api.java.util.List) o2).clear();
                case 3:
                    o2 = ((api.androidx.recyclerview.widget.ItemTouchHelper) o0).mCallback;
                    i2 = ((api.androidx.recyclerview.widget.ItemTouchHelper$Callback) o2).getBoundingBoxMargin();
                    i3 = Float.floatToRawIntBits(((api.androidx.recyclerview.widget.ItemTouchHelper) o0).mSelectedStartX);
                    i4 = Float.floatToRawIntBits(((api.androidx.recyclerview.widget.ItemTouchHelper) o0).mDx);
                    i3 = Float.floatToRawIntBits(Float.intBitsToFloat(i3) + Float.intBitsToFloat(i4));
                    i3 = api.java.lang.Math.round(Float.intBitsToFloat(i3));
                    i3 = i3 - i2;
                    i4 = Float.floatToRawIntBits(((api.androidx.recyclerview.widget.ItemTouchHelper) o0).mSelectedStartY);
                    i5 = Float.floatToRawIntBits(((api.androidx.recyclerview.widget.ItemTouchHelper) o0).mDy);
                    i4 = Float.floatToRawIntBits(Float.intBitsToFloat(i4) + Float.intBitsToFloat(i5));
                    i4 = api.java.lang.Math.round(Float.intBitsToFloat(i4));
                    i4 = i4 - i2;
                    o5 = ((api.androidx.recyclerview.widget.RecyclerView$ViewHolder) o1).itemView;
                    i5 = ((api.android.view.View) o5).getWidth();
                    i5 = i5 + i3;
                    i2 = i2 * 2;
                    i5 = i5 + i2;
                    o6 = ((api.androidx.recyclerview.widget.RecyclerView$ViewHolder) o1).itemView;
                    i6 = ((api.android.view.View) o6).getHeight();
                    i6 = i6 + i4;
                    i6 = i6 + i2;
                    i2 = i3 + i5;
                    i2 = i2 / 2;
                    i7 = i4 + i6;
                    i7 = i7 / 2;
                    o8 = ((api.androidx.recyclerview.widget.ItemTouchHelper) o0).mRecyclerView;
                    o8 = ((api.androidx.recyclerview.widget.RecyclerView) o8).getLayoutManager();
                    i9 = ((api.androidx.recyclerview.widget.RecyclerView$LayoutManager) o8).getChildCount();
                    i11 = 0;
                    o11 = null;
                case 4:
                    if (i11 >= i9) { block = 19; continue; }
                case 5:
                    o12 = ((api.androidx.recyclerview.widget.RecyclerView$LayoutManager) o8).getChildAt(i11);
                    o13 = ((api.androidx.recyclerview.widget.RecyclerView$ViewHolder) o1).itemView;
                    if (o12 != o13) { block = 7; continue; }
                case 6:
                    block = 18; continue;
                case 7:
                    i13 = ((api.android.view.View) o12).getBottom();
                    if (i13 < i4) { block = 18; continue; }
                case 8:
                    i13 = ((api.android.view.View) o12).getTop();
                    if (i13 > i6) { block = 18; continue; }
                case 9:
                    i13 = ((api.android.view.View) o12).getRight();
                    if (i13 < i3) { block = 18; continue; }
                case 10:
                    i13 = ((api.android.view.View) o12).getLeft();
                    if (i13 <= i5) { block = 12; continue; }
                case 11:
                    block = 18; continue;
                case 12:
                    o13 = ((api.androidx.recyclerview.widget.ItemTouchHelper) o0).mRecyclerView;
                    o13 = ((api.androidx.recyclerview.widget.RecyclerView) o13).getChildViewHolder(o12);
                    o14 = ((api.androidx.recyclerview.widget.ItemTouchHelper) o0).mCallback;
                    o15 = ((api.androidx.recyclerview.widget.ItemTouchHelper) o0).mRecyclerView;
                    o10 = ((api.androidx.recyclerview.widget.ItemTouchHelper) o0).mSelected;
                    i10 = ((api.androidx.recyclerview.widget.ItemTouchHelper$Callback) o14).canDropOver(o15, o10, o13);
                    if (i10 == 0) { block = 18; continue; }
                case 13:
                    i10 = ((api.android.view.View) o12).getLeft();
                    i14 = ((api.android.view.View) o12).getRight();
                    i10 = i10 + i14;
                    i10 = i10 / 2;
                    i10 = i2 - i10;
                    i10 = api.java.lang.Math.abs(i10);
                    i14 = ((api.android.view.View) o12).getTop();
                    i12 = ((api.android.view.View) o12).getBottom();
                    i14 = i14 + i12;
                    i14 = i14 / 2;
                    i12 = i7 - i14;
                    i12 = api.java.lang.Math.abs(i12);
                    i10 = i10 * i10;
                    i12 = i12 * i12;
                    i10 = i10 + i12;
                    o12 = ((api.androidx.recyclerview.widget.ItemTouchHelper) o0).mSwapTargets;
                    i12 = ((api.java.util.List) o12).size();
                    i14 = 0;
                    o14 = null;
                    i15 = 0;
                    o15 = null;
                case 14:
                    if (i14 >= i12) { block = 17; continue; }
                case 15:
                    o1 = ((api.androidx.recyclerview.widget.ItemTouchHelper) o0).mDistances;
                    o1 = ((api.java.util.List) o1).get(i14);
                    o1 = bridge.Runtime.cast(o1, api.java.lang.Integer.class);
                    i1 = ((api.java.lang.Integer) o1).intValue();
                    if (i10 <= i1) { block = 17; continue; }
                case 16:
                    i15 = i15 + 1;
                    i14 = i14 + 1;
                    o1 = arg1;
                    block = 14; continue;
                case 17:
                    o1 = ((api.androidx.recyclerview.widget.ItemTouchHelper) o0).mSwapTargets;
                    ((api.java.util.List) o1).add(i15, o13);
                    o1 = ((api.androidx.recyclerview.widget.ItemTouchHelper) o0).mDistances;
                    o10 = api.java.lang.Integer.valueOf(i10);
                    ((api.java.util.List) o1).add(i15, o10);
                case 18:
                    i11 = i11 + 1;
                    o1 = arg1;
                    block = 4; continue;
                case 19:
                    o1 = ((api.androidx.recyclerview.widget.ItemTouchHelper) o0).mSwapTargets;
                    return o1;
            }
        }
    }

    /** findSwipedView(Landroid/view/MotionEvent;)Landroidx/recyclerview/widget/RecyclerView$ViewHolder; */
    public static Object findSwipedView(Object self, Object arg1) throws Throwable {
        Object o0 = null, o3 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.recyclerview.widget.ItemTouchHelper) self).mRecyclerView;
                    o0 = ((api.androidx.recyclerview.widget.RecyclerView) o0).getLayoutManager();
                    i1 = ((api.androidx.recyclerview.widget.ItemTouchHelper) self).mActivePointerId;
                    i2 = -1;
                    i3 = 0;
                    o3 = null;
                    if (i1 != i2) { block = 2; continue; }
                case 1:
                    return o3;
                case 2:
                    i1 = ((api.android.view.MotionEvent) arg1).findPointerIndex(i1);
                    i2 = Float.floatToRawIntBits(((api.android.view.MotionEvent) arg1).getX(i1));
                    i4 = Float.floatToRawIntBits(((api.androidx.recyclerview.widget.ItemTouchHelper) self).mInitialTouchX);
                    i2 = Float.floatToRawIntBits(Float.intBitsToFloat(i2) - Float.intBitsToFloat(i4));
                    i1 = Float.floatToRawIntBits(((api.android.view.MotionEvent) arg1).getY(i1));
                    i4 = Float.floatToRawIntBits(((api.androidx.recyclerview.widget.ItemTouchHelper) self).mInitialTouchY);
                    i1 = Float.floatToRawIntBits(Float.intBitsToFloat(i1) - Float.intBitsToFloat(i4));
                    i2 = Float.floatToRawIntBits(api.java.lang.Math.abs(Float.intBitsToFloat(i2)));
                    i1 = Float.floatToRawIntBits(api.java.lang.Math.abs(Float.intBitsToFloat(i1)));
                    i4 = ((api.androidx.recyclerview.widget.ItemTouchHelper) self).mSlop;
                    i5 = Float.floatToRawIntBits((float) i4);
                    i5 = bridge.Runtime.cmpg(Float.intBitsToFloat(i2), Float.intBitsToFloat(i5));
                    if (i5 >= 0) { block = 5; continue; }
                case 3:
                    i4 = Float.floatToRawIntBits((float) i4);
                    i4 = bridge.Runtime.cmpg(Float.intBitsToFloat(i1), Float.intBitsToFloat(i4));
                    if (i4 >= 0) { block = 5; continue; }
                case 4:
                    return o3;
                case 5:
                    i4 = bridge.Runtime.cmpl(Float.intBitsToFloat(i2), Float.intBitsToFloat(i1));
                    if (i4 <= 0) { block = 8; continue; }
                case 6:
                    i4 = ((api.androidx.recyclerview.widget.RecyclerView$LayoutManager) o0).canScrollHorizontally();
                    if (i4 == 0) { block = 8; continue; }
                case 7:
                    return o3;
                case 8:
                    i1 = bridge.Runtime.cmpl(Float.intBitsToFloat(i1), Float.intBitsToFloat(i2));
                    if (i1 <= 0) { block = 11; continue; }
                case 9:
                    i0 = ((api.androidx.recyclerview.widget.RecyclerView$LayoutManager) o0).canScrollVertically();
                    if (i0 == 0) { block = 11; continue; }
                case 10:
                    return o3;
                case 11:
                    arg1 = ((api.androidx.recyclerview.widget.ItemTouchHelper) self).findChildView(arg1);
                    if (arg1 != null) { block = 13; continue; }
                case 12:
                    return o3;
                case 13:
                    o0 = ((api.androidx.recyclerview.widget.ItemTouchHelper) self).mRecyclerView;
                    arg1 = ((api.androidx.recyclerview.widget.RecyclerView) o0).getChildViewHolder(arg1);
                    return arg1;
            }
        }
    }

    /** getSelectedDxDy([F)V */
    public static void getSelectedDxDy(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.androidx.recyclerview.widget.ItemTouchHelper) self).mSelectedFlags;
                    i0 = i0 & 12;
                    i1 = 0;
                    o1 = null;
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    i0 = Float.floatToRawIntBits(((api.androidx.recyclerview.widget.ItemTouchHelper) self).mSelectedStartX);
                    i2 = Float.floatToRawIntBits(((api.androidx.recyclerview.widget.ItemTouchHelper) self).mDx);
                    i0 = Float.floatToRawIntBits(Float.intBitsToFloat(i0) + Float.intBitsToFloat(i2));
                    o2 = ((api.androidx.recyclerview.widget.ItemTouchHelper) self).mSelected;
                    o2 = ((api.androidx.recyclerview.widget.RecyclerView$ViewHolder) o2).itemView;
                    i2 = ((api.android.view.View) o2).getLeft();
                    i2 = Float.floatToRawIntBits((float) i2);
                    i0 = Float.floatToRawIntBits(Float.intBitsToFloat(i0) - Float.intBitsToFloat(i2));
                    ((float[]) arg1)[i1] = Float.intBitsToFloat(i0);
                    block = 3; continue;
                case 2:
                    o0 = ((api.androidx.recyclerview.widget.ItemTouchHelper) self).mSelected;
                    o0 = ((api.androidx.recyclerview.widget.RecyclerView$ViewHolder) o0).itemView;
                    i0 = Float.floatToRawIntBits(((api.android.view.View) o0).getTranslationX());
                    ((float[]) arg1)[i1] = Float.intBitsToFloat(i0);
                case 3:
                    i0 = ((api.androidx.recyclerview.widget.ItemTouchHelper) self).mSelectedFlags;
                    i0 = i0 & 3;
                    i1 = 1;
                    if (i0 == 0) { block = 5; continue; }
                case 4:
                    i0 = Float.floatToRawIntBits(((api.androidx.recyclerview.widget.ItemTouchHelper) self).mSelectedStartY);
                    i2 = Float.floatToRawIntBits(((api.androidx.recyclerview.widget.ItemTouchHelper) self).mDy);
                    i0 = Float.floatToRawIntBits(Float.intBitsToFloat(i0) + Float.intBitsToFloat(i2));
                    o2 = ((api.androidx.recyclerview.widget.ItemTouchHelper) self).mSelected;
                    o2 = ((api.androidx.recyclerview.widget.RecyclerView$ViewHolder) o2).itemView;
                    i2 = ((api.android.view.View) o2).getTop();
                    i2 = Float.floatToRawIntBits((float) i2);
                    i0 = Float.floatToRawIntBits(Float.intBitsToFloat(i0) - Float.intBitsToFloat(i2));
                    ((float[]) arg1)[i1] = Float.intBitsToFloat(i0);
                    block = 6; continue;
                case 5:
                    o0 = ((api.androidx.recyclerview.widget.ItemTouchHelper) self).mSelected;
                    o0 = ((api.androidx.recyclerview.widget.RecyclerView$ViewHolder) o0).itemView;
                    i0 = Float.floatToRawIntBits(((api.android.view.View) o0).getTranslationY());
                    ((float[]) arg1)[i1] = Float.intBitsToFloat(i0);
                case 6:
                    return;
            }
        }
    }

    /** hitTest(Landroid/view/View;FFFF)Z */
    public static int hitTest(Object arg1, float arg2, float arg3, float arg4, float arg5) throws Throwable {
        int bits1 = Float.floatToRawIntBits(arg2);
        int bits2 = Float.floatToRawIntBits(arg3);
        int bits3 = Float.floatToRawIntBits(arg4);
        int bits4 = Float.floatToRawIntBits(arg5);
        int i0 = 0, iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = bridge.Runtime.cmpl(Float.intBitsToFloat(bits1), Float.intBitsToFloat(bits3));
                    if (i0 < 0) { block = 5; continue; }
                case 1:
                    i0 = ((api.android.view.View) arg1).getWidth();
                    i0 = Float.floatToRawIntBits((float) i0);
                    bits3 = Float.floatToRawIntBits(Float.intBitsToFloat(bits3) + Float.intBitsToFloat(i0));
                    bits1 = bridge.Runtime.cmpg(Float.intBitsToFloat(bits1), Float.intBitsToFloat(bits3));
                    if (bits1 > 0) { block = 5; continue; }
                case 2:
                    bits1 = bridge.Runtime.cmpl(Float.intBitsToFloat(bits2), Float.intBitsToFloat(bits4));
                    if (bits1 < 0) { block = 5; continue; }
                case 3:
                    iA0 = ((api.android.view.View) arg1).getHeight();
                    iA0 = Float.floatToRawIntBits((float) iA0);
                    bits4 = Float.floatToRawIntBits(Float.intBitsToFloat(bits4) + Float.intBitsToFloat(iA0));
                    iA0 = bridge.Runtime.cmpg(Float.intBitsToFloat(bits2), Float.intBitsToFloat(bits4));
                    if (iA0 > 0) { block = 5; continue; }
                case 4:
                    iA0 = 1;
                    block = 6; continue;
                case 5:
                    iA0 = 0;
                    arg1 = null;
                case 6:
                    return iA0;
            }
        }
    }

    /** releaseVelocityTracker()V */
    public static void releaseVelocityTracker(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.recyclerview.widget.ItemTouchHelper) self).mVelocityTracker;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    ((api.android.view.VelocityTracker) o0).recycle();
                    i0 = 0;
                    o0 = null;
                    ((api.androidx.recyclerview.widget.ItemTouchHelper) self).mVelocityTracker = o0;
                case 2:
                    return;
            }
        }
    }

    /** setupCallbacks()V */
    public static void setupCallbacks(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0;
        o0 = ((api.androidx.recyclerview.widget.ItemTouchHelper) self).mRecyclerView;
        o0 = ((api.android.view.View) o0).getContext();
        o0 = api.android.view.ViewConfiguration.get(o0);
        i0 = ((api.android.view.ViewConfiguration) o0).getScaledTouchSlop();
        ((api.androidx.recyclerview.widget.ItemTouchHelper) self).mSlop = i0;
        o0 = ((api.androidx.recyclerview.widget.ItemTouchHelper) self).mRecyclerView;
        ((api.androidx.recyclerview.widget.RecyclerView) o0).addItemDecoration(self);
        o0 = ((api.androidx.recyclerview.widget.ItemTouchHelper) self).mRecyclerView;
        o1 = ((api.androidx.recyclerview.widget.ItemTouchHelper) self).mOnItemTouchListener;
        ((api.androidx.recyclerview.widget.RecyclerView) o0).addOnItemTouchListener(o1);
        o0 = ((api.androidx.recyclerview.widget.ItemTouchHelper) self).mRecyclerView;
        ((api.androidx.recyclerview.widget.RecyclerView) o0).addOnChildAttachStateChangeListener(self);
        ((api.androidx.recyclerview.widget.ItemTouchHelper) self).startGestureDetection();
        return;
    }

    /** startGestureDetection()V */
    public static void startGestureDetection(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        o0 = api.androidx.recyclerview.widget.ItemTouchHelper$ItemTouchHelperGestureListener.$allocate();
        ((api.androidx.recyclerview.widget.ItemTouchHelper$ItemTouchHelperGestureListener) o0).$init(self);
        ((api.androidx.recyclerview.widget.ItemTouchHelper) self).mItemTouchHelperGestureListener = o0;
        o0 = api.androidx.core.view.GestureDetectorCompat.$allocate();
        o1 = ((api.androidx.recyclerview.widget.ItemTouchHelper) self).mRecyclerView;
        o1 = ((api.android.view.View) o1).getContext();
        o2 = ((api.androidx.recyclerview.widget.ItemTouchHelper) self).mItemTouchHelperGestureListener;
        ((api.androidx.core.view.GestureDetectorCompat) o0).$init(o1, o2);
        ((api.androidx.recyclerview.widget.ItemTouchHelper) self).mGestureDetector = o0;
        return;
    }

    /** stopGestureDetection()V */
    public static void stopGestureDetection(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.recyclerview.widget.ItemTouchHelper) self).mItemTouchHelperGestureListener;
                    i1 = 0;
                    o1 = null;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    ((api.androidx.recyclerview.widget.ItemTouchHelper$ItemTouchHelperGestureListener) o0).doNotReactToLongPress();
                    ((api.androidx.recyclerview.widget.ItemTouchHelper) self).mItemTouchHelperGestureListener = o1;
                case 2:
                    o0 = ((api.androidx.recyclerview.widget.ItemTouchHelper) self).mGestureDetector;
                    if (o0 == null) { block = 4; continue; }
                case 3:
                    ((api.androidx.recyclerview.widget.ItemTouchHelper) self).mGestureDetector = o1;
                case 4:
                    return;
            }
        }
    }

    /** swipeIfNecessary(Landroidx/recyclerview/widget/RecyclerView$ViewHolder;)I */
    public static int swipeIfNecessary(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.androidx.recyclerview.widget.ItemTouchHelper) self).mActionState;
                    i1 = 2;
                    i2 = 0;
                    o2 = null;
                    if (i0 != i1) { block = 2; continue; }
                case 1:
                    return i2;
                case 2:
                    o0 = ((api.androidx.recyclerview.widget.ItemTouchHelper) self).mCallback;
                    o1 = ((api.androidx.recyclerview.widget.ItemTouchHelper) self).mRecyclerView;
                    i0 = ((api.androidx.recyclerview.widget.ItemTouchHelper$Callback) o0).getMovementFlags(o1, arg1);
                    o1 = ((api.androidx.recyclerview.widget.ItemTouchHelper) self).mCallback;
                    o3 = ((api.androidx.recyclerview.widget.ItemTouchHelper) self).mRecyclerView;
                    i3 = api.androidx.core.view.ViewCompat.getLayoutDirection(o3);
                    i1 = ((api.androidx.recyclerview.widget.ItemTouchHelper$Callback) o1).convertToAbsoluteDirection(i0, i3);
                    i3 = 65280;
                    i1 = i1 & i3;
                    i1 = i1 >> 8;
                    if (i1 != 0) { block = 4; continue; }
                case 3:
                    return i2;
                case 4:
                    i0 = i0 & i3;
                    i0 = i0 >> 8;
                    i3 = Float.floatToRawIntBits(((api.androidx.recyclerview.widget.ItemTouchHelper) self).mDx);
                    i3 = Float.floatToRawIntBits(api.java.lang.Math.abs(Float.intBitsToFloat(i3)));
                    i4 = Float.floatToRawIntBits(((api.androidx.recyclerview.widget.ItemTouchHelper) self).mDy);
                    i4 = Float.floatToRawIntBits(api.java.lang.Math.abs(Float.intBitsToFloat(i4)));
                    i3 = bridge.Runtime.cmpl(Float.intBitsToFloat(i3), Float.intBitsToFloat(i4));
                    if (i3 <= 0) { block = 11; continue; }
                case 5:
                    i3 = ((api.androidx.recyclerview.widget.ItemTouchHelper) self).checkHorizontalSwipe(arg1, i1);
                    if (i3 <= 0) { block = 9; continue; }
                case 6:
                    iA1 = i0 & i3;
                    if (iA1 != 0) { block = 8; continue; }
                case 7:
                    arg1 = ((api.androidx.recyclerview.widget.ItemTouchHelper) self).mRecyclerView;
                    iA1 = api.androidx.core.view.ViewCompat.getLayoutDirection(arg1);
                    iA1 = api.androidx.recyclerview.widget.ItemTouchHelper$Callback.convertToRelativeDirection(i3, iA1);
                    return iA1;
                case 8:
                    return i3;
                case 9:
                    iA1 = ((api.androidx.recyclerview.widget.ItemTouchHelper) self).checkVerticalSwipe(arg1, i1);
                    if (iA1 <= 0) { block = 17; continue; }
                case 10:
                    return iA1;
                case 11:
                    i3 = ((api.androidx.recyclerview.widget.ItemTouchHelper) self).checkVerticalSwipe(arg1, i1);
                    if (i3 <= 0) { block = 13; continue; }
                case 12:
                    return i3;
                case 13:
                    iA1 = ((api.androidx.recyclerview.widget.ItemTouchHelper) self).checkHorizontalSwipe(arg1, i1);
                    if (iA1 <= 0) { block = 17; continue; }
                case 14:
                    i0 = i0 & iA1;
                    if (i0 != 0) { block = 16; continue; }
                case 15:
                    o0 = ((api.androidx.recyclerview.widget.ItemTouchHelper) self).mRecyclerView;
                    i0 = api.androidx.core.view.ViewCompat.getLayoutDirection(o0);
                    iA1 = api.androidx.recyclerview.widget.ItemTouchHelper$Callback.convertToRelativeDirection(iA1, i0);
                case 16:
                    return iA1;
                case 17:
                    return i2;
            }
        }
    }

    /** attachToRecyclerView(Landroidx/recyclerview/widget/RecyclerView;)V */
    public static void attachToRecyclerView(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.recyclerview.widget.ItemTouchHelper) self).mRecyclerView;
                    if (o0 != arg1) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    if (o0 == null) { block = 4; continue; }
                case 3:
                    ((api.androidx.recyclerview.widget.ItemTouchHelper) self).destroyCallbacks();
                case 4:
                    ((api.androidx.recyclerview.widget.ItemTouchHelper) self).mRecyclerView = arg1;
                    if (arg1 == null) { block = 6; continue; }
                case 5:
                    arg1 = ((api.android.view.View) arg1).getResources();
                    i0 = api.androidx.recyclerview.R$dimen.item_touch_helper_swipe_escape_velocity;
                    i0 = Float.floatToRawIntBits(((api.android.content.res.Resources) arg1).getDimension(i0));
                    ((api.androidx.recyclerview.widget.ItemTouchHelper) self).mSwipeEscapeVelocity = Float.intBitsToFloat(i0);
                    i0 = api.androidx.recyclerview.R$dimen.item_touch_helper_swipe_escape_max_velocity;
                    iA1 = Float.floatToRawIntBits(((api.android.content.res.Resources) arg1).getDimension(i0));
                    ((api.androidx.recyclerview.widget.ItemTouchHelper) self).mMaxSwipeVelocity = Float.intBitsToFloat(iA1);
                    ((api.androidx.recyclerview.widget.ItemTouchHelper) self).setupCallbacks();
                case 6:
                    return;
            }
        }
    }

    /** checkSelectForSwipe(ILandroid/view/MotionEvent;I)V */
    public static void checkSelectForSwipe(Object self, int arg1, Object arg2, int arg3) throws Throwable {
        Object o0 = null, o2 = null, o3 = null, o5 = null, oA1 = null, oA3 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0, iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.recyclerview.widget.ItemTouchHelper) self).mSelected;
                    if (o0 != null) { block = 28; continue; }
                case 1:
                    i0 = 2;
                    if (arg1 != i0) { block = 28; continue; }
                case 2:
                    arg1 = ((api.androidx.recyclerview.widget.ItemTouchHelper) self).mActionState;
                    if (arg1 == i0) { block = 28; continue; }
                case 3:
                    oA1 = ((api.androidx.recyclerview.widget.ItemTouchHelper) self).mCallback;
                    arg1 = ((api.androidx.recyclerview.widget.ItemTouchHelper$Callback) oA1).isItemViewSwipeEnabled();
                    if (arg1 != 0) { block = 5; continue; }
                case 4:
                    block = 28; continue;
                case 5:
                    oA1 = ((api.androidx.recyclerview.widget.ItemTouchHelper) self).mRecyclerView;
                    arg1 = ((api.androidx.recyclerview.widget.RecyclerView) oA1).getScrollState();
                    i1 = 1;
                    if (arg1 != i1) { block = 7; continue; }
                case 6:
                    return;
                case 7:
                    oA1 = ((api.androidx.recyclerview.widget.ItemTouchHelper) self).findSwipedView(arg2);
                    if (oA1 != null) { block = 9; continue; }
                case 8:
                    return;
                case 9:
                    o2 = ((api.androidx.recyclerview.widget.ItemTouchHelper) self).mCallback;
                    o3 = ((api.androidx.recyclerview.widget.ItemTouchHelper) self).mRecyclerView;
                    i2 = ((api.androidx.recyclerview.widget.ItemTouchHelper$Callback) o2).getAbsoluteMovementFlags(o3, oA1);
                    i3 = 65280;
                    i2 = i2 & i3;
                    i2 = i2 >> 8;
                    if (i2 != 0) { block = 11; continue; }
                case 10:
                    return;
                case 11:
                    i3 = Float.floatToRawIntBits(((api.android.view.MotionEvent) arg2).getX(arg3));
                    arg3 = Float.floatToRawIntBits(((api.android.view.MotionEvent) arg2).getY(arg3));
                    i4 = Float.floatToRawIntBits(((api.androidx.recyclerview.widget.ItemTouchHelper) self).mInitialTouchX);
                    i3 = Float.floatToRawIntBits(Float.intBitsToFloat(i3) - Float.intBitsToFloat(i4));
                    i4 = Float.floatToRawIntBits(((api.androidx.recyclerview.widget.ItemTouchHelper) self).mInitialTouchY);
                    arg3 = Float.floatToRawIntBits(Float.intBitsToFloat(arg3) - Float.intBitsToFloat(i4));
                    i4 = Float.floatToRawIntBits(api.java.lang.Math.abs(Float.intBitsToFloat(i3)));
                    i5 = Float.floatToRawIntBits(api.java.lang.Math.abs(Float.intBitsToFloat(arg3)));
                    i6 = ((api.androidx.recyclerview.widget.ItemTouchHelper) self).mSlop;
                    i7 = Float.floatToRawIntBits((float) i6);
                    i7 = bridge.Runtime.cmpg(Float.intBitsToFloat(i4), Float.intBitsToFloat(i7));
                    if (i7 >= 0) { block = 14; continue; }
                case 12:
                    i6 = Float.floatToRawIntBits((float) i6);
                    i6 = bridge.Runtime.cmpg(Float.intBitsToFloat(i5), Float.intBitsToFloat(i6));
                    if (i6 >= 0) { block = 14; continue; }
                case 13:
                    return;
                case 14:
                    i4 = bridge.Runtime.cmpl(Float.intBitsToFloat(i4), Float.intBitsToFloat(i5));
                    i5 = 0;
                    o5 = null;
                    if (i4 <= 0) { block = 21; continue; }
                case 15:
                    arg3 = bridge.Runtime.cmpg(Float.intBitsToFloat(i3), Float.intBitsToFloat(i5));
                    if (arg3 >= 0) { block = 18; continue; }
                case 16:
                    arg3 = i2 & 4;
                    if (arg3 != 0) { block = 18; continue; }
                case 17:
                    return;
                case 18:
                    arg3 = bridge.Runtime.cmpl(Float.intBitsToFloat(i3), Float.intBitsToFloat(i5));
                    if (arg3 <= 0) { block = 27; continue; }
                case 19:
                    arg3 = i2 & 8;
                    if (arg3 != 0) { block = 27; continue; }
                case 20:
                    return;
                case 21:
                    i3 = bridge.Runtime.cmpg(Float.intBitsToFloat(arg3), Float.intBitsToFloat(i5));
                    if (i3 >= 0) { block = 24; continue; }
                case 22:
                    i3 = i2 & 1;
                    if (i3 != 0) { block = 24; continue; }
                case 23:
                    return;
                case 24:
                    arg3 = bridge.Runtime.cmpl(Float.intBitsToFloat(arg3), Float.intBitsToFloat(i5));
                    if (arg3 <= 0) { block = 27; continue; }
                case 25:
                    arg3 = i2 & 2;
                    if (arg3 != 0) { block = 27; continue; }
                case 26:
                    return;
                case 27:
                    ((api.androidx.recyclerview.widget.ItemTouchHelper) self).mDy = Float.intBitsToFloat(i5);
                    ((api.androidx.recyclerview.widget.ItemTouchHelper) self).mDx = Float.intBitsToFloat(i5);
                    arg3 = 0;
                    oA3 = null;
                    iA2 = ((api.android.view.MotionEvent) arg2).getPointerId(arg3);
                    ((api.androidx.recyclerview.widget.ItemTouchHelper) self).mActivePointerId = iA2;
                    ((api.androidx.recyclerview.widget.ItemTouchHelper) self).select(oA1, i1);
                case 28:
                    return;
            }
        }
    }

    /** endRecoverAnimation(Landroidx/recyclerview/widget/RecyclerView$ViewHolder;Z)V */
    public static void endRecoverAnimation(Object self, Object arg1, int arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.recyclerview.widget.ItemTouchHelper) self).mRecoverAnimations;
                    i0 = ((api.java.util.List) o0).size();
                    i0 = i0 + -1;
                case 1:
                    if (i0 < 0) { block = 7; continue; }
                case 2:
                    o1 = ((api.androidx.recyclerview.widget.ItemTouchHelper) self).mRecoverAnimations;
                    o1 = ((api.java.util.List) o1).get(i0);
                    o1 = bridge.Runtime.cast(o1, api.androidx.recyclerview.widget.ItemTouchHelper$RecoverAnimation.class);
                    o2 = ((api.androidx.recyclerview.widget.ItemTouchHelper$RecoverAnimation) o1).mViewHolder;
                    if (o2 != arg1) { block = 6; continue; }
                case 3:
                    iA1 = ((api.androidx.recyclerview.widget.ItemTouchHelper$RecoverAnimation) o1).mOverridden;
                    iA1 = iA1 | arg2;
                    ((api.androidx.recyclerview.widget.ItemTouchHelper$RecoverAnimation) o1).mOverridden = iA1;
                    iA1 = ((api.androidx.recyclerview.widget.ItemTouchHelper$RecoverAnimation) o1).mEnded;
                    if (iA1 != 0) { block = 5; continue; }
                case 4:
                    ((api.androidx.recyclerview.widget.ItemTouchHelper$RecoverAnimation) o1).cancel();
                case 5:
                    arg1 = ((api.androidx.recyclerview.widget.ItemTouchHelper) self).mRecoverAnimations;
                    ((api.java.util.List) arg1).remove(i0);
                    return;
                case 6:
                    i0 = i0 + -1;
                    block = 1; continue;
                case 7:
                    return;
            }
        }
    }

    /** findAnimation(Landroid/view/MotionEvent;)Landroidx/recyclerview/widget/ItemTouchHelper$RecoverAnimation; */
    public static Object findAnimation(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.recyclerview.widget.ItemTouchHelper) self).mRecoverAnimations;
                    i0 = ((api.java.util.List) o0).isEmpty();
                    i1 = 0;
                    o1 = null;
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    return o1;
                case 2:
                    arg1 = ((api.androidx.recyclerview.widget.ItemTouchHelper) self).findChildView(arg1);
                    o0 = ((api.androidx.recyclerview.widget.ItemTouchHelper) self).mRecoverAnimations;
                    i0 = ((api.java.util.List) o0).size();
                    i0 = i0 + -1;
                case 3:
                    if (i0 < 0) { block = 7; continue; }
                case 4:
                    o2 = ((api.androidx.recyclerview.widget.ItemTouchHelper) self).mRecoverAnimations;
                    o2 = ((api.java.util.List) o2).get(i0);
                    o2 = bridge.Runtime.cast(o2, api.androidx.recyclerview.widget.ItemTouchHelper$RecoverAnimation.class);
                    o3 = ((api.androidx.recyclerview.widget.ItemTouchHelper$RecoverAnimation) o2).mViewHolder;
                    o3 = ((api.androidx.recyclerview.widget.RecyclerView$ViewHolder) o3).itemView;
                    if (o3 != arg1) { block = 6; continue; }
                case 5:
                    return o2;
                case 6:
                    i0 = i0 + -1;
                    block = 3; continue;
                case 7:
                    return o1;
            }
        }
    }

    /** findChildView(Landroid/view/MotionEvent;)Landroid/view/View; */
    public static Object findChildView(Object self, Object arg1) throws Throwable {
        Object o1 = null, o2 = null, o3 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = Float.floatToRawIntBits(((api.android.view.MotionEvent) arg1).getX());
                    iA1 = Float.floatToRawIntBits(((api.android.view.MotionEvent) arg1).getY());
                    o1 = ((api.androidx.recyclerview.widget.ItemTouchHelper) self).mSelected;
                    if (o1 == null) { block = 3; continue; }
                case 1:
                    o1 = ((api.androidx.recyclerview.widget.RecyclerView$ViewHolder) o1).itemView;
                    i2 = Float.floatToRawIntBits(((api.androidx.recyclerview.widget.ItemTouchHelper) self).mSelectedStartX);
                    i3 = Float.floatToRawIntBits(((api.androidx.recyclerview.widget.ItemTouchHelper) self).mDx);
                    i2 = Float.floatToRawIntBits(Float.intBitsToFloat(i2) + Float.intBitsToFloat(i3));
                    i3 = Float.floatToRawIntBits(((api.androidx.recyclerview.widget.ItemTouchHelper) self).mSelectedStartY);
                    i4 = Float.floatToRawIntBits(((api.androidx.recyclerview.widget.ItemTouchHelper) self).mDy);
                    i3 = Float.floatToRawIntBits(Float.intBitsToFloat(i3) + Float.intBitsToFloat(i4));
                    i2 = api.androidx.recyclerview.widget.ItemTouchHelper.hitTest(o1, Float.intBitsToFloat(i0), Float.intBitsToFloat(iA1), Float.intBitsToFloat(i2), Float.intBitsToFloat(i3));
                    if (i2 == 0) { block = 3; continue; }
                case 2:
                    return o1;
                case 3:
                    o1 = ((api.androidx.recyclerview.widget.ItemTouchHelper) self).mRecoverAnimations;
                    i1 = ((api.java.util.List) o1).size();
                    i1 = i1 + -1;
                case 4:
                    if (i1 < 0) { block = 8; continue; }
                case 5:
                    o2 = ((api.androidx.recyclerview.widget.ItemTouchHelper) self).mRecoverAnimations;
                    o2 = ((api.java.util.List) o2).get(i1);
                    o2 = bridge.Runtime.cast(o2, api.androidx.recyclerview.widget.ItemTouchHelper$RecoverAnimation.class);
                    o3 = ((api.androidx.recyclerview.widget.ItemTouchHelper$RecoverAnimation) o2).mViewHolder;
                    o3 = ((api.androidx.recyclerview.widget.RecyclerView$ViewHolder) o3).itemView;
                    i4 = Float.floatToRawIntBits(((api.androidx.recyclerview.widget.ItemTouchHelper$RecoverAnimation) o2).mX);
                    i2 = Float.floatToRawIntBits(((api.androidx.recyclerview.widget.ItemTouchHelper$RecoverAnimation) o2).mY);
                    i2 = api.androidx.recyclerview.widget.ItemTouchHelper.hitTest(o3, Float.intBitsToFloat(i0), Float.intBitsToFloat(iA1), Float.intBitsToFloat(i4), Float.intBitsToFloat(i2));
                    if (i2 == 0) { block = 7; continue; }
                case 6:
                    return o3;
                case 7:
                    i1 = i1 + -1;
                    block = 4; continue;
                case 8:
                    o1 = ((api.androidx.recyclerview.widget.ItemTouchHelper) self).mRecyclerView;
                    arg1 = ((api.androidx.recyclerview.widget.RecyclerView) o1).findChildViewUnder(Float.intBitsToFloat(i0), Float.intBitsToFloat(iA1));
                    return arg1;
            }
        }
    }

    /** getItemOffsets(Landroid/graphics/Rect;Landroid/view/View;Landroidx/recyclerview/widget/RecyclerView;Landroidx/recyclerview/widget/RecyclerView$State;)V */
    public static void getItemOffsets(Object self, Object arg1, Object arg2, Object arg3, Object arg4) throws Throwable {
        ((api.android.graphics.Rect) arg1).setEmpty();
        return;
    }

    /** hasRunningRecoverAnim()Z */
    public static int hasRunningRecoverAnim(Object self) throws Throwable {
        Object o0 = null, o1 = null, o3 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.recyclerview.widget.ItemTouchHelper) self).mRecoverAnimations;
                    i0 = ((api.java.util.List) o0).size();
                    i1 = 0;
                    o1 = null;
                    i2 = i1;
                case 1:
                    if (i2 >= i0) { block = 5; continue; }
                case 2:
                    o3 = ((api.androidx.recyclerview.widget.ItemTouchHelper) self).mRecoverAnimations;
                    o3 = ((api.java.util.List) o3).get(i2);
                    o3 = bridge.Runtime.cast(o3, api.androidx.recyclerview.widget.ItemTouchHelper$RecoverAnimation.class);
                    i3 = ((api.androidx.recyclerview.widget.ItemTouchHelper$RecoverAnimation) o3).mEnded;
                    if (i3 != 0) { block = 4; continue; }
                case 3:
                    i0 = 1;
                    return i0;
                case 4:
                    i2 = i2 + 1;
                    block = 1; continue;
                case 5:
                    return i1;
            }
        }
    }

    /** moveIfNecessary(Landroidx/recyclerview/widget/RecyclerView$ViewHolder;)V */
    public static void moveIfNecessary(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o6 = null;
        int i0 = 0, i1 = 0, i2 = 0, i5 = 0, i7 = 0, i8 = 0, i9 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.recyclerview.widget.ItemTouchHelper) self).mRecyclerView;
                    i0 = ((api.android.view.View) o0).isLayoutRequested();
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    i0 = ((api.androidx.recyclerview.widget.ItemTouchHelper) self).mActionState;
                    i1 = 2;
                    if (i0 == i1) { block = 4; continue; }
                case 3:
                    return;
                case 4:
                    o0 = ((api.androidx.recyclerview.widget.ItemTouchHelper) self).mCallback;
                    i0 = Float.floatToRawIntBits(((api.androidx.recyclerview.widget.ItemTouchHelper$Callback) o0).getMoveThreshold(arg1));
                    i1 = Float.floatToRawIntBits(((api.androidx.recyclerview.widget.ItemTouchHelper) self).mSelectedStartX);
                    i2 = Float.floatToRawIntBits(((api.androidx.recyclerview.widget.ItemTouchHelper) self).mDx);
                    i1 = Float.floatToRawIntBits(Float.intBitsToFloat(i1) + Float.intBitsToFloat(i2));
                    i8 = (int) Float.intBitsToFloat(i1);
                    i1 = Float.floatToRawIntBits(((api.androidx.recyclerview.widget.ItemTouchHelper) self).mSelectedStartY);
                    i2 = Float.floatToRawIntBits(((api.androidx.recyclerview.widget.ItemTouchHelper) self).mDy);
                    i1 = Float.floatToRawIntBits(Float.intBitsToFloat(i1) + Float.intBitsToFloat(i2));
                    i9 = (int) Float.intBitsToFloat(i1);
                    o1 = ((api.androidx.recyclerview.widget.RecyclerView$ViewHolder) arg1).itemView;
                    i1 = ((api.android.view.View) o1).getTop();
                    i1 = i9 - i1;
                    i1 = api.java.lang.Math.abs(i1);
                    i1 = Float.floatToRawIntBits((float) i1);
                    o2 = ((api.androidx.recyclerview.widget.RecyclerView$ViewHolder) arg1).itemView;
                    i2 = ((api.android.view.View) o2).getHeight();
                    i2 = Float.floatToRawIntBits((float) i2);
                    i2 = Float.floatToRawIntBits(Float.intBitsToFloat(i2) * Float.intBitsToFloat(i0));
                    i1 = bridge.Runtime.cmpg(Float.intBitsToFloat(i1), Float.intBitsToFloat(i2));
                    if (i1 >= 0) { block = 7; continue; }
                case 5:
                    o1 = ((api.androidx.recyclerview.widget.RecyclerView$ViewHolder) arg1).itemView;
                    i1 = ((api.android.view.View) o1).getLeft();
                    i1 = i8 - i1;
                    i1 = api.java.lang.Math.abs(i1);
                    i1 = Float.floatToRawIntBits((float) i1);
                    o2 = ((api.androidx.recyclerview.widget.RecyclerView$ViewHolder) arg1).itemView;
                    i2 = ((api.android.view.View) o2).getWidth();
                    i2 = Float.floatToRawIntBits((float) i2);
                    i2 = Float.floatToRawIntBits(Float.intBitsToFloat(i2) * Float.intBitsToFloat(i0));
                    i0 = bridge.Runtime.cmpg(Float.intBitsToFloat(i1), Float.intBitsToFloat(i2));
                    if (i0 >= 0) { block = 7; continue; }
                case 6:
                    return;
                case 7:
                    o0 = ((api.androidx.recyclerview.widget.ItemTouchHelper) self).findSwapTargets(arg1);
                    i1 = ((api.java.util.List) o0).size();
                    if (i1 != 0) { block = 9; continue; }
                case 8:
                    return;
                case 9:
                    o1 = ((api.androidx.recyclerview.widget.ItemTouchHelper) self).mCallback;
                    o6 = ((api.androidx.recyclerview.widget.ItemTouchHelper$Callback) o1).chooseDropTarget(arg1, o0, i8, i9);
                    if (o6 != null) { block = 11; continue; }
                case 10:
                    arg1 = ((api.androidx.recyclerview.widget.ItemTouchHelper) self).mSwapTargets;
                    ((api.java.util.List) arg1).clear();
                    arg1 = ((api.androidx.recyclerview.widget.ItemTouchHelper) self).mDistances;
                    ((api.java.util.List) arg1).clear();
                    return;
                case 11:
                    i7 = ((api.androidx.recyclerview.widget.RecyclerView$ViewHolder) o6).getAdapterPosition();
                    i5 = ((api.androidx.recyclerview.widget.RecyclerView$ViewHolder) arg1).getAdapterPosition();
                    o0 = ((api.androidx.recyclerview.widget.ItemTouchHelper) self).mCallback;
                    o1 = ((api.androidx.recyclerview.widget.ItemTouchHelper) self).mRecyclerView;
                    i0 = ((api.androidx.recyclerview.widget.ItemTouchHelper$Callback) o0).onMove(o1, arg1, o6);
                    if (i0 == 0) { block = 13; continue; }
                case 12:
                    o2 = ((api.androidx.recyclerview.widget.ItemTouchHelper) self).mCallback;
                    o3 = ((api.androidx.recyclerview.widget.ItemTouchHelper) self).mRecyclerView;
                    o4 = arg1;
                    ((api.androidx.recyclerview.widget.ItemTouchHelper$Callback) o2).onMoved(o3, o4, i5, o6, i7, i8, i9);
                case 13:
                    return;
            }
        }
    }

    /** obtainVelocityTracker()V */
    public static void obtainVelocityTracker(Object self) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.recyclerview.widget.ItemTouchHelper) self).mVelocityTracker;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    ((api.android.view.VelocityTracker) o0).recycle();
                case 2:
                    o0 = api.android.view.VelocityTracker.obtain();
                    ((api.androidx.recyclerview.widget.ItemTouchHelper) self).mVelocityTracker = o0;
                    return;
            }
        }
    }

    /** onChildViewAttachedToWindow(Landroid/view/View;)V */
    public static void onChildViewAttachedToWindow(Object self, Object arg1) throws Throwable {
        return;
    }

    /** onChildViewDetachedFromWindow(Landroid/view/View;)V */
    public static void onChildViewDetachedFromWindow(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.androidx.recyclerview.widget.ItemTouchHelper) self).removeChildDrawingOrderCallbackIfNecessary(arg1);
                    o0 = ((api.androidx.recyclerview.widget.ItemTouchHelper) self).mRecyclerView;
                    arg1 = ((api.androidx.recyclerview.widget.RecyclerView) o0).getChildViewHolder(arg1);
                    if (arg1 != null) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    o0 = ((api.androidx.recyclerview.widget.ItemTouchHelper) self).mSelected;
                    i1 = 0;
                    o1 = null;
                    if (o0 == null) { block = 5; continue; }
                case 3:
                    if (arg1 != o0) { block = 5; continue; }
                case 4:
                    iA1 = 0;
                    arg1 = null;
                    ((api.androidx.recyclerview.widget.ItemTouchHelper) self).select(arg1, i1);
                    block = 7; continue;
                case 5:
                    ((api.androidx.recyclerview.widget.ItemTouchHelper) self).endRecoverAnimation(arg1, i1);
                    o0 = ((api.androidx.recyclerview.widget.ItemTouchHelper) self).mPendingCleanup;
                    o1 = ((api.androidx.recyclerview.widget.RecyclerView$ViewHolder) arg1).itemView;
                    i0 = ((api.java.util.List) o0).remove(o1);
                    if (i0 == 0) { block = 7; continue; }
                case 6:
                    o0 = ((api.androidx.recyclerview.widget.ItemTouchHelper) self).mCallback;
                    o1 = ((api.androidx.recyclerview.widget.ItemTouchHelper) self).mRecyclerView;
                    ((api.androidx.recyclerview.widget.ItemTouchHelper$Callback) o0).clearView(o1, arg1);
                case 7:
                    return;
            }
        }
    }

    /** onDraw(Landroid/graphics/Canvas;Landroidx/recyclerview/widget/RecyclerView;Landroidx/recyclerview/widget/RecyclerView$State;)V */
    public static void onDraw(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null;
        int i0 = 0, i1 = 0, i6 = 0, i7 = 0, i8 = 0, iA3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    iA3 = -1;
                    ((api.androidx.recyclerview.widget.ItemTouchHelper) self).mOverdrawChildPosition = iA3;
                    arg3 = ((api.androidx.recyclerview.widget.ItemTouchHelper) self).mSelected;
                    if (arg3 == null) { block = 2; continue; }
                case 1:
                    arg3 = ((api.androidx.recyclerview.widget.ItemTouchHelper) self).mTmpPosition;
                    ((api.androidx.recyclerview.widget.ItemTouchHelper) self).getSelectedDxDy(arg3);
                    arg3 = ((api.androidx.recyclerview.widget.ItemTouchHelper) self).mTmpPosition;
                    i0 = 0;
                    o0 = null;
                    i0 = Float.floatToRawIntBits(((float[]) arg3)[i0]);
                    i1 = 1;
                    iA3 = Float.floatToRawIntBits(((float[]) arg3)[i1]);
                    i8 = iA3;
                    i7 = i0;
                    block = 3; continue;
                case 2:
                    i0 = 0;
                    o0 = null;
                    i7 = i0;
                    i8 = i7;
                case 3:
                    o1 = ((api.androidx.recyclerview.widget.ItemTouchHelper) self).mCallback;
                    o4 = ((api.androidx.recyclerview.widget.ItemTouchHelper) self).mSelected;
                    o5 = ((api.androidx.recyclerview.widget.ItemTouchHelper) self).mRecoverAnimations;
                    i6 = ((api.androidx.recyclerview.widget.ItemTouchHelper) self).mActionState;
                    o2 = arg1;
                    o3 = arg2;
                    ((api.androidx.recyclerview.widget.ItemTouchHelper$Callback) o1).onDraw(o2, o3, o4, o5, i6, Float.intBitsToFloat(i7), Float.intBitsToFloat(i8));
                    return;
            }
        }
    }

    /** onDrawOver(Landroid/graphics/Canvas;Landroidx/recyclerview/widget/RecyclerView;Landroidx/recyclerview/widget/RecyclerView$State;)V */
    public static void onDrawOver(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null;
        int i0 = 0, i1 = 0, i6 = 0, i7 = 0, i8 = 0, iA3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg3 = ((api.androidx.recyclerview.widget.ItemTouchHelper) self).mSelected;
                    if (arg3 == null) { block = 2; continue; }
                case 1:
                    arg3 = ((api.androidx.recyclerview.widget.ItemTouchHelper) self).mTmpPosition;
                    ((api.androidx.recyclerview.widget.ItemTouchHelper) self).getSelectedDxDy(arg3);
                    arg3 = ((api.androidx.recyclerview.widget.ItemTouchHelper) self).mTmpPosition;
                    i0 = 0;
                    o0 = null;
                    i0 = Float.floatToRawIntBits(((float[]) arg3)[i0]);
                    i1 = 1;
                    iA3 = Float.floatToRawIntBits(((float[]) arg3)[i1]);
                    i8 = iA3;
                    i7 = i0;
                    block = 3; continue;
                case 2:
                    i0 = 0;
                    o0 = null;
                    i7 = i0;
                    i8 = i7;
                case 3:
                    o1 = ((api.androidx.recyclerview.widget.ItemTouchHelper) self).mCallback;
                    o4 = ((api.androidx.recyclerview.widget.ItemTouchHelper) self).mSelected;
                    o5 = ((api.androidx.recyclerview.widget.ItemTouchHelper) self).mRecoverAnimations;
                    i6 = ((api.androidx.recyclerview.widget.ItemTouchHelper) self).mActionState;
                    o2 = arg1;
                    o3 = arg2;
                    ((api.androidx.recyclerview.widget.ItemTouchHelper$Callback) o1).onDrawOver(o2, o3, o4, o5, i6, Float.intBitsToFloat(i7), Float.intBitsToFloat(i8));
                    return;
            }
        }
    }

    /** postDispatchSwipe(Landroidx/recyclerview/widget/ItemTouchHelper$RecoverAnimation;I)V */
    public static void postDispatchSwipe(Object self, Object arg1, int arg2) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.androidx.recyclerview.widget.ItemTouchHelper) self).mRecyclerView;
        o1 = api.androidx.recyclerview.widget.ItemTouchHelper$4.$allocate();
        ((api.androidx.recyclerview.widget.ItemTouchHelper$4) o1).$init(self, arg1, arg2);
        ((api.android.view.View) o0).post(o1);
        return;
    }

    /** removeChildDrawingOrderCallbackIfNecessary(Landroid/view/View;)V */
    public static void removeChildDrawingOrderCallbackIfNecessary(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.recyclerview.widget.ItemTouchHelper) self).mOverdrawChild;
                    if (arg1 != o0) { block = 3; continue; }
                case 1:
                    iA1 = 0;
                    arg1 = null;
                    ((api.androidx.recyclerview.widget.ItemTouchHelper) self).mOverdrawChild = arg1;
                    o0 = ((api.androidx.recyclerview.widget.ItemTouchHelper) self).mChildDrawingOrderCallback;
                    if (o0 == null) { block = 3; continue; }
                case 2:
                    o0 = ((api.androidx.recyclerview.widget.ItemTouchHelper) self).mRecyclerView;
                    ((api.androidx.recyclerview.widget.RecyclerView) o0).setChildDrawingOrderCallback(arg1);
                case 3:
                    return;
            }
        }
    }

    /** scrollIfNecessary()Z */
    public static int scrollIfNecessary(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o9 = null, o10 = null, o11 = null, o12 = null, o13 = null;
        int i1 = 0, i2 = 0, i7 = 0, i9 = 0, i10 = 0, i11 = 0, i12 = 0, i13 = 0, i14 = 0;
        long l3 = 0L, l5 = 0L, l7 = 0L, l14 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = self;
                    o1 = ((api.androidx.recyclerview.widget.ItemTouchHelper) o0).mSelected;
                    i2 = 0;
                    o2 = null;
                    l3 = -9223372036854775808L;
                    if (o1 != null) { block = 2; continue; }
                case 1:
                    ((api.androidx.recyclerview.widget.ItemTouchHelper) o0).mDragScrollStartTimeInMs = l3;
                    return i2;
                case 2:
                    l5 = api.java.lang.System.currentTimeMillis();
                    l7 = ((api.androidx.recyclerview.widget.ItemTouchHelper) o0).mDragScrollStartTimeInMs;
                    i1 = Long.compare(l7, l3);
                    if (i1 != 0) { block = 4; continue; }
                case 3:
                    l7 = 0L;
                    block = 5; continue;
                case 4:
                    l7 = l5 - l7;
                case 5:
                    o1 = ((api.androidx.recyclerview.widget.ItemTouchHelper) o0).mRecyclerView;
                    o1 = ((api.androidx.recyclerview.widget.RecyclerView) o1).getLayoutManager();
                    o9 = ((api.androidx.recyclerview.widget.ItemTouchHelper) o0).mTmpRect;
                    if (o9 != null) { block = 7; continue; }
                case 6:
                    o9 = api.android.graphics.Rect.$allocate();
                    ((api.android.graphics.Rect) o9).$init();
                    ((api.androidx.recyclerview.widget.ItemTouchHelper) o0).mTmpRect = o9;
                case 7:
                    o9 = ((api.androidx.recyclerview.widget.ItemTouchHelper) o0).mSelected;
                    o9 = ((api.androidx.recyclerview.widget.RecyclerView$ViewHolder) o9).itemView;
                    o10 = ((api.androidx.recyclerview.widget.ItemTouchHelper) o0).mTmpRect;
                    ((api.androidx.recyclerview.widget.RecyclerView$LayoutManager) o1).calculateItemDecorationsForChild(o9, o10);
                    i9 = ((api.androidx.recyclerview.widget.RecyclerView$LayoutManager) o1).canScrollHorizontally();
                    i10 = 0;
                    o10 = null;
                    if (i9 == 0) { block = 14; continue; }
                case 8:
                    i9 = Float.floatToRawIntBits(((api.androidx.recyclerview.widget.ItemTouchHelper) o0).mSelectedStartX);
                    i11 = Float.floatToRawIntBits(((api.androidx.recyclerview.widget.ItemTouchHelper) o0).mDx);
                    i9 = Float.floatToRawIntBits(Float.intBitsToFloat(i9) + Float.intBitsToFloat(i11));
                    i9 = (int) Float.intBitsToFloat(i9);
                    o11 = ((api.androidx.recyclerview.widget.ItemTouchHelper) o0).mTmpRect;
                    i11 = ((api.android.graphics.Rect) o11).left;
                    i11 = i9 - i11;
                    o12 = ((api.androidx.recyclerview.widget.ItemTouchHelper) o0).mRecyclerView;
                    i12 = ((api.android.view.View) o12).getPaddingLeft();
                    i11 = i11 - i12;
                    i12 = Float.floatToRawIntBits(((api.androidx.recyclerview.widget.ItemTouchHelper) o0).mDx);
                    i13 = bridge.Runtime.cmpg(Float.intBitsToFloat(i12), Float.intBitsToFloat(i10));
                    if (i13 >= 0) { block = 11; continue; }
                case 9:
                    if (i11 >= 0) { block = 11; continue; }
                case 10:
                    i12 = i11;
                    block = 15; continue;
                case 11:
                    i11 = bridge.Runtime.cmpl(Float.intBitsToFloat(i12), Float.intBitsToFloat(i10));
                    if (i11 <= 0) { block = 14; continue; }
                case 12:
                    o11 = ((api.androidx.recyclerview.widget.ItemTouchHelper) o0).mSelected;
                    o11 = ((api.androidx.recyclerview.widget.RecyclerView$ViewHolder) o11).itemView;
                    i11 = ((api.android.view.View) o11).getWidth();
                    i9 = i9 + i11;
                    o11 = ((api.androidx.recyclerview.widget.ItemTouchHelper) o0).mTmpRect;
                    i11 = ((api.android.graphics.Rect) o11).right;
                    i9 = i9 + i11;
                    o11 = ((api.androidx.recyclerview.widget.ItemTouchHelper) o0).mRecyclerView;
                    i11 = ((api.android.view.View) o11).getWidth();
                    o12 = ((api.androidx.recyclerview.widget.ItemTouchHelper) o0).mRecyclerView;
                    i12 = ((api.android.view.View) o12).getPaddingRight();
                    i11 = i11 - i12;
                    i9 = i9 - i11;
                    if (i9 <= 0) { block = 14; continue; }
                case 13:
                    i12 = i9;
                    block = 15; continue;
                case 14:
                    i12 = i2;
                case 15:
                    i1 = ((api.androidx.recyclerview.widget.RecyclerView$LayoutManager) o1).canScrollVertically();
                    if (i1 == 0) { block = 22; continue; }
                case 16:
                    i1 = Float.floatToRawIntBits(((api.androidx.recyclerview.widget.ItemTouchHelper) o0).mSelectedStartY);
                    i9 = Float.floatToRawIntBits(((api.androidx.recyclerview.widget.ItemTouchHelper) o0).mDy);
                    i1 = Float.floatToRawIntBits(Float.intBitsToFloat(i1) + Float.intBitsToFloat(i9));
                    i1 = (int) Float.intBitsToFloat(i1);
                    o9 = ((api.androidx.recyclerview.widget.ItemTouchHelper) o0).mTmpRect;
                    i9 = ((api.android.graphics.Rect) o9).top;
                    i9 = i1 - i9;
                    o11 = ((api.androidx.recyclerview.widget.ItemTouchHelper) o0).mRecyclerView;
                    i11 = ((api.android.view.View) o11).getPaddingTop();
                    i9 = i9 - i11;
                    i11 = Float.floatToRawIntBits(((api.androidx.recyclerview.widget.ItemTouchHelper) o0).mDy);
                    i13 = bridge.Runtime.cmpg(Float.intBitsToFloat(i11), Float.intBitsToFloat(i10));
                    if (i13 >= 0) { block = 19; continue; }
                case 17:
                    if (i9 >= 0) { block = 19; continue; }
                case 18:
                    i1 = i9;
                    block = 23; continue;
                case 19:
                    i9 = bridge.Runtime.cmpl(Float.intBitsToFloat(i11), Float.intBitsToFloat(i10));
                    if (i9 <= 0) { block = 22; continue; }
                case 20:
                    o9 = ((api.androidx.recyclerview.widget.ItemTouchHelper) o0).mSelected;
                    o9 = ((api.androidx.recyclerview.widget.RecyclerView$ViewHolder) o9).itemView;
                    i9 = ((api.android.view.View) o9).getHeight();
                    i1 = i1 + i9;
                    o9 = ((api.androidx.recyclerview.widget.ItemTouchHelper) o0).mTmpRect;
                    i9 = ((api.android.graphics.Rect) o9).bottom;
                    i1 = i1 + i9;
                    o9 = ((api.androidx.recyclerview.widget.ItemTouchHelper) o0).mRecyclerView;
                    i9 = ((api.android.view.View) o9).getHeight();
                    o10 = ((api.androidx.recyclerview.widget.ItemTouchHelper) o0).mRecyclerView;
                    i10 = ((api.android.view.View) o10).getPaddingBottom();
                    i9 = i9 - i10;
                    i1 = i1 - i9;
                    if (i1 <= 0) { block = 22; continue; }
                case 21:
                    block = 23; continue;
                case 22:
                    i1 = i2;
                case 23:
                    if (i12 == 0) { block = 25; continue; }
                case 24:
                    o9 = ((api.androidx.recyclerview.widget.ItemTouchHelper) o0).mCallback;
                    o10 = ((api.androidx.recyclerview.widget.ItemTouchHelper) o0).mRecyclerView;
                    o11 = ((api.androidx.recyclerview.widget.ItemTouchHelper) o0).mSelected;
                    o11 = ((api.androidx.recyclerview.widget.RecyclerView$ViewHolder) o11).itemView;
                    i11 = ((api.android.view.View) o11).getWidth();
                    o13 = ((api.androidx.recyclerview.widget.ItemTouchHelper) o0).mRecyclerView;
                    i13 = ((api.android.view.View) o13).getWidth();
                    l14 = l7;
                    i12 = ((api.androidx.recyclerview.widget.ItemTouchHelper$Callback) o9).interpolateOutOfBoundsScroll(o10, i11, i12, i13, l14);
                case 25:
                    i14 = i12;
                    if (i1 == 0) { block = 27; continue; }
                case 26:
                    o9 = ((api.androidx.recyclerview.widget.ItemTouchHelper) o0).mCallback;
                    o10 = ((api.androidx.recyclerview.widget.ItemTouchHelper) o0).mRecyclerView;
                    o11 = ((api.androidx.recyclerview.widget.ItemTouchHelper) o0).mSelected;
                    o11 = ((api.androidx.recyclerview.widget.RecyclerView$ViewHolder) o11).itemView;
                    i11 = ((api.android.view.View) o11).getHeight();
                    o12 = ((api.androidx.recyclerview.widget.ItemTouchHelper) o0).mRecyclerView;
                    i13 = ((api.android.view.View) o12).getHeight();
                    i12 = i1;
                    i1 = i14;
                    l14 = l7;
                    i7 = ((api.androidx.recyclerview.widget.ItemTouchHelper$Callback) o9).interpolateOutOfBoundsScroll(o10, i11, i12, i13, l14);
                    i12 = i1;
                    i1 = i7;
                    block = 28; continue;
                case 27:
                    i12 = i14;
                case 28:
                    if (i12 != 0) { block = 32; continue; }
                case 29:
                    if (i1 == 0) { block = 31; continue; }
                case 30:
                    block = 32; continue;
                case 31:
                    ((api.androidx.recyclerview.widget.ItemTouchHelper) o0).mDragScrollStartTimeInMs = l3;
                    return i2;
                case 32:
                    l7 = ((api.androidx.recyclerview.widget.ItemTouchHelper) o0).mDragScrollStartTimeInMs;
                    i2 = Long.compare(l7, l3);
                    if (i2 != 0) { block = 34; continue; }
                case 33:
                    ((api.androidx.recyclerview.widget.ItemTouchHelper) o0).mDragScrollStartTimeInMs = l5;
                case 34:
                    o2 = ((api.androidx.recyclerview.widget.ItemTouchHelper) o0).mRecyclerView;
                    ((api.androidx.recyclerview.widget.RecyclerView) o2).scrollBy(i12, i1);
                    i1 = 1;
                    return i1;
            }
        }
    }

    /** select(Landroidx/recyclerview/widget/RecyclerView$ViewHolder;I)V */
    public static void select(Object self, Object arg1, int arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o5 = null, o8 = null, o9 = null, o10 = null, o11 = null, o12 = null, o14 = null, o22 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0, i8 = 0, i9 = 0, i10 = 0, i13 = 0, i14 = 0, i15 = 0, i16 = 0, i17 = 0, i18 = 0, i19 = 0, i20 = 0, i21 = 0;
        long l0 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o11 = self;
                    o12 = arg1;
                    i13 = arg2;
                    o0 = ((api.androidx.recyclerview.widget.ItemTouchHelper) o11).mSelected;
                    if (o12 != o0) { block = 3; continue; }
                case 1:
                    i0 = ((api.androidx.recyclerview.widget.ItemTouchHelper) o11).mActionState;
                    if (i13 != i0) { block = 3; continue; }
                case 2:
                    return;
                case 3:
                    l0 = -9223372036854775808L;
                    ((api.androidx.recyclerview.widget.ItemTouchHelper) o11).mDragScrollStartTimeInMs = l0;
                    i4 = ((api.androidx.recyclerview.widget.ItemTouchHelper) o11).mActionState;
                    i14 = 1;
                    ((api.androidx.recyclerview.widget.ItemTouchHelper) o11).endRecoverAnimation(o12, i14);
                    ((api.androidx.recyclerview.widget.ItemTouchHelper) o11).mActionState = i13;
                    i15 = 2;
                    if (i13 != i15) { block = 7; continue; }
                case 4:
                    if (o12 == null) { block = 6; continue; }
                case 5:
                    o0 = ((api.androidx.recyclerview.widget.RecyclerView$ViewHolder) o12).itemView;
                    ((api.androidx.recyclerview.widget.ItemTouchHelper) o11).mOverdrawChild = o0;
                    ((api.androidx.recyclerview.widget.ItemTouchHelper) self).addChildDrawingOrderCallback();
                    block = 7; continue;
                case 6:
                    o0 = api.java.lang.IllegalArgumentException.$allocate();
                    o1 = "Must pass a ViewHolder when dragging";
                    ((api.java.lang.IllegalArgumentException) o0).$init(o1);
                    throw (Throwable) o0;
                case 7:
                    i0 = i13 * 8;
                    i10 = 8;
                    i0 = i0 + i10;
                    i0 = i14 << i0;
                    i16 = i0 + -1;
                    o9 = ((api.androidx.recyclerview.widget.ItemTouchHelper) o11).mSelected;
                    i8 = 0;
                    o8 = null;
                    if (o9 == null) { block = 29; continue; }
                case 8:
                    o0 = ((api.androidx.recyclerview.widget.RecyclerView$ViewHolder) o9).itemView;
                    o0 = ((api.android.view.View) o0).getParent();
                    if (o0 == null) { block = 27; continue; }
                case 9:
                    if (i4 != i15) { block = 11; continue; }
                case 10:
                    i7 = i8;
                    block = 12; continue;
                case 11:
                    i0 = ((api.androidx.recyclerview.widget.ItemTouchHelper) o11).swipeIfNecessary(o9);
                    i7 = i0;
                case 12:
                    ((api.androidx.recyclerview.widget.ItemTouchHelper) self).releaseVelocityTracker();
                    i0 = 4;
                    i1 = 0;
                    o1 = null;
                    if (i7 == i14) { block = 20; continue; }
                case 13:
                    if (i7 == i15) { block = 20; continue; }
                case 14:
                    if (i7 == i0) { block = 19; continue; }
                case 15:
                    if (i7 == i10) { block = 19; continue; }
                case 16:
                    i2 = 16;
                    if (i7 == i2) { block = 19; continue; }
                case 17:
                    i2 = 32;
                    if (i7 == i2) { block = 19; continue; }
                case 18:
                    i17 = i1;
                    i18 = i17;
                    block = 21; continue;
                case 19:
                    i2 = Float.floatToRawIntBits(((api.androidx.recyclerview.widget.ItemTouchHelper) o11).mDx);
                    i2 = Float.floatToRawIntBits(api.java.lang.Math.signum(Float.intBitsToFloat(i2)));
                    o3 = ((api.androidx.recyclerview.widget.ItemTouchHelper) o11).mRecyclerView;
                    i3 = ((api.android.view.View) o3).getWidth();
                    i3 = Float.floatToRawIntBits((float) i3);
                    i2 = Float.floatToRawIntBits(Float.intBitsToFloat(i2) * Float.intBitsToFloat(i3));
                    i18 = i1;
                    i17 = i2;
                    block = 21; continue;
                case 20:
                    i2 = Float.floatToRawIntBits(((api.androidx.recyclerview.widget.ItemTouchHelper) o11).mDy);
                    i2 = Float.floatToRawIntBits(api.java.lang.Math.signum(Float.intBitsToFloat(i2)));
                    o3 = ((api.androidx.recyclerview.widget.ItemTouchHelper) o11).mRecyclerView;
                    i3 = ((api.android.view.View) o3).getHeight();
                    i3 = Float.floatToRawIntBits((float) i3);
                    i2 = Float.floatToRawIntBits(Float.intBitsToFloat(i2) * Float.intBitsToFloat(i3));
                    i17 = i1;
                    i18 = i2;
                case 21:
                    if (i4 != i15) { block = 23; continue; }
                case 22:
                    i6 = i10;
                    block = 26; continue;
                case 23:
                    if (i7 <= 0) { block = 25; continue; }
                case 24:
                    i6 = i15;
                    block = 26; continue;
                case 25:
                    i6 = i0;
                case 26:
                    o0 = ((api.androidx.recyclerview.widget.ItemTouchHelper) o11).mTmpPosition;
                    ((api.androidx.recyclerview.widget.ItemTouchHelper) o11).getSelectedDxDy(o0);
                    o0 = ((api.androidx.recyclerview.widget.ItemTouchHelper) o11).mTmpPosition;
                    i19 = Float.floatToRawIntBits(((float[]) o0)[i8]);
                    i20 = Float.floatToRawIntBits(((float[]) o0)[i14]);
                    o5 = api.androidx.recyclerview.widget.ItemTouchHelper$3.$allocate();
                    o0 = o5;
                    o1 = self;
                    o2 = o9;
                    i3 = i6;
                    o14 = o5;
                    i5 = i19;
                    i15 = i6;
                    i6 = i20;
                    i21 = i7;
                    i7 = i17;
                    i8 = i18;
                    o22 = o9;
                    i9 = i21;
                    i21 = i10;
                    o10 = o22;
                    ((api.androidx.recyclerview.widget.ItemTouchHelper$3) o0).$init(o1, o2, i3, i4, Float.intBitsToFloat(i5), Float.intBitsToFloat(i6), Float.intBitsToFloat(i7), Float.intBitsToFloat(i8), i9, o10);
                    o0 = ((api.androidx.recyclerview.widget.ItemTouchHelper) o11).mCallback;
                    o1 = ((api.androidx.recyclerview.widget.ItemTouchHelper) o11).mRecyclerView;
                    i2 = Float.floatToRawIntBits(Float.intBitsToFloat(i17) - Float.intBitsToFloat(i19));
                    i3 = Float.floatToRawIntBits(Float.intBitsToFloat(i18) - Float.intBitsToFloat(i20));
                    l0 = ((api.androidx.recyclerview.widget.ItemTouchHelper$Callback) o0).getAnimationDuration(o1, i15, Float.intBitsToFloat(i2), Float.intBitsToFloat(i3));
                    ((api.androidx.recyclerview.widget.ItemTouchHelper$RecoverAnimation) o14).setDuration(l0);
                    o0 = ((api.androidx.recyclerview.widget.ItemTouchHelper) o11).mRecoverAnimations;
                    ((api.java.util.List) o0).add(o14);
                    ((api.androidx.recyclerview.widget.ItemTouchHelper$RecoverAnimation) o14).start();
                    i8 = 1;
                    block = 28; continue;
                case 27:
                    o0 = o9;
                    i21 = i10;
                    o1 = ((api.androidx.recyclerview.widget.RecyclerView$ViewHolder) o0).itemView;
                    ((api.androidx.recyclerview.widget.ItemTouchHelper) o11).removeChildDrawingOrderCallbackIfNecessary(o1);
                    o1 = ((api.androidx.recyclerview.widget.ItemTouchHelper) o11).mCallback;
                    o2 = ((api.androidx.recyclerview.widget.ItemTouchHelper) o11).mRecyclerView;
                    ((api.androidx.recyclerview.widget.ItemTouchHelper$Callback) o1).clearView(o2, o0);
                    i8 = 0;
                    o8 = null;
                case 28:
                    i0 = 0;
                    o0 = null;
                    ((api.androidx.recyclerview.widget.ItemTouchHelper) o11).mSelected = o0;
                    block = 30; continue;
                case 29:
                    i21 = i10;
                    i8 = 0;
                    o8 = null;
                case 30:
                    if (o12 == null) { block = 33; continue; }
                case 31:
                    o0 = ((api.androidx.recyclerview.widget.ItemTouchHelper) o11).mCallback;
                    o1 = ((api.androidx.recyclerview.widget.ItemTouchHelper) o11).mRecyclerView;
                    i0 = ((api.androidx.recyclerview.widget.ItemTouchHelper$Callback) o0).getAbsoluteMovementFlags(o1, o12);
                    i0 = i0 & i16;
                    i1 = ((api.androidx.recyclerview.widget.ItemTouchHelper) o11).mActionState;
                    i1 = i1 * 8;
                    i0 = i0 >> i1;
                    ((api.androidx.recyclerview.widget.ItemTouchHelper) o11).mSelectedFlags = i0;
                    o0 = ((api.androidx.recyclerview.widget.RecyclerView$ViewHolder) o12).itemView;
                    i0 = ((api.android.view.View) o0).getLeft();
                    i0 = Float.floatToRawIntBits((float) i0);
                    ((api.androidx.recyclerview.widget.ItemTouchHelper) o11).mSelectedStartX = Float.intBitsToFloat(i0);
                    o0 = ((api.androidx.recyclerview.widget.RecyclerView$ViewHolder) o12).itemView;
                    i0 = ((api.android.view.View) o0).getTop();
                    i0 = Float.floatToRawIntBits((float) i0);
                    ((api.androidx.recyclerview.widget.ItemTouchHelper) o11).mSelectedStartY = Float.intBitsToFloat(i0);
                    ((api.androidx.recyclerview.widget.ItemTouchHelper) o11).mSelected = o12;
                    i0 = 2;
                    if (i13 != i0) { block = 33; continue; }
                case 32:
                    o0 = ((api.androidx.recyclerview.widget.RecyclerView$ViewHolder) o12).itemView;
                    i1 = 0;
                    o1 = null;
                    ((api.android.view.View) o0).performHapticFeedback(i1);
                    block = 34; continue;
                case 33:
                    i1 = 0;
                    o1 = null;
                case 34:
                    o0 = ((api.androidx.recyclerview.widget.ItemTouchHelper) o11).mRecyclerView;
                    o0 = ((api.android.view.View) o0).getParent();
                    if (o0 == null) { block = 39; continue; }
                case 35:
                    o2 = ((api.androidx.recyclerview.widget.ItemTouchHelper) o11).mSelected;
                    if (o2 == null) { block = 37; continue; }
                case 36:
                    i14 = 1;
                    block = 38; continue;
                case 37:
                    i14 = i1;
                case 38:
                    ((api.android.view.ViewParent) o0).requestDisallowInterceptTouchEvent(i14);
                case 39:
                    if (i8 != 0) { block = 41; continue; }
                case 40:
                    o0 = ((api.androidx.recyclerview.widget.ItemTouchHelper) o11).mRecyclerView;
                    o0 = ((api.androidx.recyclerview.widget.RecyclerView) o0).getLayoutManager();
                    ((api.androidx.recyclerview.widget.RecyclerView$LayoutManager) o0).requestSimpleAnimationsInNextLayout();
                case 41:
                    o0 = ((api.androidx.recyclerview.widget.ItemTouchHelper) o11).mCallback;
                    o1 = ((api.androidx.recyclerview.widget.ItemTouchHelper) o11).mSelected;
                    i2 = ((api.androidx.recyclerview.widget.ItemTouchHelper) o11).mActionState;
                    ((api.androidx.recyclerview.widget.ItemTouchHelper$Callback) o0).onSelectedChanged(o1, i2);
                    o0 = ((api.androidx.recyclerview.widget.ItemTouchHelper) o11).mRecyclerView;
                    ((api.android.view.View) o0).invalidate();
                    return;
            }
        }
    }

    /** startDrag(Landroidx/recyclerview/widget/RecyclerView$ViewHolder;)V */
    public static void startDrag(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.recyclerview.widget.ItemTouchHelper) self).mCallback;
                    o1 = ((api.androidx.recyclerview.widget.ItemTouchHelper) self).mRecyclerView;
                    i0 = ((api.androidx.recyclerview.widget.ItemTouchHelper$Callback) o0).hasDragFlag(o1, arg1);
                    o1 = "ItemTouchHelper";
                    if (i0 != 0) { block = 2; continue; }
                case 1:
                    arg1 = "Start drag has been called but dragging is not enabled";
                    api.io.sentry.android.core.SentryLogcatAdapter.d(o1, arg1);
                    return;
                case 2:
                    o0 = ((api.androidx.recyclerview.widget.RecyclerView$ViewHolder) arg1).itemView;
                    o0 = ((api.android.view.View) o0).getParent();
                    o2 = ((api.androidx.recyclerview.widget.ItemTouchHelper) self).mRecyclerView;
                    if (o0 == o2) { block = 4; continue; }
                case 3:
                    arg1 = "Start drag has been called with a view holder which is not a child of the RecyclerView which is controlled by this ItemTouchHelper.";
                    api.io.sentry.android.core.SentryLogcatAdapter.d(o1, arg1);
                    return;
                case 4:
                    ((api.androidx.recyclerview.widget.ItemTouchHelper) self).obtainVelocityTracker();
                    i0 = 0;
                    o0 = null;
                    ((api.androidx.recyclerview.widget.ItemTouchHelper) self).mDy = Float.intBitsToFloat(i0);
                    ((api.androidx.recyclerview.widget.ItemTouchHelper) self).mDx = Float.intBitsToFloat(i0);
                    i0 = 2;
                    ((api.androidx.recyclerview.widget.ItemTouchHelper) self).select(arg1, i0);
                    return;
            }
        }
    }

    /** startSwipe(Landroidx/recyclerview/widget/RecyclerView$ViewHolder;)V */
    public static void startSwipe(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.recyclerview.widget.ItemTouchHelper) self).mCallback;
                    o1 = ((api.androidx.recyclerview.widget.ItemTouchHelper) self).mRecyclerView;
                    i0 = ((api.androidx.recyclerview.widget.ItemTouchHelper$Callback) o0).hasSwipeFlag(o1, arg1);
                    o1 = "ItemTouchHelper";
                    if (i0 != 0) { block = 2; continue; }
                case 1:
                    arg1 = "Start swipe has been called but swiping is not enabled";
                    api.io.sentry.android.core.SentryLogcatAdapter.d(o1, arg1);
                    return;
                case 2:
                    o0 = ((api.androidx.recyclerview.widget.RecyclerView$ViewHolder) arg1).itemView;
                    o0 = ((api.android.view.View) o0).getParent();
                    o2 = ((api.androidx.recyclerview.widget.ItemTouchHelper) self).mRecyclerView;
                    if (o0 == o2) { block = 4; continue; }
                case 3:
                    arg1 = "Start swipe has been called with a view holder which is not a child of the RecyclerView controlled by this ItemTouchHelper.";
                    api.io.sentry.android.core.SentryLogcatAdapter.d(o1, arg1);
                    return;
                case 4:
                    ((api.androidx.recyclerview.widget.ItemTouchHelper) self).obtainVelocityTracker();
                    i0 = 0;
                    o0 = null;
                    ((api.androidx.recyclerview.widget.ItemTouchHelper) self).mDy = Float.intBitsToFloat(i0);
                    ((api.androidx.recyclerview.widget.ItemTouchHelper) self).mDx = Float.intBitsToFloat(i0);
                    i0 = 1;
                    ((api.androidx.recyclerview.widget.ItemTouchHelper) self).select(arg1, i0);
                    return;
            }
        }
    }

    /** updateDxDy(Landroid/view/MotionEvent;II)V */
    public static void updateDxDy(Object self, Object arg1, int arg2, int arg3) throws Throwable {
        Object oA3 = null;
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = Float.floatToRawIntBits(((api.android.view.MotionEvent) arg1).getX(arg3));
                    iA1 = Float.floatToRawIntBits(((api.android.view.MotionEvent) arg1).getY(arg3));
                    arg3 = Float.floatToRawIntBits(((api.androidx.recyclerview.widget.ItemTouchHelper) self).mInitialTouchX);
                    i0 = Float.floatToRawIntBits(Float.intBitsToFloat(i0) - Float.intBitsToFloat(arg3));
                    ((api.androidx.recyclerview.widget.ItemTouchHelper) self).mDx = Float.intBitsToFloat(i0);
                    arg3 = Float.floatToRawIntBits(((api.androidx.recyclerview.widget.ItemTouchHelper) self).mInitialTouchY);
                    iA1 = Float.floatToRawIntBits(Float.intBitsToFloat(iA1) - Float.intBitsToFloat(arg3));
                    ((api.androidx.recyclerview.widget.ItemTouchHelper) self).mDy = Float.intBitsToFloat(iA1);
                    iA1 = arg2 & 4;
                    arg3 = 0;
                    oA3 = null;
                    if (iA1 != 0) { block = 2; continue; }
                case 1:
                    iA1 = Float.floatToRawIntBits(api.java.lang.Math.max(Float.intBitsToFloat(arg3), Float.intBitsToFloat(i0)));
                    ((api.androidx.recyclerview.widget.ItemTouchHelper) self).mDx = Float.intBitsToFloat(iA1);
                case 2:
                    iA1 = arg2 & 8;
                    if (iA1 != 0) { block = 4; continue; }
                case 3:
                    iA1 = Float.floatToRawIntBits(((api.androidx.recyclerview.widget.ItemTouchHelper) self).mDx);
                    iA1 = Float.floatToRawIntBits(api.java.lang.Math.min(Float.intBitsToFloat(arg3), Float.intBitsToFloat(iA1)));
                    ((api.androidx.recyclerview.widget.ItemTouchHelper) self).mDx = Float.intBitsToFloat(iA1);
                case 4:
                    iA1 = arg2 & 1;
                    if (iA1 != 0) { block = 6; continue; }
                case 5:
                    iA1 = Float.floatToRawIntBits(((api.androidx.recyclerview.widget.ItemTouchHelper) self).mDy);
                    iA1 = Float.floatToRawIntBits(api.java.lang.Math.max(Float.intBitsToFloat(arg3), Float.intBitsToFloat(iA1)));
                    ((api.androidx.recyclerview.widget.ItemTouchHelper) self).mDy = Float.intBitsToFloat(iA1);
                case 6:
                    iA1 = arg2 & 2;
                    if (iA1 != 0) { block = 8; continue; }
                case 7:
                    iA1 = Float.floatToRawIntBits(((api.androidx.recyclerview.widget.ItemTouchHelper) self).mDy);
                    iA1 = Float.floatToRawIntBits(api.java.lang.Math.min(Float.intBitsToFloat(arg3), Float.intBitsToFloat(iA1)));
                    ((api.androidx.recyclerview.widget.ItemTouchHelper) self).mDy = Float.intBitsToFloat(iA1);
                case 8:
                    return;
            }
        }
    }
}
