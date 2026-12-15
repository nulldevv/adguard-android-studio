package lowered.androidx.recyclerview.widget;

/** RecyclerView.java (androidx.recyclerview.widget.RecyclerView) */
public final class RecyclerView {
    public static final boolean ALLOW_SIZE_IN_UNSPECIFIED_SPEC = false;
    public static final boolean ALLOW_THREAD_GAP_WORK = false;
    public static final boolean DEBUG = false;
    public static final int DEFAULT_ORIENTATION = 1;
    public static final boolean DISPATCH_TEMP_DETACH = false;
    public static final boolean FORCE_ABS_FOCUS_SEARCH_DIRECTION = false;
    public static final boolean FORCE_INVALIDATE_DISPLAY_LIST = false;
    public static final long FOREVER_NS = 9223372036854775807L;
    public static final int HORIZONTAL = 0;
    public static final boolean IGNORE_DETACHED_FOCUSED_CHILD = false;
    public static final int INVALID_POINTER = -1;
    public static final int INVALID_TYPE = -1;
    /** [Ljava/lang/Class; */
    public static Object[] LAYOUT_MANAGER_CONSTRUCTOR_SIGNATURE;
    public static final int MAX_SCROLL_DURATION = 2000;
    /** [I */
    public static int[] NESTED_SCROLLING_ATTRS;
    public static final long NO_ID = -1L;
    public static final int NO_POSITION = -1;
    public static final boolean POST_UPDATES_ON_ANIMATION = false;
    public static final int SCROLL_STATE_DRAGGING = 1;
    public static final int SCROLL_STATE_IDLE = 0;
    public static final int SCROLL_STATE_SETTLING = 2;
    public static final String TAG = "RecyclerView";
    public static final int TOUCH_SLOP_DEFAULT = 0;
    public static final int TOUCH_SLOP_PAGING = 1;
    public static final String TRACE_BIND_VIEW_TAG = "RV OnBindView";
    public static final String TRACE_CREATE_VIEW_TAG = "RV CreateView";
    public static final String TRACE_HANDLE_ADAPTER_UPDATES_TAG = "RV PartialInvalidate";
    public static final String TRACE_NESTED_PREFETCH_TAG = "RV Nested Prefetch";
    public static final String TRACE_ON_DATA_SET_CHANGE_LAYOUT_TAG = "RV FullInvalidate";
    public static final String TRACE_ON_LAYOUT_TAG = "RV OnLayout";
    public static final String TRACE_PREFETCH_TAG = "RV Prefetch";
    public static final String TRACE_SCROLL_TAG = "RV Scroll";
    public static final int UNDEFINED_DURATION = -2147483648;
    public static final boolean VERBOSE_TRACING = false;
    public static final int VERTICAL = 1;
    /** Landroid/view/animation/Interpolator; */
    public static Object sQuinticInterpolator;
    /** Landroidx/recyclerview/widget/RecyclerViewAccessibilityDelegate; */
    public Object mAccessibilityDelegate;
    /** Landroid/view/accessibility/AccessibilityManager; */
    public Object mAccessibilityManager;
    /** Landroidx/recyclerview/widget/RecyclerView$Adapter; */
    public Object mAdapter;
    /** Landroidx/recyclerview/widget/AdapterHelper; */
    public Object mAdapterHelper;
    public boolean mAdapterUpdateDuringMeasure;
    /** Landroid/widget/EdgeEffect; */
    public Object mBottomGlow;
    /** Landroidx/recyclerview/widget/RecyclerView$ChildDrawingOrderCallback; */
    public Object mChildDrawingOrderCallback;
    /** Landroidx/recyclerview/widget/ChildHelper; */
    public Object mChildHelper;
    public boolean mClipToPadding;
    public boolean mDataSetHasChangedAfterLayout;
    public boolean mDispatchItemsChangedEvent;
    public int mDispatchScrollCounter;
    public int mEatenAccessibilityChangeFlags;
    /** Landroidx/recyclerview/widget/RecyclerView$EdgeEffectFactory; */
    public Object mEdgeEffectFactory;
    public boolean mEnableFastScroller;
    public boolean mFirstLayoutComplete;
    /** Landroidx/recyclerview/widget/GapWorker; */
    public Object mGapWorker;
    public boolean mHasFixedSize;
    public boolean mIgnoreMotionEventTillDown;
    public int mInitialTouchX;
    public int mInitialTouchY;
    public int mInterceptRequestLayoutDepth;
    /** Landroidx/recyclerview/widget/RecyclerView$OnItemTouchListener; */
    public Object mInterceptingOnItemTouchListener;
    public boolean mIsAttached;
    /** Landroidx/recyclerview/widget/RecyclerView$ItemAnimator; */
    public Object mItemAnimator;
    /** Landroidx/recyclerview/widget/RecyclerView$ItemAnimator$ItemAnimatorListener; */
    public Object mItemAnimatorListener;
    /** Ljava/lang/Runnable; */
    public Object mItemAnimatorRunner;
    /** Ljava/util/ArrayList; */
    public Object mItemDecorations;
    public boolean mItemsAddedOrRemoved;
    public boolean mItemsChanged;
    public int mLastTouchX;
    public int mLastTouchY;
    /** Landroidx/recyclerview/widget/RecyclerView$LayoutManager; */
    public Object mLayout;
    public int mLayoutOrScrollCounter;
    public boolean mLayoutSuppressed;
    public boolean mLayoutWasDefered;
    /** Landroid/widget/EdgeEffect; */
    public Object mLeftGlow;
    public int mMaxFlingVelocity;
    public int mMinFlingVelocity;
    /** [I */
    public int[] mMinMaxLayoutPositions;
    /** [I */
    public int[] mNestedOffsets;
    /** Landroidx/recyclerview/widget/RecyclerView$RecyclerViewDataObserver; */
    public Object mObserver;
    /** Ljava/util/List; */
    public Object mOnChildAttachStateListeners;
    /** Landroidx/recyclerview/widget/RecyclerView$OnFlingListener; */
    public Object mOnFlingListener;
    /** Ljava/util/ArrayList; */
    public Object mOnItemTouchListeners;
    /** Ljava/util/List; */
    public Object mPendingAccessibilityImportanceChange;
    /** Landroidx/recyclerview/widget/RecyclerView$SavedState; */
    public Object mPendingSavedState;
    public boolean mPostedAnimatorRunner;
    /** Landroidx/recyclerview/widget/GapWorker$LayoutPrefetchRegistryImpl; */
    public Object mPrefetchRegistry;
    public boolean mPreserveFocusAfterLayout;
    /** Landroidx/recyclerview/widget/RecyclerView$Recycler; */
    public Object mRecycler;
    /** Landroidx/recyclerview/widget/RecyclerView$RecyclerListener; */
    public Object mRecyclerListener;
    /** [I */
    public int[] mReusableIntPair;
    /** Landroid/widget/EdgeEffect; */
    public Object mRightGlow;
    public float mScaledHorizontalScrollFactor;
    public float mScaledVerticalScrollFactor;
    /** Landroidx/recyclerview/widget/RecyclerView$OnScrollListener; */
    public Object mScrollListener;
    /** Ljava/util/List; */
    public Object mScrollListeners;
    /** [I */
    public int[] mScrollOffset;
    public int mScrollPointerId;
    public int mScrollState;
    /** Landroidx/core/view/NestedScrollingChildHelper; */
    public Object mScrollingChildHelper;
    /** Landroidx/recyclerview/widget/RecyclerView$State; */
    public Object mState;
    /** Landroid/graphics/Rect; */
    public Object mTempRect;
    /** Landroid/graphics/Rect; */
    public Object mTempRect2;
    /** Landroid/graphics/RectF; */
    public Object mTempRectF;
    /** Landroid/widget/EdgeEffect; */
    public Object mTopGlow;
    public int mTouchSlop;
    /** Ljava/lang/Runnable; */
    public Object mUpdateChildViewsRunnable;
    /** Landroid/view/VelocityTracker; */
    public Object mVelocityTracker;
    /** Landroidx/recyclerview/widget/RecyclerView$ViewFlinger; */
    public Object mViewFlinger;
    /** Landroidx/recyclerview/widget/ViewInfoStore$ProcessCallback; */
    public Object mViewInfoProcessCallback;
    /** Landroidx/recyclerview/widget/ViewInfoStore; */
    public Object mViewInfoStore;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0;
        i0 = 0x1010436;
        o0 = new int[] {i0};
        api.androidx.recyclerview.widget.RecyclerView.NESTED_SCROLLING_ATTRS = o0;
        i0 = 0;
        o0 = null;
        api.androidx.recyclerview.widget.RecyclerView.FORCE_INVALIDATE_DISPLAY_LIST = i0;
        i1 = 1;
        api.androidx.recyclerview.widget.RecyclerView.ALLOW_SIZE_IN_UNSPECIFIED_SPEC = i1;
        api.androidx.recyclerview.widget.RecyclerView.POST_UPDATES_ON_ANIMATION = i1;
        api.androidx.recyclerview.widget.RecyclerView.ALLOW_THREAD_GAP_WORK = i1;
        api.androidx.recyclerview.widget.RecyclerView.FORCE_ABS_FOCUS_SEARCH_DIRECTION = i0;
        api.androidx.recyclerview.widget.RecyclerView.IGNORE_DETACHED_FOCUSED_CHILD = i0;
        o0 = api.android.util.AttributeSet.class;
        o1 = api.java.lang.Integer.TYPE;
        o2 = api.android.content.Context.class;
        o0 = new api.java.lang.Class[] {(api.java.lang.Class) o2, (api.java.lang.Class) o0, (api.java.lang.Class) o1, (api.java.lang.Class) o1};
        api.androidx.recyclerview.widget.RecyclerView.LAYOUT_MANAGER_CONSTRUCTOR_SIGNATURE = o0;
        o0 = api.androidx.recyclerview.widget.RecyclerView$3.$allocate();
        ((api.androidx.recyclerview.widget.RecyclerView$3) o0).$init();
        api.androidx.recyclerview.widget.RecyclerView.sQuinticInterpolator = o0;
        return;
    }

    /** <init>(Landroid/content/Context;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        ((api.androidx.recyclerview.widget.RecyclerView) self).$init(arg1, o0);
        return;
    }

    /** <init>(Landroid/content/Context;Landroid/util/AttributeSet;)V */
    public static void initialize$2(Object self, Object arg1, Object arg2) throws Throwable {
        int i0 = 0;
        i0 = api.androidx.recyclerview.R$attr.recyclerViewStyle;
        ((api.androidx.recyclerview.widget.RecyclerView) self).$init(arg1, arg2, i0);
        return;
    }

    /** <init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V */
    public static void initialize$3(Object self, Object arg1, Object arg2, int arg3) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null, o11 = null, o12 = null, o14 = null, o16 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i10 = 0, i11 = 0, i12 = 0, i13 = 0, i15 = 0, i16 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o7 = self;
                    o8 = arg1;
                    o9 = arg2;
                    i10 = arg3;
                    ((api.android.view.ViewGroup) self).$init(arg1, arg2, arg3);
                    o0 = api.androidx.recyclerview.widget.RecyclerView$RecyclerViewDataObserver.$allocate();
                    ((api.androidx.recyclerview.widget.RecyclerView$RecyclerViewDataObserver) o0).$init(o7);
                    ((api.androidx.recyclerview.widget.RecyclerView) o7).mObserver = o0;
                    o0 = api.androidx.recyclerview.widget.RecyclerView$Recycler.$allocate();
                    ((api.androidx.recyclerview.widget.RecyclerView$Recycler) o0).$init(o7);
                    ((api.androidx.recyclerview.widget.RecyclerView) o7).mRecycler = o0;
                    o0 = api.androidx.recyclerview.widget.ViewInfoStore.$allocate();
                    ((api.androidx.recyclerview.widget.ViewInfoStore) o0).$init();
                    ((api.androidx.recyclerview.widget.RecyclerView) o7).mViewInfoStore = o0;
                    o0 = api.androidx.recyclerview.widget.RecyclerView$1.$allocate();
                    ((api.androidx.recyclerview.widget.RecyclerView$1) o0).$init(o7);
                    ((api.androidx.recyclerview.widget.RecyclerView) o7).mUpdateChildViewsRunnable = o0;
                    o0 = api.android.graphics.Rect.$allocate();
                    ((api.android.graphics.Rect) o0).$init();
                    ((api.androidx.recyclerview.widget.RecyclerView) o7).mTempRect = o0;
                    o0 = api.android.graphics.Rect.$allocate();
                    ((api.android.graphics.Rect) o0).$init();
                    ((api.androidx.recyclerview.widget.RecyclerView) o7).mTempRect2 = o0;
                    o0 = api.android.graphics.RectF.$allocate();
                    ((api.android.graphics.RectF) o0).$init();
                    ((api.androidx.recyclerview.widget.RecyclerView) o7).mTempRectF = o0;
                    o0 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o0).$init();
                    ((api.androidx.recyclerview.widget.RecyclerView) o7).mItemDecorations = o0;
                    o0 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o0).$init();
                    ((api.androidx.recyclerview.widget.RecyclerView) o7).mOnItemTouchListeners = o0;
                    i11 = 0;
                    o11 = null;
                    ((api.androidx.recyclerview.widget.RecyclerView) o7).mInterceptRequestLayoutDepth = i11;
                    ((api.androidx.recyclerview.widget.RecyclerView) o7).mDataSetHasChangedAfterLayout = i11;
                    ((api.androidx.recyclerview.widget.RecyclerView) o7).mDispatchItemsChangedEvent = i11;
                    ((api.androidx.recyclerview.widget.RecyclerView) o7).mLayoutOrScrollCounter = i11;
                    ((api.androidx.recyclerview.widget.RecyclerView) o7).mDispatchScrollCounter = i11;
                    o0 = api.androidx.recyclerview.widget.RecyclerView$EdgeEffectFactory.$allocate();
                    ((api.androidx.recyclerview.widget.RecyclerView$EdgeEffectFactory) o0).$init();
                    ((api.androidx.recyclerview.widget.RecyclerView) o7).mEdgeEffectFactory = o0;
                    o0 = api.androidx.recyclerview.widget.DefaultItemAnimator.$allocate();
                    ((api.androidx.recyclerview.widget.DefaultItemAnimator) o0).$init();
                    ((api.androidx.recyclerview.widget.RecyclerView) o7).mItemAnimator = o0;
                    ((api.androidx.recyclerview.widget.RecyclerView) o7).mScrollState = i11;
                    i12 = -1;
                    ((api.androidx.recyclerview.widget.RecyclerView) o7).mScrollPointerId = i12;
                    i0 = 1;
                    ((api.androidx.recyclerview.widget.RecyclerView) o7).mScaledHorizontalScrollFactor = Float.intBitsToFloat(i0);
                    ((api.androidx.recyclerview.widget.RecyclerView) o7).mScaledVerticalScrollFactor = Float.intBitsToFloat(i0);
                    i13 = 1;
                    ((api.androidx.recyclerview.widget.RecyclerView) o7).mPreserveFocusAfterLayout = i13;
                    o0 = api.androidx.recyclerview.widget.RecyclerView$ViewFlinger.$allocate();
                    ((api.androidx.recyclerview.widget.RecyclerView$ViewFlinger) o0).$init(o7);
                    ((api.androidx.recyclerview.widget.RecyclerView) o7).mViewFlinger = o0;
                    i0 = api.androidx.recyclerview.widget.RecyclerView.ALLOW_THREAD_GAP_WORK;
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    o0 = api.androidx.recyclerview.widget.GapWorker$LayoutPrefetchRegistryImpl.$allocate();
                    ((api.androidx.recyclerview.widget.GapWorker$LayoutPrefetchRegistryImpl) o0).$init();
                    block = 3; continue;
                case 2:
                    i0 = 0;
                    o0 = null;
                case 3:
                    ((api.androidx.recyclerview.widget.RecyclerView) o7).mPrefetchRegistry = o0;
                    o0 = api.androidx.recyclerview.widget.RecyclerView$State.$allocate();
                    ((api.androidx.recyclerview.widget.RecyclerView$State) o0).$init();
                    ((api.androidx.recyclerview.widget.RecyclerView) o7).mState = o0;
                    ((api.androidx.recyclerview.widget.RecyclerView) o7).mItemsAddedOrRemoved = i11;
                    ((api.androidx.recyclerview.widget.RecyclerView) o7).mItemsChanged = i11;
                    o0 = api.androidx.recyclerview.widget.RecyclerView$ItemAnimatorRestoreListener.$allocate();
                    ((api.androidx.recyclerview.widget.RecyclerView$ItemAnimatorRestoreListener) o0).$init(o7);
                    ((api.androidx.recyclerview.widget.RecyclerView) o7).mItemAnimatorListener = o0;
                    ((api.androidx.recyclerview.widget.RecyclerView) o7).mPostedAnimatorRunner = i11;
                    i0 = 2;
                    o1 = new int[i0];
                    ((api.androidx.recyclerview.widget.RecyclerView) o7).mMinMaxLayoutPositions = o1;
                    o1 = new int[i0];
                    ((api.androidx.recyclerview.widget.RecyclerView) o7).mScrollOffset = o1;
                    o1 = new int[i0];
                    ((api.androidx.recyclerview.widget.RecyclerView) o7).mNestedOffsets = o1;
                    o1 = new int[i0];
                    ((api.androidx.recyclerview.widget.RecyclerView) o7).mReusableIntPair = o1;
                    o1 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o1).$init();
                    ((api.androidx.recyclerview.widget.RecyclerView) o7).mPendingAccessibilityImportanceChange = o1;
                    o1 = api.androidx.recyclerview.widget.RecyclerView$2.$allocate();
                    ((api.androidx.recyclerview.widget.RecyclerView$2) o1).$init(o7);
                    ((api.androidx.recyclerview.widget.RecyclerView) o7).mItemAnimatorRunner = o1;
                    o1 = api.androidx.recyclerview.widget.RecyclerView$4.$allocate();
                    ((api.androidx.recyclerview.widget.RecyclerView$4) o1).$init(o7);
                    ((api.androidx.recyclerview.widget.RecyclerView) o7).mViewInfoProcessCallback = o1;
                    ((api.android.view.View) o7).setScrollContainer(i13);
                    ((api.android.view.View) o7).setFocusableInTouchMode(i13);
                    o1 = api.android.view.ViewConfiguration.get(arg1);
                    i2 = ((api.android.view.ViewConfiguration) o1).getScaledTouchSlop();
                    ((api.androidx.recyclerview.widget.RecyclerView) o7).mTouchSlop = i2;
                    i2 = Float.floatToRawIntBits(api.androidx.core.view.ViewConfigurationCompat.getScaledHorizontalScrollFactor(o1, o8));
                    ((api.androidx.recyclerview.widget.RecyclerView) o7).mScaledHorizontalScrollFactor = Float.intBitsToFloat(i2);
                    i2 = Float.floatToRawIntBits(api.androidx.core.view.ViewConfigurationCompat.getScaledVerticalScrollFactor(o1, o8));
                    ((api.androidx.recyclerview.widget.RecyclerView) o7).mScaledVerticalScrollFactor = Float.intBitsToFloat(i2);
                    i2 = ((api.android.view.ViewConfiguration) o1).getScaledMinimumFlingVelocity();
                    ((api.androidx.recyclerview.widget.RecyclerView) o7).mMinFlingVelocity = i2;
                    i1 = ((api.android.view.ViewConfiguration) o1).getScaledMaximumFlingVelocity();
                    ((api.androidx.recyclerview.widget.RecyclerView) o7).mMaxFlingVelocity = i1;
                    i1 = ((api.android.view.View) self).getOverScrollMode();
                    if (i1 != i0) { block = 5; continue; }
                case 4:
                    i0 = i13;
                    block = 6; continue;
                case 5:
                    i0 = i11;
                case 6:
                    ((api.android.view.View) o7).setWillNotDraw(i0);
                    o0 = ((api.androidx.recyclerview.widget.RecyclerView) o7).mItemAnimator;
                    o1 = ((api.androidx.recyclerview.widget.RecyclerView) o7).mItemAnimatorListener;
                    ((api.androidx.recyclerview.widget.RecyclerView$ItemAnimator) o0).setListener(o1);
                    ((api.androidx.recyclerview.widget.RecyclerView) self).initAdapterManager();
                    ((api.androidx.recyclerview.widget.RecyclerView) self).initChildrenHelper();
                    ((api.androidx.recyclerview.widget.RecyclerView) self).initAutofill();
                    i0 = api.androidx.core.view.ViewCompat.getImportantForAccessibility(self);
                    if (i0 != 0) { block = 8; continue; }
                case 7:
                    api.androidx.core.view.ViewCompat.setImportantForAccessibility(o7, i13);
                case 8:
                    o0 = ((api.android.view.View) self).getContext();
                    o1 = "accessibility";
                    o0 = ((api.android.content.Context) o0).getSystemService(o1);
                    o0 = bridge.Runtime.cast(o0, api.android.view.accessibility.AccessibilityManager.class);
                    ((api.androidx.recyclerview.widget.RecyclerView) o7).mAccessibilityManager = o0;
                    o0 = api.androidx.recyclerview.widget.RecyclerViewAccessibilityDelegate.$allocate();
                    ((api.androidx.recyclerview.widget.RecyclerViewAccessibilityDelegate) o0).$init(o7);
                    ((api.androidx.recyclerview.widget.RecyclerView) o7).setAccessibilityDelegateCompat(o0);
                    o0 = api.androidx.recyclerview.R$styleable.RecyclerView;
                    o14 = ((api.android.content.Context) o8).obtainStyledAttributes(o9, o0, i10, i11);
                    i15 = api.android.os.Build$VERSION.SDK_INT;
                    i6 = 29;
                    if (i15 < i6) { block = 10; continue; }
                case 9:
                    o2 = api.androidx.recyclerview.R$styleable.RecyclerView;
                    i16 = 0;
                    o16 = null;
                    o0 = self;
                    o1 = arg1;
                    o3 = arg2;
                    o4 = o14;
                    i5 = arg3;
                    i6 = i16;
                    api.androidx.recyclerview.widget.a.a(o0, o1, o2, o3, o4, i5, i6);
                case 10:
                    i0 = api.androidx.recyclerview.R$styleable.RecyclerView_layoutManager;
                    o2 = ((api.android.content.res.TypedArray) o14).getString(i0);
                    i0 = api.androidx.recyclerview.R$styleable.RecyclerView_android_descendantFocusability;
                    i0 = ((api.android.content.res.TypedArray) o14).getInt(i0, i12);
                    if (i0 != i12) { block = 12; continue; }
                case 11:
                    i0 = 0x40000;
                    ((api.android.view.ViewGroup) o7).setDescendantFocusability(i0);
                case 12:
                    i0 = api.androidx.recyclerview.R$styleable.RecyclerView_android_clipToPadding;
                    i0 = ((api.android.content.res.TypedArray) o14).getBoolean(i0, i13);
                    ((api.androidx.recyclerview.widget.RecyclerView) o7).mClipToPadding = i0;
                    i0 = api.androidx.recyclerview.R$styleable.RecyclerView_fastScrollEnabled;
                    i0 = ((api.android.content.res.TypedArray) o14).getBoolean(i0, i11);
                    ((api.androidx.recyclerview.widget.RecyclerView) o7).mEnableFastScroller = i0;
                    if (i0 == 0) { block = 14; continue; }
                case 13:
                    i0 = api.androidx.recyclerview.R$styleable.RecyclerView_fastScrollVerticalThumbDrawable;
                    o0 = ((api.android.content.res.TypedArray) o14).getDrawable(i0);
                    o0 = bridge.Runtime.cast(o0, api.android.graphics.drawable.StateListDrawable.class);
                    i1 = api.androidx.recyclerview.R$styleable.RecyclerView_fastScrollVerticalTrackDrawable;
                    o1 = ((api.android.content.res.TypedArray) o14).getDrawable(i1);
                    i3 = api.androidx.recyclerview.R$styleable.RecyclerView_fastScrollHorizontalThumbDrawable;
                    o3 = ((api.android.content.res.TypedArray) o14).getDrawable(i3);
                    o3 = bridge.Runtime.cast(o3, api.android.graphics.drawable.StateListDrawable.class);
                    i4 = api.androidx.recyclerview.R$styleable.RecyclerView_fastScrollHorizontalTrackDrawable;
                    o4 = ((api.android.content.res.TypedArray) o14).getDrawable(i4);
                    ((api.androidx.recyclerview.widget.RecyclerView) o7).initFastScroller(o0, o1, o3, o4);
                case 14:
                    ((api.android.content.res.TypedArray) o14).recycle();
                    i5 = 0;
                    o5 = null;
                    o0 = self;
                    o1 = arg1;
                    o3 = arg2;
                    i4 = arg3;
                    ((api.androidx.recyclerview.widget.RecyclerView) o0).createLayoutManager(o1, o2, o3, i4, i5);
                    o2 = api.androidx.recyclerview.widget.RecyclerView.NESTED_SCROLLING_ATTRS;
                    o12 = ((api.android.content.Context) o8).obtainStyledAttributes(o9, o2, i10, i11);
                    i0 = 29;
                    if (i15 < i0) { block = 16; continue; }
                case 15:
                    i6 = 0;
                    o6 = null;
                    o0 = self;
                    o1 = arg1;
                    o3 = arg2;
                    o4 = o12;
                    i5 = arg3;
                    api.androidx.recyclerview.widget.a.a(o0, o1, o2, o3, o4, i5, i6);
                case 16:
                    i0 = ((api.android.content.res.TypedArray) o12).getBoolean(i11, i13);
                    ((api.android.content.res.TypedArray) o12).recycle();
                    ((api.androidx.recyclerview.widget.RecyclerView) o7).setNestedScrollingEnabled(i0);
                    return;
            }
        }
    }

    /** access$000(Landroidx/recyclerview/widget/RecyclerView;Landroid/view/View;ILandroid/view/ViewGroup$LayoutParams;)V */
    public static void access$000(Object arg1, Object arg2, int arg3, Object arg4) throws Throwable {
        ((api.android.view.ViewGroup) arg1).attachViewToParent(arg2, arg3, arg4);
        return;
    }

    /** access$100(Landroidx/recyclerview/widget/RecyclerView;I)V */
    public static void access$100(Object arg1, int arg2) throws Throwable {
        ((api.android.view.ViewGroup) arg1).detachViewFromParent(arg2);
        return;
    }

    /** access$200(Landroidx/recyclerview/widget/RecyclerView;)Z */
    public static int access$200(Object arg1) throws Throwable {
        int iA0 = 0;
        iA0 = ((api.android.view.View) arg1).awakenScrollBars();
        return iA0;
    }

    /** access$300(Landroidx/recyclerview/widget/RecyclerView;II)V */
    public static void access$300(Object arg1, int arg2, int arg3) throws Throwable {
        ((api.android.view.View) arg1).setMeasuredDimension(arg2, arg3);
        return;
    }

    /** addAnimatingView(Landroidx/recyclerview/widget/RecyclerView$ViewHolder;)V */
    public static void addAnimatingView(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o3 = null, o4 = null;
        int i1 = 0, i2 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.recyclerview.widget.RecyclerView$ViewHolder) arg1).itemView;
                    o1 = ((api.android.view.View) o0).getParent();
                    i2 = 1;
                    if (o1 != self) { block = 2; continue; }
                case 1:
                    i1 = i2;
                    block = 3; continue;
                case 2:
                    i1 = 0;
                    o1 = null;
                case 3:
                    o3 = ((api.androidx.recyclerview.widget.RecyclerView) self).mRecycler;
                    o4 = ((api.androidx.recyclerview.widget.RecyclerView) self).getChildViewHolder(o0);
                    ((api.androidx.recyclerview.widget.RecyclerView$Recycler) o3).unscrapView(o4);
                    iA1 = ((api.androidx.recyclerview.widget.RecyclerView$ViewHolder) arg1).isTmpDetached();
                    if (iA1 == 0) { block = 5; continue; }
                case 4:
                    arg1 = ((api.androidx.recyclerview.widget.RecyclerView) self).mChildHelper;
                    i1 = -1;
                    o3 = ((api.android.view.View) o0).getLayoutParams();
                    ((api.androidx.recyclerview.widget.ChildHelper) arg1).attachViewToParent(o0, i1, o3, i2);
                    block = 8; continue;
                case 5:
                    if (i1 != 0) { block = 7; continue; }
                case 6:
                    arg1 = ((api.androidx.recyclerview.widget.RecyclerView) self).mChildHelper;
                    ((api.androidx.recyclerview.widget.ChildHelper) arg1).addView(o0, i2);
                    block = 8; continue;
                case 7:
                    arg1 = ((api.androidx.recyclerview.widget.RecyclerView) self).mChildHelper;
                    ((api.androidx.recyclerview.widget.ChildHelper) arg1).hide(o0);
                case 8:
                    return;
            }
        }
    }

    /** animateChange(Landroidx/recyclerview/widget/RecyclerView$ViewHolder;Landroidx/recyclerview/widget/RecyclerView$ViewHolder;Landroidx/recyclerview/widget/RecyclerView$ItemAnimator$ItemHolderInfo;Landroidx/recyclerview/widget/RecyclerView$ItemAnimator$ItemHolderInfo;ZZ)V */
    public static void animateChange(Object self, Object arg1, Object arg2, Object arg3, Object arg4, int arg5, int arg6) throws Throwable {
        Object o0 = null, oA5 = null;
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 0;
                    o0 = null;
                    ((api.androidx.recyclerview.widget.RecyclerView$ViewHolder) arg1).setIsRecyclable(i0);
                    if (arg5 == 0) { block = 2; continue; }
                case 1:
                    ((api.androidx.recyclerview.widget.RecyclerView) self).addAnimatingView(arg1);
                case 2:
                    if (arg1 == arg2) { block = 6; continue; }
                case 3:
                    if (arg6 == 0) { block = 5; continue; }
                case 4:
                    ((api.androidx.recyclerview.widget.RecyclerView) self).addAnimatingView(arg2);
                case 5:
                    ((api.androidx.recyclerview.widget.RecyclerView$ViewHolder) arg1).mShadowedHolder = arg2;
                    ((api.androidx.recyclerview.widget.RecyclerView) self).addAnimatingView(arg1);
                    oA5 = ((api.androidx.recyclerview.widget.RecyclerView) self).mRecycler;
                    ((api.androidx.recyclerview.widget.RecyclerView$Recycler) oA5).unscrapView(arg1);
                    ((api.androidx.recyclerview.widget.RecyclerView$ViewHolder) arg2).setIsRecyclable(i0);
                    ((api.androidx.recyclerview.widget.RecyclerView$ViewHolder) arg2).mShadowingHolder = arg1;
                case 6:
                    oA5 = ((api.androidx.recyclerview.widget.RecyclerView) self).mItemAnimator;
                    iA1 = ((api.androidx.recyclerview.widget.RecyclerView$ItemAnimator) oA5).animateChange(arg1, arg2, arg3, arg4);
                    if (iA1 == 0) { block = 8; continue; }
                case 7:
                    ((api.androidx.recyclerview.widget.RecyclerView) self).postAnimationRunner();
                case 8:
                    return;
            }
        }
    }

    /** cancelScroll()V */
    public static void cancelScroll(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        ((api.androidx.recyclerview.widget.RecyclerView) self).resetScroll();
        i0 = 0;
        o0 = null;
        ((api.androidx.recyclerview.widget.RecyclerView) self).setScrollState(i0);
        return;
    }

    /** clearNestedRecyclerViewIfNotNested(Landroidx/recyclerview/widget/RecyclerView$ViewHolder;)V */
    public static void clearNestedRecyclerViewIfNotNested(Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.recyclerview.widget.RecyclerView$ViewHolder) arg1).mNestedRecyclerView;
                    if (o0 == null) { block = 9; continue; }
                case 1:
                    o0 = ((api.java.lang.ref.Reference) o0).get();
                    o0 = bridge.Runtime.cast(o0, api.android.view.View.class);
                case 2:
                    i1 = 0;
                    o1 = null;
                    if (o0 == null) { block = 8; continue; }
                case 3:
                    o2 = ((api.androidx.recyclerview.widget.RecyclerView$ViewHolder) arg1).itemView;
                    if (o0 != o2) { block = 5; continue; }
                case 4:
                    return;
                case 5:
                    o0 = ((api.android.view.View) o0).getParent();
                    i2 = (o0 instanceof api.android.view.View ? 1 : 0);
                    if (i2 == 0) { block = 7; continue; }
                case 6:
                    o0 = bridge.Runtime.cast(o0, api.android.view.View.class);
                    block = 2; continue;
                case 7:
                    o0 = o1;
                    block = 2; continue;
                case 8:
                    ((api.androidx.recyclerview.widget.RecyclerView$ViewHolder) arg1).mNestedRecyclerView = o1;
                case 9:
                    return;
            }
        }
    }

    /** createLayoutManager(Landroid/content/Context;Ljava/lang/String;Landroid/util/AttributeSet;II)V */
    public static void createLayoutManager(Object self, Object arg1, Object arg2, Object arg3, int arg4, int arg5) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, oA4 = null, oA5 = null;
        int i1 = 0, i2 = 0, i3 = 0, i5 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ": Could not instantiate the LayoutManager: ";
                    if (arg2 == null) { block = 24; continue; }
                case 1:
                    arg2 = ((api.java.lang.String) arg2).trim();
                    i1 = ((api.java.lang.String) arg2).isEmpty();
                    if (i1 != 0) { block = 24; continue; }
                case 2:
                    arg2 = ((api.androidx.recyclerview.widget.RecyclerView) self).getFullClassName(arg1, arg2);
                case 3:
                    try {
                        i1 = ((api.android.view.View) self).isInEditMode();
                        if (i1 == 0) { block = 10; continue; }
                    } catch (caught.api.java.lang.ClassNotFoundException error) {
                        caughtError = error;
                        block = 9; continue;
                    } catch (caught.api.java.lang.reflect.InvocationTargetException error) {
                        caughtError = error;
                        block = 8; continue;
                    } catch (caught.api.java.lang.InstantiationException error) {
                        caughtError = error;
                        block = 7; continue;
                    } catch (caught.api.java.lang.IllegalAccessException error) {
                        caughtError = error;
                        block = 6; continue;
                    } catch (caught.api.java.lang.ClassCastException error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 4:
                    try {
                        o1 = ((api.java.lang.Object) self).$getClass();
                        o1 = ((api.java.lang.Class) o1).getClassLoader();
                        block = 11; continue;
                    } catch (caught.api.java.lang.ClassNotFoundException error) {
                        caughtError = error;
                        block = 9; continue;
                    } catch (caught.api.java.lang.reflect.InvocationTargetException error) {
                        caughtError = error;
                        block = 8; continue;
                    } catch (caught.api.java.lang.InstantiationException error) {
                        caughtError = error;
                        block = 7; continue;
                    } catch (caught.api.java.lang.IllegalAccessException error) {
                        caughtError = error;
                        block = 6; continue;
                    } catch (caught.api.java.lang.ClassCastException error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 5:
                    try {
                        arg1 = caughtError;
                        block = 19; continue;
                    } catch (caught.api.java.lang.ClassNotFoundException error) {
                        caughtError = error;
                        block = 9; continue;
                    } catch (caught.api.java.lang.reflect.InvocationTargetException error) {
                        caughtError = error;
                        block = 8; continue;
                    } catch (caught.api.java.lang.InstantiationException error) {
                        caughtError = error;
                        block = 7; continue;
                    } catch (caught.api.java.lang.IllegalAccessException error) {
                        caughtError = error;
                        block = 6; continue;
                    } catch (caught.api.java.lang.ClassCastException error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 6:
                    try {
                        arg1 = caughtError;
                        block = 20; continue;
                    } catch (caught.api.java.lang.ClassNotFoundException error) {
                        caughtError = error;
                        block = 9; continue;
                    } catch (caught.api.java.lang.reflect.InvocationTargetException error) {
                        caughtError = error;
                        block = 8; continue;
                    } catch (caught.api.java.lang.InstantiationException error) {
                        caughtError = error;
                        block = 7; continue;
                    } catch (caught.api.java.lang.IllegalAccessException error) {
                        caughtError = error;
                        block = 6; continue;
                    } catch (caught.api.java.lang.ClassCastException error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 7:
                    try {
                        arg1 = caughtError;
                        block = 21; continue;
                    } catch (caught.api.java.lang.ClassNotFoundException error) {
                        caughtError = error;
                        block = 9; continue;
                    } catch (caught.api.java.lang.reflect.InvocationTargetException error) {
                        caughtError = error;
                        block = 8; continue;
                    } catch (caught.api.java.lang.InstantiationException error) {
                        caughtError = error;
                        block = 7; continue;
                    } catch (caught.api.java.lang.IllegalAccessException error) {
                        caughtError = error;
                        block = 6; continue;
                    } catch (caught.api.java.lang.ClassCastException error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 8:
                    try {
                        arg1 = caughtError;
                        block = 22; continue;
                    } catch (caught.api.java.lang.ClassNotFoundException error) {
                        caughtError = error;
                        block = 9; continue;
                    } catch (caught.api.java.lang.reflect.InvocationTargetException error) {
                        caughtError = error;
                        block = 8; continue;
                    } catch (caught.api.java.lang.InstantiationException error) {
                        caughtError = error;
                        block = 7; continue;
                    } catch (caught.api.java.lang.IllegalAccessException error) {
                        caughtError = error;
                        block = 6; continue;
                    } catch (caught.api.java.lang.ClassCastException error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 9:
                    try {
                        arg1 = caughtError;
                        block = 23; continue;
                    } catch (caught.api.java.lang.ClassNotFoundException error) {
                        caughtError = error;
                        block = 9; continue;
                    } catch (caught.api.java.lang.reflect.InvocationTargetException error) {
                        caughtError = error;
                        block = 8; continue;
                    } catch (caught.api.java.lang.InstantiationException error) {
                        caughtError = error;
                        block = 7; continue;
                    } catch (caught.api.java.lang.IllegalAccessException error) {
                        caughtError = error;
                        block = 6; continue;
                    } catch (caught.api.java.lang.ClassCastException error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 10:
                    try {
                        o1 = ((api.android.content.Context) arg1).getClassLoader();
                    } catch (caught.api.java.lang.ClassNotFoundException error) {
                        caughtError = error;
                        block = 9; continue;
                    } catch (caught.api.java.lang.reflect.InvocationTargetException error) {
                        caughtError = error;
                        block = 8; continue;
                    } catch (caught.api.java.lang.InstantiationException error) {
                        caughtError = error;
                        block = 7; continue;
                    } catch (caught.api.java.lang.IllegalAccessException error) {
                        caughtError = error;
                        block = 6; continue;
                    } catch (caught.api.java.lang.ClassCastException error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 11:
                    try {
                        i2 = 0;
                        o2 = null;
                        o1 = api.java.lang.Class.forName(arg2, i2, o1);
                        o3 = api.androidx.recyclerview.widget.RecyclerView$LayoutManager.class;
                        o1 = ((api.java.lang.Class) o1).asSubclass(o3);
                    } catch (caught.api.java.lang.ClassNotFoundException error) {
                        caughtError = error;
                        block = 9; continue;
                    } catch (caught.api.java.lang.reflect.InvocationTargetException error) {
                        caughtError = error;
                        block = 8; continue;
                    } catch (caught.api.java.lang.InstantiationException error) {
                        caughtError = error;
                        block = 7; continue;
                    } catch (caught.api.java.lang.IllegalAccessException error) {
                        caughtError = error;
                        block = 6; continue;
                    } catch (caught.api.java.lang.ClassCastException error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 12:
                    i3 = 1;
                case 13:
                    try {
                        o4 = api.androidx.recyclerview.widget.RecyclerView.LAYOUT_MANAGER_CONSTRUCTOR_SIGNATURE;
                        o4 = ((api.java.lang.Class) o1).getConstructor(o4);
                        i5 = 4;
                        o5 = new api.java.lang.Object[i5];
                        ((Object[]) o5)[i2] = arg1;
                        ((Object[]) o5)[i3] = arg3;
                        arg1 = api.java.lang.Integer.valueOf(arg4);
                        arg4 = 2;
                        ((Object[]) o5)[arg4] = arg1;
                        arg1 = api.java.lang.Integer.valueOf(arg5);
                        arg4 = 3;
                        ((Object[]) o5)[arg4] = arg1;
                    } catch (caught.api.java.lang.NoSuchMethodException error) {
                        caughtError = error;
                        block = 15; continue;
                    } catch (caught.api.java.lang.ClassNotFoundException error) {
                        caughtError = error;
                        block = 9; continue;
                    } catch (caught.api.java.lang.reflect.InvocationTargetException error) {
                        caughtError = error;
                        block = 8; continue;
                    } catch (caught.api.java.lang.InstantiationException error) {
                        caughtError = error;
                        block = 7; continue;
                    } catch (caught.api.java.lang.IllegalAccessException error) {
                        caughtError = error;
                        block = 6; continue;
                    } catch (caught.api.java.lang.ClassCastException error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 14:
                    block = 17; continue;
                case 15:
                    arg1 = caughtError;
                    i5 = 0;
                    o5 = null;
                case 16:
                    try {
                        o4 = ((api.java.lang.Class) o1).getConstructor(o5);
                    } catch (caught.api.java.lang.NoSuchMethodException error) {
                        caughtError = error;
                        block = 18; continue;
                    } catch (caught.api.java.lang.ClassNotFoundException error) {
                        caughtError = error;
                        block = 9; continue;
                    } catch (caught.api.java.lang.reflect.InvocationTargetException error) {
                        caughtError = error;
                        block = 8; continue;
                    } catch (caught.api.java.lang.InstantiationException error) {
                        caughtError = error;
                        block = 7; continue;
                    } catch (caught.api.java.lang.IllegalAccessException error) {
                        caughtError = error;
                        block = 6; continue;
                    } catch (caught.api.java.lang.ClassCastException error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 17:
                    try {
                        ((api.java.lang.reflect.AccessibleObject) o4).setAccessible(i3);
                        arg1 = ((api.java.lang.reflect.Constructor) o4).newInstance(o5);
                        arg1 = bridge.Runtime.cast(arg1, api.androidx.recyclerview.widget.RecyclerView$LayoutManager.class);
                        ((api.androidx.recyclerview.widget.RecyclerView) self).setLayoutManager(arg1);
                        block = 24; continue;
                    } catch (caught.api.java.lang.ClassNotFoundException error) {
                        caughtError = error;
                        block = 9; continue;
                    } catch (caught.api.java.lang.reflect.InvocationTargetException error) {
                        caughtError = error;
                        block = 8; continue;
                    } catch (caught.api.java.lang.InstantiationException error) {
                        caughtError = error;
                        block = 7; continue;
                    } catch (caught.api.java.lang.IllegalAccessException error) {
                        caughtError = error;
                        block = 6; continue;
                    } catch (caught.api.java.lang.ClassCastException error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 18:
                    try {
                        oA4 = caughtError;
                        ((api.java.lang.Throwable) oA4).initCause(arg1);
                        arg1 = api.java.lang.IllegalStateException.$allocate();
                        oA5 = api.java.lang.StringBuilder.$allocate();
                        ((api.java.lang.StringBuilder) oA5).$init();
                        o1 = ((api.android.util.AttributeSet) arg3).getPositionDescription();
                        ((api.java.lang.StringBuilder) oA5).append(o1);
                        o1 = ": Error creating LayoutManager ";
                        ((api.java.lang.StringBuilder) oA5).append(o1);
                        ((api.java.lang.StringBuilder) oA5).append(arg2);
                        oA5 = ((api.java.lang.StringBuilder) oA5).$toString();
                        ((api.java.lang.IllegalStateException) arg1).$init(oA5, oA4);
                        throw (Throwable) arg1;
                    } catch (caught.api.java.lang.ClassNotFoundException error) {
                        caughtError = error;
                        block = 9; continue;
                    } catch (caught.api.java.lang.reflect.InvocationTargetException error) {
                        caughtError = error;
                        block = 8; continue;
                    } catch (caught.api.java.lang.InstantiationException error) {
                        caughtError = error;
                        block = 7; continue;
                    } catch (caught.api.java.lang.IllegalAccessException error) {
                        caughtError = error;
                        block = 6; continue;
                    } catch (caught.api.java.lang.ClassCastException error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 19:
                    oA4 = api.java.lang.IllegalStateException.$allocate();
                    oA5 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) oA5).$init();
                    arg3 = ((api.android.util.AttributeSet) arg3).getPositionDescription();
                    ((api.java.lang.StringBuilder) oA5).append(arg3);
                    arg3 = ": Class is not a LayoutManager ";
                    ((api.java.lang.StringBuilder) oA5).append(arg3);
                    ((api.java.lang.StringBuilder) oA5).append(arg2);
                    arg2 = ((api.java.lang.StringBuilder) oA5).$toString();
                    ((api.java.lang.IllegalStateException) oA4).$init(arg2, arg1);
                    throw (Throwable) oA4;
                case 20:
                    oA4 = api.java.lang.IllegalStateException.$allocate();
                    oA5 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) oA5).$init();
                    arg3 = ((api.android.util.AttributeSet) arg3).getPositionDescription();
                    ((api.java.lang.StringBuilder) oA5).append(arg3);
                    arg3 = ": Cannot access non-public constructor ";
                    ((api.java.lang.StringBuilder) oA5).append(arg3);
                    ((api.java.lang.StringBuilder) oA5).append(arg2);
                    arg2 = ((api.java.lang.StringBuilder) oA5).$toString();
                    ((api.java.lang.IllegalStateException) oA4).$init(arg2, arg1);
                    throw (Throwable) oA4;
                case 21:
                    oA4 = api.java.lang.IllegalStateException.$allocate();
                    oA5 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) oA5).$init();
                    arg3 = ((api.android.util.AttributeSet) arg3).getPositionDescription();
                    ((api.java.lang.StringBuilder) oA5).append(arg3);
                    ((api.java.lang.StringBuilder) oA5).append(o0);
                    ((api.java.lang.StringBuilder) oA5).append(arg2);
                    arg2 = ((api.java.lang.StringBuilder) oA5).$toString();
                    ((api.java.lang.IllegalStateException) oA4).$init(arg2, arg1);
                    throw (Throwable) oA4;
                case 22:
                    oA4 = api.java.lang.IllegalStateException.$allocate();
                    oA5 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) oA5).$init();
                    arg3 = ((api.android.util.AttributeSet) arg3).getPositionDescription();
                    ((api.java.lang.StringBuilder) oA5).append(arg3);
                    ((api.java.lang.StringBuilder) oA5).append(o0);
                    ((api.java.lang.StringBuilder) oA5).append(arg2);
                    arg2 = ((api.java.lang.StringBuilder) oA5).$toString();
                    ((api.java.lang.IllegalStateException) oA4).$init(arg2, arg1);
                    throw (Throwable) oA4;
                case 23:
                    oA4 = api.java.lang.IllegalStateException.$allocate();
                    oA5 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) oA5).$init();
                    arg3 = ((api.android.util.AttributeSet) arg3).getPositionDescription();
                    ((api.java.lang.StringBuilder) oA5).append(arg3);
                    arg3 = ": Unable to find LayoutManager ";
                    ((api.java.lang.StringBuilder) oA5).append(arg3);
                    ((api.java.lang.StringBuilder) oA5).append(arg2);
                    arg2 = ((api.java.lang.StringBuilder) oA5).$toString();
                    ((api.java.lang.IllegalStateException) oA4).$init(arg2, arg1);
                    throw (Throwable) oA4;
                case 24:
                    return;
            }
        }
    }

    /** didChildRangeChange(II)Z */
    public static int didChildRangeChange(Object self, int arg1, int arg2) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0, i2 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.recyclerview.widget.RecyclerView) self).mMinMaxLayoutPositions;
                    ((api.androidx.recyclerview.widget.RecyclerView) self).findMinMaxChildLayoutPositions(o0);
                    o0 = ((api.androidx.recyclerview.widget.RecyclerView) self).mMinMaxLayoutPositions;
                    i1 = 0;
                    o1 = null;
                    i2 = ((int[]) o0)[i1];
                    i3 = 1;
                    if (i2 != arg1) { block = 2; continue; }
                case 1:
                    arg1 = ((int[]) o0)[i3];
                    if (arg1 == arg2) { block = 3; continue; }
                case 2:
                    i1 = i3;
                case 3:
                    return i1;
            }
        }
    }

    /** dispatchContentChangedIfNecessary()V */
    public static void dispatchContentChangedIfNecessary(Object self) throws Throwable {
        Object o1 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.androidx.recyclerview.widget.RecyclerView) self).mEatenAccessibilityChangeFlags;
                    i1 = 0;
                    o1 = null;
                    ((api.androidx.recyclerview.widget.RecyclerView) self).mEatenAccessibilityChangeFlags = i1;
                    if (i0 == 0) { block = 3; continue; }
                case 1:
                    i1 = ((api.androidx.recyclerview.widget.RecyclerView) self).isAccessibilityEnabled();
                    if (i1 == 0) { block = 3; continue; }
                case 2:
                    o1 = api.android.view.accessibility.AccessibilityEvent.obtain();
                    i2 = 2048;
                    ((api.android.view.accessibility.AccessibilityEvent) o1).setEventType(i2);
                    api.androidx.core.view.accessibility.AccessibilityEventCompat.setContentChangeTypes(o1, i0);
                    ((api.androidx.recyclerview.widget.RecyclerView) self).sendAccessibilityEventUnchecked(o1);
                case 3:
                    return;
            }
        }
    }

    /** dispatchLayoutStep1()V */
    public static void dispatchLayoutStep1(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i6 = 0;
        long l4 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.recyclerview.widget.RecyclerView) self).mState;
                    i1 = 1;
                    ((api.androidx.recyclerview.widget.RecyclerView$State) o0).assertLayoutStep(i1);
                    o0 = ((api.androidx.recyclerview.widget.RecyclerView) self).mState;
                    ((api.androidx.recyclerview.widget.RecyclerView) self).fillRemainingScrollValues(o0);
                    o0 = ((api.androidx.recyclerview.widget.RecyclerView) self).mState;
                    i2 = 0;
                    o2 = null;
                    ((api.androidx.recyclerview.widget.RecyclerView$State) o0).mIsMeasuring = i2;
                    ((api.androidx.recyclerview.widget.RecyclerView) self).startInterceptRequestLayout();
                    o0 = ((api.androidx.recyclerview.widget.RecyclerView) self).mViewInfoStore;
                    ((api.androidx.recyclerview.widget.ViewInfoStore) o0).clear();
                    ((api.androidx.recyclerview.widget.RecyclerView) self).onEnterLayoutOrScroll();
                    ((api.androidx.recyclerview.widget.RecyclerView) self).processAdapterUpdatesAndSetAnimationFlags();
                    ((api.androidx.recyclerview.widget.RecyclerView) self).saveFocusInfo();
                    o0 = ((api.androidx.recyclerview.widget.RecyclerView) self).mState;
                    i3 = ((api.androidx.recyclerview.widget.RecyclerView$State) o0).mRunSimpleAnimations;
                    if (i3 == 0) { block = 3; continue; }
                case 1:
                    i3 = ((api.androidx.recyclerview.widget.RecyclerView) self).mItemsChanged;
                    if (i3 == 0) { block = 3; continue; }
                case 2:
                    block = 4; continue;
                case 3:
                    i1 = i2;
                case 4:
                    ((api.androidx.recyclerview.widget.RecyclerView$State) o0).mTrackOldChangeHolders = i1;
                    ((api.androidx.recyclerview.widget.RecyclerView) self).mItemsChanged = i2;
                    ((api.androidx.recyclerview.widget.RecyclerView) self).mItemsAddedOrRemoved = i2;
                    i1 = ((api.androidx.recyclerview.widget.RecyclerView$State) o0).mRunPredictiveAnimations;
                    ((api.androidx.recyclerview.widget.RecyclerView$State) o0).mInPreLayout = i1;
                    o1 = ((api.androidx.recyclerview.widget.RecyclerView) self).mAdapter;
                    i1 = ((api.androidx.recyclerview.widget.RecyclerView$Adapter) o1).getItemCount();
                    ((api.androidx.recyclerview.widget.RecyclerView$State) o0).mItemCount = i1;
                    o0 = ((api.androidx.recyclerview.widget.RecyclerView) self).mMinMaxLayoutPositions;
                    ((api.androidx.recyclerview.widget.RecyclerView) self).findMinMaxChildLayoutPositions(o0);
                    o0 = ((api.androidx.recyclerview.widget.RecyclerView) self).mState;
                    i0 = ((api.androidx.recyclerview.widget.RecyclerView$State) o0).mRunSimpleAnimations;
                    if (i0 == 0) { block = 18; continue; }
                case 5:
                    o0 = ((api.androidx.recyclerview.widget.RecyclerView) self).mChildHelper;
                    i0 = ((api.androidx.recyclerview.widget.ChildHelper) o0).getChildCount();
                    i1 = i2;
                case 6:
                    if (i1 >= i0) { block = 18; continue; }
                case 7:
                    o3 = ((api.androidx.recyclerview.widget.RecyclerView) self).mChildHelper;
                    o3 = ((api.androidx.recyclerview.widget.ChildHelper) o3).getChildAt(i1);
                    o3 = api.androidx.recyclerview.widget.RecyclerView.getChildViewHolderInt(o3);
                    i4 = ((api.androidx.recyclerview.widget.RecyclerView$ViewHolder) o3).shouldIgnore();
                    if (i4 != 0) { block = 17; continue; }
                case 8:
                    i4 = ((api.androidx.recyclerview.widget.RecyclerView$ViewHolder) o3).isInvalid();
                    if (i4 == 0) { block = 11; continue; }
                case 9:
                    o4 = ((api.androidx.recyclerview.widget.RecyclerView) self).mAdapter;
                    i4 = ((api.androidx.recyclerview.widget.RecyclerView$Adapter) o4).hasStableIds();
                    if (i4 != 0) { block = 11; continue; }
                case 10:
                    block = 17; continue;
                case 11:
                    o4 = ((api.androidx.recyclerview.widget.RecyclerView) self).mItemAnimator;
                    o5 = ((api.androidx.recyclerview.widget.RecyclerView) self).mState;
                    i6 = api.androidx.recyclerview.widget.RecyclerView$ItemAnimator.buildAdapterChangeFlagsForAnimations(o3);
                    o7 = ((api.androidx.recyclerview.widget.RecyclerView$ViewHolder) o3).getUnmodifiedPayloads();
                    o4 = ((api.androidx.recyclerview.widget.RecyclerView$ItemAnimator) o4).recordPreLayoutInformation(o5, o3, i6, o7);
                    o5 = ((api.androidx.recyclerview.widget.RecyclerView) self).mViewInfoStore;
                    ((api.androidx.recyclerview.widget.ViewInfoStore) o5).addToPreLayout(o3, o4);
                    o4 = ((api.androidx.recyclerview.widget.RecyclerView) self).mState;
                    i4 = ((api.androidx.recyclerview.widget.RecyclerView$State) o4).mTrackOldChangeHolders;
                    if (i4 == 0) { block = 17; continue; }
                case 12:
                    i4 = ((api.androidx.recyclerview.widget.RecyclerView$ViewHolder) o3).isUpdated();
                    if (i4 == 0) { block = 17; continue; }
                case 13:
                    i4 = ((api.androidx.recyclerview.widget.RecyclerView$ViewHolder) o3).isRemoved();
                    if (i4 != 0) { block = 17; continue; }
                case 14:
                    i4 = ((api.androidx.recyclerview.widget.RecyclerView$ViewHolder) o3).shouldIgnore();
                    if (i4 != 0) { block = 17; continue; }
                case 15:
                    i4 = ((api.androidx.recyclerview.widget.RecyclerView$ViewHolder) o3).isInvalid();
                    if (i4 != 0) { block = 17; continue; }
                case 16:
                    l4 = ((api.androidx.recyclerview.widget.RecyclerView) self).getChangedHolderKey(o3);
                    o6 = ((api.androidx.recyclerview.widget.RecyclerView) self).mViewInfoStore;
                    ((api.androidx.recyclerview.widget.ViewInfoStore) o6).addToOldChangeHolders(l4, o3);
                case 17:
                    i1 = i1 + 1;
                    block = 6; continue;
                case 18:
                    o0 = ((api.androidx.recyclerview.widget.RecyclerView) self).mState;
                    i0 = ((api.androidx.recyclerview.widget.RecyclerView$State) o0).mRunPredictiveAnimations;
                    if (i0 == 0) { block = 31; continue; }
                case 19:
                    ((api.androidx.recyclerview.widget.RecyclerView) self).saveOldPositions();
                    o0 = ((api.androidx.recyclerview.widget.RecyclerView) self).mState;
                    i1 = ((api.androidx.recyclerview.widget.RecyclerView$State) o0).mStructureChanged;
                    ((api.androidx.recyclerview.widget.RecyclerView$State) o0).mStructureChanged = i2;
                    o3 = ((api.androidx.recyclerview.widget.RecyclerView) self).mLayout;
                    o4 = ((api.androidx.recyclerview.widget.RecyclerView) self).mRecycler;
                    ((api.androidx.recyclerview.widget.RecyclerView$LayoutManager) o3).onLayoutChildren(o4, o0);
                    o0 = ((api.androidx.recyclerview.widget.RecyclerView) self).mState;
                    ((api.androidx.recyclerview.widget.RecyclerView$State) o0).mStructureChanged = i1;
                    i0 = i2;
                case 20:
                    o1 = ((api.androidx.recyclerview.widget.RecyclerView) self).mChildHelper;
                    i1 = ((api.androidx.recyclerview.widget.ChildHelper) o1).getChildCount();
                    if (i0 >= i1) { block = 30; continue; }
                case 21:
                    o1 = ((api.androidx.recyclerview.widget.RecyclerView) self).mChildHelper;
                    o1 = ((api.androidx.recyclerview.widget.ChildHelper) o1).getChildAt(i0);
                    o1 = api.androidx.recyclerview.widget.RecyclerView.getChildViewHolderInt(o1);
                    i3 = ((api.androidx.recyclerview.widget.RecyclerView$ViewHolder) o1).shouldIgnore();
                    if (i3 == 0) { block = 23; continue; }
                case 22:
                    block = 29; continue;
                case 23:
                    o3 = ((api.androidx.recyclerview.widget.RecyclerView) self).mViewInfoStore;
                    i3 = ((api.androidx.recyclerview.widget.ViewInfoStore) o3).isInPreLayout(o1);
                    if (i3 != 0) { block = 29; continue; }
                case 24:
                    i3 = api.androidx.recyclerview.widget.RecyclerView$ItemAnimator.buildAdapterChangeFlagsForAnimations(o1);
                    i4 = 8192;
                    i4 = ((api.androidx.recyclerview.widget.RecyclerView$ViewHolder) o1).hasAnyOfTheFlags(i4);
                    if (i4 != 0) { block = 26; continue; }
                case 25:
                    i3 = i3 | 4096;
                case 26:
                    o5 = ((api.androidx.recyclerview.widget.RecyclerView) self).mItemAnimator;
                    o6 = ((api.androidx.recyclerview.widget.RecyclerView) self).mState;
                    o7 = ((api.androidx.recyclerview.widget.RecyclerView$ViewHolder) o1).getUnmodifiedPayloads();
                    o3 = ((api.androidx.recyclerview.widget.RecyclerView$ItemAnimator) o5).recordPreLayoutInformation(o6, o1, i3, o7);
                    if (i4 == 0) { block = 28; continue; }
                case 27:
                    ((api.androidx.recyclerview.widget.RecyclerView) self).recordAnimationInfoIfBouncedHiddenView(o1, o3);
                    block = 29; continue;
                case 28:
                    o4 = ((api.androidx.recyclerview.widget.RecyclerView) self).mViewInfoStore;
                    ((api.androidx.recyclerview.widget.ViewInfoStore) o4).addToAppearedInPreLayoutHolders(o1, o3);
                case 29:
                    i0 = i0 + 1;
                    block = 20; continue;
                case 30:
                    ((api.androidx.recyclerview.widget.RecyclerView) self).clearOldPositions();
                    block = 32; continue;
                case 31:
                    ((api.androidx.recyclerview.widget.RecyclerView) self).clearOldPositions();
                case 32:
                    ((api.androidx.recyclerview.widget.RecyclerView) self).onExitLayoutOrScroll();
                    ((api.androidx.recyclerview.widget.RecyclerView) self).stopInterceptRequestLayout(i2);
                    o0 = ((api.androidx.recyclerview.widget.RecyclerView) self).mState;
                    i1 = 2;
                    ((api.androidx.recyclerview.widget.RecyclerView$State) o0).mLayoutStep = i1;
                    return;
            }
        }
    }

    /** dispatchLayoutStep2()V */
    public static void dispatchLayoutStep2(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.androidx.recyclerview.widget.RecyclerView) self).startInterceptRequestLayout();
                    ((api.androidx.recyclerview.widget.RecyclerView) self).onEnterLayoutOrScroll();
                    o0 = ((api.androidx.recyclerview.widget.RecyclerView) self).mState;
                    i1 = 6;
                    ((api.androidx.recyclerview.widget.RecyclerView$State) o0).assertLayoutStep(i1);
                    o0 = ((api.androidx.recyclerview.widget.RecyclerView) self).mAdapterHelper;
                    ((api.androidx.recyclerview.widget.AdapterHelper) o0).consumeUpdatesInOnePass();
                    o0 = ((api.androidx.recyclerview.widget.RecyclerView) self).mState;
                    o1 = ((api.androidx.recyclerview.widget.RecyclerView) self).mAdapter;
                    i1 = ((api.androidx.recyclerview.widget.RecyclerView$Adapter) o1).getItemCount();
                    ((api.androidx.recyclerview.widget.RecyclerView$State) o0).mItemCount = i1;
                    o0 = ((api.androidx.recyclerview.widget.RecyclerView) self).mState;
                    i1 = 0;
                    o1 = null;
                    ((api.androidx.recyclerview.widget.RecyclerView$State) o0).mDeletedInvisibleItemCountSincePreviousLayout = i1;
                    ((api.androidx.recyclerview.widget.RecyclerView$State) o0).mInPreLayout = i1;
                    o2 = ((api.androidx.recyclerview.widget.RecyclerView) self).mLayout;
                    o3 = ((api.androidx.recyclerview.widget.RecyclerView) self).mRecycler;
                    ((api.androidx.recyclerview.widget.RecyclerView$LayoutManager) o2).onLayoutChildren(o3, o0);
                    o0 = ((api.androidx.recyclerview.widget.RecyclerView) self).mState;
                    ((api.androidx.recyclerview.widget.RecyclerView$State) o0).mStructureChanged = i1;
                    i2 = 0;
                    o2 = null;
                    ((api.androidx.recyclerview.widget.RecyclerView) self).mPendingSavedState = o2;
                    i2 = ((api.androidx.recyclerview.widget.RecyclerView$State) o0).mRunSimpleAnimations;
                    if (i2 == 0) { block = 3; continue; }
                case 1:
                    o2 = ((api.androidx.recyclerview.widget.RecyclerView) self).mItemAnimator;
                    if (o2 == null) { block = 3; continue; }
                case 2:
                    i2 = 1;
                    block = 4; continue;
                case 3:
                    i2 = i1;
                case 4:
                    ((api.androidx.recyclerview.widget.RecyclerView$State) o0).mRunSimpleAnimations = i2;
                    i2 = 4;
                    ((api.androidx.recyclerview.widget.RecyclerView$State) o0).mLayoutStep = i2;
                    ((api.androidx.recyclerview.widget.RecyclerView) self).onExitLayoutOrScroll();
                    ((api.androidx.recyclerview.widget.RecyclerView) self).stopInterceptRequestLayout(i1);
                    return;
            }
        }
    }

    /** dispatchLayoutStep3()V */
    public static void dispatchLayoutStep3(Object self) throws Throwable {
        Object o0 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o10 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i7 = 0, i8 = 0, i9 = 0;
        long l2 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.recyclerview.widget.RecyclerView) self).mState;
                    i1 = 4;
                    ((api.androidx.recyclerview.widget.RecyclerView$State) o0).assertLayoutStep(i1);
                    ((api.androidx.recyclerview.widget.RecyclerView) self).startInterceptRequestLayout();
                    ((api.androidx.recyclerview.widget.RecyclerView) self).onEnterLayoutOrScroll();
                    o0 = ((api.androidx.recyclerview.widget.RecyclerView) self).mState;
                    i1 = 1;
                    ((api.androidx.recyclerview.widget.RecyclerView$State) o0).mLayoutStep = i1;
                    i0 = ((api.androidx.recyclerview.widget.RecyclerView$State) o0).mRunSimpleAnimations;
                    if (i0 == 0) { block = 16; continue; }
                case 1:
                    o0 = ((api.androidx.recyclerview.widget.RecyclerView) self).mChildHelper;
                    i0 = ((api.androidx.recyclerview.widget.ChildHelper) o0).getChildCount();
                    i0 = i0 - i1;
                case 2:
                    if (i0 < 0) { block = 15; continue; }
                case 3:
                    o2 = ((api.androidx.recyclerview.widget.RecyclerView) self).mChildHelper;
                    o2 = ((api.androidx.recyclerview.widget.ChildHelper) o2).getChildAt(i0);
                    o5 = api.androidx.recyclerview.widget.RecyclerView.getChildViewHolderInt(o2);
                    i2 = ((api.androidx.recyclerview.widget.RecyclerView$ViewHolder) o5).shouldIgnore();
                    if (i2 == 0) { block = 5; continue; }
                case 4:
                    block = 14; continue;
                case 5:
                    l2 = ((api.androidx.recyclerview.widget.RecyclerView) self).getChangedHolderKey(o5);
                    o4 = ((api.androidx.recyclerview.widget.RecyclerView) self).mItemAnimator;
                    o6 = ((api.androidx.recyclerview.widget.RecyclerView) self).mState;
                    o4 = ((api.androidx.recyclerview.widget.RecyclerView$ItemAnimator) o4).recordPostLayoutInformation(o6, o5);
                    o6 = ((api.androidx.recyclerview.widget.RecyclerView) self).mViewInfoStore;
                    o6 = ((api.androidx.recyclerview.widget.ViewInfoStore) o6).getFromOldChangeHolders(l2);
                    if (o6 == null) { block = 13; continue; }
                case 6:
                    i7 = ((api.androidx.recyclerview.widget.RecyclerView$ViewHolder) o6).shouldIgnore();
                    if (i7 != 0) { block = 13; continue; }
                case 7:
                    o7 = ((api.androidx.recyclerview.widget.RecyclerView) self).mViewInfoStore;
                    i8 = ((api.androidx.recyclerview.widget.ViewInfoStore) o7).isDisappearing(o6);
                    o7 = ((api.androidx.recyclerview.widget.RecyclerView) self).mViewInfoStore;
                    i9 = ((api.androidx.recyclerview.widget.ViewInfoStore) o7).isDisappearing(o5);
                    if (i8 == 0) { block = 10; continue; }
                case 8:
                    if (o6 != o5) { block = 10; continue; }
                case 9:
                    o2 = ((api.androidx.recyclerview.widget.RecyclerView) self).mViewInfoStore;
                    ((api.androidx.recyclerview.widget.ViewInfoStore) o2).addToPostLayout(o5, o4);
                    block = 14; continue;
                case 10:
                    o7 = ((api.androidx.recyclerview.widget.RecyclerView) self).mViewInfoStore;
                    o7 = ((api.androidx.recyclerview.widget.ViewInfoStore) o7).popFromPreLayout(o6);
                    o10 = ((api.androidx.recyclerview.widget.RecyclerView) self).mViewInfoStore;
                    ((api.androidx.recyclerview.widget.ViewInfoStore) o10).addToPostLayout(o5, o4);
                    o4 = ((api.androidx.recyclerview.widget.RecyclerView) self).mViewInfoStore;
                    o10 = ((api.androidx.recyclerview.widget.ViewInfoStore) o4).popFromPostLayout(o5);
                    if (o7 != null) { block = 12; continue; }
                case 11:
                    ((api.androidx.recyclerview.widget.RecyclerView) self).handleMissingPreInfoForChangeError(l2, o5, o6);
                    block = 14; continue;
                case 12:
                    o3 = self;
                    o4 = o6;
                    o6 = o7;
                    o7 = o10;
                    ((api.androidx.recyclerview.widget.RecyclerView) o3).animateChange(o4, o5, o6, o7, i8, i9);
                    block = 14; continue;
                case 13:
                    o2 = ((api.androidx.recyclerview.widget.RecyclerView) self).mViewInfoStore;
                    ((api.androidx.recyclerview.widget.ViewInfoStore) o2).addToPostLayout(o5, o4);
                case 14:
                    i0 = i0 + -1;
                    block = 2; continue;
                case 15:
                    o0 = ((api.androidx.recyclerview.widget.RecyclerView) self).mViewInfoStore;
                    o2 = ((api.androidx.recyclerview.widget.RecyclerView) self).mViewInfoProcessCallback;
                    ((api.androidx.recyclerview.widget.ViewInfoStore) o0).process(o2);
                case 16:
                    o0 = ((api.androidx.recyclerview.widget.RecyclerView) self).mLayout;
                    o2 = ((api.androidx.recyclerview.widget.RecyclerView) self).mRecycler;
                    ((api.androidx.recyclerview.widget.RecyclerView$LayoutManager) o0).removeAndRecycleScrapInt(o2);
                    o0 = ((api.androidx.recyclerview.widget.RecyclerView) self).mState;
                    i2 = ((api.androidx.recyclerview.widget.RecyclerView$State) o0).mItemCount;
                    ((api.androidx.recyclerview.widget.RecyclerView$State) o0).mPreviousLayoutItemCount = i2;
                    i2 = 0;
                    o2 = null;
                    ((api.androidx.recyclerview.widget.RecyclerView) self).mDataSetHasChangedAfterLayout = i2;
                    ((api.androidx.recyclerview.widget.RecyclerView) self).mDispatchItemsChangedEvent = i2;
                    ((api.androidx.recyclerview.widget.RecyclerView$State) o0).mRunSimpleAnimations = i2;
                    ((api.androidx.recyclerview.widget.RecyclerView$State) o0).mRunPredictiveAnimations = i2;
                    o0 = ((api.androidx.recyclerview.widget.RecyclerView) self).mLayout;
                    ((api.androidx.recyclerview.widget.RecyclerView$LayoutManager) o0).mRequestedSimpleAnimations = i2;
                    o0 = ((api.androidx.recyclerview.widget.RecyclerView) self).mRecycler;
                    o0 = ((api.androidx.recyclerview.widget.RecyclerView$Recycler) o0).mChangedScrap;
                    if (o0 == null) { block = 18; continue; }
                case 17:
                    ((api.java.util.ArrayList) o0).clear();
                case 18:
                    o0 = ((api.androidx.recyclerview.widget.RecyclerView) self).mLayout;
                    i3 = ((api.androidx.recyclerview.widget.RecyclerView$LayoutManager) o0).mPrefetchMaxObservedInInitialPrefetch;
                    if (i3 == 0) { block = 20; continue; }
                case 19:
                    ((api.androidx.recyclerview.widget.RecyclerView$LayoutManager) o0).mPrefetchMaxCountObserved = i2;
                    ((api.androidx.recyclerview.widget.RecyclerView$LayoutManager) o0).mPrefetchMaxObservedInInitialPrefetch = i2;
                    o0 = ((api.androidx.recyclerview.widget.RecyclerView) self).mRecycler;
                    ((api.androidx.recyclerview.widget.RecyclerView$Recycler) o0).updateViewCacheSize();
                case 20:
                    o0 = ((api.androidx.recyclerview.widget.RecyclerView) self).mLayout;
                    o3 = ((api.androidx.recyclerview.widget.RecyclerView) self).mState;
                    ((api.androidx.recyclerview.widget.RecyclerView$LayoutManager) o0).onLayoutCompleted(o3);
                    ((api.androidx.recyclerview.widget.RecyclerView) self).onExitLayoutOrScroll();
                    ((api.androidx.recyclerview.widget.RecyclerView) self).stopInterceptRequestLayout(i2);
                    o0 = ((api.androidx.recyclerview.widget.RecyclerView) self).mViewInfoStore;
                    ((api.androidx.recyclerview.widget.ViewInfoStore) o0).clear();
                    o0 = ((api.androidx.recyclerview.widget.RecyclerView) self).mMinMaxLayoutPositions;
                    i3 = ((int[]) o0)[i2];
                    i0 = ((int[]) o0)[i1];
                    i0 = ((api.androidx.recyclerview.widget.RecyclerView) self).didChildRangeChange(i3, i0);
                    if (i0 == 0) { block = 22; continue; }
                case 21:
                    ((api.androidx.recyclerview.widget.RecyclerView) self).dispatchOnScrolled(i2, i2);
                case 22:
                    ((api.androidx.recyclerview.widget.RecyclerView) self).recoverFocusFromState();
                    ((api.androidx.recyclerview.widget.RecyclerView) self).resetFocusInfo();
                    return;
            }
        }
    }

    /** dispatchToOnItemTouchListeners(Landroid/view/MotionEvent;)Z */
    public static int dispatchToOnItemTouchListeners(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.recyclerview.widget.RecyclerView) self).mInterceptingOnItemTouchListener;
                    if (o0 != null) { block = 4; continue; }
                case 1:
                    i0 = ((api.android.view.MotionEvent) arg1).getAction();
                    if (i0 != 0) { block = 3; continue; }
                case 2:
                    iA1 = 0;
                    arg1 = null;
                    return iA1;
                case 3:
                    iA1 = ((api.androidx.recyclerview.widget.RecyclerView) self).findInterceptingOnItemTouchListener(arg1);
                    return iA1;
                case 4:
                    ((api.androidx.recyclerview.widget.RecyclerView$OnItemTouchListener) o0).onTouchEvent(self, arg1);
                    iA1 = ((api.android.view.MotionEvent) arg1).getAction();
                    i0 = 3;
                    i1 = 1;
                    if (iA1 == i0) { block = 6; continue; }
                case 5:
                    if (iA1 != i1) { block = 7; continue; }
                case 6:
                    iA1 = 0;
                    arg1 = null;
                    ((api.androidx.recyclerview.widget.RecyclerView) self).mInterceptingOnItemTouchListener = arg1;
                case 7:
                    return i1;
            }
        }
    }

    /** findInterceptingOnItemTouchListener(Landroid/view/MotionEvent;)Z */
    public static int findInterceptingOnItemTouchListener(Object self, Object arg1) throws Throwable {
        Object o1 = null, o2 = null, o4 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i5 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.android.view.MotionEvent) arg1).getAction();
                    o1 = ((api.androidx.recyclerview.widget.RecyclerView) self).mOnItemTouchListeners;
                    i1 = ((api.java.util.ArrayList) o1).size();
                    i2 = 0;
                    o2 = null;
                    i3 = i2;
                case 1:
                    if (i3 >= i1) { block = 6; continue; }
                case 2:
                    o4 = ((api.androidx.recyclerview.widget.RecyclerView) self).mOnItemTouchListeners;
                    o4 = ((api.java.util.ArrayList) o4).get(i3);
                    o4 = bridge.Runtime.cast(o4, api.androidx.recyclerview.widget.RecyclerView$OnItemTouchListener.class);
                    i5 = ((api.androidx.recyclerview.widget.RecyclerView$OnItemTouchListener) o4).onInterceptTouchEvent(self, arg1);
                    if (i5 == 0) { block = 5; continue; }
                case 3:
                    i5 = 3;
                    if (i0 == i5) { block = 5; continue; }
                case 4:
                    ((api.androidx.recyclerview.widget.RecyclerView) self).mInterceptingOnItemTouchListener = o4;
                    iA1 = 1;
                    return iA1;
                case 5:
                    i3 = i3 + 1;
                    block = 1; continue;
                case 6:
                    return i2;
            }
        }
    }

    /** findMinMaxChildLayoutPositions([I)V */
    public static void findMinMaxChildLayoutPositions(Object self, Object arg1) throws Throwable {
        Object o0 = null, o2 = null, o6 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.recyclerview.widget.RecyclerView) self).mChildHelper;
                    i0 = ((api.androidx.recyclerview.widget.ChildHelper) o0).getChildCount();
                    i1 = 1;
                    i2 = 0;
                    o2 = null;
                    if (i0 != 0) { block = 2; continue; }
                case 1:
                    i0 = -1;
                    ((int[]) arg1)[i2] = i0;
                    ((int[]) arg1)[i1] = i0;
                    return;
                case 2:
                    i3 = 0x7fffffff;
                    i4 = -2147483648;
                    i5 = i2;
                case 3:
                    if (i5 >= i0) { block = 11; continue; }
                case 4:
                    o6 = ((api.androidx.recyclerview.widget.RecyclerView) self).mChildHelper;
                    o6 = ((api.androidx.recyclerview.widget.ChildHelper) o6).getChildAt(i5);
                    o6 = api.androidx.recyclerview.widget.RecyclerView.getChildViewHolderInt(o6);
                    i7 = ((api.androidx.recyclerview.widget.RecyclerView$ViewHolder) o6).shouldIgnore();
                    if (i7 == 0) { block = 6; continue; }
                case 5:
                    block = 10; continue;
                case 6:
                    i6 = ((api.androidx.recyclerview.widget.RecyclerView$ViewHolder) o6).getLayoutPosition();
                    if (i6 >= i3) { block = 8; continue; }
                case 7:
                    i3 = i6;
                case 8:
                    if (i6 <= i4) { block = 10; continue; }
                case 9:
                    i4 = i6;
                case 10:
                    i5 = i5 + 1;
                    block = 3; continue;
                case 11:
                    ((int[]) arg1)[i2] = i3;
                    ((int[]) arg1)[i1] = i4;
                    return;
            }
        }
    }

    /** findNestedRecyclerView(Landroid/view/View;)Landroidx/recyclerview/widget/RecyclerView; */
    public static Object findNestedRecyclerView(Object arg1) throws Throwable {
        Object o1 = null, o2 = null, o3 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = (arg1 instanceof api.android.view.ViewGroup ? 1 : 0);
                    i1 = 0;
                    o1 = null;
                    if (i0 != 0) { block = 2; continue; }
                case 1:
                    return o1;
                case 2:
                    i0 = (arg1 instanceof api.androidx.recyclerview.widget.RecyclerView ? 1 : 0);
                    if (i0 == 0) { block = 4; continue; }
                case 3:
                    arg1 = bridge.Runtime.cast(arg1, api.androidx.recyclerview.widget.RecyclerView.class);
                    return arg1;
                case 4:
                    arg1 = bridge.Runtime.cast(arg1, api.android.view.ViewGroup.class);
                    i0 = ((api.android.view.ViewGroup) arg1).getChildCount();
                    i2 = 0;
                    o2 = null;
                case 5:
                    if (i2 >= i0) { block = 9; continue; }
                case 6:
                    o3 = ((api.android.view.ViewGroup) arg1).getChildAt(i2);
                    o3 = api.androidx.recyclerview.widget.RecyclerView.findNestedRecyclerView(o3);
                    if (o3 == null) { block = 8; continue; }
                case 7:
                    return o3;
                case 8:
                    i2 = i2 + 1;
                    block = 5; continue;
                case 9:
                    return o1;
            }
        }
    }

    /** findNextViewToFocus()Landroid/view/View; */
    public static Object findNextViewToFocus(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null;
        int i0 = 0, i1 = 0, i2 = 0, i4 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.recyclerview.widget.RecyclerView) self).mState;
                    i1 = ((api.androidx.recyclerview.widget.RecyclerView$State) o0).mFocusedItemPosition;
                    i2 = -1;
                    if (i1 == i2) { block = 2; continue; }
                case 1:
                    block = 3; continue;
                case 2:
                    i1 = 0;
                    o1 = null;
                case 3:
                    i0 = ((api.androidx.recyclerview.widget.RecyclerView$State) o0).getItemCount();
                    i2 = i1;
                case 4:
                    if (i2 >= i0) { block = 10; continue; }
                case 5:
                    o3 = ((api.androidx.recyclerview.widget.RecyclerView) self).findViewHolderForAdapterPosition(i2);
                    if (o3 != null) { block = 7; continue; }
                case 6:
                    block = 10; continue;
                case 7:
                    o4 = ((api.androidx.recyclerview.widget.RecyclerView$ViewHolder) o3).itemView;
                    i4 = ((api.android.view.View) o4).hasFocusable();
                    if (i4 == 0) { block = 9; continue; }
                case 8:
                    o0 = ((api.androidx.recyclerview.widget.RecyclerView$ViewHolder) o3).itemView;
                    return o0;
                case 9:
                    i2 = i2 + 1;
                    block = 4; continue;
                case 10:
                    i0 = api.java.lang.Math.min(i0, i1);
                    i0 = i0 + -1;
                case 11:
                    i1 = 0;
                    o1 = null;
                    if (i0 < 0) { block = 17; continue; }
                case 12:
                    o2 = ((api.androidx.recyclerview.widget.RecyclerView) self).findViewHolderForAdapterPosition(i0);
                    if (o2 != null) { block = 14; continue; }
                case 13:
                    return o1;
                case 14:
                    o1 = ((api.androidx.recyclerview.widget.RecyclerView$ViewHolder) o2).itemView;
                    i1 = ((api.android.view.View) o1).hasFocusable();
                    if (i1 == 0) { block = 16; continue; }
                case 15:
                    o0 = ((api.androidx.recyclerview.widget.RecyclerView$ViewHolder) o2).itemView;
                    return o0;
                case 16:
                    i0 = i0 + -1;
                    block = 11; continue;
                case 17:
                    return o1;
            }
        }
    }

    /** getChildViewHolderInt(Landroid/view/View;)Landroidx/recyclerview/widget/RecyclerView$ViewHolder; */
    public static Object getChildViewHolderInt(Object arg1) throws Throwable {
        int iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 != null) { block = 2; continue; }
                case 1:
                    iA0 = 0;
                    arg1 = null;
                    return arg1;
                case 2:
                    arg1 = ((api.android.view.View) arg1).getLayoutParams();
                    arg1 = bridge.Runtime.cast(arg1, api.androidx.recyclerview.widget.RecyclerView$LayoutParams.class);
                    arg1 = ((api.androidx.recyclerview.widget.RecyclerView$LayoutParams) arg1).mViewHolder;
                    return arg1;
            }
        }
    }

    /** getDecoratedBoundsWithMarginsInt(Landroid/view/View;Landroid/graphics/Rect;)V */
    public static void getDecoratedBoundsWithMarginsInt(Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, iA0 = 0;
        o0 = ((api.android.view.View) arg1).getLayoutParams();
        o0 = bridge.Runtime.cast(o0, api.androidx.recyclerview.widget.RecyclerView$LayoutParams.class);
        o1 = ((api.androidx.recyclerview.widget.RecyclerView$LayoutParams) o0).mDecorInsets;
        i2 = ((api.android.view.View) arg1).getLeft();
        i3 = ((api.android.graphics.Rect) o1).left;
        i2 = i2 - i3;
        i3 = ((api.android.view.ViewGroup$MarginLayoutParams) o0).leftMargin;
        i2 = i2 - i3;
        i3 = ((api.android.view.View) arg1).getTop();
        i4 = ((api.android.graphics.Rect) o1).top;
        i3 = i3 - i4;
        i4 = ((api.android.view.ViewGroup$MarginLayoutParams) o0).topMargin;
        i3 = i3 - i4;
        i4 = ((api.android.view.View) arg1).getRight();
        i5 = ((api.android.graphics.Rect) o1).right;
        i4 = i4 + i5;
        i5 = ((api.android.view.ViewGroup$MarginLayoutParams) o0).rightMargin;
        i4 = i4 + i5;
        iA0 = ((api.android.view.View) arg1).getBottom();
        i1 = ((api.android.graphics.Rect) o1).bottom;
        iA0 = iA0 + i1;
        i0 = ((api.android.view.ViewGroup$MarginLayoutParams) o0).bottomMargin;
        iA0 = iA0 + i0;
        ((api.android.graphics.Rect) arg2).set(i2, i3, i4, iA0);
        return;
    }

    /** getDeepestFocusedViewWithId(Landroid/view/View;)I */
    public static int getDeepestFocusedViewWithId(Object self, Object arg1) throws Throwable {
        int i0 = 0, i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.android.view.View) arg1).getId();
                case 1:
                    i1 = ((api.android.view.View) arg1).isFocused();
                    if (i1 != 0) { block = 6; continue; }
                case 2:
                    i1 = (arg1 instanceof api.android.view.ViewGroup ? 1 : 0);
                    if (i1 == 0) { block = 6; continue; }
                case 3:
                    i1 = ((api.android.view.View) arg1).hasFocus();
                    if (i1 == 0) { block = 6; continue; }
                case 4:
                    arg1 = bridge.Runtime.cast(arg1, api.android.view.ViewGroup.class);
                    arg1 = ((api.android.view.ViewGroup) arg1).getFocusedChild();
                    i1 = ((api.android.view.View) arg1).getId();
                    i2 = -1;
                    if (i1 == i2) { block = 1; continue; }
                case 5:
                    i0 = ((api.android.view.View) arg1).getId();
                    block = 1; continue;
                case 6:
                    return i0;
            }
        }
    }

    /** getFullClassName(Landroid/content/Context;Ljava/lang/String;)Ljava/lang/String; */
    public static Object getFullClassName(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 0;
                    o0 = null;
                    i0 = ((api.java.lang.String) arg2).charAt(i0);
                    i1 = 46;
                    if (i0 != i1) { block = 2; continue; }
                case 1:
                    o0 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o0).$init();
                    arg1 = ((api.android.content.Context) arg1).getPackageName();
                    ((api.java.lang.StringBuilder) o0).append(arg1);
                    ((api.java.lang.StringBuilder) o0).append(arg2);
                    arg1 = ((api.java.lang.StringBuilder) o0).$toString();
                    return arg1;
                case 2:
                    arg1 = ".";
                    iA1 = ((api.java.lang.String) arg2).contains(arg1);
                    if (iA1 == 0) { block = 4; continue; }
                case 3:
                    return arg2;
                case 4:
                    arg1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) arg1).$init();
                    o0 = api.androidx.recyclerview.widget.RecyclerView.class;
                    o0 = ((api.java.lang.Class) o0).getPackage();
                    o0 = ((api.java.lang.Package) o0).getName();
                    ((api.java.lang.StringBuilder) arg1).append(o0);
                    ((api.java.lang.StringBuilder) arg1).append$3(i1);
                    ((api.java.lang.StringBuilder) arg1).append(arg2);
                    arg1 = ((api.java.lang.StringBuilder) arg1).$toString();
                    return arg1;
            }
        }
    }

    /** getScrollingChildHelper()Landroidx/core/view/NestedScrollingChildHelper; */
    public static Object getScrollingChildHelper(Object self) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.recyclerview.widget.RecyclerView) self).mScrollingChildHelper;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    o0 = api.androidx.core.view.NestedScrollingChildHelper.$allocate();
                    ((api.androidx.core.view.NestedScrollingChildHelper) o0).$init(self);
                    ((api.androidx.recyclerview.widget.RecyclerView) self).mScrollingChildHelper = o0;
                case 2:
                    o0 = ((api.androidx.recyclerview.widget.RecyclerView) self).mScrollingChildHelper;
                    return o0;
            }
        }
    }

    /** handleMissingPreInfoForChangeError(JLandroidx/recyclerview/widget/RecyclerView$ViewHolder;Landroidx/recyclerview/widget/RecyclerView$ViewHolder;)V */
    public static void handleMissingPreInfoForChangeError(Object self, long arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, oA1 = null, oA2 = null;
        int i0 = 0, i1 = 0, i3 = 0, iA1 = 0;
        long l3 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.recyclerview.widget.RecyclerView) self).mChildHelper;
                    i0 = ((api.androidx.recyclerview.widget.ChildHelper) o0).getChildCount();
                    i1 = 0;
                    o1 = null;
                case 1:
                    if (i1 >= i0) { block = 10; continue; }
                case 2:
                    o2 = ((api.androidx.recyclerview.widget.RecyclerView) self).mChildHelper;
                    o2 = ((api.androidx.recyclerview.widget.ChildHelper) o2).getChildAt(i1);
                    o2 = api.androidx.recyclerview.widget.RecyclerView.getChildViewHolderInt(o2);
                    if (o2 != arg2) { block = 4; continue; }
                case 3:
                    block = 9; continue;
                case 4:
                    l3 = ((api.androidx.recyclerview.widget.RecyclerView) self).getChangedHolderKey(o2);
                    i3 = Long.compare(l3, arg1);
                    if (i3 != 0) { block = 9; continue; }
                case 5:
                    oA1 = ((api.androidx.recyclerview.widget.RecyclerView) self).mAdapter;
                    oA2 = " \n View Holder 2:";
                    if (oA1 == null) { block = 8; continue; }
                case 6:
                    iA1 = ((api.androidx.recyclerview.widget.RecyclerView$Adapter) oA1).hasStableIds();
                    if (iA1 == 0) { block = 8; continue; }
                case 7:
                    oA1 = api.java.lang.IllegalStateException.$allocate();
                    arg3 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) arg3).$init();
                    o0 = "Two different ViewHolders have the same stable ID. Stable IDs in your adapter MUST BE unique and SHOULD NOT change.\n ViewHolder 1:";
                    ((api.java.lang.StringBuilder) arg3).append(o0);
                    ((api.java.lang.StringBuilder) arg3).append$2(o2);
                    ((api.java.lang.StringBuilder) arg3).append(oA2);
                    ((api.java.lang.StringBuilder) arg3).append$2(arg2);
                    oA2 = ((api.androidx.recyclerview.widget.RecyclerView) self).exceptionLabel();
                    ((api.java.lang.StringBuilder) arg3).append(oA2);
                    oA2 = ((api.java.lang.StringBuilder) arg3).$toString();
                    ((api.java.lang.IllegalStateException) oA1).$init(oA2);
                    throw (Throwable) oA1;
                case 8:
                    oA1 = api.java.lang.IllegalStateException.$allocate();
                    arg3 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) arg3).$init();
                    o0 = "Two different ViewHolders have the same change ID. This might happen due to inconsistent Adapter update events or if the LayoutManager lays out the same View multiple times.\n ViewHolder 1:";
                    ((api.java.lang.StringBuilder) arg3).append(o0);
                    ((api.java.lang.StringBuilder) arg3).append$2(o2);
                    ((api.java.lang.StringBuilder) arg3).append(oA2);
                    ((api.java.lang.StringBuilder) arg3).append$2(arg2);
                    oA2 = ((api.androidx.recyclerview.widget.RecyclerView) self).exceptionLabel();
                    ((api.java.lang.StringBuilder) arg3).append(oA2);
                    oA2 = ((api.java.lang.StringBuilder) arg3).$toString();
                    ((api.java.lang.IllegalStateException) oA1).$init(oA2);
                    throw (Throwable) oA1;
                case 9:
                    i1 = i1 + 1;
                    block = 1; continue;
                case 10:
                    oA1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) oA1).$init();
                    oA2 = "Problem while matching changed view holders with the newones. The pre-layout information for the change holder ";
                    ((api.java.lang.StringBuilder) oA1).append(oA2);
                    ((api.java.lang.StringBuilder) oA1).append$2(arg3);
                    oA2 = " cannot be found but it is necessary for ";
                    ((api.java.lang.StringBuilder) oA1).append(oA2);
                    ((api.java.lang.StringBuilder) oA1).append$2(arg2);
                    oA2 = ((api.androidx.recyclerview.widget.RecyclerView) self).exceptionLabel();
                    ((api.java.lang.StringBuilder) oA1).append(oA2);
                    oA1 = ((api.java.lang.StringBuilder) oA1).$toString();
                    oA2 = "RecyclerView";
                    api.io.sentry.android.core.SentryLogcatAdapter.d(oA2, oA1);
                    return;
            }
        }
    }

    /** hasUpdatedView()Z */
    public static int hasUpdatedView(Object self) throws Throwable {
        Object o0 = null, o1 = null, o3 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.recyclerview.widget.RecyclerView) self).mChildHelper;
                    i0 = ((api.androidx.recyclerview.widget.ChildHelper) o0).getChildCount();
                    i1 = 0;
                    o1 = null;
                    i2 = i1;
                case 1:
                    if (i2 >= i0) { block = 8; continue; }
                case 2:
                    o3 = ((api.androidx.recyclerview.widget.RecyclerView) self).mChildHelper;
                    o3 = ((api.androidx.recyclerview.widget.ChildHelper) o3).getChildAt(i2);
                    o3 = api.androidx.recyclerview.widget.RecyclerView.getChildViewHolderInt(o3);
                    if (o3 == null) { block = 7; continue; }
                case 3:
                    i4 = ((api.androidx.recyclerview.widget.RecyclerView$ViewHolder) o3).shouldIgnore();
                    if (i4 == 0) { block = 5; continue; }
                case 4:
                    block = 7; continue;
                case 5:
                    i3 = ((api.androidx.recyclerview.widget.RecyclerView$ViewHolder) o3).isUpdated();
                    if (i3 == 0) { block = 7; continue; }
                case 6:
                    i0 = 1;
                    return i0;
                case 7:
                    i2 = i2 + 1;
                    block = 1; continue;
                case 8:
                    return i1;
            }
        }
    }

    /** initAutofill()V */
    public static void initAutofill(Object self) throws Throwable {
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = api.androidx.core.view.ViewCompat.getImportantForAutofill(self);
                    if (i0 != 0) { block = 2; continue; }
                case 1:
                    i0 = 8;
                    api.androidx.core.view.ViewCompat.setImportantForAutofill(self, i0);
                case 2:
                    return;
            }
        }
    }

    /** initChildrenHelper()V */
    public static void initChildrenHelper(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = api.androidx.recyclerview.widget.ChildHelper.$allocate();
        o1 = api.androidx.recyclerview.widget.RecyclerView$5.$allocate();
        ((api.androidx.recyclerview.widget.RecyclerView$5) o1).$init(self);
        ((api.androidx.recyclerview.widget.ChildHelper) o0).$init(o1);
        ((api.androidx.recyclerview.widget.RecyclerView) self).mChildHelper = o0;
        return;
    }

    /** isPreferredNextFocus(Landroid/view/View;Landroid/view/View;I)Z */
    public static int isPreferredNextFocus(Object self, Object arg1, Object arg2, int arg3) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o4 = null, oA3 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0, i8 = 0, iA1 = 0, iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 0;
                    o0 = null;
                    if (arg2 == null) { block = 58; continue; }
                case 1:
                    if (arg2 != self) { block = 3; continue; }
                case 2:
                    block = 58; continue;
                case 3:
                    o1 = ((api.androidx.recyclerview.widget.RecyclerView) self).findContainingItemView(arg2);
                    if (o1 != null) { block = 5; continue; }
                case 4:
                    return i0;
                case 5:
                    i1 = 1;
                    if (arg1 != null) { block = 7; continue; }
                case 6:
                    return i1;
                case 7:
                    o2 = ((api.androidx.recyclerview.widget.RecyclerView) self).findContainingItemView(arg1);
                    if (o2 != null) { block = 9; continue; }
                case 8:
                    return i1;
                case 9:
                    o2 = ((api.androidx.recyclerview.widget.RecyclerView) self).mTempRect;
                    i3 = ((api.android.view.View) arg1).getWidth();
                    i4 = ((api.android.view.View) arg1).getHeight();
                    ((api.android.graphics.Rect) o2).set(i0, i0, i3, i4);
                    o2 = ((api.androidx.recyclerview.widget.RecyclerView) self).mTempRect2;
                    i3 = ((api.android.view.View) arg2).getWidth();
                    i4 = ((api.android.view.View) arg2).getHeight();
                    ((api.android.graphics.Rect) o2).set(i0, i0, i3, i4);
                    o2 = ((api.androidx.recyclerview.widget.RecyclerView) self).mTempRect;
                    ((api.android.view.ViewGroup) self).offsetDescendantRectToMyCoords(arg1, o2);
                    arg1 = ((api.androidx.recyclerview.widget.RecyclerView) self).mTempRect2;
                    ((api.android.view.ViewGroup) self).offsetDescendantRectToMyCoords(arg2, arg1);
                    arg1 = ((api.androidx.recyclerview.widget.RecyclerView) self).mLayout;
                    iA1 = ((api.androidx.recyclerview.widget.RecyclerView$LayoutManager) arg1).getLayoutDirection();
                    iA2 = -1;
                    if (iA1 != i1) { block = 11; continue; }
                case 10:
                    iA1 = iA2;
                    block = 12; continue;
                case 11:
                    iA1 = i1;
                case 12:
                    o2 = ((api.androidx.recyclerview.widget.RecyclerView) self).mTempRect;
                    i3 = ((api.android.graphics.Rect) o2).left;
                    o4 = ((api.androidx.recyclerview.widget.RecyclerView) self).mTempRect2;
                    i5 = ((api.android.graphics.Rect) o4).left;
                    if (i3 < i5) { block = 14; continue; }
                case 13:
                    i6 = ((api.android.graphics.Rect) o2).right;
                    if (i6 > i5) { block = 16; continue; }
                case 14:
                    i6 = ((api.android.graphics.Rect) o2).right;
                    i7 = ((api.android.graphics.Rect) o4).right;
                    if (i6 >= i7) { block = 16; continue; }
                case 15:
                    i3 = i1;
                    block = 21; continue;
                case 16:
                    i6 = ((api.android.graphics.Rect) o2).right;
                    i7 = ((api.android.graphics.Rect) o4).right;
                    if (i6 > i7) { block = 18; continue; }
                case 17:
                    if (i3 < i7) { block = 20; continue; }
                case 18:
                    if (i3 <= i5) { block = 20; continue; }
                case 19:
                    i3 = iA2;
                    block = 21; continue;
                case 20:
                    i3 = i0;
                case 21:
                    i5 = ((api.android.graphics.Rect) o2).top;
                    i6 = ((api.android.graphics.Rect) o4).top;
                    if (i5 < i6) { block = 23; continue; }
                case 22:
                    i7 = ((api.android.graphics.Rect) o2).bottom;
                    if (i7 > i6) { block = 25; continue; }
                case 23:
                    i7 = ((api.android.graphics.Rect) o2).bottom;
                    i8 = ((api.android.graphics.Rect) o4).bottom;
                    if (i7 >= i8) { block = 25; continue; }
                case 24:
                    iA2 = i1;
                    block = 30; continue;
                case 25:
                    i2 = ((api.android.graphics.Rect) o2).bottom;
                    i4 = ((api.android.graphics.Rect) o4).bottom;
                    if (i2 > i4) { block = 27; continue; }
                case 26:
                    if (i5 < i4) { block = 29; continue; }
                case 27:
                    if (i5 <= i6) { block = 29; continue; }
                case 28:
                    block = 30; continue;
                case 29:
                    iA2 = i0;
                case 30:
                    if (arg3 == i1) { block = 54; continue; }
                case 31:
                    i2 = 2;
                    if (arg3 == i2) { block = 49; continue; }
                case 32:
                    iA1 = 17;
                    if (arg3 == iA1) { block = 46; continue; }
                case 33:
                    iA1 = 33;
                    if (arg3 == iA1) { block = 43; continue; }
                case 34:
                    iA1 = 66;
                    if (arg3 == iA1) { block = 40; continue; }
                case 35:
                    iA1 = 130;
                    if (arg3 != iA1) { block = 39; continue; }
                case 36:
                    if (iA2 <= 0) { block = 38; continue; }
                case 37:
                    i0 = i1;
                case 38:
                    return i0;
                case 39:
                    arg1 = api.java.lang.IllegalArgumentException.$allocate();
                    arg2 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) arg2).$init();
                    o0 = "Invalid direction: ";
                    ((api.java.lang.StringBuilder) arg2).append(o0);
                    ((api.java.lang.StringBuilder) arg2).append(arg3);
                    oA3 = ((api.androidx.recyclerview.widget.RecyclerView) self).exceptionLabel();
                    ((api.java.lang.StringBuilder) arg2).append(oA3);
                    arg2 = ((api.java.lang.StringBuilder) arg2).$toString();
                    ((api.java.lang.IllegalArgumentException) arg1).$init(arg2);
                    throw (Throwable) arg1;
                case 40:
                    if (i3 <= 0) { block = 42; continue; }
                case 41:
                    i0 = i1;
                case 42:
                    return i0;
                case 43:
                    if (iA2 >= 0) { block = 45; continue; }
                case 44:
                    i0 = i1;
                case 45:
                    return i0;
                case 46:
                    if (i3 >= 0) { block = 48; continue; }
                case 47:
                    i0 = i1;
                case 48:
                    return i0;
                case 49:
                    if (iA2 > 0) { block = 52; continue; }
                case 50:
                    if (iA2 != 0) { block = 53; continue; }
                case 51:
                    i3 = i3 * iA1;
                    if (i3 < 0) { block = 53; continue; }
                case 52:
                    i0 = i1;
                case 53:
                    return i0;
                case 54:
                    if (iA2 < 0) { block = 57; continue; }
                case 55:
                    if (iA2 != 0) { block = 58; continue; }
                case 56:
                    i3 = i3 * iA1;
                    if (i3 > 0) { block = 58; continue; }
                case 57:
                    i0 = i1;
                case 58:
                    return i0;
            }
        }
    }

    /** onPointerUp(Landroid/view/MotionEvent;)V */
    public static void onPointerUp(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0, i2 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.android.view.MotionEvent) arg1).getActionIndex();
                    i1 = ((api.android.view.MotionEvent) arg1).getPointerId(i0);
                    i2 = ((api.androidx.recyclerview.widget.RecyclerView) self).mScrollPointerId;
                    if (i1 != i2) { block = 5; continue; }
                case 1:
                    if (i0 != 0) { block = 3; continue; }
                case 2:
                    i0 = 1;
                    block = 4; continue;
                case 3:
                    i0 = 0;
                    o0 = null;
                case 4:
                    i1 = ((api.android.view.MotionEvent) arg1).getPointerId(i0);
                    ((api.androidx.recyclerview.widget.RecyclerView) self).mScrollPointerId = i1;
                    i1 = Float.floatToRawIntBits(((api.android.view.MotionEvent) arg1).getX(i0));
                    i2 = 0x3f000000;
                    i1 = Float.floatToRawIntBits(Float.intBitsToFloat(i1) + Float.intBitsToFloat(i2));
                    i1 = (int) Float.intBitsToFloat(i1);
                    ((api.androidx.recyclerview.widget.RecyclerView) self).mLastTouchX = i1;
                    ((api.androidx.recyclerview.widget.RecyclerView) self).mInitialTouchX = i1;
                    iA1 = Float.floatToRawIntBits(((api.android.view.MotionEvent) arg1).getY(i0));
                    iA1 = Float.floatToRawIntBits(Float.intBitsToFloat(iA1) + Float.intBitsToFloat(i2));
                    iA1 = (int) Float.intBitsToFloat(iA1);
                    ((api.androidx.recyclerview.widget.RecyclerView) self).mLastTouchY = iA1;
                    ((api.androidx.recyclerview.widget.RecyclerView) self).mInitialTouchY = iA1;
                case 5:
                    return;
            }
        }
    }

    /** predictiveItemAnimationsEnabled()Z */
    public static int predictiveItemAnimationsEnabled(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.recyclerview.widget.RecyclerView) self).mItemAnimator;
                    if (o0 == null) { block = 3; continue; }
                case 1:
                    o0 = ((api.androidx.recyclerview.widget.RecyclerView) self).mLayout;
                    i0 = ((api.androidx.recyclerview.widget.RecyclerView$LayoutManager) o0).supportsPredictiveItemAnimations();
                    if (i0 == 0) { block = 3; continue; }
                case 2:
                    i0 = 1;
                    block = 4; continue;
                case 3:
                    i0 = 0;
                    o0 = null;
                case 4:
                    return i0;
            }
        }
    }

    /** processAdapterUpdatesAndSetAnimationFlags()V */
    public static void processAdapterUpdatesAndSetAnimationFlags(Object self) throws Throwable {
        Object o0 = null, o2 = null, o3 = null, o4 = null, o5 = null;
        int i0 = 0, i1 = 0, i2 = 0, i4 = 0, i5 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.androidx.recyclerview.widget.RecyclerView) self).mDataSetHasChangedAfterLayout;
                    if (i0 == 0) { block = 3; continue; }
                case 1:
                    o0 = ((api.androidx.recyclerview.widget.RecyclerView) self).mAdapterHelper;
                    ((api.androidx.recyclerview.widget.AdapterHelper) o0).reset();
                    i0 = ((api.androidx.recyclerview.widget.RecyclerView) self).mDispatchItemsChangedEvent;
                    if (i0 == 0) { block = 3; continue; }
                case 2:
                    o0 = ((api.androidx.recyclerview.widget.RecyclerView) self).mLayout;
                    ((api.androidx.recyclerview.widget.RecyclerView$LayoutManager) o0).onItemsChanged(self);
                case 3:
                    i0 = ((api.androidx.recyclerview.widget.RecyclerView) self).predictiveItemAnimationsEnabled();
                    if (i0 == 0) { block = 5; continue; }
                case 4:
                    o0 = ((api.androidx.recyclerview.widget.RecyclerView) self).mAdapterHelper;
                    ((api.androidx.recyclerview.widget.AdapterHelper) o0).preProcess();
                    block = 6; continue;
                case 5:
                    o0 = ((api.androidx.recyclerview.widget.RecyclerView) self).mAdapterHelper;
                    ((api.androidx.recyclerview.widget.AdapterHelper) o0).consumeUpdatesInOnePass();
                case 6:
                    i0 = ((api.androidx.recyclerview.widget.RecyclerView) self).mItemsAddedOrRemoved;
                    i1 = 1;
                    i2 = 0;
                    o2 = null;
                    if (i0 != 0) { block = 10; continue; }
                case 7:
                    i0 = ((api.androidx.recyclerview.widget.RecyclerView) self).mItemsChanged;
                    if (i0 == 0) { block = 9; continue; }
                case 8:
                    block = 10; continue;
                case 9:
                    i0 = i2;
                    block = 11; continue;
                case 10:
                    i0 = i1;
                case 11:
                    o3 = ((api.androidx.recyclerview.widget.RecyclerView) self).mState;
                    i4 = ((api.androidx.recyclerview.widget.RecyclerView) self).mFirstLayoutComplete;
                    if (i4 == 0) { block = 19; continue; }
                case 12:
                    o4 = ((api.androidx.recyclerview.widget.RecyclerView) self).mItemAnimator;
                    if (o4 == null) { block = 19; continue; }
                case 13:
                    i4 = ((api.androidx.recyclerview.widget.RecyclerView) self).mDataSetHasChangedAfterLayout;
                    if (i4 != 0) { block = 16; continue; }
                case 14:
                    if (i0 != 0) { block = 16; continue; }
                case 15:
                    o5 = ((api.androidx.recyclerview.widget.RecyclerView) self).mLayout;
                    i5 = ((api.androidx.recyclerview.widget.RecyclerView$LayoutManager) o5).mRequestedSimpleAnimations;
                    if (i5 == 0) { block = 19; continue; }
                case 16:
                    if (i4 == 0) { block = 18; continue; }
                case 17:
                    o4 = ((api.androidx.recyclerview.widget.RecyclerView) self).mAdapter;
                    i4 = ((api.androidx.recyclerview.widget.RecyclerView$Adapter) o4).hasStableIds();
                    if (i4 == 0) { block = 19; continue; }
                case 18:
                    i4 = i1;
                    block = 20; continue;
                case 19:
                    i4 = i2;
                case 20:
                    ((api.androidx.recyclerview.widget.RecyclerView$State) o3).mRunSimpleAnimations = i4;
                    o3 = ((api.androidx.recyclerview.widget.RecyclerView) self).mState;
                    i4 = ((api.androidx.recyclerview.widget.RecyclerView$State) o3).mRunSimpleAnimations;
                    if (i4 == 0) { block = 25; continue; }
                case 21:
                    if (i0 == 0) { block = 25; continue; }
                case 22:
                    i0 = ((api.androidx.recyclerview.widget.RecyclerView) self).mDataSetHasChangedAfterLayout;
                    if (i0 != 0) { block = 25; continue; }
                case 23:
                    i0 = ((api.androidx.recyclerview.widget.RecyclerView) self).predictiveItemAnimationsEnabled();
                    if (i0 == 0) { block = 25; continue; }
                case 24:
                    block = 26; continue;
                case 25:
                    i1 = i2;
                case 26:
                    ((api.androidx.recyclerview.widget.RecyclerView$State) o3).mRunPredictiveAnimations = i1;
                    return;
            }
        }
    }

    /** pullGlows(FFFF)V */
    public static void pullGlows(Object self, float arg1, float arg2, float arg3, float arg4) throws Throwable {
        int bits1 = Float.floatToRawIntBits(arg1);
        int bits2 = Float.floatToRawIntBits(arg2);
        int bits3 = Float.floatToRawIntBits(arg3);
        int bits4 = Float.floatToRawIntBits(arg4);
        Object o0 = null, o1 = null, o2 = null, oA2 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 0;
                    o0 = null;
                    i1 = bridge.Runtime.cmpg(Float.intBitsToFloat(bits2), Float.intBitsToFloat(i0));
                    i2 = 1;
                    i3 = 0x3f800000;
                    if (i1 >= 0) { block = 2; continue; }
                case 1:
                    ((api.androidx.recyclerview.widget.RecyclerView) self).ensureLeftGlow();
                    o1 = ((api.androidx.recyclerview.widget.RecyclerView) self).mLeftGlow;
                    i4 = Float.floatToRawIntBits(-Float.intBitsToFloat(bits2));
                    i5 = ((api.android.view.View) self).getWidth();
                    i5 = Float.floatToRawIntBits((float) i5);
                    i4 = Float.floatToRawIntBits(Float.intBitsToFloat(i4) / Float.intBitsToFloat(i5));
                    i5 = ((api.android.view.View) self).getHeight();
                    i5 = Float.floatToRawIntBits((float) i5);
                    bits3 = Float.floatToRawIntBits(Float.intBitsToFloat(bits3) / Float.intBitsToFloat(i5));
                    bits3 = Float.floatToRawIntBits(Float.intBitsToFloat(i3) - Float.intBitsToFloat(bits3));
                    api.androidx.core.widget.EdgeEffectCompat.onPull(o1, Float.intBitsToFloat(i4), Float.intBitsToFloat(bits3));
                    block = 5; continue;
                case 2:
                    i1 = bridge.Runtime.cmpl(Float.intBitsToFloat(bits2), Float.intBitsToFloat(i0));
                    if (i1 <= 0) { block = 4; continue; }
                case 3:
                    ((api.androidx.recyclerview.widget.RecyclerView) self).ensureRightGlow();
                    o1 = ((api.androidx.recyclerview.widget.RecyclerView) self).mRightGlow;
                    i4 = ((api.android.view.View) self).getWidth();
                    i4 = Float.floatToRawIntBits((float) i4);
                    i4 = Float.floatToRawIntBits(Float.intBitsToFloat(bits2) / Float.intBitsToFloat(i4));
                    i5 = ((api.android.view.View) self).getHeight();
                    i5 = Float.floatToRawIntBits((float) i5);
                    bits3 = Float.floatToRawIntBits(Float.intBitsToFloat(bits3) / Float.intBitsToFloat(i5));
                    api.androidx.core.widget.EdgeEffectCompat.onPull(o1, Float.intBitsToFloat(i4), Float.intBitsToFloat(bits3));
                    block = 5; continue;
                case 4:
                    i2 = 0;
                    o2 = null;
                case 5:
                    bits3 = bridge.Runtime.cmpg(Float.intBitsToFloat(bits4), Float.intBitsToFloat(i0));
                    if (bits3 >= 0) { block = 7; continue; }
                case 6:
                    ((api.androidx.recyclerview.widget.RecyclerView) self).ensureTopGlow();
                    oA2 = ((api.androidx.recyclerview.widget.RecyclerView) self).mTopGlow;
                    bits3 = Float.floatToRawIntBits(-Float.intBitsToFloat(bits4));
                    bits4 = ((api.android.view.View) self).getHeight();
                    bits4 = Float.floatToRawIntBits((float) bits4);
                    bits3 = Float.floatToRawIntBits(Float.intBitsToFloat(bits3) / Float.intBitsToFloat(bits4));
                    bits4 = ((api.android.view.View) self).getWidth();
                    bits4 = Float.floatToRawIntBits((float) bits4);
                    bits1 = Float.floatToRawIntBits(Float.intBitsToFloat(bits1) / Float.intBitsToFloat(bits4));
                    api.androidx.core.widget.EdgeEffectCompat.onPull(oA2, Float.intBitsToFloat(bits3), Float.intBitsToFloat(bits1));
                    block = 12; continue;
                case 7:
                    bits3 = bridge.Runtime.cmpl(Float.intBitsToFloat(bits4), Float.intBitsToFloat(i0));
                    if (bits3 <= 0) { block = 9; continue; }
                case 8:
                    ((api.androidx.recyclerview.widget.RecyclerView) self).ensureBottomGlow();
                    oA2 = ((api.androidx.recyclerview.widget.RecyclerView) self).mBottomGlow;
                    bits3 = ((api.android.view.View) self).getHeight();
                    bits3 = Float.floatToRawIntBits((float) bits3);
                    bits4 = Float.floatToRawIntBits(Float.intBitsToFloat(bits4) / Float.intBitsToFloat(bits3));
                    bits3 = ((api.android.view.View) self).getWidth();
                    bits3 = Float.floatToRawIntBits((float) bits3);
                    bits1 = Float.floatToRawIntBits(Float.intBitsToFloat(bits1) / Float.intBitsToFloat(bits3));
                    i3 = Float.floatToRawIntBits(Float.intBitsToFloat(i3) - Float.intBitsToFloat(bits1));
                    api.androidx.core.widget.EdgeEffectCompat.onPull(oA2, Float.intBitsToFloat(bits4), Float.intBitsToFloat(i3));
                    block = 12; continue;
                case 9:
                    if (i2 != 0) { block = 12; continue; }
                case 10:
                    bits1 = bridge.Runtime.cmpl(Float.intBitsToFloat(bits2), Float.intBitsToFloat(i0));
                    if (bits1 != 0) { block = 12; continue; }
                case 11:
                    bits1 = bridge.Runtime.cmpl(Float.intBitsToFloat(bits4), Float.intBitsToFloat(i0));
                    if (bits1 == 0) { block = 13; continue; }
                case 12:
                    api.androidx.core.view.ViewCompat.postInvalidateOnAnimation(self);
                case 13:
                    return;
            }
        }
    }

    /** recoverFocusFromState()V */
    public static void recoverFocusFromState(Object self) throws Throwable {
        Object o0 = null, o1 = null, o4 = null, o5 = null;
        int i0 = 0, i1 = 0, i2 = 0, i4 = 0;
        long l0 = 0L, l2 = 0L, l4 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.androidx.recyclerview.widget.RecyclerView) self).mPreserveFocusAfterLayout;
                    if (i0 == 0) { block = 32; continue; }
                case 1:
                    o0 = ((api.androidx.recyclerview.widget.RecyclerView) self).mAdapter;
                    if (o0 == null) { block = 32; continue; }
                case 2:
                    i0 = ((api.android.view.View) self).hasFocus();
                    if (i0 == 0) { block = 32; continue; }
                case 3:
                    i0 = ((api.android.view.ViewGroup) self).getDescendantFocusability();
                    i1 = 0x60000;
                    if (i0 == i1) { block = 32; continue; }
                case 4:
                    i0 = ((api.android.view.ViewGroup) self).getDescendantFocusability();
                    i1 = 0x20000;
                    if (i0 != i1) { block = 7; continue; }
                case 5:
                    i0 = ((api.android.view.View) self).isFocused();
                    if (i0 == 0) { block = 7; continue; }
                case 6:
                    block = 32; continue;
                case 7:
                    i0 = ((api.android.view.View) self).isFocused();
                    if (i0 != 0) { block = 15; continue; }
                case 8:
                    o0 = ((api.android.view.ViewGroup) self).getFocusedChild();
                    i1 = api.androidx.recyclerview.widget.RecyclerView.IGNORE_DETACHED_FOCUSED_CHILD;
                    if (i1 == 0) { block = 13; continue; }
                case 9:
                    o1 = ((api.android.view.View) o0).getParent();
                    if (o1 == null) { block = 11; continue; }
                case 10:
                    i1 = ((api.android.view.View) o0).hasFocus();
                    if (i1 != 0) { block = 13; continue; }
                case 11:
                    o0 = ((api.androidx.recyclerview.widget.RecyclerView) self).mChildHelper;
                    i0 = ((api.androidx.recyclerview.widget.ChildHelper) o0).getChildCount();
                    if (i0 != 0) { block = 15; continue; }
                case 12:
                    ((api.android.view.View) self).requestFocus();
                    return;
                case 13:
                    o1 = ((api.androidx.recyclerview.widget.RecyclerView) self).mChildHelper;
                    i0 = ((api.androidx.recyclerview.widget.ChildHelper) o1).isHidden(o0);
                    if (i0 != 0) { block = 15; continue; }
                case 14:
                    return;
                case 15:
                    o0 = ((api.androidx.recyclerview.widget.RecyclerView) self).mState;
                    l0 = ((api.androidx.recyclerview.widget.RecyclerView$State) o0).mFocusedItemId;
                    l2 = -1L;
                    i0 = Long.compare(l0, l2);
                    i1 = 0;
                    o1 = null;
                    if (i0 == 0) { block = 18; continue; }
                case 16:
                    o0 = ((api.androidx.recyclerview.widget.RecyclerView) self).mAdapter;
                    i0 = ((api.androidx.recyclerview.widget.RecyclerView$Adapter) o0).hasStableIds();
                    if (i0 == 0) { block = 18; continue; }
                case 17:
                    o0 = ((api.androidx.recyclerview.widget.RecyclerView) self).mState;
                    l4 = ((api.androidx.recyclerview.widget.RecyclerView$State) o0).mFocusedItemId;
                    o0 = ((api.androidx.recyclerview.widget.RecyclerView) self).findViewHolderForItemId(l4);
                    block = 19; continue;
                case 18:
                    o0 = o1;
                case 19:
                    if (o0 == null) { block = 24; continue; }
                case 20:
                    o4 = ((api.androidx.recyclerview.widget.RecyclerView) self).mChildHelper;
                    o5 = ((api.androidx.recyclerview.widget.RecyclerView$ViewHolder) o0).itemView;
                    i4 = ((api.androidx.recyclerview.widget.ChildHelper) o4).isHidden(o5);
                    if (i4 != 0) { block = 24; continue; }
                case 21:
                    o4 = ((api.androidx.recyclerview.widget.RecyclerView$ViewHolder) o0).itemView;
                    i4 = ((api.android.view.View) o4).hasFocusable();
                    if (i4 != 0) { block = 23; continue; }
                case 22:
                    block = 24; continue;
                case 23:
                    o1 = ((api.androidx.recyclerview.widget.RecyclerView$ViewHolder) o0).itemView;
                    block = 26; continue;
                case 24:
                    o0 = ((api.androidx.recyclerview.widget.RecyclerView) self).mChildHelper;
                    i0 = ((api.androidx.recyclerview.widget.ChildHelper) o0).getChildCount();
                    if (i0 <= 0) { block = 26; continue; }
                case 25:
                    o1 = ((api.androidx.recyclerview.widget.RecyclerView) self).findNextViewToFocus();
                case 26:
                    if (o1 == null) { block = 32; continue; }
                case 27:
                    o0 = ((api.androidx.recyclerview.widget.RecyclerView) self).mState;
                    i0 = ((api.androidx.recyclerview.widget.RecyclerView$State) o0).mFocusedSubChildId;
                    l4 = (long) i0;
                    i2 = Long.compare(l4, l2);
                    if (i2 == 0) { block = 31; continue; }
                case 28:
                    o0 = ((api.android.view.View) o1).findViewById(i0);
                    if (o0 == null) { block = 31; continue; }
                case 29:
                    i2 = ((api.android.view.View) o0).isFocusable();
                    if (i2 == 0) { block = 31; continue; }
                case 30:
                    o1 = o0;
                case 31:
                    ((api.android.view.View) o1).requestFocus();
                case 32:
                    return;
            }
        }
    }

    /** releaseGlows()V */
    public static void releaseGlows(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.recyclerview.widget.RecyclerView) self).mLeftGlow;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    ((api.android.widget.EdgeEffect) o0).onRelease();
                    o0 = ((api.androidx.recyclerview.widget.RecyclerView) self).mLeftGlow;
                    i0 = ((api.android.widget.EdgeEffect) o0).isFinished();
                    block = 3; continue;
                case 2:
                    i0 = 0;
                    o0 = null;
                case 3:
                    o1 = ((api.androidx.recyclerview.widget.RecyclerView) self).mTopGlow;
                    if (o1 == null) { block = 5; continue; }
                case 4:
                    ((api.android.widget.EdgeEffect) o1).onRelease();
                    o1 = ((api.androidx.recyclerview.widget.RecyclerView) self).mTopGlow;
                    i1 = ((api.android.widget.EdgeEffect) o1).isFinished();
                    i0 = i0 | i1;
                case 5:
                    o1 = ((api.androidx.recyclerview.widget.RecyclerView) self).mRightGlow;
                    if (o1 == null) { block = 7; continue; }
                case 6:
                    ((api.android.widget.EdgeEffect) o1).onRelease();
                    o1 = ((api.androidx.recyclerview.widget.RecyclerView) self).mRightGlow;
                    i1 = ((api.android.widget.EdgeEffect) o1).isFinished();
                    i0 = i0 | i1;
                case 7:
                    o1 = ((api.androidx.recyclerview.widget.RecyclerView) self).mBottomGlow;
                    if (o1 == null) { block = 9; continue; }
                case 8:
                    ((api.android.widget.EdgeEffect) o1).onRelease();
                    o1 = ((api.androidx.recyclerview.widget.RecyclerView) self).mBottomGlow;
                    i1 = ((api.android.widget.EdgeEffect) o1).isFinished();
                    i0 = i0 | i1;
                case 9:
                    if (i0 == 0) { block = 11; continue; }
                case 10:
                    api.androidx.core.view.ViewCompat.postInvalidateOnAnimation(self);
                case 11:
                    return;
            }
        }
    }

    /** requestChildOnScreen(Landroid/view/View;Landroid/view/View;)V */
    public static void requestChildOnScreen(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i9 = 0, i10 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg2 == null) { block = 2; continue; }
                case 1:
                    o0 = arg2;
                    block = 3; continue;
                case 2:
                    o0 = arg1;
                case 3:
                    o1 = ((api.androidx.recyclerview.widget.RecyclerView) self).mTempRect;
                    i2 = ((api.android.view.View) o0).getWidth();
                    i3 = ((api.android.view.View) o0).getHeight();
                    i4 = 0;
                    o4 = null;
                    ((api.android.graphics.Rect) o1).set(i4, i4, i2, i3);
                    o0 = ((api.android.view.View) o0).getLayoutParams();
                    i1 = (o0 instanceof api.androidx.recyclerview.widget.RecyclerView$LayoutParams ? 1 : 0);
                    if (i1 == 0) { block = 6; continue; }
                case 4:
                    o0 = bridge.Runtime.cast(o0, api.androidx.recyclerview.widget.RecyclerView$LayoutParams.class);
                    i1 = ((api.androidx.recyclerview.widget.RecyclerView$LayoutParams) o0).mInsetsDirty;
                    if (i1 != 0) { block = 6; continue; }
                case 5:
                    o0 = ((api.androidx.recyclerview.widget.RecyclerView$LayoutParams) o0).mDecorInsets;
                    o1 = ((api.androidx.recyclerview.widget.RecyclerView) self).mTempRect;
                    i2 = ((api.android.graphics.Rect) o1).left;
                    i3 = ((api.android.graphics.Rect) o0).left;
                    i2 = i2 - i3;
                    ((api.android.graphics.Rect) o1).left = i2;
                    i2 = ((api.android.graphics.Rect) o1).right;
                    i3 = ((api.android.graphics.Rect) o0).right;
                    i2 = i2 + i3;
                    ((api.android.graphics.Rect) o1).right = i2;
                    i2 = ((api.android.graphics.Rect) o1).top;
                    i3 = ((api.android.graphics.Rect) o0).top;
                    i2 = i2 - i3;
                    ((api.android.graphics.Rect) o1).top = i2;
                    i2 = ((api.android.graphics.Rect) o1).bottom;
                    i0 = ((api.android.graphics.Rect) o0).bottom;
                    i2 = i2 + i0;
                    ((api.android.graphics.Rect) o1).bottom = i2;
                case 6:
                    if (arg2 == null) { block = 8; continue; }
                case 7:
                    o0 = ((api.androidx.recyclerview.widget.RecyclerView) self).mTempRect;
                    ((api.android.view.ViewGroup) self).offsetDescendantRectToMyCoords(arg2, o0);
                    o0 = ((api.androidx.recyclerview.widget.RecyclerView) self).mTempRect;
                    ((api.android.view.ViewGroup) self).offsetRectIntoDescendantCoords(arg1, o0);
                case 8:
                    o5 = ((api.androidx.recyclerview.widget.RecyclerView) self).mLayout;
                    o8 = ((api.androidx.recyclerview.widget.RecyclerView) self).mTempRect;
                    i0 = ((api.androidx.recyclerview.widget.RecyclerView) self).mFirstLayoutComplete;
                    i1 = 1;
                    i9 = i0 ^ 1;
                    if (arg2 != null) { block = 10; continue; }
                case 9:
                    i10 = i1;
                    block = 11; continue;
                case 10:
                    i10 = i4;
                case 11:
                    o6 = self;
                    o7 = arg1;
                    ((api.androidx.recyclerview.widget.RecyclerView$LayoutManager) o5).requestChildRectangleOnScreen(o6, o7, o8, i9, i10);
                    return;
            }
        }
    }

    /** resetFocusInfo()V */
    public static void resetFocusInfo(Object self) throws Throwable {
        Object o0 = null;
        int i1 = 0;
        long l1 = 0L;
        o0 = ((api.androidx.recyclerview.widget.RecyclerView) self).mState;
        l1 = -1L;
        ((api.androidx.recyclerview.widget.RecyclerView$State) o0).mFocusedItemId = l1;
        i1 = -1;
        ((api.androidx.recyclerview.widget.RecyclerView$State) o0).mFocusedItemPosition = i1;
        ((api.androidx.recyclerview.widget.RecyclerView$State) o0).mFocusedSubChildId = i1;
        return;
    }

    /** resetScroll()V */
    public static void resetScroll(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.recyclerview.widget.RecyclerView) self).mVelocityTracker;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    ((api.android.view.VelocityTracker) o0).clear();
                case 2:
                    i0 = 0;
                    o0 = null;
                    ((api.androidx.recyclerview.widget.RecyclerView) self).stopNestedScroll(i0);
                    ((api.androidx.recyclerview.widget.RecyclerView) self).releaseGlows();
                    return;
            }
        }
    }

    /** saveFocusInfo()V */
    public static void saveFocusInfo(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        long l2 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.androidx.recyclerview.widget.RecyclerView) self).mPreserveFocusAfterLayout;
                    i1 = 0;
                    o1 = null;
                    if (i0 == 0) { block = 4; continue; }
                case 1:
                    i0 = ((api.android.view.View) self).hasFocus();
                    if (i0 == 0) { block = 4; continue; }
                case 2:
                    o0 = ((api.androidx.recyclerview.widget.RecyclerView) self).mAdapter;
                    if (o0 == null) { block = 4; continue; }
                case 3:
                    o0 = ((api.android.view.ViewGroup) self).getFocusedChild();
                    block = 5; continue;
                case 4:
                    o0 = o1;
                case 5:
                    if (o0 != null) { block = 7; continue; }
                case 6:
                    block = 8; continue;
                case 7:
                    o1 = ((api.androidx.recyclerview.widget.RecyclerView) self).findContainingViewHolder(o0);
                case 8:
                    if (o1 != null) { block = 10; continue; }
                case 9:
                    ((api.androidx.recyclerview.widget.RecyclerView) self).resetFocusInfo();
                    block = 19; continue;
                case 10:
                    o0 = ((api.androidx.recyclerview.widget.RecyclerView) self).mState;
                    o2 = ((api.androidx.recyclerview.widget.RecyclerView) self).mAdapter;
                    i2 = ((api.androidx.recyclerview.widget.RecyclerView$Adapter) o2).hasStableIds();
                    if (i2 == 0) { block = 12; continue; }
                case 11:
                    l2 = ((api.androidx.recyclerview.widget.RecyclerView$ViewHolder) o1).getItemId();
                    block = 13; continue;
                case 12:
                    l2 = -1L;
                case 13:
                    ((api.androidx.recyclerview.widget.RecyclerView$State) o0).mFocusedItemId = l2;
                    o0 = ((api.androidx.recyclerview.widget.RecyclerView) self).mState;
                    i2 = ((api.androidx.recyclerview.widget.RecyclerView) self).mDataSetHasChangedAfterLayout;
                    if (i2 == 0) { block = 15; continue; }
                case 14:
                    i2 = -1;
                    block = 18; continue;
                case 15:
                    i2 = ((api.androidx.recyclerview.widget.RecyclerView$ViewHolder) o1).isRemoved();
                    if (i2 == 0) { block = 17; continue; }
                case 16:
                    i2 = ((api.androidx.recyclerview.widget.RecyclerView$ViewHolder) o1).mOldPosition;
                    block = 18; continue;
                case 17:
                    i2 = ((api.androidx.recyclerview.widget.RecyclerView$ViewHolder) o1).getAdapterPosition();
                case 18:
                    ((api.androidx.recyclerview.widget.RecyclerView$State) o0).mFocusedItemPosition = i2;
                    o0 = ((api.androidx.recyclerview.widget.RecyclerView) self).mState;
                    o1 = ((api.androidx.recyclerview.widget.RecyclerView$ViewHolder) o1).itemView;
                    i1 = ((api.androidx.recyclerview.widget.RecyclerView) self).getDeepestFocusedViewWithId(o1);
                    ((api.androidx.recyclerview.widget.RecyclerView$State) o0).mFocusedSubChildId = i1;
                case 19:
                    return;
            }
        }
    }

    /** setAdapterInternal(Landroidx/recyclerview/widget/RecyclerView$Adapter;ZZ)V */
    public static void setAdapterInternal(Object self, Object arg1, int arg2, int arg3) throws Throwable {
        Object o0 = null, o1 = null, oA3 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.recyclerview.widget.RecyclerView) self).mAdapter;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    o1 = ((api.androidx.recyclerview.widget.RecyclerView) self).mObserver;
                    ((api.androidx.recyclerview.widget.RecyclerView$Adapter) o0).unregisterAdapterDataObserver(o1);
                    o0 = ((api.androidx.recyclerview.widget.RecyclerView) self).mAdapter;
                    ((api.androidx.recyclerview.widget.RecyclerView$Adapter) o0).onDetachedFromRecyclerView(self);
                case 2:
                    if (arg2 == 0) { block = 4; continue; }
                case 3:
                    if (arg3 == 0) { block = 5; continue; }
                case 4:
                    ((api.androidx.recyclerview.widget.RecyclerView) self).removeAndRecycleViews();
                case 5:
                    oA3 = ((api.androidx.recyclerview.widget.RecyclerView) self).mAdapterHelper;
                    ((api.androidx.recyclerview.widget.AdapterHelper) oA3).reset();
                    oA3 = ((api.androidx.recyclerview.widget.RecyclerView) self).mAdapter;
                    ((api.androidx.recyclerview.widget.RecyclerView) self).mAdapter = arg1;
                    if (arg1 == null) { block = 7; continue; }
                case 6:
                    o0 = ((api.androidx.recyclerview.widget.RecyclerView) self).mObserver;
                    ((api.androidx.recyclerview.widget.RecyclerView$Adapter) arg1).registerAdapterDataObserver(o0);
                    ((api.androidx.recyclerview.widget.RecyclerView$Adapter) arg1).onAttachedToRecyclerView(self);
                case 7:
                    arg1 = ((api.androidx.recyclerview.widget.RecyclerView) self).mLayout;
                    if (arg1 == null) { block = 9; continue; }
                case 8:
                    o0 = ((api.androidx.recyclerview.widget.RecyclerView) self).mAdapter;
                    ((api.androidx.recyclerview.widget.RecyclerView$LayoutManager) arg1).onAdapterChanged(oA3, o0);
                case 9:
                    arg1 = ((api.androidx.recyclerview.widget.RecyclerView) self).mRecycler;
                    o0 = ((api.androidx.recyclerview.widget.RecyclerView) self).mAdapter;
                    ((api.androidx.recyclerview.widget.RecyclerView$Recycler) arg1).onAdapterChanged(oA3, o0, arg2);
                    arg1 = ((api.androidx.recyclerview.widget.RecyclerView) self).mState;
                    arg2 = 1;
                    ((api.androidx.recyclerview.widget.RecyclerView$State) arg1).mStructureChanged = arg2;
                    return;
            }
        }
    }

    /** stopScrollersInternal()V */
    public static void stopScrollersInternal(Object self) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.recyclerview.widget.RecyclerView) self).mViewFlinger;
                    ((api.androidx.recyclerview.widget.RecyclerView$ViewFlinger) o0).stop();
                    o0 = ((api.androidx.recyclerview.widget.RecyclerView) self).mLayout;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    ((api.androidx.recyclerview.widget.RecyclerView$LayoutManager) o0).stopSmoothScroller();
                case 2:
                    return;
            }
        }
    }

    /** absorbGlows(II)V */
    public static void absorbGlows(Object self, int arg1, int arg2) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 >= 0) { block = 3; continue; }
                case 1:
                    ((api.androidx.recyclerview.widget.RecyclerView) self).ensureLeftGlow();
                    o0 = ((api.androidx.recyclerview.widget.RecyclerView) self).mLeftGlow;
                    i0 = ((api.android.widget.EdgeEffect) o0).isFinished();
                    if (i0 == 0) { block = 6; continue; }
                case 2:
                    o0 = ((api.androidx.recyclerview.widget.RecyclerView) self).mLeftGlow;
                    i1 = -arg1;
                    ((api.android.widget.EdgeEffect) o0).onAbsorb(i1);
                    block = 6; continue;
                case 3:
                    if (arg1 <= 0) { block = 6; continue; }
                case 4:
                    ((api.androidx.recyclerview.widget.RecyclerView) self).ensureRightGlow();
                    o0 = ((api.androidx.recyclerview.widget.RecyclerView) self).mRightGlow;
                    i0 = ((api.android.widget.EdgeEffect) o0).isFinished();
                    if (i0 == 0) { block = 6; continue; }
                case 5:
                    o0 = ((api.androidx.recyclerview.widget.RecyclerView) self).mRightGlow;
                    ((api.android.widget.EdgeEffect) o0).onAbsorb(arg1);
                case 6:
                    if (arg2 >= 0) { block = 9; continue; }
                case 7:
                    ((api.androidx.recyclerview.widget.RecyclerView) self).ensureTopGlow();
                    o0 = ((api.androidx.recyclerview.widget.RecyclerView) self).mTopGlow;
                    i0 = ((api.android.widget.EdgeEffect) o0).isFinished();
                    if (i0 == 0) { block = 12; continue; }
                case 8:
                    o0 = ((api.androidx.recyclerview.widget.RecyclerView) self).mTopGlow;
                    i1 = -arg2;
                    ((api.android.widget.EdgeEffect) o0).onAbsorb(i1);
                    block = 12; continue;
                case 9:
                    if (arg2 <= 0) { block = 12; continue; }
                case 10:
                    ((api.androidx.recyclerview.widget.RecyclerView) self).ensureBottomGlow();
                    o0 = ((api.androidx.recyclerview.widget.RecyclerView) self).mBottomGlow;
                    i0 = ((api.android.widget.EdgeEffect) o0).isFinished();
                    if (i0 == 0) { block = 12; continue; }
                case 11:
                    o0 = ((api.androidx.recyclerview.widget.RecyclerView) self).mBottomGlow;
                    ((api.android.widget.EdgeEffect) o0).onAbsorb(arg2);
                case 12:
                    if (arg1 != 0) { block = 14; continue; }
                case 13:
                    if (arg2 == 0) { block = 15; continue; }
                case 14:
                    api.androidx.core.view.ViewCompat.postInvalidateOnAnimation(self);
                case 15:
                    return;
            }
        }
    }

    /** addFocusables(Ljava/util/ArrayList;II)V */
    public static void addFocusables(Object self, Object arg1, int arg2, int arg3) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.recyclerview.widget.RecyclerView) self).mLayout;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    i0 = ((api.androidx.recyclerview.widget.RecyclerView$LayoutManager) o0).onAddFocusables(self, arg1, arg2, arg3);
                    if (i0 != 0) { block = 3; continue; }
                case 2:
                    ((api.android.view.ViewGroup) self).$parent$addFocusables(arg1, arg2, arg3);
                case 3:
                    return;
            }
        }
    }

    /** addItemDecoration(Landroidx/recyclerview/widget/RecyclerView$ItemDecoration;)V */
    public static void addItemDecoration(Object self, Object arg1) throws Throwable {
        int i0 = 0;
        i0 = -1;
        ((api.androidx.recyclerview.widget.RecyclerView) self).addItemDecoration(arg1, i0);
        return;
    }

    /** addItemDecoration(Landroidx/recyclerview/widget/RecyclerView$ItemDecoration;I)V */
    public static void addItemDecoration$2(Object self, Object arg1, int arg2) throws Throwable {
        Object o0 = null, o1 = null, oA2 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.recyclerview.widget.RecyclerView) self).mLayout;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    o1 = "Cannot add item decoration during a scroll  or layout";
                    ((api.androidx.recyclerview.widget.RecyclerView$LayoutManager) o0).assertNotInLayoutOrScroll(o1);
                case 2:
                    o0 = ((api.androidx.recyclerview.widget.RecyclerView) self).mItemDecorations;
                    i0 = ((api.java.util.ArrayList) o0).isEmpty();
                    if (i0 == 0) { block = 4; continue; }
                case 3:
                    i0 = 0;
                    o0 = null;
                    ((api.android.view.View) self).setWillNotDraw(i0);
                case 4:
                    if (arg2 >= 0) { block = 6; continue; }
                case 5:
                    oA2 = ((api.androidx.recyclerview.widget.RecyclerView) self).mItemDecorations;
                    ((api.java.util.ArrayList) oA2).add(arg1);
                    block = 7; continue;
                case 6:
                    o0 = ((api.androidx.recyclerview.widget.RecyclerView) self).mItemDecorations;
                    ((api.java.util.ArrayList) o0).add(arg2, arg1);
                case 7:
                    ((api.androidx.recyclerview.widget.RecyclerView) self).markItemDecorInsetsDirty();
                    ((api.androidx.recyclerview.widget.RecyclerView) self).requestLayout();
                    return;
            }
        }
    }

    /** addOnChildAttachStateChangeListener(Landroidx/recyclerview/widget/RecyclerView$OnChildAttachStateChangeListener;)V */
    public static void addOnChildAttachStateChangeListener(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.recyclerview.widget.RecyclerView) self).mOnChildAttachStateListeners;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    o0 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o0).$init();
                    ((api.androidx.recyclerview.widget.RecyclerView) self).mOnChildAttachStateListeners = o0;
                case 2:
                    o0 = ((api.androidx.recyclerview.widget.RecyclerView) self).mOnChildAttachStateListeners;
                    ((api.java.util.List) o0).add(arg1);
                    return;
            }
        }
    }

    /** addOnItemTouchListener(Landroidx/recyclerview/widget/RecyclerView$OnItemTouchListener;)V */
    public static void addOnItemTouchListener(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.recyclerview.widget.RecyclerView) self).mOnItemTouchListeners;
        ((api.java.util.ArrayList) o0).add(arg1);
        return;
    }

    /** addOnScrollListener(Landroidx/recyclerview/widget/RecyclerView$OnScrollListener;)V */
    public static void addOnScrollListener(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.recyclerview.widget.RecyclerView) self).mScrollListeners;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    o0 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o0).$init();
                    ((api.androidx.recyclerview.widget.RecyclerView) self).mScrollListeners = o0;
                case 2:
                    o0 = ((api.androidx.recyclerview.widget.RecyclerView) self).mScrollListeners;
                    ((api.java.util.List) o0).add(arg1);
                    return;
            }
        }
    }

    /** animateAppearance(Landroidx/recyclerview/widget/RecyclerView$ViewHolder;Landroidx/recyclerview/widget/RecyclerView$ItemAnimator$ItemHolderInfo;Landroidx/recyclerview/widget/RecyclerView$ItemAnimator$ItemHolderInfo;)V */
    public static void animateAppearance(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 0;
                    o0 = null;
                    ((api.androidx.recyclerview.widget.RecyclerView$ViewHolder) arg1).setIsRecyclable(i0);
                    o0 = ((api.androidx.recyclerview.widget.RecyclerView) self).mItemAnimator;
                    iA1 = ((api.androidx.recyclerview.widget.RecyclerView$ItemAnimator) o0).animateAppearance(arg1, arg2, arg3);
                    if (iA1 == 0) { block = 2; continue; }
                case 1:
                    ((api.androidx.recyclerview.widget.RecyclerView) self).postAnimationRunner();
                case 2:
                    return;
            }
        }
    }

    /** animateDisappearance(Landroidx/recyclerview/widget/RecyclerView$ViewHolder;Landroidx/recyclerview/widget/RecyclerView$ItemAnimator$ItemHolderInfo;Landroidx/recyclerview/widget/RecyclerView$ItemAnimator$ItemHolderInfo;)V */
    public static void animateDisappearance(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.androidx.recyclerview.widget.RecyclerView) self).addAnimatingView(arg1);
                    i0 = 0;
                    o0 = null;
                    ((api.androidx.recyclerview.widget.RecyclerView$ViewHolder) arg1).setIsRecyclable(i0);
                    o0 = ((api.androidx.recyclerview.widget.RecyclerView) self).mItemAnimator;
                    iA1 = ((api.androidx.recyclerview.widget.RecyclerView$ItemAnimator) o0).animateDisappearance(arg1, arg2, arg3);
                    if (iA1 == 0) { block = 2; continue; }
                case 1:
                    ((api.androidx.recyclerview.widget.RecyclerView) self).postAnimationRunner();
                case 2:
                    return;
            }
        }
    }

    /** assertInLayoutOrScroll(Ljava/lang/String;)V */
    public static void assertInLayoutOrScroll(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.androidx.recyclerview.widget.RecyclerView) self).isComputingLayout();
                    if (i0 != 0) { block = 4; continue; }
                case 1:
                    if (arg1 != null) { block = 3; continue; }
                case 2:
                    arg1 = api.java.lang.IllegalStateException.$allocate();
                    o0 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o0).$init();
                    o1 = "Cannot call this method unless RecyclerView is computing a layout or scrolling";
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    o1 = ((api.androidx.recyclerview.widget.RecyclerView) self).exceptionLabel();
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    o0 = ((api.java.lang.StringBuilder) o0).$toString();
                    ((api.java.lang.IllegalStateException) arg1).$init(o0);
                    throw (Throwable) arg1;
                case 3:
                    o0 = api.java.lang.IllegalStateException.$allocate();
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    ((api.java.lang.StringBuilder) o1).append(arg1);
                    arg1 = ((api.androidx.recyclerview.widget.RecyclerView) self).exceptionLabel();
                    ((api.java.lang.StringBuilder) o1).append(arg1);
                    arg1 = ((api.java.lang.StringBuilder) o1).$toString();
                    ((api.java.lang.IllegalStateException) o0).$init(arg1);
                    throw (Throwable) o0;
                case 4:
                    return;
            }
        }
    }

    /** assertNotInLayoutOrScroll(Ljava/lang/String;)V */
    public static void assertNotInLayoutOrScroll(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.androidx.recyclerview.widget.RecyclerView) self).isComputingLayout();
                    if (i0 == 0) { block = 4; continue; }
                case 1:
                    if (arg1 != null) { block = 3; continue; }
                case 2:
                    arg1 = api.java.lang.IllegalStateException.$allocate();
                    o0 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o0).$init();
                    o1 = "Cannot call this method while RecyclerView is computing a layout or scrolling";
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    o1 = ((api.androidx.recyclerview.widget.RecyclerView) self).exceptionLabel();
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    o0 = ((api.java.lang.StringBuilder) o0).$toString();
                    ((api.java.lang.IllegalStateException) arg1).$init(o0);
                    throw (Throwable) arg1;
                case 3:
                    o0 = api.java.lang.IllegalStateException.$allocate();
                    ((api.java.lang.IllegalStateException) o0).$init(arg1);
                    throw (Throwable) o0;
                case 4:
                    iA1 = ((api.androidx.recyclerview.widget.RecyclerView) self).mDispatchScrollCounter;
                    if (iA1 <= 0) { block = 6; continue; }
                case 5:
                    arg1 = api.java.lang.IllegalStateException.$allocate();
                    o0 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o0).$init();
                    o1 = "";
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    o1 = ((api.androidx.recyclerview.widget.RecyclerView) self).exceptionLabel();
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    o0 = ((api.java.lang.StringBuilder) o0).$toString();
                    ((api.java.lang.IllegalStateException) arg1).$init(o0);
                    o0 = "RecyclerView";
                    o1 = "Cannot call this method in a scroll callback. Scroll callbacks mightbe run during a measure & layout pass where you cannot change theRecyclerView data. Any method call that might change the structureof the RecyclerView or the adapter contents should be postponed tothe next frame.";
                    api.io.sentry.android.core.SentryLogcatAdapter.g(o0, o1, arg1);
                case 6:
                    return;
            }
        }
    }

    /** canReuseUpdatedViewHolder(Landroidx/recyclerview/widget/RecyclerView$ViewHolder;)Z */
    public static int canReuseUpdatedViewHolder(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.recyclerview.widget.RecyclerView) self).mItemAnimator;
                    if (o0 == null) { block = 4; continue; }
                case 1:
                    o1 = ((api.androidx.recyclerview.widget.RecyclerView$ViewHolder) arg1).getUnmodifiedPayloads();
                    iA1 = ((api.androidx.recyclerview.widget.RecyclerView$ItemAnimator) o0).canReuseUpdatedViewHolder(arg1, o1);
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

    /** checkLayoutParams(Landroid/view/ViewGroup$LayoutParams;)Z */
    public static int checkLayoutParams(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = (arg1 instanceof api.androidx.recyclerview.widget.RecyclerView$LayoutParams ? 1 : 0);
                    if (i0 == 0) { block = 3; continue; }
                case 1:
                    o0 = ((api.androidx.recyclerview.widget.RecyclerView) self).mLayout;
                    arg1 = bridge.Runtime.cast(arg1, api.androidx.recyclerview.widget.RecyclerView$LayoutParams.class);
                    iA1 = ((api.androidx.recyclerview.widget.RecyclerView$LayoutManager) o0).checkLayoutParams(arg1);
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

    /** clearOldPositions()V */
    public static void clearOldPositions(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.recyclerview.widget.RecyclerView) self).mChildHelper;
                    i0 = ((api.androidx.recyclerview.widget.ChildHelper) o0).getUnfilteredChildCount();
                    i1 = 0;
                    o1 = null;
                case 1:
                    if (i1 >= i0) { block = 5; continue; }
                case 2:
                    o2 = ((api.androidx.recyclerview.widget.RecyclerView) self).mChildHelper;
                    o2 = ((api.androidx.recyclerview.widget.ChildHelper) o2).getUnfilteredChildAt(i1);
                    o2 = api.androidx.recyclerview.widget.RecyclerView.getChildViewHolderInt(o2);
                    i3 = ((api.androidx.recyclerview.widget.RecyclerView$ViewHolder) o2).shouldIgnore();
                    if (i3 != 0) { block = 4; continue; }
                case 3:
                    ((api.androidx.recyclerview.widget.RecyclerView$ViewHolder) o2).clearOldPosition();
                case 4:
                    i1 = i1 + 1;
                    block = 1; continue;
                case 5:
                    o0 = ((api.androidx.recyclerview.widget.RecyclerView) self).mRecycler;
                    ((api.androidx.recyclerview.widget.RecyclerView$Recycler) o0).clearOldPositions();
                    return;
            }
        }
    }

    /** clearOnChildAttachStateChangeListeners()V */
    public static void clearOnChildAttachStateChangeListeners(Object self) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.recyclerview.widget.RecyclerView) self).mOnChildAttachStateListeners;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    ((api.java.util.List) o0).clear();
                case 2:
                    return;
            }
        }
    }

    /** clearOnScrollListeners()V */
    public static void clearOnScrollListeners(Object self) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.recyclerview.widget.RecyclerView) self).mScrollListeners;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    ((api.java.util.List) o0).clear();
                case 2:
                    return;
            }
        }
    }

    /** computeHorizontalScrollExtent()I */
    public static int computeHorizontalScrollExtent(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.recyclerview.widget.RecyclerView) self).mLayout;
                    i1 = 0;
                    o1 = null;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    return i1;
                case 2:
                    i0 = ((api.androidx.recyclerview.widget.RecyclerView$LayoutManager) o0).canScrollHorizontally();
                    if (i0 == 0) { block = 4; continue; }
                case 3:
                    o0 = ((api.androidx.recyclerview.widget.RecyclerView) self).mLayout;
                    o1 = ((api.androidx.recyclerview.widget.RecyclerView) self).mState;
                    i1 = ((api.androidx.recyclerview.widget.RecyclerView$LayoutManager) o0).computeHorizontalScrollExtent(o1);
                case 4:
                    return i1;
            }
        }
    }

    /** computeHorizontalScrollOffset()I */
    public static int computeHorizontalScrollOffset(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.recyclerview.widget.RecyclerView) self).mLayout;
                    i1 = 0;
                    o1 = null;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    return i1;
                case 2:
                    i0 = ((api.androidx.recyclerview.widget.RecyclerView$LayoutManager) o0).canScrollHorizontally();
                    if (i0 == 0) { block = 4; continue; }
                case 3:
                    o0 = ((api.androidx.recyclerview.widget.RecyclerView) self).mLayout;
                    o1 = ((api.androidx.recyclerview.widget.RecyclerView) self).mState;
                    i1 = ((api.androidx.recyclerview.widget.RecyclerView$LayoutManager) o0).computeHorizontalScrollOffset(o1);
                case 4:
                    return i1;
            }
        }
    }

    /** computeHorizontalScrollRange()I */
    public static int computeHorizontalScrollRange(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.recyclerview.widget.RecyclerView) self).mLayout;
                    i1 = 0;
                    o1 = null;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    return i1;
                case 2:
                    i0 = ((api.androidx.recyclerview.widget.RecyclerView$LayoutManager) o0).canScrollHorizontally();
                    if (i0 == 0) { block = 4; continue; }
                case 3:
                    o0 = ((api.androidx.recyclerview.widget.RecyclerView) self).mLayout;
                    o1 = ((api.androidx.recyclerview.widget.RecyclerView) self).mState;
                    i1 = ((api.androidx.recyclerview.widget.RecyclerView$LayoutManager) o0).computeHorizontalScrollRange(o1);
                case 4:
                    return i1;
            }
        }
    }

    /** computeVerticalScrollExtent()I */
    public static int computeVerticalScrollExtent(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.recyclerview.widget.RecyclerView) self).mLayout;
                    i1 = 0;
                    o1 = null;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    return i1;
                case 2:
                    i0 = ((api.androidx.recyclerview.widget.RecyclerView$LayoutManager) o0).canScrollVertically();
                    if (i0 == 0) { block = 4; continue; }
                case 3:
                    o0 = ((api.androidx.recyclerview.widget.RecyclerView) self).mLayout;
                    o1 = ((api.androidx.recyclerview.widget.RecyclerView) self).mState;
                    i1 = ((api.androidx.recyclerview.widget.RecyclerView$LayoutManager) o0).computeVerticalScrollExtent(o1);
                case 4:
                    return i1;
            }
        }
    }

    /** computeVerticalScrollOffset()I */
    public static int computeVerticalScrollOffset(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.recyclerview.widget.RecyclerView) self).mLayout;
                    i1 = 0;
                    o1 = null;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    return i1;
                case 2:
                    i0 = ((api.androidx.recyclerview.widget.RecyclerView$LayoutManager) o0).canScrollVertically();
                    if (i0 == 0) { block = 4; continue; }
                case 3:
                    o0 = ((api.androidx.recyclerview.widget.RecyclerView) self).mLayout;
                    o1 = ((api.androidx.recyclerview.widget.RecyclerView) self).mState;
                    i1 = ((api.androidx.recyclerview.widget.RecyclerView$LayoutManager) o0).computeVerticalScrollOffset(o1);
                case 4:
                    return i1;
            }
        }
    }

    /** computeVerticalScrollRange()I */
    public static int computeVerticalScrollRange(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.recyclerview.widget.RecyclerView) self).mLayout;
                    i1 = 0;
                    o1 = null;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    return i1;
                case 2:
                    i0 = ((api.androidx.recyclerview.widget.RecyclerView$LayoutManager) o0).canScrollVertically();
                    if (i0 == 0) { block = 4; continue; }
                case 3:
                    o0 = ((api.androidx.recyclerview.widget.RecyclerView) self).mLayout;
                    o1 = ((api.androidx.recyclerview.widget.RecyclerView) self).mState;
                    i1 = ((api.androidx.recyclerview.widget.RecyclerView$LayoutManager) o0).computeVerticalScrollRange(o1);
                case 4:
                    return i1;
            }
        }
    }

    /** considerReleasingGlowsOnScroll(II)V */
    public static void considerReleasingGlowsOnScroll(Object self, int arg1, int arg2) throws Throwable {
        Object o0 = null, o1 = null, oA1 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.recyclerview.widget.RecyclerView) self).mLeftGlow;
                    if (o0 == null) { block = 4; continue; }
                case 1:
                    i0 = ((api.android.widget.EdgeEffect) o0).isFinished();
                    if (i0 != 0) { block = 4; continue; }
                case 2:
                    if (arg1 <= 0) { block = 4; continue; }
                case 3:
                    o0 = ((api.androidx.recyclerview.widget.RecyclerView) self).mLeftGlow;
                    ((api.android.widget.EdgeEffect) o0).onRelease();
                    o0 = ((api.androidx.recyclerview.widget.RecyclerView) self).mLeftGlow;
                    i0 = ((api.android.widget.EdgeEffect) o0).isFinished();
                    block = 5; continue;
                case 4:
                    i0 = 0;
                    o0 = null;
                case 5:
                    o1 = ((api.androidx.recyclerview.widget.RecyclerView) self).mRightGlow;
                    if (o1 == null) { block = 9; continue; }
                case 6:
                    i1 = ((api.android.widget.EdgeEffect) o1).isFinished();
                    if (i1 != 0) { block = 9; continue; }
                case 7:
                    if (arg1 >= 0) { block = 9; continue; }
                case 8:
                    oA1 = ((api.androidx.recyclerview.widget.RecyclerView) self).mRightGlow;
                    ((api.android.widget.EdgeEffect) oA1).onRelease();
                    oA1 = ((api.androidx.recyclerview.widget.RecyclerView) self).mRightGlow;
                    arg1 = ((api.android.widget.EdgeEffect) oA1).isFinished();
                    i0 = i0 | arg1;
                case 9:
                    oA1 = ((api.androidx.recyclerview.widget.RecyclerView) self).mTopGlow;
                    if (oA1 == null) { block = 13; continue; }
                case 10:
                    arg1 = ((api.android.widget.EdgeEffect) oA1).isFinished();
                    if (arg1 != 0) { block = 13; continue; }
                case 11:
                    if (arg2 <= 0) { block = 13; continue; }
                case 12:
                    oA1 = ((api.androidx.recyclerview.widget.RecyclerView) self).mTopGlow;
                    ((api.android.widget.EdgeEffect) oA1).onRelease();
                    oA1 = ((api.androidx.recyclerview.widget.RecyclerView) self).mTopGlow;
                    arg1 = ((api.android.widget.EdgeEffect) oA1).isFinished();
                    i0 = i0 | arg1;
                case 13:
                    oA1 = ((api.androidx.recyclerview.widget.RecyclerView) self).mBottomGlow;
                    if (oA1 == null) { block = 17; continue; }
                case 14:
                    arg1 = ((api.android.widget.EdgeEffect) oA1).isFinished();
                    if (arg1 != 0) { block = 17; continue; }
                case 15:
                    if (arg2 >= 0) { block = 17; continue; }
                case 16:
                    oA1 = ((api.androidx.recyclerview.widget.RecyclerView) self).mBottomGlow;
                    ((api.android.widget.EdgeEffect) oA1).onRelease();
                    oA1 = ((api.androidx.recyclerview.widget.RecyclerView) self).mBottomGlow;
                    arg1 = ((api.android.widget.EdgeEffect) oA1).isFinished();
                    i0 = i0 | arg1;
                case 17:
                    if (i0 == 0) { block = 19; continue; }
                case 18:
                    api.androidx.core.view.ViewCompat.postInvalidateOnAnimation(self);
                case 19:
                    return;
            }
        }
    }

    /** consumePendingUpdateOperations()V */
    public static void consumePendingUpdateOperations(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.androidx.recyclerview.widget.RecyclerView) self).mFirstLayoutComplete;
                    o1 = "RV FullInvalidate";
                    if (i0 == 0) { block = 15; continue; }
                case 1:
                    i0 = ((api.androidx.recyclerview.widget.RecyclerView) self).mDataSetHasChangedAfterLayout;
                    if (i0 == 0) { block = 3; continue; }
                case 2:
                    block = 15; continue;
                case 3:
                    o0 = ((api.androidx.recyclerview.widget.RecyclerView) self).mAdapterHelper;
                    i0 = ((api.androidx.recyclerview.widget.AdapterHelper) o0).hasPendingUpdates();
                    if (i0 != 0) { block = 5; continue; }
                case 4:
                    return;
                case 5:
                    o0 = ((api.androidx.recyclerview.widget.RecyclerView) self).mAdapterHelper;
                    i2 = 4;
                    i0 = ((api.androidx.recyclerview.widget.AdapterHelper) o0).hasAnyUpdateTypes(i2);
                    if (i0 == 0) { block = 12; continue; }
                case 6:
                    o0 = ((api.androidx.recyclerview.widget.RecyclerView) self).mAdapterHelper;
                    i2 = 11;
                    i0 = ((api.androidx.recyclerview.widget.AdapterHelper) o0).hasAnyUpdateTypes(i2);
                    if (i0 != 0) { block = 12; continue; }
                case 7:
                    o0 = "RV PartialInvalidate";
                    api.androidx.core.os.TraceCompat.beginSection(o0);
                    ((api.androidx.recyclerview.widget.RecyclerView) self).startInterceptRequestLayout();
                    ((api.androidx.recyclerview.widget.RecyclerView) self).onEnterLayoutOrScroll();
                    o0 = ((api.androidx.recyclerview.widget.RecyclerView) self).mAdapterHelper;
                    ((api.androidx.recyclerview.widget.AdapterHelper) o0).preProcess();
                    i0 = ((api.androidx.recyclerview.widget.RecyclerView) self).mLayoutWasDefered;
                    if (i0 != 0) { block = 11; continue; }
                case 8:
                    i0 = ((api.androidx.recyclerview.widget.RecyclerView) self).hasUpdatedView();
                    if (i0 == 0) { block = 10; continue; }
                case 9:
                    ((api.androidx.recyclerview.widget.RecyclerView) self).dispatchLayout();
                    block = 11; continue;
                case 10:
                    o0 = ((api.androidx.recyclerview.widget.RecyclerView) self).mAdapterHelper;
                    ((api.androidx.recyclerview.widget.AdapterHelper) o0).consumePostponedUpdates();
                case 11:
                    i0 = 1;
                    ((api.androidx.recyclerview.widget.RecyclerView) self).stopInterceptRequestLayout(i0);
                    ((api.androidx.recyclerview.widget.RecyclerView) self).onExitLayoutOrScroll();
                    api.androidx.core.os.TraceCompat.endSection();
                    block = 14; continue;
                case 12:
                    o0 = ((api.androidx.recyclerview.widget.RecyclerView) self).mAdapterHelper;
                    i0 = ((api.androidx.recyclerview.widget.AdapterHelper) o0).hasPendingUpdates();
                    if (i0 == 0) { block = 14; continue; }
                case 13:
                    api.androidx.core.os.TraceCompat.beginSection(o1);
                    ((api.androidx.recyclerview.widget.RecyclerView) self).dispatchLayout();
                    api.androidx.core.os.TraceCompat.endSection();
                case 14:
                    return;
                case 15:
                    api.androidx.core.os.TraceCompat.beginSection(o1);
                    ((api.androidx.recyclerview.widget.RecyclerView) self).dispatchLayout();
                    api.androidx.core.os.TraceCompat.endSection();
                    return;
            }
        }
    }

    /** defaultOnMeasure(II)V */
    public static void defaultOnMeasure(Object self, int arg1, int arg2) throws Throwable {
        int i0 = 0, i1 = 0;
        i0 = ((api.android.view.View) self).getPaddingLeft();
        i1 = ((api.android.view.View) self).getPaddingRight();
        i0 = i0 + i1;
        i1 = api.androidx.core.view.ViewCompat.getMinimumWidth(self);
        arg1 = api.androidx.recyclerview.widget.RecyclerView$LayoutManager.chooseSize(arg1, i0, i1);
        i0 = ((api.android.view.View) self).getPaddingTop();
        i1 = ((api.android.view.View) self).getPaddingBottom();
        i0 = i0 + i1;
        i1 = api.androidx.core.view.ViewCompat.getMinimumHeight(self);
        arg2 = api.androidx.recyclerview.widget.RecyclerView$LayoutManager.chooseSize(arg2, i0, i1);
        ((api.android.view.View) self).setMeasuredDimension(arg1, arg2);
        return;
    }

    /** dispatchChildAttached(Landroid/view/View;)V */
    public static void dispatchChildAttached(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.androidx.recyclerview.widget.RecyclerView.getChildViewHolderInt(arg1);
                    ((api.androidx.recyclerview.widget.RecyclerView) self).onChildAttachedToWindow(arg1);
                    o1 = ((api.androidx.recyclerview.widget.RecyclerView) self).mAdapter;
                    if (o1 == null) { block = 3; continue; }
                case 1:
                    if (o0 == null) { block = 3; continue; }
                case 2:
                    ((api.androidx.recyclerview.widget.RecyclerView$Adapter) o1).onViewAttachedToWindow(o0);
                case 3:
                    o0 = ((api.androidx.recyclerview.widget.RecyclerView) self).mOnChildAttachStateListeners;
                    if (o0 == null) { block = 7; continue; }
                case 4:
                    i0 = ((api.java.util.List) o0).size();
                    i0 = i0 + -1;
                case 5:
                    if (i0 < 0) { block = 7; continue; }
                case 6:
                    o1 = ((api.androidx.recyclerview.widget.RecyclerView) self).mOnChildAttachStateListeners;
                    o1 = ((api.java.util.List) o1).get(i0);
                    o1 = bridge.Runtime.cast(o1, api.androidx.recyclerview.widget.RecyclerView$OnChildAttachStateChangeListener.class);
                    ((api.androidx.recyclerview.widget.RecyclerView$OnChildAttachStateChangeListener) o1).onChildViewAttachedToWindow(arg1);
                    i0 = i0 + -1;
                    block = 5; continue;
                case 7:
                    return;
            }
        }
    }

    /** dispatchChildDetached(Landroid/view/View;)V */
    public static void dispatchChildDetached(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.androidx.recyclerview.widget.RecyclerView.getChildViewHolderInt(arg1);
                    ((api.androidx.recyclerview.widget.RecyclerView) self).onChildDetachedFromWindow(arg1);
                    o1 = ((api.androidx.recyclerview.widget.RecyclerView) self).mAdapter;
                    if (o1 == null) { block = 3; continue; }
                case 1:
                    if (o0 == null) { block = 3; continue; }
                case 2:
                    ((api.androidx.recyclerview.widget.RecyclerView$Adapter) o1).onViewDetachedFromWindow(o0);
                case 3:
                    o0 = ((api.androidx.recyclerview.widget.RecyclerView) self).mOnChildAttachStateListeners;
                    if (o0 == null) { block = 7; continue; }
                case 4:
                    i0 = ((api.java.util.List) o0).size();
                    i0 = i0 + -1;
                case 5:
                    if (i0 < 0) { block = 7; continue; }
                case 6:
                    o1 = ((api.androidx.recyclerview.widget.RecyclerView) self).mOnChildAttachStateListeners;
                    o1 = ((api.java.util.List) o1).get(i0);
                    o1 = bridge.Runtime.cast(o1, api.androidx.recyclerview.widget.RecyclerView$OnChildAttachStateChangeListener.class);
                    ((api.androidx.recyclerview.widget.RecyclerView$OnChildAttachStateChangeListener) o1).onChildViewDetachedFromWindow(arg1);
                    i0 = i0 + -1;
                    block = 5; continue;
                case 7:
                    return;
            }
        }
    }

    /** dispatchLayout()V */
    public static void dispatchLayout(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.recyclerview.widget.RecyclerView) self).mAdapter;
                    o1 = "RecyclerView";
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    o0 = "No adapter attached; skipping layout";
                    api.io.sentry.android.core.SentryLogcatAdapter.d(o1, o0);
                    return;
                case 2:
                    o0 = ((api.androidx.recyclerview.widget.RecyclerView) self).mLayout;
                    if (o0 != null) { block = 4; continue; }
                case 3:
                    o0 = "No layout manager attached; skipping layout";
                    api.io.sentry.android.core.SentryLogcatAdapter.d(o1, o0);
                    return;
                case 4:
                    o0 = ((api.androidx.recyclerview.widget.RecyclerView) self).mState;
                    i1 = 0;
                    o1 = null;
                    ((api.androidx.recyclerview.widget.RecyclerView$State) o0).mIsMeasuring = i1;
                    i0 = ((api.androidx.recyclerview.widget.RecyclerView$State) o0).mLayoutStep;
                    i1 = 1;
                    if (i0 != i1) { block = 6; continue; }
                case 5:
                    ((api.androidx.recyclerview.widget.RecyclerView) self).dispatchLayoutStep1();
                    o0 = ((api.androidx.recyclerview.widget.RecyclerView) self).mLayout;
                    ((api.androidx.recyclerview.widget.RecyclerView$LayoutManager) o0).setExactMeasureSpecsFrom(self);
                    ((api.androidx.recyclerview.widget.RecyclerView) self).dispatchLayoutStep2();
                    block = 12; continue;
                case 6:
                    o0 = ((api.androidx.recyclerview.widget.RecyclerView) self).mAdapterHelper;
                    i0 = ((api.androidx.recyclerview.widget.AdapterHelper) o0).hasUpdates();
                    if (i0 != 0) { block = 11; continue; }
                case 7:
                    o0 = ((api.androidx.recyclerview.widget.RecyclerView) self).mLayout;
                    i0 = ((api.androidx.recyclerview.widget.RecyclerView$LayoutManager) o0).getWidth();
                    i1 = ((api.android.view.View) self).getWidth();
                    if (i0 != i1) { block = 11; continue; }
                case 8:
                    o0 = ((api.androidx.recyclerview.widget.RecyclerView) self).mLayout;
                    i0 = ((api.androidx.recyclerview.widget.RecyclerView$LayoutManager) o0).getHeight();
                    i1 = ((api.android.view.View) self).getHeight();
                    if (i0 == i1) { block = 10; continue; }
                case 9:
                    block = 11; continue;
                case 10:
                    o0 = ((api.androidx.recyclerview.widget.RecyclerView) self).mLayout;
                    ((api.androidx.recyclerview.widget.RecyclerView$LayoutManager) o0).setExactMeasureSpecsFrom(self);
                    block = 12; continue;
                case 11:
                    o0 = ((api.androidx.recyclerview.widget.RecyclerView) self).mLayout;
                    ((api.androidx.recyclerview.widget.RecyclerView$LayoutManager) o0).setExactMeasureSpecsFrom(self);
                    ((api.androidx.recyclerview.widget.RecyclerView) self).dispatchLayoutStep2();
                case 12:
                    ((api.androidx.recyclerview.widget.RecyclerView) self).dispatchLayoutStep3();
                    return;
            }
        }
    }

    /** dispatchNestedFling(FFZ)Z */
    public static int dispatchNestedFling(Object self, float arg1, float arg2, int arg3) throws Throwable {
        int bits1 = Float.floatToRawIntBits(arg1);
        int bits2 = Float.floatToRawIntBits(arg2);
        Object o0 = null;
        o0 = ((api.androidx.recyclerview.widget.RecyclerView) self).getScrollingChildHelper();
        bits1 = ((api.androidx.core.view.NestedScrollingChildHelper) o0).dispatchNestedFling(Float.intBitsToFloat(bits1), Float.intBitsToFloat(bits2), arg3);
        return bits1;
    }

    /** dispatchNestedPreFling(FF)Z */
    public static int dispatchNestedPreFling(Object self, float arg1, float arg2) throws Throwable {
        int bits1 = Float.floatToRawIntBits(arg1);
        int bits2 = Float.floatToRawIntBits(arg2);
        Object o0 = null;
        o0 = ((api.androidx.recyclerview.widget.RecyclerView) self).getScrollingChildHelper();
        bits1 = ((api.androidx.core.view.NestedScrollingChildHelper) o0).dispatchNestedPreFling(Float.intBitsToFloat(bits1), Float.intBitsToFloat(bits2));
        return bits1;
    }

    /** dispatchNestedPreScroll(II[I[I)Z */
    public static int dispatchNestedPreScroll(Object self, int arg1, int arg2, Object arg3, Object arg4) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.recyclerview.widget.RecyclerView) self).getScrollingChildHelper();
        arg1 = ((api.androidx.core.view.NestedScrollingChildHelper) o0).dispatchNestedPreScroll(arg1, arg2, arg3, arg4);
        return arg1;
    }

    /** dispatchNestedPreScroll(II[I[II)Z */
    public static int dispatchNestedPreScroll$2(Object self, int arg1, int arg2, Object arg3, Object arg4, int arg5) throws Throwable {
        Object o0 = null, o3 = null, o4 = null;
        int i1 = 0, i2 = 0, i5 = 0;
        o0 = ((api.androidx.recyclerview.widget.RecyclerView) self).getScrollingChildHelper();
        i1 = arg1;
        i2 = arg2;
        o3 = arg3;
        o4 = arg4;
        i5 = arg5;
        arg1 = ((api.androidx.core.view.NestedScrollingChildHelper) o0).dispatchNestedPreScroll(i1, i2, o3, o4, i5);
        return arg1;
    }

    /** dispatchNestedScroll(IIII[II[I)V */
    public static void dispatchNestedScroll(Object self, int arg1, int arg2, int arg3, int arg4, Object arg5, int arg6, Object arg7) throws Throwable {
        Object o0 = null, o5 = null, o7 = null;
        int i1 = 0, i2 = 0, i3 = 0, i4 = 0, i6 = 0;
        o0 = ((api.androidx.recyclerview.widget.RecyclerView) self).getScrollingChildHelper();
        i1 = arg1;
        i2 = arg2;
        i3 = arg3;
        i4 = arg4;
        o5 = arg5;
        i6 = arg6;
        o7 = arg7;
        ((api.androidx.core.view.NestedScrollingChildHelper) o0).dispatchNestedScroll(i1, i2, i3, i4, o5, i6, o7);
        return;
    }

    /** dispatchNestedScroll(IIII[I)Z */
    public static int dispatchNestedScroll$2(Object self, int arg1, int arg2, int arg3, int arg4, Object arg5) throws Throwable {
        Object o0 = null, o5 = null;
        int i1 = 0, i2 = 0, i3 = 0, i4 = 0;
        o0 = ((api.androidx.recyclerview.widget.RecyclerView) self).getScrollingChildHelper();
        i1 = arg1;
        i2 = arg2;
        i3 = arg3;
        i4 = arg4;
        o5 = arg5;
        arg1 = ((api.androidx.core.view.NestedScrollingChildHelper) o0).dispatchNestedScroll(i1, i2, i3, i4, o5);
        return arg1;
    }

    /** dispatchNestedScroll(IIII[II)Z */
    public static int dispatchNestedScroll$3(Object self, int arg1, int arg2, int arg3, int arg4, Object arg5, int arg6) throws Throwable {
        Object o0 = null, o5 = null;
        int i1 = 0, i2 = 0, i3 = 0, i4 = 0, i6 = 0;
        o0 = ((api.androidx.recyclerview.widget.RecyclerView) self).getScrollingChildHelper();
        i1 = arg1;
        i2 = arg2;
        i3 = arg3;
        i4 = arg4;
        o5 = arg5;
        i6 = arg6;
        arg1 = ((api.androidx.core.view.NestedScrollingChildHelper) o0).dispatchNestedScroll(i1, i2, i3, i4, o5, i6);
        return arg1;
    }

    /** dispatchOnScrollStateChanged(I)V */
    public static void dispatchOnScrollStateChanged(Object self, int arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.recyclerview.widget.RecyclerView) self).mLayout;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    ((api.androidx.recyclerview.widget.RecyclerView$LayoutManager) o0).onScrollStateChanged(arg1);
                case 2:
                    ((api.androidx.recyclerview.widget.RecyclerView) self).onScrollStateChanged(arg1);
                    o0 = ((api.androidx.recyclerview.widget.RecyclerView) self).mScrollListener;
                    if (o0 == null) { block = 4; continue; }
                case 3:
                    ((api.androidx.recyclerview.widget.RecyclerView$OnScrollListener) o0).onScrollStateChanged(self, arg1);
                case 4:
                    o0 = ((api.androidx.recyclerview.widget.RecyclerView) self).mScrollListeners;
                    if (o0 == null) { block = 8; continue; }
                case 5:
                    i0 = ((api.java.util.List) o0).size();
                    i0 = i0 + -1;
                case 6:
                    if (i0 < 0) { block = 8; continue; }
                case 7:
                    o1 = ((api.androidx.recyclerview.widget.RecyclerView) self).mScrollListeners;
                    o1 = ((api.java.util.List) o1).get(i0);
                    o1 = bridge.Runtime.cast(o1, api.androidx.recyclerview.widget.RecyclerView$OnScrollListener.class);
                    ((api.androidx.recyclerview.widget.RecyclerView$OnScrollListener) o1).onScrollStateChanged(self, arg1);
                    i0 = i0 + -1;
                    block = 6; continue;
                case 8:
                    return;
            }
        }
    }

    /** dispatchOnScrolled(II)V */
    public static void dispatchOnScrolled(Object self, int arg1, int arg2) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.androidx.recyclerview.widget.RecyclerView) self).mDispatchScrollCounter;
                    i0 = i0 + 1;
                    ((api.androidx.recyclerview.widget.RecyclerView) self).mDispatchScrollCounter = i0;
                    i0 = ((api.android.view.View) self).getScrollX();
                    i1 = ((api.android.view.View) self).getScrollY();
                    i2 = i0 - arg1;
                    i3 = i1 - arg2;
                    ((api.android.view.View) self).onScrollChanged(i0, i1, i2, i3);
                    ((api.androidx.recyclerview.widget.RecyclerView) self).onScrolled(arg1, arg2);
                    o0 = ((api.androidx.recyclerview.widget.RecyclerView) self).mScrollListener;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    ((api.androidx.recyclerview.widget.RecyclerView$OnScrollListener) o0).onScrolled(self, arg1, arg2);
                case 2:
                    o0 = ((api.androidx.recyclerview.widget.RecyclerView) self).mScrollListeners;
                    if (o0 == null) { block = 6; continue; }
                case 3:
                    i0 = ((api.java.util.List) o0).size();
                    i0 = i0 + -1;
                case 4:
                    if (i0 < 0) { block = 6; continue; }
                case 5:
                    o1 = ((api.androidx.recyclerview.widget.RecyclerView) self).mScrollListeners;
                    o1 = ((api.java.util.List) o1).get(i0);
                    o1 = bridge.Runtime.cast(o1, api.androidx.recyclerview.widget.RecyclerView$OnScrollListener.class);
                    ((api.androidx.recyclerview.widget.RecyclerView$OnScrollListener) o1).onScrolled(self, arg1, arg2);
                    i0 = i0 + -1;
                    block = 4; continue;
                case 6:
                    arg1 = ((api.androidx.recyclerview.widget.RecyclerView) self).mDispatchScrollCounter;
                    arg1 = arg1 + -1;
                    ((api.androidx.recyclerview.widget.RecyclerView) self).mDispatchScrollCounter = arg1;
                    return;
            }
        }
    }

    /** dispatchPendingImportantForAccessibilityChanges()V */
    public static void dispatchPendingImportantForAccessibilityChanges(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o4 = null;
        int i0 = 0, i2 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.recyclerview.widget.RecyclerView) self).mPendingAccessibilityImportanceChange;
                    i0 = ((api.java.util.List) o0).size();
                    i0 = i0 + -1;
                case 1:
                    if (i0 < 0) { block = 8; continue; }
                case 2:
                    o1 = ((api.androidx.recyclerview.widget.RecyclerView) self).mPendingAccessibilityImportanceChange;
                    o1 = ((api.java.util.List) o1).get(i0);
                    o1 = bridge.Runtime.cast(o1, api.androidx.recyclerview.widget.RecyclerView$ViewHolder.class);
                    o2 = ((api.androidx.recyclerview.widget.RecyclerView$ViewHolder) o1).itemView;
                    o2 = ((api.android.view.View) o2).getParent();
                    if (o2 != self) { block = 7; continue; }
                case 3:
                    i2 = ((api.androidx.recyclerview.widget.RecyclerView$ViewHolder) o1).shouldIgnore();
                    if (i2 == 0) { block = 5; continue; }
                case 4:
                    block = 7; continue;
                case 5:
                    i2 = ((api.androidx.recyclerview.widget.RecyclerView$ViewHolder) o1).mPendingAccessibilityState;
                    i3 = -1;
                    if (i2 == i3) { block = 7; continue; }
                case 6:
                    o4 = ((api.androidx.recyclerview.widget.RecyclerView$ViewHolder) o1).itemView;
                    api.androidx.core.view.ViewCompat.setImportantForAccessibility(o4, i2);
                    ((api.androidx.recyclerview.widget.RecyclerView$ViewHolder) o1).mPendingAccessibilityState = i3;
                case 7:
                    i0 = i0 + -1;
                    block = 1; continue;
                case 8:
                    o0 = ((api.androidx.recyclerview.widget.RecyclerView) self).mPendingAccessibilityImportanceChange;
                    ((api.java.util.List) o0).clear();
                    return;
            }
        }
    }

    /** dispatchPopulateAccessibilityEvent(Landroid/view/accessibility/AccessibilityEvent;)Z */
    public static int dispatchPopulateAccessibilityEvent(Object self, Object arg1) throws Throwable {
        int iA1 = 0;
        ((api.android.view.View) self).onPopulateAccessibilityEvent(arg1);
        iA1 = 1;
        return iA1;
    }

    /** dispatchRestoreInstanceState(Landroid/util/SparseArray;)V */
    public static void dispatchRestoreInstanceState(Object self, Object arg1) throws Throwable {
        ((api.android.view.ViewGroup) self).dispatchThawSelfOnly(arg1);
        return;
    }

    /** dispatchSaveInstanceState(Landroid/util/SparseArray;)V */
    public static void dispatchSaveInstanceState(Object self, Object arg1) throws Throwable {
        ((api.android.view.ViewGroup) self).dispatchFreezeSelfOnly(arg1);
        return;
    }

    /** draw(Landroid/graphics/Canvas;)V */
    public static void draw(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o3 = null, o4 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.android.view.View) self).$parent$draw(arg1);
                    o0 = ((api.androidx.recyclerview.widget.RecyclerView) self).mItemDecorations;
                    i0 = ((api.java.util.ArrayList) o0).size();
                    i1 = 0;
                    o1 = null;
                    i2 = i1;
                case 1:
                    if (i2 >= i0) { block = 3; continue; }
                case 2:
                    o3 = ((api.androidx.recyclerview.widget.RecyclerView) self).mItemDecorations;
                    o3 = ((api.java.util.ArrayList) o3).get(i2);
                    o3 = bridge.Runtime.cast(o3, api.androidx.recyclerview.widget.RecyclerView$ItemDecoration.class);
                    o4 = ((api.androidx.recyclerview.widget.RecyclerView) self).mState;
                    ((api.androidx.recyclerview.widget.RecyclerView$ItemDecoration) o3).onDrawOver(arg1, self, o4);
                    i2 = i2 + 1;
                    block = 1; continue;
                case 3:
                    o0 = ((api.androidx.recyclerview.widget.RecyclerView) self).mLeftGlow;
                    i2 = 1;
                    if (o0 == null) { block = 13; continue; }
                case 4:
                    i0 = ((api.android.widget.EdgeEffect) o0).isFinished();
                    if (i0 != 0) { block = 13; continue; }
                case 5:
                    i0 = ((api.android.graphics.Canvas) arg1).save();
                    i3 = ((api.androidx.recyclerview.widget.RecyclerView) self).mClipToPadding;
                    if (i3 == 0) { block = 7; continue; }
                case 6:
                    i3 = ((api.android.view.View) self).getPaddingBottom();
                    block = 8; continue;
                case 7:
                    i3 = i1;
                case 8:
                    i4 = 0x43870000;
                    ((api.android.graphics.Canvas) arg1).rotate(Float.intBitsToFloat(i4));
                    i4 = ((api.android.view.View) self).getHeight();
                    i4 = -i4;
                    i4 = i4 + i3;
                    i3 = Float.floatToRawIntBits((float) i4);
                    i4 = 0;
                    o4 = null;
                    ((api.android.graphics.Canvas) arg1).translate(Float.intBitsToFloat(i3), Float.intBitsToFloat(i4));
                    o3 = ((api.androidx.recyclerview.widget.RecyclerView) self).mLeftGlow;
                    if (o3 == null) { block = 11; continue; }
                case 9:
                    i3 = ((api.android.widget.EdgeEffect) o3).draw(arg1);
                    if (i3 == 0) { block = 11; continue; }
                case 10:
                    i3 = i2;
                    block = 12; continue;
                case 11:
                    i3 = i1;
                case 12:
                    ((api.android.graphics.Canvas) arg1).restoreToCount(i0);
                    block = 14; continue;
                case 13:
                    i3 = i1;
                case 14:
                    o0 = ((api.androidx.recyclerview.widget.RecyclerView) self).mTopGlow;
                    if (o0 == null) { block = 23; continue; }
                case 15:
                    i0 = ((api.android.widget.EdgeEffect) o0).isFinished();
                    if (i0 != 0) { block = 23; continue; }
                case 16:
                    i0 = ((api.android.graphics.Canvas) arg1).save();
                    i4 = ((api.androidx.recyclerview.widget.RecyclerView) self).mClipToPadding;
                    if (i4 == 0) { block = 18; continue; }
                case 17:
                    i4 = ((api.android.view.View) self).getPaddingLeft();
                    i4 = Float.floatToRawIntBits((float) i4);
                    i5 = ((api.android.view.View) self).getPaddingTop();
                    i5 = Float.floatToRawIntBits((float) i5);
                    ((api.android.graphics.Canvas) arg1).translate(Float.intBitsToFloat(i4), Float.intBitsToFloat(i5));
                case 18:
                    o4 = ((api.androidx.recyclerview.widget.RecyclerView) self).mTopGlow;
                    if (o4 == null) { block = 21; continue; }
                case 19:
                    i4 = ((api.android.widget.EdgeEffect) o4).draw(arg1);
                    if (i4 == 0) { block = 21; continue; }
                case 20:
                    i4 = i2;
                    block = 22; continue;
                case 21:
                    i4 = i1;
                case 22:
                    i3 = i3 | i4;
                    ((api.android.graphics.Canvas) arg1).restoreToCount(i0);
                case 23:
                    o0 = ((api.androidx.recyclerview.widget.RecyclerView) self).mRightGlow;
                    if (o0 == null) { block = 33; continue; }
                case 24:
                    i0 = ((api.android.widget.EdgeEffect) o0).isFinished();
                    if (i0 != 0) { block = 33; continue; }
                case 25:
                    i0 = ((api.android.graphics.Canvas) arg1).save();
                    i4 = ((api.android.view.View) self).getWidth();
                    i5 = ((api.androidx.recyclerview.widget.RecyclerView) self).mClipToPadding;
                    if (i5 == 0) { block = 27; continue; }
                case 26:
                    i5 = ((api.android.view.View) self).getPaddingTop();
                    block = 28; continue;
                case 27:
                    i5 = i1;
                case 28:
                    i6 = 0x42b40000;
                    ((api.android.graphics.Canvas) arg1).rotate(Float.intBitsToFloat(i6));
                    i5 = -i5;
                    i5 = Float.floatToRawIntBits((float) i5);
                    i4 = -i4;
                    i4 = Float.floatToRawIntBits((float) i4);
                    ((api.android.graphics.Canvas) arg1).translate(Float.intBitsToFloat(i5), Float.intBitsToFloat(i4));
                    o4 = ((api.androidx.recyclerview.widget.RecyclerView) self).mRightGlow;
                    if (o4 == null) { block = 31; continue; }
                case 29:
                    i4 = ((api.android.widget.EdgeEffect) o4).draw(arg1);
                    if (i4 == 0) { block = 31; continue; }
                case 30:
                    i4 = i2;
                    block = 32; continue;
                case 31:
                    i4 = i1;
                case 32:
                    i3 = i3 | i4;
                    ((api.android.graphics.Canvas) arg1).restoreToCount(i0);
                case 33:
                    o0 = ((api.androidx.recyclerview.widget.RecyclerView) self).mBottomGlow;
                    if (o0 == null) { block = 42; continue; }
                case 34:
                    i0 = ((api.android.widget.EdgeEffect) o0).isFinished();
                    if (i0 != 0) { block = 42; continue; }
                case 35:
                    i0 = ((api.android.graphics.Canvas) arg1).save();
                    i4 = 0x43340000;
                    ((api.android.graphics.Canvas) arg1).rotate(Float.intBitsToFloat(i4));
                    i4 = ((api.androidx.recyclerview.widget.RecyclerView) self).mClipToPadding;
                    if (i4 == 0) { block = 37; continue; }
                case 36:
                    i4 = ((api.android.view.View) self).getWidth();
                    i4 = -i4;
                    i5 = ((api.android.view.View) self).getPaddingRight();
                    i4 = i4 + i5;
                    i4 = Float.floatToRawIntBits((float) i4);
                    i5 = ((api.android.view.View) self).getHeight();
                    i5 = -i5;
                    i6 = ((api.android.view.View) self).getPaddingBottom();
                    i5 = i5 + i6;
                    i5 = Float.floatToRawIntBits((float) i5);
                    ((api.android.graphics.Canvas) arg1).translate(Float.intBitsToFloat(i4), Float.intBitsToFloat(i5));
                    block = 38; continue;
                case 37:
                    i4 = ((api.android.view.View) self).getWidth();
                    i4 = -i4;
                    i4 = Float.floatToRawIntBits((float) i4);
                    i5 = ((api.android.view.View) self).getHeight();
                    i5 = -i5;
                    i5 = Float.floatToRawIntBits((float) i5);
                    ((api.android.graphics.Canvas) arg1).translate(Float.intBitsToFloat(i4), Float.intBitsToFloat(i5));
                case 38:
                    o4 = ((api.androidx.recyclerview.widget.RecyclerView) self).mBottomGlow;
                    if (o4 == null) { block = 41; continue; }
                case 39:
                    i4 = ((api.android.widget.EdgeEffect) o4).draw(arg1);
                    if (i4 == 0) { block = 41; continue; }
                case 40:
                    i1 = i2;
                case 41:
                    i3 = i3 | i1;
                    ((api.android.graphics.Canvas) arg1).restoreToCount(i0);
                case 42:
                    if (i3 != 0) { block = 47; continue; }
                case 43:
                    arg1 = ((api.androidx.recyclerview.widget.RecyclerView) self).mItemAnimator;
                    if (arg1 == null) { block = 47; continue; }
                case 44:
                    arg1 = ((api.androidx.recyclerview.widget.RecyclerView) self).mItemDecorations;
                    iA1 = ((api.java.util.ArrayList) arg1).size();
                    if (iA1 <= 0) { block = 47; continue; }
                case 45:
                    arg1 = ((api.androidx.recyclerview.widget.RecyclerView) self).mItemAnimator;
                    iA1 = ((api.androidx.recyclerview.widget.RecyclerView$ItemAnimator) arg1).isRunning();
                    if (iA1 == 0) { block = 47; continue; }
                case 46:
                    block = 48; continue;
                case 47:
                    if (i3 == 0) { block = 49; continue; }
                case 48:
                    api.androidx.core.view.ViewCompat.postInvalidateOnAnimation(self);
                case 49:
                    return;
            }
        }
    }

    /** drawChild(Landroid/graphics/Canvas;Landroid/view/View;J)Z */
    public static int drawChild(Object self, Object arg1, Object arg2, long arg3) throws Throwable {
        int iA1 = 0;
        iA1 = ((api.android.view.ViewGroup) self).$parent$drawChild(arg1, arg2, arg3);
        return iA1;
    }

    /** ensureBottomGlow()V */
    public static void ensureBottomGlow(Object self) throws Throwable {
        Object o0 = null;
        int i1 = 0, i2 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.recyclerview.widget.RecyclerView) self).mBottomGlow;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    o0 = ((api.androidx.recyclerview.widget.RecyclerView) self).mEdgeEffectFactory;
                    i1 = 3;
                    o0 = ((api.androidx.recyclerview.widget.RecyclerView$EdgeEffectFactory) o0).createEdgeEffect(self, i1);
                    ((api.androidx.recyclerview.widget.RecyclerView) self).mBottomGlow = o0;
                    i1 = ((api.androidx.recyclerview.widget.RecyclerView) self).mClipToPadding;
                    if (i1 == 0) { block = 4; continue; }
                case 3:
                    i1 = ((api.android.view.View) self).getMeasuredWidth();
                    i2 = ((api.android.view.View) self).getPaddingLeft();
                    i1 = i1 - i2;
                    i2 = ((api.android.view.View) self).getPaddingRight();
                    i1 = i1 - i2;
                    i2 = ((api.android.view.View) self).getMeasuredHeight();
                    i3 = ((api.android.view.View) self).getPaddingTop();
                    i2 = i2 - i3;
                    i3 = ((api.android.view.View) self).getPaddingBottom();
                    i2 = i2 - i3;
                    ((api.android.widget.EdgeEffect) o0).setSize(i1, i2);
                    block = 5; continue;
                case 4:
                    i1 = ((api.android.view.View) self).getMeasuredWidth();
                    i2 = ((api.android.view.View) self).getMeasuredHeight();
                    ((api.android.widget.EdgeEffect) o0).setSize(i1, i2);
                case 5:
                    return;
            }
        }
    }

    /** ensureLeftGlow()V */
    public static void ensureLeftGlow(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0, i2 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.recyclerview.widget.RecyclerView) self).mLeftGlow;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    o0 = ((api.androidx.recyclerview.widget.RecyclerView) self).mEdgeEffectFactory;
                    i1 = 0;
                    o1 = null;
                    o0 = ((api.androidx.recyclerview.widget.RecyclerView$EdgeEffectFactory) o0).createEdgeEffect(self, i1);
                    ((api.androidx.recyclerview.widget.RecyclerView) self).mLeftGlow = o0;
                    i1 = ((api.androidx.recyclerview.widget.RecyclerView) self).mClipToPadding;
                    if (i1 == 0) { block = 4; continue; }
                case 3:
                    i1 = ((api.android.view.View) self).getMeasuredHeight();
                    i2 = ((api.android.view.View) self).getPaddingTop();
                    i1 = i1 - i2;
                    i2 = ((api.android.view.View) self).getPaddingBottom();
                    i1 = i1 - i2;
                    i2 = ((api.android.view.View) self).getMeasuredWidth();
                    i3 = ((api.android.view.View) self).getPaddingLeft();
                    i2 = i2 - i3;
                    i3 = ((api.android.view.View) self).getPaddingRight();
                    i2 = i2 - i3;
                    ((api.android.widget.EdgeEffect) o0).setSize(i1, i2);
                    block = 5; continue;
                case 4:
                    i1 = ((api.android.view.View) self).getMeasuredHeight();
                    i2 = ((api.android.view.View) self).getMeasuredWidth();
                    ((api.android.widget.EdgeEffect) o0).setSize(i1, i2);
                case 5:
                    return;
            }
        }
    }

    /** ensureRightGlow()V */
    public static void ensureRightGlow(Object self) throws Throwable {
        Object o0 = null;
        int i1 = 0, i2 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.recyclerview.widget.RecyclerView) self).mRightGlow;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    o0 = ((api.androidx.recyclerview.widget.RecyclerView) self).mEdgeEffectFactory;
                    i1 = 2;
                    o0 = ((api.androidx.recyclerview.widget.RecyclerView$EdgeEffectFactory) o0).createEdgeEffect(self, i1);
                    ((api.androidx.recyclerview.widget.RecyclerView) self).mRightGlow = o0;
                    i1 = ((api.androidx.recyclerview.widget.RecyclerView) self).mClipToPadding;
                    if (i1 == 0) { block = 4; continue; }
                case 3:
                    i1 = ((api.android.view.View) self).getMeasuredHeight();
                    i2 = ((api.android.view.View) self).getPaddingTop();
                    i1 = i1 - i2;
                    i2 = ((api.android.view.View) self).getPaddingBottom();
                    i1 = i1 - i2;
                    i2 = ((api.android.view.View) self).getMeasuredWidth();
                    i3 = ((api.android.view.View) self).getPaddingLeft();
                    i2 = i2 - i3;
                    i3 = ((api.android.view.View) self).getPaddingRight();
                    i2 = i2 - i3;
                    ((api.android.widget.EdgeEffect) o0).setSize(i1, i2);
                    block = 5; continue;
                case 4:
                    i1 = ((api.android.view.View) self).getMeasuredHeight();
                    i2 = ((api.android.view.View) self).getMeasuredWidth();
                    ((api.android.widget.EdgeEffect) o0).setSize(i1, i2);
                case 5:
                    return;
            }
        }
    }

    /** ensureTopGlow()V */
    public static void ensureTopGlow(Object self) throws Throwable {
        Object o0 = null;
        int i1 = 0, i2 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.recyclerview.widget.RecyclerView) self).mTopGlow;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    o0 = ((api.androidx.recyclerview.widget.RecyclerView) self).mEdgeEffectFactory;
                    i1 = 1;
                    o0 = ((api.androidx.recyclerview.widget.RecyclerView$EdgeEffectFactory) o0).createEdgeEffect(self, i1);
                    ((api.androidx.recyclerview.widget.RecyclerView) self).mTopGlow = o0;
                    i1 = ((api.androidx.recyclerview.widget.RecyclerView) self).mClipToPadding;
                    if (i1 == 0) { block = 4; continue; }
                case 3:
                    i1 = ((api.android.view.View) self).getMeasuredWidth();
                    i2 = ((api.android.view.View) self).getPaddingLeft();
                    i1 = i1 - i2;
                    i2 = ((api.android.view.View) self).getPaddingRight();
                    i1 = i1 - i2;
                    i2 = ((api.android.view.View) self).getMeasuredHeight();
                    i3 = ((api.android.view.View) self).getPaddingTop();
                    i2 = i2 - i3;
                    i3 = ((api.android.view.View) self).getPaddingBottom();
                    i2 = i2 - i3;
                    ((api.android.widget.EdgeEffect) o0).setSize(i1, i2);
                    block = 5; continue;
                case 4:
                    i1 = ((api.android.view.View) self).getMeasuredWidth();
                    i2 = ((api.android.view.View) self).getMeasuredHeight();
                    ((api.android.widget.EdgeEffect) o0).setSize(i1, i2);
                case 5:
                    return;
            }
        }
    }

    /** exceptionLabel()Ljava/lang/String; */
    public static Object exceptionLabel(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = api.java.lang.StringBuilder.$allocate();
        ((api.java.lang.StringBuilder) o0).$init();
        o1 = " ";
        ((api.java.lang.StringBuilder) o0).append(o1);
        o1 = ((api.java.lang.Object) self).$parent$$toString();
        ((api.java.lang.StringBuilder) o0).append(o1);
        o1 = ", adapter:";
        ((api.java.lang.StringBuilder) o0).append(o1);
        o1 = ((api.androidx.recyclerview.widget.RecyclerView) self).mAdapter;
        ((api.java.lang.StringBuilder) o0).append$2(o1);
        o1 = ", layout:";
        ((api.java.lang.StringBuilder) o0).append(o1);
        o1 = ((api.androidx.recyclerview.widget.RecyclerView) self).mLayout;
        ((api.java.lang.StringBuilder) o0).append$2(o1);
        o1 = ", context:";
        ((api.java.lang.StringBuilder) o0).append(o1);
        o1 = ((api.android.view.View) self).getContext();
        ((api.java.lang.StringBuilder) o0).append$2(o1);
        o0 = ((api.java.lang.StringBuilder) o0).$toString();
        return o0;
    }

    /** fillRemainingScrollValues(Landroidx/recyclerview/widget/RecyclerView$State;)V */
    public static void fillRemainingScrollValues(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.androidx.recyclerview.widget.RecyclerView) self).getScrollState();
                    i1 = 2;
                    if (i0 != i1) { block = 2; continue; }
                case 1:
                    o0 = ((api.androidx.recyclerview.widget.RecyclerView) self).mViewFlinger;
                    o0 = ((api.androidx.recyclerview.widget.RecyclerView$ViewFlinger) o0).mOverScroller;
                    i1 = ((api.android.widget.OverScroller) o0).getFinalX();
                    i2 = ((api.android.widget.OverScroller) o0).getCurrX();
                    i1 = i1 - i2;
                    ((api.androidx.recyclerview.widget.RecyclerView$State) arg1).mRemainingScrollHorizontal = i1;
                    i1 = ((api.android.widget.OverScroller) o0).getFinalY();
                    i0 = ((api.android.widget.OverScroller) o0).getCurrY();
                    i1 = i1 - i0;
                    ((api.androidx.recyclerview.widget.RecyclerView$State) arg1).mRemainingScrollVertical = i1;
                    block = 3; continue;
                case 2:
                    i0 = 0;
                    o0 = null;
                    ((api.androidx.recyclerview.widget.RecyclerView$State) arg1).mRemainingScrollHorizontal = i0;
                    ((api.androidx.recyclerview.widget.RecyclerView$State) arg1).mRemainingScrollVertical = i0;
                case 3:
                    return;
            }
        }
    }

    /** findChildViewUnder(FF)Landroid/view/View; */
    public static Object findChildViewUnder(Object self, float arg1, float arg2) throws Throwable {
        int bits1 = Float.floatToRawIntBits(arg1);
        int bits2 = Float.floatToRawIntBits(arg2);
        Object o0 = null, o1 = null, oA1 = null;
        int i0 = 0, i2 = 0, i3 = 0, i4 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.recyclerview.widget.RecyclerView) self).mChildHelper;
                    i0 = ((api.androidx.recyclerview.widget.ChildHelper) o0).getChildCount();
                    i0 = i0 + -1;
                case 1:
                    if (i0 < 0) { block = 8; continue; }
                case 2:
                    o1 = ((api.androidx.recyclerview.widget.RecyclerView) self).mChildHelper;
                    o1 = ((api.androidx.recyclerview.widget.ChildHelper) o1).getChildAt(i0);
                    i2 = Float.floatToRawIntBits(((api.android.view.View) o1).getTranslationX());
                    i3 = Float.floatToRawIntBits(((api.android.view.View) o1).getTranslationY());
                    i4 = ((api.android.view.View) o1).getLeft();
                    i4 = Float.floatToRawIntBits((float) i4);
                    i4 = Float.floatToRawIntBits(Float.intBitsToFloat(i4) + Float.intBitsToFloat(i2));
                    i4 = bridge.Runtime.cmpl(Float.intBitsToFloat(bits1), Float.intBitsToFloat(i4));
                    if (i4 < 0) { block = 7; continue; }
                case 3:
                    i4 = ((api.android.view.View) o1).getRight();
                    i4 = Float.floatToRawIntBits((float) i4);
                    i4 = Float.floatToRawIntBits(Float.intBitsToFloat(i4) + Float.intBitsToFloat(i2));
                    i2 = bridge.Runtime.cmpg(Float.intBitsToFloat(bits1), Float.intBitsToFloat(i4));
                    if (i2 > 0) { block = 7; continue; }
                case 4:
                    i2 = ((api.android.view.View) o1).getTop();
                    i2 = Float.floatToRawIntBits((float) i2);
                    i2 = Float.floatToRawIntBits(Float.intBitsToFloat(i2) + Float.intBitsToFloat(i3));
                    i2 = bridge.Runtime.cmpl(Float.intBitsToFloat(bits2), Float.intBitsToFloat(i2));
                    if (i2 < 0) { block = 7; continue; }
                case 5:
                    i2 = ((api.android.view.View) o1).getBottom();
                    i2 = Float.floatToRawIntBits((float) i2);
                    i2 = Float.floatToRawIntBits(Float.intBitsToFloat(i2) + Float.intBitsToFloat(i3));
                    i2 = bridge.Runtime.cmpg(Float.intBitsToFloat(bits2), Float.intBitsToFloat(i2));
                    if (i2 > 0) { block = 7; continue; }
                case 6:
                    return o1;
                case 7:
                    i0 = i0 + -1;
                    block = 1; continue;
                case 8:
                    bits1 = 0;
                    oA1 = null;
                    return oA1;
            }
        }
    }

    /** findContainingItemView(Landroid/view/View;)Landroid/view/View; */
    public static Object findContainingItemView(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i1 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.android.view.View) arg1).getParent();
                case 1:
                    if (o0 == null) { block = 5; continue; }
                case 2:
                    if (o0 == self) { block = 5; continue; }
                case 3:
                    i1 = (o0 instanceof api.android.view.View ? 1 : 0);
                    if (i1 == 0) { block = 5; continue; }
                case 4:
                    arg1 = o0;
                    arg1 = bridge.Runtime.cast(arg1, api.android.view.View.class);
                    o0 = ((api.android.view.View) arg1).getParent();
                    block = 1; continue;
                case 5:
                    if (o0 != self) { block = 7; continue; }
                case 6:
                    block = 8; continue;
                case 7:
                    iA1 = 0;
                    arg1 = null;
                case 8:
                    return arg1;
            }
        }
    }

    /** findContainingViewHolder(Landroid/view/View;)Landroidx/recyclerview/widget/RecyclerView$ViewHolder; */
    public static Object findContainingViewHolder(Object self, Object arg1) throws Throwable {
        int iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg1 = ((api.androidx.recyclerview.widget.RecyclerView) self).findContainingItemView(arg1);
                    if (arg1 != null) { block = 2; continue; }
                case 1:
                    iA1 = 0;
                    arg1 = null;
                    block = 3; continue;
                case 2:
                    arg1 = ((api.androidx.recyclerview.widget.RecyclerView) self).getChildViewHolder(arg1);
                case 3:
                    return arg1;
            }
        }
    }

    /** findViewHolderForAdapterPosition(I)Landroidx/recyclerview/widget/RecyclerView$ViewHolder; */
    public static Object findViewHolderForAdapterPosition(Object self, int arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null;
        int i0 = 0, i1 = 0, i2 = 0, i4 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.androidx.recyclerview.widget.RecyclerView) self).mDataSetHasChangedAfterLayout;
                    i1 = 0;
                    o1 = null;
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    return o1;
                case 2:
                    o0 = ((api.androidx.recyclerview.widget.RecyclerView) self).mChildHelper;
                    i0 = ((api.androidx.recyclerview.widget.ChildHelper) o0).getUnfilteredChildCount();
                    i2 = 0;
                    o2 = null;
                case 3:
                    if (i2 >= i0) { block = 11; continue; }
                case 4:
                    o3 = ((api.androidx.recyclerview.widget.RecyclerView) self).mChildHelper;
                    o3 = ((api.androidx.recyclerview.widget.ChildHelper) o3).getUnfilteredChildAt(i2);
                    o3 = api.androidx.recyclerview.widget.RecyclerView.getChildViewHolderInt(o3);
                    if (o3 == null) { block = 10; continue; }
                case 5:
                    i4 = ((api.androidx.recyclerview.widget.RecyclerView$ViewHolder) o3).isRemoved();
                    if (i4 != 0) { block = 10; continue; }
                case 6:
                    i4 = ((api.androidx.recyclerview.widget.RecyclerView) self).getAdapterPositionFor(o3);
                    if (i4 != arg1) { block = 10; continue; }
                case 7:
                    o1 = ((api.androidx.recyclerview.widget.RecyclerView) self).mChildHelper;
                    o4 = ((api.androidx.recyclerview.widget.RecyclerView$ViewHolder) o3).itemView;
                    i1 = ((api.androidx.recyclerview.widget.ChildHelper) o1).isHidden(o4);
                    if (i1 == 0) { block = 9; continue; }
                case 8:
                    o1 = o3;
                    block = 10; continue;
                case 9:
                    return o3;
                case 10:
                    i2 = i2 + 1;
                    block = 3; continue;
                case 11:
                    return o1;
            }
        }
    }

    /** findViewHolderForItemId(J)Landroidx/recyclerview/widget/RecyclerView$ViewHolder; */
    public static Object findViewHolderForItemId(Object self, long arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null;
        int i0 = 0, i1 = 0, i2 = 0, i4 = 0;
        long l4 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.recyclerview.widget.RecyclerView) self).mAdapter;
                    i1 = 0;
                    o1 = null;
                    if (o0 == null) { block = 12; continue; }
                case 1:
                    i0 = ((api.androidx.recyclerview.widget.RecyclerView$Adapter) o0).hasStableIds();
                    if (i0 != 0) { block = 3; continue; }
                case 2:
                    block = 12; continue;
                case 3:
                    o0 = ((api.androidx.recyclerview.widget.RecyclerView) self).mChildHelper;
                    i0 = ((api.androidx.recyclerview.widget.ChildHelper) o0).getUnfilteredChildCount();
                    i2 = 0;
                    o2 = null;
                case 4:
                    if (i2 >= i0) { block = 12; continue; }
                case 5:
                    o3 = ((api.androidx.recyclerview.widget.RecyclerView) self).mChildHelper;
                    o3 = ((api.androidx.recyclerview.widget.ChildHelper) o3).getUnfilteredChildAt(i2);
                    o3 = api.androidx.recyclerview.widget.RecyclerView.getChildViewHolderInt(o3);
                    if (o3 == null) { block = 11; continue; }
                case 6:
                    i4 = ((api.androidx.recyclerview.widget.RecyclerView$ViewHolder) o3).isRemoved();
                    if (i4 != 0) { block = 11; continue; }
                case 7:
                    l4 = ((api.androidx.recyclerview.widget.RecyclerView$ViewHolder) o3).getItemId();
                    i4 = Long.compare(l4, arg1);
                    if (i4 != 0) { block = 11; continue; }
                case 8:
                    o1 = ((api.androidx.recyclerview.widget.RecyclerView) self).mChildHelper;
                    o4 = ((api.androidx.recyclerview.widget.RecyclerView$ViewHolder) o3).itemView;
                    i1 = ((api.androidx.recyclerview.widget.ChildHelper) o1).isHidden(o4);
                    if (i1 == 0) { block = 10; continue; }
                case 9:
                    o1 = o3;
                    block = 11; continue;
                case 10:
                    return o3;
                case 11:
                    i2 = i2 + 1;
                    block = 4; continue;
                case 12:
                    return o1;
            }
        }
    }

    /** findViewHolderForLayoutPosition(I)Landroidx/recyclerview/widget/RecyclerView$ViewHolder; */
    public static Object findViewHolderForLayoutPosition(Object self, int arg1) throws Throwable {
        Object o0 = null, oA1 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        oA1 = ((api.androidx.recyclerview.widget.RecyclerView) self).findViewHolderForPosition(arg1, i0);
        return oA1;
    }

    /** findViewHolderForPosition(I)Landroidx/recyclerview/widget/RecyclerView$ViewHolder; */
    public static Object findViewHolderForPosition(Object self, int arg1) throws Throwable {
        Object o0 = null, oA1 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        oA1 = ((api.androidx.recyclerview.widget.RecyclerView) self).findViewHolderForPosition(arg1, i0);
        return oA1;
    }

    /** findViewHolderForPosition(IZ)Landroidx/recyclerview/widget/RecyclerView$ViewHolder; */
    public static Object findViewHolderForPosition$2(Object self, int arg1, int arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null;
        int i0 = 0, i1 = 0, i2 = 0, i4 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.recyclerview.widget.RecyclerView) self).mChildHelper;
                    i0 = ((api.androidx.recyclerview.widget.ChildHelper) o0).getUnfilteredChildCount();
                    i1 = 0;
                    o1 = null;
                    i2 = 0;
                    o2 = null;
                case 1:
                    if (i2 >= i0) { block = 13; continue; }
                case 2:
                    o3 = ((api.androidx.recyclerview.widget.RecyclerView) self).mChildHelper;
                    o3 = ((api.androidx.recyclerview.widget.ChildHelper) o3).getUnfilteredChildAt(i2);
                    o3 = api.androidx.recyclerview.widget.RecyclerView.getChildViewHolderInt(o3);
                    if (o3 == null) { block = 12; continue; }
                case 3:
                    i4 = ((api.androidx.recyclerview.widget.RecyclerView$ViewHolder) o3).isRemoved();
                    if (i4 != 0) { block = 12; continue; }
                case 4:
                    if (arg2 == 0) { block = 7; continue; }
                case 5:
                    i4 = ((api.androidx.recyclerview.widget.RecyclerView$ViewHolder) o3).mPosition;
                    if (i4 == arg1) { block = 9; continue; }
                case 6:
                    block = 12; continue;
                case 7:
                    i4 = ((api.androidx.recyclerview.widget.RecyclerView$ViewHolder) o3).getLayoutPosition();
                    if (i4 == arg1) { block = 9; continue; }
                case 8:
                    block = 12; continue;
                case 9:
                    o1 = ((api.androidx.recyclerview.widget.RecyclerView) self).mChildHelper;
                    o4 = ((api.androidx.recyclerview.widget.RecyclerView$ViewHolder) o3).itemView;
                    i1 = ((api.androidx.recyclerview.widget.ChildHelper) o1).isHidden(o4);
                    if (i1 == 0) { block = 11; continue; }
                case 10:
                    o1 = o3;
                    block = 12; continue;
                case 11:
                    return o3;
                case 12:
                    i2 = i2 + 1;
                    block = 1; continue;
                case 13:
                    return o1;
            }
        }
    }

    /** fling(II)Z */
    public static int fling(Object self, int arg1, int arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, oA1 = null, oA2 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.recyclerview.widget.RecyclerView) self).mLayout;
                    i1 = 0;
                    o1 = null;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    oA1 = "RecyclerView";
                    oA2 = "Cannot fling without a LayoutManager set. Call setLayoutManager with a non-null argument.";
                    api.io.sentry.android.core.SentryLogcatAdapter.d(oA1, oA2);
                    return i1;
                case 2:
                    i2 = ((api.androidx.recyclerview.widget.RecyclerView) self).mLayoutSuppressed;
                    if (i2 == 0) { block = 4; continue; }
                case 3:
                    return i1;
                case 4:
                    i0 = ((api.androidx.recyclerview.widget.RecyclerView$LayoutManager) o0).canScrollHorizontally();
                    o2 = ((api.androidx.recyclerview.widget.RecyclerView) self).mLayout;
                    i2 = ((api.androidx.recyclerview.widget.RecyclerView$LayoutManager) o2).canScrollVertically();
                    if (i0 == 0) { block = 6; continue; }
                case 5:
                    i3 = api.java.lang.Math.abs(arg1);
                    i4 = ((api.androidx.recyclerview.widget.RecyclerView) self).mMinFlingVelocity;
                    if (i3 >= i4) { block = 7; continue; }
                case 6:
                    arg1 = i1;
                case 7:
                    if (i2 == 0) { block = 9; continue; }
                case 8:
                    i3 = api.java.lang.Math.abs(arg2);
                    i4 = ((api.androidx.recyclerview.widget.RecyclerView) self).mMinFlingVelocity;
                    if (i3 >= i4) { block = 10; continue; }
                case 9:
                    arg2 = i1;
                case 10:
                    if (arg1 != 0) { block = 13; continue; }
                case 11:
                    if (arg2 != 0) { block = 13; continue; }
                case 12:
                    return i1;
                case 13:
                    i3 = Float.floatToRawIntBits((float) arg1);
                    i4 = Float.floatToRawIntBits((float) arg2);
                    i5 = ((api.androidx.recyclerview.widget.RecyclerView) self).dispatchNestedPreFling(Float.intBitsToFloat(i3), Float.intBitsToFloat(i4));
                    if (i5 != 0) { block = 26; continue; }
                case 14:
                    i5 = 1;
                    if (i0 != 0) { block = 18; continue; }
                case 15:
                    if (i2 == 0) { block = 17; continue; }
                case 16:
                    block = 18; continue;
                case 17:
                    i6 = i1;
                    block = 19; continue;
                case 18:
                    i6 = i5;
                case 19:
                    ((api.androidx.recyclerview.widget.RecyclerView) self).dispatchNestedFling(Float.intBitsToFloat(i3), Float.intBitsToFloat(i4), i6);
                    o3 = ((api.androidx.recyclerview.widget.RecyclerView) self).mOnFlingListener;
                    if (o3 == null) { block = 22; continue; }
                case 20:
                    i3 = ((api.androidx.recyclerview.widget.RecyclerView$OnFlingListener) o3).onFling(arg1, arg2);
                    if (i3 == 0) { block = 22; continue; }
                case 21:
                    return i5;
                case 22:
                    if (i6 == 0) { block = 26; continue; }
                case 23:
                    if (i2 == 0) { block = 25; continue; }
                case 24:
                    i0 = i0 | 2;
                case 25:
                    ((api.androidx.recyclerview.widget.RecyclerView) self).startNestedScroll(i0, i5);
                    i0 = ((api.androidx.recyclerview.widget.RecyclerView) self).mMaxFlingVelocity;
                    i1 = -i0;
                    arg1 = api.java.lang.Math.min(arg1, i0);
                    arg1 = api.java.lang.Math.max(i1, arg1);
                    i0 = ((api.androidx.recyclerview.widget.RecyclerView) self).mMaxFlingVelocity;
                    i1 = -i0;
                    arg2 = api.java.lang.Math.min(arg2, i0);
                    arg2 = api.java.lang.Math.max(i1, arg2);
                    o0 = ((api.androidx.recyclerview.widget.RecyclerView) self).mViewFlinger;
                    ((api.androidx.recyclerview.widget.RecyclerView$ViewFlinger) o0).fling(arg1, arg2);
                    return i5;
                case 26:
                    return i1;
            }
        }
    }

    /** focusSearch(Landroid/view/View;I)Landroid/view/View; */
    public static Object focusSearch(Object self, Object arg1, int arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null;
        int i0 = 0, i1 = 0, i2 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.recyclerview.widget.RecyclerView) self).mLayout;
                    o0 = ((api.androidx.recyclerview.widget.RecyclerView$LayoutManager) o0).onInterceptFocusSearch(arg1, arg2);
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    return o0;
                case 2:
                    o0 = ((api.androidx.recyclerview.widget.RecyclerView) self).mAdapter;
                    i1 = 1;
                    i2 = 0;
                    o2 = null;
                    if (o0 == null) { block = 7; continue; }
                case 3:
                    o0 = ((api.androidx.recyclerview.widget.RecyclerView) self).mLayout;
                    if (o0 == null) { block = 7; continue; }
                case 4:
                    i0 = ((api.androidx.recyclerview.widget.RecyclerView) self).isComputingLayout();
                    if (i0 != 0) { block = 7; continue; }
                case 5:
                    i0 = ((api.androidx.recyclerview.widget.RecyclerView) self).mLayoutSuppressed;
                    if (i0 != 0) { block = 7; continue; }
                case 6:
                    i0 = i1;
                    block = 8; continue;
                case 7:
                    i0 = i2;
                case 8:
                    o3 = api.android.view.FocusFinder.getInstance();
                    i4 = 0;
                    o4 = null;
                    if (i0 == 0) { block = 43; continue; }
                case 9:
                    i5 = 2;
                    if (arg2 == i5) { block = 11; continue; }
                case 10:
                    if (arg2 != i1) { block = 43; continue; }
                case 11:
                    o0 = ((api.androidx.recyclerview.widget.RecyclerView) self).mLayout;
                    i0 = ((api.androidx.recyclerview.widget.RecyclerView$LayoutManager) o0).canScrollVertically();
                    if (i0 == 0) { block = 20; continue; }
                case 12:
                    if (arg2 != i5) { block = 14; continue; }
                case 13:
                    i0 = 130;
                    block = 15; continue;
                case 14:
                    i0 = 33;
                case 15:
                    o6 = ((api.android.view.FocusFinder) o3).findNextFocus(self, arg1, i0);
                    if (o6 != null) { block = 17; continue; }
                case 16:
                    i6 = i1;
                    block = 18; continue;
                case 17:
                    i6 = i2;
                case 18:
                    i7 = api.androidx.recyclerview.widget.RecyclerView.FORCE_ABS_FOCUS_SEARCH_DIRECTION;
                    if (i7 == 0) { block = 21; continue; }
                case 19:
                    arg2 = i0;
                    block = 21; continue;
                case 20:
                    i6 = i2;
                case 21:
                    if (i6 != 0) { block = 38; continue; }
                case 22:
                    o0 = ((api.androidx.recyclerview.widget.RecyclerView) self).mLayout;
                    i0 = ((api.androidx.recyclerview.widget.RecyclerView$LayoutManager) o0).canScrollHorizontally();
                    if (i0 == 0) { block = 38; continue; }
                case 23:
                    o0 = ((api.androidx.recyclerview.widget.RecyclerView) self).mLayout;
                    i0 = ((api.androidx.recyclerview.widget.RecyclerView$LayoutManager) o0).getLayoutDirection();
                    if (i0 != i1) { block = 25; continue; }
                case 24:
                    i0 = i1;
                    block = 26; continue;
                case 25:
                    i0 = i2;
                case 26:
                    if (arg2 != i5) { block = 28; continue; }
                case 27:
                    i5 = i1;
                    block = 29; continue;
                case 28:
                    i5 = i2;
                case 29:
                    i0 = i0 ^ i5;
                    if (i0 == 0) { block = 31; continue; }
                case 30:
                    i0 = 66;
                    block = 32; continue;
                case 31:
                    i0 = 17;
                case 32:
                    o5 = ((api.android.view.FocusFinder) o3).findNextFocus(self, arg1, i0);
                    if (o5 != null) { block = 34; continue; }
                case 33:
                    block = 35; continue;
                case 34:
                    i1 = i2;
                case 35:
                    i5 = api.androidx.recyclerview.widget.RecyclerView.FORCE_ABS_FOCUS_SEARCH_DIRECTION;
                    if (i5 == 0) { block = 37; continue; }
                case 36:
                    arg2 = i0;
                case 37:
                    i6 = i1;
                case 38:
                    if (i6 == 0) { block = 42; continue; }
                case 39:
                    ((api.androidx.recyclerview.widget.RecyclerView) self).consumePendingUpdateOperations();
                    o0 = ((api.androidx.recyclerview.widget.RecyclerView) self).findContainingItemView(arg1);
                    if (o0 != null) { block = 41; continue; }
                case 40:
                    return o4;
                case 41:
                    ((api.androidx.recyclerview.widget.RecyclerView) self).startInterceptRequestLayout();
                    o0 = ((api.androidx.recyclerview.widget.RecyclerView) self).mLayout;
                    o1 = ((api.androidx.recyclerview.widget.RecyclerView) self).mRecycler;
                    o5 = ((api.androidx.recyclerview.widget.RecyclerView) self).mState;
                    ((api.androidx.recyclerview.widget.RecyclerView$LayoutManager) o0).onFocusSearchFailed(arg1, arg2, o1, o5);
                    ((api.androidx.recyclerview.widget.RecyclerView) self).stopInterceptRequestLayout(i2);
                case 42:
                    o0 = ((api.android.view.FocusFinder) o3).findNextFocus(self, arg1, arg2);
                    block = 49; continue;
                case 43:
                    o1 = ((api.android.view.FocusFinder) o3).findNextFocus(self, arg1, arg2);
                    if (o1 != null) { block = 48; continue; }
                case 44:
                    if (i0 == 0) { block = 48; continue; }
                case 45:
                    ((api.androidx.recyclerview.widget.RecyclerView) self).consumePendingUpdateOperations();
                    o0 = ((api.androidx.recyclerview.widget.RecyclerView) self).findContainingItemView(arg1);
                    if (o0 != null) { block = 47; continue; }
                case 46:
                    return o4;
                case 47:
                    ((api.androidx.recyclerview.widget.RecyclerView) self).startInterceptRequestLayout();
                    o0 = ((api.androidx.recyclerview.widget.RecyclerView) self).mLayout;
                    o1 = ((api.androidx.recyclerview.widget.RecyclerView) self).mRecycler;
                    o3 = ((api.androidx.recyclerview.widget.RecyclerView) self).mState;
                    o0 = ((api.androidx.recyclerview.widget.RecyclerView$LayoutManager) o0).onFocusSearchFailed(arg1, arg2, o1, o3);
                    ((api.androidx.recyclerview.widget.RecyclerView) self).stopInterceptRequestLayout(i2);
                    block = 49; continue;
                case 48:
                    o0 = o1;
                case 49:
                    if (o0 == null) { block = 54; continue; }
                case 50:
                    i1 = ((api.android.view.View) o0).hasFocusable();
                    if (i1 != 0) { block = 54; continue; }
                case 51:
                    o1 = ((api.android.view.ViewGroup) self).getFocusedChild();
                    if (o1 != null) { block = 53; continue; }
                case 52:
                    arg1 = ((api.android.view.ViewGroup) self).$parent$focusSearch(arg1, arg2);
                    return arg1;
                case 53:
                    ((api.androidx.recyclerview.widget.RecyclerView) self).requestChildOnScreen(o0, o4);
                    return arg1;
                case 54:
                    i1 = ((api.androidx.recyclerview.widget.RecyclerView) self).isPreferredNextFocus(arg1, o0, arg2);
                    if (i1 == 0) { block = 56; continue; }
                case 55:
                    block = 57; continue;
                case 56:
                    o0 = ((api.android.view.ViewGroup) self).$parent$focusSearch(arg1, arg2);
                case 57:
                    return o0;
            }
        }
    }

    /** generateDefaultLayoutParams()Landroid/view/ViewGroup$LayoutParams; */
    public static Object generateDefaultLayoutParams(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.recyclerview.widget.RecyclerView) self).mLayout;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    o0 = ((api.androidx.recyclerview.widget.RecyclerView$LayoutManager) o0).generateDefaultLayoutParams();
                    return o0;
                case 2:
                    o0 = api.java.lang.IllegalStateException.$allocate();
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    o2 = "RecyclerView has no LayoutManager";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    o2 = ((api.androidx.recyclerview.widget.RecyclerView) self).exceptionLabel();
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    o1 = ((api.java.lang.StringBuilder) o1).$toString();
                    ((api.java.lang.IllegalStateException) o0).$init(o1);
                    throw (Throwable) o0;
            }
        }
    }

    /** generateLayoutParams(Landroid/util/AttributeSet;)Landroid/view/ViewGroup$LayoutParams; */
    public static Object generateLayoutParams(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.recyclerview.widget.RecyclerView) self).mLayout;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    o1 = ((api.android.view.View) self).getContext();
                    arg1 = ((api.androidx.recyclerview.widget.RecyclerView$LayoutManager) o0).generateLayoutParams(o1, arg1);
                    return arg1;
                case 2:
                    arg1 = api.java.lang.IllegalStateException.$allocate();
                    o0 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o0).$init();
                    o1 = "RecyclerView has no LayoutManager";
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    o1 = ((api.androidx.recyclerview.widget.RecyclerView) self).exceptionLabel();
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    o0 = ((api.java.lang.StringBuilder) o0).$toString();
                    ((api.java.lang.IllegalStateException) arg1).$init(o0);
                    throw (Throwable) arg1;
            }
        }
    }

    /** generateLayoutParams(Landroid/view/ViewGroup$LayoutParams;)Landroid/view/ViewGroup$LayoutParams; */
    public static Object generateLayoutParams$2(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.recyclerview.widget.RecyclerView) self).mLayout;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    arg1 = ((api.androidx.recyclerview.widget.RecyclerView$LayoutManager) o0).generateLayoutParams(arg1);
                    return arg1;
                case 2:
                    arg1 = api.java.lang.IllegalStateException.$allocate();
                    o0 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o0).$init();
                    o1 = "RecyclerView has no LayoutManager";
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    o1 = ((api.androidx.recyclerview.widget.RecyclerView) self).exceptionLabel();
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    o0 = ((api.java.lang.StringBuilder) o0).$toString();
                    ((api.java.lang.IllegalStateException) arg1).$init(o0);
                    throw (Throwable) arg1;
            }
        }
    }

    /** getAccessibilityClassName()Ljava/lang/CharSequence; */
    public static Object getAccessibilityClassName(Object self) throws Throwable {
        Object o0 = null;
        o0 = "androidx.recyclerview.widget.RecyclerView";
        return o0;
    }

    /** getAdapter()Landroidx/recyclerview/widget/RecyclerView$Adapter; */
    public static Object getAdapter(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.recyclerview.widget.RecyclerView) self).mAdapter;
        return o0;
    }

    /** getAdapterPositionFor(Landroidx/recyclerview/widget/RecyclerView$ViewHolder;)I */
    public static int getAdapterPositionFor(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 524;
                    i0 = ((api.androidx.recyclerview.widget.RecyclerView$ViewHolder) arg1).hasAnyOfTheFlags(i0);
                    if (i0 != 0) { block = 4; continue; }
                case 1:
                    i0 = ((api.androidx.recyclerview.widget.RecyclerView$ViewHolder) arg1).isBound();
                    if (i0 != 0) { block = 3; continue; }
                case 2:
                    block = 4; continue;
                case 3:
                    o0 = ((api.androidx.recyclerview.widget.RecyclerView) self).mAdapterHelper;
                    iA1 = ((api.androidx.recyclerview.widget.RecyclerView$ViewHolder) arg1).mPosition;
                    iA1 = ((api.androidx.recyclerview.widget.AdapterHelper) o0).applyPendingUpdatesToPosition(iA1);
                    return iA1;
                case 4:
                    iA1 = -1;
                    return iA1;
            }
        }
    }

    /** getBaseline()I */
    public static int getBaseline(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.recyclerview.widget.RecyclerView) self).mLayout;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    i0 = ((api.androidx.recyclerview.widget.RecyclerView$LayoutManager) o0).getBaseline();
                    return i0;
                case 2:
                    i0 = ((api.android.view.View) self).$parent$getBaseline();
                    return i0;
            }
        }
    }

    /** getChangedHolderKey(Landroidx/recyclerview/widget/RecyclerView$ViewHolder;)J */
    public static long getChangedHolderKey(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA1 = 0;
        long l0 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.recyclerview.widget.RecyclerView) self).mAdapter;
                    i0 = ((api.androidx.recyclerview.widget.RecyclerView$Adapter) o0).hasStableIds();
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    l0 = ((api.androidx.recyclerview.widget.RecyclerView$ViewHolder) arg1).getItemId();
                    block = 3; continue;
                case 2:
                    iA1 = ((api.androidx.recyclerview.widget.RecyclerView$ViewHolder) arg1).mPosition;
                    l0 = (long) iA1;
                case 3:
                    return l0;
            }
        }
    }

    /** getChildAdapterPosition(Landroid/view/View;)I */
    public static int getChildAdapterPosition(Object self, Object arg1) throws Throwable {
        int iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg1 = api.androidx.recyclerview.widget.RecyclerView.getChildViewHolderInt(arg1);
                    if (arg1 == null) { block = 2; continue; }
                case 1:
                    iA1 = ((api.androidx.recyclerview.widget.RecyclerView$ViewHolder) arg1).getAdapterPosition();
                    block = 3; continue;
                case 2:
                    iA1 = -1;
                case 3:
                    return iA1;
            }
        }
    }

    /** getChildDrawingOrder(II)I */
    public static int getChildDrawingOrder(Object self, int arg1, int arg2) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.recyclerview.widget.RecyclerView) self).mChildDrawingOrderCallback;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    arg1 = ((api.android.view.ViewGroup) self).$parent$getChildDrawingOrder(arg1, arg2);
                    return arg1;
                case 2:
                    arg1 = ((api.androidx.recyclerview.widget.RecyclerView$ChildDrawingOrderCallback) o0).onGetChildDrawingOrder(arg1, arg2);
                    return arg1;
            }
        }
    }

    /** getChildItemId(Landroid/view/View;)J */
    public static long getChildItemId(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        long l1 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.recyclerview.widget.RecyclerView) self).mAdapter;
                    l1 = -1L;
                    if (o0 == null) { block = 5; continue; }
                case 1:
                    i0 = ((api.androidx.recyclerview.widget.RecyclerView$Adapter) o0).hasStableIds();
                    if (i0 != 0) { block = 3; continue; }
                case 2:
                    block = 5; continue;
                case 3:
                    arg1 = api.androidx.recyclerview.widget.RecyclerView.getChildViewHolderInt(arg1);
                    if (arg1 == null) { block = 5; continue; }
                case 4:
                    l1 = ((api.androidx.recyclerview.widget.RecyclerView$ViewHolder) arg1).getItemId();
                case 5:
                    return l1;
            }
        }
    }

    /** getChildLayoutPosition(Landroid/view/View;)I */
    public static int getChildLayoutPosition(Object self, Object arg1) throws Throwable {
        int iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg1 = api.androidx.recyclerview.widget.RecyclerView.getChildViewHolderInt(arg1);
                    if (arg1 == null) { block = 2; continue; }
                case 1:
                    iA1 = ((api.androidx.recyclerview.widget.RecyclerView$ViewHolder) arg1).getLayoutPosition();
                    block = 3; continue;
                case 2:
                    iA1 = -1;
                case 3:
                    return iA1;
            }
        }
    }

    /** getChildPosition(Landroid/view/View;)I */
    public static int getChildPosition(Object self, Object arg1) throws Throwable {
        int iA1 = 0;
        iA1 = ((api.androidx.recyclerview.widget.RecyclerView) self).getChildAdapterPosition(arg1);
        return iA1;
    }

    /** getChildViewHolder(Landroid/view/View;)Landroidx/recyclerview/widget/RecyclerView$ViewHolder; */
    public static Object getChildViewHolder(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.android.view.View) arg1).getParent();
                    if (o0 == null) { block = 4; continue; }
                case 1:
                    if (o0 != self) { block = 3; continue; }
                case 2:
                    block = 4; continue;
                case 3:
                    o0 = api.java.lang.IllegalArgumentException.$allocate();
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    o2 = "View ";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    ((api.java.lang.StringBuilder) o1).append$2(arg1);
                    arg1 = " is not a direct child of ";
                    ((api.java.lang.StringBuilder) o1).append(arg1);
                    ((api.java.lang.StringBuilder) o1).append$2(self);
                    arg1 = ((api.java.lang.StringBuilder) o1).$toString();
                    ((api.java.lang.IllegalArgumentException) o0).$init(arg1);
                    throw (Throwable) o0;
                case 4:
                    arg1 = api.androidx.recyclerview.widget.RecyclerView.getChildViewHolderInt(arg1);
                    return arg1;
            }
        }
    }

    /** getClipToPadding()Z */
    public static int getClipToPadding(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.androidx.recyclerview.widget.RecyclerView) self).mClipToPadding;
        return i0;
    }

    /** getCompatAccessibilityDelegate()Landroidx/recyclerview/widget/RecyclerViewAccessibilityDelegate; */
    public static Object getCompatAccessibilityDelegate(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.recyclerview.widget.RecyclerView) self).mAccessibilityDelegate;
        return o0;
    }

    /** getDecoratedBoundsWithMargins(Landroid/view/View;Landroid/graphics/Rect;)V */
    public static void getDecoratedBoundsWithMargins(Object self, Object arg1, Object arg2) throws Throwable {
        api.androidx.recyclerview.widget.RecyclerView.getDecoratedBoundsWithMarginsInt(arg1, arg2);
        return;
    }

    /** getEdgeEffectFactory()Landroidx/recyclerview/widget/RecyclerView$EdgeEffectFactory; */
    public static Object getEdgeEffectFactory(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.recyclerview.widget.RecyclerView) self).mEdgeEffectFactory;
        return o0;
    }

    /** getItemAnimator()Landroidx/recyclerview/widget/RecyclerView$ItemAnimator; */
    public static Object getItemAnimator(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.recyclerview.widget.RecyclerView) self).mItemAnimator;
        return o0;
    }

    /** getItemDecorInsetsForChild(Landroid/view/View;)Landroid/graphics/Rect; */
    public static Object getItemDecorInsetsForChild(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o5 = null, o6 = null, o7 = null;
        int i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.android.view.View) arg1).getLayoutParams();
                    o0 = bridge.Runtime.cast(o0, api.androidx.recyclerview.widget.RecyclerView$LayoutParams.class);
                    i1 = ((api.androidx.recyclerview.widget.RecyclerView$LayoutParams) o0).mInsetsDirty;
                    if (i1 != 0) { block = 2; continue; }
                case 1:
                    arg1 = ((api.androidx.recyclerview.widget.RecyclerView$LayoutParams) o0).mDecorInsets;
                    return arg1;
                case 2:
                    o1 = ((api.androidx.recyclerview.widget.RecyclerView) self).mState;
                    i1 = ((api.androidx.recyclerview.widget.RecyclerView$State) o1).isPreLayout();
                    if (i1 == 0) { block = 6; continue; }
                case 3:
                    i1 = ((api.androidx.recyclerview.widget.RecyclerView$LayoutParams) o0).isItemChanged();
                    if (i1 != 0) { block = 5; continue; }
                case 4:
                    i1 = ((api.androidx.recyclerview.widget.RecyclerView$LayoutParams) o0).isViewInvalid();
                    if (i1 == 0) { block = 6; continue; }
                case 5:
                    arg1 = ((api.androidx.recyclerview.widget.RecyclerView$LayoutParams) o0).mDecorInsets;
                    return arg1;
                case 6:
                    o1 = ((api.androidx.recyclerview.widget.RecyclerView$LayoutParams) o0).mDecorInsets;
                    i2 = 0;
                    o2 = null;
                    ((api.android.graphics.Rect) o1).set(i2, i2, i2, i2);
                    o3 = ((api.androidx.recyclerview.widget.RecyclerView) self).mItemDecorations;
                    i3 = ((api.java.util.ArrayList) o3).size();
                    i4 = i2;
                case 7:
                    if (i4 >= i3) { block = 9; continue; }
                case 8:
                    o5 = ((api.androidx.recyclerview.widget.RecyclerView) self).mTempRect;
                    ((api.android.graphics.Rect) o5).set(i2, i2, i2, i2);
                    o5 = ((api.androidx.recyclerview.widget.RecyclerView) self).mItemDecorations;
                    o5 = ((api.java.util.ArrayList) o5).get(i4);
                    o5 = bridge.Runtime.cast(o5, api.androidx.recyclerview.widget.RecyclerView$ItemDecoration.class);
                    o6 = ((api.androidx.recyclerview.widget.RecyclerView) self).mTempRect;
                    o7 = ((api.androidx.recyclerview.widget.RecyclerView) self).mState;
                    ((api.androidx.recyclerview.widget.RecyclerView$ItemDecoration) o5).getItemOffsets(o6, arg1, self, o7);
                    i5 = ((api.android.graphics.Rect) o1).left;
                    o6 = ((api.androidx.recyclerview.widget.RecyclerView) self).mTempRect;
                    i7 = ((api.android.graphics.Rect) o6).left;
                    i5 = i5 + i7;
                    ((api.android.graphics.Rect) o1).left = i5;
                    i5 = ((api.android.graphics.Rect) o1).top;
                    i7 = ((api.android.graphics.Rect) o6).top;
                    i5 = i5 + i7;
                    ((api.android.graphics.Rect) o1).top = i5;
                    i5 = ((api.android.graphics.Rect) o1).right;
                    i7 = ((api.android.graphics.Rect) o6).right;
                    i5 = i5 + i7;
                    ((api.android.graphics.Rect) o1).right = i5;
                    i5 = ((api.android.graphics.Rect) o1).bottom;
                    i6 = ((api.android.graphics.Rect) o6).bottom;
                    i5 = i5 + i6;
                    ((api.android.graphics.Rect) o1).bottom = i5;
                    i4 = i4 + 1;
                    block = 7; continue;
                case 9:
                    ((api.androidx.recyclerview.widget.RecyclerView$LayoutParams) o0).mInsetsDirty = i2;
                    return o1;
            }
        }
    }

    /** getItemDecorationAt(I)Landroidx/recyclerview/widget/RecyclerView$ItemDecoration; */
    public static Object getItemDecorationAt(Object self, int arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, oA1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.androidx.recyclerview.widget.RecyclerView) self).getItemDecorationCount();
                    if (arg1 < 0) { block = 3; continue; }
                case 1:
                    if (arg1 >= i0) { block = 3; continue; }
                case 2:
                    o0 = ((api.androidx.recyclerview.widget.RecyclerView) self).mItemDecorations;
                    oA1 = ((api.java.util.ArrayList) o0).get(arg1);
                    oA1 = bridge.Runtime.cast(oA1, api.androidx.recyclerview.widget.RecyclerView$ItemDecoration.class);
                    return oA1;
                case 3:
                    o1 = api.java.lang.IndexOutOfBoundsException.$allocate();
                    o2 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o2).$init();
                    ((api.java.lang.StringBuilder) o2).append(arg1);
                    oA1 = " is an invalid index for size ";
                    ((api.java.lang.StringBuilder) o2).append(oA1);
                    ((api.java.lang.StringBuilder) o2).append(i0);
                    oA1 = ((api.java.lang.StringBuilder) o2).$toString();
                    ((api.java.lang.IndexOutOfBoundsException) o1).$init(oA1);
                    throw (Throwable) o1;
            }
        }
    }

    /** getItemDecorationCount()I */
    public static int getItemDecorationCount(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = ((api.androidx.recyclerview.widget.RecyclerView) self).mItemDecorations;
        i0 = ((api.java.util.ArrayList) o0).size();
        return i0;
    }

    /** getLayoutManager()Landroidx/recyclerview/widget/RecyclerView$LayoutManager; */
    public static Object getLayoutManager(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.recyclerview.widget.RecyclerView) self).mLayout;
        return o0;
    }

    /** getMaxFlingVelocity()I */
    public static int getMaxFlingVelocity(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.androidx.recyclerview.widget.RecyclerView) self).mMaxFlingVelocity;
        return i0;
    }

    /** getMinFlingVelocity()I */
    public static int getMinFlingVelocity(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.androidx.recyclerview.widget.RecyclerView) self).mMinFlingVelocity;
        return i0;
    }

    /** getNanoTime()J */
    public static long getNanoTime(Object self) throws Throwable {
        int i0 = 0;
        long l0 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = api.androidx.recyclerview.widget.RecyclerView.ALLOW_THREAD_GAP_WORK;
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    l0 = api.java.lang.System.nanoTime();
                    return l0;
                case 2:
                    l0 = 0L;
                    return l0;
            }
        }
    }

    /** getOnFlingListener()Landroidx/recyclerview/widget/RecyclerView$OnFlingListener; */
    public static Object getOnFlingListener(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.recyclerview.widget.RecyclerView) self).mOnFlingListener;
        return o0;
    }

    /** getPreserveFocusAfterLayout()Z */
    public static int getPreserveFocusAfterLayout(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.androidx.recyclerview.widget.RecyclerView) self).mPreserveFocusAfterLayout;
        return i0;
    }

    /** getRecycledViewPool()Landroidx/recyclerview/widget/RecyclerView$RecycledViewPool; */
    public static Object getRecycledViewPool(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.recyclerview.widget.RecyclerView) self).mRecycler;
        o0 = ((api.androidx.recyclerview.widget.RecyclerView$Recycler) o0).getRecycledViewPool();
        return o0;
    }

    /** getScrollState()I */
    public static int getScrollState(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.androidx.recyclerview.widget.RecyclerView) self).mScrollState;
        return i0;
    }

    /** hasFixedSize()Z */
    public static int hasFixedSize(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.androidx.recyclerview.widget.RecyclerView) self).mHasFixedSize;
        return i0;
    }

    /** hasNestedScrollingParent()Z */
    public static int hasNestedScrollingParent(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = ((api.androidx.recyclerview.widget.RecyclerView) self).getScrollingChildHelper();
        i0 = ((api.androidx.core.view.NestedScrollingChildHelper) o0).hasNestedScrollingParent();
        return i0;
    }

    /** hasNestedScrollingParent(I)Z */
    public static int hasNestedScrollingParent$2(Object self, int arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.recyclerview.widget.RecyclerView) self).getScrollingChildHelper();
        arg1 = ((api.androidx.core.view.NestedScrollingChildHelper) o0).hasNestedScrollingParent(arg1);
        return arg1;
    }

    /** hasPendingAdapterUpdates()Z */
    public static int hasPendingAdapterUpdates(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.androidx.recyclerview.widget.RecyclerView) self).mFirstLayoutComplete;
                    if (i0 == 0) { block = 5; continue; }
                case 1:
                    i0 = ((api.androidx.recyclerview.widget.RecyclerView) self).mDataSetHasChangedAfterLayout;
                    if (i0 != 0) { block = 5; continue; }
                case 2:
                    o0 = ((api.androidx.recyclerview.widget.RecyclerView) self).mAdapterHelper;
                    i0 = ((api.androidx.recyclerview.widget.AdapterHelper) o0).hasPendingUpdates();
                    if (i0 == 0) { block = 4; continue; }
                case 3:
                    block = 5; continue;
                case 4:
                    i0 = 0;
                    o0 = null;
                    block = 6; continue;
                case 5:
                    i0 = 1;
                case 6:
                    return i0;
            }
        }
    }

    /** initAdapterManager()V */
    public static void initAdapterManager(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = api.androidx.recyclerview.widget.AdapterHelper.$allocate();
        o1 = api.androidx.recyclerview.widget.RecyclerView$6.$allocate();
        ((api.androidx.recyclerview.widget.RecyclerView$6) o1).$init(self);
        ((api.androidx.recyclerview.widget.AdapterHelper) o0).$init(o1);
        ((api.androidx.recyclerview.widget.RecyclerView) self).mAdapterHelper = o0;
        return;
    }

    /** initFastScroller(Landroid/graphics/drawable/StateListDrawable;Landroid/graphics/drawable/Drawable;Landroid/graphics/drawable/StateListDrawable;Landroid/graphics/drawable/Drawable;)V */
    public static void initFastScroller(Object self, Object arg1, Object arg2, Object arg3, Object arg4) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null;
        int i2 = 0, i7 = 0, i8 = 0, i9 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 == null) { block = 5; continue; }
                case 1:
                    if (arg2 == null) { block = 5; continue; }
                case 2:
                    if (arg3 == null) { block = 5; continue; }
                case 3:
                    if (arg4 == null) { block = 5; continue; }
                case 4:
                    o0 = ((api.android.view.View) self).getContext();
                    o0 = ((api.android.content.Context) o0).getResources();
                    o1 = api.androidx.recyclerview.widget.FastScroller.$allocate();
                    i2 = api.androidx.recyclerview.R$dimen.fastscroll_default_thickness;
                    i7 = ((api.android.content.res.Resources) o0).getDimensionPixelSize(i2);
                    i2 = api.androidx.recyclerview.R$dimen.fastscroll_minimum_range;
                    i8 = ((api.android.content.res.Resources) o0).getDimensionPixelSize(i2);
                    i2 = api.androidx.recyclerview.R$dimen.fastscroll_margin;
                    i9 = ((api.android.content.res.Resources) o0).getDimensionPixelOffset(i2);
                    o2 = self;
                    o3 = arg1;
                    o4 = arg2;
                    o5 = arg3;
                    o6 = arg4;
                    ((api.androidx.recyclerview.widget.FastScroller) o1).$init(o2, o3, o4, o5, o6, i7, i8, i9);
                    return;
                case 5:
                    arg1 = api.java.lang.IllegalArgumentException.$allocate();
                    arg2 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) arg2).$init();
                    arg3 = "Trying to set fast scroller without both required drawables.";
                    ((api.java.lang.StringBuilder) arg2).append(arg3);
                    arg3 = ((api.androidx.recyclerview.widget.RecyclerView) self).exceptionLabel();
                    ((api.java.lang.StringBuilder) arg2).append(arg3);
                    arg2 = ((api.java.lang.StringBuilder) arg2).$toString();
                    ((api.java.lang.IllegalArgumentException) arg1).$init(arg2);
                    throw (Throwable) arg1;
            }
        }
    }

    /** invalidateGlows()V */
    public static void invalidateGlows(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        ((api.androidx.recyclerview.widget.RecyclerView) self).mBottomGlow = o0;
        ((api.androidx.recyclerview.widget.RecyclerView) self).mTopGlow = o0;
        ((api.androidx.recyclerview.widget.RecyclerView) self).mRightGlow = o0;
        ((api.androidx.recyclerview.widget.RecyclerView) self).mLeftGlow = o0;
        return;
    }

    /** invalidateItemDecorations()V */
    public static void invalidateItemDecorations(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.recyclerview.widget.RecyclerView) self).mItemDecorations;
                    i0 = ((api.java.util.ArrayList) o0).size();
                    if (i0 != 0) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    o0 = ((api.androidx.recyclerview.widget.RecyclerView) self).mLayout;
                    if (o0 == null) { block = 4; continue; }
                case 3:
                    o1 = "Cannot invalidate item decorations during a scroll or layout";
                    ((api.androidx.recyclerview.widget.RecyclerView$LayoutManager) o0).assertNotInLayoutOrScroll(o1);
                case 4:
                    ((api.androidx.recyclerview.widget.RecyclerView) self).markItemDecorInsetsDirty();
                    ((api.androidx.recyclerview.widget.RecyclerView) self).requestLayout();
                    return;
            }
        }
    }

    /** isAccessibilityEnabled()Z */
    public static int isAccessibilityEnabled(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.recyclerview.widget.RecyclerView) self).mAccessibilityManager;
                    if (o0 == null) { block = 3; continue; }
                case 1:
                    i0 = ((api.android.view.accessibility.AccessibilityManager) o0).isEnabled();
                    if (i0 == 0) { block = 3; continue; }
                case 2:
                    i0 = 1;
                    block = 4; continue;
                case 3:
                    i0 = 0;
                    o0 = null;
                case 4:
                    return i0;
            }
        }
    }

    /** isAnimating()Z */
    public static int isAnimating(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.recyclerview.widget.RecyclerView) self).mItemAnimator;
                    if (o0 == null) { block = 3; continue; }
                case 1:
                    i0 = ((api.androidx.recyclerview.widget.RecyclerView$ItemAnimator) o0).isRunning();
                    if (i0 == 0) { block = 3; continue; }
                case 2:
                    i0 = 1;
                    block = 4; continue;
                case 3:
                    i0 = 0;
                    o0 = null;
                case 4:
                    return i0;
            }
        }
    }

    /** isAttachedToWindow()Z */
    public static int isAttachedToWindow(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.androidx.recyclerview.widget.RecyclerView) self).mIsAttached;
        return i0;
    }

    /** isComputingLayout()Z */
    public static int isComputingLayout(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.androidx.recyclerview.widget.RecyclerView) self).mLayoutOrScrollCounter;
                    if (i0 <= 0) { block = 2; continue; }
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

    /** isLayoutFrozen()Z */
    public static int isLayoutFrozen(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.androidx.recyclerview.widget.RecyclerView) self).isLayoutSuppressed();
        return i0;
    }

    /** isLayoutSuppressed()Z */
    public static int isLayoutSuppressed(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.androidx.recyclerview.widget.RecyclerView) self).mLayoutSuppressed;
        return i0;
    }

    /** isNestedScrollingEnabled()Z */
    public static int isNestedScrollingEnabled(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = ((api.androidx.recyclerview.widget.RecyclerView) self).getScrollingChildHelper();
        i0 = ((api.androidx.core.view.NestedScrollingChildHelper) o0).isNestedScrollingEnabled();
        return i0;
    }

    /** jumpToPositionForSmoothScroller(I)V */
    public static void jumpToPositionForSmoothScroller(Object self, int arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.recyclerview.widget.RecyclerView) self).mLayout;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    i0 = 2;
                    ((api.androidx.recyclerview.widget.RecyclerView) self).setScrollState(i0);
                    o0 = ((api.androidx.recyclerview.widget.RecyclerView) self).mLayout;
                    ((api.androidx.recyclerview.widget.RecyclerView$LayoutManager) o0).scrollToPosition(arg1);
                    ((api.android.view.View) self).awakenScrollBars();
                    return;
            }
        }
    }

    /** markItemDecorInsetsDirty()V */
    public static void markItemDecorInsetsDirty(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.recyclerview.widget.RecyclerView) self).mChildHelper;
                    i0 = ((api.androidx.recyclerview.widget.ChildHelper) o0).getUnfilteredChildCount();
                    i1 = 0;
                    o1 = null;
                case 1:
                    if (i1 >= i0) { block = 3; continue; }
                case 2:
                    o2 = ((api.androidx.recyclerview.widget.RecyclerView) self).mChildHelper;
                    o2 = ((api.androidx.recyclerview.widget.ChildHelper) o2).getUnfilteredChildAt(i1);
                    o2 = ((api.android.view.View) o2).getLayoutParams();
                    o2 = bridge.Runtime.cast(o2, api.androidx.recyclerview.widget.RecyclerView$LayoutParams.class);
                    i3 = 1;
                    ((api.androidx.recyclerview.widget.RecyclerView$LayoutParams) o2).mInsetsDirty = i3;
                    i1 = i1 + 1;
                    block = 1; continue;
                case 3:
                    o0 = ((api.androidx.recyclerview.widget.RecyclerView) self).mRecycler;
                    ((api.androidx.recyclerview.widget.RecyclerView$Recycler) o0).markItemDecorInsetsDirty();
                    return;
            }
        }
    }

    /** markKnownViewsInvalid()V */
    public static void markKnownViewsInvalid(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.recyclerview.widget.RecyclerView) self).mChildHelper;
                    i0 = ((api.androidx.recyclerview.widget.ChildHelper) o0).getUnfilteredChildCount();
                    i1 = 0;
                    o1 = null;
                case 1:
                    if (i1 >= i0) { block = 6; continue; }
                case 2:
                    o2 = ((api.androidx.recyclerview.widget.RecyclerView) self).mChildHelper;
                    o2 = ((api.androidx.recyclerview.widget.ChildHelper) o2).getUnfilteredChildAt(i1);
                    o2 = api.androidx.recyclerview.widget.RecyclerView.getChildViewHolderInt(o2);
                    if (o2 == null) { block = 5; continue; }
                case 3:
                    i3 = ((api.androidx.recyclerview.widget.RecyclerView$ViewHolder) o2).shouldIgnore();
                    if (i3 != 0) { block = 5; continue; }
                case 4:
                    i3 = 6;
                    ((api.androidx.recyclerview.widget.RecyclerView$ViewHolder) o2).addFlags(i3);
                case 5:
                    i1 = i1 + 1;
                    block = 1; continue;
                case 6:
                    ((api.androidx.recyclerview.widget.RecyclerView) self).markItemDecorInsetsDirty();
                    o0 = ((api.androidx.recyclerview.widget.RecyclerView) self).mRecycler;
                    ((api.androidx.recyclerview.widget.RecyclerView$Recycler) o0).markKnownViewsInvalid();
                    return;
            }
        }
    }

    /** offsetChildrenHorizontal(I)V */
    public static void offsetChildrenHorizontal(Object self, int arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.recyclerview.widget.RecyclerView) self).mChildHelper;
                    i0 = ((api.androidx.recyclerview.widget.ChildHelper) o0).getChildCount();
                    i1 = 0;
                    o1 = null;
                case 1:
                    if (i1 >= i0) { block = 3; continue; }
                case 2:
                    o2 = ((api.androidx.recyclerview.widget.RecyclerView) self).mChildHelper;
                    o2 = ((api.androidx.recyclerview.widget.ChildHelper) o2).getChildAt(i1);
                    ((api.android.view.View) o2).offsetLeftAndRight(arg1);
                    i1 = i1 + 1;
                    block = 1; continue;
                case 3:
                    return;
            }
        }
    }

    /** offsetChildrenVertical(I)V */
    public static void offsetChildrenVertical(Object self, int arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.recyclerview.widget.RecyclerView) self).mChildHelper;
                    i0 = ((api.androidx.recyclerview.widget.ChildHelper) o0).getChildCount();
                    i1 = 0;
                    o1 = null;
                case 1:
                    if (i1 >= i0) { block = 3; continue; }
                case 2:
                    o2 = ((api.androidx.recyclerview.widget.RecyclerView) self).mChildHelper;
                    o2 = ((api.androidx.recyclerview.widget.ChildHelper) o2).getChildAt(i1);
                    ((api.android.view.View) o2).offsetTopAndBottom(arg1);
                    i1 = i1 + 1;
                    block = 1; continue;
                case 3:
                    return;
            }
        }
    }

    /** offsetPositionRecordsForInsert(II)V */
    public static void offsetPositionRecordsForInsert(Object self, int arg1, int arg2) throws Throwable {
        Object o0 = null, o1 = null, o3 = null;
        int i0 = 0, i1 = 0, i2 = 0, i4 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.recyclerview.widget.RecyclerView) self).mChildHelper;
                    i0 = ((api.androidx.recyclerview.widget.ChildHelper) o0).getUnfilteredChildCount();
                    i1 = 0;
                    o1 = null;
                    i2 = i1;
                case 1:
                    if (i2 >= i0) { block = 7; continue; }
                case 2:
                    o3 = ((api.androidx.recyclerview.widget.RecyclerView) self).mChildHelper;
                    o3 = ((api.androidx.recyclerview.widget.ChildHelper) o3).getUnfilteredChildAt(i2);
                    o3 = api.androidx.recyclerview.widget.RecyclerView.getChildViewHolderInt(o3);
                    if (o3 == null) { block = 6; continue; }
                case 3:
                    i4 = ((api.androidx.recyclerview.widget.RecyclerView$ViewHolder) o3).shouldIgnore();
                    if (i4 != 0) { block = 6; continue; }
                case 4:
                    i4 = ((api.androidx.recyclerview.widget.RecyclerView$ViewHolder) o3).mPosition;
                    if (i4 < arg1) { block = 6; continue; }
                case 5:
                    ((api.androidx.recyclerview.widget.RecyclerView$ViewHolder) o3).offsetPosition(arg2, i1);
                    o3 = ((api.androidx.recyclerview.widget.RecyclerView) self).mState;
                    i4 = 1;
                    ((api.androidx.recyclerview.widget.RecyclerView$State) o3).mStructureChanged = i4;
                case 6:
                    i2 = i2 + 1;
                    block = 1; continue;
                case 7:
                    o0 = ((api.androidx.recyclerview.widget.RecyclerView) self).mRecycler;
                    ((api.androidx.recyclerview.widget.RecyclerView$Recycler) o0).offsetPositionRecordsForInsert(arg1, arg2);
                    ((api.androidx.recyclerview.widget.RecyclerView) self).requestLayout();
                    return;
            }
        }
    }

    /** offsetPositionRecordsForMove(II)V */
    public static void offsetPositionRecordsForMove(Object self, int arg1, int arg2) throws Throwable {
        Object o0 = null, o5 = null, o7 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i8 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.recyclerview.widget.RecyclerView) self).mChildHelper;
                    i0 = ((api.androidx.recyclerview.widget.ChildHelper) o0).getUnfilteredChildCount();
                    i1 = 1;
                    if (arg1 >= arg2) { block = 2; continue; }
                case 1:
                    i2 = -1;
                    i3 = arg1;
                    i4 = arg2;
                    block = 3; continue;
                case 2:
                    i4 = arg1;
                    i3 = arg2;
                    i2 = i1;
                case 3:
                    i5 = 0;
                    o5 = null;
                    i6 = i5;
                case 4:
                    if (i6 >= i0) { block = 14; continue; }
                case 5:
                    o7 = ((api.androidx.recyclerview.widget.RecyclerView) self).mChildHelper;
                    o7 = ((api.androidx.recyclerview.widget.ChildHelper) o7).getUnfilteredChildAt(i6);
                    o7 = api.androidx.recyclerview.widget.RecyclerView.getChildViewHolderInt(o7);
                    if (o7 == null) { block = 13; continue; }
                case 6:
                    i8 = ((api.androidx.recyclerview.widget.RecyclerView$ViewHolder) o7).mPosition;
                    if (i8 < i3) { block = 13; continue; }
                case 7:
                    if (i8 <= i4) { block = 9; continue; }
                case 8:
                    block = 13; continue;
                case 9:
                    if (i8 != arg1) { block = 11; continue; }
                case 10:
                    i8 = arg2 - arg1;
                    ((api.androidx.recyclerview.widget.RecyclerView$ViewHolder) o7).offsetPosition(i8, i5);
                    block = 12; continue;
                case 11:
                    ((api.androidx.recyclerview.widget.RecyclerView$ViewHolder) o7).offsetPosition(i2, i5);
                case 12:
                    o7 = ((api.androidx.recyclerview.widget.RecyclerView) self).mState;
                    ((api.androidx.recyclerview.widget.RecyclerView$State) o7).mStructureChanged = i1;
                case 13:
                    i6 = i6 + 1;
                    block = 4; continue;
                case 14:
                    o0 = ((api.androidx.recyclerview.widget.RecyclerView) self).mRecycler;
                    ((api.androidx.recyclerview.widget.RecyclerView$Recycler) o0).offsetPositionRecordsForMove(arg1, arg2);
                    ((api.androidx.recyclerview.widget.RecyclerView) self).requestLayout();
                    return;
            }
        }
    }

    /** offsetPositionRecordsForRemove(IIZ)V */
    public static void offsetPositionRecordsForRemove(Object self, int arg1, int arg2, int arg3) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i0 = 0, i1 = 0, i2 = 0, i4 = 0, i5 = 0, i6 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = arg1 + arg2;
                    o1 = ((api.androidx.recyclerview.widget.RecyclerView) self).mChildHelper;
                    i1 = ((api.androidx.recyclerview.widget.ChildHelper) o1).getUnfilteredChildCount();
                    i2 = 0;
                    o2 = null;
                case 1:
                    if (i2 >= i1) { block = 9; continue; }
                case 2:
                    o3 = ((api.androidx.recyclerview.widget.RecyclerView) self).mChildHelper;
                    o3 = ((api.androidx.recyclerview.widget.ChildHelper) o3).getUnfilteredChildAt(i2);
                    o3 = api.androidx.recyclerview.widget.RecyclerView.getChildViewHolderInt(o3);
                    if (o3 == null) { block = 8; continue; }
                case 3:
                    i4 = ((api.androidx.recyclerview.widget.RecyclerView$ViewHolder) o3).shouldIgnore();
                    if (i4 != 0) { block = 8; continue; }
                case 4:
                    i4 = ((api.androidx.recyclerview.widget.RecyclerView$ViewHolder) o3).mPosition;
                    i5 = 1;
                    if (i4 < i0) { block = 6; continue; }
                case 5:
                    i4 = -arg2;
                    ((api.androidx.recyclerview.widget.RecyclerView$ViewHolder) o3).offsetPosition(i4, arg3);
                    o3 = ((api.androidx.recyclerview.widget.RecyclerView) self).mState;
                    ((api.androidx.recyclerview.widget.RecyclerView$State) o3).mStructureChanged = i5;
                    block = 8; continue;
                case 6:
                    if (i4 < arg1) { block = 8; continue; }
                case 7:
                    i4 = arg1 + -1;
                    i6 = -arg2;
                    ((api.androidx.recyclerview.widget.RecyclerView$ViewHolder) o3).flagRemovedAndOffsetPosition(i4, i6, arg3);
                    o3 = ((api.androidx.recyclerview.widget.RecyclerView) self).mState;
                    ((api.androidx.recyclerview.widget.RecyclerView$State) o3).mStructureChanged = i5;
                case 8:
                    i2 = i2 + 1;
                    block = 1; continue;
                case 9:
                    o0 = ((api.androidx.recyclerview.widget.RecyclerView) self).mRecycler;
                    ((api.androidx.recyclerview.widget.RecyclerView$Recycler) o0).offsetPositionRecordsForRemove(arg1, arg2, arg3);
                    ((api.androidx.recyclerview.widget.RecyclerView) self).requestLayout();
                    return;
            }
        }
    }

    /** onAttachedToWindow()V */
    public static void onAttachedToWindow(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0;
        long l3 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.android.view.ViewGroup) self).$parent$onAttachedToWindow();
                    i0 = 0;
                    o0 = null;
                    ((api.androidx.recyclerview.widget.RecyclerView) self).mLayoutOrScrollCounter = i0;
                    i1 = 1;
                    ((api.androidx.recyclerview.widget.RecyclerView) self).mIsAttached = i1;
                    i2 = ((api.androidx.recyclerview.widget.RecyclerView) self).mFirstLayoutComplete;
                    if (i2 == 0) { block = 3; continue; }
                case 1:
                    i2 = ((api.android.view.View) self).isLayoutRequested();
                    if (i2 != 0) { block = 3; continue; }
                case 2:
                    block = 4; continue;
                case 3:
                    i1 = i0;
                case 4:
                    ((api.androidx.recyclerview.widget.RecyclerView) self).mFirstLayoutComplete = i1;
                    o1 = ((api.androidx.recyclerview.widget.RecyclerView) self).mLayout;
                    if (o1 == null) { block = 6; continue; }
                case 5:
                    ((api.androidx.recyclerview.widget.RecyclerView$LayoutManager) o1).dispatchAttachedToWindow(self);
                case 6:
                    ((api.androidx.recyclerview.widget.RecyclerView) self).mPostedAnimatorRunner = i0;
                    i0 = api.androidx.recyclerview.widget.RecyclerView.ALLOW_THREAD_GAP_WORK;
                    if (i0 == 0) { block = 15; continue; }
                case 7:
                    o0 = api.androidx.recyclerview.widget.GapWorker.sGapWorker;
                    o1 = ((api.java.lang.ThreadLocal) o0).get();
                    o1 = bridge.Runtime.cast(o1, api.androidx.recyclerview.widget.GapWorker.class);
                    ((api.androidx.recyclerview.widget.RecyclerView) self).mGapWorker = o1;
                    if (o1 != null) { block = 14; continue; }
                case 8:
                    o1 = api.androidx.recyclerview.widget.GapWorker.$allocate();
                    ((api.androidx.recyclerview.widget.GapWorker) o1).$init();
                    ((api.androidx.recyclerview.widget.RecyclerView) self).mGapWorker = o1;
                    o1 = api.androidx.core.view.ViewCompat.getDisplay(self);
                    i2 = ((api.android.view.View) self).isInEditMode();
                    if (i2 != 0) { block = 12; continue; }
                case 9:
                    if (o1 == null) { block = 12; continue; }
                case 10:
                    i1 = Float.floatToRawIntBits(((api.android.view.Display) o1).getRefreshRate());
                    i2 = 0x41f00000;
                    i2 = bridge.Runtime.cmpl(Float.intBitsToFloat(i1), Float.intBitsToFloat(i2));
                    if (i2 < 0) { block = 12; continue; }
                case 11:
                    block = 13; continue;
                case 12:
                    i1 = 0x42700000;
                case 13:
                    o2 = ((api.androidx.recyclerview.widget.RecyclerView) self).mGapWorker;
                    i3 = 0x4e6e6b28;
                    i3 = Float.floatToRawIntBits(Float.intBitsToFloat(i3) / Float.intBitsToFloat(i1));
                    l3 = (long) Float.intBitsToFloat(i3);
                    ((api.androidx.recyclerview.widget.GapWorker) o2).mFrameIntervalNs = l3;
                    ((api.java.lang.ThreadLocal) o0).set(o2);
                case 14:
                    o0 = ((api.androidx.recyclerview.widget.RecyclerView) self).mGapWorker;
                    ((api.androidx.recyclerview.widget.GapWorker) o0).add(self);
                case 15:
                    return;
            }
        }
    }

    /** onChildAttachedToWindow(Landroid/view/View;)V */
    public static void onChildAttachedToWindow(Object self, Object arg1) throws Throwable {
        return;
    }

    /** onChildDetachedFromWindow(Landroid/view/View;)V */
    public static void onChildDetachedFromWindow(Object self, Object arg1) throws Throwable {
        return;
    }

    /** onDetachedFromWindow()V */
    public static void onDetachedFromWindow(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.android.view.ViewGroup) self).$parent$onDetachedFromWindow();
                    o0 = ((api.androidx.recyclerview.widget.RecyclerView) self).mItemAnimator;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    ((api.androidx.recyclerview.widget.RecyclerView$ItemAnimator) o0).endAnimations();
                case 2:
                    ((api.androidx.recyclerview.widget.RecyclerView) self).stopScroll();
                    i0 = 0;
                    o0 = null;
                    ((api.androidx.recyclerview.widget.RecyclerView) self).mIsAttached = i0;
                    o0 = ((api.androidx.recyclerview.widget.RecyclerView) self).mLayout;
                    if (o0 == null) { block = 4; continue; }
                case 3:
                    o1 = ((api.androidx.recyclerview.widget.RecyclerView) self).mRecycler;
                    ((api.androidx.recyclerview.widget.RecyclerView$LayoutManager) o0).dispatchDetachedFromWindow(self, o1);
                case 4:
                    o0 = ((api.androidx.recyclerview.widget.RecyclerView) self).mPendingAccessibilityImportanceChange;
                    ((api.java.util.List) o0).clear();
                    o0 = ((api.androidx.recyclerview.widget.RecyclerView) self).mItemAnimatorRunner;
                    ((api.android.view.View) self).removeCallbacks(o0);
                    o0 = ((api.androidx.recyclerview.widget.RecyclerView) self).mViewInfoStore;
                    ((api.androidx.recyclerview.widget.ViewInfoStore) o0).onDetach();
                    i0 = api.androidx.recyclerview.widget.RecyclerView.ALLOW_THREAD_GAP_WORK;
                    if (i0 == 0) { block = 7; continue; }
                case 5:
                    o0 = ((api.androidx.recyclerview.widget.RecyclerView) self).mGapWorker;
                    if (o0 == null) { block = 7; continue; }
                case 6:
                    ((api.androidx.recyclerview.widget.GapWorker) o0).remove(self);
                    i0 = 0;
                    o0 = null;
                    ((api.androidx.recyclerview.widget.RecyclerView) self).mGapWorker = o0;
                case 7:
                    return;
            }
        }
    }

    /** onDraw(Landroid/graphics/Canvas;)V */
    public static void onDraw(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.android.view.View) self).$parent$onDraw(arg1);
                    o0 = ((api.androidx.recyclerview.widget.RecyclerView) self).mItemDecorations;
                    i0 = ((api.java.util.ArrayList) o0).size();
                    i1 = 0;
                    o1 = null;
                case 1:
                    if (i1 >= i0) { block = 3; continue; }
                case 2:
                    o2 = ((api.androidx.recyclerview.widget.RecyclerView) self).mItemDecorations;
                    o2 = ((api.java.util.ArrayList) o2).get(i1);
                    o2 = bridge.Runtime.cast(o2, api.androidx.recyclerview.widget.RecyclerView$ItemDecoration.class);
                    o3 = ((api.androidx.recyclerview.widget.RecyclerView) self).mState;
                    ((api.androidx.recyclerview.widget.RecyclerView$ItemDecoration) o2).onDraw(arg1, self, o3);
                    i1 = i1 + 1;
                    block = 1; continue;
                case 3:
                    return;
            }
        }
    }

    /** onEnterLayoutOrScroll()V */
    public static void onEnterLayoutOrScroll(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.androidx.recyclerview.widget.RecyclerView) self).mLayoutOrScrollCounter;
        i0 = i0 + 1;
        ((api.androidx.recyclerview.widget.RecyclerView) self).mLayoutOrScrollCounter = i0;
        return;
    }

    /** onExitLayoutOrScroll()V */
    public static void onExitLayoutOrScroll(Object self) throws Throwable {
        int i0 = 0;
        i0 = 1;
        ((api.androidx.recyclerview.widget.RecyclerView) self).onExitLayoutOrScroll(i0);
        return;
    }

    /** onExitLayoutOrScroll(Z)V */
    public static void onExitLayoutOrScroll$2(Object self, int arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.androidx.recyclerview.widget.RecyclerView) self).mLayoutOrScrollCounter;
                    i1 = 1;
                    i0 = i0 - i1;
                    ((api.androidx.recyclerview.widget.RecyclerView) self).mLayoutOrScrollCounter = i0;
                    if (i0 >= i1) { block = 3; continue; }
                case 1:
                    i0 = 0;
                    o0 = null;
                    ((api.androidx.recyclerview.widget.RecyclerView) self).mLayoutOrScrollCounter = i0;
                    if (arg1 == 0) { block = 3; continue; }
                case 2:
                    ((api.androidx.recyclerview.widget.RecyclerView) self).dispatchContentChangedIfNecessary();
                    ((api.androidx.recyclerview.widget.RecyclerView) self).dispatchPendingImportantForAccessibilityChanges();
                case 3:
                    return;
            }
        }
    }

    /** onGenericMotionEvent(Landroid/view/MotionEvent;)Z */
    public static int onGenericMotionEvent(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.recyclerview.widget.RecyclerView) self).mLayout;
                    i1 = 0;
                    o1 = null;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    return i1;
                case 2:
                    i0 = ((api.androidx.recyclerview.widget.RecyclerView) self).mLayoutSuppressed;
                    if (i0 == 0) { block = 4; continue; }
                case 3:
                    return i1;
                case 4:
                    i0 = ((api.android.view.MotionEvent) arg1).getAction();
                    i2 = 8;
                    if (i0 != i2) { block = 21; continue; }
                case 5:
                    i0 = ((api.android.view.MotionEvent) arg1).getSource();
                    i0 = i0 & 2;
                    i2 = 0;
                    o2 = null;
                    if (i0 == 0) { block = 12; continue; }
                case 6:
                    o0 = ((api.androidx.recyclerview.widget.RecyclerView) self).mLayout;
                    i0 = ((api.androidx.recyclerview.widget.RecyclerView$LayoutManager) o0).canScrollVertically();
                    if (i0 == 0) { block = 8; continue; }
                case 7:
                    i0 = 9;
                    i0 = Float.floatToRawIntBits(((api.android.view.MotionEvent) arg1).getAxisValue(i0));
                    i0 = Float.floatToRawIntBits(-Float.intBitsToFloat(i0));
                    block = 9; continue;
                case 8:
                    i0 = i2;
                case 9:
                    o3 = ((api.androidx.recyclerview.widget.RecyclerView) self).mLayout;
                    i3 = ((api.androidx.recyclerview.widget.RecyclerView$LayoutManager) o3).canScrollHorizontally();
                    if (i3 == 0) { block = 11; continue; }
                case 10:
                    i3 = 10;
                    i3 = Float.floatToRawIntBits(((api.android.view.MotionEvent) arg1).getAxisValue(i3));
                    block = 18; continue;
                case 11:
                    i3 = i2;
                    block = 18; continue;
                case 12:
                    i0 = ((api.android.view.MotionEvent) arg1).getSource();
                    i3 = 0x400000;
                    i0 = i0 & i3;
                    if (i0 == 0) { block = 17; continue; }
                case 13:
                    i0 = 26;
                    i0 = Float.floatToRawIntBits(((api.android.view.MotionEvent) arg1).getAxisValue(i0));
                    o3 = ((api.androidx.recyclerview.widget.RecyclerView) self).mLayout;
                    i3 = ((api.androidx.recyclerview.widget.RecyclerView$LayoutManager) o3).canScrollVertically();
                    if (i3 == 0) { block = 15; continue; }
                case 14:
                    i0 = Float.floatToRawIntBits(-Float.intBitsToFloat(i0));
                    block = 11; continue;
                case 15:
                    o3 = ((api.androidx.recyclerview.widget.RecyclerView) self).mLayout;
                    i3 = ((api.androidx.recyclerview.widget.RecyclerView$LayoutManager) o3).canScrollHorizontally();
                    if (i3 == 0) { block = 17; continue; }
                case 16:
                    i3 = i0;
                    i0 = i2;
                    block = 18; continue;
                case 17:
                    i0 = i2;
                    i3 = i0;
                case 18:
                    i4 = bridge.Runtime.cmpl(Float.intBitsToFloat(i0), Float.intBitsToFloat(i2));
                    if (i4 != 0) { block = 20; continue; }
                case 19:
                    i2 = bridge.Runtime.cmpl(Float.intBitsToFloat(i3), Float.intBitsToFloat(i2));
                    if (i2 == 0) { block = 21; continue; }
                case 20:
                    i2 = Float.floatToRawIntBits(((api.androidx.recyclerview.widget.RecyclerView) self).mScaledHorizontalScrollFactor);
                    i3 = Float.floatToRawIntBits(Float.intBitsToFloat(i3) * Float.intBitsToFloat(i2));
                    i2 = (int) Float.intBitsToFloat(i3);
                    i3 = Float.floatToRawIntBits(((api.androidx.recyclerview.widget.RecyclerView) self).mScaledVerticalScrollFactor);
                    i0 = Float.floatToRawIntBits(Float.intBitsToFloat(i0) * Float.intBitsToFloat(i3));
                    i0 = (int) Float.intBitsToFloat(i0);
                    ((api.androidx.recyclerview.widget.RecyclerView) self).scrollByInternal(i2, i0, arg1);
                case 21:
                    return i1;
            }
        }
    }

    /** onInterceptTouchEvent(Landroid/view/MotionEvent;)Z */
    public static int onInterceptTouchEvent(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o3 = null, o4 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.androidx.recyclerview.widget.RecyclerView) self).mLayoutSuppressed;
                    i1 = 0;
                    o1 = null;
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    return i1;
                case 2:
                    i0 = 0;
                    o0 = null;
                    ((api.androidx.recyclerview.widget.RecyclerView) self).mInterceptingOnItemTouchListener = o0;
                    i0 = ((api.androidx.recyclerview.widget.RecyclerView) self).findInterceptingOnItemTouchListener(arg1);
                    i2 = 1;
                    if (i0 == 0) { block = 4; continue; }
                case 3:
                    ((api.androidx.recyclerview.widget.RecyclerView) self).cancelScroll();
                    return i2;
                case 4:
                    o0 = ((api.androidx.recyclerview.widget.RecyclerView) self).mLayout;
                    if (o0 != null) { block = 6; continue; }
                case 5:
                    return i1;
                case 6:
                    i0 = ((api.androidx.recyclerview.widget.RecyclerView$LayoutManager) o0).canScrollHorizontally();
                    o3 = ((api.androidx.recyclerview.widget.RecyclerView) self).mLayout;
                    i3 = ((api.androidx.recyclerview.widget.RecyclerView$LayoutManager) o3).canScrollVertically();
                    o4 = ((api.androidx.recyclerview.widget.RecyclerView) self).mVelocityTracker;
                    if (o4 != null) { block = 8; continue; }
                case 7:
                    o4 = api.android.view.VelocityTracker.obtain();
                    ((api.androidx.recyclerview.widget.RecyclerView) self).mVelocityTracker = o4;
                case 8:
                    o4 = ((api.androidx.recyclerview.widget.RecyclerView) self).mVelocityTracker;
                    ((api.android.view.VelocityTracker) o4).addMovement(arg1);
                    i4 = ((api.android.view.MotionEvent) arg1).getActionMasked();
                    i5 = ((api.android.view.MotionEvent) arg1).getActionIndex();
                    i6 = 2;
                    i7 = 0x3f000000;
                    if (i4 == 0) { block = 31; continue; }
                case 9:
                    if (i4 == i2) { block = 30; continue; }
                case 10:
                    if (i4 == i6) { block = 18; continue; }
                case 11:
                    i0 = 3;
                    if (i4 == i0) { block = 17; continue; }
                case 12:
                    i0 = 5;
                    if (i4 == i0) { block = 16; continue; }
                case 13:
                    i0 = 6;
                    if (i4 == i0) { block = 15; continue; }
                case 14:
                    block = 38; continue;
                case 15:
                    ((api.androidx.recyclerview.widget.RecyclerView) self).onPointerUp(arg1);
                    block = 38; continue;
                case 16:
                    i0 = ((api.android.view.MotionEvent) arg1).getPointerId(i5);
                    ((api.androidx.recyclerview.widget.RecyclerView) self).mScrollPointerId = i0;
                    i0 = Float.floatToRawIntBits(((api.android.view.MotionEvent) arg1).getX(i5));
                    i0 = Float.floatToRawIntBits(Float.intBitsToFloat(i0) + Float.intBitsToFloat(i7));
                    i0 = (int) Float.intBitsToFloat(i0);
                    ((api.androidx.recyclerview.widget.RecyclerView) self).mLastTouchX = i0;
                    ((api.androidx.recyclerview.widget.RecyclerView) self).mInitialTouchX = i0;
                    iA1 = Float.floatToRawIntBits(((api.android.view.MotionEvent) arg1).getY(i5));
                    iA1 = Float.floatToRawIntBits(Float.intBitsToFloat(iA1) + Float.intBitsToFloat(i7));
                    iA1 = (int) Float.intBitsToFloat(iA1);
                    ((api.androidx.recyclerview.widget.RecyclerView) self).mLastTouchY = iA1;
                    ((api.androidx.recyclerview.widget.RecyclerView) self).mInitialTouchY = iA1;
                    block = 38; continue;
                case 17:
                    ((api.androidx.recyclerview.widget.RecyclerView) self).cancelScroll();
                    block = 38; continue;
                case 18:
                    i4 = ((api.androidx.recyclerview.widget.RecyclerView) self).mScrollPointerId;
                    i4 = ((api.android.view.MotionEvent) arg1).findPointerIndex(i4);
                    if (i4 >= 0) { block = 20; continue; }
                case 19:
                    arg1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) arg1).$init();
                    o0 = "Error processing scroll; pointer index for id ";
                    ((api.java.lang.StringBuilder) arg1).append(o0);
                    i0 = ((api.androidx.recyclerview.widget.RecyclerView) self).mScrollPointerId;
                    ((api.java.lang.StringBuilder) arg1).append(i0);
                    o0 = " not found. Did any MotionEvents get skipped?";
                    ((api.java.lang.StringBuilder) arg1).append(o0);
                    arg1 = ((api.java.lang.StringBuilder) arg1).$toString();
                    o0 = "RecyclerView";
                    api.io.sentry.android.core.SentryLogcatAdapter.d(o0, arg1);
                    return i1;
                case 20:
                    i5 = Float.floatToRawIntBits(((api.android.view.MotionEvent) arg1).getX(i4));
                    i5 = Float.floatToRawIntBits(Float.intBitsToFloat(i5) + Float.intBitsToFloat(i7));
                    i5 = (int) Float.intBitsToFloat(i5);
                    iA1 = Float.floatToRawIntBits(((api.android.view.MotionEvent) arg1).getY(i4));
                    iA1 = Float.floatToRawIntBits(Float.intBitsToFloat(iA1) + Float.intBitsToFloat(i7));
                    iA1 = (int) Float.intBitsToFloat(iA1);
                    i4 = ((api.androidx.recyclerview.widget.RecyclerView) self).mScrollState;
                    if (i4 == i2) { block = 38; continue; }
                case 21:
                    i4 = ((api.androidx.recyclerview.widget.RecyclerView) self).mInitialTouchX;
                    i4 = i5 - i4;
                    i6 = ((api.androidx.recyclerview.widget.RecyclerView) self).mInitialTouchY;
                    i6 = iA1 - i6;
                    if (i0 == 0) { block = 24; continue; }
                case 22:
                    i0 = api.java.lang.Math.abs(i4);
                    i4 = ((api.androidx.recyclerview.widget.RecyclerView) self).mTouchSlop;
                    if (i0 <= i4) { block = 24; continue; }
                case 23:
                    ((api.androidx.recyclerview.widget.RecyclerView) self).mLastTouchX = i5;
                    i0 = i2;
                    block = 25; continue;
                case 24:
                    i0 = i1;
                case 25:
                    if (i3 == 0) { block = 28; continue; }
                case 26:
                    i3 = api.java.lang.Math.abs(i6);
                    i4 = ((api.androidx.recyclerview.widget.RecyclerView) self).mTouchSlop;
                    if (i3 <= i4) { block = 28; continue; }
                case 27:
                    ((api.androidx.recyclerview.widget.RecyclerView) self).mLastTouchY = iA1;
                    block = 29; continue;
                case 28:
                    if (i0 == 0) { block = 38; continue; }
                case 29:
                    ((api.androidx.recyclerview.widget.RecyclerView) self).setScrollState(i2);
                    block = 38; continue;
                case 30:
                    arg1 = ((api.androidx.recyclerview.widget.RecyclerView) self).mVelocityTracker;
                    ((api.android.view.VelocityTracker) arg1).clear();
                    ((api.androidx.recyclerview.widget.RecyclerView) self).stopNestedScroll(i1);
                    block = 38; continue;
                case 31:
                    i4 = ((api.androidx.recyclerview.widget.RecyclerView) self).mIgnoreMotionEventTillDown;
                    if (i4 == 0) { block = 33; continue; }
                case 32:
                    ((api.androidx.recyclerview.widget.RecyclerView) self).mIgnoreMotionEventTillDown = i1;
                case 33:
                    i4 = ((api.android.view.MotionEvent) arg1).getPointerId(i1);
                    ((api.androidx.recyclerview.widget.RecyclerView) self).mScrollPointerId = i4;
                    i4 = Float.floatToRawIntBits(((api.android.view.MotionEvent) arg1).getX());
                    i4 = Float.floatToRawIntBits(Float.intBitsToFloat(i4) + Float.intBitsToFloat(i7));
                    i4 = (int) Float.intBitsToFloat(i4);
                    ((api.androidx.recyclerview.widget.RecyclerView) self).mLastTouchX = i4;
                    ((api.androidx.recyclerview.widget.RecyclerView) self).mInitialTouchX = i4;
                    iA1 = Float.floatToRawIntBits(((api.android.view.MotionEvent) arg1).getY());
                    iA1 = Float.floatToRawIntBits(Float.intBitsToFloat(iA1) + Float.intBitsToFloat(i7));
                    iA1 = (int) Float.intBitsToFloat(iA1);
                    ((api.androidx.recyclerview.widget.RecyclerView) self).mLastTouchY = iA1;
                    ((api.androidx.recyclerview.widget.RecyclerView) self).mInitialTouchY = iA1;
                    iA1 = ((api.androidx.recyclerview.widget.RecyclerView) self).mScrollState;
                    if (iA1 != i6) { block = 35; continue; }
                case 34:
                    arg1 = ((api.android.view.View) self).getParent();
                    ((api.android.view.ViewParent) arg1).requestDisallowInterceptTouchEvent(i2);
                    ((api.androidx.recyclerview.widget.RecyclerView) self).setScrollState(i2);
                    ((api.androidx.recyclerview.widget.RecyclerView) self).stopNestedScroll(i2);
                case 35:
                    arg1 = ((api.androidx.recyclerview.widget.RecyclerView) self).mNestedOffsets;
                    ((int[]) arg1)[i2] = i1;
                    ((int[]) arg1)[i1] = i1;
                    if (i3 == 0) { block = 37; continue; }
                case 36:
                    i0 = i0 | 2;
                case 37:
                    ((api.androidx.recyclerview.widget.RecyclerView) self).startNestedScroll(i0, i1);
                case 38:
                    iA1 = ((api.androidx.recyclerview.widget.RecyclerView) self).mScrollState;
                    if (iA1 != i2) { block = 40; continue; }
                case 39:
                    i1 = i2;
                case 40:
                    return i1;
            }
        }
    }

    /** onLayout(ZIIII)V */
    public static void onLayout(Object self, int arg1, int arg2, int arg3, int arg4, int arg5) throws Throwable {
        Object oA1 = null;
        oA1 = "RV OnLayout";
        api.androidx.core.os.TraceCompat.beginSection(oA1);
        ((api.androidx.recyclerview.widget.RecyclerView) self).dispatchLayout();
        api.androidx.core.os.TraceCompat.endSection();
        arg1 = 1;
        ((api.androidx.recyclerview.widget.RecyclerView) self).mFirstLayoutComplete = arg1;
        return;
    }

    /** onMeasure(II)V */
    public static void onMeasure(Object self, int arg1, int arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, oA1 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.recyclerview.widget.RecyclerView) self).mLayout;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    ((api.androidx.recyclerview.widget.RecyclerView) self).defaultOnMeasure(arg1, arg2);
                    return;
                case 2:
                    i0 = ((api.androidx.recyclerview.widget.RecyclerView$LayoutManager) o0).isAutoMeasureEnabled();
                    i1 = 1;
                    if (i0 == 0) { block = 12; continue; }
                case 3:
                    i0 = api.android.view.View$MeasureSpec.getMode(arg1);
                    i2 = api.android.view.View$MeasureSpec.getMode(arg2);
                    o3 = ((api.androidx.recyclerview.widget.RecyclerView) self).mLayout;
                    o4 = ((api.androidx.recyclerview.widget.RecyclerView) self).mRecycler;
                    o5 = ((api.androidx.recyclerview.widget.RecyclerView) self).mState;
                    ((api.androidx.recyclerview.widget.RecyclerView$LayoutManager) o3).onMeasure(o4, o5, arg1, arg2);
                    i3 = 0x40000000;
                    if (i0 != i3) { block = 6; continue; }
                case 4:
                    if (i2 != i3) { block = 6; continue; }
                case 5:
                    block = 7; continue;
                case 6:
                    o0 = ((api.androidx.recyclerview.widget.RecyclerView) self).mAdapter;
                    if (o0 != null) { block = 8; continue; }
                case 7:
                    return;
                case 8:
                    o0 = ((api.androidx.recyclerview.widget.RecyclerView) self).mState;
                    i0 = ((api.androidx.recyclerview.widget.RecyclerView$State) o0).mLayoutStep;
                    if (i0 != i1) { block = 10; continue; }
                case 9:
                    ((api.androidx.recyclerview.widget.RecyclerView) self).dispatchLayoutStep1();
                case 10:
                    o0 = ((api.androidx.recyclerview.widget.RecyclerView) self).mLayout;
                    ((api.androidx.recyclerview.widget.RecyclerView$LayoutManager) o0).setMeasureSpecs(arg1, arg2);
                    o0 = ((api.androidx.recyclerview.widget.RecyclerView) self).mState;
                    ((api.androidx.recyclerview.widget.RecyclerView$State) o0).mIsMeasuring = i1;
                    ((api.androidx.recyclerview.widget.RecyclerView) self).dispatchLayoutStep2();
                    o0 = ((api.androidx.recyclerview.widget.RecyclerView) self).mLayout;
                    ((api.androidx.recyclerview.widget.RecyclerView$LayoutManager) o0).setMeasuredDimensionFromChildren(arg1, arg2);
                    o0 = ((api.androidx.recyclerview.widget.RecyclerView) self).mLayout;
                    i0 = ((api.androidx.recyclerview.widget.RecyclerView$LayoutManager) o0).shouldMeasureTwice();
                    if (i0 == 0) { block = 25; continue; }
                case 11:
                    o0 = ((api.androidx.recyclerview.widget.RecyclerView) self).mLayout;
                    i2 = ((api.android.view.View) self).getMeasuredWidth();
                    i2 = api.android.view.View$MeasureSpec.makeMeasureSpec(i2, i3);
                    i4 = ((api.android.view.View) self).getMeasuredHeight();
                    i3 = api.android.view.View$MeasureSpec.makeMeasureSpec(i4, i3);
                    ((api.androidx.recyclerview.widget.RecyclerView$LayoutManager) o0).setMeasureSpecs(i2, i3);
                    o0 = ((api.androidx.recyclerview.widget.RecyclerView) self).mState;
                    ((api.androidx.recyclerview.widget.RecyclerView$State) o0).mIsMeasuring = i1;
                    ((api.androidx.recyclerview.widget.RecyclerView) self).dispatchLayoutStep2();
                    o0 = ((api.androidx.recyclerview.widget.RecyclerView) self).mLayout;
                    ((api.androidx.recyclerview.widget.RecyclerView$LayoutManager) o0).setMeasuredDimensionFromChildren(arg1, arg2);
                    block = 25; continue;
                case 12:
                    i0 = ((api.androidx.recyclerview.widget.RecyclerView) self).mHasFixedSize;
                    if (i0 == 0) { block = 14; continue; }
                case 13:
                    o0 = ((api.androidx.recyclerview.widget.RecyclerView) self).mLayout;
                    o1 = ((api.androidx.recyclerview.widget.RecyclerView) self).mRecycler;
                    o2 = ((api.androidx.recyclerview.widget.RecyclerView) self).mState;
                    ((api.androidx.recyclerview.widget.RecyclerView$LayoutManager) o0).onMeasure(o1, o2, arg1, arg2);
                    return;
                case 14:
                    i0 = ((api.androidx.recyclerview.widget.RecyclerView) self).mAdapterUpdateDuringMeasure;
                    i2 = 0;
                    o2 = null;
                    if (i0 == 0) { block = 19; continue; }
                case 15:
                    ((api.androidx.recyclerview.widget.RecyclerView) self).startInterceptRequestLayout();
                    ((api.androidx.recyclerview.widget.RecyclerView) self).onEnterLayoutOrScroll();
                    ((api.androidx.recyclerview.widget.RecyclerView) self).processAdapterUpdatesAndSetAnimationFlags();
                    ((api.androidx.recyclerview.widget.RecyclerView) self).onExitLayoutOrScroll();
                    o0 = ((api.androidx.recyclerview.widget.RecyclerView) self).mState;
                    i3 = ((api.androidx.recyclerview.widget.RecyclerView$State) o0).mRunPredictiveAnimations;
                    if (i3 == 0) { block = 17; continue; }
                case 16:
                    ((api.androidx.recyclerview.widget.RecyclerView$State) o0).mInPreLayout = i1;
                    block = 18; continue;
                case 17:
                    o0 = ((api.androidx.recyclerview.widget.RecyclerView) self).mAdapterHelper;
                    ((api.androidx.recyclerview.widget.AdapterHelper) o0).consumeUpdatesInOnePass();
                    o0 = ((api.androidx.recyclerview.widget.RecyclerView) self).mState;
                    ((api.androidx.recyclerview.widget.RecyclerView$State) o0).mInPreLayout = i2;
                case 18:
                    ((api.androidx.recyclerview.widget.RecyclerView) self).mAdapterUpdateDuringMeasure = i2;
                    ((api.androidx.recyclerview.widget.RecyclerView) self).stopInterceptRequestLayout(i2);
                    block = 21; continue;
                case 19:
                    o0 = ((api.androidx.recyclerview.widget.RecyclerView) self).mState;
                    i0 = ((api.androidx.recyclerview.widget.RecyclerView$State) o0).mRunPredictiveAnimations;
                    if (i0 == 0) { block = 21; continue; }
                case 20:
                    arg1 = ((api.android.view.View) self).getMeasuredWidth();
                    arg2 = ((api.android.view.View) self).getMeasuredHeight();
                    ((api.android.view.View) self).setMeasuredDimension(arg1, arg2);
                    return;
                case 21:
                    o0 = ((api.androidx.recyclerview.widget.RecyclerView) self).mAdapter;
                    if (o0 == null) { block = 23; continue; }
                case 22:
                    o1 = ((api.androidx.recyclerview.widget.RecyclerView) self).mState;
                    i0 = ((api.androidx.recyclerview.widget.RecyclerView$Adapter) o0).getItemCount();
                    ((api.androidx.recyclerview.widget.RecyclerView$State) o1).mItemCount = i0;
                    block = 24; continue;
                case 23:
                    o0 = ((api.androidx.recyclerview.widget.RecyclerView) self).mState;
                    ((api.androidx.recyclerview.widget.RecyclerView$State) o0).mItemCount = i2;
                case 24:
                    ((api.androidx.recyclerview.widget.RecyclerView) self).startInterceptRequestLayout();
                    o0 = ((api.androidx.recyclerview.widget.RecyclerView) self).mLayout;
                    o1 = ((api.androidx.recyclerview.widget.RecyclerView) self).mRecycler;
                    o3 = ((api.androidx.recyclerview.widget.RecyclerView) self).mState;
                    ((api.androidx.recyclerview.widget.RecyclerView$LayoutManager) o0).onMeasure(o1, o3, arg1, arg2);
                    ((api.androidx.recyclerview.widget.RecyclerView) self).stopInterceptRequestLayout(i2);
                    oA1 = ((api.androidx.recyclerview.widget.RecyclerView) self).mState;
                    ((api.androidx.recyclerview.widget.RecyclerView$State) oA1).mInPreLayout = i2;
                case 25:
                    return;
            }
        }
    }

    /** onRequestFocusInDescendants(ILandroid/graphics/Rect;)Z */
    public static int onRequestFocusInDescendants(Object self, int arg1, Object arg2) throws Throwable {
        Object oA1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.androidx.recyclerview.widget.RecyclerView) self).isComputingLayout();
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    arg1 = 0;
                    oA1 = null;
                    return arg1;
                case 2:
                    arg1 = ((api.android.view.ViewGroup) self).$parent$onRequestFocusInDescendants(arg1, arg2);
                    return arg1;
            }
        }
    }

    /** onRestoreInstanceState(Landroid/os/Parcelable;)V */
    public static void onRestoreInstanceState(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = (arg1 instanceof api.androidx.recyclerview.widget.RecyclerView$SavedState ? 1 : 0);
                    if (i0 != 0) { block = 2; continue; }
                case 1:
                    ((api.android.view.View) self).$parent$onRestoreInstanceState(arg1);
                    return;
                case 2:
                    arg1 = bridge.Runtime.cast(arg1, api.androidx.recyclerview.widget.RecyclerView$SavedState.class);
                    ((api.androidx.recyclerview.widget.RecyclerView) self).mPendingSavedState = arg1;
                    arg1 = ((api.androidx.customview.view.AbsSavedState) arg1).getSuperState();
                    ((api.android.view.View) self).$parent$onRestoreInstanceState(arg1);
                    arg1 = ((api.androidx.recyclerview.widget.RecyclerView) self).mLayout;
                    if (arg1 == null) { block = 5; continue; }
                case 3:
                    o0 = ((api.androidx.recyclerview.widget.RecyclerView) self).mPendingSavedState;
                    o0 = ((api.androidx.recyclerview.widget.RecyclerView$SavedState) o0).mLayoutState;
                    if (o0 == null) { block = 5; continue; }
                case 4:
                    ((api.androidx.recyclerview.widget.RecyclerView$LayoutManager) arg1).onRestoreInstanceState(o0);
                case 5:
                    return;
            }
        }
    }

    /** onSaveInstanceState()Landroid/os/Parcelable; */
    public static Object onSaveInstanceState(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.androidx.recyclerview.widget.RecyclerView$SavedState.$allocate();
                    o1 = ((api.android.view.View) self).$parent$onSaveInstanceState();
                    ((api.androidx.recyclerview.widget.RecyclerView$SavedState) o0).$init(o1);
                    o1 = ((api.androidx.recyclerview.widget.RecyclerView) self).mPendingSavedState;
                    if (o1 == null) { block = 2; continue; }
                case 1:
                    ((api.androidx.recyclerview.widget.RecyclerView$SavedState) o0).copyFrom(o1);
                    block = 5; continue;
                case 2:
                    o1 = ((api.androidx.recyclerview.widget.RecyclerView) self).mLayout;
                    if (o1 == null) { block = 4; continue; }
                case 3:
                    o1 = ((api.androidx.recyclerview.widget.RecyclerView$LayoutManager) o1).onSaveInstanceState();
                    ((api.androidx.recyclerview.widget.RecyclerView$SavedState) o0).mLayoutState = o1;
                    block = 5; continue;
                case 4:
                    i1 = 0;
                    o1 = null;
                    ((api.androidx.recyclerview.widget.RecyclerView$SavedState) o0).mLayoutState = o1;
                case 5:
                    return o0;
            }
        }
    }

    /** onScrollStateChanged(I)V */
    public static void onScrollStateChanged(Object self, int arg1) throws Throwable {
        return;
    }

    /** onScrolled(II)V */
    public static void onScrolled(Object self, int arg1, int arg2) throws Throwable {
        return;
    }

    /** onSizeChanged(IIII)V */
    public static void onSizeChanged(Object self, int arg1, int arg2, int arg3, int arg4) throws Throwable {
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.android.view.View) self).$parent$onSizeChanged(arg1, arg2, arg3, arg4);
                    if (arg1 != arg3) { block = 2; continue; }
                case 1:
                    if (arg2 == arg4) { block = 3; continue; }
                case 2:
                    ((api.androidx.recyclerview.widget.RecyclerView) self).invalidateGlows();
                case 3:
                    return;
            }
        }
    }

    /** onTouchEvent(Landroid/view/MotionEvent;)Z */
    public static int onTouchEvent(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o12 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i5 = 0, i8 = 0, i9 = 0, i10 = 0, i11 = 0, i13 = 0, i14 = 0, i15 = 0, i16 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o6 = self;
                    o7 = arg1;
                    i0 = ((api.androidx.recyclerview.widget.RecyclerView) o6).mLayoutSuppressed;
                    i8 = 0;
                    o8 = null;
                    if (i0 != 0) { block = 75; continue; }
                case 1:
                    i0 = ((api.androidx.recyclerview.widget.RecyclerView) o6).mIgnoreMotionEventTillDown;
                    if (i0 == 0) { block = 3; continue; }
                case 2:
                    block = 75; continue;
                case 3:
                    i0 = ((api.androidx.recyclerview.widget.RecyclerView) self).dispatchToOnItemTouchListeners(arg1);
                    i9 = 1;
                    if (i0 == 0) { block = 5; continue; }
                case 4:
                    ((api.androidx.recyclerview.widget.RecyclerView) self).cancelScroll();
                    return i9;
                case 5:
                    o0 = ((api.androidx.recyclerview.widget.RecyclerView) o6).mLayout;
                    if (o0 != null) { block = 7; continue; }
                case 6:
                    return i8;
                case 7:
                    i10 = ((api.androidx.recyclerview.widget.RecyclerView$LayoutManager) o0).canScrollHorizontally();
                    o0 = ((api.androidx.recyclerview.widget.RecyclerView) o6).mLayout;
                    i11 = ((api.androidx.recyclerview.widget.RecyclerView$LayoutManager) o0).canScrollVertically();
                    o0 = ((api.androidx.recyclerview.widget.RecyclerView) o6).mVelocityTracker;
                    if (o0 != null) { block = 9; continue; }
                case 8:
                    o0 = api.android.view.VelocityTracker.obtain();
                    ((api.androidx.recyclerview.widget.RecyclerView) o6).mVelocityTracker = o0;
                case 9:
                    i0 = ((api.android.view.MotionEvent) arg1).getActionMasked();
                    i1 = ((api.android.view.MotionEvent) arg1).getActionIndex();
                    if (i0 != 0) { block = 11; continue; }
                case 10:
                    o2 = ((api.androidx.recyclerview.widget.RecyclerView) o6).mNestedOffsets;
                    ((int[]) o2)[i9] = i8;
                    ((int[]) o2)[i8] = i8;
                case 11:
                    o12 = api.android.view.MotionEvent.obtain(arg1);
                    o2 = ((api.androidx.recyclerview.widget.RecyclerView) o6).mNestedOffsets;
                    i3 = ((int[]) o2)[i8];
                    i3 = Float.floatToRawIntBits((float) i3);
                    i2 = ((int[]) o2)[i9];
                    i2 = Float.floatToRawIntBits((float) i2);
                    ((api.android.view.MotionEvent) o12).offsetLocation(Float.intBitsToFloat(i3), Float.intBitsToFloat(i2));
                    i2 = 0x3f000000;
                    if (i0 == 0) { block = 70; continue; }
                case 12:
                    if (i0 == i9) { block = 59; continue; }
                case 13:
                    i3 = 2;
                    if (i0 == i3) { block = 21; continue; }
                case 14:
                    i3 = 3;
                    if (i0 == i3) { block = 20; continue; }
                case 15:
                    i3 = 5;
                    if (i0 == i3) { block = 19; continue; }
                case 16:
                    i1 = 6;
                    if (i0 == i1) { block = 18; continue; }
                case 17:
                    block = 73; continue;
                case 18:
                    ((api.androidx.recyclerview.widget.RecyclerView) self).onPointerUp(arg1);
                    block = 73; continue;
                case 19:
                    i0 = ((api.android.view.MotionEvent) o7).getPointerId(i1);
                    ((api.androidx.recyclerview.widget.RecyclerView) o6).mScrollPointerId = i0;
                    i0 = Float.floatToRawIntBits(((api.android.view.MotionEvent) o7).getX(i1));
                    i0 = Float.floatToRawIntBits(Float.intBitsToFloat(i0) + Float.intBitsToFloat(i2));
                    i0 = (int) Float.intBitsToFloat(i0);
                    ((api.androidx.recyclerview.widget.RecyclerView) o6).mLastTouchX = i0;
                    ((api.androidx.recyclerview.widget.RecyclerView) o6).mInitialTouchX = i0;
                    i0 = Float.floatToRawIntBits(((api.android.view.MotionEvent) o7).getY(i1));
                    i0 = Float.floatToRawIntBits(Float.intBitsToFloat(i0) + Float.intBitsToFloat(i2));
                    i0 = (int) Float.intBitsToFloat(i0);
                    ((api.androidx.recyclerview.widget.RecyclerView) o6).mLastTouchY = i0;
                    ((api.androidx.recyclerview.widget.RecyclerView) o6).mInitialTouchY = i0;
                    block = 73; continue;
                case 20:
                    ((api.androidx.recyclerview.widget.RecyclerView) self).cancelScroll();
                    block = 73; continue;
                case 21:
                    i0 = ((api.androidx.recyclerview.widget.RecyclerView) o6).mScrollPointerId;
                    i0 = ((api.android.view.MotionEvent) o7).findPointerIndex(i0);
                    if (i0 >= 0) { block = 23; continue; }
                case 22:
                    o0 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o0).$init();
                    o1 = "Error processing scroll; pointer index for id ";
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    i1 = ((api.androidx.recyclerview.widget.RecyclerView) o6).mScrollPointerId;
                    ((api.java.lang.StringBuilder) o0).append(i1);
                    o1 = " not found. Did any MotionEvents get skipped?";
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    o0 = ((api.java.lang.StringBuilder) o0).$toString();
                    o1 = "RecyclerView";
                    api.io.sentry.android.core.SentryLogcatAdapter.d(o1, o0);
                    return i8;
                case 23:
                    i1 = Float.floatToRawIntBits(((api.android.view.MotionEvent) o7).getX(i0));
                    i1 = Float.floatToRawIntBits(Float.intBitsToFloat(i1) + Float.intBitsToFloat(i2));
                    i13 = (int) Float.intBitsToFloat(i1);
                    i0 = Float.floatToRawIntBits(((api.android.view.MotionEvent) o7).getY(i0));
                    i0 = Float.floatToRawIntBits(Float.intBitsToFloat(i0) + Float.intBitsToFloat(i2));
                    i14 = (int) Float.intBitsToFloat(i0);
                    i0 = ((api.androidx.recyclerview.widget.RecyclerView) o6).mLastTouchX;
                    i0 = i0 - i13;
                    i1 = ((api.androidx.recyclerview.widget.RecyclerView) o6).mLastTouchY;
                    i1 = i1 - i14;
                    i2 = ((api.androidx.recyclerview.widget.RecyclerView) o6).mScrollState;
                    if (i2 == i9) { block = 39; continue; }
                case 24:
                    if (i10 == 0) { block = 30; continue; }
                case 25:
                    if (i0 <= 0) { block = 27; continue; }
                case 26:
                    i2 = ((api.androidx.recyclerview.widget.RecyclerView) o6).mTouchSlop;
                    i0 = i0 - i2;
                    i0 = api.java.lang.Math.max(i8, i0);
                    block = 28; continue;
                case 27:
                    i2 = ((api.androidx.recyclerview.widget.RecyclerView) o6).mTouchSlop;
                    i0 = i0 + i2;
                    i0 = api.java.lang.Math.min(i8, i0);
                case 28:
                    if (i0 == 0) { block = 30; continue; }
                case 29:
                    i2 = i9;
                    block = 31; continue;
                case 30:
                    i2 = i8;
                case 31:
                    if (i11 == 0) { block = 37; continue; }
                case 32:
                    if (i1 <= 0) { block = 34; continue; }
                case 33:
                    i3 = ((api.androidx.recyclerview.widget.RecyclerView) o6).mTouchSlop;
                    i1 = i1 - i3;
                    i1 = api.java.lang.Math.max(i8, i1);
                    block = 35; continue;
                case 34:
                    i3 = ((api.androidx.recyclerview.widget.RecyclerView) o6).mTouchSlop;
                    i1 = i1 + i3;
                    i1 = api.java.lang.Math.min(i8, i1);
                case 35:
                    if (i1 == 0) { block = 37; continue; }
                case 36:
                    i2 = i9;
                case 37:
                    if (i2 == 0) { block = 39; continue; }
                case 38:
                    ((api.androidx.recyclerview.widget.RecyclerView) o6).setScrollState(i9);
                case 39:
                    i15 = i0;
                    i16 = i1;
                    i0 = ((api.androidx.recyclerview.widget.RecyclerView) o6).mScrollState;
                    if (i0 != i9) { block = 73; continue; }
                case 40:
                    o3 = ((api.androidx.recyclerview.widget.RecyclerView) o6).mReusableIntPair;
                    ((int[]) o3)[i8] = i8;
                    ((int[]) o3)[i9] = i8;
                    if (i10 == 0) { block = 42; continue; }
                case 41:
                    i1 = i15;
                    block = 43; continue;
                case 42:
                    i1 = i8;
                case 43:
                    if (i11 == 0) { block = 45; continue; }
                case 44:
                    i2 = i16;
                    block = 46; continue;
                case 45:
                    i2 = i8;
                case 46:
                    o4 = ((api.androidx.recyclerview.widget.RecyclerView) o6).mScrollOffset;
                    i5 = 0;
                    o5 = null;
                    o0 = self;
                    i0 = ((api.androidx.recyclerview.widget.RecyclerView) o0).dispatchNestedPreScroll(i1, i2, o3, o4, i5);
                    if (i0 == 0) { block = 48; continue; }
                case 47:
                    o0 = ((api.androidx.recyclerview.widget.RecyclerView) o6).mReusableIntPair;
                    i1 = ((int[]) o0)[i8];
                    i15 = i15 - i1;
                    i0 = ((int[]) o0)[i9];
                    i16 = i16 - i0;
                    o0 = ((api.androidx.recyclerview.widget.RecyclerView) o6).mNestedOffsets;
                    i1 = ((int[]) o0)[i8];
                    o2 = ((api.androidx.recyclerview.widget.RecyclerView) o6).mScrollOffset;
                    i3 = ((int[]) o2)[i8];
                    i1 = i1 + i3;
                    ((int[]) o0)[i8] = i1;
                    i1 = ((int[]) o0)[i9];
                    i2 = ((int[]) o2)[i9];
                    i1 = i1 + i2;
                    ((int[]) o0)[i9] = i1;
                    o0 = ((api.android.view.View) self).getParent();
                    ((api.android.view.ViewParent) o0).requestDisallowInterceptTouchEvent(i9);
                case 48:
                    i0 = i16;
                    o1 = ((api.androidx.recyclerview.widget.RecyclerView) o6).mScrollOffset;
                    i2 = ((int[]) o1)[i8];
                    i13 = i13 - i2;
                    ((api.androidx.recyclerview.widget.RecyclerView) o6).mLastTouchX = i13;
                    i1 = ((int[]) o1)[i9];
                    i14 = i14 - i1;
                    ((api.androidx.recyclerview.widget.RecyclerView) o6).mLastTouchY = i14;
                    if (i10 == 0) { block = 50; continue; }
                case 49:
                    i1 = i15;
                    block = 51; continue;
                case 50:
                    i1 = i8;
                case 51:
                    if (i11 == 0) { block = 53; continue; }
                case 52:
                    i8 = i0;
                case 53:
                    i1 = ((api.androidx.recyclerview.widget.RecyclerView) o6).scrollByInternal(i1, i8, o7);
                    if (i1 == 0) { block = 55; continue; }
                case 54:
                    o1 = ((api.android.view.View) self).getParent();
                    ((api.android.view.ViewParent) o1).requestDisallowInterceptTouchEvent(i9);
                case 55:
                    o1 = ((api.androidx.recyclerview.widget.RecyclerView) o6).mGapWorker;
                    if (o1 == null) { block = 73; continue; }
                case 56:
                    if (i15 != 0) { block = 58; continue; }
                case 57:
                    if (i0 == 0) { block = 73; continue; }
                case 58:
                    ((api.androidx.recyclerview.widget.GapWorker) o1).postFromTraversal(o6, i15, i0);
                    block = 73; continue;
                case 59:
                    o0 = ((api.androidx.recyclerview.widget.RecyclerView) o6).mVelocityTracker;
                    ((api.android.view.VelocityTracker) o0).addMovement(o12);
                    o0 = ((api.androidx.recyclerview.widget.RecyclerView) o6).mVelocityTracker;
                    i1 = ((api.androidx.recyclerview.widget.RecyclerView) o6).mMaxFlingVelocity;
                    i1 = Float.floatToRawIntBits((float) i1);
                    i2 = 1000;
                    ((api.android.view.VelocityTracker) o0).computeCurrentVelocity(i2, Float.intBitsToFloat(i1));
                    i0 = 0;
                    o0 = null;
                    if (i10 == 0) { block = 61; continue; }
                case 60:
                    o1 = ((api.androidx.recyclerview.widget.RecyclerView) o6).mVelocityTracker;
                    i2 = ((api.androidx.recyclerview.widget.RecyclerView) o6).mScrollPointerId;
                    i1 = Float.floatToRawIntBits(((api.android.view.VelocityTracker) o1).getXVelocity(i2));
                    i1 = Float.floatToRawIntBits(-Float.intBitsToFloat(i1));
                    block = 62; continue;
                case 61:
                    i1 = i0;
                case 62:
                    if (i11 == 0) { block = 64; continue; }
                case 63:
                    o2 = ((api.androidx.recyclerview.widget.RecyclerView) o6).mVelocityTracker;
                    i3 = ((api.androidx.recyclerview.widget.RecyclerView) o6).mScrollPointerId;
                    i2 = Float.floatToRawIntBits(((api.android.view.VelocityTracker) o2).getYVelocity(i3));
                    i2 = Float.floatToRawIntBits(-Float.intBitsToFloat(i2));
                    block = 65; continue;
                case 64:
                    i2 = i0;
                case 65:
                    i3 = bridge.Runtime.cmpl(Float.intBitsToFloat(i1), Float.intBitsToFloat(i0));
                    if (i3 != 0) { block = 67; continue; }
                case 66:
                    i0 = bridge.Runtime.cmpl(Float.intBitsToFloat(i2), Float.intBitsToFloat(i0));
                    if (i0 == 0) { block = 68; continue; }
                case 67:
                    i0 = (int) Float.intBitsToFloat(i1);
                    i1 = (int) Float.intBitsToFloat(i2);
                    i0 = ((api.androidx.recyclerview.widget.RecyclerView) o6).fling(i0, i1);
                    if (i0 != 0) { block = 69; continue; }
                case 68:
                    ((api.androidx.recyclerview.widget.RecyclerView) o6).setScrollState(i8);
                case 69:
                    ((api.androidx.recyclerview.widget.RecyclerView) self).resetScroll();
                    block = 74; continue;
                case 70:
                    i0 = ((api.android.view.MotionEvent) o7).getPointerId(i8);
                    ((api.androidx.recyclerview.widget.RecyclerView) o6).mScrollPointerId = i0;
                    i0 = Float.floatToRawIntBits(((api.android.view.MotionEvent) arg1).getX());
                    i0 = Float.floatToRawIntBits(Float.intBitsToFloat(i0) + Float.intBitsToFloat(i2));
                    i0 = (int) Float.intBitsToFloat(i0);
                    ((api.androidx.recyclerview.widget.RecyclerView) o6).mLastTouchX = i0;
                    ((api.androidx.recyclerview.widget.RecyclerView) o6).mInitialTouchX = i0;
                    i0 = Float.floatToRawIntBits(((api.android.view.MotionEvent) arg1).getY());
                    i0 = Float.floatToRawIntBits(Float.intBitsToFloat(i0) + Float.intBitsToFloat(i2));
                    i0 = (int) Float.intBitsToFloat(i0);
                    ((api.androidx.recyclerview.widget.RecyclerView) o6).mLastTouchY = i0;
                    ((api.androidx.recyclerview.widget.RecyclerView) o6).mInitialTouchY = i0;
                    if (i11 == 0) { block = 72; continue; }
                case 71:
                    i10 = i10 | 2;
                case 72:
                    ((api.androidx.recyclerview.widget.RecyclerView) o6).startNestedScroll(i10, i8);
                case 73:
                    o0 = ((api.androidx.recyclerview.widget.RecyclerView) o6).mVelocityTracker;
                    ((api.android.view.VelocityTracker) o0).addMovement(o12);
                case 74:
                    ((api.android.view.MotionEvent) o12).recycle();
                    return i9;
                case 75:
                    return i8;
            }
        }
    }

    /** postAnimationRunner()V */
    public static void postAnimationRunner(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.androidx.recyclerview.widget.RecyclerView) self).mPostedAnimatorRunner;
                    if (i0 != 0) { block = 3; continue; }
                case 1:
                    i0 = ((api.androidx.recyclerview.widget.RecyclerView) self).mIsAttached;
                    if (i0 == 0) { block = 3; continue; }
                case 2:
                    o0 = ((api.androidx.recyclerview.widget.RecyclerView) self).mItemAnimatorRunner;
                    api.androidx.core.view.ViewCompat.postOnAnimation(self, o0);
                    i0 = 1;
                    ((api.androidx.recyclerview.widget.RecyclerView) self).mPostedAnimatorRunner = i0;
                case 3:
                    return;
            }
        }
    }

    /** processDataSetCompletelyChanged(Z)V */
    public static void processDataSetCompletelyChanged(Object self, int arg1) throws Throwable {
        int i0 = 0;
        i0 = ((api.androidx.recyclerview.widget.RecyclerView) self).mDispatchItemsChangedEvent;
        arg1 = arg1 | i0;
        ((api.androidx.recyclerview.widget.RecyclerView) self).mDispatchItemsChangedEvent = arg1;
        arg1 = 1;
        ((api.androidx.recyclerview.widget.RecyclerView) self).mDataSetHasChangedAfterLayout = arg1;
        ((api.androidx.recyclerview.widget.RecyclerView) self).markKnownViewsInvalid();
        return;
    }

    /** recordAnimationInfoIfBouncedHiddenView(Landroidx/recyclerview/widget/RecyclerView$ViewHolder;Landroidx/recyclerview/widget/RecyclerView$ItemAnimator$ItemHolderInfo;)V */
    public static void recordAnimationInfoIfBouncedHiddenView(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o2 = null;
        int i0 = 0, i1 = 0;
        long l0 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 0;
                    o0 = null;
                    i1 = 8192;
                    ((api.androidx.recyclerview.widget.RecyclerView$ViewHolder) arg1).setFlags(i0, i1);
                    o0 = ((api.androidx.recyclerview.widget.RecyclerView) self).mState;
                    i0 = ((api.androidx.recyclerview.widget.RecyclerView$State) o0).mTrackOldChangeHolders;
                    if (i0 == 0) { block = 5; continue; }
                case 1:
                    i0 = ((api.androidx.recyclerview.widget.RecyclerView$ViewHolder) arg1).isUpdated();
                    if (i0 == 0) { block = 5; continue; }
                case 2:
                    i0 = ((api.androidx.recyclerview.widget.RecyclerView$ViewHolder) arg1).isRemoved();
                    if (i0 != 0) { block = 5; continue; }
                case 3:
                    i0 = ((api.androidx.recyclerview.widget.RecyclerView$ViewHolder) arg1).shouldIgnore();
                    if (i0 != 0) { block = 5; continue; }
                case 4:
                    l0 = ((api.androidx.recyclerview.widget.RecyclerView) self).getChangedHolderKey(arg1);
                    o2 = ((api.androidx.recyclerview.widget.RecyclerView) self).mViewInfoStore;
                    ((api.androidx.recyclerview.widget.ViewInfoStore) o2).addToOldChangeHolders(l0, arg1);
                case 5:
                    o0 = ((api.androidx.recyclerview.widget.RecyclerView) self).mViewInfoStore;
                    ((api.androidx.recyclerview.widget.ViewInfoStore) o0).addToPreLayout(arg1, arg2);
                    return;
            }
        }
    }

    /** removeAndRecycleViews()V */
    public static void removeAndRecycleViews(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.recyclerview.widget.RecyclerView) self).mItemAnimator;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    ((api.androidx.recyclerview.widget.RecyclerView$ItemAnimator) o0).endAnimations();
                case 2:
                    o0 = ((api.androidx.recyclerview.widget.RecyclerView) self).mLayout;
                    if (o0 == null) { block = 4; continue; }
                case 3:
                    o1 = ((api.androidx.recyclerview.widget.RecyclerView) self).mRecycler;
                    ((api.androidx.recyclerview.widget.RecyclerView$LayoutManager) o0).removeAndRecycleAllViews(o1);
                    o0 = ((api.androidx.recyclerview.widget.RecyclerView) self).mLayout;
                    o1 = ((api.androidx.recyclerview.widget.RecyclerView) self).mRecycler;
                    ((api.androidx.recyclerview.widget.RecyclerView$LayoutManager) o0).removeAndRecycleScrapInt(o1);
                case 4:
                    o0 = ((api.androidx.recyclerview.widget.RecyclerView) self).mRecycler;
                    ((api.androidx.recyclerview.widget.RecyclerView$Recycler) o0).clear();
                    return;
            }
        }
    }

    /** removeAnimatingView(Landroid/view/View;)Z */
    public static int removeAnimatingView(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.androidx.recyclerview.widget.RecyclerView) self).startInterceptRequestLayout();
                    o0 = ((api.androidx.recyclerview.widget.RecyclerView) self).mChildHelper;
                    i0 = ((api.androidx.recyclerview.widget.ChildHelper) o0).removeViewIfHidden(arg1);
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    arg1 = api.androidx.recyclerview.widget.RecyclerView.getChildViewHolderInt(arg1);
                    o1 = ((api.androidx.recyclerview.widget.RecyclerView) self).mRecycler;
                    ((api.androidx.recyclerview.widget.RecyclerView$Recycler) o1).unscrapView(arg1);
                    o1 = ((api.androidx.recyclerview.widget.RecyclerView) self).mRecycler;
                    ((api.androidx.recyclerview.widget.RecyclerView$Recycler) o1).recycleViewHolderInternal(arg1);
                case 2:
                    iA1 = i0 ^ 1;
                    ((api.androidx.recyclerview.widget.RecyclerView) self).stopInterceptRequestLayout(iA1);
                    return i0;
            }
        }
    }

    /** removeDetachedView(Landroid/view/View;Z)V */
    public static void removeDetachedView(Object self, Object arg1, int arg2) throws Throwable {
        Object o0 = null, o1 = null, oA2 = null;
        int i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.androidx.recyclerview.widget.RecyclerView.getChildViewHolderInt(arg1);
                    if (o0 == null) { block = 6; continue; }
                case 1:
                    i1 = ((api.androidx.recyclerview.widget.RecyclerView$ViewHolder) o0).isTmpDetached();
                    if (i1 == 0) { block = 3; continue; }
                case 2:
                    ((api.androidx.recyclerview.widget.RecyclerView$ViewHolder) o0).clearTmpDetachFlag();
                    block = 6; continue;
                case 3:
                    i1 = ((api.androidx.recyclerview.widget.RecyclerView$ViewHolder) o0).shouldIgnore();
                    if (i1 == 0) { block = 5; continue; }
                case 4:
                    block = 6; continue;
                case 5:
                    arg1 = api.java.lang.IllegalArgumentException.$allocate();
                    oA2 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) oA2).$init();
                    o1 = "Called removeDetachedView with a view which is not flagged as tmp detached.";
                    ((api.java.lang.StringBuilder) oA2).append(o1);
                    ((api.java.lang.StringBuilder) oA2).append$2(o0);
                    o0 = ((api.androidx.recyclerview.widget.RecyclerView) self).exceptionLabel();
                    ((api.java.lang.StringBuilder) oA2).append(o0);
                    oA2 = ((api.java.lang.StringBuilder) oA2).$toString();
                    ((api.java.lang.IllegalArgumentException) arg1).$init(oA2);
                    throw (Throwable) arg1;
                case 6:
                    ((api.android.view.View) arg1).clearAnimation();
                    ((api.androidx.recyclerview.widget.RecyclerView) self).dispatchChildDetached(arg1);
                    ((api.android.view.ViewGroup) self).$parent$removeDetachedView(arg1, arg2);
                    return;
            }
        }
    }

    /** removeItemDecoration(Landroidx/recyclerview/widget/RecyclerView$ItemDecoration;)V */
    public static void removeItemDecoration(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.recyclerview.widget.RecyclerView) self).mLayout;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    o1 = "Cannot remove item decoration during a scroll  or layout";
                    ((api.androidx.recyclerview.widget.RecyclerView$LayoutManager) o0).assertNotInLayoutOrScroll(o1);
                case 2:
                    o0 = ((api.androidx.recyclerview.widget.RecyclerView) self).mItemDecorations;
                    ((api.java.util.ArrayList) o0).remove(arg1);
                    arg1 = ((api.androidx.recyclerview.widget.RecyclerView) self).mItemDecorations;
                    iA1 = ((api.java.util.ArrayList) arg1).isEmpty();
                    if (iA1 == 0) { block = 7; continue; }
                case 3:
                    iA1 = ((api.android.view.View) self).getOverScrollMode();
                    i0 = 2;
                    if (iA1 != i0) { block = 5; continue; }
                case 4:
                    iA1 = 1;
                    block = 6; continue;
                case 5:
                    iA1 = 0;
                    arg1 = null;
                case 6:
                    ((api.android.view.View) self).setWillNotDraw(iA1);
                case 7:
                    ((api.androidx.recyclerview.widget.RecyclerView) self).markItemDecorInsetsDirty();
                    ((api.androidx.recyclerview.widget.RecyclerView) self).requestLayout();
                    return;
            }
        }
    }

    /** removeItemDecorationAt(I)V */
    public static void removeItemDecorationAt(Object self, int arg1) throws Throwable {
        Object o1 = null, o2 = null, oA1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.androidx.recyclerview.widget.RecyclerView) self).getItemDecorationCount();
                    if (arg1 < 0) { block = 3; continue; }
                case 1:
                    if (arg1 >= i0) { block = 3; continue; }
                case 2:
                    oA1 = ((api.androidx.recyclerview.widget.RecyclerView) self).getItemDecorationAt(arg1);
                    ((api.androidx.recyclerview.widget.RecyclerView) self).removeItemDecoration(oA1);
                    return;
                case 3:
                    o1 = api.java.lang.IndexOutOfBoundsException.$allocate();
                    o2 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o2).$init();
                    ((api.java.lang.StringBuilder) o2).append(arg1);
                    oA1 = " is an invalid index for size ";
                    ((api.java.lang.StringBuilder) o2).append(oA1);
                    ((api.java.lang.StringBuilder) o2).append(i0);
                    oA1 = ((api.java.lang.StringBuilder) o2).$toString();
                    ((api.java.lang.IndexOutOfBoundsException) o1).$init(oA1);
                    throw (Throwable) o1;
            }
        }
    }

    /** removeOnChildAttachStateChangeListener(Landroidx/recyclerview/widget/RecyclerView$OnChildAttachStateChangeListener;)V */
    public static void removeOnChildAttachStateChangeListener(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.recyclerview.widget.RecyclerView) self).mOnChildAttachStateListeners;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    ((api.java.util.List) o0).remove(arg1);
                    return;
            }
        }
    }

    /** removeOnItemTouchListener(Landroidx/recyclerview/widget/RecyclerView$OnItemTouchListener;)V */
    public static void removeOnItemTouchListener(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.recyclerview.widget.RecyclerView) self).mOnItemTouchListeners;
                    ((api.java.util.ArrayList) o0).remove(arg1);
                    o0 = ((api.androidx.recyclerview.widget.RecyclerView) self).mInterceptingOnItemTouchListener;
                    if (o0 != arg1) { block = 2; continue; }
                case 1:
                    iA1 = 0;
                    arg1 = null;
                    ((api.androidx.recyclerview.widget.RecyclerView) self).mInterceptingOnItemTouchListener = arg1;
                case 2:
                    return;
            }
        }
    }

    /** removeOnScrollListener(Landroidx/recyclerview/widget/RecyclerView$OnScrollListener;)V */
    public static void removeOnScrollListener(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.recyclerview.widget.RecyclerView) self).mScrollListeners;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    ((api.java.util.List) o0).remove(arg1);
                case 2:
                    return;
            }
        }
    }

    /** repositionShadowingViews()V */
    public static void repositionShadowingViews(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i0 = 0, i1 = 0, i2 = 0, i4 = 0, i5 = 0, i6 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.recyclerview.widget.RecyclerView) self).mChildHelper;
                    i0 = ((api.androidx.recyclerview.widget.ChildHelper) o0).getChildCount();
                    i1 = 0;
                    o1 = null;
                case 1:
                    if (i1 >= i0) { block = 8; continue; }
                case 2:
                    o2 = ((api.androidx.recyclerview.widget.RecyclerView) self).mChildHelper;
                    o2 = ((api.androidx.recyclerview.widget.ChildHelper) o2).getChildAt(i1);
                    o3 = ((api.androidx.recyclerview.widget.RecyclerView) self).getChildViewHolder(o2);
                    if (o3 == null) { block = 7; continue; }
                case 3:
                    o3 = ((api.androidx.recyclerview.widget.RecyclerView$ViewHolder) o3).mShadowingHolder;
                    if (o3 == null) { block = 7; continue; }
                case 4:
                    o3 = ((api.androidx.recyclerview.widget.RecyclerView$ViewHolder) o3).itemView;
                    i4 = ((api.android.view.View) o2).getLeft();
                    i2 = ((api.android.view.View) o2).getTop();
                    i5 = ((api.android.view.View) o3).getLeft();
                    if (i4 != i5) { block = 6; continue; }
                case 5:
                    i5 = ((api.android.view.View) o3).getTop();
                    if (i2 == i5) { block = 7; continue; }
                case 6:
                    i5 = ((api.android.view.View) o3).getWidth();
                    i5 = i5 + i4;
                    i6 = ((api.android.view.View) o3).getHeight();
                    i6 = i6 + i2;
                    ((api.android.view.View) o3).layout(i4, i2, i5, i6);
                case 7:
                    i1 = i1 + 1;
                    block = 1; continue;
                case 8:
                    return;
            }
        }
    }

    /** requestChildFocus(Landroid/view/View;Landroid/view/View;)V */
    public static void requestChildFocus(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.recyclerview.widget.RecyclerView) self).mLayout;
                    o1 = ((api.androidx.recyclerview.widget.RecyclerView) self).mState;
                    i0 = ((api.androidx.recyclerview.widget.RecyclerView$LayoutManager) o0).onRequestChildFocus(self, o1, arg1, arg2);
                    if (i0 != 0) { block = 3; continue; }
                case 1:
                    if (arg2 == null) { block = 3; continue; }
                case 2:
                    ((api.androidx.recyclerview.widget.RecyclerView) self).requestChildOnScreen(arg1, arg2);
                case 3:
                    ((api.android.view.ViewGroup) self).$parent$requestChildFocus(arg1, arg2);
                    return;
            }
        }
    }

    /** requestChildRectangleOnScreen(Landroid/view/View;Landroid/graphics/Rect;Z)Z */
    public static int requestChildRectangleOnScreen(Object self, Object arg1, Object arg2, int arg3) throws Throwable {
        Object o0 = null;
        int iA1 = 0;
        o0 = ((api.androidx.recyclerview.widget.RecyclerView) self).mLayout;
        iA1 = ((api.androidx.recyclerview.widget.RecyclerView$LayoutManager) o0).requestChildRectangleOnScreen(self, arg1, arg2, arg3);
        return iA1;
    }

    /** requestDisallowInterceptTouchEvent(Z)V */
    public static void requestDisallowInterceptTouchEvent(Object self, int arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.recyclerview.widget.RecyclerView) self).mOnItemTouchListeners;
                    i0 = ((api.java.util.ArrayList) o0).size();
                    i1 = 0;
                    o1 = null;
                case 1:
                    if (i1 >= i0) { block = 3; continue; }
                case 2:
                    o2 = ((api.androidx.recyclerview.widget.RecyclerView) self).mOnItemTouchListeners;
                    o2 = ((api.java.util.ArrayList) o2).get(i1);
                    o2 = bridge.Runtime.cast(o2, api.androidx.recyclerview.widget.RecyclerView$OnItemTouchListener.class);
                    ((api.androidx.recyclerview.widget.RecyclerView$OnItemTouchListener) o2).onRequestDisallowInterceptTouchEvent(arg1);
                    i1 = i1 + 1;
                    block = 1; continue;
                case 3:
                    ((api.android.view.ViewGroup) self).$parent$requestDisallowInterceptTouchEvent(arg1);
                    return;
            }
        }
    }

    /** requestLayout()V */
    public static void requestLayout(Object self) throws Throwable {
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.androidx.recyclerview.widget.RecyclerView) self).mInterceptRequestLayoutDepth;
                    if (i0 != 0) { block = 3; continue; }
                case 1:
                    i0 = ((api.androidx.recyclerview.widget.RecyclerView) self).mLayoutSuppressed;
                    if (i0 != 0) { block = 3; continue; }
                case 2:
                    ((api.android.view.View) self).$parent$requestLayout();
                    block = 4; continue;
                case 3:
                    i0 = 1;
                    ((api.androidx.recyclerview.widget.RecyclerView) self).mLayoutWasDefered = i0;
                case 4:
                    return;
            }
        }
    }

    /** saveOldPositions()V */
    public static void saveOldPositions(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.recyclerview.widget.RecyclerView) self).mChildHelper;
                    i0 = ((api.androidx.recyclerview.widget.ChildHelper) o0).getUnfilteredChildCount();
                    i1 = 0;
                    o1 = null;
                case 1:
                    if (i1 >= i0) { block = 5; continue; }
                case 2:
                    o2 = ((api.androidx.recyclerview.widget.RecyclerView) self).mChildHelper;
                    o2 = ((api.androidx.recyclerview.widget.ChildHelper) o2).getUnfilteredChildAt(i1);
                    o2 = api.androidx.recyclerview.widget.RecyclerView.getChildViewHolderInt(o2);
                    i3 = ((api.androidx.recyclerview.widget.RecyclerView$ViewHolder) o2).shouldIgnore();
                    if (i3 != 0) { block = 4; continue; }
                case 3:
                    ((api.androidx.recyclerview.widget.RecyclerView$ViewHolder) o2).saveOldPosition();
                case 4:
                    i1 = i1 + 1;
                    block = 1; continue;
                case 5:
                    return;
            }
        }
    }

    /** scrollBy(II)V */
    public static void scrollBy(Object self, int arg1, int arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, oA1 = null, oA2 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.recyclerview.widget.RecyclerView) self).mLayout;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    oA1 = "RecyclerView";
                    oA2 = "Cannot scroll without a LayoutManager set. Call setLayoutManager with a non-null argument.";
                    api.io.sentry.android.core.SentryLogcatAdapter.d(oA1, oA2);
                    return;
                case 2:
                    i1 = ((api.androidx.recyclerview.widget.RecyclerView) self).mLayoutSuppressed;
                    if (i1 == 0) { block = 4; continue; }
                case 3:
                    return;
                case 4:
                    i0 = ((api.androidx.recyclerview.widget.RecyclerView$LayoutManager) o0).canScrollHorizontally();
                    o1 = ((api.androidx.recyclerview.widget.RecyclerView) self).mLayout;
                    i1 = ((api.androidx.recyclerview.widget.RecyclerView$LayoutManager) o1).canScrollVertically();
                    if (i0 != 0) { block = 6; continue; }
                case 5:
                    if (i1 == 0) { block = 13; continue; }
                case 6:
                    i2 = 0;
                    o2 = null;
                    if (i0 == 0) { block = 8; continue; }
                case 7:
                    block = 9; continue;
                case 8:
                    arg1 = i2;
                case 9:
                    if (i1 == 0) { block = 11; continue; }
                case 10:
                    block = 12; continue;
                case 11:
                    arg2 = i2;
                case 12:
                    i0 = 0;
                    o0 = null;
                    ((api.androidx.recyclerview.widget.RecyclerView) self).scrollByInternal(arg1, arg2, o0);
                case 13:
                    return;
            }
        }
    }

    /** scrollByInternal(IILandroid/view/MotionEvent;)Z */
    public static int scrollByInternal(Object self, int arg1, int arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o11 = null, o13 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i9 = 0, i10 = 0, i12 = 0, i13 = 0, i14 = 0, i15 = 0, i16 = 0, i17 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o8 = self;
                    i9 = arg1;
                    i10 = arg2;
                    o11 = arg3;
                    ((api.androidx.recyclerview.widget.RecyclerView) self).consumePendingUpdateOperations();
                    o0 = ((api.androidx.recyclerview.widget.RecyclerView) o8).mAdapter;
                    i12 = 1;
                    i13 = 0;
                    o13 = null;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    o0 = ((api.androidx.recyclerview.widget.RecyclerView) o8).mReusableIntPair;
                    ((int[]) o0)[i13] = i13;
                    ((int[]) o0)[i12] = i13;
                    ((api.androidx.recyclerview.widget.RecyclerView) o8).scrollStep(i9, i10, o0);
                    o0 = ((api.androidx.recyclerview.widget.RecyclerView) o8).mReusableIntPair;
                    i1 = ((int[]) o0)[i13];
                    i0 = ((int[]) o0)[i12];
                    i2 = i9 - i1;
                    i3 = i10 - i0;
                    i14 = i0;
                    i15 = i1;
                    i16 = i2;
                    i17 = i3;
                    block = 3; continue;
                case 2:
                    i14 = i13;
                    i15 = i14;
                    i16 = i15;
                    i17 = i16;
                case 3:
                    o0 = ((api.androidx.recyclerview.widget.RecyclerView) o8).mItemDecorations;
                    i0 = ((api.java.util.ArrayList) o0).isEmpty();
                    if (i0 != 0) { block = 5; continue; }
                case 4:
                    ((api.android.view.View) self).invalidate();
                case 5:
                    o7 = ((api.androidx.recyclerview.widget.RecyclerView) o8).mReusableIntPair;
                    ((int[]) o7)[i13] = i13;
                    ((int[]) o7)[i12] = i13;
                    o5 = ((api.androidx.recyclerview.widget.RecyclerView) o8).mScrollOffset;
                    i6 = 0;
                    o6 = null;
                    o0 = self;
                    i1 = i15;
                    i2 = i14;
                    i3 = i16;
                    i4 = i17;
                    ((api.androidx.recyclerview.widget.RecyclerView) o0).dispatchNestedScroll(i1, i2, i3, i4, o5, i6, o7);
                    o0 = ((api.androidx.recyclerview.widget.RecyclerView) o8).mReusableIntPair;
                    i1 = ((int[]) o0)[i13];
                    i2 = i16 - i1;
                    i0 = ((int[]) o0)[i12];
                    i3 = i17 - i0;
                    if (i1 != 0) { block = 9; continue; }
                case 6:
                    if (i0 == 0) { block = 8; continue; }
                case 7:
                    block = 9; continue;
                case 8:
                    i0 = i13;
                    block = 10; continue;
                case 9:
                    i0 = i12;
                case 10:
                    i1 = ((api.androidx.recyclerview.widget.RecyclerView) o8).mLastTouchX;
                    o4 = ((api.androidx.recyclerview.widget.RecyclerView) o8).mScrollOffset;
                    i5 = ((int[]) o4)[i13];
                    i1 = i1 - i5;
                    ((api.androidx.recyclerview.widget.RecyclerView) o8).mLastTouchX = i1;
                    i1 = ((api.androidx.recyclerview.widget.RecyclerView) o8).mLastTouchY;
                    i4 = ((int[]) o4)[i12];
                    i1 = i1 - i4;
                    ((api.androidx.recyclerview.widget.RecyclerView) o8).mLastTouchY = i1;
                    o1 = ((api.androidx.recyclerview.widget.RecyclerView) o8).mNestedOffsets;
                    i6 = ((int[]) o1)[i13];
                    i6 = i6 + i5;
                    ((int[]) o1)[i13] = i6;
                    i5 = ((int[]) o1)[i12];
                    i5 = i5 + i4;
                    ((int[]) o1)[i12] = i5;
                    i1 = ((api.android.view.View) self).getOverScrollMode();
                    i4 = 2;
                    if (i1 == i4) { block = 15; continue; }
                case 11:
                    if (o11 == null) { block = 14; continue; }
                case 12:
                    i1 = 8194;
                    i1 = api.androidx.core.view.MotionEventCompat.isFromSource(o11, i1);
                    if (i1 != 0) { block = 14; continue; }
                case 13:
                    i1 = Float.floatToRawIntBits(((api.android.view.MotionEvent) arg3).getX());
                    i2 = Float.floatToRawIntBits((float) i2);
                    i4 = Float.floatToRawIntBits(((api.android.view.MotionEvent) arg3).getY());
                    i3 = Float.floatToRawIntBits((float) i3);
                    ((api.androidx.recyclerview.widget.RecyclerView) o8).pullGlows(Float.intBitsToFloat(i1), Float.intBitsToFloat(i2), Float.intBitsToFloat(i4), Float.intBitsToFloat(i3));
                case 14:
                    ((api.androidx.recyclerview.widget.RecyclerView) self).considerReleasingGlowsOnScroll(arg1, arg2);
                case 15:
                    if (i15 != 0) { block = 17; continue; }
                case 16:
                    if (i14 == 0) { block = 18; continue; }
                case 17:
                    ((api.androidx.recyclerview.widget.RecyclerView) o8).dispatchOnScrolled(i15, i14);
                case 18:
                    i1 = ((api.android.view.View) self).awakenScrollBars();
                    if (i1 != 0) { block = 20; continue; }
                case 19:
                    ((api.android.view.View) self).invalidate();
                case 20:
                    if (i0 != 0) { block = 25; continue; }
                case 21:
                    if (i15 != 0) { block = 25; continue; }
                case 22:
                    if (i14 == 0) { block = 24; continue; }
                case 23:
                    block = 25; continue;
                case 24:
                    i12 = i13;
                case 25:
                    return i12;
            }
        }
    }

    /** scrollStep(II[I)V */
    public static void scrollStep(Object self, int arg1, int arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.androidx.recyclerview.widget.RecyclerView) self).startInterceptRequestLayout();
                    ((api.androidx.recyclerview.widget.RecyclerView) self).onEnterLayoutOrScroll();
                    o0 = "RV Scroll";
                    api.androidx.core.os.TraceCompat.beginSection(o0);
                    o0 = ((api.androidx.recyclerview.widget.RecyclerView) self).mState;
                    ((api.androidx.recyclerview.widget.RecyclerView) self).fillRemainingScrollValues(o0);
                    i0 = 0;
                    o0 = null;
                    if (arg1 == 0) { block = 2; continue; }
                case 1:
                    o1 = ((api.androidx.recyclerview.widget.RecyclerView) self).mLayout;
                    o2 = ((api.androidx.recyclerview.widget.RecyclerView) self).mRecycler;
                    o3 = ((api.androidx.recyclerview.widget.RecyclerView) self).mState;
                    arg1 = ((api.androidx.recyclerview.widget.RecyclerView$LayoutManager) o1).scrollHorizontallyBy(arg1, o2, o3);
                    block = 3; continue;
                case 2:
                    arg1 = i0;
                case 3:
                    if (arg2 == 0) { block = 5; continue; }
                case 4:
                    o1 = ((api.androidx.recyclerview.widget.RecyclerView) self).mLayout;
                    o2 = ((api.androidx.recyclerview.widget.RecyclerView) self).mRecycler;
                    o3 = ((api.androidx.recyclerview.widget.RecyclerView) self).mState;
                    arg2 = ((api.androidx.recyclerview.widget.RecyclerView$LayoutManager) o1).scrollVerticallyBy(arg2, o2, o3);
                    block = 6; continue;
                case 5:
                    arg2 = i0;
                case 6:
                    api.androidx.core.os.TraceCompat.endSection();
                    ((api.androidx.recyclerview.widget.RecyclerView) self).repositionShadowingViews();
                    ((api.androidx.recyclerview.widget.RecyclerView) self).onExitLayoutOrScroll();
                    ((api.androidx.recyclerview.widget.RecyclerView) self).stopInterceptRequestLayout(i0);
                    if (arg3 == null) { block = 8; continue; }
                case 7:
                    ((int[]) arg3)[i0] = arg1;
                    arg1 = 1;
                    ((int[]) arg3)[arg1] = arg2;
                case 8:
                    return;
            }
        }
    }

    /** scrollTo(II)V */
    public static void scrollTo(Object self, int arg1, int arg2) throws Throwable {
        Object oA1 = null, oA2 = null;
        oA1 = "RecyclerView";
        oA2 = "RecyclerView does not support scrolling to an absolute position. Use scrollToPosition instead";
        api.io.sentry.android.core.SentryLogcatAdapter.f(oA1, oA2);
        return;
    }

    /** scrollToPosition(I)V */
    public static void scrollToPosition(Object self, int arg1) throws Throwable {
        Object o0 = null, oA1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.androidx.recyclerview.widget.RecyclerView) self).mLayoutSuppressed;
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    ((api.androidx.recyclerview.widget.RecyclerView) self).stopScroll();
                    o0 = ((api.androidx.recyclerview.widget.RecyclerView) self).mLayout;
                    if (o0 != null) { block = 4; continue; }
                case 3:
                    oA1 = "RecyclerView";
                    o0 = "Cannot scroll to position a LayoutManager set. Call setLayoutManager with a non-null argument.";
                    api.io.sentry.android.core.SentryLogcatAdapter.d(oA1, o0);
                    return;
                case 4:
                    ((api.androidx.recyclerview.widget.RecyclerView$LayoutManager) o0).scrollToPosition(arg1);
                    ((api.android.view.View) self).awakenScrollBars();
                    return;
            }
        }
    }

    /** sendAccessibilityEventUnchecked(Landroid/view/accessibility/AccessibilityEvent;)V */
    public static void sendAccessibilityEventUnchecked(Object self, Object arg1) throws Throwable {
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.androidx.recyclerview.widget.RecyclerView) self).shouldDeferAccessibilityEvent(arg1);
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    ((api.android.view.View) self).$parent$sendAccessibilityEventUnchecked(arg1);
                    return;
            }
        }
    }

    /** setAccessibilityDelegateCompat(Landroidx/recyclerview/widget/RecyclerViewAccessibilityDelegate;)V */
    public static void setAccessibilityDelegateCompat(Object self, Object arg1) throws Throwable {
        ((api.androidx.recyclerview.widget.RecyclerView) self).mAccessibilityDelegate = arg1;
        api.androidx.core.view.ViewCompat.setAccessibilityDelegate(self, arg1);
        return;
    }

    /** setAdapter(Landroidx/recyclerview/widget/RecyclerView$Adapter;)V */
    public static void setAdapter(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0;
        i0 = 0;
        o0 = null;
        ((api.androidx.recyclerview.widget.RecyclerView) self).setLayoutFrozen(i0);
        i1 = 1;
        ((api.androidx.recyclerview.widget.RecyclerView) self).setAdapterInternal(arg1, i0, i1);
        ((api.androidx.recyclerview.widget.RecyclerView) self).processDataSetCompletelyChanged(i0);
        ((api.androidx.recyclerview.widget.RecyclerView) self).requestLayout();
        return;
    }

    /** setChildDrawingOrderCallback(Landroidx/recyclerview/widget/RecyclerView$ChildDrawingOrderCallback;)V */
    public static void setChildDrawingOrderCallback(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.recyclerview.widget.RecyclerView) self).mChildDrawingOrderCallback;
                    if (arg1 != o0) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    ((api.androidx.recyclerview.widget.RecyclerView) self).mChildDrawingOrderCallback = arg1;
                    if (arg1 == null) { block = 4; continue; }
                case 3:
                    iA1 = 1;
                    block = 5; continue;
                case 4:
                    iA1 = 0;
                    arg1 = null;
                case 5:
                    ((api.android.view.ViewGroup) self).setChildrenDrawingOrderEnabled(iA1);
                    return;
            }
        }
    }

    /** setChildImportantForAccessibilityInternal(Landroidx/recyclerview/widget/RecyclerView$ViewHolder;I)Z */
    public static int setChildImportantForAccessibilityInternal(Object self, Object arg1, int arg2) throws Throwable {
        Object oA2 = null;
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.androidx.recyclerview.widget.RecyclerView) self).isComputingLayout();
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    ((api.androidx.recyclerview.widget.RecyclerView$ViewHolder) arg1).mPendingAccessibilityState = arg2;
                    oA2 = ((api.androidx.recyclerview.widget.RecyclerView) self).mPendingAccessibilityImportanceChange;
                    ((api.java.util.List) oA2).add(arg1);
                    iA1 = 0;
                    arg1 = null;
                    return iA1;
                case 2:
                    arg1 = ((api.androidx.recyclerview.widget.RecyclerView$ViewHolder) arg1).itemView;
                    api.androidx.core.view.ViewCompat.setImportantForAccessibility(arg1, arg2);
                    iA1 = 1;
                    return iA1;
            }
        }
    }

    /** setClipToPadding(Z)V */
    public static void setClipToPadding(Object self, int arg1) throws Throwable {
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.androidx.recyclerview.widget.RecyclerView) self).mClipToPadding;
                    if (arg1 == i0) { block = 2; continue; }
                case 1:
                    ((api.androidx.recyclerview.widget.RecyclerView) self).invalidateGlows();
                case 2:
                    ((api.androidx.recyclerview.widget.RecyclerView) self).mClipToPadding = arg1;
                    ((api.android.view.ViewGroup) self).$parent$setClipToPadding(arg1);
                    arg1 = ((api.androidx.recyclerview.widget.RecyclerView) self).mFirstLayoutComplete;
                    if (arg1 == 0) { block = 4; continue; }
                case 3:
                    ((api.androidx.recyclerview.widget.RecyclerView) self).requestLayout();
                case 4:
                    return;
            }
        }
    }

    /** setEdgeEffectFactory(Landroidx/recyclerview/widget/RecyclerView$EdgeEffectFactory;)V */
    public static void setEdgeEffectFactory(Object self, Object arg1) throws Throwable {
        api.androidx.core.util.Preconditions.checkNotNull(arg1);
        ((api.androidx.recyclerview.widget.RecyclerView) self).mEdgeEffectFactory = arg1;
        ((api.androidx.recyclerview.widget.RecyclerView) self).invalidateGlows();
        return;
    }

    /** setHasFixedSize(Z)V */
    public static void setHasFixedSize(Object self, int arg1) throws Throwable {
        ((api.androidx.recyclerview.widget.RecyclerView) self).mHasFixedSize = arg1;
        return;
    }

    /** setItemAnimator(Landroidx/recyclerview/widget/RecyclerView$ItemAnimator;)V */
    public static void setItemAnimator(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.recyclerview.widget.RecyclerView) self).mItemAnimator;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    ((api.androidx.recyclerview.widget.RecyclerView$ItemAnimator) o0).endAnimations();
                    o0 = ((api.androidx.recyclerview.widget.RecyclerView) self).mItemAnimator;
                    i1 = 0;
                    o1 = null;
                    ((api.androidx.recyclerview.widget.RecyclerView$ItemAnimator) o0).setListener(o1);
                case 2:
                    ((api.androidx.recyclerview.widget.RecyclerView) self).mItemAnimator = arg1;
                    if (arg1 == null) { block = 4; continue; }
                case 3:
                    o0 = ((api.androidx.recyclerview.widget.RecyclerView) self).mItemAnimatorListener;
                    ((api.androidx.recyclerview.widget.RecyclerView$ItemAnimator) arg1).setListener(o0);
                case 4:
                    return;
            }
        }
    }

    /** setItemViewCacheSize(I)V */
    public static void setItemViewCacheSize(Object self, int arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.recyclerview.widget.RecyclerView) self).mRecycler;
        ((api.androidx.recyclerview.widget.RecyclerView$Recycler) o0).setViewCacheSize(arg1);
        return;
    }

    /** setLayoutFrozen(Z)V */
    public static void setLayoutFrozen(Object self, int arg1) throws Throwable {
        ((api.androidx.recyclerview.widget.RecyclerView) self).suppressLayout(arg1);
        return;
    }

    /** setLayoutManager(Landroidx/recyclerview/widget/RecyclerView$LayoutManager;)V */
    public static void setLayoutManager(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.recyclerview.widget.RecyclerView) self).mLayout;
                    if (arg1 != o0) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    ((api.androidx.recyclerview.widget.RecyclerView) self).stopScroll();
                    o0 = ((api.androidx.recyclerview.widget.RecyclerView) self).mLayout;
                    if (o0 == null) { block = 8; continue; }
                case 3:
                    o0 = ((api.androidx.recyclerview.widget.RecyclerView) self).mItemAnimator;
                    if (o0 == null) { block = 5; continue; }
                case 4:
                    ((api.androidx.recyclerview.widget.RecyclerView$ItemAnimator) o0).endAnimations();
                case 5:
                    o0 = ((api.androidx.recyclerview.widget.RecyclerView) self).mLayout;
                    o1 = ((api.androidx.recyclerview.widget.RecyclerView) self).mRecycler;
                    ((api.androidx.recyclerview.widget.RecyclerView$LayoutManager) o0).removeAndRecycleAllViews(o1);
                    o0 = ((api.androidx.recyclerview.widget.RecyclerView) self).mLayout;
                    o1 = ((api.androidx.recyclerview.widget.RecyclerView) self).mRecycler;
                    ((api.androidx.recyclerview.widget.RecyclerView$LayoutManager) o0).removeAndRecycleScrapInt(o1);
                    o0 = ((api.androidx.recyclerview.widget.RecyclerView) self).mRecycler;
                    ((api.androidx.recyclerview.widget.RecyclerView$Recycler) o0).clear();
                    i0 = ((api.androidx.recyclerview.widget.RecyclerView) self).mIsAttached;
                    if (i0 == 0) { block = 7; continue; }
                case 6:
                    o0 = ((api.androidx.recyclerview.widget.RecyclerView) self).mLayout;
                    o1 = ((api.androidx.recyclerview.widget.RecyclerView) self).mRecycler;
                    ((api.androidx.recyclerview.widget.RecyclerView$LayoutManager) o0).dispatchDetachedFromWindow(self, o1);
                case 7:
                    o0 = ((api.androidx.recyclerview.widget.RecyclerView) self).mLayout;
                    i1 = 0;
                    o1 = null;
                    ((api.androidx.recyclerview.widget.RecyclerView$LayoutManager) o0).setRecyclerView(o1);
                    ((api.androidx.recyclerview.widget.RecyclerView) self).mLayout = o1;
                    block = 9; continue;
                case 8:
                    o0 = ((api.androidx.recyclerview.widget.RecyclerView) self).mRecycler;
                    ((api.androidx.recyclerview.widget.RecyclerView$Recycler) o0).clear();
                case 9:
                    o0 = ((api.androidx.recyclerview.widget.RecyclerView) self).mChildHelper;
                    ((api.androidx.recyclerview.widget.ChildHelper) o0).removeAllViewsUnfiltered();
                    ((api.androidx.recyclerview.widget.RecyclerView) self).mLayout = arg1;
                    if (arg1 == null) { block = 14; continue; }
                case 10:
                    o0 = ((api.androidx.recyclerview.widget.RecyclerView$LayoutManager) arg1).mRecyclerView;
                    if (o0 != null) { block = 13; continue; }
                case 11:
                    ((api.androidx.recyclerview.widget.RecyclerView$LayoutManager) arg1).setRecyclerView(self);
                    iA1 = ((api.androidx.recyclerview.widget.RecyclerView) self).mIsAttached;
                    if (iA1 == 0) { block = 14; continue; }
                case 12:
                    arg1 = ((api.androidx.recyclerview.widget.RecyclerView) self).mLayout;
                    ((api.androidx.recyclerview.widget.RecyclerView$LayoutManager) arg1).dispatchAttachedToWindow(self);
                    block = 14; continue;
                case 13:
                    o0 = api.java.lang.IllegalArgumentException.$allocate();
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    o2 = "LayoutManager ";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    ((api.java.lang.StringBuilder) o1).append$2(arg1);
                    o2 = " is already attached to a RecyclerView:";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    arg1 = ((api.androidx.recyclerview.widget.RecyclerView$LayoutManager) arg1).mRecyclerView;
                    arg1 = ((api.androidx.recyclerview.widget.RecyclerView) arg1).exceptionLabel();
                    ((api.java.lang.StringBuilder) o1).append(arg1);
                    arg1 = ((api.java.lang.StringBuilder) o1).$toString();
                    ((api.java.lang.IllegalArgumentException) o0).$init(arg1);
                    throw (Throwable) o0;
                case 14:
                    arg1 = ((api.androidx.recyclerview.widget.RecyclerView) self).mRecycler;
                    ((api.androidx.recyclerview.widget.RecyclerView$Recycler) arg1).updateViewCacheSize();
                    ((api.androidx.recyclerview.widget.RecyclerView) self).requestLayout();
                    return;
            }
        }
    }

    /** setLayoutTransition(Landroid/animation/LayoutTransition;)V */
    public static void setLayoutTransition(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 != null) { block = 2; continue; }
                case 1:
                    iA1 = 0;
                    arg1 = null;
                    ((api.android.view.ViewGroup) self).$parent$setLayoutTransition(arg1);
                    return;
                case 2:
                    arg1 = api.java.lang.IllegalArgumentException.$allocate();
                    o0 = "Providing a LayoutTransition into RecyclerView is not supported. Please use setItemAnimator() instead for animating changes to the items in this RecyclerView";
                    ((api.java.lang.IllegalArgumentException) arg1).$init(o0);
                    throw (Throwable) arg1;
            }
        }
    }

    /** setNestedScrollingEnabled(Z)V */
    public static void setNestedScrollingEnabled(Object self, int arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.recyclerview.widget.RecyclerView) self).getScrollingChildHelper();
        ((api.androidx.core.view.NestedScrollingChildHelper) o0).setNestedScrollingEnabled(arg1);
        return;
    }

    /** setOnFlingListener(Landroidx/recyclerview/widget/RecyclerView$OnFlingListener;)V */
    public static void setOnFlingListener(Object self, Object arg1) throws Throwable {
        ((api.androidx.recyclerview.widget.RecyclerView) self).mOnFlingListener = arg1;
        return;
    }

    /** setOnScrollListener(Landroidx/recyclerview/widget/RecyclerView$OnScrollListener;)V */
    public static void setOnScrollListener(Object self, Object arg1) throws Throwable {
        ((api.androidx.recyclerview.widget.RecyclerView) self).mScrollListener = arg1;
        return;
    }

    /** setPreserveFocusAfterLayout(Z)V */
    public static void setPreserveFocusAfterLayout(Object self, int arg1) throws Throwable {
        ((api.androidx.recyclerview.widget.RecyclerView) self).mPreserveFocusAfterLayout = arg1;
        return;
    }

    /** setRecycledViewPool(Landroidx/recyclerview/widget/RecyclerView$RecycledViewPool;)V */
    public static void setRecycledViewPool(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.recyclerview.widget.RecyclerView) self).mRecycler;
        ((api.androidx.recyclerview.widget.RecyclerView$Recycler) o0).setRecycledViewPool(arg1);
        return;
    }

    /** setRecyclerListener(Landroidx/recyclerview/widget/RecyclerView$RecyclerListener;)V */
    public static void setRecyclerListener(Object self, Object arg1) throws Throwable {
        ((api.androidx.recyclerview.widget.RecyclerView) self).mRecyclerListener = arg1;
        return;
    }

    /** setScrollState(I)V */
    public static void setScrollState(Object self, int arg1) throws Throwable {
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.androidx.recyclerview.widget.RecyclerView) self).mScrollState;
                    if (arg1 != i0) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    ((api.androidx.recyclerview.widget.RecyclerView) self).mScrollState = arg1;
                    i0 = 2;
                    if (arg1 == i0) { block = 4; continue; }
                case 3:
                    ((api.androidx.recyclerview.widget.RecyclerView) self).stopScrollersInternal();
                case 4:
                    ((api.androidx.recyclerview.widget.RecyclerView) self).dispatchOnScrollStateChanged(arg1);
                    return;
            }
        }
    }

    /** setScrollingTouchSlop(I)V */
    public static void setScrollingTouchSlop(Object self, int arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, oA1 = null;
        int i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.android.view.View) self).getContext();
                    o0 = api.android.view.ViewConfiguration.get(o0);
                    if (arg1 == 0) { block = 4; continue; }
                case 1:
                    i1 = 1;
                    if (arg1 == i1) { block = 3; continue; }
                case 2:
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    o2 = "setScrollingTouchSlop(): bad argument constant ";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    ((api.java.lang.StringBuilder) o1).append(arg1);
                    oA1 = "; using default value";
                    ((api.java.lang.StringBuilder) o1).append(oA1);
                    oA1 = ((api.java.lang.StringBuilder) o1).$toString();
                    o1 = "RecyclerView";
                    api.io.sentry.android.core.SentryLogcatAdapter.f(o1, oA1);
                    block = 4; continue;
                case 3:
                    arg1 = ((api.android.view.ViewConfiguration) o0).getScaledPagingTouchSlop();
                    ((api.androidx.recyclerview.widget.RecyclerView) self).mTouchSlop = arg1;
                    block = 5; continue;
                case 4:
                    arg1 = ((api.android.view.ViewConfiguration) o0).getScaledTouchSlop();
                    ((api.androidx.recyclerview.widget.RecyclerView) self).mTouchSlop = arg1;
                case 5:
                    return;
            }
        }
    }

    /** setViewCacheExtension(Landroidx/recyclerview/widget/RecyclerView$ViewCacheExtension;)V */
    public static void setViewCacheExtension(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.recyclerview.widget.RecyclerView) self).mRecycler;
        ((api.androidx.recyclerview.widget.RecyclerView$Recycler) o0).setViewCacheExtension(arg1);
        return;
    }

    /** shouldDeferAccessibilityEvent(Landroid/view/accessibility/AccessibilityEvent;)Z */
    public static int shouldDeferAccessibilityEvent(Object self, Object arg1) throws Throwable {
        Object o1 = null;
        int i0 = 0, i1 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.androidx.recyclerview.widget.RecyclerView) self).isComputingLayout();
                    i1 = 0;
                    o1 = null;
                    if (i0 == 0) { block = 8; continue; }
                case 1:
                    if (arg1 == null) { block = 3; continue; }
                case 2:
                    iA1 = api.androidx.core.view.accessibility.AccessibilityEventCompat.getContentChangeTypes(arg1);
                    block = 4; continue;
                case 3:
                    iA1 = i1;
                case 4:
                    if (iA1 != 0) { block = 6; continue; }
                case 5:
                    block = 7; continue;
                case 6:
                    i1 = iA1;
                case 7:
                    iA1 = ((api.androidx.recyclerview.widget.RecyclerView) self).mEatenAccessibilityChangeFlags;
                    iA1 = iA1 | i1;
                    ((api.androidx.recyclerview.widget.RecyclerView) self).mEatenAccessibilityChangeFlags = iA1;
                    iA1 = 1;
                    return iA1;
                case 8:
                    return i1;
            }
        }
    }

    /** smoothScrollBy(II)V */
    public static void smoothScrollBy(Object self, int arg1, int arg2) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        ((api.androidx.recyclerview.widget.RecyclerView) self).smoothScrollBy(arg1, arg2, o0);
        return;
    }

    /** smoothScrollBy(IILandroid/view/animation/Interpolator;)V */
    public static void smoothScrollBy$2(Object self, int arg1, int arg2, Object arg3) throws Throwable {
        int i0 = 0;
        i0 = -2147483648;
        ((api.androidx.recyclerview.widget.RecyclerView) self).smoothScrollBy(arg1, arg2, arg3, i0);
        return;
    }

    /** smoothScrollBy(IILandroid/view/animation/Interpolator;I)V */
    public static void smoothScrollBy$3(Object self, int arg1, int arg2, Object arg3, int arg4) throws Throwable {
        Object o0 = null, o3 = null, o5 = null;
        int i1 = 0, i2 = 0, i4 = 0, i5 = 0;
        i5 = 0;
        o5 = null;
        o0 = self;
        i1 = arg1;
        i2 = arg2;
        o3 = arg3;
        i4 = arg4;
        ((api.androidx.recyclerview.widget.RecyclerView) o0).smoothScrollBy(i1, i2, o3, i4, i5);
        return;
    }

    /** smoothScrollBy(IILandroid/view/animation/Interpolator;IZ)V */
    public static void smoothScrollBy$4(Object self, int arg1, int arg2, Object arg3, int arg4, int arg5) throws Throwable {
        Object o0 = null, o1 = null, oA1 = null, oA2 = null, oA5 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.recyclerview.widget.RecyclerView) self).mLayout;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    oA1 = "RecyclerView";
                    oA2 = "Cannot smooth scroll without a LayoutManager set. Call setLayoutManager with a non-null argument.";
                    api.io.sentry.android.core.SentryLogcatAdapter.d(oA1, oA2);
                    return;
                case 2:
                    i1 = ((api.androidx.recyclerview.widget.RecyclerView) self).mLayoutSuppressed;
                    if (i1 == 0) { block = 4; continue; }
                case 3:
                    return;
                case 4:
                    i0 = ((api.androidx.recyclerview.widget.RecyclerView$LayoutManager) o0).canScrollHorizontally();
                    i1 = 0;
                    o1 = null;
                    if (i0 != 0) { block = 6; continue; }
                case 5:
                    arg1 = i1;
                case 6:
                    o0 = ((api.androidx.recyclerview.widget.RecyclerView) self).mLayout;
                    i0 = ((api.androidx.recyclerview.widget.RecyclerView$LayoutManager) o0).canScrollVertically();
                    if (i0 != 0) { block = 8; continue; }
                case 7:
                    arg2 = i1;
                case 8:
                    if (arg1 != 0) { block = 10; continue; }
                case 9:
                    if (arg2 == 0) { block = 21; continue; }
                case 10:
                    i0 = -2147483648;
                    if (arg4 == i0) { block = 14; continue; }
                case 11:
                    if (arg4 <= 0) { block = 13; continue; }
                case 12:
                    block = 14; continue;
                case 13:
                    ((api.androidx.recyclerview.widget.RecyclerView) self).scrollBy(arg1, arg2);
                    block = 21; continue;
                case 14:
                    if (arg5 == 0) { block = 20; continue; }
                case 15:
                    arg5 = 1;
                    if (arg1 == 0) { block = 17; continue; }
                case 16:
                    i1 = arg5;
                case 17:
                    if (arg2 == 0) { block = 19; continue; }
                case 18:
                    i1 = i1 | 2;
                case 19:
                    ((api.androidx.recyclerview.widget.RecyclerView) self).startNestedScroll(i1, arg5);
                case 20:
                    oA5 = ((api.androidx.recyclerview.widget.RecyclerView) self).mViewFlinger;
                    ((api.androidx.recyclerview.widget.RecyclerView$ViewFlinger) oA5).smoothScrollBy(arg1, arg2, arg4, arg3);
                case 21:
                    return;
            }
        }
    }

    /** smoothScrollToPosition(I)V */
    public static void smoothScrollToPosition(Object self, int arg1) throws Throwable {
        Object o0 = null, o1 = null, oA1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.androidx.recyclerview.widget.RecyclerView) self).mLayoutSuppressed;
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    o0 = ((api.androidx.recyclerview.widget.RecyclerView) self).mLayout;
                    if (o0 != null) { block = 4; continue; }
                case 3:
                    oA1 = "RecyclerView";
                    o0 = "Cannot smooth scroll without a LayoutManager set. Call setLayoutManager with a non-null argument.";
                    api.io.sentry.android.core.SentryLogcatAdapter.d(oA1, o0);
                    return;
                case 4:
                    o1 = ((api.androidx.recyclerview.widget.RecyclerView) self).mState;
                    ((api.androidx.recyclerview.widget.RecyclerView$LayoutManager) o0).smoothScrollToPosition(self, o1, arg1);
                    return;
            }
        }
    }

    /** startInterceptRequestLayout()V */
    public static void startInterceptRequestLayout(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.androidx.recyclerview.widget.RecyclerView) self).mInterceptRequestLayoutDepth;
                    i1 = 1;
                    i0 = i0 + i1;
                    ((api.androidx.recyclerview.widget.RecyclerView) self).mInterceptRequestLayoutDepth = i0;
                    if (i0 != i1) { block = 3; continue; }
                case 1:
                    i0 = ((api.androidx.recyclerview.widget.RecyclerView) self).mLayoutSuppressed;
                    if (i0 != 0) { block = 3; continue; }
                case 2:
                    i0 = 0;
                    o0 = null;
                    ((api.androidx.recyclerview.widget.RecyclerView) self).mLayoutWasDefered = i0;
                case 3:
                    return;
            }
        }
    }

    /** startNestedScroll(I)Z */
    public static int startNestedScroll(Object self, int arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.recyclerview.widget.RecyclerView) self).getScrollingChildHelper();
        arg1 = ((api.androidx.core.view.NestedScrollingChildHelper) o0).startNestedScroll(arg1);
        return arg1;
    }

    /** startNestedScroll(II)Z */
    public static int startNestedScroll$2(Object self, int arg1, int arg2) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.recyclerview.widget.RecyclerView) self).getScrollingChildHelper();
        arg1 = ((api.androidx.core.view.NestedScrollingChildHelper) o0).startNestedScroll(arg1, arg2);
        return arg1;
    }

    /** stopInterceptRequestLayout(Z)V */
    public static void stopInterceptRequestLayout(Object self, int arg1) throws Throwable {
        Object o0 = null, oA1 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.androidx.recyclerview.widget.RecyclerView) self).mInterceptRequestLayoutDepth;
                    i1 = 1;
                    if (i0 >= i1) { block = 2; continue; }
                case 1:
                    ((api.androidx.recyclerview.widget.RecyclerView) self).mInterceptRequestLayoutDepth = i1;
                case 2:
                    i0 = 0;
                    o0 = null;
                    if (arg1 != 0) { block = 5; continue; }
                case 3:
                    i2 = ((api.androidx.recyclerview.widget.RecyclerView) self).mLayoutSuppressed;
                    if (i2 != 0) { block = 5; continue; }
                case 4:
                    ((api.androidx.recyclerview.widget.RecyclerView) self).mLayoutWasDefered = i0;
                case 5:
                    i2 = ((api.androidx.recyclerview.widget.RecyclerView) self).mInterceptRequestLayoutDepth;
                    if (i2 != i1) { block = 14; continue; }
                case 6:
                    if (arg1 == 0) { block = 12; continue; }
                case 7:
                    arg1 = ((api.androidx.recyclerview.widget.RecyclerView) self).mLayoutWasDefered;
                    if (arg1 == 0) { block = 12; continue; }
                case 8:
                    arg1 = ((api.androidx.recyclerview.widget.RecyclerView) self).mLayoutSuppressed;
                    if (arg1 != 0) { block = 12; continue; }
                case 9:
                    oA1 = ((api.androidx.recyclerview.widget.RecyclerView) self).mLayout;
                    if (oA1 == null) { block = 12; continue; }
                case 10:
                    oA1 = ((api.androidx.recyclerview.widget.RecyclerView) self).mAdapter;
                    if (oA1 == null) { block = 12; continue; }
                case 11:
                    ((api.androidx.recyclerview.widget.RecyclerView) self).dispatchLayout();
                case 12:
                    arg1 = ((api.androidx.recyclerview.widget.RecyclerView) self).mLayoutSuppressed;
                    if (arg1 != 0) { block = 14; continue; }
                case 13:
                    ((api.androidx.recyclerview.widget.RecyclerView) self).mLayoutWasDefered = i0;
                case 14:
                    arg1 = ((api.androidx.recyclerview.widget.RecyclerView) self).mInterceptRequestLayoutDepth;
                    arg1 = arg1 - i1;
                    ((api.androidx.recyclerview.widget.RecyclerView) self).mInterceptRequestLayoutDepth = arg1;
                    return;
            }
        }
    }

    /** stopNestedScroll()V */
    public static void stopNestedScroll(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.recyclerview.widget.RecyclerView) self).getScrollingChildHelper();
        ((api.androidx.core.view.NestedScrollingChildHelper) o0).stopNestedScroll();
        return;
    }

    /** stopNestedScroll(I)V */
    public static void stopNestedScroll$2(Object self, int arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.recyclerview.widget.RecyclerView) self).getScrollingChildHelper();
        ((api.androidx.core.view.NestedScrollingChildHelper) o0).stopNestedScroll(arg1);
        return;
    }

    /** stopScroll()V */
    public static void stopScroll(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        ((api.androidx.recyclerview.widget.RecyclerView) self).setScrollState(i0);
        ((api.androidx.recyclerview.widget.RecyclerView) self).stopScrollersInternal();
        return;
    }

    /** suppressLayout(Z)V */
    public static void suppressLayout(Object self, int arg1) throws Throwable {
        Object o0 = null, o6 = null, o7 = null, o8 = null, oA1 = null;
        int i0 = 0, i5 = 0, i6 = 0, i7 = 0, i8 = 0;
        long l1 = 0L, l3 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.androidx.recyclerview.widget.RecyclerView) self).mLayoutSuppressed;
                    if (arg1 == i0) { block = 8; continue; }
                case 1:
                    o0 = "Do not suppressLayout in layout or scroll";
                    ((api.androidx.recyclerview.widget.RecyclerView) self).assertNotInLayoutOrScroll(o0);
                    if (arg1 != 0) { block = 7; continue; }
                case 2:
                    arg1 = 0;
                    oA1 = null;
                    ((api.androidx.recyclerview.widget.RecyclerView) self).mLayoutSuppressed = arg1;
                    i0 = ((api.androidx.recyclerview.widget.RecyclerView) self).mLayoutWasDefered;
                    if (i0 == 0) { block = 6; continue; }
                case 3:
                    o0 = ((api.androidx.recyclerview.widget.RecyclerView) self).mLayout;
                    if (o0 == null) { block = 6; continue; }
                case 4:
                    o0 = ((api.androidx.recyclerview.widget.RecyclerView) self).mAdapter;
                    if (o0 == null) { block = 6; continue; }
                case 5:
                    ((api.androidx.recyclerview.widget.RecyclerView) self).requestLayout();
                case 6:
                    ((api.androidx.recyclerview.widget.RecyclerView) self).mLayoutWasDefered = arg1;
                    block = 8; continue;
                case 7:
                    l3 = api.android.os.SystemClock.uptimeMillis();
                    i7 = 0;
                    o7 = null;
                    i8 = 0;
                    o8 = null;
                    i5 = 3;
                    i6 = 0;
                    o6 = null;
                    l1 = l3;
                    oA1 = api.android.view.MotionEvent.obtain(l1, l3, i5, Float.intBitsToFloat(i6), Float.intBitsToFloat(i7), i8);
                    ((api.androidx.recyclerview.widget.RecyclerView) self).onTouchEvent(oA1);
                    arg1 = 1;
                    ((api.androidx.recyclerview.widget.RecyclerView) self).mLayoutSuppressed = arg1;
                    ((api.androidx.recyclerview.widget.RecyclerView) self).mIgnoreMotionEventTillDown = arg1;
                    ((api.androidx.recyclerview.widget.RecyclerView) self).stopScroll();
                case 8:
                    return;
            }
        }
    }

    /** swapAdapter(Landroidx/recyclerview/widget/RecyclerView$Adapter;Z)V */
    public static void swapAdapter(Object self, Object arg1, int arg2) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        ((api.androidx.recyclerview.widget.RecyclerView) self).setLayoutFrozen(i0);
        i0 = 1;
        ((api.androidx.recyclerview.widget.RecyclerView) self).setAdapterInternal(arg1, i0, arg2);
        ((api.androidx.recyclerview.widget.RecyclerView) self).processDataSetCompletelyChanged(i0);
        ((api.androidx.recyclerview.widget.RecyclerView) self).requestLayout();
        return;
    }

    /** viewRangeUpdate(IILjava/lang/Object;)V */
    public static void viewRangeUpdate(Object self, int arg1, int arg2, Object arg3) throws Throwable {
        Object o0 = null, o2 = null, o3 = null, o4 = null;
        int i0 = 0, i1 = 0, i2 = 0, i4 = 0, i5 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.recyclerview.widget.RecyclerView) self).mChildHelper;
                    i0 = ((api.androidx.recyclerview.widget.ChildHelper) o0).getUnfilteredChildCount();
                    i1 = arg1 + arg2;
                    i2 = 0;
                    o2 = null;
                case 1:
                    if (i2 >= i0) { block = 9; continue; }
                case 2:
                    o3 = ((api.androidx.recyclerview.widget.RecyclerView) self).mChildHelper;
                    o3 = ((api.androidx.recyclerview.widget.ChildHelper) o3).getUnfilteredChildAt(i2);
                    o4 = api.androidx.recyclerview.widget.RecyclerView.getChildViewHolderInt(o3);
                    if (o4 == null) { block = 8; continue; }
                case 3:
                    i5 = ((api.androidx.recyclerview.widget.RecyclerView$ViewHolder) o4).shouldIgnore();
                    if (i5 == 0) { block = 5; continue; }
                case 4:
                    block = 8; continue;
                case 5:
                    i5 = ((api.androidx.recyclerview.widget.RecyclerView$ViewHolder) o4).mPosition;
                    if (i5 < arg1) { block = 8; continue; }
                case 6:
                    if (i5 >= i1) { block = 8; continue; }
                case 7:
                    i5 = 2;
                    ((api.androidx.recyclerview.widget.RecyclerView$ViewHolder) o4).addFlags(i5);
                    ((api.androidx.recyclerview.widget.RecyclerView$ViewHolder) o4).addChangePayload(arg3);
                    o3 = ((api.android.view.View) o3).getLayoutParams();
                    o3 = bridge.Runtime.cast(o3, api.androidx.recyclerview.widget.RecyclerView$LayoutParams.class);
                    i4 = 1;
                    ((api.androidx.recyclerview.widget.RecyclerView$LayoutParams) o3).mInsetsDirty = i4;
                case 8:
                    i2 = i2 + 1;
                    block = 1; continue;
                case 9:
                    arg3 = ((api.androidx.recyclerview.widget.RecyclerView) self).mRecycler;
                    ((api.androidx.recyclerview.widget.RecyclerView$Recycler) arg3).viewRangeUpdate(arg1, arg2);
                    return;
            }
        }
    }
}
