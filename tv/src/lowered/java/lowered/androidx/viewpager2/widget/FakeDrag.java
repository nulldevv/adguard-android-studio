package lowered.androidx.viewpager2.widget;

/** androidx.viewpager2.widget.FakeDrag */
public final class FakeDrag {
    public int mActualDraggedDistance;
    public long mFakeDragBeginTime;
    public int mMaximumVelocity;
    /** Landroidx/recyclerview/widget/RecyclerView; */
    public Object mRecyclerView;
    public float mRequestedDragDistance;
    /** Landroidx/viewpager2/widget/ScrollEventAdapter; */
    public Object mScrollEventAdapter;
    /** Landroid/view/VelocityTracker; */
    public Object mVelocityTracker;
    /** Landroidx/viewpager2/widget/ViewPager2; */
    public Object mViewPager;

    /** <init>(Landroidx/viewpager2/widget/ViewPager2;Landroidx/viewpager2/widget/ScrollEventAdapter;Landroidx/recyclerview/widget/RecyclerView;)V */
    public static void initialize(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        ((api.java.lang.Object) self).$init();
        ((api.androidx.viewpager2.widget.FakeDrag) self).mViewPager = arg1;
        ((api.androidx.viewpager2.widget.FakeDrag) self).mScrollEventAdapter = arg2;
        ((api.androidx.viewpager2.widget.FakeDrag) self).mRecyclerView = arg3;
        return;
    }

    /** addFakeMotionEvent(JIFF)V */
    public static void addFakeMotionEvent(Object self, long arg1, int arg2, float arg3, float arg4) throws Throwable {
        int bits3 = Float.floatToRawIntBits(arg3);
        int bits4 = Float.floatToRawIntBits(arg4);
        Object o7 = null, oA1 = null, oA2 = null;
        int i4 = 0, i5 = 0, i6 = 0, i7 = 0;
        long l0 = 0L, l2 = 0L;
        l0 = ((api.androidx.viewpager2.widget.FakeDrag) self).mFakeDragBeginTime;
        i7 = 0;
        o7 = null;
        l2 = arg1;
        i4 = arg2;
        i5 = bits3;
        i6 = bits4;
        oA1 = api.android.view.MotionEvent.obtain(l0, l2, i4, Float.intBitsToFloat(i5), Float.intBitsToFloat(i6), i7);
        oA2 = ((api.androidx.viewpager2.widget.FakeDrag) self).mVelocityTracker;
        ((api.android.view.VelocityTracker) oA2).addMovement(oA1);
        ((api.android.view.MotionEvent) oA1).recycle();
        return;
    }

    /** beginFakeVelocityTracker()V */
    public static void beginFakeVelocityTracker(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.viewpager2.widget.FakeDrag) self).mVelocityTracker;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    o0 = api.android.view.VelocityTracker.obtain();
                    ((api.androidx.viewpager2.widget.FakeDrag) self).mVelocityTracker = o0;
                    o0 = ((api.androidx.viewpager2.widget.FakeDrag) self).mViewPager;
                    o0 = ((api.android.view.View) o0).getContext();
                    o0 = api.android.view.ViewConfiguration.get(o0);
                    i0 = ((api.android.view.ViewConfiguration) o0).getScaledMaximumFlingVelocity();
                    ((api.androidx.viewpager2.widget.FakeDrag) self).mMaximumVelocity = i0;
                    block = 3; continue;
                case 2:
                    ((api.android.view.VelocityTracker) o0).clear();
                case 3:
                    return;
            }
        }
    }

    /** beginFakeDrag()Z */
    public static int beginFakeDrag(Object self) throws Throwable {
        Object o0 = null, o1 = null, o4 = null, o5 = null, o6 = null;
        int i0 = 0, i1 = 0, i4 = 0, i5 = 0, i6 = 0;
        long l0 = 0L, l2 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.viewpager2.widget.FakeDrag) self).mScrollEventAdapter;
                    i0 = ((api.androidx.viewpager2.widget.ScrollEventAdapter) o0).isDragging();
                    i1 = 0;
                    o1 = null;
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    return i1;
                case 2:
                    ((api.androidx.viewpager2.widget.FakeDrag) self).mActualDraggedDistance = i1;
                    i0 = Float.floatToRawIntBits((float) i1);
                    ((api.androidx.viewpager2.widget.FakeDrag) self).mRequestedDragDistance = Float.intBitsToFloat(i0);
                    l0 = api.android.os.SystemClock.uptimeMillis();
                    ((api.androidx.viewpager2.widget.FakeDrag) self).mFakeDragBeginTime = l0;
                    ((api.androidx.viewpager2.widget.FakeDrag) self).beginFakeVelocityTracker();
                    o0 = ((api.androidx.viewpager2.widget.FakeDrag) self).mScrollEventAdapter;
                    ((api.androidx.viewpager2.widget.ScrollEventAdapter) o0).notifyBeginFakeDrag();
                    o0 = ((api.androidx.viewpager2.widget.FakeDrag) self).mScrollEventAdapter;
                    i0 = ((api.androidx.viewpager2.widget.ScrollEventAdapter) o0).isIdle();
                    if (i0 != 0) { block = 4; continue; }
                case 3:
                    o0 = ((api.androidx.viewpager2.widget.FakeDrag) self).mRecyclerView;
                    ((api.androidx.recyclerview.widget.RecyclerView) o0).stopScroll();
                case 4:
                    l2 = ((api.androidx.viewpager2.widget.FakeDrag) self).mFakeDragBeginTime;
                    i5 = 0;
                    o5 = null;
                    i6 = 0;
                    o6 = null;
                    i4 = 0;
                    o4 = null;
                    o1 = self;
                    ((api.androidx.viewpager2.widget.FakeDrag) o1).addFakeMotionEvent(l2, i4, Float.intBitsToFloat(i5), Float.intBitsToFloat(i6));
                    i0 = 1;
                    return i0;
            }
        }
    }

    /** endFakeDrag()Z */
    public static int endFakeDrag(Object self) throws Throwable {
        Object o0 = null, o2 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.viewpager2.widget.FakeDrag) self).mScrollEventAdapter;
                    i0 = ((api.androidx.viewpager2.widget.ScrollEventAdapter) o0).isFakeDragging();
                    if (i0 != 0) { block = 2; continue; }
                case 1:
                    i0 = 0;
                    o0 = null;
                    return i0;
                case 2:
                    o0 = ((api.androidx.viewpager2.widget.FakeDrag) self).mScrollEventAdapter;
                    ((api.androidx.viewpager2.widget.ScrollEventAdapter) o0).notifyEndFakeDrag();
                    o0 = ((api.androidx.viewpager2.widget.FakeDrag) self).mVelocityTracker;
                    i1 = ((api.androidx.viewpager2.widget.FakeDrag) self).mMaximumVelocity;
                    i1 = Float.floatToRawIntBits((float) i1);
                    i2 = 1000;
                    ((api.android.view.VelocityTracker) o0).computeCurrentVelocity(i2, Float.intBitsToFloat(i1));
                    i1 = Float.floatToRawIntBits(((api.android.view.VelocityTracker) o0).getXVelocity());
                    i1 = (int) Float.intBitsToFloat(i1);
                    i0 = Float.floatToRawIntBits(((api.android.view.VelocityTracker) o0).getYVelocity());
                    i0 = (int) Float.intBitsToFloat(i0);
                    o2 = ((api.androidx.viewpager2.widget.FakeDrag) self).mRecyclerView;
                    i0 = ((api.androidx.recyclerview.widget.RecyclerView) o2).fling(i1, i0);
                    if (i0 != 0) { block = 4; continue; }
                case 3:
                    o0 = ((api.androidx.viewpager2.widget.FakeDrag) self).mViewPager;
                    ((api.androidx.viewpager2.widget.ViewPager2) o0).snapToPage();
                case 4:
                    i0 = 1;
                    return i0;
            }
        }
    }

    /** fakeDragBy(F)Z */
    public static int fakeDragBy(Object self, float arg1) throws Throwable {
        int bits1 = Float.floatToRawIntBits(arg1);
        Object o0 = null, o1 = null, o2 = null, oA1 = null;
        int i0 = 0, i1 = 0, i2 = 0, i5 = 0, i6 = 0, i7 = 0, i8 = 0;
        long l3 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.viewpager2.widget.FakeDrag) self).mScrollEventAdapter;
                    i0 = ((api.androidx.viewpager2.widget.ScrollEventAdapter) o0).isFakeDragging();
                    i1 = 0;
                    o1 = null;
                    if (i0 != 0) { block = 2; continue; }
                case 1:
                    return i1;
                case 2:
                    i0 = Float.floatToRawIntBits(((api.androidx.viewpager2.widget.FakeDrag) self).mRequestedDragDistance);
                    i0 = Float.floatToRawIntBits(Float.intBitsToFloat(i0) - Float.intBitsToFloat(bits1));
                    ((api.androidx.viewpager2.widget.FakeDrag) self).mRequestedDragDistance = Float.intBitsToFloat(i0);
                    bits1 = ((api.androidx.viewpager2.widget.FakeDrag) self).mActualDraggedDistance;
                    bits1 = Float.floatToRawIntBits((float) bits1);
                    i0 = Float.floatToRawIntBits(Float.intBitsToFloat(i0) - Float.intBitsToFloat(bits1));
                    bits1 = api.java.lang.Math.round(Float.intBitsToFloat(i0));
                    i0 = ((api.androidx.viewpager2.widget.FakeDrag) self).mActualDraggedDistance;
                    i0 = i0 + bits1;
                    ((api.androidx.viewpager2.widget.FakeDrag) self).mActualDraggedDistance = i0;
                    l3 = api.android.os.SystemClock.uptimeMillis();
                    o0 = ((api.androidx.viewpager2.widget.FakeDrag) self).mViewPager;
                    i0 = ((api.androidx.viewpager2.widget.ViewPager2) o0).getOrientation();
                    i8 = 1;
                    if (i0 != 0) { block = 4; continue; }
                case 3:
                    i0 = i8;
                    block = 5; continue;
                case 4:
                    i0 = i1;
                case 5:
                    if (i0 == 0) { block = 7; continue; }
                case 6:
                    i2 = bits1;
                    block = 8; continue;
                case 7:
                    i2 = i1;
                case 8:
                    if (i0 == 0) { block = 10; continue; }
                case 9:
                    block = 11; continue;
                case 10:
                    i1 = bits1;
                case 11:
                    bits1 = 0;
                    oA1 = null;
                    if (i0 == 0) { block = 13; continue; }
                case 12:
                    i5 = Float.floatToRawIntBits(((api.androidx.viewpager2.widget.FakeDrag) self).mRequestedDragDistance);
                    i6 = i5;
                    block = 14; continue;
                case 13:
                    i6 = bits1;
                case 14:
                    if (i0 == 0) { block = 16; continue; }
                case 15:
                    i7 = bits1;
                    block = 17; continue;
                case 16:
                    bits1 = Float.floatToRawIntBits(((api.androidx.viewpager2.widget.FakeDrag) self).mRequestedDragDistance);
                    block = 15; continue;
                case 17:
                    oA1 = ((api.androidx.viewpager2.widget.FakeDrag) self).mRecyclerView;
                    ((api.androidx.recyclerview.widget.RecyclerView) oA1).scrollBy(i2, i1);
                    i5 = 2;
                    o2 = self;
                    ((api.androidx.viewpager2.widget.FakeDrag) o2).addFakeMotionEvent(l3, i5, Float.intBitsToFloat(i6), Float.intBitsToFloat(i7));
                    return i8;
            }
        }
    }

    /** isFakeDragging()Z */
    public static int isFakeDragging(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = ((api.androidx.viewpager2.widget.FakeDrag) self).mScrollEventAdapter;
        i0 = ((api.androidx.viewpager2.widget.ScrollEventAdapter) o0).isFakeDragging();
        return i0;
    }
}
