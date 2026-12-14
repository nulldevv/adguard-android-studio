package lowered.androidx.constraintlayout.motion.widget;

/** androidx.constraintlayout.motion.widget.OnSwipe */
public final class OnSwipe {
    public static final int COMPLETE_MODE_CONTINUOUS_VELOCITY = 0;
    public static final int COMPLETE_MODE_SPRING = 1;
    public static final int DRAG_ANTICLOCKWISE = 7;
    public static final int DRAG_CLOCKWISE = 6;
    public static final int DRAG_DOWN = 1;
    public static final int DRAG_END = 5;
    public static final int DRAG_LEFT = 2;
    public static final int DRAG_RIGHT = 3;
    public static final int DRAG_START = 4;
    public static final int DRAG_UP = 0;
    public static final int FLAG_DISABLE_POST_SCROLL = 1;
    public static final int FLAG_DISABLE_SCROLL = 2;
    public static final int ON_UP_AUTOCOMPLETE = 0;
    public static final int ON_UP_AUTOCOMPLETE_TO_END = 2;
    public static final int ON_UP_AUTOCOMPLETE_TO_START = 1;
    public static final int ON_UP_DECELERATE = 4;
    public static final int ON_UP_DECELERATE_AND_COMPLETE = 5;
    public static final int ON_UP_NEVER_TO_END = 7;
    public static final int ON_UP_NEVER_TO_START = 6;
    public static final int ON_UP_STOP = 3;
    public static final int SIDE_BOTTOM = 3;
    public static final int SIDE_END = 6;
    public static final int SIDE_LEFT = 1;
    public static final int SIDE_MIDDLE = 4;
    public static final int SIDE_RIGHT = 2;
    public static final int SIDE_START = 5;
    public static final int SIDE_TOP = 0;
    public static final int SPRING_BOUNDARY_BOUNCEBOTH = 3;
    public static final int SPRING_BOUNDARY_BOUNCEEND = 2;
    public static final int SPRING_BOUNDARY_BOUNCESTART = 1;
    public static int SPRING_BOUNDARY_OVERSHOOT;
    public int mAutoCompleteMode;
    public int mDragDirection;
    public float mDragScale;
    public float mDragThreshold;
    public int mFlags;
    public int mLimitBoundsTo;
    public float mMaxAcceleration;
    public float mMaxVelocity;
    public boolean mMoveWhenScrollAtTop;
    public int mOnTouchUp;
    public int mRotationCenterId;
    public int mSpringBoundary;
    public float mSpringDamping;
    public float mSpringMass;
    public float mSpringStiffness;
    public float mSpringStopThreshold;
    public int mTouchAnchorId;
    public int mTouchAnchorSide;
    public int mTouchRegionId;

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        ((api.java.lang.Object) self).$init();
        i0 = 0;
        o0 = null;
        ((api.androidx.constraintlayout.motion.widget.OnSwipe) self).mDragDirection = i0;
        ((api.androidx.constraintlayout.motion.widget.OnSwipe) self).mTouchAnchorSide = i0;
        i1 = -1;
        ((api.androidx.constraintlayout.motion.widget.OnSwipe) self).mTouchAnchorId = i1;
        ((api.androidx.constraintlayout.motion.widget.OnSwipe) self).mTouchRegionId = i1;
        ((api.androidx.constraintlayout.motion.widget.OnSwipe) self).mLimitBoundsTo = i1;
        ((api.androidx.constraintlayout.motion.widget.OnSwipe) self).mOnTouchUp = i0;
        ((api.androidx.constraintlayout.motion.widget.OnSwipe) self).mRotationCenterId = i1;
        i1 = 0x40800000;
        ((api.androidx.constraintlayout.motion.widget.OnSwipe) self).mMaxVelocity = Float.intBitsToFloat(i1);
        i1 = 0x3f99999a;
        ((api.androidx.constraintlayout.motion.widget.OnSwipe) self).mMaxAcceleration = Float.intBitsToFloat(i1);
        i1 = 1;
        ((api.androidx.constraintlayout.motion.widget.OnSwipe) self).mMoveWhenScrollAtTop = i1;
        i1 = 0x3f800000;
        ((api.androidx.constraintlayout.motion.widget.OnSwipe) self).mDragScale = Float.intBitsToFloat(i1);
        ((api.androidx.constraintlayout.motion.widget.OnSwipe) self).mFlags = i0;
        i2 = 0x41200000;
        ((api.androidx.constraintlayout.motion.widget.OnSwipe) self).mDragThreshold = Float.intBitsToFloat(i2);
        i2 = 0x7fc00000;
        ((api.androidx.constraintlayout.motion.widget.OnSwipe) self).mSpringDamping = Float.intBitsToFloat(i2);
        ((api.androidx.constraintlayout.motion.widget.OnSwipe) self).mSpringMass = Float.intBitsToFloat(i1);
        ((api.androidx.constraintlayout.motion.widget.OnSwipe) self).mSpringStiffness = Float.intBitsToFloat(i2);
        ((api.androidx.constraintlayout.motion.widget.OnSwipe) self).mSpringStopThreshold = Float.intBitsToFloat(i2);
        ((api.androidx.constraintlayout.motion.widget.OnSwipe) self).mSpringBoundary = i0;
        ((api.androidx.constraintlayout.motion.widget.OnSwipe) self).mAutoCompleteMode = i0;
        return;
    }

    /** getAutoCompleteMode()I */
    public static int getAutoCompleteMode(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.androidx.constraintlayout.motion.widget.OnSwipe) self).mAutoCompleteMode;
        return i0;
    }

    /** getDragDirection()I */
    public static int getDragDirection(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.androidx.constraintlayout.motion.widget.OnSwipe) self).mDragDirection;
        return i0;
    }

    /** getDragScale()F */
    public static float getDragScale(Object self) throws Throwable {
        int i0 = 0;
        i0 = Float.floatToRawIntBits(((api.androidx.constraintlayout.motion.widget.OnSwipe) self).mDragScale);
        return Float.intBitsToFloat(i0);
    }

    /** getDragThreshold()F */
    public static float getDragThreshold(Object self) throws Throwable {
        int i0 = 0;
        i0 = Float.floatToRawIntBits(((api.androidx.constraintlayout.motion.widget.OnSwipe) self).mDragThreshold);
        return Float.intBitsToFloat(i0);
    }

    /** getLimitBoundsTo()I */
    public static int getLimitBoundsTo(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.androidx.constraintlayout.motion.widget.OnSwipe) self).mLimitBoundsTo;
        return i0;
    }

    /** getMaxAcceleration()F */
    public static float getMaxAcceleration(Object self) throws Throwable {
        int i0 = 0;
        i0 = Float.floatToRawIntBits(((api.androidx.constraintlayout.motion.widget.OnSwipe) self).mMaxAcceleration);
        return Float.intBitsToFloat(i0);
    }

    /** getMaxVelocity()F */
    public static float getMaxVelocity(Object self) throws Throwable {
        int i0 = 0;
        i0 = Float.floatToRawIntBits(((api.androidx.constraintlayout.motion.widget.OnSwipe) self).mMaxVelocity);
        return Float.intBitsToFloat(i0);
    }

    /** getMoveWhenScrollAtTop()Z */
    public static int getMoveWhenScrollAtTop(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.androidx.constraintlayout.motion.widget.OnSwipe) self).mMoveWhenScrollAtTop;
        return i0;
    }

    /** getNestedScrollFlags()I */
    public static int getNestedScrollFlags(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.androidx.constraintlayout.motion.widget.OnSwipe) self).mFlags;
        return i0;
    }

    /** getOnTouchUp()I */
    public static int getOnTouchUp(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.androidx.constraintlayout.motion.widget.OnSwipe) self).mOnTouchUp;
        return i0;
    }

    /** getRotationCenterId()I */
    public static int getRotationCenterId(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.androidx.constraintlayout.motion.widget.OnSwipe) self).mRotationCenterId;
        return i0;
    }

    /** getSpringBoundary()I */
    public static int getSpringBoundary(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.androidx.constraintlayout.motion.widget.OnSwipe) self).mSpringBoundary;
        return i0;
    }

    /** getSpringDamping()F */
    public static float getSpringDamping(Object self) throws Throwable {
        int i0 = 0;
        i0 = Float.floatToRawIntBits(((api.androidx.constraintlayout.motion.widget.OnSwipe) self).mSpringDamping);
        return Float.intBitsToFloat(i0);
    }

    /** getSpringMass()F */
    public static float getSpringMass(Object self) throws Throwable {
        int i0 = 0;
        i0 = Float.floatToRawIntBits(((api.androidx.constraintlayout.motion.widget.OnSwipe) self).mSpringMass);
        return Float.intBitsToFloat(i0);
    }

    /** getSpringStiffness()F */
    public static float getSpringStiffness(Object self) throws Throwable {
        int i0 = 0;
        i0 = Float.floatToRawIntBits(((api.androidx.constraintlayout.motion.widget.OnSwipe) self).mSpringStiffness);
        return Float.intBitsToFloat(i0);
    }

    /** getSpringStopThreshold()F */
    public static float getSpringStopThreshold(Object self) throws Throwable {
        int i0 = 0;
        i0 = Float.floatToRawIntBits(((api.androidx.constraintlayout.motion.widget.OnSwipe) self).mSpringStopThreshold);
        return Float.intBitsToFloat(i0);
    }

    /** getTouchAnchorId()I */
    public static int getTouchAnchorId(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.androidx.constraintlayout.motion.widget.OnSwipe) self).mTouchAnchorId;
        return i0;
    }

    /** getTouchAnchorSide()I */
    public static int getTouchAnchorSide(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.androidx.constraintlayout.motion.widget.OnSwipe) self).mTouchAnchorSide;
        return i0;
    }

    /** getTouchRegionId()I */
    public static int getTouchRegionId(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.androidx.constraintlayout.motion.widget.OnSwipe) self).mTouchRegionId;
        return i0;
    }

    /** setAutoCompleteMode(I)V */
    public static void setAutoCompleteMode(Object self, int arg1) throws Throwable {
        ((api.androidx.constraintlayout.motion.widget.OnSwipe) self).mAutoCompleteMode = arg1;
        return;
    }

    /** setDragDirection(I)Landroidx/constraintlayout/motion/widget/OnSwipe; */
    public static Object setDragDirection(Object self, int arg1) throws Throwable {
        ((api.androidx.constraintlayout.motion.widget.OnSwipe) self).mDragDirection = arg1;
        return self;
    }

    /** setDragScale(I)Landroidx/constraintlayout/motion/widget/OnSwipe; */
    public static Object setDragScale(Object self, int arg1) throws Throwable {
        arg1 = Float.floatToRawIntBits((float) arg1);
        ((api.androidx.constraintlayout.motion.widget.OnSwipe) self).mDragScale = Float.intBitsToFloat(arg1);
        return self;
    }

    /** setDragThreshold(I)Landroidx/constraintlayout/motion/widget/OnSwipe; */
    public static Object setDragThreshold(Object self, int arg1) throws Throwable {
        arg1 = Float.floatToRawIntBits((float) arg1);
        ((api.androidx.constraintlayout.motion.widget.OnSwipe) self).mDragThreshold = Float.intBitsToFloat(arg1);
        return self;
    }

    /** setLimitBoundsTo(I)Landroidx/constraintlayout/motion/widget/OnSwipe; */
    public static Object setLimitBoundsTo(Object self, int arg1) throws Throwable {
        ((api.androidx.constraintlayout.motion.widget.OnSwipe) self).mLimitBoundsTo = arg1;
        return self;
    }

    /** setMaxAcceleration(I)Landroidx/constraintlayout/motion/widget/OnSwipe; */
    public static Object setMaxAcceleration(Object self, int arg1) throws Throwable {
        arg1 = Float.floatToRawIntBits((float) arg1);
        ((api.androidx.constraintlayout.motion.widget.OnSwipe) self).mMaxAcceleration = Float.intBitsToFloat(arg1);
        return self;
    }

    /** setMaxVelocity(I)Landroidx/constraintlayout/motion/widget/OnSwipe; */
    public static Object setMaxVelocity(Object self, int arg1) throws Throwable {
        arg1 = Float.floatToRawIntBits((float) arg1);
        ((api.androidx.constraintlayout.motion.widget.OnSwipe) self).mMaxVelocity = Float.intBitsToFloat(arg1);
        return self;
    }

    /** setMoveWhenScrollAtTop(Z)Landroidx/constraintlayout/motion/widget/OnSwipe; */
    public static Object setMoveWhenScrollAtTop(Object self, int arg1) throws Throwable {
        ((api.androidx.constraintlayout.motion.widget.OnSwipe) self).mMoveWhenScrollAtTop = arg1;
        return self;
    }

    /** setNestedScrollFlags(I)Landroidx/constraintlayout/motion/widget/OnSwipe; */
    public static Object setNestedScrollFlags(Object self, int arg1) throws Throwable {
        ((api.androidx.constraintlayout.motion.widget.OnSwipe) self).mFlags = arg1;
        return self;
    }

    /** setOnTouchUp(I)Landroidx/constraintlayout/motion/widget/OnSwipe; */
    public static Object setOnTouchUp(Object self, int arg1) throws Throwable {
        ((api.androidx.constraintlayout.motion.widget.OnSwipe) self).mOnTouchUp = arg1;
        return self;
    }

    /** setRotateCenter(I)Landroidx/constraintlayout/motion/widget/OnSwipe; */
    public static Object setRotateCenter(Object self, int arg1) throws Throwable {
        ((api.androidx.constraintlayout.motion.widget.OnSwipe) self).mRotationCenterId = arg1;
        return self;
    }

    /** setSpringBoundary(I)Landroidx/constraintlayout/motion/widget/OnSwipe; */
    public static Object setSpringBoundary(Object self, int arg1) throws Throwable {
        ((api.androidx.constraintlayout.motion.widget.OnSwipe) self).mSpringBoundary = arg1;
        return self;
    }

    /** setSpringDamping(F)Landroidx/constraintlayout/motion/widget/OnSwipe; */
    public static Object setSpringDamping(Object self, float arg1) throws Throwable {
        int bits1 = Float.floatToRawIntBits(arg1);
        ((api.androidx.constraintlayout.motion.widget.OnSwipe) self).mSpringDamping = Float.intBitsToFloat(bits1);
        return self;
    }

    /** setSpringMass(F)Landroidx/constraintlayout/motion/widget/OnSwipe; */
    public static Object setSpringMass(Object self, float arg1) throws Throwable {
        int bits1 = Float.floatToRawIntBits(arg1);
        ((api.androidx.constraintlayout.motion.widget.OnSwipe) self).mSpringMass = Float.intBitsToFloat(bits1);
        return self;
    }

    /** setSpringStiffness(F)Landroidx/constraintlayout/motion/widget/OnSwipe; */
    public static Object setSpringStiffness(Object self, float arg1) throws Throwable {
        int bits1 = Float.floatToRawIntBits(arg1);
        ((api.androidx.constraintlayout.motion.widget.OnSwipe) self).mSpringStiffness = Float.intBitsToFloat(bits1);
        return self;
    }

    /** setSpringStopThreshold(F)Landroidx/constraintlayout/motion/widget/OnSwipe; */
    public static Object setSpringStopThreshold(Object self, float arg1) throws Throwable {
        int bits1 = Float.floatToRawIntBits(arg1);
        ((api.androidx.constraintlayout.motion.widget.OnSwipe) self).mSpringStopThreshold = Float.intBitsToFloat(bits1);
        return self;
    }

    /** setTouchAnchorId(I)Landroidx/constraintlayout/motion/widget/OnSwipe; */
    public static Object setTouchAnchorId(Object self, int arg1) throws Throwable {
        ((api.androidx.constraintlayout.motion.widget.OnSwipe) self).mTouchAnchorId = arg1;
        return self;
    }

    /** setTouchAnchorSide(I)Landroidx/constraintlayout/motion/widget/OnSwipe; */
    public static Object setTouchAnchorSide(Object self, int arg1) throws Throwable {
        ((api.androidx.constraintlayout.motion.widget.OnSwipe) self).mTouchAnchorSide = arg1;
        return self;
    }

    /** setTouchRegionId(I)Landroidx/constraintlayout/motion/widget/OnSwipe; */
    public static Object setTouchRegionId(Object self, int arg1) throws Throwable {
        ((api.androidx.constraintlayout.motion.widget.OnSwipe) self).mTouchRegionId = arg1;
        return self;
    }
}
