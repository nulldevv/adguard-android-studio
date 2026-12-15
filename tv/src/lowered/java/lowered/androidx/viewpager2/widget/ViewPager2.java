package lowered.androidx.viewpager2.widget;

/** ViewPager2.java (androidx.viewpager2.widget.ViewPager2) */
public final class ViewPager2 {
    public static final int OFFSCREEN_PAGE_LIMIT_DEFAULT = -1;
    public static final int ORIENTATION_HORIZONTAL = 0;
    public static final int ORIENTATION_VERTICAL = 1;
    public static final int SCROLL_STATE_DRAGGING = 1;
    public static final int SCROLL_STATE_IDLE = 0;
    public static final int SCROLL_STATE_SETTLING = 2;
    public static boolean sFeatureEnhancedA11yEnabled;
    /** Landroidx/viewpager2/widget/ViewPager2$AccessibilityProvider; */
    public Object mAccessibilityProvider;
    public int mCurrentItem;
    /** Landroidx/recyclerview/widget/RecyclerView$AdapterDataObserver; */
    public Object mCurrentItemDataSetChangeObserver;
    public boolean mCurrentItemDirty;
    /** Landroidx/viewpager2/widget/CompositeOnPageChangeCallback; */
    public Object mExternalPageChangeCallbacks;
    /** Landroidx/viewpager2/widget/FakeDrag; */
    public Object mFakeDragger;
    /** Landroidx/recyclerview/widget/LinearLayoutManager; */
    public Object mLayoutManager;
    public int mOffscreenPageLimit;
    /** Landroidx/viewpager2/widget/CompositeOnPageChangeCallback; */
    public Object mPageChangeEventDispatcher;
    /** Landroidx/viewpager2/widget/PageTransformerAdapter; */
    public Object mPageTransformerAdapter;
    /** Landroidx/recyclerview/widget/PagerSnapHelper; */
    public Object mPagerSnapHelper;
    /** Landroid/os/Parcelable; */
    public Object mPendingAdapterState;
    public int mPendingCurrentItem;
    /** Landroidx/recyclerview/widget/RecyclerView; */
    public Object mRecyclerView;
    /** Landroidx/recyclerview/widget/RecyclerView$ItemAnimator; */
    public Object mSavedItemAnimator;
    public boolean mSavedItemAnimatorPresent;
    /** Landroidx/viewpager2/widget/ScrollEventAdapter; */
    public Object mScrollEventAdapter;
    /** Landroid/graphics/Rect; */
    public Object mTmpChildRect;
    /** Landroid/graphics/Rect; */
    public Object mTmpContainerRect;
    public boolean mUserInputEnabled;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        return;
    }

    /** <init>(Landroid/content/Context;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        ((api.android.view.ViewGroup) self).$init(arg1);
        o0 = api.android.graphics.Rect.$allocate();
        ((api.android.graphics.Rect) o0).$init();
        ((api.androidx.viewpager2.widget.ViewPager2) self).mTmpContainerRect = o0;
        o0 = api.android.graphics.Rect.$allocate();
        ((api.android.graphics.Rect) o0).$init();
        ((api.androidx.viewpager2.widget.ViewPager2) self).mTmpChildRect = o0;
        o0 = api.androidx.viewpager2.widget.CompositeOnPageChangeCallback.$allocate();
        i1 = 3;
        ((api.androidx.viewpager2.widget.CompositeOnPageChangeCallback) o0).$init(i1);
        ((api.androidx.viewpager2.widget.ViewPager2) self).mExternalPageChangeCallbacks = o0;
        i0 = 0;
        o0 = null;
        ((api.androidx.viewpager2.widget.ViewPager2) self).mCurrentItemDirty = i0;
        o1 = api.androidx.viewpager2.widget.ViewPager2$1.$allocate();
        ((api.androidx.viewpager2.widget.ViewPager2$1) o1).$init(self);
        ((api.androidx.viewpager2.widget.ViewPager2) self).mCurrentItemDataSetChangeObserver = o1;
        i1 = -1;
        ((api.androidx.viewpager2.widget.ViewPager2) self).mPendingCurrentItem = i1;
        i2 = 0;
        o2 = null;
        ((api.androidx.viewpager2.widget.ViewPager2) self).mSavedItemAnimator = o2;
        ((api.androidx.viewpager2.widget.ViewPager2) self).mSavedItemAnimatorPresent = i0;
        i0 = 1;
        ((api.androidx.viewpager2.widget.ViewPager2) self).mUserInputEnabled = i0;
        ((api.androidx.viewpager2.widget.ViewPager2) self).mOffscreenPageLimit = i1;
        ((api.androidx.viewpager2.widget.ViewPager2) self).initialize(arg1, o2);
        return;
    }

    /** <init>(Landroid/content/Context;Landroid/util/AttributeSet;)V */
    public static void initialize$2(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        ((api.android.view.ViewGroup) self).$init(arg1, arg2);
        o0 = api.android.graphics.Rect.$allocate();
        ((api.android.graphics.Rect) o0).$init();
        ((api.androidx.viewpager2.widget.ViewPager2) self).mTmpContainerRect = o0;
        o0 = api.android.graphics.Rect.$allocate();
        ((api.android.graphics.Rect) o0).$init();
        ((api.androidx.viewpager2.widget.ViewPager2) self).mTmpChildRect = o0;
        o0 = api.androidx.viewpager2.widget.CompositeOnPageChangeCallback.$allocate();
        i1 = 3;
        ((api.androidx.viewpager2.widget.CompositeOnPageChangeCallback) o0).$init(i1);
        ((api.androidx.viewpager2.widget.ViewPager2) self).mExternalPageChangeCallbacks = o0;
        i0 = 0;
        o0 = null;
        ((api.androidx.viewpager2.widget.ViewPager2) self).mCurrentItemDirty = i0;
        o1 = api.androidx.viewpager2.widget.ViewPager2$1.$allocate();
        ((api.androidx.viewpager2.widget.ViewPager2$1) o1).$init(self);
        ((api.androidx.viewpager2.widget.ViewPager2) self).mCurrentItemDataSetChangeObserver = o1;
        i1 = -1;
        ((api.androidx.viewpager2.widget.ViewPager2) self).mPendingCurrentItem = i1;
        i2 = 0;
        o2 = null;
        ((api.androidx.viewpager2.widget.ViewPager2) self).mSavedItemAnimator = o2;
        ((api.androidx.viewpager2.widget.ViewPager2) self).mSavedItemAnimatorPresent = i0;
        i0 = 1;
        ((api.androidx.viewpager2.widget.ViewPager2) self).mUserInputEnabled = i0;
        ((api.androidx.viewpager2.widget.ViewPager2) self).mOffscreenPageLimit = i1;
        ((api.androidx.viewpager2.widget.ViewPager2) self).initialize(arg1, arg2);
        return;
    }

    /** <init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V */
    public static void initialize$3(Object self, Object arg1, Object arg2, int arg3) throws Throwable {
        Object o0 = null, o1 = null, oA3 = null;
        int i0 = 0, i1 = 0;
        ((api.android.view.ViewGroup) self).$init(arg1, arg2, arg3);
        oA3 = api.android.graphics.Rect.$allocate();
        ((api.android.graphics.Rect) oA3).$init();
        ((api.androidx.viewpager2.widget.ViewPager2) self).mTmpContainerRect = oA3;
        oA3 = api.android.graphics.Rect.$allocate();
        ((api.android.graphics.Rect) oA3).$init();
        ((api.androidx.viewpager2.widget.ViewPager2) self).mTmpChildRect = oA3;
        oA3 = api.androidx.viewpager2.widget.CompositeOnPageChangeCallback.$allocate();
        i0 = 3;
        ((api.androidx.viewpager2.widget.CompositeOnPageChangeCallback) oA3).$init(i0);
        ((api.androidx.viewpager2.widget.ViewPager2) self).mExternalPageChangeCallbacks = oA3;
        arg3 = 0;
        oA3 = null;
        ((api.androidx.viewpager2.widget.ViewPager2) self).mCurrentItemDirty = arg3;
        o0 = api.androidx.viewpager2.widget.ViewPager2$1.$allocate();
        ((api.androidx.viewpager2.widget.ViewPager2$1) o0).$init(self);
        ((api.androidx.viewpager2.widget.ViewPager2) self).mCurrentItemDataSetChangeObserver = o0;
        i0 = -1;
        ((api.androidx.viewpager2.widget.ViewPager2) self).mPendingCurrentItem = i0;
        i1 = 0;
        o1 = null;
        ((api.androidx.viewpager2.widget.ViewPager2) self).mSavedItemAnimator = o1;
        ((api.androidx.viewpager2.widget.ViewPager2) self).mSavedItemAnimatorPresent = arg3;
        arg3 = 1;
        ((api.androidx.viewpager2.widget.ViewPager2) self).mUserInputEnabled = arg3;
        ((api.androidx.viewpager2.widget.ViewPager2) self).mOffscreenPageLimit = i0;
        ((api.androidx.viewpager2.widget.ViewPager2) self).initialize(arg1, arg2);
        return;
    }

    /** <init>(Landroid/content/Context;Landroid/util/AttributeSet;II)V */
    public static void initialize$4(Object self, Object arg1, Object arg2, int arg3, int arg4) throws Throwable {
        Object o0 = null, oA3 = null, oA4 = null;
        int i0 = 0;
        ((api.android.view.ViewGroup) self).$init(arg1, arg2, arg3, arg4);
        oA3 = api.android.graphics.Rect.$allocate();
        ((api.android.graphics.Rect) oA3).$init();
        ((api.androidx.viewpager2.widget.ViewPager2) self).mTmpContainerRect = oA3;
        oA3 = api.android.graphics.Rect.$allocate();
        ((api.android.graphics.Rect) oA3).$init();
        ((api.androidx.viewpager2.widget.ViewPager2) self).mTmpChildRect = oA3;
        oA3 = api.androidx.viewpager2.widget.CompositeOnPageChangeCallback.$allocate();
        arg4 = 3;
        ((api.androidx.viewpager2.widget.CompositeOnPageChangeCallback) oA3).$init(arg4);
        ((api.androidx.viewpager2.widget.ViewPager2) self).mExternalPageChangeCallbacks = oA3;
        arg3 = 0;
        oA3 = null;
        ((api.androidx.viewpager2.widget.ViewPager2) self).mCurrentItemDirty = arg3;
        oA4 = api.androidx.viewpager2.widget.ViewPager2$1.$allocate();
        ((api.androidx.viewpager2.widget.ViewPager2$1) oA4).$init(self);
        ((api.androidx.viewpager2.widget.ViewPager2) self).mCurrentItemDataSetChangeObserver = oA4;
        arg4 = -1;
        ((api.androidx.viewpager2.widget.ViewPager2) self).mPendingCurrentItem = arg4;
        i0 = 0;
        o0 = null;
        ((api.androidx.viewpager2.widget.ViewPager2) self).mSavedItemAnimator = o0;
        ((api.androidx.viewpager2.widget.ViewPager2) self).mSavedItemAnimatorPresent = arg3;
        arg3 = 1;
        ((api.androidx.viewpager2.widget.ViewPager2) self).mUserInputEnabled = arg3;
        ((api.androidx.viewpager2.widget.ViewPager2) self).mOffscreenPageLimit = arg4;
        ((api.androidx.viewpager2.widget.ViewPager2) self).initialize(arg1, arg2);
        return;
    }

    /** enforceChildFillListener()Landroidx/recyclerview/widget/RecyclerView$OnChildAttachStateChangeListener; */
    public static Object enforceChildFillListener(Object self) throws Throwable {
        Object o0 = null;
        o0 = api.androidx.viewpager2.widget.ViewPager2$4.$allocate();
        ((api.androidx.viewpager2.widget.ViewPager2$4) o0).$init(self);
        return o0;
    }

    /** initialize(Landroid/content/Context;Landroid/util/AttributeSet;)V */
    public static void initialize$5(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0, iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = api.androidx.viewpager2.widget.ViewPager2.sFeatureEnhancedA11yEnabled;
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    o0 = api.androidx.viewpager2.widget.ViewPager2$PageAwareAccessibilityProvider.$allocate();
                    ((api.androidx.viewpager2.widget.ViewPager2$PageAwareAccessibilityProvider) o0).$init(self);
                    block = 3; continue;
                case 2:
                    o0 = api.androidx.viewpager2.widget.ViewPager2$BasicAccessibilityProvider.$allocate();
                    ((api.androidx.viewpager2.widget.ViewPager2$BasicAccessibilityProvider) o0).$init(self);
                case 3:
                    ((api.androidx.viewpager2.widget.ViewPager2) self).mAccessibilityProvider = o0;
                    o0 = api.androidx.viewpager2.widget.ViewPager2$RecyclerViewImpl.$allocate();
                    ((api.androidx.viewpager2.widget.ViewPager2$RecyclerViewImpl) o0).$init(self, arg1);
                    ((api.androidx.viewpager2.widget.ViewPager2) self).mRecyclerView = o0;
                    i1 = api.androidx.core.view.ViewCompat.generateViewId();
                    ((api.android.view.View) o0).setId(i1);
                    o0 = ((api.androidx.viewpager2.widget.ViewPager2) self).mRecyclerView;
                    i1 = 0x20000;
                    ((api.android.view.ViewGroup) o0).setDescendantFocusability(i1);
                    o0 = api.androidx.viewpager2.widget.ViewPager2$LinearLayoutManagerImpl.$allocate();
                    ((api.androidx.viewpager2.widget.ViewPager2$LinearLayoutManagerImpl) o0).$init(self, arg1);
                    ((api.androidx.viewpager2.widget.ViewPager2) self).mLayoutManager = o0;
                    o1 = ((api.androidx.viewpager2.widget.ViewPager2) self).mRecyclerView;
                    ((api.androidx.recyclerview.widget.RecyclerView) o1).setLayoutManager(o0);
                    o0 = ((api.androidx.viewpager2.widget.ViewPager2) self).mRecyclerView;
                    i1 = 1;
                    ((api.androidx.recyclerview.widget.RecyclerView) o0).setScrollingTouchSlop(i1);
                    ((api.androidx.viewpager2.widget.ViewPager2) self).setOrientation(arg1, arg2);
                    arg1 = ((api.androidx.viewpager2.widget.ViewPager2) self).mRecyclerView;
                    arg2 = api.android.view.ViewGroup$LayoutParams.$allocate();
                    i0 = -1;
                    ((api.android.view.ViewGroup$LayoutParams) arg2).$init(i0, i0);
                    ((api.android.view.View) arg1).setLayoutParams(arg2);
                    arg1 = ((api.androidx.viewpager2.widget.ViewPager2) self).mRecyclerView;
                    arg2 = ((api.androidx.viewpager2.widget.ViewPager2) self).enforceChildFillListener();
                    ((api.androidx.recyclerview.widget.RecyclerView) arg1).addOnChildAttachStateChangeListener(arg2);
                    arg1 = api.androidx.viewpager2.widget.ScrollEventAdapter.$allocate();
                    ((api.androidx.viewpager2.widget.ScrollEventAdapter) arg1).$init(self);
                    ((api.androidx.viewpager2.widget.ViewPager2) self).mScrollEventAdapter = arg1;
                    arg2 = api.androidx.viewpager2.widget.FakeDrag.$allocate();
                    o0 = ((api.androidx.viewpager2.widget.ViewPager2) self).mRecyclerView;
                    ((api.androidx.viewpager2.widget.FakeDrag) arg2).$init(self, arg1, o0);
                    ((api.androidx.viewpager2.widget.ViewPager2) self).mFakeDragger = arg2;
                    arg1 = api.androidx.viewpager2.widget.ViewPager2$PagerSnapHelperImpl.$allocate();
                    ((api.androidx.viewpager2.widget.ViewPager2$PagerSnapHelperImpl) arg1).$init(self);
                    ((api.androidx.viewpager2.widget.ViewPager2) self).mPagerSnapHelper = arg1;
                    arg2 = ((api.androidx.viewpager2.widget.ViewPager2) self).mRecyclerView;
                    ((api.androidx.recyclerview.widget.SnapHelper) arg1).attachToRecyclerView(arg2);
                    arg1 = ((api.androidx.viewpager2.widget.ViewPager2) self).mRecyclerView;
                    arg2 = ((api.androidx.viewpager2.widget.ViewPager2) self).mScrollEventAdapter;
                    ((api.androidx.recyclerview.widget.RecyclerView) arg1).addOnScrollListener(arg2);
                    arg1 = api.androidx.viewpager2.widget.CompositeOnPageChangeCallback.$allocate();
                    iA2 = 3;
                    ((api.androidx.viewpager2.widget.CompositeOnPageChangeCallback) arg1).$init(iA2);
                    ((api.androidx.viewpager2.widget.ViewPager2) self).mPageChangeEventDispatcher = arg1;
                    arg2 = ((api.androidx.viewpager2.widget.ViewPager2) self).mScrollEventAdapter;
                    ((api.androidx.viewpager2.widget.ScrollEventAdapter) arg2).setOnPageChangeCallback(arg1);
                    arg1 = api.androidx.viewpager2.widget.ViewPager2$2.$allocate();
                    ((api.androidx.viewpager2.widget.ViewPager2$2) arg1).$init(self);
                    arg2 = api.androidx.viewpager2.widget.ViewPager2$3.$allocate();
                    ((api.androidx.viewpager2.widget.ViewPager2$3) arg2).$init(self);
                    o0 = ((api.androidx.viewpager2.widget.ViewPager2) self).mPageChangeEventDispatcher;
                    ((api.androidx.viewpager2.widget.CompositeOnPageChangeCallback) o0).addOnPageChangeCallback(arg1);
                    arg1 = ((api.androidx.viewpager2.widget.ViewPager2) self).mPageChangeEventDispatcher;
                    ((api.androidx.viewpager2.widget.CompositeOnPageChangeCallback) arg1).addOnPageChangeCallback(arg2);
                    arg1 = ((api.androidx.viewpager2.widget.ViewPager2) self).mAccessibilityProvider;
                    arg2 = ((api.androidx.viewpager2.widget.ViewPager2) self).mPageChangeEventDispatcher;
                    o0 = ((api.androidx.viewpager2.widget.ViewPager2) self).mRecyclerView;
                    ((api.androidx.viewpager2.widget.ViewPager2$AccessibilityProvider) arg1).onInitialize(arg2, o0);
                    arg1 = ((api.androidx.viewpager2.widget.ViewPager2) self).mPageChangeEventDispatcher;
                    arg2 = ((api.androidx.viewpager2.widget.ViewPager2) self).mExternalPageChangeCallbacks;
                    ((api.androidx.viewpager2.widget.CompositeOnPageChangeCallback) arg1).addOnPageChangeCallback(arg2);
                    arg1 = api.androidx.viewpager2.widget.PageTransformerAdapter.$allocate();
                    arg2 = ((api.androidx.viewpager2.widget.ViewPager2) self).mLayoutManager;
                    ((api.androidx.viewpager2.widget.PageTransformerAdapter) arg1).$init(arg2);
                    ((api.androidx.viewpager2.widget.ViewPager2) self).mPageTransformerAdapter = arg1;
                    arg2 = ((api.androidx.viewpager2.widget.ViewPager2) self).mPageChangeEventDispatcher;
                    ((api.androidx.viewpager2.widget.CompositeOnPageChangeCallback) arg2).addOnPageChangeCallback(arg1);
                    arg1 = ((api.androidx.viewpager2.widget.ViewPager2) self).mRecyclerView;
                    iA2 = 0;
                    arg2 = null;
                    o0 = ((api.android.view.View) arg1).getLayoutParams();
                    ((api.android.view.ViewGroup) self).attachViewToParent(arg1, iA2, o0);
                    return;
            }
        }
    }

    /** registerCurrentItemDataSetTracker(Landroidx/recyclerview/widget/RecyclerView$Adapter;)V */
    public static void registerCurrentItemDataSetTracker(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 == null) { block = 2; continue; }
                case 1:
                    o0 = ((api.androidx.viewpager2.widget.ViewPager2) self).mCurrentItemDataSetChangeObserver;
                    ((api.androidx.recyclerview.widget.RecyclerView$Adapter) arg1).registerAdapterDataObserver(o0);
                case 2:
                    return;
            }
        }
    }

    /** restorePendingState()V */
    public static void restorePendingState(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.androidx.viewpager2.widget.ViewPager2) self).mPendingCurrentItem;
                    i1 = -1;
                    if (i0 != i1) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    o0 = ((api.androidx.viewpager2.widget.ViewPager2) self).getAdapter();
                    if (o0 != null) { block = 4; continue; }
                case 3:
                    return;
                case 4:
                    o2 = ((api.androidx.viewpager2.widget.ViewPager2) self).mPendingAdapterState;
                    if (o2 == null) { block = 8; continue; }
                case 5:
                    i3 = (o0 instanceof api.androidx.viewpager2.adapter.StatefulAdapter ? 1 : 0);
                    if (i3 == 0) { block = 7; continue; }
                case 6:
                    o3 = o0;
                    o3 = bridge.Runtime.cast(o3, api.androidx.viewpager2.adapter.StatefulAdapter.class);
                    ((api.androidx.viewpager2.adapter.StatefulAdapter) o3).restoreState(o2);
                case 7:
                    i2 = 0;
                    o2 = null;
                    ((api.androidx.viewpager2.widget.ViewPager2) self).mPendingAdapterState = o2;
                case 8:
                    i2 = ((api.androidx.viewpager2.widget.ViewPager2) self).mPendingCurrentItem;
                    i0 = ((api.androidx.recyclerview.widget.RecyclerView$Adapter) o0).getItemCount();
                    i0 = i0 + -1;
                    i0 = api.java.lang.Math.min(i2, i0);
                    i2 = 0;
                    o2 = null;
                    i0 = api.java.lang.Math.max(i2, i0);
                    ((api.androidx.viewpager2.widget.ViewPager2) self).mCurrentItem = i0;
                    ((api.androidx.viewpager2.widget.ViewPager2) self).mPendingCurrentItem = i1;
                    o1 = ((api.androidx.viewpager2.widget.ViewPager2) self).mRecyclerView;
                    ((api.androidx.recyclerview.widget.RecyclerView) o1).scrollToPosition(i0);
                    o0 = ((api.androidx.viewpager2.widget.ViewPager2) self).mAccessibilityProvider;
                    ((api.androidx.viewpager2.widget.ViewPager2$AccessibilityProvider) o0).onRestorePendingState();
                    return;
            }
        }
    }

    /** setOrientation(Landroid/content/Context;Landroid/util/AttributeSet;)V */
    public static void setOrientation(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null;
        int i1 = 0, i2 = 0, i6 = 0, i7 = 0, iA1 = 0, iA2 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.androidx.viewpager2.R$styleable.ViewPager2;
                    o0 = ((api.android.content.Context) arg1).obtainStyledAttributes(arg2, o0);
                    i1 = api.android.os.Build$VERSION.SDK_INT;
                    i2 = 29;
                    if (i1 < i2) { block = 2; continue; }
                case 1:
                    o3 = api.androidx.viewpager2.R$styleable.ViewPager2;
                    i6 = 0;
                    o6 = null;
                    i7 = 0;
                    o7 = null;
                    o1 = self;
                    o2 = arg1;
                    o4 = arg2;
                    o5 = o0;
                    api.androidx.viewpager2.widget.a.a(o1, o2, o3, o4, o5, i6, i7);
                case 2:
                    try {
                        iA1 = api.androidx.viewpager2.R$styleable.ViewPager2_android_orientation;
                        iA2 = 0;
                        arg2 = null;
                        iA1 = ((api.android.content.res.TypedArray) o0).getInt(iA1, iA2);
                        ((api.androidx.viewpager2.widget.ViewPager2) self).setOrientation(iA1);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 3:
                    ((api.android.content.res.TypedArray) o0).recycle();
                    return;
                case 4:
                    arg1 = caughtError;
                    ((api.android.content.res.TypedArray) o0).recycle();
                    throw (Throwable) arg1;
            }
        }
    }

    /** unregisterCurrentItemDataSetTracker(Landroidx/recyclerview/widget/RecyclerView$Adapter;)V */
    public static void unregisterCurrentItemDataSetTracker(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 == null) { block = 2; continue; }
                case 1:
                    o0 = ((api.androidx.viewpager2.widget.ViewPager2) self).mCurrentItemDataSetChangeObserver;
                    ((api.androidx.recyclerview.widget.RecyclerView$Adapter) arg1).unregisterAdapterDataObserver(o0);
                case 2:
                    return;
            }
        }
    }

    /** addItemDecoration(Landroidx/recyclerview/widget/RecyclerView$ItemDecoration;)V */
    public static void addItemDecoration(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.viewpager2.widget.ViewPager2) self).mRecyclerView;
        ((api.androidx.recyclerview.widget.RecyclerView) o0).addItemDecoration(arg1);
        return;
    }

    /** addItemDecoration(Landroidx/recyclerview/widget/RecyclerView$ItemDecoration;I)V */
    public static void addItemDecoration$2(Object self, Object arg1, int arg2) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.viewpager2.widget.ViewPager2) self).mRecyclerView;
        ((api.androidx.recyclerview.widget.RecyclerView) o0).addItemDecoration(arg1, arg2);
        return;
    }

    /** beginFakeDrag()Z */
    public static int beginFakeDrag(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = ((api.androidx.viewpager2.widget.ViewPager2) self).mFakeDragger;
        i0 = ((api.androidx.viewpager2.widget.FakeDrag) o0).beginFakeDrag();
        return i0;
    }

    /** canScrollHorizontally(I)Z */
    public static int canScrollHorizontally(Object self, int arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.viewpager2.widget.ViewPager2) self).mRecyclerView;
        arg1 = ((api.android.view.View) o0).canScrollHorizontally(arg1);
        return arg1;
    }

    /** canScrollVertically(I)Z */
    public static int canScrollVertically(Object self, int arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.viewpager2.widget.ViewPager2) self).mRecyclerView;
        arg1 = ((api.android.view.View) o0).canScrollVertically(arg1);
        return arg1;
    }

    /** dispatchRestoreInstanceState(Landroid/util/SparseArray;)V */
    public static void dispatchRestoreInstanceState(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.android.view.View) self).getId();
                    o0 = ((api.android.util.SparseArray) arg1).get(i0);
                    o0 = bridge.Runtime.cast(o0, api.android.os.Parcelable.class);
                    i1 = (o0 instanceof api.androidx.viewpager2.widget.ViewPager2$SavedState ? 1 : 0);
                    if (i1 == 0) { block = 2; continue; }
                case 1:
                    o0 = bridge.Runtime.cast(o0, api.androidx.viewpager2.widget.ViewPager2$SavedState.class);
                    i0 = ((api.androidx.viewpager2.widget.ViewPager2$SavedState) o0).mRecyclerViewId;
                    o1 = ((api.androidx.viewpager2.widget.ViewPager2) self).mRecyclerView;
                    i1 = ((api.android.view.View) o1).getId();
                    o2 = ((api.android.util.SparseArray) arg1).get(i0);
                    ((api.android.util.SparseArray) arg1).put(i1, o2);
                    ((api.android.util.SparseArray) arg1).remove(i0);
                case 2:
                    ((api.android.view.ViewGroup) self).$parent$dispatchRestoreInstanceState(arg1);
                    ((api.androidx.viewpager2.widget.ViewPager2) self).restorePendingState();
                    return;
            }
        }
    }

    /** endFakeDrag()Z */
    public static int endFakeDrag(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = ((api.androidx.viewpager2.widget.ViewPager2) self).mFakeDragger;
        i0 = ((api.androidx.viewpager2.widget.FakeDrag) o0).endFakeDrag();
        return i0;
    }

    /** fakeDragBy(F)Z */
    public static int fakeDragBy(Object self, float arg1) throws Throwable {
        int bits1 = Float.floatToRawIntBits(arg1);
        Object o0 = null;
        o0 = ((api.androidx.viewpager2.widget.ViewPager2) self).mFakeDragger;
        bits1 = ((api.androidx.viewpager2.widget.FakeDrag) o0).fakeDragBy(Float.intBitsToFloat(bits1));
        return bits1;
    }

    /** getAccessibilityClassName()Ljava/lang/CharSequence; */
    public static Object getAccessibilityClassName(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.viewpager2.widget.ViewPager2) self).mAccessibilityProvider;
                    i0 = ((api.androidx.viewpager2.widget.ViewPager2$AccessibilityProvider) o0).handlesGetAccessibilityClassName();
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    o0 = ((api.androidx.viewpager2.widget.ViewPager2) self).mAccessibilityProvider;
                    o0 = ((api.androidx.viewpager2.widget.ViewPager2$AccessibilityProvider) o0).onGetAccessibilityClassName();
                    return o0;
                case 2:
                    o0 = ((api.android.view.ViewGroup) self).$parent$getAccessibilityClassName();
                    return o0;
            }
        }
    }

    /** getAdapter()Landroidx/recyclerview/widget/RecyclerView$Adapter; */
    public static Object getAdapter(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.viewpager2.widget.ViewPager2) self).mRecyclerView;
        o0 = ((api.androidx.recyclerview.widget.RecyclerView) o0).getAdapter();
        return o0;
    }

    /** getCurrentItem()I */
    public static int getCurrentItem(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.androidx.viewpager2.widget.ViewPager2) self).mCurrentItem;
        return i0;
    }

    /** getItemDecorationAt(I)Landroidx/recyclerview/widget/RecyclerView$ItemDecoration; */
    public static Object getItemDecorationAt(Object self, int arg1) throws Throwable {
        Object o0 = null, oA1 = null;
        o0 = ((api.androidx.viewpager2.widget.ViewPager2) self).mRecyclerView;
        oA1 = ((api.androidx.recyclerview.widget.RecyclerView) o0).getItemDecorationAt(arg1);
        return oA1;
    }

    /** getItemDecorationCount()I */
    public static int getItemDecorationCount(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = ((api.androidx.viewpager2.widget.ViewPager2) self).mRecyclerView;
        i0 = ((api.androidx.recyclerview.widget.RecyclerView) o0).getItemDecorationCount();
        return i0;
    }

    /** getOffscreenPageLimit()I */
    public static int getOffscreenPageLimit(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.androidx.viewpager2.widget.ViewPager2) self).mOffscreenPageLimit;
        return i0;
    }

    /** getOrientation()I */
    public static int getOrientation(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = ((api.androidx.viewpager2.widget.ViewPager2) self).mLayoutManager;
        i0 = ((api.androidx.recyclerview.widget.LinearLayoutManager) o0).getOrientation();
        return i0;
    }

    /** getPageSize()I */
    public static int getPageSize(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.viewpager2.widget.ViewPager2) self).mRecyclerView;
                    i1 = ((api.androidx.viewpager2.widget.ViewPager2) self).getOrientation();
                    if (i1 != 0) { block = 3; continue; }
                case 1:
                    i1 = ((api.android.view.View) o0).getWidth();
                    i2 = ((api.android.view.View) o0).getPaddingLeft();
                    i1 = i1 - i2;
                    i0 = ((api.android.view.View) o0).getPaddingRight();
                case 2:
                    i1 = i1 - i0;
                    block = 4; continue;
                case 3:
                    i1 = ((api.android.view.View) o0).getHeight();
                    i2 = ((api.android.view.View) o0).getPaddingTop();
                    i1 = i1 - i2;
                    i0 = ((api.android.view.View) o0).getPaddingBottom();
                    block = 2; continue;
                case 4:
                    return i1;
            }
        }
    }

    /** getScrollState()I */
    public static int getScrollState(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = ((api.androidx.viewpager2.widget.ViewPager2) self).mScrollEventAdapter;
        i0 = ((api.androidx.viewpager2.widget.ScrollEventAdapter) o0).getScrollState();
        return i0;
    }

    /** invalidateItemDecorations()V */
    public static void invalidateItemDecorations(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.viewpager2.widget.ViewPager2) self).mRecyclerView;
        ((api.androidx.recyclerview.widget.RecyclerView) o0).invalidateItemDecorations();
        return;
    }

    /** isFakeDragging()Z */
    public static int isFakeDragging(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = ((api.androidx.viewpager2.widget.ViewPager2) self).mFakeDragger;
        i0 = ((api.androidx.viewpager2.widget.FakeDrag) o0).isFakeDragging();
        return i0;
    }

    /** isRtl()Z */
    public static int isRtl(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.viewpager2.widget.ViewPager2) self).mLayoutManager;
                    i0 = ((api.androidx.recyclerview.widget.RecyclerView$LayoutManager) o0).getLayoutDirection();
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

    /** isUserInputEnabled()Z */
    public static int isUserInputEnabled(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.androidx.viewpager2.widget.ViewPager2) self).mUserInputEnabled;
        return i0;
    }

    /** onInitializeAccessibilityNodeInfo(Landroid/view/accessibility/AccessibilityNodeInfo;)V */
    public static void onInitializeAccessibilityNodeInfo(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        ((api.android.view.View) self).$parent$onInitializeAccessibilityNodeInfo(arg1);
        o0 = ((api.androidx.viewpager2.widget.ViewPager2) self).mAccessibilityProvider;
        ((api.androidx.viewpager2.widget.ViewPager2$AccessibilityProvider) o0).onInitializeAccessibilityNodeInfo(arg1);
        return;
    }

    /** onLayout(ZIIII)V */
    public static void onLayout(Object self, int arg1, int arg2, int arg3, int arg4, int arg5) throws Throwable {
        Object o0 = null, o1 = null, oA1 = null, oA2 = null, oA3 = null;
        int i0 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    oA1 = ((api.androidx.viewpager2.widget.ViewPager2) self).mRecyclerView;
                    arg1 = ((api.android.view.View) oA1).getMeasuredWidth();
                    o0 = ((api.androidx.viewpager2.widget.ViewPager2) self).mRecyclerView;
                    i0 = ((api.android.view.View) o0).getMeasuredHeight();
                    o1 = ((api.androidx.viewpager2.widget.ViewPager2) self).mTmpContainerRect;
                    i2 = ((api.android.view.View) self).getPaddingLeft();
                    ((api.android.graphics.Rect) o1).left = i2;
                    o1 = ((api.androidx.viewpager2.widget.ViewPager2) self).mTmpContainerRect;
                    arg4 = arg4 - arg2;
                    arg2 = ((api.android.view.View) self).getPaddingRight();
                    arg4 = arg4 - arg2;
                    ((api.android.graphics.Rect) o1).right = arg4;
                    oA2 = ((api.androidx.viewpager2.widget.ViewPager2) self).mTmpContainerRect;
                    arg4 = ((api.android.view.View) self).getPaddingTop();
                    ((api.android.graphics.Rect) oA2).top = arg4;
                    oA2 = ((api.androidx.viewpager2.widget.ViewPager2) self).mTmpContainerRect;
                    arg5 = arg5 - arg3;
                    arg3 = ((api.android.view.View) self).getPaddingBottom();
                    arg5 = arg5 - arg3;
                    ((api.android.graphics.Rect) oA2).bottom = arg5;
                    oA2 = ((api.androidx.viewpager2.widget.ViewPager2) self).mTmpContainerRect;
                    oA3 = ((api.androidx.viewpager2.widget.ViewPager2) self).mTmpChildRect;
                    arg4 = 0x800033;
                    api.android.view.Gravity.apply(arg4, arg1, i0, oA2, oA3);
                    oA1 = ((api.androidx.viewpager2.widget.ViewPager2) self).mRecyclerView;
                    oA2 = ((api.androidx.viewpager2.widget.ViewPager2) self).mTmpChildRect;
                    arg3 = ((api.android.graphics.Rect) oA2).left;
                    arg4 = ((api.android.graphics.Rect) oA2).top;
                    arg5 = ((api.android.graphics.Rect) oA2).right;
                    arg2 = ((api.android.graphics.Rect) oA2).bottom;
                    ((api.android.view.View) oA1).layout(arg3, arg4, arg5, arg2);
                    arg1 = ((api.androidx.viewpager2.widget.ViewPager2) self).mCurrentItemDirty;
                    if (arg1 == 0) { block = 2; continue; }
                case 1:
                    ((api.androidx.viewpager2.widget.ViewPager2) self).updateCurrentItem();
                case 2:
                    return;
            }
        }
    }

    /** onMeasure(II)V */
    public static void onMeasure(Object self, int arg1, int arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0;
        o0 = ((api.androidx.viewpager2.widget.ViewPager2) self).mRecyclerView;
        ((api.android.view.ViewGroup) self).measureChild(o0, arg1, arg2);
        o0 = ((api.androidx.viewpager2.widget.ViewPager2) self).mRecyclerView;
        i0 = ((api.android.view.View) o0).getMeasuredWidth();
        o1 = ((api.androidx.viewpager2.widget.ViewPager2) self).mRecyclerView;
        i1 = ((api.android.view.View) o1).getMeasuredHeight();
        o2 = ((api.androidx.viewpager2.widget.ViewPager2) self).mRecyclerView;
        i2 = ((api.android.view.View) o2).getMeasuredState();
        i3 = ((api.android.view.View) self).getPaddingLeft();
        i4 = ((api.android.view.View) self).getPaddingRight();
        i3 = i3 + i4;
        i0 = i0 + i3;
        i3 = ((api.android.view.View) self).getPaddingTop();
        i4 = ((api.android.view.View) self).getPaddingBottom();
        i3 = i3 + i4;
        i1 = i1 + i3;
        i3 = ((api.android.view.View) self).getSuggestedMinimumWidth();
        i0 = api.java.lang.Math.max(i0, i3);
        i3 = ((api.android.view.View) self).getSuggestedMinimumHeight();
        i1 = api.java.lang.Math.max(i1, i3);
        arg1 = api.android.view.View.resolveSizeAndState(i0, arg1, i2);
        i0 = i2 << 16;
        arg2 = api.android.view.View.resolveSizeAndState(i1, arg2, i0);
        ((api.android.view.View) self).setMeasuredDimension(arg1, arg2);
        return;
    }

    /** onRestoreInstanceState(Landroid/os/Parcelable;)V */
    public static void onRestoreInstanceState(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = (arg1 instanceof api.androidx.viewpager2.widget.ViewPager2$SavedState ? 1 : 0);
                    if (i0 != 0) { block = 2; continue; }
                case 1:
                    ((api.android.view.View) self).$parent$onRestoreInstanceState(arg1);
                    return;
                case 2:
                    arg1 = bridge.Runtime.cast(arg1, api.androidx.viewpager2.widget.ViewPager2$SavedState.class);
                    o0 = ((api.android.view.AbsSavedState) arg1).getSuperState();
                    ((api.android.view.View) self).$parent$onRestoreInstanceState(o0);
                    i0 = ((api.androidx.viewpager2.widget.ViewPager2$SavedState) arg1).mCurrentItem;
                    ((api.androidx.viewpager2.widget.ViewPager2) self).mPendingCurrentItem = i0;
                    arg1 = ((api.androidx.viewpager2.widget.ViewPager2$SavedState) arg1).mAdapterState;
                    ((api.androidx.viewpager2.widget.ViewPager2) self).mPendingAdapterState = arg1;
                    return;
            }
        }
    }

    /** onSaveInstanceState()Landroid/os/Parcelable; */
    public static Object onSaveInstanceState(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.android.view.View) self).$parent$onSaveInstanceState();
                    o1 = api.androidx.viewpager2.widget.ViewPager2$SavedState.$allocate();
                    ((api.androidx.viewpager2.widget.ViewPager2$SavedState) o1).$init(o0);
                    o0 = ((api.androidx.viewpager2.widget.ViewPager2) self).mRecyclerView;
                    i0 = ((api.android.view.View) o0).getId();
                    ((api.androidx.viewpager2.widget.ViewPager2$SavedState) o1).mRecyclerViewId = i0;
                    i0 = ((api.androidx.viewpager2.widget.ViewPager2) self).mPendingCurrentItem;
                    i2 = -1;
                    if (i0 != i2) { block = 2; continue; }
                case 1:
                    i0 = ((api.androidx.viewpager2.widget.ViewPager2) self).mCurrentItem;
                case 2:
                    ((api.androidx.viewpager2.widget.ViewPager2$SavedState) o1).mCurrentItem = i0;
                    o0 = ((api.androidx.viewpager2.widget.ViewPager2) self).mPendingAdapterState;
                    if (o0 == null) { block = 4; continue; }
                case 3:
                    ((api.androidx.viewpager2.widget.ViewPager2$SavedState) o1).mAdapterState = o0;
                    block = 6; continue;
                case 4:
                    o0 = ((api.androidx.viewpager2.widget.ViewPager2) self).mRecyclerView;
                    o0 = ((api.androidx.recyclerview.widget.RecyclerView) o0).getAdapter();
                    i2 = (o0 instanceof api.androidx.viewpager2.adapter.StatefulAdapter ? 1 : 0);
                    if (i2 == 0) { block = 6; continue; }
                case 5:
                    o0 = bridge.Runtime.cast(o0, api.androidx.viewpager2.adapter.StatefulAdapter.class);
                    o0 = ((api.androidx.viewpager2.adapter.StatefulAdapter) o0).saveState();
                    ((api.androidx.viewpager2.widget.ViewPager2$SavedState) o1).mAdapterState = o0;
                case 6:
                    return o1;
            }
        }
    }

    /** onViewAdded(Landroid/view/View;)V */
    public static void onViewAdded(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        arg1 = api.java.lang.IllegalStateException.$allocate();
        o0 = api.java.lang.StringBuilder.$allocate();
        ((api.java.lang.StringBuilder) o0).$init();
        o1 = api.androidx.viewpager2.widget.ViewPager2.class;
        o1 = ((api.java.lang.Class) o1).getSimpleName();
        ((api.java.lang.StringBuilder) o0).append(o1);
        o1 = " does not support direct child views";
        ((api.java.lang.StringBuilder) o0).append(o1);
        o0 = ((api.java.lang.StringBuilder) o0).$toString();
        ((api.java.lang.IllegalStateException) arg1).$init(o0);
        throw (Throwable) arg1;
    }

    /** performAccessibilityAction(ILandroid/os/Bundle;)Z */
    public static int performAccessibilityAction(Object self, int arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.viewpager2.widget.ViewPager2) self).mAccessibilityProvider;
                    i0 = ((api.androidx.viewpager2.widget.ViewPager2$AccessibilityProvider) o0).handlesPerformAccessibilityAction(arg1, arg2);
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    o0 = ((api.androidx.viewpager2.widget.ViewPager2) self).mAccessibilityProvider;
                    arg1 = ((api.androidx.viewpager2.widget.ViewPager2$AccessibilityProvider) o0).onPerformAccessibilityAction(arg1, arg2);
                    return arg1;
                case 2:
                    arg1 = ((api.android.view.View) self).$parent$performAccessibilityAction(arg1, arg2);
                    return arg1;
            }
        }
    }

    /** registerOnPageChangeCallback(Landroidx/viewpager2/widget/ViewPager2$OnPageChangeCallback;)V */
    public static void registerOnPageChangeCallback(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.viewpager2.widget.ViewPager2) self).mExternalPageChangeCallbacks;
        ((api.androidx.viewpager2.widget.CompositeOnPageChangeCallback) o0).addOnPageChangeCallback(arg1);
        return;
    }

    /** removeItemDecoration(Landroidx/recyclerview/widget/RecyclerView$ItemDecoration;)V */
    public static void removeItemDecoration(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.viewpager2.widget.ViewPager2) self).mRecyclerView;
        ((api.androidx.recyclerview.widget.RecyclerView) o0).removeItemDecoration(arg1);
        return;
    }

    /** removeItemDecorationAt(I)V */
    public static void removeItemDecorationAt(Object self, int arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.viewpager2.widget.ViewPager2) self).mRecyclerView;
        ((api.androidx.recyclerview.widget.RecyclerView) o0).removeItemDecorationAt(arg1);
        return;
    }

    /** requestTransform()V */
    public static void requestTransform(Object self) throws Throwable {
        Object o0 = null, o3 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        long l0 = 0L, l3 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.viewpager2.widget.ViewPager2) self).mPageTransformerAdapter;
                    o0 = ((api.androidx.viewpager2.widget.PageTransformerAdapter) o0).getPageTransformer();
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    o0 = ((api.androidx.viewpager2.widget.ViewPager2) self).mScrollEventAdapter;
                    l0 = Double.doubleToRawLongBits(((api.androidx.viewpager2.widget.ScrollEventAdapter) o0).getRelativeScrollPosition());
                    i2 = (int) Double.longBitsToDouble(l0);
                    l3 = Double.doubleToRawLongBits((double) i2);
                    l0 = Double.doubleToRawLongBits(Double.longBitsToDouble(l0) - Double.longBitsToDouble(l3));
                    i0 = Float.floatToRawIntBits((float) Double.longBitsToDouble(l0));
                    i1 = ((api.androidx.viewpager2.widget.ViewPager2) self).getPageSize();
                    i1 = Float.floatToRawIntBits((float) i1);
                    i1 = Float.floatToRawIntBits(Float.intBitsToFloat(i1) * Float.intBitsToFloat(i0));
                    i1 = api.java.lang.Math.round(Float.intBitsToFloat(i1));
                    o3 = ((api.androidx.viewpager2.widget.ViewPager2) self).mPageTransformerAdapter;
                    ((api.androidx.viewpager2.widget.PageTransformerAdapter) o3).onPageScrolled(i2, Float.intBitsToFloat(i0), i1);
                    return;
            }
        }
    }

    /** setAdapter(Landroidx/recyclerview/widget/RecyclerView$Adapter;)V */
    public static void setAdapter(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0;
        o0 = ((api.androidx.viewpager2.widget.ViewPager2) self).mRecyclerView;
        o0 = ((api.androidx.recyclerview.widget.RecyclerView) o0).getAdapter();
        o1 = ((api.androidx.viewpager2.widget.ViewPager2) self).mAccessibilityProvider;
        ((api.androidx.viewpager2.widget.ViewPager2$AccessibilityProvider) o1).onDetachAdapter(o0);
        ((api.androidx.viewpager2.widget.ViewPager2) self).unregisterCurrentItemDataSetTracker(o0);
        o0 = ((api.androidx.viewpager2.widget.ViewPager2) self).mRecyclerView;
        ((api.androidx.recyclerview.widget.RecyclerView) o0).setAdapter(arg1);
        i0 = 0;
        o0 = null;
        ((api.androidx.viewpager2.widget.ViewPager2) self).mCurrentItem = i0;
        ((api.androidx.viewpager2.widget.ViewPager2) self).restorePendingState();
        o0 = ((api.androidx.viewpager2.widget.ViewPager2) self).mAccessibilityProvider;
        ((api.androidx.viewpager2.widget.ViewPager2$AccessibilityProvider) o0).onAttachAdapter(arg1);
        ((api.androidx.viewpager2.widget.ViewPager2) self).registerCurrentItemDataSetTracker(arg1);
        return;
    }

    /** setCurrentItem(I)V */
    public static void setCurrentItem(Object self, int arg1) throws Throwable {
        int i0 = 0;
        i0 = 1;
        ((api.androidx.viewpager2.widget.ViewPager2) self).setCurrentItem(arg1, i0);
        return;
    }

    /** setCurrentItem(IZ)V */
    public static void setCurrentItem$2(Object self, int arg1, int arg2) throws Throwable {
        Object oA1 = null, oA2 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.androidx.viewpager2.widget.ViewPager2) self).isFakeDragging();
                    if (i0 != 0) { block = 2; continue; }
                case 1:
                    ((api.androidx.viewpager2.widget.ViewPager2) self).setCurrentItemInternal(arg1, arg2);
                    return;
                case 2:
                    oA1 = api.java.lang.IllegalStateException.$allocate();
                    oA2 = "Cannot change current item when ViewPager2 is fake dragging";
                    ((api.java.lang.IllegalStateException) oA1).$init(oA2);
                    throw (Throwable) oA1;
            }
        }
    }

    /** setCurrentItemInternal(IZ)V */
    public static void setCurrentItemInternal(Object self, int arg1, int arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, oA2 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        long l0 = 0L, l2 = 0L, l4 = 0L, l6 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.viewpager2.widget.ViewPager2) self).getAdapter();
                    i1 = 0;
                    o1 = null;
                    if (o0 != null) { block = 4; continue; }
                case 1:
                    arg2 = ((api.androidx.viewpager2.widget.ViewPager2) self).mPendingCurrentItem;
                    i0 = -1;
                    if (arg2 == i0) { block = 3; continue; }
                case 2:
                    arg1 = api.java.lang.Math.max(arg1, i1);
                    ((api.androidx.viewpager2.widget.ViewPager2) self).mPendingCurrentItem = arg1;
                case 3:
                    return;
                case 4:
                    i2 = ((api.androidx.recyclerview.widget.RecyclerView$Adapter) o0).getItemCount();
                    if (i2 > 0) { block = 6; continue; }
                case 5:
                    return;
                case 6:
                    arg1 = api.java.lang.Math.max(arg1, i1);
                    i0 = ((api.androidx.recyclerview.widget.RecyclerView$Adapter) o0).getItemCount();
                    i0 = i0 + -1;
                    arg1 = api.java.lang.Math.min(arg1, i0);
                    i0 = ((api.androidx.viewpager2.widget.ViewPager2) self).mCurrentItem;
                    if (arg1 != i0) { block = 9; continue; }
                case 7:
                    o0 = ((api.androidx.viewpager2.widget.ViewPager2) self).mScrollEventAdapter;
                    i0 = ((api.androidx.viewpager2.widget.ScrollEventAdapter) o0).isIdle();
                    if (i0 == 0) { block = 9; continue; }
                case 8:
                    return;
                case 9:
                    i0 = ((api.androidx.viewpager2.widget.ViewPager2) self).mCurrentItem;
                    if (arg1 != i0) { block = 12; continue; }
                case 10:
                    if (arg2 == 0) { block = 12; continue; }
                case 11:
                    return;
                case 12:
                    l0 = Double.doubleToRawLongBits((double) i0);
                    ((api.androidx.viewpager2.widget.ViewPager2) self).mCurrentItem = arg1;
                    o2 = ((api.androidx.viewpager2.widget.ViewPager2) self).mAccessibilityProvider;
                    ((api.androidx.viewpager2.widget.ViewPager2$AccessibilityProvider) o2).onSetNewCurrentItem();
                    o2 = ((api.androidx.viewpager2.widget.ViewPager2) self).mScrollEventAdapter;
                    i2 = ((api.androidx.viewpager2.widget.ScrollEventAdapter) o2).isIdle();
                    if (i2 != 0) { block = 14; continue; }
                case 13:
                    o0 = ((api.androidx.viewpager2.widget.ViewPager2) self).mScrollEventAdapter;
                    l0 = Double.doubleToRawLongBits(((api.androidx.viewpager2.widget.ScrollEventAdapter) o0).getRelativeScrollPosition());
                case 14:
                    o2 = ((api.androidx.viewpager2.widget.ViewPager2) self).mScrollEventAdapter;
                    ((api.androidx.viewpager2.widget.ScrollEventAdapter) o2).notifyProgrammaticScroll(arg1, arg2);
                    if (arg2 != 0) { block = 16; continue; }
                case 15:
                    oA2 = ((api.androidx.viewpager2.widget.ViewPager2) self).mRecyclerView;
                    ((api.androidx.recyclerview.widget.RecyclerView) oA2).scrollToPosition(arg1);
                    return;
                case 16:
                    l2 = Double.doubleToRawLongBits((double) arg1);
                    l4 = Double.doubleToRawLongBits(Double.longBitsToDouble(l2) - Double.longBitsToDouble(l0));
                    l4 = Double.doubleToRawLongBits(api.java.lang.Math.abs(Double.longBitsToDouble(l4)));
                    l6 = 4613937818241073152L;
                    arg2 = bridge.Runtime.cmpl(Double.longBitsToDouble(l4), Double.longBitsToDouble(l6));
                    if (arg2 <= 0) { block = 21; continue; }
                case 17:
                    oA2 = ((api.androidx.viewpager2.widget.ViewPager2) self).mRecyclerView;
                    i0 = bridge.Runtime.cmpl(Double.longBitsToDouble(l2), Double.longBitsToDouble(l0));
                    if (i0 <= 0) { block = 19; continue; }
                case 18:
                    i0 = arg1 + -3;
                    block = 20; continue;
                case 19:
                    i0 = arg1 + 3;
                case 20:
                    ((api.androidx.recyclerview.widget.RecyclerView) oA2).scrollToPosition(i0);
                    oA2 = ((api.androidx.viewpager2.widget.ViewPager2) self).mRecyclerView;
                    o0 = api.androidx.viewpager2.widget.ViewPager2$SmoothScrollToPosition.$allocate();
                    ((api.androidx.viewpager2.widget.ViewPager2$SmoothScrollToPosition) o0).$init(arg1, oA2);
                    ((api.android.view.View) oA2).post(o0);
                    block = 22; continue;
                case 21:
                    oA2 = ((api.androidx.viewpager2.widget.ViewPager2) self).mRecyclerView;
                    ((api.androidx.recyclerview.widget.RecyclerView) oA2).smoothScrollToPosition(arg1);
                case 22:
                    return;
            }
        }
    }

    /** setLayoutDirection(I)V */
    public static void setLayoutDirection(Object self, int arg1) throws Throwable {
        Object oA1 = null;
        ((api.android.view.View) self).$parent$setLayoutDirection(arg1);
        oA1 = ((api.androidx.viewpager2.widget.ViewPager2) self).mAccessibilityProvider;
        ((api.androidx.viewpager2.widget.ViewPager2$AccessibilityProvider) oA1).onSetLayoutDirection();
        return;
    }

    /** setOffscreenPageLimit(I)V */
    public static void setOffscreenPageLimit(Object self, int arg1) throws Throwable {
        Object o0 = null, oA1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 1;
                    if (arg1 >= i0) { block = 4; continue; }
                case 1:
                    i0 = -1;
                    if (arg1 != i0) { block = 3; continue; }
                case 2:
                    block = 4; continue;
                case 3:
                    oA1 = api.java.lang.IllegalArgumentException.$allocate();
                    o0 = "Offscreen page limit must be OFFSCREEN_PAGE_LIMIT_DEFAULT or a number > 0";
                    ((api.java.lang.IllegalArgumentException) oA1).$init(o0);
                    throw (Throwable) oA1;
                case 4:
                    ((api.androidx.viewpager2.widget.ViewPager2) self).mOffscreenPageLimit = arg1;
                    oA1 = ((api.androidx.viewpager2.widget.ViewPager2) self).mRecyclerView;
                    ((api.androidx.recyclerview.widget.RecyclerView) oA1).requestLayout();
                    return;
            }
        }
    }

    /** setOrientation(I)V */
    public static void setOrientation$2(Object self, int arg1) throws Throwable {
        Object o0 = null, oA1 = null;
        o0 = ((api.androidx.viewpager2.widget.ViewPager2) self).mLayoutManager;
        ((api.androidx.recyclerview.widget.LinearLayoutManager) o0).setOrientation(arg1);
        oA1 = ((api.androidx.viewpager2.widget.ViewPager2) self).mAccessibilityProvider;
        ((api.androidx.viewpager2.widget.ViewPager2$AccessibilityProvider) oA1).onSetOrientation();
        return;
    }

    /** setPageTransformer(Landroidx/viewpager2/widget/ViewPager2$PageTransformer;)V */
    public static void setPageTransformer(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 0;
                    o0 = null;
                    if (arg1 == null) { block = 4; continue; }
                case 1:
                    i1 = ((api.androidx.viewpager2.widget.ViewPager2) self).mSavedItemAnimatorPresent;
                    if (i1 != 0) { block = 3; continue; }
                case 2:
                    o1 = ((api.androidx.viewpager2.widget.ViewPager2) self).mRecyclerView;
                    o1 = ((api.androidx.recyclerview.widget.RecyclerView) o1).getItemAnimator();
                    ((api.androidx.viewpager2.widget.ViewPager2) self).mSavedItemAnimator = o1;
                    i1 = 1;
                    ((api.androidx.viewpager2.widget.ViewPager2) self).mSavedItemAnimatorPresent = i1;
                case 3:
                    o1 = ((api.androidx.viewpager2.widget.ViewPager2) self).mRecyclerView;
                    ((api.androidx.recyclerview.widget.RecyclerView) o1).setItemAnimator(o0);
                    block = 6; continue;
                case 4:
                    i1 = ((api.androidx.viewpager2.widget.ViewPager2) self).mSavedItemAnimatorPresent;
                    if (i1 == 0) { block = 6; continue; }
                case 5:
                    o1 = ((api.androidx.viewpager2.widget.ViewPager2) self).mRecyclerView;
                    o2 = ((api.androidx.viewpager2.widget.ViewPager2) self).mSavedItemAnimator;
                    ((api.androidx.recyclerview.widget.RecyclerView) o1).setItemAnimator(o2);
                    ((api.androidx.viewpager2.widget.ViewPager2) self).mSavedItemAnimator = o0;
                    i0 = 0;
                    o0 = null;
                    ((api.androidx.viewpager2.widget.ViewPager2) self).mSavedItemAnimatorPresent = i0;
                case 6:
                    o0 = ((api.androidx.viewpager2.widget.ViewPager2) self).mPageTransformerAdapter;
                    o0 = ((api.androidx.viewpager2.widget.PageTransformerAdapter) o0).getPageTransformer();
                    if (arg1 != o0) { block = 8; continue; }
                case 7:
                    return;
                case 8:
                    o0 = ((api.androidx.viewpager2.widget.ViewPager2) self).mPageTransformerAdapter;
                    ((api.androidx.viewpager2.widget.PageTransformerAdapter) o0).setPageTransformer(arg1);
                    ((api.androidx.viewpager2.widget.ViewPager2) self).requestTransform();
                    return;
            }
        }
    }

    /** setUserInputEnabled(Z)V */
    public static void setUserInputEnabled(Object self, int arg1) throws Throwable {
        Object oA1 = null;
        ((api.androidx.viewpager2.widget.ViewPager2) self).mUserInputEnabled = arg1;
        oA1 = ((api.androidx.viewpager2.widget.ViewPager2) self).mAccessibilityProvider;
        ((api.androidx.viewpager2.widget.ViewPager2$AccessibilityProvider) oA1).onSetUserInputEnabled();
        return;
    }

    /** snapToPage()V */
    public static void snapToPage(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.viewpager2.widget.ViewPager2) self).mPagerSnapHelper;
                    o1 = ((api.androidx.viewpager2.widget.ViewPager2) self).mLayoutManager;
                    o0 = ((api.androidx.recyclerview.widget.PagerSnapHelper) o0).findSnapView(o1);
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    o1 = ((api.androidx.viewpager2.widget.ViewPager2) self).mPagerSnapHelper;
                    o2 = ((api.androidx.viewpager2.widget.ViewPager2) self).mLayoutManager;
                    o0 = ((api.androidx.recyclerview.widget.PagerSnapHelper) o1).calculateDistanceToFinalSnap(o2, o0);
                    i1 = 0;
                    o1 = null;
                    i1 = ((int[]) o0)[i1];
                    i2 = 1;
                    if (i1 != 0) { block = 4; continue; }
                case 3:
                    i3 = ((int[]) o0)[i2];
                    if (i3 == 0) { block = 5; continue; }
                case 4:
                    o3 = ((api.androidx.viewpager2.widget.ViewPager2) self).mRecyclerView;
                    i0 = ((int[]) o0)[i2];
                    ((api.androidx.recyclerview.widget.RecyclerView) o3).smoothScrollBy(i1, i0);
                case 5:
                    return;
            }
        }
    }

    /** unregisterOnPageChangeCallback(Landroidx/viewpager2/widget/ViewPager2$OnPageChangeCallback;)V */
    public static void unregisterOnPageChangeCallback(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.viewpager2.widget.ViewPager2) self).mExternalPageChangeCallbacks;
        ((api.androidx.viewpager2.widget.CompositeOnPageChangeCallback) o0).removeOnPageChangeCallback(arg1);
        return;
    }

    /** updateCurrentItem()V */
    public static void updateCurrentItem(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.viewpager2.widget.ViewPager2) self).mPagerSnapHelper;
                    if (o0 == null) { block = 7; continue; }
                case 1:
                    o1 = ((api.androidx.viewpager2.widget.ViewPager2) self).mLayoutManager;
                    o0 = ((api.androidx.recyclerview.widget.PagerSnapHelper) o0).findSnapView(o1);
                    if (o0 != null) { block = 3; continue; }
                case 2:
                    return;
                case 3:
                    o1 = ((api.androidx.viewpager2.widget.ViewPager2) self).mLayoutManager;
                    i0 = ((api.androidx.recyclerview.widget.RecyclerView$LayoutManager) o1).getPosition(o0);
                    i1 = ((api.androidx.viewpager2.widget.ViewPager2) self).mCurrentItem;
                    if (i0 == i1) { block = 6; continue; }
                case 4:
                    i1 = ((api.androidx.viewpager2.widget.ViewPager2) self).getScrollState();
                    if (i1 != 0) { block = 6; continue; }
                case 5:
                    o1 = ((api.androidx.viewpager2.widget.ViewPager2) self).mPageChangeEventDispatcher;
                    ((api.androidx.viewpager2.widget.CompositeOnPageChangeCallback) o1).onPageSelected(i0);
                case 6:
                    i0 = 0;
                    o0 = null;
                    ((api.androidx.viewpager2.widget.ViewPager2) self).mCurrentItemDirty = i0;
                    return;
                case 7:
                    o0 = api.java.lang.IllegalStateException.$allocate();
                    o1 = "Design assumption violated.";
                    ((api.java.lang.IllegalStateException) o0).$init(o1);
                    throw (Throwable) o0;
            }
        }
    }
}
