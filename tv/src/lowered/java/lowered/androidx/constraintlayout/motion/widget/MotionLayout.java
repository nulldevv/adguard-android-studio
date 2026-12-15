package lowered.androidx.constraintlayout.motion.widget;

/** MotionLayout.java (androidx.constraintlayout.motion.widget.MotionLayout) */
public final class MotionLayout {
    public static final boolean DEBUG = false;
    public static final int DEBUG_SHOW_NONE = 0;
    public static final int DEBUG_SHOW_PATH = 2;
    public static final int DEBUG_SHOW_PROGRESS = 1;
    public static final float EPSILON = 0x1.4f8b580000000p-17f;
    public static boolean IS_IN_EDIT_MODE;
    public static final int MAX_KEY_FRAMES = 50;
    public static final String TAG = "MotionLayout";
    public static final int TOUCH_UP_COMPLETE = 0;
    public static final int TOUCH_UP_COMPLETE_TO_END = 2;
    public static final int TOUCH_UP_COMPLETE_TO_START = 1;
    public static final int TOUCH_UP_DECELERATE = 4;
    public static final int TOUCH_UP_DECELERATE_AND_COMPLETE = 5;
    public static final int TOUCH_UP_NEVER_TO_END = 7;
    public static final int TOUCH_UP_NEVER_TO_START = 6;
    public static final int TOUCH_UP_STOP = 3;
    public static final int VELOCITY_LAYOUT = 1;
    public static final int VELOCITY_POST_LAYOUT = 0;
    public static final int VELOCITY_STATIC_LAYOUT = 3;
    public static final int VELOCITY_STATIC_POST_LAYOUT = 2;
    public boolean firstDown;
    public float lastPos;
    public float lastY;
    public long mAnimationStartTime;
    public int mBeginState;
    /** Landroid/graphics/RectF; */
    public Object mBoundsCheck;
    public int mCurrentState;
    public int mDebugPath;
    /** Landroidx/constraintlayout/motion/widget/MotionLayout$DecelerateInterpolator; */
    public Object mDecelerateLogic;
    /** Ljava/util/ArrayList; */
    public Object mDecoratorsHelpers;
    public boolean mDelayedApply;
    /** Landroidx/constraintlayout/motion/widget/DesignTool; */
    public Object mDesignTool;
    /** Landroidx/constraintlayout/motion/widget/MotionLayout$DevModeDraw; */
    public Object mDevModeDraw;
    public int mEndState;
    public int mEndWrapHeight;
    public int mEndWrapWidth;
    /** Ljava/util/HashMap; */
    public Object mFrameArrayList;
    public int mFrames;
    public int mHeightMeasureMode;
    public boolean mInLayout;
    public boolean mInRotation;
    public boolean mInTransition;
    public boolean mIndirectTransition;
    public boolean mInteractionEnabled;
    /** Landroid/view/animation/Interpolator; */
    public Object mInterpolator;
    /** Landroid/graphics/Matrix; */
    public Object mInverseMatrix;
    public boolean mIsAnimating;
    public boolean mKeepAnimating;
    /** Landroidx/constraintlayout/core/motion/utils/KeyCache; */
    public Object mKeyCache;
    public long mLastDrawTime;
    public float mLastFps;
    public int mLastHeightMeasureSpec;
    public int mLastLayoutHeight;
    public int mLastLayoutWidth;
    public float mLastVelocity;
    public int mLastWidthMeasureSpec;
    public float mListenerPosition;
    public int mListenerState;
    public boolean mMeasureDuringTransition;
    /** Landroidx/constraintlayout/motion/widget/MotionLayout$Model; */
    public Object mModel;
    public boolean mNeedsFireTransitionCompleted;
    public int mOldHeight;
    public int mOldWidth;
    /** Ljava/lang/Runnable; */
    public Object mOnComplete;
    /** Ljava/util/ArrayList; */
    public Object mOnHideHelpers;
    /** Ljava/util/ArrayList; */
    public Object mOnShowHelpers;
    public float mPostInterpolationPosition;
    /** Ljava/util/HashMap; */
    public Object mPreRotate;
    public int mPreRotateHeight;
    public int mPreRotateWidth;
    public int mPreviouseRotation;
    /** Landroid/view/animation/Interpolator; */
    public Object mProgressInterpolator;
    /** Landroid/view/View; */
    public Object mRegionView;
    public int mRotatMode;
    /** Landroidx/constraintlayout/motion/widget/MotionScene; */
    public Object mScene;
    /** [I */
    public int[] mScheduledTransitionTo;
    public int mScheduledTransitions;
    public float mScrollTargetDT;
    public float mScrollTargetDX;
    public float mScrollTargetDY;
    public long mScrollTargetTime;
    public int mStartWrapHeight;
    public int mStartWrapWidth;
    /** Landroidx/constraintlayout/motion/widget/MotionLayout$StateCache; */
    public Object mStateCache;
    /** Landroidx/constraintlayout/motion/utils/StopLogic; */
    public Object mStopLogic;
    /** Landroid/graphics/Rect; */
    public Object mTempRect;
    public boolean mTemporalInterpolator;
    /** Ljava/util/ArrayList; */
    public Object mTransitionCompleted;
    public float mTransitionDuration;
    public float mTransitionGoalPosition;
    public boolean mTransitionInstantly;
    public float mTransitionLastPosition;
    public long mTransitionLastTime;
    /** Landroidx/constraintlayout/motion/widget/MotionLayout$TransitionListener; */
    public Object mTransitionListener;
    /** Ljava/util/concurrent/CopyOnWriteArrayList; */
    public Object mTransitionListeners;
    public float mTransitionPosition;
    /** Landroidx/constraintlayout/motion/widget/MotionLayout$TransitionState; */
    public Object mTransitionState;
    public boolean mUndergoingMotion;
    public int mWidthMeasureMode;

    /** <init>(Landroid/content/Context;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o3 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, iA1 = 0;
        long l2 = 0L, l3 = 0L;
        ((api.androidx.constraintlayout.widget.ConstraintLayout) self).$init(arg1);
        iA1 = 0;
        arg1 = null;
        ((api.androidx.constraintlayout.motion.widget.MotionLayout) self).mProgressInterpolator = arg1;
        i0 = 0;
        o0 = null;
        ((api.androidx.constraintlayout.motion.widget.MotionLayout) self).mLastVelocity = Float.intBitsToFloat(i0);
        i1 = -1;
        ((api.androidx.constraintlayout.motion.widget.MotionLayout) self).mBeginState = i1;
        ((api.androidx.constraintlayout.motion.widget.MotionLayout) self).mCurrentState = i1;
        ((api.androidx.constraintlayout.motion.widget.MotionLayout) self).mEndState = i1;
        i1 = 0;
        o1 = null;
        ((api.androidx.constraintlayout.motion.widget.MotionLayout) self).mLastWidthMeasureSpec = i1;
        ((api.androidx.constraintlayout.motion.widget.MotionLayout) self).mLastHeightMeasureSpec = i1;
        i2 = 1;
        ((api.androidx.constraintlayout.motion.widget.MotionLayout) self).mInteractionEnabled = i2;
        o3 = api.java.util.HashMap.$allocate();
        ((api.java.util.HashMap) o3).$init();
        ((api.androidx.constraintlayout.motion.widget.MotionLayout) self).mFrameArrayList = o3;
        l3 = 0L;
        ((api.androidx.constraintlayout.motion.widget.MotionLayout) self).mAnimationStartTime = l3;
        i3 = 0x3f800000;
        ((api.androidx.constraintlayout.motion.widget.MotionLayout) self).mTransitionDuration = Float.intBitsToFloat(i3);
        ((api.androidx.constraintlayout.motion.widget.MotionLayout) self).mTransitionPosition = Float.intBitsToFloat(i0);
        ((api.androidx.constraintlayout.motion.widget.MotionLayout) self).mTransitionLastPosition = Float.intBitsToFloat(i0);
        ((api.androidx.constraintlayout.motion.widget.MotionLayout) self).mTransitionGoalPosition = Float.intBitsToFloat(i0);
        ((api.androidx.constraintlayout.motion.widget.MotionLayout) self).mInTransition = i1;
        ((api.androidx.constraintlayout.motion.widget.MotionLayout) self).mIndirectTransition = i1;
        ((api.androidx.constraintlayout.motion.widget.MotionLayout) self).mDebugPath = i1;
        ((api.androidx.constraintlayout.motion.widget.MotionLayout) self).mTemporalInterpolator = i1;
        o3 = api.androidx.constraintlayout.motion.utils.StopLogic.$allocate();
        ((api.androidx.constraintlayout.motion.utils.StopLogic) o3).$init();
        ((api.androidx.constraintlayout.motion.widget.MotionLayout) self).mStopLogic = o3;
        o3 = api.androidx.constraintlayout.motion.widget.MotionLayout$DecelerateInterpolator.$allocate();
        ((api.androidx.constraintlayout.motion.widget.MotionLayout$DecelerateInterpolator) o3).$init(self);
        ((api.androidx.constraintlayout.motion.widget.MotionLayout) self).mDecelerateLogic = o3;
        ((api.androidx.constraintlayout.motion.widget.MotionLayout) self).firstDown = i2;
        ((api.androidx.constraintlayout.motion.widget.MotionLayout) self).mUndergoingMotion = i1;
        ((api.androidx.constraintlayout.motion.widget.MotionLayout) self).mKeepAnimating = i1;
        ((api.androidx.constraintlayout.motion.widget.MotionLayout) self).mOnShowHelpers = arg1;
        ((api.androidx.constraintlayout.motion.widget.MotionLayout) self).mOnHideHelpers = arg1;
        ((api.androidx.constraintlayout.motion.widget.MotionLayout) self).mDecoratorsHelpers = arg1;
        ((api.androidx.constraintlayout.motion.widget.MotionLayout) self).mTransitionListeners = arg1;
        ((api.androidx.constraintlayout.motion.widget.MotionLayout) self).mFrames = i1;
        l2 = -1L;
        ((api.androidx.constraintlayout.motion.widget.MotionLayout) self).mLastDrawTime = l2;
        ((api.androidx.constraintlayout.motion.widget.MotionLayout) self).mLastFps = Float.intBitsToFloat(i0);
        ((api.androidx.constraintlayout.motion.widget.MotionLayout) self).mListenerState = i1;
        ((api.androidx.constraintlayout.motion.widget.MotionLayout) self).mListenerPosition = Float.intBitsToFloat(i0);
        ((api.androidx.constraintlayout.motion.widget.MotionLayout) self).mIsAnimating = i1;
        ((api.androidx.constraintlayout.motion.widget.MotionLayout) self).mMeasureDuringTransition = i1;
        o0 = api.androidx.constraintlayout.core.motion.utils.KeyCache.$allocate();
        ((api.androidx.constraintlayout.core.motion.utils.KeyCache) o0).$init();
        ((api.androidx.constraintlayout.motion.widget.MotionLayout) self).mKeyCache = o0;
        ((api.androidx.constraintlayout.motion.widget.MotionLayout) self).mInLayout = i1;
        ((api.androidx.constraintlayout.motion.widget.MotionLayout) self).mOnComplete = arg1;
        ((api.androidx.constraintlayout.motion.widget.MotionLayout) self).mScheduledTransitionTo = arg1;
        ((api.androidx.constraintlayout.motion.widget.MotionLayout) self).mScheduledTransitions = i1;
        ((api.androidx.constraintlayout.motion.widget.MotionLayout) self).mInRotation = i1;
        ((api.androidx.constraintlayout.motion.widget.MotionLayout) self).mRotatMode = i1;
        o0 = api.java.util.HashMap.$allocate();
        ((api.java.util.HashMap) o0).$init();
        ((api.androidx.constraintlayout.motion.widget.MotionLayout) self).mPreRotate = o0;
        o0 = api.android.graphics.Rect.$allocate();
        ((api.android.graphics.Rect) o0).$init();
        ((api.androidx.constraintlayout.motion.widget.MotionLayout) self).mTempRect = o0;
        ((api.androidx.constraintlayout.motion.widget.MotionLayout) self).mDelayedApply = i1;
        o0 = api.androidx.constraintlayout.motion.widget.MotionLayout$TransitionState.UNDEFINED;
        ((api.androidx.constraintlayout.motion.widget.MotionLayout) self).mTransitionState = o0;
        o0 = api.androidx.constraintlayout.motion.widget.MotionLayout$Model.$allocate();
        ((api.androidx.constraintlayout.motion.widget.MotionLayout$Model) o0).$init(self);
        ((api.androidx.constraintlayout.motion.widget.MotionLayout) self).mModel = o0;
        ((api.androidx.constraintlayout.motion.widget.MotionLayout) self).mNeedsFireTransitionCompleted = i1;
        o0 = api.android.graphics.RectF.$allocate();
        ((api.android.graphics.RectF) o0).$init();
        ((api.androidx.constraintlayout.motion.widget.MotionLayout) self).mBoundsCheck = o0;
        ((api.androidx.constraintlayout.motion.widget.MotionLayout) self).mRegionView = arg1;
        ((api.androidx.constraintlayout.motion.widget.MotionLayout) self).mInverseMatrix = arg1;
        o0 = api.java.util.ArrayList.$allocate();
        ((api.java.util.ArrayList) o0).$init();
        ((api.androidx.constraintlayout.motion.widget.MotionLayout) self).mTransitionCompleted = o0;
        ((api.androidx.constraintlayout.motion.widget.MotionLayout) self).init(arg1);
        return;
    }

    /** <init>(Landroid/content/Context;Landroid/util/AttributeSet;)V */
    public static void initialize$2(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o3 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, iA1 = 0;
        long l2 = 0L, l3 = 0L;
        ((api.androidx.constraintlayout.widget.ConstraintLayout) self).$init(arg1, arg2);
        iA1 = 0;
        arg1 = null;
        ((api.androidx.constraintlayout.motion.widget.MotionLayout) self).mProgressInterpolator = arg1;
        i0 = 0;
        o0 = null;
        ((api.androidx.constraintlayout.motion.widget.MotionLayout) self).mLastVelocity = Float.intBitsToFloat(i0);
        i1 = -1;
        ((api.androidx.constraintlayout.motion.widget.MotionLayout) self).mBeginState = i1;
        ((api.androidx.constraintlayout.motion.widget.MotionLayout) self).mCurrentState = i1;
        ((api.androidx.constraintlayout.motion.widget.MotionLayout) self).mEndState = i1;
        i1 = 0;
        o1 = null;
        ((api.androidx.constraintlayout.motion.widget.MotionLayout) self).mLastWidthMeasureSpec = i1;
        ((api.androidx.constraintlayout.motion.widget.MotionLayout) self).mLastHeightMeasureSpec = i1;
        i2 = 1;
        ((api.androidx.constraintlayout.motion.widget.MotionLayout) self).mInteractionEnabled = i2;
        o3 = api.java.util.HashMap.$allocate();
        ((api.java.util.HashMap) o3).$init();
        ((api.androidx.constraintlayout.motion.widget.MotionLayout) self).mFrameArrayList = o3;
        l3 = 0L;
        ((api.androidx.constraintlayout.motion.widget.MotionLayout) self).mAnimationStartTime = l3;
        i3 = 0x3f800000;
        ((api.androidx.constraintlayout.motion.widget.MotionLayout) self).mTransitionDuration = Float.intBitsToFloat(i3);
        ((api.androidx.constraintlayout.motion.widget.MotionLayout) self).mTransitionPosition = Float.intBitsToFloat(i0);
        ((api.androidx.constraintlayout.motion.widget.MotionLayout) self).mTransitionLastPosition = Float.intBitsToFloat(i0);
        ((api.androidx.constraintlayout.motion.widget.MotionLayout) self).mTransitionGoalPosition = Float.intBitsToFloat(i0);
        ((api.androidx.constraintlayout.motion.widget.MotionLayout) self).mInTransition = i1;
        ((api.androidx.constraintlayout.motion.widget.MotionLayout) self).mIndirectTransition = i1;
        ((api.androidx.constraintlayout.motion.widget.MotionLayout) self).mDebugPath = i1;
        ((api.androidx.constraintlayout.motion.widget.MotionLayout) self).mTemporalInterpolator = i1;
        o3 = api.androidx.constraintlayout.motion.utils.StopLogic.$allocate();
        ((api.androidx.constraintlayout.motion.utils.StopLogic) o3).$init();
        ((api.androidx.constraintlayout.motion.widget.MotionLayout) self).mStopLogic = o3;
        o3 = api.androidx.constraintlayout.motion.widget.MotionLayout$DecelerateInterpolator.$allocate();
        ((api.androidx.constraintlayout.motion.widget.MotionLayout$DecelerateInterpolator) o3).$init(self);
        ((api.androidx.constraintlayout.motion.widget.MotionLayout) self).mDecelerateLogic = o3;
        ((api.androidx.constraintlayout.motion.widget.MotionLayout) self).firstDown = i2;
        ((api.androidx.constraintlayout.motion.widget.MotionLayout) self).mUndergoingMotion = i1;
        ((api.androidx.constraintlayout.motion.widget.MotionLayout) self).mKeepAnimating = i1;
        ((api.androidx.constraintlayout.motion.widget.MotionLayout) self).mOnShowHelpers = arg1;
        ((api.androidx.constraintlayout.motion.widget.MotionLayout) self).mOnHideHelpers = arg1;
        ((api.androidx.constraintlayout.motion.widget.MotionLayout) self).mDecoratorsHelpers = arg1;
        ((api.androidx.constraintlayout.motion.widget.MotionLayout) self).mTransitionListeners = arg1;
        ((api.androidx.constraintlayout.motion.widget.MotionLayout) self).mFrames = i1;
        l2 = -1L;
        ((api.androidx.constraintlayout.motion.widget.MotionLayout) self).mLastDrawTime = l2;
        ((api.androidx.constraintlayout.motion.widget.MotionLayout) self).mLastFps = Float.intBitsToFloat(i0);
        ((api.androidx.constraintlayout.motion.widget.MotionLayout) self).mListenerState = i1;
        ((api.androidx.constraintlayout.motion.widget.MotionLayout) self).mListenerPosition = Float.intBitsToFloat(i0);
        ((api.androidx.constraintlayout.motion.widget.MotionLayout) self).mIsAnimating = i1;
        ((api.androidx.constraintlayout.motion.widget.MotionLayout) self).mMeasureDuringTransition = i1;
        o0 = api.androidx.constraintlayout.core.motion.utils.KeyCache.$allocate();
        ((api.androidx.constraintlayout.core.motion.utils.KeyCache) o0).$init();
        ((api.androidx.constraintlayout.motion.widget.MotionLayout) self).mKeyCache = o0;
        ((api.androidx.constraintlayout.motion.widget.MotionLayout) self).mInLayout = i1;
        ((api.androidx.constraintlayout.motion.widget.MotionLayout) self).mOnComplete = arg1;
        ((api.androidx.constraintlayout.motion.widget.MotionLayout) self).mScheduledTransitionTo = arg1;
        ((api.androidx.constraintlayout.motion.widget.MotionLayout) self).mScheduledTransitions = i1;
        ((api.androidx.constraintlayout.motion.widget.MotionLayout) self).mInRotation = i1;
        ((api.androidx.constraintlayout.motion.widget.MotionLayout) self).mRotatMode = i1;
        o0 = api.java.util.HashMap.$allocate();
        ((api.java.util.HashMap) o0).$init();
        ((api.androidx.constraintlayout.motion.widget.MotionLayout) self).mPreRotate = o0;
        o0 = api.android.graphics.Rect.$allocate();
        ((api.android.graphics.Rect) o0).$init();
        ((api.androidx.constraintlayout.motion.widget.MotionLayout) self).mTempRect = o0;
        ((api.androidx.constraintlayout.motion.widget.MotionLayout) self).mDelayedApply = i1;
        o0 = api.androidx.constraintlayout.motion.widget.MotionLayout$TransitionState.UNDEFINED;
        ((api.androidx.constraintlayout.motion.widget.MotionLayout) self).mTransitionState = o0;
        o0 = api.androidx.constraintlayout.motion.widget.MotionLayout$Model.$allocate();
        ((api.androidx.constraintlayout.motion.widget.MotionLayout$Model) o0).$init(self);
        ((api.androidx.constraintlayout.motion.widget.MotionLayout) self).mModel = o0;
        ((api.androidx.constraintlayout.motion.widget.MotionLayout) self).mNeedsFireTransitionCompleted = i1;
        o0 = api.android.graphics.RectF.$allocate();
        ((api.android.graphics.RectF) o0).$init();
        ((api.androidx.constraintlayout.motion.widget.MotionLayout) self).mBoundsCheck = o0;
        ((api.androidx.constraintlayout.motion.widget.MotionLayout) self).mRegionView = arg1;
        ((api.androidx.constraintlayout.motion.widget.MotionLayout) self).mInverseMatrix = arg1;
        arg1 = api.java.util.ArrayList.$allocate();
        ((api.java.util.ArrayList) arg1).$init();
        ((api.androidx.constraintlayout.motion.widget.MotionLayout) self).mTransitionCompleted = arg1;
        ((api.androidx.constraintlayout.motion.widget.MotionLayout) self).init(arg2);
        return;
    }

    /** <init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V */
    public static void initialize$3(Object self, Object arg1, Object arg2, int arg3) throws Throwable {
        Object o0 = null, o2 = null, oA3 = null;
        int i0 = 0, i1 = 0, i2 = 0, iA1 = 0;
        long l1 = 0L, l2 = 0L;
        ((api.androidx.constraintlayout.widget.ConstraintLayout) self).$init(arg1, arg2, arg3);
        iA1 = 0;
        arg1 = null;
        ((api.androidx.constraintlayout.motion.widget.MotionLayout) self).mProgressInterpolator = arg1;
        arg3 = 0;
        oA3 = null;
        ((api.androidx.constraintlayout.motion.widget.MotionLayout) self).mLastVelocity = Float.intBitsToFloat(arg3);
        i0 = -1;
        ((api.androidx.constraintlayout.motion.widget.MotionLayout) self).mBeginState = i0;
        ((api.androidx.constraintlayout.motion.widget.MotionLayout) self).mCurrentState = i0;
        ((api.androidx.constraintlayout.motion.widget.MotionLayout) self).mEndState = i0;
        i0 = 0;
        o0 = null;
        ((api.androidx.constraintlayout.motion.widget.MotionLayout) self).mLastWidthMeasureSpec = i0;
        ((api.androidx.constraintlayout.motion.widget.MotionLayout) self).mLastHeightMeasureSpec = i0;
        i1 = 1;
        ((api.androidx.constraintlayout.motion.widget.MotionLayout) self).mInteractionEnabled = i1;
        o2 = api.java.util.HashMap.$allocate();
        ((api.java.util.HashMap) o2).$init();
        ((api.androidx.constraintlayout.motion.widget.MotionLayout) self).mFrameArrayList = o2;
        l2 = 0L;
        ((api.androidx.constraintlayout.motion.widget.MotionLayout) self).mAnimationStartTime = l2;
        i2 = 0x3f800000;
        ((api.androidx.constraintlayout.motion.widget.MotionLayout) self).mTransitionDuration = Float.intBitsToFloat(i2);
        ((api.androidx.constraintlayout.motion.widget.MotionLayout) self).mTransitionPosition = Float.intBitsToFloat(arg3);
        ((api.androidx.constraintlayout.motion.widget.MotionLayout) self).mTransitionLastPosition = Float.intBitsToFloat(arg3);
        ((api.androidx.constraintlayout.motion.widget.MotionLayout) self).mTransitionGoalPosition = Float.intBitsToFloat(arg3);
        ((api.androidx.constraintlayout.motion.widget.MotionLayout) self).mInTransition = i0;
        ((api.androidx.constraintlayout.motion.widget.MotionLayout) self).mIndirectTransition = i0;
        ((api.androidx.constraintlayout.motion.widget.MotionLayout) self).mDebugPath = i0;
        ((api.androidx.constraintlayout.motion.widget.MotionLayout) self).mTemporalInterpolator = i0;
        o2 = api.androidx.constraintlayout.motion.utils.StopLogic.$allocate();
        ((api.androidx.constraintlayout.motion.utils.StopLogic) o2).$init();
        ((api.androidx.constraintlayout.motion.widget.MotionLayout) self).mStopLogic = o2;
        o2 = api.androidx.constraintlayout.motion.widget.MotionLayout$DecelerateInterpolator.$allocate();
        ((api.androidx.constraintlayout.motion.widget.MotionLayout$DecelerateInterpolator) o2).$init(self);
        ((api.androidx.constraintlayout.motion.widget.MotionLayout) self).mDecelerateLogic = o2;
        ((api.androidx.constraintlayout.motion.widget.MotionLayout) self).firstDown = i1;
        ((api.androidx.constraintlayout.motion.widget.MotionLayout) self).mUndergoingMotion = i0;
        ((api.androidx.constraintlayout.motion.widget.MotionLayout) self).mKeepAnimating = i0;
        ((api.androidx.constraintlayout.motion.widget.MotionLayout) self).mOnShowHelpers = arg1;
        ((api.androidx.constraintlayout.motion.widget.MotionLayout) self).mOnHideHelpers = arg1;
        ((api.androidx.constraintlayout.motion.widget.MotionLayout) self).mDecoratorsHelpers = arg1;
        ((api.androidx.constraintlayout.motion.widget.MotionLayout) self).mTransitionListeners = arg1;
        ((api.androidx.constraintlayout.motion.widget.MotionLayout) self).mFrames = i0;
        l1 = -1L;
        ((api.androidx.constraintlayout.motion.widget.MotionLayout) self).mLastDrawTime = l1;
        ((api.androidx.constraintlayout.motion.widget.MotionLayout) self).mLastFps = Float.intBitsToFloat(arg3);
        ((api.androidx.constraintlayout.motion.widget.MotionLayout) self).mListenerState = i0;
        ((api.androidx.constraintlayout.motion.widget.MotionLayout) self).mListenerPosition = Float.intBitsToFloat(arg3);
        ((api.androidx.constraintlayout.motion.widget.MotionLayout) self).mIsAnimating = i0;
        ((api.androidx.constraintlayout.motion.widget.MotionLayout) self).mMeasureDuringTransition = i0;
        oA3 = api.androidx.constraintlayout.core.motion.utils.KeyCache.$allocate();
        ((api.androidx.constraintlayout.core.motion.utils.KeyCache) oA3).$init();
        ((api.androidx.constraintlayout.motion.widget.MotionLayout) self).mKeyCache = oA3;
        ((api.androidx.constraintlayout.motion.widget.MotionLayout) self).mInLayout = i0;
        ((api.androidx.constraintlayout.motion.widget.MotionLayout) self).mOnComplete = arg1;
        ((api.androidx.constraintlayout.motion.widget.MotionLayout) self).mScheduledTransitionTo = arg1;
        ((api.androidx.constraintlayout.motion.widget.MotionLayout) self).mScheduledTransitions = i0;
        ((api.androidx.constraintlayout.motion.widget.MotionLayout) self).mInRotation = i0;
        ((api.androidx.constraintlayout.motion.widget.MotionLayout) self).mRotatMode = i0;
        oA3 = api.java.util.HashMap.$allocate();
        ((api.java.util.HashMap) oA3).$init();
        ((api.androidx.constraintlayout.motion.widget.MotionLayout) self).mPreRotate = oA3;
        oA3 = api.android.graphics.Rect.$allocate();
        ((api.android.graphics.Rect) oA3).$init();
        ((api.androidx.constraintlayout.motion.widget.MotionLayout) self).mTempRect = oA3;
        ((api.androidx.constraintlayout.motion.widget.MotionLayout) self).mDelayedApply = i0;
        oA3 = api.androidx.constraintlayout.motion.widget.MotionLayout$TransitionState.UNDEFINED;
        ((api.androidx.constraintlayout.motion.widget.MotionLayout) self).mTransitionState = oA3;
        oA3 = api.androidx.constraintlayout.motion.widget.MotionLayout$Model.$allocate();
        ((api.androidx.constraintlayout.motion.widget.MotionLayout$Model) oA3).$init(self);
        ((api.androidx.constraintlayout.motion.widget.MotionLayout) self).mModel = oA3;
        ((api.androidx.constraintlayout.motion.widget.MotionLayout) self).mNeedsFireTransitionCompleted = i0;
        oA3 = api.android.graphics.RectF.$allocate();
        ((api.android.graphics.RectF) oA3).$init();
        ((api.androidx.constraintlayout.motion.widget.MotionLayout) self).mBoundsCheck = oA3;
        ((api.androidx.constraintlayout.motion.widget.MotionLayout) self).mRegionView = arg1;
        ((api.androidx.constraintlayout.motion.widget.MotionLayout) self).mInverseMatrix = arg1;
        arg1 = api.java.util.ArrayList.$allocate();
        ((api.java.util.ArrayList) arg1).$init();
        ((api.androidx.constraintlayout.motion.widget.MotionLayout) self).mTransitionCompleted = arg1;
        ((api.androidx.constraintlayout.motion.widget.MotionLayout) self).init(arg2);
        return;
    }

    /** access$000(Landroidx/constraintlayout/motion/widget/MotionLayout;)Landroidx/constraintlayout/motion/widget/MotionLayout$StateCache; */
    public static Object access$000(Object arg1) throws Throwable {
        arg1 = ((api.androidx.constraintlayout.motion.widget.MotionLayout) arg1).mStateCache;
        return arg1;
    }

    /** access$100(Landroidx/constraintlayout/motion/widget/MotionLayout;)I */
    public static int access$100(Object arg1) throws Throwable {
        int iA0 = 0;
        iA0 = ((api.androidx.constraintlayout.motion.widget.MotionLayout) arg1).mEndState;
        return iA0;
    }

    /** access$1000(Landroidx/constraintlayout/motion/widget/MotionLayout;Landroidx/constraintlayout/core/widgets/ConstraintWidgetContainer;III)V */
    public static void access$1000(Object arg1, Object arg2, int arg3, int arg4, int arg5) throws Throwable {
        ((api.androidx.constraintlayout.widget.ConstraintLayout) arg1).resolveSystem(arg2, arg3, arg4, arg5);
        return;
    }

    /** access$1100(Landroidx/constraintlayout/motion/widget/MotionLayout;ZLandroid/view/View;Landroidx/constraintlayout/core/widgets/ConstraintWidget;Landroidx/constraintlayout/widget/ConstraintLayout$LayoutParams;Landroid/util/SparseArray;)V */
    public static void access$1100(Object arg1, int arg2, Object arg3, Object arg4, Object arg5, Object arg6) throws Throwable {
        ((api.androidx.constraintlayout.widget.ConstraintLayout) arg1).applyConstraintsFromLayoutParams(arg2, arg3, arg4, arg5, arg6);
        return;
    }

    /** access$1200(Landroidx/constraintlayout/motion/widget/MotionLayout;)I */
    public static int access$1200(Object arg1) throws Throwable {
        int iA0 = 0;
        iA0 = ((api.androidx.constraintlayout.motion.widget.MotionLayout) arg1).mLastWidthMeasureSpec;
        return iA0;
    }

    /** access$1300(Landroidx/constraintlayout/motion/widget/MotionLayout;)I */
    public static int access$1300(Object arg1) throws Throwable {
        int iA0 = 0;
        iA0 = ((api.androidx.constraintlayout.motion.widget.MotionLayout) arg1).mLastHeightMeasureSpec;
        return iA0;
    }

    /** access$1400(Landroidx/constraintlayout/motion/widget/MotionLayout;)V */
    public static void access$1400(Object arg1) throws Throwable {
        ((api.androidx.constraintlayout.motion.widget.MotionLayout) arg1).setupMotionViews();
        return;
    }

    /** access$1500(Landroidx/constraintlayout/motion/widget/MotionLayout;Landroidx/constraintlayout/core/widgets/ConstraintWidgetContainer;III)V */
    public static void access$1500(Object arg1, Object arg2, int arg3, int arg4, int arg5) throws Throwable {
        ((api.androidx.constraintlayout.widget.ConstraintLayout) arg1).resolveSystem(arg2, arg3, arg4, arg5);
        return;
    }

    /** access$1600(Landroidx/constraintlayout/motion/widget/MotionLayout;Landroidx/constraintlayout/core/widgets/ConstraintWidgetContainer;III)V */
    public static void access$1600(Object arg1, Object arg2, int arg3, int arg4, int arg5) throws Throwable {
        ((api.androidx.constraintlayout.widget.ConstraintLayout) arg1).resolveSystem(arg2, arg3, arg4, arg5);
        return;
    }

    /** access$1700(Landroidx/constraintlayout/motion/widget/MotionLayout;Landroidx/constraintlayout/core/widgets/ConstraintWidgetContainer;III)V */
    public static void access$1700(Object arg1, Object arg2, int arg3, int arg4, int arg5) throws Throwable {
        ((api.androidx.constraintlayout.widget.ConstraintLayout) arg1).resolveSystem(arg2, arg3, arg4, arg5);
        return;
    }

    /** access$1800(Landroidx/constraintlayout/motion/widget/MotionLayout;Landroidx/constraintlayout/core/widgets/ConstraintWidgetContainer;III)V */
    public static void access$1800(Object arg1, Object arg2, int arg3, int arg4, int arg5) throws Throwable {
        ((api.androidx.constraintlayout.widget.ConstraintLayout) arg1).resolveSystem(arg2, arg3, arg4, arg5);
        return;
    }

    /** access$1900(Landroidx/constraintlayout/motion/widget/MotionLayout;Landroidx/constraintlayout/core/widgets/ConstraintWidgetContainer;III)V */
    public static void access$1900(Object arg1, Object arg2, int arg3, int arg4, int arg5) throws Throwable {
        ((api.androidx.constraintlayout.widget.ConstraintLayout) arg1).resolveSystem(arg2, arg3, arg4, arg5);
        return;
    }

    /** access$200(Landroidx/constraintlayout/motion/widget/MotionLayout;)I */
    public static int access$200(Object arg1) throws Throwable {
        int iA0 = 0;
        iA0 = ((api.androidx.constraintlayout.motion.widget.MotionLayout) arg1).mBeginState;
        return iA0;
    }

    /** access$2000(Landroidx/constraintlayout/motion/widget/MotionLayout;Landroidx/constraintlayout/core/widgets/ConstraintWidgetContainer;III)V */
    public static void access$2000(Object arg1, Object arg2, int arg3, int arg4, int arg5) throws Throwable {
        ((api.androidx.constraintlayout.widget.ConstraintLayout) arg1).resolveSystem(arg2, arg3, arg4, arg5);
        return;
    }

    /** access$2100(Landroidx/constraintlayout/motion/widget/MotionLayout;Landroidx/constraintlayout/core/widgets/ConstraintWidgetContainer;III)V */
    public static void access$2100(Object arg1, Object arg2, int arg3, int arg4, int arg5) throws Throwable {
        ((api.androidx.constraintlayout.widget.ConstraintLayout) arg1).resolveSystem(arg2, arg3, arg4, arg5);
        return;
    }

    /** access$2200(Landroidx/constraintlayout/motion/widget/MotionLayout;Landroidx/constraintlayout/core/widgets/ConstraintWidgetContainer;III)V */
    public static void access$2200(Object arg1, Object arg2, int arg3, int arg4, int arg5) throws Throwable {
        ((api.androidx.constraintlayout.widget.ConstraintLayout) arg1).resolveSystem(arg2, arg3, arg4, arg5);
        return;
    }

    /** access$2300(Landroidx/constraintlayout/motion/widget/MotionLayout;IIIIZZ)V */
    public static void access$2300(Object arg1, int arg2, int arg3, int arg4, int arg5, int arg6, int arg7) throws Throwable {
        ((api.androidx.constraintlayout.widget.ConstraintLayout) arg1).resolveMeasuredDimension(arg2, arg3, arg4, arg5, arg6, arg7);
        return;
    }

    /** access$2400(Landroidx/constraintlayout/motion/widget/MotionLayout;Landroidx/constraintlayout/core/widgets/ConstraintWidget;)Landroid/graphics/Rect; */
    public static Object access$2400(Object arg1, Object arg2) throws Throwable {
        arg1 = ((api.androidx.constraintlayout.motion.widget.MotionLayout) arg1).toRect(arg2);
        return arg1;
    }

    /** access$2500(Landroidx/constraintlayout/motion/widget/MotionLayout;)I */
    public static int access$2500(Object arg1) throws Throwable {
        int iA0 = 0;
        iA0 = ((api.androidx.constraintlayout.motion.widget.MotionLayout) arg1).mPreRotateWidth;
        return iA0;
    }

    /** access$2600(Landroidx/constraintlayout/motion/widget/MotionLayout;)I */
    public static int access$2600(Object arg1) throws Throwable {
        int iA0 = 0;
        iA0 = ((api.androidx.constraintlayout.motion.widget.MotionLayout) arg1).mPreRotateHeight;
        return iA0;
    }

    /** access$300(Landroidx/constraintlayout/motion/widget/MotionLayout;)Z */
    public static int access$300(Object arg1) throws Throwable {
        int iA0 = 0;
        iA0 = ((api.androidx.constraintlayout.motion.widget.MotionLayout) arg1).mInRotation;
        return iA0;
    }

    /** access$302(Landroidx/constraintlayout/motion/widget/MotionLayout;Z)Z */
    public static int access$302(Object arg1, int arg2) throws Throwable {
        ((api.androidx.constraintlayout.motion.widget.MotionLayout) arg1).mInRotation = arg2;
        return arg2;
    }

    /** access$400(Landroidx/constraintlayout/motion/widget/MotionLayout;)Landroidx/constraintlayout/core/widgets/ConstraintWidgetContainer; */
    public static Object access$400(Object arg1) throws Throwable {
        arg1 = ((api.androidx.constraintlayout.widget.ConstraintLayout) arg1).mLayoutWidget;
        return arg1;
    }

    /** access$500(Landroidx/constraintlayout/motion/widget/MotionLayout;)Landroidx/constraintlayout/core/widgets/ConstraintWidgetContainer; */
    public static Object access$500(Object arg1) throws Throwable {
        arg1 = ((api.androidx.constraintlayout.widget.ConstraintLayout) arg1).mLayoutWidget;
        return arg1;
    }

    /** access$600(Landroidx/constraintlayout/motion/widget/MotionLayout;)Landroidx/constraintlayout/core/widgets/ConstraintWidgetContainer; */
    public static Object access$600(Object arg1) throws Throwable {
        arg1 = ((api.androidx.constraintlayout.widget.ConstraintLayout) arg1).mLayoutWidget;
        return arg1;
    }

    /** access$700(Landroidx/constraintlayout/motion/widget/MotionLayout;)Landroidx/constraintlayout/core/widgets/ConstraintWidgetContainer; */
    public static Object access$700(Object arg1) throws Throwable {
        arg1 = ((api.androidx.constraintlayout.widget.ConstraintLayout) arg1).mLayoutWidget;
        return arg1;
    }

    /** access$800(Landroidx/constraintlayout/motion/widget/MotionLayout;)Z */
    public static int access$800(Object arg1) throws Throwable {
        int iA0 = 0;
        iA0 = ((api.androidx.constraintlayout.widget.ConstraintLayout) arg1).isRtl();
        return iA0;
    }

    /** access$900(Landroidx/constraintlayout/motion/widget/MotionLayout;)Z */
    public static int access$900(Object arg1) throws Throwable {
        int iA0 = 0;
        iA0 = ((api.androidx.constraintlayout.widget.ConstraintLayout) arg1).isRtl();
        return iA0;
    }

    /** callTransformedTouchEvent(Landroid/view/View;Landroid/view/MotionEvent;FF)Z */
    public static int callTransformedTouchEvent(Object self, Object arg1, Object arg2, float arg3, float arg4) throws Throwable {
        int bits3 = Float.floatToRawIntBits(arg3);
        int bits4 = Float.floatToRawIntBits(arg4);
        Object o0 = null, oA3 = null;
        int i1 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.android.view.View) arg1).getMatrix();
                    i1 = ((api.android.graphics.Matrix) o0).isIdentity();
                    if (i1 == 0) { block = 2; continue; }
                case 1:
                    ((api.android.view.MotionEvent) arg2).offsetLocation(Float.intBitsToFloat(bits3), Float.intBitsToFloat(bits4));
                    iA1 = ((api.android.view.View) arg1).onTouchEvent(arg2);
                    bits3 = Float.floatToRawIntBits(-Float.intBitsToFloat(bits3));
                    bits4 = Float.floatToRawIntBits(-Float.intBitsToFloat(bits4));
                    ((api.android.view.MotionEvent) arg2).offsetLocation(Float.intBitsToFloat(bits3), Float.intBitsToFloat(bits4));
                    return iA1;
                case 2:
                    arg2 = api.android.view.MotionEvent.obtain(arg2);
                    ((api.android.view.MotionEvent) arg2).offsetLocation(Float.intBitsToFloat(bits3), Float.intBitsToFloat(bits4));
                    oA3 = ((api.androidx.constraintlayout.motion.widget.MotionLayout) self).mInverseMatrix;
                    if (oA3 != null) { block = 4; continue; }
                case 3:
                    oA3 = api.android.graphics.Matrix.$allocate();
                    ((api.android.graphics.Matrix) oA3).$init();
                    ((api.androidx.constraintlayout.motion.widget.MotionLayout) self).mInverseMatrix = oA3;
                case 4:
                    oA3 = ((api.androidx.constraintlayout.motion.widget.MotionLayout) self).mInverseMatrix;
                    ((api.android.graphics.Matrix) o0).invert(oA3);
                    oA3 = ((api.androidx.constraintlayout.motion.widget.MotionLayout) self).mInverseMatrix;
                    ((api.android.view.MotionEvent) arg2).transform(oA3);
                    iA1 = ((api.android.view.View) arg1).onTouchEvent(arg2);
                    ((api.android.view.MotionEvent) arg2).recycle();
                    return iA1;
            }
        }
    }

    /** checkStructure()V */
    public static void checkStructure(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null, o10 = null;
        int i0 = 0, i3 = 0, i4 = 0, i5 = 0, i8 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.constraintlayout.motion.widget.MotionLayout) self).mScene;
                    o1 = "MotionLayout";
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    o0 = "CHECK: motion scene not set! set \"app:layoutDescription=\"@xml/file\"";
                    api.io.sentry.android.core.SentryLogcatAdapter.d(o1, o0);
                    return;
                case 2:
                    i0 = ((api.androidx.constraintlayout.motion.widget.MotionScene) o0).getStartId();
                    o2 = ((api.androidx.constraintlayout.motion.widget.MotionLayout) self).mScene;
                    i3 = ((api.androidx.constraintlayout.motion.widget.MotionScene) o2).getStartId();
                    o2 = ((api.androidx.constraintlayout.motion.widget.MotionScene) o2).getConstraintSet(i3);
                    ((api.androidx.constraintlayout.motion.widget.MotionLayout) self).checkStructure(i0, o2);
                    o0 = api.android.util.SparseIntArray.$allocate();
                    ((api.android.util.SparseIntArray) o0).$init();
                    o2 = api.android.util.SparseIntArray.$allocate();
                    ((api.android.util.SparseIntArray) o2).$init();
                    o3 = ((api.androidx.constraintlayout.motion.widget.MotionLayout) self).mScene;
                    o3 = ((api.androidx.constraintlayout.motion.widget.MotionScene) o3).getDefinedTransitions();
                    o3 = ((api.java.util.ArrayList) o3).iterator();
                case 3:
                    i4 = ((api.java.util.Iterator) o3).hasNext();
                    if (i4 == 0) { block = 14; continue; }
                case 4:
                    o4 = ((api.java.util.Iterator) o3).next();
                    o4 = bridge.Runtime.cast(o4, api.androidx.constraintlayout.motion.widget.MotionScene$Transition.class);
                    o5 = ((api.androidx.constraintlayout.motion.widget.MotionLayout) self).mScene;
                    o5 = ((api.androidx.constraintlayout.motion.widget.MotionScene) o5).mCurrentTransition;
                    if (o4 != o5) { block = 6; continue; }
                case 5:
                    o5 = "CHECK: CURRENT";
                    api.android.util.Log.v(o1, o5);
                case 6:
                    ((api.androidx.constraintlayout.motion.widget.MotionLayout) self).checkStructure(o4);
                    i5 = ((api.androidx.constraintlayout.motion.widget.MotionScene$Transition) o4).getStartConstraintSetId();
                    i4 = ((api.androidx.constraintlayout.motion.widget.MotionScene$Transition) o4).getEndConstraintSetId();
                    o6 = ((api.android.view.View) self).getContext();
                    o6 = api.androidx.constraintlayout.motion.widget.Debug.getName(o6, i5);
                    o7 = ((api.android.view.View) self).getContext();
                    o7 = api.androidx.constraintlayout.motion.widget.Debug.getName(o7, i4);
                    i8 = ((api.android.util.SparseIntArray) o0).get(i5);
                    o9 = "->";
                    if (i8 != i4) { block = 8; continue; }
                case 7:
                    o8 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o8).$init();
                    o10 = "CHECK: two transitions with the same start and end ";
                    ((api.java.lang.StringBuilder) o8).append(o10);
                    ((api.java.lang.StringBuilder) o8).append(o6);
                    ((api.java.lang.StringBuilder) o8).append(o9);
                    ((api.java.lang.StringBuilder) o8).append(o7);
                    o8 = ((api.java.lang.StringBuilder) o8).$toString();
                    api.io.sentry.android.core.SentryLogcatAdapter.d(o1, o8);
                case 8:
                    i8 = ((api.android.util.SparseIntArray) o2).get(i4);
                    if (i8 != i5) { block = 10; continue; }
                case 9:
                    o8 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o8).$init();
                    o10 = "CHECK: you can\'t have reverse transitions";
                    ((api.java.lang.StringBuilder) o8).append(o10);
                    ((api.java.lang.StringBuilder) o8).append(o6);
                    ((api.java.lang.StringBuilder) o8).append(o9);
                    ((api.java.lang.StringBuilder) o8).append(o7);
                    o7 = ((api.java.lang.StringBuilder) o8).$toString();
                    api.io.sentry.android.core.SentryLogcatAdapter.d(o1, o7);
                case 10:
                    ((api.android.util.SparseIntArray) o0).put(i5, i4);
                    ((api.android.util.SparseIntArray) o2).put(i4, i5);
                    o7 = ((api.androidx.constraintlayout.motion.widget.MotionLayout) self).mScene;
                    o5 = ((api.androidx.constraintlayout.motion.widget.MotionScene) o7).getConstraintSet(i5);
                    if (o5 != null) { block = 12; continue; }
                case 11:
                    o5 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o5).$init();
                    o7 = " no such constraintSetStart ";
                    ((api.java.lang.StringBuilder) o5).append(o7);
                    ((api.java.lang.StringBuilder) o5).append(o6);
                    o5 = ((api.java.lang.StringBuilder) o5).$toString();
                    api.io.sentry.android.core.SentryLogcatAdapter.d(o1, o5);
                case 12:
                    o5 = ((api.androidx.constraintlayout.motion.widget.MotionLayout) self).mScene;
                    o4 = ((api.androidx.constraintlayout.motion.widget.MotionScene) o5).getConstraintSet(i4);
                    if (o4 != null) { block = 3; continue; }
                case 13:
                    o4 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o4).$init();
                    o5 = " no such constraintSetEnd ";
                    ((api.java.lang.StringBuilder) o4).append(o5);
                    ((api.java.lang.StringBuilder) o4).append(o6);
                    o4 = ((api.java.lang.StringBuilder) o4).$toString();
                    api.io.sentry.android.core.SentryLogcatAdapter.d(o1, o4);
                    block = 3; continue;
                case 14:
                    return;
            }
        }
    }

    /** checkStructure(ILandroidx/constraintlayout/widget/ConstraintSet;)V */
    public static void checkStructure$2(Object self, int arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null, oA1 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i7 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.android.view.View) self).getContext();
                    oA1 = api.androidx.constraintlayout.motion.widget.Debug.getName(o0, arg1);
                    i0 = ((api.android.view.ViewGroup) self).getChildCount();
                    i1 = 0;
                    o1 = null;
                    i2 = i1;
                case 1:
                    i3 = -1;
                    o4 = "CHECK: ";
                    o5 = "MotionLayout";
                    if (i2 >= i0) { block = 7; continue; }
                case 2:
                    o6 = ((api.android.view.ViewGroup) self).getChildAt(i2);
                    i7 = ((api.android.view.View) o6).getId();
                    if (i7 != i3) { block = 4; continue; }
                case 3:
                    o3 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o3).$init();
                    ((api.java.lang.StringBuilder) o3).append(o4);
                    ((api.java.lang.StringBuilder) o3).append(oA1);
                    o8 = " ALL VIEWS SHOULD HAVE ID\'s ";
                    ((api.java.lang.StringBuilder) o3).append(o8);
                    o8 = ((api.java.lang.Object) o6).$getClass();
                    o8 = ((api.java.lang.Class) o8).getName();
                    ((api.java.lang.StringBuilder) o3).append(o8);
                    o8 = " does not!";
                    ((api.java.lang.StringBuilder) o3).append(o8);
                    o3 = ((api.java.lang.StringBuilder) o3).$toString();
                    api.io.sentry.android.core.SentryLogcatAdapter.f(o5, o3);
                case 4:
                    o3 = ((api.androidx.constraintlayout.widget.ConstraintSet) arg2).getConstraint(i7);
                    if (o3 != null) { block = 6; continue; }
                case 5:
                    o3 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o3).$init();
                    ((api.java.lang.StringBuilder) o3).append(o4);
                    ((api.java.lang.StringBuilder) o3).append(oA1);
                    o4 = " NO CONSTRAINTS for ";
                    ((api.java.lang.StringBuilder) o3).append(o4);
                    o4 = api.androidx.constraintlayout.motion.widget.Debug.getName(o6);
                    ((api.java.lang.StringBuilder) o3).append(o4);
                    o3 = ((api.java.lang.StringBuilder) o3).$toString();
                    api.io.sentry.android.core.SentryLogcatAdapter.f(o5, o3);
                case 6:
                    i2 = i2 + 1;
                    block = 1; continue;
                case 7:
                    o0 = ((api.androidx.constraintlayout.widget.ConstraintSet) arg2).getKnownIds();
                case 8:
                    i2 = java.lang.reflect.Array.getLength(o0);
                    if (i1 >= i2) { block = 16; continue; }
                case 9:
                    i2 = ((int[]) o0)[i1];
                    o6 = ((api.android.view.View) self).getContext();
                    o6 = api.androidx.constraintlayout.motion.widget.Debug.getName(o6, i2);
                    i7 = ((int[]) o0)[i1];
                    o7 = ((api.android.view.View) self).findViewById(i7);
                    if (o7 != null) { block = 11; continue; }
                case 10:
                    o7 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o7).$init();
                    ((api.java.lang.StringBuilder) o7).append(o4);
                    ((api.java.lang.StringBuilder) o7).append(oA1);
                    o8 = " NO View matches id ";
                    ((api.java.lang.StringBuilder) o7).append(o8);
                    ((api.java.lang.StringBuilder) o7).append(o6);
                    o7 = ((api.java.lang.StringBuilder) o7).$toString();
                    api.io.sentry.android.core.SentryLogcatAdapter.f(o5, o7);
                case 11:
                    i7 = ((api.androidx.constraintlayout.widget.ConstraintSet) arg2).getHeight(i2);
                    o8 = ") no LAYOUT_HEIGHT";
                    o9 = "(";
                    if (i7 != i3) { block = 13; continue; }
                case 12:
                    o7 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o7).$init();
                    ((api.java.lang.StringBuilder) o7).append(o4);
                    ((api.java.lang.StringBuilder) o7).append(oA1);
                    ((api.java.lang.StringBuilder) o7).append(o9);
                    ((api.java.lang.StringBuilder) o7).append(o6);
                    ((api.java.lang.StringBuilder) o7).append(o8);
                    o7 = ((api.java.lang.StringBuilder) o7).$toString();
                    api.io.sentry.android.core.SentryLogcatAdapter.f(o5, o7);
                case 13:
                    i2 = ((api.androidx.constraintlayout.widget.ConstraintSet) arg2).getWidth(i2);
                    if (i2 != i3) { block = 15; continue; }
                case 14:
                    o2 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o2).$init();
                    ((api.java.lang.StringBuilder) o2).append(o4);
                    ((api.java.lang.StringBuilder) o2).append(oA1);
                    ((api.java.lang.StringBuilder) o2).append(o9);
                    ((api.java.lang.StringBuilder) o2).append(o6);
                    ((api.java.lang.StringBuilder) o2).append(o8);
                    o2 = ((api.java.lang.StringBuilder) o2).$toString();
                    api.io.sentry.android.core.SentryLogcatAdapter.f(o5, o2);
                case 15:
                    i1 = i1 + 1;
                    block = 8; continue;
                case 16:
                    return;
            }
        }
    }

    /** checkStructure(Landroidx/constraintlayout/motion/widget/MotionScene$Transition;)V */
    public static void checkStructure$3(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.androidx.constraintlayout.motion.widget.MotionScene$Transition) arg1).getStartConstraintSetId();
                    iA1 = ((api.androidx.constraintlayout.motion.widget.MotionScene$Transition) arg1).getEndConstraintSetId();
                    if (i0 != iA1) { block = 2; continue; }
                case 1:
                    arg1 = "MotionLayout";
                    o0 = "CHECK: start and end constraint set should not be the same!";
                    api.io.sentry.android.core.SentryLogcatAdapter.d(arg1, o0);
                case 2:
                    return;
            }
        }
    }

    /** computeCurrentPositions()V */
    public static void computeCurrentPositions(Object self) throws Throwable {
        Object o1 = null, o2 = null, o3 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.android.view.ViewGroup) self).getChildCount();
                    i1 = 0;
                    o1 = null;
                case 1:
                    if (i1 >= i0) { block = 6; continue; }
                case 2:
                    o2 = ((api.android.view.ViewGroup) self).getChildAt(i1);
                    o3 = ((api.androidx.constraintlayout.motion.widget.MotionLayout) self).mFrameArrayList;
                    o3 = ((api.java.util.HashMap) o3).get(o2);
                    o3 = bridge.Runtime.cast(o3, api.androidx.constraintlayout.motion.widget.MotionController.class);
                    if (o3 != null) { block = 4; continue; }
                case 3:
                    block = 5; continue;
                case 4:
                    ((api.androidx.constraintlayout.motion.widget.MotionController) o3).setStartCurrentState(o2);
                case 5:
                    i1 = i1 + 1;
                    block = 1; continue;
                case 6:
                    return;
            }
        }
    }

    /** debugPos()V */
    public static void debugPos(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null;
        int i0 = 0, i1 = 0, i4 = 0, i5 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 0;
                    o0 = null;
                case 1:
                    i1 = ((api.android.view.ViewGroup) self).getChildCount();
                    if (i0 >= i1) { block = 3; continue; }
                case 2:
                    o1 = ((api.android.view.ViewGroup) self).getChildAt(i0);
                    o2 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o2).$init();
                    o3 = " ";
                    ((api.java.lang.StringBuilder) o2).append(o3);
                    o4 = api.androidx.constraintlayout.motion.widget.Debug.getLocation();
                    ((api.java.lang.StringBuilder) o2).append(o4);
                    ((api.java.lang.StringBuilder) o2).append(o3);
                    o4 = api.androidx.constraintlayout.motion.widget.Debug.getName(self);
                    ((api.java.lang.StringBuilder) o2).append(o4);
                    ((api.java.lang.StringBuilder) o2).append(o3);
                    o4 = ((api.android.view.View) self).getContext();
                    i5 = ((api.androidx.constraintlayout.motion.widget.MotionLayout) self).mCurrentState;
                    o4 = api.androidx.constraintlayout.motion.widget.Debug.getName(o4, i5);
                    ((api.java.lang.StringBuilder) o2).append(o4);
                    ((api.java.lang.StringBuilder) o2).append(o3);
                    o4 = api.androidx.constraintlayout.motion.widget.Debug.getName(o1);
                    ((api.java.lang.StringBuilder) o2).append(o4);
                    i4 = ((api.android.view.View) o1).getLeft();
                    ((api.java.lang.StringBuilder) o2).append(i4);
                    ((api.java.lang.StringBuilder) o2).append(o3);
                    i1 = ((api.android.view.View) o1).getTop();
                    ((api.java.lang.StringBuilder) o2).append(i1);
                    o1 = ((api.java.lang.StringBuilder) o2).$toString();
                    o2 = "MotionLayout";
                    api.android.util.Log.v(o2, o1);
                    i0 = i0 + 1;
                    block = 1; continue;
                case 3:
                    return;
            }
        }
    }

    /** evaluateLayout()V */
    public static void evaluateLayout(Object self) throws Throwable {
        Object o1 = null, o2 = null, o3 = null, o6 = null, o8 = null;
        int i0 = 0, i1 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0, i8 = 0, i9 = 0;
        long l1 = 0L, l4 = 0L, l7 = 0L, l9 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = Float.floatToRawIntBits(((api.androidx.constraintlayout.motion.widget.MotionLayout) self).mTransitionGoalPosition);
                    i1 = Float.floatToRawIntBits(((api.androidx.constraintlayout.motion.widget.MotionLayout) self).mTransitionLastPosition);
                    i0 = Float.floatToRawIntBits(Float.intBitsToFloat(i0) - Float.intBitsToFloat(i1));
                    i0 = Float.floatToRawIntBits(api.java.lang.Math.signum(Float.intBitsToFloat(i0)));
                    l1 = ((api.androidx.constraintlayout.motion.widget.MotionLayout) self).getNanoTime();
                    o3 = ((api.androidx.constraintlayout.motion.widget.MotionLayout) self).mInterpolator;
                    i4 = (o3 instanceof api.androidx.constraintlayout.motion.utils.StopLogic ? 1 : 0);
                    i5 = 0x3089705f;
                    i6 = 0;
                    o6 = null;
                    if (i4 != 0) { block = 2; continue; }
                case 1:
                    l7 = ((api.androidx.constraintlayout.motion.widget.MotionLayout) self).mTransitionLastTime;
                    l7 = l1 - l7;
                    i4 = Float.floatToRawIntBits((float) l7);
                    i4 = Float.floatToRawIntBits(Float.intBitsToFloat(i4) * Float.intBitsToFloat(i0));
                    i4 = Float.floatToRawIntBits(Float.intBitsToFloat(i4) * Float.intBitsToFloat(i5));
                    i7 = Float.floatToRawIntBits(((api.androidx.constraintlayout.motion.widget.MotionLayout) self).mTransitionDuration);
                    i4 = Float.floatToRawIntBits(Float.intBitsToFloat(i4) / Float.intBitsToFloat(i7));
                    block = 3; continue;
                case 2:
                    i4 = i6;
                case 3:
                    i7 = Float.floatToRawIntBits(((api.androidx.constraintlayout.motion.widget.MotionLayout) self).mTransitionLastPosition);
                    i7 = Float.floatToRawIntBits(Float.intBitsToFloat(i7) + Float.intBitsToFloat(i4));
                    i4 = ((api.androidx.constraintlayout.motion.widget.MotionLayout) self).mTransitionInstantly;
                    if (i4 == 0) { block = 5; continue; }
                case 4:
                    i7 = Float.floatToRawIntBits(((api.androidx.constraintlayout.motion.widget.MotionLayout) self).mTransitionGoalPosition);
                case 5:
                    i4 = bridge.Runtime.cmpl(Float.intBitsToFloat(i0), Float.intBitsToFloat(i6));
                    i8 = 0;
                    o8 = null;
                    if (i4 <= 0) { block = 7; continue; }
                case 6:
                    i9 = Float.floatToRawIntBits(((api.androidx.constraintlayout.motion.widget.MotionLayout) self).mTransitionGoalPosition);
                    i9 = bridge.Runtime.cmpl(Float.intBitsToFloat(i7), Float.intBitsToFloat(i9));
                    if (i9 >= 0) { block = 9; continue; }
                case 7:
                    i9 = bridge.Runtime.cmpg(Float.intBitsToFloat(i0), Float.intBitsToFloat(i6));
                    if (i9 > 0) { block = 10; continue; }
                case 8:
                    i9 = Float.floatToRawIntBits(((api.androidx.constraintlayout.motion.widget.MotionLayout) self).mTransitionGoalPosition);
                    i9 = bridge.Runtime.cmpg(Float.intBitsToFloat(i7), Float.intBitsToFloat(i9));
                    if (i9 > 0) { block = 10; continue; }
                case 9:
                    i7 = Float.floatToRawIntBits(((api.androidx.constraintlayout.motion.widget.MotionLayout) self).mTransitionGoalPosition);
                    i9 = 1;
                    block = 11; continue;
                case 10:
                    i9 = i8;
                case 11:
                    if (o3 == null) { block = 16; continue; }
                case 12:
                    if (i9 != 0) { block = 16; continue; }
                case 13:
                    i9 = ((api.androidx.constraintlayout.motion.widget.MotionLayout) self).mTemporalInterpolator;
                    if (i9 == 0) { block = 15; continue; }
                case 14:
                    l9 = ((api.androidx.constraintlayout.motion.widget.MotionLayout) self).mAnimationStartTime;
                    l1 = l1 - l9;
                    i1 = Float.floatToRawIntBits((float) l1);
                    i1 = Float.floatToRawIntBits(Float.intBitsToFloat(i1) * Float.intBitsToFloat(i5));
                    i7 = Float.floatToRawIntBits(((api.android.animation.TimeInterpolator) o3).getInterpolation(Float.intBitsToFloat(i1)));
                    block = 16; continue;
                case 15:
                    i7 = Float.floatToRawIntBits(((api.android.animation.TimeInterpolator) o3).getInterpolation(Float.intBitsToFloat(i7)));
                case 16:
                    if (i4 <= 0) { block = 18; continue; }
                case 17:
                    i1 = Float.floatToRawIntBits(((api.androidx.constraintlayout.motion.widget.MotionLayout) self).mTransitionGoalPosition);
                    i1 = bridge.Runtime.cmpl(Float.intBitsToFloat(i7), Float.intBitsToFloat(i1));
                    if (i1 >= 0) { block = 20; continue; }
                case 18:
                    i0 = bridge.Runtime.cmpg(Float.intBitsToFloat(i0), Float.intBitsToFloat(i6));
                    if (i0 > 0) { block = 21; continue; }
                case 19:
                    i0 = Float.floatToRawIntBits(((api.androidx.constraintlayout.motion.widget.MotionLayout) self).mTransitionGoalPosition);
                    i0 = bridge.Runtime.cmpg(Float.intBitsToFloat(i7), Float.intBitsToFloat(i0));
                    if (i0 > 0) { block = 21; continue; }
                case 20:
                    i7 = Float.floatToRawIntBits(((api.androidx.constraintlayout.motion.widget.MotionLayout) self).mTransitionGoalPosition);
                case 21:
                    ((api.androidx.constraintlayout.motion.widget.MotionLayout) self).mPostInterpolationPosition = Float.intBitsToFloat(i7);
                    i0 = ((api.android.view.ViewGroup) self).getChildCount();
                    l9 = ((api.androidx.constraintlayout.motion.widget.MotionLayout) self).getNanoTime();
                    o1 = ((api.androidx.constraintlayout.motion.widget.MotionLayout) self).mProgressInterpolator;
                    if (o1 != null) { block = 23; continue; }
                case 22:
                    block = 24; continue;
                case 23:
                    i7 = Float.floatToRawIntBits(((api.android.animation.TimeInterpolator) o1).getInterpolation(Float.intBitsToFloat(i7)));
                case 24:
                    if (i8 >= i0) { block = 28; continue; }
                case 25:
                    o2 = ((api.android.view.ViewGroup) self).getChildAt(i8);
                    o1 = ((api.androidx.constraintlayout.motion.widget.MotionLayout) self).mFrameArrayList;
                    o1 = ((api.java.util.HashMap) o1).get(o2);
                    o1 = bridge.Runtime.cast(o1, api.androidx.constraintlayout.motion.widget.MotionController.class);
                    if (o1 == null) { block = 27; continue; }
                case 26:
                    o6 = ((api.androidx.constraintlayout.motion.widget.MotionLayout) self).mKeyCache;
                    i3 = i7;
                    l4 = l9;
                    ((api.androidx.constraintlayout.motion.widget.MotionController) o1).interpolate(o2, Float.intBitsToFloat(i3), l4, o6);
                case 27:
                    i8 = i8 + 1;
                    block = 24; continue;
                case 28:
                    i0 = ((api.androidx.constraintlayout.motion.widget.MotionLayout) self).mMeasureDuringTransition;
                    if (i0 == 0) { block = 30; continue; }
                case 29:
                    ((api.androidx.constraintlayout.motion.widget.MotionLayout) self).requestLayout();
                case 30:
                    return;
            }
        }
    }

    /** fireTransitionChange()V */
    public static void fireTransitionChange(Object self) throws Throwable {
        Object o0 = null, o2 = null, o3 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.constraintlayout.motion.widget.MotionLayout) self).mTransitionListener;
                    if (o0 != null) { block = 3; continue; }
                case 1:
                    o0 = ((api.androidx.constraintlayout.motion.widget.MotionLayout) self).mTransitionListeners;
                    if (o0 == null) { block = 19; continue; }
                case 2:
                    i0 = ((api.java.util.concurrent.CopyOnWriteArrayList) o0).isEmpty();
                    if (i0 != 0) { block = 19; continue; }
                case 3:
                    i0 = Float.floatToRawIntBits(((api.androidx.constraintlayout.motion.widget.MotionLayout) self).mListenerPosition);
                    i1 = Float.floatToRawIntBits(((api.androidx.constraintlayout.motion.widget.MotionLayout) self).mTransitionPosition);
                    i0 = bridge.Runtime.cmpl(Float.intBitsToFloat(i0), Float.intBitsToFloat(i1));
                    if (i0 == 0) { block = 19; continue; }
                case 4:
                    i0 = ((api.androidx.constraintlayout.motion.widget.MotionLayout) self).mListenerState;
                    i1 = 1;
                    i2 = -1;
                    if (i0 == i2) { block = 12; continue; }
                case 5:
                    o0 = ((api.androidx.constraintlayout.motion.widget.MotionLayout) self).mTransitionListener;
                    if (o0 == null) { block = 7; continue; }
                case 6:
                    i3 = ((api.androidx.constraintlayout.motion.widget.MotionLayout) self).mBeginState;
                    i4 = ((api.androidx.constraintlayout.motion.widget.MotionLayout) self).mEndState;
                    ((api.androidx.constraintlayout.motion.widget.MotionLayout$TransitionListener) o0).onTransitionStarted(self, i3, i4);
                case 7:
                    o0 = ((api.androidx.constraintlayout.motion.widget.MotionLayout) self).mTransitionListeners;
                    if (o0 == null) { block = 11; continue; }
                case 8:
                    o0 = ((api.java.util.concurrent.CopyOnWriteArrayList) o0).iterator();
                case 9:
                    i3 = ((api.java.util.Iterator) o0).hasNext();
                    if (i3 == 0) { block = 11; continue; }
                case 10:
                    o3 = ((api.java.util.Iterator) o0).next();
                    o3 = bridge.Runtime.cast(o3, api.androidx.constraintlayout.motion.widget.MotionLayout$TransitionListener.class);
                    i4 = ((api.androidx.constraintlayout.motion.widget.MotionLayout) self).mBeginState;
                    i5 = ((api.androidx.constraintlayout.motion.widget.MotionLayout) self).mEndState;
                    ((api.androidx.constraintlayout.motion.widget.MotionLayout$TransitionListener) o3).onTransitionStarted(self, i4, i5);
                    block = 9; continue;
                case 11:
                    ((api.androidx.constraintlayout.motion.widget.MotionLayout) self).mIsAnimating = i1;
                case 12:
                    ((api.androidx.constraintlayout.motion.widget.MotionLayout) self).mListenerState = i2;
                    i0 = Float.floatToRawIntBits(((api.androidx.constraintlayout.motion.widget.MotionLayout) self).mTransitionPosition);
                    ((api.androidx.constraintlayout.motion.widget.MotionLayout) self).mListenerPosition = Float.intBitsToFloat(i0);
                    o2 = ((api.androidx.constraintlayout.motion.widget.MotionLayout) self).mTransitionListener;
                    if (o2 == null) { block = 14; continue; }
                case 13:
                    i3 = ((api.androidx.constraintlayout.motion.widget.MotionLayout) self).mBeginState;
                    i4 = ((api.androidx.constraintlayout.motion.widget.MotionLayout) self).mEndState;
                    ((api.androidx.constraintlayout.motion.widget.MotionLayout$TransitionListener) o2).onTransitionChange(self, i3, i4, Float.intBitsToFloat(i0));
                case 14:
                    o0 = ((api.androidx.constraintlayout.motion.widget.MotionLayout) self).mTransitionListeners;
                    if (o0 == null) { block = 18; continue; }
                case 15:
                    o0 = ((api.java.util.concurrent.CopyOnWriteArrayList) o0).iterator();
                case 16:
                    i2 = ((api.java.util.Iterator) o0).hasNext();
                    if (i2 == 0) { block = 18; continue; }
                case 17:
                    o2 = ((api.java.util.Iterator) o0).next();
                    o2 = bridge.Runtime.cast(o2, api.androidx.constraintlayout.motion.widget.MotionLayout$TransitionListener.class);
                    i3 = ((api.androidx.constraintlayout.motion.widget.MotionLayout) self).mBeginState;
                    i4 = ((api.androidx.constraintlayout.motion.widget.MotionLayout) self).mEndState;
                    i5 = Float.floatToRawIntBits(((api.androidx.constraintlayout.motion.widget.MotionLayout) self).mTransitionPosition);
                    ((api.androidx.constraintlayout.motion.widget.MotionLayout$TransitionListener) o2).onTransitionChange(self, i3, i4, Float.intBitsToFloat(i5));
                    block = 16; continue;
                case 18:
                    ((api.androidx.constraintlayout.motion.widget.MotionLayout) self).mIsAnimating = i1;
                case 19:
                    return;
            }
        }
    }

    /** fireTransitionStarted(Landroidx/constraintlayout/motion/widget/MotionLayout;II)V */
    public static void fireTransitionStarted(Object self, Object arg1, int arg2, int arg3) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.constraintlayout.motion.widget.MotionLayout) self).mTransitionListener;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    ((api.androidx.constraintlayout.motion.widget.MotionLayout$TransitionListener) o0).onTransitionStarted(self, arg2, arg3);
                case 2:
                    o0 = ((api.androidx.constraintlayout.motion.widget.MotionLayout) self).mTransitionListeners;
                    if (o0 == null) { block = 6; continue; }
                case 3:
                    o0 = ((api.java.util.concurrent.CopyOnWriteArrayList) o0).iterator();
                case 4:
                    i1 = ((api.java.util.Iterator) o0).hasNext();
                    if (i1 == 0) { block = 6; continue; }
                case 5:
                    o1 = ((api.java.util.Iterator) o0).next();
                    o1 = bridge.Runtime.cast(o1, api.androidx.constraintlayout.motion.widget.MotionLayout$TransitionListener.class);
                    ((api.androidx.constraintlayout.motion.widget.MotionLayout$TransitionListener) o1).onTransitionStarted(arg1, arg2, arg3);
                    block = 4; continue;
                case 6:
                    return;
            }
        }
    }

    /** handlesTouchEvent(FFLandroid/view/View;Landroid/view/MotionEvent;)Z */
    public static int handlesTouchEvent(Object self, float arg1, float arg2, Object arg3, Object arg4) throws Throwable {
        int bits1 = Float.floatToRawIntBits(arg1);
        int bits2 = Float.floatToRawIntBits(arg2);
        Object o0 = null, o2 = null, o3 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = (arg3 instanceof api.android.view.ViewGroup ? 1 : 0);
                    i1 = 1;
                    if (i0 == 0) { block = 6; continue; }
                case 1:
                    o0 = arg3;
                    o0 = bridge.Runtime.cast(o0, api.android.view.ViewGroup.class);
                    i2 = ((api.android.view.ViewGroup) o0).getChildCount();
                    i2 = i2 - i1;
                case 2:
                    if (i2 < 0) { block = 6; continue; }
                case 3:
                    o3 = ((api.android.view.ViewGroup) o0).getChildAt(i2);
                    i4 = ((api.android.view.View) o3).getLeft();
                    i4 = Float.floatToRawIntBits((float) i4);
                    i4 = Float.floatToRawIntBits(Float.intBitsToFloat(i4) + Float.intBitsToFloat(bits1));
                    i5 = ((api.android.view.View) arg3).getScrollX();
                    i5 = Float.floatToRawIntBits((float) i5);
                    i4 = Float.floatToRawIntBits(Float.intBitsToFloat(i4) - Float.intBitsToFloat(i5));
                    i5 = ((api.android.view.View) o3).getTop();
                    i5 = Float.floatToRawIntBits((float) i5);
                    i5 = Float.floatToRawIntBits(Float.intBitsToFloat(i5) + Float.intBitsToFloat(bits2));
                    i6 = ((api.android.view.View) arg3).getScrollY();
                    i6 = Float.floatToRawIntBits((float) i6);
                    i5 = Float.floatToRawIntBits(Float.intBitsToFloat(i5) - Float.intBitsToFloat(i6));
                    i3 = ((api.androidx.constraintlayout.motion.widget.MotionLayout) self).handlesTouchEvent(Float.intBitsToFloat(i4), Float.intBitsToFloat(i5), o3, arg4);
                    if (i3 == 0) { block = 5; continue; }
                case 4:
                    i0 = i1;
                    block = 7; continue;
                case 5:
                    i2 = i2 + -1;
                    block = 2; continue;
                case 6:
                    i0 = 0;
                    o0 = null;
                case 7:
                    if (i0 != 0) { block = 12; continue; }
                case 8:
                    o2 = ((api.androidx.constraintlayout.motion.widget.MotionLayout) self).mBoundsCheck;
                    i3 = ((api.android.view.View) arg3).getRight();
                    i3 = Float.floatToRawIntBits((float) i3);
                    i3 = Float.floatToRawIntBits(Float.intBitsToFloat(i3) + Float.intBitsToFloat(bits1));
                    i4 = ((api.android.view.View) arg3).getLeft();
                    i4 = Float.floatToRawIntBits((float) i4);
                    i3 = Float.floatToRawIntBits(Float.intBitsToFloat(i3) - Float.intBitsToFloat(i4));
                    i4 = ((api.android.view.View) arg3).getBottom();
                    i4 = Float.floatToRawIntBits((float) i4);
                    i4 = Float.floatToRawIntBits(Float.intBitsToFloat(i4) + Float.intBitsToFloat(bits2));
                    i5 = ((api.android.view.View) arg3).getTop();
                    i5 = Float.floatToRawIntBits((float) i5);
                    i4 = Float.floatToRawIntBits(Float.intBitsToFloat(i4) - Float.intBitsToFloat(i5));
                    ((api.android.graphics.RectF) o2).set(Float.intBitsToFloat(bits1), Float.intBitsToFloat(bits2), Float.intBitsToFloat(i3), Float.intBitsToFloat(i4));
                    i2 = ((api.android.view.MotionEvent) arg4).getAction();
                    if (i2 != 0) { block = 10; continue; }
                case 9:
                    o2 = ((api.androidx.constraintlayout.motion.widget.MotionLayout) self).mBoundsCheck;
                    i3 = Float.floatToRawIntBits(((api.android.view.MotionEvent) arg4).getX());
                    i4 = Float.floatToRawIntBits(((api.android.view.MotionEvent) arg4).getY());
                    i2 = ((api.android.graphics.RectF) o2).contains(Float.intBitsToFloat(i3), Float.intBitsToFloat(i4));
                    if (i2 == 0) { block = 12; continue; }
                case 10:
                    bits1 = Float.floatToRawIntBits(-Float.intBitsToFloat(bits1));
                    bits2 = Float.floatToRawIntBits(-Float.intBitsToFloat(bits2));
                    bits1 = ((api.androidx.constraintlayout.motion.widget.MotionLayout) self).callTransformedTouchEvent(arg3, arg4, Float.intBitsToFloat(bits1), Float.intBitsToFloat(bits2));
                    if (bits1 == 0) { block = 12; continue; }
                case 11:
                    block = 13; continue;
                case 12:
                    i1 = i0;
                case 13:
                    return i1;
            }
        }
    }

    /** init(Landroid/util/AttributeSet;)V */
    public static void init(Object self, Object arg1) throws Throwable {
        Object o1 = null, o2 = null, o3 = null, o7 = null, o8 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.android.view.View) self).isInEditMode();
                    api.androidx.constraintlayout.motion.widget.MotionLayout.IS_IN_EDIT_MODE = i0;
                    i0 = -1;
                    if (arg1 == null) { block = 24; continue; }
                case 1:
                    o1 = ((api.android.view.View) self).getContext();
                    o2 = api.androidx.constraintlayout.widget.R$styleable.MotionLayout;
                    arg1 = ((api.android.content.Context) o1).obtainStyledAttributes(arg1, o2);
                    i1 = ((api.android.content.res.TypedArray) arg1).getIndexCount();
                    i2 = 1;
                    i3 = 0;
                    o3 = null;
                    i5 = i2;
                    i4 = i3;
                case 2:
                    if (i4 >= i1) { block = 20; continue; }
                case 3:
                    i6 = ((api.android.content.res.TypedArray) arg1).getIndex(i4);
                    i7 = api.androidx.constraintlayout.widget.R$styleable.MotionLayout_layoutDescription;
                    if (i6 != i7) { block = 5; continue; }
                case 4:
                    i6 = ((api.android.content.res.TypedArray) arg1).getResourceId(i6, i0);
                    o7 = api.androidx.constraintlayout.motion.widget.MotionScene.$allocate();
                    o8 = ((api.android.view.View) self).getContext();
                    ((api.androidx.constraintlayout.motion.widget.MotionScene) o7).$init(o8, self, i6);
                    ((api.androidx.constraintlayout.motion.widget.MotionLayout) self).mScene = o7;
                    block = 19; continue;
                case 5:
                    i7 = api.androidx.constraintlayout.widget.R$styleable.MotionLayout_currentState;
                    if (i6 != i7) { block = 7; continue; }
                case 6:
                    i6 = ((api.android.content.res.TypedArray) arg1).getResourceId(i6, i0);
                    ((api.androidx.constraintlayout.motion.widget.MotionLayout) self).mCurrentState = i6;
                    block = 19; continue;
                case 7:
                    i7 = api.androidx.constraintlayout.widget.R$styleable.MotionLayout_motionProgress;
                    if (i6 != i7) { block = 9; continue; }
                case 8:
                    i7 = 0;
                    o7 = null;
                    i6 = Float.floatToRawIntBits(((api.android.content.res.TypedArray) arg1).getFloat(i6, Float.intBitsToFloat(i7)));
                    ((api.androidx.constraintlayout.motion.widget.MotionLayout) self).mTransitionGoalPosition = Float.intBitsToFloat(i6);
                    ((api.androidx.constraintlayout.motion.widget.MotionLayout) self).mInTransition = i2;
                    block = 19; continue;
                case 9:
                    i7 = api.androidx.constraintlayout.widget.R$styleable.MotionLayout_applyMotionScene;
                    if (i6 != i7) { block = 11; continue; }
                case 10:
                    i5 = ((api.android.content.res.TypedArray) arg1).getBoolean(i6, i5);
                    block = 19; continue;
                case 11:
                    i7 = api.androidx.constraintlayout.widget.R$styleable.MotionLayout_showPaths;
                    if (i6 != i7) { block = 17; continue; }
                case 12:
                    i7 = ((api.androidx.constraintlayout.motion.widget.MotionLayout) self).mDebugPath;
                    if (i7 != 0) { block = 19; continue; }
                case 13:
                    i6 = ((api.android.content.res.TypedArray) arg1).getBoolean(i6, i3);
                    if (i6 == 0) { block = 15; continue; }
                case 14:
                    i6 = 2;
                    block = 16; continue;
                case 15:
                    i6 = i3;
                case 16:
                    ((api.androidx.constraintlayout.motion.widget.MotionLayout) self).mDebugPath = i6;
                    block = 19; continue;
                case 17:
                    i7 = api.androidx.constraintlayout.widget.R$styleable.MotionLayout_motionDebug;
                    if (i6 != i7) { block = 19; continue; }
                case 18:
                    i6 = ((api.android.content.res.TypedArray) arg1).getInt(i6, i3);
                    ((api.androidx.constraintlayout.motion.widget.MotionLayout) self).mDebugPath = i6;
                case 19:
                    i4 = i4 + 1;
                    block = 2; continue;
                case 20:
                    ((api.android.content.res.TypedArray) arg1).recycle();
                    arg1 = ((api.androidx.constraintlayout.motion.widget.MotionLayout) self).mScene;
                    if (arg1 != null) { block = 22; continue; }
                case 21:
                    arg1 = "MotionLayout";
                    o1 = "WARNING NO app:layoutDescription tag";
                    api.io.sentry.android.core.SentryLogcatAdapter.d(arg1, o1);
                case 22:
                    if (i5 != 0) { block = 24; continue; }
                case 23:
                    iA1 = 0;
                    arg1 = null;
                    ((api.androidx.constraintlayout.motion.widget.MotionLayout) self).mScene = arg1;
                case 24:
                    iA1 = ((api.androidx.constraintlayout.motion.widget.MotionLayout) self).mDebugPath;
                    if (iA1 == 0) { block = 26; continue; }
                case 25:
                    ((api.androidx.constraintlayout.motion.widget.MotionLayout) self).checkStructure();
                case 26:
                    iA1 = ((api.androidx.constraintlayout.motion.widget.MotionLayout) self).mCurrentState;
                    if (iA1 != i0) { block = 29; continue; }
                case 27:
                    arg1 = ((api.androidx.constraintlayout.motion.widget.MotionLayout) self).mScene;
                    if (arg1 == null) { block = 29; continue; }
                case 28:
                    iA1 = ((api.androidx.constraintlayout.motion.widget.MotionScene) arg1).getStartId();
                    ((api.androidx.constraintlayout.motion.widget.MotionLayout) self).mCurrentState = iA1;
                    arg1 = ((api.androidx.constraintlayout.motion.widget.MotionLayout) self).mScene;
                    iA1 = ((api.androidx.constraintlayout.motion.widget.MotionScene) arg1).getStartId();
                    ((api.androidx.constraintlayout.motion.widget.MotionLayout) self).mBeginState = iA1;
                    arg1 = ((api.androidx.constraintlayout.motion.widget.MotionLayout) self).mScene;
                    iA1 = ((api.androidx.constraintlayout.motion.widget.MotionScene) arg1).getEndId();
                    ((api.androidx.constraintlayout.motion.widget.MotionLayout) self).mEndState = iA1;
                case 29:
                    return;
            }
        }
    }

    /** processTransitionCompleted()V */
    public static void processTransitionCompleted(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i0 = 0, i1 = 0, i3 = 0, i4 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.constraintlayout.motion.widget.MotionLayout) self).mTransitionListener;
                    if (o0 != null) { block = 4; continue; }
                case 1:
                    o0 = ((api.androidx.constraintlayout.motion.widget.MotionLayout) self).mTransitionListeners;
                    if (o0 == null) { block = 3; continue; }
                case 2:
                    i0 = ((api.java.util.concurrent.CopyOnWriteArrayList) o0).isEmpty();
                    if (i0 == 0) { block = 4; continue; }
                case 3:
                    return;
                case 4:
                    i0 = 0;
                    o0 = null;
                    ((api.androidx.constraintlayout.motion.widget.MotionLayout) self).mIsAnimating = i0;
                    o0 = ((api.androidx.constraintlayout.motion.widget.MotionLayout) self).mTransitionCompleted;
                    o0 = ((api.java.util.ArrayList) o0).iterator();
                case 5:
                    i1 = ((api.java.util.Iterator) o0).hasNext();
                    if (i1 == 0) { block = 12; continue; }
                case 6:
                    o1 = ((api.java.util.Iterator) o0).next();
                    o1 = bridge.Runtime.cast(o1, api.java.lang.Integer.class);
                    o2 = ((api.androidx.constraintlayout.motion.widget.MotionLayout) self).mTransitionListener;
                    if (o2 == null) { block = 8; continue; }
                case 7:
                    i3 = ((api.java.lang.Integer) o1).intValue();
                    ((api.androidx.constraintlayout.motion.widget.MotionLayout$TransitionListener) o2).onTransitionCompleted(self, i3);
                case 8:
                    o2 = ((api.androidx.constraintlayout.motion.widget.MotionLayout) self).mTransitionListeners;
                    if (o2 == null) { block = 5; continue; }
                case 9:
                    o2 = ((api.java.util.concurrent.CopyOnWriteArrayList) o2).iterator();
                case 10:
                    i3 = ((api.java.util.Iterator) o2).hasNext();
                    if (i3 == 0) { block = 5; continue; }
                case 11:
                    o3 = ((api.java.util.Iterator) o2).next();
                    o3 = bridge.Runtime.cast(o3, api.androidx.constraintlayout.motion.widget.MotionLayout$TransitionListener.class);
                    i4 = ((api.java.lang.Integer) o1).intValue();
                    ((api.androidx.constraintlayout.motion.widget.MotionLayout$TransitionListener) o3).onTransitionCompleted(self, i4);
                    block = 10; continue;
                case 12:
                    o0 = ((api.androidx.constraintlayout.motion.widget.MotionLayout) self).mTransitionCompleted;
                    ((api.java.util.ArrayList) o0).clear();
                    return;
            }
        }
    }

    /** setupMotionViews()V */
    public static void setupMotionViews(Object self) throws Throwable {
        Object o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null, o10 = null, o11 = null, o12 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0, i8 = 0, i9 = 0, i10 = 0, i11 = 0, i12 = 0, i13 = 0, i14 = 0;
        long l4 = 0L, l6 = 0L, l9 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.android.view.ViewGroup) self).getChildCount();
                    o1 = ((api.androidx.constraintlayout.motion.widget.MotionLayout) self).mModel;
                    ((api.androidx.constraintlayout.motion.widget.MotionLayout$Model) o1).build();
                    i1 = 1;
                    ((api.androidx.constraintlayout.motion.widget.MotionLayout) self).mInTransition = i1;
                    o2 = api.android.util.SparseArray.$allocate();
                    ((api.android.util.SparseArray) o2).$init();
                    i3 = 0;
                    o3 = null;
                    i4 = i3;
                case 1:
                    if (i4 >= i0) { block = 3; continue; }
                case 2:
                    o5 = ((api.android.view.ViewGroup) self).getChildAt(i4);
                    i6 = ((api.android.view.View) o5).getId();
                    o7 = ((api.androidx.constraintlayout.motion.widget.MotionLayout) self).mFrameArrayList;
                    o5 = ((api.java.util.HashMap) o7).get(o5);
                    o5 = bridge.Runtime.cast(o5, api.androidx.constraintlayout.motion.widget.MotionController.class);
                    ((api.android.util.SparseArray) o2).put(i6, o5);
                    i4 = i4 + 1;
                    block = 1; continue;
                case 3:
                    i2 = ((api.android.view.View) self).getWidth();
                    i4 = ((api.android.view.View) self).getHeight();
                    o5 = ((api.androidx.constraintlayout.motion.widget.MotionLayout) self).mScene;
                    i5 = ((api.androidx.constraintlayout.motion.widget.MotionScene) o5).gatPathMotionArc();
                    i6 = -1;
                    if (i5 == i6) { block = 9; continue; }
                case 4:
                    i7 = i3;
                case 5:
                    if (i7 >= i0) { block = 9; continue; }
                case 6:
                    o8 = ((api.androidx.constraintlayout.motion.widget.MotionLayout) self).mFrameArrayList;
                    o9 = ((api.android.view.ViewGroup) self).getChildAt(i7);
                    o8 = ((api.java.util.HashMap) o8).get(o9);
                    o8 = bridge.Runtime.cast(o8, api.androidx.constraintlayout.motion.widget.MotionController.class);
                    if (o8 == null) { block = 8; continue; }
                case 7:
                    ((api.androidx.constraintlayout.motion.widget.MotionController) o8).setPathMotionArc(i5);
                case 8:
                    i7 = i7 + 1;
                    block = 5; continue;
                case 9:
                    o11 = api.android.util.SparseBooleanArray.$allocate();
                    ((api.android.util.SparseBooleanArray) o11).$init();
                    o5 = ((api.androidx.constraintlayout.motion.widget.MotionLayout) self).mFrameArrayList;
                    i5 = ((api.java.util.HashMap) o5).size();
                    o12 = new int[i5];
                    i5 = i3;
                    i13 = i5;
                case 10:
                    if (i5 >= i0) { block = 14; continue; }
                case 11:
                    o7 = ((api.android.view.ViewGroup) self).getChildAt(i5);
                    o8 = ((api.androidx.constraintlayout.motion.widget.MotionLayout) self).mFrameArrayList;
                    o7 = ((api.java.util.HashMap) o8).get(o7);
                    o7 = bridge.Runtime.cast(o7, api.androidx.constraintlayout.motion.widget.MotionController.class);
                    i8 = ((api.androidx.constraintlayout.motion.widget.MotionController) o7).getAnimateRelativeTo();
                    if (i8 == i6) { block = 13; continue; }
                case 12:
                    i8 = ((api.androidx.constraintlayout.motion.widget.MotionController) o7).getAnimateRelativeTo();
                    ((api.android.util.SparseBooleanArray) o11).put(i8, i1);
                    i8 = i13 + 1;
                    i7 = ((api.androidx.constraintlayout.motion.widget.MotionController) o7).getAnimateRelativeTo();
                    ((int[]) o12)[i13] = i7;
                    i13 = i8;
                case 13:
                    i5 = i5 + 1;
                    block = 10; continue;
                case 14:
                    o5 = ((api.androidx.constraintlayout.motion.widget.MotionLayout) self).mDecoratorsHelpers;
                    if (o5 == null) { block = 30; continue; }
                case 15:
                    i5 = i3;
                case 16:
                    if (i5 >= i13) { block = 21; continue; }
                case 17:
                    o6 = ((api.androidx.constraintlayout.motion.widget.MotionLayout) self).mFrameArrayList;
                    i7 = ((int[]) o12)[i5];
                    o7 = ((api.android.view.View) self).findViewById(i7);
                    o6 = ((api.java.util.HashMap) o6).get(o7);
                    o6 = bridge.Runtime.cast(o6, api.androidx.constraintlayout.motion.widget.MotionController.class);
                    if (o6 != null) { block = 19; continue; }
                case 18:
                    block = 20; continue;
                case 19:
                    o7 = ((api.androidx.constraintlayout.motion.widget.MotionLayout) self).mScene;
                    ((api.androidx.constraintlayout.motion.widget.MotionScene) o7).getKeyFrames(o6);
                case 20:
                    i5 = i5 + 1;
                    block = 16; continue;
                case 21:
                    o5 = ((api.androidx.constraintlayout.motion.widget.MotionLayout) self).mDecoratorsHelpers;
                    o5 = ((api.java.util.ArrayList) o5).iterator();
                case 22:
                    i6 = ((api.java.util.Iterator) o5).hasNext();
                    if (i6 == 0) { block = 24; continue; }
                case 23:
                    o6 = ((api.java.util.Iterator) o5).next();
                    o6 = bridge.Runtime.cast(o6, api.androidx.constraintlayout.motion.widget.MotionHelper.class);
                    o7 = ((api.androidx.constraintlayout.motion.widget.MotionLayout) self).mFrameArrayList;
                    ((api.androidx.constraintlayout.motion.widget.MotionHelper) o6).onPreSetup(self, o7);
                    block = 22; continue;
                case 24:
                    i14 = i3;
                case 25:
                    if (i14 >= i13) { block = 36; continue; }
                case 26:
                    o5 = ((api.androidx.constraintlayout.motion.widget.MotionLayout) self).mFrameArrayList;
                    i6 = ((int[]) o12)[i14];
                    o6 = ((api.android.view.View) self).findViewById(i6);
                    o5 = ((api.java.util.HashMap) o5).get(o6);
                    o5 = bridge.Runtime.cast(o5, api.androidx.constraintlayout.motion.widget.MotionController.class);
                    if (o5 != null) { block = 28; continue; }
                case 27:
                    block = 29; continue;
                case 28:
                    i8 = Float.floatToRawIntBits(((api.androidx.constraintlayout.motion.widget.MotionLayout) self).mTransitionDuration);
                    l9 = ((api.androidx.constraintlayout.motion.widget.MotionLayout) self).getNanoTime();
                    i6 = i2;
                    i7 = i4;
                    ((api.androidx.constraintlayout.motion.widget.MotionController) o5).setup(i6, i7, Float.intBitsToFloat(i8), l9);
                case 29:
                    i14 = i14 + 1;
                    block = 25; continue;
                case 30:
                    i14 = i3;
                case 31:
                    if (i14 >= i13) { block = 36; continue; }
                case 32:
                    o5 = ((api.androidx.constraintlayout.motion.widget.MotionLayout) self).mFrameArrayList;
                    i6 = ((int[]) o12)[i14];
                    o6 = ((api.android.view.View) self).findViewById(i6);
                    o5 = ((api.java.util.HashMap) o5).get(o6);
                    o5 = bridge.Runtime.cast(o5, api.androidx.constraintlayout.motion.widget.MotionController.class);
                    if (o5 != null) { block = 34; continue; }
                case 33:
                    block = 35; continue;
                case 34:
                    o6 = ((api.androidx.constraintlayout.motion.widget.MotionLayout) self).mScene;
                    ((api.androidx.constraintlayout.motion.widget.MotionScene) o6).getKeyFrames(o5);
                    i8 = Float.floatToRawIntBits(((api.androidx.constraintlayout.motion.widget.MotionLayout) self).mTransitionDuration);
                    l9 = ((api.androidx.constraintlayout.motion.widget.MotionLayout) self).getNanoTime();
                    i6 = i2;
                    i7 = i4;
                    ((api.androidx.constraintlayout.motion.widget.MotionController) o5).setup(i6, i7, Float.intBitsToFloat(i8), l9);
                case 35:
                    i14 = i14 + 1;
                    block = 31; continue;
                case 36:
                    i12 = i3;
                case 37:
                    if (i12 >= i0) { block = 43; continue; }
                case 38:
                    o5 = ((api.android.view.ViewGroup) self).getChildAt(i12);
                    o6 = ((api.androidx.constraintlayout.motion.widget.MotionLayout) self).mFrameArrayList;
                    o6 = ((api.java.util.HashMap) o6).get(o5);
                    o6 = bridge.Runtime.cast(o6, api.androidx.constraintlayout.motion.widget.MotionController.class);
                    i5 = ((api.android.view.View) o5).getId();
                    i5 = ((api.android.util.SparseBooleanArray) o11).get(i5);
                    if (i5 == 0) { block = 40; continue; }
                case 39:
                    block = 42; continue;
                case 40:
                    if (o6 == null) { block = 42; continue; }
                case 41:
                    o5 = ((api.androidx.constraintlayout.motion.widget.MotionLayout) self).mScene;
                    ((api.androidx.constraintlayout.motion.widget.MotionScene) o5).getKeyFrames(o6);
                    i8 = Float.floatToRawIntBits(((api.androidx.constraintlayout.motion.widget.MotionLayout) self).mTransitionDuration);
                    l9 = ((api.androidx.constraintlayout.motion.widget.MotionLayout) self).getNanoTime();
                    o5 = o6;
                    i6 = i2;
                    i7 = i4;
                    ((api.androidx.constraintlayout.motion.widget.MotionController) o5).setup(i6, i7, Float.intBitsToFloat(i8), l9);
                case 42:
                    i12 = i12 + 1;
                    block = 37; continue;
                case 43:
                    o2 = ((api.androidx.constraintlayout.motion.widget.MotionLayout) self).mScene;
                    i2 = Float.floatToRawIntBits(((api.androidx.constraintlayout.motion.widget.MotionScene) o2).getStaggered());
                    i4 = 0;
                    o4 = null;
                    i4 = bridge.Runtime.cmpl(Float.intBitsToFloat(i2), Float.intBitsToFloat(i4));
                    if (i4 == 0) { block = 70; continue; }
                case 44:
                    l4 = Double.doubleToRawLongBits((double) Float.intBitsToFloat(i2));
                    l6 = 0L;
                    i4 = bridge.Runtime.cmpg(Double.longBitsToDouble(l4), Double.longBitsToDouble(l6));
                    if (i4 >= 0) { block = 46; continue; }
                case 45:
                    block = 47; continue;
                case 46:
                    i1 = i3;
                case 47:
                    i2 = Float.floatToRawIntBits(api.java.lang.Math.abs(Float.intBitsToFloat(i2)));
                    i4 = -8388609;
                    i5 = 0x7f7fffff;
                    i6 = i3;
                    i8 = i4;
                    i7 = i5;
                case 48:
                    i9 = 0x3f800000;
                    if (i6 >= i0) { block = 65; continue; }
                case 49:
                    o10 = ((api.androidx.constraintlayout.motion.widget.MotionLayout) self).mFrameArrayList;
                    o11 = ((api.android.view.ViewGroup) self).getChildAt(i6);
                    o10 = ((api.java.util.HashMap) o10).get(o11);
                    o10 = bridge.Runtime.cast(o10, api.androidx.constraintlayout.motion.widget.MotionController.class);
                    i11 = Float.floatToRawIntBits(((api.androidx.constraintlayout.motion.widget.MotionController) o10).mMotionStagger);
                    i11 = api.java.lang.Float.isNaN(Float.intBitsToFloat(i11));
                    if (i11 != 0) { block = 61; continue; }
                case 50:
                    i6 = i3;
                case 51:
                    if (i6 >= i0) { block = 55; continue; }
                case 52:
                    o7 = ((api.androidx.constraintlayout.motion.widget.MotionLayout) self).mFrameArrayList;
                    o8 = ((api.android.view.ViewGroup) self).getChildAt(i6);
                    o7 = ((api.java.util.HashMap) o7).get(o8);
                    o7 = bridge.Runtime.cast(o7, api.androidx.constraintlayout.motion.widget.MotionController.class);
                    i8 = Float.floatToRawIntBits(((api.androidx.constraintlayout.motion.widget.MotionController) o7).mMotionStagger);
                    i8 = api.java.lang.Float.isNaN(Float.intBitsToFloat(i8));
                    if (i8 != 0) { block = 54; continue; }
                case 53:
                    i8 = Float.floatToRawIntBits(((api.androidx.constraintlayout.motion.widget.MotionController) o7).mMotionStagger);
                    i5 = Float.floatToRawIntBits(api.java.lang.Math.min(Float.intBitsToFloat(i5), Float.intBitsToFloat(i8)));
                    i7 = Float.floatToRawIntBits(((api.androidx.constraintlayout.motion.widget.MotionController) o7).mMotionStagger);
                    i4 = Float.floatToRawIntBits(api.java.lang.Math.max(Float.intBitsToFloat(i4), Float.intBitsToFloat(i7)));
                case 54:
                    i6 = i6 + 1;
                    block = 51; continue;
                case 55:
                    if (i3 >= i0) { block = 70; continue; }
                case 56:
                    o6 = ((api.androidx.constraintlayout.motion.widget.MotionLayout) self).mFrameArrayList;
                    o7 = ((api.android.view.ViewGroup) self).getChildAt(i3);
                    o6 = ((api.java.util.HashMap) o6).get(o7);
                    o6 = bridge.Runtime.cast(o6, api.androidx.constraintlayout.motion.widget.MotionController.class);
                    i7 = Float.floatToRawIntBits(((api.androidx.constraintlayout.motion.widget.MotionController) o6).mMotionStagger);
                    i7 = api.java.lang.Float.isNaN(Float.intBitsToFloat(i7));
                    if (i7 != 0) { block = 60; continue; }
                case 57:
                    i7 = Float.floatToRawIntBits(Float.intBitsToFloat(i9) - Float.intBitsToFloat(i2));
                    i7 = Float.floatToRawIntBits(Float.intBitsToFloat(i9) / Float.intBitsToFloat(i7));
                    ((api.androidx.constraintlayout.motion.widget.MotionController) o6).mStaggerScale = Float.intBitsToFloat(i7);
                    if (i1 == 0) { block = 59; continue; }
                case 58:
                    i7 = Float.floatToRawIntBits(((api.androidx.constraintlayout.motion.widget.MotionController) o6).mMotionStagger);
                    i7 = Float.floatToRawIntBits(Float.intBitsToFloat(i4) - Float.intBitsToFloat(i7));
                    i8 = Float.floatToRawIntBits(Float.intBitsToFloat(i4) - Float.intBitsToFloat(i5));
                    i7 = Float.floatToRawIntBits(Float.intBitsToFloat(i7) / Float.intBitsToFloat(i8));
                    i7 = Float.floatToRawIntBits(Float.intBitsToFloat(i7) * Float.intBitsToFloat(i2));
                    i7 = Float.floatToRawIntBits(Float.intBitsToFloat(i2) - Float.intBitsToFloat(i7));
                    ((api.androidx.constraintlayout.motion.widget.MotionController) o6).mStaggerOffset = Float.intBitsToFloat(i7);
                    block = 60; continue;
                case 59:
                    i7 = Float.floatToRawIntBits(((api.androidx.constraintlayout.motion.widget.MotionController) o6).mMotionStagger);
                    i7 = Float.floatToRawIntBits(Float.intBitsToFloat(i7) - Float.intBitsToFloat(i5));
                    i7 = Float.floatToRawIntBits(Float.intBitsToFloat(i7) * Float.intBitsToFloat(i2));
                    i8 = Float.floatToRawIntBits(Float.intBitsToFloat(i4) - Float.intBitsToFloat(i5));
                    i7 = Float.floatToRawIntBits(Float.intBitsToFloat(i7) / Float.intBitsToFloat(i8));
                    i7 = Float.floatToRawIntBits(Float.intBitsToFloat(i2) - Float.intBitsToFloat(i7));
                    ((api.androidx.constraintlayout.motion.widget.MotionController) o6).mStaggerOffset = Float.intBitsToFloat(i7);
                case 60:
                    i3 = i3 + 1;
                    block = 55; continue;
                case 61:
                    i9 = Float.floatToRawIntBits(((api.androidx.constraintlayout.motion.widget.MotionController) o10).getFinalX());
                    i10 = Float.floatToRawIntBits(((api.androidx.constraintlayout.motion.widget.MotionController) o10).getFinalY());
                    if (i1 == 0) { block = 63; continue; }
                case 62:
                    i10 = Float.floatToRawIntBits(Float.intBitsToFloat(i10) - Float.intBitsToFloat(i9));
                    block = 64; continue;
                case 63:
                    i10 = Float.floatToRawIntBits(Float.intBitsToFloat(i10) + Float.intBitsToFloat(i9));
                case 64:
                    i7 = Float.floatToRawIntBits(api.java.lang.Math.min(Float.intBitsToFloat(i7), Float.intBitsToFloat(i10)));
                    i8 = Float.floatToRawIntBits(api.java.lang.Math.max(Float.intBitsToFloat(i8), Float.intBitsToFloat(i10)));
                    i6 = i6 + 1;
                    block = 48; continue;
                case 65:
                    if (i3 >= i0) { block = 70; continue; }
                case 66:
                    o4 = ((api.androidx.constraintlayout.motion.widget.MotionLayout) self).mFrameArrayList;
                    o5 = ((api.android.view.ViewGroup) self).getChildAt(i3);
                    o4 = ((api.java.util.HashMap) o4).get(o5);
                    o4 = bridge.Runtime.cast(o4, api.androidx.constraintlayout.motion.widget.MotionController.class);
                    i5 = Float.floatToRawIntBits(((api.androidx.constraintlayout.motion.widget.MotionController) o4).getFinalX());
                    i6 = Float.floatToRawIntBits(((api.androidx.constraintlayout.motion.widget.MotionController) o4).getFinalY());
                    if (i1 == 0) { block = 68; continue; }
                case 67:
                    i6 = Float.floatToRawIntBits(Float.intBitsToFloat(i6) - Float.intBitsToFloat(i5));
                    block = 69; continue;
                case 68:
                    i6 = Float.floatToRawIntBits(Float.intBitsToFloat(i6) + Float.intBitsToFloat(i5));
                case 69:
                    i5 = Float.floatToRawIntBits(Float.intBitsToFloat(i9) - Float.intBitsToFloat(i2));
                    i5 = Float.floatToRawIntBits(Float.intBitsToFloat(i9) / Float.intBitsToFloat(i5));
                    ((api.androidx.constraintlayout.motion.widget.MotionController) o4).mStaggerScale = Float.intBitsToFloat(i5);
                    i6 = Float.floatToRawIntBits(Float.intBitsToFloat(i6) - Float.intBitsToFloat(i7));
                    i6 = Float.floatToRawIntBits(Float.intBitsToFloat(i6) * Float.intBitsToFloat(i2));
                    i5 = Float.floatToRawIntBits(Float.intBitsToFloat(i8) - Float.intBitsToFloat(i7));
                    i6 = Float.floatToRawIntBits(Float.intBitsToFloat(i6) / Float.intBitsToFloat(i5));
                    i5 = Float.floatToRawIntBits(Float.intBitsToFloat(i2) - Float.intBitsToFloat(i6));
                    ((api.androidx.constraintlayout.motion.widget.MotionController) o4).mStaggerOffset = Float.intBitsToFloat(i5);
                    i3 = i3 + 1;
                    block = 65; continue;
                case 70:
                    return;
            }
        }
    }

    /** toRect(Landroidx/constraintlayout/core/widgets/ConstraintWidget;)Landroid/graphics/Rect; */
    public static Object toRect(Object self, Object arg1) throws Throwable {
        Object o0 = null, o2 = null;
        int i1 = 0, i3 = 0, iA1 = 0;
        o0 = ((api.androidx.constraintlayout.motion.widget.MotionLayout) self).mTempRect;
        i1 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) arg1).getY();
        ((api.android.graphics.Rect) o0).top = i1;
        o0 = ((api.androidx.constraintlayout.motion.widget.MotionLayout) self).mTempRect;
        i1 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) arg1).getX();
        ((api.android.graphics.Rect) o0).left = i1;
        o0 = ((api.androidx.constraintlayout.motion.widget.MotionLayout) self).mTempRect;
        i1 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) arg1).getWidth();
        o2 = ((api.androidx.constraintlayout.motion.widget.MotionLayout) self).mTempRect;
        i3 = ((api.android.graphics.Rect) o2).left;
        i1 = i1 + i3;
        ((api.android.graphics.Rect) o0).right = i1;
        iA1 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) arg1).getHeight();
        o0 = ((api.androidx.constraintlayout.motion.widget.MotionLayout) self).mTempRect;
        i1 = ((api.android.graphics.Rect) o0).top;
        iA1 = iA1 + i1;
        ((api.android.graphics.Rect) o2).bottom = iA1;
        return o0;
    }

    /** willJump(FFF)Z */
    public static int willJump(float arg1, float arg2, float arg3) throws Throwable {
        int bits0 = Float.floatToRawIntBits(arg1);
        int bits1 = Float.floatToRawIntBits(arg2);
        int bits2 = Float.floatToRawIntBits(arg3);
        Object o0 = null, o2 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 0;
                    o0 = null;
                    i1 = bridge.Runtime.cmpl(Float.intBitsToFloat(bits0), Float.intBitsToFloat(i0));
                    i2 = 0;
                    o2 = null;
                    i3 = 1;
                    i4 = 0x40000000;
                    if (i1 <= 0) { block = 4; continue; }
                case 1:
                    i0 = Float.floatToRawIntBits(Float.intBitsToFloat(bits0) / Float.intBitsToFloat(bits2));
                    bits0 = Float.floatToRawIntBits(Float.intBitsToFloat(bits0) * Float.intBitsToFloat(i0));
                    bits2 = Float.floatToRawIntBits(Float.intBitsToFloat(bits2) * Float.intBitsToFloat(i0));
                    bits2 = Float.floatToRawIntBits(Float.intBitsToFloat(bits2) * Float.intBitsToFloat(i0));
                    bits2 = Float.floatToRawIntBits(Float.intBitsToFloat(bits2) / Float.intBitsToFloat(i4));
                    bits0 = Float.floatToRawIntBits(Float.intBitsToFloat(bits0) - Float.intBitsToFloat(bits2));
                    bits1 = Float.floatToRawIntBits(Float.intBitsToFloat(bits1) + Float.intBitsToFloat(bits0));
                    bits0 = 0x3f800000;
                    bits0 = bridge.Runtime.cmpl(Float.intBitsToFloat(bits1), Float.intBitsToFloat(bits0));
                    if (bits0 <= 0) { block = 3; continue; }
                case 2:
                    i2 = i3;
                case 3:
                    return i2;
                case 4:
                    i1 = Float.floatToRawIntBits(-Float.intBitsToFloat(bits0));
                    i1 = Float.floatToRawIntBits(Float.intBitsToFloat(i1) / Float.intBitsToFloat(bits2));
                    bits0 = Float.floatToRawIntBits(Float.intBitsToFloat(bits0) * Float.intBitsToFloat(i1));
                    bits2 = Float.floatToRawIntBits(Float.intBitsToFloat(bits2) * Float.intBitsToFloat(i1));
                    bits2 = Float.floatToRawIntBits(Float.intBitsToFloat(bits2) * Float.intBitsToFloat(i1));
                    bits2 = Float.floatToRawIntBits(Float.intBitsToFloat(bits2) / Float.intBitsToFloat(i4));
                    bits0 = Float.floatToRawIntBits(Float.intBitsToFloat(bits0) + Float.intBitsToFloat(bits2));
                    bits1 = Float.floatToRawIntBits(Float.intBitsToFloat(bits1) + Float.intBitsToFloat(bits0));
                    bits0 = bridge.Runtime.cmpg(Float.intBitsToFloat(bits1), Float.intBitsToFloat(i0));
                    if (bits0 >= 0) { block = 6; continue; }
                case 5:
                    i2 = i3;
                case 6:
                    return i2;
            }
        }
    }

    /** addTransitionListener(Landroidx/constraintlayout/motion/widget/MotionLayout$TransitionListener;)V */
    public static void addTransitionListener(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.constraintlayout.motion.widget.MotionLayout) self).mTransitionListeners;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    o0 = api.java.util.concurrent.CopyOnWriteArrayList.$allocate();
                    ((api.java.util.concurrent.CopyOnWriteArrayList) o0).$init();
                    ((api.androidx.constraintlayout.motion.widget.MotionLayout) self).mTransitionListeners = o0;
                case 2:
                    o0 = ((api.androidx.constraintlayout.motion.widget.MotionLayout) self).mTransitionListeners;
                    ((api.java.util.concurrent.CopyOnWriteArrayList) o0).add(arg1);
                    return;
            }
        }
    }

    /** animateTo(F)V */
    public static void animateTo(Object self, float arg1) throws Throwable {
        int bits1 = Float.floatToRawIntBits(arg1);
        Object o0 = null, o2 = null, oA1 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        long l2 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.constraintlayout.motion.widget.MotionLayout) self).mScene;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    i1 = Float.floatToRawIntBits(((api.androidx.constraintlayout.motion.widget.MotionLayout) self).mTransitionLastPosition);
                    i2 = Float.floatToRawIntBits(((api.androidx.constraintlayout.motion.widget.MotionLayout) self).mTransitionPosition);
                    i1 = bridge.Runtime.cmpl(Float.intBitsToFloat(i1), Float.intBitsToFloat(i2));
                    if (i1 == 0) { block = 5; continue; }
                case 3:
                    i1 = ((api.androidx.constraintlayout.motion.widget.MotionLayout) self).mTransitionInstantly;
                    if (i1 == 0) { block = 5; continue; }
                case 4:
                    ((api.androidx.constraintlayout.motion.widget.MotionLayout) self).mTransitionLastPosition = Float.intBitsToFloat(i2);
                case 5:
                    i1 = Float.floatToRawIntBits(((api.androidx.constraintlayout.motion.widget.MotionLayout) self).mTransitionLastPosition);
                    i2 = bridge.Runtime.cmpl(Float.intBitsToFloat(i1), Float.intBitsToFloat(bits1));
                    if (i2 != 0) { block = 7; continue; }
                case 6:
                    return;
                case 7:
                    i2 = 0;
                    o2 = null;
                    ((api.androidx.constraintlayout.motion.widget.MotionLayout) self).mTemporalInterpolator = i2;
                    ((api.androidx.constraintlayout.motion.widget.MotionLayout) self).mTransitionGoalPosition = Float.intBitsToFloat(bits1);
                    bits1 = ((api.androidx.constraintlayout.motion.widget.MotionScene) o0).getDuration();
                    bits1 = Float.floatToRawIntBits((float) bits1);
                    i0 = 0x447a0000;
                    bits1 = Float.floatToRawIntBits(Float.intBitsToFloat(bits1) / Float.intBitsToFloat(i0));
                    ((api.androidx.constraintlayout.motion.widget.MotionLayout) self).mTransitionDuration = Float.intBitsToFloat(bits1);
                    bits1 = Float.floatToRawIntBits(((api.androidx.constraintlayout.motion.widget.MotionLayout) self).mTransitionGoalPosition);
                    ((api.androidx.constraintlayout.motion.widget.MotionLayout) self).setProgress(Float.intBitsToFloat(bits1));
                    bits1 = 0;
                    oA1 = null;
                    ((api.androidx.constraintlayout.motion.widget.MotionLayout) self).mInterpolator = oA1;
                    oA1 = ((api.androidx.constraintlayout.motion.widget.MotionLayout) self).mScene;
                    oA1 = ((api.androidx.constraintlayout.motion.widget.MotionScene) oA1).getInterpolator();
                    ((api.androidx.constraintlayout.motion.widget.MotionLayout) self).mProgressInterpolator = oA1;
                    ((api.androidx.constraintlayout.motion.widget.MotionLayout) self).mTransitionInstantly = i2;
                    l2 = ((api.androidx.constraintlayout.motion.widget.MotionLayout) self).getNanoTime();
                    ((api.androidx.constraintlayout.motion.widget.MotionLayout) self).mAnimationStartTime = l2;
                    bits1 = 1;
                    ((api.androidx.constraintlayout.motion.widget.MotionLayout) self).mInTransition = bits1;
                    ((api.androidx.constraintlayout.motion.widget.MotionLayout) self).mTransitionPosition = Float.intBitsToFloat(i1);
                    ((api.androidx.constraintlayout.motion.widget.MotionLayout) self).mTransitionLastPosition = Float.intBitsToFloat(i1);
                    ((api.android.view.View) self).invalidate();
                    return;
            }
        }
    }

    /** applyViewTransition(ILandroidx/constraintlayout/motion/widget/MotionController;)Z */
    public static int applyViewTransition(Object self, int arg1, Object arg2) throws Throwable {
        Object o0 = null, oA1 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.constraintlayout.motion.widget.MotionLayout) self).mScene;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    arg1 = ((api.androidx.constraintlayout.motion.widget.MotionScene) o0).applyViewTransition(arg1, arg2);
                    return arg1;
                case 2:
                    arg1 = 0;
                    oA1 = null;
                    return arg1;
            }
        }
    }

    /** cloneConstraintSet(I)Landroidx/constraintlayout/widget/ConstraintSet; */
    public static Object cloneConstraintSet(Object self, int arg1) throws Throwable {
        Object o0 = null, oA1 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.constraintlayout.motion.widget.MotionLayout) self).mScene;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    arg1 = 0;
                    oA1 = null;
                    return oA1;
                case 2:
                    oA1 = ((api.androidx.constraintlayout.motion.widget.MotionScene) o0).getConstraintSet(arg1);
                    o0 = api.androidx.constraintlayout.widget.ConstraintSet.$allocate();
                    ((api.androidx.constraintlayout.widget.ConstraintSet) o0).$init();
                    ((api.androidx.constraintlayout.widget.ConstraintSet) o0).$clone$2(oA1);
                    return o0;
            }
        }
    }

    /** disableAutoTransition(Z)V */
    public static void disableAutoTransition(Object self, int arg1) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.constraintlayout.motion.widget.MotionLayout) self).mScene;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    ((api.androidx.constraintlayout.motion.widget.MotionScene) o0).disableAutoTransition(arg1);
                    return;
            }
        }
    }

    /** dispatchDraw(Landroid/graphics/Canvas;)V */
    public static void dispatchDraw(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o4 = null, o5 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0;
        long l3 = 0L, l5 = 0L, l7 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.constraintlayout.motion.widget.MotionLayout) self).mDecoratorsHelpers;
                    if (o0 == null) { block = 4; continue; }
                case 1:
                    o0 = ((api.java.util.ArrayList) o0).iterator();
                case 2:
                    i1 = ((api.java.util.Iterator) o0).hasNext();
                    if (i1 == 0) { block = 4; continue; }
                case 3:
                    o1 = ((api.java.util.Iterator) o0).next();
                    o1 = bridge.Runtime.cast(o1, api.androidx.constraintlayout.motion.widget.MotionHelper.class);
                    ((api.androidx.constraintlayout.motion.widget.MotionHelper) o1).onPreDraw(arg1);
                    block = 2; continue;
                case 4:
                    i0 = 0;
                    o0 = null;
                    ((api.androidx.constraintlayout.motion.widget.MotionLayout) self).evaluate(i0);
                    o1 = ((api.androidx.constraintlayout.motion.widget.MotionLayout) self).mScene;
                    if (o1 == null) { block = 7; continue; }
                case 5:
                    o1 = ((api.androidx.constraintlayout.motion.widget.MotionScene) o1).mViewTransitionController;
                    if (o1 == null) { block = 7; continue; }
                case 6:
                    ((api.androidx.constraintlayout.motion.widget.ViewTransitionController) o1).animate();
                case 7:
                    ((api.androidx.constraintlayout.widget.ConstraintLayout) self).$parent$dispatchDraw(arg1);
                    o1 = ((api.androidx.constraintlayout.motion.widget.MotionLayout) self).mScene;
                    if (o1 != null) { block = 9; continue; }
                case 8:
                    return;
                case 9:
                    i1 = ((api.androidx.constraintlayout.motion.widget.MotionLayout) self).mDebugPath;
                    i2 = 1;
                    i1 = i1 & i2;
                    if (i1 != i2) { block = 19; continue; }
                case 10:
                    i1 = ((api.android.view.View) self).isInEditMode();
                    if (i1 != 0) { block = 19; continue; }
                case 11:
                    i1 = ((api.androidx.constraintlayout.motion.widget.MotionLayout) self).mFrames;
                    i1 = i1 + i2;
                    ((api.androidx.constraintlayout.motion.widget.MotionLayout) self).mFrames = i1;
                    l3 = ((api.androidx.constraintlayout.motion.widget.MotionLayout) self).getNanoTime();
                    l5 = ((api.androidx.constraintlayout.motion.widget.MotionLayout) self).mLastDrawTime;
                    l7 = -1L;
                    i1 = Long.compare(l5, l7);
                    if (i1 == 0) { block = 14; continue; }
                case 12:
                    l5 = l3 - l5;
                    l7 = 200000000L;
                    i1 = Long.compare(l5, l7);
                    if (i1 <= 0) { block = 15; continue; }
                case 13:
                    i1 = ((api.androidx.constraintlayout.motion.widget.MotionLayout) self).mFrames;
                    i1 = Float.floatToRawIntBits((float) i1);
                    i5 = Float.floatToRawIntBits((float) l5);
                    i6 = 0x3089705f;
                    i5 = Float.floatToRawIntBits(Float.intBitsToFloat(i5) * Float.intBitsToFloat(i6));
                    i1 = Float.floatToRawIntBits(Float.intBitsToFloat(i1) / Float.intBitsToFloat(i5));
                    i5 = 0x42c80000;
                    i1 = Float.floatToRawIntBits(Float.intBitsToFloat(i1) * Float.intBitsToFloat(i5));
                    i1 = (int) Float.intBitsToFloat(i1);
                    i1 = Float.floatToRawIntBits((float) i1);
                    i1 = Float.floatToRawIntBits(Float.intBitsToFloat(i1) / Float.intBitsToFloat(i5));
                    ((api.androidx.constraintlayout.motion.widget.MotionLayout) self).mLastFps = Float.intBitsToFloat(i1);
                    ((api.androidx.constraintlayout.motion.widget.MotionLayout) self).mFrames = i0;
                    ((api.androidx.constraintlayout.motion.widget.MotionLayout) self).mLastDrawTime = l3;
                    block = 15; continue;
                case 14:
                    ((api.androidx.constraintlayout.motion.widget.MotionLayout) self).mLastDrawTime = l3;
                case 15:
                    o0 = api.android.graphics.Paint.$allocate();
                    ((api.android.graphics.Paint) o0).$init();
                    i1 = 0x42280000;
                    ((api.android.graphics.Paint) o0).setTextSize(Float.intBitsToFloat(i1));
                    i1 = Float.floatToRawIntBits(((api.androidx.constraintlayout.motion.widget.MotionLayout) self).getProgress());
                    i3 = 0x447a0000;
                    i1 = Float.floatToRawIntBits(Float.intBitsToFloat(i1) * Float.intBitsToFloat(i3));
                    i1 = (int) Float.intBitsToFloat(i1);
                    i1 = Float.floatToRawIntBits((float) i1);
                    i3 = 0x41200000;
                    i1 = Float.floatToRawIntBits(Float.intBitsToFloat(i1) / Float.intBitsToFloat(i3));
                    o4 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o4).$init();
                    i5 = Float.floatToRawIntBits(((api.androidx.constraintlayout.motion.widget.MotionLayout) self).mLastFps);
                    ((api.java.lang.StringBuilder) o4).append(Float.intBitsToFloat(i5));
                    o5 = " fps ";
                    ((api.java.lang.StringBuilder) o4).append(o5);
                    i5 = ((api.androidx.constraintlayout.motion.widget.MotionLayout) self).mBeginState;
                    o5 = api.androidx.constraintlayout.motion.widget.Debug.getState(self, i5);
                    ((api.java.lang.StringBuilder) o4).append(o5);
                    o5 = " -> ";
                    ((api.java.lang.StringBuilder) o4).append(o5);
                    o4 = ((api.java.lang.StringBuilder) o4).$toString();
                    o5 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o5).$init();
                    ((api.java.lang.StringBuilder) o5).append(o4);
                    i4 = ((api.androidx.constraintlayout.motion.widget.MotionLayout) self).mEndState;
                    o4 = api.androidx.constraintlayout.motion.widget.Debug.getState(self, i4);
                    ((api.java.lang.StringBuilder) o5).append(o4);
                    o4 = " (progress: ";
                    ((api.java.lang.StringBuilder) o5).append(o4);
                    ((api.java.lang.StringBuilder) o5).append(Float.intBitsToFloat(i1));
                    o1 = " ) state=";
                    ((api.java.lang.StringBuilder) o5).append(o1);
                    i1 = ((api.androidx.constraintlayout.motion.widget.MotionLayout) self).mCurrentState;
                    i4 = -1;
                    if (i1 != i4) { block = 17; continue; }
                case 16:
                    o1 = "undefined";
                    block = 18; continue;
                case 17:
                    o1 = api.androidx.constraintlayout.motion.widget.Debug.getState(self, i1);
                case 18:
                    ((api.java.lang.StringBuilder) o5).append(o1);
                    o1 = ((api.java.lang.StringBuilder) o5).$toString();
                    i4 = -16777216;
                    ((api.android.graphics.Paint) o0).setColor(i4);
                    i4 = ((api.android.view.View) self).getHeight();
                    i4 = i4 + -29;
                    i4 = Float.floatToRawIntBits((float) i4);
                    i5 = 0x41300000;
                    ((api.android.graphics.Canvas) arg1).drawText(o1, Float.intBitsToFloat(i5), Float.intBitsToFloat(i4), o0);
                    i4 = -7864184;
                    ((api.android.graphics.Paint) o0).setColor(i4);
                    i4 = ((api.android.view.View) self).getHeight();
                    i4 = i4 + -30;
                    i4 = Float.floatToRawIntBits((float) i4);
                    ((api.android.graphics.Canvas) arg1).drawText(o1, Float.intBitsToFloat(i3), Float.intBitsToFloat(i4), o0);
                case 19:
                    i0 = ((api.androidx.constraintlayout.motion.widget.MotionLayout) self).mDebugPath;
                    if (i0 <= i2) { block = 23; continue; }
                case 20:
                    o0 = ((api.androidx.constraintlayout.motion.widget.MotionLayout) self).mDevModeDraw;
                    if (o0 != null) { block = 22; continue; }
                case 21:
                    o0 = api.androidx.constraintlayout.motion.widget.MotionLayout$DevModeDraw.$allocate();
                    ((api.androidx.constraintlayout.motion.widget.MotionLayout$DevModeDraw) o0).$init(self);
                    ((api.androidx.constraintlayout.motion.widget.MotionLayout) self).mDevModeDraw = o0;
                case 22:
                    o0 = ((api.androidx.constraintlayout.motion.widget.MotionLayout) self).mDevModeDraw;
                    o1 = ((api.androidx.constraintlayout.motion.widget.MotionLayout) self).mFrameArrayList;
                    o2 = ((api.androidx.constraintlayout.motion.widget.MotionLayout) self).mScene;
                    i2 = ((api.androidx.constraintlayout.motion.widget.MotionScene) o2).getDuration();
                    i3 = ((api.androidx.constraintlayout.motion.widget.MotionLayout) self).mDebugPath;
                    ((api.androidx.constraintlayout.motion.widget.MotionLayout$DevModeDraw) o0).draw(arg1, o1, i2, i3);
                case 23:
                    o0 = ((api.androidx.constraintlayout.motion.widget.MotionLayout) self).mDecoratorsHelpers;
                    if (o0 == null) { block = 27; continue; }
                case 24:
                    o0 = ((api.java.util.ArrayList) o0).iterator();
                case 25:
                    i1 = ((api.java.util.Iterator) o0).hasNext();
                    if (i1 == 0) { block = 27; continue; }
                case 26:
                    o1 = ((api.java.util.Iterator) o0).next();
                    o1 = bridge.Runtime.cast(o1, api.androidx.constraintlayout.motion.widget.MotionHelper.class);
                    ((api.androidx.constraintlayout.motion.widget.MotionHelper) o1).onPostDraw(arg1);
                    block = 25; continue;
                case 27:
                    return;
            }
        }
    }

    /** enableTransition(IZ)V */
    public static void enableTransition(Object self, int arg1, int arg2) throws Throwable {
        Object o0 = null, oA1 = null, oA2 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    oA1 = ((api.androidx.constraintlayout.motion.widget.MotionLayout) self).getTransition(arg1);
                    if (arg2 == 0) { block = 2; continue; }
                case 1:
                    arg2 = 1;
                    ((api.androidx.constraintlayout.motion.widget.MotionScene$Transition) oA1).setEnabled(arg2);
                    return;
                case 2:
                    oA2 = ((api.androidx.constraintlayout.motion.widget.MotionLayout) self).mScene;
                    o0 = ((api.androidx.constraintlayout.motion.widget.MotionScene) oA2).mCurrentTransition;
                    if (oA1 != o0) { block = 7; continue; }
                case 3:
                    i0 = ((api.androidx.constraintlayout.motion.widget.MotionLayout) self).mCurrentState;
                    oA2 = ((api.androidx.constraintlayout.motion.widget.MotionScene) oA2).getTransitionsWithState(i0);
                    oA2 = ((api.java.util.List) oA2).iterator();
                case 4:
                    i0 = ((api.java.util.Iterator) oA2).hasNext();
                    if (i0 == 0) { block = 7; continue; }
                case 5:
                    o0 = ((api.java.util.Iterator) oA2).next();
                    o0 = bridge.Runtime.cast(o0, api.androidx.constraintlayout.motion.widget.MotionScene$Transition.class);
                    i1 = ((api.androidx.constraintlayout.motion.widget.MotionScene$Transition) o0).isEnabled();
                    if (i1 == 0) { block = 4; continue; }
                case 6:
                    oA2 = ((api.androidx.constraintlayout.motion.widget.MotionLayout) self).mScene;
                    ((api.androidx.constraintlayout.motion.widget.MotionScene) oA2).mCurrentTransition = o0;
                case 7:
                    arg2 = 0;
                    oA2 = null;
                    ((api.androidx.constraintlayout.motion.widget.MotionScene$Transition) oA1).setEnabled(arg2);
                    return;
            }
        }
    }

    /** enableViewTransition(IZ)V */
    public static void enableViewTransition(Object self, int arg1, int arg2) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.constraintlayout.motion.widget.MotionLayout) self).mScene;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    ((api.androidx.constraintlayout.motion.widget.MotionScene) o0).enableViewTransition(arg1, arg2);
                case 2:
                    return;
            }
        }
    }

    /** endTrigger(Z)V */
    public static void endTrigger(Object self, int arg1) throws Throwable {
        Object o1 = null, o2 = null, o3 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.android.view.ViewGroup) self).getChildCount();
                    i1 = 0;
                    o1 = null;
                case 1:
                    if (i1 >= i0) { block = 5; continue; }
                case 2:
                    o2 = ((api.android.view.ViewGroup) self).getChildAt(i1);
                    o3 = ((api.androidx.constraintlayout.motion.widget.MotionLayout) self).mFrameArrayList;
                    o2 = ((api.java.util.HashMap) o3).get(o2);
                    o2 = bridge.Runtime.cast(o2, api.androidx.constraintlayout.motion.widget.MotionController.class);
                    if (o2 == null) { block = 4; continue; }
                case 3:
                    ((api.androidx.constraintlayout.motion.widget.MotionController) o2).endTrigger(arg1);
                case 4:
                    i1 = i1 + 1;
                    block = 1; continue;
                case 5:
                    return;
            }
        }
    }

    /** evaluate(Z)V */
    public static void evaluate(Object self, int arg1) throws Throwable {
        Object o0 = null, o2 = null, o3 = null, o4 = null, o5 = null, o7 = null, o8 = null, o9 = null, o10 = null, o11 = null, o15 = null, o16 = null, o17 = null, o21 = null;
        int i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0, i8 = 0, i9 = 0, i10 = 0, i11 = 0, i12 = 0, i13 = 0, i14 = 0, i15 = 0, i18 = 0;
        long l1 = 0L, l3 = 0L, l4 = 0L, l8 = 0L, l12 = 0L, l19 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = self;
                    l1 = ((api.androidx.constraintlayout.motion.widget.MotionLayout) o0).mTransitionLastTime;
                    l3 = -1L;
                    i1 = Long.compare(l1, l3);
                    if (i1 != 0) { block = 2; continue; }
                case 1:
                    l1 = ((api.androidx.constraintlayout.motion.widget.MotionLayout) self).getNanoTime();
                    ((api.androidx.constraintlayout.motion.widget.MotionLayout) o0).mTransitionLastTime = l1;
                case 2:
                    i1 = Float.floatToRawIntBits(((api.androidx.constraintlayout.motion.widget.MotionLayout) o0).mTransitionLastPosition);
                    i2 = 0;
                    o2 = null;
                    i3 = bridge.Runtime.cmpl(Float.intBitsToFloat(i1), Float.intBitsToFloat(i2));
                    i4 = -1;
                    i5 = 0x3f800000;
                    if (i3 <= 0) { block = 5; continue; }
                case 3:
                    i3 = bridge.Runtime.cmpg(Float.intBitsToFloat(i1), Float.intBitsToFloat(i5));
                    if (i3 >= 0) { block = 5; continue; }
                case 4:
                    ((api.androidx.constraintlayout.motion.widget.MotionLayout) o0).mCurrentState = i4;
                case 5:
                    i3 = ((api.androidx.constraintlayout.motion.widget.MotionLayout) o0).mKeepAnimating;
                    i6 = 1;
                    i7 = 0;
                    o7 = null;
                    if (i3 != 0) { block = 9; continue; }
                case 6:
                    i3 = ((api.androidx.constraintlayout.motion.widget.MotionLayout) o0).mInTransition;
                    if (i3 == 0) { block = 101; continue; }
                case 7:
                    if (arg1 != 0) { block = 9; continue; }
                case 8:
                    i3 = Float.floatToRawIntBits(((api.androidx.constraintlayout.motion.widget.MotionLayout) o0).mTransitionGoalPosition);
                    i3 = bridge.Runtime.cmpl(Float.intBitsToFloat(i3), Float.intBitsToFloat(i1));
                    if (i3 == 0) { block = 101; continue; }
                case 9:
                    i3 = Float.floatToRawIntBits(((api.androidx.constraintlayout.motion.widget.MotionLayout) o0).mTransitionGoalPosition);
                    i3 = Float.floatToRawIntBits(Float.intBitsToFloat(i3) - Float.intBitsToFloat(i1));
                    i1 = Float.floatToRawIntBits(api.java.lang.Math.signum(Float.intBitsToFloat(i3)));
                    l8 = ((api.androidx.constraintlayout.motion.widget.MotionLayout) self).getNanoTime();
                    o3 = ((api.androidx.constraintlayout.motion.widget.MotionLayout) o0).mInterpolator;
                    i10 = (o3 instanceof api.androidx.constraintlayout.motion.widget.MotionInterpolator ? 1 : 0);
                    i11 = 0x3089705f;
                    if (i10 != 0) { block = 11; continue; }
                case 10:
                    l12 = ((api.androidx.constraintlayout.motion.widget.MotionLayout) o0).mTransitionLastTime;
                    l12 = l8 - l12;
                    i10 = Float.floatToRawIntBits((float) l12);
                    i10 = Float.floatToRawIntBits(Float.intBitsToFloat(i10) * Float.intBitsToFloat(i1));
                    i10 = Float.floatToRawIntBits(Float.intBitsToFloat(i10) * Float.intBitsToFloat(i11));
                    i12 = Float.floatToRawIntBits(((api.androidx.constraintlayout.motion.widget.MotionLayout) o0).mTransitionDuration);
                    i10 = Float.floatToRawIntBits(Float.intBitsToFloat(i10) / Float.intBitsToFloat(i12));
                    block = 12; continue;
                case 11:
                    i10 = i2;
                case 12:
                    i12 = Float.floatToRawIntBits(((api.androidx.constraintlayout.motion.widget.MotionLayout) o0).mTransitionLastPosition);
                    i12 = Float.floatToRawIntBits(Float.intBitsToFloat(i12) + Float.intBitsToFloat(i10));
                    i13 = ((api.androidx.constraintlayout.motion.widget.MotionLayout) o0).mTransitionInstantly;
                    if (i13 == 0) { block = 14; continue; }
                case 13:
                    i12 = Float.floatToRawIntBits(((api.androidx.constraintlayout.motion.widget.MotionLayout) o0).mTransitionGoalPosition);
                case 14:
                    i13 = bridge.Runtime.cmpl(Float.intBitsToFloat(i1), Float.intBitsToFloat(i2));
                    if (i13 <= 0) { block = 16; continue; }
                case 15:
                    i14 = Float.floatToRawIntBits(((api.androidx.constraintlayout.motion.widget.MotionLayout) o0).mTransitionGoalPosition);
                    i14 = bridge.Runtime.cmpl(Float.intBitsToFloat(i12), Float.intBitsToFloat(i14));
                    if (i14 >= 0) { block = 18; continue; }
                case 16:
                    i14 = bridge.Runtime.cmpg(Float.intBitsToFloat(i1), Float.intBitsToFloat(i2));
                    if (i14 > 0) { block = 19; continue; }
                case 17:
                    i14 = Float.floatToRawIntBits(((api.androidx.constraintlayout.motion.widget.MotionLayout) o0).mTransitionGoalPosition);
                    i14 = bridge.Runtime.cmpg(Float.intBitsToFloat(i12), Float.intBitsToFloat(i14));
                    if (i14 > 0) { block = 19; continue; }
                case 18:
                    i12 = Float.floatToRawIntBits(((api.androidx.constraintlayout.motion.widget.MotionLayout) o0).mTransitionGoalPosition);
                    ((api.androidx.constraintlayout.motion.widget.MotionLayout) o0).mInTransition = i7;
                    i14 = i6;
                    block = 20; continue;
                case 19:
                    i14 = i7;
                case 20:
                    ((api.androidx.constraintlayout.motion.widget.MotionLayout) o0).mTransitionLastPosition = Float.intBitsToFloat(i12);
                    ((api.androidx.constraintlayout.motion.widget.MotionLayout) o0).mTransitionPosition = Float.intBitsToFloat(i12);
                    ((api.androidx.constraintlayout.motion.widget.MotionLayout) o0).mTransitionLastTime = l8;
                    i15 = 0x3727c5ac;
                    if (o3 == null) { block = 44; continue; }
                case 21:
                    if (i14 != 0) { block = 44; continue; }
                case 22:
                    i14 = ((api.androidx.constraintlayout.motion.widget.MotionLayout) o0).mTemporalInterpolator;
                    if (i14 == 0) { block = 39; continue; }
                case 23:
                    l4 = ((api.androidx.constraintlayout.motion.widget.MotionLayout) o0).mAnimationStartTime;
                    l4 = l8 - l4;
                    i4 = Float.floatToRawIntBits((float) l4);
                    i4 = Float.floatToRawIntBits(Float.intBitsToFloat(i4) * Float.intBitsToFloat(i11));
                    i3 = Float.floatToRawIntBits(((api.android.animation.TimeInterpolator) o3).getInterpolation(Float.intBitsToFloat(i4)));
                    o4 = ((api.androidx.constraintlayout.motion.widget.MotionLayout) o0).mInterpolator;
                    o5 = ((api.androidx.constraintlayout.motion.widget.MotionLayout) o0).mStopLogic;
                    i10 = 2;
                    if (o4 != o5) { block = 27; continue; }
                case 24:
                    i4 = ((api.androidx.constraintlayout.motion.utils.StopLogic) o5).isStopped();
                    if (i4 == 0) { block = 26; continue; }
                case 25:
                    i4 = i10;
                    block = 28; continue;
                case 26:
                    i4 = i6;
                    block = 28; continue;
                case 27:
                    i4 = i7;
                case 28:
                    ((api.androidx.constraintlayout.motion.widget.MotionLayout) o0).mTransitionLastPosition = Float.intBitsToFloat(i3);
                    ((api.androidx.constraintlayout.motion.widget.MotionLayout) o0).mTransitionLastTime = l8;
                    o5 = ((api.androidx.constraintlayout.motion.widget.MotionLayout) o0).mInterpolator;
                    i8 = (o5 instanceof api.androidx.constraintlayout.motion.widget.MotionInterpolator ? 1 : 0);
                    if (i8 == 0) { block = 38; continue; }
                case 29:
                    o5 = bridge.Runtime.cast(o5, api.androidx.constraintlayout.motion.widget.MotionInterpolator.class);
                    i5 = Float.floatToRawIntBits(((api.androidx.constraintlayout.motion.widget.MotionInterpolator) o5).getVelocity());
                    ((api.androidx.constraintlayout.motion.widget.MotionLayout) o0).mLastVelocity = Float.intBitsToFloat(i5);
                    i8 = Float.floatToRawIntBits(api.java.lang.Math.abs(Float.intBitsToFloat(i5)));
                    i9 = Float.floatToRawIntBits(((api.androidx.constraintlayout.motion.widget.MotionLayout) o0).mTransitionDuration);
                    i8 = Float.floatToRawIntBits(Float.intBitsToFloat(i8) * Float.intBitsToFloat(i9));
                    i8 = bridge.Runtime.cmpg(Float.intBitsToFloat(i8), Float.intBitsToFloat(i15));
                    if (i8 > 0) { block = 32; continue; }
                case 30:
                    if (i4 != i10) { block = 32; continue; }
                case 31:
                    ((api.androidx.constraintlayout.motion.widget.MotionLayout) o0).mInTransition = i7;
                case 32:
                    i8 = bridge.Runtime.cmpl(Float.intBitsToFloat(i5), Float.intBitsToFloat(i2));
                    if (i8 <= 0) { block = 35; continue; }
                case 33:
                    i8 = 0x3f800000;
                    i9 = bridge.Runtime.cmpl(Float.intBitsToFloat(i3), Float.intBitsToFloat(i8));
                    if (i9 < 0) { block = 35; continue; }
                case 34:
                    ((api.androidx.constraintlayout.motion.widget.MotionLayout) o0).mTransitionLastPosition = Float.intBitsToFloat(i8);
                    ((api.androidx.constraintlayout.motion.widget.MotionLayout) o0).mInTransition = i7;
                    i3 = 0x3f800000;
                case 35:
                    i5 = bridge.Runtime.cmpg(Float.intBitsToFloat(i5), Float.intBitsToFloat(i2));
                    if (i5 >= 0) { block = 38; continue; }
                case 36:
                    i5 = bridge.Runtime.cmpg(Float.intBitsToFloat(i3), Float.intBitsToFloat(i2));
                    if (i5 > 0) { block = 38; continue; }
                case 37:
                    ((api.androidx.constraintlayout.motion.widget.MotionLayout) o0).mTransitionLastPosition = Float.intBitsToFloat(i2);
                    ((api.androidx.constraintlayout.motion.widget.MotionLayout) o0).mInTransition = i7;
                    i12 = i2;
                    block = 45; continue;
                case 38:
                    i12 = i3;
                    block = 45; continue;
                case 39:
                    i3 = Float.floatToRawIntBits(((api.android.animation.TimeInterpolator) o3).getInterpolation(Float.intBitsToFloat(i12)));
                    o4 = ((api.androidx.constraintlayout.motion.widget.MotionLayout) o0).mInterpolator;
                    i5 = (o4 instanceof api.androidx.constraintlayout.motion.widget.MotionInterpolator ? 1 : 0);
                    if (i5 == 0) { block = 41; continue; }
                case 40:
                    o4 = bridge.Runtime.cast(o4, api.androidx.constraintlayout.motion.widget.MotionInterpolator.class);
                    i4 = Float.floatToRawIntBits(((api.androidx.constraintlayout.motion.widget.MotionInterpolator) o4).getVelocity());
                    ((api.androidx.constraintlayout.motion.widget.MotionLayout) o0).mLastVelocity = Float.intBitsToFloat(i4);
                    block = 42; continue;
                case 41:
                    i12 = Float.floatToRawIntBits(Float.intBitsToFloat(i12) + Float.intBitsToFloat(i10));
                    i4 = Float.floatToRawIntBits(((api.android.animation.TimeInterpolator) o4).getInterpolation(Float.intBitsToFloat(i12)));
                    i4 = Float.floatToRawIntBits(Float.intBitsToFloat(i4) - Float.intBitsToFloat(i3));
                    i4 = Float.floatToRawIntBits(Float.intBitsToFloat(i4) * Float.intBitsToFloat(i1));
                    i4 = Float.floatToRawIntBits(Float.intBitsToFloat(i4) / Float.intBitsToFloat(i10));
                    ((api.androidx.constraintlayout.motion.widget.MotionLayout) o0).mLastVelocity = Float.intBitsToFloat(i4);
                case 42:
                    i12 = i3;
                case 43:
                    i4 = i7;
                    block = 45; continue;
                case 44:
                    ((api.androidx.constraintlayout.motion.widget.MotionLayout) o0).mLastVelocity = Float.intBitsToFloat(i10);
                    block = 43; continue;
                case 45:
                    i3 = Float.floatToRawIntBits(((api.androidx.constraintlayout.motion.widget.MotionLayout) o0).mLastVelocity);
                    i3 = Float.floatToRawIntBits(api.java.lang.Math.abs(Float.intBitsToFloat(i3)));
                    i3 = bridge.Runtime.cmpl(Float.intBitsToFloat(i3), Float.intBitsToFloat(i15));
                    if (i3 <= 0) { block = 47; continue; }
                case 46:
                    o3 = api.androidx.constraintlayout.motion.widget.MotionLayout$TransitionState.MOVING;
                    ((api.androidx.constraintlayout.motion.widget.MotionLayout) o0).setState(o3);
                case 47:
                    if (i4 == i6) { block = 56; continue; }
                case 48:
                    if (i13 <= 0) { block = 50; continue; }
                case 49:
                    i3 = Float.floatToRawIntBits(((api.androidx.constraintlayout.motion.widget.MotionLayout) o0).mTransitionGoalPosition);
                    i3 = bridge.Runtime.cmpl(Float.intBitsToFloat(i12), Float.intBitsToFloat(i3));
                    if (i3 >= 0) { block = 52; continue; }
                case 50:
                    i3 = bridge.Runtime.cmpg(Float.intBitsToFloat(i1), Float.intBitsToFloat(i2));
                    if (i3 > 0) { block = 53; continue; }
                case 51:
                    i3 = Float.floatToRawIntBits(((api.androidx.constraintlayout.motion.widget.MotionLayout) o0).mTransitionGoalPosition);
                    i3 = bridge.Runtime.cmpg(Float.intBitsToFloat(i12), Float.intBitsToFloat(i3));
                    if (i3 > 0) { block = 53; continue; }
                case 52:
                    i12 = Float.floatToRawIntBits(((api.androidx.constraintlayout.motion.widget.MotionLayout) o0).mTransitionGoalPosition);
                    ((api.androidx.constraintlayout.motion.widget.MotionLayout) o0).mInTransition = i7;
                case 53:
                    i3 = 0x3f800000;
                    i4 = bridge.Runtime.cmpl(Float.intBitsToFloat(i12), Float.intBitsToFloat(i3));
                    if (i4 >= 0) { block = 55; continue; }
                case 54:
                    i3 = bridge.Runtime.cmpg(Float.intBitsToFloat(i12), Float.intBitsToFloat(i2));
                    if (i3 > 0) { block = 56; continue; }
                case 55:
                    ((api.androidx.constraintlayout.motion.widget.MotionLayout) o0).mInTransition = i7;
                    o3 = api.androidx.constraintlayout.motion.widget.MotionLayout$TransitionState.FINISHED;
                    ((api.androidx.constraintlayout.motion.widget.MotionLayout) o0).setState(o3);
                case 56:
                    i3 = ((api.android.view.ViewGroup) self).getChildCount();
                    ((api.androidx.constraintlayout.motion.widget.MotionLayout) o0).mKeepAnimating = i7;
                    l4 = ((api.androidx.constraintlayout.motion.widget.MotionLayout) self).getNanoTime();
                    ((api.androidx.constraintlayout.motion.widget.MotionLayout) o0).mPostInterpolationPosition = Float.intBitsToFloat(i12);
                    o8 = ((api.androidx.constraintlayout.motion.widget.MotionLayout) o0).mProgressInterpolator;
                    if (o8 != null) { block = 58; continue; }
                case 57:
                    i8 = i12;
                    block = 59; continue;
                case 58:
                    i8 = Float.floatToRawIntBits(((api.android.animation.TimeInterpolator) o8).getInterpolation(Float.intBitsToFloat(i12)));
                case 59:
                    o9 = ((api.androidx.constraintlayout.motion.widget.MotionLayout) o0).mProgressInterpolator;
                    if (o9 == null) { block = 61; continue; }
                case 60:
                    i10 = Float.floatToRawIntBits(((api.androidx.constraintlayout.motion.widget.MotionLayout) o0).mTransitionDuration);
                    i10 = Float.floatToRawIntBits(Float.intBitsToFloat(i1) / Float.intBitsToFloat(i10));
                    i10 = Float.floatToRawIntBits(Float.intBitsToFloat(i10) + Float.intBitsToFloat(i12));
                    i9 = Float.floatToRawIntBits(((api.android.animation.TimeInterpolator) o9).getInterpolation(Float.intBitsToFloat(i10)));
                    ((api.androidx.constraintlayout.motion.widget.MotionLayout) o0).mLastVelocity = Float.intBitsToFloat(i9);
                    o10 = ((api.androidx.constraintlayout.motion.widget.MotionLayout) o0).mProgressInterpolator;
                    i10 = Float.floatToRawIntBits(((api.android.animation.TimeInterpolator) o10).getInterpolation(Float.intBitsToFloat(i12)));
                    i9 = Float.floatToRawIntBits(Float.intBitsToFloat(i9) - Float.intBitsToFloat(i10));
                    ((api.androidx.constraintlayout.motion.widget.MotionLayout) o0).mLastVelocity = Float.intBitsToFloat(i9);
                case 61:
                    i9 = i7;
                case 62:
                    if (i9 >= i3) { block = 66; continue; }
                case 63:
                    o10 = ((api.android.view.ViewGroup) o0).getChildAt(i9);
                    o11 = ((api.androidx.constraintlayout.motion.widget.MotionLayout) o0).mFrameArrayList;
                    o11 = ((api.java.util.HashMap) o11).get(o10);
                    o16 = o11;
                    o16 = bridge.Runtime.cast(o16, api.androidx.constraintlayout.motion.widget.MotionController.class);
                    if (o16 == null) { block = 65; continue; }
                case 64:
                    i11 = ((api.androidx.constraintlayout.motion.widget.MotionLayout) o0).mKeepAnimating;
                    o15 = ((api.androidx.constraintlayout.motion.widget.MotionLayout) o0).mKeyCache;
                    o17 = o10;
                    i18 = i8;
                    l19 = l4;
                    o21 = o15;
                    i10 = ((api.androidx.constraintlayout.motion.widget.MotionController) o16).interpolate(o17, Float.intBitsToFloat(i18), l19, o21);
                    i10 = i10 | i11;
                    ((api.androidx.constraintlayout.motion.widget.MotionLayout) o0).mKeepAnimating = i10;
                case 65:
                    i9 = i9 + 1;
                    block = 62; continue;
                case 66:
                    if (i13 <= 0) { block = 68; continue; }
                case 67:
                    i3 = Float.floatToRawIntBits(((api.androidx.constraintlayout.motion.widget.MotionLayout) o0).mTransitionGoalPosition);
                    i3 = bridge.Runtime.cmpl(Float.intBitsToFloat(i12), Float.intBitsToFloat(i3));
                    if (i3 >= 0) { block = 70; continue; }
                case 68:
                    i3 = bridge.Runtime.cmpg(Float.intBitsToFloat(i1), Float.intBitsToFloat(i2));
                    if (i3 > 0) { block = 71; continue; }
                case 69:
                    i3 = Float.floatToRawIntBits(((api.androidx.constraintlayout.motion.widget.MotionLayout) o0).mTransitionGoalPosition);
                    i3 = bridge.Runtime.cmpg(Float.intBitsToFloat(i12), Float.intBitsToFloat(i3));
                    if (i3 > 0) { block = 71; continue; }
                case 70:
                    i3 = i6;
                    block = 72; continue;
                case 71:
                    i3 = i7;
                case 72:
                    i4 = ((api.androidx.constraintlayout.motion.widget.MotionLayout) o0).mKeepAnimating;
                    if (i4 != 0) { block = 76; continue; }
                case 73:
                    i4 = ((api.androidx.constraintlayout.motion.widget.MotionLayout) o0).mInTransition;
                    if (i4 != 0) { block = 76; continue; }
                case 74:
                    if (i3 == 0) { block = 76; continue; }
                case 75:
                    o4 = api.androidx.constraintlayout.motion.widget.MotionLayout$TransitionState.FINISHED;
                    ((api.androidx.constraintlayout.motion.widget.MotionLayout) o0).setState(o4);
                case 76:
                    i4 = ((api.androidx.constraintlayout.motion.widget.MotionLayout) o0).mMeasureDuringTransition;
                    if (i4 == 0) { block = 78; continue; }
                case 77:
                    ((api.androidx.constraintlayout.motion.widget.MotionLayout) self).requestLayout();
                case 78:
                    i4 = ((api.androidx.constraintlayout.motion.widget.MotionLayout) o0).mKeepAnimating;
                    i3 = i3 ^ i6;
                    i3 = i3 | i4;
                    ((api.androidx.constraintlayout.motion.widget.MotionLayout) o0).mKeepAnimating = i3;
                    i3 = bridge.Runtime.cmpg(Float.intBitsToFloat(i12), Float.intBitsToFloat(i2));
                    if (i3 > 0) { block = 82; continue; }
                case 79:
                    i3 = ((api.androidx.constraintlayout.motion.widget.MotionLayout) o0).mBeginState;
                    i4 = -1;
                    if (i3 == i4) { block = 82; continue; }
                case 80:
                    i4 = ((api.androidx.constraintlayout.motion.widget.MotionLayout) o0).mCurrentState;
                    if (i4 == i3) { block = 82; continue; }
                case 81:
                    ((api.androidx.constraintlayout.motion.widget.MotionLayout) o0).mCurrentState = i3;
                    o4 = ((api.androidx.constraintlayout.motion.widget.MotionLayout) o0).mScene;
                    o3 = ((api.androidx.constraintlayout.motion.widget.MotionScene) o4).getConstraintSet(i3);
                    ((api.androidx.constraintlayout.widget.ConstraintSet) o3).applyCustomAttributes(o0);
                    o3 = api.androidx.constraintlayout.motion.widget.MotionLayout$TransitionState.FINISHED;
                    ((api.androidx.constraintlayout.motion.widget.MotionLayout) o0).setState(o3);
                    i7 = i6;
                case 82:
                    l3 = Double.doubleToRawLongBits((double) Float.intBitsToFloat(i12));
                    l8 = 4607182418800017408L;
                    i3 = bridge.Runtime.cmpl(Double.longBitsToDouble(l3), Double.longBitsToDouble(l8));
                    if (i3 < 0) { block = 85; continue; }
                case 83:
                    i3 = ((api.androidx.constraintlayout.motion.widget.MotionLayout) o0).mCurrentState;
                    i4 = ((api.androidx.constraintlayout.motion.widget.MotionLayout) o0).mEndState;
                    if (i3 == i4) { block = 85; continue; }
                case 84:
                    ((api.androidx.constraintlayout.motion.widget.MotionLayout) o0).mCurrentState = i4;
                    o3 = ((api.androidx.constraintlayout.motion.widget.MotionLayout) o0).mScene;
                    o3 = ((api.androidx.constraintlayout.motion.widget.MotionScene) o3).getConstraintSet(i4);
                    ((api.androidx.constraintlayout.widget.ConstraintSet) o3).applyCustomAttributes(o0);
                    o3 = api.androidx.constraintlayout.motion.widget.MotionLayout$TransitionState.FINISHED;
                    ((api.androidx.constraintlayout.motion.widget.MotionLayout) o0).setState(o3);
                    i7 = i6;
                case 85:
                    i3 = ((api.androidx.constraintlayout.motion.widget.MotionLayout) o0).mKeepAnimating;
                    if (i3 != 0) { block = 93; continue; }
                case 86:
                    i3 = ((api.androidx.constraintlayout.motion.widget.MotionLayout) o0).mInTransition;
                    if (i3 == 0) { block = 88; continue; }
                case 87:
                    block = 93; continue;
                case 88:
                    if (i13 <= 0) { block = 90; continue; }
                case 89:
                    i3 = 0x3f800000;
                    i4 = bridge.Runtime.cmpl(Float.intBitsToFloat(i12), Float.intBitsToFloat(i3));
                    if (i4 == 0) { block = 92; continue; }
                case 90:
                    i3 = bridge.Runtime.cmpg(Float.intBitsToFloat(i1), Float.intBitsToFloat(i2));
                    if (i3 >= 0) { block = 94; continue; }
                case 91:
                    i3 = bridge.Runtime.cmpl(Float.intBitsToFloat(i12), Float.intBitsToFloat(i2));
                    if (i3 != 0) { block = 94; continue; }
                case 92:
                    o3 = api.androidx.constraintlayout.motion.widget.MotionLayout$TransitionState.FINISHED;
                    ((api.androidx.constraintlayout.motion.widget.MotionLayout) o0).setState(o3);
                    block = 94; continue;
                case 93:
                    ((api.android.view.View) self).invalidate();
                case 94:
                    i3 = ((api.androidx.constraintlayout.motion.widget.MotionLayout) o0).mKeepAnimating;
                    if (i3 != 0) { block = 101; continue; }
                case 95:
                    i3 = ((api.androidx.constraintlayout.motion.widget.MotionLayout) o0).mInTransition;
                    if (i3 != 0) { block = 101; continue; }
                case 96:
                    if (i13 <= 0) { block = 98; continue; }
                case 97:
                    i3 = 0x3f800000;
                    i4 = bridge.Runtime.cmpl(Float.intBitsToFloat(i12), Float.intBitsToFloat(i3));
                    if (i4 == 0) { block = 100; continue; }
                case 98:
                    i1 = bridge.Runtime.cmpg(Float.intBitsToFloat(i1), Float.intBitsToFloat(i2));
                    if (i1 >= 0) { block = 101; continue; }
                case 99:
                    i1 = bridge.Runtime.cmpl(Float.intBitsToFloat(i12), Float.intBitsToFloat(i2));
                    if (i1 != 0) { block = 101; continue; }
                case 100:
                    ((api.androidx.constraintlayout.motion.widget.MotionLayout) self).onNewStateAttachHandlers();
                case 101:
                    i1 = Float.floatToRawIntBits(((api.androidx.constraintlayout.motion.widget.MotionLayout) o0).mTransitionLastPosition);
                    i3 = 0x3f800000;
                    i3 = bridge.Runtime.cmpl(Float.intBitsToFloat(i1), Float.intBitsToFloat(i3));
                    if (i3 < 0) { block = 107; continue; }
                case 102:
                    i1 = ((api.androidx.constraintlayout.motion.widget.MotionLayout) o0).mCurrentState;
                    i2 = ((api.androidx.constraintlayout.motion.widget.MotionLayout) o0).mEndState;
                    if (i1 == i2) { block = 104; continue; }
                case 103:
                    block = 105; continue;
                case 104:
                    i6 = i7;
                case 105:
                    ((api.androidx.constraintlayout.motion.widget.MotionLayout) o0).mCurrentState = i2;
                case 106:
                    i7 = i6;
                    block = 112; continue;
                case 107:
                    i1 = bridge.Runtime.cmpg(Float.intBitsToFloat(i1), Float.intBitsToFloat(i2));
                    if (i1 > 0) { block = 112; continue; }
                case 108:
                    i1 = ((api.androidx.constraintlayout.motion.widget.MotionLayout) o0).mCurrentState;
                    i2 = ((api.androidx.constraintlayout.motion.widget.MotionLayout) o0).mBeginState;
                    if (i1 == i2) { block = 110; continue; }
                case 109:
                    block = 111; continue;
                case 110:
                    i6 = i7;
                case 111:
                    ((api.androidx.constraintlayout.motion.widget.MotionLayout) o0).mCurrentState = i2;
                    block = 106; continue;
                case 112:
                    i1 = ((api.androidx.constraintlayout.motion.widget.MotionLayout) o0).mNeedsFireTransitionCompleted;
                    i1 = i1 | i7;
                    ((api.androidx.constraintlayout.motion.widget.MotionLayout) o0).mNeedsFireTransitionCompleted = i1;
                    if (i7 == 0) { block = 115; continue; }
                case 113:
                    i1 = ((api.androidx.constraintlayout.motion.widget.MotionLayout) o0).mInLayout;
                    if (i1 != 0) { block = 115; continue; }
                case 114:
                    ((api.androidx.constraintlayout.motion.widget.MotionLayout) self).requestLayout();
                case 115:
                    i1 = Float.floatToRawIntBits(((api.androidx.constraintlayout.motion.widget.MotionLayout) o0).mTransitionLastPosition);
                    ((api.androidx.constraintlayout.motion.widget.MotionLayout) o0).mTransitionPosition = Float.intBitsToFloat(i1);
                    return;
            }
        }
    }

    /** fireTransitionCompleted()V */
    public static void fireTransitionCompleted(Object self) throws Throwable {
        Object o0 = null, o2 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.constraintlayout.motion.widget.MotionLayout) self).mTransitionListener;
                    i1 = 1;
                    if (o0 != null) { block = 3; continue; }
                case 1:
                    o0 = ((api.androidx.constraintlayout.motion.widget.MotionLayout) self).mTransitionListeners;
                    if (o0 == null) { block = 10; continue; }
                case 2:
                    i0 = ((api.java.util.concurrent.CopyOnWriteArrayList) o0).isEmpty();
                    if (i0 != 0) { block = 10; continue; }
                case 3:
                    i0 = ((api.androidx.constraintlayout.motion.widget.MotionLayout) self).mListenerState;
                    i2 = -1;
                    if (i0 != i2) { block = 10; continue; }
                case 4:
                    i0 = ((api.androidx.constraintlayout.motion.widget.MotionLayout) self).mCurrentState;
                    ((api.androidx.constraintlayout.motion.widget.MotionLayout) self).mListenerState = i0;
                    o0 = ((api.androidx.constraintlayout.motion.widget.MotionLayout) self).mTransitionCompleted;
                    i0 = ((api.java.util.ArrayList) o0).isEmpty();
                    if (i0 != 0) { block = 6; continue; }
                case 5:
                    o0 = ((api.androidx.constraintlayout.motion.widget.MotionLayout) self).mTransitionCompleted;
                    i3 = ((api.java.util.ArrayList) o0).size();
                    i3 = i3 - i1;
                    o0 = ((api.java.util.ArrayList) o0).get(i3);
                    o0 = bridge.Runtime.cast(o0, api.java.lang.Integer.class);
                    i0 = ((api.java.lang.Integer) o0).intValue();
                    block = 7; continue;
                case 6:
                    i0 = i2;
                case 7:
                    i3 = ((api.androidx.constraintlayout.motion.widget.MotionLayout) self).mCurrentState;
                    if (i0 == i3) { block = 10; continue; }
                case 8:
                    if (i3 == i2) { block = 10; continue; }
                case 9:
                    o0 = ((api.androidx.constraintlayout.motion.widget.MotionLayout) self).mTransitionCompleted;
                    o2 = api.java.lang.Integer.valueOf(i3);
                    ((api.java.util.ArrayList) o0).add(o2);
                case 10:
                    ((api.androidx.constraintlayout.motion.widget.MotionLayout) self).processTransitionCompleted();
                    o0 = ((api.androidx.constraintlayout.motion.widget.MotionLayout) self).mOnComplete;
                    if (o0 == null) { block = 12; continue; }
                case 11:
                    ((api.java.lang.Runnable) o0).run();
                case 12:
                    o0 = ((api.androidx.constraintlayout.motion.widget.MotionLayout) self).mScheduledTransitionTo;
                    if (o0 == null) { block = 15; continue; }
                case 13:
                    i2 = ((api.androidx.constraintlayout.motion.widget.MotionLayout) self).mScheduledTransitions;
                    if (i2 <= 0) { block = 15; continue; }
                case 14:
                    i2 = 0;
                    o2 = null;
                    i0 = ((int[]) o0)[i2];
                    ((api.androidx.constraintlayout.motion.widget.MotionLayout) self).transitionToState(i0);
                    o0 = ((api.androidx.constraintlayout.motion.widget.MotionLayout) self).mScheduledTransitionTo;
                    i3 = java.lang.reflect.Array.getLength(o0);
                    i3 = i3 - i1;
                    api.java.lang.System.arraycopy(o0, i1, o0, i2, i3);
                    i0 = ((api.androidx.constraintlayout.motion.widget.MotionLayout) self).mScheduledTransitions;
                    i0 = i0 - i1;
                    ((api.androidx.constraintlayout.motion.widget.MotionLayout) self).mScheduledTransitions = i0;
                case 15:
                    return;
            }
        }
    }

    /** fireTrigger(IZF)V */
    public static void fireTrigger(Object self, int arg1, int arg2, float arg3) throws Throwable {
        int bits3 = Float.floatToRawIntBits(arg3);
        Object o0 = null, o1 = null;
        int i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.constraintlayout.motion.widget.MotionLayout) self).mTransitionListener;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    ((api.androidx.constraintlayout.motion.widget.MotionLayout$TransitionListener) o0).onTransitionTrigger(self, arg1, arg2, Float.intBitsToFloat(bits3));
                case 2:
                    o0 = ((api.androidx.constraintlayout.motion.widget.MotionLayout) self).mTransitionListeners;
                    if (o0 == null) { block = 6; continue; }
                case 3:
                    o0 = ((api.java.util.concurrent.CopyOnWriteArrayList) o0).iterator();
                case 4:
                    i1 = ((api.java.util.Iterator) o0).hasNext();
                    if (i1 == 0) { block = 6; continue; }
                case 5:
                    o1 = ((api.java.util.Iterator) o0).next();
                    o1 = bridge.Runtime.cast(o1, api.androidx.constraintlayout.motion.widget.MotionLayout$TransitionListener.class);
                    ((api.androidx.constraintlayout.motion.widget.MotionLayout$TransitionListener) o1).onTransitionTrigger(self, arg1, arg2, Float.intBitsToFloat(bits3));
                    block = 4; continue;
                case 6:
                    return;
            }
        }
    }

    /** getAnchorDpDt(IFFF[F)V */
    public static void getAnchorDpDt(Object self, int arg1, float arg2, float arg3, float arg4, Object arg5) throws Throwable {
        int bits2 = Float.floatToRawIntBits(arg2);
        int bits3 = Float.floatToRawIntBits(arg3);
        int bits4 = Float.floatToRawIntBits(arg4);
        Object o0 = null, o1 = null, oA1 = null, oA2 = null, oA3 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.constraintlayout.motion.widget.MotionLayout) self).mFrameArrayList;
                    o1 = ((api.androidx.constraintlayout.widget.ConstraintLayout) self).getViewById(arg1);
                    o0 = ((api.java.util.HashMap) o0).get(o1);
                    o0 = bridge.Runtime.cast(o0, api.androidx.constraintlayout.motion.widget.MotionController.class);
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    ((api.androidx.constraintlayout.motion.widget.MotionController) o0).getDpDt(Float.intBitsToFloat(bits2), Float.intBitsToFloat(bits3), Float.intBitsToFloat(bits4), arg5);
                    arg1 = Float.floatToRawIntBits(((api.android.view.View) o1).getY());
                    ((api.androidx.constraintlayout.motion.widget.MotionLayout) self).lastPos = Float.intBitsToFloat(bits2);
                    ((api.androidx.constraintlayout.motion.widget.MotionLayout) self).lastY = Float.intBitsToFloat(arg1);
                    block = 6; continue;
                case 2:
                    if (o1 != null) { block = 4; continue; }
                case 3:
                    oA2 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) oA2).$init();
                    oA3 = "";
                    ((api.java.lang.StringBuilder) oA2).append(oA3);
                    ((api.java.lang.StringBuilder) oA2).append(arg1);
                    oA1 = ((api.java.lang.StringBuilder) oA2).$toString();
                    block = 5; continue;
                case 4:
                    oA2 = ((api.android.view.View) o1).getContext();
                    oA2 = ((api.android.content.Context) oA2).getResources();
                    oA1 = ((api.android.content.res.Resources) oA2).getResourceName(arg1);
                case 5:
                    oA2 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) oA2).$init();
                    oA3 = "WARNING could not find view id ";
                    ((api.java.lang.StringBuilder) oA2).append(oA3);
                    ((api.java.lang.StringBuilder) oA2).append(oA1);
                    oA1 = ((api.java.lang.StringBuilder) oA2).$toString();
                    oA2 = "MotionLayout";
                    api.io.sentry.android.core.SentryLogcatAdapter.f(oA2, oA1);
                case 6:
                    return;
            }
        }
    }

    /** getConstraintSet(I)Landroidx/constraintlayout/widget/ConstraintSet; */
    public static Object getConstraintSet(Object self, int arg1) throws Throwable {
        Object o0 = null, oA1 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.constraintlayout.motion.widget.MotionLayout) self).mScene;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    arg1 = 0;
                    oA1 = null;
                    return oA1;
                case 2:
                    oA1 = ((api.androidx.constraintlayout.motion.widget.MotionScene) o0).getConstraintSet(arg1);
                    return oA1;
            }
        }
    }

    /** getConstraintSetIds()[I */
    public static Object getConstraintSetIds(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.constraintlayout.motion.widget.MotionLayout) self).mScene;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    i0 = 0;
                    o0 = null;
                    return o0;
                case 2:
                    o0 = ((api.androidx.constraintlayout.motion.widget.MotionScene) o0).getConstraintSetIds();
                    return o0;
            }
        }
    }

    /** getConstraintSetNames(I)Ljava/lang/String; */
    public static Object getConstraintSetNames(Object self, int arg1) throws Throwable {
        Object o0 = null, oA1 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.constraintlayout.motion.widget.MotionLayout) self).mScene;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    arg1 = 0;
                    oA1 = null;
                    return oA1;
                case 2:
                    oA1 = ((api.androidx.constraintlayout.motion.widget.MotionScene) o0).lookUpConstraintName(arg1);
                    return oA1;
            }
        }
    }

    /** getCurrentState()I */
    public static int getCurrentState(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.androidx.constraintlayout.motion.widget.MotionLayout) self).mCurrentState;
        return i0;
    }

    /** getDebugMode(Z)V */
    public static void getDebugMode(Object self, int arg1) throws Throwable {
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 == 0) { block = 2; continue; }
                case 1:
                    arg1 = 2;
                    block = 3; continue;
                case 2:
                    arg1 = 1;
                case 3:
                    ((api.androidx.constraintlayout.motion.widget.MotionLayout) self).mDebugPath = arg1;
                    ((api.android.view.View) self).invalidate();
                    return;
            }
        }
    }

    /** getDefinedTransitions()Ljava/util/ArrayList; */
    public static Object getDefinedTransitions(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.constraintlayout.motion.widget.MotionLayout) self).mScene;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    i0 = 0;
                    o0 = null;
                    return o0;
                case 2:
                    o0 = ((api.androidx.constraintlayout.motion.widget.MotionScene) o0).getDefinedTransitions();
                    return o0;
            }
        }
    }

    /** getDesignTool()Landroidx/constraintlayout/motion/widget/DesignTool; */
    public static Object getDesignTool(Object self) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.constraintlayout.motion.widget.MotionLayout) self).mDesignTool;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    o0 = api.androidx.constraintlayout.motion.widget.DesignTool.$allocate();
                    ((api.androidx.constraintlayout.motion.widget.DesignTool) o0).$init(self);
                    ((api.androidx.constraintlayout.motion.widget.MotionLayout) self).mDesignTool = o0;
                case 2:
                    o0 = ((api.androidx.constraintlayout.motion.widget.MotionLayout) self).mDesignTool;
                    return o0;
            }
        }
    }

    /** getEndState()I */
    public static int getEndState(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.androidx.constraintlayout.motion.widget.MotionLayout) self).mEndState;
        return i0;
    }

    /** getMotionController(I)Landroidx/constraintlayout/motion/widget/MotionController; */
    public static Object getMotionController(Object self, int arg1) throws Throwable {
        Object o0 = null, oA1 = null;
        o0 = ((api.androidx.constraintlayout.motion.widget.MotionLayout) self).mFrameArrayList;
        oA1 = ((api.android.view.View) self).findViewById(arg1);
        oA1 = ((api.java.util.HashMap) o0).get(oA1);
        oA1 = bridge.Runtime.cast(oA1, api.androidx.constraintlayout.motion.widget.MotionController.class);
        return oA1;
    }

    /** getNanoTime()J */
    public static long getNanoTime(Object self) throws Throwable {
        long l0 = 0L;
        l0 = api.java.lang.System.nanoTime();
        return l0;
    }

    /** getProgress()F */
    public static float getProgress(Object self) throws Throwable {
        int i0 = 0;
        i0 = Float.floatToRawIntBits(((api.androidx.constraintlayout.motion.widget.MotionLayout) self).mTransitionLastPosition);
        return Float.intBitsToFloat(i0);
    }

    /** getStartState()I */
    public static int getStartState(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.androidx.constraintlayout.motion.widget.MotionLayout) self).mBeginState;
        return i0;
    }

    /** getTargetPosition()F */
    public static float getTargetPosition(Object self) throws Throwable {
        int i0 = 0;
        i0 = Float.floatToRawIntBits(((api.androidx.constraintlayout.motion.widget.MotionLayout) self).mTransitionGoalPosition);
        return Float.intBitsToFloat(i0);
    }

    /** getTransition(I)Landroidx/constraintlayout/motion/widget/MotionScene$Transition; */
    public static Object getTransition(Object self, int arg1) throws Throwable {
        Object o0 = null, oA1 = null;
        o0 = ((api.androidx.constraintlayout.motion.widget.MotionLayout) self).mScene;
        oA1 = ((api.androidx.constraintlayout.motion.widget.MotionScene) o0).getTransitionById(arg1);
        return oA1;
    }

    /** getTransitionState()Landroid/os/Bundle; */
    public static Object getTransitionState(Object self) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.constraintlayout.motion.widget.MotionLayout) self).mStateCache;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    o0 = api.androidx.constraintlayout.motion.widget.MotionLayout$StateCache.$allocate();
                    ((api.androidx.constraintlayout.motion.widget.MotionLayout$StateCache) o0).$init(self);
                    ((api.androidx.constraintlayout.motion.widget.MotionLayout) self).mStateCache = o0;
                case 2:
                    o0 = ((api.androidx.constraintlayout.motion.widget.MotionLayout) self).mStateCache;
                    ((api.androidx.constraintlayout.motion.widget.MotionLayout$StateCache) o0).recordState();
                    o0 = ((api.androidx.constraintlayout.motion.widget.MotionLayout) self).mStateCache;
                    o0 = ((api.androidx.constraintlayout.motion.widget.MotionLayout$StateCache) o0).getTransitionState();
                    return o0;
            }
        }
    }

    /** getTransitionTimeMs()J */
    public static long getTransitionTimeMs(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0;
        long l0 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.constraintlayout.motion.widget.MotionLayout) self).mScene;
                    i1 = 0x447a0000;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    i0 = ((api.androidx.constraintlayout.motion.widget.MotionScene) o0).getDuration();
                    i0 = Float.floatToRawIntBits((float) i0);
                    i0 = Float.floatToRawIntBits(Float.intBitsToFloat(i0) / Float.intBitsToFloat(i1));
                    ((api.androidx.constraintlayout.motion.widget.MotionLayout) self).mTransitionDuration = Float.intBitsToFloat(i0);
                case 2:
                    i0 = Float.floatToRawIntBits(((api.androidx.constraintlayout.motion.widget.MotionLayout) self).mTransitionDuration);
                    i0 = Float.floatToRawIntBits(Float.intBitsToFloat(i0) * Float.intBitsToFloat(i1));
                    l0 = (long) Float.intBitsToFloat(i0);
                    return l0;
            }
        }
    }

    /** getVelocity()F */
    public static float getVelocity(Object self) throws Throwable {
        int i0 = 0;
        i0 = Float.floatToRawIntBits(((api.androidx.constraintlayout.motion.widget.MotionLayout) self).mLastVelocity);
        return Float.intBitsToFloat(i0);
    }

    /** getViewVelocity(Landroid/view/View;FF[FI)V */
    public static void getViewVelocity(Object self, Object arg1, float arg2, float arg3, Object arg4, int arg5) throws Throwable {
        int bits2 = Float.floatToRawIntBits(arg2);
        int bits3 = Float.floatToRawIntBits(arg3);
        Object o1 = null, o2 = null, o7 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = Float.floatToRawIntBits(((api.androidx.constraintlayout.motion.widget.MotionLayout) self).mLastVelocity);
                    i1 = Float.floatToRawIntBits(((api.androidx.constraintlayout.motion.widget.MotionLayout) self).mTransitionLastPosition);
                    o2 = ((api.androidx.constraintlayout.motion.widget.MotionLayout) self).mInterpolator;
                    if (o2 == null) { block = 2; continue; }
                case 1:
                    i0 = Float.floatToRawIntBits(((api.androidx.constraintlayout.motion.widget.MotionLayout) self).mTransitionGoalPosition);
                    i0 = Float.floatToRawIntBits(Float.intBitsToFloat(i0) - Float.intBitsToFloat(i1));
                    i0 = Float.floatToRawIntBits(api.java.lang.Math.signum(Float.intBitsToFloat(i0)));
                    o1 = ((api.androidx.constraintlayout.motion.widget.MotionLayout) self).mInterpolator;
                    i2 = Float.floatToRawIntBits(((api.androidx.constraintlayout.motion.widget.MotionLayout) self).mTransitionLastPosition);
                    i3 = 0x3727c5ac;
                    i2 = Float.floatToRawIntBits(Float.intBitsToFloat(i2) + Float.intBitsToFloat(i3));
                    i1 = Float.floatToRawIntBits(((api.android.animation.TimeInterpolator) o1).getInterpolation(Float.intBitsToFloat(i2)));
                    o2 = ((api.androidx.constraintlayout.motion.widget.MotionLayout) self).mInterpolator;
                    i4 = Float.floatToRawIntBits(((api.androidx.constraintlayout.motion.widget.MotionLayout) self).mTransitionLastPosition);
                    i2 = Float.floatToRawIntBits(((api.android.animation.TimeInterpolator) o2).getInterpolation(Float.intBitsToFloat(i4)));
                    i1 = Float.floatToRawIntBits(Float.intBitsToFloat(i1) - Float.intBitsToFloat(i2));
                    i1 = Float.floatToRawIntBits(Float.intBitsToFloat(i1) / Float.intBitsToFloat(i3));
                    i0 = Float.floatToRawIntBits(Float.intBitsToFloat(i0) * Float.intBitsToFloat(i1));
                    i1 = Float.floatToRawIntBits(((api.androidx.constraintlayout.motion.widget.MotionLayout) self).mTransitionDuration);
                    i0 = Float.floatToRawIntBits(Float.intBitsToFloat(i0) / Float.intBitsToFloat(i1));
                    block = 3; continue;
                case 2:
                    i2 = i1;
                case 3:
                    o1 = ((api.androidx.constraintlayout.motion.widget.MotionLayout) self).mInterpolator;
                    i3 = (o1 instanceof api.androidx.constraintlayout.motion.widget.MotionInterpolator ? 1 : 0);
                    if (i3 == 0) { block = 5; continue; }
                case 4:
                    o1 = bridge.Runtime.cast(o1, api.androidx.constraintlayout.motion.widget.MotionInterpolator.class);
                    i0 = Float.floatToRawIntBits(((api.androidx.constraintlayout.motion.widget.MotionInterpolator) o1).getVelocity());
                case 5:
                    o1 = ((api.androidx.constraintlayout.motion.widget.MotionLayout) self).mFrameArrayList;
                    o1 = ((api.java.util.HashMap) o1).get(arg1);
                    o1 = bridge.Runtime.cast(o1, api.androidx.constraintlayout.motion.widget.MotionController.class);
                    i3 = arg5 & 1;
                    if (i3 != 0) { block = 7; continue; }
                case 6:
                    i3 = ((api.android.view.View) arg1).getWidth();
                    i4 = ((api.android.view.View) arg1).getHeight();
                    i5 = bits2;
                    i6 = bits3;
                    o7 = arg4;
                    ((api.androidx.constraintlayout.motion.widget.MotionController) o1).getPostLayoutDvDp(Float.intBitsToFloat(i2), i3, i4, Float.intBitsToFloat(i5), Float.intBitsToFloat(i6), o7);
                    block = 8; continue;
                case 7:
                    ((api.androidx.constraintlayout.motion.widget.MotionController) o1).getDpDt(Float.intBitsToFloat(i2), Float.intBitsToFloat(bits2), Float.intBitsToFloat(bits3), arg4);
                case 8:
                    iA1 = 2;
                    if (arg5 >= iA1) { block = 10; continue; }
                case 9:
                    iA1 = 0;
                    arg1 = null;
                    bits2 = Float.floatToRawIntBits(((float[]) arg4)[iA1]);
                    bits2 = Float.floatToRawIntBits(Float.intBitsToFloat(bits2) * Float.intBitsToFloat(i0));
                    ((float[]) arg4)[iA1] = Float.intBitsToFloat(bits2);
                    iA1 = 1;
                    bits2 = Float.floatToRawIntBits(((float[]) arg4)[iA1]);
                    bits2 = Float.floatToRawIntBits(Float.intBitsToFloat(bits2) * Float.intBitsToFloat(i0));
                    ((float[]) arg4)[iA1] = Float.intBitsToFloat(bits2);
                case 10:
                    return;
            }
        }
    }

    /** isAttachedToWindow()Z */
    public static int isAttachedToWindow(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.android.view.View) self).$parent$isAttachedToWindow();
        return i0;
    }

    /** isDelayedApplicationOfInitialState()Z */
    public static int isDelayedApplicationOfInitialState(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.androidx.constraintlayout.motion.widget.MotionLayout) self).mDelayedApply;
        return i0;
    }

    /** isInRotation()Z */
    public static int isInRotation(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.androidx.constraintlayout.motion.widget.MotionLayout) self).mInRotation;
        return i0;
    }

    /** isInteractionEnabled()Z */
    public static int isInteractionEnabled(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.androidx.constraintlayout.motion.widget.MotionLayout) self).mInteractionEnabled;
        return i0;
    }

    /** isViewTransitionEnabled(I)Z */
    public static int isViewTransitionEnabled(Object self, int arg1) throws Throwable {
        Object o0 = null, oA1 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.constraintlayout.motion.widget.MotionLayout) self).mScene;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    arg1 = ((api.androidx.constraintlayout.motion.widget.MotionScene) o0).isViewTransitionEnabled(arg1);
                    return arg1;
                case 2:
                    arg1 = 0;
                    oA1 = null;
                    return arg1;
            }
        }
    }

    /** jumpToState(I)V */
    public static void jumpToState(Object self, int arg1) throws Throwable {
        Object oA1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.androidx.constraintlayout.motion.widget.MotionLayout) self).isAttachedToWindow();
                    if (i0 != 0) { block = 2; continue; }
                case 1:
                    ((api.androidx.constraintlayout.motion.widget.MotionLayout) self).mCurrentState = arg1;
                case 2:
                    i0 = ((api.androidx.constraintlayout.motion.widget.MotionLayout) self).mBeginState;
                    if (i0 != arg1) { block = 4; continue; }
                case 3:
                    arg1 = 0;
                    oA1 = null;
                    ((api.androidx.constraintlayout.motion.widget.MotionLayout) self).setProgress(Float.intBitsToFloat(arg1));
                    block = 7; continue;
                case 4:
                    i0 = ((api.androidx.constraintlayout.motion.widget.MotionLayout) self).mEndState;
                    if (i0 != arg1) { block = 6; continue; }
                case 5:
                    arg1 = 0x3f800000;
                    ((api.androidx.constraintlayout.motion.widget.MotionLayout) self).setProgress(Float.intBitsToFloat(arg1));
                    block = 7; continue;
                case 6:
                    ((api.androidx.constraintlayout.motion.widget.MotionLayout) self).setTransition(arg1, arg1);
                case 7:
                    return;
            }
        }
    }

    /** loadLayoutDescription(I)V */
    public static void loadLayoutDescription(Object self, int arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, oA1 = null;
        int i1 = 0, i2 = 0, i3 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "unable to parse MotionScene file";
                    i1 = 0;
                    o1 = null;
                    if (arg1 == 0) { block = 31; continue; }
                case 1:
                    try {
                        o2 = api.androidx.constraintlayout.motion.widget.MotionScene.$allocate();
                        o3 = ((api.android.view.View) self).getContext();
                        ((api.androidx.constraintlayout.motion.widget.MotionScene) o2).$init(o3, self, arg1);
                        ((api.androidx.constraintlayout.motion.widget.MotionLayout) self).mScene = o2;
                        arg1 = ((api.androidx.constraintlayout.motion.widget.MotionLayout) self).mCurrentState;
                        i3 = -1;
                        if (arg1 != i3) { block = 4; continue; }
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 2:
                    try {
                        arg1 = ((api.androidx.constraintlayout.motion.widget.MotionScene) o2).getStartId();
                        ((api.androidx.constraintlayout.motion.widget.MotionLayout) self).mCurrentState = arg1;
                        oA1 = ((api.androidx.constraintlayout.motion.widget.MotionLayout) self).mScene;
                        arg1 = ((api.androidx.constraintlayout.motion.widget.MotionScene) oA1).getStartId();
                        ((api.androidx.constraintlayout.motion.widget.MotionLayout) self).mBeginState = arg1;
                        oA1 = ((api.androidx.constraintlayout.motion.widget.MotionLayout) self).mScene;
                        arg1 = ((api.androidx.constraintlayout.motion.widget.MotionScene) oA1).getEndId();
                        ((api.androidx.constraintlayout.motion.widget.MotionLayout) self).mEndState = arg1;
                        block = 4; continue;
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 3:
                    try {
                        oA1 = caughtError;
                        block = 30; continue;
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 4:
                    try {
                        arg1 = ((api.androidx.constraintlayout.motion.widget.MotionLayout) self).isAttachedToWindow();
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 5:
                    if (arg1 == 0) { block = 28; continue; }
                case 6:
                    try {
                        oA1 = ((api.android.view.View) self).getDisplay();
                        if (oA1 != null) { block = 8; continue; }
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 14; continue;
                    }
                case 7:
                    try {
                        arg1 = 0;
                        oA1 = null;
                        block = 9; continue;
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 14; continue;
                    }
                case 8:
                    try {
                        arg1 = ((api.android.view.Display) oA1).getRotation();
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 14; continue;
                    }
                case 9:
                    try {
                        ((api.androidx.constraintlayout.motion.widget.MotionLayout) self).mPreviouseRotation = arg1;
                        oA1 = ((api.androidx.constraintlayout.motion.widget.MotionLayout) self).mScene;
                        if (oA1 == null) { block = 18; continue; }
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 14; continue;
                    }
                case 10:
                    try {
                        i1 = ((api.androidx.constraintlayout.motion.widget.MotionLayout) self).mCurrentState;
                        oA1 = ((api.androidx.constraintlayout.motion.widget.MotionScene) oA1).getConstraintSet(i1);
                        o1 = ((api.androidx.constraintlayout.motion.widget.MotionLayout) self).mScene;
                        ((api.androidx.constraintlayout.motion.widget.MotionScene) o1).readFallback(self);
                        o1 = ((api.androidx.constraintlayout.motion.widget.MotionLayout) self).mDecoratorsHelpers;
                        if (o1 == null) { block = 15; continue; }
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 14; continue;
                    }
                case 11:
                    try {
                        o1 = ((api.java.util.ArrayList) o1).iterator();
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 14; continue;
                    }
                case 12:
                    try {
                        i2 = ((api.java.util.Iterator) o1).hasNext();
                        if (i2 == 0) { block = 15; continue; }
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 14; continue;
                    }
                case 13:
                    try {
                        o2 = ((api.java.util.Iterator) o1).next();
                        o2 = bridge.Runtime.cast(o2, api.androidx.constraintlayout.motion.widget.MotionHelper.class);
                        ((api.androidx.constraintlayout.motion.widget.MotionHelper) o2).onFinishedMotionScene(self);
                        block = 12; continue;
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 14; continue;
                    }
                case 14:
                    try {
                        oA1 = caughtError;
                        block = 27; continue;
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 14; continue;
                    }
                case 15:
                    try {
                        if (oA1 == null) { block = 17; continue; }
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 14; continue;
                    }
                case 16:
                    try {
                        ((api.androidx.constraintlayout.widget.ConstraintSet) oA1).applyTo(self);
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 14; continue;
                    }
                case 17:
                    try {
                        arg1 = ((api.androidx.constraintlayout.motion.widget.MotionLayout) self).mCurrentState;
                        ((api.androidx.constraintlayout.motion.widget.MotionLayout) self).mBeginState = arg1;
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 14; continue;
                    }
                case 18:
                    try {
                        ((api.androidx.constraintlayout.motion.widget.MotionLayout) self).onNewStateAttachHandlers();
                        oA1 = ((api.androidx.constraintlayout.motion.widget.MotionLayout) self).mStateCache;
                        if (oA1 == null) { block = 22; continue; }
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 14; continue;
                    }
                case 19:
                    try {
                        i1 = ((api.androidx.constraintlayout.motion.widget.MotionLayout) self).mDelayedApply;
                        if (i1 == 0) { block = 21; continue; }
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 14; continue;
                    }
                case 20:
                    try {
                        oA1 = api.androidx.constraintlayout.motion.widget.MotionLayout$1.$allocate();
                        ((api.androidx.constraintlayout.motion.widget.MotionLayout$1) oA1).$init(self);
                        ((api.android.view.View) self).post(oA1);
                        block = 32; continue;
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 14; continue;
                    }
                case 21:
                    try {
                        ((api.androidx.constraintlayout.motion.widget.MotionLayout$StateCache) oA1).apply();
                        block = 32; continue;
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 14; continue;
                    }
                case 22:
                    try {
                        oA1 = ((api.androidx.constraintlayout.motion.widget.MotionLayout) self).mScene;
                        if (oA1 == null) { block = 32; continue; }
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 14; continue;
                    }
                case 23:
                    try {
                        oA1 = ((api.androidx.constraintlayout.motion.widget.MotionScene) oA1).mCurrentTransition;
                        if (oA1 == null) { block = 32; continue; }
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 14; continue;
                    }
                case 24:
                    try {
                        arg1 = ((api.androidx.constraintlayout.motion.widget.MotionScene$Transition) oA1).getAutoTransition();
                        i1 = 4;
                        if (arg1 != i1) { block = 32; continue; }
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 14; continue;
                    }
                case 25:
                    try {
                        ((api.androidx.constraintlayout.motion.widget.MotionLayout) self).transitionToEnd();
                        oA1 = api.androidx.constraintlayout.motion.widget.MotionLayout$TransitionState.SETUP;
                        ((api.androidx.constraintlayout.motion.widget.MotionLayout) self).setState(oA1);
                        oA1 = api.androidx.constraintlayout.motion.widget.MotionLayout$TransitionState.MOVING;
                        ((api.androidx.constraintlayout.motion.widget.MotionLayout) self).setState(oA1);
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 14; continue;
                    }
                case 26:
                    block = 32; continue;
                case 27:
                    try {
                        o1 = api.java.lang.IllegalArgumentException.$allocate();
                        ((api.java.lang.IllegalArgumentException) o1).$init(o0, oA1);
                        throw (Throwable) o1;
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 28:
                    try {
                        ((api.androidx.constraintlayout.motion.widget.MotionLayout) self).mScene = o1;
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 29:
                    block = 32; continue;
                case 30:
                    o1 = api.java.lang.IllegalArgumentException.$allocate();
                    ((api.java.lang.IllegalArgumentException) o1).$init(o0, oA1);
                    throw (Throwable) o1;
                case 31:
                    ((api.androidx.constraintlayout.motion.widget.MotionLayout) self).mScene = o1;
                case 32:
                    return;
            }
        }
    }

    /** lookUpConstraintId(Ljava/lang/String;)I */
    public static int lookUpConstraintId(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.constraintlayout.motion.widget.MotionLayout) self).mScene;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    iA1 = 0;
                    arg1 = null;
                    return iA1;
                case 2:
                    iA1 = ((api.androidx.constraintlayout.motion.widget.MotionScene) o0).lookUpConstraintId(arg1);
                    return iA1;
            }
        }
    }

    /** obtainVelocityTracker()Landroidx/constraintlayout/motion/widget/MotionLayout$MotionTracker; */
    public static Object obtainVelocityTracker(Object self) throws Throwable {
        Object o0 = null;
        o0 = api.androidx.constraintlayout.motion.widget.MotionLayout$MyTracker.obtain();
        return o0;
    }

    /** onAttachedToWindow()V */
    public static void onAttachedToWindow(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.android.view.View) self).$parent$onAttachedToWindow();
                    o0 = ((api.android.view.View) self).getDisplay();
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    i0 = ((api.android.view.Display) o0).getRotation();
                    ((api.androidx.constraintlayout.motion.widget.MotionLayout) self).mPreviouseRotation = i0;
                case 2:
                    o0 = ((api.androidx.constraintlayout.motion.widget.MotionLayout) self).mScene;
                    if (o0 == null) { block = 11; continue; }
                case 3:
                    i1 = ((api.androidx.constraintlayout.motion.widget.MotionLayout) self).mCurrentState;
                    i2 = -1;
                    if (i1 == i2) { block = 11; continue; }
                case 4:
                    o0 = ((api.androidx.constraintlayout.motion.widget.MotionScene) o0).getConstraintSet(i1);
                    o1 = ((api.androidx.constraintlayout.motion.widget.MotionLayout) self).mScene;
                    ((api.androidx.constraintlayout.motion.widget.MotionScene) o1).readFallback(self);
                    o1 = ((api.androidx.constraintlayout.motion.widget.MotionLayout) self).mDecoratorsHelpers;
                    if (o1 == null) { block = 8; continue; }
                case 5:
                    o1 = ((api.java.util.ArrayList) o1).iterator();
                case 6:
                    i2 = ((api.java.util.Iterator) o1).hasNext();
                    if (i2 == 0) { block = 8; continue; }
                case 7:
                    o2 = ((api.java.util.Iterator) o1).next();
                    o2 = bridge.Runtime.cast(o2, api.androidx.constraintlayout.motion.widget.MotionHelper.class);
                    ((api.androidx.constraintlayout.motion.widget.MotionHelper) o2).onFinishedMotionScene(self);
                    block = 6; continue;
                case 8:
                    if (o0 == null) { block = 10; continue; }
                case 9:
                    ((api.androidx.constraintlayout.widget.ConstraintSet) o0).applyTo(self);
                case 10:
                    i0 = ((api.androidx.constraintlayout.motion.widget.MotionLayout) self).mCurrentState;
                    ((api.androidx.constraintlayout.motion.widget.MotionLayout) self).mBeginState = i0;
                case 11:
                    ((api.androidx.constraintlayout.motion.widget.MotionLayout) self).onNewStateAttachHandlers();
                    o0 = ((api.androidx.constraintlayout.motion.widget.MotionLayout) self).mStateCache;
                    if (o0 == null) { block = 15; continue; }
                case 12:
                    i1 = ((api.androidx.constraintlayout.motion.widget.MotionLayout) self).mDelayedApply;
                    if (i1 == 0) { block = 14; continue; }
                case 13:
                    o0 = api.androidx.constraintlayout.motion.widget.MotionLayout$4.$allocate();
                    ((api.androidx.constraintlayout.motion.widget.MotionLayout$4) o0).$init(self);
                    ((api.android.view.View) self).post(o0);
                    block = 19; continue;
                case 14:
                    ((api.androidx.constraintlayout.motion.widget.MotionLayout$StateCache) o0).apply();
                    block = 19; continue;
                case 15:
                    o0 = ((api.androidx.constraintlayout.motion.widget.MotionLayout) self).mScene;
                    if (o0 == null) { block = 19; continue; }
                case 16:
                    o0 = ((api.androidx.constraintlayout.motion.widget.MotionScene) o0).mCurrentTransition;
                    if (o0 == null) { block = 19; continue; }
                case 17:
                    i0 = ((api.androidx.constraintlayout.motion.widget.MotionScene$Transition) o0).getAutoTransition();
                    i1 = 4;
                    if (i0 != i1) { block = 19; continue; }
                case 18:
                    ((api.androidx.constraintlayout.motion.widget.MotionLayout) self).transitionToEnd();
                    o0 = api.androidx.constraintlayout.motion.widget.MotionLayout$TransitionState.SETUP;
                    ((api.androidx.constraintlayout.motion.widget.MotionLayout) self).setState(o0);
                    o0 = api.androidx.constraintlayout.motion.widget.MotionLayout$TransitionState.MOVING;
                    ((api.androidx.constraintlayout.motion.widget.MotionLayout) self).setState(o0);
                case 19:
                    return;
            }
        }
    }

    /** onInterceptTouchEvent(Landroid/view/MotionEvent;)Z */
    public static int onInterceptTouchEvent(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.constraintlayout.motion.widget.MotionLayout) self).mScene;
                    i1 = 0;
                    o1 = null;
                    if (o0 == null) { block = 20; continue; }
                case 1:
                    i2 = ((api.androidx.constraintlayout.motion.widget.MotionLayout) self).mInteractionEnabled;
                    if (i2 != 0) { block = 3; continue; }
                case 2:
                    block = 20; continue;
                case 3:
                    o0 = ((api.androidx.constraintlayout.motion.widget.MotionScene) o0).mViewTransitionController;
                    if (o0 == null) { block = 5; continue; }
                case 4:
                    ((api.androidx.constraintlayout.motion.widget.ViewTransitionController) o0).touchEvent(arg1);
                case 5:
                    o0 = ((api.androidx.constraintlayout.motion.widget.MotionLayout) self).mScene;
                    o0 = ((api.androidx.constraintlayout.motion.widget.MotionScene) o0).mCurrentTransition;
                    if (o0 == null) { block = 20; continue; }
                case 6:
                    i2 = ((api.androidx.constraintlayout.motion.widget.MotionScene$Transition) o0).isEnabled();
                    if (i2 == 0) { block = 20; continue; }
                case 7:
                    o0 = ((api.androidx.constraintlayout.motion.widget.MotionScene$Transition) o0).getTouchResponse();
                    if (o0 == null) { block = 20; continue; }
                case 8:
                    i2 = ((api.android.view.MotionEvent) arg1).getAction();
                    if (i2 != 0) { block = 12; continue; }
                case 9:
                    o2 = api.android.graphics.RectF.$allocate();
                    ((api.android.graphics.RectF) o2).$init();
                    o2 = ((api.androidx.constraintlayout.motion.widget.TouchResponse) o0).getTouchRegion(self, o2);
                    if (o2 == null) { block = 12; continue; }
                case 10:
                    i3 = Float.floatToRawIntBits(((api.android.view.MotionEvent) arg1).getX());
                    i4 = Float.floatToRawIntBits(((api.android.view.MotionEvent) arg1).getY());
                    i2 = ((api.android.graphics.RectF) o2).contains(Float.intBitsToFloat(i3), Float.intBitsToFloat(i4));
                    if (i2 != 0) { block = 12; continue; }
                case 11:
                    return i1;
                case 12:
                    i0 = ((api.androidx.constraintlayout.motion.widget.TouchResponse) o0).getTouchRegionId();
                    i2 = -1;
                    if (i0 == i2) { block = 20; continue; }
                case 13:
                    o2 = ((api.androidx.constraintlayout.motion.widget.MotionLayout) self).mRegionView;
                    if (o2 == null) { block = 15; continue; }
                case 14:
                    i2 = ((api.android.view.View) o2).getId();
                    if (i2 == i0) { block = 16; continue; }
                case 15:
                    o0 = ((api.android.view.View) self).findViewById(i0);
                    ((api.androidx.constraintlayout.motion.widget.MotionLayout) self).mRegionView = o0;
                case 16:
                    o0 = ((api.androidx.constraintlayout.motion.widget.MotionLayout) self).mRegionView;
                    if (o0 == null) { block = 20; continue; }
                case 17:
                    o2 = ((api.androidx.constraintlayout.motion.widget.MotionLayout) self).mBoundsCheck;
                    i0 = ((api.android.view.View) o0).getLeft();
                    i0 = Float.floatToRawIntBits((float) i0);
                    o3 = ((api.androidx.constraintlayout.motion.widget.MotionLayout) self).mRegionView;
                    i3 = ((api.android.view.View) o3).getTop();
                    i3 = Float.floatToRawIntBits((float) i3);
                    o4 = ((api.androidx.constraintlayout.motion.widget.MotionLayout) self).mRegionView;
                    i4 = ((api.android.view.View) o4).getRight();
                    i4 = Float.floatToRawIntBits((float) i4);
                    o5 = ((api.androidx.constraintlayout.motion.widget.MotionLayout) self).mRegionView;
                    i5 = ((api.android.view.View) o5).getBottom();
                    i5 = Float.floatToRawIntBits((float) i5);
                    ((api.android.graphics.RectF) o2).set(Float.intBitsToFloat(i0), Float.intBitsToFloat(i3), Float.intBitsToFloat(i4), Float.intBitsToFloat(i5));
                    o0 = ((api.androidx.constraintlayout.motion.widget.MotionLayout) self).mBoundsCheck;
                    i2 = Float.floatToRawIntBits(((api.android.view.MotionEvent) arg1).getX());
                    i3 = Float.floatToRawIntBits(((api.android.view.MotionEvent) arg1).getY());
                    i0 = ((api.android.graphics.RectF) o0).contains(Float.intBitsToFloat(i2), Float.intBitsToFloat(i3));
                    if (i0 == 0) { block = 20; continue; }
                case 18:
                    o0 = ((api.androidx.constraintlayout.motion.widget.MotionLayout) self).mRegionView;
                    i0 = ((api.android.view.View) o0).getLeft();
                    i0 = Float.floatToRawIntBits((float) i0);
                    o2 = ((api.androidx.constraintlayout.motion.widget.MotionLayout) self).mRegionView;
                    i2 = ((api.android.view.View) o2).getTop();
                    i2 = Float.floatToRawIntBits((float) i2);
                    o3 = ((api.androidx.constraintlayout.motion.widget.MotionLayout) self).mRegionView;
                    i0 = ((api.androidx.constraintlayout.motion.widget.MotionLayout) self).handlesTouchEvent(Float.intBitsToFloat(i0), Float.intBitsToFloat(i2), o3, arg1);
                    if (i0 != 0) { block = 20; continue; }
                case 19:
                    iA1 = ((api.androidx.constraintlayout.motion.widget.MotionLayout) self).onTouchEvent(arg1);
                    return iA1;
                case 20:
                    return i1;
            }
        }
    }

    /** onLayout(ZIIII)V */
    public static void onLayout(Object self, int arg1, int arg2, int arg3, int arg4, int arg5) throws Throwable {
        Object o1 = null, o2 = null, oA1 = null;
        int i0 = 0, i1 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 1;
                    ((api.androidx.constraintlayout.motion.widget.MotionLayout) self).mInLayout = i0;
                    i1 = 0;
                    o1 = null;
                case 1:
                    try {
                        o2 = ((api.androidx.constraintlayout.motion.widget.MotionLayout) self).mScene;
                        if (o2 != null) { block = 5; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 2:
                    try {
                        ((api.androidx.constraintlayout.widget.ConstraintLayout) self).$parent$onLayout(arg1, arg2, arg3, arg4, arg5);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 3:
                    ((api.androidx.constraintlayout.motion.widget.MotionLayout) self).mInLayout = i1;
                    return;
                case 4:
                    oA1 = caughtError;
                    block = 11; continue;
                case 5:
                    arg4 = arg4 - arg2;
                    arg5 = arg5 - arg3;
                case 6:
                    try {
                        arg1 = ((api.androidx.constraintlayout.motion.widget.MotionLayout) self).mLastLayoutWidth;
                        if (arg1 != arg4) { block = 8; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 7:
                    try {
                        arg1 = ((api.androidx.constraintlayout.motion.widget.MotionLayout) self).mLastLayoutHeight;
                        if (arg1 == arg5) { block = 9; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 8:
                    try {
                        ((api.androidx.constraintlayout.motion.widget.MotionLayout) self).rebuildScene();
                        ((api.androidx.constraintlayout.motion.widget.MotionLayout) self).evaluate(i0);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 9:
                    try {
                        ((api.androidx.constraintlayout.motion.widget.MotionLayout) self).mLastLayoutWidth = arg4;
                        ((api.androidx.constraintlayout.motion.widget.MotionLayout) self).mLastLayoutHeight = arg5;
                        ((api.androidx.constraintlayout.motion.widget.MotionLayout) self).mOldWidth = arg4;
                        ((api.androidx.constraintlayout.motion.widget.MotionLayout) self).mOldHeight = arg5;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 10:
                    ((api.androidx.constraintlayout.motion.widget.MotionLayout) self).mInLayout = i1;
                    return;
                case 11:
                    ((api.androidx.constraintlayout.motion.widget.MotionLayout) self).mInLayout = i1;
                    throw (Throwable) oA1;
            }
        }
    }

    /** onMeasure(II)V */
    public static void onMeasure(Object self, int arg1, int arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, oA1 = null, oA2 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.constraintlayout.motion.widget.MotionLayout) self).mScene;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    ((api.androidx.constraintlayout.widget.ConstraintLayout) self).$parent$onMeasure(arg1, arg2);
                    return;
                case 2:
                    i0 = ((api.androidx.constraintlayout.motion.widget.MotionLayout) self).mLastWidthMeasureSpec;
                    i1 = 0;
                    o1 = null;
                    i2 = 1;
                    if (i0 != arg1) { block = 6; continue; }
                case 3:
                    i0 = ((api.androidx.constraintlayout.motion.widget.MotionLayout) self).mLastHeightMeasureSpec;
                    if (i0 == arg2) { block = 5; continue; }
                case 4:
                    block = 6; continue;
                case 5:
                    i0 = i1;
                    block = 7; continue;
                case 6:
                    i0 = i2;
                case 7:
                    i3 = ((api.androidx.constraintlayout.motion.widget.MotionLayout) self).mNeedsFireTransitionCompleted;
                    if (i3 == 0) { block = 9; continue; }
                case 8:
                    ((api.androidx.constraintlayout.motion.widget.MotionLayout) self).mNeedsFireTransitionCompleted = i1;
                    ((api.androidx.constraintlayout.motion.widget.MotionLayout) self).onNewStateAttachHandlers();
                    ((api.androidx.constraintlayout.motion.widget.MotionLayout) self).processTransitionCompleted();
                    i0 = i2;
                case 9:
                    i3 = ((api.androidx.constraintlayout.widget.ConstraintLayout) self).mDirtyHierarchy;
                    if (i3 == 0) { block = 11; continue; }
                case 10:
                    i0 = i2;
                case 11:
                    ((api.androidx.constraintlayout.motion.widget.MotionLayout) self).mLastWidthMeasureSpec = arg1;
                    ((api.androidx.constraintlayout.motion.widget.MotionLayout) self).mLastHeightMeasureSpec = arg2;
                    o3 = ((api.androidx.constraintlayout.motion.widget.MotionLayout) self).mScene;
                    i3 = ((api.androidx.constraintlayout.motion.widget.MotionScene) o3).getStartId();
                    o4 = ((api.androidx.constraintlayout.motion.widget.MotionLayout) self).mScene;
                    i4 = ((api.androidx.constraintlayout.motion.widget.MotionScene) o4).getEndId();
                    if (i0 != 0) { block = 13; continue; }
                case 12:
                    o5 = ((api.androidx.constraintlayout.motion.widget.MotionLayout) self).mModel;
                    i5 = ((api.androidx.constraintlayout.motion.widget.MotionLayout$Model) o5).isNotConfiguredWith(i3, i4);
                    if (i5 == 0) { block = 15; continue; }
                case 13:
                    i5 = ((api.androidx.constraintlayout.motion.widget.MotionLayout) self).mBeginState;
                    i6 = -1;
                    if (i5 == i6) { block = 15; continue; }
                case 14:
                    ((api.androidx.constraintlayout.widget.ConstraintLayout) self).$parent$onMeasure(arg1, arg2);
                    oA1 = ((api.androidx.constraintlayout.motion.widget.MotionLayout) self).mModel;
                    oA2 = ((api.androidx.constraintlayout.widget.ConstraintLayout) self).mLayoutWidget;
                    o0 = ((api.androidx.constraintlayout.motion.widget.MotionLayout) self).mScene;
                    o0 = ((api.androidx.constraintlayout.motion.widget.MotionScene) o0).getConstraintSet(i3);
                    o2 = ((api.androidx.constraintlayout.motion.widget.MotionLayout) self).mScene;
                    o2 = ((api.androidx.constraintlayout.motion.widget.MotionScene) o2).getConstraintSet(i4);
                    ((api.androidx.constraintlayout.motion.widget.MotionLayout$Model) oA1).initFrom(oA2, o0, o2);
                    oA1 = ((api.androidx.constraintlayout.motion.widget.MotionLayout) self).mModel;
                    ((api.androidx.constraintlayout.motion.widget.MotionLayout$Model) oA1).reEvaluateState();
                    oA1 = ((api.androidx.constraintlayout.motion.widget.MotionLayout) self).mModel;
                    ((api.androidx.constraintlayout.motion.widget.MotionLayout$Model) oA1).setMeasuredId(i3, i4);
                    block = 18; continue;
                case 15:
                    if (i0 == 0) { block = 17; continue; }
                case 16:
                    ((api.androidx.constraintlayout.widget.ConstraintLayout) self).$parent$onMeasure(arg1, arg2);
                case 17:
                    i1 = i2;
                case 18:
                    arg1 = ((api.androidx.constraintlayout.motion.widget.MotionLayout) self).mMeasureDuringTransition;
                    if (arg1 != 0) { block = 20; continue; }
                case 19:
                    if (i1 == 0) { block = 27; continue; }
                case 20:
                    arg1 = ((api.android.view.View) self).getPaddingTop();
                    arg2 = ((api.android.view.View) self).getPaddingBottom();
                    arg1 = arg1 + arg2;
                    arg2 = ((api.android.view.View) self).getPaddingLeft();
                    i0 = ((api.android.view.View) self).getPaddingRight();
                    arg2 = arg2 + i0;
                    o0 = ((api.androidx.constraintlayout.widget.ConstraintLayout) self).mLayoutWidget;
                    i0 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o0).getWidth();
                    i0 = i0 + arg2;
                    oA2 = ((api.androidx.constraintlayout.widget.ConstraintLayout) self).mLayoutWidget;
                    arg2 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) oA2).getHeight();
                    arg2 = arg2 + arg1;
                    arg1 = ((api.androidx.constraintlayout.motion.widget.MotionLayout) self).mWidthMeasureMode;
                    i1 = -2147483648;
                    if (arg1 == i1) { block = 22; continue; }
                case 21:
                    if (arg1 != 0) { block = 23; continue; }
                case 22:
                    arg1 = ((api.androidx.constraintlayout.motion.widget.MotionLayout) self).mStartWrapWidth;
                    i0 = Float.floatToRawIntBits((float) arg1);
                    i2 = Float.floatToRawIntBits(((api.androidx.constraintlayout.motion.widget.MotionLayout) self).mPostInterpolationPosition);
                    i3 = ((api.androidx.constraintlayout.motion.widget.MotionLayout) self).mEndWrapWidth;
                    i3 = i3 - arg1;
                    arg1 = Float.floatToRawIntBits((float) i3);
                    i2 = Float.floatToRawIntBits(Float.intBitsToFloat(i2) * Float.intBitsToFloat(arg1));
                    i0 = Float.floatToRawIntBits(Float.intBitsToFloat(i0) + Float.intBitsToFloat(i2));
                    i0 = (int) Float.intBitsToFloat(i0);
                    ((api.androidx.constraintlayout.motion.widget.MotionLayout) self).requestLayout();
                case 23:
                    arg1 = ((api.androidx.constraintlayout.motion.widget.MotionLayout) self).mHeightMeasureMode;
                    if (arg1 == i1) { block = 25; continue; }
                case 24:
                    if (arg1 != 0) { block = 26; continue; }
                case 25:
                    arg1 = ((api.androidx.constraintlayout.motion.widget.MotionLayout) self).mStartWrapHeight;
                    arg2 = Float.floatToRawIntBits((float) arg1);
                    i1 = Float.floatToRawIntBits(((api.androidx.constraintlayout.motion.widget.MotionLayout) self).mPostInterpolationPosition);
                    i2 = ((api.androidx.constraintlayout.motion.widget.MotionLayout) self).mEndWrapHeight;
                    i2 = i2 - arg1;
                    arg1 = Float.floatToRawIntBits((float) i2);
                    i1 = Float.floatToRawIntBits(Float.intBitsToFloat(i1) * Float.intBitsToFloat(arg1));
                    arg2 = Float.floatToRawIntBits(Float.intBitsToFloat(arg2) + Float.intBitsToFloat(i1));
                    arg2 = (int) Float.intBitsToFloat(arg2);
                    ((api.androidx.constraintlayout.motion.widget.MotionLayout) self).requestLayout();
                case 26:
                    ((api.android.view.View) self).setMeasuredDimension(i0, arg2);
                case 27:
                    ((api.androidx.constraintlayout.motion.widget.MotionLayout) self).evaluateLayout();
                    return;
            }
        }
    }

    /** onNestedFling(Landroid/view/View;FFZ)Z */
    public static int onNestedFling(Object self, Object arg1, float arg2, float arg3, int arg4) throws Throwable {
        int bits2 = Float.floatToRawIntBits(arg2);
        int bits3 = Float.floatToRawIntBits(arg3);
        int iA1 = 0;
        iA1 = 0;
        arg1 = null;
        return iA1;
    }

    /** onNestedPreFling(Landroid/view/View;FF)Z */
    public static int onNestedPreFling(Object self, Object arg1, float arg2, float arg3) throws Throwable {
        int bits2 = Float.floatToRawIntBits(arg2);
        int bits3 = Float.floatToRawIntBits(arg3);
        int iA1 = 0;
        iA1 = 0;
        arg1 = null;
        return iA1;
    }

    /** onNestedPreScroll(Landroid/view/View;II[II)V */
    public static void onNestedPreScroll(Object self, Object arg1, int arg2, int arg3, Object arg4, int arg5) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o4 = null, oA2 = null, oA5 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, iA1 = 0;
        long l0 = 0L, l6 = 0L, l8 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    oA5 = ((api.androidx.constraintlayout.motion.widget.MotionLayout) self).mScene;
                    if (oA5 != null) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    o0 = ((api.androidx.constraintlayout.motion.widget.MotionScene) oA5).mCurrentTransition;
                    if (o0 == null) { block = 30; continue; }
                case 3:
                    i1 = ((api.androidx.constraintlayout.motion.widget.MotionScene$Transition) o0).isEnabled();
                    if (i1 != 0) { block = 5; continue; }
                case 4:
                    block = 30; continue;
                case 5:
                    i1 = ((api.androidx.constraintlayout.motion.widget.MotionScene$Transition) o0).isEnabled();
                    i2 = -1;
                    if (i1 == 0) { block = 10; continue; }
                case 6:
                    o1 = ((api.androidx.constraintlayout.motion.widget.MotionScene$Transition) o0).getTouchResponse();
                    if (o1 == null) { block = 10; continue; }
                case 7:
                    i1 = ((api.androidx.constraintlayout.motion.widget.TouchResponse) o1).getTouchRegionId();
                    if (i1 == i2) { block = 10; continue; }
                case 8:
                    i3 = ((api.android.view.View) arg1).getId();
                    if (i3 == i1) { block = 10; continue; }
                case 9:
                    return;
                case 10:
                    i1 = ((api.androidx.constraintlayout.motion.widget.MotionScene) oA5).getMoveWhenScrollAtTop();
                    i3 = 0x3f800000;
                    i4 = 0;
                    o4 = null;
                    if (i1 == 0) { block = 18; continue; }
                case 11:
                    o1 = ((api.androidx.constraintlayout.motion.widget.MotionScene$Transition) o0).getTouchResponse();
                    if (o1 == null) { block = 14; continue; }
                case 12:
                    i1 = ((api.androidx.constraintlayout.motion.widget.TouchResponse) o1).getFlags();
                    i1 = i1 & 4;
                    if (i1 == 0) { block = 14; continue; }
                case 13:
                    i2 = arg3;
                case 14:
                    i1 = Float.floatToRawIntBits(((api.androidx.constraintlayout.motion.widget.MotionLayout) self).mTransitionPosition);
                    i5 = bridge.Runtime.cmpl(Float.intBitsToFloat(i1), Float.intBitsToFloat(i3));
                    if (i5 == 0) { block = 16; continue; }
                case 15:
                    i1 = bridge.Runtime.cmpl(Float.intBitsToFloat(i1), Float.intBitsToFloat(i4));
                    if (i1 != 0) { block = 18; continue; }
                case 16:
                    i1 = ((api.android.view.View) arg1).canScrollVertically(i2);
                    if (i1 == 0) { block = 18; continue; }
                case 17:
                    return;
                case 18:
                    o1 = ((api.androidx.constraintlayout.motion.widget.MotionScene$Transition) o0).getTouchResponse();
                    i2 = 0;
                    o2 = null;
                    i5 = 1;
                    if (o1 == null) { block = 25; continue; }
                case 19:
                    o0 = ((api.androidx.constraintlayout.motion.widget.MotionScene$Transition) o0).getTouchResponse();
                    i0 = ((api.androidx.constraintlayout.motion.widget.TouchResponse) o0).getFlags();
                    i0 = i0 & i5;
                    if (i0 == 0) { block = 25; continue; }
                case 20:
                    i0 = Float.floatToRawIntBits((float) arg2);
                    i1 = Float.floatToRawIntBits((float) arg3);
                    i0 = Float.floatToRawIntBits(((api.androidx.constraintlayout.motion.widget.MotionScene) oA5).getProgressDirection(Float.intBitsToFloat(i0), Float.intBitsToFloat(i1)));
                    i1 = Float.floatToRawIntBits(((api.androidx.constraintlayout.motion.widget.MotionLayout) self).mTransitionLastPosition);
                    i6 = bridge.Runtime.cmpg(Float.intBitsToFloat(i1), Float.intBitsToFloat(i4));
                    if (i6 > 0) { block = 22; continue; }
                case 21:
                    i6 = bridge.Runtime.cmpg(Float.intBitsToFloat(i0), Float.intBitsToFloat(i4));
                    if (i6 < 0) { block = 24; continue; }
                case 22:
                    i1 = bridge.Runtime.cmpl(Float.intBitsToFloat(i1), Float.intBitsToFloat(i3));
                    if (i1 < 0) { block = 25; continue; }
                case 23:
                    i0 = bridge.Runtime.cmpl(Float.intBitsToFloat(i0), Float.intBitsToFloat(i4));
                    if (i0 <= 0) { block = 25; continue; }
                case 24:
                    ((api.android.view.View) arg1).setNestedScrollingEnabled(i2);
                    oA2 = api.androidx.constraintlayout.motion.widget.MotionLayout$3.$allocate();
                    ((api.androidx.constraintlayout.motion.widget.MotionLayout$3) oA2).$init(self, arg1);
                    ((api.android.view.View) arg1).post(oA2);
                    return;
                case 25:
                    iA1 = Float.floatToRawIntBits(((api.androidx.constraintlayout.motion.widget.MotionLayout) self).mTransitionPosition);
                    l0 = ((api.androidx.constraintlayout.motion.widget.MotionLayout) self).getNanoTime();
                    i3 = Float.floatToRawIntBits((float) arg2);
                    ((api.androidx.constraintlayout.motion.widget.MotionLayout) self).mScrollTargetDX = Float.intBitsToFloat(i3);
                    i4 = Float.floatToRawIntBits((float) arg3);
                    ((api.androidx.constraintlayout.motion.widget.MotionLayout) self).mScrollTargetDY = Float.intBitsToFloat(i4);
                    l6 = ((api.androidx.constraintlayout.motion.widget.MotionLayout) self).mScrollTargetTime;
                    l6 = l0 - l6;
                    l6 = Double.doubleToRawLongBits((double) l6);
                    l8 = 4472406533629990549L;
                    l6 = Double.doubleToRawLongBits(Double.longBitsToDouble(l6) * Double.longBitsToDouble(l8));
                    i6 = Float.floatToRawIntBits((float) Double.longBitsToDouble(l6));
                    ((api.androidx.constraintlayout.motion.widget.MotionLayout) self).mScrollTargetDT = Float.intBitsToFloat(i6);
                    ((api.androidx.constraintlayout.motion.widget.MotionLayout) self).mScrollTargetTime = l0;
                    ((api.androidx.constraintlayout.motion.widget.MotionScene) oA5).processScrollMove(Float.intBitsToFloat(i3), Float.intBitsToFloat(i4));
                    arg5 = Float.floatToRawIntBits(((api.androidx.constraintlayout.motion.widget.MotionLayout) self).mTransitionPosition);
                    iA1 = bridge.Runtime.cmpl(Float.intBitsToFloat(iA1), Float.intBitsToFloat(arg5));
                    if (iA1 == 0) { block = 27; continue; }
                case 26:
                    ((int[]) arg4)[i2] = arg2;
                    ((int[]) arg4)[i5] = arg3;
                case 27:
                    ((api.androidx.constraintlayout.motion.widget.MotionLayout) self).evaluate(i2);
                    iA1 = ((int[]) arg4)[i2];
                    if (iA1 != 0) { block = 29; continue; }
                case 28:
                    iA1 = ((int[]) arg4)[i5];
                    if (iA1 == 0) { block = 30; continue; }
                case 29:
                    ((api.androidx.constraintlayout.motion.widget.MotionLayout) self).mUndergoingMotion = i5;
                case 30:
                    return;
            }
        }
    }

    /** onNestedScroll(Landroid/view/View;IIIII)V */
    public static void onNestedScroll(Object self, Object arg1, int arg2, int arg3, int arg4, int arg5, int arg6) throws Throwable {
        return;
    }

    /** onNestedScroll(Landroid/view/View;IIIII[I)V */
    public static void onNestedScroll$2(Object self, Object arg1, int arg2, int arg3, int arg4, int arg5, int arg6, Object arg7) throws Throwable {
        Object oA6 = null;
        int iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    iA1 = ((api.androidx.constraintlayout.motion.widget.MotionLayout) self).mUndergoingMotion;
                    arg6 = 0;
                    oA6 = null;
                    if (iA1 != 0) { block = 3; continue; }
                case 1:
                    if (arg2 != 0) { block = 3; continue; }
                case 2:
                    if (arg3 == 0) { block = 4; continue; }
                case 3:
                    iA1 = ((int[]) arg7)[arg6];
                    iA1 = iA1 + arg4;
                    ((int[]) arg7)[arg6] = iA1;
                    iA1 = 1;
                    arg2 = ((int[]) arg7)[iA1];
                    arg2 = arg2 + arg5;
                    ((int[]) arg7)[iA1] = arg2;
                case 4:
                    ((api.androidx.constraintlayout.motion.widget.MotionLayout) self).mUndergoingMotion = arg6;
                    return;
            }
        }
    }

    /** onNestedScrollAccepted(Landroid/view/View;Landroid/view/View;II)V */
    public static void onNestedScrollAccepted(Object self, Object arg1, Object arg2, int arg3, int arg4) throws Throwable {
        int iA1 = 0;
        long lA1 = 0L;
        lA1 = ((api.androidx.constraintlayout.motion.widget.MotionLayout) self).getNanoTime();
        ((api.androidx.constraintlayout.motion.widget.MotionLayout) self).mScrollTargetTime = lA1;
        iA1 = 0;
        arg1 = null;
        ((api.androidx.constraintlayout.motion.widget.MotionLayout) self).mScrollTargetDT = Float.intBitsToFloat(iA1);
        ((api.androidx.constraintlayout.motion.widget.MotionLayout) self).mScrollTargetDX = Float.intBitsToFloat(iA1);
        ((api.androidx.constraintlayout.motion.widget.MotionLayout) self).mScrollTargetDY = Float.intBitsToFloat(iA1);
        return;
    }

    /** onNewStateAttachHandlers()V */
    public static void onNewStateAttachHandlers(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.constraintlayout.motion.widget.MotionLayout) self).mScene;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    i1 = ((api.androidx.constraintlayout.motion.widget.MotionLayout) self).mCurrentState;
                    i0 = ((api.androidx.constraintlayout.motion.widget.MotionScene) o0).autoTransition(self, i1);
                    if (i0 == 0) { block = 4; continue; }
                case 3:
                    ((api.androidx.constraintlayout.motion.widget.MotionLayout) self).requestLayout();
                    return;
                case 4:
                    i0 = ((api.androidx.constraintlayout.motion.widget.MotionLayout) self).mCurrentState;
                    i1 = -1;
                    if (i0 == i1) { block = 6; continue; }
                case 5:
                    o1 = ((api.androidx.constraintlayout.motion.widget.MotionLayout) self).mScene;
                    ((api.androidx.constraintlayout.motion.widget.MotionScene) o1).addOnClickListeners(self, i0);
                case 6:
                    o0 = ((api.androidx.constraintlayout.motion.widget.MotionLayout) self).mScene;
                    i0 = ((api.androidx.constraintlayout.motion.widget.MotionScene) o0).supportTouch();
                    if (i0 == 0) { block = 8; continue; }
                case 7:
                    o0 = ((api.androidx.constraintlayout.motion.widget.MotionLayout) self).mScene;
                    ((api.androidx.constraintlayout.motion.widget.MotionScene) o0).setupTouch();
                case 8:
                    return;
            }
        }
    }

    /** onRtlPropertiesChanged(I)V */
    public static void onRtlPropertiesChanged(Object self, int arg1) throws Throwable {
        Object oA1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    oA1 = ((api.androidx.constraintlayout.motion.widget.MotionLayout) self).mScene;
                    if (oA1 == null) { block = 2; continue; }
                case 1:
                    i0 = ((api.androidx.constraintlayout.widget.ConstraintLayout) self).isRtl();
                    ((api.androidx.constraintlayout.motion.widget.MotionScene) oA1).setRtl(i0);
                case 2:
                    return;
            }
        }
    }

    /** onStartNestedScroll(Landroid/view/View;Landroid/view/View;II)Z */
    public static int onStartNestedScroll(Object self, Object arg1, Object arg2, int arg3, int arg4) throws Throwable {
        int iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg1 = ((api.androidx.constraintlayout.motion.widget.MotionLayout) self).mScene;
                    if (arg1 == null) { block = 6; continue; }
                case 1:
                    arg1 = ((api.androidx.constraintlayout.motion.widget.MotionScene) arg1).mCurrentTransition;
                    if (arg1 == null) { block = 6; continue; }
                case 2:
                    arg1 = ((api.androidx.constraintlayout.motion.widget.MotionScene$Transition) arg1).getTouchResponse();
                    if (arg1 == null) { block = 6; continue; }
                case 3:
                    arg1 = ((api.androidx.constraintlayout.motion.widget.MotionLayout) self).mScene;
                    arg1 = ((api.androidx.constraintlayout.motion.widget.MotionScene) arg1).mCurrentTransition;
                    arg1 = ((api.androidx.constraintlayout.motion.widget.MotionScene$Transition) arg1).getTouchResponse();
                    iA1 = ((api.androidx.constraintlayout.motion.widget.TouchResponse) arg1).getFlags();
                    iA1 = iA1 & 2;
                    if (iA1 == 0) { block = 5; continue; }
                case 4:
                    block = 6; continue;
                case 5:
                    iA1 = 1;
                    return iA1;
                case 6:
                    iA1 = 0;
                    arg1 = null;
                    return iA1;
            }
        }
    }

    /** onStopNestedScroll(Landroid/view/View;I)V */
    public static void onStopNestedScroll(Object self, Object arg1, int arg2) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg1 = ((api.androidx.constraintlayout.motion.widget.MotionLayout) self).mScene;
                    if (arg1 == null) { block = 4; continue; }
                case 1:
                    arg2 = Float.floatToRawIntBits(((api.androidx.constraintlayout.motion.widget.MotionLayout) self).mScrollTargetDT);
                    i0 = 0;
                    o0 = null;
                    i0 = bridge.Runtime.cmpl(Float.intBitsToFloat(arg2), Float.intBitsToFloat(i0));
                    if (i0 != 0) { block = 3; continue; }
                case 2:
                    block = 4; continue;
                case 3:
                    i0 = Float.floatToRawIntBits(((api.androidx.constraintlayout.motion.widget.MotionLayout) self).mScrollTargetDX);
                    i0 = Float.floatToRawIntBits(Float.intBitsToFloat(i0) / Float.intBitsToFloat(arg2));
                    i1 = Float.floatToRawIntBits(((api.androidx.constraintlayout.motion.widget.MotionLayout) self).mScrollTargetDY);
                    i1 = Float.floatToRawIntBits(Float.intBitsToFloat(i1) / Float.intBitsToFloat(arg2));
                    ((api.androidx.constraintlayout.motion.widget.MotionScene) arg1).processScrollUp(Float.intBitsToFloat(i0), Float.intBitsToFloat(i1));
                case 4:
                    return;
            }
        }
    }

    /** onTouchEvent(Landroid/view/MotionEvent;)Z */
    public static int onTouchEvent(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.constraintlayout.motion.widget.MotionLayout) self).mScene;
                    if (o0 == null) { block = 7; continue; }
                case 1:
                    i1 = ((api.androidx.constraintlayout.motion.widget.MotionLayout) self).mInteractionEnabled;
                    if (i1 == 0) { block = 7; continue; }
                case 2:
                    i0 = ((api.androidx.constraintlayout.motion.widget.MotionScene) o0).supportTouch();
                    if (i0 == 0) { block = 7; continue; }
                case 3:
                    o0 = ((api.androidx.constraintlayout.motion.widget.MotionLayout) self).mScene;
                    o0 = ((api.androidx.constraintlayout.motion.widget.MotionScene) o0).mCurrentTransition;
                    if (o0 == null) { block = 6; continue; }
                case 4:
                    i0 = ((api.androidx.constraintlayout.motion.widget.MotionScene$Transition) o0).isEnabled();
                    if (i0 != 0) { block = 6; continue; }
                case 5:
                    iA1 = ((api.android.view.View) self).$parent$onTouchEvent(arg1);
                    return iA1;
                case 6:
                    o0 = ((api.androidx.constraintlayout.motion.widget.MotionLayout) self).mScene;
                    i1 = ((api.androidx.constraintlayout.motion.widget.MotionLayout) self).getCurrentState();
                    ((api.androidx.constraintlayout.motion.widget.MotionScene) o0).processTouchEvent(arg1, i1, self);
                    iA1 = 1;
                    return iA1;
                case 7:
                    iA1 = ((api.android.view.View) self).$parent$onTouchEvent(arg1);
                    return iA1;
            }
        }
    }

    /** onViewAdded(Landroid/view/View;)V */
    public static void onViewAdded(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.androidx.constraintlayout.widget.ConstraintLayout) self).$parent$onViewAdded(arg1);
                    i0 = (arg1 instanceof api.androidx.constraintlayout.motion.widget.MotionHelper ? 1 : 0);
                    if (i0 == 0) { block = 15; continue; }
                case 1:
                    arg1 = bridge.Runtime.cast(arg1, api.androidx.constraintlayout.motion.widget.MotionHelper.class);
                    o0 = ((api.androidx.constraintlayout.motion.widget.MotionLayout) self).mTransitionListeners;
                    if (o0 != null) { block = 3; continue; }
                case 2:
                    o0 = api.java.util.concurrent.CopyOnWriteArrayList.$allocate();
                    ((api.java.util.concurrent.CopyOnWriteArrayList) o0).$init();
                    ((api.androidx.constraintlayout.motion.widget.MotionLayout) self).mTransitionListeners = o0;
                case 3:
                    o0 = ((api.androidx.constraintlayout.motion.widget.MotionLayout) self).mTransitionListeners;
                    ((api.java.util.concurrent.CopyOnWriteArrayList) o0).add(arg1);
                    i0 = ((api.androidx.constraintlayout.motion.widget.MotionHelper) arg1).isUsedOnShow();
                    if (i0 == 0) { block = 7; continue; }
                case 4:
                    o0 = ((api.androidx.constraintlayout.motion.widget.MotionLayout) self).mOnShowHelpers;
                    if (o0 != null) { block = 6; continue; }
                case 5:
                    o0 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o0).$init();
                    ((api.androidx.constraintlayout.motion.widget.MotionLayout) self).mOnShowHelpers = o0;
                case 6:
                    o0 = ((api.androidx.constraintlayout.motion.widget.MotionLayout) self).mOnShowHelpers;
                    ((api.java.util.ArrayList) o0).add(arg1);
                case 7:
                    i0 = ((api.androidx.constraintlayout.motion.widget.MotionHelper) arg1).isUseOnHide();
                    if (i0 == 0) { block = 11; continue; }
                case 8:
                    o0 = ((api.androidx.constraintlayout.motion.widget.MotionLayout) self).mOnHideHelpers;
                    if (o0 != null) { block = 10; continue; }
                case 9:
                    o0 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o0).$init();
                    ((api.androidx.constraintlayout.motion.widget.MotionLayout) self).mOnHideHelpers = o0;
                case 10:
                    o0 = ((api.androidx.constraintlayout.motion.widget.MotionLayout) self).mOnHideHelpers;
                    ((api.java.util.ArrayList) o0).add(arg1);
                case 11:
                    i0 = ((api.androidx.constraintlayout.motion.widget.MotionHelper) arg1).isDecorator();
                    if (i0 == 0) { block = 15; continue; }
                case 12:
                    o0 = ((api.androidx.constraintlayout.motion.widget.MotionLayout) self).mDecoratorsHelpers;
                    if (o0 != null) { block = 14; continue; }
                case 13:
                    o0 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o0).$init();
                    ((api.androidx.constraintlayout.motion.widget.MotionLayout) self).mDecoratorsHelpers = o0;
                case 14:
                    o0 = ((api.androidx.constraintlayout.motion.widget.MotionLayout) self).mDecoratorsHelpers;
                    ((api.java.util.ArrayList) o0).add(arg1);
                case 15:
                    return;
            }
        }
    }

    /** onViewRemoved(Landroid/view/View;)V */
    public static void onViewRemoved(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.androidx.constraintlayout.widget.ConstraintLayout) self).$parent$onViewRemoved(arg1);
                    o0 = ((api.androidx.constraintlayout.motion.widget.MotionLayout) self).mOnShowHelpers;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    ((api.java.util.ArrayList) o0).remove(arg1);
                case 2:
                    o0 = ((api.androidx.constraintlayout.motion.widget.MotionLayout) self).mOnHideHelpers;
                    if (o0 == null) { block = 4; continue; }
                case 3:
                    ((api.java.util.ArrayList) o0).remove(arg1);
                case 4:
                    return;
            }
        }
    }

    /** parseLayoutDescription(I)V */
    public static void parseLayoutDescription(Object self, int arg1) throws Throwable {
        Object oA1 = null;
        arg1 = 0;
        oA1 = null;
        ((api.androidx.constraintlayout.widget.ConstraintLayout) self).mConstraintLayoutSpec = oA1;
        return;
    }

    /** rebuildMotion()V */
    public static void rebuildMotion(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = "MotionLayout";
        o1 = "This method is deprecated. Please call rebuildScene() instead.";
        api.io.sentry.android.core.SentryLogcatAdapter.d(o0, o1);
        ((api.androidx.constraintlayout.motion.widget.MotionLayout) self).rebuildScene();
        return;
    }

    /** rebuildScene()V */
    public static void rebuildScene(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.constraintlayout.motion.widget.MotionLayout) self).mModel;
        ((api.androidx.constraintlayout.motion.widget.MotionLayout$Model) o0).reEvaluateState();
        ((api.android.view.View) self).invalidate();
        return;
    }

    /** removeTransitionListener(Landroidx/constraintlayout/motion/widget/MotionLayout$TransitionListener;)Z */
    public static int removeTransitionListener(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.constraintlayout.motion.widget.MotionLayout) self).mTransitionListeners;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    iA1 = 0;
                    arg1 = null;
                    return iA1;
                case 2:
                    iA1 = ((api.java.util.concurrent.CopyOnWriteArrayList) o0).remove(arg1);
                    return iA1;
            }
        }
    }

    /** requestLayout()V */
    public static void requestLayout(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.androidx.constraintlayout.motion.widget.MotionLayout) self).mMeasureDuringTransition;
                    if (i0 != 0) { block = 6; continue; }
                case 1:
                    i0 = ((api.androidx.constraintlayout.motion.widget.MotionLayout) self).mCurrentState;
                    i1 = -1;
                    if (i0 != i1) { block = 6; continue; }
                case 2:
                    o0 = ((api.androidx.constraintlayout.motion.widget.MotionLayout) self).mScene;
                    if (o0 == null) { block = 6; continue; }
                case 3:
                    o0 = ((api.androidx.constraintlayout.motion.widget.MotionScene) o0).mCurrentTransition;
                    if (o0 == null) { block = 6; continue; }
                case 4:
                    i0 = ((api.androidx.constraintlayout.motion.widget.MotionScene$Transition) o0).getLayoutDuringTransition();
                    if (i0 != 0) { block = 6; continue; }
                case 5:
                    return;
                case 6:
                    ((api.androidx.constraintlayout.widget.ConstraintLayout) self).$parent$requestLayout();
                    return;
            }
        }
    }

    /** rotateTo(II)V */
    public static void rotateTo(Object self, int arg1, int arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, oA1 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 1;
                    ((api.androidx.constraintlayout.motion.widget.MotionLayout) self).mInRotation = i0;
                    i1 = ((api.android.view.View) self).getWidth();
                    ((api.androidx.constraintlayout.motion.widget.MotionLayout) self).mPreRotateWidth = i1;
                    i1 = ((api.android.view.View) self).getHeight();
                    ((api.androidx.constraintlayout.motion.widget.MotionLayout) self).mPreRotateHeight = i1;
                    o1 = ((api.android.view.View) self).getDisplay();
                    i1 = ((api.android.view.Display) o1).getRotation();
                    i2 = i1 + 1;
                    i2 = i2 % 4;
                    i3 = ((api.androidx.constraintlayout.motion.widget.MotionLayout) self).mPreviouseRotation;
                    i3 = i3 + i0;
                    i3 = i3 % 4;
                    if (i2 <= i3) { block = 2; continue; }
                case 1:
                    block = 3; continue;
                case 2:
                    i0 = 2;
                case 3:
                    ((api.androidx.constraintlayout.motion.widget.MotionLayout) self).mRotatMode = i0;
                    ((api.androidx.constraintlayout.motion.widget.MotionLayout) self).mPreviouseRotation = i1;
                    i0 = ((api.android.view.ViewGroup) self).getChildCount();
                    i1 = 0;
                    o1 = null;
                case 4:
                    if (i1 >= i0) { block = 8; continue; }
                case 5:
                    o2 = ((api.android.view.ViewGroup) self).getChildAt(i1);
                    o3 = ((api.androidx.constraintlayout.motion.widget.MotionLayout) self).mPreRotate;
                    o3 = ((api.java.util.HashMap) o3).get(o2);
                    o3 = bridge.Runtime.cast(o3, api.androidx.constraintlayout.motion.utils.ViewState.class);
                    if (o3 != null) { block = 7; continue; }
                case 6:
                    o3 = api.androidx.constraintlayout.motion.utils.ViewState.$allocate();
                    ((api.androidx.constraintlayout.motion.utils.ViewState) o3).$init();
                    o4 = ((api.androidx.constraintlayout.motion.widget.MotionLayout) self).mPreRotate;
                    ((api.java.util.HashMap) o4).put(o2, o3);
                case 7:
                    ((api.androidx.constraintlayout.motion.utils.ViewState) o3).getState(o2);
                    i1 = i1 + 1;
                    block = 4; continue;
                case 8:
                    i0 = -1;
                    ((api.androidx.constraintlayout.motion.widget.MotionLayout) self).mBeginState = i0;
                    ((api.androidx.constraintlayout.motion.widget.MotionLayout) self).mEndState = arg1;
                    o1 = ((api.androidx.constraintlayout.motion.widget.MotionLayout) self).mScene;
                    ((api.androidx.constraintlayout.motion.widget.MotionScene) o1).setTransition(i0, arg1);
                    oA1 = ((api.androidx.constraintlayout.motion.widget.MotionLayout) self).mModel;
                    o0 = ((api.androidx.constraintlayout.widget.ConstraintLayout) self).mLayoutWidget;
                    o1 = ((api.androidx.constraintlayout.motion.widget.MotionLayout) self).mScene;
                    i2 = ((api.androidx.constraintlayout.motion.widget.MotionLayout) self).mEndState;
                    o1 = ((api.androidx.constraintlayout.motion.widget.MotionScene) o1).getConstraintSet(i2);
                    i2 = 0;
                    o2 = null;
                    ((api.androidx.constraintlayout.motion.widget.MotionLayout$Model) oA1).initFrom(o0, o2, o1);
                    arg1 = 0;
                    oA1 = null;
                    ((api.androidx.constraintlayout.motion.widget.MotionLayout) self).mTransitionPosition = Float.intBitsToFloat(arg1);
                    ((api.androidx.constraintlayout.motion.widget.MotionLayout) self).mTransitionLastPosition = Float.intBitsToFloat(arg1);
                    ((api.android.view.View) self).invalidate();
                    oA1 = api.androidx.constraintlayout.motion.widget.MotionLayout$2.$allocate();
                    ((api.androidx.constraintlayout.motion.widget.MotionLayout$2) oA1).$init(self);
                    ((api.androidx.constraintlayout.motion.widget.MotionLayout) self).transitionToEnd(oA1);
                    if (arg2 <= 0) { block = 10; continue; }
                case 9:
                    arg1 = Float.floatToRawIntBits((float) arg2);
                    arg2 = 0x447a0000;
                    arg1 = Float.floatToRawIntBits(Float.intBitsToFloat(arg1) / Float.intBitsToFloat(arg2));
                    ((api.androidx.constraintlayout.motion.widget.MotionLayout) self).mTransitionDuration = Float.intBitsToFloat(arg1);
                case 10:
                    return;
            }
        }
    }

    /** scheduleTransitionTo(I)V */
    public static void scheduleTransitionTo(Object self, int arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.androidx.constraintlayout.motion.widget.MotionLayout) self).getCurrentState();
                    i1 = -1;
                    if (i0 != i1) { block = 2; continue; }
                case 1:
                    ((api.androidx.constraintlayout.motion.widget.MotionLayout) self).transitionToState(arg1);
                    block = 7; continue;
                case 2:
                    o0 = ((api.androidx.constraintlayout.motion.widget.MotionLayout) self).mScheduledTransitionTo;
                    if (o0 != null) { block = 4; continue; }
                case 3:
                    i0 = 4;
                    o0 = new int[i0];
                    ((api.androidx.constraintlayout.motion.widget.MotionLayout) self).mScheduledTransitionTo = o0;
                    block = 6; continue;
                case 4:
                    i1 = java.lang.reflect.Array.getLength(o0);
                    i2 = ((api.androidx.constraintlayout.motion.widget.MotionLayout) self).mScheduledTransitions;
                    if (i1 > i2) { block = 6; continue; }
                case 5:
                    i1 = java.lang.reflect.Array.getLength(o0);
                    i1 = i1 * 2;
                    o0 = api.java.util.Arrays.copyOf$4(o0, i1);
                    ((api.androidx.constraintlayout.motion.widget.MotionLayout) self).mScheduledTransitionTo = o0;
                case 6:
                    o0 = ((api.androidx.constraintlayout.motion.widget.MotionLayout) self).mScheduledTransitionTo;
                    i1 = ((api.androidx.constraintlayout.motion.widget.MotionLayout) self).mScheduledTransitions;
                    i2 = i1 + 1;
                    ((api.androidx.constraintlayout.motion.widget.MotionLayout) self).mScheduledTransitions = i2;
                    ((int[]) o0)[i1] = arg1;
                case 7:
                    return;
            }
        }
    }

    /** setDebugMode(I)V */
    public static void setDebugMode(Object self, int arg1) throws Throwable {
        ((api.androidx.constraintlayout.motion.widget.MotionLayout) self).mDebugPath = arg1;
        ((api.android.view.View) self).invalidate();
        return;
    }

    /** setDelayedApplicationOfInitialState(Z)V */
    public static void setDelayedApplicationOfInitialState(Object self, int arg1) throws Throwable {
        ((api.androidx.constraintlayout.motion.widget.MotionLayout) self).mDelayedApply = arg1;
        return;
    }

    /** setInteractionEnabled(Z)V */
    public static void setInteractionEnabled(Object self, int arg1) throws Throwable {
        ((api.androidx.constraintlayout.motion.widget.MotionLayout) self).mInteractionEnabled = arg1;
        return;
    }

    /** setInterpolatedProgress(F)V */
    public static void setInterpolatedProgress(Object self, float arg1) throws Throwable {
        int bits1 = Float.floatToRawIntBits(arg1);
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.constraintlayout.motion.widget.MotionLayout) self).mScene;
                    if (o0 == null) { block = 3; continue; }
                case 1:
                    o0 = api.androidx.constraintlayout.motion.widget.MotionLayout$TransitionState.MOVING;
                    ((api.androidx.constraintlayout.motion.widget.MotionLayout) self).setState(o0);
                    o0 = ((api.androidx.constraintlayout.motion.widget.MotionLayout) self).mScene;
                    o0 = ((api.androidx.constraintlayout.motion.widget.MotionScene) o0).getInterpolator();
                    if (o0 == null) { block = 3; continue; }
                case 2:
                    bits1 = Float.floatToRawIntBits(((api.android.animation.TimeInterpolator) o0).getInterpolation(Float.intBitsToFloat(bits1)));
                    ((api.androidx.constraintlayout.motion.widget.MotionLayout) self).setProgress(Float.intBitsToFloat(bits1));
                    return;
                case 3:
                    ((api.androidx.constraintlayout.motion.widget.MotionLayout) self).setProgress(Float.intBitsToFloat(bits1));
                    return;
            }
        }
    }

    /** setOnHide(F)V */
    public static void setOnHide(Object self, float arg1) throws Throwable {
        int bits1 = Float.floatToRawIntBits(arg1);
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.constraintlayout.motion.widget.MotionLayout) self).mOnHideHelpers;
                    if (o0 == null) { block = 4; continue; }
                case 1:
                    i0 = ((api.java.util.ArrayList) o0).size();
                    i1 = 0;
                    o1 = null;
                case 2:
                    if (i1 >= i0) { block = 4; continue; }
                case 3:
                    o2 = ((api.androidx.constraintlayout.motion.widget.MotionLayout) self).mOnHideHelpers;
                    o2 = ((api.java.util.ArrayList) o2).get(i1);
                    o2 = bridge.Runtime.cast(o2, api.androidx.constraintlayout.motion.widget.MotionHelper.class);
                    ((api.androidx.constraintlayout.motion.widget.MotionHelper) o2).setProgress(Float.intBitsToFloat(bits1));
                    i1 = i1 + 1;
                    block = 2; continue;
                case 4:
                    return;
            }
        }
    }

    /** setOnShow(F)V */
    public static void setOnShow(Object self, float arg1) throws Throwable {
        int bits1 = Float.floatToRawIntBits(arg1);
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.constraintlayout.motion.widget.MotionLayout) self).mOnShowHelpers;
                    if (o0 == null) { block = 4; continue; }
                case 1:
                    i0 = ((api.java.util.ArrayList) o0).size();
                    i1 = 0;
                    o1 = null;
                case 2:
                    if (i1 >= i0) { block = 4; continue; }
                case 3:
                    o2 = ((api.androidx.constraintlayout.motion.widget.MotionLayout) self).mOnShowHelpers;
                    o2 = ((api.java.util.ArrayList) o2).get(i1);
                    o2 = bridge.Runtime.cast(o2, api.androidx.constraintlayout.motion.widget.MotionHelper.class);
                    ((api.androidx.constraintlayout.motion.widget.MotionHelper) o2).setProgress(Float.intBitsToFloat(bits1));
                    i1 = i1 + 1;
                    block = 2; continue;
                case 4:
                    return;
            }
        }
    }

    /** setProgress(F)V */
    public static void setProgress(Object self, float arg1) throws Throwable {
        int bits1 = Float.floatToRawIntBits(arg1);
        Object o0 = null, o1 = null, o3 = null, o4 = null, oA1 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0;
        long l1 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 0;
                    o0 = null;
                    i1 = bridge.Runtime.cmpg(Float.intBitsToFloat(bits1), Float.intBitsToFloat(i0));
                    i2 = 0x3f800000;
                    if (i1 < 0) { block = 2; continue; }
                case 1:
                    i3 = bridge.Runtime.cmpl(Float.intBitsToFloat(bits1), Float.intBitsToFloat(i2));
                    if (i3 <= 0) { block = 3; continue; }
                case 2:
                    o3 = "MotionLayout";
                    o4 = "Warning! Progress is defined for values between 0.0 and 1.0 inclusive";
                    api.io.sentry.android.core.SentryLogcatAdapter.f(o3, o4);
                case 3:
                    i3 = ((api.androidx.constraintlayout.motion.widget.MotionLayout) self).isAttachedToWindow();
                    if (i3 != 0) { block = 7; continue; }
                case 4:
                    o0 = ((api.androidx.constraintlayout.motion.widget.MotionLayout) self).mStateCache;
                    if (o0 != null) { block = 6; continue; }
                case 5:
                    o0 = api.androidx.constraintlayout.motion.widget.MotionLayout$StateCache.$allocate();
                    ((api.androidx.constraintlayout.motion.widget.MotionLayout$StateCache) o0).$init(self);
                    ((api.androidx.constraintlayout.motion.widget.MotionLayout) self).mStateCache = o0;
                case 6:
                    o0 = ((api.androidx.constraintlayout.motion.widget.MotionLayout) self).mStateCache;
                    ((api.androidx.constraintlayout.motion.widget.MotionLayout$StateCache) o0).setProgress(Float.intBitsToFloat(bits1));
                    return;
                case 7:
                    if (i1 > 0) { block = 13; continue; }
                case 8:
                    i1 = Float.floatToRawIntBits(((api.androidx.constraintlayout.motion.widget.MotionLayout) self).mTransitionLastPosition);
                    i1 = bridge.Runtime.cmpl(Float.intBitsToFloat(i1), Float.intBitsToFloat(i2));
                    if (i1 != 0) { block = 11; continue; }
                case 9:
                    i1 = ((api.androidx.constraintlayout.motion.widget.MotionLayout) self).mCurrentState;
                    i2 = ((api.androidx.constraintlayout.motion.widget.MotionLayout) self).mEndState;
                    if (i1 != i2) { block = 11; continue; }
                case 10:
                    o1 = api.androidx.constraintlayout.motion.widget.MotionLayout$TransitionState.MOVING;
                    ((api.androidx.constraintlayout.motion.widget.MotionLayout) self).setState(o1);
                case 11:
                    i1 = ((api.androidx.constraintlayout.motion.widget.MotionLayout) self).mBeginState;
                    ((api.androidx.constraintlayout.motion.widget.MotionLayout) self).mCurrentState = i1;
                    i1 = Float.floatToRawIntBits(((api.androidx.constraintlayout.motion.widget.MotionLayout) self).mTransitionLastPosition);
                    i0 = bridge.Runtime.cmpl(Float.intBitsToFloat(i1), Float.intBitsToFloat(i0));
                    if (i0 != 0) { block = 20; continue; }
                case 12:
                    o0 = api.androidx.constraintlayout.motion.widget.MotionLayout$TransitionState.FINISHED;
                    ((api.androidx.constraintlayout.motion.widget.MotionLayout) self).setState(o0);
                    block = 20; continue;
                case 13:
                    i1 = bridge.Runtime.cmpl(Float.intBitsToFloat(bits1), Float.intBitsToFloat(i2));
                    if (i1 < 0) { block = 19; continue; }
                case 14:
                    i1 = Float.floatToRawIntBits(((api.androidx.constraintlayout.motion.widget.MotionLayout) self).mTransitionLastPosition);
                    i0 = bridge.Runtime.cmpl(Float.intBitsToFloat(i1), Float.intBitsToFloat(i0));
                    if (i0 != 0) { block = 17; continue; }
                case 15:
                    i0 = ((api.androidx.constraintlayout.motion.widget.MotionLayout) self).mCurrentState;
                    i1 = ((api.androidx.constraintlayout.motion.widget.MotionLayout) self).mBeginState;
                    if (i0 != i1) { block = 17; continue; }
                case 16:
                    o0 = api.androidx.constraintlayout.motion.widget.MotionLayout$TransitionState.MOVING;
                    ((api.androidx.constraintlayout.motion.widget.MotionLayout) self).setState(o0);
                case 17:
                    i0 = ((api.androidx.constraintlayout.motion.widget.MotionLayout) self).mEndState;
                    ((api.androidx.constraintlayout.motion.widget.MotionLayout) self).mCurrentState = i0;
                    i0 = Float.floatToRawIntBits(((api.androidx.constraintlayout.motion.widget.MotionLayout) self).mTransitionLastPosition);
                    i0 = bridge.Runtime.cmpl(Float.intBitsToFloat(i0), Float.intBitsToFloat(i2));
                    if (i0 != 0) { block = 20; continue; }
                case 18:
                    o0 = api.androidx.constraintlayout.motion.widget.MotionLayout$TransitionState.FINISHED;
                    ((api.androidx.constraintlayout.motion.widget.MotionLayout) self).setState(o0);
                    block = 20; continue;
                case 19:
                    i0 = -1;
                    ((api.androidx.constraintlayout.motion.widget.MotionLayout) self).mCurrentState = i0;
                    o0 = api.androidx.constraintlayout.motion.widget.MotionLayout$TransitionState.MOVING;
                    ((api.androidx.constraintlayout.motion.widget.MotionLayout) self).setState(o0);
                case 20:
                    o0 = ((api.androidx.constraintlayout.motion.widget.MotionLayout) self).mScene;
                    if (o0 != null) { block = 22; continue; }
                case 21:
                    return;
                case 22:
                    i0 = 1;
                    ((api.androidx.constraintlayout.motion.widget.MotionLayout) self).mTransitionInstantly = i0;
                    ((api.androidx.constraintlayout.motion.widget.MotionLayout) self).mTransitionGoalPosition = Float.intBitsToFloat(bits1);
                    ((api.androidx.constraintlayout.motion.widget.MotionLayout) self).mTransitionPosition = Float.intBitsToFloat(bits1);
                    l1 = -1L;
                    ((api.androidx.constraintlayout.motion.widget.MotionLayout) self).mTransitionLastTime = l1;
                    ((api.androidx.constraintlayout.motion.widget.MotionLayout) self).mAnimationStartTime = l1;
                    bits1 = 0;
                    oA1 = null;
                    ((api.androidx.constraintlayout.motion.widget.MotionLayout) self).mInterpolator = oA1;
                    ((api.androidx.constraintlayout.motion.widget.MotionLayout) self).mInTransition = i0;
                    ((api.android.view.View) self).invalidate();
                    return;
            }
        }
    }

    /** setProgress(FF)V */
    public static void setProgress$2(Object self, float arg1, float arg2) throws Throwable {
        int bits1 = Float.floatToRawIntBits(arg1);
        int bits2 = Float.floatToRawIntBits(arg2);
        Object o0 = null, oA1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.androidx.constraintlayout.motion.widget.MotionLayout) self).isAttachedToWindow();
                    if (i0 != 0) { block = 4; continue; }
                case 1:
                    o0 = ((api.androidx.constraintlayout.motion.widget.MotionLayout) self).mStateCache;
                    if (o0 != null) { block = 3; continue; }
                case 2:
                    o0 = api.androidx.constraintlayout.motion.widget.MotionLayout$StateCache.$allocate();
                    ((api.androidx.constraintlayout.motion.widget.MotionLayout$StateCache) o0).$init(self);
                    ((api.androidx.constraintlayout.motion.widget.MotionLayout) self).mStateCache = o0;
                case 3:
                    o0 = ((api.androidx.constraintlayout.motion.widget.MotionLayout) self).mStateCache;
                    ((api.androidx.constraintlayout.motion.widget.MotionLayout$StateCache) o0).setProgress(Float.intBitsToFloat(bits1));
                    oA1 = ((api.androidx.constraintlayout.motion.widget.MotionLayout) self).mStateCache;
                    ((api.androidx.constraintlayout.motion.widget.MotionLayout$StateCache) oA1).setVelocity(Float.intBitsToFloat(bits2));
                    return;
                case 4:
                    ((api.androidx.constraintlayout.motion.widget.MotionLayout) self).setProgress(Float.intBitsToFloat(bits1));
                    oA1 = api.androidx.constraintlayout.motion.widget.MotionLayout$TransitionState.MOVING;
                    ((api.androidx.constraintlayout.motion.widget.MotionLayout) self).setState(oA1);
                    ((api.androidx.constraintlayout.motion.widget.MotionLayout) self).mLastVelocity = Float.intBitsToFloat(bits2);
                    bits1 = 0x3f800000;
                    ((api.androidx.constraintlayout.motion.widget.MotionLayout) self).animateTo(Float.intBitsToFloat(bits1));
                    return;
            }
        }
    }

    /** setScene(Landroidx/constraintlayout/motion/widget/MotionScene;)V */
    public static void setScene(Object self, Object arg1) throws Throwable {
        int i0 = 0;
        ((api.androidx.constraintlayout.motion.widget.MotionLayout) self).mScene = arg1;
        i0 = ((api.androidx.constraintlayout.widget.ConstraintLayout) self).isRtl();
        ((api.androidx.constraintlayout.motion.widget.MotionScene) arg1).setRtl(i0);
        ((api.androidx.constraintlayout.motion.widget.MotionLayout) self).rebuildScene();
        return;
    }

    /** setStartState(I)V */
    public static void setStartState(Object self, int arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.androidx.constraintlayout.motion.widget.MotionLayout) self).isAttachedToWindow();
                    if (i0 != 0) { block = 4; continue; }
                case 1:
                    o0 = ((api.androidx.constraintlayout.motion.widget.MotionLayout) self).mStateCache;
                    if (o0 != null) { block = 3; continue; }
                case 2:
                    o0 = api.androidx.constraintlayout.motion.widget.MotionLayout$StateCache.$allocate();
                    ((api.androidx.constraintlayout.motion.widget.MotionLayout$StateCache) o0).$init(self);
                    ((api.androidx.constraintlayout.motion.widget.MotionLayout) self).mStateCache = o0;
                case 3:
                    o0 = ((api.androidx.constraintlayout.motion.widget.MotionLayout) self).mStateCache;
                    ((api.androidx.constraintlayout.motion.widget.MotionLayout$StateCache) o0).setStartState(arg1);
                    o0 = ((api.androidx.constraintlayout.motion.widget.MotionLayout) self).mStateCache;
                    ((api.androidx.constraintlayout.motion.widget.MotionLayout$StateCache) o0).setEndState(arg1);
                    return;
                case 4:
                    ((api.androidx.constraintlayout.motion.widget.MotionLayout) self).mCurrentState = arg1;
                    return;
            }
        }
    }

    /** setState(III)V */
    public static void setState(Object self, int arg1, int arg2, int arg3) throws Throwable {
        Object o0 = null, oA1 = null, oA2 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.androidx.constraintlayout.motion.widget.MotionLayout$TransitionState.SETUP;
                    ((api.androidx.constraintlayout.motion.widget.MotionLayout) self).setState(o0);
                    ((api.androidx.constraintlayout.motion.widget.MotionLayout) self).mCurrentState = arg1;
                    i0 = -1;
                    ((api.androidx.constraintlayout.motion.widget.MotionLayout) self).mBeginState = i0;
                    ((api.androidx.constraintlayout.motion.widget.MotionLayout) self).mEndState = i0;
                    o0 = ((api.androidx.constraintlayout.widget.ConstraintLayout) self).mConstraintLayoutSpec;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    arg2 = Float.floatToRawIntBits((float) arg2);
                    arg3 = Float.floatToRawIntBits((float) arg3);
                    ((api.androidx.constraintlayout.widget.ConstraintLayoutStates) o0).updateConstraints(arg1, Float.intBitsToFloat(arg2), Float.intBitsToFloat(arg3));
                    block = 4; continue;
                case 2:
                    oA2 = ((api.androidx.constraintlayout.motion.widget.MotionLayout) self).mScene;
                    if (oA2 == null) { block = 4; continue; }
                case 3:
                    oA1 = ((api.androidx.constraintlayout.motion.widget.MotionScene) oA2).getConstraintSet(arg1);
                    ((api.androidx.constraintlayout.widget.ConstraintSet) oA1).applyTo(self);
                case 4:
                    return;
            }
        }
    }

    /** setState(Landroidx/constraintlayout/motion/widget/MotionLayout$TransitionState;)V */
    public static void setState$2(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i1 = 0, i2 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.androidx.constraintlayout.motion.widget.MotionLayout$TransitionState.FINISHED;
                    if (arg1 != o0) { block = 3; continue; }
                case 1:
                    i1 = ((api.androidx.constraintlayout.motion.widget.MotionLayout) self).mCurrentState;
                    i2 = -1;
                    if (i1 != i2) { block = 3; continue; }
                case 2:
                    return;
                case 3:
                    o1 = ((api.androidx.constraintlayout.motion.widget.MotionLayout) self).mTransitionState;
                    ((api.androidx.constraintlayout.motion.widget.MotionLayout) self).mTransitionState = arg1;
                    o2 = api.androidx.constraintlayout.motion.widget.MotionLayout$TransitionState.MOVING;
                    if (o1 != o2) { block = 6; continue; }
                case 4:
                    if (arg1 != o2) { block = 6; continue; }
                case 5:
                    ((api.androidx.constraintlayout.motion.widget.MotionLayout) self).fireTransitionChange();
                case 6:
                    o3 = api.androidx.constraintlayout.motion.widget.MotionLayout$5.$SwitchMap$androidx$constraintlayout$motion$widget$MotionLayout$TransitionState;
                    i1 = ((api.java.lang.Enum) o1).ordinal();
                    i1 = ((int[]) o3)[i1];
                    i3 = 1;
                    if (i1 == i3) { block = 12; continue; }
                case 7:
                    i3 = 2;
                    if (i1 == i3) { block = 12; continue; }
                case 8:
                    i2 = 3;
                    if (i1 == i2) { block = 10; continue; }
                case 9:
                    block = 16; continue;
                case 10:
                    if (arg1 != o0) { block = 16; continue; }
                case 11:
                    ((api.androidx.constraintlayout.motion.widget.MotionLayout) self).fireTransitionCompleted();
                    block = 16; continue;
                case 12:
                    if (arg1 != o2) { block = 14; continue; }
                case 13:
                    ((api.androidx.constraintlayout.motion.widget.MotionLayout) self).fireTransitionChange();
                case 14:
                    if (arg1 != o0) { block = 16; continue; }
                case 15:
                    ((api.androidx.constraintlayout.motion.widget.MotionLayout) self).fireTransitionCompleted();
                case 16:
                    return;
            }
        }
    }

    /** setTransition(I)V */
    public static void setTransition(Object self, int arg1) throws Throwable {
        Object o0 = null, o1 = null, o3 = null, o4 = null, o5 = null, oA1 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i5 = 0, i6 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.constraintlayout.motion.widget.MotionLayout) self).mScene;
                    if (o0 == null) { block = 21; continue; }
                case 1:
                    oA1 = ((api.androidx.constraintlayout.motion.widget.MotionLayout) self).getTransition(arg1);
                    i0 = ((api.androidx.constraintlayout.motion.widget.MotionScene$Transition) oA1).getStartConstraintSetId();
                    ((api.androidx.constraintlayout.motion.widget.MotionLayout) self).mBeginState = i0;
                    i0 = ((api.androidx.constraintlayout.motion.widget.MotionScene$Transition) oA1).getEndConstraintSetId();
                    ((api.androidx.constraintlayout.motion.widget.MotionLayout) self).mEndState = i0;
                    i0 = ((api.androidx.constraintlayout.motion.widget.MotionLayout) self).isAttachedToWindow();
                    if (i0 != 0) { block = 5; continue; }
                case 2:
                    oA1 = ((api.androidx.constraintlayout.motion.widget.MotionLayout) self).mStateCache;
                    if (oA1 != null) { block = 4; continue; }
                case 3:
                    oA1 = api.androidx.constraintlayout.motion.widget.MotionLayout$StateCache.$allocate();
                    ((api.androidx.constraintlayout.motion.widget.MotionLayout$StateCache) oA1).$init(self);
                    ((api.androidx.constraintlayout.motion.widget.MotionLayout) self).mStateCache = oA1;
                case 4:
                    oA1 = ((api.androidx.constraintlayout.motion.widget.MotionLayout) self).mStateCache;
                    i0 = ((api.androidx.constraintlayout.motion.widget.MotionLayout) self).mBeginState;
                    ((api.androidx.constraintlayout.motion.widget.MotionLayout$StateCache) oA1).setStartState(i0);
                    oA1 = ((api.androidx.constraintlayout.motion.widget.MotionLayout) self).mStateCache;
                    i0 = ((api.androidx.constraintlayout.motion.widget.MotionLayout) self).mEndState;
                    ((api.androidx.constraintlayout.motion.widget.MotionLayout$StateCache) oA1).setEndState(i0);
                    return;
                case 5:
                    i0 = ((api.androidx.constraintlayout.motion.widget.MotionLayout) self).mCurrentState;
                    i1 = ((api.androidx.constraintlayout.motion.widget.MotionLayout) self).mBeginState;
                    i2 = 0x3f800000;
                    i3 = 0;
                    o3 = null;
                    if (i0 != i1) { block = 7; continue; }
                case 6:
                    i0 = i3;
                    block = 10; continue;
                case 7:
                    i1 = ((api.androidx.constraintlayout.motion.widget.MotionLayout) self).mEndState;
                    if (i0 != i1) { block = 9; continue; }
                case 8:
                    i0 = i2;
                    block = 10; continue;
                case 9:
                    i0 = 0x7fc00000;
                case 10:
                    o1 = ((api.androidx.constraintlayout.motion.widget.MotionLayout) self).mScene;
                    ((api.androidx.constraintlayout.motion.widget.MotionScene) o1).setTransition(oA1);
                    oA1 = ((api.androidx.constraintlayout.motion.widget.MotionLayout) self).mModel;
                    o1 = ((api.androidx.constraintlayout.widget.ConstraintLayout) self).mLayoutWidget;
                    o4 = ((api.androidx.constraintlayout.motion.widget.MotionLayout) self).mScene;
                    i5 = ((api.androidx.constraintlayout.motion.widget.MotionLayout) self).mBeginState;
                    o4 = ((api.androidx.constraintlayout.motion.widget.MotionScene) o4).getConstraintSet(i5);
                    o5 = ((api.androidx.constraintlayout.motion.widget.MotionLayout) self).mScene;
                    i6 = ((api.androidx.constraintlayout.motion.widget.MotionLayout) self).mEndState;
                    o5 = ((api.androidx.constraintlayout.motion.widget.MotionScene) o5).getConstraintSet(i6);
                    ((api.androidx.constraintlayout.motion.widget.MotionLayout$Model) oA1).initFrom(o1, o4, o5);
                    ((api.androidx.constraintlayout.motion.widget.MotionLayout) self).rebuildScene();
                    arg1 = Float.floatToRawIntBits(((api.androidx.constraintlayout.motion.widget.MotionLayout) self).mTransitionLastPosition);
                    arg1 = bridge.Runtime.cmpl(Float.intBitsToFloat(arg1), Float.intBitsToFloat(i0));
                    if (arg1 == 0) { block = 15; continue; }
                case 11:
                    arg1 = bridge.Runtime.cmpl(Float.intBitsToFloat(i0), Float.intBitsToFloat(i3));
                    if (arg1 != 0) { block = 13; continue; }
                case 12:
                    arg1 = 1;
                    ((api.androidx.constraintlayout.motion.widget.MotionLayout) self).endTrigger(arg1);
                    oA1 = ((api.androidx.constraintlayout.motion.widget.MotionLayout) self).mScene;
                    i1 = ((api.androidx.constraintlayout.motion.widget.MotionLayout) self).mBeginState;
                    oA1 = ((api.androidx.constraintlayout.motion.widget.MotionScene) oA1).getConstraintSet(i1);
                    ((api.androidx.constraintlayout.widget.ConstraintSet) oA1).applyTo(self);
                    block = 15; continue;
                case 13:
                    arg1 = bridge.Runtime.cmpl(Float.intBitsToFloat(i0), Float.intBitsToFloat(i2));
                    if (arg1 != 0) { block = 15; continue; }
                case 14:
                    arg1 = 0;
                    oA1 = null;
                    ((api.androidx.constraintlayout.motion.widget.MotionLayout) self).endTrigger(arg1);
                    oA1 = ((api.androidx.constraintlayout.motion.widget.MotionLayout) self).mScene;
                    i1 = ((api.androidx.constraintlayout.motion.widget.MotionLayout) self).mEndState;
                    oA1 = ((api.androidx.constraintlayout.motion.widget.MotionScene) oA1).getConstraintSet(i1);
                    ((api.androidx.constraintlayout.widget.ConstraintSet) oA1).applyTo(self);
                case 15:
                    arg1 = api.java.lang.Float.isNaN(Float.intBitsToFloat(i0));
                    if (arg1 == 0) { block = 17; continue; }
                case 16:
                    block = 18; continue;
                case 17:
                    i3 = i0;
                case 18:
                    ((api.androidx.constraintlayout.motion.widget.MotionLayout) self).mTransitionLastPosition = Float.intBitsToFloat(i3);
                    arg1 = api.java.lang.Float.isNaN(Float.intBitsToFloat(i0));
                    if (arg1 == 0) { block = 20; continue; }
                case 19:
                    oA1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) oA1).$init();
                    o0 = api.androidx.constraintlayout.motion.widget.Debug.getLocation();
                    ((api.java.lang.StringBuilder) oA1).append(o0);
                    o0 = " transitionToStart ";
                    ((api.java.lang.StringBuilder) oA1).append(o0);
                    oA1 = ((api.java.lang.StringBuilder) oA1).$toString();
                    o0 = "MotionLayout";
                    api.android.util.Log.v(o0, oA1);
                    ((api.androidx.constraintlayout.motion.widget.MotionLayout) self).transitionToStart();
                    block = 21; continue;
                case 20:
                    ((api.androidx.constraintlayout.motion.widget.MotionLayout) self).setProgress(Float.intBitsToFloat(i0));
                case 21:
                    return;
            }
        }
    }

    /** setTransition(II)V */
    public static void setTransition$2(Object self, int arg1, int arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, oA1 = null, oA2 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.androidx.constraintlayout.motion.widget.MotionLayout) self).isAttachedToWindow();
                    if (i0 != 0) { block = 4; continue; }
                case 1:
                    o0 = ((api.androidx.constraintlayout.motion.widget.MotionLayout) self).mStateCache;
                    if (o0 != null) { block = 3; continue; }
                case 2:
                    o0 = api.androidx.constraintlayout.motion.widget.MotionLayout$StateCache.$allocate();
                    ((api.androidx.constraintlayout.motion.widget.MotionLayout$StateCache) o0).$init(self);
                    ((api.androidx.constraintlayout.motion.widget.MotionLayout) self).mStateCache = o0;
                case 3:
                    o0 = ((api.androidx.constraintlayout.motion.widget.MotionLayout) self).mStateCache;
                    ((api.androidx.constraintlayout.motion.widget.MotionLayout$StateCache) o0).setStartState(arg1);
                    oA1 = ((api.androidx.constraintlayout.motion.widget.MotionLayout) self).mStateCache;
                    ((api.androidx.constraintlayout.motion.widget.MotionLayout$StateCache) oA1).setEndState(arg2);
                    return;
                case 4:
                    o0 = ((api.androidx.constraintlayout.motion.widget.MotionLayout) self).mScene;
                    if (o0 == null) { block = 6; continue; }
                case 5:
                    ((api.androidx.constraintlayout.motion.widget.MotionLayout) self).mBeginState = arg1;
                    ((api.androidx.constraintlayout.motion.widget.MotionLayout) self).mEndState = arg2;
                    ((api.androidx.constraintlayout.motion.widget.MotionScene) o0).setTransition(arg1, arg2);
                    o0 = ((api.androidx.constraintlayout.motion.widget.MotionLayout) self).mModel;
                    o1 = ((api.androidx.constraintlayout.widget.ConstraintLayout) self).mLayoutWidget;
                    o2 = ((api.androidx.constraintlayout.motion.widget.MotionLayout) self).mScene;
                    oA1 = ((api.androidx.constraintlayout.motion.widget.MotionScene) o2).getConstraintSet(arg1);
                    o2 = ((api.androidx.constraintlayout.motion.widget.MotionLayout) self).mScene;
                    oA2 = ((api.androidx.constraintlayout.motion.widget.MotionScene) o2).getConstraintSet(arg2);
                    ((api.androidx.constraintlayout.motion.widget.MotionLayout$Model) o0).initFrom(o1, oA1, oA2);
                    ((api.androidx.constraintlayout.motion.widget.MotionLayout) self).rebuildScene();
                    arg1 = 0;
                    oA1 = null;
                    ((api.androidx.constraintlayout.motion.widget.MotionLayout) self).mTransitionLastPosition = Float.intBitsToFloat(arg1);
                    ((api.androidx.constraintlayout.motion.widget.MotionLayout) self).transitionToStart();
                case 6:
                    return;
            }
        }
    }

    /** setTransition(Landroidx/constraintlayout/motion/widget/MotionScene$Transition;)V */
    public static void setTransition$3(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, iA1 = 0;
        long l0 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.constraintlayout.motion.widget.MotionLayout) self).mScene;
                    ((api.androidx.constraintlayout.motion.widget.MotionScene) o0).setTransition(arg1);
                    o0 = api.androidx.constraintlayout.motion.widget.MotionLayout$TransitionState.SETUP;
                    ((api.androidx.constraintlayout.motion.widget.MotionLayout) self).setState(o0);
                    i0 = ((api.androidx.constraintlayout.motion.widget.MotionLayout) self).mCurrentState;
                    o1 = ((api.androidx.constraintlayout.motion.widget.MotionLayout) self).mScene;
                    i1 = ((api.androidx.constraintlayout.motion.widget.MotionScene) o1).getEndId();
                    if (i0 != i1) { block = 2; continue; }
                case 1:
                    i0 = 0x3f800000;
                    ((api.androidx.constraintlayout.motion.widget.MotionLayout) self).mTransitionLastPosition = Float.intBitsToFloat(i0);
                    ((api.androidx.constraintlayout.motion.widget.MotionLayout) self).mTransitionPosition = Float.intBitsToFloat(i0);
                    ((api.androidx.constraintlayout.motion.widget.MotionLayout) self).mTransitionGoalPosition = Float.intBitsToFloat(i0);
                    block = 3; continue;
                case 2:
                    i0 = 0;
                    o0 = null;
                    ((api.androidx.constraintlayout.motion.widget.MotionLayout) self).mTransitionLastPosition = Float.intBitsToFloat(i0);
                    ((api.androidx.constraintlayout.motion.widget.MotionLayout) self).mTransitionPosition = Float.intBitsToFloat(i0);
                    ((api.androidx.constraintlayout.motion.widget.MotionLayout) self).mTransitionGoalPosition = Float.intBitsToFloat(i0);
                case 3:
                    i0 = 1;
                    iA1 = ((api.androidx.constraintlayout.motion.widget.MotionScene$Transition) arg1).isTransitionFlag(i0);
                    if (iA1 == 0) { block = 5; continue; }
                case 4:
                    l0 = -1L;
                    block = 6; continue;
                case 5:
                    l0 = ((api.androidx.constraintlayout.motion.widget.MotionLayout) self).getNanoTime();
                case 6:
                    ((api.androidx.constraintlayout.motion.widget.MotionLayout) self).mTransitionLastTime = l0;
                    arg1 = ((api.androidx.constraintlayout.motion.widget.MotionLayout) self).mScene;
                    iA1 = ((api.androidx.constraintlayout.motion.widget.MotionScene) arg1).getStartId();
                    o0 = ((api.androidx.constraintlayout.motion.widget.MotionLayout) self).mScene;
                    i0 = ((api.androidx.constraintlayout.motion.widget.MotionScene) o0).getEndId();
                    i1 = ((api.androidx.constraintlayout.motion.widget.MotionLayout) self).mBeginState;
                    if (iA1 != i1) { block = 9; continue; }
                case 7:
                    i1 = ((api.androidx.constraintlayout.motion.widget.MotionLayout) self).mEndState;
                    if (i0 != i1) { block = 9; continue; }
                case 8:
                    return;
                case 9:
                    ((api.androidx.constraintlayout.motion.widget.MotionLayout) self).mBeginState = iA1;
                    ((api.androidx.constraintlayout.motion.widget.MotionLayout) self).mEndState = i0;
                    o1 = ((api.androidx.constraintlayout.motion.widget.MotionLayout) self).mScene;
                    ((api.androidx.constraintlayout.motion.widget.MotionScene) o1).setTransition(iA1, i0);
                    arg1 = ((api.androidx.constraintlayout.motion.widget.MotionLayout) self).mModel;
                    o0 = ((api.androidx.constraintlayout.widget.ConstraintLayout) self).mLayoutWidget;
                    o1 = ((api.androidx.constraintlayout.motion.widget.MotionLayout) self).mScene;
                    i2 = ((api.androidx.constraintlayout.motion.widget.MotionLayout) self).mBeginState;
                    o1 = ((api.androidx.constraintlayout.motion.widget.MotionScene) o1).getConstraintSet(i2);
                    o2 = ((api.androidx.constraintlayout.motion.widget.MotionLayout) self).mScene;
                    i3 = ((api.androidx.constraintlayout.motion.widget.MotionLayout) self).mEndState;
                    o2 = ((api.androidx.constraintlayout.motion.widget.MotionScene) o2).getConstraintSet(i3);
                    ((api.androidx.constraintlayout.motion.widget.MotionLayout$Model) arg1).initFrom(o0, o1, o2);
                    arg1 = ((api.androidx.constraintlayout.motion.widget.MotionLayout) self).mModel;
                    i0 = ((api.androidx.constraintlayout.motion.widget.MotionLayout) self).mBeginState;
                    i1 = ((api.androidx.constraintlayout.motion.widget.MotionLayout) self).mEndState;
                    ((api.androidx.constraintlayout.motion.widget.MotionLayout$Model) arg1).setMeasuredId(i0, i1);
                    arg1 = ((api.androidx.constraintlayout.motion.widget.MotionLayout) self).mModel;
                    ((api.androidx.constraintlayout.motion.widget.MotionLayout$Model) arg1).reEvaluateState();
                    ((api.androidx.constraintlayout.motion.widget.MotionLayout) self).rebuildScene();
                    return;
            }
        }
    }

    /** setTransitionDuration(I)V */
    public static void setTransitionDuration(Object self, int arg1) throws Throwable {
        Object o0 = null, oA1 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.constraintlayout.motion.widget.MotionLayout) self).mScene;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    oA1 = "MotionLayout";
                    o0 = "MotionScene not defined";
                    api.io.sentry.android.core.SentryLogcatAdapter.d(oA1, o0);
                    return;
                case 2:
                    ((api.androidx.constraintlayout.motion.widget.MotionScene) o0).setDuration(arg1);
                    return;
            }
        }
    }

    /** setTransitionListener(Landroidx/constraintlayout/motion/widget/MotionLayout$TransitionListener;)V */
    public static void setTransitionListener(Object self, Object arg1) throws Throwable {
        ((api.androidx.constraintlayout.motion.widget.MotionLayout) self).mTransitionListener = arg1;
        return;
    }

    /** setTransitionState(Landroid/os/Bundle;)V */
    public static void setTransitionState(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.constraintlayout.motion.widget.MotionLayout) self).mStateCache;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    o0 = api.androidx.constraintlayout.motion.widget.MotionLayout$StateCache.$allocate();
                    ((api.androidx.constraintlayout.motion.widget.MotionLayout$StateCache) o0).$init(self);
                    ((api.androidx.constraintlayout.motion.widget.MotionLayout) self).mStateCache = o0;
                case 2:
                    o0 = ((api.androidx.constraintlayout.motion.widget.MotionLayout) self).mStateCache;
                    ((api.androidx.constraintlayout.motion.widget.MotionLayout$StateCache) o0).setTransitionState(arg1);
                    iA1 = ((api.androidx.constraintlayout.motion.widget.MotionLayout) self).isAttachedToWindow();
                    if (iA1 == 0) { block = 4; continue; }
                case 3:
                    arg1 = ((api.androidx.constraintlayout.motion.widget.MotionLayout) self).mStateCache;
                    ((api.androidx.constraintlayout.motion.widget.MotionLayout$StateCache) arg1).apply();
                case 4:
                    return;
            }
        }
    }

    /** toString()Ljava/lang/String; */
    public static Object $toString(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i2 = 0;
        o0 = ((api.android.view.View) self).getContext();
        o1 = api.java.lang.StringBuilder.$allocate();
        ((api.java.lang.StringBuilder) o1).$init();
        i2 = ((api.androidx.constraintlayout.motion.widget.MotionLayout) self).mBeginState;
        o2 = api.androidx.constraintlayout.motion.widget.Debug.getName(o0, i2);
        ((api.java.lang.StringBuilder) o1).append(o2);
        o2 = "->";
        ((api.java.lang.StringBuilder) o1).append(o2);
        i2 = ((api.androidx.constraintlayout.motion.widget.MotionLayout) self).mEndState;
        o0 = api.androidx.constraintlayout.motion.widget.Debug.getName(o0, i2);
        ((api.java.lang.StringBuilder) o1).append(o0);
        o0 = " (pos:";
        ((api.java.lang.StringBuilder) o1).append(o0);
        i0 = Float.floatToRawIntBits(((api.androidx.constraintlayout.motion.widget.MotionLayout) self).mTransitionLastPosition);
        ((api.java.lang.StringBuilder) o1).append(Float.intBitsToFloat(i0));
        o0 = " Dpos/Dt:";
        ((api.java.lang.StringBuilder) o1).append(o0);
        i0 = Float.floatToRawIntBits(((api.androidx.constraintlayout.motion.widget.MotionLayout) self).mLastVelocity);
        ((api.java.lang.StringBuilder) o1).append(Float.intBitsToFloat(i0));
        o0 = ((api.java.lang.StringBuilder) o1).$toString();
        return o0;
    }

    /** touchAnimateTo(IFF)V */
    public static void touchAnimateTo(Object self, int arg1, float arg2, float arg3) throws Throwable {
        int bits2 = Float.floatToRawIntBits(arg2);
        int bits3 = Float.floatToRawIntBits(arg3);
        Object o0 = null, o1 = null, o2 = null, oA1 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0, i8 = 0;
        long l1 = 0L, lA1 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.constraintlayout.motion.widget.MotionLayout) self).mScene;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    i0 = Float.floatToRawIntBits(((api.androidx.constraintlayout.motion.widget.MotionLayout) self).mTransitionLastPosition);
                    i0 = bridge.Runtime.cmpl(Float.intBitsToFloat(i0), Float.intBitsToFloat(bits2));
                    if (i0 != 0) { block = 4; continue; }
                case 3:
                    return;
                case 4:
                    i0 = 1;
                    ((api.androidx.constraintlayout.motion.widget.MotionLayout) self).mTemporalInterpolator = i0;
                    l1 = ((api.androidx.constraintlayout.motion.widget.MotionLayout) self).getNanoTime();
                    ((api.androidx.constraintlayout.motion.widget.MotionLayout) self).mAnimationStartTime = l1;
                    o1 = ((api.androidx.constraintlayout.motion.widget.MotionLayout) self).mScene;
                    i1 = ((api.androidx.constraintlayout.motion.widget.MotionScene) o1).getDuration();
                    i1 = Float.floatToRawIntBits((float) i1);
                    i2 = 0x447a0000;
                    i1 = Float.floatToRawIntBits(Float.intBitsToFloat(i1) / Float.intBitsToFloat(i2));
                    ((api.androidx.constraintlayout.motion.widget.MotionLayout) self).mTransitionDuration = Float.intBitsToFloat(i1);
                    ((api.androidx.constraintlayout.motion.widget.MotionLayout) self).mTransitionGoalPosition = Float.intBitsToFloat(bits2);
                    ((api.androidx.constraintlayout.motion.widget.MotionLayout) self).mInTransition = i0;
                    i1 = 0;
                    o1 = null;
                    i2 = 7;
                    i3 = 6;
                    i4 = 2;
                    if (arg1 == 0) { block = 16; continue; }
                case 5:
                    if (arg1 == i0) { block = 16; continue; }
                case 6:
                    if (arg1 == i4) { block = 16; continue; }
                case 7:
                    i5 = 4;
                    if (arg1 == i5) { block = 15; continue; }
                case 8:
                    i5 = 5;
                    if (arg1 == i5) { block = 12; continue; }
                case 9:
                    if (arg1 == i3) { block = 16; continue; }
                case 10:
                    if (arg1 == i2) { block = 16; continue; }
                case 11:
                    block = 27; continue;
                case 12:
                    arg1 = Float.floatToRawIntBits(((api.androidx.constraintlayout.motion.widget.MotionLayout) self).mTransitionLastPosition);
                    o0 = ((api.androidx.constraintlayout.motion.widget.MotionLayout) self).mScene;
                    i0 = Float.floatToRawIntBits(((api.androidx.constraintlayout.motion.widget.MotionScene) o0).getMaxAcceleration());
                    arg1 = api.androidx.constraintlayout.motion.widget.MotionLayout.willJump(Float.intBitsToFloat(bits3), Float.intBitsToFloat(arg1), Float.intBitsToFloat(i0));
                    if (arg1 == 0) { block = 14; continue; }
                case 13:
                    oA1 = ((api.androidx.constraintlayout.motion.widget.MotionLayout) self).mDecelerateLogic;
                    bits2 = Float.floatToRawIntBits(((api.androidx.constraintlayout.motion.widget.MotionLayout) self).mTransitionLastPosition);
                    o0 = ((api.androidx.constraintlayout.motion.widget.MotionLayout) self).mScene;
                    i0 = Float.floatToRawIntBits(((api.androidx.constraintlayout.motion.widget.MotionScene) o0).getMaxAcceleration());
                    ((api.androidx.constraintlayout.motion.widget.MotionLayout$DecelerateInterpolator) oA1).config(Float.intBitsToFloat(bits3), Float.intBitsToFloat(bits2), Float.intBitsToFloat(i0));
                    oA1 = ((api.androidx.constraintlayout.motion.widget.MotionLayout) self).mDecelerateLogic;
                    ((api.androidx.constraintlayout.motion.widget.MotionLayout) self).mInterpolator = oA1;
                    block = 27; continue;
                case 14:
                    o2 = ((api.androidx.constraintlayout.motion.widget.MotionLayout) self).mStopLogic;
                    i3 = Float.floatToRawIntBits(((api.androidx.constraintlayout.motion.widget.MotionLayout) self).mTransitionLastPosition);
                    i6 = Float.floatToRawIntBits(((api.androidx.constraintlayout.motion.widget.MotionLayout) self).mTransitionDuration);
                    oA1 = ((api.androidx.constraintlayout.motion.widget.MotionLayout) self).mScene;
                    i7 = Float.floatToRawIntBits(((api.androidx.constraintlayout.motion.widget.MotionScene) oA1).getMaxAcceleration());
                    oA1 = ((api.androidx.constraintlayout.motion.widget.MotionLayout) self).mScene;
                    i8 = Float.floatToRawIntBits(((api.androidx.constraintlayout.motion.widget.MotionScene) oA1).getMaxVelocity());
                    i4 = bits2;
                    i5 = bits3;
                    ((api.androidx.constraintlayout.motion.utils.StopLogic) o2).config(Float.intBitsToFloat(i3), Float.intBitsToFloat(i4), Float.intBitsToFloat(i5), Float.intBitsToFloat(i6), Float.intBitsToFloat(i7), Float.intBitsToFloat(i8));
                    ((api.androidx.constraintlayout.motion.widget.MotionLayout) self).mLastVelocity = Float.intBitsToFloat(i1);
                    arg1 = ((api.androidx.constraintlayout.motion.widget.MotionLayout) self).mCurrentState;
                    ((api.androidx.constraintlayout.motion.widget.MotionLayout) self).mTransitionGoalPosition = Float.intBitsToFloat(bits2);
                    ((api.androidx.constraintlayout.motion.widget.MotionLayout) self).mCurrentState = arg1;
                    oA1 = ((api.androidx.constraintlayout.motion.widget.MotionLayout) self).mStopLogic;
                    ((api.androidx.constraintlayout.motion.widget.MotionLayout) self).mInterpolator = oA1;
                    block = 27; continue;
                case 15:
                    oA1 = ((api.androidx.constraintlayout.motion.widget.MotionLayout) self).mDecelerateLogic;
                    bits2 = Float.floatToRawIntBits(((api.androidx.constraintlayout.motion.widget.MotionLayout) self).mTransitionLastPosition);
                    o0 = ((api.androidx.constraintlayout.motion.widget.MotionLayout) self).mScene;
                    i0 = Float.floatToRawIntBits(((api.androidx.constraintlayout.motion.widget.MotionScene) o0).getMaxAcceleration());
                    ((api.androidx.constraintlayout.motion.widget.MotionLayout$DecelerateInterpolator) oA1).config(Float.intBitsToFloat(bits3), Float.intBitsToFloat(bits2), Float.intBitsToFloat(i0));
                    oA1 = ((api.androidx.constraintlayout.motion.widget.MotionLayout) self).mDecelerateLogic;
                    ((api.androidx.constraintlayout.motion.widget.MotionLayout) self).mInterpolator = oA1;
                    block = 27; continue;
                case 16:
                    if (arg1 == i0) { block = 22; continue; }
                case 17:
                    if (arg1 != i2) { block = 19; continue; }
                case 18:
                    block = 22; continue;
                case 19:
                    if (arg1 == i4) { block = 21; continue; }
                case 20:
                    if (arg1 != i3) { block = 23; continue; }
                case 21:
                    bits2 = 0x3f800000;
                    block = 23; continue;
                case 22:
                    bits2 = i1;
                case 23:
                    oA1 = ((api.androidx.constraintlayout.motion.widget.MotionLayout) self).mScene;
                    arg1 = ((api.androidx.constraintlayout.motion.widget.MotionScene) oA1).getAutoCompleteMode();
                    if (arg1 != 0) { block = 25; continue; }
                case 24:
                    o0 = ((api.androidx.constraintlayout.motion.widget.MotionLayout) self).mStopLogic;
                    i1 = Float.floatToRawIntBits(((api.androidx.constraintlayout.motion.widget.MotionLayout) self).mTransitionLastPosition);
                    i4 = Float.floatToRawIntBits(((api.androidx.constraintlayout.motion.widget.MotionLayout) self).mTransitionDuration);
                    oA1 = ((api.androidx.constraintlayout.motion.widget.MotionLayout) self).mScene;
                    i5 = Float.floatToRawIntBits(((api.androidx.constraintlayout.motion.widget.MotionScene) oA1).getMaxAcceleration());
                    oA1 = ((api.androidx.constraintlayout.motion.widget.MotionLayout) self).mScene;
                    i6 = Float.floatToRawIntBits(((api.androidx.constraintlayout.motion.widget.MotionScene) oA1).getMaxVelocity());
                    i2 = bits2;
                    i3 = bits3;
                    ((api.androidx.constraintlayout.motion.utils.StopLogic) o0).config(Float.intBitsToFloat(i1), Float.intBitsToFloat(i2), Float.intBitsToFloat(i3), Float.intBitsToFloat(i4), Float.intBitsToFloat(i5), Float.intBitsToFloat(i6));
                    block = 26; continue;
                case 25:
                    o0 = ((api.androidx.constraintlayout.motion.widget.MotionLayout) self).mStopLogic;
                    i1 = Float.floatToRawIntBits(((api.androidx.constraintlayout.motion.widget.MotionLayout) self).mTransitionLastPosition);
                    oA1 = ((api.androidx.constraintlayout.motion.widget.MotionLayout) self).mScene;
                    i4 = Float.floatToRawIntBits(((api.androidx.constraintlayout.motion.widget.MotionScene) oA1).getSpringMass());
                    oA1 = ((api.androidx.constraintlayout.motion.widget.MotionLayout) self).mScene;
                    i5 = Float.floatToRawIntBits(((api.androidx.constraintlayout.motion.widget.MotionScene) oA1).getSpringStiffiness());
                    oA1 = ((api.androidx.constraintlayout.motion.widget.MotionLayout) self).mScene;
                    i6 = Float.floatToRawIntBits(((api.androidx.constraintlayout.motion.widget.MotionScene) oA1).getSpringDamping());
                    oA1 = ((api.androidx.constraintlayout.motion.widget.MotionLayout) self).mScene;
                    i7 = Float.floatToRawIntBits(((api.androidx.constraintlayout.motion.widget.MotionScene) oA1).getSpringStopThreshold());
                    oA1 = ((api.androidx.constraintlayout.motion.widget.MotionLayout) self).mScene;
                    i8 = ((api.androidx.constraintlayout.motion.widget.MotionScene) oA1).getSpringBoundary();
                    i2 = bits2;
                    i3 = bits3;
                    ((api.androidx.constraintlayout.motion.utils.StopLogic) o0).springConfig(Float.intBitsToFloat(i1), Float.intBitsToFloat(i2), Float.intBitsToFloat(i3), Float.intBitsToFloat(i4), Float.intBitsToFloat(i5), Float.intBitsToFloat(i6), Float.intBitsToFloat(i7), i8);
                case 26:
                    arg1 = ((api.androidx.constraintlayout.motion.widget.MotionLayout) self).mCurrentState;
                    ((api.androidx.constraintlayout.motion.widget.MotionLayout) self).mTransitionGoalPosition = Float.intBitsToFloat(bits2);
                    ((api.androidx.constraintlayout.motion.widget.MotionLayout) self).mCurrentState = arg1;
                    oA1 = ((api.androidx.constraintlayout.motion.widget.MotionLayout) self).mStopLogic;
                    ((api.androidx.constraintlayout.motion.widget.MotionLayout) self).mInterpolator = oA1;
                case 27:
                    arg1 = 0;
                    oA1 = null;
                    ((api.androidx.constraintlayout.motion.widget.MotionLayout) self).mTransitionInstantly = arg1;
                    lA1 = ((api.androidx.constraintlayout.motion.widget.MotionLayout) self).getNanoTime();
                    ((api.androidx.constraintlayout.motion.widget.MotionLayout) self).mAnimationStartTime = lA1;
                    ((api.android.view.View) self).invalidate();
                    return;
            }
        }
    }

    /** touchSpringTo(FF)V */
    public static void touchSpringTo(Object self, float arg1, float arg2) throws Throwable {
        int bits1 = Float.floatToRawIntBits(arg1);
        int bits2 = Float.floatToRawIntBits(arg2);
        Object o0 = null, o1 = null, o2 = null, oA1 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0, i8 = 0, i9 = 0, i10 = 0;
        long l1 = 0L, lA1 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.constraintlayout.motion.widget.MotionLayout) self).mScene;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    i0 = Float.floatToRawIntBits(((api.androidx.constraintlayout.motion.widget.MotionLayout) self).mTransitionLastPosition);
                    i0 = bridge.Runtime.cmpl(Float.intBitsToFloat(i0), Float.intBitsToFloat(bits1));
                    if (i0 != 0) { block = 4; continue; }
                case 3:
                    return;
                case 4:
                    i0 = 1;
                    ((api.androidx.constraintlayout.motion.widget.MotionLayout) self).mTemporalInterpolator = i0;
                    l1 = ((api.androidx.constraintlayout.motion.widget.MotionLayout) self).getNanoTime();
                    ((api.androidx.constraintlayout.motion.widget.MotionLayout) self).mAnimationStartTime = l1;
                    o1 = ((api.androidx.constraintlayout.motion.widget.MotionLayout) self).mScene;
                    i1 = ((api.androidx.constraintlayout.motion.widget.MotionScene) o1).getDuration();
                    i1 = Float.floatToRawIntBits((float) i1);
                    i2 = 0x447a0000;
                    i1 = Float.floatToRawIntBits(Float.intBitsToFloat(i1) / Float.intBitsToFloat(i2));
                    ((api.androidx.constraintlayout.motion.widget.MotionLayout) self).mTransitionDuration = Float.intBitsToFloat(i1);
                    ((api.androidx.constraintlayout.motion.widget.MotionLayout) self).mTransitionGoalPosition = Float.intBitsToFloat(bits1);
                    ((api.androidx.constraintlayout.motion.widget.MotionLayout) self).mInTransition = i0;
                    o2 = ((api.androidx.constraintlayout.motion.widget.MotionLayout) self).mStopLogic;
                    i3 = Float.floatToRawIntBits(((api.androidx.constraintlayout.motion.widget.MotionLayout) self).mTransitionLastPosition);
                    o0 = ((api.androidx.constraintlayout.motion.widget.MotionLayout) self).mScene;
                    i6 = Float.floatToRawIntBits(((api.androidx.constraintlayout.motion.widget.MotionScene) o0).getSpringMass());
                    o0 = ((api.androidx.constraintlayout.motion.widget.MotionLayout) self).mScene;
                    i7 = Float.floatToRawIntBits(((api.androidx.constraintlayout.motion.widget.MotionScene) o0).getSpringStiffiness());
                    o0 = ((api.androidx.constraintlayout.motion.widget.MotionLayout) self).mScene;
                    i8 = Float.floatToRawIntBits(((api.androidx.constraintlayout.motion.widget.MotionScene) o0).getSpringDamping());
                    o0 = ((api.androidx.constraintlayout.motion.widget.MotionLayout) self).mScene;
                    i9 = Float.floatToRawIntBits(((api.androidx.constraintlayout.motion.widget.MotionScene) o0).getSpringStopThreshold());
                    o0 = ((api.androidx.constraintlayout.motion.widget.MotionLayout) self).mScene;
                    i10 = ((api.androidx.constraintlayout.motion.widget.MotionScene) o0).getSpringBoundary();
                    i4 = bits1;
                    i5 = bits2;
                    ((api.androidx.constraintlayout.motion.utils.StopLogic) o2).springConfig(Float.intBitsToFloat(i3), Float.intBitsToFloat(i4), Float.intBitsToFloat(i5), Float.intBitsToFloat(i6), Float.intBitsToFloat(i7), Float.intBitsToFloat(i8), Float.intBitsToFloat(i9), i10);
                    bits2 = ((api.androidx.constraintlayout.motion.widget.MotionLayout) self).mCurrentState;
                    ((api.androidx.constraintlayout.motion.widget.MotionLayout) self).mTransitionGoalPosition = Float.intBitsToFloat(bits1);
                    ((api.androidx.constraintlayout.motion.widget.MotionLayout) self).mCurrentState = bits2;
                    oA1 = ((api.androidx.constraintlayout.motion.widget.MotionLayout) self).mStopLogic;
                    ((api.androidx.constraintlayout.motion.widget.MotionLayout) self).mInterpolator = oA1;
                    bits1 = 0;
                    oA1 = null;
                    ((api.androidx.constraintlayout.motion.widget.MotionLayout) self).mTransitionInstantly = bits1;
                    lA1 = ((api.androidx.constraintlayout.motion.widget.MotionLayout) self).getNanoTime();
                    ((api.androidx.constraintlayout.motion.widget.MotionLayout) self).mAnimationStartTime = lA1;
                    ((api.android.view.View) self).invalidate();
                    return;
            }
        }
    }

    /** transitionToEnd()V */
    public static void transitionToEnd(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = 0x3f800000;
        ((api.androidx.constraintlayout.motion.widget.MotionLayout) self).animateTo(Float.intBitsToFloat(i0));
        i0 = 0;
        o0 = null;
        ((api.androidx.constraintlayout.motion.widget.MotionLayout) self).mOnComplete = o0;
        return;
    }

    /** transitionToEnd(Ljava/lang/Runnable;)V */
    public static void transitionToEnd$2(Object self, Object arg1) throws Throwable {
        int i0 = 0;
        i0 = 0x3f800000;
        ((api.androidx.constraintlayout.motion.widget.MotionLayout) self).animateTo(Float.intBitsToFloat(i0));
        ((api.androidx.constraintlayout.motion.widget.MotionLayout) self).mOnComplete = arg1;
        return;
    }

    /** transitionToStart()V */
    public static void transitionToStart(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        ((api.androidx.constraintlayout.motion.widget.MotionLayout) self).animateTo(Float.intBitsToFloat(i0));
        return;
    }

    /** transitionToState(I)V */
    public static void transitionToState(Object self, int arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.androidx.constraintlayout.motion.widget.MotionLayout) self).isAttachedToWindow();
                    if (i0 != 0) { block = 4; continue; }
                case 1:
                    o0 = ((api.androidx.constraintlayout.motion.widget.MotionLayout) self).mStateCache;
                    if (o0 != null) { block = 3; continue; }
                case 2:
                    o0 = api.androidx.constraintlayout.motion.widget.MotionLayout$StateCache.$allocate();
                    ((api.androidx.constraintlayout.motion.widget.MotionLayout$StateCache) o0).$init(self);
                    ((api.androidx.constraintlayout.motion.widget.MotionLayout) self).mStateCache = o0;
                case 3:
                    o0 = ((api.androidx.constraintlayout.motion.widget.MotionLayout) self).mStateCache;
                    ((api.androidx.constraintlayout.motion.widget.MotionLayout$StateCache) o0).setEndState(arg1);
                    return;
                case 4:
                    i0 = -1;
                    ((api.androidx.constraintlayout.motion.widget.MotionLayout) self).transitionToState(arg1, i0, i0);
                    return;
            }
        }
    }

    /** transitionToState(II)V */
    public static void transitionToState$2(Object self, int arg1, int arg2) throws Throwable {
        Object oA2 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.androidx.constraintlayout.motion.widget.MotionLayout) self).isAttachedToWindow();
                    if (i0 != 0) { block = 4; continue; }
                case 1:
                    oA2 = ((api.androidx.constraintlayout.motion.widget.MotionLayout) self).mStateCache;
                    if (oA2 != null) { block = 3; continue; }
                case 2:
                    oA2 = api.androidx.constraintlayout.motion.widget.MotionLayout$StateCache.$allocate();
                    ((api.androidx.constraintlayout.motion.widget.MotionLayout$StateCache) oA2).$init(self);
                    ((api.androidx.constraintlayout.motion.widget.MotionLayout) self).mStateCache = oA2;
                case 3:
                    oA2 = ((api.androidx.constraintlayout.motion.widget.MotionLayout) self).mStateCache;
                    ((api.androidx.constraintlayout.motion.widget.MotionLayout$StateCache) oA2).setEndState(arg1);
                    return;
                case 4:
                    i0 = -1;
                    ((api.androidx.constraintlayout.motion.widget.MotionLayout) self).transitionToState(arg1, i0, i0, arg2);
                    return;
            }
        }
    }

    /** transitionToState(III)V */
    public static void transitionToState$3(Object self, int arg1, int arg2, int arg3) throws Throwable {
        int i0 = 0;
        i0 = -1;
        ((api.androidx.constraintlayout.motion.widget.MotionLayout) self).transitionToState(arg1, arg2, arg3, i0);
        return;
    }

    /** transitionToState(IIII)V */
    public static void transitionToState$4(Object self, int arg1, int arg2, int arg3, int arg4) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o4 = null, o5 = null, o6 = null, oA1 = null, oA2 = null, oA3 = null, oA4 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0;
        long l4 = 0L, l8 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.constraintlayout.motion.widget.MotionLayout) self).mScene;
                    i1 = -1;
                    if (o0 == null) { block = 4; continue; }
                case 1:
                    o0 = ((api.androidx.constraintlayout.motion.widget.MotionScene) o0).mStateSet;
                    if (o0 == null) { block = 4; continue; }
                case 2:
                    i2 = ((api.androidx.constraintlayout.motion.widget.MotionLayout) self).mCurrentState;
                    arg2 = Float.floatToRawIntBits((float) arg2);
                    arg3 = Float.floatToRawIntBits((float) arg3);
                    arg2 = ((api.androidx.constraintlayout.widget.StateSet) o0).convertToConstraintSet(i2, arg1, Float.intBitsToFloat(arg2), Float.intBitsToFloat(arg3));
                    if (arg2 == i1) { block = 4; continue; }
                case 3:
                    arg1 = arg2;
                case 4:
                    arg2 = ((api.androidx.constraintlayout.motion.widget.MotionLayout) self).mCurrentState;
                    if (arg2 != arg1) { block = 6; continue; }
                case 5:
                    return;
                case 6:
                    arg3 = ((api.androidx.constraintlayout.motion.widget.MotionLayout) self).mBeginState;
                    i0 = 0x447a0000;
                    i2 = 0;
                    o2 = null;
                    if (arg3 != arg1) { block = 10; continue; }
                case 7:
                    ((api.androidx.constraintlayout.motion.widget.MotionLayout) self).animateTo(Float.intBitsToFloat(i2));
                    if (arg4 <= 0) { block = 9; continue; }
                case 8:
                    arg1 = Float.floatToRawIntBits((float) arg4);
                    arg1 = Float.floatToRawIntBits(Float.intBitsToFloat(arg1) / Float.intBitsToFloat(i0));
                    ((api.androidx.constraintlayout.motion.widget.MotionLayout) self).mTransitionDuration = Float.intBitsToFloat(arg1);
                case 9:
                    return;
                case 10:
                    arg3 = ((api.androidx.constraintlayout.motion.widget.MotionLayout) self).mEndState;
                    i3 = 0x3f800000;
                    if (arg3 != arg1) { block = 14; continue; }
                case 11:
                    ((api.androidx.constraintlayout.motion.widget.MotionLayout) self).animateTo(Float.intBitsToFloat(i3));
                    if (arg4 <= 0) { block = 13; continue; }
                case 12:
                    arg1 = Float.floatToRawIntBits((float) arg4);
                    arg1 = Float.floatToRawIntBits(Float.intBitsToFloat(arg1) / Float.intBitsToFloat(i0));
                    ((api.androidx.constraintlayout.motion.widget.MotionLayout) self).mTransitionDuration = Float.intBitsToFloat(arg1);
                case 13:
                    return;
                case 14:
                    ((api.androidx.constraintlayout.motion.widget.MotionLayout) self).mEndState = arg1;
                    if (arg2 == i1) { block = 18; continue; }
                case 15:
                    ((api.androidx.constraintlayout.motion.widget.MotionLayout) self).setTransition(arg2, arg1);
                    ((api.androidx.constraintlayout.motion.widget.MotionLayout) self).animateTo(Float.intBitsToFloat(i3));
                    ((api.androidx.constraintlayout.motion.widget.MotionLayout) self).mTransitionLastPosition = Float.intBitsToFloat(i2);
                    ((api.androidx.constraintlayout.motion.widget.MotionLayout) self).transitionToEnd();
                    if (arg4 <= 0) { block = 17; continue; }
                case 16:
                    arg1 = Float.floatToRawIntBits((float) arg4);
                    arg1 = Float.floatToRawIntBits(Float.intBitsToFloat(arg1) / Float.intBitsToFloat(i0));
                    ((api.androidx.constraintlayout.motion.widget.MotionLayout) self).mTransitionDuration = Float.intBitsToFloat(arg1);
                case 17:
                    return;
                case 18:
                    arg2 = 0;
                    oA2 = null;
                    ((api.androidx.constraintlayout.motion.widget.MotionLayout) self).mTemporalInterpolator = arg2;
                    ((api.androidx.constraintlayout.motion.widget.MotionLayout) self).mTransitionGoalPosition = Float.intBitsToFloat(i3);
                    ((api.androidx.constraintlayout.motion.widget.MotionLayout) self).mTransitionPosition = Float.intBitsToFloat(i2);
                    ((api.androidx.constraintlayout.motion.widget.MotionLayout) self).mTransitionLastPosition = Float.intBitsToFloat(i2);
                    l4 = ((api.androidx.constraintlayout.motion.widget.MotionLayout) self).getNanoTime();
                    ((api.androidx.constraintlayout.motion.widget.MotionLayout) self).mTransitionLastTime = l4;
                    l4 = ((api.androidx.constraintlayout.motion.widget.MotionLayout) self).getNanoTime();
                    ((api.androidx.constraintlayout.motion.widget.MotionLayout) self).mAnimationStartTime = l4;
                    ((api.androidx.constraintlayout.motion.widget.MotionLayout) self).mTransitionInstantly = arg2;
                    arg3 = 0;
                    oA3 = null;
                    ((api.androidx.constraintlayout.motion.widget.MotionLayout) self).mInterpolator = oA3;
                    if (arg4 != i1) { block = 20; continue; }
                case 19:
                    o4 = ((api.androidx.constraintlayout.motion.widget.MotionLayout) self).mScene;
                    i4 = ((api.androidx.constraintlayout.motion.widget.MotionScene) o4).getDuration();
                    i4 = Float.floatToRawIntBits((float) i4);
                    i4 = Float.floatToRawIntBits(Float.intBitsToFloat(i4) / Float.intBitsToFloat(i0));
                    ((api.androidx.constraintlayout.motion.widget.MotionLayout) self).mTransitionDuration = Float.intBitsToFloat(i4);
                case 20:
                    ((api.androidx.constraintlayout.motion.widget.MotionLayout) self).mBeginState = i1;
                    o4 = ((api.androidx.constraintlayout.motion.widget.MotionLayout) self).mScene;
                    i5 = ((api.androidx.constraintlayout.motion.widget.MotionLayout) self).mEndState;
                    ((api.androidx.constraintlayout.motion.widget.MotionScene) o4).setTransition(i1, i5);
                    o1 = api.android.util.SparseArray.$allocate();
                    ((api.android.util.SparseArray) o1).$init();
                    if (arg4 != 0) { block = 22; continue; }
                case 21:
                    oA4 = ((api.androidx.constraintlayout.motion.widget.MotionLayout) self).mScene;
                    arg4 = ((api.androidx.constraintlayout.motion.widget.MotionScene) oA4).getDuration();
                    arg4 = Float.floatToRawIntBits((float) arg4);
                    arg4 = Float.floatToRawIntBits(Float.intBitsToFloat(arg4) / Float.intBitsToFloat(i0));
                    ((api.androidx.constraintlayout.motion.widget.MotionLayout) self).mTransitionDuration = Float.intBitsToFloat(arg4);
                    block = 24; continue;
                case 22:
                    if (arg4 <= 0) { block = 24; continue; }
                case 23:
                    arg4 = Float.floatToRawIntBits((float) arg4);
                    arg4 = Float.floatToRawIntBits(Float.intBitsToFloat(arg4) / Float.intBitsToFloat(i0));
                    ((api.androidx.constraintlayout.motion.widget.MotionLayout) self).mTransitionDuration = Float.intBitsToFloat(arg4);
                case 24:
                    arg4 = ((api.android.view.ViewGroup) self).getChildCount();
                    o0 = ((api.androidx.constraintlayout.motion.widget.MotionLayout) self).mFrameArrayList;
                    ((api.java.util.HashMap) o0).clear();
                    i0 = arg2;
                case 25:
                    if (i0 >= arg4) { block = 27; continue; }
                case 26:
                    o4 = ((api.android.view.ViewGroup) self).getChildAt(i0);
                    o5 = api.androidx.constraintlayout.motion.widget.MotionController.$allocate();
                    ((api.androidx.constraintlayout.motion.widget.MotionController) o5).$init(o4);
                    o6 = ((api.androidx.constraintlayout.motion.widget.MotionLayout) self).mFrameArrayList;
                    ((api.java.util.HashMap) o6).put(o4, o5);
                    i5 = ((api.android.view.View) o4).getId();
                    o6 = ((api.androidx.constraintlayout.motion.widget.MotionLayout) self).mFrameArrayList;
                    o4 = ((api.java.util.HashMap) o6).get(o4);
                    o4 = bridge.Runtime.cast(o4, api.androidx.constraintlayout.motion.widget.MotionController.class);
                    ((api.android.util.SparseArray) o1).put(i5, o4);
                    i0 = i0 + 1;
                    block = 25; continue;
                case 27:
                    i0 = 1;
                    ((api.androidx.constraintlayout.motion.widget.MotionLayout) self).mInTransition = i0;
                    o1 = ((api.androidx.constraintlayout.motion.widget.MotionLayout) self).mModel;
                    o4 = ((api.androidx.constraintlayout.widget.ConstraintLayout) self).mLayoutWidget;
                    o5 = ((api.androidx.constraintlayout.motion.widget.MotionLayout) self).mScene;
                    oA1 = ((api.androidx.constraintlayout.motion.widget.MotionScene) o5).getConstraintSet(arg1);
                    ((api.androidx.constraintlayout.motion.widget.MotionLayout$Model) o1).initFrom(o4, oA3, oA1);
                    ((api.androidx.constraintlayout.motion.widget.MotionLayout) self).rebuildScene();
                    oA1 = ((api.androidx.constraintlayout.motion.widget.MotionLayout) self).mModel;
                    ((api.androidx.constraintlayout.motion.widget.MotionLayout$Model) oA1).build();
                    ((api.androidx.constraintlayout.motion.widget.MotionLayout) self).computeCurrentPositions();
                    arg1 = ((api.android.view.View) self).getWidth();
                    arg3 = ((api.android.view.View) self).getHeight();
                    o1 = ((api.androidx.constraintlayout.motion.widget.MotionLayout) self).mDecoratorsHelpers;
                    if (o1 == null) { block = 43; continue; }
                case 28:
                    i1 = arg2;
                case 29:
                    if (i1 >= arg4) { block = 34; continue; }
                case 30:
                    o4 = ((api.androidx.constraintlayout.motion.widget.MotionLayout) self).mFrameArrayList;
                    o5 = ((api.android.view.ViewGroup) self).getChildAt(i1);
                    o4 = ((api.java.util.HashMap) o4).get(o5);
                    o4 = bridge.Runtime.cast(o4, api.androidx.constraintlayout.motion.widget.MotionController.class);
                    if (o4 != null) { block = 32; continue; }
                case 31:
                    block = 33; continue;
                case 32:
                    o5 = ((api.androidx.constraintlayout.motion.widget.MotionLayout) self).mScene;
                    ((api.androidx.constraintlayout.motion.widget.MotionScene) o5).getKeyFrames(o4);
                case 33:
                    i1 = i1 + 1;
                    block = 29; continue;
                case 34:
                    o1 = ((api.androidx.constraintlayout.motion.widget.MotionLayout) self).mDecoratorsHelpers;
                    o1 = ((api.java.util.ArrayList) o1).iterator();
                case 35:
                    i4 = ((api.java.util.Iterator) o1).hasNext();
                    if (i4 == 0) { block = 37; continue; }
                case 36:
                    o4 = ((api.java.util.Iterator) o1).next();
                    o4 = bridge.Runtime.cast(o4, api.androidx.constraintlayout.motion.widget.MotionHelper.class);
                    o5 = ((api.androidx.constraintlayout.motion.widget.MotionLayout) self).mFrameArrayList;
                    ((api.androidx.constraintlayout.motion.widget.MotionHelper) o4).onPreSetup(self, o5);
                    block = 35; continue;
                case 37:
                    i1 = arg2;
                case 38:
                    if (i1 >= arg4) { block = 49; continue; }
                case 39:
                    o4 = ((api.androidx.constraintlayout.motion.widget.MotionLayout) self).mFrameArrayList;
                    o5 = ((api.android.view.ViewGroup) self).getChildAt(i1);
                    o4 = ((api.java.util.HashMap) o4).get(o5);
                    o4 = bridge.Runtime.cast(o4, api.androidx.constraintlayout.motion.widget.MotionController.class);
                    if (o4 != null) { block = 41; continue; }
                case 40:
                    block = 42; continue;
                case 41:
                    i7 = Float.floatToRawIntBits(((api.androidx.constraintlayout.motion.widget.MotionLayout) self).mTransitionDuration);
                    l8 = ((api.androidx.constraintlayout.motion.widget.MotionLayout) self).getNanoTime();
                    i5 = arg1;
                    i6 = arg3;
                    ((api.androidx.constraintlayout.motion.widget.MotionController) o4).setup(i5, i6, Float.intBitsToFloat(i7), l8);
                case 42:
                    i1 = i1 + 1;
                    block = 38; continue;
                case 43:
                    i1 = arg2;
                case 44:
                    if (i1 >= arg4) { block = 49; continue; }
                case 45:
                    o4 = ((api.androidx.constraintlayout.motion.widget.MotionLayout) self).mFrameArrayList;
                    o5 = ((api.android.view.ViewGroup) self).getChildAt(i1);
                    o4 = ((api.java.util.HashMap) o4).get(o5);
                    o4 = bridge.Runtime.cast(o4, api.androidx.constraintlayout.motion.widget.MotionController.class);
                    if (o4 != null) { block = 47; continue; }
                case 46:
                    block = 48; continue;
                case 47:
                    o5 = ((api.androidx.constraintlayout.motion.widget.MotionLayout) self).mScene;
                    ((api.androidx.constraintlayout.motion.widget.MotionScene) o5).getKeyFrames(o4);
                    i7 = Float.floatToRawIntBits(((api.androidx.constraintlayout.motion.widget.MotionLayout) self).mTransitionDuration);
                    l8 = ((api.androidx.constraintlayout.motion.widget.MotionLayout) self).getNanoTime();
                    i5 = arg1;
                    i6 = arg3;
                    ((api.androidx.constraintlayout.motion.widget.MotionController) o4).setup(i5, i6, Float.intBitsToFloat(i7), l8);
                case 48:
                    i1 = i1 + 1;
                    block = 44; continue;
                case 49:
                    oA1 = ((api.androidx.constraintlayout.motion.widget.MotionLayout) self).mScene;
                    arg1 = Float.floatToRawIntBits(((api.androidx.constraintlayout.motion.widget.MotionScene) oA1).getStaggered());
                    arg3 = bridge.Runtime.cmpl(Float.intBitsToFloat(arg1), Float.intBitsToFloat(i2));
                    if (arg3 == 0) { block = 55; continue; }
                case 50:
                    arg3 = 0x7f7fffff;
                    i1 = -8388609;
                    i4 = arg2;
                case 51:
                    if (i4 >= arg4) { block = 53; continue; }
                case 52:
                    o5 = ((api.androidx.constraintlayout.motion.widget.MotionLayout) self).mFrameArrayList;
                    o6 = ((api.android.view.ViewGroup) self).getChildAt(i4);
                    o5 = ((api.java.util.HashMap) o5).get(o6);
                    o5 = bridge.Runtime.cast(o5, api.androidx.constraintlayout.motion.widget.MotionController.class);
                    i6 = Float.floatToRawIntBits(((api.androidx.constraintlayout.motion.widget.MotionController) o5).getFinalX());
                    i5 = Float.floatToRawIntBits(((api.androidx.constraintlayout.motion.widget.MotionController) o5).getFinalY());
                    i5 = Float.floatToRawIntBits(Float.intBitsToFloat(i5) + Float.intBitsToFloat(i6));
                    arg3 = Float.floatToRawIntBits(api.java.lang.Math.min(Float.intBitsToFloat(arg3), Float.intBitsToFloat(i5)));
                    i1 = Float.floatToRawIntBits(api.java.lang.Math.max(Float.intBitsToFloat(i1), Float.intBitsToFloat(i5)));
                    i4 = i4 + 1;
                    block = 51; continue;
                case 53:
                    if (arg2 >= arg4) { block = 55; continue; }
                case 54:
                    o4 = ((api.androidx.constraintlayout.motion.widget.MotionLayout) self).mFrameArrayList;
                    o5 = ((api.android.view.ViewGroup) self).getChildAt(arg2);
                    o4 = ((api.java.util.HashMap) o4).get(o5);
                    o4 = bridge.Runtime.cast(o4, api.androidx.constraintlayout.motion.widget.MotionController.class);
                    i5 = Float.floatToRawIntBits(((api.androidx.constraintlayout.motion.widget.MotionController) o4).getFinalX());
                    i6 = Float.floatToRawIntBits(((api.androidx.constraintlayout.motion.widget.MotionController) o4).getFinalY());
                    i7 = Float.floatToRawIntBits(Float.intBitsToFloat(i3) - Float.intBitsToFloat(arg1));
                    i7 = Float.floatToRawIntBits(Float.intBitsToFloat(i3) / Float.intBitsToFloat(i7));
                    ((api.androidx.constraintlayout.motion.widget.MotionController) o4).mStaggerScale = Float.intBitsToFloat(i7);
                    i5 = Float.floatToRawIntBits(Float.intBitsToFloat(i5) + Float.intBitsToFloat(i6));
                    i5 = Float.floatToRawIntBits(Float.intBitsToFloat(i5) - Float.intBitsToFloat(arg3));
                    i5 = Float.floatToRawIntBits(Float.intBitsToFloat(i5) * Float.intBitsToFloat(arg1));
                    i6 = Float.floatToRawIntBits(Float.intBitsToFloat(i1) - Float.intBitsToFloat(arg3));
                    i5 = Float.floatToRawIntBits(Float.intBitsToFloat(i5) / Float.intBitsToFloat(i6));
                    i5 = Float.floatToRawIntBits(Float.intBitsToFloat(arg1) - Float.intBitsToFloat(i5));
                    ((api.androidx.constraintlayout.motion.widget.MotionController) o4).mStaggerOffset = Float.intBitsToFloat(i5);
                    arg2 = arg2 + 1;
                    block = 53; continue;
                case 55:
                    ((api.androidx.constraintlayout.motion.widget.MotionLayout) self).mTransitionPosition = Float.intBitsToFloat(i2);
                    ((api.androidx.constraintlayout.motion.widget.MotionLayout) self).mTransitionLastPosition = Float.intBitsToFloat(i2);
                    ((api.androidx.constraintlayout.motion.widget.MotionLayout) self).mInTransition = i0;
                    ((api.android.view.View) self).invalidate();
                    return;
            }
        }
    }

    /** updateState()V */
    public static void updateState(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i3 = 0, i4 = 0;
        o0 = ((api.androidx.constraintlayout.motion.widget.MotionLayout) self).mModel;
        o1 = ((api.androidx.constraintlayout.widget.ConstraintLayout) self).mLayoutWidget;
        o2 = ((api.androidx.constraintlayout.motion.widget.MotionLayout) self).mScene;
        i3 = ((api.androidx.constraintlayout.motion.widget.MotionLayout) self).mBeginState;
        o2 = ((api.androidx.constraintlayout.motion.widget.MotionScene) o2).getConstraintSet(i3);
        o3 = ((api.androidx.constraintlayout.motion.widget.MotionLayout) self).mScene;
        i4 = ((api.androidx.constraintlayout.motion.widget.MotionLayout) self).mEndState;
        o3 = ((api.androidx.constraintlayout.motion.widget.MotionScene) o3).getConstraintSet(i4);
        ((api.androidx.constraintlayout.motion.widget.MotionLayout$Model) o0).initFrom(o1, o2, o3);
        ((api.androidx.constraintlayout.motion.widget.MotionLayout) self).rebuildScene();
        return;
    }

    /** updateState(ILandroidx/constraintlayout/widget/ConstraintSet;)V */
    public static void updateState$2(Object self, int arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.constraintlayout.motion.widget.MotionLayout) self).mScene;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    ((api.androidx.constraintlayout.motion.widget.MotionScene) o0).setConstraintSet(arg1, arg2);
                case 2:
                    ((api.androidx.constraintlayout.motion.widget.MotionLayout) self).updateState();
                    i0 = ((api.androidx.constraintlayout.motion.widget.MotionLayout) self).mCurrentState;
                    if (i0 != arg1) { block = 4; continue; }
                case 3:
                    ((api.androidx.constraintlayout.widget.ConstraintSet) arg2).applyTo(self);
                case 4:
                    return;
            }
        }
    }

    /** updateStateAnimate(ILandroidx/constraintlayout/widget/ConstraintSet;I)V */
    public static void updateStateAnimate(Object self, int arg1, Object arg2, int arg3) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.constraintlayout.motion.widget.MotionLayout) self).mScene;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    i0 = ((api.androidx.constraintlayout.motion.widget.MotionLayout) self).mCurrentState;
                    if (i0 != arg1) { block = 4; continue; }
                case 3:
                    i0 = api.androidx.constraintlayout.widget.R$id.view_transition;
                    o1 = ((api.androidx.constraintlayout.motion.widget.MotionLayout) self).getConstraintSet(arg1);
                    ((api.androidx.constraintlayout.motion.widget.MotionLayout) self).updateState(i0, o1);
                    i0 = api.androidx.constraintlayout.widget.R$id.view_transition;
                    i1 = -1;
                    ((api.androidx.constraintlayout.motion.widget.MotionLayout) self).setState(i0, i1, i1);
                    ((api.androidx.constraintlayout.motion.widget.MotionLayout) self).updateState(arg1, arg2);
                    arg2 = api.androidx.constraintlayout.motion.widget.MotionScene$Transition.$allocate();
                    o0 = ((api.androidx.constraintlayout.motion.widget.MotionLayout) self).mScene;
                    i2 = api.androidx.constraintlayout.widget.R$id.view_transition;
                    ((api.androidx.constraintlayout.motion.widget.MotionScene$Transition) arg2).$init(i1, o0, i2, arg1);
                    ((api.androidx.constraintlayout.motion.widget.MotionScene$Transition) arg2).setDuration(arg3);
                    ((api.androidx.constraintlayout.motion.widget.MotionLayout) self).setTransition(arg2);
                    ((api.androidx.constraintlayout.motion.widget.MotionLayout) self).transitionToEnd();
                case 4:
                    return;
            }
        }
    }

    /** viewTransition(I[Landroid/view/View;)V */
    public static void viewTransition(Object self, int arg1, Object arg2) throws Throwable {
        Object o0 = null, oA1 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.constraintlayout.motion.widget.MotionLayout) self).mScene;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    ((api.androidx.constraintlayout.motion.widget.MotionScene) o0).viewTransition(arg1, arg2);
                    block = 3; continue;
                case 2:
                    oA1 = "MotionLayout";
                    arg2 = " no motionScene";
                    api.io.sentry.android.core.SentryLogcatAdapter.d(oA1, arg2);
                case 3:
                    return;
            }
        }
    }
}
