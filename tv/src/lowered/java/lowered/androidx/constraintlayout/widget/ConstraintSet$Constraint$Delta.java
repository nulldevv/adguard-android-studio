package lowered.androidx.constraintlayout.widget;

/** androidx.constraintlayout.widget.ConstraintSet$Constraint$Delta */
public final class ConstraintSet$Constraint$Delta {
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
        ((api.androidx.constraintlayout.widget.ConstraintSet$Constraint$Delta) self).mTypeInt = o1;
        o1 = new int[i0];
        ((api.androidx.constraintlayout.widget.ConstraintSet$Constraint$Delta) self).mValueInt = o1;
        i1 = 0;
        o1 = null;
        ((api.androidx.constraintlayout.widget.ConstraintSet$Constraint$Delta) self).mCountInt = i1;
        o2 = new int[i0];
        ((api.androidx.constraintlayout.widget.ConstraintSet$Constraint$Delta) self).mTypeFloat = o2;
        o0 = new float[i0];
        ((api.androidx.constraintlayout.widget.ConstraintSet$Constraint$Delta) self).mValueFloat = o0;
        ((api.androidx.constraintlayout.widget.ConstraintSet$Constraint$Delta) self).mCountFloat = i1;
        i0 = 5;
        o2 = new int[i0];
        ((api.androidx.constraintlayout.widget.ConstraintSet$Constraint$Delta) self).mTypeString = o2;
        o0 = new api.java.lang.String[i0];
        ((api.androidx.constraintlayout.widget.ConstraintSet$Constraint$Delta) self).mValueString = o0;
        ((api.androidx.constraintlayout.widget.ConstraintSet$Constraint$Delta) self).mCountString = i1;
        i0 = 4;
        o2 = new int[i0];
        ((api.androidx.constraintlayout.widget.ConstraintSet$Constraint$Delta) self).mTypeBoolean = o2;
        o0 = new boolean[i0];
        ((api.androidx.constraintlayout.widget.ConstraintSet$Constraint$Delta) self).mValueBoolean = o0;
        ((api.androidx.constraintlayout.widget.ConstraintSet$Constraint$Delta) self).mCountBoolean = i1;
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
                    i0 = ((api.androidx.constraintlayout.widget.ConstraintSet$Constraint$Delta) self).mCountFloat;
                    o1 = ((api.androidx.constraintlayout.widget.ConstraintSet$Constraint$Delta) self).mTypeFloat;
                    i2 = java.lang.reflect.Array.getLength(o1);
                    if (i0 < i2) { block = 2; continue; }
                case 1:
                    i0 = java.lang.reflect.Array.getLength(o1);
                    i0 = i0 * 2;
                    o0 = api.java.util.Arrays.copyOf$4(o1, i0);
                    ((api.androidx.constraintlayout.widget.ConstraintSet$Constraint$Delta) self).mTypeFloat = o0;
                    o0 = ((api.androidx.constraintlayout.widget.ConstraintSet$Constraint$Delta) self).mValueFloat;
                    i1 = java.lang.reflect.Array.getLength(o0);
                    i1 = i1 * 2;
                    o0 = api.java.util.Arrays.copyOf$3(o0, i1);
                    ((api.androidx.constraintlayout.widget.ConstraintSet$Constraint$Delta) self).mValueFloat = o0;
                case 2:
                    o0 = ((api.androidx.constraintlayout.widget.ConstraintSet$Constraint$Delta) self).mTypeFloat;
                    i1 = ((api.androidx.constraintlayout.widget.ConstraintSet$Constraint$Delta) self).mCountFloat;
                    ((int[]) o0)[i1] = arg1;
                    oA1 = ((api.androidx.constraintlayout.widget.ConstraintSet$Constraint$Delta) self).mValueFloat;
                    i0 = i1 + 1;
                    ((api.androidx.constraintlayout.widget.ConstraintSet$Constraint$Delta) self).mCountFloat = i0;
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
                    i0 = ((api.androidx.constraintlayout.widget.ConstraintSet$Constraint$Delta) self).mCountInt;
                    o1 = ((api.androidx.constraintlayout.widget.ConstraintSet$Constraint$Delta) self).mTypeInt;
                    i2 = java.lang.reflect.Array.getLength(o1);
                    if (i0 < i2) { block = 2; continue; }
                case 1:
                    i0 = java.lang.reflect.Array.getLength(o1);
                    i0 = i0 * 2;
                    o0 = api.java.util.Arrays.copyOf$4(o1, i0);
                    ((api.androidx.constraintlayout.widget.ConstraintSet$Constraint$Delta) self).mTypeInt = o0;
                    o0 = ((api.androidx.constraintlayout.widget.ConstraintSet$Constraint$Delta) self).mValueInt;
                    i1 = java.lang.reflect.Array.getLength(o0);
                    i1 = i1 * 2;
                    o0 = api.java.util.Arrays.copyOf$4(o0, i1);
                    ((api.androidx.constraintlayout.widget.ConstraintSet$Constraint$Delta) self).mValueInt = o0;
                case 2:
                    o0 = ((api.androidx.constraintlayout.widget.ConstraintSet$Constraint$Delta) self).mTypeInt;
                    i1 = ((api.androidx.constraintlayout.widget.ConstraintSet$Constraint$Delta) self).mCountInt;
                    ((int[]) o0)[i1] = arg1;
                    oA1 = ((api.androidx.constraintlayout.widget.ConstraintSet$Constraint$Delta) self).mValueInt;
                    i0 = i1 + 1;
                    ((api.androidx.constraintlayout.widget.ConstraintSet$Constraint$Delta) self).mCountInt = i0;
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
                    i0 = ((api.androidx.constraintlayout.widget.ConstraintSet$Constraint$Delta) self).mCountString;
                    o1 = ((api.androidx.constraintlayout.widget.ConstraintSet$Constraint$Delta) self).mTypeString;
                    i2 = java.lang.reflect.Array.getLength(o1);
                    if (i0 < i2) { block = 2; continue; }
                case 1:
                    i0 = java.lang.reflect.Array.getLength(o1);
                    i0 = i0 * 2;
                    o0 = api.java.util.Arrays.copyOf$4(o1, i0);
                    ((api.androidx.constraintlayout.widget.ConstraintSet$Constraint$Delta) self).mTypeString = o0;
                    o0 = ((api.androidx.constraintlayout.widget.ConstraintSet$Constraint$Delta) self).mValueString;
                    i1 = java.lang.reflect.Array.getLength(o0);
                    i1 = i1 * 2;
                    o0 = api.java.util.Arrays.copyOf$2(o0, i1);
                    o0 = bridge.Runtime.cast(o0, api.java.lang.String[].class);
                    ((api.androidx.constraintlayout.widget.ConstraintSet$Constraint$Delta) self).mValueString = o0;
                case 2:
                    o0 = ((api.androidx.constraintlayout.widget.ConstraintSet$Constraint$Delta) self).mTypeString;
                    i1 = ((api.androidx.constraintlayout.widget.ConstraintSet$Constraint$Delta) self).mCountString;
                    ((int[]) o0)[i1] = arg1;
                    oA1 = ((api.androidx.constraintlayout.widget.ConstraintSet$Constraint$Delta) self).mValueString;
                    i0 = i1 + 1;
                    ((api.androidx.constraintlayout.widget.ConstraintSet$Constraint$Delta) self).mCountString = i0;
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
                    i0 = ((api.androidx.constraintlayout.widget.ConstraintSet$Constraint$Delta) self).mCountBoolean;
                    o1 = ((api.androidx.constraintlayout.widget.ConstraintSet$Constraint$Delta) self).mTypeBoolean;
                    i2 = java.lang.reflect.Array.getLength(o1);
                    if (i0 < i2) { block = 2; continue; }
                case 1:
                    i0 = java.lang.reflect.Array.getLength(o1);
                    i0 = i0 * 2;
                    o0 = api.java.util.Arrays.copyOf$4(o1, i0);
                    ((api.androidx.constraintlayout.widget.ConstraintSet$Constraint$Delta) self).mTypeBoolean = o0;
                    o0 = ((api.androidx.constraintlayout.widget.ConstraintSet$Constraint$Delta) self).mValueBoolean;
                    i1 = java.lang.reflect.Array.getLength(o0);
                    i1 = i1 * 2;
                    o0 = api.java.util.Arrays.copyOf$7(o0, i1);
                    ((api.androidx.constraintlayout.widget.ConstraintSet$Constraint$Delta) self).mValueBoolean = o0;
                case 2:
                    o0 = ((api.androidx.constraintlayout.widget.ConstraintSet$Constraint$Delta) self).mTypeBoolean;
                    i1 = ((api.androidx.constraintlayout.widget.ConstraintSet$Constraint$Delta) self).mCountBoolean;
                    ((int[]) o0)[i1] = arg1;
                    oA1 = ((api.androidx.constraintlayout.widget.ConstraintSet$Constraint$Delta) self).mValueBoolean;
                    i0 = i1 + 1;
                    ((api.androidx.constraintlayout.widget.ConstraintSet$Constraint$Delta) self).mCountBoolean = i0;
                    ((byte[]) oA1)[i1] = (byte) arg2;
                    return;
            }
        }
    }

    /** applyDelta(Landroidx/constraintlayout/widget/ConstraintSet$Constraint;)V */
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
                    i2 = ((api.androidx.constraintlayout.widget.ConstraintSet$Constraint$Delta) self).mCountInt;
                    if (i1 >= i2) { block = 3; continue; }
                case 2:
                    o2 = ((api.androidx.constraintlayout.widget.ConstraintSet$Constraint$Delta) self).mTypeInt;
                    i2 = ((int[]) o2)[i1];
                    o3 = ((api.androidx.constraintlayout.widget.ConstraintSet$Constraint$Delta) self).mValueInt;
                    i3 = ((int[]) o3)[i1];
                    api.androidx.constraintlayout.widget.ConstraintSet.access$300(arg1, i2, i3);
                    i1 = i1 + 1;
                    block = 1; continue;
                case 3:
                    i1 = i0;
                case 4:
                    i2 = ((api.androidx.constraintlayout.widget.ConstraintSet$Constraint$Delta) self).mCountFloat;
                    if (i1 >= i2) { block = 6; continue; }
                case 5:
                    o2 = ((api.androidx.constraintlayout.widget.ConstraintSet$Constraint$Delta) self).mTypeFloat;
                    i2 = ((int[]) o2)[i1];
                    o3 = ((api.androidx.constraintlayout.widget.ConstraintSet$Constraint$Delta) self).mValueFloat;
                    i3 = Float.floatToRawIntBits(((float[]) o3)[i1]);
                    api.androidx.constraintlayout.widget.ConstraintSet.access$400(arg1, i2, Float.intBitsToFloat(i3));
                    i1 = i1 + 1;
                    block = 4; continue;
                case 6:
                    i1 = i0;
                case 7:
                    i2 = ((api.androidx.constraintlayout.widget.ConstraintSet$Constraint$Delta) self).mCountString;
                    if (i1 >= i2) { block = 9; continue; }
                case 8:
                    o2 = ((api.androidx.constraintlayout.widget.ConstraintSet$Constraint$Delta) self).mTypeString;
                    i2 = ((int[]) o2)[i1];
                    o3 = ((api.androidx.constraintlayout.widget.ConstraintSet$Constraint$Delta) self).mValueString;
                    o3 = ((Object[]) o3)[i1];
                    api.androidx.constraintlayout.widget.ConstraintSet.access$500(arg1, i2, o3);
                    i1 = i1 + 1;
                    block = 7; continue;
                case 9:
                    i1 = ((api.androidx.constraintlayout.widget.ConstraintSet$Constraint$Delta) self).mCountBoolean;
                    if (i0 >= i1) { block = 11; continue; }
                case 10:
                    o1 = ((api.androidx.constraintlayout.widget.ConstraintSet$Constraint$Delta) self).mTypeBoolean;
                    i1 = ((int[]) o1)[i0];
                    o2 = ((api.androidx.constraintlayout.widget.ConstraintSet$Constraint$Delta) self).mValueBoolean;
                    i2 = ((byte[]) o2)[i0];
                    api.androidx.constraintlayout.widget.ConstraintSet.access$600(arg1, i1, i2);
                    i0 = i0 + 1;
                    block = 9; continue;
                case 11:
                    return;
            }
        }
    }

    /** printDelta(Ljava/lang/String;)V */
    public static void printDelta(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "int";
                    api.android.util.Log.v(arg1, o0);
                    i0 = 0;
                    o0 = null;
                    i1 = i0;
                case 1:
                    i2 = ((api.androidx.constraintlayout.widget.ConstraintSet$Constraint$Delta) self).mCountInt;
                    o3 = " = ";
                    if (i1 >= i2) { block = 3; continue; }
                case 2:
                    o2 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o2).$init();
                    o4 = ((api.androidx.constraintlayout.widget.ConstraintSet$Constraint$Delta) self).mTypeInt;
                    i4 = ((int[]) o4)[i1];
                    ((api.java.lang.StringBuilder) o2).append(i4);
                    ((api.java.lang.StringBuilder) o2).append(o3);
                    o3 = ((api.androidx.constraintlayout.widget.ConstraintSet$Constraint$Delta) self).mValueInt;
                    i3 = ((int[]) o3)[i1];
                    ((api.java.lang.StringBuilder) o2).append(i3);
                    o2 = ((api.java.lang.StringBuilder) o2).$toString();
                    api.android.util.Log.v(arg1, o2);
                    i1 = i1 + 1;
                    block = 1; continue;
                case 3:
                    o1 = "float";
                    api.android.util.Log.v(arg1, o1);
                    i1 = i0;
                case 4:
                    i2 = ((api.androidx.constraintlayout.widget.ConstraintSet$Constraint$Delta) self).mCountFloat;
                    if (i1 >= i2) { block = 6; continue; }
                case 5:
                    o2 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o2).$init();
                    o4 = ((api.androidx.constraintlayout.widget.ConstraintSet$Constraint$Delta) self).mTypeFloat;
                    i4 = ((int[]) o4)[i1];
                    ((api.java.lang.StringBuilder) o2).append(i4);
                    ((api.java.lang.StringBuilder) o2).append(o3);
                    o4 = ((api.androidx.constraintlayout.widget.ConstraintSet$Constraint$Delta) self).mValueFloat;
                    i4 = Float.floatToRawIntBits(((float[]) o4)[i1]);
                    ((api.java.lang.StringBuilder) o2).append(Float.intBitsToFloat(i4));
                    o2 = ((api.java.lang.StringBuilder) o2).$toString();
                    api.android.util.Log.v(arg1, o2);
                    i1 = i1 + 1;
                    block = 4; continue;
                case 6:
                    o1 = "strings";
                    api.android.util.Log.v(arg1, o1);
                    i1 = i0;
                case 7:
                    i2 = ((api.androidx.constraintlayout.widget.ConstraintSet$Constraint$Delta) self).mCountString;
                    if (i1 >= i2) { block = 9; continue; }
                case 8:
                    o2 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o2).$init();
                    o4 = ((api.androidx.constraintlayout.widget.ConstraintSet$Constraint$Delta) self).mTypeString;
                    i4 = ((int[]) o4)[i1];
                    ((api.java.lang.StringBuilder) o2).append(i4);
                    ((api.java.lang.StringBuilder) o2).append(o3);
                    o4 = ((api.androidx.constraintlayout.widget.ConstraintSet$Constraint$Delta) self).mValueString;
                    o4 = ((Object[]) o4)[i1];
                    ((api.java.lang.StringBuilder) o2).append(o4);
                    o2 = ((api.java.lang.StringBuilder) o2).$toString();
                    api.android.util.Log.v(arg1, o2);
                    i1 = i1 + 1;
                    block = 7; continue;
                case 9:
                    o1 = "boolean";
                    api.android.util.Log.v(arg1, o1);
                case 10:
                    i1 = ((api.androidx.constraintlayout.widget.ConstraintSet$Constraint$Delta) self).mCountBoolean;
                    if (i0 >= i1) { block = 12; continue; }
                case 11:
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    o2 = ((api.androidx.constraintlayout.widget.ConstraintSet$Constraint$Delta) self).mTypeBoolean;
                    i2 = ((int[]) o2)[i0];
                    ((api.java.lang.StringBuilder) o1).append(i2);
                    ((api.java.lang.StringBuilder) o1).append(o3);
                    o2 = ((api.androidx.constraintlayout.widget.ConstraintSet$Constraint$Delta) self).mValueBoolean;
                    i2 = ((byte[]) o2)[i0];
                    ((api.java.lang.StringBuilder) o1).append$3(i2);
                    o1 = ((api.java.lang.StringBuilder) o1).$toString();
                    api.android.util.Log.v(arg1, o1);
                    i0 = i0 + 1;
                    block = 10; continue;
                case 12:
                    return;
            }
        }
    }
}
