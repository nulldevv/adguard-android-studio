package lowered.androidx.recyclerview.widget;

/** FastScroller.java (androidx.recyclerview.widget.FastScroller) */
public final class FastScroller {
    public static final int ANIMATION_STATE_FADING_IN = 1;
    public static final int ANIMATION_STATE_FADING_OUT = 3;
    public static final int ANIMATION_STATE_IN = 2;
    public static final int ANIMATION_STATE_OUT = 0;
    public static final int DRAG_NONE = 0;
    public static final int DRAG_X = 1;
    public static final int DRAG_Y = 2;
    /** [I */
    public static int[] EMPTY_STATE_SET;
    public static final int HIDE_DELAY_AFTER_DRAGGING_MS = 1200;
    public static final int HIDE_DELAY_AFTER_VISIBLE_MS = 1500;
    public static final int HIDE_DURATION_MS = 500;
    /** [I */
    public static int[] PRESSED_STATE_SET;
    public static final int SCROLLBAR_FULL_OPAQUE = 255;
    public static final int SHOW_DURATION_MS = 500;
    public static final int STATE_DRAGGING = 2;
    public static final int STATE_HIDDEN = 0;
    public static final int STATE_VISIBLE = 1;
    public int mAnimationState;
    public int mDragState;
    /** Ljava/lang/Runnable; */
    public Object mHideRunnable;
    public float mHorizontalDragX;
    /** [I */
    public int[] mHorizontalRange;
    public int mHorizontalThumbCenterX;
    /** Landroid/graphics/drawable/StateListDrawable; */
    public Object mHorizontalThumbDrawable;
    public int mHorizontalThumbHeight;
    public int mHorizontalThumbWidth;
    /** Landroid/graphics/drawable/Drawable; */
    public Object mHorizontalTrackDrawable;
    public int mHorizontalTrackHeight;
    public int mMargin;
    public boolean mNeedHorizontalScrollbar;
    public boolean mNeedVerticalScrollbar;
    /** Landroidx/recyclerview/widget/RecyclerView$OnScrollListener; */
    public Object mOnScrollListener;
    /** Landroidx/recyclerview/widget/RecyclerView; */
    public Object mRecyclerView;
    public int mRecyclerViewHeight;
    public int mRecyclerViewWidth;
    public int mScrollbarMinimumRange;
    /** Landroid/animation/ValueAnimator; */
    public Object mShowHideAnimator;
    public int mState;
    public float mVerticalDragY;
    /** [I */
    public int[] mVerticalRange;
    public int mVerticalThumbCenterY;
    /** Landroid/graphics/drawable/StateListDrawable; */
    public Object mVerticalThumbDrawable;
    public int mVerticalThumbHeight;
    public int mVerticalThumbWidth;
    /** Landroid/graphics/drawable/Drawable; */
    public Object mVerticalTrackDrawable;
    public int mVerticalTrackWidth;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = 0x10100a7;
        o0 = new int[] {i0};
        api.androidx.recyclerview.widget.FastScroller.PRESSED_STATE_SET = o0;
        i0 = 0;
        o0 = null;
        o0 = new int[i0];
        api.androidx.recyclerview.widget.FastScroller.EMPTY_STATE_SET = o0;
        return;
    }

    /** <init>(Landroidx/recyclerview/widget/RecyclerView;Landroid/graphics/drawable/StateListDrawable;Landroid/graphics/drawable/Drawable;Landroid/graphics/drawable/StateListDrawable;Landroid/graphics/drawable/Drawable;III)V */
    public static void initialize(Object self, Object arg1, Object arg2, Object arg3, Object arg4, Object arg5, int arg6, int arg7, int arg8) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0, iA4 = 0;
        ((api.androidx.recyclerview.widget.RecyclerView$ItemDecoration) self).$init();
        i0 = 0;
        o0 = null;
        ((api.androidx.recyclerview.widget.FastScroller) self).mRecyclerViewWidth = i0;
        ((api.androidx.recyclerview.widget.FastScroller) self).mRecyclerViewHeight = i0;
        ((api.androidx.recyclerview.widget.FastScroller) self).mNeedVerticalScrollbar = i0;
        ((api.androidx.recyclerview.widget.FastScroller) self).mNeedHorizontalScrollbar = i0;
        ((api.androidx.recyclerview.widget.FastScroller) self).mState = i0;
        ((api.androidx.recyclerview.widget.FastScroller) self).mDragState = i0;
        i1 = 2;
        o2 = new int[i1];
        ((api.androidx.recyclerview.widget.FastScroller) self).mVerticalRange = o2;
        o2 = new int[i1];
        ((api.androidx.recyclerview.widget.FastScroller) self).mHorizontalRange = o2;
        o1 = new float[i1];
        ((float[]) o1)[0] = Float.intBitsToFloat(0);
        ((float[]) o1)[1] = Float.intBitsToFloat(1065353216);
        o1 = api.android.animation.ValueAnimator.ofFloat(o1);
        ((api.androidx.recyclerview.widget.FastScroller) self).mShowHideAnimator = o1;
        ((api.androidx.recyclerview.widget.FastScroller) self).mAnimationState = i0;
        o0 = api.androidx.recyclerview.widget.FastScroller$1.$allocate();
        ((api.androidx.recyclerview.widget.FastScroller$1) o0).$init(self);
        ((api.androidx.recyclerview.widget.FastScroller) self).mHideRunnable = o0;
        o0 = api.androidx.recyclerview.widget.FastScroller$2.$allocate();
        ((api.androidx.recyclerview.widget.FastScroller$2) o0).$init(self);
        ((api.androidx.recyclerview.widget.FastScroller) self).mOnScrollListener = o0;
        ((api.androidx.recyclerview.widget.FastScroller) self).mVerticalThumbDrawable = arg2;
        ((api.androidx.recyclerview.widget.FastScroller) self).mVerticalTrackDrawable = arg3;
        ((api.androidx.recyclerview.widget.FastScroller) self).mHorizontalThumbDrawable = arg4;
        ((api.androidx.recyclerview.widget.FastScroller) self).mHorizontalTrackDrawable = arg5;
        i0 = ((api.android.graphics.drawable.Drawable) arg2).getIntrinsicWidth();
        i0 = api.java.lang.Math.max(arg6, i0);
        ((api.androidx.recyclerview.widget.FastScroller) self).mVerticalThumbWidth = i0;
        i0 = ((api.android.graphics.drawable.Drawable) arg3).getIntrinsicWidth();
        i0 = api.java.lang.Math.max(arg6, i0);
        ((api.androidx.recyclerview.widget.FastScroller) self).mVerticalTrackWidth = i0;
        iA4 = ((api.android.graphics.drawable.Drawable) arg4).getIntrinsicWidth();
        iA4 = api.java.lang.Math.max(arg6, iA4);
        ((api.androidx.recyclerview.widget.FastScroller) self).mHorizontalThumbHeight = iA4;
        iA4 = ((api.android.graphics.drawable.Drawable) arg5).getIntrinsicWidth();
        iA4 = api.java.lang.Math.max(arg6, iA4);
        ((api.androidx.recyclerview.widget.FastScroller) self).mHorizontalTrackHeight = iA4;
        ((api.androidx.recyclerview.widget.FastScroller) self).mScrollbarMinimumRange = arg7;
        ((api.androidx.recyclerview.widget.FastScroller) self).mMargin = arg8;
        iA4 = 255;
        ((api.android.graphics.drawable.Drawable) arg2).setAlpha(iA4);
        ((api.android.graphics.drawable.Drawable) arg3).setAlpha(iA4);
        arg2 = api.androidx.recyclerview.widget.FastScroller$AnimatorListener.$allocate();
        ((api.androidx.recyclerview.widget.FastScroller$AnimatorListener) arg2).$init(self);
        ((api.android.animation.Animator) o1).addListener(arg2);
        arg2 = api.androidx.recyclerview.widget.FastScroller$AnimatorUpdater.$allocate();
        ((api.androidx.recyclerview.widget.FastScroller$AnimatorUpdater) arg2).$init(self);
        ((api.android.animation.ValueAnimator) o1).addUpdateListener(arg2);
        ((api.androidx.recyclerview.widget.FastScroller) self).attachToRecyclerView(arg1);
        return;
    }

    /** cancelHide()V */
    public static void cancelHide(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.androidx.recyclerview.widget.FastScroller) self).mRecyclerView;
        o1 = ((api.androidx.recyclerview.widget.FastScroller) self).mHideRunnable;
        ((api.android.view.View) o0).removeCallbacks(o1);
        return;
    }

    /** destroyCallbacks()V */
    public static void destroyCallbacks(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.androidx.recyclerview.widget.FastScroller) self).mRecyclerView;
        ((api.androidx.recyclerview.widget.RecyclerView) o0).removeItemDecoration(self);
        o0 = ((api.androidx.recyclerview.widget.FastScroller) self).mRecyclerView;
        ((api.androidx.recyclerview.widget.RecyclerView) o0).removeOnItemTouchListener(self);
        o0 = ((api.androidx.recyclerview.widget.FastScroller) self).mRecyclerView;
        o1 = ((api.androidx.recyclerview.widget.FastScroller) self).mOnScrollListener;
        ((api.androidx.recyclerview.widget.RecyclerView) o0).removeOnScrollListener(o1);
        ((api.androidx.recyclerview.widget.FastScroller) self).cancelHide();
        return;
    }

    /** drawHorizontalScrollbar(Landroid/graphics/Canvas;)V */
    public static void drawHorizontalScrollbar(Object self, Object arg1) throws Throwable {
        Object o1 = null, o3 = null, o4 = null, o5 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0;
        i0 = ((api.androidx.recyclerview.widget.FastScroller) self).mRecyclerViewHeight;
        i1 = ((api.androidx.recyclerview.widget.FastScroller) self).mHorizontalThumbHeight;
        i0 = i0 - i1;
        i2 = ((api.androidx.recyclerview.widget.FastScroller) self).mHorizontalThumbCenterX;
        i3 = ((api.androidx.recyclerview.widget.FastScroller) self).mHorizontalThumbWidth;
        i4 = i3 / 2;
        i2 = i2 - i4;
        o4 = ((api.androidx.recyclerview.widget.FastScroller) self).mHorizontalThumbDrawable;
        i5 = 0;
        o5 = null;
        ((api.android.graphics.drawable.Drawable) o4).setBounds(i5, i5, i3, i1);
        o1 = ((api.androidx.recyclerview.widget.FastScroller) self).mHorizontalTrackDrawable;
        i3 = ((api.androidx.recyclerview.widget.FastScroller) self).mRecyclerViewWidth;
        i4 = ((api.androidx.recyclerview.widget.FastScroller) self).mHorizontalTrackHeight;
        ((api.android.graphics.drawable.Drawable) o1).setBounds(i5, i5, i3, i4);
        i1 = Float.floatToRawIntBits((float) i0);
        i3 = 0;
        o3 = null;
        ((api.android.graphics.Canvas) arg1).translate(Float.intBitsToFloat(i3), Float.intBitsToFloat(i1));
        o1 = ((api.androidx.recyclerview.widget.FastScroller) self).mHorizontalTrackDrawable;
        ((api.android.graphics.drawable.Drawable) o1).draw(arg1);
        i1 = Float.floatToRawIntBits((float) i2);
        ((api.android.graphics.Canvas) arg1).translate(Float.intBitsToFloat(i1), Float.intBitsToFloat(i3));
        o1 = ((api.androidx.recyclerview.widget.FastScroller) self).mHorizontalThumbDrawable;
        ((api.android.graphics.drawable.Drawable) o1).draw(arg1);
        i1 = -i2;
        i1 = Float.floatToRawIntBits((float) i1);
        i0 = -i0;
        i0 = Float.floatToRawIntBits((float) i0);
        ((api.android.graphics.Canvas) arg1).translate(Float.intBitsToFloat(i1), Float.intBitsToFloat(i0));
        return;
    }

    /** drawVerticalScrollbar(Landroid/graphics/Canvas;)V */
    public static void drawVerticalScrollbar(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o3 = null, o4 = null, o5 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.androidx.recyclerview.widget.FastScroller) self).mRecyclerViewWidth;
                    i1 = ((api.androidx.recyclerview.widget.FastScroller) self).mVerticalThumbWidth;
                    i0 = i0 - i1;
                    i2 = ((api.androidx.recyclerview.widget.FastScroller) self).mVerticalThumbCenterY;
                    i3 = ((api.androidx.recyclerview.widget.FastScroller) self).mVerticalThumbHeight;
                    i4 = i3 / 2;
                    i2 = i2 - i4;
                    o4 = ((api.androidx.recyclerview.widget.FastScroller) self).mVerticalThumbDrawable;
                    i5 = 0;
                    o5 = null;
                    ((api.android.graphics.drawable.Drawable) o4).setBounds(i5, i5, i1, i3);
                    o1 = ((api.androidx.recyclerview.widget.FastScroller) self).mVerticalTrackDrawable;
                    i3 = ((api.androidx.recyclerview.widget.FastScroller) self).mVerticalTrackWidth;
                    i4 = ((api.androidx.recyclerview.widget.FastScroller) self).mRecyclerViewHeight;
                    ((api.android.graphics.drawable.Drawable) o1).setBounds(i5, i5, i3, i4);
                    i1 = ((api.androidx.recyclerview.widget.FastScroller) self).isLayoutRTL();
                    if (i1 == 0) { block = 2; continue; }
                case 1:
                    o0 = ((api.androidx.recyclerview.widget.FastScroller) self).mVerticalTrackDrawable;
                    ((api.android.graphics.drawable.Drawable) o0).draw(arg1);
                    i0 = ((api.androidx.recyclerview.widget.FastScroller) self).mVerticalThumbWidth;
                    i0 = Float.floatToRawIntBits((float) i0);
                    i1 = Float.floatToRawIntBits((float) i2);
                    ((api.android.graphics.Canvas) arg1).translate(Float.intBitsToFloat(i0), Float.intBitsToFloat(i1));
                    i0 = -1082130432;
                    i1 = 0x3f800000;
                    ((api.android.graphics.Canvas) arg1).scale(Float.intBitsToFloat(i0), Float.intBitsToFloat(i1));
                    o0 = ((api.androidx.recyclerview.widget.FastScroller) self).mVerticalThumbDrawable;
                    ((api.android.graphics.drawable.Drawable) o0).draw(arg1);
                    ((api.android.graphics.Canvas) arg1).scale(Float.intBitsToFloat(i1), Float.intBitsToFloat(i1));
                    i0 = ((api.androidx.recyclerview.widget.FastScroller) self).mVerticalThumbWidth;
                    i0 = -i0;
                    i0 = Float.floatToRawIntBits((float) i0);
                    i1 = -i2;
                    i1 = Float.floatToRawIntBits((float) i1);
                    ((api.android.graphics.Canvas) arg1).translate(Float.intBitsToFloat(i0), Float.intBitsToFloat(i1));
                    block = 3; continue;
                case 2:
                    i1 = Float.floatToRawIntBits((float) i0);
                    i3 = 0;
                    o3 = null;
                    ((api.android.graphics.Canvas) arg1).translate(Float.intBitsToFloat(i1), Float.intBitsToFloat(i3));
                    o1 = ((api.androidx.recyclerview.widget.FastScroller) self).mVerticalTrackDrawable;
                    ((api.android.graphics.drawable.Drawable) o1).draw(arg1);
                    i1 = Float.floatToRawIntBits((float) i2);
                    ((api.android.graphics.Canvas) arg1).translate(Float.intBitsToFloat(i3), Float.intBitsToFloat(i1));
                    o1 = ((api.androidx.recyclerview.widget.FastScroller) self).mVerticalThumbDrawable;
                    ((api.android.graphics.drawable.Drawable) o1).draw(arg1);
                    i0 = -i0;
                    i0 = Float.floatToRawIntBits((float) i0);
                    i1 = -i2;
                    i1 = Float.floatToRawIntBits((float) i1);
                    ((api.android.graphics.Canvas) arg1).translate(Float.intBitsToFloat(i0), Float.intBitsToFloat(i1));
                case 3:
                    return;
            }
        }
    }

    /** getHorizontalRange()[I */
    public static Object getHorizontalRange(Object self) throws Throwable {
        Object o0 = null, o2 = null;
        int i1 = 0, i2 = 0;
        o0 = ((api.androidx.recyclerview.widget.FastScroller) self).mHorizontalRange;
        i1 = ((api.androidx.recyclerview.widget.FastScroller) self).mMargin;
        i2 = 0;
        o2 = null;
        ((int[]) o0)[i2] = i1;
        i2 = ((api.androidx.recyclerview.widget.FastScroller) self).mRecyclerViewWidth;
        i2 = i2 - i1;
        i1 = 1;
        ((int[]) o0)[i1] = i2;
        return o0;
    }

    /** getVerticalRange()[I */
    public static Object getVerticalRange(Object self) throws Throwable {
        Object o0 = null, o2 = null;
        int i1 = 0, i2 = 0;
        o0 = ((api.androidx.recyclerview.widget.FastScroller) self).mVerticalRange;
        i1 = ((api.androidx.recyclerview.widget.FastScroller) self).mMargin;
        i2 = 0;
        o2 = null;
        ((int[]) o0)[i2] = i1;
        i2 = ((api.androidx.recyclerview.widget.FastScroller) self).mRecyclerViewHeight;
        i2 = i2 - i1;
        i1 = 1;
        ((int[]) o0)[i1] = i2;
        return o0;
    }

    /** horizontalScrollTo(F)V */
    public static void horizontalScrollTo(Object self, float arg1) throws Throwable {
        int bits1 = Float.floatToRawIntBits(arg1);
        Object o0 = null, o1 = null, o3 = null, o7 = null;
        int i0 = 0, i1 = 0, i2 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o3 = ((api.androidx.recyclerview.widget.FastScroller) self).getHorizontalRange();
                    i7 = 0;
                    o7 = null;
                    i0 = ((int[]) o3)[i7];
                    i0 = Float.floatToRawIntBits((float) i0);
                    i1 = 1;
                    i1 = ((int[]) o3)[i1];
                    i1 = Float.floatToRawIntBits((float) i1);
                    bits1 = Float.floatToRawIntBits(api.java.lang.Math.min(Float.intBitsToFloat(i1), Float.intBitsToFloat(bits1)));
                    bits1 = Float.floatToRawIntBits(api.java.lang.Math.max(Float.intBitsToFloat(i0), Float.intBitsToFloat(bits1)));
                    i0 = ((api.androidx.recyclerview.widget.FastScroller) self).mHorizontalThumbCenterX;
                    i0 = Float.floatToRawIntBits((float) i0);
                    i0 = Float.floatToRawIntBits(Float.intBitsToFloat(i0) - Float.intBitsToFloat(bits1));
                    i0 = Float.floatToRawIntBits(api.java.lang.Math.abs(Float.intBitsToFloat(i0)));
                    i1 = 0x40000000;
                    i0 = bridge.Runtime.cmpg(Float.intBitsToFloat(i0), Float.intBitsToFloat(i1));
                    if (i0 >= 0) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    i1 = Float.floatToRawIntBits(((api.androidx.recyclerview.widget.FastScroller) self).mHorizontalDragX);
                    o0 = ((api.androidx.recyclerview.widget.FastScroller) self).mRecyclerView;
                    i4 = ((api.androidx.recyclerview.widget.RecyclerView) o0).computeHorizontalScrollRange();
                    o0 = ((api.androidx.recyclerview.widget.FastScroller) self).mRecyclerView;
                    i5 = ((api.androidx.recyclerview.widget.RecyclerView) o0).computeHorizontalScrollOffset();
                    i6 = ((api.androidx.recyclerview.widget.FastScroller) self).mRecyclerViewWidth;
                    o0 = self;
                    i2 = bits1;
                    i0 = ((api.androidx.recyclerview.widget.FastScroller) o0).scrollTo(Float.intBitsToFloat(i1), Float.intBitsToFloat(i2), o3, i4, i5, i6);
                    if (i0 == 0) { block = 4; continue; }
                case 3:
                    o1 = ((api.androidx.recyclerview.widget.FastScroller) self).mRecyclerView;
                    ((api.androidx.recyclerview.widget.RecyclerView) o1).scrollBy(i0, i7);
                case 4:
                    ((api.androidx.recyclerview.widget.FastScroller) self).mHorizontalDragX = Float.intBitsToFloat(bits1);
                    return;
            }
        }
    }

    /** isLayoutRTL()Z */
    public static int isLayoutRTL(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.recyclerview.widget.FastScroller) self).mRecyclerView;
                    i0 = api.androidx.core.view.ViewCompat.getLayoutDirection(o0);
                    i1 = 1;
                    if (i0 != i1) { block = 2; continue; }
                case 1:
                    block = 3; continue;
                case 2:
                    i1 = 0;
                    o1 = null;
                case 3:
                    return i1;
            }
        }
    }

    /** resetHideDelay(I)V */
    public static void resetHideDelay(Object self, int arg1) throws Throwable {
        Object o0 = null, o1 = null;
        long l2 = 0L;
        ((api.androidx.recyclerview.widget.FastScroller) self).cancelHide();
        o0 = ((api.androidx.recyclerview.widget.FastScroller) self).mRecyclerView;
        o1 = ((api.androidx.recyclerview.widget.FastScroller) self).mHideRunnable;
        l2 = (long) arg1;
        ((api.android.view.View) o0).postDelayed(o1, l2);
        return;
    }

    /** scrollTo(FF[IIII)I */
    public static int scrollTo(Object self, float arg1, float arg2, Object arg3, int arg4, int arg5, int arg6) throws Throwable {
        int bits1 = Float.floatToRawIntBits(arg1);
        int bits2 = Float.floatToRawIntBits(arg2);
        Object o1 = null;
        int i0 = 0, i1 = 0, iA3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 1;
                    i0 = ((int[]) arg3)[i0];
                    i1 = 0;
                    o1 = null;
                    iA3 = ((int[]) arg3)[i1];
                    i0 = i0 - iA3;
                    if (i0 != 0) { block = 2; continue; }
                case 1:
                    return i1;
                case 2:
                    bits2 = Float.floatToRawIntBits(Float.intBitsToFloat(bits2) - Float.intBitsToFloat(bits1));
                    bits1 = Float.floatToRawIntBits((float) i0);
                    bits2 = Float.floatToRawIntBits(Float.intBitsToFloat(bits2) / Float.intBitsToFloat(bits1));
                    arg4 = arg4 - arg6;
                    bits1 = Float.floatToRawIntBits((float) arg4);
                    bits2 = Float.floatToRawIntBits(Float.intBitsToFloat(bits2) * Float.intBitsToFloat(bits1));
                    bits1 = (int) Float.intBitsToFloat(bits2);
                    arg5 = arg5 + bits1;
                    if (arg5 >= arg4) { block = 5; continue; }
                case 3:
                    if (arg5 < 0) { block = 5; continue; }
                case 4:
                    return bits1;
                case 5:
                    return i1;
            }
        }
    }

    /** setupCallbacks()V */
    public static void setupCallbacks(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.androidx.recyclerview.widget.FastScroller) self).mRecyclerView;
        ((api.androidx.recyclerview.widget.RecyclerView) o0).addItemDecoration(self);
        o0 = ((api.androidx.recyclerview.widget.FastScroller) self).mRecyclerView;
        ((api.androidx.recyclerview.widget.RecyclerView) o0).addOnItemTouchListener(self);
        o0 = ((api.androidx.recyclerview.widget.FastScroller) self).mRecyclerView;
        o1 = ((api.androidx.recyclerview.widget.FastScroller) self).mOnScrollListener;
        ((api.androidx.recyclerview.widget.RecyclerView) o0).addOnScrollListener(o1);
        return;
    }

    /** verticalScrollTo(F)V */
    public static void verticalScrollTo(Object self, float arg1) throws Throwable {
        int bits1 = Float.floatToRawIntBits(arg1);
        Object o0 = null, o1 = null, o3 = null, o7 = null;
        int i0 = 0, i1 = 0, i2 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o3 = ((api.androidx.recyclerview.widget.FastScroller) self).getVerticalRange();
                    i7 = 0;
                    o7 = null;
                    i0 = ((int[]) o3)[i7];
                    i0 = Float.floatToRawIntBits((float) i0);
                    i1 = 1;
                    i1 = ((int[]) o3)[i1];
                    i1 = Float.floatToRawIntBits((float) i1);
                    bits1 = Float.floatToRawIntBits(api.java.lang.Math.min(Float.intBitsToFloat(i1), Float.intBitsToFloat(bits1)));
                    bits1 = Float.floatToRawIntBits(api.java.lang.Math.max(Float.intBitsToFloat(i0), Float.intBitsToFloat(bits1)));
                    i0 = ((api.androidx.recyclerview.widget.FastScroller) self).mVerticalThumbCenterY;
                    i0 = Float.floatToRawIntBits((float) i0);
                    i0 = Float.floatToRawIntBits(Float.intBitsToFloat(i0) - Float.intBitsToFloat(bits1));
                    i0 = Float.floatToRawIntBits(api.java.lang.Math.abs(Float.intBitsToFloat(i0)));
                    i1 = 0x40000000;
                    i0 = bridge.Runtime.cmpg(Float.intBitsToFloat(i0), Float.intBitsToFloat(i1));
                    if (i0 >= 0) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    i1 = Float.floatToRawIntBits(((api.androidx.recyclerview.widget.FastScroller) self).mVerticalDragY);
                    o0 = ((api.androidx.recyclerview.widget.FastScroller) self).mRecyclerView;
                    i4 = ((api.androidx.recyclerview.widget.RecyclerView) o0).computeVerticalScrollRange();
                    o0 = ((api.androidx.recyclerview.widget.FastScroller) self).mRecyclerView;
                    i5 = ((api.androidx.recyclerview.widget.RecyclerView) o0).computeVerticalScrollOffset();
                    i6 = ((api.androidx.recyclerview.widget.FastScroller) self).mRecyclerViewHeight;
                    o0 = self;
                    i2 = bits1;
                    i0 = ((api.androidx.recyclerview.widget.FastScroller) o0).scrollTo(Float.intBitsToFloat(i1), Float.intBitsToFloat(i2), o3, i4, i5, i6);
                    if (i0 == 0) { block = 4; continue; }
                case 3:
                    o1 = ((api.androidx.recyclerview.widget.FastScroller) self).mRecyclerView;
                    ((api.androidx.recyclerview.widget.RecyclerView) o1).scrollBy(i7, i0);
                case 4:
                    ((api.androidx.recyclerview.widget.FastScroller) self).mVerticalDragY = Float.intBitsToFloat(bits1);
                    return;
            }
        }
    }

    /** attachToRecyclerView(Landroidx/recyclerview/widget/RecyclerView;)V */
    public static void attachToRecyclerView(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.recyclerview.widget.FastScroller) self).mRecyclerView;
                    if (o0 != arg1) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    if (o0 == null) { block = 4; continue; }
                case 3:
                    ((api.androidx.recyclerview.widget.FastScroller) self).destroyCallbacks();
                case 4:
                    ((api.androidx.recyclerview.widget.FastScroller) self).mRecyclerView = arg1;
                    if (arg1 == null) { block = 6; continue; }
                case 5:
                    ((api.androidx.recyclerview.widget.FastScroller) self).setupCallbacks();
                case 6:
                    return;
            }
        }
    }

    /** getHorizontalThumbDrawable()Landroid/graphics/drawable/Drawable; */
    public static Object getHorizontalThumbDrawable(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.recyclerview.widget.FastScroller) self).mHorizontalThumbDrawable;
        return o0;
    }

    /** getHorizontalTrackDrawable()Landroid/graphics/drawable/Drawable; */
    public static Object getHorizontalTrackDrawable(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.recyclerview.widget.FastScroller) self).mHorizontalTrackDrawable;
        return o0;
    }

    /** getVerticalThumbDrawable()Landroid/graphics/drawable/Drawable; */
    public static Object getVerticalThumbDrawable(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.recyclerview.widget.FastScroller) self).mVerticalThumbDrawable;
        return o0;
    }

    /** getVerticalTrackDrawable()Landroid/graphics/drawable/Drawable; */
    public static Object getVerticalTrackDrawable(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.recyclerview.widget.FastScroller) self).mVerticalTrackDrawable;
        return o0;
    }

    /** hide(I)V */
    public static void hide(Object self, int arg1) throws Throwable {
        Object o0 = null, o2 = null, o3 = null, o4 = null, oA1 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0;
        long l1 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 2;
                    i1 = 1;
                    i2 = ((api.androidx.recyclerview.widget.FastScroller) self).mAnimationState;
                    if (i2 == i1) { block = 3; continue; }
                case 1:
                    if (i2 == i0) { block = 4; continue; }
                case 2:
                    block = 5; continue;
                case 3:
                    o2 = ((api.androidx.recyclerview.widget.FastScroller) self).mShowHideAnimator;
                    ((api.android.animation.ValueAnimator) o2).cancel();
                case 4:
                    i2 = 3;
                    ((api.androidx.recyclerview.widget.FastScroller) self).mAnimationState = i2;
                    o2 = ((api.androidx.recyclerview.widget.FastScroller) self).mShowHideAnimator;
                    o3 = ((api.android.animation.ValueAnimator) o2).getAnimatedValue();
                    o3 = bridge.Runtime.cast(o3, api.java.lang.Float.class);
                    i3 = Float.floatToRawIntBits(((api.java.lang.Float) o3).floatValue());
                    o0 = new float[i0];
                    i4 = 0;
                    o4 = null;
                    ((float[]) o0)[i4] = Float.intBitsToFloat(i3);
                    i3 = 0;
                    o3 = null;
                    ((float[]) o0)[i1] = Float.intBitsToFloat(i3);
                    ((api.android.animation.ValueAnimator) o2).setFloatValues(o0);
                    o0 = ((api.androidx.recyclerview.widget.FastScroller) self).mShowHideAnimator;
                    l1 = (long) arg1;
                    ((api.android.animation.ValueAnimator) o0).setDuration(l1);
                    oA1 = ((api.androidx.recyclerview.widget.FastScroller) self).mShowHideAnimator;
                    ((api.android.animation.ValueAnimator) oA1).start();
                case 5:
                    return;
            }
        }
    }

    /** isDragging()Z */
    public static int isDragging(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.androidx.recyclerview.widget.FastScroller) self).mState;
                    i1 = 2;
                    if (i0 != i1) { block = 2; continue; }
                case 1:
                    i0 = 1;
                    block = 3; continue;
                case 2:
                    i0 = 0;
                    o0 = null;
                case 3:
                    return i0;
            }
        }
    }

    /** isPointInsideHorizontalThumb(FF)Z */
    public static int isPointInsideHorizontalThumb(Object self, float arg1, float arg2) throws Throwable {
        int bits1 = Float.floatToRawIntBits(arg1);
        int bits2 = Float.floatToRawIntBits(arg2);
        Object oA1 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.androidx.recyclerview.widget.FastScroller) self).mRecyclerViewHeight;
                    i1 = ((api.androidx.recyclerview.widget.FastScroller) self).mHorizontalThumbHeight;
                    i0 = i0 - i1;
                    i0 = Float.floatToRawIntBits((float) i0);
                    bits2 = bridge.Runtime.cmpl(Float.intBitsToFloat(bits2), Float.intBitsToFloat(i0));
                    if (bits2 < 0) { block = 4; continue; }
                case 1:
                    bits2 = ((api.androidx.recyclerview.widget.FastScroller) self).mHorizontalThumbCenterX;
                    i0 = ((api.androidx.recyclerview.widget.FastScroller) self).mHorizontalThumbWidth;
                    i1 = i0 / 2;
                    i1 = bits2 - i1;
                    i1 = Float.floatToRawIntBits((float) i1);
                    i1 = bridge.Runtime.cmpl(Float.intBitsToFloat(bits1), Float.intBitsToFloat(i1));
                    if (i1 < 0) { block = 4; continue; }
                case 2:
                    i0 = i0 / 2;
                    bits2 = bits2 + i0;
                    bits2 = Float.floatToRawIntBits((float) bits2);
                    bits1 = bridge.Runtime.cmpg(Float.intBitsToFloat(bits1), Float.intBitsToFloat(bits2));
                    if (bits1 > 0) { block = 4; continue; }
                case 3:
                    bits1 = 1;
                    block = 5; continue;
                case 4:
                    bits1 = 0;
                    oA1 = null;
                case 5:
                    return bits1;
            }
        }
    }

    /** isPointInsideVerticalThumb(FF)Z */
    public static int isPointInsideVerticalThumb(Object self, float arg1, float arg2) throws Throwable {
        int bits1 = Float.floatToRawIntBits(arg1);
        int bits2 = Float.floatToRawIntBits(arg2);
        Object oA1 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.androidx.recyclerview.widget.FastScroller) self).isLayoutRTL();
                    if (i0 == 0) { block = 3; continue; }
                case 1:
                    i0 = ((api.androidx.recyclerview.widget.FastScroller) self).mVerticalThumbWidth;
                    i0 = i0 / 2;
                    i0 = Float.floatToRawIntBits((float) i0);
                    bits1 = bridge.Runtime.cmpg(Float.intBitsToFloat(bits1), Float.intBitsToFloat(i0));
                    if (bits1 > 0) { block = 7; continue; }
                case 2:
                    block = 4; continue;
                case 3:
                    i0 = ((api.androidx.recyclerview.widget.FastScroller) self).mRecyclerViewWidth;
                    i1 = ((api.androidx.recyclerview.widget.FastScroller) self).mVerticalThumbWidth;
                    i0 = i0 - i1;
                    i0 = Float.floatToRawIntBits((float) i0);
                    bits1 = bridge.Runtime.cmpl(Float.intBitsToFloat(bits1), Float.intBitsToFloat(i0));
                    if (bits1 < 0) { block = 7; continue; }
                case 4:
                    bits1 = ((api.androidx.recyclerview.widget.FastScroller) self).mVerticalThumbCenterY;
                    i0 = ((api.androidx.recyclerview.widget.FastScroller) self).mVerticalThumbHeight;
                    i1 = i0 / 2;
                    i1 = bits1 - i1;
                    i1 = Float.floatToRawIntBits((float) i1);
                    i1 = bridge.Runtime.cmpl(Float.intBitsToFloat(bits2), Float.intBitsToFloat(i1));
                    if (i1 < 0) { block = 7; continue; }
                case 5:
                    i0 = i0 / 2;
                    bits1 = bits1 + i0;
                    bits1 = Float.floatToRawIntBits((float) bits1);
                    bits1 = bridge.Runtime.cmpg(Float.intBitsToFloat(bits2), Float.intBitsToFloat(bits1));
                    if (bits1 > 0) { block = 7; continue; }
                case 6:
                    bits1 = 1;
                    block = 8; continue;
                case 7:
                    bits1 = 0;
                    oA1 = null;
                case 8:
                    return bits1;
            }
        }
    }

    /** isVisible()Z */
    public static int isVisible(Object self) throws Throwable {
        Object o1 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.androidx.recyclerview.widget.FastScroller) self).mState;
                    i1 = 1;
                    if (i0 != i1) { block = 2; continue; }
                case 1:
                    block = 3; continue;
                case 2:
                    i1 = 0;
                    o1 = null;
                case 3:
                    return i1;
            }
        }
    }

    /** onDrawOver(Landroid/graphics/Canvas;Landroidx/recyclerview/widget/RecyclerView;Landroidx/recyclerview/widget/RecyclerView$State;)V */
    public static void onDrawOver(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        int iA1 = 0, iA2 = 0, iA3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    iA2 = ((api.androidx.recyclerview.widget.FastScroller) self).mRecyclerViewWidth;
                    arg3 = ((api.androidx.recyclerview.widget.FastScroller) self).mRecyclerView;
                    iA3 = ((api.android.view.View) arg3).getWidth();
                    if (iA2 != iA3) { block = 9; continue; }
                case 1:
                    iA2 = ((api.androidx.recyclerview.widget.FastScroller) self).mRecyclerViewHeight;
                    arg3 = ((api.androidx.recyclerview.widget.FastScroller) self).mRecyclerView;
                    iA3 = ((api.android.view.View) arg3).getHeight();
                    if (iA2 == iA3) { block = 3; continue; }
                case 2:
                    block = 9; continue;
                case 3:
                    iA2 = ((api.androidx.recyclerview.widget.FastScroller) self).mAnimationState;
                    if (iA2 == 0) { block = 8; continue; }
                case 4:
                    iA2 = ((api.androidx.recyclerview.widget.FastScroller) self).mNeedVerticalScrollbar;
                    if (iA2 == 0) { block = 6; continue; }
                case 5:
                    ((api.androidx.recyclerview.widget.FastScroller) self).drawVerticalScrollbar(arg1);
                case 6:
                    iA2 = ((api.androidx.recyclerview.widget.FastScroller) self).mNeedHorizontalScrollbar;
                    if (iA2 == 0) { block = 8; continue; }
                case 7:
                    ((api.androidx.recyclerview.widget.FastScroller) self).drawHorizontalScrollbar(arg1);
                case 8:
                    return;
                case 9:
                    arg1 = ((api.androidx.recyclerview.widget.FastScroller) self).mRecyclerView;
                    iA1 = ((api.android.view.View) arg1).getWidth();
                    ((api.androidx.recyclerview.widget.FastScroller) self).mRecyclerViewWidth = iA1;
                    arg1 = ((api.androidx.recyclerview.widget.FastScroller) self).mRecyclerView;
                    iA1 = ((api.android.view.View) arg1).getHeight();
                    ((api.androidx.recyclerview.widget.FastScroller) self).mRecyclerViewHeight = iA1;
                    iA1 = 0;
                    arg1 = null;
                    ((api.androidx.recyclerview.widget.FastScroller) self).setState(iA1);
                    return;
            }
        }
    }

    /** onInterceptTouchEvent(Landroidx/recyclerview/widget/RecyclerView;Landroid/view/MotionEvent;)Z */
    public static int onInterceptTouchEvent(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    iA1 = ((api.androidx.recyclerview.widget.FastScroller) self).mState;
                    i0 = 0;
                    o0 = null;
                    i1 = 2;
                    i2 = 1;
                    if (iA1 != i2) { block = 9; continue; }
                case 1:
                    iA1 = Float.floatToRawIntBits(((api.android.view.MotionEvent) arg2).getX());
                    i3 = Float.floatToRawIntBits(((api.android.view.MotionEvent) arg2).getY());
                    iA1 = ((api.androidx.recyclerview.widget.FastScroller) self).isPointInsideVerticalThumb(Float.intBitsToFloat(iA1), Float.intBitsToFloat(i3));
                    i3 = Float.floatToRawIntBits(((api.android.view.MotionEvent) arg2).getX());
                    i4 = Float.floatToRawIntBits(((api.android.view.MotionEvent) arg2).getY());
                    i3 = ((api.androidx.recyclerview.widget.FastScroller) self).isPointInsideHorizontalThumb(Float.intBitsToFloat(i3), Float.intBitsToFloat(i4));
                    i4 = ((api.android.view.MotionEvent) arg2).getAction();
                    if (i4 != 0) { block = 11; continue; }
                case 2:
                    if (iA1 != 0) { block = 4; continue; }
                case 3:
                    if (i3 == 0) { block = 11; continue; }
                case 4:
                    if (i3 == 0) { block = 6; continue; }
                case 5:
                    ((api.androidx.recyclerview.widget.FastScroller) self).mDragState = i2;
                    iA1 = Float.floatToRawIntBits(((api.android.view.MotionEvent) arg2).getX());
                    iA1 = (int) Float.intBitsToFloat(iA1);
                    iA1 = Float.floatToRawIntBits((float) iA1);
                    ((api.androidx.recyclerview.widget.FastScroller) self).mHorizontalDragX = Float.intBitsToFloat(iA1);
                    block = 8; continue;
                case 6:
                    if (iA1 == 0) { block = 8; continue; }
                case 7:
                    ((api.androidx.recyclerview.widget.FastScroller) self).mDragState = i1;
                    iA1 = Float.floatToRawIntBits(((api.android.view.MotionEvent) arg2).getY());
                    iA1 = (int) Float.intBitsToFloat(iA1);
                    iA1 = Float.floatToRawIntBits((float) iA1);
                    ((api.androidx.recyclerview.widget.FastScroller) self).mVerticalDragY = Float.intBitsToFloat(iA1);
                case 8:
                    ((api.androidx.recyclerview.widget.FastScroller) self).setState(i1);
                    block = 10; continue;
                case 9:
                    if (iA1 != i1) { block = 11; continue; }
                case 10:
                    i0 = i2;
                case 11:
                    return i0;
            }
        }
    }

    /** onRequestDisallowInterceptTouchEvent(Z)V */
    public static void onRequestDisallowInterceptTouchEvent(Object self, int arg1) throws Throwable {
        return;
    }

    /** onTouchEvent(Landroidx/recyclerview/widget/RecyclerView;Landroid/view/MotionEvent;)V */
    public static void onTouchEvent(Object self, Object arg1, Object arg2) throws Throwable {
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    iA1 = ((api.androidx.recyclerview.widget.FastScroller) self).mState;
                    if (iA1 != 0) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    iA1 = ((api.android.view.MotionEvent) arg2).getAction();
                    i0 = 1;
                    i1 = 2;
                    if (iA1 != 0) { block = 10; continue; }
                case 3:
                    iA1 = Float.floatToRawIntBits(((api.android.view.MotionEvent) arg2).getX());
                    i2 = Float.floatToRawIntBits(((api.android.view.MotionEvent) arg2).getY());
                    iA1 = ((api.androidx.recyclerview.widget.FastScroller) self).isPointInsideVerticalThumb(Float.intBitsToFloat(iA1), Float.intBitsToFloat(i2));
                    i2 = Float.floatToRawIntBits(((api.android.view.MotionEvent) arg2).getX());
                    i3 = Float.floatToRawIntBits(((api.android.view.MotionEvent) arg2).getY());
                    i2 = ((api.androidx.recyclerview.widget.FastScroller) self).isPointInsideHorizontalThumb(Float.intBitsToFloat(i2), Float.intBitsToFloat(i3));
                    if (iA1 != 0) { block = 5; continue; }
                case 4:
                    if (i2 == 0) { block = 19; continue; }
                case 5:
                    if (i2 == 0) { block = 7; continue; }
                case 6:
                    ((api.androidx.recyclerview.widget.FastScroller) self).mDragState = i0;
                    iA1 = Float.floatToRawIntBits(((api.android.view.MotionEvent) arg2).getX());
                    iA1 = (int) Float.intBitsToFloat(iA1);
                    iA1 = Float.floatToRawIntBits((float) iA1);
                    ((api.androidx.recyclerview.widget.FastScroller) self).mHorizontalDragX = Float.intBitsToFloat(iA1);
                    block = 9; continue;
                case 7:
                    if (iA1 == 0) { block = 9; continue; }
                case 8:
                    ((api.androidx.recyclerview.widget.FastScroller) self).mDragState = i1;
                    iA1 = Float.floatToRawIntBits(((api.android.view.MotionEvent) arg2).getY());
                    iA1 = (int) Float.intBitsToFloat(iA1);
                    iA1 = Float.floatToRawIntBits((float) iA1);
                    ((api.androidx.recyclerview.widget.FastScroller) self).mVerticalDragY = Float.intBitsToFloat(iA1);
                case 9:
                    ((api.androidx.recyclerview.widget.FastScroller) self).setState(i1);
                    block = 19; continue;
                case 10:
                    iA1 = ((api.android.view.MotionEvent) arg2).getAction();
                    if (iA1 != i0) { block = 13; continue; }
                case 11:
                    iA1 = ((api.androidx.recyclerview.widget.FastScroller) self).mState;
                    if (iA1 != i1) { block = 13; continue; }
                case 12:
                    iA1 = 0;
                    arg1 = null;
                    ((api.androidx.recyclerview.widget.FastScroller) self).mVerticalDragY = Float.intBitsToFloat(iA1);
                    ((api.androidx.recyclerview.widget.FastScroller) self).mHorizontalDragX = Float.intBitsToFloat(iA1);
                    ((api.androidx.recyclerview.widget.FastScroller) self).setState(i0);
                    iA1 = 0;
                    arg1 = null;
                    ((api.androidx.recyclerview.widget.FastScroller) self).mDragState = iA1;
                    block = 19; continue;
                case 13:
                    iA1 = ((api.android.view.MotionEvent) arg2).getAction();
                    if (iA1 != i1) { block = 19; continue; }
                case 14:
                    iA1 = ((api.androidx.recyclerview.widget.FastScroller) self).mState;
                    if (iA1 != i1) { block = 19; continue; }
                case 15:
                    ((api.androidx.recyclerview.widget.FastScroller) self).show();
                    iA1 = ((api.androidx.recyclerview.widget.FastScroller) self).mDragState;
                    if (iA1 != i0) { block = 17; continue; }
                case 16:
                    iA1 = Float.floatToRawIntBits(((api.android.view.MotionEvent) arg2).getX());
                    ((api.androidx.recyclerview.widget.FastScroller) self).horizontalScrollTo(Float.intBitsToFloat(iA1));
                case 17:
                    iA1 = ((api.androidx.recyclerview.widget.FastScroller) self).mDragState;
                    if (iA1 != i1) { block = 19; continue; }
                case 18:
                    iA1 = Float.floatToRawIntBits(((api.android.view.MotionEvent) arg2).getY());
                    ((api.androidx.recyclerview.widget.FastScroller) self).verticalScrollTo(Float.intBitsToFloat(iA1));
                case 19:
                    return;
            }
        }
    }

    /** requestRedraw()V */
    public static void requestRedraw(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.recyclerview.widget.FastScroller) self).mRecyclerView;
        ((api.android.view.View) o0).invalidate();
        return;
    }

    /** setState(I)V */
    public static void setState(Object self, int arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 2;
                    if (arg1 != i0) { block = 3; continue; }
                case 1:
                    i1 = ((api.androidx.recyclerview.widget.FastScroller) self).mState;
                    if (i1 == i0) { block = 3; continue; }
                case 2:
                    o1 = ((api.androidx.recyclerview.widget.FastScroller) self).mVerticalThumbDrawable;
                    o2 = api.androidx.recyclerview.widget.FastScroller.PRESSED_STATE_SET;
                    ((api.android.graphics.drawable.Drawable) o1).setState(o2);
                    ((api.androidx.recyclerview.widget.FastScroller) self).cancelHide();
                case 3:
                    if (arg1 != 0) { block = 5; continue; }
                case 4:
                    ((api.androidx.recyclerview.widget.FastScroller) self).requestRedraw();
                    block = 6; continue;
                case 5:
                    ((api.androidx.recyclerview.widget.FastScroller) self).show();
                case 6:
                    i1 = ((api.androidx.recyclerview.widget.FastScroller) self).mState;
                    if (i1 != i0) { block = 9; continue; }
                case 7:
                    if (arg1 == i0) { block = 9; continue; }
                case 8:
                    o0 = ((api.androidx.recyclerview.widget.FastScroller) self).mVerticalThumbDrawable;
                    o1 = api.androidx.recyclerview.widget.FastScroller.EMPTY_STATE_SET;
                    ((api.android.graphics.drawable.Drawable) o0).setState(o1);
                    i0 = 1200;
                    ((api.androidx.recyclerview.widget.FastScroller) self).resetHideDelay(i0);
                    block = 11; continue;
                case 9:
                    i0 = 1;
                    if (arg1 != i0) { block = 11; continue; }
                case 10:
                    i0 = 1500;
                    ((api.androidx.recyclerview.widget.FastScroller) self).resetHideDelay(i0);
                case 11:
                    ((api.androidx.recyclerview.widget.FastScroller) self).mState = arg1;
                    return;
            }
        }
    }

    /** show()V */
    public static void show(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0;
        long l1 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 1;
                    i1 = ((api.androidx.recyclerview.widget.FastScroller) self).mAnimationState;
                    if (i1 == 0) { block = 4; continue; }
                case 1:
                    i2 = 3;
                    if (i1 == i2) { block = 3; continue; }
                case 2:
                    block = 5; continue;
                case 3:
                    o1 = ((api.androidx.recyclerview.widget.FastScroller) self).mShowHideAnimator;
                    ((api.android.animation.ValueAnimator) o1).cancel();
                case 4:
                    ((api.androidx.recyclerview.widget.FastScroller) self).mAnimationState = i0;
                    o1 = ((api.androidx.recyclerview.widget.FastScroller) self).mShowHideAnimator;
                    o2 = ((api.android.animation.ValueAnimator) o1).getAnimatedValue();
                    o2 = bridge.Runtime.cast(o2, api.java.lang.Float.class);
                    i2 = Float.floatToRawIntBits(((api.java.lang.Float) o2).floatValue());
                    i3 = 2;
                    o3 = new float[i3];
                    i4 = 0;
                    o4 = null;
                    ((float[]) o3)[i4] = Float.intBitsToFloat(i2);
                    i2 = 0x3f800000;
                    ((float[]) o3)[i0] = Float.intBitsToFloat(i2);
                    ((api.android.animation.ValueAnimator) o1).setFloatValues(o3);
                    o0 = ((api.androidx.recyclerview.widget.FastScroller) self).mShowHideAnimator;
                    l1 = 500L;
                    ((api.android.animation.ValueAnimator) o0).setDuration(l1);
                    o0 = ((api.androidx.recyclerview.widget.FastScroller) self).mShowHideAnimator;
                    l1 = 0L;
                    ((api.android.animation.ValueAnimator) o0).setStartDelay(l1);
                    o0 = ((api.androidx.recyclerview.widget.FastScroller) self).mShowHideAnimator;
                    ((api.android.animation.ValueAnimator) o0).start();
                case 5:
                    return;
            }
        }
    }

    /** updateScrollPosition(II)V */
    public static void updateScrollPosition(Object self, int arg1, int arg2) throws Throwable {
        Object o0 = null, o2 = null, o3 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.recyclerview.widget.FastScroller) self).mRecyclerView;
                    i0 = ((api.androidx.recyclerview.widget.RecyclerView) o0).computeVerticalScrollRange();
                    i1 = ((api.androidx.recyclerview.widget.FastScroller) self).mRecyclerViewHeight;
                    i2 = i0 - i1;
                    i3 = 0;
                    o3 = null;
                    i4 = 1;
                    if (i2 <= 0) { block = 3; continue; }
                case 1:
                    i2 = ((api.androidx.recyclerview.widget.FastScroller) self).mScrollbarMinimumRange;
                    if (i1 < i2) { block = 3; continue; }
                case 2:
                    i2 = i4;
                    block = 4; continue;
                case 3:
                    i2 = i3;
                case 4:
                    ((api.androidx.recyclerview.widget.FastScroller) self).mNeedVerticalScrollbar = i2;
                    o2 = ((api.androidx.recyclerview.widget.FastScroller) self).mRecyclerView;
                    i2 = ((api.androidx.recyclerview.widget.RecyclerView) o2).computeHorizontalScrollRange();
                    i5 = ((api.androidx.recyclerview.widget.FastScroller) self).mRecyclerViewWidth;
                    i6 = i2 - i5;
                    if (i6 <= 0) { block = 7; continue; }
                case 5:
                    i6 = ((api.androidx.recyclerview.widget.FastScroller) self).mScrollbarMinimumRange;
                    if (i5 < i6) { block = 7; continue; }
                case 6:
                    i6 = i4;
                    block = 8; continue;
                case 7:
                    i6 = i3;
                case 8:
                    ((api.androidx.recyclerview.widget.FastScroller) self).mNeedHorizontalScrollbar = i6;
                    i7 = ((api.androidx.recyclerview.widget.FastScroller) self).mNeedVerticalScrollbar;
                    if (i7 != 0) { block = 13; continue; }
                case 9:
                    if (i6 != 0) { block = 13; continue; }
                case 10:
                    arg1 = ((api.androidx.recyclerview.widget.FastScroller) self).mState;
                    if (arg1 == 0) { block = 12; continue; }
                case 11:
                    ((api.androidx.recyclerview.widget.FastScroller) self).setState(i3);
                case 12:
                    return;
                case 13:
                    i3 = 0x40000000;
                    if (i7 == 0) { block = 15; continue; }
                case 14:
                    arg2 = Float.floatToRawIntBits((float) arg2);
                    i6 = Float.floatToRawIntBits((float) i1);
                    i7 = Float.floatToRawIntBits(Float.intBitsToFloat(i6) / Float.intBitsToFloat(i3));
                    arg2 = Float.floatToRawIntBits(Float.intBitsToFloat(arg2) + Float.intBitsToFloat(i7));
                    i6 = Float.floatToRawIntBits(Float.intBitsToFloat(i6) * Float.intBitsToFloat(arg2));
                    arg2 = Float.floatToRawIntBits((float) i0);
                    i6 = Float.floatToRawIntBits(Float.intBitsToFloat(i6) / Float.intBitsToFloat(arg2));
                    arg2 = (int) Float.intBitsToFloat(i6);
                    ((api.androidx.recyclerview.widget.FastScroller) self).mVerticalThumbCenterY = arg2;
                    arg2 = i1 * i1;
                    arg2 = arg2 / i0;
                    arg2 = api.java.lang.Math.min(i1, arg2);
                    ((api.androidx.recyclerview.widget.FastScroller) self).mVerticalThumbHeight = arg2;
                case 15:
                    arg2 = ((api.androidx.recyclerview.widget.FastScroller) self).mNeedHorizontalScrollbar;
                    if (arg2 == 0) { block = 17; continue; }
                case 16:
                    arg1 = Float.floatToRawIntBits((float) arg1);
                    arg2 = Float.floatToRawIntBits((float) i5);
                    i0 = Float.floatToRawIntBits(Float.intBitsToFloat(arg2) / Float.intBitsToFloat(i3));
                    arg1 = Float.floatToRawIntBits(Float.intBitsToFloat(arg1) + Float.intBitsToFloat(i0));
                    arg2 = Float.floatToRawIntBits(Float.intBitsToFloat(arg2) * Float.intBitsToFloat(arg1));
                    arg1 = Float.floatToRawIntBits((float) i2);
                    arg2 = Float.floatToRawIntBits(Float.intBitsToFloat(arg2) / Float.intBitsToFloat(arg1));
                    arg1 = (int) Float.intBitsToFloat(arg2);
                    ((api.androidx.recyclerview.widget.FastScroller) self).mHorizontalThumbCenterX = arg1;
                    arg1 = i5 * i5;
                    arg1 = arg1 / i2;
                    arg1 = api.java.lang.Math.min(i5, arg1);
                    ((api.androidx.recyclerview.widget.FastScroller) self).mHorizontalThumbWidth = arg1;
                case 17:
                    arg1 = ((api.androidx.recyclerview.widget.FastScroller) self).mState;
                    if (arg1 == 0) { block = 19; continue; }
                case 18:
                    if (arg1 != i4) { block = 20; continue; }
                case 19:
                    ((api.androidx.recyclerview.widget.FastScroller) self).setState(i4);
                case 20:
                    return;
            }
        }
    }
}
