package lowered.androidx.constraintlayout.motion.widget;

/** androidx.constraintlayout.motion.widget.KeyPosition */
public final class KeyPosition {
    public static final String DRAWPATH = "drawPath";
    public static final int KEY_TYPE = 2;
    public static final String NAME = "KeyPosition";
    public static final String PERCENT_HEIGHT = "percentHeight";
    public static final String PERCENT_WIDTH = "percentWidth";
    public static final String PERCENT_X = "percentX";
    public static final String PERCENT_Y = "percentY";
    public static final String SIZE_PERCENT = "sizePercent";
    public static final String TAG = "KeyPosition";
    public static final String TRANSITION_EASING = "transitionEasing";
    public static final int TYPE_CARTESIAN = 0;
    public static final int TYPE_PATH = 1;
    public static final int TYPE_SCREEN = 2;
    public float mAltPercentX;
    public float mAltPercentY;
    public float mCalculatedPositionX;
    public float mCalculatedPositionY;
    public int mDrawPath;
    public int mPathMotionArc;
    public float mPercentHeight;
    public float mPercentWidth;
    public float mPercentX;
    public float mPercentY;
    public int mPositionType;
    public String mTransitionEasing;

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0;
        ((api.androidx.constraintlayout.motion.widget.KeyPositionBase) self).$init();
        i0 = 0;
        o0 = null;
        ((api.androidx.constraintlayout.motion.widget.KeyPosition) self).mTransitionEasing = o0;
        i0 = api.androidx.constraintlayout.motion.widget.Key.UNSET;
        ((api.androidx.constraintlayout.motion.widget.KeyPosition) self).mPathMotionArc = i0;
        i0 = 0;
        o0 = null;
        ((api.androidx.constraintlayout.motion.widget.KeyPosition) self).mDrawPath = i0;
        i1 = 0x7fc00000;
        ((api.androidx.constraintlayout.motion.widget.KeyPosition) self).mPercentWidth = Float.intBitsToFloat(i1);
        ((api.androidx.constraintlayout.motion.widget.KeyPosition) self).mPercentHeight = Float.intBitsToFloat(i1);
        ((api.androidx.constraintlayout.motion.widget.KeyPosition) self).mPercentX = Float.intBitsToFloat(i1);
        ((api.androidx.constraintlayout.motion.widget.KeyPosition) self).mPercentY = Float.intBitsToFloat(i1);
        ((api.androidx.constraintlayout.motion.widget.KeyPosition) self).mAltPercentX = Float.intBitsToFloat(i1);
        ((api.androidx.constraintlayout.motion.widget.KeyPosition) self).mAltPercentY = Float.intBitsToFloat(i1);
        ((api.androidx.constraintlayout.motion.widget.KeyPosition) self).mPositionType = i0;
        ((api.androidx.constraintlayout.motion.widget.KeyPosition) self).mCalculatedPositionX = Float.intBitsToFloat(i1);
        ((api.androidx.constraintlayout.motion.widget.KeyPosition) self).mCalculatedPositionY = Float.intBitsToFloat(i1);
        i0 = 2;
        ((api.androidx.constraintlayout.motion.widget.Key) self).mType = i0;
        return;
    }

    /** calcCartesianPosition(FFFF)V */
    public static void calcCartesianPosition(Object self, float arg1, float arg2, float arg3, float arg4) throws Throwable {
        int bits1 = Float.floatToRawIntBits(arg1);
        int bits2 = Float.floatToRawIntBits(arg2);
        int bits3 = Float.floatToRawIntBits(arg3);
        int bits4 = Float.floatToRawIntBits(arg4);
        Object o1 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    bits3 = Float.floatToRawIntBits(Float.intBitsToFloat(bits3) - Float.intBitsToFloat(bits1));
                    bits4 = Float.floatToRawIntBits(Float.intBitsToFloat(bits4) - Float.intBitsToFloat(bits2));
                    i0 = Float.floatToRawIntBits(((api.androidx.constraintlayout.motion.widget.KeyPosition) self).mPercentX);
                    i0 = api.java.lang.Float.isNaN(Float.intBitsToFloat(i0));
                    i1 = 0;
                    o1 = null;
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    i0 = i1;
                    block = 3; continue;
                case 2:
                    i0 = Float.floatToRawIntBits(((api.androidx.constraintlayout.motion.widget.KeyPosition) self).mPercentX);
                case 3:
                    i2 = Float.floatToRawIntBits(((api.androidx.constraintlayout.motion.widget.KeyPosition) self).mAltPercentY);
                    i2 = api.java.lang.Float.isNaN(Float.intBitsToFloat(i2));
                    if (i2 == 0) { block = 5; continue; }
                case 4:
                    i2 = i1;
                    block = 6; continue;
                case 5:
                    i2 = Float.floatToRawIntBits(((api.androidx.constraintlayout.motion.widget.KeyPosition) self).mAltPercentY);
                case 6:
                    i3 = Float.floatToRawIntBits(((api.androidx.constraintlayout.motion.widget.KeyPosition) self).mPercentY);
                    i3 = api.java.lang.Float.isNaN(Float.intBitsToFloat(i3));
                    if (i3 == 0) { block = 8; continue; }
                case 7:
                    i3 = i1;
                    block = 9; continue;
                case 8:
                    i3 = Float.floatToRawIntBits(((api.androidx.constraintlayout.motion.widget.KeyPosition) self).mPercentY);
                case 9:
                    i4 = Float.floatToRawIntBits(((api.androidx.constraintlayout.motion.widget.KeyPosition) self).mAltPercentX);
                    i4 = api.java.lang.Float.isNaN(Float.intBitsToFloat(i4));
                    if (i4 == 0) { block = 11; continue; }
                case 10:
                    block = 12; continue;
                case 11:
                    i1 = Float.floatToRawIntBits(((api.androidx.constraintlayout.motion.widget.KeyPosition) self).mAltPercentX);
                case 12:
                    i0 = Float.floatToRawIntBits(Float.intBitsToFloat(i0) * Float.intBitsToFloat(bits3));
                    bits1 = Float.floatToRawIntBits(Float.intBitsToFloat(bits1) + Float.intBitsToFloat(i0));
                    i1 = Float.floatToRawIntBits(Float.intBitsToFloat(i1) * Float.intBitsToFloat(bits4));
                    bits1 = Float.floatToRawIntBits(Float.intBitsToFloat(bits1) + Float.intBitsToFloat(i1));
                    bits1 = (int) Float.intBitsToFloat(bits1);
                    bits1 = Float.floatToRawIntBits((float) bits1);
                    ((api.androidx.constraintlayout.motion.widget.KeyPosition) self).mCalculatedPositionX = Float.intBitsToFloat(bits1);
                    bits3 = Float.floatToRawIntBits(Float.intBitsToFloat(bits3) * Float.intBitsToFloat(i2));
                    bits2 = Float.floatToRawIntBits(Float.intBitsToFloat(bits2) + Float.intBitsToFloat(bits3));
                    bits4 = Float.floatToRawIntBits(Float.intBitsToFloat(bits4) * Float.intBitsToFloat(i3));
                    bits2 = Float.floatToRawIntBits(Float.intBitsToFloat(bits2) + Float.intBitsToFloat(bits4));
                    bits1 = (int) Float.intBitsToFloat(bits2);
                    bits1 = Float.floatToRawIntBits((float) bits1);
                    ((api.androidx.constraintlayout.motion.widget.KeyPosition) self).mCalculatedPositionY = Float.intBitsToFloat(bits1);
                    return;
            }
        }
    }

    /** calcPathPosition(FFFF)V */
    public static void calcPathPosition(Object self, float arg1, float arg2, float arg3, float arg4) throws Throwable {
        int bits1 = Float.floatToRawIntBits(arg1);
        int bits2 = Float.floatToRawIntBits(arg2);
        int bits3 = Float.floatToRawIntBits(arg3);
        int bits4 = Float.floatToRawIntBits(arg4);
        int i0 = 0, i1 = 0, i2 = 0;
        bits3 = Float.floatToRawIntBits(Float.intBitsToFloat(bits3) - Float.intBitsToFloat(bits1));
        bits4 = Float.floatToRawIntBits(Float.intBitsToFloat(bits4) - Float.intBitsToFloat(bits2));
        i0 = Float.floatToRawIntBits(-Float.intBitsToFloat(bits4));
        i1 = Float.floatToRawIntBits(((api.androidx.constraintlayout.motion.widget.KeyPosition) self).mPercentX);
        i2 = Float.floatToRawIntBits(Float.intBitsToFloat(bits3) * Float.intBitsToFloat(i1));
        bits1 = Float.floatToRawIntBits(Float.intBitsToFloat(bits1) + Float.intBitsToFloat(i2));
        i2 = Float.floatToRawIntBits(((api.androidx.constraintlayout.motion.widget.KeyPosition) self).mPercentY);
        i0 = Float.floatToRawIntBits(Float.intBitsToFloat(i0) * Float.intBitsToFloat(i2));
        bits1 = Float.floatToRawIntBits(Float.intBitsToFloat(bits1) + Float.intBitsToFloat(i0));
        ((api.androidx.constraintlayout.motion.widget.KeyPosition) self).mCalculatedPositionX = Float.intBitsToFloat(bits1);
        bits4 = Float.floatToRawIntBits(Float.intBitsToFloat(bits4) * Float.intBitsToFloat(i1));
        bits2 = Float.floatToRawIntBits(Float.intBitsToFloat(bits2) + Float.intBitsToFloat(bits4));
        bits3 = Float.floatToRawIntBits(Float.intBitsToFloat(bits3) * Float.intBitsToFloat(i2));
        bits2 = Float.floatToRawIntBits(Float.intBitsToFloat(bits2) + Float.intBitsToFloat(bits3));
        ((api.androidx.constraintlayout.motion.widget.KeyPosition) self).mCalculatedPositionY = Float.intBitsToFloat(bits2);
        return;
    }

    /** calcScreenPosition(II)V */
    public static void calcScreenPosition(Object self, int arg1, int arg2) throws Throwable {
        Object o1 = null;
        int i0 = 0, i1 = 0;
        arg1 = Float.floatToRawIntBits((float) arg1);
        i0 = Float.floatToRawIntBits(((api.androidx.constraintlayout.motion.widget.KeyPosition) self).mPercentX);
        arg1 = Float.floatToRawIntBits(Float.intBitsToFloat(arg1) * Float.intBitsToFloat(i0));
        i1 = 0;
        o1 = null;
        i1 = Float.floatToRawIntBits((float) i1);
        arg1 = Float.floatToRawIntBits(Float.intBitsToFloat(arg1) + Float.intBitsToFloat(i1));
        ((api.androidx.constraintlayout.motion.widget.KeyPosition) self).mCalculatedPositionX = Float.intBitsToFloat(arg1);
        arg1 = Float.floatToRawIntBits((float) arg2);
        arg1 = Float.floatToRawIntBits(Float.intBitsToFloat(arg1) * Float.intBitsToFloat(i0));
        arg1 = Float.floatToRawIntBits(Float.intBitsToFloat(arg1) + Float.intBitsToFloat(i1));
        ((api.androidx.constraintlayout.motion.widget.KeyPosition) self).mCalculatedPositionY = Float.intBitsToFloat(arg1);
        return;
    }

    /** addValues(Ljava/util/HashMap;)V */
    public static void addValues(Object self, Object arg1) throws Throwable {
        return;
    }

    /** calcPosition(IIFFFF)V */
    public static void calcPosition(Object self, int arg1, int arg2, float arg3, float arg4, float arg5, float arg6) throws Throwable {
        int bits3 = Float.floatToRawIntBits(arg3);
        int bits4 = Float.floatToRawIntBits(arg4);
        int bits5 = Float.floatToRawIntBits(arg5);
        int bits6 = Float.floatToRawIntBits(arg6);
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.androidx.constraintlayout.motion.widget.KeyPosition) self).mPositionType;
                    i1 = 1;
                    if (i0 == i1) { block = 4; continue; }
                case 1:
                    i1 = 2;
                    if (i0 == i1) { block = 3; continue; }
                case 2:
                    ((api.androidx.constraintlayout.motion.widget.KeyPosition) self).calcCartesianPosition(Float.intBitsToFloat(bits3), Float.intBitsToFloat(bits4), Float.intBitsToFloat(bits5), Float.intBitsToFloat(bits6));
                    return;
                case 3:
                    ((api.androidx.constraintlayout.motion.widget.KeyPosition) self).calcScreenPosition(arg1, arg2);
                    return;
                case 4:
                    ((api.androidx.constraintlayout.motion.widget.KeyPosition) self).calcPathPosition(Float.intBitsToFloat(bits3), Float.intBitsToFloat(bits4), Float.intBitsToFloat(bits5), Float.intBitsToFloat(bits6));
                    return;
            }
        }
    }

    /** clone()Landroidx/constraintlayout/motion/widget/Key; */
    public static Object $clone(Object self) throws Throwable {
        Object o0 = null;
        o0 = api.androidx.constraintlayout.motion.widget.KeyPosition.$allocate();
        ((api.androidx.constraintlayout.motion.widget.KeyPosition) o0).$init();
        o0 = ((api.androidx.constraintlayout.motion.widget.KeyPosition) o0).copy(self);
        return o0;
    }

    /** clone()Ljava/lang/Object; */
    public static Object $clone$2(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.constraintlayout.motion.widget.KeyPosition) self).$clone();
        return o0;
    }

    /** copy(Landroidx/constraintlayout/motion/widget/Key;)Landroidx/constraintlayout/motion/widget/Key; */
    public static Object copy(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA1 = 0;
        ((api.androidx.constraintlayout.motion.widget.Key) self).$parent$copy(arg1);
        arg1 = bridge.Runtime.cast(arg1, api.androidx.constraintlayout.motion.widget.KeyPosition.class);
        o0 = ((api.androidx.constraintlayout.motion.widget.KeyPosition) arg1).mTransitionEasing;
        ((api.androidx.constraintlayout.motion.widget.KeyPosition) self).mTransitionEasing = o0;
        i0 = ((api.androidx.constraintlayout.motion.widget.KeyPosition) arg1).mPathMotionArc;
        ((api.androidx.constraintlayout.motion.widget.KeyPosition) self).mPathMotionArc = i0;
        i0 = ((api.androidx.constraintlayout.motion.widget.KeyPosition) arg1).mDrawPath;
        ((api.androidx.constraintlayout.motion.widget.KeyPosition) self).mDrawPath = i0;
        i0 = Float.floatToRawIntBits(((api.androidx.constraintlayout.motion.widget.KeyPosition) arg1).mPercentWidth);
        ((api.androidx.constraintlayout.motion.widget.KeyPosition) self).mPercentWidth = Float.intBitsToFloat(i0);
        i0 = 0x7fc00000;
        ((api.androidx.constraintlayout.motion.widget.KeyPosition) self).mPercentHeight = Float.intBitsToFloat(i0);
        i0 = Float.floatToRawIntBits(((api.androidx.constraintlayout.motion.widget.KeyPosition) arg1).mPercentX);
        ((api.androidx.constraintlayout.motion.widget.KeyPosition) self).mPercentX = Float.intBitsToFloat(i0);
        i0 = Float.floatToRawIntBits(((api.androidx.constraintlayout.motion.widget.KeyPosition) arg1).mPercentY);
        ((api.androidx.constraintlayout.motion.widget.KeyPosition) self).mPercentY = Float.intBitsToFloat(i0);
        i0 = Float.floatToRawIntBits(((api.androidx.constraintlayout.motion.widget.KeyPosition) arg1).mAltPercentX);
        ((api.androidx.constraintlayout.motion.widget.KeyPosition) self).mAltPercentX = Float.intBitsToFloat(i0);
        i0 = Float.floatToRawIntBits(((api.androidx.constraintlayout.motion.widget.KeyPosition) arg1).mAltPercentY);
        ((api.androidx.constraintlayout.motion.widget.KeyPosition) self).mAltPercentY = Float.intBitsToFloat(i0);
        i0 = Float.floatToRawIntBits(((api.androidx.constraintlayout.motion.widget.KeyPosition) arg1).mCalculatedPositionX);
        ((api.androidx.constraintlayout.motion.widget.KeyPosition) self).mCalculatedPositionX = Float.intBitsToFloat(i0);
        iA1 = Float.floatToRawIntBits(((api.androidx.constraintlayout.motion.widget.KeyPosition) arg1).mCalculatedPositionY);
        ((api.androidx.constraintlayout.motion.widget.KeyPosition) self).mCalculatedPositionY = Float.intBitsToFloat(iA1);
        return self;
    }

    /** getPositionX()F */
    public static float getPositionX(Object self) throws Throwable {
        int i0 = 0;
        i0 = Float.floatToRawIntBits(((api.androidx.constraintlayout.motion.widget.KeyPosition) self).mCalculatedPositionX);
        return Float.intBitsToFloat(i0);
    }

    /** getPositionY()F */
    public static float getPositionY(Object self) throws Throwable {
        int i0 = 0;
        i0 = Float.floatToRawIntBits(((api.androidx.constraintlayout.motion.widget.KeyPosition) self).mCalculatedPositionY);
        return Float.intBitsToFloat(i0);
    }

    /** intersects(IILandroid/graphics/RectF;Landroid/graphics/RectF;FF)Z */
    public static int intersects(Object self, int arg1, int arg2, Object arg3, Object arg4, float arg5, float arg6) throws Throwable {
        int bits5 = Float.floatToRawIntBits(arg5);
        int bits6 = Float.floatToRawIntBits(arg6);
        Object o0 = null, oA1 = null;
        int i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i3 = Float.floatToRawIntBits(((api.android.graphics.RectF) arg3).centerX());
                    i4 = Float.floatToRawIntBits(((api.android.graphics.RectF) arg3).centerY());
                    i5 = Float.floatToRawIntBits(((api.android.graphics.RectF) arg4).centerX());
                    i6 = Float.floatToRawIntBits(((api.android.graphics.RectF) arg4).centerY());
                    o0 = self;
                    i1 = arg1;
                    i2 = arg2;
                    ((api.androidx.constraintlayout.motion.widget.KeyPosition) o0).calcPosition(i1, i2, Float.intBitsToFloat(i3), Float.intBitsToFloat(i4), Float.intBitsToFloat(i5), Float.intBitsToFloat(i6));
                    arg1 = Float.floatToRawIntBits(((api.androidx.constraintlayout.motion.widget.KeyPosition) self).mCalculatedPositionX);
                    bits5 = Float.floatToRawIntBits(Float.intBitsToFloat(bits5) - Float.intBitsToFloat(arg1));
                    arg1 = Float.floatToRawIntBits(api.java.lang.Math.abs(Float.intBitsToFloat(bits5)));
                    arg2 = 0x41a00000;
                    arg1 = bridge.Runtime.cmpg(Float.intBitsToFloat(arg1), Float.intBitsToFloat(arg2));
                    if (arg1 >= 0) { block = 3; continue; }
                case 1:
                    arg1 = Float.floatToRawIntBits(((api.androidx.constraintlayout.motion.widget.KeyPosition) self).mCalculatedPositionY);
                    bits6 = Float.floatToRawIntBits(Float.intBitsToFloat(bits6) - Float.intBitsToFloat(arg1));
                    arg1 = Float.floatToRawIntBits(api.java.lang.Math.abs(Float.intBitsToFloat(bits6)));
                    arg1 = bridge.Runtime.cmpg(Float.intBitsToFloat(arg1), Float.intBitsToFloat(arg2));
                    if (arg1 >= 0) { block = 3; continue; }
                case 2:
                    arg1 = 1;
                    return arg1;
                case 3:
                    arg1 = 0;
                    oA1 = null;
                    return arg1;
            }
        }
    }

    /** load(Landroid/content/Context;Landroid/util/AttributeSet;)V */
    public static void load(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        o0 = api.androidx.constraintlayout.widget.R$styleable.KeyPosition;
        arg1 = ((api.android.content.Context) arg1).obtainStyledAttributes(arg2, o0);
        api.androidx.constraintlayout.motion.widget.KeyPosition$Loader.access$000(self, arg1);
        return;
    }

    /** positionAttributes(Landroid/view/View;Landroid/graphics/RectF;Landroid/graphics/RectF;FF[Ljava/lang/String;[F)V */
    public static void positionAttributes(Object self, Object arg1, Object arg2, Object arg3, float arg4, float arg5, Object arg6, Object arg7) throws Throwable {
        int bits4 = Float.floatToRawIntBits(arg4);
        int bits5 = Float.floatToRawIntBits(arg5);
        Object o0 = null, o1 = null, o2 = null, o5 = null, o6 = null;
        int i0 = 0, i1 = 0, i3 = 0, i4 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.androidx.constraintlayout.motion.widget.KeyPosition) self).mPositionType;
                    i1 = 1;
                    if (i0 == i1) { block = 4; continue; }
                case 1:
                    i1 = 2;
                    if (i0 == i1) { block = 3; continue; }
                case 2:
                    o0 = self;
                    o1 = arg2;
                    o2 = arg3;
                    i3 = bits4;
                    i4 = bits5;
                    o5 = arg6;
                    o6 = arg7;
                    ((api.androidx.constraintlayout.motion.widget.KeyPosition) o0).positionCartAttributes(o1, o2, Float.intBitsToFloat(i3), Float.intBitsToFloat(i4), o5, o6);
                    return;
                case 3:
                    ((api.androidx.constraintlayout.motion.widget.KeyPosition) self).positionScreenAttributes(arg1, arg2, arg3, Float.intBitsToFloat(bits4), Float.intBitsToFloat(bits5), arg6, arg7);
                    return;
                case 4:
                    o0 = self;
                    o1 = arg2;
                    o2 = arg3;
                    i3 = bits4;
                    i4 = bits5;
                    o5 = arg6;
                    o6 = arg7;
                    ((api.androidx.constraintlayout.motion.widget.KeyPosition) o0).positionPathAttributes(o1, o2, Float.intBitsToFloat(i3), Float.intBitsToFloat(i4), o5, o6);
                    return;
            }
        }
    }

    /** positionCartAttributes(Landroid/graphics/RectF;Landroid/graphics/RectF;FF[Ljava/lang/String;[F)V */
    public static void positionCartAttributes(Object self, Object arg1, Object arg2, float arg3, float arg4, Object arg5, Object arg6) throws Throwable {
        int bits3 = Float.floatToRawIntBits(arg3);
        int bits4 = Float.floatToRawIntBits(arg4);
        Object o2 = null, o3 = null, o4 = null, oA3 = null;
        int i0 = 0, i1 = 0, i2 = 0, i5 = 0, iA1 = 0, iA2 = 0, iA5 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = Float.floatToRawIntBits(((api.android.graphics.RectF) arg1).centerX());
                    iA1 = Float.floatToRawIntBits(((api.android.graphics.RectF) arg1).centerY());
                    i1 = Float.floatToRawIntBits(((api.android.graphics.RectF) arg2).centerX());
                    iA2 = Float.floatToRawIntBits(((api.android.graphics.RectF) arg2).centerY());
                    i1 = Float.floatToRawIntBits(Float.intBitsToFloat(i1) - Float.intBitsToFloat(i0));
                    iA2 = Float.floatToRawIntBits(Float.intBitsToFloat(iA2) - Float.intBitsToFloat(iA1));
                    i2 = 0;
                    o2 = null;
                    o3 = ((Object[]) arg5)[i2];
                    o4 = "percentX";
                    i5 = 1;
                    if (o3 == null) { block = 4; continue; }
                case 1:
                    iA5 = ((api.java.lang.String) o4).$equals(o3);
                    if (iA5 == 0) { block = 3; continue; }
                case 2:
                    bits3 = Float.floatToRawIntBits(Float.intBitsToFloat(bits3) - Float.intBitsToFloat(i0));
                    bits3 = Float.floatToRawIntBits(Float.intBitsToFloat(bits3) / Float.intBitsToFloat(i1));
                    ((float[]) arg6)[i2] = Float.intBitsToFloat(bits3);
                    bits4 = Float.floatToRawIntBits(Float.intBitsToFloat(bits4) - Float.intBitsToFloat(iA1));
                    bits4 = Float.floatToRawIntBits(Float.intBitsToFloat(bits4) / Float.intBitsToFloat(iA2));
                    ((float[]) arg6)[i5] = Float.intBitsToFloat(bits4);
                    block = 5; continue;
                case 3:
                    bits3 = Float.floatToRawIntBits(Float.intBitsToFloat(bits3) - Float.intBitsToFloat(i0));
                    bits3 = Float.floatToRawIntBits(Float.intBitsToFloat(bits3) / Float.intBitsToFloat(i1));
                    ((float[]) arg6)[i5] = Float.intBitsToFloat(bits3);
                    bits4 = Float.floatToRawIntBits(Float.intBitsToFloat(bits4) - Float.intBitsToFloat(iA1));
                    bits4 = Float.floatToRawIntBits(Float.intBitsToFloat(bits4) / Float.intBitsToFloat(iA2));
                    ((float[]) arg6)[i2] = Float.intBitsToFloat(bits4);
                    block = 5; continue;
                case 4:
                    ((Object[]) arg5)[i2] = o4;
                    bits3 = Float.floatToRawIntBits(Float.intBitsToFloat(bits3) - Float.intBitsToFloat(i0));
                    bits3 = Float.floatToRawIntBits(Float.intBitsToFloat(bits3) / Float.intBitsToFloat(i1));
                    ((float[]) arg6)[i2] = Float.intBitsToFloat(bits3);
                    oA3 = "percentY";
                    ((Object[]) arg5)[i5] = oA3;
                    bits4 = Float.floatToRawIntBits(Float.intBitsToFloat(bits4) - Float.intBitsToFloat(iA1));
                    bits4 = Float.floatToRawIntBits(Float.intBitsToFloat(bits4) / Float.intBitsToFloat(iA2));
                    ((float[]) arg6)[i5] = Float.intBitsToFloat(bits4);
                case 5:
                    return;
            }
        }
    }

    /** positionPathAttributes(Landroid/graphics/RectF;Landroid/graphics/RectF;FF[Ljava/lang/String;[F)V */
    public static void positionPathAttributes(Object self, Object arg1, Object arg2, float arg3, float arg4, Object arg5, Object arg6) throws Throwable {
        int bits3 = Float.floatToRawIntBits(arg3);
        int bits4 = Float.floatToRawIntBits(arg4);
        Object o5 = null, oA3 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, iA1 = 0, iA2 = 0;
        long l2 = 0L, l3 = 0L, l4 = 0L, l5 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = Float.floatToRawIntBits(((api.android.graphics.RectF) arg1).centerX());
                    iA1 = Float.floatToRawIntBits(((api.android.graphics.RectF) arg1).centerY());
                    i1 = Float.floatToRawIntBits(((api.android.graphics.RectF) arg2).centerX());
                    iA2 = Float.floatToRawIntBits(((api.android.graphics.RectF) arg2).centerY());
                    i1 = Float.floatToRawIntBits(Float.intBitsToFloat(i1) - Float.intBitsToFloat(i0));
                    iA2 = Float.floatToRawIntBits(Float.intBitsToFloat(iA2) - Float.intBitsToFloat(iA1));
                    l2 = Double.doubleToRawLongBits((double) Float.intBitsToFloat(i1));
                    l4 = Double.doubleToRawLongBits((double) Float.intBitsToFloat(iA2));
                    l2 = Double.doubleToRawLongBits(api.java.lang.Math.hypot(Double.longBitsToDouble(l2), Double.longBitsToDouble(l4)));
                    i2 = Float.floatToRawIntBits((float) Double.longBitsToDouble(l2));
                    l3 = Double.doubleToRawLongBits((double) Float.intBitsToFloat(i2));
                    l5 = 4547007122018943789L;
                    i3 = bridge.Runtime.cmpg(Double.longBitsToDouble(l3), Double.longBitsToDouble(l5));
                    i4 = 1;
                    i5 = 0;
                    o5 = null;
                    if (i3 >= 0) { block = 2; continue; }
                case 1:
                    arg1 = api.java.lang.System.out;
                    arg2 = "distance ~ 0";
                    ((api.java.io.PrintStream) arg1).println(arg2);
                    iA1 = 0;
                    arg1 = null;
                    ((float[]) arg6)[i5] = Float.intBitsToFloat(iA1);
                    ((float[]) arg6)[i4] = Float.intBitsToFloat(iA1);
                    return;
                case 2:
                    i1 = Float.floatToRawIntBits(Float.intBitsToFloat(i1) / Float.intBitsToFloat(i2));
                    iA2 = Float.floatToRawIntBits(Float.intBitsToFloat(iA2) / Float.intBitsToFloat(i2));
                    bits4 = Float.floatToRawIntBits(Float.intBitsToFloat(bits4) - Float.intBitsToFloat(iA1));
                    iA1 = Float.floatToRawIntBits(Float.intBitsToFloat(i1) * Float.intBitsToFloat(bits4));
                    bits3 = Float.floatToRawIntBits(Float.intBitsToFloat(bits3) - Float.intBitsToFloat(i0));
                    i0 = Float.floatToRawIntBits(Float.intBitsToFloat(bits3) * Float.intBitsToFloat(iA2));
                    iA1 = Float.floatToRawIntBits(Float.intBitsToFloat(iA1) - Float.intBitsToFloat(i0));
                    iA1 = Float.floatToRawIntBits(Float.intBitsToFloat(iA1) / Float.intBitsToFloat(i2));
                    i1 = Float.floatToRawIntBits(Float.intBitsToFloat(i1) * Float.intBitsToFloat(bits3));
                    iA2 = Float.floatToRawIntBits(Float.intBitsToFloat(iA2) * Float.intBitsToFloat(bits4));
                    i1 = Float.floatToRawIntBits(Float.intBitsToFloat(i1) + Float.intBitsToFloat(iA2));
                    i1 = Float.floatToRawIntBits(Float.intBitsToFloat(i1) / Float.intBitsToFloat(i2));
                    arg2 = ((Object[]) arg5)[i5];
                    oA3 = "percentX";
                    if (arg2 == null) { block = 5; continue; }
                case 3:
                    iA2 = ((api.java.lang.String) oA3).$equals(arg2);
                    if (iA2 == 0) { block = 6; continue; }
                case 4:
                    ((float[]) arg6)[i5] = Float.intBitsToFloat(i1);
                    ((float[]) arg6)[i4] = Float.intBitsToFloat(iA1);
                    block = 6; continue;
                case 5:
                    ((Object[]) arg5)[i5] = oA3;
                    arg2 = "percentY";
                    ((Object[]) arg5)[i4] = arg2;
                    ((float[]) arg6)[i5] = Float.intBitsToFloat(i1);
                    ((float[]) arg6)[i4] = Float.intBitsToFloat(iA1);
                case 6:
                    return;
            }
        }
    }

    /** positionScreenAttributes(Landroid/view/View;Landroid/graphics/RectF;Landroid/graphics/RectF;FF[Ljava/lang/String;[F)V */
    public static void positionScreenAttributes(Object self, Object arg1, Object arg2, Object arg3, float arg4, float arg5, Object arg6, Object arg7) throws Throwable {
        int bits4 = Float.floatToRawIntBits(arg4);
        int bits5 = Float.floatToRawIntBits(arg5);
        Object o0 = null, o1 = null;
        int i2 = 0, iA1 = 0, iA2 = 0, iA3 = 0, iA6 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.android.graphics.RectF) arg2).centerX();
                    ((api.android.graphics.RectF) arg2).centerY();
                    ((api.android.graphics.RectF) arg3).centerX();
                    ((api.android.graphics.RectF) arg3).centerY();
                    arg1 = ((api.android.view.View) arg1).getParent();
                    arg1 = bridge.Runtime.cast(arg1, api.android.view.ViewGroup.class);
                    iA2 = ((api.android.view.View) arg1).getWidth();
                    iA1 = ((api.android.view.View) arg1).getHeight();
                    iA3 = 0;
                    arg3 = null;
                    o0 = ((Object[]) arg6)[iA3];
                    o1 = "percentX";
                    i2 = 1;
                    if (o0 == null) { block = 4; continue; }
                case 1:
                    iA6 = ((api.java.lang.String) o1).$equals(o0);
                    if (iA6 == 0) { block = 3; continue; }
                case 2:
                    iA2 = Float.floatToRawIntBits((float) iA2);
                    bits4 = Float.floatToRawIntBits(Float.intBitsToFloat(bits4) / Float.intBitsToFloat(iA2));
                    ((float[]) arg7)[iA3] = Float.intBitsToFloat(bits4);
                    iA1 = Float.floatToRawIntBits((float) iA1);
                    bits5 = Float.floatToRawIntBits(Float.intBitsToFloat(bits5) / Float.intBitsToFloat(iA1));
                    ((float[]) arg7)[i2] = Float.intBitsToFloat(bits5);
                    block = 5; continue;
                case 3:
                    iA2 = Float.floatToRawIntBits((float) iA2);
                    bits4 = Float.floatToRawIntBits(Float.intBitsToFloat(bits4) / Float.intBitsToFloat(iA2));
                    ((float[]) arg7)[i2] = Float.intBitsToFloat(bits4);
                    iA1 = Float.floatToRawIntBits((float) iA1);
                    bits5 = Float.floatToRawIntBits(Float.intBitsToFloat(bits5) / Float.intBitsToFloat(iA1));
                    ((float[]) arg7)[iA3] = Float.intBitsToFloat(bits5);
                    block = 5; continue;
                case 4:
                    ((Object[]) arg6)[iA3] = o1;
                    iA2 = Float.floatToRawIntBits((float) iA2);
                    bits4 = Float.floatToRawIntBits(Float.intBitsToFloat(bits4) / Float.intBitsToFloat(iA2));
                    ((float[]) arg7)[iA3] = Float.intBitsToFloat(bits4);
                    arg2 = "percentY";
                    ((Object[]) arg6)[i2] = arg2;
                    iA1 = Float.floatToRawIntBits((float) iA1);
                    bits5 = Float.floatToRawIntBits(Float.intBitsToFloat(bits5) / Float.intBitsToFloat(iA1));
                    ((float[]) arg7)[i2] = Float.intBitsToFloat(bits5);
                case 5:
                    return;
            }
        }
    }

    /** setType(I)V */
    public static void setType(Object self, int arg1) throws Throwable {
        ((api.androidx.constraintlayout.motion.widget.KeyPosition) self).mPositionType = arg1;
        return;
    }

    /** setValue(Ljava/lang/String;Ljava/lang/Object;)V */
    public static void setValue(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.java.lang.String) arg1).$hashCode();
                    i0 = ((api.java.lang.String) arg1).$hashCode();
                    i1 = -1;
                    switch (i0) {
                        case -1812823328: block = 20; continue;
                        case -1127236479: block = 17; continue;
                        case -1017587252: block = 14; continue;
                        case -827014263: block = 11; continue;
                        case -200259324: block = 8; continue;
                        case 428090547: block = 5; continue;
                        case 428090548: block = 2; continue;
                    }
                case 1:
                    block = 23; continue;
                case 2:
                    o0 = "percentY";
                    iA1 = ((api.java.lang.String) arg1).$equals(o0);
                    if (iA1 != 0) { block = 4; continue; }
                case 3:
                    block = 23; continue;
                case 4:
                    i1 = 6;
                    block = 23; continue;
                case 5:
                    o0 = "percentX";
                    iA1 = ((api.java.lang.String) arg1).$equals(o0);
                    if (iA1 != 0) { block = 7; continue; }
                case 6:
                    block = 23; continue;
                case 7:
                    i1 = 5;
                    block = 23; continue;
                case 8:
                    o0 = "sizePercent";
                    iA1 = ((api.java.lang.String) arg1).$equals(o0);
                    if (iA1 != 0) { block = 10; continue; }
                case 9:
                    block = 23; continue;
                case 10:
                    i1 = 4;
                    block = 23; continue;
                case 11:
                    o0 = "drawPath";
                    iA1 = ((api.java.lang.String) arg1).$equals(o0);
                    if (iA1 != 0) { block = 13; continue; }
                case 12:
                    block = 23; continue;
                case 13:
                    i1 = 3;
                    block = 23; continue;
                case 14:
                    o0 = "percentHeight";
                    iA1 = ((api.java.lang.String) arg1).$equals(o0);
                    if (iA1 != 0) { block = 16; continue; }
                case 15:
                    block = 23; continue;
                case 16:
                    i1 = 2;
                    block = 23; continue;
                case 17:
                    o0 = "percentWidth";
                    iA1 = ((api.java.lang.String) arg1).$equals(o0);
                    if (iA1 != 0) { block = 19; continue; }
                case 18:
                    block = 23; continue;
                case 19:
                    i1 = 1;
                    block = 23; continue;
                case 20:
                    o0 = "transitionEasing";
                    iA1 = ((api.java.lang.String) arg1).$equals(o0);
                    if (iA1 != 0) { block = 22; continue; }
                case 21:
                    block = 23; continue;
                case 22:
                    i1 = 0;
                    o1 = null;
                case 23:
                    switch (i1) {
                        case 0: block = 31; continue;
                        case 1: block = 30; continue;
                        case 2: block = 29; continue;
                        case 3: block = 28; continue;
                        case 4: block = 27; continue;
                        case 5: block = 26; continue;
                        case 6: block = 25; continue;
                    }
                case 24:
                    block = 32; continue;
                case 25:
                    iA1 = Float.floatToRawIntBits(((api.androidx.constraintlayout.motion.widget.Key) self).toFloat(arg2));
                    ((api.androidx.constraintlayout.motion.widget.KeyPosition) self).mPercentY = Float.intBitsToFloat(iA1);
                    block = 32; continue;
                case 26:
                    iA1 = Float.floatToRawIntBits(((api.androidx.constraintlayout.motion.widget.Key) self).toFloat(arg2));
                    ((api.androidx.constraintlayout.motion.widget.KeyPosition) self).mPercentX = Float.intBitsToFloat(iA1);
                    block = 32; continue;
                case 27:
                    iA1 = Float.floatToRawIntBits(((api.androidx.constraintlayout.motion.widget.Key) self).toFloat(arg2));
                    ((api.androidx.constraintlayout.motion.widget.KeyPosition) self).mPercentWidth = Float.intBitsToFloat(iA1);
                    ((api.androidx.constraintlayout.motion.widget.KeyPosition) self).mPercentHeight = Float.intBitsToFloat(iA1);
                    block = 32; continue;
                case 28:
                    iA1 = ((api.androidx.constraintlayout.motion.widget.Key) self).toInt(arg2);
                    ((api.androidx.constraintlayout.motion.widget.KeyPosition) self).mDrawPath = iA1;
                    block = 32; continue;
                case 29:
                    iA1 = Float.floatToRawIntBits(((api.androidx.constraintlayout.motion.widget.Key) self).toFloat(arg2));
                    ((api.androidx.constraintlayout.motion.widget.KeyPosition) self).mPercentHeight = Float.intBitsToFloat(iA1);
                    block = 32; continue;
                case 30:
                    iA1 = Float.floatToRawIntBits(((api.androidx.constraintlayout.motion.widget.Key) self).toFloat(arg2));
                    ((api.androidx.constraintlayout.motion.widget.KeyPosition) self).mPercentWidth = Float.intBitsToFloat(iA1);
                    block = 32; continue;
                case 31:
                    arg1 = ((api.java.lang.Object) arg2).$toString();
                    ((api.androidx.constraintlayout.motion.widget.KeyPosition) self).mTransitionEasing = arg1;
                case 32:
                    return;
            }
        }
    }
}
