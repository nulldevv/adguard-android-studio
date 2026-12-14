package lowered.androidx.constraintlayout.core.motion.utils;

/** androidx.constraintlayout.core.motion.utils.TypedBundle */
public final class TypedBundle {
    public static final int INITIAL_BOOLEAN = 4;
    public static final int INITIAL_FLOAT = 10;
    public static final int INITIAL_INT = 10;
    public static final int INITIAL_STRING = 5;
    public int mCountBoolean;
    public int mCountFloat;
    public int mCountInt;
    public int mCountString;
    /** [I */
    public int[] mTypeBoolean;
    /** [I */
    public int[] mTypeFloat;
    /** [I */
    public int[] mTypeInt;
    /** [I */
    public int[] mTypeString;
    /** [Z */
    public boolean[] mValueBoolean;
    /** [F */
    public float[] mValueFloat;
    /** [I */
    public int[] mValueInt;
    /** [Ljava/lang/String; */
    public String[] mValueString;

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0;
        ((api.java.lang.Object) self).$init();
        i0 = 10;
        o1 = new int[i0];
        ((api.androidx.constraintlayout.core.motion.utils.TypedBundle) self).mTypeInt = o1;
        o1 = new int[i0];
        ((api.androidx.constraintlayout.core.motion.utils.TypedBundle) self).mValueInt = o1;
        i1 = 0;
        o1 = null;
        ((api.androidx.constraintlayout.core.motion.utils.TypedBundle) self).mCountInt = i1;
        o2 = new int[i0];
        ((api.androidx.constraintlayout.core.motion.utils.TypedBundle) self).mTypeFloat = o2;
        o0 = new float[i0];
        ((api.androidx.constraintlayout.core.motion.utils.TypedBundle) self).mValueFloat = o0;
        ((api.androidx.constraintlayout.core.motion.utils.TypedBundle) self).mCountFloat = i1;
        i0 = 5;
        o2 = new int[i0];
        ((api.androidx.constraintlayout.core.motion.utils.TypedBundle) self).mTypeString = o2;
        o0 = new api.java.lang.String[i0];
        ((api.androidx.constraintlayout.core.motion.utils.TypedBundle) self).mValueString = o0;
        ((api.androidx.constraintlayout.core.motion.utils.TypedBundle) self).mCountString = i1;
        i0 = 4;
        o2 = new int[i0];
        ((api.androidx.constraintlayout.core.motion.utils.TypedBundle) self).mTypeBoolean = o2;
        o0 = new boolean[i0];
        ((api.androidx.constraintlayout.core.motion.utils.TypedBundle) self).mValueBoolean = o0;
        ((api.androidx.constraintlayout.core.motion.utils.TypedBundle) self).mCountBoolean = i1;
        return;
    }

    /** add(IF)V */
    public static void add(Object self, int arg1, float arg2) throws Throwable {
        int bits2 = Float.floatToRawIntBits(arg2);
        Object o0 = null, o1 = null, oA1 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.androidx.constraintlayout.core.motion.utils.TypedBundle) self).mCountFloat;
                    o1 = ((api.androidx.constraintlayout.core.motion.utils.TypedBundle) self).mTypeFloat;
                    i2 = java.lang.reflect.Array.getLength(o1);
                    if (i0 < i2) { block = 2; continue; }
                case 1:
                    i0 = java.lang.reflect.Array.getLength(o1);
                    i0 = i0 * 2;
                    o0 = api.java.util.Arrays.copyOf$4(o1, i0);
                    ((api.androidx.constraintlayout.core.motion.utils.TypedBundle) self).mTypeFloat = o0;
                    o0 = ((api.androidx.constraintlayout.core.motion.utils.TypedBundle) self).mValueFloat;
                    i1 = java.lang.reflect.Array.getLength(o0);
                    i1 = i1 * 2;
                    o0 = api.java.util.Arrays.copyOf$3(o0, i1);
                    ((api.androidx.constraintlayout.core.motion.utils.TypedBundle) self).mValueFloat = o0;
                case 2:
                    o0 = ((api.androidx.constraintlayout.core.motion.utils.TypedBundle) self).mTypeFloat;
                    i1 = ((api.androidx.constraintlayout.core.motion.utils.TypedBundle) self).mCountFloat;
                    ((int[]) o0)[i1] = arg1;
                    oA1 = ((api.androidx.constraintlayout.core.motion.utils.TypedBundle) self).mValueFloat;
                    i0 = i1 + 1;
                    ((api.androidx.constraintlayout.core.motion.utils.TypedBundle) self).mCountFloat = i0;
                    ((float[]) oA1)[i1] = Float.intBitsToFloat(bits2);
                    return;
            }
        }
    }

    /** add(II)V */
    public static void add$2(Object self, int arg1, int arg2) throws Throwable {
        Object o0 = null, o1 = null, oA1 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.androidx.constraintlayout.core.motion.utils.TypedBundle) self).mCountInt;
                    o1 = ((api.androidx.constraintlayout.core.motion.utils.TypedBundle) self).mTypeInt;
                    i2 = java.lang.reflect.Array.getLength(o1);
                    if (i0 < i2) { block = 2; continue; }
                case 1:
                    i0 = java.lang.reflect.Array.getLength(o1);
                    i0 = i0 * 2;
                    o0 = api.java.util.Arrays.copyOf$4(o1, i0);
                    ((api.androidx.constraintlayout.core.motion.utils.TypedBundle) self).mTypeInt = o0;
                    o0 = ((api.androidx.constraintlayout.core.motion.utils.TypedBundle) self).mValueInt;
                    i1 = java.lang.reflect.Array.getLength(o0);
                    i1 = i1 * 2;
                    o0 = api.java.util.Arrays.copyOf$4(o0, i1);
                    ((api.androidx.constraintlayout.core.motion.utils.TypedBundle) self).mValueInt = o0;
                case 2:
                    o0 = ((api.androidx.constraintlayout.core.motion.utils.TypedBundle) self).mTypeInt;
                    i1 = ((api.androidx.constraintlayout.core.motion.utils.TypedBundle) self).mCountInt;
                    ((int[]) o0)[i1] = arg1;
                    oA1 = ((api.androidx.constraintlayout.core.motion.utils.TypedBundle) self).mValueInt;
                    i0 = i1 + 1;
                    ((api.androidx.constraintlayout.core.motion.utils.TypedBundle) self).mCountInt = i0;
                    ((int[]) oA1)[i1] = arg2;
                    return;
            }
        }
    }

    /** add(ILjava/lang/String;)V */
    public static void add$3(Object self, int arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, oA1 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.androidx.constraintlayout.core.motion.utils.TypedBundle) self).mCountString;
                    o1 = ((api.androidx.constraintlayout.core.motion.utils.TypedBundle) self).mTypeString;
                    i2 = java.lang.reflect.Array.getLength(o1);
                    if (i0 < i2) { block = 2; continue; }
                case 1:
                    i0 = java.lang.reflect.Array.getLength(o1);
                    i0 = i0 * 2;
                    o0 = api.java.util.Arrays.copyOf$4(o1, i0);
                    ((api.androidx.constraintlayout.core.motion.utils.TypedBundle) self).mTypeString = o0;
                    o0 = ((api.androidx.constraintlayout.core.motion.utils.TypedBundle) self).mValueString;
                    i1 = java.lang.reflect.Array.getLength(o0);
                    i1 = i1 * 2;
                    o0 = api.java.util.Arrays.copyOf$2(o0, i1);
                    o0 = bridge.Runtime.cast(o0, api.java.lang.String[].class);
                    ((api.androidx.constraintlayout.core.motion.utils.TypedBundle) self).mValueString = o0;
                case 2:
                    o0 = ((api.androidx.constraintlayout.core.motion.utils.TypedBundle) self).mTypeString;
                    i1 = ((api.androidx.constraintlayout.core.motion.utils.TypedBundle) self).mCountString;
                    ((int[]) o0)[i1] = arg1;
                    oA1 = ((api.androidx.constraintlayout.core.motion.utils.TypedBundle) self).mValueString;
                    i0 = i1 + 1;
                    ((api.androidx.constraintlayout.core.motion.utils.TypedBundle) self).mCountString = i0;
                    ((Object[]) oA1)[i1] = arg2;
                    return;
            }
        }
    }

    /** add(IZ)V */
    public static void add$4(Object self, int arg1, int arg2) throws Throwable {
        Object o0 = null, o1 = null, oA1 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.androidx.constraintlayout.core.motion.utils.TypedBundle) self).mCountBoolean;
                    o1 = ((api.androidx.constraintlayout.core.motion.utils.TypedBundle) self).mTypeBoolean;
                    i2 = java.lang.reflect.Array.getLength(o1);
                    if (i0 < i2) { block = 2; continue; }
                case 1:
                    i0 = java.lang.reflect.Array.getLength(o1);
                    i0 = i0 * 2;
                    o0 = api.java.util.Arrays.copyOf$4(o1, i0);
                    ((api.androidx.constraintlayout.core.motion.utils.TypedBundle) self).mTypeBoolean = o0;
                    o0 = ((api.androidx.constraintlayout.core.motion.utils.TypedBundle) self).mValueBoolean;
                    i1 = java.lang.reflect.Array.getLength(o0);
                    i1 = i1 * 2;
                    o0 = api.java.util.Arrays.copyOf$7(o0, i1);
                    ((api.androidx.constraintlayout.core.motion.utils.TypedBundle) self).mValueBoolean = o0;
                case 2:
                    o0 = ((api.androidx.constraintlayout.core.motion.utils.TypedBundle) self).mTypeBoolean;
                    i1 = ((api.androidx.constraintlayout.core.motion.utils.TypedBundle) self).mCountBoolean;
                    ((int[]) o0)[i1] = arg1;
                    oA1 = ((api.androidx.constraintlayout.core.motion.utils.TypedBundle) self).mValueBoolean;
                    i0 = i1 + 1;
                    ((api.androidx.constraintlayout.core.motion.utils.TypedBundle) self).mCountBoolean = i0;
                    ((byte[]) oA1)[i1] = (byte) arg2;
                    return;
            }
        }
    }

    /** addIfNotNull(ILjava/lang/String;)V */
    public static void addIfNotNull(Object self, int arg1, Object arg2) throws Throwable {
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg2 == null) { block = 2; continue; }
                case 1:
                    ((api.androidx.constraintlayout.core.motion.utils.TypedBundle) self).add(arg1, arg2);
                case 2:
                    return;
            }
        }
    }

    /** applyDelta(Landroidx/constraintlayout/core/motion/utils/TypedValues;)V */
    public static void applyDelta(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 0;
                    o0 = null;
                    i1 = i0;
                case 1:
                    i2 = ((api.androidx.constraintlayout.core.motion.utils.TypedBundle) self).mCountInt;
                    if (i1 >= i2) { block = 3; continue; }
                case 2:
                    o2 = ((api.androidx.constraintlayout.core.motion.utils.TypedBundle) self).mTypeInt;
                    i2 = ((int[]) o2)[i1];
                    o3 = ((api.androidx.constraintlayout.core.motion.utils.TypedBundle) self).mValueInt;
                    i3 = ((int[]) o3)[i1];
                    ((api.androidx.constraintlayout.core.motion.utils.TypedValues) arg1).setValue(i2, i3);
                    i1 = i1 + 1;
                    block = 1; continue;
                case 3:
                    i1 = i0;
                case 4:
                    i2 = ((api.androidx.constraintlayout.core.motion.utils.TypedBundle) self).mCountFloat;
                    if (i1 >= i2) { block = 6; continue; }
                case 5:
                    o2 = ((api.androidx.constraintlayout.core.motion.utils.TypedBundle) self).mTypeFloat;
                    i2 = ((int[]) o2)[i1];
                    o3 = ((api.androidx.constraintlayout.core.motion.utils.TypedBundle) self).mValueFloat;
                    i3 = Float.floatToRawIntBits(((float[]) o3)[i1]);
                    ((api.androidx.constraintlayout.core.motion.utils.TypedValues) arg1).setValue(i2, Float.intBitsToFloat(i3));
                    i1 = i1 + 1;
                    block = 4; continue;
                case 6:
                    i1 = i0;
                case 7:
                    i2 = ((api.androidx.constraintlayout.core.motion.utils.TypedBundle) self).mCountString;
                    if (i1 >= i2) { block = 9; continue; }
                case 8:
                    o2 = ((api.androidx.constraintlayout.core.motion.utils.TypedBundle) self).mTypeString;
                    i2 = ((int[]) o2)[i1];
                    o3 = ((api.androidx.constraintlayout.core.motion.utils.TypedBundle) self).mValueString;
                    o3 = ((Object[]) o3)[i1];
                    ((api.androidx.constraintlayout.core.motion.utils.TypedValues) arg1).setValue(i2, o3);
                    i1 = i1 + 1;
                    block = 7; continue;
                case 9:
                    i1 = ((api.androidx.constraintlayout.core.motion.utils.TypedBundle) self).mCountBoolean;
                    if (i0 >= i1) { block = 11; continue; }
                case 10:
                    o1 = ((api.androidx.constraintlayout.core.motion.utils.TypedBundle) self).mTypeBoolean;
                    i1 = ((int[]) o1)[i0];
                    o2 = ((api.androidx.constraintlayout.core.motion.utils.TypedBundle) self).mValueBoolean;
                    i2 = ((byte[]) o2)[i0];
                    ((api.androidx.constraintlayout.core.motion.utils.TypedValues) arg1).setValue$2(i1, i2);
                    i0 = i0 + 1;
                    block = 9; continue;
                case 11:
                    return;
            }
        }
    }

    /** clear()V */
    public static void clear(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        ((api.androidx.constraintlayout.core.motion.utils.TypedBundle) self).mCountBoolean = i0;
        ((api.androidx.constraintlayout.core.motion.utils.TypedBundle) self).mCountString = i0;
        ((api.androidx.constraintlayout.core.motion.utils.TypedBundle) self).mCountFloat = i0;
        ((api.androidx.constraintlayout.core.motion.utils.TypedBundle) self).mCountInt = i0;
        return;
    }

    /** getInteger(I)I */
    public static int getInteger(Object self, int arg1) throws Throwable {
        Object o0 = null, o1 = null, oA1 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 0;
                    o0 = null;
                case 1:
                    i1 = ((api.androidx.constraintlayout.core.motion.utils.TypedBundle) self).mCountInt;
                    if (i0 >= i1) { block = 5; continue; }
                case 2:
                    o1 = ((api.androidx.constraintlayout.core.motion.utils.TypedBundle) self).mTypeInt;
                    i1 = ((int[]) o1)[i0];
                    if (i1 != arg1) { block = 4; continue; }
                case 3:
                    oA1 = ((api.androidx.constraintlayout.core.motion.utils.TypedBundle) self).mValueInt;
                    arg1 = ((int[]) oA1)[i0];
                    return arg1;
                case 4:
                    i0 = i0 + 1;
                    block = 1; continue;
                case 5:
                    arg1 = -1;
                    return arg1;
            }
        }
    }
}
