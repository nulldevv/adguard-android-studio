package lowered.androidx.constraintlayout.motion.widget;

/** TouchResponse.java (androidx.constraintlayout.motion.widget.TouchResponse) */
public final class TouchResponse {
    public static final int COMPLETE_MODE_CONTINUOUS_VELOCITY = 0;
    public static final int COMPLETE_MODE_SPRING = 1;
    public static final boolean DEBUG = false;
    public static final float EPSILON = 0x1.ad7f2a0000000p-24f;
    public static final int FLAG_DISABLE_POST_SCROLL = 1;
    public static final int FLAG_DISABLE_SCROLL = 2;
    public static final int FLAG_SUPPORT_SCROLL_UP = 4;
    public static final int SEC_TO_MILLISECONDS = 1000;
    public static final int SIDE_BOTTOM = 3;
    public static final int SIDE_END = 6;
    public static final int SIDE_LEFT = 1;
    public static final int SIDE_MIDDLE = 4;
    public static final int SIDE_RIGHT = 2;
    public static final int SIDE_START = 5;
    public static final int SIDE_TOP = 0;
    public static final String TAG = "TouchResponse";
    /** [[F */
    public static float[][] TOUCH_DIRECTION;
    public static final int TOUCH_DOWN = 1;
    public static final int TOUCH_END = 5;
    public static final int TOUCH_LEFT = 2;
    public static final int TOUCH_RIGHT = 3;
    /** [[F */
    public static float[][] TOUCH_SIDES;
    public static final int TOUCH_START = 4;
    public static int TOUCH_UP;
    /** [F */
    public float[] mAnchorDpDt;
    public int mAutoCompleteMode;
    public float mDragScale;
    public boolean mDragStarted;
    public float mDragThreshold;
    public int mFlags;
    public boolean mIsRotateMode;
    public float mLastTouchX;
    public float mLastTouchY;
    public int mLimitBoundsTo;
    public float mMaxAcceleration;
    public float mMaxVelocity;
    /** Landroidx/constraintlayout/motion/widget/MotionLayout; */
    public Object mMotionLayout;
    public boolean mMoveWhenScrollAtTop;
    public int mOnTouchUp;
    public float mRotateCenterX;
    public float mRotateCenterY;
    public int mRotationCenterId;
    public int mSpringBoundary;
    public float mSpringDamping;
    public float mSpringMass;
    public float mSpringStiffness;
    public float mSpringStopThreshold;
    /** [I */
    public int[] mTempLoc;
    public int mTouchAnchorId;
    public int mTouchAnchorSide;
    public float mTouchAnchorX;
    public float mTouchAnchorY;
    public float mTouchDirectionX;
    public float mTouchDirectionY;
    public int mTouchRegionId;
    public int mTouchSide;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null;
        int i0 = 0;
        i0 = 2;
        o1 = new float[i0];
        ((float[]) o1)[0] = Float.intBitsToFloat(1056964608);
        ((float[]) o1)[1] = Float.intBitsToFloat(0);
        o2 = new float[i0];
        ((float[]) o2)[0] = Float.intBitsToFloat(0);
        ((float[]) o2)[1] = Float.intBitsToFloat(1056964608);
        o3 = new float[i0];
        ((float[]) o3)[0] = Float.intBitsToFloat(1065353216);
        ((float[]) o3)[1] = Float.intBitsToFloat(1056964608);
        o4 = new float[i0];
        ((float[]) o4)[0] = Float.intBitsToFloat(1056964608);
        ((float[]) o4)[1] = Float.intBitsToFloat(1065353216);
        o5 = new float[i0];
        ((float[]) o5)[0] = Float.intBitsToFloat(1056964608);
        ((float[]) o5)[1] = Float.intBitsToFloat(1056964608);
        o6 = new float[i0];
        ((float[]) o6)[0] = Float.intBitsToFloat(0);
        ((float[]) o6)[1] = Float.intBitsToFloat(1056964608);
        o7 = new float[i0];
        ((float[]) o7)[0] = Float.intBitsToFloat(1065353216);
        ((float[]) o7)[1] = Float.intBitsToFloat(1056964608);
        o1 = new float[][] {(float[]) o1, (float[]) o2, (float[]) o3, (float[]) o4, (float[]) o5, (float[]) o6, (float[]) o7};
        api.androidx.constraintlayout.motion.widget.TouchResponse.TOUCH_SIDES = o1;
        o2 = new float[i0];
        ((float[]) o2)[0] = Float.intBitsToFloat(0);
        ((float[]) o2)[1] = Float.intBitsToFloat(-1082130432);
        o3 = new float[i0];
        ((float[]) o3)[0] = Float.intBitsToFloat(0);
        ((float[]) o3)[1] = Float.intBitsToFloat(1065353216);
        o4 = new float[i0];
        ((float[]) o4)[0] = Float.intBitsToFloat(-1082130432);
        ((float[]) o4)[1] = Float.intBitsToFloat(0);
        o5 = new float[i0];
        ((float[]) o5)[0] = Float.intBitsToFloat(1065353216);
        ((float[]) o5)[1] = Float.intBitsToFloat(0);
        o6 = new float[i0];
        ((float[]) o6)[0] = Float.intBitsToFloat(-1082130432);
        ((float[]) o6)[1] = Float.intBitsToFloat(0);
        o7 = new float[i0];
        ((float[]) o7)[0] = Float.intBitsToFloat(1065353216);
        ((float[]) o7)[1] = Float.intBitsToFloat(0);
        o0 = new float[][] {(float[]) o2, (float[]) o3, (float[]) o4, (float[]) o5, (float[]) o6, (float[]) o7};
        api.androidx.constraintlayout.motion.widget.TouchResponse.TOUCH_DIRECTION = o0;
        return;
    }

    /** <init>(Landroid/content/Context;Landroidx/constraintlayout/motion/widget/MotionLayout;Lorg/xmlpull/v1/XmlPullParser;)V */
    public static void initialize(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        ((api.java.lang.Object) self).$init();
        i0 = 0;
        o0 = null;
        ((api.androidx.constraintlayout.motion.widget.TouchResponse) self).mTouchAnchorSide = i0;
        ((api.androidx.constraintlayout.motion.widget.TouchResponse) self).mTouchSide = i0;
        ((api.androidx.constraintlayout.motion.widget.TouchResponse) self).mOnTouchUp = i0;
        i1 = -1;
        ((api.androidx.constraintlayout.motion.widget.TouchResponse) self).mTouchAnchorId = i1;
        ((api.androidx.constraintlayout.motion.widget.TouchResponse) self).mTouchRegionId = i1;
        ((api.androidx.constraintlayout.motion.widget.TouchResponse) self).mLimitBoundsTo = i1;
        i2 = 0x3f000000;
        ((api.androidx.constraintlayout.motion.widget.TouchResponse) self).mTouchAnchorY = Float.intBitsToFloat(i2);
        ((api.androidx.constraintlayout.motion.widget.TouchResponse) self).mTouchAnchorX = Float.intBitsToFloat(i2);
        ((api.androidx.constraintlayout.motion.widget.TouchResponse) self).mRotateCenterX = Float.intBitsToFloat(i2);
        ((api.androidx.constraintlayout.motion.widget.TouchResponse) self).mRotateCenterY = Float.intBitsToFloat(i2);
        ((api.androidx.constraintlayout.motion.widget.TouchResponse) self).mRotationCenterId = i1;
        ((api.androidx.constraintlayout.motion.widget.TouchResponse) self).mIsRotateMode = i0;
        i1 = 0;
        o1 = null;
        ((api.androidx.constraintlayout.motion.widget.TouchResponse) self).mTouchDirectionX = Float.intBitsToFloat(i1);
        i1 = 0x3f800000;
        ((api.androidx.constraintlayout.motion.widget.TouchResponse) self).mTouchDirectionY = Float.intBitsToFloat(i1);
        ((api.androidx.constraintlayout.motion.widget.TouchResponse) self).mDragStarted = i0;
        i2 = 2;
        o3 = new float[i2];
        ((api.androidx.constraintlayout.motion.widget.TouchResponse) self).mAnchorDpDt = o3;
        o2 = new int[i2];
        ((api.androidx.constraintlayout.motion.widget.TouchResponse) self).mTempLoc = o2;
        i2 = 0x40800000;
        ((api.androidx.constraintlayout.motion.widget.TouchResponse) self).mMaxVelocity = Float.intBitsToFloat(i2);
        i2 = 0x3f99999a;
        ((api.androidx.constraintlayout.motion.widget.TouchResponse) self).mMaxAcceleration = Float.intBitsToFloat(i2);
        i2 = 1;
        ((api.androidx.constraintlayout.motion.widget.TouchResponse) self).mMoveWhenScrollAtTop = i2;
        ((api.androidx.constraintlayout.motion.widget.TouchResponse) self).mDragScale = Float.intBitsToFloat(i1);
        ((api.androidx.constraintlayout.motion.widget.TouchResponse) self).mFlags = i0;
        i2 = 0x41200000;
        ((api.androidx.constraintlayout.motion.widget.TouchResponse) self).mDragThreshold = Float.intBitsToFloat(i2);
        ((api.androidx.constraintlayout.motion.widget.TouchResponse) self).mSpringDamping = Float.intBitsToFloat(i2);
        ((api.androidx.constraintlayout.motion.widget.TouchResponse) self).mSpringMass = Float.intBitsToFloat(i1);
        i1 = 0x7fc00000;
        ((api.androidx.constraintlayout.motion.widget.TouchResponse) self).mSpringStiffness = Float.intBitsToFloat(i1);
        ((api.androidx.constraintlayout.motion.widget.TouchResponse) self).mSpringStopThreshold = Float.intBitsToFloat(i1);
        ((api.androidx.constraintlayout.motion.widget.TouchResponse) self).mSpringBoundary = i0;
        ((api.androidx.constraintlayout.motion.widget.TouchResponse) self).mAutoCompleteMode = i0;
        ((api.androidx.constraintlayout.motion.widget.TouchResponse) self).mMotionLayout = arg2;
        arg2 = api.android.util.Xml.asAttributeSet(arg3);
        ((api.androidx.constraintlayout.motion.widget.TouchResponse) self).fillFromAttributeList(arg1, arg2);
        return;
    }

    /** <init>(Landroidx/constraintlayout/motion/widget/MotionLayout;Landroidx/constraintlayout/motion/widget/OnSwipe;)V */
    public static void initialize$2(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.java.lang.Object) self).$init();
                    i0 = 0;
                    o0 = null;
                    ((api.androidx.constraintlayout.motion.widget.TouchResponse) self).mTouchAnchorSide = i0;
                    ((api.androidx.constraintlayout.motion.widget.TouchResponse) self).mTouchSide = i0;
                    ((api.androidx.constraintlayout.motion.widget.TouchResponse) self).mOnTouchUp = i0;
                    i1 = -1;
                    ((api.androidx.constraintlayout.motion.widget.TouchResponse) self).mTouchAnchorId = i1;
                    ((api.androidx.constraintlayout.motion.widget.TouchResponse) self).mTouchRegionId = i1;
                    ((api.androidx.constraintlayout.motion.widget.TouchResponse) self).mLimitBoundsTo = i1;
                    i2 = 0x3f000000;
                    ((api.androidx.constraintlayout.motion.widget.TouchResponse) self).mTouchAnchorY = Float.intBitsToFloat(i2);
                    ((api.androidx.constraintlayout.motion.widget.TouchResponse) self).mTouchAnchorX = Float.intBitsToFloat(i2);
                    ((api.androidx.constraintlayout.motion.widget.TouchResponse) self).mRotateCenterX = Float.intBitsToFloat(i2);
                    ((api.androidx.constraintlayout.motion.widget.TouchResponse) self).mRotateCenterY = Float.intBitsToFloat(i2);
                    ((api.androidx.constraintlayout.motion.widget.TouchResponse) self).mRotationCenterId = i1;
                    ((api.androidx.constraintlayout.motion.widget.TouchResponse) self).mIsRotateMode = i0;
                    i2 = 0;
                    o2 = null;
                    ((api.androidx.constraintlayout.motion.widget.TouchResponse) self).mTouchDirectionX = Float.intBitsToFloat(i2);
                    i2 = 0x3f800000;
                    ((api.androidx.constraintlayout.motion.widget.TouchResponse) self).mTouchDirectionY = Float.intBitsToFloat(i2);
                    ((api.androidx.constraintlayout.motion.widget.TouchResponse) self).mDragStarted = i0;
                    i3 = 2;
                    o4 = new float[i3];
                    ((api.androidx.constraintlayout.motion.widget.TouchResponse) self).mAnchorDpDt = o4;
                    o3 = new int[i3];
                    ((api.androidx.constraintlayout.motion.widget.TouchResponse) self).mTempLoc = o3;
                    i3 = 0x40800000;
                    ((api.androidx.constraintlayout.motion.widget.TouchResponse) self).mMaxVelocity = Float.intBitsToFloat(i3);
                    i3 = 0x3f99999a;
                    ((api.androidx.constraintlayout.motion.widget.TouchResponse) self).mMaxAcceleration = Float.intBitsToFloat(i3);
                    i3 = 1;
                    ((api.androidx.constraintlayout.motion.widget.TouchResponse) self).mMoveWhenScrollAtTop = i3;
                    ((api.androidx.constraintlayout.motion.widget.TouchResponse) self).mDragScale = Float.intBitsToFloat(i2);
                    ((api.androidx.constraintlayout.motion.widget.TouchResponse) self).mFlags = i0;
                    i4 = 0x41200000;
                    ((api.androidx.constraintlayout.motion.widget.TouchResponse) self).mDragThreshold = Float.intBitsToFloat(i4);
                    ((api.androidx.constraintlayout.motion.widget.TouchResponse) self).mSpringDamping = Float.intBitsToFloat(i4);
                    ((api.androidx.constraintlayout.motion.widget.TouchResponse) self).mSpringMass = Float.intBitsToFloat(i2);
                    i2 = 0x7fc00000;
                    ((api.androidx.constraintlayout.motion.widget.TouchResponse) self).mSpringStiffness = Float.intBitsToFloat(i2);
                    ((api.androidx.constraintlayout.motion.widget.TouchResponse) self).mSpringStopThreshold = Float.intBitsToFloat(i2);
                    ((api.androidx.constraintlayout.motion.widget.TouchResponse) self).mSpringBoundary = i0;
                    ((api.androidx.constraintlayout.motion.widget.TouchResponse) self).mAutoCompleteMode = i0;
                    ((api.androidx.constraintlayout.motion.widget.TouchResponse) self).mMotionLayout = arg1;
                    iA1 = ((api.androidx.constraintlayout.motion.widget.OnSwipe) arg2).getTouchAnchorId();
                    ((api.androidx.constraintlayout.motion.widget.TouchResponse) self).mTouchAnchorId = iA1;
                    iA1 = ((api.androidx.constraintlayout.motion.widget.OnSwipe) arg2).getTouchAnchorSide();
                    ((api.androidx.constraintlayout.motion.widget.TouchResponse) self).mTouchAnchorSide = iA1;
                    if (iA1 == i1) { block = 2; continue; }
                case 1:
                    o1 = api.androidx.constraintlayout.motion.widget.TouchResponse.TOUCH_SIDES;
                    arg1 = ((Object[]) o1)[iA1];
                    i1 = Float.floatToRawIntBits(((float[]) arg1)[i0]);
                    ((api.androidx.constraintlayout.motion.widget.TouchResponse) self).mTouchAnchorX = Float.intBitsToFloat(i1);
                    iA1 = Float.floatToRawIntBits(((float[]) arg1)[i3]);
                    ((api.androidx.constraintlayout.motion.widget.TouchResponse) self).mTouchAnchorY = Float.intBitsToFloat(iA1);
                case 2:
                    iA1 = ((api.androidx.constraintlayout.motion.widget.OnSwipe) arg2).getDragDirection();
                    ((api.androidx.constraintlayout.motion.widget.TouchResponse) self).mTouchSide = iA1;
                    o1 = api.androidx.constraintlayout.motion.widget.TouchResponse.TOUCH_DIRECTION;
                    i4 = java.lang.reflect.Array.getLength(o1);
                    if (iA1 >= i4) { block = 4; continue; }
                case 3:
                    arg1 = ((Object[]) o1)[iA1];
                    i0 = Float.floatToRawIntBits(((float[]) arg1)[i0]);
                    ((api.androidx.constraintlayout.motion.widget.TouchResponse) self).mTouchDirectionX = Float.intBitsToFloat(i0);
                    iA1 = Float.floatToRawIntBits(((float[]) arg1)[i3]);
                    ((api.androidx.constraintlayout.motion.widget.TouchResponse) self).mTouchDirectionY = Float.intBitsToFloat(iA1);
                    block = 5; continue;
                case 4:
                    ((api.androidx.constraintlayout.motion.widget.TouchResponse) self).mTouchDirectionY = Float.intBitsToFloat(i2);
                    ((api.androidx.constraintlayout.motion.widget.TouchResponse) self).mTouchDirectionX = Float.intBitsToFloat(i2);
                    ((api.androidx.constraintlayout.motion.widget.TouchResponse) self).mIsRotateMode = i3;
                case 5:
                    iA1 = Float.floatToRawIntBits(((api.androidx.constraintlayout.motion.widget.OnSwipe) arg2).getMaxVelocity());
                    ((api.androidx.constraintlayout.motion.widget.TouchResponse) self).mMaxVelocity = Float.intBitsToFloat(iA1);
                    iA1 = Float.floatToRawIntBits(((api.androidx.constraintlayout.motion.widget.OnSwipe) arg2).getMaxAcceleration());
                    ((api.androidx.constraintlayout.motion.widget.TouchResponse) self).mMaxAcceleration = Float.intBitsToFloat(iA1);
                    iA1 = ((api.androidx.constraintlayout.motion.widget.OnSwipe) arg2).getMoveWhenScrollAtTop();
                    ((api.androidx.constraintlayout.motion.widget.TouchResponse) self).mMoveWhenScrollAtTop = iA1;
                    iA1 = Float.floatToRawIntBits(((api.androidx.constraintlayout.motion.widget.OnSwipe) arg2).getDragScale());
                    ((api.androidx.constraintlayout.motion.widget.TouchResponse) self).mDragScale = Float.intBitsToFloat(iA1);
                    iA1 = Float.floatToRawIntBits(((api.androidx.constraintlayout.motion.widget.OnSwipe) arg2).getDragThreshold());
                    ((api.androidx.constraintlayout.motion.widget.TouchResponse) self).mDragThreshold = Float.intBitsToFloat(iA1);
                    iA1 = ((api.androidx.constraintlayout.motion.widget.OnSwipe) arg2).getTouchRegionId();
                    ((api.androidx.constraintlayout.motion.widget.TouchResponse) self).mTouchRegionId = iA1;
                    iA1 = ((api.androidx.constraintlayout.motion.widget.OnSwipe) arg2).getOnTouchUp();
                    ((api.androidx.constraintlayout.motion.widget.TouchResponse) self).mOnTouchUp = iA1;
                    iA1 = ((api.androidx.constraintlayout.motion.widget.OnSwipe) arg2).getNestedScrollFlags();
                    ((api.androidx.constraintlayout.motion.widget.TouchResponse) self).mFlags = iA1;
                    iA1 = ((api.androidx.constraintlayout.motion.widget.OnSwipe) arg2).getLimitBoundsTo();
                    ((api.androidx.constraintlayout.motion.widget.TouchResponse) self).mLimitBoundsTo = iA1;
                    iA1 = ((api.androidx.constraintlayout.motion.widget.OnSwipe) arg2).getRotationCenterId();
                    ((api.androidx.constraintlayout.motion.widget.TouchResponse) self).mRotationCenterId = iA1;
                    iA1 = ((api.androidx.constraintlayout.motion.widget.OnSwipe) arg2).getSpringBoundary();
                    ((api.androidx.constraintlayout.motion.widget.TouchResponse) self).mSpringBoundary = iA1;
                    iA1 = Float.floatToRawIntBits(((api.androidx.constraintlayout.motion.widget.OnSwipe) arg2).getSpringDamping());
                    ((api.androidx.constraintlayout.motion.widget.TouchResponse) self).mSpringDamping = Float.intBitsToFloat(iA1);
                    iA1 = Float.floatToRawIntBits(((api.androidx.constraintlayout.motion.widget.OnSwipe) arg2).getSpringMass());
                    ((api.androidx.constraintlayout.motion.widget.TouchResponse) self).mSpringMass = Float.intBitsToFloat(iA1);
                    iA1 = Float.floatToRawIntBits(((api.androidx.constraintlayout.motion.widget.OnSwipe) arg2).getSpringStiffness());
                    ((api.androidx.constraintlayout.motion.widget.TouchResponse) self).mSpringStiffness = Float.intBitsToFloat(iA1);
                    iA1 = Float.floatToRawIntBits(((api.androidx.constraintlayout.motion.widget.OnSwipe) arg2).getSpringStopThreshold());
                    ((api.androidx.constraintlayout.motion.widget.TouchResponse) self).mSpringStopThreshold = Float.intBitsToFloat(iA1);
                    iA1 = ((api.androidx.constraintlayout.motion.widget.OnSwipe) arg2).getAutoCompleteMode();
                    ((api.androidx.constraintlayout.motion.widget.TouchResponse) self).mAutoCompleteMode = iA1;
                    return;
            }
        }
    }

    /** fill(Landroid/content/res/TypedArray;)V */
    public static void fill(Object self, Object arg1) throws Throwable {
        Object o1 = null, o3 = null, o4 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.android.content.res.TypedArray) arg1).getIndexCount();
                    i1 = 0;
                    o1 = null;
                    i2 = i1;
                case 1:
                    if (i2 >= i0) { block = 43; continue; }
                case 2:
                    i3 = ((api.android.content.res.TypedArray) arg1).getIndex(i2);
                    i4 = api.androidx.constraintlayout.widget.R$styleable.OnSwipe_touchAnchorId;
                    if (i3 != i4) { block = 4; continue; }
                case 3:
                    i4 = ((api.androidx.constraintlayout.motion.widget.TouchResponse) self).mTouchAnchorId;
                    i3 = ((api.android.content.res.TypedArray) arg1).getResourceId(i3, i4);
                    ((api.androidx.constraintlayout.motion.widget.TouchResponse) self).mTouchAnchorId = i3;
                    block = 42; continue;
                case 4:
                    i4 = api.androidx.constraintlayout.widget.R$styleable.OnSwipe_touchAnchorSide;
                    i5 = 1;
                    if (i3 != i4) { block = 6; continue; }
                case 5:
                    i4 = ((api.androidx.constraintlayout.motion.widget.TouchResponse) self).mTouchAnchorSide;
                    i3 = ((api.android.content.res.TypedArray) arg1).getInt(i3, i4);
                    ((api.androidx.constraintlayout.motion.widget.TouchResponse) self).mTouchAnchorSide = i3;
                    o4 = api.androidx.constraintlayout.motion.widget.TouchResponse.TOUCH_SIDES;
                    o3 = ((Object[]) o4)[i3];
                    i4 = Float.floatToRawIntBits(((float[]) o3)[i1]);
                    ((api.androidx.constraintlayout.motion.widget.TouchResponse) self).mTouchAnchorX = Float.intBitsToFloat(i4);
                    i3 = Float.floatToRawIntBits(((float[]) o3)[i5]);
                    ((api.androidx.constraintlayout.motion.widget.TouchResponse) self).mTouchAnchorY = Float.intBitsToFloat(i3);
                    block = 42; continue;
                case 6:
                    i4 = api.androidx.constraintlayout.widget.R$styleable.OnSwipe_dragDirection;
                    if (i3 != i4) { block = 10; continue; }
                case 7:
                    i4 = ((api.androidx.constraintlayout.motion.widget.TouchResponse) self).mTouchSide;
                    i3 = ((api.android.content.res.TypedArray) arg1).getInt(i3, i4);
                    ((api.androidx.constraintlayout.motion.widget.TouchResponse) self).mTouchSide = i3;
                    o4 = api.androidx.constraintlayout.motion.widget.TouchResponse.TOUCH_DIRECTION;
                    i6 = java.lang.reflect.Array.getLength(o4);
                    if (i3 >= i6) { block = 9; continue; }
                case 8:
                    o3 = ((Object[]) o4)[i3];
                    i4 = Float.floatToRawIntBits(((float[]) o3)[i1]);
                    ((api.androidx.constraintlayout.motion.widget.TouchResponse) self).mTouchDirectionX = Float.intBitsToFloat(i4);
                    i3 = Float.floatToRawIntBits(((float[]) o3)[i5]);
                    ((api.androidx.constraintlayout.motion.widget.TouchResponse) self).mTouchDirectionY = Float.intBitsToFloat(i3);
                    block = 42; continue;
                case 9:
                    i3 = 0x7fc00000;
                    ((api.androidx.constraintlayout.motion.widget.TouchResponse) self).mTouchDirectionY = Float.intBitsToFloat(i3);
                    ((api.androidx.constraintlayout.motion.widget.TouchResponse) self).mTouchDirectionX = Float.intBitsToFloat(i3);
                    ((api.androidx.constraintlayout.motion.widget.TouchResponse) self).mIsRotateMode = i5;
                    block = 42; continue;
                case 10:
                    i4 = api.androidx.constraintlayout.widget.R$styleable.OnSwipe_maxVelocity;
                    if (i3 != i4) { block = 12; continue; }
                case 11:
                    i4 = Float.floatToRawIntBits(((api.androidx.constraintlayout.motion.widget.TouchResponse) self).mMaxVelocity);
                    i3 = Float.floatToRawIntBits(((api.android.content.res.TypedArray) arg1).getFloat(i3, Float.intBitsToFloat(i4)));
                    ((api.androidx.constraintlayout.motion.widget.TouchResponse) self).mMaxVelocity = Float.intBitsToFloat(i3);
                    block = 42; continue;
                case 12:
                    i4 = api.androidx.constraintlayout.widget.R$styleable.OnSwipe_maxAcceleration;
                    if (i3 != i4) { block = 14; continue; }
                case 13:
                    i4 = Float.floatToRawIntBits(((api.androidx.constraintlayout.motion.widget.TouchResponse) self).mMaxAcceleration);
                    i3 = Float.floatToRawIntBits(((api.android.content.res.TypedArray) arg1).getFloat(i3, Float.intBitsToFloat(i4)));
                    ((api.androidx.constraintlayout.motion.widget.TouchResponse) self).mMaxAcceleration = Float.intBitsToFloat(i3);
                    block = 42; continue;
                case 14:
                    i4 = api.androidx.constraintlayout.widget.R$styleable.OnSwipe_moveWhenScrollAtTop;
                    if (i3 != i4) { block = 16; continue; }
                case 15:
                    i4 = ((api.androidx.constraintlayout.motion.widget.TouchResponse) self).mMoveWhenScrollAtTop;
                    i3 = ((api.android.content.res.TypedArray) arg1).getBoolean(i3, i4);
                    ((api.androidx.constraintlayout.motion.widget.TouchResponse) self).mMoveWhenScrollAtTop = i3;
                    block = 42; continue;
                case 16:
                    i4 = api.androidx.constraintlayout.widget.R$styleable.OnSwipe_dragScale;
                    if (i3 != i4) { block = 18; continue; }
                case 17:
                    i4 = Float.floatToRawIntBits(((api.androidx.constraintlayout.motion.widget.TouchResponse) self).mDragScale);
                    i3 = Float.floatToRawIntBits(((api.android.content.res.TypedArray) arg1).getFloat(i3, Float.intBitsToFloat(i4)));
                    ((api.androidx.constraintlayout.motion.widget.TouchResponse) self).mDragScale = Float.intBitsToFloat(i3);
                    block = 42; continue;
                case 18:
                    i4 = api.androidx.constraintlayout.widget.R$styleable.OnSwipe_dragThreshold;
                    if (i3 != i4) { block = 20; continue; }
                case 19:
                    i4 = Float.floatToRawIntBits(((api.androidx.constraintlayout.motion.widget.TouchResponse) self).mDragThreshold);
                    i3 = Float.floatToRawIntBits(((api.android.content.res.TypedArray) arg1).getFloat(i3, Float.intBitsToFloat(i4)));
                    ((api.androidx.constraintlayout.motion.widget.TouchResponse) self).mDragThreshold = Float.intBitsToFloat(i3);
                    block = 42; continue;
                case 20:
                    i4 = api.androidx.constraintlayout.widget.R$styleable.OnSwipe_touchRegionId;
                    if (i3 != i4) { block = 22; continue; }
                case 21:
                    i4 = ((api.androidx.constraintlayout.motion.widget.TouchResponse) self).mTouchRegionId;
                    i3 = ((api.android.content.res.TypedArray) arg1).getResourceId(i3, i4);
                    ((api.androidx.constraintlayout.motion.widget.TouchResponse) self).mTouchRegionId = i3;
                    block = 42; continue;
                case 22:
                    i4 = api.androidx.constraintlayout.widget.R$styleable.OnSwipe_onTouchUp;
                    if (i3 != i4) { block = 24; continue; }
                case 23:
                    i4 = ((api.androidx.constraintlayout.motion.widget.TouchResponse) self).mOnTouchUp;
                    i3 = ((api.android.content.res.TypedArray) arg1).getInt(i3, i4);
                    ((api.androidx.constraintlayout.motion.widget.TouchResponse) self).mOnTouchUp = i3;
                    block = 42; continue;
                case 24:
                    i4 = api.androidx.constraintlayout.widget.R$styleable.OnSwipe_nestedScrollFlags;
                    if (i3 != i4) { block = 26; continue; }
                case 25:
                    i3 = ((api.android.content.res.TypedArray) arg1).getInteger(i3, i1);
                    ((api.androidx.constraintlayout.motion.widget.TouchResponse) self).mFlags = i3;
                    block = 42; continue;
                case 26:
                    i4 = api.androidx.constraintlayout.widget.R$styleable.OnSwipe_limitBoundsTo;
                    if (i3 != i4) { block = 28; continue; }
                case 27:
                    i3 = ((api.android.content.res.TypedArray) arg1).getResourceId(i3, i1);
                    ((api.androidx.constraintlayout.motion.widget.TouchResponse) self).mLimitBoundsTo = i3;
                    block = 42; continue;
                case 28:
                    i4 = api.androidx.constraintlayout.widget.R$styleable.OnSwipe_rotationCenterId;
                    if (i3 != i4) { block = 30; continue; }
                case 29:
                    i4 = ((api.androidx.constraintlayout.motion.widget.TouchResponse) self).mRotationCenterId;
                    i3 = ((api.android.content.res.TypedArray) arg1).getResourceId(i3, i4);
                    ((api.androidx.constraintlayout.motion.widget.TouchResponse) self).mRotationCenterId = i3;
                    block = 42; continue;
                case 30:
                    i4 = api.androidx.constraintlayout.widget.R$styleable.OnSwipe_springDamping;
                    if (i3 != i4) { block = 32; continue; }
                case 31:
                    i4 = Float.floatToRawIntBits(((api.androidx.constraintlayout.motion.widget.TouchResponse) self).mSpringDamping);
                    i3 = Float.floatToRawIntBits(((api.android.content.res.TypedArray) arg1).getFloat(i3, Float.intBitsToFloat(i4)));
                    ((api.androidx.constraintlayout.motion.widget.TouchResponse) self).mSpringDamping = Float.intBitsToFloat(i3);
                    block = 42; continue;
                case 32:
                    i4 = api.androidx.constraintlayout.widget.R$styleable.OnSwipe_springMass;
                    if (i3 != i4) { block = 34; continue; }
                case 33:
                    i4 = Float.floatToRawIntBits(((api.androidx.constraintlayout.motion.widget.TouchResponse) self).mSpringMass);
                    i3 = Float.floatToRawIntBits(((api.android.content.res.TypedArray) arg1).getFloat(i3, Float.intBitsToFloat(i4)));
                    ((api.androidx.constraintlayout.motion.widget.TouchResponse) self).mSpringMass = Float.intBitsToFloat(i3);
                    block = 42; continue;
                case 34:
                    i4 = api.androidx.constraintlayout.widget.R$styleable.OnSwipe_springStiffness;
                    if (i3 != i4) { block = 36; continue; }
                case 35:
                    i4 = Float.floatToRawIntBits(((api.androidx.constraintlayout.motion.widget.TouchResponse) self).mSpringStiffness);
                    i3 = Float.floatToRawIntBits(((api.android.content.res.TypedArray) arg1).getFloat(i3, Float.intBitsToFloat(i4)));
                    ((api.androidx.constraintlayout.motion.widget.TouchResponse) self).mSpringStiffness = Float.intBitsToFloat(i3);
                    block = 42; continue;
                case 36:
                    i4 = api.androidx.constraintlayout.widget.R$styleable.OnSwipe_springStopThreshold;
                    if (i3 != i4) { block = 38; continue; }
                case 37:
                    i4 = Float.floatToRawIntBits(((api.androidx.constraintlayout.motion.widget.TouchResponse) self).mSpringStopThreshold);
                    i3 = Float.floatToRawIntBits(((api.android.content.res.TypedArray) arg1).getFloat(i3, Float.intBitsToFloat(i4)));
                    ((api.androidx.constraintlayout.motion.widget.TouchResponse) self).mSpringStopThreshold = Float.intBitsToFloat(i3);
                    block = 42; continue;
                case 38:
                    i4 = api.androidx.constraintlayout.widget.R$styleable.OnSwipe_springBoundary;
                    if (i3 != i4) { block = 40; continue; }
                case 39:
                    i4 = ((api.androidx.constraintlayout.motion.widget.TouchResponse) self).mSpringBoundary;
                    i3 = ((api.android.content.res.TypedArray) arg1).getInt(i3, i4);
                    ((api.androidx.constraintlayout.motion.widget.TouchResponse) self).mSpringBoundary = i3;
                    block = 42; continue;
                case 40:
                    i4 = api.androidx.constraintlayout.widget.R$styleable.OnSwipe_autoCompleteMode;
                    if (i3 != i4) { block = 42; continue; }
                case 41:
                    i4 = ((api.androidx.constraintlayout.motion.widget.TouchResponse) self).mAutoCompleteMode;
                    i3 = ((api.android.content.res.TypedArray) arg1).getInt(i3, i4);
                    ((api.androidx.constraintlayout.motion.widget.TouchResponse) self).mAutoCompleteMode = i3;
                case 42:
                    i2 = i2 + 1;
                    block = 1; continue;
                case 43:
                    return;
            }
        }
    }

    /** fillFromAttributeList(Landroid/content/Context;Landroid/util/AttributeSet;)V */
    public static void fillFromAttributeList(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        o0 = api.androidx.constraintlayout.widget.R$styleable.OnSwipe;
        arg1 = ((api.android.content.Context) arg1).obtainStyledAttributes(arg2, o0);
        ((api.androidx.constraintlayout.motion.widget.TouchResponse) self).fill(arg1);
        ((api.android.content.res.TypedArray) arg1).recycle();
        return;
    }

    /** dot(FF)F */
    public static float dot(Object self, float arg1, float arg2) throws Throwable {
        int bits1 = Float.floatToRawIntBits(arg1);
        int bits2 = Float.floatToRawIntBits(arg2);
        int i0 = 0;
        i0 = Float.floatToRawIntBits(((api.androidx.constraintlayout.motion.widget.TouchResponse) self).mTouchDirectionX);
        bits1 = Float.floatToRawIntBits(Float.intBitsToFloat(bits1) * Float.intBitsToFloat(i0));
        i0 = Float.floatToRawIntBits(((api.androidx.constraintlayout.motion.widget.TouchResponse) self).mTouchDirectionY);
        bits2 = Float.floatToRawIntBits(Float.intBitsToFloat(bits2) * Float.intBitsToFloat(i0));
        bits1 = Float.floatToRawIntBits(Float.intBitsToFloat(bits1) + Float.intBitsToFloat(bits2));
        return Float.intBitsToFloat(bits1);
    }

    /** getAnchorId()I */
    public static int getAnchorId(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.androidx.constraintlayout.motion.widget.TouchResponse) self).mTouchAnchorId;
        return i0;
    }

    /** getAutoCompleteMode()I */
    public static int getAutoCompleteMode(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.androidx.constraintlayout.motion.widget.TouchResponse) self).mAutoCompleteMode;
        return i0;
    }

    /** getFlags()I */
    public static int getFlags(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.androidx.constraintlayout.motion.widget.TouchResponse) self).mFlags;
        return i0;
    }

    /** getLimitBoundsTo(Landroid/view/ViewGroup;Landroid/graphics/RectF;)Landroid/graphics/RectF; */
    public static Object getLimitBoundsTo(Object self, Object arg1, Object arg2) throws Throwable {
        Object o2 = null;
        int i0 = 0, i1 = 0, i2 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.androidx.constraintlayout.motion.widget.TouchResponse) self).mLimitBoundsTo;
                    i1 = -1;
                    i2 = 0;
                    o2 = null;
                    if (i0 != i1) { block = 2; continue; }
                case 1:
                    return o2;
                case 2:
                    arg1 = ((api.android.view.View) arg1).findViewById(i0);
                    if (arg1 != null) { block = 4; continue; }
                case 3:
                    return o2;
                case 4:
                    i0 = ((api.android.view.View) arg1).getLeft();
                    i0 = Float.floatToRawIntBits((float) i0);
                    i1 = ((api.android.view.View) arg1).getTop();
                    i1 = Float.floatToRawIntBits((float) i1);
                    i2 = ((api.android.view.View) arg1).getRight();
                    i2 = Float.floatToRawIntBits((float) i2);
                    iA1 = ((api.android.view.View) arg1).getBottom();
                    iA1 = Float.floatToRawIntBits((float) iA1);
                    ((api.android.graphics.RectF) arg2).set(Float.intBitsToFloat(i0), Float.intBitsToFloat(i1), Float.intBitsToFloat(i2), Float.intBitsToFloat(iA1));
                    return arg2;
            }
        }
    }

    /** getLimitBoundsToId()I */
    public static int getLimitBoundsToId(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.androidx.constraintlayout.motion.widget.TouchResponse) self).mLimitBoundsTo;
        return i0;
    }

    /** getMaxAcceleration()F */
    public static float getMaxAcceleration(Object self) throws Throwable {
        int i0 = 0;
        i0 = Float.floatToRawIntBits(((api.androidx.constraintlayout.motion.widget.TouchResponse) self).mMaxAcceleration);
        return Float.intBitsToFloat(i0);
    }

    /** getMaxVelocity()F */
    public static float getMaxVelocity(Object self) throws Throwable {
        int i0 = 0;
        i0 = Float.floatToRawIntBits(((api.androidx.constraintlayout.motion.widget.TouchResponse) self).mMaxVelocity);
        return Float.intBitsToFloat(i0);
    }

    /** getMoveWhenScrollAtTop()Z */
    public static int getMoveWhenScrollAtTop(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.androidx.constraintlayout.motion.widget.TouchResponse) self).mMoveWhenScrollAtTop;
        return i0;
    }

    /** getProgressDirection(FF)F */
    public static float getProgressDirection(Object self, float arg1, float arg2) throws Throwable {
        int bits1 = Float.floatToRawIntBits(arg1);
        int bits2 = Float.floatToRawIntBits(arg2);
        Object o0 = null, o1 = null, o2 = null, o6 = null, oA1 = null, oA2 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.constraintlayout.motion.widget.TouchResponse) self).mMotionLayout;
                    i3 = Float.floatToRawIntBits(((api.androidx.constraintlayout.motion.widget.MotionLayout) o0).getProgress());
                    o1 = ((api.androidx.constraintlayout.motion.widget.TouchResponse) self).mMotionLayout;
                    i2 = ((api.androidx.constraintlayout.motion.widget.TouchResponse) self).mTouchAnchorId;
                    i4 = Float.floatToRawIntBits(((api.androidx.constraintlayout.motion.widget.TouchResponse) self).mTouchAnchorX);
                    i5 = Float.floatToRawIntBits(((api.androidx.constraintlayout.motion.widget.TouchResponse) self).mTouchAnchorY);
                    o6 = ((api.androidx.constraintlayout.motion.widget.TouchResponse) self).mAnchorDpDt;
                    ((api.androidx.constraintlayout.motion.widget.MotionLayout) o1).getAnchorDpDt(i2, Float.intBitsToFloat(i3), Float.intBitsToFloat(i4), Float.intBitsToFloat(i5), o6);
                    i0 = Float.floatToRawIntBits(((api.androidx.constraintlayout.motion.widget.TouchResponse) self).mTouchDirectionX);
                    i1 = 0;
                    o1 = null;
                    i2 = bridge.Runtime.cmpl(Float.intBitsToFloat(i0), Float.intBitsToFloat(i1));
                    i3 = 0x33d6bf95;
                    if (i2 == 0) { block = 4; continue; }
                case 1:
                    oA2 = ((api.androidx.constraintlayout.motion.widget.TouchResponse) self).mAnchorDpDt;
                    i2 = 0;
                    o2 = null;
                    i4 = Float.floatToRawIntBits(((float[]) oA2)[i2]);
                    i1 = bridge.Runtime.cmpl(Float.intBitsToFloat(i4), Float.intBitsToFloat(i1));
                    if (i1 != 0) { block = 3; continue; }
                case 2:
                    ((float[]) oA2)[i2] = Float.intBitsToFloat(i3);
                case 3:
                    bits1 = Float.floatToRawIntBits(Float.intBitsToFloat(bits1) * Float.intBitsToFloat(i0));
                    bits2 = Float.floatToRawIntBits(((float[]) oA2)[i2]);
                    bits1 = Float.floatToRawIntBits(Float.intBitsToFloat(bits1) / Float.intBitsToFloat(bits2));
                    block = 7; continue;
                case 4:
                    oA1 = ((api.androidx.constraintlayout.motion.widget.TouchResponse) self).mAnchorDpDt;
                    i0 = 1;
                    i2 = Float.floatToRawIntBits(((float[]) oA1)[i0]);
                    i1 = bridge.Runtime.cmpl(Float.intBitsToFloat(i2), Float.intBitsToFloat(i1));
                    if (i1 != 0) { block = 6; continue; }
                case 5:
                    ((float[]) oA1)[i0] = Float.intBitsToFloat(i3);
                case 6:
                    i1 = Float.floatToRawIntBits(((api.androidx.constraintlayout.motion.widget.TouchResponse) self).mTouchDirectionY);
                    bits2 = Float.floatToRawIntBits(Float.intBitsToFloat(bits2) * Float.intBitsToFloat(i1));
                    bits1 = Float.floatToRawIntBits(((float[]) oA1)[i0]);
                    bits1 = Float.floatToRawIntBits(Float.intBitsToFloat(bits2) / Float.intBitsToFloat(bits1));
                case 7:
                    return Float.intBitsToFloat(bits1);
            }
        }
    }

    /** getSpringBoundary()I */
    public static int getSpringBoundary(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.androidx.constraintlayout.motion.widget.TouchResponse) self).mSpringBoundary;
        return i0;
    }

    /** getSpringDamping()F */
    public static float getSpringDamping(Object self) throws Throwable {
        int i0 = 0;
        i0 = Float.floatToRawIntBits(((api.androidx.constraintlayout.motion.widget.TouchResponse) self).mSpringDamping);
        return Float.intBitsToFloat(i0);
    }

    /** getSpringMass()F */
    public static float getSpringMass(Object self) throws Throwable {
        int i0 = 0;
        i0 = Float.floatToRawIntBits(((api.androidx.constraintlayout.motion.widget.TouchResponse) self).mSpringMass);
        return Float.intBitsToFloat(i0);
    }

    /** getSpringStiffness()F */
    public static float getSpringStiffness(Object self) throws Throwable {
        int i0 = 0;
        i0 = Float.floatToRawIntBits(((api.androidx.constraintlayout.motion.widget.TouchResponse) self).mSpringStiffness);
        return Float.intBitsToFloat(i0);
    }

    /** getSpringStopThreshold()F */
    public static float getSpringStopThreshold(Object self) throws Throwable {
        int i0 = 0;
        i0 = Float.floatToRawIntBits(((api.androidx.constraintlayout.motion.widget.TouchResponse) self).mSpringStopThreshold);
        return Float.intBitsToFloat(i0);
    }

    /** getTouchRegion(Landroid/view/ViewGroup;Landroid/graphics/RectF;)Landroid/graphics/RectF; */
    public static Object getTouchRegion(Object self, Object arg1, Object arg2) throws Throwable {
        Object o2 = null;
        int i0 = 0, i1 = 0, i2 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.androidx.constraintlayout.motion.widget.TouchResponse) self).mTouchRegionId;
                    i1 = -1;
                    i2 = 0;
                    o2 = null;
                    if (i0 != i1) { block = 2; continue; }
                case 1:
                    return o2;
                case 2:
                    arg1 = ((api.android.view.View) arg1).findViewById(i0);
                    if (arg1 != null) { block = 4; continue; }
                case 3:
                    return o2;
                case 4:
                    i0 = ((api.android.view.View) arg1).getLeft();
                    i0 = Float.floatToRawIntBits((float) i0);
                    i1 = ((api.android.view.View) arg1).getTop();
                    i1 = Float.floatToRawIntBits((float) i1);
                    i2 = ((api.android.view.View) arg1).getRight();
                    i2 = Float.floatToRawIntBits((float) i2);
                    iA1 = ((api.android.view.View) arg1).getBottom();
                    iA1 = Float.floatToRawIntBits((float) iA1);
                    ((api.android.graphics.RectF) arg2).set(Float.intBitsToFloat(i0), Float.intBitsToFloat(i1), Float.intBitsToFloat(i2), Float.intBitsToFloat(iA1));
                    return arg2;
            }
        }
    }

    /** getTouchRegionId()I */
    public static int getTouchRegionId(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.androidx.constraintlayout.motion.widget.TouchResponse) self).mTouchRegionId;
        return i0;
    }

    /** processTouchEvent(Landroid/view/MotionEvent;Landroidx/constraintlayout/motion/widget/MotionLayout$MotionTracker;ILandroidx/constraintlayout/motion/widget/MotionScene;)V */
    public static void processTouchEvent(Object self, Object arg1, Object arg2, int arg3, Object arg4) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o11 = null, o12 = null, o13 = null, o14 = null, o17 = null, o19 = null;
        int i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0, i8 = 0, i9 = 0, i10 = 0, i11 = 0, i12 = 0, i13 = 0, i14 = 0, i15 = 0, i16 = 0, i17 = 0, i18 = 0;
        long l5 = 0L, l12 = 0L, l14 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = self;
                    o1 = arg2;
                    i2 = ((api.androidx.constraintlayout.motion.widget.TouchResponse) o0).mIsRotateMode;
                    if (i2 == 0) { block = 2; continue; }
                case 1:
                    ((api.androidx.constraintlayout.motion.widget.TouchResponse) self).processTouchRotateEvent(arg1, arg2, arg3, arg4);
                    return;
                case 2:
                    o2 = arg1;
                    ((api.androidx.constraintlayout.motion.widget.MotionLayout$MotionTracker) o1).addMovement(o2);
                    i3 = ((api.android.view.MotionEvent) arg1).getAction();
                    i4 = 0;
                    o4 = null;
                    if (i3 == 0) { block = 64; continue; }
                case 3:
                    i7 = 6;
                    i8 = -1;
                    i9 = 0x3f800000;
                    i10 = 1;
                    i11 = 0;
                    o11 = null;
                    if (i3 == i10) { block = 35; continue; }
                case 4:
                    i12 = 2;
                    if (i3 == i12) { block = 6; continue; }
                case 5:
                    block = 65; continue;
                case 6:
                    i3 = Float.floatToRawIntBits(((api.android.view.MotionEvent) arg1).getRawY());
                    i12 = Float.floatToRawIntBits(((api.androidx.constraintlayout.motion.widget.TouchResponse) o0).mLastTouchY);
                    i3 = Float.floatToRawIntBits(Float.intBitsToFloat(i3) - Float.intBitsToFloat(i12));
                    i12 = Float.floatToRawIntBits(((api.android.view.MotionEvent) arg1).getRawX());
                    i13 = Float.floatToRawIntBits(((api.androidx.constraintlayout.motion.widget.TouchResponse) o0).mLastTouchX);
                    i12 = Float.floatToRawIntBits(Float.intBitsToFloat(i12) - Float.intBitsToFloat(i13));
                    i13 = Float.floatToRawIntBits(((api.androidx.constraintlayout.motion.widget.TouchResponse) o0).mTouchDirectionX);
                    i13 = Float.floatToRawIntBits(Float.intBitsToFloat(i13) * Float.intBitsToFloat(i12));
                    i14 = Float.floatToRawIntBits(((api.androidx.constraintlayout.motion.widget.TouchResponse) o0).mTouchDirectionY);
                    i14 = Float.floatToRawIntBits(Float.intBitsToFloat(i14) * Float.intBitsToFloat(i3));
                    i13 = Float.floatToRawIntBits(Float.intBitsToFloat(i13) + Float.intBitsToFloat(i14));
                    i13 = Float.floatToRawIntBits(api.java.lang.Math.abs(Float.intBitsToFloat(i13)));
                    i14 = Float.floatToRawIntBits(((api.androidx.constraintlayout.motion.widget.TouchResponse) o0).mDragThreshold);
                    i13 = bridge.Runtime.cmpl(Float.intBitsToFloat(i13), Float.intBitsToFloat(i14));
                    if (i13 > 0) { block = 8; continue; }
                case 7:
                    i13 = ((api.androidx.constraintlayout.motion.widget.TouchResponse) o0).mDragStarted;
                    if (i13 == 0) { block = 65; continue; }
                case 8:
                    o13 = ((api.androidx.constraintlayout.motion.widget.TouchResponse) o0).mMotionLayout;
                    i13 = Float.floatToRawIntBits(((api.androidx.constraintlayout.motion.widget.MotionLayout) o13).getProgress());
                    i14 = ((api.androidx.constraintlayout.motion.widget.TouchResponse) o0).mDragStarted;
                    if (i14 != 0) { block = 10; continue; }
                case 9:
                    ((api.androidx.constraintlayout.motion.widget.TouchResponse) o0).mDragStarted = i10;
                    o14 = ((api.androidx.constraintlayout.motion.widget.TouchResponse) o0).mMotionLayout;
                    ((api.androidx.constraintlayout.motion.widget.MotionLayout) o14).setProgress(Float.intBitsToFloat(i13));
                case 10:
                    i15 = ((api.androidx.constraintlayout.motion.widget.TouchResponse) o0).mTouchAnchorId;
                    if (i15 == i8) { block = 12; continue; }
                case 11:
                    o14 = ((api.androidx.constraintlayout.motion.widget.TouchResponse) o0).mMotionLayout;
                    i8 = Float.floatToRawIntBits(((api.androidx.constraintlayout.motion.widget.TouchResponse) o0).mTouchAnchorX);
                    i5 = Float.floatToRawIntBits(((api.androidx.constraintlayout.motion.widget.TouchResponse) o0).mTouchAnchorY);
                    o6 = ((api.androidx.constraintlayout.motion.widget.TouchResponse) o0).mAnchorDpDt;
                    i16 = i13;
                    i17 = i8;
                    i18 = i5;
                    o19 = o6;
                    ((api.androidx.constraintlayout.motion.widget.MotionLayout) o14).getAnchorDpDt(i15, Float.intBitsToFloat(i16), Float.intBitsToFloat(i17), Float.intBitsToFloat(i18), o19);
                    block = 13; continue;
                case 12:
                    o5 = ((api.androidx.constraintlayout.motion.widget.TouchResponse) o0).mMotionLayout;
                    i5 = ((api.android.view.View) o5).getWidth();
                    o6 = ((api.androidx.constraintlayout.motion.widget.TouchResponse) o0).mMotionLayout;
                    i6 = ((api.android.view.View) o6).getHeight();
                    i5 = api.java.lang.Math.min(i5, i6);
                    i5 = Float.floatToRawIntBits((float) i5);
                    o6 = ((api.androidx.constraintlayout.motion.widget.TouchResponse) o0).mAnchorDpDt;
                    i8 = Float.floatToRawIntBits(((api.androidx.constraintlayout.motion.widget.TouchResponse) o0).mTouchDirectionY);
                    i8 = Float.floatToRawIntBits(Float.intBitsToFloat(i8) * Float.intBitsToFloat(i5));
                    ((float[]) o6)[i10] = Float.intBitsToFloat(i8);
                    i8 = Float.floatToRawIntBits(((api.androidx.constraintlayout.motion.widget.TouchResponse) o0).mTouchDirectionX);
                    i5 = Float.floatToRawIntBits(Float.intBitsToFloat(i5) * Float.intBitsToFloat(i8));
                    ((float[]) o6)[i4] = Float.intBitsToFloat(i5);
                case 13:
                    i5 = Float.floatToRawIntBits(((api.androidx.constraintlayout.motion.widget.TouchResponse) o0).mTouchDirectionX);
                    o6 = ((api.androidx.constraintlayout.motion.widget.TouchResponse) o0).mAnchorDpDt;
                    i8 = Float.floatToRawIntBits(((float[]) o6)[i4]);
                    i5 = Float.floatToRawIntBits(Float.intBitsToFloat(i5) * Float.intBitsToFloat(i8));
                    i8 = Float.floatToRawIntBits(((api.androidx.constraintlayout.motion.widget.TouchResponse) o0).mTouchDirectionY);
                    i6 = Float.floatToRawIntBits(((float[]) o6)[i10]);
                    i8 = Float.floatToRawIntBits(Float.intBitsToFloat(i8) * Float.intBitsToFloat(i6));
                    i5 = Float.floatToRawIntBits(Float.intBitsToFloat(i5) + Float.intBitsToFloat(i8));
                    i6 = Float.floatToRawIntBits(((api.androidx.constraintlayout.motion.widget.TouchResponse) o0).mDragScale);
                    i5 = Float.floatToRawIntBits(Float.intBitsToFloat(i5) * Float.intBitsToFloat(i6));
                    i5 = Float.floatToRawIntBits(api.java.lang.Math.abs(Float.intBitsToFloat(i5)));
                    l5 = Double.doubleToRawLongBits((double) Float.intBitsToFloat(i5));
                    l14 = 4576918229304087675L;
                    i5 = bridge.Runtime.cmpg(Double.longBitsToDouble(l5), Double.longBitsToDouble(l14));
                    i6 = 0x3c23d70a;
                    if (i5 >= 0) { block = 15; continue; }
                case 14:
                    o5 = ((api.androidx.constraintlayout.motion.widget.TouchResponse) o0).mAnchorDpDt;
                    ((float[]) o5)[i4] = Float.intBitsToFloat(i6);
                    ((float[]) o5)[i10] = Float.intBitsToFloat(i6);
                case 15:
                    i5 = Float.floatToRawIntBits(((api.androidx.constraintlayout.motion.widget.TouchResponse) o0).mTouchDirectionX);
                    i5 = bridge.Runtime.cmpl(Float.intBitsToFloat(i5), Float.intBitsToFloat(i11));
                    if (i5 == 0) { block = 17; continue; }
                case 16:
                    o3 = ((api.androidx.constraintlayout.motion.widget.TouchResponse) o0).mAnchorDpDt;
                    i3 = Float.floatToRawIntBits(((float[]) o3)[i4]);
                    i12 = Float.floatToRawIntBits(Float.intBitsToFloat(i12) / Float.intBitsToFloat(i3));
                    block = 18; continue;
                case 17:
                    o5 = ((api.androidx.constraintlayout.motion.widget.TouchResponse) o0).mAnchorDpDt;
                    i5 = Float.floatToRawIntBits(((float[]) o5)[i10]);
                    i12 = Float.floatToRawIntBits(Float.intBitsToFloat(i3) / Float.intBitsToFloat(i5));
                case 18:
                    i13 = Float.floatToRawIntBits(Float.intBitsToFloat(i13) + Float.intBitsToFloat(i12));
                    i3 = Float.floatToRawIntBits(api.java.lang.Math.min(Float.intBitsToFloat(i13), Float.intBitsToFloat(i9)));
                    i3 = Float.floatToRawIntBits(api.java.lang.Math.max(Float.intBitsToFloat(i3), Float.intBitsToFloat(i11)));
                    i5 = ((api.androidx.constraintlayout.motion.widget.TouchResponse) o0).mOnTouchUp;
                    if (i5 != i7) { block = 20; continue; }
                case 19:
                    i3 = Float.floatToRawIntBits(api.java.lang.Math.max(Float.intBitsToFloat(i3), Float.intBitsToFloat(i6)));
                case 20:
                    i5 = ((api.androidx.constraintlayout.motion.widget.TouchResponse) o0).mOnTouchUp;
                    i6 = 7;
                    if (i5 != i6) { block = 22; continue; }
                case 21:
                    i5 = 0x3f7d70a4;
                    i3 = Float.floatToRawIntBits(api.java.lang.Math.min(Float.intBitsToFloat(i3), Float.intBitsToFloat(i5)));
                case 22:
                    o5 = ((api.androidx.constraintlayout.motion.widget.TouchResponse) o0).mMotionLayout;
                    i5 = Float.floatToRawIntBits(((api.androidx.constraintlayout.motion.widget.MotionLayout) o5).getProgress());
                    i6 = bridge.Runtime.cmpl(Float.intBitsToFloat(i3), Float.intBitsToFloat(i5));
                    if (i6 == 0) { block = 33; continue; }
                case 23:
                    i6 = bridge.Runtime.cmpl(Float.intBitsToFloat(i5), Float.intBitsToFloat(i11));
                    if (i6 == 0) { block = 25; continue; }
                case 24:
                    i5 = bridge.Runtime.cmpl(Float.intBitsToFloat(i5), Float.intBitsToFloat(i9));
                    if (i5 != 0) { block = 29; continue; }
                case 25:
                    o5 = ((api.androidx.constraintlayout.motion.widget.TouchResponse) o0).mMotionLayout;
                    if (i6 != 0) { block = 27; continue; }
                case 26:
                    i6 = i10;
                    block = 28; continue;
                case 27:
                    i6 = i4;
                case 28:
                    ((api.androidx.constraintlayout.motion.widget.MotionLayout) o5).endTrigger(i6);
                case 29:
                    o5 = ((api.androidx.constraintlayout.motion.widget.TouchResponse) o0).mMotionLayout;
                    ((api.androidx.constraintlayout.motion.widget.MotionLayout) o5).setProgress(Float.intBitsToFloat(i3));
                    i3 = 1000;
                    ((api.androidx.constraintlayout.motion.widget.MotionLayout$MotionTracker) o1).computeCurrentVelocity(i3);
                    i3 = Float.floatToRawIntBits(((api.androidx.constraintlayout.motion.widget.MotionLayout$MotionTracker) arg2).getXVelocity());
                    i1 = Float.floatToRawIntBits(((api.androidx.constraintlayout.motion.widget.MotionLayout$MotionTracker) arg2).getYVelocity());
                    i5 = Float.floatToRawIntBits(((api.androidx.constraintlayout.motion.widget.TouchResponse) o0).mTouchDirectionX);
                    i5 = bridge.Runtime.cmpl(Float.intBitsToFloat(i5), Float.intBitsToFloat(i11));
                    if (i5 == 0) { block = 31; continue; }
                case 30:
                    o1 = ((api.androidx.constraintlayout.motion.widget.TouchResponse) o0).mAnchorDpDt;
                    i1 = Float.floatToRawIntBits(((float[]) o1)[i4]);
                    i3 = Float.floatToRawIntBits(Float.intBitsToFloat(i3) / Float.intBitsToFloat(i1));
                    block = 32; continue;
                case 31:
                    o3 = ((api.androidx.constraintlayout.motion.widget.TouchResponse) o0).mAnchorDpDt;
                    i3 = Float.floatToRawIntBits(((float[]) o3)[i10]);
                    i3 = Float.floatToRawIntBits(Float.intBitsToFloat(i1) / Float.intBitsToFloat(i3));
                case 32:
                    o1 = ((api.androidx.constraintlayout.motion.widget.TouchResponse) o0).mMotionLayout;
                    ((api.androidx.constraintlayout.motion.widget.MotionLayout) o1).mLastVelocity = Float.intBitsToFloat(i3);
                    block = 34; continue;
                case 33:
                    o1 = ((api.androidx.constraintlayout.motion.widget.TouchResponse) o0).mMotionLayout;
                    ((api.androidx.constraintlayout.motion.widget.MotionLayout) o1).mLastVelocity = Float.intBitsToFloat(i11);
                case 34:
                    i1 = Float.floatToRawIntBits(((api.android.view.MotionEvent) arg1).getRawX());
                    ((api.androidx.constraintlayout.motion.widget.TouchResponse) o0).mLastTouchX = Float.intBitsToFloat(i1);
                    i1 = Float.floatToRawIntBits(((api.android.view.MotionEvent) arg1).getRawY());
                    ((api.androidx.constraintlayout.motion.widget.TouchResponse) o0).mLastTouchY = Float.intBitsToFloat(i1);
                    block = 65; continue;
                case 35:
                    ((api.androidx.constraintlayout.motion.widget.TouchResponse) o0).mDragStarted = i4;
                    i2 = 1000;
                    ((api.androidx.constraintlayout.motion.widget.MotionLayout$MotionTracker) o1).computeCurrentVelocity(i2);
                    i2 = Float.floatToRawIntBits(((api.androidx.constraintlayout.motion.widget.MotionLayout$MotionTracker) arg2).getXVelocity());
                    i1 = Float.floatToRawIntBits(((api.androidx.constraintlayout.motion.widget.MotionLayout$MotionTracker) arg2).getYVelocity());
                    o3 = ((api.androidx.constraintlayout.motion.widget.TouchResponse) o0).mMotionLayout;
                    i3 = Float.floatToRawIntBits(((api.androidx.constraintlayout.motion.widget.MotionLayout) o3).getProgress());
                    i13 = ((api.androidx.constraintlayout.motion.widget.TouchResponse) o0).mTouchAnchorId;
                    if (i13 == i8) { block = 37; continue; }
                case 36:
                    o12 = ((api.androidx.constraintlayout.motion.widget.TouchResponse) o0).mMotionLayout;
                    i15 = Float.floatToRawIntBits(((api.androidx.constraintlayout.motion.widget.TouchResponse) o0).mTouchAnchorX);
                    i5 = Float.floatToRawIntBits(((api.androidx.constraintlayout.motion.widget.TouchResponse) o0).mTouchAnchorY);
                    o6 = ((api.androidx.constraintlayout.motion.widget.TouchResponse) o0).mAnchorDpDt;
                    i14 = i3;
                    i16 = i5;
                    o17 = o6;
                    ((api.androidx.constraintlayout.motion.widget.MotionLayout) o12).getAnchorDpDt(i13, Float.intBitsToFloat(i14), Float.intBitsToFloat(i15), Float.intBitsToFloat(i16), o17);
                    block = 38; continue;
                case 37:
                    o5 = ((api.androidx.constraintlayout.motion.widget.TouchResponse) o0).mMotionLayout;
                    i5 = ((api.android.view.View) o5).getWidth();
                    o6 = ((api.androidx.constraintlayout.motion.widget.TouchResponse) o0).mMotionLayout;
                    i6 = ((api.android.view.View) o6).getHeight();
                    i5 = api.java.lang.Math.min(i5, i6);
                    i5 = Float.floatToRawIntBits((float) i5);
                    o6 = ((api.androidx.constraintlayout.motion.widget.TouchResponse) o0).mAnchorDpDt;
                    i8 = Float.floatToRawIntBits(((api.androidx.constraintlayout.motion.widget.TouchResponse) o0).mTouchDirectionY);
                    i8 = Float.floatToRawIntBits(Float.intBitsToFloat(i8) * Float.intBitsToFloat(i5));
                    ((float[]) o6)[i10] = Float.intBitsToFloat(i8);
                    i8 = Float.floatToRawIntBits(((api.androidx.constraintlayout.motion.widget.TouchResponse) o0).mTouchDirectionX);
                    i5 = Float.floatToRawIntBits(Float.intBitsToFloat(i5) * Float.intBitsToFloat(i8));
                    ((float[]) o6)[i4] = Float.intBitsToFloat(i5);
                case 38:
                    i5 = Float.floatToRawIntBits(((api.androidx.constraintlayout.motion.widget.TouchResponse) o0).mTouchDirectionX);
                    o6 = ((api.androidx.constraintlayout.motion.widget.TouchResponse) o0).mAnchorDpDt;
                    i4 = Float.floatToRawIntBits(((float[]) o6)[i4]);
                    i6 = Float.floatToRawIntBits(((float[]) o6)[i10]);
                    i5 = bridge.Runtime.cmpl(Float.intBitsToFloat(i5), Float.intBitsToFloat(i11));
                    if (i5 == 0) { block = 40; continue; }
                case 39:
                    i2 = Float.floatToRawIntBits(Float.intBitsToFloat(i2) / Float.intBitsToFloat(i4));
                    block = 41; continue;
                case 40:
                    i2 = Float.floatToRawIntBits(Float.intBitsToFloat(i1) / Float.intBitsToFloat(i6));
                case 41:
                    i1 = api.java.lang.Float.isNaN(Float.intBitsToFloat(i2));
                    if (i1 != 0) { block = 43; continue; }
                case 42:
                    i1 = 0x40400000;
                    i1 = Float.floatToRawIntBits(Float.intBitsToFloat(i2) / Float.intBitsToFloat(i1));
                    i1 = Float.floatToRawIntBits(Float.intBitsToFloat(i1) + Float.intBitsToFloat(i3));
                    block = 44; continue;
                case 43:
                    i1 = i3;
                case 44:
                    i4 = bridge.Runtime.cmpl(Float.intBitsToFloat(i1), Float.intBitsToFloat(i11));
                    if (i4 == 0) { block = 61; continue; }
                case 45:
                    i4 = bridge.Runtime.cmpl(Float.intBitsToFloat(i1), Float.intBitsToFloat(i9));
                    if (i4 == 0) { block = 61; continue; }
                case 46:
                    i4 = ((api.androidx.constraintlayout.motion.widget.TouchResponse) o0).mOnTouchUp;
                    i5 = 3;
                    if (i4 == i5) { block = 61; continue; }
                case 47:
                    l5 = Double.doubleToRawLongBits((double) Float.intBitsToFloat(i1));
                    l12 = 4602678819172646912L;
                    i1 = bridge.Runtime.cmpg(Double.longBitsToDouble(l5), Double.longBitsToDouble(l12));
                    if (i1 >= 0) { block = 49; continue; }
                case 48:
                    i1 = i11;
                    block = 50; continue;
                case 49:
                    i1 = i9;
                case 50:
                    if (i4 != i7) { block = 54; continue; }
                case 51:
                    i1 = Float.floatToRawIntBits(Float.intBitsToFloat(i3) + Float.intBitsToFloat(i2));
                    i1 = bridge.Runtime.cmpg(Float.intBitsToFloat(i1), Float.intBitsToFloat(i11));
                    if (i1 >= 0) { block = 53; continue; }
                case 52:
                    i2 = Float.floatToRawIntBits(api.java.lang.Math.abs(Float.intBitsToFloat(i2)));
                case 53:
                    i1 = i9;
                case 54:
                    i4 = ((api.androidx.constraintlayout.motion.widget.TouchResponse) o0).mOnTouchUp;
                    i5 = 7;
                    if (i4 != i5) { block = 58; continue; }
                case 55:
                    i1 = Float.floatToRawIntBits(Float.intBitsToFloat(i3) + Float.intBitsToFloat(i2));
                    i1 = bridge.Runtime.cmpl(Float.intBitsToFloat(i1), Float.intBitsToFloat(i9));
                    if (i1 <= 0) { block = 57; continue; }
                case 56:
                    i1 = Float.floatToRawIntBits(api.java.lang.Math.abs(Float.intBitsToFloat(i2)));
                    i2 = Float.floatToRawIntBits(-Float.intBitsToFloat(i1));
                case 57:
                    i1 = i11;
                case 58:
                    o4 = ((api.androidx.constraintlayout.motion.widget.TouchResponse) o0).mMotionLayout;
                    i5 = ((api.androidx.constraintlayout.motion.widget.TouchResponse) o0).mOnTouchUp;
                    ((api.androidx.constraintlayout.motion.widget.MotionLayout) o4).touchAnimateTo(i5, Float.intBitsToFloat(i1), Float.intBitsToFloat(i2));
                    i1 = bridge.Runtime.cmpl(Float.intBitsToFloat(i11), Float.intBitsToFloat(i3));
                    if (i1 >= 0) { block = 60; continue; }
                case 59:
                    i1 = bridge.Runtime.cmpg(Float.intBitsToFloat(i9), Float.intBitsToFloat(i3));
                    if (i1 > 0) { block = 65; continue; }
                case 60:
                    o1 = ((api.androidx.constraintlayout.motion.widget.TouchResponse) o0).mMotionLayout;
                    o2 = api.androidx.constraintlayout.motion.widget.MotionLayout$TransitionState.FINISHED;
                    ((api.androidx.constraintlayout.motion.widget.MotionLayout) o1).setState(o2);
                    block = 65; continue;
                case 61:
                    i2 = bridge.Runtime.cmpl(Float.intBitsToFloat(i11), Float.intBitsToFloat(i1));
                    if (i2 >= 0) { block = 63; continue; }
                case 62:
                    i1 = bridge.Runtime.cmpg(Float.intBitsToFloat(i9), Float.intBitsToFloat(i1));
                    if (i1 > 0) { block = 65; continue; }
                case 63:
                    o1 = ((api.androidx.constraintlayout.motion.widget.TouchResponse) o0).mMotionLayout;
                    o2 = api.androidx.constraintlayout.motion.widget.MotionLayout$TransitionState.FINISHED;
                    ((api.androidx.constraintlayout.motion.widget.MotionLayout) o1).setState(o2);
                    block = 65; continue;
                case 64:
                    i1 = Float.floatToRawIntBits(((api.android.view.MotionEvent) arg1).getRawX());
                    ((api.androidx.constraintlayout.motion.widget.TouchResponse) o0).mLastTouchX = Float.intBitsToFloat(i1);
                    i1 = Float.floatToRawIntBits(((api.android.view.MotionEvent) arg1).getRawY());
                    ((api.androidx.constraintlayout.motion.widget.TouchResponse) o0).mLastTouchY = Float.intBitsToFloat(i1);
                    ((api.androidx.constraintlayout.motion.widget.TouchResponse) o0).mDragStarted = i4;
                case 65:
                    return;
            }
        }
    }

    /** processTouchRotateEvent(Landroid/view/MotionEvent;Landroidx/constraintlayout/motion/widget/MotionLayout$MotionTracker;ILandroidx/constraintlayout/motion/widget/MotionScene;)V */
    public static void processTouchRotateEvent(Object self, Object arg1, Object arg2, int arg3, Object arg4) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null, o11 = null, o12 = null, o13 = null, o14 = null, o16 = null, o21 = null;
        int i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0, i8 = 0, i9 = 0, i10 = 0, i11 = 0, i12 = 0, i13 = 0, i15 = 0, i17 = 0, i18 = 0, i19 = 0, i20 = 0, i22 = 0, iA4 = 0;
        long l1 = 0L, l3 = 0L, l4 = 0L, l5 = 0L, l6 = 0L, l8 = 0L, l10 = 0L, l11 = 0L, l13 = 0L, l16 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = self;
                    o1 = arg2;
                    o2 = arg1;
                    ((api.androidx.constraintlayout.motion.widget.MotionLayout$MotionTracker) o1).addMovement(o2);
                    i3 = ((api.android.view.MotionEvent) arg1).getAction();
                    i4 = 0;
                    o4 = null;
                    if (i3 == 0) { block = 62; continue; }
                case 1:
                    i5 = 0x43b40000;
                    i6 = -1;
                    i9 = 0x40000000;
                    i10 = 1;
                    if (i3 == i10) { block = 30; continue; }
                case 2:
                    i11 = 2;
                    if (i3 == i11) { block = 4; continue; }
                case 3:
                    block = 63; continue;
                case 4:
                    ((api.android.view.MotionEvent) arg1).getRawY();
                    ((api.android.view.MotionEvent) arg1).getRawX();
                    o3 = ((api.androidx.constraintlayout.motion.widget.TouchResponse) o0).mMotionLayout;
                    i3 = ((api.android.view.View) o3).getWidth();
                    i3 = Float.floatToRawIntBits((float) i3);
                    i3 = Float.floatToRawIntBits(Float.intBitsToFloat(i3) / Float.intBitsToFloat(i9));
                    o11 = ((api.androidx.constraintlayout.motion.widget.TouchResponse) o0).mMotionLayout;
                    i11 = ((api.android.view.View) o11).getHeight();
                    i11 = Float.floatToRawIntBits((float) i11);
                    i11 = Float.floatToRawIntBits(Float.intBitsToFloat(i11) / Float.intBitsToFloat(i9));
                    i12 = ((api.androidx.constraintlayout.motion.widget.TouchResponse) o0).mRotationCenterId;
                    if (i12 == i6) { block = 6; continue; }
                case 5:
                    o3 = ((api.androidx.constraintlayout.motion.widget.TouchResponse) o0).mMotionLayout;
                    o3 = ((api.android.view.View) o3).findViewById(i12);
                    o11 = ((api.androidx.constraintlayout.motion.widget.TouchResponse) o0).mMotionLayout;
                    o12 = ((api.androidx.constraintlayout.motion.widget.TouchResponse) o0).mTempLoc;
                    ((api.android.view.View) o11).getLocationOnScreen(o12);
                    o11 = ((api.androidx.constraintlayout.motion.widget.TouchResponse) o0).mTempLoc;
                    i11 = ((int[]) o11)[i4];
                    i11 = Float.floatToRawIntBits((float) i11);
                    i12 = ((api.android.view.View) o3).getLeft();
                    i13 = ((api.android.view.View) o3).getRight();
                    i12 = i12 + i13;
                    i12 = Float.floatToRawIntBits((float) i12);
                    i12 = Float.floatToRawIntBits(Float.intBitsToFloat(i12) / Float.intBitsToFloat(i9));
                    i11 = Float.floatToRawIntBits(Float.intBitsToFloat(i11) + Float.intBitsToFloat(i12));
                    o12 = ((api.androidx.constraintlayout.motion.widget.TouchResponse) o0).mTempLoc;
                    i12 = ((int[]) o12)[i10];
                    i12 = Float.floatToRawIntBits((float) i12);
                    i13 = ((api.android.view.View) o3).getTop();
                    i3 = ((api.android.view.View) o3).getBottom();
                    i13 = i13 + i3;
                    i3 = Float.floatToRawIntBits((float) i13);
                    i3 = Float.floatToRawIntBits(Float.intBitsToFloat(i3) / Float.intBitsToFloat(i9));
                    i3 = Float.floatToRawIntBits(Float.intBitsToFloat(i3) + Float.intBitsToFloat(i12));
                    i22 = i11;
                    i11 = i3;
                    i3 = i22;
                    block = 10; continue;
                case 6:
                    i12 = ((api.androidx.constraintlayout.motion.widget.TouchResponse) o0).mTouchAnchorId;
                    if (i12 == i6) { block = 10; continue; }
                case 7:
                    o13 = ((api.androidx.constraintlayout.motion.widget.TouchResponse) o0).mMotionLayout;
                    o12 = ((api.androidx.constraintlayout.motion.widget.MotionLayout) o13).getMotionController(i12);
                    o13 = ((api.androidx.constraintlayout.motion.widget.TouchResponse) o0).mMotionLayout;
                    i12 = ((api.androidx.constraintlayout.motion.widget.MotionController) o12).getAnimateRelativeTo();
                    o12 = ((api.android.view.View) o13).findViewById(i12);
                    if (o12 != null) { block = 9; continue; }
                case 8:
                    o9 = "TouchResponse";
                    o12 = "could not find view to animate to";
                    api.io.sentry.android.core.SentryLogcatAdapter.d(o9, o12);
                    block = 10; continue;
                case 9:
                    o3 = ((api.androidx.constraintlayout.motion.widget.TouchResponse) o0).mMotionLayout;
                    o11 = ((api.androidx.constraintlayout.motion.widget.TouchResponse) o0).mTempLoc;
                    ((api.android.view.View) o3).getLocationOnScreen(o11);
                    o3 = ((api.androidx.constraintlayout.motion.widget.TouchResponse) o0).mTempLoc;
                    i3 = ((int[]) o3)[i4];
                    i3 = Float.floatToRawIntBits((float) i3);
                    i11 = ((api.android.view.View) o12).getLeft();
                    i13 = ((api.android.view.View) o12).getRight();
                    i11 = i11 + i13;
                    i11 = Float.floatToRawIntBits((float) i11);
                    i11 = Float.floatToRawIntBits(Float.intBitsToFloat(i11) / Float.intBitsToFloat(i9));
                    i3 = Float.floatToRawIntBits(Float.intBitsToFloat(i3) + Float.intBitsToFloat(i11));
                    o11 = ((api.androidx.constraintlayout.motion.widget.TouchResponse) o0).mTempLoc;
                    i11 = ((int[]) o11)[i10];
                    i11 = Float.floatToRawIntBits((float) i11);
                    i13 = ((api.android.view.View) o12).getTop();
                    i12 = ((api.android.view.View) o12).getBottom();
                    i13 = i13 + i12;
                    i12 = Float.floatToRawIntBits((float) i13);
                    i12 = Float.floatToRawIntBits(Float.intBitsToFloat(i12) / Float.intBitsToFloat(i9));
                    i11 = Float.floatToRawIntBits(Float.intBitsToFloat(i11) + Float.intBitsToFloat(i12));
                case 10:
                    i9 = Float.floatToRawIntBits(((api.android.view.MotionEvent) arg1).getRawX());
                    i9 = Float.floatToRawIntBits(Float.intBitsToFloat(i9) - Float.intBitsToFloat(i3));
                    i12 = Float.floatToRawIntBits(((api.android.view.MotionEvent) arg1).getRawY());
                    i12 = Float.floatToRawIntBits(Float.intBitsToFloat(i12) - Float.intBitsToFloat(i11));
                    i13 = Float.floatToRawIntBits(((api.android.view.MotionEvent) arg1).getRawY());
                    i13 = Float.floatToRawIntBits(Float.intBitsToFloat(i13) - Float.intBitsToFloat(i11));
                    l13 = Double.doubleToRawLongBits((double) Float.intBitsToFloat(i13));
                    i15 = Float.floatToRawIntBits(((api.android.view.MotionEvent) arg1).getRawX());
                    i15 = Float.floatToRawIntBits(Float.intBitsToFloat(i15) - Float.intBitsToFloat(i3));
                    iA4 = i9;
                    l8 = Double.doubleToRawLongBits((double) Float.intBitsToFloat(i15));
                    l8 = Double.doubleToRawLongBits(api.java.lang.Math.atan2(Double.longBitsToDouble(l13), Double.longBitsToDouble(l8)));
                    i13 = Float.floatToRawIntBits(((api.androidx.constraintlayout.motion.widget.TouchResponse) o0).mLastTouchY);
                    i13 = Float.floatToRawIntBits(Float.intBitsToFloat(i13) - Float.intBitsToFloat(i11));
                    l13 = Double.doubleToRawLongBits((double) Float.intBitsToFloat(i13));
                    i11 = Float.floatToRawIntBits(((api.androidx.constraintlayout.motion.widget.TouchResponse) o0).mLastTouchX);
                    i11 = Float.floatToRawIntBits(Float.intBitsToFloat(i11) - Float.intBitsToFloat(i3));
                    l6 = Double.doubleToRawLongBits((double) Float.intBitsToFloat(i11));
                    l6 = Double.doubleToRawLongBits(api.java.lang.Math.atan2(Double.longBitsToDouble(l13), Double.longBitsToDouble(l6)));
                    l6 = Double.doubleToRawLongBits(Double.longBitsToDouble(l8) - Double.longBitsToDouble(l6));
                    l13 = 4640537203540230144L;
                    l6 = Double.doubleToRawLongBits(Double.longBitsToDouble(l6) * Double.longBitsToDouble(l13));
                    l13 = 4614256656552045848L;
                    l6 = Double.doubleToRawLongBits(Double.longBitsToDouble(l6) / Double.longBitsToDouble(l13));
                    i6 = Float.floatToRawIntBits((float) Double.longBitsToDouble(l6));
                    i7 = 0x43a50000;
                    i7 = bridge.Runtime.cmpl(Float.intBitsToFloat(i6), Float.intBitsToFloat(i7));
                    if (i7 <= 0) { block = 12; continue; }
                case 11:
                    i6 = Float.floatToRawIntBits(Float.intBitsToFloat(i6) - Float.intBitsToFloat(i5));
                    block = 14; continue;
                case 12:
                    i7 = -1012596736;
                    i7 = bridge.Runtime.cmpg(Float.intBitsToFloat(i6), Float.intBitsToFloat(i7));
                    if (i7 >= 0) { block = 14; continue; }
                case 13:
                    i6 = Float.floatToRawIntBits(Float.intBitsToFloat(i6) + Float.intBitsToFloat(i5));
                case 14:
                    i7 = Float.floatToRawIntBits(api.java.lang.Math.abs(Float.intBitsToFloat(i6)));
                    l13 = Double.doubleToRawLongBits((double) Float.intBitsToFloat(i7));
                    l16 = 4576918229304087675L;
                    i7 = bridge.Runtime.cmpl(Double.longBitsToDouble(l13), Double.longBitsToDouble(l16));
                    if (i7 > 0) { block = 16; continue; }
                case 15:
                    i7 = ((api.androidx.constraintlayout.motion.widget.TouchResponse) o0).mDragStarted;
                    if (i7 == 0) { block = 63; continue; }
                case 16:
                    o7 = ((api.androidx.constraintlayout.motion.widget.TouchResponse) o0).mMotionLayout;
                    i7 = Float.floatToRawIntBits(((api.androidx.constraintlayout.motion.widget.MotionLayout) o7).getProgress());
                    i11 = ((api.androidx.constraintlayout.motion.widget.TouchResponse) o0).mDragStarted;
                    if (i11 != 0) { block = 18; continue; }
                case 17:
                    ((api.androidx.constraintlayout.motion.widget.TouchResponse) o0).mDragStarted = i10;
                    o11 = ((api.androidx.constraintlayout.motion.widget.TouchResponse) o0).mMotionLayout;
                    ((api.androidx.constraintlayout.motion.widget.MotionLayout) o11).setProgress(Float.intBitsToFloat(i7));
                case 18:
                    i11 = ((api.androidx.constraintlayout.motion.widget.TouchResponse) o0).mTouchAnchorId;
                    i3 = -1;
                    if (i11 == i3) { block = 20; continue; }
                case 19:
                    o3 = ((api.androidx.constraintlayout.motion.widget.TouchResponse) o0).mMotionLayout;
                    i5 = Float.floatToRawIntBits(((api.androidx.constraintlayout.motion.widget.TouchResponse) o0).mTouchAnchorX);
                    i13 = Float.floatToRawIntBits(((api.androidx.constraintlayout.motion.widget.TouchResponse) o0).mTouchAnchorY);
                    o14 = ((api.androidx.constraintlayout.motion.widget.TouchResponse) o0).mAnchorDpDt;
                    o16 = o3;
                    i17 = i11;
                    i18 = i7;
                    i19 = i5;
                    i20 = i13;
                    o21 = o14;
                    ((api.androidx.constraintlayout.motion.widget.MotionLayout) o16).getAnchorDpDt(i17, Float.intBitsToFloat(i18), Float.intBitsToFloat(i19), Float.intBitsToFloat(i20), o21);
                    o3 = ((api.androidx.constraintlayout.motion.widget.TouchResponse) o0).mAnchorDpDt;
                    i5 = Float.floatToRawIntBits(((float[]) o3)[i10]);
                    l13 = Double.doubleToRawLongBits((double) Float.intBitsToFloat(i5));
                    l13 = Double.doubleToRawLongBits(api.java.lang.Math.toDegrees(Double.longBitsToDouble(l13)));
                    i5 = Float.floatToRawIntBits((float) Double.longBitsToDouble(l13));
                    ((float[]) o3)[i10] = Float.intBitsToFloat(i5);
                    block = 21; continue;
                case 20:
                    o3 = ((api.androidx.constraintlayout.motion.widget.TouchResponse) o0).mAnchorDpDt;
                    ((float[]) o3)[i10] = Float.intBitsToFloat(i5);
                case 21:
                    i3 = Float.floatToRawIntBits(((api.androidx.constraintlayout.motion.widget.TouchResponse) o0).mDragScale);
                    i6 = Float.floatToRawIntBits(Float.intBitsToFloat(i6) * Float.intBitsToFloat(i3));
                    o3 = ((api.androidx.constraintlayout.motion.widget.TouchResponse) o0).mAnchorDpDt;
                    i3 = Float.floatToRawIntBits(((float[]) o3)[i10]);
                    i6 = Float.floatToRawIntBits(Float.intBitsToFloat(i6) / Float.intBitsToFloat(i3));
                    i7 = Float.floatToRawIntBits(Float.intBitsToFloat(i7) + Float.intBitsToFloat(i6));
                    i3 = 0x3f800000;
                    i5 = Float.floatToRawIntBits(api.java.lang.Math.min(Float.intBitsToFloat(i7), Float.intBitsToFloat(i3)));
                    i6 = 0;
                    o6 = null;
                    i5 = Float.floatToRawIntBits(api.java.lang.Math.max(Float.intBitsToFloat(i5), Float.intBitsToFloat(i6)));
                    o7 = ((api.androidx.constraintlayout.motion.widget.TouchResponse) o0).mMotionLayout;
                    i7 = Float.floatToRawIntBits(((api.androidx.constraintlayout.motion.widget.MotionLayout) o7).getProgress());
                    i11 = bridge.Runtime.cmpl(Float.intBitsToFloat(i5), Float.intBitsToFloat(i7));
                    if (i11 == 0) { block = 28; continue; }
                case 22:
                    i6 = bridge.Runtime.cmpl(Float.intBitsToFloat(i7), Float.intBitsToFloat(i6));
                    if (i6 == 0) { block = 24; continue; }
                case 23:
                    i3 = bridge.Runtime.cmpl(Float.intBitsToFloat(i7), Float.intBitsToFloat(i3));
                    if (i3 != 0) { block = 27; continue; }
                case 24:
                    o3 = ((api.androidx.constraintlayout.motion.widget.TouchResponse) o0).mMotionLayout;
                    if (i6 != 0) { block = 26; continue; }
                case 25:
                    i4 = i10;
                case 26:
                    ((api.androidx.constraintlayout.motion.widget.MotionLayout) o3).endTrigger(i4);
                case 27:
                    o3 = ((api.androidx.constraintlayout.motion.widget.TouchResponse) o0).mMotionLayout;
                    ((api.androidx.constraintlayout.motion.widget.MotionLayout) o3).setProgress(Float.intBitsToFloat(i5));
                    i3 = 1000;
                    ((api.androidx.constraintlayout.motion.widget.MotionLayout$MotionTracker) o1).computeCurrentVelocity(i3);
                    i3 = Float.floatToRawIntBits(((api.androidx.constraintlayout.motion.widget.MotionLayout$MotionTracker) arg2).getXVelocity());
                    i1 = Float.floatToRawIntBits(((api.androidx.constraintlayout.motion.widget.MotionLayout$MotionTracker) arg2).getYVelocity());
                    l4 = Double.doubleToRawLongBits((double) Float.intBitsToFloat(i1));
                    l6 = Double.doubleToRawLongBits((double) Float.intBitsToFloat(i3));
                    l10 = Double.doubleToRawLongBits(api.java.lang.Math.hypot(Double.longBitsToDouble(l4), Double.longBitsToDouble(l6)));
                    l3 = Double.doubleToRawLongBits(api.java.lang.Math.atan2(Double.longBitsToDouble(l4), Double.longBitsToDouble(l6)));
                    l3 = Double.doubleToRawLongBits(Double.longBitsToDouble(l3) - Double.longBitsToDouble(l8));
                    l3 = Double.doubleToRawLongBits(api.java.lang.Math.sin(Double.longBitsToDouble(l3)));
                    l10 = Double.doubleToRawLongBits(Double.longBitsToDouble(l10) * Double.longBitsToDouble(l3));
                    i9 = iA4;
                    l3 = Double.doubleToRawLongBits((double) Float.intBitsToFloat(i9));
                    l5 = Double.doubleToRawLongBits((double) Float.intBitsToFloat(i12));
                    l3 = Double.doubleToRawLongBits(api.java.lang.Math.hypot(Double.longBitsToDouble(l3), Double.longBitsToDouble(l5)));
                    l10 = Double.doubleToRawLongBits(Double.longBitsToDouble(l10) / Double.longBitsToDouble(l3));
                    i1 = Float.floatToRawIntBits((float) Double.longBitsToDouble(l10));
                    o3 = ((api.androidx.constraintlayout.motion.widget.TouchResponse) o0).mMotionLayout;
                    l4 = Double.doubleToRawLongBits((double) Float.intBitsToFloat(i1));
                    l4 = Double.doubleToRawLongBits(api.java.lang.Math.toDegrees(Double.longBitsToDouble(l4)));
                    i1 = Float.floatToRawIntBits((float) Double.longBitsToDouble(l4));
                    ((api.androidx.constraintlayout.motion.widget.MotionLayout) o3).mLastVelocity = Float.intBitsToFloat(i1);
                    block = 29; continue;
                case 28:
                    o1 = ((api.androidx.constraintlayout.motion.widget.TouchResponse) o0).mMotionLayout;
                    i3 = 0;
                    o3 = null;
                    ((api.androidx.constraintlayout.motion.widget.MotionLayout) o1).mLastVelocity = Float.intBitsToFloat(i3);
                case 29:
                    i1 = Float.floatToRawIntBits(((api.android.view.MotionEvent) arg1).getRawX());
                    ((api.androidx.constraintlayout.motion.widget.TouchResponse) o0).mLastTouchX = Float.intBitsToFloat(i1);
                    i1 = Float.floatToRawIntBits(((api.android.view.MotionEvent) arg1).getRawY());
                    ((api.androidx.constraintlayout.motion.widget.TouchResponse) o0).mLastTouchY = Float.intBitsToFloat(i1);
                    block = 63; continue;
                case 30:
                    ((api.androidx.constraintlayout.motion.widget.TouchResponse) o0).mDragStarted = i4;
                    i6 = 16;
                    ((api.androidx.constraintlayout.motion.widget.MotionLayout$MotionTracker) o1).computeCurrentVelocity(i6);
                    i6 = Float.floatToRawIntBits(((api.androidx.constraintlayout.motion.widget.MotionLayout$MotionTracker) arg2).getXVelocity());
                    i1 = Float.floatToRawIntBits(((api.androidx.constraintlayout.motion.widget.MotionLayout$MotionTracker) arg2).getYVelocity());
                    o7 = ((api.androidx.constraintlayout.motion.widget.TouchResponse) o0).mMotionLayout;
                    i7 = Float.floatToRawIntBits(((api.androidx.constraintlayout.motion.widget.MotionLayout) o7).getProgress());
                    o8 = ((api.androidx.constraintlayout.motion.widget.TouchResponse) o0).mMotionLayout;
                    i8 = ((api.android.view.View) o8).getWidth();
                    i8 = Float.floatToRawIntBits((float) i8);
                    i8 = Float.floatToRawIntBits(Float.intBitsToFloat(i8) / Float.intBitsToFloat(i9));
                    o11 = ((api.androidx.constraintlayout.motion.widget.TouchResponse) o0).mMotionLayout;
                    i11 = ((api.android.view.View) o11).getHeight();
                    i11 = Float.floatToRawIntBits((float) i11);
                    i11 = Float.floatToRawIntBits(Float.intBitsToFloat(i11) / Float.intBitsToFloat(i9));
                    i12 = ((api.androidx.constraintlayout.motion.widget.TouchResponse) o0).mRotationCenterId;
                    i3 = -1;
                    if (i12 == i3) { block = 33; continue; }
                case 31:
                    o8 = ((api.androidx.constraintlayout.motion.widget.TouchResponse) o0).mMotionLayout;
                    o8 = ((api.android.view.View) o8).findViewById(i12);
                    o11 = ((api.androidx.constraintlayout.motion.widget.TouchResponse) o0).mMotionLayout;
                    o12 = ((api.androidx.constraintlayout.motion.widget.TouchResponse) o0).mTempLoc;
                    ((api.android.view.View) o11).getLocationOnScreen(o12);
                    o11 = ((api.androidx.constraintlayout.motion.widget.TouchResponse) o0).mTempLoc;
                    i4 = ((int[]) o11)[i4];
                    i4 = Float.floatToRawIntBits((float) i4);
                    i11 = ((api.android.view.View) o8).getLeft();
                    i12 = ((api.android.view.View) o8).getRight();
                    i11 = i11 + i12;
                    i11 = Float.floatToRawIntBits((float) i11);
                    i11 = Float.floatToRawIntBits(Float.intBitsToFloat(i11) / Float.intBitsToFloat(i9));
                    i4 = Float.floatToRawIntBits(Float.intBitsToFloat(i4) + Float.intBitsToFloat(i11));
                    o11 = ((api.androidx.constraintlayout.motion.widget.TouchResponse) o0).mTempLoc;
                    i11 = ((int[]) o11)[i10];
                    i11 = Float.floatToRawIntBits((float) i11);
                    i12 = ((api.android.view.View) o8).getTop();
                    i8 = ((api.android.view.View) o8).getBottom();
                case 32:
                    i12 = i12 + i8;
                    i8 = Float.floatToRawIntBits((float) i12);
                    i8 = Float.floatToRawIntBits(Float.intBitsToFloat(i8) / Float.intBitsToFloat(i9));
                    i11 = Float.floatToRawIntBits(Float.intBitsToFloat(i11) + Float.intBitsToFloat(i8));
                    i8 = i4;
                    block = 35; continue;
                case 33:
                    i12 = ((api.androidx.constraintlayout.motion.widget.TouchResponse) o0).mTouchAnchorId;
                    i3 = -1;
                    if (i12 == i3) { block = 35; continue; }
                case 34:
                    o8 = ((api.androidx.constraintlayout.motion.widget.TouchResponse) o0).mMotionLayout;
                    o8 = ((api.androidx.constraintlayout.motion.widget.MotionLayout) o8).getMotionController(i12);
                    o11 = ((api.androidx.constraintlayout.motion.widget.TouchResponse) o0).mMotionLayout;
                    i8 = ((api.androidx.constraintlayout.motion.widget.MotionController) o8).getAnimateRelativeTo();
                    o8 = ((api.android.view.View) o11).findViewById(i8);
                    o11 = ((api.androidx.constraintlayout.motion.widget.TouchResponse) o0).mMotionLayout;
                    o12 = ((api.androidx.constraintlayout.motion.widget.TouchResponse) o0).mTempLoc;
                    ((api.android.view.View) o11).getLocationOnScreen(o12);
                    o11 = ((api.androidx.constraintlayout.motion.widget.TouchResponse) o0).mTempLoc;
                    i4 = ((int[]) o11)[i4];
                    i4 = Float.floatToRawIntBits((float) i4);
                    i11 = ((api.android.view.View) o8).getLeft();
                    i12 = ((api.android.view.View) o8).getRight();
                    i11 = i11 + i12;
                    i11 = Float.floatToRawIntBits((float) i11);
                    i11 = Float.floatToRawIntBits(Float.intBitsToFloat(i11) / Float.intBitsToFloat(i9));
                    i4 = Float.floatToRawIntBits(Float.intBitsToFloat(i4) + Float.intBitsToFloat(i11));
                    o11 = ((api.androidx.constraintlayout.motion.widget.TouchResponse) o0).mTempLoc;
                    i11 = ((int[]) o11)[i10];
                    i11 = Float.floatToRawIntBits((float) i11);
                    i12 = ((api.android.view.View) o8).getTop();
                    i8 = ((api.android.view.View) o8).getBottom();
                    block = 32; continue;
                case 35:
                    i4 = Float.floatToRawIntBits(((api.android.view.MotionEvent) arg1).getRawX());
                    i4 = Float.floatToRawIntBits(Float.intBitsToFloat(i4) - Float.intBitsToFloat(i8));
                    i2 = Float.floatToRawIntBits(((api.android.view.MotionEvent) arg1).getRawY());
                    i2 = Float.floatToRawIntBits(Float.intBitsToFloat(i2) - Float.intBitsToFloat(i11));
                    l8 = Double.doubleToRawLongBits((double) Float.intBitsToFloat(i2));
                    l11 = Double.doubleToRawLongBits((double) Float.intBitsToFloat(i4));
                    l8 = Double.doubleToRawLongBits(api.java.lang.Math.atan2(Double.longBitsToDouble(l8), Double.longBitsToDouble(l11)));
                    l8 = Double.doubleToRawLongBits(api.java.lang.Math.toDegrees(Double.longBitsToDouble(l8)));
                    i11 = ((api.androidx.constraintlayout.motion.widget.TouchResponse) o0).mTouchAnchorId;
                    i3 = -1;
                    if (i11 == i3) { block = 37; continue; }
                case 36:
                    o3 = ((api.androidx.constraintlayout.motion.widget.TouchResponse) o0).mMotionLayout;
                    i5 = Float.floatToRawIntBits(((api.androidx.constraintlayout.motion.widget.TouchResponse) o0).mTouchAnchorX);
                    i12 = Float.floatToRawIntBits(((api.androidx.constraintlayout.motion.widget.TouchResponse) o0).mTouchAnchorY);
                    o13 = ((api.androidx.constraintlayout.motion.widget.TouchResponse) o0).mAnchorDpDt;
                    o16 = o3;
                    i17 = i11;
                    i18 = i7;
                    i19 = i5;
                    i20 = i12;
                    o21 = o13;
                    ((api.androidx.constraintlayout.motion.widget.MotionLayout) o16).getAnchorDpDt(i17, Float.intBitsToFloat(i18), Float.intBitsToFloat(i19), Float.intBitsToFloat(i20), o21);
                    o3 = ((api.androidx.constraintlayout.motion.widget.TouchResponse) o0).mAnchorDpDt;
                    i5 = Float.floatToRawIntBits(((float[]) o3)[i10]);
                    l11 = Double.doubleToRawLongBits((double) Float.intBitsToFloat(i5));
                    l11 = Double.doubleToRawLongBits(api.java.lang.Math.toDegrees(Double.longBitsToDouble(l11)));
                    i5 = Float.floatToRawIntBits((float) Double.longBitsToDouble(l11));
                    ((float[]) o3)[i10] = Float.intBitsToFloat(i5);
                    block = 38; continue;
                case 37:
                    o3 = ((api.androidx.constraintlayout.motion.widget.TouchResponse) o0).mAnchorDpDt;
                    ((float[]) o3)[i10] = Float.intBitsToFloat(i5);
                case 38:
                    i1 = Float.floatToRawIntBits(Float.intBitsToFloat(i1) + Float.intBitsToFloat(i2));
                    l1 = Double.doubleToRawLongBits((double) Float.intBitsToFloat(i1));
                    i6 = Float.floatToRawIntBits(Float.intBitsToFloat(i6) + Float.intBitsToFloat(i4));
                    l3 = Double.doubleToRawLongBits((double) Float.intBitsToFloat(i6));
                    l1 = Double.doubleToRawLongBits(api.java.lang.Math.atan2(Double.longBitsToDouble(l1), Double.longBitsToDouble(l3)));
                    l1 = Double.doubleToRawLongBits(api.java.lang.Math.toDegrees(Double.longBitsToDouble(l1)));
                    l1 = Double.doubleToRawLongBits(Double.longBitsToDouble(l1) - Double.longBitsToDouble(l8));
                    i1 = Float.floatToRawIntBits((float) Double.longBitsToDouble(l1));
                    i2 = 0x427a0000;
                    i1 = Float.floatToRawIntBits(Float.intBitsToFloat(i1) * Float.intBitsToFloat(i2));
                    i2 = api.java.lang.Float.isNaN(Float.intBitsToFloat(i1));
                    i3 = 0x40400000;
                    if (i2 != 0) { block = 41; continue; }
                case 39:
                    i2 = Float.floatToRawIntBits(Float.intBitsToFloat(i1) * Float.intBitsToFloat(i3));
                    i4 = Float.floatToRawIntBits(((api.androidx.constraintlayout.motion.widget.TouchResponse) o0).mDragScale);
                    i2 = Float.floatToRawIntBits(Float.intBitsToFloat(i2) * Float.intBitsToFloat(i4));
                    o4 = ((api.androidx.constraintlayout.motion.widget.TouchResponse) o0).mAnchorDpDt;
                    i4 = Float.floatToRawIntBits(((float[]) o4)[i10]);
                    i2 = Float.floatToRawIntBits(Float.intBitsToFloat(i2) / Float.intBitsToFloat(i4));
                    i2 = Float.floatToRawIntBits(Float.intBitsToFloat(i2) + Float.intBitsToFloat(i7));
                case 40:
                    i4 = 0;
                    o4 = null;
                    block = 42; continue;
                case 41:
                    i2 = i7;
                    block = 40; continue;
                case 42:
                    i5 = bridge.Runtime.cmpl(Float.intBitsToFloat(i2), Float.intBitsToFloat(i4));
                    if (i5 == 0) { block = 59; continue; }
                case 43:
                    i4 = 0x3f800000;
                    i5 = bridge.Runtime.cmpl(Float.intBitsToFloat(i2), Float.intBitsToFloat(i4));
                    if (i5 == 0) { block = 59; continue; }
                case 44:
                    i4 = ((api.androidx.constraintlayout.motion.widget.TouchResponse) o0).mOnTouchUp;
                    i5 = 3;
                    if (i4 == i5) { block = 59; continue; }
                case 45:
                    i5 = Float.floatToRawIntBits(((api.androidx.constraintlayout.motion.widget.TouchResponse) o0).mDragScale);
                    i1 = Float.floatToRawIntBits(Float.intBitsToFloat(i1) * Float.intBitsToFloat(i5));
                    o5 = ((api.androidx.constraintlayout.motion.widget.TouchResponse) o0).mAnchorDpDt;
                    i5 = Float.floatToRawIntBits(((float[]) o5)[i10]);
                    i1 = Float.floatToRawIntBits(Float.intBitsToFloat(i1) / Float.intBitsToFloat(i5));
                    l5 = Double.doubleToRawLongBits((double) Float.intBitsToFloat(i2));
                    l8 = 4602678819172646912L;
                    i2 = bridge.Runtime.cmpg(Double.longBitsToDouble(l5), Double.longBitsToDouble(l8));
                    if (i2 >= 0) { block = 47; continue; }
                case 46:
                    i2 = 0;
                    o2 = null;
                    block = 48; continue;
                case 47:
                    i2 = 0x3f800000;
                case 48:
                    i5 = 6;
                    if (i4 != i5) { block = 52; continue; }
                case 49:
                    i2 = Float.floatToRawIntBits(Float.intBitsToFloat(i7) + Float.intBitsToFloat(i1));
                    i4 = 0;
                    o4 = null;
                    i2 = bridge.Runtime.cmpg(Float.intBitsToFloat(i2), Float.intBitsToFloat(i4));
                    if (i2 >= 0) { block = 51; continue; }
                case 50:
                    i1 = Float.floatToRawIntBits(api.java.lang.Math.abs(Float.intBitsToFloat(i1)));
                case 51:
                    i2 = 0x3f800000;
                case 52:
                    i4 = ((api.androidx.constraintlayout.motion.widget.TouchResponse) o0).mOnTouchUp;
                    i5 = 7;
                    if (i4 != i5) { block = 56; continue; }
                case 53:
                    i2 = Float.floatToRawIntBits(Float.intBitsToFloat(i7) + Float.intBitsToFloat(i1));
                    i4 = 0x3f800000;
                    i2 = bridge.Runtime.cmpl(Float.intBitsToFloat(i2), Float.intBitsToFloat(i4));
                    if (i2 <= 0) { block = 55; continue; }
                case 54:
                    i1 = Float.floatToRawIntBits(api.java.lang.Math.abs(Float.intBitsToFloat(i1)));
                    i1 = Float.floatToRawIntBits(-Float.intBitsToFloat(i1));
                case 55:
                    i2 = 0;
                    o2 = null;
                case 56:
                    o4 = ((api.androidx.constraintlayout.motion.widget.TouchResponse) o0).mMotionLayout;
                    i5 = ((api.androidx.constraintlayout.motion.widget.TouchResponse) o0).mOnTouchUp;
                    i1 = Float.floatToRawIntBits(Float.intBitsToFloat(i1) * Float.intBitsToFloat(i3));
                    ((api.androidx.constraintlayout.motion.widget.MotionLayout) o4).touchAnimateTo(i5, Float.intBitsToFloat(i2), Float.intBitsToFloat(i1));
                    i1 = 0;
                    o1 = null;
                    i1 = bridge.Runtime.cmpl(Float.intBitsToFloat(i1), Float.intBitsToFloat(i7));
                    if (i1 >= 0) { block = 58; continue; }
                case 57:
                    i1 = 0x3f800000;
                    i1 = bridge.Runtime.cmpg(Float.intBitsToFloat(i1), Float.intBitsToFloat(i7));
                    if (i1 > 0) { block = 63; continue; }
                case 58:
                    o1 = ((api.androidx.constraintlayout.motion.widget.TouchResponse) o0).mMotionLayout;
                    o2 = api.androidx.constraintlayout.motion.widget.MotionLayout$TransitionState.FINISHED;
                    ((api.androidx.constraintlayout.motion.widget.MotionLayout) o1).setState(o2);
                    block = 63; continue;
                case 59:
                    i1 = 0;
                    o1 = null;
                    i1 = bridge.Runtime.cmpl(Float.intBitsToFloat(i1), Float.intBitsToFloat(i2));
                    if (i1 >= 0) { block = 61; continue; }
                case 60:
                    i1 = 0x3f800000;
                    i1 = bridge.Runtime.cmpg(Float.intBitsToFloat(i1), Float.intBitsToFloat(i2));
                    if (i1 > 0) { block = 63; continue; }
                case 61:
                    o1 = ((api.androidx.constraintlayout.motion.widget.TouchResponse) o0).mMotionLayout;
                    o2 = api.androidx.constraintlayout.motion.widget.MotionLayout$TransitionState.FINISHED;
                    ((api.androidx.constraintlayout.motion.widget.MotionLayout) o1).setState(o2);
                    block = 63; continue;
                case 62:
                    i1 = Float.floatToRawIntBits(((api.android.view.MotionEvent) arg1).getRawX());
                    ((api.androidx.constraintlayout.motion.widget.TouchResponse) o0).mLastTouchX = Float.intBitsToFloat(i1);
                    i1 = Float.floatToRawIntBits(((api.android.view.MotionEvent) arg1).getRawY());
                    ((api.androidx.constraintlayout.motion.widget.TouchResponse) o0).mLastTouchY = Float.intBitsToFloat(i1);
                    ((api.androidx.constraintlayout.motion.widget.TouchResponse) o0).mDragStarted = i4;
                case 63:
                    return;
            }
        }
    }

    /** scrollMove(FF)V */
    public static void scrollMove(Object self, float arg1, float arg2) throws Throwable {
        int bits1 = Float.floatToRawIntBits(arg1);
        int bits2 = Float.floatToRawIntBits(arg2);
        Object o0 = null, o1 = null, o2 = null, o3 = null, o6 = null, oA1 = null, oA2 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i7 = 0;
        long l1 = 0L, l4 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.constraintlayout.motion.widget.TouchResponse) self).mMotionLayout;
                    i0 = Float.floatToRawIntBits(((api.androidx.constraintlayout.motion.widget.MotionLayout) o0).getProgress());
                    i1 = ((api.androidx.constraintlayout.motion.widget.TouchResponse) self).mDragStarted;
                    i7 = 1;
                    if (i1 != 0) { block = 2; continue; }
                case 1:
                    ((api.androidx.constraintlayout.motion.widget.TouchResponse) self).mDragStarted = i7;
                    o1 = ((api.androidx.constraintlayout.motion.widget.TouchResponse) self).mMotionLayout;
                    ((api.androidx.constraintlayout.motion.widget.MotionLayout) o1).setProgress(Float.intBitsToFloat(i0));
                case 2:
                    o1 = ((api.androidx.constraintlayout.motion.widget.TouchResponse) self).mMotionLayout;
                    i2 = ((api.androidx.constraintlayout.motion.widget.TouchResponse) self).mTouchAnchorId;
                    i4 = Float.floatToRawIntBits(((api.androidx.constraintlayout.motion.widget.TouchResponse) self).mTouchAnchorX);
                    i5 = Float.floatToRawIntBits(((api.androidx.constraintlayout.motion.widget.TouchResponse) self).mTouchAnchorY);
                    o6 = ((api.androidx.constraintlayout.motion.widget.TouchResponse) self).mAnchorDpDt;
                    i3 = i0;
                    ((api.androidx.constraintlayout.motion.widget.MotionLayout) o1).getAnchorDpDt(i2, Float.intBitsToFloat(i3), Float.intBitsToFloat(i4), Float.intBitsToFloat(i5), o6);
                    i1 = Float.floatToRawIntBits(((api.androidx.constraintlayout.motion.widget.TouchResponse) self).mTouchDirectionX);
                    o2 = ((api.androidx.constraintlayout.motion.widget.TouchResponse) self).mAnchorDpDt;
                    i3 = 0;
                    o3 = null;
                    i4 = Float.floatToRawIntBits(((float[]) o2)[i3]);
                    i1 = Float.floatToRawIntBits(Float.intBitsToFloat(i1) * Float.intBitsToFloat(i4));
                    i4 = Float.floatToRawIntBits(((api.androidx.constraintlayout.motion.widget.TouchResponse) self).mTouchDirectionY);
                    i2 = Float.floatToRawIntBits(((float[]) o2)[i7]);
                    i4 = Float.floatToRawIntBits(Float.intBitsToFloat(i4) * Float.intBitsToFloat(i2));
                    i1 = Float.floatToRawIntBits(Float.intBitsToFloat(i1) + Float.intBitsToFloat(i4));
                    i1 = Float.floatToRawIntBits(api.java.lang.Math.abs(Float.intBitsToFloat(i1)));
                    l1 = Double.doubleToRawLongBits((double) Float.intBitsToFloat(i1));
                    l4 = 4576918229304087675L;
                    i1 = bridge.Runtime.cmpg(Double.longBitsToDouble(l1), Double.longBitsToDouble(l4));
                    if (i1 >= 0) { block = 4; continue; }
                case 3:
                    o1 = ((api.androidx.constraintlayout.motion.widget.TouchResponse) self).mAnchorDpDt;
                    i2 = 0x3c23d70a;
                    ((float[]) o1)[i3] = Float.intBitsToFloat(i2);
                    ((float[]) o1)[i7] = Float.intBitsToFloat(i2);
                case 4:
                    i1 = Float.floatToRawIntBits(((api.androidx.constraintlayout.motion.widget.TouchResponse) self).mTouchDirectionX);
                    i2 = 0;
                    o2 = null;
                    i4 = bridge.Runtime.cmpl(Float.intBitsToFloat(i1), Float.intBitsToFloat(i2));
                    if (i4 == 0) { block = 6; continue; }
                case 5:
                    bits1 = Float.floatToRawIntBits(Float.intBitsToFloat(bits1) * Float.intBitsToFloat(i1));
                    oA2 = ((api.androidx.constraintlayout.motion.widget.TouchResponse) self).mAnchorDpDt;
                    bits2 = Float.floatToRawIntBits(((float[]) oA2)[i3]);
                    bits1 = Float.floatToRawIntBits(Float.intBitsToFloat(bits1) / Float.intBitsToFloat(bits2));
                    block = 7; continue;
                case 6:
                    bits1 = Float.floatToRawIntBits(((api.androidx.constraintlayout.motion.widget.TouchResponse) self).mTouchDirectionY);
                    bits2 = Float.floatToRawIntBits(Float.intBitsToFloat(bits2) * Float.intBitsToFloat(bits1));
                    oA1 = ((api.androidx.constraintlayout.motion.widget.TouchResponse) self).mAnchorDpDt;
                    bits1 = Float.floatToRawIntBits(((float[]) oA1)[i7]);
                    bits1 = Float.floatToRawIntBits(Float.intBitsToFloat(bits2) / Float.intBitsToFloat(bits1));
                case 7:
                    i0 = Float.floatToRawIntBits(Float.intBitsToFloat(i0) + Float.intBitsToFloat(bits1));
                    bits1 = 0x3f800000;
                    bits1 = Float.floatToRawIntBits(api.java.lang.Math.min(Float.intBitsToFloat(i0), Float.intBitsToFloat(bits1)));
                    bits1 = Float.floatToRawIntBits(api.java.lang.Math.max(Float.intBitsToFloat(bits1), Float.intBitsToFloat(i2)));
                    oA2 = ((api.androidx.constraintlayout.motion.widget.TouchResponse) self).mMotionLayout;
                    bits2 = Float.floatToRawIntBits(((api.androidx.constraintlayout.motion.widget.MotionLayout) oA2).getProgress());
                    bits2 = bridge.Runtime.cmpl(Float.intBitsToFloat(bits1), Float.intBitsToFloat(bits2));
                    if (bits2 == 0) { block = 9; continue; }
                case 8:
                    oA2 = ((api.androidx.constraintlayout.motion.widget.TouchResponse) self).mMotionLayout;
                    ((api.androidx.constraintlayout.motion.widget.MotionLayout) oA2).setProgress(Float.intBitsToFloat(bits1));
                case 9:
                    return;
            }
        }
    }

    /** scrollUp(FF)V */
    public static void scrollUp(Object self, float arg1, float arg2) throws Throwable {
        int bits1 = Float.floatToRawIntBits(arg1);
        int bits2 = Float.floatToRawIntBits(arg2);
        Object o0 = null, o1 = null, o2 = null, o3 = null, o7 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0, i8 = 0;
        long l1 = 0L, l4 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 0;
                    o0 = null;
                    ((api.androidx.constraintlayout.motion.widget.TouchResponse) self).mDragStarted = i0;
                    o1 = ((api.androidx.constraintlayout.motion.widget.TouchResponse) self).mMotionLayout;
                    i1 = Float.floatToRawIntBits(((api.androidx.constraintlayout.motion.widget.MotionLayout) o1).getProgress());
                    o2 = ((api.androidx.constraintlayout.motion.widget.TouchResponse) self).mMotionLayout;
                    i3 = ((api.androidx.constraintlayout.motion.widget.TouchResponse) self).mTouchAnchorId;
                    i5 = Float.floatToRawIntBits(((api.androidx.constraintlayout.motion.widget.TouchResponse) self).mTouchAnchorX);
                    i6 = Float.floatToRawIntBits(((api.androidx.constraintlayout.motion.widget.TouchResponse) self).mTouchAnchorY);
                    o7 = ((api.androidx.constraintlayout.motion.widget.TouchResponse) self).mAnchorDpDt;
                    i4 = i1;
                    ((api.androidx.constraintlayout.motion.widget.MotionLayout) o2).getAnchorDpDt(i3, Float.intBitsToFloat(i4), Float.intBitsToFloat(i5), Float.intBitsToFloat(i6), o7);
                    i2 = Float.floatToRawIntBits(((api.androidx.constraintlayout.motion.widget.TouchResponse) self).mTouchDirectionX);
                    o3 = ((api.androidx.constraintlayout.motion.widget.TouchResponse) self).mAnchorDpDt;
                    i4 = Float.floatToRawIntBits(((float[]) o3)[i0]);
                    i5 = Float.floatToRawIntBits(((api.androidx.constraintlayout.motion.widget.TouchResponse) self).mTouchDirectionY);
                    i6 = 1;
                    i3 = Float.floatToRawIntBits(((float[]) o3)[i6]);
                    i7 = 0;
                    o7 = null;
                    i8 = bridge.Runtime.cmpl(Float.intBitsToFloat(i2), Float.intBitsToFloat(i7));
                    if (i8 == 0) { block = 2; continue; }
                case 1:
                    bits1 = Float.floatToRawIntBits(Float.intBitsToFloat(bits1) * Float.intBitsToFloat(i2));
                    bits1 = Float.floatToRawIntBits(Float.intBitsToFloat(bits1) / Float.intBitsToFloat(i4));
                    block = 3; continue;
                case 2:
                    bits2 = Float.floatToRawIntBits(Float.intBitsToFloat(bits2) * Float.intBitsToFloat(i5));
                    bits1 = Float.floatToRawIntBits(Float.intBitsToFloat(bits2) / Float.intBitsToFloat(i3));
                case 3:
                    bits2 = api.java.lang.Float.isNaN(Float.intBitsToFloat(bits1));
                    if (bits2 != 0) { block = 5; continue; }
                case 4:
                    bits2 = 0x40400000;
                    bits2 = Float.floatToRawIntBits(Float.intBitsToFloat(bits1) / Float.intBitsToFloat(bits2));
                    i1 = Float.floatToRawIntBits(Float.intBitsToFloat(i1) + Float.intBitsToFloat(bits2));
                case 5:
                    bits2 = bridge.Runtime.cmpl(Float.intBitsToFloat(i1), Float.intBitsToFloat(i7));
                    if (bits2 == 0) { block = 16; continue; }
                case 6:
                    bits2 = 0x3f800000;
                    i2 = bridge.Runtime.cmpl(Float.intBitsToFloat(i1), Float.intBitsToFloat(bits2));
                    if (i2 == 0) { block = 8; continue; }
                case 7:
                    i2 = i6;
                    block = 9; continue;
                case 8:
                    i2 = i0;
                case 9:
                    i3 = ((api.androidx.constraintlayout.motion.widget.TouchResponse) self).mOnTouchUp;
                    i4 = 3;
                    if (i3 == i4) { block = 11; continue; }
                case 10:
                    i0 = i6;
                case 11:
                    i0 = i0 & i2;
                    if (i0 == 0) { block = 16; continue; }
                case 12:
                    o0 = ((api.androidx.constraintlayout.motion.widget.TouchResponse) self).mMotionLayout;
                    l1 = Double.doubleToRawLongBits((double) Float.intBitsToFloat(i1));
                    l4 = 4602678819172646912L;
                    i1 = bridge.Runtime.cmpg(Double.longBitsToDouble(l1), Double.longBitsToDouble(l4));
                    if (i1 >= 0) { block = 14; continue; }
                case 13:
                    block = 15; continue;
                case 14:
                    i7 = bits2;
                case 15:
                    ((api.androidx.constraintlayout.motion.widget.MotionLayout) o0).touchAnimateTo(i3, Float.intBitsToFloat(i7), Float.intBitsToFloat(bits1));
                case 16:
                    return;
            }
        }
    }

    /** setAnchorId(I)V */
    public static void setAnchorId(Object self, int arg1) throws Throwable {
        ((api.androidx.constraintlayout.motion.widget.TouchResponse) self).mTouchAnchorId = arg1;
        return;
    }

    /** setAutoCompleteMode(I)V */
    public static void setAutoCompleteMode(Object self, int arg1) throws Throwable {
        ((api.androidx.constraintlayout.motion.widget.TouchResponse) self).mAutoCompleteMode = arg1;
        return;
    }

    /** setDown(FF)V */
    public static void setDown(Object self, float arg1, float arg2) throws Throwable {
        int bits1 = Float.floatToRawIntBits(arg1);
        int bits2 = Float.floatToRawIntBits(arg2);
        ((api.androidx.constraintlayout.motion.widget.TouchResponse) self).mLastTouchX = Float.intBitsToFloat(bits1);
        ((api.androidx.constraintlayout.motion.widget.TouchResponse) self).mLastTouchY = Float.intBitsToFloat(bits2);
        return;
    }

    /** setMaxAcceleration(F)V */
    public static void setMaxAcceleration(Object self, float arg1) throws Throwable {
        int bits1 = Float.floatToRawIntBits(arg1);
        ((api.androidx.constraintlayout.motion.widget.TouchResponse) self).mMaxAcceleration = Float.intBitsToFloat(bits1);
        return;
    }

    /** setMaxVelocity(F)V */
    public static void setMaxVelocity(Object self, float arg1) throws Throwable {
        int bits1 = Float.floatToRawIntBits(arg1);
        ((api.androidx.constraintlayout.motion.widget.TouchResponse) self).mMaxVelocity = Float.intBitsToFloat(bits1);
        return;
    }

    /** setRTL(Z)V */
    public static void setRTL(Object self, int arg1) throws Throwable {
        Object o0 = null, o1 = null, o6 = null, oA1 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 6;
                    i1 = 3;
                    i2 = 4;
                    i3 = 1;
                    i4 = 2;
                    i5 = 5;
                    if (arg1 == 0) { block = 2; continue; }
                case 1:
                    oA1 = api.androidx.constraintlayout.motion.widget.TouchResponse.TOUCH_DIRECTION;
                    o1 = ((Object[]) oA1)[i1];
                    ((Object[]) oA1)[i2] = o1;
                    o1 = ((Object[]) oA1)[i4];
                    ((Object[]) oA1)[i5] = o1;
                    oA1 = api.androidx.constraintlayout.motion.widget.TouchResponse.TOUCH_SIDES;
                    o1 = ((Object[]) oA1)[i4];
                    ((Object[]) oA1)[i5] = o1;
                    o1 = ((Object[]) oA1)[i3];
                    ((Object[]) oA1)[i0] = o1;
                    block = 3; continue;
                case 2:
                    oA1 = api.androidx.constraintlayout.motion.widget.TouchResponse.TOUCH_DIRECTION;
                    o6 = ((Object[]) oA1)[i4];
                    ((Object[]) oA1)[i2] = o6;
                    o1 = ((Object[]) oA1)[i1];
                    ((Object[]) oA1)[i5] = o1;
                    oA1 = api.androidx.constraintlayout.motion.widget.TouchResponse.TOUCH_SIDES;
                    o1 = ((Object[]) oA1)[i3];
                    ((Object[]) oA1)[i5] = o1;
                    o1 = ((Object[]) oA1)[i4];
                    ((Object[]) oA1)[i0] = o1;
                case 3:
                    oA1 = api.androidx.constraintlayout.motion.widget.TouchResponse.TOUCH_SIDES;
                    i0 = ((api.androidx.constraintlayout.motion.widget.TouchResponse) self).mTouchAnchorSide;
                    oA1 = ((Object[]) oA1)[i0];
                    i0 = 0;
                    o0 = null;
                    i1 = Float.floatToRawIntBits(((float[]) oA1)[i0]);
                    ((api.androidx.constraintlayout.motion.widget.TouchResponse) self).mTouchAnchorX = Float.intBitsToFloat(i1);
                    arg1 = Float.floatToRawIntBits(((float[]) oA1)[i3]);
                    ((api.androidx.constraintlayout.motion.widget.TouchResponse) self).mTouchAnchorY = Float.intBitsToFloat(arg1);
                    arg1 = ((api.androidx.constraintlayout.motion.widget.TouchResponse) self).mTouchSide;
                    o1 = api.androidx.constraintlayout.motion.widget.TouchResponse.TOUCH_DIRECTION;
                    i2 = java.lang.reflect.Array.getLength(o1);
                    if (arg1 < i2) { block = 5; continue; }
                case 4:
                    return;
                case 5:
                    oA1 = ((Object[]) o1)[arg1];
                    i0 = Float.floatToRawIntBits(((float[]) oA1)[i0]);
                    ((api.androidx.constraintlayout.motion.widget.TouchResponse) self).mTouchDirectionX = Float.intBitsToFloat(i0);
                    arg1 = Float.floatToRawIntBits(((float[]) oA1)[i3]);
                    ((api.androidx.constraintlayout.motion.widget.TouchResponse) self).mTouchDirectionY = Float.intBitsToFloat(arg1);
                    return;
            }
        }
    }

    /** setTouchAnchorLocation(FF)V */
    public static void setTouchAnchorLocation(Object self, float arg1, float arg2) throws Throwable {
        int bits1 = Float.floatToRawIntBits(arg1);
        int bits2 = Float.floatToRawIntBits(arg2);
        ((api.androidx.constraintlayout.motion.widget.TouchResponse) self).mTouchAnchorX = Float.intBitsToFloat(bits1);
        ((api.androidx.constraintlayout.motion.widget.TouchResponse) self).mTouchAnchorY = Float.intBitsToFloat(bits2);
        return;
    }

    /** setTouchUpMode(I)V */
    public static void setTouchUpMode(Object self, int arg1) throws Throwable {
        ((api.androidx.constraintlayout.motion.widget.TouchResponse) self).mOnTouchUp = arg1;
        return;
    }

    /** setUpTouchEvent(FF)V */
    public static void setUpTouchEvent(Object self, float arg1, float arg2) throws Throwable {
        int bits1 = Float.floatToRawIntBits(arg1);
        int bits2 = Float.floatToRawIntBits(arg2);
        Object oA1 = null;
        ((api.androidx.constraintlayout.motion.widget.TouchResponse) self).mLastTouchX = Float.intBitsToFloat(bits1);
        ((api.androidx.constraintlayout.motion.widget.TouchResponse) self).mLastTouchY = Float.intBitsToFloat(bits2);
        bits1 = 0;
        oA1 = null;
        ((api.androidx.constraintlayout.motion.widget.TouchResponse) self).mDragStarted = bits1;
        return;
    }

    /** setupTouch()V */
    public static void setupTouch(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.androidx.constraintlayout.motion.widget.TouchResponse) self).mTouchAnchorId;
                    i1 = -1;
                    if (i0 == i1) { block = 3; continue; }
                case 1:
                    o1 = ((api.androidx.constraintlayout.motion.widget.TouchResponse) self).mMotionLayout;
                    o0 = ((api.android.view.View) o1).findViewById(i0);
                    if (o0 != null) { block = 4; continue; }
                case 2:
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    o2 = "cannot find TouchAnchorId @id/";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    o2 = ((api.androidx.constraintlayout.motion.widget.TouchResponse) self).mMotionLayout;
                    o2 = ((api.android.view.View) o2).getContext();
                    i3 = ((api.androidx.constraintlayout.motion.widget.TouchResponse) self).mTouchAnchorId;
                    o2 = api.androidx.constraintlayout.motion.widget.Debug.getName(o2, i3);
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    o1 = ((api.java.lang.StringBuilder) o1).$toString();
                    o2 = "TouchResponse";
                    api.io.sentry.android.core.SentryLogcatAdapter.d(o2, o1);
                    block = 4; continue;
                case 3:
                    i0 = 0;
                    o0 = null;
                case 4:
                    i1 = (o0 instanceof api.androidx.core.widget.NestedScrollView ? 1 : 0);
                    if (i1 == 0) { block = 6; continue; }
                case 5:
                    o0 = bridge.Runtime.cast(o0, api.androidx.core.widget.NestedScrollView.class);
                    o1 = api.androidx.constraintlayout.motion.widget.TouchResponse$1.$allocate();
                    ((api.androidx.constraintlayout.motion.widget.TouchResponse$1) o1).$init(self);
                    ((api.android.view.View) o0).setOnTouchListener(o1);
                    o1 = api.androidx.constraintlayout.motion.widget.TouchResponse$2.$allocate();
                    ((api.androidx.constraintlayout.motion.widget.TouchResponse$2) o1).$init(self);
                    ((api.androidx.core.widget.NestedScrollView) o0).setOnScrollChangeListener(o1);
                case 6:
                    return;
            }
        }
    }

    /** toString()Ljava/lang/String; */
    public static Object $toString(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = Float.floatToRawIntBits(((api.androidx.constraintlayout.motion.widget.TouchResponse) self).mTouchDirectionX);
                    i0 = api.java.lang.Float.isNaN(Float.intBitsToFloat(i0));
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    o0 = "rotation";
                    block = 3; continue;
                case 2:
                    o0 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o0).$init();
                    i1 = Float.floatToRawIntBits(((api.androidx.constraintlayout.motion.widget.TouchResponse) self).mTouchDirectionX);
                    ((api.java.lang.StringBuilder) o0).append(Float.intBitsToFloat(i1));
                    o1 = " , ";
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    i1 = Float.floatToRawIntBits(((api.androidx.constraintlayout.motion.widget.TouchResponse) self).mTouchDirectionY);
                    ((api.java.lang.StringBuilder) o0).append(Float.intBitsToFloat(i1));
                    o0 = ((api.java.lang.StringBuilder) o0).$toString();
                case 3:
                    return o0;
            }
        }
    }
}
