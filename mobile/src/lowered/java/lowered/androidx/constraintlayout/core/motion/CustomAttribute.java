package lowered.androidx.constraintlayout.core.motion;

/** CustomAttribute.java (androidx.constraintlayout.core.motion.CustomAttribute) */
public final class CustomAttribute {
    public static final String TAG = "TransitionLayout";
    public boolean mBooleanValue;
    public int mColorValue;
    public float mFloatValue;
    public int mIntegerValue;
    public boolean mMethod;
    public String mName;
    public String mStringValue;
    /** Landroidx/constraintlayout/core/motion/CustomAttribute$AttributeType; */
    public Object mType;

    /** <init>(Landroidx/constraintlayout/core/motion/CustomAttribute;Ljava/lang/Object;)V */
    public static void initialize(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        ((api.java.lang.Object) self).$init();
        i0 = 0;
        o0 = null;
        ((api.androidx.constraintlayout.core.motion.CustomAttribute) self).mMethod = i0;
        o0 = ((api.androidx.constraintlayout.core.motion.CustomAttribute) arg1).mName;
        ((api.androidx.constraintlayout.core.motion.CustomAttribute) self).mName = o0;
        arg1 = ((api.androidx.constraintlayout.core.motion.CustomAttribute) arg1).mType;
        ((api.androidx.constraintlayout.core.motion.CustomAttribute) self).mType = arg1;
        ((api.androidx.constraintlayout.core.motion.CustomAttribute) self).setValue(arg2);
        return;
    }

    /** <init>(Ljava/lang/String;Landroidx/constraintlayout/core/motion/CustomAttribute$AttributeType;)V */
    public static void initialize$2(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        ((api.java.lang.Object) self).$init();
        i0 = 0;
        o0 = null;
        ((api.androidx.constraintlayout.core.motion.CustomAttribute) self).mMethod = i0;
        ((api.androidx.constraintlayout.core.motion.CustomAttribute) self).mName = arg1;
        ((api.androidx.constraintlayout.core.motion.CustomAttribute) self).mType = arg2;
        return;
    }

    /** <init>(Ljava/lang/String;Landroidx/constraintlayout/core/motion/CustomAttribute$AttributeType;Ljava/lang/Object;Z)V */
    public static void initialize$3(Object self, Object arg1, Object arg2, Object arg3, int arg4) throws Throwable {
        ((api.java.lang.Object) self).$init();
        ((api.androidx.constraintlayout.core.motion.CustomAttribute) self).mName = arg1;
        ((api.androidx.constraintlayout.core.motion.CustomAttribute) self).mType = arg2;
        ((api.androidx.constraintlayout.core.motion.CustomAttribute) self).mMethod = arg4;
        ((api.androidx.constraintlayout.core.motion.CustomAttribute) self).setValue(arg3);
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

    /** extractAttributes(Ljava/util/HashMap;Ljava/lang/Object;)Ljava/util/HashMap; */
    public static Object extractAttributes(Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null;
        int i3 = 0, i6 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.java.util.HashMap.$allocate();
                    ((api.java.util.HashMap) o0).$init();
                    o1 = ((api.java.lang.Object) arg2).$getClass();
                    o2 = ((api.java.util.HashMap) arg1).keySet();
                    o2 = ((api.java.util.Set) o2).iterator();
                case 1:
                    i3 = ((api.java.util.Iterator) o2).hasNext();
                    if (i3 == 0) { block = 11; continue; }
                case 2:
                    o3 = ((api.java.util.Iterator) o2).next();
                    o3 = bridge.Runtime.cast(o3, api.java.lang.String.class);
                    o4 = ((api.java.util.HashMap) arg1).get(o3);
                    o4 = bridge.Runtime.cast(o4, api.androidx.constraintlayout.core.motion.CustomAttribute.class);
                case 3:
                    try {
                        o5 = api.java.lang.StringBuilder.$allocate();
                        ((api.java.lang.StringBuilder) o5).$init();
                        o6 = "getMap";
                        ((api.java.lang.StringBuilder) o5).append(o6);
                        ((api.java.lang.StringBuilder) o5).append(o3);
                        o5 = ((api.java.lang.StringBuilder) o5).$toString();
                        i6 = 0;
                        o6 = null;
                        o5 = ((api.java.lang.Class) o1).getMethod(o5, o6);
                        o5 = ((api.java.lang.reflect.Method) o5).invoke(arg2, o6);
                        o6 = api.androidx.constraintlayout.core.motion.CustomAttribute.$allocate();
                        ((api.androidx.constraintlayout.core.motion.CustomAttribute) o6).$init(o4, o5);
                        ((api.java.util.HashMap) o0).put(o3, o6);
                    } catch (caught.api.java.lang.NoSuchMethodException error) {
                        caughtError = error;
                        block = 7; continue;
                    } catch (caught.api.java.lang.IllegalAccessException error) {
                        caughtError = error;
                        block = 6; continue;
                    } catch (caught.api.java.lang.reflect.InvocationTargetException error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 4:
                    block = 1; continue;
                case 5:
                    o3 = caughtError;
                    block = 8; continue;
                case 6:
                    o3 = caughtError;
                    block = 9; continue;
                case 7:
                    o3 = caughtError;
                    block = 10; continue;
                case 8:
                    ((api.java.lang.Throwable) o3).printStackTrace();
                    block = 1; continue;
                case 9:
                    ((api.java.lang.Throwable) o3).printStackTrace();
                    block = 1; continue;
                case 10:
                    ((api.java.lang.Throwable) o3).printStackTrace();
                    block = 1; continue;
                case 11:
                    return o0;
            }
        }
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

    /** setAttributes(Ljava/lang/Object;Ljava/util/HashMap;)V */
    public static void setAttributes(Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null;
        int i5 = 0, i6 = 0, i7 = 0, i8 = 0, i9 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "\" not found on ";
                    o1 = " Custom Attribute \"";
                    o2 = "TransitionLayout";
                    o3 = ((api.java.lang.Object) arg1).$getClass();
                    o4 = ((api.java.util.HashMap) arg2).keySet();
                    o4 = ((api.java.util.Set) o4).iterator();
                case 1:
                    i5 = ((api.java.util.Iterator) o4).hasNext();
                    if (i5 == 0) { block = 21; continue; }
                case 2:
                    o5 = ((api.java.util.Iterator) o4).next();
                    o5 = bridge.Runtime.cast(o5, api.java.lang.String.class);
                    o6 = ((api.java.util.HashMap) arg2).get(o5);
                    o6 = bridge.Runtime.cast(o6, api.androidx.constraintlayout.core.motion.CustomAttribute.class);
                    i7 = ((api.androidx.constraintlayout.core.motion.CustomAttribute) o6).mMethod;
                    if (i7 != 0) { block = 4; continue; }
                case 3:
                    o7 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o7).$init();
                    o8 = "set";
                    ((api.java.lang.StringBuilder) o7).append(o8);
                    ((api.java.lang.StringBuilder) o7).append(o5);
                    o7 = ((api.java.lang.StringBuilder) o7).$toString();
                    block = 5; continue;
                case 4:
                    o7 = o5;
                case 5:
                    try {
                        o8 = api.androidx.constraintlayout.core.motion.CustomAttribute$1.$SwitchMap$androidx$constraintlayout$core$motion$CustomAttribute$AttributeType;
                        o9 = ((api.androidx.constraintlayout.core.motion.CustomAttribute) o6).mType;
                        i9 = ((api.java.lang.Enum) o9).ordinal();
                        i8 = ((int[]) o8)[i9];
                        switch (i8) {
                            case 1: block = 16; continue;
                            case 2: block = 15; continue;
                            case 3: block = 14; continue;
                            case 4: block = 13; continue;
                            case 5: block = 6; continue;
                            case 6: block = 12; continue;
                            case 7: block = 11; continue;
                            case 8: block = 7; continue;
                        }
                    } catch (caught.api.java.lang.NoSuchMethodException error) {
                        caughtError = error;
                        block = 10; continue;
                    } catch (caught.api.java.lang.IllegalAccessException error) {
                        caughtError = error;
                        block = 9; continue;
                    } catch (caught.api.java.lang.reflect.InvocationTargetException error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 6:
                    try {
                        block = 1; continue;
                    } catch (caught.api.java.lang.NoSuchMethodException error) {
                        caughtError = error;
                        block = 10; continue;
                    } catch (caught.api.java.lang.IllegalAccessException error) {
                        caughtError = error;
                        block = 9; continue;
                    } catch (caught.api.java.lang.reflect.InvocationTargetException error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 7:
                    try {
                        o8 = api.java.lang.Float.TYPE;
                        o8 = new api.java.lang.Class[] {(api.java.lang.Class) o8};
                        o8 = ((api.java.lang.Class) o3).getMethod(o7, o8);
                        i6 = Float.floatToRawIntBits(((api.androidx.constraintlayout.core.motion.CustomAttribute) o6).mFloatValue);
                        o6 = api.java.lang.Float.valueOf(Float.intBitsToFloat(i6));
                        o6 = new api.java.lang.Object[] {(api.java.lang.Object) o6};
                        ((api.java.lang.reflect.Method) o8).invoke(arg1, o6);
                        block = 1; continue;
                    } catch (caught.api.java.lang.NoSuchMethodException error) {
                        caughtError = error;
                        block = 10; continue;
                    } catch (caught.api.java.lang.IllegalAccessException error) {
                        caughtError = error;
                        block = 9; continue;
                    } catch (caught.api.java.lang.reflect.InvocationTargetException error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 8:
                    try {
                        o6 = caughtError;
                        block = 18; continue;
                    } catch (caught.api.java.lang.NoSuchMethodException error) {
                        caughtError = error;
                        block = 10; continue;
                    } catch (caught.api.java.lang.IllegalAccessException error) {
                        caughtError = error;
                        block = 9; continue;
                    } catch (caught.api.java.lang.reflect.InvocationTargetException error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 9:
                    try {
                        o6 = caughtError;
                        block = 19; continue;
                    } catch (caught.api.java.lang.NoSuchMethodException error) {
                        caughtError = error;
                        block = 10; continue;
                    } catch (caught.api.java.lang.IllegalAccessException error) {
                        caughtError = error;
                        block = 9; continue;
                    } catch (caught.api.java.lang.reflect.InvocationTargetException error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 10:
                    try {
                        o6 = caughtError;
                        block = 20; continue;
                    } catch (caught.api.java.lang.NoSuchMethodException error) {
                        caughtError = error;
                        block = 10; continue;
                    } catch (caught.api.java.lang.IllegalAccessException error) {
                        caughtError = error;
                        block = 9; continue;
                    } catch (caught.api.java.lang.reflect.InvocationTargetException error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 11:
                    try {
                        o8 = api.java.lang.Float.TYPE;
                        o8 = new api.java.lang.Class[] {(api.java.lang.Class) o8};
                        o8 = ((api.java.lang.Class) o3).getMethod(o7, o8);
                        i6 = Float.floatToRawIntBits(((api.androidx.constraintlayout.core.motion.CustomAttribute) o6).mFloatValue);
                        o6 = api.java.lang.Float.valueOf(Float.intBitsToFloat(i6));
                        o6 = new api.java.lang.Object[] {(api.java.lang.Object) o6};
                        ((api.java.lang.reflect.Method) o8).invoke(arg1, o6);
                        block = 1; continue;
                    } catch (caught.api.java.lang.NoSuchMethodException error) {
                        caughtError = error;
                        block = 10; continue;
                    } catch (caught.api.java.lang.IllegalAccessException error) {
                        caughtError = error;
                        block = 9; continue;
                    } catch (caught.api.java.lang.reflect.InvocationTargetException error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 12:
                    try {
                        o8 = api.java.lang.Integer.TYPE;
                        o8 = new api.java.lang.Class[] {(api.java.lang.Class) o8};
                        o8 = ((api.java.lang.Class) o3).getMethod(o7, o8);
                        i6 = ((api.androidx.constraintlayout.core.motion.CustomAttribute) o6).mIntegerValue;
                        o6 = api.java.lang.Integer.valueOf(i6);
                        o6 = new api.java.lang.Object[] {(api.java.lang.Object) o6};
                        ((api.java.lang.reflect.Method) o8).invoke(arg1, o6);
                        block = 1; continue;
                    } catch (caught.api.java.lang.NoSuchMethodException error) {
                        caughtError = error;
                        block = 10; continue;
                    } catch (caught.api.java.lang.IllegalAccessException error) {
                        caughtError = error;
                        block = 9; continue;
                    } catch (caught.api.java.lang.reflect.InvocationTargetException error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 13:
                    try {
                        o8 = api.java.lang.Integer.TYPE;
                        o8 = new api.java.lang.Class[] {(api.java.lang.Class) o8};
                        o8 = ((api.java.lang.Class) o3).getMethod(o7, o8);
                        i6 = ((api.androidx.constraintlayout.core.motion.CustomAttribute) o6).mColorValue;
                        o6 = api.java.lang.Integer.valueOf(i6);
                        o6 = new api.java.lang.Object[] {(api.java.lang.Object) o6};
                        ((api.java.lang.reflect.Method) o8).invoke(arg1, o6);
                        block = 1; continue;
                    } catch (caught.api.java.lang.NoSuchMethodException error) {
                        caughtError = error;
                        block = 10; continue;
                    } catch (caught.api.java.lang.IllegalAccessException error) {
                        caughtError = error;
                        block = 9; continue;
                    } catch (caught.api.java.lang.reflect.InvocationTargetException error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 14:
                    try {
                        o8 = api.java.lang.CharSequence.class;
                        o8 = new api.java.lang.Class[] {(api.java.lang.Class) o8};
                        o8 = ((api.java.lang.Class) o3).getMethod(o7, o8);
                        o6 = ((api.androidx.constraintlayout.core.motion.CustomAttribute) o6).mStringValue;
                        o6 = new api.java.lang.Object[] {(api.java.lang.Object) o6};
                        ((api.java.lang.reflect.Method) o8).invoke(arg1, o6);
                        block = 1; continue;
                    } catch (caught.api.java.lang.NoSuchMethodException error) {
                        caughtError = error;
                        block = 10; continue;
                    } catch (caught.api.java.lang.IllegalAccessException error) {
                        caughtError = error;
                        block = 9; continue;
                    } catch (caught.api.java.lang.reflect.InvocationTargetException error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 15:
                    try {
                        o8 = api.java.lang.Boolean.TYPE;
                        o8 = new api.java.lang.Class[] {(api.java.lang.Class) o8};
                        o8 = ((api.java.lang.Class) o3).getMethod(o7, o8);
                        i6 = ((api.androidx.constraintlayout.core.motion.CustomAttribute) o6).mBooleanValue;
                        o6 = api.java.lang.Boolean.valueOf(i6);
                        o6 = new api.java.lang.Object[] {(api.java.lang.Object) o6};
                        ((api.java.lang.reflect.Method) o8).invoke(arg1, o6);
                        block = 1; continue;
                    } catch (caught.api.java.lang.NoSuchMethodException error) {
                        caughtError = error;
                        block = 10; continue;
                    } catch (caught.api.java.lang.IllegalAccessException error) {
                        caughtError = error;
                        block = 9; continue;
                    } catch (caught.api.java.lang.reflect.InvocationTargetException error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 16:
                    try {
                        o8 = api.java.lang.Integer.TYPE;
                        o8 = new api.java.lang.Class[] {(api.java.lang.Class) o8};
                        o8 = ((api.java.lang.Class) o3).getMethod(o7, o8);
                        i6 = ((api.androidx.constraintlayout.core.motion.CustomAttribute) o6).mIntegerValue;
                        o6 = api.java.lang.Integer.valueOf(i6);
                        o6 = new api.java.lang.Object[] {(api.java.lang.Object) o6};
                        ((api.java.lang.reflect.Method) o8).invoke(arg1, o6);
                    } catch (caught.api.java.lang.NoSuchMethodException error) {
                        caughtError = error;
                        block = 10; continue;
                    } catch (caught.api.java.lang.IllegalAccessException error) {
                        caughtError = error;
                        block = 9; continue;
                    } catch (caught.api.java.lang.reflect.InvocationTargetException error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 17:
                    block = 1; continue;
                case 18:
                    o7 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o7).$init();
                    ((api.java.lang.StringBuilder) o7).append(o1);
                    ((api.java.lang.StringBuilder) o7).append(o5);
                    ((api.java.lang.StringBuilder) o7).append(o0);
                    o5 = ((api.java.lang.Class) o3).getName();
                    ((api.java.lang.StringBuilder) o7).append(o5);
                    o5 = ((api.java.lang.StringBuilder) o7).$toString();
                    api.androidx.constraintlayout.core.motion.utils.Utils.loge(o2, o5);
                    ((api.java.lang.Throwable) o6).printStackTrace();
                    block = 1; continue;
                case 19:
                    o7 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o7).$init();
                    ((api.java.lang.StringBuilder) o7).append(o1);
                    ((api.java.lang.StringBuilder) o7).append(o5);
                    ((api.java.lang.StringBuilder) o7).append(o0);
                    o5 = ((api.java.lang.Class) o3).getName();
                    ((api.java.lang.StringBuilder) o7).append(o5);
                    o5 = ((api.java.lang.StringBuilder) o7).$toString();
                    api.androidx.constraintlayout.core.motion.utils.Utils.loge(o2, o5);
                    ((api.java.lang.Throwable) o6).printStackTrace();
                    block = 1; continue;
                case 20:
                    o6 = ((api.java.lang.Throwable) o6).getMessage();
                    api.androidx.constraintlayout.core.motion.utils.Utils.loge(o2, o6);
                    o6 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o6).$init();
                    ((api.java.lang.StringBuilder) o6).append(o1);
                    ((api.java.lang.StringBuilder) o6).append(o5);
                    ((api.java.lang.StringBuilder) o6).append(o0);
                    o5 = ((api.java.lang.Class) o3).getName();
                    ((api.java.lang.StringBuilder) o6).append(o5);
                    o5 = ((api.java.lang.StringBuilder) o6).$toString();
                    api.androidx.constraintlayout.core.motion.utils.Utils.loge(o2, o5);
                    o5 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o5).$init();
                    o6 = ((api.java.lang.Class) o3).getName();
                    ((api.java.lang.StringBuilder) o5).append(o6);
                    o6 = " must have a method ";
                    ((api.java.lang.StringBuilder) o5).append(o6);
                    ((api.java.lang.StringBuilder) o5).append(o7);
                    o5 = ((api.java.lang.StringBuilder) o5).$toString();
                    api.androidx.constraintlayout.core.motion.utils.Utils.loge(o2, o5);
                    block = 1; continue;
                case 21:
                    return;
            }
        }
    }

    /** applyCustom(Ljava/lang/Object;)V */
    public static void applyCustom(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null;
        int i5 = 0, i6 = 0, i7 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "\" not found on ";
                    o1 = " Custom Attribute \"";
                    o2 = "TransitionLayout";
                    o3 = ((api.java.lang.Object) arg1).$getClass();
                    o4 = ((api.androidx.constraintlayout.core.motion.CustomAttribute) self).mName;
                    i5 = ((api.androidx.constraintlayout.core.motion.CustomAttribute) self).mMethod;
                    if (i5 != 0) { block = 2; continue; }
                case 1:
                    o5 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o5).$init();
                    o6 = "set";
                    ((api.java.lang.StringBuilder) o5).append(o6);
                    ((api.java.lang.StringBuilder) o5).append(o4);
                    o5 = ((api.java.lang.StringBuilder) o5).$toString();
                    block = 3; continue;
                case 2:
                    o5 = o4;
                case 3:
                    try {
                        o6 = api.androidx.constraintlayout.core.motion.CustomAttribute$1.$SwitchMap$androidx$constraintlayout$core$motion$CustomAttribute$AttributeType;
                        o7 = ((api.androidx.constraintlayout.core.motion.CustomAttribute) self).mType;
                        i7 = ((api.java.lang.Enum) o7).ordinal();
                        i6 = ((int[]) o6)[i7];
                        switch (i6) {
                            case 1: block = 13; continue;
                            case 2: block = 12; continue;
                            case 3: block = 11; continue;
                            case 4: block = 10; continue;
                            case 5: block = 4; continue;
                            case 6: block = 13; continue;
                            case 7: block = 9; continue;
                            case 8: block = 5; continue;
                        }
                    } catch (caught.api.java.lang.NoSuchMethodException error) {
                        caughtError = error;
                        block = 8; continue;
                    } catch (caught.api.java.lang.IllegalAccessException error) {
                        caughtError = error;
                        block = 7; continue;
                    } catch (caught.api.java.lang.reflect.InvocationTargetException error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 4:
                    try {
                        block = 18; continue;
                    } catch (caught.api.java.lang.NoSuchMethodException error) {
                        caughtError = error;
                        block = 8; continue;
                    } catch (caught.api.java.lang.IllegalAccessException error) {
                        caughtError = error;
                        block = 7; continue;
                    } catch (caught.api.java.lang.reflect.InvocationTargetException error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 5:
                    try {
                        o6 = api.java.lang.Float.TYPE;
                        o6 = new api.java.lang.Class[] {(api.java.lang.Class) o6};
                        o6 = ((api.java.lang.Class) o3).getMethod(o5, o6);
                        i7 = Float.floatToRawIntBits(((api.androidx.constraintlayout.core.motion.CustomAttribute) self).mFloatValue);
                        o7 = api.java.lang.Float.valueOf(Float.intBitsToFloat(i7));
                        o7 = new api.java.lang.Object[] {(api.java.lang.Object) o7};
                        ((api.java.lang.reflect.Method) o6).invoke(arg1, o7);
                        block = 18; continue;
                    } catch (caught.api.java.lang.NoSuchMethodException error) {
                        caughtError = error;
                        block = 8; continue;
                    } catch (caught.api.java.lang.IllegalAccessException error) {
                        caughtError = error;
                        block = 7; continue;
                    } catch (caught.api.java.lang.reflect.InvocationTargetException error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 6:
                    try {
                        arg1 = caughtError;
                        block = 15; continue;
                    } catch (caught.api.java.lang.NoSuchMethodException error) {
                        caughtError = error;
                        block = 8; continue;
                    } catch (caught.api.java.lang.IllegalAccessException error) {
                        caughtError = error;
                        block = 7; continue;
                    } catch (caught.api.java.lang.reflect.InvocationTargetException error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 7:
                    try {
                        arg1 = caughtError;
                        block = 16; continue;
                    } catch (caught.api.java.lang.NoSuchMethodException error) {
                        caughtError = error;
                        block = 8; continue;
                    } catch (caught.api.java.lang.IllegalAccessException error) {
                        caughtError = error;
                        block = 7; continue;
                    } catch (caught.api.java.lang.reflect.InvocationTargetException error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 8:
                    try {
                        arg1 = caughtError;
                        block = 17; continue;
                    } catch (caught.api.java.lang.NoSuchMethodException error) {
                        caughtError = error;
                        block = 8; continue;
                    } catch (caught.api.java.lang.IllegalAccessException error) {
                        caughtError = error;
                        block = 7; continue;
                    } catch (caught.api.java.lang.reflect.InvocationTargetException error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 9:
                    try {
                        o6 = api.java.lang.Float.TYPE;
                        o6 = new api.java.lang.Class[] {(api.java.lang.Class) o6};
                        o6 = ((api.java.lang.Class) o3).getMethod(o5, o6);
                        i7 = Float.floatToRawIntBits(((api.androidx.constraintlayout.core.motion.CustomAttribute) self).mFloatValue);
                        o7 = api.java.lang.Float.valueOf(Float.intBitsToFloat(i7));
                        o7 = new api.java.lang.Object[] {(api.java.lang.Object) o7};
                        ((api.java.lang.reflect.Method) o6).invoke(arg1, o7);
                        block = 18; continue;
                    } catch (caught.api.java.lang.NoSuchMethodException error) {
                        caughtError = error;
                        block = 8; continue;
                    } catch (caught.api.java.lang.IllegalAccessException error) {
                        caughtError = error;
                        block = 7; continue;
                    } catch (caught.api.java.lang.reflect.InvocationTargetException error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 10:
                    try {
                        o6 = api.java.lang.Integer.TYPE;
                        o6 = new api.java.lang.Class[] {(api.java.lang.Class) o6};
                        o6 = ((api.java.lang.Class) o3).getMethod(o5, o6);
                        i7 = ((api.androidx.constraintlayout.core.motion.CustomAttribute) self).mColorValue;
                        o7 = api.java.lang.Integer.valueOf(i7);
                        o7 = new api.java.lang.Object[] {(api.java.lang.Object) o7};
                        ((api.java.lang.reflect.Method) o6).invoke(arg1, o7);
                        block = 18; continue;
                    } catch (caught.api.java.lang.NoSuchMethodException error) {
                        caughtError = error;
                        block = 8; continue;
                    } catch (caught.api.java.lang.IllegalAccessException error) {
                        caughtError = error;
                        block = 7; continue;
                    } catch (caught.api.java.lang.reflect.InvocationTargetException error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 11:
                    try {
                        o6 = api.java.lang.CharSequence.class;
                        o6 = new api.java.lang.Class[] {(api.java.lang.Class) o6};
                        o6 = ((api.java.lang.Class) o3).getMethod(o5, o6);
                        o7 = ((api.androidx.constraintlayout.core.motion.CustomAttribute) self).mStringValue;
                        o7 = new api.java.lang.Object[] {(api.java.lang.Object) o7};
                        ((api.java.lang.reflect.Method) o6).invoke(arg1, o7);
                        block = 18; continue;
                    } catch (caught.api.java.lang.NoSuchMethodException error) {
                        caughtError = error;
                        block = 8; continue;
                    } catch (caught.api.java.lang.IllegalAccessException error) {
                        caughtError = error;
                        block = 7; continue;
                    } catch (caught.api.java.lang.reflect.InvocationTargetException error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 12:
                    try {
                        o6 = api.java.lang.Boolean.TYPE;
                        o6 = new api.java.lang.Class[] {(api.java.lang.Class) o6};
                        o6 = ((api.java.lang.Class) o3).getMethod(o5, o6);
                        i7 = ((api.androidx.constraintlayout.core.motion.CustomAttribute) self).mBooleanValue;
                        o7 = api.java.lang.Boolean.valueOf(i7);
                        o7 = new api.java.lang.Object[] {(api.java.lang.Object) o7};
                        ((api.java.lang.reflect.Method) o6).invoke(arg1, o7);
                        block = 18; continue;
                    } catch (caught.api.java.lang.NoSuchMethodException error) {
                        caughtError = error;
                        block = 8; continue;
                    } catch (caught.api.java.lang.IllegalAccessException error) {
                        caughtError = error;
                        block = 7; continue;
                    } catch (caught.api.java.lang.reflect.InvocationTargetException error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 13:
                    try {
                        o6 = api.java.lang.Integer.TYPE;
                        o6 = new api.java.lang.Class[] {(api.java.lang.Class) o6};
                        o6 = ((api.java.lang.Class) o3).getMethod(o5, o6);
                        i7 = ((api.androidx.constraintlayout.core.motion.CustomAttribute) self).mIntegerValue;
                        o7 = api.java.lang.Integer.valueOf(i7);
                        o7 = new api.java.lang.Object[] {(api.java.lang.Object) o7};
                        ((api.java.lang.reflect.Method) o6).invoke(arg1, o7);
                    } catch (caught.api.java.lang.NoSuchMethodException error) {
                        caughtError = error;
                        block = 8; continue;
                    } catch (caught.api.java.lang.IllegalAccessException error) {
                        caughtError = error;
                        block = 7; continue;
                    } catch (caught.api.java.lang.reflect.InvocationTargetException error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 14:
                    block = 18; continue;
                case 15:
                    o5 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o5).$init();
                    ((api.java.lang.StringBuilder) o5).append(o1);
                    ((api.java.lang.StringBuilder) o5).append(o4);
                    ((api.java.lang.StringBuilder) o5).append(o0);
                    o0 = ((api.java.lang.Class) o3).getName();
                    ((api.java.lang.StringBuilder) o5).append(o0);
                    o0 = ((api.java.lang.StringBuilder) o5).$toString();
                    api.androidx.constraintlayout.core.motion.utils.Utils.loge(o2, o0);
                    ((api.java.lang.Throwable) arg1).printStackTrace();
                    block = 18; continue;
                case 16:
                    o5 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o5).$init();
                    ((api.java.lang.StringBuilder) o5).append(o1);
                    ((api.java.lang.StringBuilder) o5).append(o4);
                    ((api.java.lang.StringBuilder) o5).append(o0);
                    o0 = ((api.java.lang.Class) o3).getName();
                    ((api.java.lang.StringBuilder) o5).append(o0);
                    o0 = ((api.java.lang.StringBuilder) o5).$toString();
                    api.androidx.constraintlayout.core.motion.utils.Utils.loge(o2, o0);
                    ((api.java.lang.Throwable) arg1).printStackTrace();
                    block = 18; continue;
                case 17:
                    arg1 = ((api.java.lang.Throwable) arg1).getMessage();
                    api.androidx.constraintlayout.core.motion.utils.Utils.loge(o2, arg1);
                    arg1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) arg1).$init();
                    ((api.java.lang.StringBuilder) arg1).append(o1);
                    ((api.java.lang.StringBuilder) arg1).append(o4);
                    ((api.java.lang.StringBuilder) arg1).append(o0);
                    o0 = ((api.java.lang.Class) o3).getName();
                    ((api.java.lang.StringBuilder) arg1).append(o0);
                    arg1 = ((api.java.lang.StringBuilder) arg1).$toString();
                    api.androidx.constraintlayout.core.motion.utils.Utils.loge(o2, arg1);
                    arg1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) arg1).$init();
                    o0 = ((api.java.lang.Class) o3).getName();
                    ((api.java.lang.StringBuilder) arg1).append(o0);
                    o0 = " must have a method ";
                    ((api.java.lang.StringBuilder) arg1).append(o0);
                    ((api.java.lang.StringBuilder) arg1).append(o5);
                    arg1 = ((api.java.lang.StringBuilder) arg1).$toString();
                    api.androidx.constraintlayout.core.motion.utils.Utils.loge(o2, arg1);
                case 18:
                    return;
            }
        }
    }

    /** diff(Landroidx/constraintlayout/core/motion/CustomAttribute;)Z */
    public static int diff(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0, i2 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 0;
                    o0 = null;
                    if (arg1 == null) { block = 22; continue; }
                case 1:
                    o1 = ((api.androidx.constraintlayout.core.motion.CustomAttribute) self).mType;
                    o2 = ((api.androidx.constraintlayout.core.motion.CustomAttribute) arg1).mType;
                    if (o1 == o2) { block = 3; continue; }
                case 2:
                    block = 22; continue;
                case 3:
                    o2 = api.androidx.constraintlayout.core.motion.CustomAttribute$1.$SwitchMap$androidx$constraintlayout$core$motion$CustomAttribute$AttributeType;
                    i1 = ((api.java.lang.Enum) o1).ordinal();
                    i1 = ((int[]) o2)[i1];
                    i2 = 1;
                    switch (i1) {
                        case 1: block = 20; continue;
                        case 2: block = 17; continue;
                        case 3: block = 14; continue;
                        case 4: block = 11; continue;
                        case 5: block = 11; continue;
                        case 6: block = 20; continue;
                        case 7: block = 8; continue;
                        case 8: block = 5; continue;
                    }
                case 4:
                    return i0;
                case 5:
                    i1 = Float.floatToRawIntBits(((api.androidx.constraintlayout.core.motion.CustomAttribute) self).mFloatValue);
                    iA1 = Float.floatToRawIntBits(((api.androidx.constraintlayout.core.motion.CustomAttribute) arg1).mFloatValue);
                    iA1 = bridge.Runtime.cmpl(Float.intBitsToFloat(i1), Float.intBitsToFloat(iA1));
                    if (iA1 != 0) { block = 7; continue; }
                case 6:
                    i0 = i2;
                case 7:
                    return i0;
                case 8:
                    i1 = Float.floatToRawIntBits(((api.androidx.constraintlayout.core.motion.CustomAttribute) self).mFloatValue);
                    iA1 = Float.floatToRawIntBits(((api.androidx.constraintlayout.core.motion.CustomAttribute) arg1).mFloatValue);
                    iA1 = bridge.Runtime.cmpl(Float.intBitsToFloat(i1), Float.intBitsToFloat(iA1));
                    if (iA1 != 0) { block = 10; continue; }
                case 9:
                    i0 = i2;
                case 10:
                    return i0;
                case 11:
                    i1 = ((api.androidx.constraintlayout.core.motion.CustomAttribute) self).mColorValue;
                    iA1 = ((api.androidx.constraintlayout.core.motion.CustomAttribute) arg1).mColorValue;
                    if (i1 != iA1) { block = 13; continue; }
                case 12:
                    i0 = i2;
                case 13:
                    return i0;
                case 14:
                    i1 = ((api.androidx.constraintlayout.core.motion.CustomAttribute) self).mIntegerValue;
                    iA1 = ((api.androidx.constraintlayout.core.motion.CustomAttribute) arg1).mIntegerValue;
                    if (i1 != iA1) { block = 16; continue; }
                case 15:
                    i0 = i2;
                case 16:
                    return i0;
                case 17:
                    i1 = ((api.androidx.constraintlayout.core.motion.CustomAttribute) self).mBooleanValue;
                    iA1 = ((api.androidx.constraintlayout.core.motion.CustomAttribute) arg1).mBooleanValue;
                    if (i1 != iA1) { block = 19; continue; }
                case 18:
                    i0 = i2;
                case 19:
                    return i0;
                case 20:
                    i1 = ((api.androidx.constraintlayout.core.motion.CustomAttribute) self).mIntegerValue;
                    iA1 = ((api.androidx.constraintlayout.core.motion.CustomAttribute) arg1).mIntegerValue;
                    if (i1 != iA1) { block = 22; continue; }
                case 21:
                    i0 = i2;
                case 22:
                    return i0;
            }
        }
    }

    /** getType()Landroidx/constraintlayout/core/motion/CustomAttribute$AttributeType; */
    public static Object getType(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.constraintlayout.core.motion.CustomAttribute) self).mType;
        return o0;
    }

    /** getValueToInterpolate()F */
    public static float getValueToInterpolate(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.androidx.constraintlayout.core.motion.CustomAttribute$1.$SwitchMap$androidx$constraintlayout$core$motion$CustomAttribute$AttributeType;
                    o1 = ((api.androidx.constraintlayout.core.motion.CustomAttribute) self).mType;
                    i1 = ((api.java.lang.Enum) o1).ordinal();
                    i0 = ((int[]) o0)[i1];
                    switch (i0) {
                        case 2: block = 7; continue;
                        case 3: block = 6; continue;
                        case 4: block = 5; continue;
                        case 5: block = 5; continue;
                        case 6: block = 4; continue;
                        case 7: block = 3; continue;
                        case 8: block = 2; continue;
                    }
                case 1:
                    i0 = 0x7fc00000;
                    return Float.intBitsToFloat(i0);
                case 2:
                    i0 = Float.floatToRawIntBits(((api.androidx.constraintlayout.core.motion.CustomAttribute) self).mFloatValue);
                    return Float.intBitsToFloat(i0);
                case 3:
                    i0 = Float.floatToRawIntBits(((api.androidx.constraintlayout.core.motion.CustomAttribute) self).mFloatValue);
                    return Float.intBitsToFloat(i0);
                case 4:
                    i0 = ((api.androidx.constraintlayout.core.motion.CustomAttribute) self).mIntegerValue;
                    i0 = Float.floatToRawIntBits((float) i0);
                    return Float.intBitsToFloat(i0);
                case 5:
                    o0 = api.java.lang.RuntimeException.$allocate();
                    o1 = "Color does not have a single color to interpolate";
                    ((api.java.lang.RuntimeException) o0).$init(o1);
                    throw (Throwable) o0;
                case 6:
                    o0 = api.java.lang.RuntimeException.$allocate();
                    o1 = "Cannot interpolate String";
                    ((api.java.lang.RuntimeException) o0).$init(o1);
                    throw (Throwable) o0;
                case 7:
                    i0 = ((api.androidx.constraintlayout.core.motion.CustomAttribute) self).mBooleanValue;
                    if (i0 == 0) { block = 9; continue; }
                case 8:
                    i0 = 0x3f800000;
                    block = 10; continue;
                case 9:
                    i0 = 0;
                    o0 = null;
                case 10:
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
                    o0 = api.androidx.constraintlayout.core.motion.CustomAttribute$1.$SwitchMap$androidx$constraintlayout$core$motion$CustomAttribute$AttributeType;
                    o1 = ((api.androidx.constraintlayout.core.motion.CustomAttribute) self).mType;
                    i1 = ((api.java.lang.Enum) o1).ordinal();
                    i0 = ((int[]) o0)[i1];
                    i1 = 0;
                    o1 = null;
                    switch (i0) {
                        case 2: block = 7; continue;
                        case 3: block = 6; continue;
                        case 4: block = 5; continue;
                        case 5: block = 5; continue;
                        case 6: block = 4; continue;
                        case 7: block = 3; continue;
                        case 8: block = 2; continue;
                    }
                case 1:
                    block = 11; continue;
                case 2:
                    i0 = Float.floatToRawIntBits(((api.androidx.constraintlayout.core.motion.CustomAttribute) self).mFloatValue);
                    ((float[]) arg1)[i1] = Float.intBitsToFloat(i0);
                    block = 11; continue;
                case 3:
                    i0 = Float.floatToRawIntBits(((api.androidx.constraintlayout.core.motion.CustomAttribute) self).mFloatValue);
                    ((float[]) arg1)[i1] = Float.intBitsToFloat(i0);
                    block = 11; continue;
                case 4:
                    i0 = ((api.androidx.constraintlayout.core.motion.CustomAttribute) self).mIntegerValue;
                    i0 = Float.floatToRawIntBits((float) i0);
                    ((float[]) arg1)[i1] = Float.intBitsToFloat(i0);
                    block = 11; continue;
                case 5:
                    i0 = ((api.androidx.constraintlayout.core.motion.CustomAttribute) self).mColorValue;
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
                case 6:
                    arg1 = api.java.lang.RuntimeException.$allocate();
                    o0 = "Color does not have a single color to interpolate";
                    ((api.java.lang.RuntimeException) arg1).$init(o0);
                    throw (Throwable) arg1;
                case 7:
                    i0 = ((api.androidx.constraintlayout.core.motion.CustomAttribute) self).mBooleanValue;
                    if (i0 == 0) { block = 9; continue; }
                case 8:
                    i0 = 0x3f800000;
                    block = 10; continue;
                case 9:
                    i0 = 0;
                    o0 = null;
                case 10:
                    ((float[]) arg1)[i1] = Float.intBitsToFloat(i0);
                case 11:
                    return;
            }
        }
    }

    /** isContinuous()Z */
    public static int isContinuous(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.androidx.constraintlayout.core.motion.CustomAttribute$1.$SwitchMap$androidx$constraintlayout$core$motion$CustomAttribute$AttributeType;
                    o1 = ((api.androidx.constraintlayout.core.motion.CustomAttribute) self).mType;
                    i1 = ((api.java.lang.Enum) o1).ordinal();
                    i0 = ((int[]) o0)[i1];
                    i1 = 1;
                    if (i0 == i1) { block = 4; continue; }
                case 1:
                    i2 = 2;
                    if (i0 == i2) { block = 4; continue; }
                case 2:
                    i2 = 3;
                    if (i0 == i2) { block = 4; continue; }
                case 3:
                    return i1;
                case 4:
                    i0 = 0;
                    o0 = null;
                    return i0;
            }
        }
    }

    /** numberOfInterpolatedValues()I */
    public static int numberOfInterpolatedValues(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.androidx.constraintlayout.core.motion.CustomAttribute$1.$SwitchMap$androidx$constraintlayout$core$motion$CustomAttribute$AttributeType;
                    o1 = ((api.androidx.constraintlayout.core.motion.CustomAttribute) self).mType;
                    i1 = ((api.java.lang.Enum) o1).ordinal();
                    i0 = ((int[]) o0)[i1];
                    i1 = 4;
                    if (i0 == i1) { block = 3; continue; }
                case 1:
                    i2 = 5;
                    if (i0 == i2) { block = 3; continue; }
                case 2:
                    i0 = 1;
                    return i0;
                case 3:
                    return i1;
            }
        }
    }

    /** setColorValue(I)V */
    public static void setColorValue(Object self, int arg1) throws Throwable {
        ((api.androidx.constraintlayout.core.motion.CustomAttribute) self).mColorValue = arg1;
        return;
    }

    /** setFloatValue(F)V */
    public static void setFloatValue(Object self, float arg1) throws Throwable {
        int bits1 = Float.floatToRawIntBits(arg1);
        ((api.androidx.constraintlayout.core.motion.CustomAttribute) self).mFloatValue = Float.intBitsToFloat(bits1);
        return;
    }

    /** setIntValue(I)V */
    public static void setIntValue(Object self, int arg1) throws Throwable {
        ((api.androidx.constraintlayout.core.motion.CustomAttribute) self).mIntegerValue = arg1;
        return;
    }

    /** setInterpolatedValue(Ljava/lang/Object;[F)V */
    public static void setInterpolatedValue(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o10 = null;
        int i7 = 0, i8 = 0, i9 = 0, i10 = 0, i11 = 0, i12 = 0, i13 = 0, i14 = 0;
        long l7 = 0L, l8 = 0L, l11 = 0L, l14 = 0L;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o1 = self;
                    o2 = arg1;
                    o3 = "\"";
                    o4 = " on View \"";
                    o5 = "TransitionLayout";
                    o0 = ((api.java.lang.Object) arg1).$getClass();
                    o6 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o6).$init();
                    o7 = "set";
                    ((api.java.lang.StringBuilder) o6).append(o7);
                    o7 = ((api.androidx.constraintlayout.core.motion.CustomAttribute) o1).mName;
                    ((api.java.lang.StringBuilder) o6).append(o7);
                    o6 = ((api.java.lang.StringBuilder) o6).$toString();
                case 1:
                    try {
                        o7 = api.androidx.constraintlayout.core.motion.CustomAttribute$1.$SwitchMap$androidx$constraintlayout$core$motion$CustomAttribute$AttributeType;
                        o8 = ((api.androidx.constraintlayout.core.motion.CustomAttribute) o1).mType;
                        i8 = ((api.java.lang.Enum) o8).ordinal();
                        i7 = ((int[]) o7)[i8];
                        i8 = 1;
                        i9 = 2;
                        i10 = 0;
                        o10 = null;
                        if (i7 == i9) { block = 16; continue; }
                    } catch (caught.api.java.lang.NoSuchMethodException error) {
                        caughtError = error;
                        block = 11; continue;
                    } catch (caught.api.java.lang.IllegalAccessException error) {
                        caughtError = error;
                        block = 10; continue;
                    } catch (caught.api.java.lang.reflect.InvocationTargetException error) {
                        caughtError = error;
                        block = 9; continue;
                    }
                case 2:
                    try {
                        i11 = 3;
                        if (i7 == i11) { block = 15; continue; }
                    } catch (caught.api.java.lang.NoSuchMethodException error) {
                        caughtError = error;
                        block = 11; continue;
                    } catch (caught.api.java.lang.IllegalAccessException error) {
                        caughtError = error;
                        block = 10; continue;
                    } catch (caught.api.java.lang.reflect.InvocationTargetException error) {
                        caughtError = error;
                        block = 9; continue;
                    }
                case 3:
                    try {
                        i12 = 4;
                        i13 = 8;
                        if (i7 == i12) { block = 14; continue; }
                    } catch (caught.api.java.lang.NoSuchMethodException error) {
                        caughtError = error;
                        block = 11; continue;
                    } catch (caught.api.java.lang.IllegalAccessException error) {
                        caughtError = error;
                        block = 10; continue;
                    } catch (caught.api.java.lang.reflect.InvocationTargetException error) {
                        caughtError = error;
                        block = 9; continue;
                    }
                case 4:
                    try {
                        i8 = 6;
                        if (i7 == i8) { block = 13; continue; }
                    } catch (caught.api.java.lang.NoSuchMethodException error) {
                        caughtError = error;
                        block = 11; continue;
                    } catch (caught.api.java.lang.IllegalAccessException error) {
                        caughtError = error;
                        block = 10; continue;
                    } catch (caught.api.java.lang.reflect.InvocationTargetException error) {
                        caughtError = error;
                        block = 9; continue;
                    }
                case 5:
                    try {
                        i8 = 7;
                        if (i7 == i8) { block = 12; continue; }
                    } catch (caught.api.java.lang.NoSuchMethodException error) {
                        caughtError = error;
                        block = 11; continue;
                    } catch (caught.api.java.lang.IllegalAccessException error) {
                        caughtError = error;
                        block = 10; continue;
                    } catch (caught.api.java.lang.reflect.InvocationTargetException error) {
                        caughtError = error;
                        block = 9; continue;
                    }
                case 6:
                    try {
                        if (i7 == i13) { block = 8; continue; }
                    } catch (caught.api.java.lang.NoSuchMethodException error) {
                        caughtError = error;
                        block = 11; continue;
                    } catch (caught.api.java.lang.IllegalAccessException error) {
                        caughtError = error;
                        block = 10; continue;
                    } catch (caught.api.java.lang.reflect.InvocationTargetException error) {
                        caughtError = error;
                        block = 9; continue;
                    }
                case 7:
                    try {
                        block = 24; continue;
                    } catch (caught.api.java.lang.NoSuchMethodException error) {
                        caughtError = error;
                        block = 11; continue;
                    } catch (caught.api.java.lang.IllegalAccessException error) {
                        caughtError = error;
                        block = 10; continue;
                    } catch (caught.api.java.lang.reflect.InvocationTargetException error) {
                        caughtError = error;
                        block = 9; continue;
                    }
                case 8:
                    try {
                        o7 = api.java.lang.Float.TYPE;
                        o7 = new api.java.lang.Class[] {(api.java.lang.Class) o7};
                        o0 = ((api.java.lang.Class) o0).getMethod(o6, o7);
                        i7 = Float.floatToRawIntBits(((float[]) arg2)[i10]);
                        o7 = api.java.lang.Float.valueOf(Float.intBitsToFloat(i7));
                        o7 = new api.java.lang.Object[] {(api.java.lang.Object) o7};
                        ((api.java.lang.reflect.Method) o0).invoke(o2, o7);
                        block = 24; continue;
                    } catch (caught.api.java.lang.NoSuchMethodException error) {
                        caughtError = error;
                        block = 11; continue;
                    } catch (caught.api.java.lang.IllegalAccessException error) {
                        caughtError = error;
                        block = 10; continue;
                    } catch (caught.api.java.lang.reflect.InvocationTargetException error) {
                        caughtError = error;
                        block = 9; continue;
                    }
                case 9:
                    try {
                        o0 = caughtError;
                        block = 21; continue;
                    } catch (caught.api.java.lang.NoSuchMethodException error) {
                        caughtError = error;
                        block = 11; continue;
                    } catch (caught.api.java.lang.IllegalAccessException error) {
                        caughtError = error;
                        block = 10; continue;
                    } catch (caught.api.java.lang.reflect.InvocationTargetException error) {
                        caughtError = error;
                        block = 9; continue;
                    }
                case 10:
                    try {
                        o0 = caughtError;
                        block = 22; continue;
                    } catch (caught.api.java.lang.NoSuchMethodException error) {
                        caughtError = error;
                        block = 11; continue;
                    } catch (caught.api.java.lang.IllegalAccessException error) {
                        caughtError = error;
                        block = 10; continue;
                    } catch (caught.api.java.lang.reflect.InvocationTargetException error) {
                        caughtError = error;
                        block = 9; continue;
                    }
                case 11:
                    try {
                        o0 = caughtError;
                        block = 23; continue;
                    } catch (caught.api.java.lang.NoSuchMethodException error) {
                        caughtError = error;
                        block = 11; continue;
                    } catch (caught.api.java.lang.IllegalAccessException error) {
                        caughtError = error;
                        block = 10; continue;
                    } catch (caught.api.java.lang.reflect.InvocationTargetException error) {
                        caughtError = error;
                        block = 9; continue;
                    }
                case 12:
                    try {
                        o7 = api.java.lang.Float.TYPE;
                        o7 = new api.java.lang.Class[] {(api.java.lang.Class) o7};
                        o0 = ((api.java.lang.Class) o0).getMethod(o6, o7);
                        i7 = Float.floatToRawIntBits(((float[]) arg2)[i10]);
                        o7 = api.java.lang.Float.valueOf(Float.intBitsToFloat(i7));
                        o7 = new api.java.lang.Object[] {(api.java.lang.Object) o7};
                        ((api.java.lang.reflect.Method) o0).invoke(o2, o7);
                        block = 24; continue;
                    } catch (caught.api.java.lang.NoSuchMethodException error) {
                        caughtError = error;
                        block = 11; continue;
                    } catch (caught.api.java.lang.IllegalAccessException error) {
                        caughtError = error;
                        block = 10; continue;
                    } catch (caught.api.java.lang.reflect.InvocationTargetException error) {
                        caughtError = error;
                        block = 9; continue;
                    }
                case 13:
                    try {
                        o7 = api.java.lang.Integer.TYPE;
                        o7 = new api.java.lang.Class[] {(api.java.lang.Class) o7};
                        o0 = ((api.java.lang.Class) o0).getMethod(o6, o7);
                        i7 = Float.floatToRawIntBits(((float[]) arg2)[i10]);
                        i7 = (int) Float.intBitsToFloat(i7);
                        o7 = api.java.lang.Integer.valueOf(i7);
                        o7 = new api.java.lang.Object[] {(api.java.lang.Object) o7};
                        ((api.java.lang.reflect.Method) o0).invoke(o2, o7);
                        block = 24; continue;
                    } catch (caught.api.java.lang.NoSuchMethodException error) {
                        caughtError = error;
                        block = 11; continue;
                    } catch (caught.api.java.lang.IllegalAccessException error) {
                        caughtError = error;
                        block = 10; continue;
                    } catch (caught.api.java.lang.reflect.InvocationTargetException error) {
                        caughtError = error;
                        block = 9; continue;
                    }
                case 14:
                    try {
                        o7 = api.java.lang.Integer.TYPE;
                        o7 = new api.java.lang.Class[] {(api.java.lang.Class) o7};
                        o0 = ((api.java.lang.Class) o0).getMethod(o6, o7);
                        i7 = Float.floatToRawIntBits(((float[]) arg2)[i10]);
                        l14 = Double.doubleToRawLongBits((double) Float.intBitsToFloat(i7));
                        l11 = 4601859982876761367L;
                        l14 = Double.doubleToRawLongBits(api.java.lang.Math.pow(Double.longBitsToDouble(l14), Double.longBitsToDouble(l11)));
                        i10 = Float.floatToRawIntBits((float) Double.longBitsToDouble(l14));
                        i14 = 0x437f0000;
                        i10 = Float.floatToRawIntBits(Float.intBitsToFloat(i10) * Float.intBitsToFloat(i14));
                        i10 = (int) Float.intBitsToFloat(i10);
                        i10 = api.androidx.constraintlayout.core.motion.CustomAttribute.clamp(i10);
                        i8 = Float.floatToRawIntBits(((float[]) arg2)[i8]);
                        l7 = Double.doubleToRawLongBits((double) Float.intBitsToFloat(i8));
                        l7 = Double.doubleToRawLongBits(api.java.lang.Math.pow(Double.longBitsToDouble(l7), Double.longBitsToDouble(l11)));
                        i7 = Float.floatToRawIntBits((float) Double.longBitsToDouble(l7));
                        i7 = Float.floatToRawIntBits(Float.intBitsToFloat(i7) * Float.intBitsToFloat(i14));
                        i7 = (int) Float.intBitsToFloat(i7);
                        i7 = api.androidx.constraintlayout.core.motion.CustomAttribute.clamp(i7);
                        i8 = Float.floatToRawIntBits(((float[]) arg2)[i9]);
                        l8 = Double.doubleToRawLongBits((double) Float.intBitsToFloat(i8));
                        l8 = Double.doubleToRawLongBits(api.java.lang.Math.pow(Double.longBitsToDouble(l8), Double.longBitsToDouble(l11)));
                        i8 = Float.floatToRawIntBits((float) Double.longBitsToDouble(l8));
                        i8 = Float.floatToRawIntBits(Float.intBitsToFloat(i8) * Float.intBitsToFloat(i14));
                        i8 = (int) Float.intBitsToFloat(i8);
                        i8 = api.androidx.constraintlayout.core.motion.CustomAttribute.clamp(i8);
                        i9 = 3;
                        i9 = Float.floatToRawIntBits(((float[]) arg2)[i9]);
                        i9 = Float.floatToRawIntBits(Float.intBitsToFloat(i9) * Float.intBitsToFloat(i14));
                        i9 = (int) Float.intBitsToFloat(i9);
                        i9 = api.androidx.constraintlayout.core.motion.CustomAttribute.clamp(i9);
                        i9 = i9 << 24;
                        i10 = i10 << 16;
                        i9 = i9 | i10;
                        i7 = i7 << i13;
                        i7 = i7 | i9;
                        i7 = i7 | i8;
                        o7 = api.java.lang.Integer.valueOf(i7);
                        o7 = new api.java.lang.Object[] {(api.java.lang.Object) o7};
                        ((api.java.lang.reflect.Method) o0).invoke(o2, o7);
                        block = 24; continue;
                    } catch (caught.api.java.lang.NoSuchMethodException error) {
                        caughtError = error;
                        block = 11; continue;
                    } catch (caught.api.java.lang.IllegalAccessException error) {
                        caughtError = error;
                        block = 10; continue;
                    } catch (caught.api.java.lang.reflect.InvocationTargetException error) {
                        caughtError = error;
                        block = 9; continue;
                    }
                case 15:
                    try {
                        o0 = api.java.lang.RuntimeException.$allocate();
                        o7 = api.java.lang.StringBuilder.$allocate();
                        ((api.java.lang.StringBuilder) o7).$init();
                        o8 = "unable to interpolate strings ";
                        ((api.java.lang.StringBuilder) o7).append(o8);
                        o8 = ((api.androidx.constraintlayout.core.motion.CustomAttribute) o1).mName;
                        ((api.java.lang.StringBuilder) o7).append(o8);
                        o7 = ((api.java.lang.StringBuilder) o7).$toString();
                        ((api.java.lang.RuntimeException) o0).$init(o7);
                        throw (Throwable) o0;
                    } catch (caught.api.java.lang.NoSuchMethodException error) {
                        caughtError = error;
                        block = 11; continue;
                    } catch (caught.api.java.lang.IllegalAccessException error) {
                        caughtError = error;
                        block = 10; continue;
                    } catch (caught.api.java.lang.reflect.InvocationTargetException error) {
                        caughtError = error;
                        block = 9; continue;
                    }
                case 16:
                    try {
                        o7 = api.java.lang.Boolean.TYPE;
                        o7 = new api.java.lang.Class[] {(api.java.lang.Class) o7};
                        o0 = ((api.java.lang.Class) o0).getMethod(o6, o7);
                        i7 = Float.floatToRawIntBits(((float[]) arg2)[i10]);
                        i9 = 0x3f000000;
                        i7 = bridge.Runtime.cmpl(Float.intBitsToFloat(i7), Float.intBitsToFloat(i9));
                        if (i7 <= 0) { block = 18; continue; }
                    } catch (caught.api.java.lang.NoSuchMethodException error) {
                        caughtError = error;
                        block = 11; continue;
                    } catch (caught.api.java.lang.IllegalAccessException error) {
                        caughtError = error;
                        block = 10; continue;
                    } catch (caught.api.java.lang.reflect.InvocationTargetException error) {
                        caughtError = error;
                        block = 9; continue;
                    }
                case 17:
                    try {
                        block = 19; continue;
                    } catch (caught.api.java.lang.NoSuchMethodException error) {
                        caughtError = error;
                        block = 11; continue;
                    } catch (caught.api.java.lang.IllegalAccessException error) {
                        caughtError = error;
                        block = 10; continue;
                    } catch (caught.api.java.lang.reflect.InvocationTargetException error) {
                        caughtError = error;
                        block = 9; continue;
                    }
                case 18:
                    try {
                        i8 = i10;
                    } catch (caught.api.java.lang.NoSuchMethodException error) {
                        caughtError = error;
                        block = 11; continue;
                    } catch (caught.api.java.lang.IllegalAccessException error) {
                        caughtError = error;
                        block = 10; continue;
                    } catch (caught.api.java.lang.reflect.InvocationTargetException error) {
                        caughtError = error;
                        block = 9; continue;
                    }
                case 19:
                    try {
                        o7 = api.java.lang.Boolean.valueOf(i8);
                        o7 = new api.java.lang.Object[] {(api.java.lang.Object) o7};
                        ((api.java.lang.reflect.Method) o0).invoke(o2, o7);
                    } catch (caught.api.java.lang.NoSuchMethodException error) {
                        caughtError = error;
                        block = 11; continue;
                    } catch (caught.api.java.lang.IllegalAccessException error) {
                        caughtError = error;
                        block = 10; continue;
                    } catch (caught.api.java.lang.reflect.InvocationTargetException error) {
                        caughtError = error;
                        block = 9; continue;
                    }
                case 20:
                    block = 24; continue;
                case 21:
                    ((api.java.lang.Throwable) o0).printStackTrace();
                    block = 24; continue;
                case 22:
                    o7 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o7).$init();
                    o8 = "cannot access method ";
                    ((api.java.lang.StringBuilder) o7).append(o8);
                    ((api.java.lang.StringBuilder) o7).append(o6);
                    ((api.java.lang.StringBuilder) o7).append(o4);
                    o2 = ((api.java.lang.Object) arg1).$getClass();
                    o2 = ((api.java.lang.Class) o2).getName();
                    ((api.java.lang.StringBuilder) o7).append(o2);
                    ((api.java.lang.StringBuilder) o7).append(o3);
                    o2 = ((api.java.lang.StringBuilder) o7).$toString();
                    api.androidx.constraintlayout.core.motion.utils.Utils.loge(o5, o2);
                    ((api.java.lang.Throwable) o0).printStackTrace();
                    block = 24; continue;
                case 23:
                    o7 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o7).$init();
                    o8 = "no method ";
                    ((api.java.lang.StringBuilder) o7).append(o8);
                    ((api.java.lang.StringBuilder) o7).append(o6);
                    ((api.java.lang.StringBuilder) o7).append(o4);
                    o2 = ((api.java.lang.Object) arg1).$getClass();
                    o2 = ((api.java.lang.Class) o2).getName();
                    ((api.java.lang.StringBuilder) o7).append(o2);
                    ((api.java.lang.StringBuilder) o7).append(o3);
                    o2 = ((api.java.lang.StringBuilder) o7).$toString();
                    api.androidx.constraintlayout.core.motion.utils.Utils.loge(o5, o2);
                    ((api.java.lang.Throwable) o0).printStackTrace();
                case 24:
                    return;
            }
        }
    }

    /** setStringValue(Ljava/lang/String;)V */
    public static void setStringValue(Object self, Object arg1) throws Throwable {
        ((api.androidx.constraintlayout.core.motion.CustomAttribute) self).mStringValue = arg1;
        return;
    }

    /** setValue(Ljava/lang/Object;)V */
    public static void setValue(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.androidx.constraintlayout.core.motion.CustomAttribute$1.$SwitchMap$androidx$constraintlayout$core$motion$CustomAttribute$AttributeType;
                    o1 = ((api.androidx.constraintlayout.core.motion.CustomAttribute) self).mType;
                    i1 = ((api.java.lang.Enum) o1).ordinal();
                    i0 = ((int[]) o0)[i1];
                    switch (i0) {
                        case 1: block = 7; continue;
                        case 2: block = 6; continue;
                        case 3: block = 5; continue;
                        case 4: block = 4; continue;
                        case 5: block = 4; continue;
                        case 6: block = 7; continue;
                        case 7: block = 3; continue;
                        case 8: block = 2; continue;
                    }
                case 1:
                    block = 8; continue;
                case 2:
                    arg1 = bridge.Runtime.cast(arg1, api.java.lang.Float.class);
                    iA1 = Float.floatToRawIntBits(((api.java.lang.Float) arg1).floatValue());
                    ((api.androidx.constraintlayout.core.motion.CustomAttribute) self).mFloatValue = Float.intBitsToFloat(iA1);
                    block = 8; continue;
                case 3:
                    arg1 = bridge.Runtime.cast(arg1, api.java.lang.Float.class);
                    iA1 = Float.floatToRawIntBits(((api.java.lang.Float) arg1).floatValue());
                    ((api.androidx.constraintlayout.core.motion.CustomAttribute) self).mFloatValue = Float.intBitsToFloat(iA1);
                    block = 8; continue;
                case 4:
                    arg1 = bridge.Runtime.cast(arg1, api.java.lang.Integer.class);
                    iA1 = ((api.java.lang.Integer) arg1).intValue();
                    ((api.androidx.constraintlayout.core.motion.CustomAttribute) self).mColorValue = iA1;
                    block = 8; continue;
                case 5:
                    arg1 = bridge.Runtime.cast(arg1, api.java.lang.String.class);
                    ((api.androidx.constraintlayout.core.motion.CustomAttribute) self).mStringValue = arg1;
                    block = 8; continue;
                case 6:
                    arg1 = bridge.Runtime.cast(arg1, api.java.lang.Boolean.class);
                    iA1 = ((api.java.lang.Boolean) arg1).booleanValue();
                    ((api.androidx.constraintlayout.core.motion.CustomAttribute) self).mBooleanValue = iA1;
                    block = 8; continue;
                case 7:
                    arg1 = bridge.Runtime.cast(arg1, api.java.lang.Integer.class);
                    iA1 = ((api.java.lang.Integer) arg1).intValue();
                    ((api.androidx.constraintlayout.core.motion.CustomAttribute) self).mIntegerValue = iA1;
                case 8:
                    return;
            }
        }
    }

    /** setValue([F)V */
    public static void setValue$2(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0, i2 = 0, iA1 = 0;
        long l3 = 0L, l5 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.androidx.constraintlayout.core.motion.CustomAttribute$1.$SwitchMap$androidx$constraintlayout$core$motion$CustomAttribute$AttributeType;
                    o1 = ((api.androidx.constraintlayout.core.motion.CustomAttribute) self).mType;
                    i1 = ((api.java.lang.Enum) o1).ordinal();
                    i0 = ((int[]) o0)[i1];
                    i1 = 1;
                    i2 = 0;
                    o2 = null;
                    switch (i0) {
                        case 1: block = 10; continue;
                        case 2: block = 6; continue;
                        case 3: block = 5; continue;
                        case 4: block = 4; continue;
                        case 5: block = 4; continue;
                        case 6: block = 10; continue;
                        case 7: block = 3; continue;
                        case 8: block = 2; continue;
                    }
                case 1:
                    block = 11; continue;
                case 2:
                    iA1 = Float.floatToRawIntBits(((float[]) arg1)[i2]);
                    ((api.androidx.constraintlayout.core.motion.CustomAttribute) self).mFloatValue = Float.intBitsToFloat(iA1);
                    block = 11; continue;
                case 3:
                    iA1 = Float.floatToRawIntBits(((float[]) arg1)[i2]);
                    ((api.androidx.constraintlayout.core.motion.CustomAttribute) self).mFloatValue = Float.intBitsToFloat(iA1);
                    block = 11; continue;
                case 4:
                    i0 = Float.floatToRawIntBits(((float[]) arg1)[i2]);
                    i1 = Float.floatToRawIntBits(((float[]) arg1)[i1]);
                    i2 = 2;
                    i2 = Float.floatToRawIntBits(((float[]) arg1)[i2]);
                    i0 = api.androidx.constraintlayout.core.motion.CustomAttribute.hsvToRgb(Float.intBitsToFloat(i0), Float.intBitsToFloat(i1), Float.intBitsToFloat(i2));
                    ((api.androidx.constraintlayout.core.motion.CustomAttribute) self).mColorValue = i0;
                    i1 = 0xffffff;
                    i0 = i0 & i1;
                    i1 = 3;
                    iA1 = Float.floatToRawIntBits(((float[]) arg1)[i1]);
                    i1 = 0x437f0000;
                    iA1 = Float.floatToRawIntBits(Float.intBitsToFloat(iA1) * Float.intBitsToFloat(i1));
                    iA1 = (int) Float.intBitsToFloat(iA1);
                    iA1 = api.androidx.constraintlayout.core.motion.CustomAttribute.clamp(iA1);
                    iA1 = iA1 << 24;
                    iA1 = iA1 | i0;
                    ((api.androidx.constraintlayout.core.motion.CustomAttribute) self).mColorValue = iA1;
                    block = 11; continue;
                case 5:
                    arg1 = api.java.lang.RuntimeException.$allocate();
                    o0 = "Color does not have a single color to interpolate";
                    ((api.java.lang.RuntimeException) arg1).$init(o0);
                    throw (Throwable) arg1;
                case 6:
                    iA1 = Float.floatToRawIntBits(((float[]) arg1)[i2]);
                    l3 = Double.doubleToRawLongBits((double) Float.intBitsToFloat(iA1));
                    l5 = 4602678819172646912L;
                    iA1 = bridge.Runtime.cmpl(Double.longBitsToDouble(l3), Double.longBitsToDouble(l5));
                    if (iA1 <= 0) { block = 8; continue; }
                case 7:
                    block = 9; continue;
                case 8:
                    i1 = i2;
                case 9:
                    ((api.androidx.constraintlayout.core.motion.CustomAttribute) self).mBooleanValue = i1;
                    block = 11; continue;
                case 10:
                    iA1 = Float.floatToRawIntBits(((float[]) arg1)[i2]);
                    iA1 = (int) Float.intBitsToFloat(iA1);
                    ((api.androidx.constraintlayout.core.motion.CustomAttribute) self).mIntegerValue = iA1;
                case 11:
                    return;
            }
        }
    }
}
