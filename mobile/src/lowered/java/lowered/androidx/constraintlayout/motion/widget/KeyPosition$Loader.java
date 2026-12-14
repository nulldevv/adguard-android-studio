package lowered.androidx.constraintlayout.motion.widget;

/** androidx.constraintlayout.motion.widget.KeyPosition$Loader */
public final class KeyPosition$Loader {
    public static final int CURVE_FIT = 4;
    public static final int DRAW_PATH = 5;
    public static final int FRAME_POSITION = 2;
    public static final int PATH_MOTION_ARC = 10;
    public static final int PERCENT_HEIGHT = 12;
    public static final int PERCENT_WIDTH = 11;
    public static final int PERCENT_X = 6;
    public static final int PERCENT_Y = 7;
    public static final int SIZE_PERCENT = 8;
    public static final int TARGET_ID = 1;
    public static final int TRANSITION_EASING = 3;
    public static final int TYPE = 9;
    /** Landroid/util/SparseIntArray; */
    public static Object mAttrMap;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null;
        int i1 = 0, i2 = 0;
        o0 = api.android.util.SparseIntArray.$allocate();
        ((api.android.util.SparseIntArray) o0).$init();
        api.androidx.constraintlayout.motion.widget.KeyPosition$Loader.mAttrMap = o0;
        i1 = api.androidx.constraintlayout.widget.R$styleable.KeyPosition_motionTarget;
        i2 = 1;
        ((api.android.util.SparseIntArray) o0).append(i1, i2);
        o0 = api.androidx.constraintlayout.motion.widget.KeyPosition$Loader.mAttrMap;
        i1 = api.androidx.constraintlayout.widget.R$styleable.KeyPosition_framePosition;
        i2 = 2;
        ((api.android.util.SparseIntArray) o0).append(i1, i2);
        o0 = api.androidx.constraintlayout.motion.widget.KeyPosition$Loader.mAttrMap;
        i1 = api.androidx.constraintlayout.widget.R$styleable.KeyPosition_transitionEasing;
        i2 = 3;
        ((api.android.util.SparseIntArray) o0).append(i1, i2);
        o0 = api.androidx.constraintlayout.motion.widget.KeyPosition$Loader.mAttrMap;
        i1 = api.androidx.constraintlayout.widget.R$styleable.KeyPosition_curveFit;
        i2 = 4;
        ((api.android.util.SparseIntArray) o0).append(i1, i2);
        o0 = api.androidx.constraintlayout.motion.widget.KeyPosition$Loader.mAttrMap;
        i1 = api.androidx.constraintlayout.widget.R$styleable.KeyPosition_drawPath;
        i2 = 5;
        ((api.android.util.SparseIntArray) o0).append(i1, i2);
        o0 = api.androidx.constraintlayout.motion.widget.KeyPosition$Loader.mAttrMap;
        i1 = api.androidx.constraintlayout.widget.R$styleable.KeyPosition_percentX;
        i2 = 6;
        ((api.android.util.SparseIntArray) o0).append(i1, i2);
        o0 = api.androidx.constraintlayout.motion.widget.KeyPosition$Loader.mAttrMap;
        i1 = api.androidx.constraintlayout.widget.R$styleable.KeyPosition_percentY;
        i2 = 7;
        ((api.android.util.SparseIntArray) o0).append(i1, i2);
        o0 = api.androidx.constraintlayout.motion.widget.KeyPosition$Loader.mAttrMap;
        i1 = api.androidx.constraintlayout.widget.R$styleable.KeyPosition_keyPositionType;
        i2 = 9;
        ((api.android.util.SparseIntArray) o0).append(i1, i2);
        o0 = api.androidx.constraintlayout.motion.widget.KeyPosition$Loader.mAttrMap;
        i1 = api.androidx.constraintlayout.widget.R$styleable.KeyPosition_sizePercent;
        i2 = 8;
        ((api.android.util.SparseIntArray) o0).append(i1, i2);
        o0 = api.androidx.constraintlayout.motion.widget.KeyPosition$Loader.mAttrMap;
        i1 = api.androidx.constraintlayout.widget.R$styleable.KeyPosition_percentWidth;
        i2 = 11;
        ((api.android.util.SparseIntArray) o0).append(i1, i2);
        o0 = api.androidx.constraintlayout.motion.widget.KeyPosition$Loader.mAttrMap;
        i1 = api.androidx.constraintlayout.widget.R$styleable.KeyPosition_percentHeight;
        i2 = 12;
        ((api.android.util.SparseIntArray) o0).append(i1, i2);
        o0 = api.androidx.constraintlayout.motion.widget.KeyPosition$Loader.mAttrMap;
        i1 = api.androidx.constraintlayout.widget.R$styleable.KeyPosition_pathMotionArc;
        i2 = 10;
        ((api.android.util.SparseIntArray) o0).append(i1, i2);
        return;
    }

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        ((api.java.lang.Object) self).$init();
        return;
    }

    /** access$000(Landroidx/constraintlayout/motion/widget/KeyPosition;Landroid/content/res/TypedArray;)V */
    public static void access$000(Object arg1, Object arg2) throws Throwable {
        api.androidx.constraintlayout.motion.widget.KeyPosition$Loader.read(arg1, arg2);
        return;
    }

    /** read(Landroidx/constraintlayout/motion/widget/KeyPosition;Landroid/content/res/TypedArray;)V */
    public static void read(Object arg1, Object arg2) throws Throwable {
        Object o1 = null, o3 = null, o4 = null, o6 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0, iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.android.content.res.TypedArray) arg2).getIndexCount();
                    i1 = 0;
                    o1 = null;
                    i2 = i1;
                case 1:
                    i3 = -1;
                    o4 = "KeyPosition";
                    if (i2 >= i0) { block = 24; continue; }
                case 2:
                    i5 = ((api.android.content.res.TypedArray) arg2).getIndex(i2);
                    o6 = api.androidx.constraintlayout.motion.widget.KeyPosition$Loader.mAttrMap;
                    i6 = ((api.android.util.SparseIntArray) o6).get(i5);
                    i7 = 3;
                    switch (i6) {
                        case 1: block = 17; continue;
                        case 2: block = 16; continue;
                        case 3: block = 13; continue;
                        case 4: block = 12; continue;
                        case 5: block = 11; continue;
                        case 6: block = 10; continue;
                        case 7: block = 9; continue;
                        case 8: block = 8; continue;
                        case 9: block = 7; continue;
                        case 10: block = 6; continue;
                        case 11: block = 5; continue;
                        case 12: block = 4; continue;
                    }
                case 3:
                    o3 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o3).$init();
                    o6 = "unused attribute 0x";
                    ((api.java.lang.StringBuilder) o3).append(o6);
                    o6 = api.java.lang.Integer.toHexString(i5);
                    ((api.java.lang.StringBuilder) o3).append(o6);
                    o6 = "   ";
                    ((api.java.lang.StringBuilder) o3).append(o6);
                    o6 = api.androidx.constraintlayout.motion.widget.KeyPosition$Loader.mAttrMap;
                    i5 = ((api.android.util.SparseIntArray) o6).get(i5);
                    ((api.java.lang.StringBuilder) o3).append(i5);
                    o3 = ((api.java.lang.StringBuilder) o3).$toString();
                    api.io.sentry.android.core.w0.d(o4, o3);
                    block = 23; continue;
                case 4:
                    i3 = Float.floatToRawIntBits(((api.androidx.constraintlayout.motion.widget.KeyPosition) arg1).mPercentHeight);
                    i3 = Float.floatToRawIntBits(((api.android.content.res.TypedArray) arg2).getFloat(i5, Float.intBitsToFloat(i3)));
                    ((api.androidx.constraintlayout.motion.widget.KeyPosition) arg1).mPercentHeight = Float.intBitsToFloat(i3);
                    block = 23; continue;
                case 5:
                    i3 = Float.floatToRawIntBits(((api.androidx.constraintlayout.motion.widget.KeyPosition) arg1).mPercentWidth);
                    i3 = Float.floatToRawIntBits(((api.android.content.res.TypedArray) arg2).getFloat(i5, Float.intBitsToFloat(i3)));
                    ((api.androidx.constraintlayout.motion.widget.KeyPosition) arg1).mPercentWidth = Float.intBitsToFloat(i3);
                    block = 23; continue;
                case 6:
                    i3 = ((api.androidx.constraintlayout.motion.widget.KeyPosition) arg1).mPathMotionArc;
                    i3 = ((api.android.content.res.TypedArray) arg2).getInt(i5, i3);
                    ((api.androidx.constraintlayout.motion.widget.KeyPosition) arg1).mPathMotionArc = i3;
                    block = 23; continue;
                case 7:
                    i3 = ((api.androidx.constraintlayout.motion.widget.KeyPosition) arg1).mPositionType;
                    i3 = ((api.android.content.res.TypedArray) arg2).getInt(i5, i3);
                    ((api.androidx.constraintlayout.motion.widget.KeyPosition) arg1).mPositionType = i3;
                    block = 23; continue;
                case 8:
                    i3 = Float.floatToRawIntBits(((api.androidx.constraintlayout.motion.widget.KeyPosition) arg1).mPercentHeight);
                    i3 = Float.floatToRawIntBits(((api.android.content.res.TypedArray) arg2).getFloat(i5, Float.intBitsToFloat(i3)));
                    ((api.androidx.constraintlayout.motion.widget.KeyPosition) arg1).mPercentWidth = Float.intBitsToFloat(i3);
                    ((api.androidx.constraintlayout.motion.widget.KeyPosition) arg1).mPercentHeight = Float.intBitsToFloat(i3);
                    block = 23; continue;
                case 9:
                    i3 = Float.floatToRawIntBits(((api.androidx.constraintlayout.motion.widget.KeyPosition) arg1).mPercentY);
                    i3 = Float.floatToRawIntBits(((api.android.content.res.TypedArray) arg2).getFloat(i5, Float.intBitsToFloat(i3)));
                    ((api.androidx.constraintlayout.motion.widget.KeyPosition) arg1).mPercentY = Float.intBitsToFloat(i3);
                    block = 23; continue;
                case 10:
                    i3 = Float.floatToRawIntBits(((api.androidx.constraintlayout.motion.widget.KeyPosition) arg1).mPercentX);
                    i3 = Float.floatToRawIntBits(((api.android.content.res.TypedArray) arg2).getFloat(i5, Float.intBitsToFloat(i3)));
                    ((api.androidx.constraintlayout.motion.widget.KeyPosition) arg1).mPercentX = Float.intBitsToFloat(i3);
                    block = 23; continue;
                case 11:
                    i3 = ((api.androidx.constraintlayout.motion.widget.KeyPosition) arg1).mDrawPath;
                    i3 = ((api.android.content.res.TypedArray) arg2).getInt(i5, i3);
                    ((api.androidx.constraintlayout.motion.widget.KeyPosition) arg1).mDrawPath = i3;
                    block = 23; continue;
                case 12:
                    i3 = ((api.androidx.constraintlayout.motion.widget.KeyPositionBase) arg1).mCurveFit;
                    i3 = ((api.android.content.res.TypedArray) arg2).getInteger(i5, i3);
                    ((api.androidx.constraintlayout.motion.widget.KeyPositionBase) arg1).mCurveFit = i3;
                    block = 23; continue;
                case 13:
                    o3 = ((api.android.content.res.TypedArray) arg2).peekValue(i5);
                    i3 = ((api.android.util.TypedValue) o3).type;
                    if (i3 != i7) { block = 15; continue; }
                case 14:
                    o3 = ((api.android.content.res.TypedArray) arg2).getString(i5);
                    ((api.androidx.constraintlayout.motion.widget.KeyPosition) arg1).mTransitionEasing = o3;
                    block = 23; continue;
                case 15:
                    o3 = api.androidx.constraintlayout.core.motion.utils.Easing.NAMED_EASING;
                    i4 = ((api.android.content.res.TypedArray) arg2).getInteger(i5, i1);
                    o3 = ((Object[]) o3)[i4];
                    ((api.androidx.constraintlayout.motion.widget.KeyPosition) arg1).mTransitionEasing = o3;
                    block = 23; continue;
                case 16:
                    i3 = ((api.androidx.constraintlayout.motion.widget.Key) arg1).mFramePosition;
                    i3 = ((api.android.content.res.TypedArray) arg2).getInt(i5, i3);
                    ((api.androidx.constraintlayout.motion.widget.Key) arg1).mFramePosition = i3;
                    block = 23; continue;
                case 17:
                    i4 = api.androidx.constraintlayout.motion.widget.MotionLayout.IS_IN_EDIT_MODE;
                    if (i4 == 0) { block = 20; continue; }
                case 18:
                    i4 = ((api.androidx.constraintlayout.motion.widget.Key) arg1).mTargetId;
                    i4 = ((api.android.content.res.TypedArray) arg2).getResourceId(i5, i4);
                    ((api.androidx.constraintlayout.motion.widget.Key) arg1).mTargetId = i4;
                    if (i4 != i3) { block = 23; continue; }
                case 19:
                    o3 = ((api.android.content.res.TypedArray) arg2).getString(i5);
                    ((api.androidx.constraintlayout.motion.widget.Key) arg1).mTargetString = o3;
                    block = 23; continue;
                case 20:
                    o3 = ((api.android.content.res.TypedArray) arg2).peekValue(i5);
                    i3 = ((api.android.util.TypedValue) o3).type;
                    if (i3 != i7) { block = 22; continue; }
                case 21:
                    o3 = ((api.android.content.res.TypedArray) arg2).getString(i5);
                    ((api.androidx.constraintlayout.motion.widget.Key) arg1).mTargetString = o3;
                    block = 23; continue;
                case 22:
                    i3 = ((api.androidx.constraintlayout.motion.widget.Key) arg1).mTargetId;
                    i3 = ((api.android.content.res.TypedArray) arg2).getResourceId(i5, i3);
                    ((api.androidx.constraintlayout.motion.widget.Key) arg1).mTargetId = i3;
                case 23:
                    i2 = i2 + 1;
                    block = 1; continue;
                case 24:
                    iA0 = ((api.androidx.constraintlayout.motion.widget.Key) arg1).mFramePosition;
                    if (iA0 != i3) { block = 26; continue; }
                case 25:
                    arg1 = "no frame position";
                    api.io.sentry.android.core.w0.d(o4, arg1);
                case 26:
                    return;
            }
        }
    }
}
