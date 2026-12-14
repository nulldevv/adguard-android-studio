package lowered.androidx.constraintlayout.core.motion;

/** androidx.constraintlayout.core.motion.CustomVariable */
public final class CustomVariable {
    public static final String TAG = "TransitionLayout";
    public boolean mBooleanValue;
    public float mFloatValue;
    public int mIntegerValue;
    public String mName;
    public String mStringValue;
    public int mType;

    /** <init>(Landroidx/constraintlayout/core/motion/CustomVariable;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA1 = 0;
        ((api.java.lang.Object) self).$init();
        i0 = -2147483648;
        ((api.androidx.constraintlayout.core.motion.CustomVariable) self).mIntegerValue = i0;
        i0 = 0x7fc00000;
        ((api.androidx.constraintlayout.core.motion.CustomVariable) self).mFloatValue = Float.intBitsToFloat(i0);
        i0 = 0;
        o0 = null;
        ((api.androidx.constraintlayout.core.motion.CustomVariable) self).mStringValue = o0;
        o0 = ((api.androidx.constraintlayout.core.motion.CustomVariable) arg1).mName;
        ((api.androidx.constraintlayout.core.motion.CustomVariable) self).mName = o0;
        i0 = ((api.androidx.constraintlayout.core.motion.CustomVariable) arg1).mType;
        ((api.androidx.constraintlayout.core.motion.CustomVariable) self).mType = i0;
        i0 = ((api.androidx.constraintlayout.core.motion.CustomVariable) arg1).mIntegerValue;
        ((api.androidx.constraintlayout.core.motion.CustomVariable) self).mIntegerValue = i0;
        i0 = Float.floatToRawIntBits(((api.androidx.constraintlayout.core.motion.CustomVariable) arg1).mFloatValue);
        ((api.androidx.constraintlayout.core.motion.CustomVariable) self).mFloatValue = Float.intBitsToFloat(i0);
        o0 = ((api.androidx.constraintlayout.core.motion.CustomVariable) arg1).mStringValue;
        ((api.androidx.constraintlayout.core.motion.CustomVariable) self).mStringValue = o0;
        iA1 = ((api.androidx.constraintlayout.core.motion.CustomVariable) arg1).mBooleanValue;
        ((api.androidx.constraintlayout.core.motion.CustomVariable) self).mBooleanValue = iA1;
        return;
    }

    /** <init>(Landroidx/constraintlayout/core/motion/CustomVariable;Ljava/lang/Object;)V */
    public static void initialize$2(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA1 = 0;
        ((api.java.lang.Object) self).$init();
        i0 = -2147483648;
        ((api.androidx.constraintlayout.core.motion.CustomVariable) self).mIntegerValue = i0;
        i0 = 0x7fc00000;
        ((api.androidx.constraintlayout.core.motion.CustomVariable) self).mFloatValue = Float.intBitsToFloat(i0);
        i0 = 0;
        o0 = null;
        ((api.androidx.constraintlayout.core.motion.CustomVariable) self).mStringValue = o0;
        o0 = ((api.androidx.constraintlayout.core.motion.CustomVariable) arg1).mName;
        ((api.androidx.constraintlayout.core.motion.CustomVariable) self).mName = o0;
        iA1 = ((api.androidx.constraintlayout.core.motion.CustomVariable) arg1).mType;
        ((api.androidx.constraintlayout.core.motion.CustomVariable) self).mType = iA1;
        ((api.androidx.constraintlayout.core.motion.CustomVariable) self).setValue(arg2);
        return;
    }

    /** <init>(Ljava/lang/String;I)V */
    public static void initialize$3(Object self, Object arg1, int arg2) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        ((api.java.lang.Object) self).$init();
        i0 = -2147483648;
        ((api.androidx.constraintlayout.core.motion.CustomVariable) self).mIntegerValue = i0;
        i0 = 0x7fc00000;
        ((api.androidx.constraintlayout.core.motion.CustomVariable) self).mFloatValue = Float.intBitsToFloat(i0);
        i0 = 0;
        o0 = null;
        ((api.androidx.constraintlayout.core.motion.CustomVariable) self).mStringValue = o0;
        ((api.androidx.constraintlayout.core.motion.CustomVariable) self).mName = arg1;
        ((api.androidx.constraintlayout.core.motion.CustomVariable) self).mType = arg2;
        return;
    }

    /** <init>(Ljava/lang/String;IF)V */
    public static void initialize$4(Object self, Object arg1, int arg2, float arg3) throws Throwable {
        int bits3 = Float.floatToRawIntBits(arg3);
        Object o0 = null;
        int i0 = 0;
        ((api.java.lang.Object) self).$init();
        i0 = -2147483648;
        ((api.androidx.constraintlayout.core.motion.CustomVariable) self).mIntegerValue = i0;
        i0 = 0;
        o0 = null;
        ((api.androidx.constraintlayout.core.motion.CustomVariable) self).mStringValue = o0;
        ((api.androidx.constraintlayout.core.motion.CustomVariable) self).mName = arg1;
        ((api.androidx.constraintlayout.core.motion.CustomVariable) self).mType = arg2;
        ((api.androidx.constraintlayout.core.motion.CustomVariable) self).mFloatValue = Float.intBitsToFloat(bits3);
        return;
    }

    /** <init>(Ljava/lang/String;II)V */
    public static void initialize$5(Object self, Object arg1, int arg2, int arg3) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.java.lang.Object) self).$init();
                    i0 = -2147483648;
                    ((api.androidx.constraintlayout.core.motion.CustomVariable) self).mIntegerValue = i0;
                    i0 = 0x7fc00000;
                    ((api.androidx.constraintlayout.core.motion.CustomVariable) self).mFloatValue = Float.intBitsToFloat(i0);
                    i0 = 0;
                    o0 = null;
                    ((api.androidx.constraintlayout.core.motion.CustomVariable) self).mStringValue = o0;
                    ((api.androidx.constraintlayout.core.motion.CustomVariable) self).mName = arg1;
                    ((api.androidx.constraintlayout.core.motion.CustomVariable) self).mType = arg2;
                    iA1 = 901;
                    if (arg2 != iA1) { block = 2; continue; }
                case 1:
                    iA1 = Float.floatToRawIntBits((float) arg3);
                    ((api.androidx.constraintlayout.core.motion.CustomVariable) self).mFloatValue = Float.intBitsToFloat(iA1);
                    block = 3; continue;
                case 2:
                    ((api.androidx.constraintlayout.core.motion.CustomVariable) self).mIntegerValue = arg3;
                case 3:
                    return;
            }
        }
    }

    /** <init>(Ljava/lang/String;ILjava/lang/Object;)V */
    public static void initialize$6(Object self, Object arg1, int arg2, Object arg3) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        ((api.java.lang.Object) self).$init();
        i0 = -2147483648;
        ((api.androidx.constraintlayout.core.motion.CustomVariable) self).mIntegerValue = i0;
        i0 = 0x7fc00000;
        ((api.androidx.constraintlayout.core.motion.CustomVariable) self).mFloatValue = Float.intBitsToFloat(i0);
        i0 = 0;
        o0 = null;
        ((api.androidx.constraintlayout.core.motion.CustomVariable) self).mStringValue = o0;
        ((api.androidx.constraintlayout.core.motion.CustomVariable) self).mName = arg1;
        ((api.androidx.constraintlayout.core.motion.CustomVariable) self).mType = arg2;
        ((api.androidx.constraintlayout.core.motion.CustomVariable) self).setValue(arg3);
        return;
    }

    /** <init>(Ljava/lang/String;ILjava/lang/String;)V */
    public static void initialize$7(Object self, Object arg1, int arg2, Object arg3) throws Throwable {
        int i0 = 0;
        ((api.java.lang.Object) self).$init();
        i0 = -2147483648;
        ((api.androidx.constraintlayout.core.motion.CustomVariable) self).mIntegerValue = i0;
        i0 = 0x7fc00000;
        ((api.androidx.constraintlayout.core.motion.CustomVariable) self).mFloatValue = Float.intBitsToFloat(i0);
        ((api.androidx.constraintlayout.core.motion.CustomVariable) self).mName = arg1;
        ((api.androidx.constraintlayout.core.motion.CustomVariable) self).mType = arg2;
        ((api.androidx.constraintlayout.core.motion.CustomVariable) self).mStringValue = arg3;
        return;
    }

    /** <init>(Ljava/lang/String;IZ)V */
    public static void initialize$8(Object self, Object arg1, int arg2, int arg3) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        ((api.java.lang.Object) self).$init();
        i0 = -2147483648;
        ((api.androidx.constraintlayout.core.motion.CustomVariable) self).mIntegerValue = i0;
        i0 = 0x7fc00000;
        ((api.androidx.constraintlayout.core.motion.CustomVariable) self).mFloatValue = Float.intBitsToFloat(i0);
        i0 = 0;
        o0 = null;
        ((api.androidx.constraintlayout.core.motion.CustomVariable) self).mStringValue = o0;
        ((api.androidx.constraintlayout.core.motion.CustomVariable) self).mName = arg1;
        ((api.androidx.constraintlayout.core.motion.CustomVariable) self).mType = arg2;
        ((api.androidx.constraintlayout.core.motion.CustomVariable) self).mBooleanValue = arg3;
        return;
    }

    /** clamp(I)I */
    public static int clamp(int arg1) throws Throwable {
        int i0 = 0;
        i0 = arg1 >> 31;
        i0 = ~i0;
        arg1 = arg1 & i0;
        arg1 = arg1 + -255;
        i0 = arg1 >> 31;
        arg1 = arg1 & i0;
        arg1 = arg1 + 255;
        return arg1;
    }

    /** colorString(I)Ljava/lang/String; */
    public static Object colorString(int arg1) throws Throwable {
        Object o0 = null, o1 = null, oA0 = null;
        int i1 = 0;
        o0 = api.java.lang.StringBuilder.$allocate();
        ((api.java.lang.StringBuilder) o0).$init();
        o1 = "00000000";
        ((api.java.lang.StringBuilder) o0).append(o1);
        oA0 = api.java.lang.Integer.toHexString(arg1);
        ((api.java.lang.StringBuilder) o0).append(oA0);
        oA0 = ((api.java.lang.StringBuilder) o0).$toString();
        o0 = api.java.lang.StringBuilder.$allocate();
        ((api.java.lang.StringBuilder) o0).$init();
        o1 = "#";
        ((api.java.lang.StringBuilder) o0).append(o1);
        i1 = ((api.java.lang.String) oA0).length();
        i1 = i1 + -8;
        oA0 = ((api.java.lang.String) oA0).substring(i1);
        ((api.java.lang.StringBuilder) o0).append(oA0);
        oA0 = ((api.java.lang.StringBuilder) o0).$toString();
        return oA0;
    }

    /** hsvToRgb(FFF)I */
    public static int hsvToRgb(float arg1, float arg2, float arg3) throws Throwable {
        int bits0 = Float.floatToRawIntBits(arg1);
        int bits1 = Float.floatToRawIntBits(arg2);
        int bits2 = Float.floatToRawIntBits(arg3);
        Object oA0 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 0x40c00000;
                    bits0 = Float.floatToRawIntBits(Float.intBitsToFloat(bits0) * Float.intBitsToFloat(i0));
                    i0 = (int) Float.intBitsToFloat(bits0);
                    i1 = Float.floatToRawIntBits((float) i0);
                    bits0 = Float.floatToRawIntBits(Float.intBitsToFloat(bits0) - Float.intBitsToFloat(i1));
                    i1 = 0x437f0000;
                    bits2 = Float.floatToRawIntBits(Float.intBitsToFloat(bits2) * Float.intBitsToFloat(i1));
                    i1 = 0x3f800000;
                    i2 = Float.floatToRawIntBits(Float.intBitsToFloat(i1) - Float.intBitsToFloat(bits1));
                    i2 = Float.floatToRawIntBits(Float.intBitsToFloat(i2) * Float.intBitsToFloat(bits2));
                    i3 = 0x3f000000;
                    i2 = Float.floatToRawIntBits(Float.intBitsToFloat(i2) + Float.intBitsToFloat(i3));
                    i2 = (int) Float.intBitsToFloat(i2);
                    i4 = Float.floatToRawIntBits(Float.intBitsToFloat(bits0) * Float.intBitsToFloat(bits1));
                    i4 = Float.floatToRawIntBits(Float.intBitsToFloat(i1) - Float.intBitsToFloat(i4));
                    i4 = Float.floatToRawIntBits(Float.intBitsToFloat(i4) * Float.intBitsToFloat(bits2));
                    i4 = Float.floatToRawIntBits(Float.intBitsToFloat(i4) + Float.intBitsToFloat(i3));
                    i4 = (int) Float.intBitsToFloat(i4);
                    bits0 = Float.floatToRawIntBits(Float.intBitsToFloat(i1) - Float.intBitsToFloat(bits0));
                    bits0 = Float.floatToRawIntBits(Float.intBitsToFloat(bits0) * Float.intBitsToFloat(bits1));
                    i1 = Float.floatToRawIntBits(Float.intBitsToFloat(i1) - Float.intBitsToFloat(bits0));
                    i1 = Float.floatToRawIntBits(Float.intBitsToFloat(i1) * Float.intBitsToFloat(bits2));
                    i1 = Float.floatToRawIntBits(Float.intBitsToFloat(i1) + Float.intBitsToFloat(i3));
                    bits0 = (int) Float.intBitsToFloat(i1);
                    bits2 = Float.floatToRawIntBits(Float.intBitsToFloat(bits2) + Float.intBitsToFloat(i3));
                    bits1 = (int) Float.intBitsToFloat(bits2);
                    bits2 = -16777216;
                    if (i0 == 0) { block = 12; continue; }
                case 1:
                    i1 = 1;
                    if (i0 == i1) { block = 11; continue; }
                case 2:
                    i1 = 2;
                    if (i0 == i1) { block = 10; continue; }
                case 3:
                    i1 = 3;
                    if (i0 == i1) { block = 9; continue; }
                case 4:
                    i1 = 4;
                    if (i0 == i1) { block = 8; continue; }
                case 5:
                    bits0 = 5;
                    if (i0 == bits0) { block = 7; continue; }
                case 6:
                    bits0 = 0;
                    oA0 = null;
                    return bits0;
                case 7:
                    bits0 = bits1 << 16;
                    bits1 = i2 << 8;
                    bits0 = bits0 + bits1;
                    bits0 = bits0 + i4;
                    bits0 = bits0 | bits2;
                    return bits0;
                case 8:
                    bits0 = bits0 << 16;
                    i0 = i2 << 8;
                    bits0 = bits0 + i0;
                    bits0 = bits0 + bits1;
                    bits0 = bits0 | bits2;
                    return bits0;
                case 9:
                    bits0 = i2 << 16;
                    i0 = i4 << 8;
                    bits0 = bits0 + i0;
                    bits0 = bits0 + bits1;
                    bits0 = bits0 | bits2;
                    return bits0;
                case 10:
                    i0 = i2 << 16;
                    bits1 = bits1 << 8;
                    i0 = i0 + bits1;
                    i0 = i0 + bits0;
                    bits0 = i0 | bits2;
                    return bits0;
                case 11:
                    bits0 = i4 << 16;
                    bits1 = bits1 << 8;
                    bits0 = bits0 + bits1;
                    bits0 = bits0 + i2;
                    bits0 = bits0 | bits2;
                    return bits0;
                case 12:
                    bits1 = bits1 << 16;
                    bits0 = bits0 << 8;
                    bits1 = bits1 + bits0;
                    bits1 = bits1 + i2;
                    bits0 = bits1 | bits2;
                    return bits0;
            }
        }
    }

    /** rgbaTocColor(FFFF)I */
    public static int rgbaTocColor(float arg1, float arg2, float arg3, float arg4) throws Throwable {
        int bits0 = Float.floatToRawIntBits(arg1);
        int bits1 = Float.floatToRawIntBits(arg2);
        int bits2 = Float.floatToRawIntBits(arg3);
        int bits3 = Float.floatToRawIntBits(arg4);
        int i0 = 0;
        i0 = 0x437f0000;
        bits0 = Float.floatToRawIntBits(Float.intBitsToFloat(bits0) * Float.intBitsToFloat(i0));
        bits0 = (int) Float.intBitsToFloat(bits0);
        bits0 = api.androidx.constraintlayout.core.motion.CustomVariable.clamp(bits0);
        bits1 = Float.floatToRawIntBits(Float.intBitsToFloat(bits1) * Float.intBitsToFloat(i0));
        bits1 = (int) Float.intBitsToFloat(bits1);
        bits1 = api.androidx.constraintlayout.core.motion.CustomVariable.clamp(bits1);
        bits2 = Float.floatToRawIntBits(Float.intBitsToFloat(bits2) * Float.intBitsToFloat(i0));
        bits2 = (int) Float.intBitsToFloat(bits2);
        bits2 = api.androidx.constraintlayout.core.motion.CustomVariable.clamp(bits2);
        bits3 = Float.floatToRawIntBits(Float.intBitsToFloat(bits3) * Float.intBitsToFloat(i0));
        bits3 = (int) Float.intBitsToFloat(bits3);
        bits3 = api.androidx.constraintlayout.core.motion.CustomVariable.clamp(bits3);
        bits3 = bits3 << 24;
        bits0 = bits0 << 16;
        bits0 = bits0 | bits3;
        bits1 = bits1 << 8;
        bits0 = bits0 | bits1;
        bits0 = bits0 | bits2;
        return bits0;
    }

    /** applyToWidget(Landroidx/constraintlayout/core/motion/MotionWidget;)V */
    public static void applyToWidget(Object self, Object arg1) throws Throwable {
        Object o1 = null, o2 = null;
        int i0 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.androidx.constraintlayout.core.motion.CustomVariable) self).mType;
                    switch (i0) {
                        case 900: block = 5; continue;
                        case 901: block = 4; continue;
                        case 902: block = 5; continue;
                        case 903: block = 3; continue;
                        case 904: block = 2; continue;
                        case 905: block = 4; continue;
                        case 906: block = 5; continue;
                    }
                case 1:
                    block = 6; continue;
                case 2:
                    o1 = ((api.androidx.constraintlayout.core.motion.CustomVariable) self).mName;
                    i2 = ((api.androidx.constraintlayout.core.motion.CustomVariable) self).mBooleanValue;
                    ((api.androidx.constraintlayout.core.motion.MotionWidget) arg1).setCustomAttribute(o1, i0, i2);
                    block = 6; continue;
                case 3:
                    o1 = ((api.androidx.constraintlayout.core.motion.CustomVariable) self).mName;
                    o2 = ((api.androidx.constraintlayout.core.motion.CustomVariable) self).mStringValue;
                    ((api.androidx.constraintlayout.core.motion.MotionWidget) arg1).setCustomAttribute(o1, i0, o2);
                    block = 6; continue;
                case 4:
                    o1 = ((api.androidx.constraintlayout.core.motion.CustomVariable) self).mName;
                    i2 = Float.floatToRawIntBits(((api.androidx.constraintlayout.core.motion.CustomVariable) self).mFloatValue);
                    ((api.androidx.constraintlayout.core.motion.MotionWidget) arg1).setCustomAttribute(o1, i0, Float.intBitsToFloat(i2));
                    block = 6; continue;
                case 5:
                    o1 = ((api.androidx.constraintlayout.core.motion.CustomVariable) self).mName;
                    i2 = ((api.androidx.constraintlayout.core.motion.CustomVariable) self).mIntegerValue;
                    ((api.androidx.constraintlayout.core.motion.MotionWidget) arg1).setCustomAttribute$2(o1, i0, i2);
                case 6:
                    return;
            }
        }
    }

    /** copy()Landroidx/constraintlayout/core/motion/CustomVariable; */
    public static Object copy(Object self) throws Throwable {
        Object o0 = null;
        o0 = api.androidx.constraintlayout.core.motion.CustomVariable.$allocate();
        ((api.androidx.constraintlayout.core.motion.CustomVariable) o0).$init(self);
        return o0;
    }

    /** diff(Landroidx/constraintlayout/core/motion/CustomVariable;)Z */
    public static int diff(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0, i2 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 0;
                    o0 = null;
                    if (arg1 == null) { block = 22; continue; }
                case 1:
                    i1 = ((api.androidx.constraintlayout.core.motion.CustomVariable) self).mType;
                    i2 = ((api.androidx.constraintlayout.core.motion.CustomVariable) arg1).mType;
                    if (i1 == i2) { block = 3; continue; }
                case 2:
                    block = 22; continue;
                case 3:
                    i2 = 1;
                    switch (i1) {
                        case 900: block = 20; continue;
                        case 901: block = 17; continue;
                        case 902: block = 14; continue;
                        case 903: block = 11; continue;
                        case 904: block = 8; continue;
                        case 905: block = 5; continue;
                        case 906: block = 20; continue;
                    }
                case 4:
                    return i0;
                case 5:
                    i1 = Float.floatToRawIntBits(((api.androidx.constraintlayout.core.motion.CustomVariable) self).mFloatValue);
                    iA1 = Float.floatToRawIntBits(((api.androidx.constraintlayout.core.motion.CustomVariable) arg1).mFloatValue);
                    iA1 = bridge.Runtime.cmpl(Float.intBitsToFloat(i1), Float.intBitsToFloat(iA1));
                    if (iA1 != 0) { block = 7; continue; }
                case 6:
                    i0 = i2;
                case 7:
                    return i0;
                case 8:
                    i1 = ((api.androidx.constraintlayout.core.motion.CustomVariable) self).mBooleanValue;
                    iA1 = ((api.androidx.constraintlayout.core.motion.CustomVariable) arg1).mBooleanValue;
                    if (i1 != iA1) { block = 10; continue; }
                case 9:
                    i0 = i2;
                case 10:
                    return i0;
                case 11:
                    i1 = ((api.androidx.constraintlayout.core.motion.CustomVariable) self).mIntegerValue;
                    iA1 = ((api.androidx.constraintlayout.core.motion.CustomVariable) arg1).mIntegerValue;
                    if (i1 != iA1) { block = 13; continue; }
                case 12:
                    i0 = i2;
                case 13:
                    return i0;
                case 14:
                    i1 = ((api.androidx.constraintlayout.core.motion.CustomVariable) self).mIntegerValue;
                    iA1 = ((api.androidx.constraintlayout.core.motion.CustomVariable) arg1).mIntegerValue;
                    if (i1 != iA1) { block = 16; continue; }
                case 15:
                    i0 = i2;
                case 16:
                    return i0;
                case 17:
                    i1 = Float.floatToRawIntBits(((api.androidx.constraintlayout.core.motion.CustomVariable) self).mFloatValue);
                    iA1 = Float.floatToRawIntBits(((api.androidx.constraintlayout.core.motion.CustomVariable) arg1).mFloatValue);
                    iA1 = bridge.Runtime.cmpl(Float.intBitsToFloat(i1), Float.intBitsToFloat(iA1));
                    if (iA1 != 0) { block = 19; continue; }
                case 18:
                    i0 = i2;
                case 19:
                    return i0;
                case 20:
                    i1 = ((api.androidx.constraintlayout.core.motion.CustomVariable) self).mIntegerValue;
                    iA1 = ((api.androidx.constraintlayout.core.motion.CustomVariable) arg1).mIntegerValue;
                    if (i1 != iA1) { block = 22; continue; }
                case 21:
                    i0 = i2;
                case 22:
                    return i0;
            }
        }
    }

    /** getBooleanValue()Z */
    public static int getBooleanValue(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.androidx.constraintlayout.core.motion.CustomVariable) self).mBooleanValue;
        return i0;
    }

    /** getColorValue()I */
    public static int getColorValue(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.androidx.constraintlayout.core.motion.CustomVariable) self).mIntegerValue;
        return i0;
    }

    /** getFloatValue()F */
    public static float getFloatValue(Object self) throws Throwable {
        int i0 = 0;
        i0 = Float.floatToRawIntBits(((api.androidx.constraintlayout.core.motion.CustomVariable) self).mFloatValue);
        return Float.intBitsToFloat(i0);
    }

    /** getIntegerValue()I */
    public static int getIntegerValue(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.androidx.constraintlayout.core.motion.CustomVariable) self).mIntegerValue;
        return i0;
    }

    /** getInterpolatedColor([F)I */
    public static int getInterpolatedColor(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, iA1 = 0;
        long l0 = 0L, l2 = 0L, l4 = 0L, l5 = 0L;
        i0 = 0;
        o0 = null;
        i0 = Float.floatToRawIntBits(((float[]) arg1)[i0]);
        l0 = Double.doubleToRawLongBits((double) Float.intBitsToFloat(i0));
        l2 = 4601859982876761367L;
        l0 = Double.doubleToRawLongBits(api.java.lang.Math.pow(Double.longBitsToDouble(l0), Double.longBitsToDouble(l2)));
        i0 = Float.floatToRawIntBits((float) Double.longBitsToDouble(l0));
        i1 = 0x437f0000;
        i0 = Float.floatToRawIntBits(Float.intBitsToFloat(i0) * Float.intBitsToFloat(i1));
        i0 = (int) Float.intBitsToFloat(i0);
        i0 = api.androidx.constraintlayout.core.motion.CustomVariable.clamp(i0);
        i4 = 1;
        i4 = Float.floatToRawIntBits(((float[]) arg1)[i4]);
        l4 = Double.doubleToRawLongBits((double) Float.intBitsToFloat(i4));
        l4 = Double.doubleToRawLongBits(api.java.lang.Math.pow(Double.longBitsToDouble(l4), Double.longBitsToDouble(l2)));
        i4 = Float.floatToRawIntBits((float) Double.longBitsToDouble(l4));
        i4 = Float.floatToRawIntBits(Float.intBitsToFloat(i4) * Float.intBitsToFloat(i1));
        i4 = (int) Float.intBitsToFloat(i4);
        i4 = api.androidx.constraintlayout.core.motion.CustomVariable.clamp(i4);
        i5 = 2;
        i5 = Float.floatToRawIntBits(((float[]) arg1)[i5]);
        l5 = Double.doubleToRawLongBits((double) Float.intBitsToFloat(i5));
        l2 = Double.doubleToRawLongBits(api.java.lang.Math.pow(Double.longBitsToDouble(l5), Double.longBitsToDouble(l2)));
        i2 = Float.floatToRawIntBits((float) Double.longBitsToDouble(l2));
        i2 = Float.floatToRawIntBits(Float.intBitsToFloat(i2) * Float.intBitsToFloat(i1));
        i2 = (int) Float.intBitsToFloat(i2);
        i2 = api.androidx.constraintlayout.core.motion.CustomVariable.clamp(i2);
        i3 = 3;
        iA1 = Float.floatToRawIntBits(((float[]) arg1)[i3]);
        iA1 = Float.floatToRawIntBits(Float.intBitsToFloat(iA1) * Float.intBitsToFloat(i1));
        iA1 = (int) Float.intBitsToFloat(iA1);
        iA1 = api.androidx.constraintlayout.core.motion.CustomVariable.clamp(iA1);
        iA1 = iA1 << 24;
        i0 = i0 << 16;
        iA1 = iA1 | i0;
        i0 = i4 << 8;
        iA1 = iA1 | i0;
        iA1 = iA1 | i2;
        return iA1;
    }

    /** getName()Ljava/lang/String; */
    public static Object getName(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.constraintlayout.core.motion.CustomVariable) self).mName;
        return o0;
    }

    /** getStringValue()Ljava/lang/String; */
    public static Object getStringValue(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.constraintlayout.core.motion.CustomVariable) self).mStringValue;
        return o0;
    }

    /** getType()I */
    public static int getType(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.androidx.constraintlayout.core.motion.CustomVariable) self).mType;
        return i0;
    }

    /** getValueToInterpolate()F */
    public static float getValueToInterpolate(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.androidx.constraintlayout.core.motion.CustomVariable) self).mType;
                    switch (i0) {
                        case 900: block = 10; continue;
                        case 901: block = 9; continue;
                        case 902: block = 8; continue;
                        case 903: block = 7; continue;
                        case 904: block = 3; continue;
                        case 905: block = 2; continue;
                    }
                case 1:
                    i0 = 0x7fc00000;
                    return Float.intBitsToFloat(i0);
                case 2:
                    i0 = Float.floatToRawIntBits(((api.androidx.constraintlayout.core.motion.CustomVariable) self).mFloatValue);
                    return Float.intBitsToFloat(i0);
                case 3:
                    i0 = ((api.androidx.constraintlayout.core.motion.CustomVariable) self).mBooleanValue;
                    if (i0 == 0) { block = 5; continue; }
                case 4:
                    i0 = 0x3f800000;
                    block = 6; continue;
                case 5:
                    i0 = 0;
                    o0 = null;
                case 6:
                    return Float.intBitsToFloat(i0);
                case 7:
                    o0 = api.java.lang.RuntimeException.$allocate();
                    o1 = "Cannot interpolate String";
                    ((api.java.lang.RuntimeException) o0).$init(o1);
                    throw (Throwable) o0;
                case 8:
                    o0 = api.java.lang.RuntimeException.$allocate();
                    o1 = "Color does not have a single color to interpolate";
                    ((api.java.lang.RuntimeException) o0).$init(o1);
                    throw (Throwable) o0;
                case 9:
                    i0 = Float.floatToRawIntBits(((api.androidx.constraintlayout.core.motion.CustomVariable) self).mFloatValue);
                    return Float.intBitsToFloat(i0);
                case 10:
                    i0 = ((api.androidx.constraintlayout.core.motion.CustomVariable) self).mIntegerValue;
                    i0 = Float.floatToRawIntBits((float) i0);
                    return Float.intBitsToFloat(i0);
            }
        }
    }

    /** getValuesToInterpolate([F)V */
    public static void getValuesToInterpolate(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0;
        long l6 = 0L, l8 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.androidx.constraintlayout.core.motion.CustomVariable) self).mType;
                    i1 = 0;
                    o1 = null;
                    switch (i0) {
                        case 900: block = 10; continue;
                        case 901: block = 9; continue;
                        case 902: block = 8; continue;
                        case 903: block = 7; continue;
                        case 904: block = 3; continue;
                        case 905: block = 2; continue;
                    }
                case 1:
                    block = 11; continue;
                case 2:
                    i0 = Float.floatToRawIntBits(((api.androidx.constraintlayout.core.motion.CustomVariable) self).mFloatValue);
                    ((float[]) arg1)[i1] = Float.intBitsToFloat(i0);
                    block = 11; continue;
                case 3:
                    i0 = ((api.androidx.constraintlayout.core.motion.CustomVariable) self).mBooleanValue;
                    if (i0 == 0) { block = 5; continue; }
                case 4:
                    i0 = 0x3f800000;
                    block = 6; continue;
                case 5:
                    i0 = 0;
                    o0 = null;
                case 6:
                    ((float[]) arg1)[i1] = Float.intBitsToFloat(i0);
                    block = 11; continue;
                case 7:
                    arg1 = api.java.lang.RuntimeException.$allocate();
                    o0 = "Color does not have a single color to interpolate";
                    ((api.java.lang.RuntimeException) arg1).$init(o0);
                    throw (Throwable) arg1;
                case 8:
                    i0 = ((api.androidx.constraintlayout.core.motion.CustomVariable) self).mIntegerValue;
                    i2 = i0 >> 24;
                    i2 = i2 & 255;
                    i3 = i0 >> 16;
                    i3 = i3 & 255;
                    i4 = i0 >> 8;
                    i4 = i4 & 255;
                    i0 = i0 & 255;
                    i3 = Float.floatToRawIntBits((float) i3);
                    i5 = 0x437f0000;
                    i3 = Float.floatToRawIntBits(Float.intBitsToFloat(i3) / Float.intBitsToFloat(i5));
                    l6 = Double.doubleToRawLongBits((double) Float.intBitsToFloat(i3));
                    l8 = 4612136378390124954L;
                    l6 = Double.doubleToRawLongBits(api.java.lang.Math.pow(Double.longBitsToDouble(l6), Double.longBitsToDouble(l8)));
                    i3 = Float.floatToRawIntBits((float) Double.longBitsToDouble(l6));
                    i4 = Float.floatToRawIntBits((float) i4);
                    i4 = Float.floatToRawIntBits(Float.intBitsToFloat(i4) / Float.intBitsToFloat(i5));
                    l6 = Double.doubleToRawLongBits((double) Float.intBitsToFloat(i4));
                    l6 = Double.doubleToRawLongBits(api.java.lang.Math.pow(Double.longBitsToDouble(l6), Double.longBitsToDouble(l8)));
                    i4 = Float.floatToRawIntBits((float) Double.longBitsToDouble(l6));
                    i0 = Float.floatToRawIntBits((float) i0);
                    i0 = Float.floatToRawIntBits(Float.intBitsToFloat(i0) / Float.intBitsToFloat(i5));
                    l6 = Double.doubleToRawLongBits((double) Float.intBitsToFloat(i0));
                    l6 = Double.doubleToRawLongBits(api.java.lang.Math.pow(Double.longBitsToDouble(l6), Double.longBitsToDouble(l8)));
                    i0 = Float.floatToRawIntBits((float) Double.longBitsToDouble(l6));
                    ((float[]) arg1)[i1] = Float.intBitsToFloat(i3);
                    i1 = 1;
                    ((float[]) arg1)[i1] = Float.intBitsToFloat(i4);
                    i1 = 2;
                    ((float[]) arg1)[i1] = Float.intBitsToFloat(i0);
                    i0 = Float.floatToRawIntBits((float) i2);
                    i0 = Float.floatToRawIntBits(Float.intBitsToFloat(i0) / Float.intBitsToFloat(i5));
                    i1 = 3;
                    ((float[]) arg1)[i1] = Float.intBitsToFloat(i0);
                    block = 11; continue;
                case 9:
                    i0 = Float.floatToRawIntBits(((api.androidx.constraintlayout.core.motion.CustomVariable) self).mFloatValue);
                    ((float[]) arg1)[i1] = Float.intBitsToFloat(i0);
                    block = 11; continue;
                case 10:
                    i0 = ((api.androidx.constraintlayout.core.motion.CustomVariable) self).mIntegerValue;
                    i0 = Float.floatToRawIntBits((float) i0);
                    ((float[]) arg1)[i1] = Float.intBitsToFloat(i0);
                case 11:
                    return;
            }
        }
    }

    /** isContinuous()Z */
    public static int isContinuous(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.androidx.constraintlayout.core.motion.CustomVariable) self).mType;
                    i1 = 903;
                    if (i0 == i1) { block = 4; continue; }
                case 1:
                    i1 = 904;
                    if (i0 == i1) { block = 4; continue; }
                case 2:
                    i1 = 906;
                    if (i0 == i1) { block = 4; continue; }
                case 3:
                    i0 = 1;
                    return i0;
                case 4:
                    i0 = 0;
                    o0 = null;
                    return i0;
            }
        }
    }

    /** numberOfInterpolatedValues()I */
    public static int numberOfInterpolatedValues(Object self) throws Throwable {
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.androidx.constraintlayout.core.motion.CustomVariable) self).mType;
                    i1 = 902;
                    if (i0 == i1) { block = 2; continue; }
                case 1:
                    i0 = 1;
                    return i0;
                case 2:
                    i0 = 4;
                    return i0;
            }
        }
    }

    /** setBooleanValue(Z)V */
    public static void setBooleanValue(Object self, int arg1) throws Throwable {
        ((api.androidx.constraintlayout.core.motion.CustomVariable) self).mBooleanValue = arg1;
        return;
    }

    /** setFloatValue(F)V */
    public static void setFloatValue(Object self, float arg1) throws Throwable {
        int bits1 = Float.floatToRawIntBits(arg1);
        ((api.androidx.constraintlayout.core.motion.CustomVariable) self).mFloatValue = Float.intBitsToFloat(bits1);
        return;
    }

    /** setIntValue(I)V */
    public static void setIntValue(Object self, int arg1) throws Throwable {
        ((api.androidx.constraintlayout.core.motion.CustomVariable) self).mIntegerValue = arg1;
        return;
    }

    /** setInterpolatedValue(Landroidx/constraintlayout/core/motion/MotionWidget;[F)V */
    public static void setInterpolatedValue(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, iA2 = 0;
        long l2 = 0L, l3 = 0L, l4 = 0L, l6 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.androidx.constraintlayout.core.motion.CustomVariable) self).mType;
                    i1 = 1;
                    i2 = 0;
                    o2 = null;
                    switch (i0) {
                        case 900: block = 9; continue;
                        case 901: block = 8; continue;
                        case 902: block = 7; continue;
                        case 903: block = 6; continue;
                        case 904: block = 2; continue;
                        case 905: block = 8; continue;
                        case 906: block = 6; continue;
                    }
                case 1:
                    block = 10; continue;
                case 2:
                    o3 = ((api.androidx.constraintlayout.core.motion.CustomVariable) self).mName;
                    iA2 = Float.floatToRawIntBits(((float[]) arg2)[i2]);
                    i4 = 0x3f000000;
                    iA2 = bridge.Runtime.cmpl(Float.intBitsToFloat(iA2), Float.intBitsToFloat(i4));
                    if (iA2 <= 0) { block = 4; continue; }
                case 3:
                    block = 5; continue;
                case 4:
                    i1 = i2;
                case 5:
                    ((api.androidx.constraintlayout.core.motion.MotionWidget) arg1).setCustomAttribute(o3, i0, i1);
                    block = 10; continue;
                case 6:
                    arg1 = api.java.lang.RuntimeException.$allocate();
                    arg2 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) arg2).$init();
                    o0 = "unable to interpolate ";
                    ((api.java.lang.StringBuilder) arg2).append(o0);
                    o0 = ((api.androidx.constraintlayout.core.motion.CustomVariable) self).mName;
                    ((api.java.lang.StringBuilder) arg2).append(o0);
                    arg2 = ((api.java.lang.StringBuilder) arg2).$toString();
                    ((api.java.lang.RuntimeException) arg1).$init(arg2);
                    throw (Throwable) arg1;
                case 7:
                    i0 = Float.floatToRawIntBits(((float[]) arg2)[i2]);
                    l2 = Double.doubleToRawLongBits((double) Float.intBitsToFloat(i0));
                    l4 = 4601859982876761367L;
                    l2 = Double.doubleToRawLongBits(api.java.lang.Math.pow(Double.longBitsToDouble(l2), Double.longBitsToDouble(l4)));
                    i0 = Float.floatToRawIntBits((float) Double.longBitsToDouble(l2));
                    i2 = 0x437f0000;
                    i0 = Float.floatToRawIntBits(Float.intBitsToFloat(i0) * Float.intBitsToFloat(i2));
                    i0 = (int) Float.intBitsToFloat(i0);
                    i0 = api.androidx.constraintlayout.core.motion.CustomVariable.clamp(i0);
                    i1 = Float.floatToRawIntBits(((float[]) arg2)[i1]);
                    l6 = Double.doubleToRawLongBits((double) Float.intBitsToFloat(i1));
                    l6 = Double.doubleToRawLongBits(api.java.lang.Math.pow(Double.longBitsToDouble(l6), Double.longBitsToDouble(l4)));
                    i1 = Float.floatToRawIntBits((float) Double.longBitsToDouble(l6));
                    i1 = Float.floatToRawIntBits(Float.intBitsToFloat(i1) * Float.intBitsToFloat(i2));
                    i1 = (int) Float.intBitsToFloat(i1);
                    i1 = api.androidx.constraintlayout.core.motion.CustomVariable.clamp(i1);
                    i3 = 2;
                    i3 = Float.floatToRawIntBits(((float[]) arg2)[i3]);
                    l6 = Double.doubleToRawLongBits((double) Float.intBitsToFloat(i3));
                    l3 = Double.doubleToRawLongBits(api.java.lang.Math.pow(Double.longBitsToDouble(l6), Double.longBitsToDouble(l4)));
                    i3 = Float.floatToRawIntBits((float) Double.longBitsToDouble(l3));
                    i3 = Float.floatToRawIntBits(Float.intBitsToFloat(i3) * Float.intBitsToFloat(i2));
                    i3 = (int) Float.intBitsToFloat(i3);
                    i3 = api.androidx.constraintlayout.core.motion.CustomVariable.clamp(i3);
                    i4 = 3;
                    iA2 = Float.floatToRawIntBits(((float[]) arg2)[i4]);
                    iA2 = Float.floatToRawIntBits(Float.intBitsToFloat(iA2) * Float.intBitsToFloat(i2));
                    iA2 = (int) Float.intBitsToFloat(iA2);
                    iA2 = api.androidx.constraintlayout.core.motion.CustomVariable.clamp(iA2);
                    iA2 = iA2 << 24;
                    i0 = i0 << 16;
                    iA2 = iA2 | i0;
                    i0 = i1 << 8;
                    iA2 = iA2 | i0;
                    iA2 = iA2 | i3;
                    o0 = ((api.androidx.constraintlayout.core.motion.CustomVariable) self).mName;
                    i1 = ((api.androidx.constraintlayout.core.motion.CustomVariable) self).mType;
                    ((api.androidx.constraintlayout.core.motion.MotionWidget) arg1).setCustomAttribute$2(o0, i1, iA2);
                    block = 10; continue;
                case 8:
                    o1 = ((api.androidx.constraintlayout.core.motion.CustomVariable) self).mName;
                    iA2 = Float.floatToRawIntBits(((float[]) arg2)[i2]);
                    ((api.androidx.constraintlayout.core.motion.MotionWidget) arg1).setCustomAttribute(o1, i0, Float.intBitsToFloat(iA2));
                    block = 10; continue;
                case 9:
                    o1 = ((api.androidx.constraintlayout.core.motion.CustomVariable) self).mName;
                    iA2 = Float.floatToRawIntBits(((float[]) arg2)[i2]);
                    iA2 = (int) Float.intBitsToFloat(iA2);
                    ((api.androidx.constraintlayout.core.motion.MotionWidget) arg1).setCustomAttribute$2(o1, i0, iA2);
                case 10:
                    return;
            }
        }
    }

    /** setStringValue(Ljava/lang/String;)V */
    public static void setStringValue(Object self, Object arg1) throws Throwable {
        ((api.androidx.constraintlayout.core.motion.CustomVariable) self).mStringValue = arg1;
        return;
    }

    /** setValue(Ljava/lang/Object;)V */
    public static void setValue(Object self, Object arg1) throws Throwable {
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.androidx.constraintlayout.core.motion.CustomVariable) self).mType;
                    switch (i0) {
                        case 900: block = 7; continue;
                        case 901: block = 6; continue;
                        case 902: block = 5; continue;
                        case 903: block = 4; continue;
                        case 904: block = 3; continue;
                        case 905: block = 2; continue;
                        case 906: block = 7; continue;
                    }
                case 1:
                    block = 8; continue;
                case 2:
                    arg1 = bridge.Runtime.cast(arg1, api.java.lang.Float.class);
                    iA1 = Float.floatToRawIntBits(((api.java.lang.Float) arg1).floatValue());
                    ((api.androidx.constraintlayout.core.motion.CustomVariable) self).mFloatValue = Float.intBitsToFloat(iA1);
                    block = 8; continue;
                case 3:
                    arg1 = bridge.Runtime.cast(arg1, api.java.lang.Boolean.class);
                    iA1 = ((api.java.lang.Boolean) arg1).booleanValue();
                    ((api.androidx.constraintlayout.core.motion.CustomVariable) self).mBooleanValue = iA1;
                    block = 8; continue;
                case 4:
                    arg1 = bridge.Runtime.cast(arg1, api.java.lang.String.class);
                    ((api.androidx.constraintlayout.core.motion.CustomVariable) self).mStringValue = arg1;
                    block = 8; continue;
                case 5:
                    arg1 = bridge.Runtime.cast(arg1, api.java.lang.Integer.class);
                    iA1 = ((api.java.lang.Integer) arg1).intValue();
                    ((api.androidx.constraintlayout.core.motion.CustomVariable) self).mIntegerValue = iA1;
                    block = 8; continue;
                case 6:
                    arg1 = bridge.Runtime.cast(arg1, api.java.lang.Float.class);
                    iA1 = Float.floatToRawIntBits(((api.java.lang.Float) arg1).floatValue());
                    ((api.androidx.constraintlayout.core.motion.CustomVariable) self).mFloatValue = Float.intBitsToFloat(iA1);
                    block = 8; continue;
                case 7:
                    arg1 = bridge.Runtime.cast(arg1, api.java.lang.Integer.class);
                    iA1 = ((api.java.lang.Integer) arg1).intValue();
                    ((api.androidx.constraintlayout.core.motion.CustomVariable) self).mIntegerValue = iA1;
                case 8:
                    return;
            }
        }
    }

    /** setValue([F)V */
    public static void setValue$2(Object self, Object arg1) throws Throwable {
        Object o0 = null, o2 = null;
        int i0 = 0, i1 = 0, i2 = 0, iA1 = 0;
        long l3 = 0L, l5 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.androidx.constraintlayout.core.motion.CustomVariable) self).mType;
                    i1 = 1;
                    i2 = 0;
                    o2 = null;
                    switch (i0) {
                        case 900: block = 9; continue;
                        case 901: block = 8; continue;
                        case 902: block = 7; continue;
                        case 903: block = 6; continue;
                        case 904: block = 2; continue;
                        case 905: block = 8; continue;
                        case 906: block = 9; continue;
                    }
                case 1:
                    block = 10; continue;
                case 2:
                    iA1 = Float.floatToRawIntBits(((float[]) arg1)[i2]);
                    l3 = Double.doubleToRawLongBits((double) Float.intBitsToFloat(iA1));
                    l5 = 4602678819172646912L;
                    iA1 = bridge.Runtime.cmpl(Double.longBitsToDouble(l3), Double.longBitsToDouble(l5));
                    if (iA1 <= 0) { block = 4; continue; }
                case 3:
                    block = 5; continue;
                case 4:
                    i1 = i2;
                case 5:
                    ((api.androidx.constraintlayout.core.motion.CustomVariable) self).mBooleanValue = i1;
                    block = 10; continue;
                case 6:
                    arg1 = api.java.lang.RuntimeException.$allocate();
                    o0 = "Color does not have a single color to interpolate";
                    ((api.java.lang.RuntimeException) arg1).$init(o0);
                    throw (Throwable) arg1;
                case 7:
                    i0 = Float.floatToRawIntBits(((float[]) arg1)[i2]);
                    i1 = Float.floatToRawIntBits(((float[]) arg1)[i1]);
                    i2 = 2;
                    i2 = Float.floatToRawIntBits(((float[]) arg1)[i2]);
                    i0 = api.androidx.constraintlayout.core.motion.CustomVariable.hsvToRgb(Float.intBitsToFloat(i0), Float.intBitsToFloat(i1), Float.intBitsToFloat(i2));
                    ((api.androidx.constraintlayout.core.motion.CustomVariable) self).mIntegerValue = i0;
                    i1 = 0xffffff;
                    i0 = i0 & i1;
                    i1 = 3;
                    iA1 = Float.floatToRawIntBits(((float[]) arg1)[i1]);
                    i1 = 0x437f0000;
                    iA1 = Float.floatToRawIntBits(Float.intBitsToFloat(iA1) * Float.intBitsToFloat(i1));
                    iA1 = (int) Float.intBitsToFloat(iA1);
                    iA1 = api.androidx.constraintlayout.core.motion.CustomVariable.clamp(iA1);
                    iA1 = iA1 << 24;
                    iA1 = iA1 | i0;
                    ((api.androidx.constraintlayout.core.motion.CustomVariable) self).mIntegerValue = iA1;
                    block = 10; continue;
                case 8:
                    iA1 = Float.floatToRawIntBits(((float[]) arg1)[i2]);
                    ((api.androidx.constraintlayout.core.motion.CustomVariable) self).mFloatValue = Float.intBitsToFloat(iA1);
                    block = 10; continue;
                case 9:
                    iA1 = Float.floatToRawIntBits(((float[]) arg1)[i2]);
                    iA1 = (int) Float.intBitsToFloat(iA1);
                    ((api.androidx.constraintlayout.core.motion.CustomVariable) self).mIntegerValue = iA1;
                case 10:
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
                    o0 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o0).$init();
                    o1 = ((api.androidx.constraintlayout.core.motion.CustomVariable) self).mName;
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    i1 = 58;
                    ((api.java.lang.StringBuilder) o0).append$2(i1);
                    o0 = ((api.java.lang.StringBuilder) o0).$toString();
                    i1 = ((api.androidx.constraintlayout.core.motion.CustomVariable) self).mType;
                    switch (i1) {
                        case 900: block = 7; continue;
                        case 901: block = 6; continue;
                        case 902: block = 5; continue;
                        case 903: block = 4; continue;
                        case 904: block = 3; continue;
                        case 905: block = 2; continue;
                    }
                case 1:
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    ((api.java.lang.StringBuilder) o1).append(o0);
                    o0 = "????";
                    ((api.java.lang.StringBuilder) o1).append(o0);
                    o0 = ((api.java.lang.StringBuilder) o1).$toString();
                    return o0;
                case 2:
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    ((api.java.lang.StringBuilder) o1).append(o0);
                    i0 = Float.floatToRawIntBits(((api.androidx.constraintlayout.core.motion.CustomVariable) self).mFloatValue);
                    ((api.java.lang.StringBuilder) o1).append(Float.intBitsToFloat(i0));
                    o0 = ((api.java.lang.StringBuilder) o1).$toString();
                    return o0;
                case 3:
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    ((api.java.lang.StringBuilder) o1).append(o0);
                    i0 = ((api.androidx.constraintlayout.core.motion.CustomVariable) self).mBooleanValue;
                    o0 = api.java.lang.Boolean.valueOf(i0);
                    ((api.java.lang.StringBuilder) o1).append$2(o0);
                    o0 = ((api.java.lang.StringBuilder) o1).$toString();
                    return o0;
                case 4:
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    ((api.java.lang.StringBuilder) o1).append(o0);
                    o0 = ((api.androidx.constraintlayout.core.motion.CustomVariable) self).mStringValue;
                    ((api.java.lang.StringBuilder) o1).append(o0);
                    o0 = ((api.java.lang.StringBuilder) o1).$toString();
                    return o0;
                case 5:
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    ((api.java.lang.StringBuilder) o1).append(o0);
                    i0 = ((api.androidx.constraintlayout.core.motion.CustomVariable) self).mIntegerValue;
                    o0 = api.androidx.constraintlayout.core.motion.CustomVariable.colorString(i0);
                    ((api.java.lang.StringBuilder) o1).append(o0);
                    o0 = ((api.java.lang.StringBuilder) o1).$toString();
                    return o0;
                case 6:
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    ((api.java.lang.StringBuilder) o1).append(o0);
                    i0 = Float.floatToRawIntBits(((api.androidx.constraintlayout.core.motion.CustomVariable) self).mFloatValue);
                    ((api.java.lang.StringBuilder) o1).append(Float.intBitsToFloat(i0));
                    o0 = ((api.java.lang.StringBuilder) o1).$toString();
                    return o0;
                case 7:
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    ((api.java.lang.StringBuilder) o1).append(o0);
                    i0 = ((api.androidx.constraintlayout.core.motion.CustomVariable) self).mIntegerValue;
                    ((api.java.lang.StringBuilder) o1).append(i0);
                    o0 = ((api.java.lang.StringBuilder) o1).$toString();
                    return o0;
            }
        }
    }
}
