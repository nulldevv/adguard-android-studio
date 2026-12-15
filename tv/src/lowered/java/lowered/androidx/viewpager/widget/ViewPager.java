package lowered.androidx.viewpager.widget;

/** ViewPager.java (androidx.viewpager.widget.ViewPager) */
public final class ViewPager {
    public static final int CLOSE_ENOUGH = 2;
    /** Ljava/util/Comparator; */
    public static Object COMPARATOR;
    public static final boolean DEBUG = false;
    public static final int DEFAULT_GUTTER_SIZE = 16;
    public static final int DEFAULT_OFFSCREEN_PAGES = 1;
    public static final int DRAW_ORDER_DEFAULT = 0;
    public static final int DRAW_ORDER_FORWARD = 1;
    public static final int DRAW_ORDER_REVERSE = 2;
    public static final int INVALID_POINTER = -1;
    /** [I */
    public static int[] LAYOUT_ATTRS;
    public static final int MAX_SETTLE_DURATION = 600;
    public static final int MIN_DISTANCE_FOR_FLING = 25;
    public static final int MIN_FLING_VELOCITY = 400;
    public static final int SCROLL_STATE_DRAGGING = 1;
    public static final int SCROLL_STATE_IDLE = 0;
    public static final int SCROLL_STATE_SETTLING = 2;
    public static final String TAG = "ViewPager";
    public static boolean USE_CACHE;
    /** Landroid/view/animation/Interpolator; */
    public static Object sInterpolator;
    /** Landroidx/viewpager/widget/ViewPager$ViewPositionComparator; */
    public static Object sPositionComparator;
    public int mActivePointerId;
    /** Landroidx/viewpager/widget/PagerAdapter; */
    public Object mAdapter;
    /** Ljava/util/List; */
    public Object mAdapterChangeListeners;
    public int mBottomPageBounds;
    public boolean mCalledSuper;
    public int mChildHeightMeasureSpec;
    public int mChildWidthMeasureSpec;
    public int mCloseEnough;
    public int mCurItem;
    public int mDecorChildCount;
    public int mDefaultGutterSize;
    public int mDrawingOrder;
    /** Ljava/util/ArrayList; */
    public Object mDrawingOrderedChildren;
    /** Ljava/lang/Runnable; */
    public Object mEndScrollRunnable;
    public int mExpectedAdapterCount;
    public long mFakeDragBeginTime;
    public boolean mFakeDragging;
    public boolean mFirstLayout;
    public float mFirstOffset;
    public int mFlingDistance;
    public int mGutterSize;
    public boolean mInLayout;
    public float mInitialMotionX;
    public float mInitialMotionY;
    /** Landroidx/viewpager/widget/ViewPager$OnPageChangeListener; */
    public Object mInternalPageChangeListener;
    public boolean mIsBeingDragged;
    public boolean mIsScrollStarted;
    public boolean mIsUnableToDrag;
    /** Ljava/util/ArrayList; */
    public Object mItems;
    public float mLastMotionX;
    public float mLastMotionY;
    public float mLastOffset;
    /** Landroid/widget/EdgeEffect; */
    public Object mLeftEdge;
    /** Landroid/graphics/drawable/Drawable; */
    public Object mMarginDrawable;
    public int mMaximumVelocity;
    public int mMinimumVelocity;
    public boolean mNeedCalculatePageOffsets;
    /** Landroidx/viewpager/widget/ViewPager$PagerObserver; */
    public Object mObserver;
    public int mOffscreenPageLimit;
    /** Landroidx/viewpager/widget/ViewPager$OnPageChangeListener; */
    public Object mOnPageChangeListener;
    /** Ljava/util/List; */
    public Object mOnPageChangeListeners;
    public int mPageMargin;
    /** Landroidx/viewpager/widget/ViewPager$PageTransformer; */
    public Object mPageTransformer;
    public int mPageTransformerLayerType;
    public boolean mPopulatePending;
    /** Landroid/os/Parcelable; */
    public Object mRestoredAdapterState;
    /** Ljava/lang/ClassLoader; */
    public Object mRestoredClassLoader;
    public int mRestoredCurItem;
    /** Landroid/widget/EdgeEffect; */
    public Object mRightEdge;
    public int mScrollState;
    /** Landroid/widget/Scroller; */
    public Object mScroller;
    public boolean mScrollingCacheEnabled;
    /** Landroidx/viewpager/widget/ViewPager$ItemInfo; */
    public Object mTempItem;
    /** Landroid/graphics/Rect; */
    public Object mTempRect;
    public int mTopPageBounds;
    public int mTouchSlop;
    /** Landroid/view/VelocityTracker; */
    public Object mVelocityTracker;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = 0x10100b3;
        o0 = new int[] {i0};
        api.androidx.viewpager.widget.ViewPager.LAYOUT_ATTRS = o0;
        o0 = api.androidx.viewpager.widget.ViewPager$1.$allocate();
        ((api.androidx.viewpager.widget.ViewPager$1) o0).$init();
        api.androidx.viewpager.widget.ViewPager.COMPARATOR = o0;
        o0 = api.androidx.viewpager.widget.ViewPager$2.$allocate();
        ((api.androidx.viewpager.widget.ViewPager$2) o0).$init();
        api.androidx.viewpager.widget.ViewPager.sInterpolator = o0;
        o0 = api.androidx.viewpager.widget.ViewPager$ViewPositionComparator.$allocate();
        ((api.androidx.viewpager.widget.ViewPager$ViewPositionComparator) o0).$init();
        api.androidx.viewpager.widget.ViewPager.sPositionComparator = o0;
        return;
    }

    /** <init>(Landroid/content/Context;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA1 = 0;
        ((api.android.view.ViewGroup) self).$init(arg1);
        arg1 = api.java.util.ArrayList.$allocate();
        ((api.java.util.ArrayList) arg1).$init();
        ((api.androidx.viewpager.widget.ViewPager) self).mItems = arg1;
        arg1 = api.androidx.viewpager.widget.ViewPager$ItemInfo.$allocate();
        ((api.androidx.viewpager.widget.ViewPager$ItemInfo) arg1).$init();
        ((api.androidx.viewpager.widget.ViewPager) self).mTempItem = arg1;
        arg1 = api.android.graphics.Rect.$allocate();
        ((api.android.graphics.Rect) arg1).$init();
        ((api.androidx.viewpager.widget.ViewPager) self).mTempRect = arg1;
        iA1 = -1;
        ((api.androidx.viewpager.widget.ViewPager) self).mRestoredCurItem = iA1;
        i0 = 0;
        o0 = null;
        ((api.androidx.viewpager.widget.ViewPager) self).mRestoredAdapterState = o0;
        ((api.androidx.viewpager.widget.ViewPager) self).mRestoredClassLoader = o0;
        i0 = -8388609;
        ((api.androidx.viewpager.widget.ViewPager) self).mFirstOffset = Float.intBitsToFloat(i0);
        i0 = 0x7f7fffff;
        ((api.androidx.viewpager.widget.ViewPager) self).mLastOffset = Float.intBitsToFloat(i0);
        i0 = 1;
        ((api.androidx.viewpager.widget.ViewPager) self).mOffscreenPageLimit = i0;
        ((api.androidx.viewpager.widget.ViewPager) self).mActivePointerId = iA1;
        ((api.androidx.viewpager.widget.ViewPager) self).mFirstLayout = i0;
        iA1 = 0;
        arg1 = null;
        ((api.androidx.viewpager.widget.ViewPager) self).mNeedCalculatePageOffsets = iA1;
        o0 = api.androidx.viewpager.widget.ViewPager$3.$allocate();
        ((api.androidx.viewpager.widget.ViewPager$3) o0).$init(self);
        ((api.androidx.viewpager.widget.ViewPager) self).mEndScrollRunnable = o0;
        ((api.androidx.viewpager.widget.ViewPager) self).mScrollState = iA1;
        ((api.androidx.viewpager.widget.ViewPager) self).initViewPager();
        return;
    }

    /** <init>(Landroid/content/Context;Landroid/util/AttributeSet;)V */
    public static void initialize$2(Object self, Object arg1, Object arg2) throws Throwable {
        int iA1 = 0, iA2 = 0;
        ((api.android.view.ViewGroup) self).$init(arg1, arg2);
        arg1 = api.java.util.ArrayList.$allocate();
        ((api.java.util.ArrayList) arg1).$init();
        ((api.androidx.viewpager.widget.ViewPager) self).mItems = arg1;
        arg1 = api.androidx.viewpager.widget.ViewPager$ItemInfo.$allocate();
        ((api.androidx.viewpager.widget.ViewPager$ItemInfo) arg1).$init();
        ((api.androidx.viewpager.widget.ViewPager) self).mTempItem = arg1;
        arg1 = api.android.graphics.Rect.$allocate();
        ((api.android.graphics.Rect) arg1).$init();
        ((api.androidx.viewpager.widget.ViewPager) self).mTempRect = arg1;
        iA1 = -1;
        ((api.androidx.viewpager.widget.ViewPager) self).mRestoredCurItem = iA1;
        iA2 = 0;
        arg2 = null;
        ((api.androidx.viewpager.widget.ViewPager) self).mRestoredAdapterState = arg2;
        ((api.androidx.viewpager.widget.ViewPager) self).mRestoredClassLoader = arg2;
        iA2 = -8388609;
        ((api.androidx.viewpager.widget.ViewPager) self).mFirstOffset = Float.intBitsToFloat(iA2);
        iA2 = 0x7f7fffff;
        ((api.androidx.viewpager.widget.ViewPager) self).mLastOffset = Float.intBitsToFloat(iA2);
        iA2 = 1;
        ((api.androidx.viewpager.widget.ViewPager) self).mOffscreenPageLimit = iA2;
        ((api.androidx.viewpager.widget.ViewPager) self).mActivePointerId = iA1;
        ((api.androidx.viewpager.widget.ViewPager) self).mFirstLayout = iA2;
        iA1 = 0;
        arg1 = null;
        ((api.androidx.viewpager.widget.ViewPager) self).mNeedCalculatePageOffsets = iA1;
        arg2 = api.androidx.viewpager.widget.ViewPager$3.$allocate();
        ((api.androidx.viewpager.widget.ViewPager$3) arg2).$init(self);
        ((api.androidx.viewpager.widget.ViewPager) self).mEndScrollRunnable = arg2;
        ((api.androidx.viewpager.widget.ViewPager) self).mScrollState = iA1;
        ((api.androidx.viewpager.widget.ViewPager) self).initViewPager();
        return;
    }

    /** calculatePageOffsets(Landroidx/viewpager/widget/ViewPager$ItemInfo;ILandroidx/viewpager/widget/ViewPager$ItemInfo;)V */
    public static void calculatePageOffsets(Object self, Object arg1, int arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0, i8 = 0, i9 = 0, iA1 = 0, iA3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.viewpager.widget.ViewPager) self).mAdapter;
                    i0 = ((api.androidx.viewpager.widget.PagerAdapter) o0).getCount();
                    i1 = ((api.androidx.viewpager.widget.ViewPager) self).getClientWidth();
                    if (i1 <= 0) { block = 2; continue; }
                case 1:
                    i2 = ((api.androidx.viewpager.widget.ViewPager) self).mPageMargin;
                    i2 = Float.floatToRawIntBits((float) i2);
                    i1 = Float.floatToRawIntBits((float) i1);
                    i2 = Float.floatToRawIntBits(Float.intBitsToFloat(i2) / Float.intBitsToFloat(i1));
                    block = 3; continue;
                case 2:
                    i2 = 0;
                    o2 = null;
                case 3:
                    i1 = 0;
                    o1 = null;
                    if (arg3 == null) { block = 26; continue; }
                case 4:
                    i3 = ((api.androidx.viewpager.widget.ViewPager$ItemInfo) arg3).position;
                    i4 = ((api.androidx.viewpager.widget.ViewPager$ItemInfo) arg1).position;
                    if (i3 >= i4) { block = 15; continue; }
                case 5:
                    i4 = Float.floatToRawIntBits(((api.androidx.viewpager.widget.ViewPager$ItemInfo) arg3).offset);
                    iA3 = Float.floatToRawIntBits(((api.androidx.viewpager.widget.ViewPager$ItemInfo) arg3).widthFactor);
                    i4 = Float.floatToRawIntBits(Float.intBitsToFloat(i4) + Float.intBitsToFloat(iA3));
                    i4 = Float.floatToRawIntBits(Float.intBitsToFloat(i4) + Float.intBitsToFloat(i2));
                    i3 = i3 + 1;
                    iA3 = i1;
                case 6:
                    i5 = ((api.androidx.viewpager.widget.ViewPager$ItemInfo) arg1).position;
                    if (i3 > i5) { block = 26; continue; }
                case 7:
                    o5 = ((api.androidx.viewpager.widget.ViewPager) self).mItems;
                    i5 = ((api.java.util.ArrayList) o5).size();
                    if (iA3 >= i5) { block = 26; continue; }
                case 8:
                    o5 = ((api.androidx.viewpager.widget.ViewPager) self).mItems;
                    o5 = ((api.java.util.ArrayList) o5).get(iA3);
                    o5 = bridge.Runtime.cast(o5, api.androidx.viewpager.widget.ViewPager$ItemInfo.class);
                case 9:
                    i6 = ((api.androidx.viewpager.widget.ViewPager$ItemInfo) o5).position;
                    if (i3 <= i6) { block = 12; continue; }
                case 10:
                    o6 = ((api.androidx.viewpager.widget.ViewPager) self).mItems;
                    i6 = ((api.java.util.ArrayList) o6).size();
                    i6 = i6 + -1;
                    if (iA3 >= i6) { block = 12; continue; }
                case 11:
                    iA3 = iA3 + 1;
                    o5 = ((api.androidx.viewpager.widget.ViewPager) self).mItems;
                    o5 = ((api.java.util.ArrayList) o5).get(iA3);
                    o5 = bridge.Runtime.cast(o5, api.androidx.viewpager.widget.ViewPager$ItemInfo.class);
                    block = 9; continue;
                case 12:
                    i6 = ((api.androidx.viewpager.widget.ViewPager$ItemInfo) o5).position;
                    if (i3 >= i6) { block = 14; continue; }
                case 13:
                    o6 = ((api.androidx.viewpager.widget.ViewPager) self).mAdapter;
                    i6 = Float.floatToRawIntBits(((api.androidx.viewpager.widget.PagerAdapter) o6).getPageWidth(i3));
                    i6 = Float.floatToRawIntBits(Float.intBitsToFloat(i6) + Float.intBitsToFloat(i2));
                    i4 = Float.floatToRawIntBits(Float.intBitsToFloat(i4) + Float.intBitsToFloat(i6));
                    i3 = i3 + 1;
                    block = 12; continue;
                case 14:
                    ((api.androidx.viewpager.widget.ViewPager$ItemInfo) o5).offset = Float.intBitsToFloat(i4);
                    i5 = Float.floatToRawIntBits(((api.androidx.viewpager.widget.ViewPager$ItemInfo) o5).widthFactor);
                    i5 = Float.floatToRawIntBits(Float.intBitsToFloat(i5) + Float.intBitsToFloat(i2));
                    i4 = Float.floatToRawIntBits(Float.intBitsToFloat(i4) + Float.intBitsToFloat(i5));
                    i3 = i3 + 1;
                    block = 6; continue;
                case 15:
                    if (i3 <= i4) { block = 26; continue; }
                case 16:
                    o4 = ((api.androidx.viewpager.widget.ViewPager) self).mItems;
                    i4 = ((api.java.util.ArrayList) o4).size();
                    i4 = i4 + -1;
                    iA3 = Float.floatToRawIntBits(((api.androidx.viewpager.widget.ViewPager$ItemInfo) arg3).offset);
                    i3 = i3 + -1;
                case 17:
                    i5 = ((api.androidx.viewpager.widget.ViewPager$ItemInfo) arg1).position;
                    if (i3 < i5) { block = 26; continue; }
                case 18:
                    if (i4 < 0) { block = 26; continue; }
                case 19:
                    o5 = ((api.androidx.viewpager.widget.ViewPager) self).mItems;
                    o5 = ((api.java.util.ArrayList) o5).get(i4);
                    o5 = bridge.Runtime.cast(o5, api.androidx.viewpager.widget.ViewPager$ItemInfo.class);
                case 20:
                    i6 = ((api.androidx.viewpager.widget.ViewPager$ItemInfo) o5).position;
                    if (i3 >= i6) { block = 23; continue; }
                case 21:
                    if (i4 <= 0) { block = 23; continue; }
                case 22:
                    i4 = i4 + -1;
                    o5 = ((api.androidx.viewpager.widget.ViewPager) self).mItems;
                    o5 = ((api.java.util.ArrayList) o5).get(i4);
                    o5 = bridge.Runtime.cast(o5, api.androidx.viewpager.widget.ViewPager$ItemInfo.class);
                    block = 20; continue;
                case 23:
                    i6 = ((api.androidx.viewpager.widget.ViewPager$ItemInfo) o5).position;
                    if (i3 <= i6) { block = 25; continue; }
                case 24:
                    o6 = ((api.androidx.viewpager.widget.ViewPager) self).mAdapter;
                    i6 = Float.floatToRawIntBits(((api.androidx.viewpager.widget.PagerAdapter) o6).getPageWidth(i3));
                    i6 = Float.floatToRawIntBits(Float.intBitsToFloat(i6) + Float.intBitsToFloat(i2));
                    iA3 = Float.floatToRawIntBits(Float.intBitsToFloat(iA3) - Float.intBitsToFloat(i6));
                    i3 = i3 + -1;
                    block = 23; continue;
                case 25:
                    i6 = Float.floatToRawIntBits(((api.androidx.viewpager.widget.ViewPager$ItemInfo) o5).widthFactor);
                    i6 = Float.floatToRawIntBits(Float.intBitsToFloat(i6) + Float.intBitsToFloat(i2));
                    iA3 = Float.floatToRawIntBits(Float.intBitsToFloat(iA3) - Float.intBitsToFloat(i6));
                    ((api.androidx.viewpager.widget.ViewPager$ItemInfo) o5).offset = Float.intBitsToFloat(iA3);
                    i3 = i3 + -1;
                    block = 17; continue;
                case 26:
                    arg3 = ((api.androidx.viewpager.widget.ViewPager) self).mItems;
                    iA3 = ((api.java.util.ArrayList) arg3).size();
                    i3 = Float.floatToRawIntBits(((api.androidx.viewpager.widget.ViewPager$ItemInfo) arg1).offset);
                    i4 = ((api.androidx.viewpager.widget.ViewPager$ItemInfo) arg1).position;
                    i5 = i4 + -1;
                    if (i4 != 0) { block = 28; continue; }
                case 27:
                    i6 = i3;
                    block = 29; continue;
                case 28:
                    i6 = -8388609;
                case 29:
                    ((api.androidx.viewpager.widget.ViewPager) self).mFirstOffset = Float.intBitsToFloat(i6);
                    i0 = i0 + -1;
                    i6 = 0x3f800000;
                    if (i4 != i0) { block = 31; continue; }
                case 30:
                    i4 = Float.floatToRawIntBits(((api.androidx.viewpager.widget.ViewPager$ItemInfo) arg1).widthFactor);
                    i4 = Float.floatToRawIntBits(Float.intBitsToFloat(i4) + Float.intBitsToFloat(i3));
                    i4 = Float.floatToRawIntBits(Float.intBitsToFloat(i4) - Float.intBitsToFloat(i6));
                    block = 32; continue;
                case 31:
                    i4 = 0x7f7fffff;
                case 32:
                    ((api.androidx.viewpager.widget.ViewPager) self).mLastOffset = Float.intBitsToFloat(i4);
                    i4 = arg2 + -1;
                case 33:
                    if (i4 < 0) { block = 40; continue; }
                case 34:
                    o7 = ((api.androidx.viewpager.widget.ViewPager) self).mItems;
                    o7 = ((api.java.util.ArrayList) o7).get(i4);
                    o7 = bridge.Runtime.cast(o7, api.androidx.viewpager.widget.ViewPager$ItemInfo.class);
                case 35:
                    i8 = ((api.androidx.viewpager.widget.ViewPager$ItemInfo) o7).position;
                    if (i5 <= i8) { block = 37; continue; }
                case 36:
                    o8 = ((api.androidx.viewpager.widget.ViewPager) self).mAdapter;
                    i9 = i5 + -1;
                    i5 = Float.floatToRawIntBits(((api.androidx.viewpager.widget.PagerAdapter) o8).getPageWidth(i5));
                    i5 = Float.floatToRawIntBits(Float.intBitsToFloat(i5) + Float.intBitsToFloat(i2));
                    i3 = Float.floatToRawIntBits(Float.intBitsToFloat(i3) - Float.intBitsToFloat(i5));
                    i5 = i9;
                    block = 35; continue;
                case 37:
                    i9 = Float.floatToRawIntBits(((api.androidx.viewpager.widget.ViewPager$ItemInfo) o7).widthFactor);
                    i9 = Float.floatToRawIntBits(Float.intBitsToFloat(i9) + Float.intBitsToFloat(i2));
                    i3 = Float.floatToRawIntBits(Float.intBitsToFloat(i3) - Float.intBitsToFloat(i9));
                    ((api.androidx.viewpager.widget.ViewPager$ItemInfo) o7).offset = Float.intBitsToFloat(i3);
                    if (i8 != 0) { block = 39; continue; }
                case 38:
                    ((api.androidx.viewpager.widget.ViewPager) self).mFirstOffset = Float.intBitsToFloat(i3);
                case 39:
                    i4 = i4 + -1;
                    i5 = i5 + -1;
                    block = 33; continue;
                case 40:
                    i3 = Float.floatToRawIntBits(((api.androidx.viewpager.widget.ViewPager$ItemInfo) arg1).offset);
                    i4 = Float.floatToRawIntBits(((api.androidx.viewpager.widget.ViewPager$ItemInfo) arg1).widthFactor);
                    i3 = Float.floatToRawIntBits(Float.intBitsToFloat(i3) + Float.intBitsToFloat(i4));
                    i3 = Float.floatToRawIntBits(Float.intBitsToFloat(i3) + Float.intBitsToFloat(i2));
                    iA1 = ((api.androidx.viewpager.widget.ViewPager$ItemInfo) arg1).position;
                    iA1 = iA1 + 1;
                    arg2 = arg2 + 1;
                case 41:
                    if (arg2 >= iA3) { block = 48; continue; }
                case 42:
                    o4 = ((api.androidx.viewpager.widget.ViewPager) self).mItems;
                    o4 = ((api.java.util.ArrayList) o4).get(arg2);
                    o4 = bridge.Runtime.cast(o4, api.androidx.viewpager.widget.ViewPager$ItemInfo.class);
                case 43:
                    i5 = ((api.androidx.viewpager.widget.ViewPager$ItemInfo) o4).position;
                    if (iA1 >= i5) { block = 45; continue; }
                case 44:
                    o5 = ((api.androidx.viewpager.widget.ViewPager) self).mAdapter;
                    i7 = iA1 + 1;
                    iA1 = Float.floatToRawIntBits(((api.androidx.viewpager.widget.PagerAdapter) o5).getPageWidth(iA1));
                    iA1 = Float.floatToRawIntBits(Float.intBitsToFloat(iA1) + Float.intBitsToFloat(i2));
                    i3 = Float.floatToRawIntBits(Float.intBitsToFloat(i3) + Float.intBitsToFloat(iA1));
                    iA1 = i7;
                    block = 43; continue;
                case 45:
                    if (i5 != i0) { block = 47; continue; }
                case 46:
                    i5 = Float.floatToRawIntBits(((api.androidx.viewpager.widget.ViewPager$ItemInfo) o4).widthFactor);
                    i5 = Float.floatToRawIntBits(Float.intBitsToFloat(i5) + Float.intBitsToFloat(i3));
                    i5 = Float.floatToRawIntBits(Float.intBitsToFloat(i5) - Float.intBitsToFloat(i6));
                    ((api.androidx.viewpager.widget.ViewPager) self).mLastOffset = Float.intBitsToFloat(i5);
                case 47:
                    ((api.androidx.viewpager.widget.ViewPager$ItemInfo) o4).offset = Float.intBitsToFloat(i3);
                    i4 = Float.floatToRawIntBits(((api.androidx.viewpager.widget.ViewPager$ItemInfo) o4).widthFactor);
                    i4 = Float.floatToRawIntBits(Float.intBitsToFloat(i4) + Float.intBitsToFloat(i2));
                    i3 = Float.floatToRawIntBits(Float.intBitsToFloat(i3) + Float.intBitsToFloat(i4));
                    arg2 = arg2 + 1;
                    iA1 = iA1 + 1;
                    block = 41; continue;
                case 48:
                    ((api.androidx.viewpager.widget.ViewPager) self).mNeedCalculatePageOffsets = i1;
                    return;
            }
        }
    }

    /** completeScroll(Z)V */
    public static void completeScroll(Object self, int arg1) throws Throwable {
        Object o1 = null, o3 = null, o4 = null, o5 = null, o6 = null, oA1 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.androidx.viewpager.widget.ViewPager) self).mScrollState;
                    i1 = 2;
                    i2 = 1;
                    i3 = 0;
                    o3 = null;
                    if (i0 != i1) { block = 2; continue; }
                case 1:
                    i0 = i2;
                    block = 3; continue;
                case 2:
                    i0 = i3;
                case 3:
                    if (i0 == 0) { block = 9; continue; }
                case 4:
                    ((api.androidx.viewpager.widget.ViewPager) self).setScrollingCacheEnabled(i3);
                    o1 = ((api.androidx.viewpager.widget.ViewPager) self).mScroller;
                    i1 = ((api.android.widget.Scroller) o1).isFinished();
                    i1 = i1 ^ i2;
                    if (i1 == 0) { block = 9; continue; }
                case 5:
                    o1 = ((api.androidx.viewpager.widget.ViewPager) self).mScroller;
                    ((api.android.widget.Scroller) o1).abortAnimation();
                    i1 = ((api.android.view.View) self).getScrollX();
                    i4 = ((api.android.view.View) self).getScrollY();
                    o5 = ((api.androidx.viewpager.widget.ViewPager) self).mScroller;
                    i5 = ((api.android.widget.Scroller) o5).getCurrX();
                    o6 = ((api.androidx.viewpager.widget.ViewPager) self).mScroller;
                    i6 = ((api.android.widget.Scroller) o6).getCurrY();
                    if (i1 != i5) { block = 7; continue; }
                case 6:
                    if (i4 == i6) { block = 9; continue; }
                case 7:
                    ((api.android.view.View) self).scrollTo(i5, i6);
                    if (i5 == i1) { block = 9; continue; }
                case 8:
                    ((api.androidx.viewpager.widget.ViewPager) self).pageScrolled(i5);
                case 9:
                    ((api.androidx.viewpager.widget.ViewPager) self).mPopulatePending = i3;
                    i1 = i3;
                case 10:
                    o4 = ((api.androidx.viewpager.widget.ViewPager) self).mItems;
                    i4 = ((api.java.util.ArrayList) o4).size();
                    if (i1 >= i4) { block = 14; continue; }
                case 11:
                    o4 = ((api.androidx.viewpager.widget.ViewPager) self).mItems;
                    o4 = ((api.java.util.ArrayList) o4).get(i1);
                    o4 = bridge.Runtime.cast(o4, api.androidx.viewpager.widget.ViewPager$ItemInfo.class);
                    i5 = ((api.androidx.viewpager.widget.ViewPager$ItemInfo) o4).scrolling;
                    if (i5 == 0) { block = 13; continue; }
                case 12:
                    ((api.androidx.viewpager.widget.ViewPager$ItemInfo) o4).scrolling = i3;
                    i0 = i2;
                case 13:
                    i1 = i1 + 1;
                    block = 10; continue;
                case 14:
                    if (i0 == 0) { block = 18; continue; }
                case 15:
                    if (arg1 == 0) { block = 17; continue; }
                case 16:
                    oA1 = ((api.androidx.viewpager.widget.ViewPager) self).mEndScrollRunnable;
                    api.androidx.core.view.ViewCompat.postOnAnimation(self, oA1);
                    block = 18; continue;
                case 17:
                    oA1 = ((api.androidx.viewpager.widget.ViewPager) self).mEndScrollRunnable;
                    ((api.java.lang.Runnable) oA1).run();
                case 18:
                    return;
            }
        }
    }

    /** determineTargetPage(IFII)I */
    public static int determineTargetPage(Object self, int arg1, float arg2, int arg3, int arg4) throws Throwable {
        int bits2 = Float.floatToRawIntBits(arg2);
        Object oA2 = null, oA3 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg4 = api.java.lang.Math.abs(arg4);
                    i0 = ((api.androidx.viewpager.widget.ViewPager) self).mFlingDistance;
                    if (arg4 <= i0) { block = 5; continue; }
                case 1:
                    arg4 = api.java.lang.Math.abs(arg3);
                    i0 = ((api.androidx.viewpager.widget.ViewPager) self).mMinimumVelocity;
                    if (arg4 <= i0) { block = 5; continue; }
                case 2:
                    if (arg3 <= 0) { block = 4; continue; }
                case 3:
                    block = 9; continue;
                case 4:
                    arg1 = arg1 + 1;
                    block = 9; continue;
                case 5:
                    arg3 = ((api.androidx.viewpager.widget.ViewPager) self).mCurItem;
                    if (arg1 < arg3) { block = 7; continue; }
                case 6:
                    arg3 = 0x3ecccccd;
                    block = 8; continue;
                case 7:
                    arg3 = 0x3f19999a;
                case 8:
                    bits2 = Float.floatToRawIntBits(Float.intBitsToFloat(bits2) + Float.intBitsToFloat(arg3));
                    bits2 = (int) Float.intBitsToFloat(bits2);
                    arg1 = arg1 + bits2;
                case 9:
                    oA2 = ((api.androidx.viewpager.widget.ViewPager) self).mItems;
                    bits2 = ((api.java.util.ArrayList) oA2).size();
                    if (bits2 <= 0) { block = 11; continue; }
                case 10:
                    oA2 = ((api.androidx.viewpager.widget.ViewPager) self).mItems;
                    arg3 = 0;
                    oA3 = null;
                    oA2 = ((api.java.util.ArrayList) oA2).get(arg3);
                    oA2 = bridge.Runtime.cast(oA2, api.androidx.viewpager.widget.ViewPager$ItemInfo.class);
                    oA3 = ((api.androidx.viewpager.widget.ViewPager) self).mItems;
                    arg4 = ((api.java.util.ArrayList) oA3).size();
                    arg4 = arg4 + -1;
                    oA3 = ((api.java.util.ArrayList) oA3).get(arg4);
                    oA3 = bridge.Runtime.cast(oA3, api.androidx.viewpager.widget.ViewPager$ItemInfo.class);
                    bits2 = ((api.androidx.viewpager.widget.ViewPager$ItemInfo) oA2).position;
                    arg3 = ((api.androidx.viewpager.widget.ViewPager$ItemInfo) oA3).position;
                    arg1 = api.java.lang.Math.min(arg1, arg3);
                    arg1 = api.java.lang.Math.max(bits2, arg1);
                case 11:
                    return arg1;
            }
        }
    }

    /** dispatchOnPageScrolled(IFI)V */
    public static void dispatchOnPageScrolled(Object self, int arg1, float arg2, int arg3) throws Throwable {
        int bits2 = Float.floatToRawIntBits(arg2);
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.viewpager.widget.ViewPager) self).mOnPageChangeListener;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    ((api.androidx.viewpager.widget.ViewPager$OnPageChangeListener) o0).onPageScrolled(arg1, Float.intBitsToFloat(bits2), arg3);
                case 2:
                    o0 = ((api.androidx.viewpager.widget.ViewPager) self).mOnPageChangeListeners;
                    if (o0 == null) { block = 8; continue; }
                case 3:
                    i0 = ((api.java.util.List) o0).size();
                    i1 = 0;
                    o1 = null;
                case 4:
                    if (i1 >= i0) { block = 8; continue; }
                case 5:
                    o2 = ((api.androidx.viewpager.widget.ViewPager) self).mOnPageChangeListeners;
                    o2 = ((api.java.util.List) o2).get(i1);
                    o2 = bridge.Runtime.cast(o2, api.androidx.viewpager.widget.ViewPager$OnPageChangeListener.class);
                    if (o2 == null) { block = 7; continue; }
                case 6:
                    ((api.androidx.viewpager.widget.ViewPager$OnPageChangeListener) o2).onPageScrolled(arg1, Float.intBitsToFloat(bits2), arg3);
                case 7:
                    i1 = i1 + 1;
                    block = 4; continue;
                case 8:
                    o0 = ((api.androidx.viewpager.widget.ViewPager) self).mInternalPageChangeListener;
                    if (o0 == null) { block = 10; continue; }
                case 9:
                    ((api.androidx.viewpager.widget.ViewPager$OnPageChangeListener) o0).onPageScrolled(arg1, Float.intBitsToFloat(bits2), arg3);
                case 10:
                    return;
            }
        }
    }

    /** dispatchOnPageSelected(I)V */
    public static void dispatchOnPageSelected(Object self, int arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.viewpager.widget.ViewPager) self).mOnPageChangeListener;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    ((api.androidx.viewpager.widget.ViewPager$OnPageChangeListener) o0).onPageSelected(arg1);
                case 2:
                    o0 = ((api.androidx.viewpager.widget.ViewPager) self).mOnPageChangeListeners;
                    if (o0 == null) { block = 8; continue; }
                case 3:
                    i0 = ((api.java.util.List) o0).size();
                    i1 = 0;
                    o1 = null;
                case 4:
                    if (i1 >= i0) { block = 8; continue; }
                case 5:
                    o2 = ((api.androidx.viewpager.widget.ViewPager) self).mOnPageChangeListeners;
                    o2 = ((api.java.util.List) o2).get(i1);
                    o2 = bridge.Runtime.cast(o2, api.androidx.viewpager.widget.ViewPager$OnPageChangeListener.class);
                    if (o2 == null) { block = 7; continue; }
                case 6:
                    ((api.androidx.viewpager.widget.ViewPager$OnPageChangeListener) o2).onPageSelected(arg1);
                case 7:
                    i1 = i1 + 1;
                    block = 4; continue;
                case 8:
                    o0 = ((api.androidx.viewpager.widget.ViewPager) self).mInternalPageChangeListener;
                    if (o0 == null) { block = 10; continue; }
                case 9:
                    ((api.androidx.viewpager.widget.ViewPager$OnPageChangeListener) o0).onPageSelected(arg1);
                case 10:
                    return;
            }
        }
    }

    /** dispatchOnScrollStateChanged(I)V */
    public static void dispatchOnScrollStateChanged(Object self, int arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.viewpager.widget.ViewPager) self).mOnPageChangeListener;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    ((api.androidx.viewpager.widget.ViewPager$OnPageChangeListener) o0).onPageScrollStateChanged(arg1);
                case 2:
                    o0 = ((api.androidx.viewpager.widget.ViewPager) self).mOnPageChangeListeners;
                    if (o0 == null) { block = 8; continue; }
                case 3:
                    i0 = ((api.java.util.List) o0).size();
                    i1 = 0;
                    o1 = null;
                case 4:
                    if (i1 >= i0) { block = 8; continue; }
                case 5:
                    o2 = ((api.androidx.viewpager.widget.ViewPager) self).mOnPageChangeListeners;
                    o2 = ((api.java.util.List) o2).get(i1);
                    o2 = bridge.Runtime.cast(o2, api.androidx.viewpager.widget.ViewPager$OnPageChangeListener.class);
                    if (o2 == null) { block = 7; continue; }
                case 6:
                    ((api.androidx.viewpager.widget.ViewPager$OnPageChangeListener) o2).onPageScrollStateChanged(arg1);
                case 7:
                    i1 = i1 + 1;
                    block = 4; continue;
                case 8:
                    o0 = ((api.androidx.viewpager.widget.ViewPager) self).mInternalPageChangeListener;
                    if (o0 == null) { block = 10; continue; }
                case 9:
                    ((api.androidx.viewpager.widget.ViewPager$OnPageChangeListener) o0).onPageScrollStateChanged(arg1);
                case 10:
                    return;
            }
        }
    }

    /** enableLayers(Z)V */
    public static void enableLayers(Object self, int arg1) throws Throwable {
        Object o1 = null, o4 = null, o5 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i5 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.android.view.ViewGroup) self).getChildCount();
                    i1 = 0;
                    o1 = null;
                    i2 = i1;
                case 1:
                    if (i2 >= i0) { block = 6; continue; }
                case 2:
                    if (arg1 == 0) { block = 4; continue; }
                case 3:
                    i3 = ((api.androidx.viewpager.widget.ViewPager) self).mPageTransformerLayerType;
                    block = 5; continue;
                case 4:
                    i3 = i1;
                case 5:
                    o4 = ((api.android.view.ViewGroup) self).getChildAt(i2);
                    i5 = 0;
                    o5 = null;
                    ((api.android.view.View) o4).setLayerType(i3, o5);
                    i2 = i2 + 1;
                    block = 1; continue;
                case 6:
                    return;
            }
        }
    }

    /** endDrag()V */
    public static void endDrag(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 0;
                    o0 = null;
                    ((api.androidx.viewpager.widget.ViewPager) self).mIsBeingDragged = i0;
                    ((api.androidx.viewpager.widget.ViewPager) self).mIsUnableToDrag = i0;
                    o0 = ((api.androidx.viewpager.widget.ViewPager) self).mVelocityTracker;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    ((api.android.view.VelocityTracker) o0).recycle();
                    i0 = 0;
                    o0 = null;
                    ((api.androidx.viewpager.widget.ViewPager) self).mVelocityTracker = o0;
                case 2:
                    return;
            }
        }
    }

    /** getChildRectInPagerCoordinates(Landroid/graphics/Rect;Landroid/view/View;)Landroid/graphics/Rect; */
    public static Object getChildRectInPagerCoordinates(Object self, Object arg1, Object arg2) throws Throwable {
        int i0 = 0, i1 = 0, iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 != null) { block = 2; continue; }
                case 1:
                    arg1 = api.android.graphics.Rect.$allocate();
                    ((api.android.graphics.Rect) arg1).$init();
                case 2:
                    if (arg2 != null) { block = 4; continue; }
                case 3:
                    iA2 = 0;
                    arg2 = null;
                    ((api.android.graphics.Rect) arg1).set(iA2, iA2, iA2, iA2);
                    return arg1;
                case 4:
                    i0 = ((api.android.view.View) arg2).getLeft();
                    ((api.android.graphics.Rect) arg1).left = i0;
                    i0 = ((api.android.view.View) arg2).getRight();
                    ((api.android.graphics.Rect) arg1).right = i0;
                    i0 = ((api.android.view.View) arg2).getTop();
                    ((api.android.graphics.Rect) arg1).top = i0;
                    i0 = ((api.android.view.View) arg2).getBottom();
                    ((api.android.graphics.Rect) arg1).bottom = i0;
                    arg2 = ((api.android.view.View) arg2).getParent();
                case 5:
                    i0 = (arg2 instanceof api.android.view.ViewGroup ? 1 : 0);
                    if (i0 == 0) { block = 8; continue; }
                case 6:
                    if (arg2 == self) { block = 8; continue; }
                case 7:
                    arg2 = bridge.Runtime.cast(arg2, api.android.view.ViewGroup.class);
                    i0 = ((api.android.graphics.Rect) arg1).left;
                    i1 = ((api.android.view.View) arg2).getLeft();
                    i0 = i0 + i1;
                    ((api.android.graphics.Rect) arg1).left = i0;
                    i0 = ((api.android.graphics.Rect) arg1).right;
                    i1 = ((api.android.view.View) arg2).getRight();
                    i0 = i0 + i1;
                    ((api.android.graphics.Rect) arg1).right = i0;
                    i0 = ((api.android.graphics.Rect) arg1).top;
                    i1 = ((api.android.view.View) arg2).getTop();
                    i0 = i0 + i1;
                    ((api.android.graphics.Rect) arg1).top = i0;
                    i0 = ((api.android.graphics.Rect) arg1).bottom;
                    i1 = ((api.android.view.View) arg2).getBottom();
                    i0 = i0 + i1;
                    ((api.android.graphics.Rect) arg1).bottom = i0;
                    arg2 = ((api.android.view.View) arg2).getParent();
                    block = 5; continue;
                case 8:
                    return arg1;
            }
        }
    }

    /** getClientWidth()I */
    public static int getClientWidth(Object self) throws Throwable {
        int i0 = 0, i1 = 0;
        i0 = ((api.android.view.View) self).getMeasuredWidth();
        i1 = ((api.android.view.View) self).getPaddingLeft();
        i0 = i0 - i1;
        i1 = ((api.android.view.View) self).getPaddingRight();
        i0 = i0 - i1;
        return i0;
    }

    /** infoForCurrentScrollPosition()Landroidx/viewpager/widget/ViewPager$ItemInfo; */
    public static Object infoForCurrentScrollPosition(Object self) throws Throwable {
        Object o0 = null, o1 = null, o4 = null, o6 = null, o7 = null, o10 = null, o12 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0, i8 = 0, i9 = 0, i10 = 0, i11 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.androidx.viewpager.widget.ViewPager) self).getClientWidth();
                    i1 = 0;
                    o1 = null;
                    if (i0 <= 0) { block = 2; continue; }
                case 1:
                    i2 = ((api.android.view.View) self).getScrollX();
                    i2 = Float.floatToRawIntBits((float) i2);
                    i3 = Float.floatToRawIntBits((float) i0);
                    i2 = Float.floatToRawIntBits(Float.intBitsToFloat(i2) / Float.intBitsToFloat(i3));
                    block = 3; continue;
                case 2:
                    i2 = i1;
                case 3:
                    if (i0 <= 0) { block = 5; continue; }
                case 4:
                    i3 = ((api.androidx.viewpager.widget.ViewPager) self).mPageMargin;
                    i3 = Float.floatToRawIntBits((float) i3);
                    i0 = Float.floatToRawIntBits((float) i0);
                    i3 = Float.floatToRawIntBits(Float.intBitsToFloat(i3) / Float.intBitsToFloat(i0));
                    block = 6; continue;
                case 5:
                    i3 = i1;
                case 6:
                    i0 = 0;
                    o0 = null;
                    i4 = -1;
                    i5 = 1;
                    i6 = 0;
                    o6 = null;
                    i8 = i0;
                    i9 = i5;
                    o7 = o6;
                    i6 = i4;
                    i4 = i1;
                case 7:
                    o10 = ((api.androidx.viewpager.widget.ViewPager) self).mItems;
                    i10 = ((api.java.util.ArrayList) o10).size();
                    if (i8 >= i10) { block = 20; continue; }
                case 8:
                    o10 = ((api.androidx.viewpager.widget.ViewPager) self).mItems;
                    o10 = ((api.java.util.ArrayList) o10).get(i8);
                    o10 = bridge.Runtime.cast(o10, api.androidx.viewpager.widget.ViewPager$ItemInfo.class);
                    if (i9 != 0) { block = 11; continue; }
                case 9:
                    i11 = ((api.androidx.viewpager.widget.ViewPager$ItemInfo) o10).position;
                    i6 = i6 + i5;
                    if (i11 == i6) { block = 11; continue; }
                case 10:
                    o10 = ((api.androidx.viewpager.widget.ViewPager) self).mTempItem;
                    i1 = Float.floatToRawIntBits(Float.intBitsToFloat(i1) + Float.intBitsToFloat(i4));
                    i1 = Float.floatToRawIntBits(Float.intBitsToFloat(i1) + Float.intBitsToFloat(i3));
                    ((api.androidx.viewpager.widget.ViewPager$ItemInfo) o10).offset = Float.intBitsToFloat(i1);
                    ((api.androidx.viewpager.widget.ViewPager$ItemInfo) o10).position = i6;
                    o1 = ((api.androidx.viewpager.widget.ViewPager) self).mAdapter;
                    i1 = Float.floatToRawIntBits(((api.androidx.viewpager.widget.PagerAdapter) o1).getPageWidth(i6));
                    ((api.androidx.viewpager.widget.ViewPager$ItemInfo) o10).widthFactor = Float.intBitsToFloat(i1);
                    i8 = i8 + -1;
                case 11:
                    o6 = o10;
                    i1 = Float.floatToRawIntBits(((api.androidx.viewpager.widget.ViewPager$ItemInfo) o6).offset);
                    i4 = Float.floatToRawIntBits(((api.androidx.viewpager.widget.ViewPager$ItemInfo) o6).widthFactor);
                    i4 = Float.floatToRawIntBits(Float.intBitsToFloat(i4) + Float.intBitsToFloat(i1));
                    i4 = Float.floatToRawIntBits(Float.intBitsToFloat(i4) + Float.intBitsToFloat(i3));
                    if (i9 != 0) { block = 15; continue; }
                case 12:
                    i9 = bridge.Runtime.cmpl(Float.intBitsToFloat(i2), Float.intBitsToFloat(i1));
                    if (i9 < 0) { block = 14; continue; }
                case 13:
                    block = 15; continue;
                case 14:
                    return o7;
                case 15:
                    i4 = bridge.Runtime.cmpg(Float.intBitsToFloat(i2), Float.intBitsToFloat(i4));
                    if (i4 < 0) { block = 19; continue; }
                case 16:
                    o4 = ((api.androidx.viewpager.widget.ViewPager) self).mItems;
                    i4 = ((api.java.util.ArrayList) o4).size();
                    i4 = i4 - i5;
                    if (i8 != i4) { block = 18; continue; }
                case 17:
                    block = 19; continue;
                case 18:
                    i4 = ((api.androidx.viewpager.widget.ViewPager$ItemInfo) o6).position;
                    i7 = Float.floatToRawIntBits(((api.androidx.viewpager.widget.ViewPager$ItemInfo) o6).widthFactor);
                    i8 = i8 + 1;
                    i9 = i0;
                    o12 = o6;
                    i6 = i4;
                    i4 = i7;
                    o7 = o12;
                    block = 7; continue;
                case 19:
                    return o6;
                case 20:
                    return o7;
            }
        }
    }

    /** isDecorView(Landroid/view/View;)Z */
    public static int isDecorView(Object arg1) throws Throwable {
        Object o0 = null;
        int iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg1 = ((api.java.lang.Object) arg1).$getClass();
                    o0 = api.androidx.viewpager.widget.ViewPager$DecorView.class;
                    arg1 = ((api.java.lang.Class) arg1).getAnnotation(o0);
                    if (arg1 == null) { block = 2; continue; }
                case 1:
                    iA0 = 1;
                    block = 3; continue;
                case 2:
                    iA0 = 0;
                    arg1 = null;
                case 3:
                    return iA0;
            }
        }
    }

    /** isGutterDrag(FF)Z */
    public static int isGutterDrag(Object self, float arg1, float arg2) throws Throwable {
        int bits1 = Float.floatToRawIntBits(arg1);
        int bits2 = Float.floatToRawIntBits(arg2);
        Object o1 = null, oA1 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.androidx.viewpager.widget.ViewPager) self).mGutterSize;
                    i0 = Float.floatToRawIntBits((float) i0);
                    i0 = bridge.Runtime.cmpg(Float.intBitsToFloat(bits1), Float.intBitsToFloat(i0));
                    i1 = 0;
                    o1 = null;
                    if (i0 >= 0) { block = 2; continue; }
                case 1:
                    i0 = bridge.Runtime.cmpl(Float.intBitsToFloat(bits2), Float.intBitsToFloat(i1));
                    if (i0 > 0) { block = 4; continue; }
                case 2:
                    i0 = ((api.android.view.View) self).getWidth();
                    i2 = ((api.androidx.viewpager.widget.ViewPager) self).mGutterSize;
                    i0 = i0 - i2;
                    i0 = Float.floatToRawIntBits((float) i0);
                    bits1 = bridge.Runtime.cmpl(Float.intBitsToFloat(bits1), Float.intBitsToFloat(i0));
                    if (bits1 <= 0) { block = 5; continue; }
                case 3:
                    bits1 = bridge.Runtime.cmpg(Float.intBitsToFloat(bits2), Float.intBitsToFloat(i1));
                    if (bits1 >= 0) { block = 5; continue; }
                case 4:
                    bits1 = 1;
                    block = 6; continue;
                case 5:
                    bits1 = 0;
                    oA1 = null;
                case 6:
                    return bits1;
            }
        }
    }

    /** onSecondaryPointerUp(Landroid/view/MotionEvent;)V */
    public static void onSecondaryPointerUp(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0, i2 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.android.view.MotionEvent) arg1).getActionIndex();
                    i1 = ((api.android.view.MotionEvent) arg1).getPointerId(i0);
                    i2 = ((api.androidx.viewpager.widget.ViewPager) self).mActivePointerId;
                    if (i1 != i2) { block = 6; continue; }
                case 1:
                    if (i0 != 0) { block = 3; continue; }
                case 2:
                    i0 = 1;
                    block = 4; continue;
                case 3:
                    i0 = 0;
                    o0 = null;
                case 4:
                    i1 = Float.floatToRawIntBits(((api.android.view.MotionEvent) arg1).getX(i0));
                    ((api.androidx.viewpager.widget.ViewPager) self).mLastMotionX = Float.intBitsToFloat(i1);
                    iA1 = ((api.android.view.MotionEvent) arg1).getPointerId(i0);
                    ((api.androidx.viewpager.widget.ViewPager) self).mActivePointerId = iA1;
                    arg1 = ((api.androidx.viewpager.widget.ViewPager) self).mVelocityTracker;
                    if (arg1 == null) { block = 6; continue; }
                case 5:
                    ((api.android.view.VelocityTracker) arg1).clear();
                case 6:
                    return;
            }
        }
    }

    /** pageScrolled(I)Z */
    public static int pageScrolled(Object self, int arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, oA1 = null;
        int i0 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.viewpager.widget.ViewPager) self).mItems;
                    i0 = ((api.java.util.ArrayList) o0).size();
                    o1 = "onPageScrolled did not call superclass implementation";
                    i2 = 0;
                    o2 = null;
                    if (i0 != 0) { block = 6; continue; }
                case 1:
                    arg1 = ((api.androidx.viewpager.widget.ViewPager) self).mFirstLayout;
                    if (arg1 == 0) { block = 3; continue; }
                case 2:
                    return i2;
                case 3:
                    ((api.androidx.viewpager.widget.ViewPager) self).mCalledSuper = i2;
                    arg1 = 0;
                    oA1 = null;
                    ((api.androidx.viewpager.widget.ViewPager) self).onPageScrolled(i2, Float.intBitsToFloat(arg1), i2);
                    arg1 = ((api.androidx.viewpager.widget.ViewPager) self).mCalledSuper;
                    if (arg1 == 0) { block = 5; continue; }
                case 4:
                    return i2;
                case 5:
                    oA1 = api.java.lang.IllegalStateException.$allocate();
                    ((api.java.lang.IllegalStateException) oA1).$init(o1);
                    throw (Throwable) oA1;
                case 6:
                    o0 = ((api.androidx.viewpager.widget.ViewPager) self).infoForCurrentScrollPosition();
                    i3 = ((api.androidx.viewpager.widget.ViewPager) self).getClientWidth();
                    i4 = ((api.androidx.viewpager.widget.ViewPager) self).mPageMargin;
                    i5 = i3 + i4;
                    i4 = Float.floatToRawIntBits((float) i4);
                    i3 = Float.floatToRawIntBits((float) i3);
                    i4 = Float.floatToRawIntBits(Float.intBitsToFloat(i4) / Float.intBitsToFloat(i3));
                    i6 = ((api.androidx.viewpager.widget.ViewPager$ItemInfo) o0).position;
                    arg1 = Float.floatToRawIntBits((float) arg1);
                    arg1 = Float.floatToRawIntBits(Float.intBitsToFloat(arg1) / Float.intBitsToFloat(i3));
                    i3 = Float.floatToRawIntBits(((api.androidx.viewpager.widget.ViewPager$ItemInfo) o0).offset);
                    arg1 = Float.floatToRawIntBits(Float.intBitsToFloat(arg1) - Float.intBitsToFloat(i3));
                    i0 = Float.floatToRawIntBits(((api.androidx.viewpager.widget.ViewPager$ItemInfo) o0).widthFactor);
                    i0 = Float.floatToRawIntBits(Float.intBitsToFloat(i0) + Float.intBitsToFloat(i4));
                    arg1 = Float.floatToRawIntBits(Float.intBitsToFloat(arg1) / Float.intBitsToFloat(i0));
                    i0 = Float.floatToRawIntBits((float) i5);
                    i0 = Float.floatToRawIntBits(Float.intBitsToFloat(i0) * Float.intBitsToFloat(arg1));
                    i0 = (int) Float.intBitsToFloat(i0);
                    ((api.androidx.viewpager.widget.ViewPager) self).mCalledSuper = i2;
                    ((api.androidx.viewpager.widget.ViewPager) self).onPageScrolled(i6, Float.intBitsToFloat(arg1), i0);
                    arg1 = ((api.androidx.viewpager.widget.ViewPager) self).mCalledSuper;
                    if (arg1 == 0) { block = 8; continue; }
                case 7:
                    arg1 = 1;
                    return arg1;
                case 8:
                    oA1 = api.java.lang.IllegalStateException.$allocate();
                    ((api.java.lang.IllegalStateException) oA1).$init(o1);
                    throw (Throwable) oA1;
            }
        }
    }

    /** performDrag(F)Z */
    public static int performDrag(Object self, float arg1) throws Throwable {
        int bits1 = Float.floatToRawIntBits(arg1);
        Object o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o8 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0, i8 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = Float.floatToRawIntBits(((api.androidx.viewpager.widget.ViewPager) self).mLastMotionX);
                    i0 = Float.floatToRawIntBits(Float.intBitsToFloat(i0) - Float.intBitsToFloat(bits1));
                    ((api.androidx.viewpager.widget.ViewPager) self).mLastMotionX = Float.intBitsToFloat(bits1);
                    bits1 = ((api.android.view.View) self).getScrollX();
                    bits1 = Float.floatToRawIntBits((float) bits1);
                    bits1 = Float.floatToRawIntBits(Float.intBitsToFloat(bits1) + Float.intBitsToFloat(i0));
                    i0 = ((api.androidx.viewpager.widget.ViewPager) self).getClientWidth();
                    i0 = Float.floatToRawIntBits((float) i0);
                    i1 = Float.floatToRawIntBits(((api.androidx.viewpager.widget.ViewPager) self).mFirstOffset);
                    i1 = Float.floatToRawIntBits(Float.intBitsToFloat(i1) * Float.intBitsToFloat(i0));
                    i2 = Float.floatToRawIntBits(((api.androidx.viewpager.widget.ViewPager) self).mLastOffset);
                    i2 = Float.floatToRawIntBits(Float.intBitsToFloat(i2) * Float.intBitsToFloat(i0));
                    o3 = ((api.androidx.viewpager.widget.ViewPager) self).mItems;
                    i4 = 0;
                    o4 = null;
                    o3 = ((api.java.util.ArrayList) o3).get(i4);
                    o3 = bridge.Runtime.cast(o3, api.androidx.viewpager.widget.ViewPager$ItemInfo.class);
                    o5 = ((api.androidx.viewpager.widget.ViewPager) self).mItems;
                    i6 = ((api.java.util.ArrayList) o5).size();
                    i7 = 1;
                    i6 = i6 - i7;
                    o5 = ((api.java.util.ArrayList) o5).get(i6);
                    o5 = bridge.Runtime.cast(o5, api.androidx.viewpager.widget.ViewPager$ItemInfo.class);
                    i6 = ((api.androidx.viewpager.widget.ViewPager$ItemInfo) o3).position;
                    if (i6 == 0) { block = 2; continue; }
                case 1:
                    i1 = Float.floatToRawIntBits(((api.androidx.viewpager.widget.ViewPager$ItemInfo) o3).offset);
                    i1 = Float.floatToRawIntBits(Float.intBitsToFloat(i1) * Float.intBitsToFloat(i0));
                    i3 = i4;
                    block = 3; continue;
                case 2:
                    i3 = i7;
                case 3:
                    i6 = ((api.androidx.viewpager.widget.ViewPager$ItemInfo) o5).position;
                    o8 = ((api.androidx.viewpager.widget.ViewPager) self).mAdapter;
                    i8 = ((api.androidx.viewpager.widget.PagerAdapter) o8).getCount();
                    i8 = i8 - i7;
                    if (i6 == i8) { block = 5; continue; }
                case 4:
                    i2 = Float.floatToRawIntBits(((api.androidx.viewpager.widget.ViewPager$ItemInfo) o5).offset);
                    i2 = Float.floatToRawIntBits(Float.intBitsToFloat(i2) * Float.intBitsToFloat(i0));
                    i5 = i4;
                    block = 6; continue;
                case 5:
                    i5 = i7;
                case 6:
                    i6 = bridge.Runtime.cmpg(Float.intBitsToFloat(bits1), Float.intBitsToFloat(i1));
                    if (i6 >= 0) { block = 10; continue; }
                case 7:
                    if (i3 == 0) { block = 9; continue; }
                case 8:
                    bits1 = Float.floatToRawIntBits(Float.intBitsToFloat(i1) - Float.intBitsToFloat(bits1));
                    o2 = ((api.androidx.viewpager.widget.ViewPager) self).mLeftEdge;
                    bits1 = Float.floatToRawIntBits(api.java.lang.Math.abs(Float.intBitsToFloat(bits1)));
                    bits1 = Float.floatToRawIntBits(Float.intBitsToFloat(bits1) / Float.intBitsToFloat(i0));
                    ((api.android.widget.EdgeEffect) o2).onPull(Float.intBitsToFloat(bits1));
                    i4 = i7;
                case 9:
                    bits1 = i1;
                    block = 14; continue;
                case 10:
                    i1 = bridge.Runtime.cmpl(Float.intBitsToFloat(bits1), Float.intBitsToFloat(i2));
                    if (i1 <= 0) { block = 14; continue; }
                case 11:
                    if (i5 == 0) { block = 13; continue; }
                case 12:
                    bits1 = Float.floatToRawIntBits(Float.intBitsToFloat(bits1) - Float.intBitsToFloat(i2));
                    o1 = ((api.androidx.viewpager.widget.ViewPager) self).mRightEdge;
                    bits1 = Float.floatToRawIntBits(api.java.lang.Math.abs(Float.intBitsToFloat(bits1)));
                    bits1 = Float.floatToRawIntBits(Float.intBitsToFloat(bits1) / Float.intBitsToFloat(i0));
                    ((api.android.widget.EdgeEffect) o1).onPull(Float.intBitsToFloat(bits1));
                    i4 = i7;
                case 13:
                    bits1 = i2;
                case 14:
                    i0 = Float.floatToRawIntBits(((api.androidx.viewpager.widget.ViewPager) self).mLastMotionX);
                    i1 = (int) Float.intBitsToFloat(bits1);
                    i2 = Float.floatToRawIntBits((float) i1);
                    bits1 = Float.floatToRawIntBits(Float.intBitsToFloat(bits1) - Float.intBitsToFloat(i2));
                    i0 = Float.floatToRawIntBits(Float.intBitsToFloat(i0) + Float.intBitsToFloat(bits1));
                    ((api.androidx.viewpager.widget.ViewPager) self).mLastMotionX = Float.intBitsToFloat(i0);
                    bits1 = ((api.android.view.View) self).getScrollY();
                    ((api.android.view.View) self).scrollTo(i1, bits1);
                    ((api.androidx.viewpager.widget.ViewPager) self).pageScrolled(i1);
                    return i4;
            }
        }
    }

    /** recomputeScrollPosition(IIII)V */
    public static void recomputeScrollPosition(Object self, int arg1, int arg2, int arg3, int arg4) throws Throwable {
        Object o0 = null, oA1 = null, oA2 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg2 <= 0) { block = 5; continue; }
                case 1:
                    o0 = ((api.androidx.viewpager.widget.ViewPager) self).mItems;
                    i0 = ((api.java.util.ArrayList) o0).isEmpty();
                    if (i0 != 0) { block = 5; continue; }
                case 2:
                    o0 = ((api.androidx.viewpager.widget.ViewPager) self).mScroller;
                    i0 = ((api.android.widget.Scroller) o0).isFinished();
                    if (i0 != 0) { block = 4; continue; }
                case 3:
                    oA1 = ((api.androidx.viewpager.widget.ViewPager) self).mScroller;
                    arg2 = ((api.androidx.viewpager.widget.ViewPager) self).getCurrentItem();
                    arg3 = ((api.androidx.viewpager.widget.ViewPager) self).getClientWidth();
                    arg2 = arg2 * arg3;
                    ((api.android.widget.Scroller) oA1).setFinalX(arg2);
                    block = 10; continue;
                case 4:
                    i0 = ((api.android.view.View) self).getPaddingLeft();
                    arg1 = arg1 - i0;
                    i0 = ((api.android.view.View) self).getPaddingRight();
                    arg1 = arg1 - i0;
                    arg1 = arg1 + arg3;
                    arg3 = ((api.android.view.View) self).getPaddingLeft();
                    arg2 = arg2 - arg3;
                    arg3 = ((api.android.view.View) self).getPaddingRight();
                    arg2 = arg2 - arg3;
                    arg2 = arg2 + arg4;
                    arg3 = ((api.android.view.View) self).getScrollX();
                    arg3 = Float.floatToRawIntBits((float) arg3);
                    arg2 = Float.floatToRawIntBits((float) arg2);
                    arg3 = Float.floatToRawIntBits(Float.intBitsToFloat(arg3) / Float.intBitsToFloat(arg2));
                    arg1 = Float.floatToRawIntBits((float) arg1);
                    arg3 = Float.floatToRawIntBits(Float.intBitsToFloat(arg3) * Float.intBitsToFloat(arg1));
                    arg1 = (int) Float.intBitsToFloat(arg3);
                    arg2 = ((api.android.view.View) self).getScrollY();
                    ((api.android.view.View) self).scrollTo(arg1, arg2);
                    block = 10; continue;
                case 5:
                    arg2 = ((api.androidx.viewpager.widget.ViewPager) self).mCurItem;
                    oA2 = ((api.androidx.viewpager.widget.ViewPager) self).infoForPosition(arg2);
                    if (oA2 == null) { block = 7; continue; }
                case 6:
                    arg2 = Float.floatToRawIntBits(((api.androidx.viewpager.widget.ViewPager$ItemInfo) oA2).offset);
                    arg3 = Float.floatToRawIntBits(((api.androidx.viewpager.widget.ViewPager) self).mLastOffset);
                    arg2 = Float.floatToRawIntBits(api.java.lang.Math.min(Float.intBitsToFloat(arg2), Float.intBitsToFloat(arg3)));
                    block = 8; continue;
                case 7:
                    arg2 = 0;
                    oA2 = null;
                case 8:
                    arg3 = ((api.android.view.View) self).getPaddingLeft();
                    arg1 = arg1 - arg3;
                    arg3 = ((api.android.view.View) self).getPaddingRight();
                    arg1 = arg1 - arg3;
                    arg1 = Float.floatToRawIntBits((float) arg1);
                    arg2 = Float.floatToRawIntBits(Float.intBitsToFloat(arg2) * Float.intBitsToFloat(arg1));
                    arg1 = (int) Float.intBitsToFloat(arg2);
                    arg2 = ((api.android.view.View) self).getScrollX();
                    if (arg1 == arg2) { block = 10; continue; }
                case 9:
                    arg2 = 0;
                    oA2 = null;
                    ((api.androidx.viewpager.widget.ViewPager) self).completeScroll(arg2);
                    arg2 = ((api.android.view.View) self).getScrollY();
                    ((api.android.view.View) self).scrollTo(arg1, arg2);
                case 10:
                    return;
            }
        }
    }

    /** removeNonDecorViews()V */
    public static void removeNonDecorViews(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 0;
                    o0 = null;
                case 1:
                    i1 = ((api.android.view.ViewGroup) self).getChildCount();
                    if (i0 >= i1) { block = 5; continue; }
                case 2:
                    o1 = ((api.android.view.ViewGroup) self).getChildAt(i0);
                    o1 = ((api.android.view.View) o1).getLayoutParams();
                    o1 = bridge.Runtime.cast(o1, api.androidx.viewpager.widget.ViewPager$LayoutParams.class);
                    i1 = ((api.androidx.viewpager.widget.ViewPager$LayoutParams) o1).isDecor;
                    if (i1 != 0) { block = 4; continue; }
                case 3:
                    ((api.android.view.ViewGroup) self).removeViewAt(i0);
                    i0 = i0 + -1;
                case 4:
                    i0 = i0 + 1;
                    block = 1; continue;
                case 5:
                    return;
            }
        }
    }

    /** requestParentDisallowInterceptTouchEvent(Z)V */
    public static void requestParentDisallowInterceptTouchEvent(Object self, int arg1) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.android.view.View) self).getParent();
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    ((api.android.view.ViewParent) o0).requestDisallowInterceptTouchEvent(arg1);
                case 2:
                    return;
            }
        }
    }

    /** resetTouch()Z */
    public static int resetTouch(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = -1;
                    ((api.androidx.viewpager.widget.ViewPager) self).mActivePointerId = i0;
                    ((api.androidx.viewpager.widget.ViewPager) self).endDrag();
                    o0 = ((api.androidx.viewpager.widget.ViewPager) self).mLeftEdge;
                    ((api.android.widget.EdgeEffect) o0).onRelease();
                    o0 = ((api.androidx.viewpager.widget.ViewPager) self).mRightEdge;
                    ((api.android.widget.EdgeEffect) o0).onRelease();
                    o0 = ((api.androidx.viewpager.widget.ViewPager) self).mLeftEdge;
                    i0 = ((api.android.widget.EdgeEffect) o0).isFinished();
                    if (i0 != 0) { block = 4; continue; }
                case 1:
                    o0 = ((api.androidx.viewpager.widget.ViewPager) self).mRightEdge;
                    i0 = ((api.android.widget.EdgeEffect) o0).isFinished();
                    if (i0 == 0) { block = 3; continue; }
                case 2:
                    block = 4; continue;
                case 3:
                    i0 = 0;
                    o0 = null;
                    block = 5; continue;
                case 4:
                    i0 = 1;
                case 5:
                    return i0;
            }
        }
    }

    /** scrollToItem(IZIZ)V */
    public static void scrollToItem(Object self, int arg1, int arg2, int arg3, int arg4) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.viewpager.widget.ViewPager) self).infoForPosition(arg1);
                    i1 = 0;
                    o1 = null;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    i2 = ((api.androidx.viewpager.widget.ViewPager) self).getClientWidth();
                    i2 = Float.floatToRawIntBits((float) i2);
                    i3 = Float.floatToRawIntBits(((api.androidx.viewpager.widget.ViewPager) self).mFirstOffset);
                    i0 = Float.floatToRawIntBits(((api.androidx.viewpager.widget.ViewPager$ItemInfo) o0).offset);
                    i4 = Float.floatToRawIntBits(((api.androidx.viewpager.widget.ViewPager) self).mLastOffset);
                    i0 = Float.floatToRawIntBits(api.java.lang.Math.min(Float.intBitsToFloat(i0), Float.intBitsToFloat(i4)));
                    i0 = Float.floatToRawIntBits(api.java.lang.Math.max(Float.intBitsToFloat(i3), Float.intBitsToFloat(i0)));
                    i2 = Float.floatToRawIntBits(Float.intBitsToFloat(i2) * Float.intBitsToFloat(i0));
                    i0 = (int) Float.intBitsToFloat(i2);
                    block = 3; continue;
                case 2:
                    i0 = i1;
                case 3:
                    if (arg2 == 0) { block = 6; continue; }
                case 4:
                    ((api.androidx.viewpager.widget.ViewPager) self).smoothScrollTo(i0, i1, arg3);
                    if (arg4 == 0) { block = 9; continue; }
                case 5:
                    ((api.androidx.viewpager.widget.ViewPager) self).dispatchOnPageSelected(arg1);
                    block = 9; continue;
                case 6:
                    if (arg4 == 0) { block = 8; continue; }
                case 7:
                    ((api.androidx.viewpager.widget.ViewPager) self).dispatchOnPageSelected(arg1);
                case 8:
                    ((api.androidx.viewpager.widget.ViewPager) self).completeScroll(i1);
                    ((api.android.view.View) self).scrollTo(i0, i1);
                    ((api.androidx.viewpager.widget.ViewPager) self).pageScrolled(i0);
                case 9:
                    return;
            }
        }
    }

    /** setScrollingCacheEnabled(Z)V */
    public static void setScrollingCacheEnabled(Object self, int arg1) throws Throwable {
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.androidx.viewpager.widget.ViewPager) self).mScrollingCacheEnabled;
                    if (i0 == arg1) { block = 2; continue; }
                case 1:
                    ((api.androidx.viewpager.widget.ViewPager) self).mScrollingCacheEnabled = arg1;
                case 2:
                    return;
            }
        }
    }

    /** sortChildDrawingOrder()V */
    public static void sortChildDrawingOrder(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.androidx.viewpager.widget.ViewPager) self).mDrawingOrder;
                    if (i0 == 0) { block = 8; continue; }
                case 1:
                    o0 = ((api.androidx.viewpager.widget.ViewPager) self).mDrawingOrderedChildren;
                    if (o0 != null) { block = 3; continue; }
                case 2:
                    o0 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o0).$init();
                    ((api.androidx.viewpager.widget.ViewPager) self).mDrawingOrderedChildren = o0;
                    block = 4; continue;
                case 3:
                    ((api.java.util.ArrayList) o0).clear();
                case 4:
                    i0 = ((api.android.view.ViewGroup) self).getChildCount();
                    i1 = 0;
                    o1 = null;
                case 5:
                    if (i1 >= i0) { block = 7; continue; }
                case 6:
                    o2 = ((api.android.view.ViewGroup) self).getChildAt(i1);
                    o3 = ((api.androidx.viewpager.widget.ViewPager) self).mDrawingOrderedChildren;
                    ((api.java.util.ArrayList) o3).add(o2);
                    i1 = i1 + 1;
                    block = 5; continue;
                case 7:
                    o0 = ((api.androidx.viewpager.widget.ViewPager) self).mDrawingOrderedChildren;
                    o1 = api.androidx.viewpager.widget.ViewPager.sPositionComparator;
                    api.java.util.Collections.sort(o0, o1);
                case 8:
                    return;
            }
        }
    }

    /** addFocusables(Ljava/util/ArrayList;II)V */
    public static void addFocusables(Object self, Object arg1, int arg2, int arg3) throws Throwable {
        Object o2 = null, o3 = null, o4 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.java.util.ArrayList) arg1).size();
                    i1 = ((api.android.view.ViewGroup) self).getDescendantFocusability();
                    i2 = 0x60000;
                    if (i1 == i2) { block = 8; continue; }
                case 1:
                    i2 = 0;
                    o2 = null;
                case 2:
                    i3 = ((api.android.view.ViewGroup) self).getChildCount();
                    if (i2 >= i3) { block = 8; continue; }
                case 3:
                    o3 = ((api.android.view.ViewGroup) self).getChildAt(i2);
                    i4 = ((api.android.view.View) o3).getVisibility();
                    if (i4 != 0) { block = 7; continue; }
                case 4:
                    o4 = ((api.androidx.viewpager.widget.ViewPager) self).infoForChild(o3);
                    if (o4 == null) { block = 7; continue; }
                case 5:
                    i4 = ((api.androidx.viewpager.widget.ViewPager$ItemInfo) o4).position;
                    i5 = ((api.androidx.viewpager.widget.ViewPager) self).mCurItem;
                    if (i4 != i5) { block = 7; continue; }
                case 6:
                    ((api.android.view.View) o3).addFocusables(arg1, arg2, arg3);
                case 7:
                    i2 = i2 + 1;
                    block = 2; continue;
                case 8:
                    arg2 = 0x40000;
                    if (i1 != arg2) { block = 10; continue; }
                case 9:
                    arg2 = ((api.java.util.ArrayList) arg1).size();
                    if (i0 != arg2) { block = 17; continue; }
                case 10:
                    arg2 = ((api.android.view.View) self).isFocusable();
                    if (arg2 != 0) { block = 12; continue; }
                case 11:
                    return;
                case 12:
                    arg2 = 1;
                    arg3 = arg3 & arg2;
                    if (arg3 != arg2) { block = 16; continue; }
                case 13:
                    arg2 = ((api.android.view.View) self).isInTouchMode();
                    if (arg2 == 0) { block = 16; continue; }
                case 14:
                    arg2 = ((api.android.view.View) self).isFocusableInTouchMode();
                    if (arg2 != 0) { block = 16; continue; }
                case 15:
                    return;
                case 16:
                    ((api.java.util.ArrayList) arg1).add(self);
                case 17:
                    return;
            }
        }
    }

    /** addNewItem(II)Landroidx/viewpager/widget/ViewPager$ItemInfo; */
    public static Object addNewItem(Object self, int arg1, int arg2) throws Throwable {
        Object o0 = null, o1 = null, oA1 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.androidx.viewpager.widget.ViewPager$ItemInfo.$allocate();
                    ((api.androidx.viewpager.widget.ViewPager$ItemInfo) o0).$init();
                    ((api.androidx.viewpager.widget.ViewPager$ItemInfo) o0).position = arg1;
                    o1 = ((api.androidx.viewpager.widget.ViewPager) self).mAdapter;
                    o1 = ((api.androidx.viewpager.widget.PagerAdapter) o1).instantiateItem$2(self, arg1);
                    ((api.androidx.viewpager.widget.ViewPager$ItemInfo) o0).object = o1;
                    o1 = ((api.androidx.viewpager.widget.ViewPager) self).mAdapter;
                    arg1 = Float.floatToRawIntBits(((api.androidx.viewpager.widget.PagerAdapter) o1).getPageWidth(arg1));
                    ((api.androidx.viewpager.widget.ViewPager$ItemInfo) o0).widthFactor = Float.intBitsToFloat(arg1);
                    if (arg2 < 0) { block = 4; continue; }
                case 1:
                    oA1 = ((api.androidx.viewpager.widget.ViewPager) self).mItems;
                    arg1 = ((api.java.util.ArrayList) oA1).size();
                    if (arg2 < arg1) { block = 3; continue; }
                case 2:
                    block = 4; continue;
                case 3:
                    oA1 = ((api.androidx.viewpager.widget.ViewPager) self).mItems;
                    ((api.java.util.ArrayList) oA1).add(arg2, o0);
                    block = 5; continue;
                case 4:
                    oA1 = ((api.androidx.viewpager.widget.ViewPager) self).mItems;
                    ((api.java.util.ArrayList) oA1).add(o0);
                case 5:
                    return o0;
            }
        }
    }

    /** addOnAdapterChangeListener(Landroidx/viewpager/widget/ViewPager$OnAdapterChangeListener;)V */
    public static void addOnAdapterChangeListener(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.viewpager.widget.ViewPager) self).mAdapterChangeListeners;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    o0 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o0).$init();
                    ((api.androidx.viewpager.widget.ViewPager) self).mAdapterChangeListeners = o0;
                case 2:
                    o0 = ((api.androidx.viewpager.widget.ViewPager) self).mAdapterChangeListeners;
                    ((api.java.util.List) o0).add(arg1);
                    return;
            }
        }
    }

    /** addOnPageChangeListener(Landroidx/viewpager/widget/ViewPager$OnPageChangeListener;)V */
    public static void addOnPageChangeListener(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.viewpager.widget.ViewPager) self).mOnPageChangeListeners;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    o0 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o0).$init();
                    ((api.androidx.viewpager.widget.ViewPager) self).mOnPageChangeListeners = o0;
                case 2:
                    o0 = ((api.androidx.viewpager.widget.ViewPager) self).mOnPageChangeListeners;
                    ((api.java.util.List) o0).add(arg1);
                    return;
            }
        }
    }

    /** addTouchables(Ljava/util/ArrayList;)V */
    public static void addTouchables(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 0;
                    o0 = null;
                case 1:
                    i1 = ((api.android.view.ViewGroup) self).getChildCount();
                    if (i0 >= i1) { block = 7; continue; }
                case 2:
                    o1 = ((api.android.view.ViewGroup) self).getChildAt(i0);
                    i2 = ((api.android.view.View) o1).getVisibility();
                    if (i2 != 0) { block = 6; continue; }
                case 3:
                    o2 = ((api.androidx.viewpager.widget.ViewPager) self).infoForChild(o1);
                    if (o2 == null) { block = 6; continue; }
                case 4:
                    i2 = ((api.androidx.viewpager.widget.ViewPager$ItemInfo) o2).position;
                    i3 = ((api.androidx.viewpager.widget.ViewPager) self).mCurItem;
                    if (i2 != i3) { block = 6; continue; }
                case 5:
                    ((api.android.view.View) o1).addTouchables(arg1);
                case 6:
                    i0 = i0 + 1;
                    block = 1; continue;
                case 7:
                    return;
            }
        }
    }

    /** addView(Landroid/view/View;ILandroid/view/ViewGroup$LayoutParams;)V */
    public static void addView(Object self, Object arg1, int arg2, Object arg3) throws Throwable {
        Object o0 = null, oA2 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.androidx.viewpager.widget.ViewPager) self).checkLayoutParams(arg3);
                    if (i0 != 0) { block = 2; continue; }
                case 1:
                    arg3 = ((api.androidx.viewpager.widget.ViewPager) self).generateLayoutParams(arg3);
                case 2:
                    o0 = arg3;
                    o0 = bridge.Runtime.cast(o0, api.androidx.viewpager.widget.ViewPager$LayoutParams.class);
                    i1 = ((api.androidx.viewpager.widget.ViewPager$LayoutParams) o0).isDecor;
                    i2 = api.androidx.viewpager.widget.ViewPager.isDecorView(arg1);
                    i1 = i1 | i2;
                    ((api.androidx.viewpager.widget.ViewPager$LayoutParams) o0).isDecor = i1;
                    i2 = ((api.androidx.viewpager.widget.ViewPager) self).mInLayout;
                    if (i2 == 0) { block = 6; continue; }
                case 3:
                    if (i1 != 0) { block = 5; continue; }
                case 4:
                    i1 = 1;
                    ((api.androidx.viewpager.widget.ViewPager$LayoutParams) o0).needsMeasure = i1;
                    ((api.android.view.ViewGroup) self).addViewInLayout(arg1, arg2, arg3);
                    block = 7; continue;
                case 5:
                    arg1 = api.java.lang.IllegalStateException.$allocate();
                    oA2 = "Cannot add pager decor view during layout";
                    ((api.java.lang.IllegalStateException) arg1).$init(oA2);
                    throw (Throwable) arg1;
                case 6:
                    ((api.android.view.ViewGroup) self).$parent$addView(arg1, arg2, arg3);
                case 7:
                    return;
            }
        }
    }

    /** arrowScroll(I)Z */
    public static int arrowScroll(Object self, int arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.android.view.View) self).findFocus();
                    i1 = 0;
                    o1 = null;
                    if (o0 != self) { block = 2; continue; }
                case 1:
                    o0 = o1;
                    block = 12; continue;
                case 2:
                    if (o0 == null) { block = 12; continue; }
                case 3:
                    o2 = ((api.android.view.View) o0).getParent();
                case 4:
                    i3 = (o2 instanceof api.android.view.ViewGroup ? 1 : 0);
                    if (i3 == 0) { block = 8; continue; }
                case 5:
                    if (o2 != self) { block = 7; continue; }
                case 6:
                    block = 12; continue;
                case 7:
                    o2 = ((api.android.view.ViewParent) o2).getParent();
                    block = 4; continue;
                case 8:
                    o2 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o2).$init();
                    o3 = ((api.java.lang.Object) o0).$getClass();
                    o3 = ((api.java.lang.Class) o3).getSimpleName();
                    ((api.java.lang.StringBuilder) o2).append(o3);
                    o0 = ((api.android.view.View) o0).getParent();
                case 9:
                    i3 = (o0 instanceof api.android.view.ViewGroup ? 1 : 0);
                    if (i3 == 0) { block = 11; continue; }
                case 10:
                    o3 = " => ";
                    ((api.java.lang.StringBuilder) o2).append(o3);
                    o3 = ((api.java.lang.Object) o0).$getClass();
                    o3 = ((api.java.lang.Class) o3).getSimpleName();
                    ((api.java.lang.StringBuilder) o2).append(o3);
                    o0 = ((api.android.view.ViewParent) o0).getParent();
                    block = 9; continue;
                case 11:
                    o0 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o0).$init();
                    o3 = "arrowScroll tried to find focus based on non-child current focused view ";
                    ((api.java.lang.StringBuilder) o0).append(o3);
                    o2 = ((api.java.lang.StringBuilder) o2).$toString();
                    ((api.java.lang.StringBuilder) o0).append(o2);
                    o0 = ((api.java.lang.StringBuilder) o0).$toString();
                    o2 = "ViewPager";
                    api.io.sentry.android.core.SentryLogcatAdapter.d(o2, o0);
                    block = 1; continue;
                case 12:
                    o1 = api.android.view.FocusFinder.getInstance();
                    o1 = ((api.android.view.FocusFinder) o1).findNextFocus(self, o0, arg1);
                    i2 = 66;
                    i3 = 17;
                    if (o1 == null) { block = 24; continue; }
                case 13:
                    if (o1 == o0) { block = 24; continue; }
                case 14:
                    if (arg1 != i3) { block = 19; continue; }
                case 15:
                    o2 = ((api.androidx.viewpager.widget.ViewPager) self).mTempRect;
                    o2 = ((api.androidx.viewpager.widget.ViewPager) self).getChildRectInPagerCoordinates(o2, o1);
                    i2 = ((api.android.graphics.Rect) o2).left;
                    o3 = ((api.androidx.viewpager.widget.ViewPager) self).mTempRect;
                    o3 = ((api.androidx.viewpager.widget.ViewPager) self).getChildRectInPagerCoordinates(o3, o0);
                    i3 = ((api.android.graphics.Rect) o3).left;
                    if (o0 == null) { block = 18; continue; }
                case 16:
                    if (i2 < i3) { block = 18; continue; }
                case 17:
                    i0 = ((api.androidx.viewpager.widget.ViewPager) self).pageLeft();
                    block = 33; continue;
                case 18:
                    i0 = ((api.android.view.View) o1).requestFocus();
                    block = 33; continue;
                case 19:
                    if (arg1 != i2) { block = 30; continue; }
                case 20:
                    o2 = ((api.androidx.viewpager.widget.ViewPager) self).mTempRect;
                    o2 = ((api.androidx.viewpager.widget.ViewPager) self).getChildRectInPagerCoordinates(o2, o1);
                    i2 = ((api.android.graphics.Rect) o2).left;
                    o3 = ((api.androidx.viewpager.widget.ViewPager) self).mTempRect;
                    o3 = ((api.androidx.viewpager.widget.ViewPager) self).getChildRectInPagerCoordinates(o3, o0);
                    i3 = ((api.android.graphics.Rect) o3).left;
                    if (o0 == null) { block = 23; continue; }
                case 21:
                    if (i2 > i3) { block = 23; continue; }
                case 22:
                    i0 = ((api.androidx.viewpager.widget.ViewPager) self).pageRight();
                    block = 33; continue;
                case 23:
                    i0 = ((api.android.view.View) o1).requestFocus();
                    block = 33; continue;
                case 24:
                    if (arg1 == i3) { block = 32; continue; }
                case 25:
                    i0 = 1;
                    if (arg1 != i0) { block = 27; continue; }
                case 26:
                    block = 32; continue;
                case 27:
                    if (arg1 == i2) { block = 31; continue; }
                case 28:
                    i0 = 2;
                    if (arg1 != i0) { block = 30; continue; }
                case 29:
                    block = 31; continue;
                case 30:
                    i0 = 0;
                    o0 = null;
                    block = 33; continue;
                case 31:
                    i0 = ((api.androidx.viewpager.widget.ViewPager) self).pageRight();
                    block = 33; continue;
                case 32:
                    i0 = ((api.androidx.viewpager.widget.ViewPager) self).pageLeft();
                case 33:
                    if (i0 == 0) { block = 35; continue; }
                case 34:
                    arg1 = api.android.view.SoundEffectConstants.getContantForFocusDirection(arg1);
                    ((api.android.view.View) self).playSoundEffect(arg1);
                case 35:
                    return i0;
            }
        }
    }

    /** beginFakeDrag()Z */
    public static int beginFakeDrag(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o6 = null, o7 = null, o8 = null, o9 = null;
        int i0 = 0, i1 = 0, i6 = 0, i7 = 0, i8 = 0, i9 = 0;
        long l2 = 0L, l4 = 0L, l10 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.androidx.viewpager.widget.ViewPager) self).mIsBeingDragged;
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    i0 = 0;
                    o0 = null;
                    return i0;
                case 2:
                    i0 = 1;
                    ((api.androidx.viewpager.widget.ViewPager) self).mFakeDragging = i0;
                    ((api.androidx.viewpager.widget.ViewPager) self).setScrollState(i0);
                    i1 = 0;
                    o1 = null;
                    ((api.androidx.viewpager.widget.ViewPager) self).mLastMotionX = Float.intBitsToFloat(i1);
                    ((api.androidx.viewpager.widget.ViewPager) self).mInitialMotionX = Float.intBitsToFloat(i1);
                    o1 = ((api.androidx.viewpager.widget.ViewPager) self).mVelocityTracker;
                    if (o1 != null) { block = 4; continue; }
                case 3:
                    o1 = api.android.view.VelocityTracker.obtain();
                    ((api.androidx.viewpager.widget.ViewPager) self).mVelocityTracker = o1;
                    block = 5; continue;
                case 4:
                    ((api.android.view.VelocityTracker) o1).clear();
                case 5:
                    l10 = api.android.os.SystemClock.uptimeMillis();
                    i8 = 0;
                    o8 = null;
                    i9 = 0;
                    o9 = null;
                    i6 = 0;
                    o6 = null;
                    i7 = 0;
                    o7 = null;
                    l2 = l10;
                    l4 = l10;
                    o1 = api.android.view.MotionEvent.obtain(l2, l4, i6, Float.intBitsToFloat(i7), Float.intBitsToFloat(i8), i9);
                    o2 = ((api.androidx.viewpager.widget.ViewPager) self).mVelocityTracker;
                    ((api.android.view.VelocityTracker) o2).addMovement(o1);
                    ((api.android.view.MotionEvent) o1).recycle();
                    ((api.androidx.viewpager.widget.ViewPager) self).mFakeDragBeginTime = l10;
                    return i0;
            }
        }
    }

    /** canScroll(Landroid/view/View;ZIII)Z */
    public static int canScroll(Object self, Object arg1, int arg2, int arg3, int arg4, int arg5) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o6 = null, o7 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i8 = 0, i9 = 0, i10 = 0, i11 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = arg1;
                    i1 = (o0 instanceof api.android.view.ViewGroup ? 1 : 0);
                    i2 = 1;
                    if (i1 == 0) { block = 10; continue; }
                case 1:
                    o1 = o0;
                    o1 = bridge.Runtime.cast(o1, api.android.view.ViewGroup.class);
                    i3 = ((api.android.view.View) arg1).getScrollX();
                    i4 = ((api.android.view.View) arg1).getScrollY();
                    i5 = ((api.android.view.ViewGroup) o1).getChildCount();
                    i5 = i5 - i2;
                case 2:
                    if (i5 < 0) { block = 10; continue; }
                case 3:
                    o7 = ((api.android.view.ViewGroup) o1).getChildAt(i5);
                    i6 = arg4 + i3;
                    i8 = ((api.android.view.View) o7).getLeft();
                    if (i6 < i8) { block = 9; continue; }
                case 4:
                    i8 = ((api.android.view.View) o7).getRight();
                    if (i6 >= i8) { block = 9; continue; }
                case 5:
                    i8 = arg5 + i4;
                    i9 = ((api.android.view.View) o7).getTop();
                    if (i8 < i9) { block = 9; continue; }
                case 6:
                    i9 = ((api.android.view.View) o7).getBottom();
                    if (i8 >= i9) { block = 9; continue; }
                case 7:
                    i9 = ((api.android.view.View) o7).getLeft();
                    i10 = i6 - i9;
                    i6 = ((api.android.view.View) o7).getTop();
                    i11 = i8 - i6;
                    i8 = 1;
                    o6 = self;
                    i9 = arg3;
                    i6 = ((api.androidx.viewpager.widget.ViewPager) o6).canScroll(o7, i8, i9, i10, i11);
                    if (i6 == 0) { block = 9; continue; }
                case 8:
                    return i2;
                case 9:
                    i5 = i5 + -1;
                    block = 2; continue;
                case 10:
                    if (arg2 == 0) { block = 13; continue; }
                case 11:
                    i1 = arg3;
                    i1 = -i1;
                    i0 = ((api.android.view.View) arg1).canScrollHorizontally(i1);
                    if (i0 == 0) { block = 13; continue; }
                case 12:
                    block = 14; continue;
                case 13:
                    i2 = 0;
                    o2 = null;
                case 14:
                    return i2;
            }
        }
    }

    /** canScrollHorizontally(I)Z */
    public static int canScrollHorizontally(Object self, int arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.viewpager.widget.ViewPager) self).mAdapter;
                    i1 = 0;
                    o1 = null;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    return i1;
                case 2:
                    i0 = ((api.androidx.viewpager.widget.ViewPager) self).getClientWidth();
                    i2 = ((api.android.view.View) self).getScrollX();
                    i3 = 1;
                    if (arg1 >= 0) { block = 6; continue; }
                case 3:
                    arg1 = Float.floatToRawIntBits((float) i0);
                    i0 = Float.floatToRawIntBits(((api.androidx.viewpager.widget.ViewPager) self).mFirstOffset);
                    arg1 = Float.floatToRawIntBits(Float.intBitsToFloat(arg1) * Float.intBitsToFloat(i0));
                    arg1 = (int) Float.intBitsToFloat(arg1);
                    if (i2 <= arg1) { block = 5; continue; }
                case 4:
                    i1 = i3;
                case 5:
                    return i1;
                case 6:
                    if (arg1 <= 0) { block = 9; continue; }
                case 7:
                    arg1 = Float.floatToRawIntBits((float) i0);
                    i0 = Float.floatToRawIntBits(((api.androidx.viewpager.widget.ViewPager) self).mLastOffset);
                    arg1 = Float.floatToRawIntBits(Float.intBitsToFloat(arg1) * Float.intBitsToFloat(i0));
                    arg1 = (int) Float.intBitsToFloat(arg1);
                    if (i2 >= arg1) { block = 9; continue; }
                case 8:
                    i1 = i3;
                case 9:
                    return i1;
            }
        }
    }

    /** checkLayoutParams(Landroid/view/ViewGroup$LayoutParams;)Z */
    public static int checkLayoutParams(Object self, Object arg1) throws Throwable {
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = (arg1 instanceof api.androidx.viewpager.widget.ViewPager$LayoutParams ? 1 : 0);
                    if (i0 == 0) { block = 3; continue; }
                case 1:
                    iA1 = ((api.android.view.ViewGroup) self).$parent$checkLayoutParams(arg1);
                    if (iA1 == 0) { block = 3; continue; }
                case 2:
                    iA1 = 1;
                    block = 4; continue;
                case 3:
                    iA1 = 0;
                    arg1 = null;
                case 4:
                    return iA1;
            }
        }
    }

    /** clearOnPageChangeListeners()V */
    public static void clearOnPageChangeListeners(Object self) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.viewpager.widget.ViewPager) self).mOnPageChangeListeners;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    ((api.java.util.List) o0).clear();
                case 2:
                    return;
            }
        }
    }

    /** computeScroll()V */
    public static void computeScroll(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 1;
                    ((api.androidx.viewpager.widget.ViewPager) self).mIsScrollStarted = i0;
                    o1 = ((api.androidx.viewpager.widget.ViewPager) self).mScroller;
                    i1 = ((api.android.widget.Scroller) o1).isFinished();
                    if (i1 != 0) { block = 7; continue; }
                case 1:
                    o1 = ((api.androidx.viewpager.widget.ViewPager) self).mScroller;
                    i1 = ((api.android.widget.Scroller) o1).computeScrollOffset();
                    if (i1 == 0) { block = 7; continue; }
                case 2:
                    i0 = ((api.android.view.View) self).getScrollX();
                    i1 = ((api.android.view.View) self).getScrollY();
                    o2 = ((api.androidx.viewpager.widget.ViewPager) self).mScroller;
                    i2 = ((api.android.widget.Scroller) o2).getCurrX();
                    o3 = ((api.androidx.viewpager.widget.ViewPager) self).mScroller;
                    i3 = ((api.android.widget.Scroller) o3).getCurrY();
                    if (i0 != i2) { block = 4; continue; }
                case 3:
                    if (i1 == i3) { block = 6; continue; }
                case 4:
                    ((api.android.view.View) self).scrollTo(i2, i3);
                    i0 = ((api.androidx.viewpager.widget.ViewPager) self).pageScrolled(i2);
                    if (i0 != 0) { block = 6; continue; }
                case 5:
                    o0 = ((api.androidx.viewpager.widget.ViewPager) self).mScroller;
                    ((api.android.widget.Scroller) o0).abortAnimation();
                    i0 = 0;
                    o0 = null;
                    ((api.android.view.View) self).scrollTo(i0, i3);
                case 6:
                    api.androidx.core.view.ViewCompat.postInvalidateOnAnimation(self);
                    return;
                case 7:
                    ((api.androidx.viewpager.widget.ViewPager) self).completeScroll(i0);
                    return;
            }
        }
    }

    /** dataSetChanged()V */
    public static void dataSetChanged(Object self) throws Throwable {
        Object o0 = null, o1 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0, i8 = 0, i9 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.viewpager.widget.ViewPager) self).mAdapter;
                    i0 = ((api.androidx.viewpager.widget.PagerAdapter) o0).getCount();
                    ((api.androidx.viewpager.widget.ViewPager) self).mExpectedAdapterCount = i0;
                    o1 = ((api.androidx.viewpager.widget.ViewPager) self).mItems;
                    i1 = ((api.java.util.ArrayList) o1).size();
                    i2 = ((api.androidx.viewpager.widget.ViewPager) self).mOffscreenPageLimit;
                    i2 = i2 * 2;
                    i3 = 1;
                    i2 = i2 + i3;
                    i4 = 0;
                    o4 = null;
                    if (i1 >= i2) { block = 3; continue; }
                case 1:
                    o1 = ((api.androidx.viewpager.widget.ViewPager) self).mItems;
                    i1 = ((api.java.util.ArrayList) o1).size();
                    if (i1 >= i0) { block = 3; continue; }
                case 2:
                    i1 = i3;
                    block = 4; continue;
                case 3:
                    i1 = i4;
                case 4:
                    i2 = ((api.androidx.viewpager.widget.ViewPager) self).mCurItem;
                    i5 = i4;
                    i6 = i5;
                case 5:
                    o7 = ((api.androidx.viewpager.widget.ViewPager) self).mItems;
                    i7 = ((api.java.util.ArrayList) o7).size();
                    if (i5 >= i7) { block = 19; continue; }
                case 6:
                    o7 = ((api.androidx.viewpager.widget.ViewPager) self).mItems;
                    o7 = ((api.java.util.ArrayList) o7).get(i5);
                    o7 = bridge.Runtime.cast(o7, api.androidx.viewpager.widget.ViewPager$ItemInfo.class);
                    o8 = ((api.androidx.viewpager.widget.ViewPager) self).mAdapter;
                    o9 = ((api.androidx.viewpager.widget.ViewPager$ItemInfo) o7).object;
                    i8 = ((api.androidx.viewpager.widget.PagerAdapter) o8).getItemPosition(o9);
                    i9 = -1;
                    if (i8 != i9) { block = 8; continue; }
                case 7:
                    block = 18; continue;
                case 8:
                    i9 = -2;
                    if (i8 != i9) { block = 14; continue; }
                case 9:
                    o1 = ((api.androidx.viewpager.widget.ViewPager) self).mItems;
                    ((api.java.util.ArrayList) o1).remove(i5);
                    i5 = i5 + -1;
                    if (i6 != 0) { block = 11; continue; }
                case 10:
                    o1 = ((api.androidx.viewpager.widget.ViewPager) self).mAdapter;
                    ((api.androidx.viewpager.widget.PagerAdapter) o1).startUpdate$2(self);
                    i6 = i3;
                case 11:
                    o1 = ((api.androidx.viewpager.widget.ViewPager) self).mAdapter;
                    i8 = ((api.androidx.viewpager.widget.ViewPager$ItemInfo) o7).position;
                    o9 = ((api.androidx.viewpager.widget.ViewPager$ItemInfo) o7).object;
                    ((api.androidx.viewpager.widget.PagerAdapter) o1).destroyItem$2(self, i8, o9);
                    i1 = ((api.androidx.viewpager.widget.ViewPager) self).mCurItem;
                    i7 = ((api.androidx.viewpager.widget.ViewPager$ItemInfo) o7).position;
                    if (i1 != i7) { block = 13; continue; }
                case 12:
                    i2 = i0 + -1;
                    i1 = api.java.lang.Math.min(i1, i2);
                    i1 = api.java.lang.Math.max(i4, i1);
                    i2 = i1;
                case 13:
                    i1 = i3;
                    block = 18; continue;
                case 14:
                    i9 = ((api.androidx.viewpager.widget.ViewPager$ItemInfo) o7).position;
                    if (i9 == i8) { block = 18; continue; }
                case 15:
                    i1 = ((api.androidx.viewpager.widget.ViewPager) self).mCurItem;
                    if (i9 != i1) { block = 17; continue; }
                case 16:
                    i2 = i8;
                case 17:
                    ((api.androidx.viewpager.widget.ViewPager$ItemInfo) o7).position = i8;
                    block = 13; continue;
                case 18:
                    i5 = i5 + i3;
                    block = 5; continue;
                case 19:
                    if (i6 == 0) { block = 21; continue; }
                case 20:
                    o0 = ((api.androidx.viewpager.widget.ViewPager) self).mAdapter;
                    ((api.androidx.viewpager.widget.PagerAdapter) o0).finishUpdate$2(self);
                case 21:
                    o0 = ((api.androidx.viewpager.widget.ViewPager) self).mItems;
                    o5 = api.androidx.viewpager.widget.ViewPager.COMPARATOR;
                    api.java.util.Collections.sort(o0, o5);
                    if (i1 == 0) { block = 28; continue; }
                case 22:
                    i0 = ((api.android.view.ViewGroup) self).getChildCount();
                    i1 = i4;
                case 23:
                    if (i1 >= i0) { block = 27; continue; }
                case 24:
                    o5 = ((api.android.view.ViewGroup) self).getChildAt(i1);
                    o5 = ((api.android.view.View) o5).getLayoutParams();
                    o5 = bridge.Runtime.cast(o5, api.androidx.viewpager.widget.ViewPager$LayoutParams.class);
                    i6 = ((api.androidx.viewpager.widget.ViewPager$LayoutParams) o5).isDecor;
                    if (i6 != 0) { block = 26; continue; }
                case 25:
                    i6 = 0;
                    o6 = null;
                    ((api.androidx.viewpager.widget.ViewPager$LayoutParams) o5).widthFactor = Float.intBitsToFloat(i6);
                case 26:
                    i1 = i1 + 1;
                    block = 23; continue;
                case 27:
                    ((api.androidx.viewpager.widget.ViewPager) self).setCurrentItemInternal(i2, i4, i3);
                    ((api.android.view.View) self).requestLayout();
                case 28:
                    return;
            }
        }
    }

    /** dispatchKeyEvent(Landroid/view/KeyEvent;)Z */
    public static int dispatchKeyEvent(Object self, Object arg1) throws Throwable {
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.android.view.ViewGroup) self).$parent$dispatchKeyEvent(arg1);
                    if (i0 != 0) { block = 4; continue; }
                case 1:
                    iA1 = ((api.androidx.viewpager.widget.ViewPager) self).executeKeyEvent(arg1);
                    if (iA1 == 0) { block = 3; continue; }
                case 2:
                    block = 4; continue;
                case 3:
                    iA1 = 0;
                    arg1 = null;
                    block = 5; continue;
                case 4:
                    iA1 = 1;
                case 5:
                    return iA1;
            }
        }
    }

    /** dispatchPopulateAccessibilityEvent(Landroid/view/accessibility/AccessibilityEvent;)Z */
    public static int dispatchPopulateAccessibilityEvent(Object self, Object arg1) throws Throwable {
        Object o1 = null, o3 = null, o4 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.android.view.accessibility.AccessibilityEvent) arg1).getEventType();
                    i1 = 4096;
                    if (i0 != i1) { block = 2; continue; }
                case 1:
                    iA1 = ((api.android.view.View) self).$parent$dispatchPopulateAccessibilityEvent(arg1);
                    return iA1;
                case 2:
                    i0 = ((api.android.view.ViewGroup) self).getChildCount();
                    i1 = 0;
                    o1 = null;
                    i2 = i1;
                case 3:
                    if (i2 >= i0) { block = 10; continue; }
                case 4:
                    o3 = ((api.android.view.ViewGroup) self).getChildAt(i2);
                    i4 = ((api.android.view.View) o3).getVisibility();
                    if (i4 != 0) { block = 9; continue; }
                case 5:
                    o4 = ((api.androidx.viewpager.widget.ViewPager) self).infoForChild(o3);
                    if (o4 == null) { block = 9; continue; }
                case 6:
                    i4 = ((api.androidx.viewpager.widget.ViewPager$ItemInfo) o4).position;
                    i5 = ((api.androidx.viewpager.widget.ViewPager) self).mCurItem;
                    if (i4 != i5) { block = 9; continue; }
                case 7:
                    i3 = ((api.android.view.View) o3).dispatchPopulateAccessibilityEvent(arg1);
                    if (i3 == 0) { block = 9; continue; }
                case 8:
                    iA1 = 1;
                    return iA1;
                case 9:
                    i2 = i2 + 1;
                    block = 3; continue;
                case 10:
                    return i1;
            }
        }
    }

    /** distanceInfluenceForSnapDuration(F)F */
    public static float distanceInfluenceForSnapDuration(Object self, float arg1) throws Throwable {
        int bits1 = Float.floatToRawIntBits(arg1);
        int i0 = 0;
        long l0 = 0L;
        i0 = 0x3f000000;
        bits1 = Float.floatToRawIntBits(Float.intBitsToFloat(bits1) - Float.intBitsToFloat(i0));
        i0 = 0x3ef1463b;
        bits1 = Float.floatToRawIntBits(Float.intBitsToFloat(bits1) * Float.intBitsToFloat(i0));
        l0 = Double.doubleToRawLongBits((double) Float.intBitsToFloat(bits1));
        l0 = Double.doubleToRawLongBits(api.java.lang.Math.sin(Double.longBitsToDouble(l0)));
        bits1 = Float.floatToRawIntBits((float) Double.longBitsToDouble(l0));
        return Float.intBitsToFloat(bits1);
    }

    /** draw(Landroid/graphics/Canvas;)V */
    public static void draw(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.android.view.View) self).$parent$draw(arg1);
                    i0 = ((api.android.view.View) self).getOverScrollMode();
                    if (i0 == 0) { block = 6; continue; }
                case 1:
                    i1 = 1;
                    if (i0 != i1) { block = 5; continue; }
                case 2:
                    o0 = ((api.androidx.viewpager.widget.ViewPager) self).mAdapter;
                    if (o0 == null) { block = 5; continue; }
                case 3:
                    i0 = ((api.androidx.viewpager.widget.PagerAdapter) o0).getCount();
                    if (i0 <= i1) { block = 5; continue; }
                case 4:
                    block = 6; continue;
                case 5:
                    arg1 = ((api.androidx.viewpager.widget.ViewPager) self).mLeftEdge;
                    ((api.android.widget.EdgeEffect) arg1).finish();
                    arg1 = ((api.androidx.viewpager.widget.ViewPager) self).mRightEdge;
                    ((api.android.widget.EdgeEffect) arg1).finish();
                    block = 13; continue;
                case 6:
                    o0 = ((api.androidx.viewpager.widget.ViewPager) self).mLeftEdge;
                    i0 = ((api.android.widget.EdgeEffect) o0).isFinished();
                    if (i0 != 0) { block = 8; continue; }
                case 7:
                    i0 = ((api.android.graphics.Canvas) arg1).save();
                    i1 = ((api.android.view.View) self).getHeight();
                    i2 = ((api.android.view.View) self).getPaddingTop();
                    i1 = i1 - i2;
                    i2 = ((api.android.view.View) self).getPaddingBottom();
                    i1 = i1 - i2;
                    i2 = ((api.android.view.View) self).getWidth();
                    i3 = 0x43870000;
                    ((api.android.graphics.Canvas) arg1).rotate(Float.intBitsToFloat(i3));
                    i3 = -i1;
                    i4 = ((api.android.view.View) self).getPaddingTop();
                    i3 = i3 + i4;
                    i3 = Float.floatToRawIntBits((float) i3);
                    i4 = Float.floatToRawIntBits(((api.androidx.viewpager.widget.ViewPager) self).mFirstOffset);
                    i5 = Float.floatToRawIntBits((float) i2);
                    i4 = Float.floatToRawIntBits(Float.intBitsToFloat(i4) * Float.intBitsToFloat(i5));
                    ((api.android.graphics.Canvas) arg1).translate(Float.intBitsToFloat(i3), Float.intBitsToFloat(i4));
                    o3 = ((api.androidx.viewpager.widget.ViewPager) self).mLeftEdge;
                    ((api.android.widget.EdgeEffect) o3).setSize(i1, i2);
                    o1 = ((api.androidx.viewpager.widget.ViewPager) self).mLeftEdge;
                    i1 = ((api.android.widget.EdgeEffect) o1).draw(arg1);
                    ((api.android.graphics.Canvas) arg1).restoreToCount(i0);
                    block = 9; continue;
                case 8:
                    i1 = 0;
                    o1 = null;
                case 9:
                    o0 = ((api.androidx.viewpager.widget.ViewPager) self).mRightEdge;
                    i0 = ((api.android.widget.EdgeEffect) o0).isFinished();
                    if (i0 != 0) { block = 11; continue; }
                case 10:
                    i0 = ((api.android.graphics.Canvas) arg1).save();
                    i2 = ((api.android.view.View) self).getWidth();
                    i3 = ((api.android.view.View) self).getHeight();
                    i4 = ((api.android.view.View) self).getPaddingTop();
                    i3 = i3 - i4;
                    i4 = ((api.android.view.View) self).getPaddingBottom();
                    i3 = i3 - i4;
                    i4 = 0x42b40000;
                    ((api.android.graphics.Canvas) arg1).rotate(Float.intBitsToFloat(i4));
                    i4 = ((api.android.view.View) self).getPaddingTop();
                    i4 = -i4;
                    i4 = Float.floatToRawIntBits((float) i4);
                    i5 = Float.floatToRawIntBits(((api.androidx.viewpager.widget.ViewPager) self).mLastOffset);
                    i6 = 0x3f800000;
                    i5 = Float.floatToRawIntBits(Float.intBitsToFloat(i5) + Float.intBitsToFloat(i6));
                    i5 = Float.floatToRawIntBits(-Float.intBitsToFloat(i5));
                    i6 = Float.floatToRawIntBits((float) i2);
                    i5 = Float.floatToRawIntBits(Float.intBitsToFloat(i5) * Float.intBitsToFloat(i6));
                    ((api.android.graphics.Canvas) arg1).translate(Float.intBitsToFloat(i4), Float.intBitsToFloat(i5));
                    o4 = ((api.androidx.viewpager.widget.ViewPager) self).mRightEdge;
                    ((api.android.widget.EdgeEffect) o4).setSize(i3, i2);
                    o2 = ((api.androidx.viewpager.widget.ViewPager) self).mRightEdge;
                    i2 = ((api.android.widget.EdgeEffect) o2).draw(arg1);
                    i1 = i1 | i2;
                    ((api.android.graphics.Canvas) arg1).restoreToCount(i0);
                case 11:
                    if (i1 == 0) { block = 13; continue; }
                case 12:
                    api.androidx.core.view.ViewCompat.postInvalidateOnAnimation(self);
                case 13:
                    return;
            }
        }
    }

    /** drawableStateChanged()V */
    public static void drawableStateChanged(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.android.view.ViewGroup) self).$parent$drawableStateChanged();
                    o0 = ((api.androidx.viewpager.widget.ViewPager) self).mMarginDrawable;
                    if (o0 == null) { block = 3; continue; }
                case 1:
                    i1 = ((api.android.graphics.drawable.Drawable) o0).isStateful();
                    if (i1 == 0) { block = 3; continue; }
                case 2:
                    o1 = ((api.android.view.View) self).getDrawableState();
                    ((api.android.graphics.drawable.Drawable) o0).setState(o1);
                case 3:
                    return;
            }
        }
    }

    /** endFakeDrag()V */
    public static void endFakeDrag(Object self) throws Throwable {
        Object o0 = null, o1 = null, o4 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.androidx.viewpager.widget.ViewPager) self).mFakeDragging;
                    if (i0 == 0) { block = 4; continue; }
                case 1:
                    o0 = ((api.androidx.viewpager.widget.ViewPager) self).mAdapter;
                    if (o0 == null) { block = 3; continue; }
                case 2:
                    o0 = ((api.androidx.viewpager.widget.ViewPager) self).mVelocityTracker;
                    i1 = ((api.androidx.viewpager.widget.ViewPager) self).mMaximumVelocity;
                    i1 = Float.floatToRawIntBits((float) i1);
                    i2 = 1000;
                    ((api.android.view.VelocityTracker) o0).computeCurrentVelocity(i2, Float.intBitsToFloat(i1));
                    i1 = ((api.androidx.viewpager.widget.ViewPager) self).mActivePointerId;
                    i0 = Float.floatToRawIntBits(((api.android.view.VelocityTracker) o0).getXVelocity(i1));
                    i0 = (int) Float.intBitsToFloat(i0);
                    i1 = 1;
                    ((api.androidx.viewpager.widget.ViewPager) self).mPopulatePending = i1;
                    i2 = ((api.androidx.viewpager.widget.ViewPager) self).getClientWidth();
                    i3 = ((api.android.view.View) self).getScrollX();
                    o4 = ((api.androidx.viewpager.widget.ViewPager) self).infoForCurrentScrollPosition();
                    i5 = ((api.androidx.viewpager.widget.ViewPager$ItemInfo) o4).position;
                    i3 = Float.floatToRawIntBits((float) i3);
                    i2 = Float.floatToRawIntBits((float) i2);
                    i3 = Float.floatToRawIntBits(Float.intBitsToFloat(i3) / Float.intBitsToFloat(i2));
                    i2 = Float.floatToRawIntBits(((api.androidx.viewpager.widget.ViewPager$ItemInfo) o4).offset);
                    i3 = Float.floatToRawIntBits(Float.intBitsToFloat(i3) - Float.intBitsToFloat(i2));
                    i2 = Float.floatToRawIntBits(((api.androidx.viewpager.widget.ViewPager$ItemInfo) o4).widthFactor);
                    i3 = Float.floatToRawIntBits(Float.intBitsToFloat(i3) / Float.intBitsToFloat(i2));
                    i2 = Float.floatToRawIntBits(((api.androidx.viewpager.widget.ViewPager) self).mLastMotionX);
                    i4 = Float.floatToRawIntBits(((api.androidx.viewpager.widget.ViewPager) self).mInitialMotionX);
                    i2 = Float.floatToRawIntBits(Float.intBitsToFloat(i2) - Float.intBitsToFloat(i4));
                    i2 = (int) Float.intBitsToFloat(i2);
                    i2 = ((api.androidx.viewpager.widget.ViewPager) self).determineTargetPage(i5, Float.intBitsToFloat(i3), i0, i2);
                    ((api.androidx.viewpager.widget.ViewPager) self).setCurrentItemInternal(i2, i1, i1, i0);
                case 3:
                    ((api.androidx.viewpager.widget.ViewPager) self).endDrag();
                    i0 = 0;
                    o0 = null;
                    ((api.androidx.viewpager.widget.ViewPager) self).mFakeDragging = i0;
                    return;
                case 4:
                    o0 = api.java.lang.IllegalStateException.$allocate();
                    o1 = "No fake drag in progress. Call beginFakeDrag first.";
                    ((api.java.lang.IllegalStateException) o0).$init(o1);
                    throw (Throwable) o0;
            }
        }
    }

    /** executeKeyEvent(Landroid/view/KeyEvent;)Z */
    public static int executeKeyEvent(Object self, Object arg1) throws Throwable {
        int i0 = 0, i1 = 0, i2 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.android.view.KeyEvent) arg1).getAction();
                    if (i0 != 0) { block = 15; continue; }
                case 1:
                    i0 = ((api.android.view.KeyEvent) arg1).getKeyCode();
                    i1 = 21;
                    i2 = 2;
                    if (i0 == i1) { block = 12; continue; }
                case 2:
                    i1 = 22;
                    if (i0 == i1) { block = 9; continue; }
                case 3:
                    i1 = 61;
                    if (i0 == i1) { block = 5; continue; }
                case 4:
                    block = 15; continue;
                case 5:
                    i0 = ((api.android.view.KeyEvent) arg1).hasNoModifiers();
                    if (i0 == 0) { block = 7; continue; }
                case 6:
                    iA1 = ((api.androidx.viewpager.widget.ViewPager) self).arrowScroll(i2);
                    block = 16; continue;
                case 7:
                    i0 = 1;
                    iA1 = ((api.android.view.KeyEvent) arg1).hasModifiers(i0);
                    if (iA1 == 0) { block = 15; continue; }
                case 8:
                    iA1 = ((api.androidx.viewpager.widget.ViewPager) self).arrowScroll(i0);
                    block = 16; continue;
                case 9:
                    iA1 = ((api.android.view.KeyEvent) arg1).hasModifiers(i2);
                    if (iA1 == 0) { block = 11; continue; }
                case 10:
                    iA1 = ((api.androidx.viewpager.widget.ViewPager) self).pageRight();
                    block = 16; continue;
                case 11:
                    iA1 = 66;
                    iA1 = ((api.androidx.viewpager.widget.ViewPager) self).arrowScroll(iA1);
                    block = 16; continue;
                case 12:
                    iA1 = ((api.android.view.KeyEvent) arg1).hasModifiers(i2);
                    if (iA1 == 0) { block = 14; continue; }
                case 13:
                    iA1 = ((api.androidx.viewpager.widget.ViewPager) self).pageLeft();
                    block = 16; continue;
                case 14:
                    iA1 = 17;
                    iA1 = ((api.androidx.viewpager.widget.ViewPager) self).arrowScroll(iA1);
                    block = 16; continue;
                case 15:
                    iA1 = 0;
                    arg1 = null;
                case 16:
                    return iA1;
            }
        }
    }

    /** fakeDragBy(F)V */
    public static void fakeDragBy(Object self, float arg1) throws Throwable {
        int bits1 = Float.floatToRawIntBits(arg1);
        Object o0 = null, o3 = null, o4 = null, o5 = null, o8 = null, o9 = null, oA1 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0, i8 = 0, i9 = 0;
        long l2 = 0L, l4 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.androidx.viewpager.widget.ViewPager) self).mFakeDragging;
                    if (i0 == 0) { block = 12; continue; }
                case 1:
                    o0 = ((api.androidx.viewpager.widget.ViewPager) self).mAdapter;
                    if (o0 != null) { block = 3; continue; }
                case 2:
                    return;
                case 3:
                    i0 = Float.floatToRawIntBits(((api.androidx.viewpager.widget.ViewPager) self).mLastMotionX);
                    i0 = Float.floatToRawIntBits(Float.intBitsToFloat(i0) + Float.intBitsToFloat(bits1));
                    ((api.androidx.viewpager.widget.ViewPager) self).mLastMotionX = Float.intBitsToFloat(i0);
                    i0 = ((api.android.view.View) self).getScrollX();
                    i0 = Float.floatToRawIntBits((float) i0);
                    i0 = Float.floatToRawIntBits(Float.intBitsToFloat(i0) - Float.intBitsToFloat(bits1));
                    bits1 = ((api.androidx.viewpager.widget.ViewPager) self).getClientWidth();
                    bits1 = Float.floatToRawIntBits((float) bits1);
                    i1 = Float.floatToRawIntBits(((api.androidx.viewpager.widget.ViewPager) self).mFirstOffset);
                    i1 = Float.floatToRawIntBits(Float.intBitsToFloat(i1) * Float.intBitsToFloat(bits1));
                    i2 = Float.floatToRawIntBits(((api.androidx.viewpager.widget.ViewPager) self).mLastOffset);
                    i2 = Float.floatToRawIntBits(Float.intBitsToFloat(i2) * Float.intBitsToFloat(bits1));
                    o3 = ((api.androidx.viewpager.widget.ViewPager) self).mItems;
                    i4 = 0;
                    o4 = null;
                    o3 = ((api.java.util.ArrayList) o3).get(i4);
                    o3 = bridge.Runtime.cast(o3, api.androidx.viewpager.widget.ViewPager$ItemInfo.class);
                    o4 = ((api.androidx.viewpager.widget.ViewPager) self).mItems;
                    i5 = ((api.java.util.ArrayList) o4).size();
                    i5 = i5 + -1;
                    o4 = ((api.java.util.ArrayList) o4).get(i5);
                    o4 = bridge.Runtime.cast(o4, api.androidx.viewpager.widget.ViewPager$ItemInfo.class);
                    i5 = ((api.androidx.viewpager.widget.ViewPager$ItemInfo) o3).position;
                    if (i5 == 0) { block = 5; continue; }
                case 4:
                    i1 = Float.floatToRawIntBits(((api.androidx.viewpager.widget.ViewPager$ItemInfo) o3).offset);
                    i1 = Float.floatToRawIntBits(Float.intBitsToFloat(i1) * Float.intBitsToFloat(bits1));
                case 5:
                    i3 = ((api.androidx.viewpager.widget.ViewPager$ItemInfo) o4).position;
                    o5 = ((api.androidx.viewpager.widget.ViewPager) self).mAdapter;
                    i5 = ((api.androidx.viewpager.widget.PagerAdapter) o5).getCount();
                    i5 = i5 + -1;
                    if (i3 == i5) { block = 7; continue; }
                case 6:
                    i2 = Float.floatToRawIntBits(((api.androidx.viewpager.widget.ViewPager$ItemInfo) o4).offset);
                    i2 = Float.floatToRawIntBits(Float.intBitsToFloat(i2) * Float.intBitsToFloat(bits1));
                case 7:
                    bits1 = bridge.Runtime.cmpg(Float.intBitsToFloat(i0), Float.intBitsToFloat(i1));
                    if (bits1 >= 0) { block = 9; continue; }
                case 8:
                    i0 = i1;
                    block = 11; continue;
                case 9:
                    bits1 = bridge.Runtime.cmpl(Float.intBitsToFloat(i0), Float.intBitsToFloat(i2));
                    if (bits1 <= 0) { block = 11; continue; }
                case 10:
                    i0 = i2;
                case 11:
                    bits1 = Float.floatToRawIntBits(((api.androidx.viewpager.widget.ViewPager) self).mLastMotionX);
                    i1 = (int) Float.intBitsToFloat(i0);
                    i2 = Float.floatToRawIntBits((float) i1);
                    i0 = Float.floatToRawIntBits(Float.intBitsToFloat(i0) - Float.intBitsToFloat(i2));
                    bits1 = Float.floatToRawIntBits(Float.intBitsToFloat(bits1) + Float.intBitsToFloat(i0));
                    ((api.androidx.viewpager.widget.ViewPager) self).mLastMotionX = Float.intBitsToFloat(bits1);
                    bits1 = ((api.android.view.View) self).getScrollY();
                    ((api.android.view.View) self).scrollTo(i1, bits1);
                    ((api.androidx.viewpager.widget.ViewPager) self).pageScrolled(i1);
                    l4 = api.android.os.SystemClock.uptimeMillis();
                    l2 = ((api.androidx.viewpager.widget.ViewPager) self).mFakeDragBeginTime;
                    i7 = Float.floatToRawIntBits(((api.androidx.viewpager.widget.ViewPager) self).mLastMotionX);
                    i8 = 0;
                    o8 = null;
                    i9 = 0;
                    o9 = null;
                    i6 = 2;
                    oA1 = api.android.view.MotionEvent.obtain(l2, l4, i6, Float.intBitsToFloat(i7), Float.intBitsToFloat(i8), i9);
                    o0 = ((api.androidx.viewpager.widget.ViewPager) self).mVelocityTracker;
                    ((api.android.view.VelocityTracker) o0).addMovement(oA1);
                    ((api.android.view.MotionEvent) oA1).recycle();
                    return;
                case 12:
                    oA1 = api.java.lang.IllegalStateException.$allocate();
                    o0 = "No fake drag in progress. Call beginFakeDrag first.";
                    ((api.java.lang.IllegalStateException) oA1).$init(o0);
                    throw (Throwable) oA1;
            }
        }
    }

    /** generateDefaultLayoutParams()Landroid/view/ViewGroup$LayoutParams; */
    public static Object generateDefaultLayoutParams(Object self) throws Throwable {
        Object o0 = null;
        o0 = api.androidx.viewpager.widget.ViewPager$LayoutParams.$allocate();
        ((api.androidx.viewpager.widget.ViewPager$LayoutParams) o0).$init();
        return o0;
    }

    /** generateLayoutParams(Landroid/util/AttributeSet;)Landroid/view/ViewGroup$LayoutParams; */
    public static Object generateLayoutParams(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = api.androidx.viewpager.widget.ViewPager$LayoutParams.$allocate();
        o1 = ((api.android.view.View) self).getContext();
        ((api.androidx.viewpager.widget.ViewPager$LayoutParams) o0).$init(o1, arg1);
        return o0;
    }

    /** generateLayoutParams(Landroid/view/ViewGroup$LayoutParams;)Landroid/view/ViewGroup$LayoutParams; */
    public static Object generateLayoutParams$2(Object self, Object arg1) throws Throwable {
        arg1 = ((api.androidx.viewpager.widget.ViewPager) self).generateDefaultLayoutParams();
        return arg1;
    }

    /** getAdapter()Landroidx/viewpager/widget/PagerAdapter; */
    public static Object getAdapter(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.viewpager.widget.ViewPager) self).mAdapter;
        return o0;
    }

    /** getChildDrawingOrder(II)I */
    public static int getChildDrawingOrder(Object self, int arg1, int arg2) throws Throwable {
        Object oA1 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.androidx.viewpager.widget.ViewPager) self).mDrawingOrder;
                    i1 = 2;
                    if (i0 != i1) { block = 2; continue; }
                case 1:
                    arg1 = arg1 + -1;
                    arg2 = arg1 - arg2;
                case 2:
                    oA1 = ((api.androidx.viewpager.widget.ViewPager) self).mDrawingOrderedChildren;
                    oA1 = ((api.java.util.ArrayList) oA1).get(arg2);
                    oA1 = bridge.Runtime.cast(oA1, api.android.view.View.class);
                    oA1 = ((api.android.view.View) oA1).getLayoutParams();
                    oA1 = bridge.Runtime.cast(oA1, api.androidx.viewpager.widget.ViewPager$LayoutParams.class);
                    arg1 = ((api.androidx.viewpager.widget.ViewPager$LayoutParams) oA1).childIndex;
                    return arg1;
            }
        }
    }

    /** getCurrentItem()I */
    public static int getCurrentItem(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.androidx.viewpager.widget.ViewPager) self).mCurItem;
        return i0;
    }

    /** getOffscreenPageLimit()I */
    public static int getOffscreenPageLimit(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.androidx.viewpager.widget.ViewPager) self).mOffscreenPageLimit;
        return i0;
    }

    /** getPageMargin()I */
    public static int getPageMargin(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.androidx.viewpager.widget.ViewPager) self).mPageMargin;
        return i0;
    }

    /** infoForAnyChild(Landroid/view/View;)Landroidx/viewpager/widget/ViewPager$ItemInfo; */
    public static Object infoForAnyChild(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.android.view.View) arg1).getParent();
                    if (o0 == self) { block = 6; continue; }
                case 1:
                    if (o0 == null) { block = 5; continue; }
                case 2:
                    iA1 = (o0 instanceof api.android.view.View ? 1 : 0);
                    if (iA1 != 0) { block = 4; continue; }
                case 3:
                    block = 5; continue;
                case 4:
                    arg1 = o0;
                    arg1 = bridge.Runtime.cast(arg1, api.android.view.View.class);
                    block = 0; continue;
                case 5:
                    iA1 = 0;
                    arg1 = null;
                    return arg1;
                case 6:
                    arg1 = ((api.androidx.viewpager.widget.ViewPager) self).infoForChild(arg1);
                    return arg1;
            }
        }
    }

    /** infoForChild(Landroid/view/View;)Landroidx/viewpager/widget/ViewPager$ItemInfo; */
    public static Object infoForChild(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i0 = 0, i1 = 0, i2 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 0;
                    o0 = null;
                case 1:
                    o1 = ((api.androidx.viewpager.widget.ViewPager) self).mItems;
                    i1 = ((api.java.util.ArrayList) o1).size();
                    if (i0 >= i1) { block = 5; continue; }
                case 2:
                    o1 = ((api.androidx.viewpager.widget.ViewPager) self).mItems;
                    o1 = ((api.java.util.ArrayList) o1).get(i0);
                    o1 = bridge.Runtime.cast(o1, api.androidx.viewpager.widget.ViewPager$ItemInfo.class);
                    o2 = ((api.androidx.viewpager.widget.ViewPager) self).mAdapter;
                    o3 = ((api.androidx.viewpager.widget.ViewPager$ItemInfo) o1).object;
                    i2 = ((api.androidx.viewpager.widget.PagerAdapter) o2).isViewFromObject(arg1, o3);
                    if (i2 == 0) { block = 4; continue; }
                case 3:
                    return o1;
                case 4:
                    i0 = i0 + 1;
                    block = 1; continue;
                case 5:
                    iA1 = 0;
                    arg1 = null;
                    return arg1;
            }
        }
    }

    /** infoForPosition(I)Landroidx/viewpager/widget/ViewPager$ItemInfo; */
    public static Object infoForPosition(Object self, int arg1) throws Throwable {
        Object o0 = null, o1 = null, oA1 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 0;
                    o0 = null;
                case 1:
                    o1 = ((api.androidx.viewpager.widget.ViewPager) self).mItems;
                    i1 = ((api.java.util.ArrayList) o1).size();
                    if (i0 >= i1) { block = 5; continue; }
                case 2:
                    o1 = ((api.androidx.viewpager.widget.ViewPager) self).mItems;
                    o1 = ((api.java.util.ArrayList) o1).get(i0);
                    o1 = bridge.Runtime.cast(o1, api.androidx.viewpager.widget.ViewPager$ItemInfo.class);
                    i2 = ((api.androidx.viewpager.widget.ViewPager$ItemInfo) o1).position;
                    if (i2 != arg1) { block = 4; continue; }
                case 3:
                    return o1;
                case 4:
                    i0 = i0 + 1;
                    block = 1; continue;
                case 5:
                    arg1 = 0;
                    oA1 = null;
                    return oA1;
            }
        }
    }

    /** initViewPager()V */
    public static void initViewPager(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 0;
                    o0 = null;
                    ((api.android.view.View) self).setWillNotDraw(i0);
                    i0 = 0x40000;
                    ((api.android.view.ViewGroup) self).setDescendantFocusability(i0);
                    i0 = 1;
                    ((api.android.view.View) self).setFocusable(i0);
                    o1 = ((api.android.view.View) self).getContext();
                    o2 = api.android.widget.Scroller.$allocate();
                    o3 = api.androidx.viewpager.widget.ViewPager.sInterpolator;
                    ((api.android.widget.Scroller) o2).$init(o1, o3);
                    ((api.androidx.viewpager.widget.ViewPager) self).mScroller = o2;
                    o2 = api.android.view.ViewConfiguration.get(o1);
                    o3 = ((api.android.content.Context) o1).getResources();
                    o3 = ((api.android.content.res.Resources) o3).getDisplayMetrics();
                    i3 = Float.floatToRawIntBits(((api.android.util.DisplayMetrics) o3).density);
                    i4 = ((api.android.view.ViewConfiguration) o2).getScaledPagingTouchSlop();
                    ((api.androidx.viewpager.widget.ViewPager) self).mTouchSlop = i4;
                    i4 = 0x43c80000;
                    i4 = Float.floatToRawIntBits(Float.intBitsToFloat(i4) * Float.intBitsToFloat(i3));
                    i4 = (int) Float.intBitsToFloat(i4);
                    ((api.androidx.viewpager.widget.ViewPager) self).mMinimumVelocity = i4;
                    i2 = ((api.android.view.ViewConfiguration) o2).getScaledMaximumFlingVelocity();
                    ((api.androidx.viewpager.widget.ViewPager) self).mMaximumVelocity = i2;
                    o2 = api.android.widget.EdgeEffect.$allocate();
                    ((api.android.widget.EdgeEffect) o2).$init(o1);
                    ((api.androidx.viewpager.widget.ViewPager) self).mLeftEdge = o2;
                    o2 = api.android.widget.EdgeEffect.$allocate();
                    ((api.android.widget.EdgeEffect) o2).$init(o1);
                    ((api.androidx.viewpager.widget.ViewPager) self).mRightEdge = o2;
                    i1 = 0x41c80000;
                    i1 = Float.floatToRawIntBits(Float.intBitsToFloat(i1) * Float.intBitsToFloat(i3));
                    i1 = (int) Float.intBitsToFloat(i1);
                    ((api.androidx.viewpager.widget.ViewPager) self).mFlingDistance = i1;
                    i1 = 0x40000000;
                    i1 = Float.floatToRawIntBits(Float.intBitsToFloat(i1) * Float.intBitsToFloat(i3));
                    i1 = (int) Float.intBitsToFloat(i1);
                    ((api.androidx.viewpager.widget.ViewPager) self).mCloseEnough = i1;
                    i1 = 0x41800000;
                    i3 = Float.floatToRawIntBits(Float.intBitsToFloat(i3) * Float.intBitsToFloat(i1));
                    i1 = (int) Float.intBitsToFloat(i3);
                    ((api.androidx.viewpager.widget.ViewPager) self).mDefaultGutterSize = i1;
                    o1 = api.androidx.viewpager.widget.ViewPager$MyAccessibilityDelegate.$allocate();
                    ((api.androidx.viewpager.widget.ViewPager$MyAccessibilityDelegate) o1).$init(self);
                    api.androidx.core.view.ViewCompat.setAccessibilityDelegate(self, o1);
                    i1 = api.androidx.core.view.ViewCompat.getImportantForAccessibility(self);
                    if (i1 != 0) { block = 2; continue; }
                case 1:
                    api.androidx.core.view.ViewCompat.setImportantForAccessibility(self, i0);
                case 2:
                    o0 = api.androidx.viewpager.widget.ViewPager$4.$allocate();
                    ((api.androidx.viewpager.widget.ViewPager$4) o0).$init(self);
                    api.androidx.core.view.ViewCompat.setOnApplyWindowInsetsListener(self, o0);
                    return;
            }
        }
    }

    /** isFakeDragging()Z */
    public static int isFakeDragging(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.androidx.viewpager.widget.ViewPager) self).mFakeDragging;
        return i0;
    }

    /** onAttachedToWindow()V */
    public static void onAttachedToWindow(Object self) throws Throwable {
        int i0 = 0;
        ((api.android.view.ViewGroup) self).$parent$onAttachedToWindow();
        i0 = 1;
        ((api.androidx.viewpager.widget.ViewPager) self).mFirstLayout = i0;
        return;
    }

    /** onDetachedFromWindow()V */
    public static void onDetachedFromWindow(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.viewpager.widget.ViewPager) self).mEndScrollRunnable;
                    ((api.android.view.View) self).removeCallbacks(o0);
                    o0 = ((api.androidx.viewpager.widget.ViewPager) self).mScroller;
                    if (o0 == null) { block = 3; continue; }
                case 1:
                    i0 = ((api.android.widget.Scroller) o0).isFinished();
                    if (i0 != 0) { block = 3; continue; }
                case 2:
                    o0 = ((api.androidx.viewpager.widget.ViewPager) self).mScroller;
                    ((api.android.widget.Scroller) o0).abortAnimation();
                case 3:
                    ((api.android.view.ViewGroup) self).$parent$onDetachedFromWindow();
                    return;
            }
        }
    }

    /** onDraw(Landroid/graphics/Canvas;)V */
    public static void onDraw(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o3 = null, o5 = null, o6 = null, o8 = null, o10 = null, o11 = null;
        int i1 = 0, i2 = 0, i3 = 0, i4 = 0, i6 = 0, i7 = 0, i8 = 0, i9 = 0, i10 = 0, i11 = 0, i12 = 0, i13 = 0, i14 = 0, i15 = 0, i16 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = self;
                    ((api.android.view.View) self).$parent$onDraw(arg1);
                    i1 = ((api.androidx.viewpager.widget.ViewPager) o0).mPageMargin;
                    if (i1 <= 0) { block = 18; continue; }
                case 1:
                    o1 = ((api.androidx.viewpager.widget.ViewPager) o0).mMarginDrawable;
                    if (o1 == null) { block = 18; continue; }
                case 2:
                    o1 = ((api.androidx.viewpager.widget.ViewPager) o0).mItems;
                    i1 = ((api.java.util.ArrayList) o1).size();
                    if (i1 <= 0) { block = 18; continue; }
                case 3:
                    o1 = ((api.androidx.viewpager.widget.ViewPager) o0).mAdapter;
                    if (o1 == null) { block = 18; continue; }
                case 4:
                    i1 = ((api.android.view.View) self).getScrollX();
                    i2 = ((api.android.view.View) self).getWidth();
                    i3 = ((api.androidx.viewpager.widget.ViewPager) o0).mPageMargin;
                    i3 = Float.floatToRawIntBits((float) i3);
                    i4 = Float.floatToRawIntBits((float) i2);
                    i3 = Float.floatToRawIntBits(Float.intBitsToFloat(i3) / Float.intBitsToFloat(i4));
                    o5 = ((api.androidx.viewpager.widget.ViewPager) o0).mItems;
                    i6 = 0;
                    o6 = null;
                    o5 = ((api.java.util.ArrayList) o5).get(i6);
                    o5 = bridge.Runtime.cast(o5, api.androidx.viewpager.widget.ViewPager$ItemInfo.class);
                    i7 = Float.floatToRawIntBits(((api.androidx.viewpager.widget.ViewPager$ItemInfo) o5).offset);
                    o8 = ((api.androidx.viewpager.widget.ViewPager) o0).mItems;
                    i8 = ((api.java.util.ArrayList) o8).size();
                    i9 = ((api.androidx.viewpager.widget.ViewPager$ItemInfo) o5).position;
                    o10 = ((api.androidx.viewpager.widget.ViewPager) o0).mItems;
                    i11 = i8 + -1;
                    o10 = ((api.java.util.ArrayList) o10).get(i11);
                    o10 = bridge.Runtime.cast(o10, api.androidx.viewpager.widget.ViewPager$ItemInfo.class);
                    i10 = ((api.androidx.viewpager.widget.ViewPager$ItemInfo) o10).position;
                case 5:
                    if (i9 >= i10) { block = 18; continue; }
                case 6:
                    i11 = ((api.androidx.viewpager.widget.ViewPager$ItemInfo) o5).position;
                    if (i9 <= i11) { block = 9; continue; }
                case 7:
                    if (i6 >= i8) { block = 9; continue; }
                case 8:
                    o5 = ((api.androidx.viewpager.widget.ViewPager) o0).mItems;
                    i6 = i6 + 1;
                    o5 = ((api.java.util.ArrayList) o5).get(i6);
                    o5 = bridge.Runtime.cast(o5, api.androidx.viewpager.widget.ViewPager$ItemInfo.class);
                    block = 6; continue;
                case 9:
                    if (i9 != i11) { block = 11; continue; }
                case 10:
                    i7 = Float.floatToRawIntBits(((api.androidx.viewpager.widget.ViewPager$ItemInfo) o5).offset);
                    i11 = Float.floatToRawIntBits(((api.androidx.viewpager.widget.ViewPager$ItemInfo) o5).widthFactor);
                    i12 = Float.floatToRawIntBits(Float.intBitsToFloat(i7) + Float.intBitsToFloat(i11));
                    i12 = Float.floatToRawIntBits(Float.intBitsToFloat(i12) * Float.intBitsToFloat(i4));
                    i7 = Float.floatToRawIntBits(Float.intBitsToFloat(i7) + Float.intBitsToFloat(i11));
                    i7 = Float.floatToRawIntBits(Float.intBitsToFloat(i7) + Float.intBitsToFloat(i3));
                    block = 12; continue;
                case 11:
                    o11 = ((api.androidx.viewpager.widget.ViewPager) o0).mAdapter;
                    i11 = Float.floatToRawIntBits(((api.androidx.viewpager.widget.PagerAdapter) o11).getPageWidth(i9));
                    i12 = Float.floatToRawIntBits(Float.intBitsToFloat(i7) + Float.intBitsToFloat(i11));
                    i12 = Float.floatToRawIntBits(Float.intBitsToFloat(i12) * Float.intBitsToFloat(i4));
                    i11 = Float.floatToRawIntBits(Float.intBitsToFloat(i11) + Float.intBitsToFloat(i3));
                    i7 = Float.floatToRawIntBits(Float.intBitsToFloat(i7) + Float.intBitsToFloat(i11));
                case 12:
                    i11 = ((api.androidx.viewpager.widget.ViewPager) o0).mPageMargin;
                    i11 = Float.floatToRawIntBits((float) i11);
                    i11 = Float.floatToRawIntBits(Float.intBitsToFloat(i11) + Float.intBitsToFloat(i12));
                    i13 = Float.floatToRawIntBits((float) i1);
                    i11 = bridge.Runtime.cmpl(Float.intBitsToFloat(i11), Float.intBitsToFloat(i13));
                    if (i11 <= 0) { block = 14; continue; }
                case 13:
                    o11 = ((api.androidx.viewpager.widget.ViewPager) o0).mMarginDrawable;
                    i13 = api.java.lang.Math.round(Float.intBitsToFloat(i12));
                    i14 = ((api.androidx.viewpager.widget.ViewPager) o0).mTopPageBounds;
                    i15 = ((api.androidx.viewpager.widget.ViewPager) o0).mPageMargin;
                    i15 = Float.floatToRawIntBits((float) i15);
                    i15 = Float.floatToRawIntBits(Float.intBitsToFloat(i15) + Float.intBitsToFloat(i12));
                    i15 = api.java.lang.Math.round(Float.intBitsToFloat(i15));
                    i16 = i3;
                    i3 = ((api.androidx.viewpager.widget.ViewPager) o0).mBottomPageBounds;
                    ((api.android.graphics.drawable.Drawable) o11).setBounds(i13, i14, i15, i3);
                    o3 = ((api.androidx.viewpager.widget.ViewPager) o0).mMarginDrawable;
                    o11 = arg1;
                    ((api.android.graphics.drawable.Drawable) o3).draw(o11);
                    block = 15; continue;
                case 14:
                    o11 = arg1;
                    i16 = i3;
                case 15:
                    i3 = i1 + i2;
                    i3 = Float.floatToRawIntBits((float) i3);
                    i3 = bridge.Runtime.cmpl(Float.intBitsToFloat(i12), Float.intBitsToFloat(i3));
                    if (i3 <= 0) { block = 17; continue; }
                case 16:
                    block = 18; continue;
                case 17:
                    i9 = i9 + 1;
                    i3 = i16;
                    block = 5; continue;
                case 18:
                    return;
            }
        }
    }

    /** onInterceptTouchEvent(Landroid/view/MotionEvent;)Z */
    public static int onInterceptTouchEvent(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o6 = null, o7 = null, o8 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i8 = 0, i9 = 0, i10 = 0, i11 = 0, i12 = 0, i13 = 0, i14 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o6 = self;
                    o7 = arg1;
                    i0 = ((api.android.view.MotionEvent) arg1).getAction();
                    i0 = i0 & 255;
                    i1 = 3;
                    i8 = 0;
                    o8 = null;
                    if (i0 == i1) { block = 37; continue; }
                case 1:
                    i9 = 1;
                    if (i0 != i9) { block = 3; continue; }
                case 2:
                    block = 37; continue;
                case 3:
                    if (i0 == 0) { block = 8; continue; }
                case 4:
                    i1 = ((api.androidx.viewpager.widget.ViewPager) o6).mIsBeingDragged;
                    if (i1 == 0) { block = 6; continue; }
                case 5:
                    return i9;
                case 6:
                    i1 = ((api.androidx.viewpager.widget.ViewPager) o6).mIsUnableToDrag;
                    if (i1 == 0) { block = 8; continue; }
                case 7:
                    return i8;
                case 8:
                    i1 = 2;
                    if (i0 == 0) { block = 30; continue; }
                case 9:
                    if (i0 == i1) { block = 13; continue; }
                case 10:
                    i1 = 6;
                    if (i0 == i1) { block = 12; continue; }
                case 11:
                    block = 34; continue;
                case 12:
                    ((api.androidx.viewpager.widget.ViewPager) self).onSecondaryPointerUp(arg1);
                    block = 34; continue;
                case 13:
                    i0 = ((api.androidx.viewpager.widget.ViewPager) o6).mActivePointerId;
                    i1 = -1;
                    if (i0 != i1) { block = 15; continue; }
                case 14:
                    block = 34; continue;
                case 15:
                    i0 = ((api.android.view.MotionEvent) o7).findPointerIndex(i0);
                    i10 = Float.floatToRawIntBits(((api.android.view.MotionEvent) o7).getX(i0));
                    i1 = Float.floatToRawIntBits(((api.androidx.viewpager.widget.ViewPager) o6).mLastMotionX);
                    i1 = Float.floatToRawIntBits(Float.intBitsToFloat(i10) - Float.intBitsToFloat(i1));
                    i11 = Float.floatToRawIntBits(api.java.lang.Math.abs(Float.intBitsToFloat(i1)));
                    i12 = Float.floatToRawIntBits(((api.android.view.MotionEvent) o7).getY(i0));
                    i0 = Float.floatToRawIntBits(((api.androidx.viewpager.widget.ViewPager) o6).mInitialMotionY);
                    i0 = Float.floatToRawIntBits(Float.intBitsToFloat(i12) - Float.intBitsToFloat(i0));
                    i13 = Float.floatToRawIntBits(api.java.lang.Math.abs(Float.intBitsToFloat(i0)));
                    i0 = 0;
                    o0 = null;
                    i14 = bridge.Runtime.cmpl(Float.intBitsToFloat(i1), Float.intBitsToFloat(i0));
                    if (i14 == 0) { block = 19; continue; }
                case 16:
                    i0 = Float.floatToRawIntBits(((api.androidx.viewpager.widget.ViewPager) o6).mLastMotionX);
                    i0 = ((api.androidx.viewpager.widget.ViewPager) self).isGutterDrag(Float.intBitsToFloat(i0), Float.intBitsToFloat(i1));
                    if (i0 != 0) { block = 19; continue; }
                case 17:
                    i3 = (int) Float.intBitsToFloat(i1);
                    i4 = (int) Float.intBitsToFloat(i10);
                    i5 = (int) Float.intBitsToFloat(i12);
                    i2 = 0;
                    o2 = null;
                    o0 = self;
                    o1 = self;
                    i0 = ((api.androidx.viewpager.widget.ViewPager) o0).canScroll(o1, i2, i3, i4, i5);
                    if (i0 == 0) { block = 19; continue; }
                case 18:
                    ((api.androidx.viewpager.widget.ViewPager) o6).mLastMotionX = Float.intBitsToFloat(i10);
                    ((api.androidx.viewpager.widget.ViewPager) o6).mLastMotionY = Float.intBitsToFloat(i12);
                    ((api.androidx.viewpager.widget.ViewPager) o6).mIsUnableToDrag = i9;
                    return i8;
                case 19:
                    i0 = ((api.androidx.viewpager.widget.ViewPager) o6).mTouchSlop;
                    i1 = Float.floatToRawIntBits((float) i0);
                    i1 = bridge.Runtime.cmpl(Float.intBitsToFloat(i11), Float.intBitsToFloat(i1));
                    if (i1 <= 0) { block = 25; continue; }
                case 20:
                    i1 = 0x3f000000;
                    i11 = Float.floatToRawIntBits(Float.intBitsToFloat(i11) * Float.intBitsToFloat(i1));
                    i1 = bridge.Runtime.cmpl(Float.intBitsToFloat(i11), Float.intBitsToFloat(i13));
                    if (i1 <= 0) { block = 25; continue; }
                case 21:
                    ((api.androidx.viewpager.widget.ViewPager) o6).mIsBeingDragged = i9;
                    ((api.androidx.viewpager.widget.ViewPager) self).requestParentDisallowInterceptTouchEvent(i9);
                    ((api.androidx.viewpager.widget.ViewPager) self).setScrollState(i9);
                    i0 = Float.floatToRawIntBits(((api.androidx.viewpager.widget.ViewPager) o6).mInitialMotionX);
                    i1 = ((api.androidx.viewpager.widget.ViewPager) o6).mTouchSlop;
                    i1 = Float.floatToRawIntBits((float) i1);
                    if (i14 <= 0) { block = 23; continue; }
                case 22:
                    i0 = Float.floatToRawIntBits(Float.intBitsToFloat(i0) + Float.intBitsToFloat(i1));
                    block = 24; continue;
                case 23:
                    i0 = Float.floatToRawIntBits(Float.intBitsToFloat(i0) - Float.intBitsToFloat(i1));
                case 24:
                    ((api.androidx.viewpager.widget.ViewPager) o6).mLastMotionX = Float.intBitsToFloat(i0);
                    ((api.androidx.viewpager.widget.ViewPager) o6).mLastMotionY = Float.intBitsToFloat(i12);
                    ((api.androidx.viewpager.widget.ViewPager) self).setScrollingCacheEnabled(i9);
                    block = 27; continue;
                case 25:
                    i0 = Float.floatToRawIntBits((float) i0);
                    i0 = bridge.Runtime.cmpl(Float.intBitsToFloat(i13), Float.intBitsToFloat(i0));
                    if (i0 <= 0) { block = 27; continue; }
                case 26:
                    ((api.androidx.viewpager.widget.ViewPager) o6).mIsUnableToDrag = i9;
                case 27:
                    i0 = ((api.androidx.viewpager.widget.ViewPager) o6).mIsBeingDragged;
                    if (i0 == 0) { block = 34; continue; }
                case 28:
                    i0 = ((api.androidx.viewpager.widget.ViewPager) self).performDrag(Float.intBitsToFloat(i10));
                    if (i0 == 0) { block = 34; continue; }
                case 29:
                    api.androidx.core.view.ViewCompat.postInvalidateOnAnimation(self);
                    block = 34; continue;
                case 30:
                    i0 = Float.floatToRawIntBits(((api.android.view.MotionEvent) arg1).getX());
                    ((api.androidx.viewpager.widget.ViewPager) o6).mInitialMotionX = Float.intBitsToFloat(i0);
                    ((api.androidx.viewpager.widget.ViewPager) o6).mLastMotionX = Float.intBitsToFloat(i0);
                    i0 = Float.floatToRawIntBits(((api.android.view.MotionEvent) arg1).getY());
                    ((api.androidx.viewpager.widget.ViewPager) o6).mInitialMotionY = Float.intBitsToFloat(i0);
                    ((api.androidx.viewpager.widget.ViewPager) o6).mLastMotionY = Float.intBitsToFloat(i0);
                    i0 = ((api.android.view.MotionEvent) o7).getPointerId(i8);
                    ((api.androidx.viewpager.widget.ViewPager) o6).mActivePointerId = i0;
                    ((api.androidx.viewpager.widget.ViewPager) o6).mIsUnableToDrag = i8;
                    ((api.androidx.viewpager.widget.ViewPager) o6).mIsScrollStarted = i9;
                    o0 = ((api.androidx.viewpager.widget.ViewPager) o6).mScroller;
                    ((api.android.widget.Scroller) o0).computeScrollOffset();
                    i0 = ((api.androidx.viewpager.widget.ViewPager) o6).mScrollState;
                    if (i0 != i1) { block = 33; continue; }
                case 31:
                    o0 = ((api.androidx.viewpager.widget.ViewPager) o6).mScroller;
                    i0 = ((api.android.widget.Scroller) o0).getFinalX();
                    o1 = ((api.androidx.viewpager.widget.ViewPager) o6).mScroller;
                    i1 = ((api.android.widget.Scroller) o1).getCurrX();
                    i0 = i0 - i1;
                    i0 = api.java.lang.Math.abs(i0);
                    i1 = ((api.androidx.viewpager.widget.ViewPager) o6).mCloseEnough;
                    if (i0 <= i1) { block = 33; continue; }
                case 32:
                    o0 = ((api.androidx.viewpager.widget.ViewPager) o6).mScroller;
                    ((api.android.widget.Scroller) o0).abortAnimation();
                    ((api.androidx.viewpager.widget.ViewPager) o6).mPopulatePending = i8;
                    ((api.androidx.viewpager.widget.ViewPager) self).populate();
                    ((api.androidx.viewpager.widget.ViewPager) o6).mIsBeingDragged = i9;
                    ((api.androidx.viewpager.widget.ViewPager) self).requestParentDisallowInterceptTouchEvent(i9);
                    ((api.androidx.viewpager.widget.ViewPager) self).setScrollState(i9);
                    block = 34; continue;
                case 33:
                    ((api.androidx.viewpager.widget.ViewPager) self).completeScroll(i8);
                    ((api.androidx.viewpager.widget.ViewPager) o6).mIsBeingDragged = i8;
                case 34:
                    o0 = ((api.androidx.viewpager.widget.ViewPager) o6).mVelocityTracker;
                    if (o0 != null) { block = 36; continue; }
                case 35:
                    o0 = api.android.view.VelocityTracker.obtain();
                    ((api.androidx.viewpager.widget.ViewPager) o6).mVelocityTracker = o0;
                case 36:
                    o0 = ((api.androidx.viewpager.widget.ViewPager) o6).mVelocityTracker;
                    ((api.android.view.VelocityTracker) o0).addMovement(o7);
                    i0 = ((api.androidx.viewpager.widget.ViewPager) o6).mIsBeingDragged;
                    return i0;
                case 37:
                    ((api.androidx.viewpager.widget.ViewPager) self).resetTouch();
                    return i8;
            }
        }
    }

    /** onLayout(ZIIII)V */
    public static void onLayout(Object self, int arg1, int arg2, int arg3, int arg4, int arg5) throws Throwable {
        Object o0 = null, o2 = null, o6 = null, o8 = null, o9 = null, o10 = null, o11 = null, o12 = null, o13 = null, o14 = null;
        int i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0, i8 = 0, i9 = 0, i10 = 0, i11 = 0, i12 = 0, i13 = 0, i14 = 0, i15 = 0, i16 = 0, i17 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = self;
                    i1 = ((api.android.view.ViewGroup) self).getChildCount();
                    i2 = arg4 - arg2;
                    i3 = arg5 - arg3;
                    i4 = ((api.android.view.View) self).getPaddingLeft();
                    i5 = ((api.android.view.View) self).getPaddingTop();
                    i6 = ((api.android.view.View) self).getPaddingRight();
                    i7 = ((api.android.view.View) self).getPaddingBottom();
                    i8 = ((api.android.view.View) self).getScrollX();
                    i10 = 0;
                    o10 = null;
                    i11 = 0;
                    o11 = null;
                case 1:
                    i12 = 8;
                    if (i10 >= i1) { block = 22; continue; }
                case 2:
                    o13 = ((api.android.view.ViewGroup) o0).getChildAt(i10);
                    i14 = ((api.android.view.View) o13).getVisibility();
                    if (i14 == i12) { block = 21; continue; }
                case 3:
                    o12 = ((api.android.view.View) o13).getLayoutParams();
                    o12 = bridge.Runtime.cast(o12, api.androidx.viewpager.widget.ViewPager$LayoutParams.class);
                    i14 = ((api.androidx.viewpager.widget.ViewPager$LayoutParams) o12).isDecor;
                    if (i14 == 0) { block = 21; continue; }
                case 4:
                    i12 = ((api.androidx.viewpager.widget.ViewPager$LayoutParams) o12).gravity;
                    i14 = i12 & 7;
                    i12 = i12 & 112;
                    i15 = 1;
                    if (i14 == i15) { block = 11; continue; }
                case 5:
                    i15 = 3;
                    if (i14 == i15) { block = 10; continue; }
                case 6:
                    i15 = 5;
                    if (i14 == i15) { block = 8; continue; }
                case 7:
                    i14 = i4;
                    block = 12; continue;
                case 8:
                    i14 = i2 - i6;
                    i15 = ((api.android.view.View) o13).getMeasuredWidth();
                    i14 = i14 - i15;
                    i15 = ((api.android.view.View) o13).getMeasuredWidth();
                    i6 = i6 + i15;
                case 9:
                    i17 = i14;
                    i14 = i4;
                    i4 = i17;
                    block = 12; continue;
                case 10:
                    i14 = ((api.android.view.View) o13).getMeasuredWidth();
                    i14 = i14 + i4;
                    block = 12; continue;
                case 11:
                    i14 = ((api.android.view.View) o13).getMeasuredWidth();
                    i14 = i2 - i14;
                    i14 = i14 / 2;
                    i14 = api.java.lang.Math.max(i14, i4);
                    block = 9; continue;
                case 12:
                    i15 = 16;
                    if (i12 == i15) { block = 19; continue; }
                case 13:
                    i15 = 48;
                    if (i12 == i15) { block = 18; continue; }
                case 14:
                    i15 = 80;
                    if (i12 == i15) { block = 16; continue; }
                case 15:
                    i12 = i5;
                    block = 20; continue;
                case 16:
                    i12 = i3 - i7;
                    i15 = ((api.android.view.View) o13).getMeasuredHeight();
                    i12 = i12 - i15;
                    i15 = ((api.android.view.View) o13).getMeasuredHeight();
                    i7 = i7 + i15;
                case 17:
                    i17 = i12;
                    i12 = i5;
                    i5 = i17;
                    block = 20; continue;
                case 18:
                    i12 = ((api.android.view.View) o13).getMeasuredHeight();
                    i12 = i12 + i5;
                    block = 20; continue;
                case 19:
                    i12 = ((api.android.view.View) o13).getMeasuredHeight();
                    i12 = i3 - i12;
                    i12 = i12 / 2;
                    i12 = api.java.lang.Math.max(i12, i5);
                    block = 17; continue;
                case 20:
                    i4 = i4 + i8;
                    i15 = ((api.android.view.View) o13).getMeasuredWidth();
                    i15 = i15 + i4;
                    i16 = ((api.android.view.View) o13).getMeasuredHeight();
                    i9 = i5 + i16;
                    ((api.android.view.View) o13).layout(i4, i5, i15, i9);
                    i11 = i11 + 1;
                    i5 = i12;
                    i4 = i14;
                case 21:
                    i10 = i10 + 1;
                    block = 1; continue;
                case 22:
                    i2 = i2 - i4;
                    i2 = i2 - i6;
                    i6 = 0;
                    o6 = null;
                case 23:
                    if (i6 >= i1) { block = 31; continue; }
                case 24:
                    o8 = ((api.android.view.ViewGroup) o0).getChildAt(i6);
                    i9 = ((api.android.view.View) o8).getVisibility();
                    if (i9 == i12) { block = 30; continue; }
                case 25:
                    o9 = ((api.android.view.View) o8).getLayoutParams();
                    o9 = bridge.Runtime.cast(o9, api.androidx.viewpager.widget.ViewPager$LayoutParams.class);
                    i10 = ((api.androidx.viewpager.widget.ViewPager$LayoutParams) o9).isDecor;
                    if (i10 != 0) { block = 30; continue; }
                case 26:
                    o10 = ((api.androidx.viewpager.widget.ViewPager) o0).infoForChild(o8);
                    if (o10 == null) { block = 30; continue; }
                case 27:
                    i13 = Float.floatToRawIntBits((float) i2);
                    i10 = Float.floatToRawIntBits(((api.androidx.viewpager.widget.ViewPager$ItemInfo) o10).offset);
                    i10 = Float.floatToRawIntBits(Float.intBitsToFloat(i10) * Float.intBitsToFloat(i13));
                    i10 = (int) Float.intBitsToFloat(i10);
                    i10 = i10 + i4;
                    i14 = ((api.androidx.viewpager.widget.ViewPager$LayoutParams) o9).needsMeasure;
                    if (i14 == 0) { block = 29; continue; }
                case 28:
                    i14 = 0;
                    o14 = null;
                    ((api.androidx.viewpager.widget.ViewPager$LayoutParams) o9).needsMeasure = i14;
                    i9 = Float.floatToRawIntBits(((api.androidx.viewpager.widget.ViewPager$LayoutParams) o9).widthFactor);
                    i13 = Float.floatToRawIntBits(Float.intBitsToFloat(i13) * Float.intBitsToFloat(i9));
                    i9 = (int) Float.intBitsToFloat(i13);
                    i13 = 0x40000000;
                    i9 = api.android.view.View$MeasureSpec.makeMeasureSpec(i9, i13);
                    i14 = i3 - i5;
                    i14 = i14 - i7;
                    i13 = api.android.view.View$MeasureSpec.makeMeasureSpec(i14, i13);
                    ((api.android.view.View) o8).measure(i9, i13);
                case 29:
                    i9 = ((api.android.view.View) o8).getMeasuredWidth();
                    i9 = i9 + i10;
                    i13 = ((api.android.view.View) o8).getMeasuredHeight();
                    i13 = i13 + i5;
                    ((api.android.view.View) o8).layout(i10, i5, i9, i13);
                case 30:
                    i6 = i6 + 1;
                    block = 23; continue;
                case 31:
                    ((api.androidx.viewpager.widget.ViewPager) o0).mTopPageBounds = i5;
                    i3 = i3 - i7;
                    ((api.androidx.viewpager.widget.ViewPager) o0).mBottomPageBounds = i3;
                    ((api.androidx.viewpager.widget.ViewPager) o0).mDecorChildCount = i11;
                    i1 = ((api.androidx.viewpager.widget.ViewPager) o0).mFirstLayout;
                    if (i1 == 0) { block = 33; continue; }
                case 32:
                    i1 = ((api.androidx.viewpager.widget.ViewPager) o0).mCurItem;
                    i2 = 0;
                    o2 = null;
                    ((api.androidx.viewpager.widget.ViewPager) o0).scrollToItem(i1, i2, i2, i2);
                    block = 34; continue;
                case 33:
                    i2 = 0;
                    o2 = null;
                case 34:
                    ((api.androidx.viewpager.widget.ViewPager) o0).mFirstLayout = i2;
                    return;
            }
        }
    }

    /** onMeasure(II)V */
    public static void onMeasure(Object self, int arg1, int arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o6 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i7 = 0, i8 = 0, i9 = 0, i10 = 0, i11 = 0, i12 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 0;
                    o0 = null;
                    arg1 = api.android.view.View.getDefaultSize(i0, arg1);
                    arg2 = api.android.view.View.getDefaultSize(i0, arg2);
                    ((api.android.view.View) self).setMeasuredDimension(arg1, arg2);
                    arg1 = ((api.android.view.View) self).getMeasuredWidth();
                    arg2 = arg1 / 10;
                    i1 = ((api.androidx.viewpager.widget.ViewPager) self).mDefaultGutterSize;
                    arg2 = api.java.lang.Math.min(arg2, i1);
                    ((api.androidx.viewpager.widget.ViewPager) self).mGutterSize = arg2;
                    arg2 = ((api.android.view.View) self).getPaddingLeft();
                    arg1 = arg1 - arg2;
                    arg2 = ((api.android.view.View) self).getPaddingRight();
                    arg1 = arg1 - arg2;
                    arg2 = ((api.android.view.View) self).getMeasuredHeight();
                    i1 = ((api.android.view.View) self).getPaddingTop();
                    arg2 = arg2 - i1;
                    i1 = ((api.android.view.View) self).getPaddingBottom();
                    arg2 = arg2 - i1;
                    i1 = ((api.android.view.ViewGroup) self).getChildCount();
                    i2 = i0;
                case 1:
                    i3 = 8;
                    i4 = 1;
                    i5 = 0x40000000;
                    if (i2 >= i1) { block = 34; continue; }
                case 2:
                    o6 = ((api.android.view.ViewGroup) self).getChildAt(i2);
                    i7 = ((api.android.view.View) o6).getVisibility();
                    if (i7 == i3) { block = 33; continue; }
                case 3:
                    o3 = ((api.android.view.View) o6).getLayoutParams();
                    o3 = bridge.Runtime.cast(o3, api.androidx.viewpager.widget.ViewPager$LayoutParams.class);
                    if (o3 == null) { block = 33; continue; }
                case 4:
                    i7 = ((api.androidx.viewpager.widget.ViewPager$LayoutParams) o3).isDecor;
                    if (i7 == 0) { block = 33; continue; }
                case 5:
                    i7 = ((api.androidx.viewpager.widget.ViewPager$LayoutParams) o3).gravity;
                    i8 = i7 & 7;
                    i7 = i7 & 112;
                    i9 = 48;
                    if (i7 == i9) { block = 9; continue; }
                case 6:
                    i9 = 80;
                    if (i7 != i9) { block = 8; continue; }
                case 7:
                    block = 9; continue;
                case 8:
                    i7 = i0;
                    block = 10; continue;
                case 9:
                    i7 = i4;
                case 10:
                    i9 = 3;
                    if (i8 == i9) { block = 14; continue; }
                case 11:
                    i9 = 5;
                    if (i8 != i9) { block = 13; continue; }
                case 12:
                    block = 14; continue;
                case 13:
                    i4 = i0;
                case 14:
                    i8 = -2147483648;
                    if (i7 == 0) { block = 16; continue; }
                case 15:
                    i9 = i8;
                    i8 = i5;
                    block = 19; continue;
                case 16:
                    if (i4 == 0) { block = 18; continue; }
                case 17:
                    i9 = i5;
                    block = 19; continue;
                case 18:
                    i9 = i8;
                case 19:
                    i10 = ((api.android.view.ViewGroup$LayoutParams) o3).width;
                    i11 = -1;
                    i12 = -2;
                    if (i10 == i12) { block = 23; continue; }
                case 20:
                    if (i10 == i11) { block = 22; continue; }
                case 21:
                    i8 = i5;
                    block = 24; continue;
                case 22:
                    i10 = arg1;
                    block = 21; continue;
                case 23:
                    i10 = arg1;
                case 24:
                    i3 = ((api.android.view.ViewGroup$LayoutParams) o3).height;
                    if (i3 == i12) { block = 28; continue; }
                case 25:
                    if (i3 == i11) { block = 27; continue; }
                case 26:
                    block = 29; continue;
                case 27:
                    i3 = arg2;
                    block = 29; continue;
                case 28:
                    i3 = arg2;
                    i5 = i9;
                case 29:
                    i8 = api.android.view.View$MeasureSpec.makeMeasureSpec(i10, i8);
                    i3 = api.android.view.View$MeasureSpec.makeMeasureSpec(i3, i5);
                    ((api.android.view.View) o6).measure(i8, i3);
                    if (i7 == 0) { block = 31; continue; }
                case 30:
                    i3 = ((api.android.view.View) o6).getMeasuredHeight();
                    arg2 = arg2 - i3;
                    block = 33; continue;
                case 31:
                    if (i4 == 0) { block = 33; continue; }
                case 32:
                    i3 = ((api.android.view.View) o6).getMeasuredWidth();
                    arg1 = arg1 - i3;
                case 33:
                    i2 = i2 + 1;
                    block = 1; continue;
                case 34:
                    i1 = api.android.view.View$MeasureSpec.makeMeasureSpec(arg1, i5);
                    ((api.androidx.viewpager.widget.ViewPager) self).mChildWidthMeasureSpec = i1;
                    arg2 = api.android.view.View$MeasureSpec.makeMeasureSpec(arg2, i5);
                    ((api.androidx.viewpager.widget.ViewPager) self).mChildHeightMeasureSpec = arg2;
                    ((api.androidx.viewpager.widget.ViewPager) self).mInLayout = i4;
                    ((api.androidx.viewpager.widget.ViewPager) self).populate();
                    ((api.androidx.viewpager.widget.ViewPager) self).mInLayout = i0;
                    arg2 = ((api.android.view.ViewGroup) self).getChildCount();
                case 35:
                    if (i0 >= arg2) { block = 41; continue; }
                case 36:
                    o1 = ((api.android.view.ViewGroup) self).getChildAt(i0);
                    i2 = ((api.android.view.View) o1).getVisibility();
                    if (i2 == i3) { block = 40; continue; }
                case 37:
                    o2 = ((api.android.view.View) o1).getLayoutParams();
                    o2 = bridge.Runtime.cast(o2, api.androidx.viewpager.widget.ViewPager$LayoutParams.class);
                    if (o2 == null) { block = 39; continue; }
                case 38:
                    i4 = ((api.androidx.viewpager.widget.ViewPager$LayoutParams) o2).isDecor;
                    if (i4 != 0) { block = 40; continue; }
                case 39:
                    i4 = Float.floatToRawIntBits((float) arg1);
                    i2 = Float.floatToRawIntBits(((api.androidx.viewpager.widget.ViewPager$LayoutParams) o2).widthFactor);
                    i4 = Float.floatToRawIntBits(Float.intBitsToFloat(i4) * Float.intBitsToFloat(i2));
                    i2 = (int) Float.intBitsToFloat(i4);
                    i2 = api.android.view.View$MeasureSpec.makeMeasureSpec(i2, i5);
                    i4 = ((api.androidx.viewpager.widget.ViewPager) self).mChildHeightMeasureSpec;
                    ((api.android.view.View) o1).measure(i2, i4);
                case 40:
                    i0 = i0 + 1;
                    block = 35; continue;
                case 41:
                    return;
            }
        }
    }

    /** onPageScrolled(IFI)V */
    public static void onPageScrolled(Object self, int arg1, float arg2, int arg3) throws Throwable {
        int bits2 = Float.floatToRawIntBits(arg2);
        Object o0 = null, o1 = null, o3 = null, o8 = null, o9 = null, oA1 = null, oA3 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0, i9 = 0, i10 = 0, i11 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.androidx.viewpager.widget.ViewPager) self).mDecorChildCount;
                    i1 = 0;
                    o1 = null;
                    i2 = 1;
                    if (i0 <= 0) { block = 17; continue; }
                case 1:
                    i0 = ((api.android.view.View) self).getScrollX();
                    i3 = ((api.android.view.View) self).getPaddingLeft();
                    i4 = ((api.android.view.View) self).getPaddingRight();
                    i5 = ((api.android.view.View) self).getWidth();
                    i6 = ((api.android.view.ViewGroup) self).getChildCount();
                    i7 = i1;
                case 2:
                    if (i7 >= i6) { block = 17; continue; }
                case 3:
                    o8 = ((api.android.view.ViewGroup) self).getChildAt(i7);
                    o9 = ((api.android.view.View) o8).getLayoutParams();
                    o9 = bridge.Runtime.cast(o9, api.androidx.viewpager.widget.ViewPager$LayoutParams.class);
                    i10 = ((api.androidx.viewpager.widget.ViewPager$LayoutParams) o9).isDecor;
                    if (i10 != 0) { block = 5; continue; }
                case 4:
                    block = 16; continue;
                case 5:
                    i9 = ((api.androidx.viewpager.widget.ViewPager$LayoutParams) o9).gravity;
                    i9 = i9 & 7;
                    if (i9 == i2) { block = 12; continue; }
                case 6:
                    i10 = 3;
                    if (i9 == i10) { block = 11; continue; }
                case 7:
                    i10 = 5;
                    if (i9 == i10) { block = 9; continue; }
                case 8:
                    i9 = i3;
                    block = 13; continue;
                case 9:
                    i9 = i5 - i4;
                    i10 = ((api.android.view.View) o8).getMeasuredWidth();
                    i9 = i9 - i10;
                    i10 = ((api.android.view.View) o8).getMeasuredWidth();
                    i4 = i4 + i10;
                case 10:
                    i11 = i9;
                    i9 = i3;
                    i3 = i11;
                    block = 13; continue;
                case 11:
                    i9 = ((api.android.view.View) o8).getWidth();
                    i9 = i9 + i3;
                    block = 13; continue;
                case 12:
                    i9 = ((api.android.view.View) o8).getMeasuredWidth();
                    i9 = i5 - i9;
                    i9 = i9 / 2;
                    i9 = api.java.lang.Math.max(i9, i3);
                    block = 10; continue;
                case 13:
                    i3 = i3 + i0;
                    i10 = ((api.android.view.View) o8).getLeft();
                    i3 = i3 - i10;
                    if (i3 == 0) { block = 15; continue; }
                case 14:
                    ((api.android.view.View) o8).offsetLeftAndRight(i3);
                case 15:
                    i3 = i9;
                case 16:
                    i7 = i7 + 1;
                    block = 2; continue;
                case 17:
                    ((api.androidx.viewpager.widget.ViewPager) self).dispatchOnPageScrolled(arg1, Float.intBitsToFloat(bits2), arg3);
                    oA1 = ((api.androidx.viewpager.widget.ViewPager) self).mPageTransformer;
                    if (oA1 == null) { block = 24; continue; }
                case 18:
                    arg1 = ((api.android.view.View) self).getScrollX();
                    bits2 = ((api.android.view.ViewGroup) self).getChildCount();
                case 19:
                    if (i1 >= bits2) { block = 24; continue; }
                case 20:
                    oA3 = ((api.android.view.ViewGroup) self).getChildAt(i1);
                    o0 = ((api.android.view.View) oA3).getLayoutParams();
                    o0 = bridge.Runtime.cast(o0, api.androidx.viewpager.widget.ViewPager$LayoutParams.class);
                    i0 = ((api.androidx.viewpager.widget.ViewPager$LayoutParams) o0).isDecor;
                    if (i0 == 0) { block = 22; continue; }
                case 21:
                    block = 23; continue;
                case 22:
                    i0 = ((api.android.view.View) oA3).getLeft();
                    i0 = i0 - arg1;
                    i0 = Float.floatToRawIntBits((float) i0);
                    i3 = ((api.androidx.viewpager.widget.ViewPager) self).getClientWidth();
                    i3 = Float.floatToRawIntBits((float) i3);
                    i0 = Float.floatToRawIntBits(Float.intBitsToFloat(i0) / Float.intBitsToFloat(i3));
                    o3 = ((api.androidx.viewpager.widget.ViewPager) self).mPageTransformer;
                    ((api.androidx.viewpager.widget.ViewPager$PageTransformer) o3).transformPage(oA3, Float.intBitsToFloat(i0));
                case 23:
                    i1 = i1 + 1;
                    block = 19; continue;
                case 24:
                    ((api.androidx.viewpager.widget.ViewPager) self).mCalledSuper = i2;
                    return;
            }
        }
    }

    /** onRequestFocusInDescendants(ILandroid/graphics/Rect;)Z */
    public static int onRequestFocusInDescendants(Object self, int arg1, Object arg2) throws Throwable {
        Object o2 = null, o5 = null, o6 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.android.view.ViewGroup) self).getChildCount();
                    i1 = arg1 & 2;
                    i2 = 0;
                    o2 = null;
                    i3 = 1;
                    if (i1 == 0) { block = 2; continue; }
                case 1:
                    i1 = i0;
                    i0 = i2;
                    i4 = i3;
                    block = 3; continue;
                case 2:
                    i0 = i0 + -1;
                    i1 = -1;
                    i4 = i1;
                case 3:
                    if (i0 == i1) { block = 10; continue; }
                case 4:
                    o5 = ((api.android.view.ViewGroup) self).getChildAt(i0);
                    i6 = ((api.android.view.View) o5).getVisibility();
                    if (i6 != 0) { block = 9; continue; }
                case 5:
                    o6 = ((api.androidx.viewpager.widget.ViewPager) self).infoForChild(o5);
                    if (o6 == null) { block = 9; continue; }
                case 6:
                    i6 = ((api.androidx.viewpager.widget.ViewPager$ItemInfo) o6).position;
                    i7 = ((api.androidx.viewpager.widget.ViewPager) self).mCurItem;
                    if (i6 != i7) { block = 9; continue; }
                case 7:
                    i5 = ((api.android.view.View) o5).requestFocus(arg1, arg2);
                    if (i5 == 0) { block = 9; continue; }
                case 8:
                    return i3;
                case 9:
                    i0 = i0 + i4;
                    block = 3; continue;
                case 10:
                    return i2;
            }
        }
    }

    /** onRestoreInstanceState(Landroid/os/Parcelable;)V */
    public static void onRestoreInstanceState(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = (arg1 instanceof api.androidx.viewpager.widget.ViewPager$SavedState ? 1 : 0);
                    if (i0 != 0) { block = 2; continue; }
                case 1:
                    ((api.android.view.View) self).$parent$onRestoreInstanceState(arg1);
                    return;
                case 2:
                    arg1 = bridge.Runtime.cast(arg1, api.androidx.viewpager.widget.ViewPager$SavedState.class);
                    o0 = ((api.androidx.customview.view.AbsSavedState) arg1).getSuperState();
                    ((api.android.view.View) self).$parent$onRestoreInstanceState(o0);
                    o0 = ((api.androidx.viewpager.widget.ViewPager) self).mAdapter;
                    if (o0 == null) { block = 4; continue; }
                case 3:
                    o1 = ((api.androidx.viewpager.widget.ViewPager$SavedState) arg1).adapterState;
                    o2 = ((api.androidx.viewpager.widget.ViewPager$SavedState) arg1).loader;
                    ((api.androidx.viewpager.widget.PagerAdapter) o0).restoreState(o1, o2);
                    iA1 = ((api.androidx.viewpager.widget.ViewPager$SavedState) arg1).position;
                    i0 = 0;
                    o0 = null;
                    i1 = 1;
                    ((api.androidx.viewpager.widget.ViewPager) self).setCurrentItemInternal(iA1, i0, i1);
                    block = 5; continue;
                case 4:
                    i0 = ((api.androidx.viewpager.widget.ViewPager$SavedState) arg1).position;
                    ((api.androidx.viewpager.widget.ViewPager) self).mRestoredCurItem = i0;
                    o0 = ((api.androidx.viewpager.widget.ViewPager$SavedState) arg1).adapterState;
                    ((api.androidx.viewpager.widget.ViewPager) self).mRestoredAdapterState = o0;
                    arg1 = ((api.androidx.viewpager.widget.ViewPager$SavedState) arg1).loader;
                    ((api.androidx.viewpager.widget.ViewPager) self).mRestoredClassLoader = arg1;
                case 5:
                    return;
            }
        }
    }

    /** onSaveInstanceState()Landroid/os/Parcelable; */
    public static Object onSaveInstanceState(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.android.view.View) self).$parent$onSaveInstanceState();
                    o1 = api.androidx.viewpager.widget.ViewPager$SavedState.$allocate();
                    ((api.androidx.viewpager.widget.ViewPager$SavedState) o1).$init(o0);
                    i0 = ((api.androidx.viewpager.widget.ViewPager) self).mCurItem;
                    ((api.androidx.viewpager.widget.ViewPager$SavedState) o1).position = i0;
                    o0 = ((api.androidx.viewpager.widget.ViewPager) self).mAdapter;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    o0 = ((api.androidx.viewpager.widget.PagerAdapter) o0).saveState();
                    ((api.androidx.viewpager.widget.ViewPager$SavedState) o1).adapterState = o0;
                case 2:
                    return o1;
            }
        }
    }

    /** onSizeChanged(IIII)V */
    public static void onSizeChanged(Object self, int arg1, int arg2, int arg3, int arg4) throws Throwable {
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.android.view.View) self).$parent$onSizeChanged(arg1, arg2, arg3, arg4);
                    if (arg1 == arg3) { block = 2; continue; }
                case 1:
                    arg2 = ((api.androidx.viewpager.widget.ViewPager) self).mPageMargin;
                    ((api.androidx.viewpager.widget.ViewPager) self).recomputeScrollPosition(arg1, arg3, arg2, arg2);
                case 2:
                    return;
            }
        }
    }

    /** onTouchEvent(Landroid/view/MotionEvent;)Z */
    public static int onTouchEvent(Object self, Object arg1) throws Throwable {
        Object o0 = null, o2 = null, o4 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.androidx.viewpager.widget.ViewPager) self).mFakeDragging;
                    i1 = 1;
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    return i1;
                case 2:
                    i0 = ((api.android.view.MotionEvent) arg1).getAction();
                    i2 = 0;
                    o2 = null;
                    if (i0 != 0) { block = 5; continue; }
                case 3:
                    i0 = ((api.android.view.MotionEvent) arg1).getEdgeFlags();
                    if (i0 == 0) { block = 5; continue; }
                case 4:
                    return i2;
                case 5:
                    o0 = ((api.androidx.viewpager.widget.ViewPager) self).mAdapter;
                    if (o0 == null) { block = 39; continue; }
                case 6:
                    i0 = ((api.androidx.viewpager.widget.PagerAdapter) o0).getCount();
                    if (i0 != 0) { block = 8; continue; }
                case 7:
                    block = 39; continue;
                case 8:
                    o0 = ((api.androidx.viewpager.widget.ViewPager) self).mVelocityTracker;
                    if (o0 != null) { block = 10; continue; }
                case 9:
                    o0 = api.android.view.VelocityTracker.obtain();
                    ((api.androidx.viewpager.widget.ViewPager) self).mVelocityTracker = o0;
                case 10:
                    o0 = ((api.androidx.viewpager.widget.ViewPager) self).mVelocityTracker;
                    ((api.android.view.VelocityTracker) o0).addMovement(arg1);
                    i0 = ((api.android.view.MotionEvent) arg1).getAction();
                    i0 = i0 & 255;
                    if (i0 == 0) { block = 37; continue; }
                case 11:
                    if (i0 == i1) { block = 33; continue; }
                case 12:
                    i3 = 2;
                    if (i0 == i3) { block = 21; continue; }
                case 13:
                    i3 = 3;
                    if (i0 == i3) { block = 19; continue; }
                case 14:
                    i2 = 5;
                    if (i0 == i2) { block = 18; continue; }
                case 15:
                    i2 = 6;
                    if (i0 == i2) { block = 17; continue; }
                case 16:
                    block = 38; continue;
                case 17:
                    ((api.androidx.viewpager.widget.ViewPager) self).onSecondaryPointerUp(arg1);
                    i0 = ((api.androidx.viewpager.widget.ViewPager) self).mActivePointerId;
                    i0 = ((api.android.view.MotionEvent) arg1).findPointerIndex(i0);
                    iA1 = Float.floatToRawIntBits(((api.android.view.MotionEvent) arg1).getX(i0));
                    ((api.androidx.viewpager.widget.ViewPager) self).mLastMotionX = Float.intBitsToFloat(iA1);
                    block = 38; continue;
                case 18:
                    i0 = ((api.android.view.MotionEvent) arg1).getActionIndex();
                    i2 = Float.floatToRawIntBits(((api.android.view.MotionEvent) arg1).getX(i0));
                    ((api.androidx.viewpager.widget.ViewPager) self).mLastMotionX = Float.intBitsToFloat(i2);
                    iA1 = ((api.android.view.MotionEvent) arg1).getPointerId(i0);
                    ((api.androidx.viewpager.widget.ViewPager) self).mActivePointerId = iA1;
                    block = 38; continue;
                case 19:
                    iA1 = ((api.androidx.viewpager.widget.ViewPager) self).mIsBeingDragged;
                    if (iA1 == 0) { block = 38; continue; }
                case 20:
                    iA1 = ((api.androidx.viewpager.widget.ViewPager) self).mCurItem;
                    ((api.androidx.viewpager.widget.ViewPager) self).scrollToItem(iA1, i1, i2, i2);
                    iA1 = ((api.androidx.viewpager.widget.ViewPager) self).resetTouch();
                    block = 35; continue;
                case 21:
                    i0 = ((api.androidx.viewpager.widget.ViewPager) self).mIsBeingDragged;
                    if (i0 != 0) { block = 31; continue; }
                case 22:
                    i0 = ((api.androidx.viewpager.widget.ViewPager) self).mActivePointerId;
                    i0 = ((api.android.view.MotionEvent) arg1).findPointerIndex(i0);
                    i2 = -1;
                    if (i0 != i2) { block = 24; continue; }
                case 23:
                    iA1 = ((api.androidx.viewpager.widget.ViewPager) self).resetTouch();
                    block = 35; continue;
                case 24:
                    i2 = Float.floatToRawIntBits(((api.android.view.MotionEvent) arg1).getX(i0));
                    i3 = Float.floatToRawIntBits(((api.androidx.viewpager.widget.ViewPager) self).mLastMotionX);
                    i3 = Float.floatToRawIntBits(Float.intBitsToFloat(i2) - Float.intBitsToFloat(i3));
                    i3 = Float.floatToRawIntBits(api.java.lang.Math.abs(Float.intBitsToFloat(i3)));
                    i0 = Float.floatToRawIntBits(((api.android.view.MotionEvent) arg1).getY(i0));
                    i4 = Float.floatToRawIntBits(((api.androidx.viewpager.widget.ViewPager) self).mLastMotionY);
                    i4 = Float.floatToRawIntBits(Float.intBitsToFloat(i0) - Float.intBitsToFloat(i4));
                    i4 = Float.floatToRawIntBits(api.java.lang.Math.abs(Float.intBitsToFloat(i4)));
                    i5 = ((api.androidx.viewpager.widget.ViewPager) self).mTouchSlop;
                    i5 = Float.floatToRawIntBits((float) i5);
                    i5 = bridge.Runtime.cmpl(Float.intBitsToFloat(i3), Float.intBitsToFloat(i5));
                    if (i5 <= 0) { block = 31; continue; }
                case 25:
                    i3 = bridge.Runtime.cmpl(Float.intBitsToFloat(i3), Float.intBitsToFloat(i4));
                    if (i3 <= 0) { block = 31; continue; }
                case 26:
                    ((api.androidx.viewpager.widget.ViewPager) self).mIsBeingDragged = i1;
                    ((api.androidx.viewpager.widget.ViewPager) self).requestParentDisallowInterceptTouchEvent(i1);
                    i3 = Float.floatToRawIntBits(((api.androidx.viewpager.widget.ViewPager) self).mInitialMotionX);
                    i2 = Float.floatToRawIntBits(Float.intBitsToFloat(i2) - Float.intBitsToFloat(i3));
                    i4 = 0;
                    o4 = null;
                    i2 = bridge.Runtime.cmpl(Float.intBitsToFloat(i2), Float.intBitsToFloat(i4));
                    if (i2 <= 0) { block = 28; continue; }
                case 27:
                    i2 = ((api.androidx.viewpager.widget.ViewPager) self).mTouchSlop;
                    i2 = Float.floatToRawIntBits((float) i2);
                    i3 = Float.floatToRawIntBits(Float.intBitsToFloat(i3) + Float.intBitsToFloat(i2));
                    block = 29; continue;
                case 28:
                    i2 = ((api.androidx.viewpager.widget.ViewPager) self).mTouchSlop;
                    i2 = Float.floatToRawIntBits((float) i2);
                    i3 = Float.floatToRawIntBits(Float.intBitsToFloat(i3) - Float.intBitsToFloat(i2));
                case 29:
                    ((api.androidx.viewpager.widget.ViewPager) self).mLastMotionX = Float.intBitsToFloat(i3);
                    ((api.androidx.viewpager.widget.ViewPager) self).mLastMotionY = Float.intBitsToFloat(i0);
                    ((api.androidx.viewpager.widget.ViewPager) self).setScrollState(i1);
                    ((api.androidx.viewpager.widget.ViewPager) self).setScrollingCacheEnabled(i1);
                    o0 = ((api.android.view.View) self).getParent();
                    if (o0 == null) { block = 31; continue; }
                case 30:
                    ((api.android.view.ViewParent) o0).requestDisallowInterceptTouchEvent(i1);
                case 31:
                    i0 = ((api.androidx.viewpager.widget.ViewPager) self).mIsBeingDragged;
                    if (i0 == 0) { block = 38; continue; }
                case 32:
                    i0 = ((api.androidx.viewpager.widget.ViewPager) self).mActivePointerId;
                    i0 = ((api.android.view.MotionEvent) arg1).findPointerIndex(i0);
                    iA1 = Float.floatToRawIntBits(((api.android.view.MotionEvent) arg1).getX(i0));
                    iA1 = ((api.androidx.viewpager.widget.ViewPager) self).performDrag(Float.intBitsToFloat(iA1));
                    block = 35; continue;
                case 33:
                    i0 = ((api.androidx.viewpager.widget.ViewPager) self).mIsBeingDragged;
                    if (i0 == 0) { block = 38; continue; }
                case 34:
                    o0 = ((api.androidx.viewpager.widget.ViewPager) self).mVelocityTracker;
                    i2 = ((api.androidx.viewpager.widget.ViewPager) self).mMaximumVelocity;
                    i2 = Float.floatToRawIntBits((float) i2);
                    i3 = 1000;
                    ((api.android.view.VelocityTracker) o0).computeCurrentVelocity(i3, Float.intBitsToFloat(i2));
                    i2 = ((api.androidx.viewpager.widget.ViewPager) self).mActivePointerId;
                    i0 = Float.floatToRawIntBits(((api.android.view.VelocityTracker) o0).getXVelocity(i2));
                    i0 = (int) Float.intBitsToFloat(i0);
                    ((api.androidx.viewpager.widget.ViewPager) self).mPopulatePending = i1;
                    i2 = ((api.androidx.viewpager.widget.ViewPager) self).getClientWidth();
                    i3 = ((api.android.view.View) self).getScrollX();
                    o4 = ((api.androidx.viewpager.widget.ViewPager) self).infoForCurrentScrollPosition();
                    i5 = ((api.androidx.viewpager.widget.ViewPager) self).mPageMargin;
                    i5 = Float.floatToRawIntBits((float) i5);
                    i2 = Float.floatToRawIntBits((float) i2);
                    i5 = Float.floatToRawIntBits(Float.intBitsToFloat(i5) / Float.intBitsToFloat(i2));
                    i6 = ((api.androidx.viewpager.widget.ViewPager$ItemInfo) o4).position;
                    i3 = Float.floatToRawIntBits((float) i3);
                    i3 = Float.floatToRawIntBits(Float.intBitsToFloat(i3) / Float.intBitsToFloat(i2));
                    i2 = Float.floatToRawIntBits(((api.androidx.viewpager.widget.ViewPager$ItemInfo) o4).offset);
                    i3 = Float.floatToRawIntBits(Float.intBitsToFloat(i3) - Float.intBitsToFloat(i2));
                    i2 = Float.floatToRawIntBits(((api.androidx.viewpager.widget.ViewPager$ItemInfo) o4).widthFactor);
                    i2 = Float.floatToRawIntBits(Float.intBitsToFloat(i2) + Float.intBitsToFloat(i5));
                    i3 = Float.floatToRawIntBits(Float.intBitsToFloat(i3) / Float.intBitsToFloat(i2));
                    i2 = ((api.androidx.viewpager.widget.ViewPager) self).mActivePointerId;
                    i2 = ((api.android.view.MotionEvent) arg1).findPointerIndex(i2);
                    iA1 = Float.floatToRawIntBits(((api.android.view.MotionEvent) arg1).getX(i2));
                    i2 = Float.floatToRawIntBits(((api.androidx.viewpager.widget.ViewPager) self).mInitialMotionX);
                    iA1 = Float.floatToRawIntBits(Float.intBitsToFloat(iA1) - Float.intBitsToFloat(i2));
                    iA1 = (int) Float.intBitsToFloat(iA1);
                    iA1 = ((api.androidx.viewpager.widget.ViewPager) self).determineTargetPage(i6, Float.intBitsToFloat(i3), i0, iA1);
                    ((api.androidx.viewpager.widget.ViewPager) self).setCurrentItemInternal(iA1, i1, i1, i0);
                    iA1 = ((api.androidx.viewpager.widget.ViewPager) self).resetTouch();
                case 35:
                    if (iA1 == 0) { block = 38; continue; }
                case 36:
                    api.androidx.core.view.ViewCompat.postInvalidateOnAnimation(self);
                    block = 38; continue;
                case 37:
                    o0 = ((api.androidx.viewpager.widget.ViewPager) self).mScroller;
                    ((api.android.widget.Scroller) o0).abortAnimation();
                    ((api.androidx.viewpager.widget.ViewPager) self).mPopulatePending = i2;
                    ((api.androidx.viewpager.widget.ViewPager) self).populate();
                    i0 = Float.floatToRawIntBits(((api.android.view.MotionEvent) arg1).getX());
                    ((api.androidx.viewpager.widget.ViewPager) self).mInitialMotionX = Float.intBitsToFloat(i0);
                    ((api.androidx.viewpager.widget.ViewPager) self).mLastMotionX = Float.intBitsToFloat(i0);
                    i0 = Float.floatToRawIntBits(((api.android.view.MotionEvent) arg1).getY());
                    ((api.androidx.viewpager.widget.ViewPager) self).mInitialMotionY = Float.intBitsToFloat(i0);
                    ((api.androidx.viewpager.widget.ViewPager) self).mLastMotionY = Float.intBitsToFloat(i0);
                    iA1 = ((api.android.view.MotionEvent) arg1).getPointerId(i2);
                    ((api.androidx.viewpager.widget.ViewPager) self).mActivePointerId = iA1;
                case 38:
                    return i1;
                case 39:
                    return i2;
            }
        }
    }

    /** pageLeft()Z */
    public static int pageLeft(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.androidx.viewpager.widget.ViewPager) self).mCurItem;
                    if (i0 <= 0) { block = 2; continue; }
                case 1:
                    i1 = 1;
                    i0 = i0 - i1;
                    ((api.androidx.viewpager.widget.ViewPager) self).setCurrentItem(i0, i1);
                    return i1;
                case 2:
                    i0 = 0;
                    o0 = null;
                    return i0;
            }
        }
    }

    /** pageRight()Z */
    public static int pageRight(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.viewpager.widget.ViewPager) self).mAdapter;
                    if (o0 == null) { block = 3; continue; }
                case 1:
                    i1 = ((api.androidx.viewpager.widget.ViewPager) self).mCurItem;
                    i0 = ((api.androidx.viewpager.widget.PagerAdapter) o0).getCount();
                    i2 = 1;
                    i0 = i0 - i2;
                    if (i1 >= i0) { block = 3; continue; }
                case 2:
                    i0 = ((api.androidx.viewpager.widget.ViewPager) self).mCurItem;
                    i0 = i0 + i2;
                    ((api.androidx.viewpager.widget.ViewPager) self).setCurrentItem(i0, i2);
                    return i2;
                case 3:
                    i0 = 0;
                    o0 = null;
                    return i0;
            }
        }
    }

    /** populate()V */
    public static void populate(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.androidx.viewpager.widget.ViewPager) self).mCurItem;
        ((api.androidx.viewpager.widget.ViewPager) self).populate(i0);
        return;
    }

    /** populate(I)V */
    public static void populate$2(Object self, int arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o8 = null, o9 = null, o11 = null, o12 = null;
        int i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0, i8 = 0, i9 = 0, i10 = 0, i11 = 0, i12 = 0, i13 = 0, i14 = 0, i15 = 0, i16 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = self;
                    i1 = arg1;
                    i2 = ((api.androidx.viewpager.widget.ViewPager) o0).mCurItem;
                    if (i2 == i1) { block = 2; continue; }
                case 1:
                    o2 = ((api.androidx.viewpager.widget.ViewPager) o0).infoForPosition(i2);
                    ((api.androidx.viewpager.widget.ViewPager) o0).mCurItem = i1;
                    block = 3; continue;
                case 2:
                    i2 = 0;
                    o2 = null;
                case 3:
                    o1 = ((api.androidx.viewpager.widget.ViewPager) o0).mAdapter;
                    if (o1 != null) { block = 5; continue; }
                case 4:
                    ((api.androidx.viewpager.widget.ViewPager) self).sortChildDrawingOrder();
                    return;
                case 5:
                    i1 = ((api.androidx.viewpager.widget.ViewPager) o0).mPopulatePending;
                    if (i1 == 0) { block = 7; continue; }
                case 6:
                    ((api.androidx.viewpager.widget.ViewPager) self).sortChildDrawingOrder();
                    return;
                case 7:
                    o1 = ((api.android.view.View) self).getWindowToken();
                    if (o1 != null) { block = 9; continue; }
                case 8:
                    return;
                case 9:
                    o1 = ((api.androidx.viewpager.widget.ViewPager) o0).mAdapter;
                    ((api.androidx.viewpager.widget.PagerAdapter) o1).startUpdate$2(o0);
                    i1 = ((api.androidx.viewpager.widget.ViewPager) o0).mOffscreenPageLimit;
                    i4 = ((api.androidx.viewpager.widget.ViewPager) o0).mCurItem;
                    i4 = i4 - i1;
                    i5 = 0;
                    o5 = null;
                    i4 = api.java.lang.Math.max(i5, i4);
                    o6 = ((api.androidx.viewpager.widget.ViewPager) o0).mAdapter;
                    i6 = ((api.androidx.viewpager.widget.PagerAdapter) o6).getCount();
                    i7 = i6 + -1;
                    i8 = ((api.androidx.viewpager.widget.ViewPager) o0).mCurItem;
                    i8 = i8 + i1;
                    i1 = api.java.lang.Math.min(i7, i8);
                    i7 = ((api.androidx.viewpager.widget.ViewPager) o0).mExpectedAdapterCount;
                    if (i6 != i7) { block = 93; continue; }
                case 10:
                    i7 = i5;
                case 11:
                    o8 = ((api.androidx.viewpager.widget.ViewPager) o0).mItems;
                    i8 = ((api.java.util.ArrayList) o8).size();
                    if (i7 >= i8) { block = 16; continue; }
                case 12:
                    o8 = ((api.androidx.viewpager.widget.ViewPager) o0).mItems;
                    o8 = ((api.java.util.ArrayList) o8).get(i7);
                    o8 = bridge.Runtime.cast(o8, api.androidx.viewpager.widget.ViewPager$ItemInfo.class);
                    i9 = ((api.androidx.viewpager.widget.ViewPager$ItemInfo) o8).position;
                    i10 = ((api.androidx.viewpager.widget.ViewPager) o0).mCurItem;
                    if (i9 < i10) { block = 15; continue; }
                case 13:
                    if (i9 != i10) { block = 16; continue; }
                case 14:
                    block = 17; continue;
                case 15:
                    i7 = i7 + 1;
                    block = 11; continue;
                case 16:
                    i8 = 0;
                    o8 = null;
                case 17:
                    if (o8 != null) { block = 20; continue; }
                case 18:
                    if (i6 <= 0) { block = 20; continue; }
                case 19:
                    i8 = ((api.androidx.viewpager.widget.ViewPager) o0).mCurItem;
                    o8 = ((api.androidx.viewpager.widget.ViewPager) o0).addNewItem(i8, i7);
                case 20:
                    i9 = 0;
                    o9 = null;
                    if (o8 == null) { block = 72; continue; }
                case 21:
                    i10 = i7 + -1;
                    if (i10 < 0) { block = 23; continue; }
                case 22:
                    o11 = ((api.androidx.viewpager.widget.ViewPager) o0).mItems;
                    o11 = ((api.java.util.ArrayList) o11).get(i10);
                    o11 = bridge.Runtime.cast(o11, api.androidx.viewpager.widget.ViewPager$ItemInfo.class);
                    block = 24; continue;
                case 23:
                    i11 = 0;
                    o11 = null;
                case 24:
                    i12 = ((api.androidx.viewpager.widget.ViewPager) self).getClientWidth();
                    i13 = 0x40000000;
                    if (i12 > 0) { block = 26; continue; }
                case 25:
                    i14 = i9;
                    block = 27; continue;
                case 26:
                    i14 = Float.floatToRawIntBits(((api.androidx.viewpager.widget.ViewPager$ItemInfo) o8).widthFactor);
                    i14 = Float.floatToRawIntBits(Float.intBitsToFloat(i13) - Float.intBitsToFloat(i14));
                    i15 = ((api.android.view.View) self).getPaddingLeft();
                    i15 = Float.floatToRawIntBits((float) i15);
                    i3 = Float.floatToRawIntBits((float) i12);
                    i15 = Float.floatToRawIntBits(Float.intBitsToFloat(i15) / Float.intBitsToFloat(i3));
                    i14 = Float.floatToRawIntBits(Float.intBitsToFloat(i14) + Float.intBitsToFloat(i15));
                case 27:
                    i3 = ((api.androidx.viewpager.widget.ViewPager) o0).mCurItem;
                    i3 = i3 + -1;
                    i15 = i9;
                case 28:
                    if (i3 < 0) { block = 46; continue; }
                case 29:
                    i16 = bridge.Runtime.cmpl(Float.intBitsToFloat(i15), Float.intBitsToFloat(i14));
                    if (i16 < 0) { block = 39; continue; }
                case 30:
                    if (i3 >= i4) { block = 39; continue; }
                case 31:
                    if (o11 != null) { block = 33; continue; }
                case 32:
                    block = 46; continue;
                case 33:
                    i5 = ((api.androidx.viewpager.widget.ViewPager$ItemInfo) o11).position;
                    if (i3 != i5) { block = 45; continue; }
                case 34:
                    i5 = ((api.androidx.viewpager.widget.ViewPager$ItemInfo) o11).scrolling;
                    if (i5 != 0) { block = 45; continue; }
                case 35:
                    o5 = ((api.androidx.viewpager.widget.ViewPager) o0).mItems;
                    ((api.java.util.ArrayList) o5).remove(i10);
                    o5 = ((api.androidx.viewpager.widget.ViewPager) o0).mAdapter;
                    o11 = ((api.androidx.viewpager.widget.ViewPager$ItemInfo) o11).object;
                    ((api.androidx.viewpager.widget.PagerAdapter) o5).destroyItem$2(o0, i3, o11);
                    i10 = i10 + -1;
                    i7 = i7 + -1;
                    if (i10 < 0) { block = 37; continue; }
                case 36:
                    o5 = ((api.androidx.viewpager.widget.ViewPager) o0).mItems;
                    o5 = ((api.java.util.ArrayList) o5).get(i10);
                    o5 = bridge.Runtime.cast(o5, api.androidx.viewpager.widget.ViewPager$ItemInfo.class);
                    block = 38; continue;
                case 37:
                    i5 = 0;
                    o5 = null;
                case 38:
                    o11 = o5;
                    block = 45; continue;
                case 39:
                    if (o11 == null) { block = 43; continue; }
                case 40:
                    i5 = ((api.androidx.viewpager.widget.ViewPager$ItemInfo) o11).position;
                    if (i3 != i5) { block = 43; continue; }
                case 41:
                    i5 = Float.floatToRawIntBits(((api.androidx.viewpager.widget.ViewPager$ItemInfo) o11).widthFactor);
                    i15 = Float.floatToRawIntBits(Float.intBitsToFloat(i15) + Float.intBitsToFloat(i5));
                    i10 = i10 + -1;
                    if (i10 < 0) { block = 37; continue; }
                case 42:
                    o5 = ((api.androidx.viewpager.widget.ViewPager) o0).mItems;
                    o5 = ((api.java.util.ArrayList) o5).get(i10);
                    o5 = bridge.Runtime.cast(o5, api.androidx.viewpager.widget.ViewPager$ItemInfo.class);
                    block = 38; continue;
                case 43:
                    i5 = i10 + 1;
                    o5 = ((api.androidx.viewpager.widget.ViewPager) o0).addNewItem(i3, i5);
                    i5 = Float.floatToRawIntBits(((api.androidx.viewpager.widget.ViewPager$ItemInfo) o5).widthFactor);
                    i15 = Float.floatToRawIntBits(Float.intBitsToFloat(i15) + Float.intBitsToFloat(i5));
                    i7 = i7 + 1;
                    if (i10 < 0) { block = 37; continue; }
                case 44:
                    o5 = ((api.androidx.viewpager.widget.ViewPager) o0).mItems;
                    o5 = ((api.java.util.ArrayList) o5).get(i10);
                    o5 = bridge.Runtime.cast(o5, api.androidx.viewpager.widget.ViewPager$ItemInfo.class);
                    block = 38; continue;
                case 45:
                    i3 = i3 + -1;
                    i5 = 0;
                    o5 = null;
                    block = 28; continue;
                case 46:
                    i3 = Float.floatToRawIntBits(((api.androidx.viewpager.widget.ViewPager$ItemInfo) o8).widthFactor);
                    i4 = i7 + 1;
                    i5 = bridge.Runtime.cmpg(Float.intBitsToFloat(i3), Float.intBitsToFloat(i13));
                    if (i5 >= 0) { block = 71; continue; }
                case 47:
                    o5 = ((api.androidx.viewpager.widget.ViewPager) o0).mItems;
                    i5 = ((api.java.util.ArrayList) o5).size();
                    if (i4 >= i5) { block = 49; continue; }
                case 48:
                    o5 = ((api.androidx.viewpager.widget.ViewPager) o0).mItems;
                    o5 = ((api.java.util.ArrayList) o5).get(i4);
                    o5 = bridge.Runtime.cast(o5, api.androidx.viewpager.widget.ViewPager$ItemInfo.class);
                    block = 50; continue;
                case 49:
                    i5 = 0;
                    o5 = null;
                case 50:
                    if (i12 > 0) { block = 52; continue; }
                case 51:
                    i10 = i9;
                    block = 53; continue;
                case 52:
                    i10 = ((api.android.view.View) self).getPaddingRight();
                    i10 = Float.floatToRawIntBits((float) i10);
                    i11 = Float.floatToRawIntBits((float) i12);
                    i10 = Float.floatToRawIntBits(Float.intBitsToFloat(i10) / Float.intBitsToFloat(i11));
                    i10 = Float.floatToRawIntBits(Float.intBitsToFloat(i10) + Float.intBitsToFloat(i13));
                case 53:
                    i11 = ((api.androidx.viewpager.widget.ViewPager) o0).mCurItem;
                case 54:
                    i11 = i11 + 1;
                    if (i11 >= i6) { block = 71; continue; }
                case 55:
                    i12 = bridge.Runtime.cmpl(Float.intBitsToFloat(i3), Float.intBitsToFloat(i10));
                    if (i12 < 0) { block = 64; continue; }
                case 56:
                    if (i11 <= i1) { block = 64; continue; }
                case 57:
                    if (o5 != null) { block = 59; continue; }
                case 58:
                    block = 71; continue;
                case 59:
                    i12 = ((api.androidx.viewpager.widget.ViewPager$ItemInfo) o5).position;
                    if (i11 != i12) { block = 70; continue; }
                case 60:
                    i12 = ((api.androidx.viewpager.widget.ViewPager$ItemInfo) o5).scrolling;
                    if (i12 != 0) { block = 70; continue; }
                case 61:
                    o12 = ((api.androidx.viewpager.widget.ViewPager) o0).mItems;
                    ((api.java.util.ArrayList) o12).remove(i4);
                    o12 = ((api.androidx.viewpager.widget.ViewPager) o0).mAdapter;
                    o5 = ((api.androidx.viewpager.widget.ViewPager$ItemInfo) o5).object;
                    ((api.androidx.viewpager.widget.PagerAdapter) o12).destroyItem$2(o0, i11, o5);
                    o5 = ((api.androidx.viewpager.widget.ViewPager) o0).mItems;
                    i5 = ((api.java.util.ArrayList) o5).size();
                    if (i4 >= i5) { block = 63; continue; }
                case 62:
                    o5 = ((api.androidx.viewpager.widget.ViewPager) o0).mItems;
                    o5 = ((api.java.util.ArrayList) o5).get(i4);
                    o5 = bridge.Runtime.cast(o5, api.androidx.viewpager.widget.ViewPager$ItemInfo.class);
                    block = 70; continue;
                case 63:
                    i5 = 0;
                    o5 = null;
                    block = 70; continue;
                case 64:
                    if (o5 == null) { block = 68; continue; }
                case 65:
                    i12 = ((api.androidx.viewpager.widget.ViewPager$ItemInfo) o5).position;
                    if (i11 != i12) { block = 68; continue; }
                case 66:
                    i5 = Float.floatToRawIntBits(((api.androidx.viewpager.widget.ViewPager$ItemInfo) o5).widthFactor);
                    i3 = Float.floatToRawIntBits(Float.intBitsToFloat(i3) + Float.intBitsToFloat(i5));
                    i4 = i4 + 1;
                    o5 = ((api.androidx.viewpager.widget.ViewPager) o0).mItems;
                    i5 = ((api.java.util.ArrayList) o5).size();
                    if (i4 >= i5) { block = 63; continue; }
                case 67:
                    o5 = ((api.androidx.viewpager.widget.ViewPager) o0).mItems;
                    o5 = ((api.java.util.ArrayList) o5).get(i4);
                    o5 = bridge.Runtime.cast(o5, api.androidx.viewpager.widget.ViewPager$ItemInfo.class);
                    block = 70; continue;
                case 68:
                    o5 = ((api.androidx.viewpager.widget.ViewPager) o0).addNewItem(i11, i4);
                    i4 = i4 + 1;
                    i5 = Float.floatToRawIntBits(((api.androidx.viewpager.widget.ViewPager$ItemInfo) o5).widthFactor);
                    i3 = Float.floatToRawIntBits(Float.intBitsToFloat(i3) + Float.intBitsToFloat(i5));
                    o5 = ((api.androidx.viewpager.widget.ViewPager) o0).mItems;
                    i5 = ((api.java.util.ArrayList) o5).size();
                    if (i4 >= i5) { block = 63; continue; }
                case 69:
                    o5 = ((api.androidx.viewpager.widget.ViewPager) o0).mItems;
                    o5 = ((api.java.util.ArrayList) o5).get(i4);
                    o5 = bridge.Runtime.cast(o5, api.androidx.viewpager.widget.ViewPager$ItemInfo.class);
                case 70:
                    block = 54; continue;
                case 71:
                    ((api.androidx.viewpager.widget.ViewPager) o0).calculatePageOffsets(o8, i7, o2);
                    o1 = ((api.androidx.viewpager.widget.ViewPager) o0).mAdapter;
                    i2 = ((api.androidx.viewpager.widget.ViewPager) o0).mCurItem;
                    o3 = ((api.androidx.viewpager.widget.ViewPager$ItemInfo) o8).object;
                    ((api.androidx.viewpager.widget.PagerAdapter) o1).setPrimaryItem$2(o0, i2, o3);
                case 72:
                    o1 = ((api.androidx.viewpager.widget.ViewPager) o0).mAdapter;
                    ((api.androidx.viewpager.widget.PagerAdapter) o1).finishUpdate$2(o0);
                    i1 = ((api.android.view.ViewGroup) self).getChildCount();
                    i2 = 0;
                    o2 = null;
                case 73:
                    if (i2 >= i1) { block = 79; continue; }
                case 74:
                    o3 = ((api.android.view.ViewGroup) o0).getChildAt(i2);
                    o4 = ((api.android.view.View) o3).getLayoutParams();
                    o4 = bridge.Runtime.cast(o4, api.androidx.viewpager.widget.ViewPager$LayoutParams.class);
                    ((api.androidx.viewpager.widget.ViewPager$LayoutParams) o4).childIndex = i2;
                    i5 = ((api.androidx.viewpager.widget.ViewPager$LayoutParams) o4).isDecor;
                    if (i5 != 0) { block = 78; continue; }
                case 75:
                    i5 = Float.floatToRawIntBits(((api.androidx.viewpager.widget.ViewPager$LayoutParams) o4).widthFactor);
                    i5 = bridge.Runtime.cmpl(Float.intBitsToFloat(i5), Float.intBitsToFloat(i9));
                    if (i5 != 0) { block = 78; continue; }
                case 76:
                    o3 = ((api.androidx.viewpager.widget.ViewPager) o0).infoForChild(o3);
                    if (o3 == null) { block = 78; continue; }
                case 77:
                    i5 = Float.floatToRawIntBits(((api.androidx.viewpager.widget.ViewPager$ItemInfo) o3).widthFactor);
                    ((api.androidx.viewpager.widget.ViewPager$LayoutParams) o4).widthFactor = Float.intBitsToFloat(i5);
                    i3 = ((api.androidx.viewpager.widget.ViewPager$ItemInfo) o3).position;
                    ((api.androidx.viewpager.widget.ViewPager$LayoutParams) o4).position = i3;
                case 78:
                    i2 = i2 + 1;
                    block = 73; continue;
                case 79:
                    ((api.androidx.viewpager.widget.ViewPager) self).sortChildDrawingOrder();
                    i1 = ((api.android.view.View) self).hasFocus();
                    if (i1 == 0) { block = 92; continue; }
                case 80:
                    o1 = ((api.android.view.View) self).findFocus();
                    if (o1 == null) { block = 82; continue; }
                case 81:
                    o3 = ((api.androidx.viewpager.widget.ViewPager) o0).infoForAnyChild(o1);
                    block = 83; continue;
                case 82:
                    i3 = 0;
                    o3 = null;
                case 83:
                    if (o3 == null) { block = 85; continue; }
                case 84:
                    i1 = ((api.androidx.viewpager.widget.ViewPager$ItemInfo) o3).position;
                    i2 = ((api.androidx.viewpager.widget.ViewPager) o0).mCurItem;
                    if (i1 == i2) { block = 92; continue; }
                case 85:
                    i5 = 0;
                    o5 = null;
                case 86:
                    i1 = ((api.android.view.ViewGroup) self).getChildCount();
                    if (i5 >= i1) { block = 92; continue; }
                case 87:
                    o1 = ((api.android.view.ViewGroup) o0).getChildAt(i5);
                    o2 = ((api.androidx.viewpager.widget.ViewPager) o0).infoForChild(o1);
                    if (o2 == null) { block = 91; continue; }
                case 88:
                    i2 = ((api.androidx.viewpager.widget.ViewPager$ItemInfo) o2).position;
                    i3 = ((api.androidx.viewpager.widget.ViewPager) o0).mCurItem;
                    if (i2 != i3) { block = 91; continue; }
                case 89:
                    i2 = 2;
                    i1 = ((api.android.view.View) o1).requestFocus(i2);
                    if (i1 == 0) { block = 91; continue; }
                case 90:
                    block = 92; continue;
                case 91:
                    i5 = i5 + 1;
                    block = 86; continue;
                case 92:
                    return;
                case 93:
                    try {
                        o1 = ((api.android.view.View) self).getResources();
                        i2 = ((api.android.view.View) self).getId();
                        o1 = ((api.android.content.res.Resources) o1).getResourceName(i2);
                    } catch (caught.api.android.content.res.Resources$NotFoundException error) {
                        caughtError = error;
                        block = 95; continue;
                    }
                case 94:
                    block = 96; continue;
                case 95:
                    i1 = ((api.android.view.View) self).getId();
                    o1 = api.java.lang.Integer.toHexString(i1);
                case 96:
                    o2 = api.java.lang.IllegalStateException.$allocate();
                    o3 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o3).$init();
                    o4 = "The application\'s PagerAdapter changed the adapter\'s contents without calling PagerAdapter#notifyDataSetChanged! Expected adapter item count: ";
                    ((api.java.lang.StringBuilder) o3).append(o4);
                    i4 = ((api.androidx.viewpager.widget.ViewPager) o0).mExpectedAdapterCount;
                    ((api.java.lang.StringBuilder) o3).append(i4);
                    o4 = ", found: ";
                    ((api.java.lang.StringBuilder) o3).append(o4);
                    ((api.java.lang.StringBuilder) o3).append(i6);
                    o4 = " Pager id: ";
                    ((api.java.lang.StringBuilder) o3).append(o4);
                    ((api.java.lang.StringBuilder) o3).append(o1);
                    o1 = " Pager class: ";
                    ((api.java.lang.StringBuilder) o3).append(o1);
                    o1 = ((api.java.lang.Object) self).$getClass();
                    ((api.java.lang.StringBuilder) o3).append$2(o1);
                    o1 = " Problematic adapter: ";
                    ((api.java.lang.StringBuilder) o3).append(o1);
                    o1 = ((api.androidx.viewpager.widget.ViewPager) o0).mAdapter;
                    o1 = ((api.java.lang.Object) o1).$getClass();
                    ((api.java.lang.StringBuilder) o3).append$2(o1);
                    o1 = ((api.java.lang.StringBuilder) o3).$toString();
                    ((api.java.lang.IllegalStateException) o2).$init(o1);
                    throw (Throwable) o2;
            }
        }
    }

    /** removeOnAdapterChangeListener(Landroidx/viewpager/widget/ViewPager$OnAdapterChangeListener;)V */
    public static void removeOnAdapterChangeListener(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.viewpager.widget.ViewPager) self).mAdapterChangeListeners;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    ((api.java.util.List) o0).remove(arg1);
                case 2:
                    return;
            }
        }
    }

    /** removeOnPageChangeListener(Landroidx/viewpager/widget/ViewPager$OnPageChangeListener;)V */
    public static void removeOnPageChangeListener(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.viewpager.widget.ViewPager) self).mOnPageChangeListeners;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    ((api.java.util.List) o0).remove(arg1);
                case 2:
                    return;
            }
        }
    }

    /** removeView(Landroid/view/View;)V */
    public static void removeView(Object self, Object arg1) throws Throwable {
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.androidx.viewpager.widget.ViewPager) self).mInLayout;
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    ((api.android.view.ViewGroup) self).removeViewInLayout(arg1);
                    block = 3; continue;
                case 2:
                    ((api.android.view.ViewGroup) self).$parent$removeView(arg1);
                case 3:
                    return;
            }
        }
    }

    /** setAdapter(Landroidx/viewpager/widget/PagerAdapter;)V */
    public static void setAdapter(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.viewpager.widget.ViewPager) self).mAdapter;
                    i1 = 0;
                    o1 = null;
                    i2 = 0;
                    o2 = null;
                    if (o0 == null) { block = 5; continue; }
                case 1:
                    ((api.androidx.viewpager.widget.PagerAdapter) o0).setViewPagerObserver(o1);
                    o0 = ((api.androidx.viewpager.widget.ViewPager) self).mAdapter;
                    ((api.androidx.viewpager.widget.PagerAdapter) o0).startUpdate$2(self);
                    i0 = i2;
                case 2:
                    o3 = ((api.androidx.viewpager.widget.ViewPager) self).mItems;
                    i3 = ((api.java.util.ArrayList) o3).size();
                    if (i0 >= i3) { block = 4; continue; }
                case 3:
                    o3 = ((api.androidx.viewpager.widget.ViewPager) self).mItems;
                    o3 = ((api.java.util.ArrayList) o3).get(i0);
                    o3 = bridge.Runtime.cast(o3, api.androidx.viewpager.widget.ViewPager$ItemInfo.class);
                    o4 = ((api.androidx.viewpager.widget.ViewPager) self).mAdapter;
                    i5 = ((api.androidx.viewpager.widget.ViewPager$ItemInfo) o3).position;
                    o3 = ((api.androidx.viewpager.widget.ViewPager$ItemInfo) o3).object;
                    ((api.androidx.viewpager.widget.PagerAdapter) o4).destroyItem$2(self, i5, o3);
                    i0 = i0 + 1;
                    block = 2; continue;
                case 4:
                    o0 = ((api.androidx.viewpager.widget.ViewPager) self).mAdapter;
                    ((api.androidx.viewpager.widget.PagerAdapter) o0).finishUpdate$2(self);
                    o0 = ((api.androidx.viewpager.widget.ViewPager) self).mItems;
                    ((api.java.util.ArrayList) o0).clear();
                    ((api.androidx.viewpager.widget.ViewPager) self).removeNonDecorViews();
                    ((api.androidx.viewpager.widget.ViewPager) self).mCurItem = i2;
                    ((api.android.view.View) self).scrollTo(i2, i2);
                case 5:
                    o0 = ((api.androidx.viewpager.widget.ViewPager) self).mAdapter;
                    ((api.androidx.viewpager.widget.ViewPager) self).mAdapter = arg1;
                    ((api.androidx.viewpager.widget.ViewPager) self).mExpectedAdapterCount = i2;
                    if (arg1 == null) { block = 13; continue; }
                case 6:
                    o3 = ((api.androidx.viewpager.widget.ViewPager) self).mObserver;
                    if (o3 != null) { block = 8; continue; }
                case 7:
                    o3 = api.androidx.viewpager.widget.ViewPager$PagerObserver.$allocate();
                    ((api.androidx.viewpager.widget.ViewPager$PagerObserver) o3).$init(self);
                    ((api.androidx.viewpager.widget.ViewPager) self).mObserver = o3;
                case 8:
                    o3 = ((api.androidx.viewpager.widget.ViewPager) self).mAdapter;
                    o4 = ((api.androidx.viewpager.widget.ViewPager) self).mObserver;
                    ((api.androidx.viewpager.widget.PagerAdapter) o3).setViewPagerObserver(o4);
                    ((api.androidx.viewpager.widget.ViewPager) self).mPopulatePending = i2;
                    i3 = ((api.androidx.viewpager.widget.ViewPager) self).mFirstLayout;
                    i4 = 1;
                    ((api.androidx.viewpager.widget.ViewPager) self).mFirstLayout = i4;
                    o5 = ((api.androidx.viewpager.widget.ViewPager) self).mAdapter;
                    i5 = ((api.androidx.viewpager.widget.PagerAdapter) o5).getCount();
                    ((api.androidx.viewpager.widget.ViewPager) self).mExpectedAdapterCount = i5;
                    i5 = ((api.androidx.viewpager.widget.ViewPager) self).mRestoredCurItem;
                    if (i5 < 0) { block = 10; continue; }
                case 9:
                    o3 = ((api.androidx.viewpager.widget.ViewPager) self).mAdapter;
                    o5 = ((api.androidx.viewpager.widget.ViewPager) self).mRestoredAdapterState;
                    o6 = ((api.androidx.viewpager.widget.ViewPager) self).mRestoredClassLoader;
                    ((api.androidx.viewpager.widget.PagerAdapter) o3).restoreState(o5, o6);
                    i3 = ((api.androidx.viewpager.widget.ViewPager) self).mRestoredCurItem;
                    ((api.androidx.viewpager.widget.ViewPager) self).setCurrentItemInternal(i3, i2, i4);
                    i3 = -1;
                    ((api.androidx.viewpager.widget.ViewPager) self).mRestoredCurItem = i3;
                    ((api.androidx.viewpager.widget.ViewPager) self).mRestoredAdapterState = o1;
                    ((api.androidx.viewpager.widget.ViewPager) self).mRestoredClassLoader = o1;
                    block = 13; continue;
                case 10:
                    if (i3 != 0) { block = 12; continue; }
                case 11:
                    ((api.androidx.viewpager.widget.ViewPager) self).populate();
                    block = 13; continue;
                case 12:
                    ((api.android.view.View) self).requestLayout();
                case 13:
                    o1 = ((api.androidx.viewpager.widget.ViewPager) self).mAdapterChangeListeners;
                    if (o1 == null) { block = 18; continue; }
                case 14:
                    i1 = ((api.java.util.List) o1).isEmpty();
                    if (i1 != 0) { block = 18; continue; }
                case 15:
                    o1 = ((api.androidx.viewpager.widget.ViewPager) self).mAdapterChangeListeners;
                    i1 = ((api.java.util.List) o1).size();
                case 16:
                    if (i2 >= i1) { block = 18; continue; }
                case 17:
                    o3 = ((api.androidx.viewpager.widget.ViewPager) self).mAdapterChangeListeners;
                    o3 = ((api.java.util.List) o3).get(i2);
                    o3 = bridge.Runtime.cast(o3, api.androidx.viewpager.widget.ViewPager$OnAdapterChangeListener.class);
                    ((api.androidx.viewpager.widget.ViewPager$OnAdapterChangeListener) o3).onAdapterChanged(self, o0, arg1);
                    i2 = i2 + 1;
                    block = 16; continue;
                case 18:
                    return;
            }
        }
    }

    /** setCurrentItem(I)V */
    public static void setCurrentItem(Object self, int arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0;
        i0 = 0;
        o0 = null;
        ((api.androidx.viewpager.widget.ViewPager) self).mPopulatePending = i0;
        i1 = ((api.androidx.viewpager.widget.ViewPager) self).mFirstLayout;
        i1 = i1 ^ 1;
        ((api.androidx.viewpager.widget.ViewPager) self).setCurrentItemInternal(arg1, i1, i0);
        return;
    }

    /** setCurrentItem(IZ)V */
    public static void setCurrentItem$2(Object self, int arg1, int arg2) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        ((api.androidx.viewpager.widget.ViewPager) self).mPopulatePending = i0;
        ((api.androidx.viewpager.widget.ViewPager) self).setCurrentItemInternal(arg1, arg2, i0);
        return;
    }

    /** setCurrentItemInternal(IZZ)V */
    public static void setCurrentItemInternal(Object self, int arg1, int arg2, int arg3) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        ((api.androidx.viewpager.widget.ViewPager) self).setCurrentItemInternal(arg1, arg2, arg3, i0);
        return;
    }

    /** setCurrentItemInternal(IZZI)V */
    public static void setCurrentItemInternal$2(Object self, int arg1, int arg2, int arg3, int arg4) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, oA1 = null, oA3 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.viewpager.widget.ViewPager) self).mAdapter;
                    i1 = 0;
                    o1 = null;
                    if (o0 == null) { block = 24; continue; }
                case 1:
                    i0 = ((api.androidx.viewpager.widget.PagerAdapter) o0).getCount();
                    if (i0 > 0) { block = 3; continue; }
                case 2:
                    block = 24; continue;
                case 3:
                    if (arg3 != 0) { block = 7; continue; }
                case 4:
                    arg3 = ((api.androidx.viewpager.widget.ViewPager) self).mCurItem;
                    if (arg3 != arg1) { block = 7; continue; }
                case 5:
                    oA3 = ((api.androidx.viewpager.widget.ViewPager) self).mItems;
                    arg3 = ((api.java.util.ArrayList) oA3).size();
                    if (arg3 == 0) { block = 7; continue; }
                case 6:
                    ((api.androidx.viewpager.widget.ViewPager) self).setScrollingCacheEnabled(i1);
                    return;
                case 7:
                    arg3 = 1;
                    if (arg1 >= 0) { block = 9; continue; }
                case 8:
                    arg1 = i1;
                    block = 11; continue;
                case 9:
                    o0 = ((api.androidx.viewpager.widget.ViewPager) self).mAdapter;
                    i0 = ((api.androidx.viewpager.widget.PagerAdapter) o0).getCount();
                    if (arg1 < i0) { block = 11; continue; }
                case 10:
                    oA1 = ((api.androidx.viewpager.widget.ViewPager) self).mAdapter;
                    arg1 = ((api.androidx.viewpager.widget.PagerAdapter) oA1).getCount();
                    arg1 = arg1 - arg3;
                case 11:
                    i0 = ((api.androidx.viewpager.widget.ViewPager) self).mOffscreenPageLimit;
                    i2 = ((api.androidx.viewpager.widget.ViewPager) self).mCurItem;
                    i3 = i2 + i0;
                    if (arg1 > i3) { block = 13; continue; }
                case 12:
                    i2 = i2 - i0;
                    if (arg1 >= i2) { block = 16; continue; }
                case 13:
                    i0 = i1;
                case 14:
                    o2 = ((api.androidx.viewpager.widget.ViewPager) self).mItems;
                    i2 = ((api.java.util.ArrayList) o2).size();
                    if (i0 >= i2) { block = 16; continue; }
                case 15:
                    o2 = ((api.androidx.viewpager.widget.ViewPager) self).mItems;
                    o2 = ((api.java.util.ArrayList) o2).get(i0);
                    o2 = bridge.Runtime.cast(o2, api.androidx.viewpager.widget.ViewPager$ItemInfo.class);
                    ((api.androidx.viewpager.widget.ViewPager$ItemInfo) o2).scrolling = arg3;
                    i0 = i0 + 1;
                    block = 14; continue;
                case 16:
                    i0 = ((api.androidx.viewpager.widget.ViewPager) self).mCurItem;
                    if (i0 == arg1) { block = 18; continue; }
                case 17:
                    i1 = arg3;
                case 18:
                    arg3 = ((api.androidx.viewpager.widget.ViewPager) self).mFirstLayout;
                    if (arg3 == 0) { block = 22; continue; }
                case 19:
                    ((api.androidx.viewpager.widget.ViewPager) self).mCurItem = arg1;
                    if (i1 == 0) { block = 21; continue; }
                case 20:
                    ((api.androidx.viewpager.widget.ViewPager) self).dispatchOnPageSelected(arg1);
                case 21:
                    ((api.android.view.View) self).requestLayout();
                    block = 23; continue;
                case 22:
                    ((api.androidx.viewpager.widget.ViewPager) self).populate(arg1);
                    ((api.androidx.viewpager.widget.ViewPager) self).scrollToItem(arg1, arg2, arg4, i1);
                case 23:
                    return;
                case 24:
                    ((api.androidx.viewpager.widget.ViewPager) self).setScrollingCacheEnabled(i1);
                    return;
            }
        }
    }

    /** setInternalPageChangeListener(Landroidx/viewpager/widget/ViewPager$OnPageChangeListener;)Landroidx/viewpager/widget/ViewPager$OnPageChangeListener; */
    public static Object setInternalPageChangeListener(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.viewpager.widget.ViewPager) self).mInternalPageChangeListener;
        ((api.androidx.viewpager.widget.ViewPager) self).mInternalPageChangeListener = arg1;
        return o0;
    }

    /** setOffscreenPageLimit(I)V */
    public static void setOffscreenPageLimit(Object self, int arg1) throws Throwable {
        Object o1 = null, o2 = null, oA1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 1;
                    if (arg1 >= i0) { block = 2; continue; }
                case 1:
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    o2 = "Requested offscreen page limit ";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    ((api.java.lang.StringBuilder) o1).append(arg1);
                    oA1 = " too small; defaulting to ";
                    ((api.java.lang.StringBuilder) o1).append(oA1);
                    ((api.java.lang.StringBuilder) o1).append(i0);
                    oA1 = ((api.java.lang.StringBuilder) o1).$toString();
                    o1 = "ViewPager";
                    api.io.sentry.android.core.SentryLogcatAdapter.f(o1, oA1);
                    arg1 = i0;
                case 2:
                    i0 = ((api.androidx.viewpager.widget.ViewPager) self).mOffscreenPageLimit;
                    if (arg1 == i0) { block = 4; continue; }
                case 3:
                    ((api.androidx.viewpager.widget.ViewPager) self).mOffscreenPageLimit = arg1;
                    ((api.androidx.viewpager.widget.ViewPager) self).populate();
                case 4:
                    return;
            }
        }
    }

    /** setOnPageChangeListener(Landroidx/viewpager/widget/ViewPager$OnPageChangeListener;)V */
    public static void setOnPageChangeListener(Object self, Object arg1) throws Throwable {
        ((api.androidx.viewpager.widget.ViewPager) self).mOnPageChangeListener = arg1;
        return;
    }

    /** setPageMargin(I)V */
    public static void setPageMargin(Object self, int arg1) throws Throwable {
        int i0 = 0, i1 = 0;
        i0 = ((api.androidx.viewpager.widget.ViewPager) self).mPageMargin;
        ((api.androidx.viewpager.widget.ViewPager) self).mPageMargin = arg1;
        i1 = ((api.android.view.View) self).getWidth();
        ((api.androidx.viewpager.widget.ViewPager) self).recomputeScrollPosition(i1, i1, arg1, i0);
        ((api.android.view.View) self).requestLayout();
        return;
    }

    /** setPageMarginDrawable(I)V */
    public static void setPageMarginDrawable(Object self, int arg1) throws Throwable {
        Object o0 = null, oA1 = null;
        o0 = ((api.android.view.View) self).getContext();
        oA1 = api.androidx.core.content.ContextCompat.getDrawable(o0, arg1);
        ((api.androidx.viewpager.widget.ViewPager) self).setPageMarginDrawable(oA1);
        return;
    }

    /** setPageMarginDrawable(Landroid/graphics/drawable/Drawable;)V */
    public static void setPageMarginDrawable$2(Object self, Object arg1) throws Throwable {
        int iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.androidx.viewpager.widget.ViewPager) self).mMarginDrawable = arg1;
                    if (arg1 == null) { block = 2; continue; }
                case 1:
                    ((api.android.view.View) self).refreshDrawableState();
                case 2:
                    if (arg1 != null) { block = 4; continue; }
                case 3:
                    iA1 = 1;
                    block = 5; continue;
                case 4:
                    iA1 = 0;
                    arg1 = null;
                case 5:
                    ((api.android.view.View) self).setWillNotDraw(iA1);
                    ((api.android.view.View) self).invalidate();
                    return;
            }
        }
    }

    /** setPageTransformer(ZLandroidx/viewpager/widget/ViewPager$PageTransformer;)V */
    public static void setPageTransformer(Object self, int arg1, Object arg2) throws Throwable {
        int i0 = 0;
        i0 = 2;
        ((api.androidx.viewpager.widget.ViewPager) self).setPageTransformer(arg1, arg2, i0);
        return;
    }

    /** setPageTransformer(ZLandroidx/viewpager/widget/ViewPager$PageTransformer;I)V */
    public static void setPageTransformer$2(Object self, int arg1, Object arg2, int arg3) throws Throwable {
        Object o0 = null, o3 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 0;
                    o0 = null;
                    i1 = 1;
                    if (arg2 == null) { block = 2; continue; }
                case 1:
                    i2 = i1;
                    block = 3; continue;
                case 2:
                    i2 = i0;
                case 3:
                    o3 = ((api.androidx.viewpager.widget.ViewPager) self).mPageTransformer;
                    if (o3 == null) { block = 5; continue; }
                case 4:
                    i3 = i1;
                    block = 6; continue;
                case 5:
                    i3 = i0;
                case 6:
                    if (i2 == i3) { block = 8; continue; }
                case 7:
                    i3 = i1;
                    block = 9; continue;
                case 8:
                    i3 = i0;
                case 9:
                    ((api.androidx.viewpager.widget.ViewPager) self).mPageTransformer = arg2;
                    ((api.android.view.ViewGroup) self).setChildrenDrawingOrderEnabled(i2);
                    if (i2 == 0) { block = 13; continue; }
                case 10:
                    if (arg1 == 0) { block = 12; continue; }
                case 11:
                    i1 = 2;
                case 12:
                    ((api.androidx.viewpager.widget.ViewPager) self).mDrawingOrder = i1;
                    ((api.androidx.viewpager.widget.ViewPager) self).mPageTransformerLayerType = arg3;
                    block = 14; continue;
                case 13:
                    ((api.androidx.viewpager.widget.ViewPager) self).mDrawingOrder = i0;
                case 14:
                    if (i3 == 0) { block = 16; continue; }
                case 15:
                    ((api.androidx.viewpager.widget.ViewPager) self).populate();
                case 16:
                    return;
            }
        }
    }

    /** setScrollState(I)V */
    public static void setScrollState(Object self, int arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.androidx.viewpager.widget.ViewPager) self).mScrollState;
                    if (i0 != arg1) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    ((api.androidx.viewpager.widget.ViewPager) self).mScrollState = arg1;
                    o0 = ((api.androidx.viewpager.widget.ViewPager) self).mPageTransformer;
                    if (o0 == null) { block = 7; continue; }
                case 3:
                    if (arg1 == 0) { block = 5; continue; }
                case 4:
                    i0 = 1;
                    block = 6; continue;
                case 5:
                    i0 = 0;
                    o0 = null;
                case 6:
                    ((api.androidx.viewpager.widget.ViewPager) self).enableLayers(i0);
                case 7:
                    ((api.androidx.viewpager.widget.ViewPager) self).dispatchOnScrollStateChanged(arg1);
                    return;
            }
        }
    }

    /** smoothScrollTo(II)V */
    public static void smoothScrollTo(Object self, int arg1, int arg2) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        ((api.androidx.viewpager.widget.ViewPager) self).smoothScrollTo(arg1, arg2, i0);
        return;
    }

    /** smoothScrollTo(III)V */
    public static void smoothScrollTo$2(Object self, int arg1, int arg2, int arg3) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, oA2 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.android.view.ViewGroup) self).getChildCount();
                    i1 = 0;
                    o1 = null;
                    if (i0 != 0) { block = 2; continue; }
                case 1:
                    ((api.androidx.viewpager.widget.ViewPager) self).setScrollingCacheEnabled(i1);
                    return;
                case 2:
                    o0 = ((api.androidx.viewpager.widget.ViewPager) self).mScroller;
                    if (o0 == null) { block = 9; continue; }
                case 3:
                    i0 = ((api.android.widget.Scroller) o0).isFinished();
                    if (i0 != 0) { block = 9; continue; }
                case 4:
                    i0 = ((api.androidx.viewpager.widget.ViewPager) self).mIsScrollStarted;
                    if (i0 == 0) { block = 6; continue; }
                case 5:
                    o0 = ((api.androidx.viewpager.widget.ViewPager) self).mScroller;
                    i0 = ((api.android.widget.Scroller) o0).getCurrX();
                    block = 7; continue;
                case 6:
                    o0 = ((api.androidx.viewpager.widget.ViewPager) self).mScroller;
                    i0 = ((api.android.widget.Scroller) o0).getStartX();
                case 7:
                    o2 = ((api.androidx.viewpager.widget.ViewPager) self).mScroller;
                    ((api.android.widget.Scroller) o2).abortAnimation();
                    ((api.androidx.viewpager.widget.ViewPager) self).setScrollingCacheEnabled(i1);
                case 8:
                    i3 = i0;
                    block = 10; continue;
                case 9:
                    i0 = ((api.android.view.View) self).getScrollX();
                    block = 8; continue;
                case 10:
                    i4 = ((api.android.view.View) self).getScrollY();
                    i5 = arg1 - i3;
                    i6 = arg2 - i4;
                    if (i5 != 0) { block = 13; continue; }
                case 11:
                    if (i6 != 0) { block = 13; continue; }
                case 12:
                    ((api.androidx.viewpager.widget.ViewPager) self).completeScroll(i1);
                    ((api.androidx.viewpager.widget.ViewPager) self).populate();
                    ((api.androidx.viewpager.widget.ViewPager) self).setScrollState(i1);
                    return;
                case 13:
                    arg1 = 1;
                    ((api.androidx.viewpager.widget.ViewPager) self).setScrollingCacheEnabled(arg1);
                    arg1 = 2;
                    ((api.androidx.viewpager.widget.ViewPager) self).setScrollState(arg1);
                    arg1 = ((api.androidx.viewpager.widget.ViewPager) self).getClientWidth();
                    arg2 = arg1 / 2;
                    i0 = api.java.lang.Math.abs(i5);
                    i0 = Float.floatToRawIntBits((float) i0);
                    i2 = 0x3f800000;
                    i0 = Float.floatToRawIntBits(Float.intBitsToFloat(i0) * Float.intBitsToFloat(i2));
                    arg1 = Float.floatToRawIntBits((float) arg1);
                    i0 = Float.floatToRawIntBits(Float.intBitsToFloat(i0) / Float.intBitsToFloat(arg1));
                    i0 = Float.floatToRawIntBits(api.java.lang.Math.min(Float.intBitsToFloat(i2), Float.intBitsToFloat(i0)));
                    arg2 = Float.floatToRawIntBits((float) arg2);
                    i0 = Float.floatToRawIntBits(((api.androidx.viewpager.widget.ViewPager) self).distanceInfluenceForSnapDuration(Float.intBitsToFloat(i0)));
                    i0 = Float.floatToRawIntBits(Float.intBitsToFloat(i0) * Float.intBitsToFloat(arg2));
                    arg2 = Float.floatToRawIntBits(Float.intBitsToFloat(arg2) + Float.intBitsToFloat(i0));
                    arg3 = api.java.lang.Math.abs(arg3);
                    if (arg3 <= 0) { block = 15; continue; }
                case 14:
                    arg1 = Float.floatToRawIntBits((float) arg3);
                    arg2 = Float.floatToRawIntBits(Float.intBitsToFloat(arg2) / Float.intBitsToFloat(arg1));
                    arg1 = Float.floatToRawIntBits(api.java.lang.Math.abs(Float.intBitsToFloat(arg2)));
                    arg2 = 0x447a0000;
                    arg1 = Float.floatToRawIntBits(Float.intBitsToFloat(arg1) * Float.intBitsToFloat(arg2));
                    arg1 = api.java.lang.Math.round(Float.intBitsToFloat(arg1));
                    arg1 = arg1 * 4;
                    block = 16; continue;
                case 15:
                    oA2 = ((api.androidx.viewpager.widget.ViewPager) self).mAdapter;
                    arg3 = ((api.androidx.viewpager.widget.ViewPager) self).mCurItem;
                    arg2 = Float.floatToRawIntBits(((api.androidx.viewpager.widget.PagerAdapter) oA2).getPageWidth(arg3));
                    arg1 = Float.floatToRawIntBits(Float.intBitsToFloat(arg1) * Float.intBitsToFloat(arg2));
                    arg2 = api.java.lang.Math.abs(i5);
                    arg2 = Float.floatToRawIntBits((float) arg2);
                    arg3 = ((api.androidx.viewpager.widget.ViewPager) self).mPageMargin;
                    arg3 = Float.floatToRawIntBits((float) arg3);
                    arg1 = Float.floatToRawIntBits(Float.intBitsToFloat(arg1) + Float.intBitsToFloat(arg3));
                    arg2 = Float.floatToRawIntBits(Float.intBitsToFloat(arg2) / Float.intBitsToFloat(arg1));
                    arg2 = Float.floatToRawIntBits(Float.intBitsToFloat(arg2) + Float.intBitsToFloat(i2));
                    arg1 = 0x42c80000;
                    arg2 = Float.floatToRawIntBits(Float.intBitsToFloat(arg2) * Float.intBitsToFloat(arg1));
                    arg1 = (int) Float.intBitsToFloat(arg2);
                case 16:
                    arg2 = 600;
                    i7 = api.java.lang.Math.min(arg1, arg2);
                    ((api.androidx.viewpager.widget.ViewPager) self).mIsScrollStarted = i1;
                    o2 = ((api.androidx.viewpager.widget.ViewPager) self).mScroller;
                    ((api.android.widget.Scroller) o2).startScroll(i3, i4, i5, i6, i7);
                    api.androidx.core.view.ViewCompat.postInvalidateOnAnimation(self);
                    return;
            }
        }
    }

    /** verifyDrawable(Landroid/graphics/drawable/Drawable;)Z */
    public static int verifyDrawable(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.android.view.View) self).$parent$verifyDrawable(arg1);
                    if (i0 != 0) { block = 4; continue; }
                case 1:
                    o0 = ((api.androidx.viewpager.widget.ViewPager) self).mMarginDrawable;
                    if (arg1 != o0) { block = 3; continue; }
                case 2:
                    block = 4; continue;
                case 3:
                    iA1 = 0;
                    arg1 = null;
                    block = 5; continue;
                case 4:
                    iA1 = 1;
                case 5:
                    return iA1;
            }
        }
    }
}
