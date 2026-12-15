package lowered.com.google.android.material.carousel;

/** CarouselLayoutManager.java (com.google.android.material.carousel.CarouselLayoutManager) */
public final class CarouselLayoutManager {
    public static final String TAG = "CarouselLayoutManager";
    /** Lcom/google/android/material/carousel/CarouselStrategy; */
    public Object carouselStrategy;
    public int currentFillStartPosition;
    /** Lcom/google/android/material/carousel/KeylineState; */
    public Object currentKeylineState;
    /** Lcom/google/android/material/carousel/CarouselLayoutManager$DebugItemDecoration; */
    public Object debugItemDecoration;
    public int horizontalScrollOffset;
    public boolean isDebuggingEnabled;
    /** Lcom/google/android/material/carousel/KeylineStateList; */
    public Object keylineStateList;
    public int maxHorizontalScroll;
    public int minHorizontalScroll;

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0;
        ((api.androidx.recyclerview.widget.RecyclerView$LayoutManager) self).$init();
        i0 = 0;
        o0 = null;
        ((api.com.google.android.material.carousel.CarouselLayoutManager) self).isDebuggingEnabled = i0;
        o1 = api.com.google.android.material.carousel.CarouselLayoutManager$DebugItemDecoration.$allocate();
        ((api.com.google.android.material.carousel.CarouselLayoutManager$DebugItemDecoration) o1).$init();
        ((api.com.google.android.material.carousel.CarouselLayoutManager) self).debugItemDecoration = o1;
        ((api.com.google.android.material.carousel.CarouselLayoutManager) self).currentFillStartPosition = i0;
        o0 = api.com.google.android.material.carousel.MultiBrowseCarouselStrategy.$allocate();
        ((api.com.google.android.material.carousel.MultiBrowseCarouselStrategy) o0).$init();
        ((api.com.google.android.material.carousel.CarouselLayoutManager) self).setCarouselStrategy(o0);
        return;
    }

    /** access$000(Lcom/google/android/material/carousel/CarouselLayoutManager;)Lcom/google/android/material/carousel/KeylineStateList; */
    public static Object access$000(Object arg1) throws Throwable {
        arg1 = ((api.com.google.android.material.carousel.CarouselLayoutManager) arg1).keylineStateList;
        return arg1;
    }

    /** access$100(Lcom/google/android/material/carousel/CarouselLayoutManager;Lcom/google/android/material/carousel/KeylineState;I)I */
    public static int access$100(Object arg1, Object arg2, int arg3) throws Throwable {
        int iA0 = 0;
        iA0 = ((api.com.google.android.material.carousel.CarouselLayoutManager) arg1).getScrollOffsetForPosition(arg2, arg3);
        return iA0;
    }

    /** access$200(Lcom/google/android/material/carousel/CarouselLayoutManager;)I */
    public static int access$200(Object arg1) throws Throwable {
        int iA0 = 0;
        iA0 = ((api.com.google.android.material.carousel.CarouselLayoutManager) arg1).horizontalScrollOffset;
        return iA0;
    }

    /** access$300(Lcom/google/android/material/carousel/CarouselLayoutManager;)I */
    public static int access$300(Object arg1) throws Throwable {
        int iA0 = 0;
        iA0 = ((api.com.google.android.material.carousel.CarouselLayoutManager) arg1).getParentTop();
        return iA0;
    }

    /** access$400(Lcom/google/android/material/carousel/CarouselLayoutManager;)I */
    public static int access$400(Object arg1) throws Throwable {
        int iA0 = 0;
        iA0 = ((api.com.google.android.material.carousel.CarouselLayoutManager) arg1).getParentBottom();
        return iA0;
    }

    /** addAndLayoutView(Landroid/view/View;IF)V */
    public static void addAndLayoutView(Object self, Object arg1, int arg2, float arg3) throws Throwable {
        int bits3 = Float.floatToRawIntBits(arg3);
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0;
        o0 = ((api.com.google.android.material.carousel.CarouselLayoutManager) self).currentKeylineState;
        i0 = Float.floatToRawIntBits(((api.com.google.android.material.carousel.KeylineState) o0).getItemSize());
        i1 = 0x40000000;
        i0 = Float.floatToRawIntBits(Float.intBitsToFloat(i0) / Float.intBitsToFloat(i1));
        ((api.androidx.recyclerview.widget.RecyclerView$LayoutManager) self).addView(arg1, arg2);
        arg2 = Float.floatToRawIntBits(Float.intBitsToFloat(bits3) - Float.intBitsToFloat(i0));
        i3 = (int) Float.intBitsToFloat(arg2);
        i4 = ((api.com.google.android.material.carousel.CarouselLayoutManager) self).getParentTop();
        bits3 = Float.floatToRawIntBits(Float.intBitsToFloat(bits3) + Float.intBitsToFloat(i0));
        i5 = (int) Float.intBitsToFloat(bits3);
        i6 = ((api.com.google.android.material.carousel.CarouselLayoutManager) self).getParentBottom();
        o1 = self;
        o2 = arg1;
        ((api.androidx.recyclerview.widget.RecyclerView$LayoutManager) o1).layoutDecoratedWithMargins(o2, i3, i4, i5, i6);
        return;
    }

    /** addEnd(II)I */
    public static int addEnd(Object self, int arg1, int arg2) throws Throwable {
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.com.google.android.material.carousel.CarouselLayoutManager) self).isLayoutRtl();
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    arg1 = arg1 - arg2;
                    block = 3; continue;
                case 2:
                    arg1 = arg1 + arg2;
                case 3:
                    return arg1;
            }
        }
    }

    /** addStart(II)I */
    public static int addStart(Object self, int arg1, int arg2) throws Throwable {
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.com.google.android.material.carousel.CarouselLayoutManager) self).isLayoutRtl();
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    arg1 = arg1 + arg2;
                    block = 3; continue;
                case 2:
                    arg1 = arg1 - arg2;
                case 3:
                    return arg1;
            }
        }
    }

    /** addViewsEnd(Landroidx/recyclerview/widget/RecyclerView$Recycler;Landroidx/recyclerview/widget/RecyclerView$State;I)V */
    public static void addViewsEnd(Object self, Object arg1, Object arg2, int arg3) throws Throwable {
        Object o1 = null, o2 = null, o3 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.com.google.android.material.carousel.CarouselLayoutManager) self).calculateChildStartForFill(arg3);
                case 1:
                    i1 = ((api.androidx.recyclerview.widget.RecyclerView$State) arg2).getItemCount();
                    if (arg3 >= i1) { block = 8; continue; }
                case 2:
                    i1 = Float.floatToRawIntBits((float) i0);
                    o1 = ((api.com.google.android.material.carousel.CarouselLayoutManager) self).makeChildCalculations(arg1, Float.intBitsToFloat(i1), arg3);
                    i2 = Float.floatToRawIntBits(((api.com.google.android.material.carousel.CarouselLayoutManager$ChildCalculations) o1).locOffset);
                    o3 = ((api.com.google.android.material.carousel.CarouselLayoutManager$ChildCalculations) o1).range;
                    i2 = ((api.com.google.android.material.carousel.CarouselLayoutManager) self).isLocOffsetOutOfFillBoundsEnd(Float.intBitsToFloat(i2), o3);
                    if (i2 == 0) { block = 4; continue; }
                case 3:
                    block = 8; continue;
                case 4:
                    o2 = ((api.com.google.android.material.carousel.CarouselLayoutManager) self).currentKeylineState;
                    i2 = Float.floatToRawIntBits(((api.com.google.android.material.carousel.KeylineState) o2).getItemSize());
                    i2 = (int) Float.intBitsToFloat(i2);
                    i0 = ((api.com.google.android.material.carousel.CarouselLayoutManager) self).addEnd(i0, i2);
                    i2 = Float.floatToRawIntBits(((api.com.google.android.material.carousel.CarouselLayoutManager$ChildCalculations) o1).locOffset);
                    o3 = ((api.com.google.android.material.carousel.CarouselLayoutManager$ChildCalculations) o1).range;
                    i2 = ((api.com.google.android.material.carousel.CarouselLayoutManager) self).isLocOffsetOutOfFillBoundsStart(Float.intBitsToFloat(i2), o3);
                    if (i2 == 0) { block = 6; continue; }
                case 5:
                    block = 7; continue;
                case 6:
                    o2 = ((api.com.google.android.material.carousel.CarouselLayoutManager$ChildCalculations) o1).child;
                    i3 = -1;
                    i1 = Float.floatToRawIntBits(((api.com.google.android.material.carousel.CarouselLayoutManager$ChildCalculations) o1).locOffset);
                    ((api.com.google.android.material.carousel.CarouselLayoutManager) self).addAndLayoutView(o2, i3, Float.intBitsToFloat(i1));
                case 7:
                    arg3 = arg3 + 1;
                    block = 1; continue;
                case 8:
                    return;
            }
        }
    }

    /** addViewsStart(Landroidx/recyclerview/widget/RecyclerView$Recycler;I)V */
    public static void addViewsStart(Object self, Object arg1, int arg2) throws Throwable {
        Object o1 = null, o2 = null, o3 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.com.google.android.material.carousel.CarouselLayoutManager) self).calculateChildStartForFill(arg2);
                case 1:
                    if (arg2 < 0) { block = 8; continue; }
                case 2:
                    i1 = Float.floatToRawIntBits((float) i0);
                    o1 = ((api.com.google.android.material.carousel.CarouselLayoutManager) self).makeChildCalculations(arg1, Float.intBitsToFloat(i1), arg2);
                    i2 = Float.floatToRawIntBits(((api.com.google.android.material.carousel.CarouselLayoutManager$ChildCalculations) o1).locOffset);
                    o3 = ((api.com.google.android.material.carousel.CarouselLayoutManager$ChildCalculations) o1).range;
                    i2 = ((api.com.google.android.material.carousel.CarouselLayoutManager) self).isLocOffsetOutOfFillBoundsStart(Float.intBitsToFloat(i2), o3);
                    if (i2 == 0) { block = 4; continue; }
                case 3:
                    block = 8; continue;
                case 4:
                    o2 = ((api.com.google.android.material.carousel.CarouselLayoutManager) self).currentKeylineState;
                    i2 = Float.floatToRawIntBits(((api.com.google.android.material.carousel.KeylineState) o2).getItemSize());
                    i2 = (int) Float.intBitsToFloat(i2);
                    i0 = ((api.com.google.android.material.carousel.CarouselLayoutManager) self).addStart(i0, i2);
                    i2 = Float.floatToRawIntBits(((api.com.google.android.material.carousel.CarouselLayoutManager$ChildCalculations) o1).locOffset);
                    o3 = ((api.com.google.android.material.carousel.CarouselLayoutManager$ChildCalculations) o1).range;
                    i2 = ((api.com.google.android.material.carousel.CarouselLayoutManager) self).isLocOffsetOutOfFillBoundsEnd(Float.intBitsToFloat(i2), o3);
                    if (i2 == 0) { block = 6; continue; }
                case 5:
                    block = 7; continue;
                case 6:
                    o2 = ((api.com.google.android.material.carousel.CarouselLayoutManager$ChildCalculations) o1).child;
                    i3 = 0;
                    o3 = null;
                    i1 = Float.floatToRawIntBits(((api.com.google.android.material.carousel.CarouselLayoutManager$ChildCalculations) o1).locOffset);
                    ((api.com.google.android.material.carousel.CarouselLayoutManager) self).addAndLayoutView(o2, i3, Float.intBitsToFloat(i1));
                case 7:
                    arg2 = arg2 + -1;
                    block = 1; continue;
                case 8:
                    return;
            }
        }
    }

    /** calculateChildOffsetCenterForLocation(Landroid/view/View;FLcom/google/android/material/carousel/CarouselLayoutManager$KeylineRange;)F */
    public static float calculateChildOffsetCenterForLocation(Object self, Object arg1, float arg2, Object arg3) throws Throwable {
        int bits2 = Float.floatToRawIntBits(arg2);
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, iA1 = 0, iA3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.google.android.material.carousel.CarouselLayoutManager$KeylineRange) arg3).left;
                    i1 = Float.floatToRawIntBits(((api.com.google.android.material.carousel.KeylineState$Keyline) o0).locOffset);
                    o2 = ((api.com.google.android.material.carousel.CarouselLayoutManager$KeylineRange) arg3).right;
                    i3 = Float.floatToRawIntBits(((api.com.google.android.material.carousel.KeylineState$Keyline) o2).locOffset);
                    i0 = Float.floatToRawIntBits(((api.com.google.android.material.carousel.KeylineState$Keyline) o0).loc);
                    i2 = Float.floatToRawIntBits(((api.com.google.android.material.carousel.KeylineState$Keyline) o2).loc);
                    i0 = Float.floatToRawIntBits(api.com.google.android.material.animation.AnimationUtils.lerp(Float.intBitsToFloat(i1), Float.intBitsToFloat(i3), Float.intBitsToFloat(i0), Float.intBitsToFloat(i2), Float.intBitsToFloat(bits2)));
                    o1 = ((api.com.google.android.material.carousel.CarouselLayoutManager$KeylineRange) arg3).right;
                    o2 = ((api.com.google.android.material.carousel.CarouselLayoutManager) self).currentKeylineState;
                    o2 = ((api.com.google.android.material.carousel.KeylineState) o2).getFirstKeyline();
                    if (o1 == o2) { block = 2; continue; }
                case 1:
                    o1 = ((api.com.google.android.material.carousel.CarouselLayoutManager$KeylineRange) arg3).left;
                    o2 = ((api.com.google.android.material.carousel.CarouselLayoutManager) self).currentKeylineState;
                    o2 = ((api.com.google.android.material.carousel.KeylineState) o2).getLastKeyline();
                    if (o1 != o2) { block = 3; continue; }
                case 2:
                    arg1 = ((api.android.view.View) arg1).getLayoutParams();
                    arg1 = bridge.Runtime.cast(arg1, api.androidx.recyclerview.widget.RecyclerView$LayoutParams.class);
                    i1 = ((api.android.view.ViewGroup$MarginLayoutParams) arg1).rightMargin;
                    iA1 = ((api.android.view.ViewGroup$MarginLayoutParams) arg1).leftMargin;
                    i1 = i1 + iA1;
                    iA1 = Float.floatToRawIntBits((float) i1);
                    o1 = ((api.com.google.android.material.carousel.CarouselLayoutManager) self).currentKeylineState;
                    i1 = Float.floatToRawIntBits(((api.com.google.android.material.carousel.KeylineState) o1).getItemSize());
                    iA1 = Float.floatToRawIntBits(Float.intBitsToFloat(iA1) / Float.intBitsToFloat(i1));
                    arg3 = ((api.com.google.android.material.carousel.CarouselLayoutManager$KeylineRange) arg3).right;
                    i1 = Float.floatToRawIntBits(((api.com.google.android.material.carousel.KeylineState$Keyline) arg3).loc);
                    bits2 = Float.floatToRawIntBits(Float.intBitsToFloat(bits2) - Float.intBitsToFloat(i1));
                    i1 = 0x3f800000;
                    iA3 = Float.floatToRawIntBits(((api.com.google.android.material.carousel.KeylineState$Keyline) arg3).mask);
                    i1 = Float.floatToRawIntBits(Float.intBitsToFloat(i1) - Float.intBitsToFloat(iA3));
                    i1 = Float.floatToRawIntBits(Float.intBitsToFloat(i1) + Float.intBitsToFloat(iA1));
                    bits2 = Float.floatToRawIntBits(Float.intBitsToFloat(bits2) * Float.intBitsToFloat(i1));
                    i0 = Float.floatToRawIntBits(Float.intBitsToFloat(i0) + Float.intBitsToFloat(bits2));
                case 3:
                    return Float.intBitsToFloat(i0);
            }
        }
    }

    /** calculateChildStartForFill(I)I */
    public static int calculateChildStartForFill(Object self, int arg1) throws Throwable {
        Object o1 = null;
        int i0 = 0, i1 = 0;
        i0 = ((api.com.google.android.material.carousel.CarouselLayoutManager) self).getParentStart();
        i1 = ((api.com.google.android.material.carousel.CarouselLayoutManager) self).horizontalScrollOffset;
        i0 = i0 - i1;
        i0 = Float.floatToRawIntBits((float) i0);
        o1 = ((api.com.google.android.material.carousel.CarouselLayoutManager) self).currentKeylineState;
        i1 = Float.floatToRawIntBits(((api.com.google.android.material.carousel.KeylineState) o1).getItemSize());
        arg1 = Float.floatToRawIntBits((float) arg1);
        i1 = Float.floatToRawIntBits(Float.intBitsToFloat(i1) * Float.intBitsToFloat(arg1));
        arg1 = (int) Float.intBitsToFloat(i0);
        i0 = (int) Float.intBitsToFloat(i1);
        arg1 = ((api.com.google.android.material.carousel.CarouselLayoutManager) self).addEnd(arg1, i0);
        return arg1;
    }

    /** calculateEndHorizontalScroll(Landroidx/recyclerview/widget/RecyclerView$State;Lcom/google/android/material/carousel/KeylineStateList;)I */
    public static int calculateEndHorizontalScroll(Object self, Object arg1, Object arg2) throws Throwable {
        Object o1 = null;
        int i0 = 0, i1 = 0, i2 = 0, iA1 = 0, iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.com.google.android.material.carousel.CarouselLayoutManager) self).isLayoutRtl();
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    arg2 = ((api.com.google.android.material.carousel.KeylineStateList) arg2).getLeftState();
                    block = 3; continue;
                case 2:
                    arg2 = ((api.com.google.android.material.carousel.KeylineStateList) arg2).getRightState();
                case 3:
                    if (i0 == 0) { block = 5; continue; }
                case 4:
                    o1 = ((api.com.google.android.material.carousel.KeylineState) arg2).getFirstFocalKeyline();
                    block = 6; continue;
                case 5:
                    o1 = ((api.com.google.android.material.carousel.KeylineState) arg2).getLastFocalKeyline();
                case 6:
                    iA1 = ((api.androidx.recyclerview.widget.RecyclerView$State) arg1).getItemCount();
                    iA1 = iA1 + -1;
                    iA1 = Float.floatToRawIntBits((float) iA1);
                    iA2 = Float.floatToRawIntBits(((api.com.google.android.material.carousel.KeylineState) arg2).getItemSize());
                    iA1 = Float.floatToRawIntBits(Float.intBitsToFloat(iA1) * Float.intBitsToFloat(iA2));
                    iA2 = ((api.androidx.recyclerview.widget.RecyclerView$LayoutManager) self).getPaddingEnd();
                    iA2 = Float.floatToRawIntBits((float) iA2);
                    iA1 = Float.floatToRawIntBits(Float.intBitsToFloat(iA1) + Float.intBitsToFloat(iA2));
                    if (i0 == 0) { block = 8; continue; }
                case 7:
                    iA2 = -1082130432;
                    block = 9; continue;
                case 8:
                    iA2 = 0x3f800000;
                case 9:
                    iA1 = Float.floatToRawIntBits(Float.intBitsToFloat(iA1) * Float.intBitsToFloat(iA2));
                    iA2 = Float.floatToRawIntBits(((api.com.google.android.material.carousel.KeylineState$Keyline) o1).loc);
                    i0 = ((api.com.google.android.material.carousel.CarouselLayoutManager) self).getParentStart();
                    i0 = Float.floatToRawIntBits((float) i0);
                    iA2 = Float.floatToRawIntBits(Float.intBitsToFloat(iA2) - Float.intBitsToFloat(i0));
                    i0 = ((api.com.google.android.material.carousel.CarouselLayoutManager) self).getParentEnd();
                    i0 = Float.floatToRawIntBits((float) i0);
                    i1 = Float.floatToRawIntBits(((api.com.google.android.material.carousel.KeylineState$Keyline) o1).loc);
                    i0 = Float.floatToRawIntBits(Float.intBitsToFloat(i0) - Float.intBitsToFloat(i1));
                    i1 = Float.floatToRawIntBits(api.java.lang.Math.abs(Float.intBitsToFloat(iA2)));
                    i2 = Float.floatToRawIntBits(api.java.lang.Math.abs(Float.intBitsToFloat(iA1)));
                    i1 = bridge.Runtime.cmpl(Float.intBitsToFloat(i1), Float.intBitsToFloat(i2));
                    if (i1 <= 0) { block = 11; continue; }
                case 10:
                    iA1 = 0;
                    arg1 = null;
                    return iA1;
                case 11:
                    iA1 = Float.floatToRawIntBits(Float.intBitsToFloat(iA1) - Float.intBitsToFloat(iA2));
                    iA1 = Float.floatToRawIntBits(Float.intBitsToFloat(iA1) + Float.intBitsToFloat(i0));
                    iA1 = (int) Float.intBitsToFloat(iA1);
                    return iA1;
            }
        }
    }

    /** calculateShouldHorizontallyScrollBy(IIII)I */
    public static int calculateShouldHorizontallyScrollBy(int arg1, int arg2, int arg3, int arg4) throws Throwable {
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = arg2 + arg1;
                    if (i0 >= arg3) { block = 2; continue; }
                case 1:
                    arg3 = arg3 - arg2;
                    return arg3;
                case 2:
                    if (i0 <= arg4) { block = 4; continue; }
                case 3:
                    arg4 = arg4 - arg2;
                    return arg4;
                case 4:
                    return arg1;
            }
        }
    }

    /** calculateStartHorizontalScroll(Lcom/google/android/material/carousel/KeylineStateList;)I */
    public static int calculateStartHorizontalScroll(Object self, Object arg1) throws Throwable {
        Object o1 = null;
        int i0 = 0, i1 = 0, i2 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.com.google.android.material.carousel.CarouselLayoutManager) self).isLayoutRtl();
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    arg1 = ((api.com.google.android.material.carousel.KeylineStateList) arg1).getRightState();
                    block = 3; continue;
                case 2:
                    arg1 = ((api.com.google.android.material.carousel.KeylineStateList) arg1).getLeftState();
                case 3:
                    if (i0 == 0) { block = 5; continue; }
                case 4:
                    o1 = ((api.com.google.android.material.carousel.KeylineState) arg1).getLastFocalKeyline();
                    block = 6; continue;
                case 5:
                    o1 = ((api.com.google.android.material.carousel.KeylineState) arg1).getFirstFocalKeyline();
                case 6:
                    i2 = ((api.androidx.recyclerview.widget.RecyclerView$LayoutManager) self).getPaddingStart();
                    if (i0 == 0) { block = 8; continue; }
                case 7:
                    i0 = 1;
                    block = 9; continue;
                case 8:
                    i0 = -1;
                case 9:
                    i2 = i2 * i0;
                    i0 = Float.floatToRawIntBits((float) i2);
                    i1 = Float.floatToRawIntBits(((api.com.google.android.material.carousel.KeylineState$Keyline) o1).loc);
                    i1 = (int) Float.intBitsToFloat(i1);
                    iA1 = Float.floatToRawIntBits(((api.com.google.android.material.carousel.KeylineState) arg1).getItemSize());
                    i2 = 0x40000000;
                    iA1 = Float.floatToRawIntBits(Float.intBitsToFloat(iA1) / Float.intBitsToFloat(i2));
                    iA1 = (int) Float.intBitsToFloat(iA1);
                    iA1 = ((api.com.google.android.material.carousel.CarouselLayoutManager) self).addStart(i1, iA1);
                    i1 = ((api.com.google.android.material.carousel.CarouselLayoutManager) self).getParentStart();
                    i1 = Float.floatToRawIntBits((float) i1);
                    i0 = Float.floatToRawIntBits(Float.intBitsToFloat(i0) + Float.intBitsToFloat(i1));
                    iA1 = Float.floatToRawIntBits((float) iA1);
                    i0 = Float.floatToRawIntBits(Float.intBitsToFloat(i0) - Float.intBitsToFloat(iA1));
                    iA1 = (int) Float.intBitsToFloat(i0);
                    return iA1;
            }
        }
    }

    /** fill(Landroidx/recyclerview/widget/RecyclerView$Recycler;Landroidx/recyclerview/widget/RecyclerView$State;)V */
    public static void fill(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.com.google.android.material.carousel.CarouselLayoutManager) self).removeAndRecycleOutOfBoundsViews(arg1);
                    i0 = ((api.androidx.recyclerview.widget.RecyclerView$LayoutManager) self).getChildCount();
                    if (i0 != 0) { block = 2; continue; }
                case 1:
                    i0 = ((api.com.google.android.material.carousel.CarouselLayoutManager) self).currentFillStartPosition;
                    i0 = i0 + -1;
                    ((api.com.google.android.material.carousel.CarouselLayoutManager) self).addViewsStart(arg1, i0);
                    i0 = ((api.com.google.android.material.carousel.CarouselLayoutManager) self).currentFillStartPosition;
                    ((api.com.google.android.material.carousel.CarouselLayoutManager) self).addViewsEnd(arg1, arg2, i0);
                    block = 3; continue;
                case 2:
                    i0 = 0;
                    o0 = null;
                    o0 = ((api.androidx.recyclerview.widget.RecyclerView$LayoutManager) self).getChildAt(i0);
                    i0 = ((api.androidx.recyclerview.widget.RecyclerView$LayoutManager) self).getPosition(o0);
                    i1 = ((api.androidx.recyclerview.widget.RecyclerView$LayoutManager) self).getChildCount();
                    i1 = i1 + -1;
                    o1 = ((api.androidx.recyclerview.widget.RecyclerView$LayoutManager) self).getChildAt(i1);
                    i1 = ((api.androidx.recyclerview.widget.RecyclerView$LayoutManager) self).getPosition(o1);
                    i0 = i0 + -1;
                    ((api.com.google.android.material.carousel.CarouselLayoutManager) self).addViewsStart(arg1, i0);
                    i1 = i1 + 1;
                    ((api.com.google.android.material.carousel.CarouselLayoutManager) self).addViewsEnd(arg1, arg2, i1);
                case 3:
                    ((api.com.google.android.material.carousel.CarouselLayoutManager) self).validateChildOrderIfDebugging();
                    return;
            }
        }
    }

    /** getDecoratedCenterXWithMargins(Landroid/view/View;)F */
    public static float getDecoratedCenterXWithMargins(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int iA1 = 0;
        o0 = api.android.graphics.Rect.$allocate();
        ((api.android.graphics.Rect) o0).$init();
        ((api.androidx.recyclerview.widget.RecyclerView$LayoutManager) self).$parent$getDecoratedBoundsWithMargins(arg1, o0);
        iA1 = ((api.android.graphics.Rect) o0).centerX();
        iA1 = Float.floatToRawIntBits((float) iA1);
        return Float.intBitsToFloat(iA1);
    }

    /** getMaskedItemSizeForLocOffset(FLcom/google/android/material/carousel/CarouselLayoutManager$KeylineRange;)F */
    public static float getMaskedItemSizeForLocOffset(Object self, float arg1, Object arg2) throws Throwable {
        int bits1 = Float.floatToRawIntBits(arg1);
        Object o0 = null;
        int i0 = 0, i1 = 0, i2 = 0, iA2 = 0;
        o0 = ((api.com.google.android.material.carousel.CarouselLayoutManager$KeylineRange) arg2).left;
        i1 = Float.floatToRawIntBits(((api.com.google.android.material.carousel.KeylineState$Keyline) o0).maskedItemSize);
        arg2 = ((api.com.google.android.material.carousel.CarouselLayoutManager$KeylineRange) arg2).right;
        i2 = Float.floatToRawIntBits(((api.com.google.android.material.carousel.KeylineState$Keyline) arg2).maskedItemSize);
        i0 = Float.floatToRawIntBits(((api.com.google.android.material.carousel.KeylineState$Keyline) o0).locOffset);
        iA2 = Float.floatToRawIntBits(((api.com.google.android.material.carousel.KeylineState$Keyline) arg2).locOffset);
        bits1 = Float.floatToRawIntBits(api.com.google.android.material.animation.AnimationUtils.lerp(Float.intBitsToFloat(i1), Float.intBitsToFloat(i2), Float.intBitsToFloat(i0), Float.intBitsToFloat(iA2), Float.intBitsToFloat(bits1)));
        return Float.intBitsToFloat(bits1);
    }

    /** getParentBottom()I */
    public static int getParentBottom(Object self) throws Throwable {
        int i0 = 0, i1 = 0;
        i0 = ((api.androidx.recyclerview.widget.RecyclerView$LayoutManager) self).getHeight();
        i1 = ((api.androidx.recyclerview.widget.RecyclerView$LayoutManager) self).getPaddingBottom();
        i0 = i0 - i1;
        return i0;
    }

    /** getParentEnd()I */
    public static int getParentEnd(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.com.google.android.material.carousel.CarouselLayoutManager) self).isLayoutRtl();
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    i0 = 0;
                    o0 = null;
                    block = 3; continue;
                case 2:
                    i0 = ((api.androidx.recyclerview.widget.RecyclerView$LayoutManager) self).getWidth();
                case 3:
                    return i0;
            }
        }
    }

    /** getParentStart()I */
    public static int getParentStart(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.com.google.android.material.carousel.CarouselLayoutManager) self).isLayoutRtl();
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    i0 = ((api.androidx.recyclerview.widget.RecyclerView$LayoutManager) self).getWidth();
                    block = 3; continue;
                case 2:
                    i0 = 0;
                    o0 = null;
                case 3:
                    return i0;
            }
        }
    }

    /** getParentTop()I */
    public static int getParentTop(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.androidx.recyclerview.widget.RecyclerView$LayoutManager) self).getPaddingTop();
        return i0;
    }

    /** getScrollOffsetForPosition(Lcom/google/android/material/carousel/KeylineState;I)I */
    public static int getScrollOffsetForPosition(Object self, Object arg1, int arg2) throws Throwable {
        Object o0 = null, o2 = null;
        int i0 = 0, i1 = 0, i2 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.com.google.android.material.carousel.CarouselLayoutManager) self).isLayoutRtl();
                    i1 = 0x40000000;
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    i0 = ((api.com.google.android.material.carousel.CarouselLayoutManager) self).getContainerWidth();
                    i0 = Float.floatToRawIntBits((float) i0);
                    o2 = ((api.com.google.android.material.carousel.KeylineState) arg1).getLastFocalKeyline();
                    i2 = Float.floatToRawIntBits(((api.com.google.android.material.carousel.KeylineState$Keyline) o2).loc);
                    i0 = Float.floatToRawIntBits(Float.intBitsToFloat(i0) - Float.intBitsToFloat(i2));
                    arg2 = Float.floatToRawIntBits((float) arg2);
                    i2 = Float.floatToRawIntBits(((api.com.google.android.material.carousel.KeylineState) arg1).getItemSize());
                    arg2 = Float.floatToRawIntBits(Float.intBitsToFloat(arg2) * Float.intBitsToFloat(i2));
                    i0 = Float.floatToRawIntBits(Float.intBitsToFloat(i0) - Float.intBitsToFloat(arg2));
                    iA1 = Float.floatToRawIntBits(((api.com.google.android.material.carousel.KeylineState) arg1).getItemSize());
                    iA1 = Float.floatToRawIntBits(Float.intBitsToFloat(iA1) / Float.intBitsToFloat(i1));
                    i0 = Float.floatToRawIntBits(Float.intBitsToFloat(i0) - Float.intBitsToFloat(iA1));
                    iA1 = (int) Float.intBitsToFloat(i0);
                    return iA1;
                case 2:
                    arg2 = Float.floatToRawIntBits((float) arg2);
                    i0 = Float.floatToRawIntBits(((api.com.google.android.material.carousel.KeylineState) arg1).getItemSize());
                    arg2 = Float.floatToRawIntBits(Float.intBitsToFloat(arg2) * Float.intBitsToFloat(i0));
                    o0 = ((api.com.google.android.material.carousel.KeylineState) arg1).getFirstFocalKeyline();
                    i0 = Float.floatToRawIntBits(((api.com.google.android.material.carousel.KeylineState$Keyline) o0).loc);
                    arg2 = Float.floatToRawIntBits(Float.intBitsToFloat(arg2) - Float.intBitsToFloat(i0));
                    iA1 = Float.floatToRawIntBits(((api.com.google.android.material.carousel.KeylineState) arg1).getItemSize());
                    iA1 = Float.floatToRawIntBits(Float.intBitsToFloat(iA1) / Float.intBitsToFloat(i1));
                    arg2 = Float.floatToRawIntBits(Float.intBitsToFloat(arg2) + Float.intBitsToFloat(iA1));
                    iA1 = (int) Float.intBitsToFloat(arg2);
                    return iA1;
            }
        }
    }

    /** getSurroundingKeylineRange(Ljava/util/List;FZ)Lcom/google/android/material/carousel/CarouselLayoutManager$KeylineRange; */
    public static Object getSurroundingKeylineRange(Object arg1, float arg2, int arg3) throws Throwable {
        int bits1 = Float.floatToRawIntBits(arg2);
        Object o3 = null, o10 = null, oA1 = null, oA2 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0, i8 = 0, i9 = 0, i10 = 0, i11 = 0, i12 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = -1;
                    i1 = 0x7f7fffff;
                    i2 = -8388609;
                    i3 = 0;
                    o3 = null;
                    i6 = i0;
                    i7 = i6;
                    i8 = i7;
                    i9 = i8;
                    i4 = i2;
                    i5 = i3;
                    i2 = i1;
                    i3 = i2;
                case 1:
                    i10 = ((api.java.util.List) arg1).size();
                    if (i5 >= i10) { block = 16; continue; }
                case 2:
                    o10 = ((api.java.util.List) arg1).get(i5);
                    o10 = bridge.Runtime.cast(o10, api.com.google.android.material.carousel.KeylineState$Keyline.class);
                    if (arg3 == 0) { block = 4; continue; }
                case 3:
                    i10 = Float.floatToRawIntBits(((api.com.google.android.material.carousel.KeylineState$Keyline) o10).locOffset);
                    block = 5; continue;
                case 4:
                    i10 = Float.floatToRawIntBits(((api.com.google.android.material.carousel.KeylineState$Keyline) o10).loc);
                case 5:
                    i11 = Float.floatToRawIntBits(Float.intBitsToFloat(i10) - Float.intBitsToFloat(bits1));
                    i11 = Float.floatToRawIntBits(api.java.lang.Math.abs(Float.intBitsToFloat(i11)));
                    i12 = bridge.Runtime.cmpg(Float.intBitsToFloat(i10), Float.intBitsToFloat(bits1));
                    if (i12 > 0) { block = 8; continue; }
                case 6:
                    i12 = bridge.Runtime.cmpg(Float.intBitsToFloat(i11), Float.intBitsToFloat(i1));
                    if (i12 > 0) { block = 8; continue; }
                case 7:
                    i6 = i5;
                    i1 = i11;
                case 8:
                    i12 = bridge.Runtime.cmpl(Float.intBitsToFloat(i10), Float.intBitsToFloat(bits1));
                    if (i12 <= 0) { block = 11; continue; }
                case 9:
                    i12 = bridge.Runtime.cmpg(Float.intBitsToFloat(i11), Float.intBitsToFloat(i2));
                    if (i12 > 0) { block = 11; continue; }
                case 10:
                    i8 = i5;
                    i2 = i11;
                case 11:
                    i11 = bridge.Runtime.cmpg(Float.intBitsToFloat(i10), Float.intBitsToFloat(i3));
                    if (i11 > 0) { block = 13; continue; }
                case 12:
                    i7 = i5;
                    i3 = i10;
                case 13:
                    i11 = bridge.Runtime.cmpl(Float.intBitsToFloat(i10), Float.intBitsToFloat(i4));
                    if (i11 <= 0) { block = 15; continue; }
                case 14:
                    i9 = i5;
                    i4 = i10;
                case 15:
                    i5 = i5 + 1;
                    block = 1; continue;
                case 16:
                    if (i6 != i0) { block = 18; continue; }
                case 17:
                    i6 = i7;
                case 18:
                    if (i8 != i0) { block = 20; continue; }
                case 19:
                    i8 = i9;
                case 20:
                    oA1 = api.com.google.android.material.carousel.CarouselLayoutManager$KeylineRange.$allocate();
                    oA2 = ((api.java.util.List) arg1).get(i6);
                    oA2 = bridge.Runtime.cast(oA2, api.com.google.android.material.carousel.KeylineState$Keyline.class);
                    arg1 = ((api.java.util.List) arg1).get(i8);
                    arg1 = bridge.Runtime.cast(arg1, api.com.google.android.material.carousel.KeylineState$Keyline.class);
                    ((api.com.google.android.material.carousel.CarouselLayoutManager$KeylineRange) oA1).$init(oA2, arg1);
                    return oA1;
            }
        }
    }

    /** isLayoutRtl()Z */
    public static int isLayoutRtl(Object self) throws Throwable {
        Object o1 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.androidx.recyclerview.widget.RecyclerView$LayoutManager) self).getLayoutDirection();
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

    /** isLocOffsetOutOfFillBoundsEnd(FLcom/google/android/material/carousel/CarouselLayoutManager$KeylineRange;)Z */
    public static int isLocOffsetOutOfFillBoundsEnd(Object self, float arg1, Object arg2) throws Throwable {
        int bits1 = Float.floatToRawIntBits(arg1);
        Object o0 = null;
        int i0 = 0, i1 = 0, iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    iA2 = Float.floatToRawIntBits(((api.com.google.android.material.carousel.CarouselLayoutManager) self).getMaskedItemSizeForLocOffset(Float.intBitsToFloat(bits1), arg2));
                    bits1 = (int) Float.intBitsToFloat(bits1);
                    i0 = 0x40000000;
                    iA2 = Float.floatToRawIntBits(Float.intBitsToFloat(iA2) / Float.intBitsToFloat(i0));
                    iA2 = (int) Float.intBitsToFloat(iA2);
                    bits1 = ((api.com.google.android.material.carousel.CarouselLayoutManager) self).addStart(bits1, iA2);
                    iA2 = ((api.com.google.android.material.carousel.CarouselLayoutManager) self).isLayoutRtl();
                    i0 = 0;
                    o0 = null;
                    i1 = 1;
                    if (iA2 == 0) { block = 3; continue; }
                case 1:
                    if (bits1 >= 0) { block = 5; continue; }
                case 2:
                    i0 = i1;
                    block = 5; continue;
                case 3:
                    iA2 = ((api.com.google.android.material.carousel.CarouselLayoutManager) self).getContainerWidth();
                    if (bits1 <= iA2) { block = 5; continue; }
                case 4:
                    block = 2; continue;
                case 5:
                    return i0;
            }
        }
    }

    /** isLocOffsetOutOfFillBoundsStart(FLcom/google/android/material/carousel/CarouselLayoutManager$KeylineRange;)Z */
    public static int isLocOffsetOutOfFillBoundsStart(Object self, float arg1, Object arg2) throws Throwable {
        int bits1 = Float.floatToRawIntBits(arg1);
        Object o0 = null;
        int i0 = 0, i1 = 0, iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    iA2 = Float.floatToRawIntBits(((api.com.google.android.material.carousel.CarouselLayoutManager) self).getMaskedItemSizeForLocOffset(Float.intBitsToFloat(bits1), arg2));
                    bits1 = (int) Float.intBitsToFloat(bits1);
                    i0 = 0x40000000;
                    iA2 = Float.floatToRawIntBits(Float.intBitsToFloat(iA2) / Float.intBitsToFloat(i0));
                    iA2 = (int) Float.intBitsToFloat(iA2);
                    bits1 = ((api.com.google.android.material.carousel.CarouselLayoutManager) self).addEnd(bits1, iA2);
                    iA2 = ((api.com.google.android.material.carousel.CarouselLayoutManager) self).isLayoutRtl();
                    i0 = 0;
                    o0 = null;
                    i1 = 1;
                    if (iA2 == 0) { block = 3; continue; }
                case 1:
                    iA2 = ((api.com.google.android.material.carousel.CarouselLayoutManager) self).getContainerWidth();
                    if (bits1 <= iA2) { block = 5; continue; }
                case 2:
                    i0 = i1;
                    block = 5; continue;
                case 3:
                    if (bits1 >= 0) { block = 5; continue; }
                case 4:
                    block = 2; continue;
                case 5:
                    return i0;
            }
        }
    }

    /** logChildrenIfDebugging()V */
    public static void logChildrenIfDebugging(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o4 = null, o5 = null;
        int i0 = 0, i2 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.com.google.android.material.carousel.CarouselLayoutManager) self).isDebuggingEnabled;
                    if (i0 != 0) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    i0 = 3;
                    o1 = "CarouselLayoutManager";
                    i0 = api.android.util.Log.isLoggable(o1, i0);
                    if (i0 == 0) { block = 7; continue; }
                case 3:
                    o0 = "internal representation of views on the screen";
                    api.android.util.Log.d(o1, o0);
                    i0 = 0;
                    o0 = null;
                case 4:
                    i2 = ((api.androidx.recyclerview.widget.RecyclerView$LayoutManager) self).getChildCount();
                    if (i0 >= i2) { block = 6; continue; }
                case 5:
                    o2 = ((api.androidx.recyclerview.widget.RecyclerView$LayoutManager) self).getChildAt(i0);
                    i3 = Float.floatToRawIntBits(((api.com.google.android.material.carousel.CarouselLayoutManager) self).getDecoratedCenterXWithMargins(o2));
                    o4 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o4).$init();
                    o5 = "item position ";
                    ((api.java.lang.StringBuilder) o4).append(o5);
                    i2 = ((api.androidx.recyclerview.widget.RecyclerView$LayoutManager) self).getPosition(o2);
                    ((api.java.lang.StringBuilder) o4).append(i2);
                    o2 = ", center:";
                    ((api.java.lang.StringBuilder) o4).append(o2);
                    ((api.java.lang.StringBuilder) o4).append(Float.intBitsToFloat(i3));
                    o2 = ", child index:";
                    ((api.java.lang.StringBuilder) o4).append(o2);
                    ((api.java.lang.StringBuilder) o4).append(i0);
                    o2 = ((api.java.lang.StringBuilder) o4).$toString();
                    api.android.util.Log.d(o1, o2);
                    i0 = i0 + 1;
                    block = 4; continue;
                case 6:
                    o0 = "==============";
                    api.android.util.Log.d(o1, o0);
                case 7:
                    return;
            }
        }
    }

    /** makeChildCalculations(Landroidx/recyclerview/widget/RecyclerView$Recycler;FI)Lcom/google/android/material/carousel/CarouselLayoutManager$ChildCalculations; */
    public static Object makeChildCalculations(Object self, Object arg1, float arg2, int arg3) throws Throwable {
        int bits2 = Float.floatToRawIntBits(arg2);
        Object o0 = null, oA2 = null, oA3 = null;
        int i0 = 0, i1 = 0;
        o0 = ((api.com.google.android.material.carousel.CarouselLayoutManager) self).currentKeylineState;
        i0 = Float.floatToRawIntBits(((api.com.google.android.material.carousel.KeylineState) o0).getItemSize());
        i1 = 0x40000000;
        i0 = Float.floatToRawIntBits(Float.intBitsToFloat(i0) / Float.intBitsToFloat(i1));
        arg1 = ((api.androidx.recyclerview.widget.RecyclerView$Recycler) arg1).getViewForPosition(arg3);
        arg3 = 0;
        oA3 = null;
        ((api.com.google.android.material.carousel.CarouselLayoutManager) self).measureChildWithMargins(arg1, arg3, arg3);
        bits2 = (int) Float.intBitsToFloat(bits2);
        i0 = (int) Float.intBitsToFloat(i0);
        bits2 = ((api.com.google.android.material.carousel.CarouselLayoutManager) self).addEnd(bits2, i0);
        o0 = ((api.com.google.android.material.carousel.CarouselLayoutManager) self).currentKeylineState;
        o0 = ((api.com.google.android.material.carousel.KeylineState) o0).getKeylines();
        bits2 = Float.floatToRawIntBits((float) bits2);
        oA3 = api.com.google.android.material.carousel.CarouselLayoutManager.getSurroundingKeylineRange(o0, Float.intBitsToFloat(bits2), arg3);
        i0 = Float.floatToRawIntBits(((api.com.google.android.material.carousel.CarouselLayoutManager) self).calculateChildOffsetCenterForLocation(arg1, Float.intBitsToFloat(bits2), oA3));
        ((api.com.google.android.material.carousel.CarouselLayoutManager) self).updateChildMaskForLocation(arg1, Float.intBitsToFloat(bits2), oA3);
        oA2 = api.com.google.android.material.carousel.CarouselLayoutManager$ChildCalculations.$allocate();
        ((api.com.google.android.material.carousel.CarouselLayoutManager$ChildCalculations) oA2).$init(arg1, Float.intBitsToFloat(i0), oA3);
        return oA2;
    }

    /** offsetChildLeftAndRight(Landroid/view/View;FFLandroid/graphics/Rect;)V */
    public static void offsetChildLeftAndRight(Object self, Object arg1, float arg2, float arg3, Object arg4) throws Throwable {
        int bits2 = Float.floatToRawIntBits(arg2);
        int bits3 = Float.floatToRawIntBits(arg3);
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0;
        bits2 = (int) Float.intBitsToFloat(bits2);
        i0 = (int) Float.intBitsToFloat(bits3);
        bits2 = ((api.com.google.android.material.carousel.CarouselLayoutManager) self).addEnd(bits2, i0);
        o0 = ((api.com.google.android.material.carousel.CarouselLayoutManager) self).currentKeylineState;
        o0 = ((api.com.google.android.material.carousel.KeylineState) o0).getKeylines();
        bits2 = Float.floatToRawIntBits((float) bits2);
        i1 = 0;
        o1 = null;
        o0 = api.com.google.android.material.carousel.CarouselLayoutManager.getSurroundingKeylineRange(o0, Float.intBitsToFloat(bits2), i1);
        i1 = Float.floatToRawIntBits(((api.com.google.android.material.carousel.CarouselLayoutManager) self).calculateChildOffsetCenterForLocation(arg1, Float.intBitsToFloat(bits2), o0));
        ((api.com.google.android.material.carousel.CarouselLayoutManager) self).updateChildMaskForLocation(arg1, Float.intBitsToFloat(bits2), o0);
        ((api.androidx.recyclerview.widget.RecyclerView$LayoutManager) self).$parent$getDecoratedBoundsWithMargins(arg1, arg4);
        bits2 = ((api.android.graphics.Rect) arg4).left;
        bits2 = Float.floatToRawIntBits((float) bits2);
        bits2 = Float.floatToRawIntBits(Float.intBitsToFloat(bits2) + Float.intBitsToFloat(bits3));
        i1 = Float.floatToRawIntBits(Float.intBitsToFloat(i1) - Float.intBitsToFloat(bits2));
        bits2 = (int) Float.intBitsToFloat(i1);
        ((api.android.view.View) arg1).offsetLeftAndRight(bits2);
        return;
    }

    /** removeAndRecycleOutOfBoundsViews(Landroidx/recyclerview/widget/RecyclerView$Recycler;)V */
    public static void removeAndRecycleOutOfBoundsViews(Object self, Object arg1) throws Throwable {
        Object o0 = null, o3 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.androidx.recyclerview.widget.RecyclerView$LayoutManager) self).getChildCount();
                    i1 = 1;
                    if (i0 <= 0) { block = 3; continue; }
                case 1:
                    i0 = 0;
                    o0 = null;
                    o0 = ((api.androidx.recyclerview.widget.RecyclerView$LayoutManager) self).getChildAt(i0);
                    i2 = Float.floatToRawIntBits(((api.com.google.android.material.carousel.CarouselLayoutManager) self).getDecoratedCenterXWithMargins(o0));
                    o3 = ((api.com.google.android.material.carousel.CarouselLayoutManager) self).currentKeylineState;
                    o3 = ((api.com.google.android.material.carousel.KeylineState) o3).getKeylines();
                    o3 = api.com.google.android.material.carousel.CarouselLayoutManager.getSurroundingKeylineRange(o3, Float.intBitsToFloat(i2), i1);
                    i2 = ((api.com.google.android.material.carousel.CarouselLayoutManager) self).isLocOffsetOutOfFillBoundsStart(Float.intBitsToFloat(i2), o3);
                    if (i2 == 0) { block = 3; continue; }
                case 2:
                    ((api.androidx.recyclerview.widget.RecyclerView$LayoutManager) self).removeAndRecycleView(o0, arg1);
                    block = 0; continue;
                case 3:
                    i0 = ((api.androidx.recyclerview.widget.RecyclerView$LayoutManager) self).getChildCount();
                    i0 = i0 - i1;
                    if (i0 < 0) { block = 6; continue; }
                case 4:
                    i0 = ((api.androidx.recyclerview.widget.RecyclerView$LayoutManager) self).getChildCount();
                    i0 = i0 - i1;
                    o0 = ((api.androidx.recyclerview.widget.RecyclerView$LayoutManager) self).getChildAt(i0);
                    i2 = Float.floatToRawIntBits(((api.com.google.android.material.carousel.CarouselLayoutManager) self).getDecoratedCenterXWithMargins(o0));
                    o3 = ((api.com.google.android.material.carousel.CarouselLayoutManager) self).currentKeylineState;
                    o3 = ((api.com.google.android.material.carousel.KeylineState) o3).getKeylines();
                    o3 = api.com.google.android.material.carousel.CarouselLayoutManager.getSurroundingKeylineRange(o3, Float.intBitsToFloat(i2), i1);
                    i2 = ((api.com.google.android.material.carousel.CarouselLayoutManager) self).isLocOffsetOutOfFillBoundsEnd(Float.intBitsToFloat(i2), o3);
                    if (i2 == 0) { block = 6; continue; }
                case 5:
                    ((api.androidx.recyclerview.widget.RecyclerView$LayoutManager) self).removeAndRecycleView(o0, arg1);
                    block = 3; continue;
                case 6:
                    return;
            }
        }
    }

    /** scrollBy(ILandroidx/recyclerview/widget/RecyclerView$Recycler;Landroidx/recyclerview/widget/RecyclerView$State;)I */
    public static int scrollBy(Object self, int arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.androidx.recyclerview.widget.RecyclerView$LayoutManager) self).getChildCount();
                    i1 = 0;
                    o1 = null;
                    if (i0 == 0) { block = 7; continue; }
                case 1:
                    if (arg1 != 0) { block = 3; continue; }
                case 2:
                    block = 7; continue;
                case 3:
                    i0 = ((api.com.google.android.material.carousel.CarouselLayoutManager) self).horizontalScrollOffset;
                    i2 = ((api.com.google.android.material.carousel.CarouselLayoutManager) self).minHorizontalScroll;
                    i3 = ((api.com.google.android.material.carousel.CarouselLayoutManager) self).maxHorizontalScroll;
                    arg1 = api.com.google.android.material.carousel.CarouselLayoutManager.calculateShouldHorizontallyScrollBy(arg1, i0, i2, i3);
                    i0 = ((api.com.google.android.material.carousel.CarouselLayoutManager) self).horizontalScrollOffset;
                    i0 = i0 + arg1;
                    ((api.com.google.android.material.carousel.CarouselLayoutManager) self).horizontalScrollOffset = i0;
                    ((api.com.google.android.material.carousel.CarouselLayoutManager) self).updateCurrentKeylineStateForScrollOffset();
                    o0 = ((api.com.google.android.material.carousel.CarouselLayoutManager) self).currentKeylineState;
                    i0 = Float.floatToRawIntBits(((api.com.google.android.material.carousel.KeylineState) o0).getItemSize());
                    i2 = 0x40000000;
                    i0 = Float.floatToRawIntBits(Float.intBitsToFloat(i0) / Float.intBitsToFloat(i2));
                    o2 = ((api.androidx.recyclerview.widget.RecyclerView$LayoutManager) self).getChildAt(i1);
                    i2 = ((api.androidx.recyclerview.widget.RecyclerView$LayoutManager) self).getPosition(o2);
                    i2 = ((api.com.google.android.material.carousel.CarouselLayoutManager) self).calculateChildStartForFill(i2);
                    o3 = api.android.graphics.Rect.$allocate();
                    ((api.android.graphics.Rect) o3).$init();
                case 4:
                    i4 = ((api.androidx.recyclerview.widget.RecyclerView$LayoutManager) self).getChildCount();
                    if (i1 >= i4) { block = 6; continue; }
                case 5:
                    o4 = ((api.androidx.recyclerview.widget.RecyclerView$LayoutManager) self).getChildAt(i1);
                    i5 = Float.floatToRawIntBits((float) i2);
                    ((api.com.google.android.material.carousel.CarouselLayoutManager) self).offsetChildLeftAndRight(o4, Float.intBitsToFloat(i5), Float.intBitsToFloat(i0), o3);
                    o4 = ((api.com.google.android.material.carousel.CarouselLayoutManager) self).currentKeylineState;
                    i4 = Float.floatToRawIntBits(((api.com.google.android.material.carousel.KeylineState) o4).getItemSize());
                    i4 = (int) Float.intBitsToFloat(i4);
                    i2 = ((api.com.google.android.material.carousel.CarouselLayoutManager) self).addEnd(i2, i4);
                    i1 = i1 + 1;
                    block = 4; continue;
                case 6:
                    ((api.com.google.android.material.carousel.CarouselLayoutManager) self).fill(arg2, arg3);
                    return arg1;
                case 7:
                    return i1;
            }
        }
    }

    /** updateChildMaskForLocation(Landroid/view/View;FLcom/google/android/material/carousel/CarouselLayoutManager$KeylineRange;)V */
    public static void updateChildMaskForLocation(Object self, Object arg1, float arg2, Object arg3) throws Throwable {
        int bits2 = Float.floatToRawIntBits(arg2);
        Object o0 = null;
        int i0 = 0, i1 = 0, i2 = 0, iA3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = (arg1 instanceof api.com.google.android.material.carousel.Maskable ? 1 : 0);
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    o0 = ((api.com.google.android.material.carousel.CarouselLayoutManager$KeylineRange) arg3).left;
                    i1 = Float.floatToRawIntBits(((api.com.google.android.material.carousel.KeylineState$Keyline) o0).mask);
                    arg3 = ((api.com.google.android.material.carousel.CarouselLayoutManager$KeylineRange) arg3).right;
                    i2 = Float.floatToRawIntBits(((api.com.google.android.material.carousel.KeylineState$Keyline) arg3).mask);
                    i0 = Float.floatToRawIntBits(((api.com.google.android.material.carousel.KeylineState$Keyline) o0).loc);
                    iA3 = Float.floatToRawIntBits(((api.com.google.android.material.carousel.KeylineState$Keyline) arg3).loc);
                    bits2 = Float.floatToRawIntBits(api.com.google.android.material.animation.AnimationUtils.lerp(Float.intBitsToFloat(i1), Float.intBitsToFloat(i2), Float.intBitsToFloat(i0), Float.intBitsToFloat(iA3), Float.intBitsToFloat(bits2)));
                    arg1 = bridge.Runtime.cast(arg1, api.com.google.android.material.carousel.Maskable.class);
                    ((api.com.google.android.material.carousel.Maskable) arg1).setMaskXPercentage(Float.intBitsToFloat(bits2));
                case 2:
                    return;
            }
        }
    }

    /** updateCurrentKeylineStateForScrollOffset()V */
    public static void updateCurrentKeylineStateForScrollOffset(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.com.google.android.material.carousel.CarouselLayoutManager) self).maxHorizontalScroll;
                    i1 = ((api.com.google.android.material.carousel.CarouselLayoutManager) self).minHorizontalScroll;
                    if (i0 > i1) { block = 5; continue; }
                case 1:
                    i0 = ((api.com.google.android.material.carousel.CarouselLayoutManager) self).isLayoutRtl();
                    if (i0 == 0) { block = 3; continue; }
                case 2:
                    o0 = ((api.com.google.android.material.carousel.CarouselLayoutManager) self).keylineStateList;
                    o0 = ((api.com.google.android.material.carousel.KeylineStateList) o0).getRightState();
                    block = 4; continue;
                case 3:
                    o0 = ((api.com.google.android.material.carousel.CarouselLayoutManager) self).keylineStateList;
                    o0 = ((api.com.google.android.material.carousel.KeylineStateList) o0).getLeftState();
                case 4:
                    ((api.com.google.android.material.carousel.CarouselLayoutManager) self).currentKeylineState = o0;
                    block = 6; continue;
                case 5:
                    o2 = ((api.com.google.android.material.carousel.CarouselLayoutManager) self).keylineStateList;
                    i3 = ((api.com.google.android.material.carousel.CarouselLayoutManager) self).horizontalScrollOffset;
                    i3 = Float.floatToRawIntBits((float) i3);
                    i1 = Float.floatToRawIntBits((float) i1);
                    i0 = Float.floatToRawIntBits((float) i0);
                    o0 = ((api.com.google.android.material.carousel.KeylineStateList) o2).getShiftedState(Float.intBitsToFloat(i3), Float.intBitsToFloat(i1), Float.intBitsToFloat(i0));
                    ((api.com.google.android.material.carousel.CarouselLayoutManager) self).currentKeylineState = o0;
                case 6:
                    o0 = ((api.com.google.android.material.carousel.CarouselLayoutManager) self).debugItemDecoration;
                    o1 = ((api.com.google.android.material.carousel.CarouselLayoutManager) self).currentKeylineState;
                    o1 = ((api.com.google.android.material.carousel.KeylineState) o1).getKeylines();
                    ((api.com.google.android.material.carousel.CarouselLayoutManager$DebugItemDecoration) o0).setKeylines(o1);
                    return;
            }
        }
    }

    /** validateChildOrderIfDebugging()V */
    public static void validateChildOrderIfDebugging(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o4 = null, o5 = null, o6 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.com.google.android.material.carousel.CarouselLayoutManager) self).isDebuggingEnabled;
                    if (i0 == 0) { block = 8; continue; }
                case 1:
                    i0 = ((api.androidx.recyclerview.widget.RecyclerView$LayoutManager) self).getChildCount();
                    i1 = 1;
                    if (i0 >= i1) { block = 3; continue; }
                case 2:
                    block = 8; continue;
                case 3:
                    i0 = 0;
                    o0 = null;
                case 4:
                    i2 = ((api.androidx.recyclerview.widget.RecyclerView$LayoutManager) self).getChildCount();
                    i2 = i2 - i1;
                    if (i0 >= i2) { block = 8; continue; }
                case 5:
                    o2 = ((api.androidx.recyclerview.widget.RecyclerView$LayoutManager) self).getChildAt(i0);
                    i2 = ((api.androidx.recyclerview.widget.RecyclerView$LayoutManager) self).getPosition(o2);
                    i3 = i0 + 1;
                    o4 = ((api.androidx.recyclerview.widget.RecyclerView$LayoutManager) self).getChildAt(i3);
                    i4 = ((api.androidx.recyclerview.widget.RecyclerView$LayoutManager) self).getPosition(o4);
                    if (i2 > i4) { block = 7; continue; }
                case 6:
                    i0 = i3;
                    block = 4; continue;
                case 7:
                    ((api.com.google.android.material.carousel.CarouselLayoutManager) self).logChildrenIfDebugging();
                    o1 = api.java.lang.IllegalStateException.$allocate();
                    o5 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o5).$init();
                    o6 = "Detected invalid child order. Child at index [";
                    ((api.java.lang.StringBuilder) o5).append(o6);
                    ((api.java.lang.StringBuilder) o5).append(i0);
                    o0 = "] had adapter position [";
                    ((api.java.lang.StringBuilder) o5).append(o0);
                    ((api.java.lang.StringBuilder) o5).append(i2);
                    o2 = "] and child at index [";
                    ((api.java.lang.StringBuilder) o5).append(o2);
                    ((api.java.lang.StringBuilder) o5).append(i3);
                    ((api.java.lang.StringBuilder) o5).append(o0);
                    ((api.java.lang.StringBuilder) o5).append(i4);
                    o0 = "].";
                    ((api.java.lang.StringBuilder) o5).append(o0);
                    o0 = ((api.java.lang.StringBuilder) o5).$toString();
                    ((api.java.lang.IllegalStateException) o1).$init(o0);
                    throw (Throwable) o1;
                case 8:
                    return;
            }
        }
    }

    /** canScrollHorizontally()Z */
    public static int canScrollHorizontally(Object self) throws Throwable {
        int i0 = 0;
        i0 = 1;
        return i0;
    }

    /** computeHorizontalScrollExtent(Landroidx/recyclerview/widget/RecyclerView$State;)I */
    public static int computeHorizontalScrollExtent(Object self, Object arg1) throws Throwable {
        int iA1 = 0;
        arg1 = ((api.com.google.android.material.carousel.CarouselLayoutManager) self).keylineStateList;
        arg1 = ((api.com.google.android.material.carousel.KeylineStateList) arg1).getDefaultState();
        iA1 = Float.floatToRawIntBits(((api.com.google.android.material.carousel.KeylineState) arg1).getItemSize());
        iA1 = (int) Float.intBitsToFloat(iA1);
        return iA1;
    }

    /** computeHorizontalScrollOffset(Landroidx/recyclerview/widget/RecyclerView$State;)I */
    public static int computeHorizontalScrollOffset(Object self, Object arg1) throws Throwable {
        int iA1 = 0;
        iA1 = ((api.com.google.android.material.carousel.CarouselLayoutManager) self).horizontalScrollOffset;
        return iA1;
    }

    /** computeHorizontalScrollRange(Landroidx/recyclerview/widget/RecyclerView$State;)I */
    public static int computeHorizontalScrollRange(Object self, Object arg1) throws Throwable {
        int i0 = 0, iA1 = 0;
        iA1 = ((api.com.google.android.material.carousel.CarouselLayoutManager) self).maxHorizontalScroll;
        i0 = ((api.com.google.android.material.carousel.CarouselLayoutManager) self).minHorizontalScroll;
        iA1 = iA1 - i0;
        return iA1;
    }

    /** generateDefaultLayoutParams()Landroidx/recyclerview/widget/RecyclerView$LayoutParams; */
    public static Object generateDefaultLayoutParams(Object self) throws Throwable {
        Object o0 = null;
        int i1 = 0;
        o0 = api.androidx.recyclerview.widget.RecyclerView$LayoutParams.$allocate();
        i1 = -2;
        ((api.androidx.recyclerview.widget.RecyclerView$LayoutParams) o0).$init(i1, i1);
        return o0;
    }

    /** getContainerWidth()I */
    public static int getContainerWidth(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.androidx.recyclerview.widget.RecyclerView$LayoutManager) self).getWidth();
        return i0;
    }

    /** getDecoratedBoundsWithMargins(Landroid/view/View;Landroid/graphics/Rect;)V */
    public static void getDecoratedBoundsWithMargins(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0, i2 = 0, iA1 = 0;
        ((api.androidx.recyclerview.widget.RecyclerView$LayoutManager) self).$parent$getDecoratedBoundsWithMargins(arg1, arg2);
        iA1 = ((api.android.graphics.Rect) arg2).centerX();
        iA1 = Float.floatToRawIntBits((float) iA1);
        o0 = ((api.com.google.android.material.carousel.CarouselLayoutManager) self).currentKeylineState;
        o0 = ((api.com.google.android.material.carousel.KeylineState) o0).getKeylines();
        i1 = 1;
        o0 = api.com.google.android.material.carousel.CarouselLayoutManager.getSurroundingKeylineRange(o0, Float.intBitsToFloat(iA1), i1);
        iA1 = Float.floatToRawIntBits(((api.com.google.android.material.carousel.CarouselLayoutManager) self).getMaskedItemSizeForLocOffset(Float.intBitsToFloat(iA1), o0));
        i0 = ((api.android.graphics.Rect) arg2).width();
        i0 = Float.floatToRawIntBits((float) i0);
        i0 = Float.floatToRawIntBits(Float.intBitsToFloat(i0) - Float.intBitsToFloat(iA1));
        iA1 = 0x40000000;
        i0 = Float.floatToRawIntBits(Float.intBitsToFloat(i0) / Float.intBitsToFloat(iA1));
        iA1 = ((api.android.graphics.Rect) arg2).left;
        iA1 = Float.floatToRawIntBits((float) iA1);
        iA1 = Float.floatToRawIntBits(Float.intBitsToFloat(iA1) + Float.intBitsToFloat(i0));
        iA1 = (int) Float.intBitsToFloat(iA1);
        i1 = ((api.android.graphics.Rect) arg2).top;
        i2 = ((api.android.graphics.Rect) arg2).right;
        i2 = Float.floatToRawIntBits((float) i2);
        i2 = Float.floatToRawIntBits(Float.intBitsToFloat(i2) - Float.intBitsToFloat(i0));
        i0 = (int) Float.intBitsToFloat(i2);
        i2 = ((api.android.graphics.Rect) arg2).bottom;
        ((api.android.graphics.Rect) arg2).set(iA1, i1, i0, i2);
        return;
    }

    /** measureChildWithMargins(Landroid/view/View;II)V */
    public static void measureChildWithMargins(Object self, Object arg1, int arg2, int arg3) throws Throwable {
        Object o0 = null, o1 = null, oA2 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = (arg1 instanceof api.com.google.android.material.carousel.Maskable ? 1 : 0);
                    if (i0 == 0) { block = 5; continue; }
                case 1:
                    o0 = ((api.android.view.View) arg1).getLayoutParams();
                    o0 = bridge.Runtime.cast(o0, api.androidx.recyclerview.widget.RecyclerView$LayoutParams.class);
                    o1 = api.android.graphics.Rect.$allocate();
                    ((api.android.graphics.Rect) o1).$init();
                    ((api.androidx.recyclerview.widget.RecyclerView$LayoutManager) self).calculateItemDecorationsForChild(arg1, o1);
                    i2 = ((api.android.graphics.Rect) o1).left;
                    i3 = ((api.android.graphics.Rect) o1).right;
                    i2 = i2 + i3;
                    arg2 = arg2 + i2;
                    i2 = ((api.android.graphics.Rect) o1).top;
                    i1 = ((api.android.graphics.Rect) o1).bottom;
                    i2 = i2 + i1;
                    arg3 = arg3 + i2;
                    o1 = ((api.com.google.android.material.carousel.CarouselLayoutManager) self).keylineStateList;
                    if (o1 == null) { block = 3; continue; }
                case 2:
                    o1 = ((api.com.google.android.material.carousel.KeylineStateList) o1).getDefaultState();
                    i1 = Float.floatToRawIntBits(((api.com.google.android.material.carousel.KeylineState) o1).getItemSize());
                    block = 4; continue;
                case 3:
                    i1 = ((api.android.view.ViewGroup$MarginLayoutParams) o0).width;
                    i1 = Float.floatToRawIntBits((float) i1);
                case 4:
                    i2 = ((api.androidx.recyclerview.widget.RecyclerView$LayoutManager) self).getWidth();
                    i3 = ((api.androidx.recyclerview.widget.RecyclerView$LayoutManager) self).getWidthMode();
                    i4 = ((api.androidx.recyclerview.widget.RecyclerView$LayoutManager) self).getPaddingLeft();
                    i5 = ((api.androidx.recyclerview.widget.RecyclerView$LayoutManager) self).getPaddingRight();
                    i4 = i4 + i5;
                    i5 = ((api.android.view.ViewGroup$MarginLayoutParams) o0).leftMargin;
                    i4 = i4 + i5;
                    i5 = ((api.android.view.ViewGroup$MarginLayoutParams) o0).rightMargin;
                    i4 = i4 + i5;
                    i4 = i4 + arg2;
                    arg2 = (int) Float.intBitsToFloat(i1);
                    i1 = ((api.com.google.android.material.carousel.CarouselLayoutManager) self).canScrollHorizontally();
                    arg2 = api.androidx.recyclerview.widget.RecyclerView$LayoutManager.getChildMeasureSpec(i2, i3, i4, arg2, i1);
                    i1 = ((api.androidx.recyclerview.widget.RecyclerView$LayoutManager) self).getHeight();
                    i2 = ((api.androidx.recyclerview.widget.RecyclerView$LayoutManager) self).getHeightMode();
                    i3 = ((api.androidx.recyclerview.widget.RecyclerView$LayoutManager) self).getPaddingTop();
                    i4 = ((api.androidx.recyclerview.widget.RecyclerView$LayoutManager) self).getPaddingBottom();
                    i3 = i3 + i4;
                    i4 = ((api.android.view.ViewGroup$MarginLayoutParams) o0).topMargin;
                    i3 = i3 + i4;
                    i4 = ((api.android.view.ViewGroup$MarginLayoutParams) o0).bottomMargin;
                    i3 = i3 + i4;
                    i3 = i3 + arg3;
                    arg3 = ((api.android.view.ViewGroup$MarginLayoutParams) o0).height;
                    i0 = ((api.androidx.recyclerview.widget.RecyclerView$LayoutManager) self).canScrollVertically();
                    arg3 = api.androidx.recyclerview.widget.RecyclerView$LayoutManager.getChildMeasureSpec(i1, i2, i3, arg3, i0);
                    ((api.android.view.View) arg1).measure(arg2, arg3);
                    return;
                case 5:
                    arg1 = api.java.lang.IllegalStateException.$allocate();
                    oA2 = "All children of a RecyclerView using CarouselLayoutManager must use MaskableFrameLayout as their root ViewGroup.";
                    ((api.java.lang.IllegalStateException) arg1).$init(oA2);
                    throw (Throwable) arg1;
            }
        }
    }

    /** onInitializeAccessibilityEvent(Landroid/view/accessibility/AccessibilityEvent;)V */
    public static void onInitializeAccessibilityEvent(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.androidx.recyclerview.widget.RecyclerView$LayoutManager) self).$parent$onInitializeAccessibilityEvent(arg1);
                    i0 = ((api.androidx.recyclerview.widget.RecyclerView$LayoutManager) self).getChildCount();
                    if (i0 <= 0) { block = 2; continue; }
                case 1:
                    i0 = 0;
                    o0 = null;
                    o0 = ((api.androidx.recyclerview.widget.RecyclerView$LayoutManager) self).getChildAt(i0);
                    i0 = ((api.androidx.recyclerview.widget.RecyclerView$LayoutManager) self).getPosition(o0);
                    ((api.android.view.accessibility.AccessibilityRecord) arg1).setFromIndex(i0);
                    i0 = ((api.androidx.recyclerview.widget.RecyclerView$LayoutManager) self).getChildCount();
                    i0 = i0 + -1;
                    o0 = ((api.androidx.recyclerview.widget.RecyclerView$LayoutManager) self).getChildAt(i0);
                    i0 = ((api.androidx.recyclerview.widget.RecyclerView$LayoutManager) self).getPosition(o0);
                    ((api.android.view.accessibility.AccessibilityRecord) arg1).setToIndex(i0);
                case 2:
                    return;
            }
        }
    }

    /** onLayoutChildren(Landroidx/recyclerview/widget/RecyclerView$Recycler;Landroidx/recyclerview/widget/RecyclerView$State;)V */
    public static void onLayoutChildren(Object self, Object arg1, Object arg2) throws Throwable {
        Object o1 = null, o2 = null, o3 = null, o4 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.androidx.recyclerview.widget.RecyclerView$State) arg2).getItemCount();
                    i1 = 0;
                    o1 = null;
                    if (i0 > 0) { block = 2; continue; }
                case 1:
                    ((api.androidx.recyclerview.widget.RecyclerView$LayoutManager) self).removeAndRecycleAllViews(arg1);
                    ((api.com.google.android.material.carousel.CarouselLayoutManager) self).currentFillStartPosition = i1;
                    return;
                case 2:
                    i0 = ((api.com.google.android.material.carousel.CarouselLayoutManager) self).isLayoutRtl();
                    o2 = ((api.com.google.android.material.carousel.CarouselLayoutManager) self).keylineStateList;
                    if (o2 != null) { block = 4; continue; }
                case 3:
                    i2 = 1;
                    block = 5; continue;
                case 4:
                    i2 = i1;
                case 5:
                    if (i2 == 0) { block = 9; continue; }
                case 6:
                    o3 = ((api.androidx.recyclerview.widget.RecyclerView$Recycler) arg1).getViewForPosition(i1);
                    ((api.com.google.android.material.carousel.CarouselLayoutManager) self).measureChildWithMargins(o3, i1, i1);
                    o4 = ((api.com.google.android.material.carousel.CarouselLayoutManager) self).carouselStrategy;
                    o3 = ((api.com.google.android.material.carousel.CarouselStrategy) o4).onFirstChildMeasuredWithMargins(self, o3);
                    if (i0 == 0) { block = 8; continue; }
                case 7:
                    o3 = api.com.google.android.material.carousel.KeylineState.reverse(o3);
                case 8:
                    o3 = api.com.google.android.material.carousel.KeylineStateList.from(self, o3);
                    ((api.com.google.android.material.carousel.CarouselLayoutManager) self).keylineStateList = o3;
                case 9:
                    o3 = ((api.com.google.android.material.carousel.CarouselLayoutManager) self).keylineStateList;
                    i3 = ((api.com.google.android.material.carousel.CarouselLayoutManager) self).calculateStartHorizontalScroll(o3);
                    o4 = ((api.com.google.android.material.carousel.CarouselLayoutManager) self).keylineStateList;
                    i4 = ((api.com.google.android.material.carousel.CarouselLayoutManager) self).calculateEndHorizontalScroll(arg2, o4);
                    if (i0 == 0) { block = 11; continue; }
                case 10:
                    i5 = i4;
                    block = 12; continue;
                case 11:
                    i5 = i3;
                case 12:
                    ((api.com.google.android.material.carousel.CarouselLayoutManager) self).minHorizontalScroll = i5;
                    if (i0 == 0) { block = 14; continue; }
                case 13:
                    i4 = i3;
                case 14:
                    ((api.com.google.android.material.carousel.CarouselLayoutManager) self).maxHorizontalScroll = i4;
                    if (i2 == 0) { block = 16; continue; }
                case 15:
                    ((api.com.google.android.material.carousel.CarouselLayoutManager) self).horizontalScrollOffset = i3;
                    block = 17; continue;
                case 16:
                    i0 = ((api.com.google.android.material.carousel.CarouselLayoutManager) self).horizontalScrollOffset;
                    i2 = api.com.google.android.material.carousel.CarouselLayoutManager.calculateShouldHorizontallyScrollBy(i1, i0, i5, i4);
                    i0 = i0 + i2;
                    ((api.com.google.android.material.carousel.CarouselLayoutManager) self).horizontalScrollOffset = i0;
                case 17:
                    i0 = ((api.com.google.android.material.carousel.CarouselLayoutManager) self).currentFillStartPosition;
                    i2 = ((api.androidx.recyclerview.widget.RecyclerView$State) arg2).getItemCount();
                    i0 = api.androidx.core.math.MathUtils.clamp(i0, i1, i2);
                    ((api.com.google.android.material.carousel.CarouselLayoutManager) self).currentFillStartPosition = i0;
                    ((api.com.google.android.material.carousel.CarouselLayoutManager) self).updateCurrentKeylineStateForScrollOffset();
                    ((api.androidx.recyclerview.widget.RecyclerView$LayoutManager) self).detachAndScrapAttachedViews(arg1);
                    ((api.com.google.android.material.carousel.CarouselLayoutManager) self).fill(arg1, arg2);
                    return;
            }
        }
    }

    /** onLayoutCompleted(Landroidx/recyclerview/widget/RecyclerView$State;)V */
    public static void onLayoutCompleted(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.androidx.recyclerview.widget.RecyclerView$LayoutManager) self).$parent$onLayoutCompleted(arg1);
                    iA1 = ((api.androidx.recyclerview.widget.RecyclerView$LayoutManager) self).getChildCount();
                    i0 = 0;
                    o0 = null;
                    if (iA1 != 0) { block = 2; continue; }
                case 1:
                    ((api.com.google.android.material.carousel.CarouselLayoutManager) self).currentFillStartPosition = i0;
                    block = 3; continue;
                case 2:
                    arg1 = ((api.androidx.recyclerview.widget.RecyclerView$LayoutManager) self).getChildAt(i0);
                    iA1 = ((api.androidx.recyclerview.widget.RecyclerView$LayoutManager) self).getPosition(arg1);
                    ((api.com.google.android.material.carousel.CarouselLayoutManager) self).currentFillStartPosition = iA1;
                case 3:
                    ((api.com.google.android.material.carousel.CarouselLayoutManager) self).validateChildOrderIfDebugging();
                    return;
            }
        }
    }

    /** requestChildRectangleOnScreen(Landroidx/recyclerview/widget/RecyclerView;Landroid/view/View;Landroid/graphics/Rect;ZZ)Z */
    public static int requestChildRectangleOnScreen(Object self, Object arg1, Object arg2, Object arg3, int arg4, int arg5) throws Throwable {
        Object oA4 = null;
        int iA1 = 0, iA2 = 0, iA3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg3 = ((api.com.google.android.material.carousel.CarouselLayoutManager) self).keylineStateList;
                    arg4 = 0;
                    oA4 = null;
                    if (arg3 != null) { block = 2; continue; }
                case 1:
                    return arg4;
                case 2:
                    arg3 = ((api.com.google.android.material.carousel.KeylineStateList) arg3).getDefaultState();
                    iA2 = ((api.androidx.recyclerview.widget.RecyclerView$LayoutManager) self).getPosition(arg2);
                    iA2 = ((api.com.google.android.material.carousel.CarouselLayoutManager) self).getScrollOffsetForPosition(arg3, iA2);
                    iA3 = ((api.com.google.android.material.carousel.CarouselLayoutManager) self).horizontalScrollOffset;
                    iA2 = iA2 - iA3;
                    if (arg5 != 0) { block = 5; continue; }
                case 3:
                    if (iA2 == 0) { block = 5; continue; }
                case 4:
                    ((api.androidx.recyclerview.widget.RecyclerView) arg1).scrollBy(iA2, arg4);
                    iA1 = 1;
                    return iA1;
                case 5:
                    return arg4;
            }
        }
    }

    /** scrollHorizontallyBy(ILandroidx/recyclerview/widget/RecyclerView$Recycler;Landroidx/recyclerview/widget/RecyclerView$State;)I */
    public static int scrollHorizontallyBy(Object self, int arg1, Object arg2, Object arg3) throws Throwable {
        Object oA1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.com.google.android.material.carousel.CarouselLayoutManager) self).canScrollHorizontally();
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    arg1 = ((api.com.google.android.material.carousel.CarouselLayoutManager) self).scrollBy(arg1, arg2, arg3);
                    block = 3; continue;
                case 2:
                    arg1 = 0;
                    oA1 = null;
                case 3:
                    return arg1;
            }
        }
    }

    /** scrollToPosition(I)V */
    public static void scrollToPosition(Object self, int arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.google.android.material.carousel.CarouselLayoutManager) self).keylineStateList;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    o0 = ((api.com.google.android.material.carousel.KeylineStateList) o0).getDefaultState();
                    i0 = ((api.com.google.android.material.carousel.CarouselLayoutManager) self).getScrollOffsetForPosition(o0, arg1);
                    ((api.com.google.android.material.carousel.CarouselLayoutManager) self).horizontalScrollOffset = i0;
                    i0 = ((api.androidx.recyclerview.widget.RecyclerView$LayoutManager) self).getItemCount();
                    i0 = i0 + -1;
                    i1 = 0;
                    o1 = null;
                    i0 = api.java.lang.Math.max(i1, i0);
                    arg1 = api.androidx.core.math.MathUtils.clamp(arg1, i1, i0);
                    ((api.com.google.android.material.carousel.CarouselLayoutManager) self).currentFillStartPosition = arg1;
                    ((api.com.google.android.material.carousel.CarouselLayoutManager) self).updateCurrentKeylineStateForScrollOffset();
                    ((api.androidx.recyclerview.widget.RecyclerView$LayoutManager) self).requestLayout();
                    return;
            }
        }
    }

    /** setCarouselStrategy(Lcom/google/android/material/carousel/CarouselStrategy;)V */
    public static void setCarouselStrategy(Object self, Object arg1) throws Throwable {
        int iA1 = 0;
        ((api.com.google.android.material.carousel.CarouselLayoutManager) self).carouselStrategy = arg1;
        iA1 = 0;
        arg1 = null;
        ((api.com.google.android.material.carousel.CarouselLayoutManager) self).keylineStateList = arg1;
        ((api.androidx.recyclerview.widget.RecyclerView$LayoutManager) self).requestLayout();
        return;
    }

    /** setDebuggingEnabled(Landroidx/recyclerview/widget/RecyclerView;Z)V */
    public static void setDebuggingEnabled(Object self, Object arg1, int arg2) throws Throwable {
        Object o0 = null, oA2 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.com.google.android.material.carousel.CarouselLayoutManager) self).isDebuggingEnabled = arg2;
                    o0 = ((api.com.google.android.material.carousel.CarouselLayoutManager) self).debugItemDecoration;
                    ((api.androidx.recyclerview.widget.RecyclerView) arg1).removeItemDecoration(o0);
                    if (arg2 == 0) { block = 2; continue; }
                case 1:
                    oA2 = ((api.com.google.android.material.carousel.CarouselLayoutManager) self).debugItemDecoration;
                    ((api.androidx.recyclerview.widget.RecyclerView) arg1).addItemDecoration(oA2);
                case 2:
                    ((api.androidx.recyclerview.widget.RecyclerView) arg1).invalidateItemDecorations();
                    return;
            }
        }
    }

    /** smoothScrollToPosition(Landroidx/recyclerview/widget/RecyclerView;Landroidx/recyclerview/widget/RecyclerView$State;I)V */
    public static void smoothScrollToPosition(Object self, Object arg1, Object arg2, int arg3) throws Throwable {
        arg2 = api.com.google.android.material.carousel.CarouselLayoutManager$1.$allocate();
        arg1 = ((api.android.view.View) arg1).getContext();
        ((api.com.google.android.material.carousel.CarouselLayoutManager$1) arg2).$init(self, arg1);
        ((api.androidx.recyclerview.widget.RecyclerView$SmoothScroller) arg2).setTargetPosition(arg3);
        ((api.androidx.recyclerview.widget.RecyclerView$LayoutManager) self).startSmoothScroll(arg2);
        return;
    }
}
