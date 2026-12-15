package lowered.androidx.constraintlayout.core;

/** SolverVariableValues.java (androidx.constraintlayout.core.SolverVariableValues) */
public final class SolverVariableValues {
    public static final boolean DEBUG = false;
    public static final boolean HASH = true;
    public static float epsilon;
    public int HASH_SIZE;
    public int NONE;
    public int SIZE;
    public int head;
    /** [I */
    public int[] keys;
    /** Landroidx/constraintlayout/core/Cache; */
    public Object mCache;
    public int mCount;
    /** Landroidx/constraintlayout/core/ArrayRow; */
    public Object mRow;
    /** [I */
    public int[] next;
    /** [I */
    public int[] nextKeys;
    /** [I */
    public int[] previous;
    /** [F */
    public float[] values;
    /** [I */
    public int[] variables;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        return;
    }

    /** <init>(Landroidx/constraintlayout/core/ArrayRow;Landroidx/constraintlayout/core/Cache;)V */
    public static void initialize(Object self, Object arg1, Object arg2) throws Throwable {
        Object o1 = null, o2 = null;
        int i0 = 0, i1 = 0;
        ((api.java.lang.Object) self).$init();
        i0 = -1;
        ((api.androidx.constraintlayout.core.SolverVariableValues) self).NONE = i0;
        i1 = 16;
        ((api.androidx.constraintlayout.core.SolverVariableValues) self).SIZE = i1;
        ((api.androidx.constraintlayout.core.SolverVariableValues) self).HASH_SIZE = i1;
        o2 = new int[i1];
        ((api.androidx.constraintlayout.core.SolverVariableValues) self).keys = o2;
        o2 = new int[i1];
        ((api.androidx.constraintlayout.core.SolverVariableValues) self).nextKeys = o2;
        o2 = new int[i1];
        ((api.androidx.constraintlayout.core.SolverVariableValues) self).variables = o2;
        o2 = new float[i1];
        ((api.androidx.constraintlayout.core.SolverVariableValues) self).values = o2;
        o2 = new int[i1];
        ((api.androidx.constraintlayout.core.SolverVariableValues) self).previous = o2;
        o1 = new int[i1];
        ((api.androidx.constraintlayout.core.SolverVariableValues) self).next = o1;
        i1 = 0;
        o1 = null;
        ((api.androidx.constraintlayout.core.SolverVariableValues) self).mCount = i1;
        ((api.androidx.constraintlayout.core.SolverVariableValues) self).head = i0;
        ((api.androidx.constraintlayout.core.SolverVariableValues) self).mRow = arg1;
        ((api.androidx.constraintlayout.core.SolverVariableValues) self).mCache = arg2;
        ((api.androidx.constraintlayout.core.SolverVariableValues) self).clear();
        return;
    }

    /** addToHashMap(Landroidx/constraintlayout/core/SolverVariable;I)V */
    public static void addToHashMap(Object self, Object arg1, int arg2) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0, i2 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    iA1 = ((api.androidx.constraintlayout.core.SolverVariable) arg1).id;
                    i0 = ((api.androidx.constraintlayout.core.SolverVariableValues) self).HASH_SIZE;
                    iA1 = iA1 % i0;
                    o0 = ((api.androidx.constraintlayout.core.SolverVariableValues) self).keys;
                    i1 = ((int[]) o0)[iA1];
                    i2 = -1;
                    if (i1 != i2) { block = 2; continue; }
                case 1:
                    ((int[]) o0)[iA1] = arg2;
                    block = 5; continue;
                case 2:
                    arg1 = ((api.androidx.constraintlayout.core.SolverVariableValues) self).nextKeys;
                    i0 = ((int[]) arg1)[i1];
                    if (i0 == i2) { block = 4; continue; }
                case 3:
                    i1 = i0;
                    block = 2; continue;
                case 4:
                    ((int[]) arg1)[i1] = arg2;
                case 5:
                    arg1 = ((api.androidx.constraintlayout.core.SolverVariableValues) self).nextKeys;
                    ((int[]) arg1)[arg2] = i2;
                    return;
            }
        }
    }

    /** addVariable(ILandroidx/constraintlayout/core/SolverVariable;F)V */
    public static void addVariable(Object self, int arg1, Object arg2, float arg3) throws Throwable {
        int bits3 = Float.floatToRawIntBits(arg3);
        Object o0 = null, oA1 = null, oA3 = null;
        int i0 = 0, i1 = 0;
        o0 = ((api.androidx.constraintlayout.core.SolverVariableValues) self).variables;
        i1 = ((api.androidx.constraintlayout.core.SolverVariable) arg2).id;
        ((int[]) o0)[arg1] = i1;
        o0 = ((api.androidx.constraintlayout.core.SolverVariableValues) self).values;
        ((float[]) o0)[arg1] = Float.intBitsToFloat(bits3);
        oA3 = ((api.androidx.constraintlayout.core.SolverVariableValues) self).previous;
        i0 = -1;
        ((int[]) oA3)[arg1] = i0;
        oA3 = ((api.androidx.constraintlayout.core.SolverVariableValues) self).next;
        ((int[]) oA3)[arg1] = i0;
        oA1 = ((api.androidx.constraintlayout.core.SolverVariableValues) self).mRow;
        ((api.androidx.constraintlayout.core.SolverVariable) arg2).addToRow(oA1);
        arg1 = ((api.androidx.constraintlayout.core.SolverVariable) arg2).usageInRowCount;
        arg1 = arg1 + 1;
        ((api.androidx.constraintlayout.core.SolverVariable) arg2).usageInRowCount = arg1;
        arg1 = ((api.androidx.constraintlayout.core.SolverVariableValues) self).mCount;
        arg1 = arg1 + 1;
        ((api.androidx.constraintlayout.core.SolverVariableValues) self).mCount = arg1;
        return;
    }

    /** displayHash()V */
    public static void displayHash(Object self) throws Throwable {
        Object o0 = null, o2 = null, o3 = null, o4 = null, o6 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 0;
                    o0 = null;
                    i1 = i0;
                case 1:
                    i2 = ((api.androidx.constraintlayout.core.SolverVariableValues) self).HASH_SIZE;
                    if (i1 >= i2) { block = 10; continue; }
                case 2:
                    o2 = ((api.androidx.constraintlayout.core.SolverVariableValues) self).keys;
                    i2 = ((int[]) o2)[i1];
                    i3 = -1;
                    if (i2 == i3) { block = 9; continue; }
                case 3:
                    o2 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o2).$init();
                    i4 = ((api.java.lang.Object) self).$hashCode();
                    ((api.java.lang.StringBuilder) o2).append(i4);
                    o4 = " hash [";
                    ((api.java.lang.StringBuilder) o2).append(o4);
                    ((api.java.lang.StringBuilder) o2).append(i1);
                    o4 = "] => ";
                    ((api.java.lang.StringBuilder) o2).append(o4);
                    o2 = ((api.java.lang.StringBuilder) o2).$toString();
                    o4 = ((api.androidx.constraintlayout.core.SolverVariableValues) self).keys;
                    i4 = ((int[]) o4)[i1];
                    i5 = i0;
                case 4:
                    if (i5 != 0) { block = 8; continue; }
                case 5:
                    o6 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o6).$init();
                    ((api.java.lang.StringBuilder) o6).append(o2);
                    o2 = " ";
                    ((api.java.lang.StringBuilder) o6).append(o2);
                    o2 = ((api.androidx.constraintlayout.core.SolverVariableValues) self).variables;
                    i2 = ((int[]) o2)[i4];
                    ((api.java.lang.StringBuilder) o6).append(i2);
                    o2 = ((api.java.lang.StringBuilder) o6).$toString();
                    o6 = ((api.androidx.constraintlayout.core.SolverVariableValues) self).nextKeys;
                    i6 = ((int[]) o6)[i4];
                    if (i6 == i3) { block = 7; continue; }
                case 6:
                    i4 = i6;
                    block = 4; continue;
                case 7:
                    i5 = 1;
                    block = 4; continue;
                case 8:
                    o3 = api.java.lang.System.out;
                    ((api.java.io.PrintStream) o3).println(o2);
                case 9:
                    i1 = i1 + 1;
                    block = 1; continue;
                case 10:
                    return;
            }
        }
    }

    /** findEmptySlot()I */
    public static int findEmptySlot(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 0;
                    o0 = null;
                case 1:
                    i1 = ((api.androidx.constraintlayout.core.SolverVariableValues) self).SIZE;
                    i2 = -1;
                    if (i0 >= i1) { block = 5; continue; }
                case 2:
                    o1 = ((api.androidx.constraintlayout.core.SolverVariableValues) self).variables;
                    i1 = ((int[]) o1)[i0];
                    if (i1 != i2) { block = 4; continue; }
                case 3:
                    return i0;
                case 4:
                    i0 = i0 + 1;
                    block = 1; continue;
                case 5:
                    return i2;
            }
        }
    }

    /** increaseSize()V */
    public static void increaseSize(Object self) throws Throwable {
        Object o1 = null, o2 = null;
        int i0 = 0, i1 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.androidx.constraintlayout.core.SolverVariableValues) self).SIZE;
                    i0 = i0 * 2;
                    o1 = ((api.androidx.constraintlayout.core.SolverVariableValues) self).variables;
                    o1 = api.java.util.Arrays.copyOf$4(o1, i0);
                    ((api.androidx.constraintlayout.core.SolverVariableValues) self).variables = o1;
                    o1 = ((api.androidx.constraintlayout.core.SolverVariableValues) self).values;
                    o1 = api.java.util.Arrays.copyOf$3(o1, i0);
                    ((api.androidx.constraintlayout.core.SolverVariableValues) self).values = o1;
                    o1 = ((api.androidx.constraintlayout.core.SolverVariableValues) self).previous;
                    o1 = api.java.util.Arrays.copyOf$4(o1, i0);
                    ((api.androidx.constraintlayout.core.SolverVariableValues) self).previous = o1;
                    o1 = ((api.androidx.constraintlayout.core.SolverVariableValues) self).next;
                    o1 = api.java.util.Arrays.copyOf$4(o1, i0);
                    ((api.androidx.constraintlayout.core.SolverVariableValues) self).next = o1;
                    o1 = ((api.androidx.constraintlayout.core.SolverVariableValues) self).nextKeys;
                    o1 = api.java.util.Arrays.copyOf$4(o1, i0);
                    ((api.androidx.constraintlayout.core.SolverVariableValues) self).nextKeys = o1;
                    i1 = ((api.androidx.constraintlayout.core.SolverVariableValues) self).SIZE;
                case 1:
                    if (i1 >= i0) { block = 3; continue; }
                case 2:
                    o2 = ((api.androidx.constraintlayout.core.SolverVariableValues) self).variables;
                    i3 = -1;
                    ((int[]) o2)[i1] = i3;
                    o2 = ((api.androidx.constraintlayout.core.SolverVariableValues) self).nextKeys;
                    ((int[]) o2)[i1] = i3;
                    i1 = i1 + 1;
                    block = 1; continue;
                case 3:
                    ((api.androidx.constraintlayout.core.SolverVariableValues) self).SIZE = i0;
                    return;
            }
        }
    }

    /** insertVariable(ILandroidx/constraintlayout/core/SolverVariable;F)V */
    public static void insertVariable(Object self, int arg1, Object arg2, float arg3) throws Throwable {
        int bits3 = Float.floatToRawIntBits(arg3);
        Object o1 = null, oA1 = null, oA3 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.androidx.constraintlayout.core.SolverVariableValues) self).findEmptySlot();
                    ((api.androidx.constraintlayout.core.SolverVariableValues) self).addVariable(i0, arg2, Float.intBitsToFloat(bits3));
                    bits3 = -1;
                    if (arg1 == bits3) { block = 2; continue; }
                case 1:
                    o1 = ((api.androidx.constraintlayout.core.SolverVariableValues) self).previous;
                    ((int[]) o1)[i0] = arg1;
                    o1 = ((api.androidx.constraintlayout.core.SolverVariableValues) self).next;
                    i2 = ((int[]) o1)[arg1];
                    ((int[]) o1)[i0] = i2;
                    ((int[]) o1)[arg1] = i0;
                    block = 5; continue;
                case 2:
                    oA1 = ((api.androidx.constraintlayout.core.SolverVariableValues) self).previous;
                    ((int[]) oA1)[i0] = bits3;
                    arg1 = ((api.androidx.constraintlayout.core.SolverVariableValues) self).mCount;
                    if (arg1 <= 0) { block = 4; continue; }
                case 3:
                    oA1 = ((api.androidx.constraintlayout.core.SolverVariableValues) self).next;
                    i1 = ((api.androidx.constraintlayout.core.SolverVariableValues) self).head;
                    ((int[]) oA1)[i0] = i1;
                    ((api.androidx.constraintlayout.core.SolverVariableValues) self).head = i0;
                    block = 5; continue;
                case 4:
                    oA1 = ((api.androidx.constraintlayout.core.SolverVariableValues) self).next;
                    ((int[]) oA1)[i0] = bits3;
                case 5:
                    oA1 = ((api.androidx.constraintlayout.core.SolverVariableValues) self).next;
                    arg1 = ((int[]) oA1)[i0];
                    if (arg1 == bits3) { block = 7; continue; }
                case 6:
                    oA3 = ((api.androidx.constraintlayout.core.SolverVariableValues) self).previous;
                    ((int[]) oA3)[arg1] = i0;
                case 7:
                    ((api.androidx.constraintlayout.core.SolverVariableValues) self).addToHashMap(arg2, i0);
                    return;
            }
        }
    }

    /** removeFromHashMap(Landroidx/constraintlayout/core/SolverVariable;)V */
    public static void removeFromHashMap(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o4 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    iA1 = ((api.androidx.constraintlayout.core.SolverVariable) arg1).id;
                    i0 = ((api.androidx.constraintlayout.core.SolverVariableValues) self).HASH_SIZE;
                    i0 = iA1 % i0;
                    o1 = ((api.androidx.constraintlayout.core.SolverVariableValues) self).keys;
                    i2 = ((int[]) o1)[i0];
                    i3 = -1;
                    if (i2 != i3) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    o4 = ((api.androidx.constraintlayout.core.SolverVariableValues) self).variables;
                    i4 = ((int[]) o4)[i2];
                    if (i4 != iA1) { block = 4; continue; }
                case 3:
                    arg1 = ((api.androidx.constraintlayout.core.SolverVariableValues) self).nextKeys;
                    i4 = ((int[]) arg1)[i2];
                    ((int[]) o1)[i0] = i4;
                    ((int[]) arg1)[i2] = i3;
                    block = 10; continue;
                case 4:
                    o0 = ((api.androidx.constraintlayout.core.SolverVariableValues) self).nextKeys;
                    i1 = ((int[]) o0)[i2];
                    if (i1 == i3) { block = 7; continue; }
                case 5:
                    o4 = ((api.androidx.constraintlayout.core.SolverVariableValues) self).variables;
                    i4 = ((int[]) o4)[i1];
                    if (i4 == iA1) { block = 7; continue; }
                case 6:
                    i2 = i1;
                    block = 4; continue;
                case 7:
                    if (i1 == i3) { block = 10; continue; }
                case 8:
                    o4 = ((api.androidx.constraintlayout.core.SolverVariableValues) self).variables;
                    i4 = ((int[]) o4)[i1];
                    if (i4 != iA1) { block = 10; continue; }
                case 9:
                    iA1 = ((int[]) o0)[i1];
                    ((int[]) o0)[i2] = iA1;
                    ((int[]) o0)[i1] = i3;
                case 10:
                    return;
            }
        }
    }

    /** add(Landroidx/constraintlayout/core/SolverVariable;FZ)V */
    public static void add(Object self, Object arg1, float arg2, int arg3) throws Throwable {
        int bits2 = Float.floatToRawIntBits(arg2);
        Object o1 = null, oA2 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = Float.floatToRawIntBits(api.androidx.constraintlayout.core.SolverVariableValues.epsilon);
                    i1 = Float.floatToRawIntBits(-Float.intBitsToFloat(i0));
                    i1 = bridge.Runtime.cmpl(Float.intBitsToFloat(bits2), Float.intBitsToFloat(i1));
                    if (i1 <= 0) { block = 3; continue; }
                case 1:
                    i0 = bridge.Runtime.cmpg(Float.intBitsToFloat(bits2), Float.intBitsToFloat(i0));
                    if (i0 >= 0) { block = 3; continue; }
                case 2:
                    return;
                case 3:
                    i0 = ((api.androidx.constraintlayout.core.SolverVariableValues) self).indexOf(arg1);
                    i1 = -1;
                    if (i0 != i1) { block = 5; continue; }
                case 4:
                    ((api.androidx.constraintlayout.core.SolverVariableValues) self).put(arg1, Float.intBitsToFloat(bits2));
                    block = 8; continue;
                case 5:
                    o1 = ((api.androidx.constraintlayout.core.SolverVariableValues) self).values;
                    i2 = Float.floatToRawIntBits(((float[]) o1)[i0]);
                    i2 = Float.floatToRawIntBits(Float.intBitsToFloat(i2) + Float.intBitsToFloat(bits2));
                    ((float[]) o1)[i0] = Float.intBitsToFloat(i2);
                    bits2 = Float.floatToRawIntBits(api.androidx.constraintlayout.core.SolverVariableValues.epsilon);
                    i3 = Float.floatToRawIntBits(-Float.intBitsToFloat(bits2));
                    i3 = bridge.Runtime.cmpl(Float.intBitsToFloat(i2), Float.intBitsToFloat(i3));
                    if (i3 <= 0) { block = 8; continue; }
                case 6:
                    bits2 = bridge.Runtime.cmpg(Float.intBitsToFloat(i2), Float.intBitsToFloat(bits2));
                    if (bits2 >= 0) { block = 8; continue; }
                case 7:
                    bits2 = 0;
                    oA2 = null;
                    ((float[]) o1)[i0] = Float.intBitsToFloat(bits2);
                    ((api.androidx.constraintlayout.core.SolverVariableValues) self).remove(arg1, arg3);
                case 8:
                    return;
            }
        }
    }

    /** clear()V */
    public static void clear(Object self) throws Throwable {
        Object o1 = null, o2 = null, o3 = null, o4 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.androidx.constraintlayout.core.SolverVariableValues) self).mCount;
                    i1 = 0;
                    o1 = null;
                    i2 = i1;
                case 1:
                    if (i2 >= i0) { block = 5; continue; }
                case 2:
                    o3 = ((api.androidx.constraintlayout.core.SolverVariableValues) self).getVariable(i2);
                    if (o3 == null) { block = 4; continue; }
                case 3:
                    o4 = ((api.androidx.constraintlayout.core.SolverVariableValues) self).mRow;
                    ((api.androidx.constraintlayout.core.SolverVariable) o3).removeFromRow(o4);
                case 4:
                    i2 = i2 + 1;
                    block = 1; continue;
                case 5:
                    i0 = i1;
                case 6:
                    i2 = ((api.androidx.constraintlayout.core.SolverVariableValues) self).SIZE;
                    i3 = -1;
                    if (i0 >= i2) { block = 8; continue; }
                case 7:
                    o2 = ((api.androidx.constraintlayout.core.SolverVariableValues) self).variables;
                    ((int[]) o2)[i0] = i3;
                    o2 = ((api.androidx.constraintlayout.core.SolverVariableValues) self).nextKeys;
                    ((int[]) o2)[i0] = i3;
                    i0 = i0 + 1;
                    block = 6; continue;
                case 8:
                    i0 = i1;
                case 9:
                    i2 = ((api.androidx.constraintlayout.core.SolverVariableValues) self).HASH_SIZE;
                    if (i0 >= i2) { block = 11; continue; }
                case 10:
                    o2 = ((api.androidx.constraintlayout.core.SolverVariableValues) self).keys;
                    ((int[]) o2)[i0] = i3;
                    i0 = i0 + 1;
                    block = 9; continue;
                case 11:
                    ((api.androidx.constraintlayout.core.SolverVariableValues) self).mCount = i1;
                    ((api.androidx.constraintlayout.core.SolverVariableValues) self).head = i3;
                    return;
            }
        }
    }

    /** contains(Landroidx/constraintlayout/core/SolverVariable;)Z */
    public static int contains(Object self, Object arg1) throws Throwable {
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    iA1 = ((api.androidx.constraintlayout.core.SolverVariableValues) self).indexOf(arg1);
                    i0 = -1;
                    if (iA1 == i0) { block = 2; continue; }
                case 1:
                    iA1 = 1;
                    block = 3; continue;
                case 2:
                    iA1 = 0;
                    arg1 = null;
                case 3:
                    return iA1;
            }
        }
    }

    /** display()V */
    public static void display(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.androidx.constraintlayout.core.SolverVariableValues) self).mCount;
                    o1 = api.java.lang.System.out;
                    o2 = "{ ";
                    ((api.java.io.PrintStream) o1).print(o2);
                    i1 = 0;
                    o1 = null;
                case 1:
                    if (i1 >= i0) { block = 6; continue; }
                case 2:
                    o2 = ((api.androidx.constraintlayout.core.SolverVariableValues) self).getVariable(i1);
                    if (o2 != null) { block = 4; continue; }
                case 3:
                    block = 5; continue;
                case 4:
                    o3 = api.java.lang.System.out;
                    o4 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o4).$init();
                    ((api.java.lang.StringBuilder) o4).append$2(o2);
                    o2 = " = ";
                    ((api.java.lang.StringBuilder) o4).append(o2);
                    i2 = Float.floatToRawIntBits(((api.androidx.constraintlayout.core.SolverVariableValues) self).getVariableValue(i1));
                    ((api.java.lang.StringBuilder) o4).append(Float.intBitsToFloat(i2));
                    o2 = " ";
                    ((api.java.lang.StringBuilder) o4).append(o2);
                    o2 = ((api.java.lang.StringBuilder) o4).$toString();
                    ((api.java.io.PrintStream) o3).print(o2);
                case 5:
                    i1 = i1 + 1;
                    block = 1; continue;
                case 6:
                    o0 = api.java.lang.System.out;
                    o1 = " }";
                    ((api.java.io.PrintStream) o0).println(o1);
                    return;
            }
        }
    }

    /** divideByAmount(F)V */
    public static void divideByAmount(Object self, float arg1) throws Throwable {
        int bits1 = Float.floatToRawIntBits(arg1);
        Object o2 = null, o3 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.androidx.constraintlayout.core.SolverVariableValues) self).mCount;
                    i1 = ((api.androidx.constraintlayout.core.SolverVariableValues) self).head;
                    i2 = 0;
                    o2 = null;
                case 1:
                    if (i2 >= i0) { block = 5; continue; }
                case 2:
                    o3 = ((api.androidx.constraintlayout.core.SolverVariableValues) self).values;
                    i4 = Float.floatToRawIntBits(((float[]) o3)[i1]);
                    i4 = Float.floatToRawIntBits(Float.intBitsToFloat(i4) / Float.intBitsToFloat(bits1));
                    ((float[]) o3)[i1] = Float.intBitsToFloat(i4);
                    o3 = ((api.androidx.constraintlayout.core.SolverVariableValues) self).next;
                    i1 = ((int[]) o3)[i1];
                    i3 = -1;
                    if (i1 != i3) { block = 4; continue; }
                case 3:
                    block = 5; continue;
                case 4:
                    i2 = i2 + 1;
                    block = 1; continue;
                case 5:
                    return;
            }
        }
    }

    /** get(Landroidx/constraintlayout/core/SolverVariable;)F */
    public static float get(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    iA1 = ((api.androidx.constraintlayout.core.SolverVariableValues) self).indexOf(arg1);
                    i0 = -1;
                    if (iA1 == i0) { block = 2; continue; }
                case 1:
                    o0 = ((api.androidx.constraintlayout.core.SolverVariableValues) self).values;
                    iA1 = Float.floatToRawIntBits(((float[]) o0)[iA1]);
                    return Float.intBitsToFloat(iA1);
                case 2:
                    iA1 = 0;
                    arg1 = null;
                    return Float.intBitsToFloat(iA1);
            }
        }
    }

    /** getCurrentSize()I */
    public static int getCurrentSize(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.androidx.constraintlayout.core.SolverVariableValues) self).mCount;
        return i0;
    }

    /** getVariable(I)Landroidx/constraintlayout/core/SolverVariable; */
    public static Object getVariable(Object self, int arg1) throws Throwable {
        Object o0 = null, o1 = null, o3 = null, o5 = null, oA1 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.androidx.constraintlayout.core.SolverVariableValues) self).mCount;
                    i1 = 0;
                    o1 = null;
                    if (i0 != 0) { block = 2; continue; }
                case 1:
                    return o1;
                case 2:
                    i2 = ((api.androidx.constraintlayout.core.SolverVariableValues) self).head;
                    i3 = 0;
                    o3 = null;
                case 3:
                    if (i3 >= i0) { block = 10; continue; }
                case 4:
                    i4 = -1;
                    if (i3 != arg1) { block = 7; continue; }
                case 5:
                    if (i2 == i4) { block = 7; continue; }
                case 6:
                    oA1 = ((api.androidx.constraintlayout.core.SolverVariableValues) self).mCache;
                    oA1 = ((api.androidx.constraintlayout.core.Cache) oA1).mIndexedVariables;
                    o0 = ((api.androidx.constraintlayout.core.SolverVariableValues) self).variables;
                    i0 = ((int[]) o0)[i2];
                    oA1 = ((Object[]) oA1)[i0];
                    return oA1;
                case 7:
                    o5 = ((api.androidx.constraintlayout.core.SolverVariableValues) self).next;
                    i2 = ((int[]) o5)[i2];
                    if (i2 != i4) { block = 9; continue; }
                case 8:
                    block = 10; continue;
                case 9:
                    i3 = i3 + 1;
                    block = 3; continue;
                case 10:
                    return o1;
            }
        }
    }

    /** getVariableValue(I)F */
    public static float getVariableValue(Object self, int arg1) throws Throwable {
        Object o2 = null, o3 = null, oA1 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.androidx.constraintlayout.core.SolverVariableValues) self).mCount;
                    i1 = ((api.androidx.constraintlayout.core.SolverVariableValues) self).head;
                    i2 = 0;
                    o2 = null;
                case 1:
                    if (i2 >= i0) { block = 7; continue; }
                case 2:
                    if (i2 != arg1) { block = 4; continue; }
                case 3:
                    oA1 = ((api.androidx.constraintlayout.core.SolverVariableValues) self).values;
                    arg1 = Float.floatToRawIntBits(((float[]) oA1)[i1]);
                    return Float.intBitsToFloat(arg1);
                case 4:
                    o3 = ((api.androidx.constraintlayout.core.SolverVariableValues) self).next;
                    i1 = ((int[]) o3)[i1];
                    i3 = -1;
                    if (i1 != i3) { block = 6; continue; }
                case 5:
                    block = 7; continue;
                case 6:
                    i2 = i2 + 1;
                    block = 1; continue;
                case 7:
                    arg1 = 0;
                    oA1 = null;
                    return Float.intBitsToFloat(arg1);
            }
        }
    }

    /** indexOf(Landroidx/constraintlayout/core/SolverVariable;)I */
    public static int indexOf(Object self, Object arg1) throws Throwable {
        Object o2 = null;
        int i0 = 0, i1 = 0, i2 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.androidx.constraintlayout.core.SolverVariableValues) self).mCount;
                    i1 = -1;
                    if (i0 == 0) { block = 14; continue; }
                case 1:
                    if (arg1 != null) { block = 3; continue; }
                case 2:
                    block = 14; continue;
                case 3:
                    iA1 = ((api.androidx.constraintlayout.core.SolverVariable) arg1).id;
                    i0 = ((api.androidx.constraintlayout.core.SolverVariableValues) self).HASH_SIZE;
                    i0 = iA1 % i0;
                    o2 = ((api.androidx.constraintlayout.core.SolverVariableValues) self).keys;
                    i0 = ((int[]) o2)[i0];
                    if (i0 != i1) { block = 5; continue; }
                case 4:
                    return i1;
                case 5:
                    o2 = ((api.androidx.constraintlayout.core.SolverVariableValues) self).variables;
                    i2 = ((int[]) o2)[i0];
                    if (i2 != iA1) { block = 7; continue; }
                case 6:
                    return i0;
                case 7:
                    o2 = ((api.androidx.constraintlayout.core.SolverVariableValues) self).nextKeys;
                    i0 = ((int[]) o2)[i0];
                    if (i0 == i1) { block = 10; continue; }
                case 8:
                    o2 = ((api.androidx.constraintlayout.core.SolverVariableValues) self).variables;
                    i2 = ((int[]) o2)[i0];
                    if (i2 == iA1) { block = 10; continue; }
                case 9:
                    block = 7; continue;
                case 10:
                    if (i0 != i1) { block = 12; continue; }
                case 11:
                    return i1;
                case 12:
                    o2 = ((api.androidx.constraintlayout.core.SolverVariableValues) self).variables;
                    i2 = ((int[]) o2)[i0];
                    if (i2 != iA1) { block = 14; continue; }
                case 13:
                    return i0;
                case 14:
                    return i1;
            }
        }
    }

    /** invert()V */
    public static void invert(Object self) throws Throwable {
        Object o2 = null, o3 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.androidx.constraintlayout.core.SolverVariableValues) self).mCount;
                    i1 = ((api.androidx.constraintlayout.core.SolverVariableValues) self).head;
                    i2 = 0;
                    o2 = null;
                case 1:
                    if (i2 >= i0) { block = 5; continue; }
                case 2:
                    o3 = ((api.androidx.constraintlayout.core.SolverVariableValues) self).values;
                    i4 = Float.floatToRawIntBits(((float[]) o3)[i1]);
                    i5 = -1082130432;
                    i4 = Float.floatToRawIntBits(Float.intBitsToFloat(i4) * Float.intBitsToFloat(i5));
                    ((float[]) o3)[i1] = Float.intBitsToFloat(i4);
                    o3 = ((api.androidx.constraintlayout.core.SolverVariableValues) self).next;
                    i1 = ((int[]) o3)[i1];
                    i3 = -1;
                    if (i1 != i3) { block = 4; continue; }
                case 3:
                    block = 5; continue;
                case 4:
                    i2 = i2 + 1;
                    block = 1; continue;
                case 5:
                    return;
            }
        }
    }

    /** put(Landroidx/constraintlayout/core/SolverVariable;F)V */
    public static void put(Object self, Object arg1, float arg2) throws Throwable {
        int bits2 = Float.floatToRawIntBits(arg2);
        Object o1 = null, o5 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = Float.floatToRawIntBits(api.androidx.constraintlayout.core.SolverVariableValues.epsilon);
                    i1 = Float.floatToRawIntBits(-Float.intBitsToFloat(i0));
                    i1 = bridge.Runtime.cmpl(Float.intBitsToFloat(bits2), Float.intBitsToFloat(i1));
                    i2 = 1;
                    if (i1 <= 0) { block = 3; continue; }
                case 1:
                    i0 = bridge.Runtime.cmpg(Float.intBitsToFloat(bits2), Float.intBitsToFloat(i0));
                    if (i0 >= 0) { block = 3; continue; }
                case 2:
                    ((api.androidx.constraintlayout.core.SolverVariableValues) self).remove(arg1, i2);
                    return;
                case 3:
                    i0 = ((api.androidx.constraintlayout.core.SolverVariableValues) self).mCount;
                    i1 = 0;
                    o1 = null;
                    if (i0 != 0) { block = 5; continue; }
                case 4:
                    ((api.androidx.constraintlayout.core.SolverVariableValues) self).addVariable(i1, arg1, Float.intBitsToFloat(bits2));
                    ((api.androidx.constraintlayout.core.SolverVariableValues) self).addToHashMap(arg1, i1);
                    ((api.androidx.constraintlayout.core.SolverVariableValues) self).head = i1;
                    block = 19; continue;
                case 5:
                    i0 = ((api.androidx.constraintlayout.core.SolverVariableValues) self).indexOf(arg1);
                    i3 = -1;
                    if (i0 == i3) { block = 7; continue; }
                case 6:
                    arg1 = ((api.androidx.constraintlayout.core.SolverVariableValues) self).values;
                    ((float[]) arg1)[i0] = Float.intBitsToFloat(bits2);
                    block = 19; continue;
                case 7:
                    i0 = ((api.androidx.constraintlayout.core.SolverVariableValues) self).mCount;
                    i0 = i0 + i2;
                    i2 = ((api.androidx.constraintlayout.core.SolverVariableValues) self).SIZE;
                    if (i0 < i2) { block = 9; continue; }
                case 8:
                    ((api.androidx.constraintlayout.core.SolverVariableValues) self).increaseSize();
                case 9:
                    i0 = ((api.androidx.constraintlayout.core.SolverVariableValues) self).mCount;
                    i2 = ((api.androidx.constraintlayout.core.SolverVariableValues) self).head;
                    i4 = i3;
                case 10:
                    if (i1 >= i0) { block = 18; continue; }
                case 11:
                    o5 = ((api.androidx.constraintlayout.core.SolverVariableValues) self).variables;
                    i5 = ((int[]) o5)[i2];
                    i6 = ((api.androidx.constraintlayout.core.SolverVariable) arg1).id;
                    if (i5 != i6) { block = 13; continue; }
                case 12:
                    arg1 = ((api.androidx.constraintlayout.core.SolverVariableValues) self).values;
                    ((float[]) arg1)[i2] = Float.intBitsToFloat(bits2);
                    return;
                case 13:
                    if (i5 >= i6) { block = 15; continue; }
                case 14:
                    i4 = i2;
                case 15:
                    o5 = ((api.androidx.constraintlayout.core.SolverVariableValues) self).next;
                    i2 = ((int[]) o5)[i2];
                    if (i2 != i3) { block = 17; continue; }
                case 16:
                    block = 18; continue;
                case 17:
                    i1 = i1 + 1;
                    block = 10; continue;
                case 18:
                    ((api.androidx.constraintlayout.core.SolverVariableValues) self).insertVariable(i4, arg1, Float.intBitsToFloat(bits2));
                case 19:
                    return;
            }
        }
    }

    /** remove(Landroidx/constraintlayout/core/SolverVariable;Z)F */
    public static float remove(Object self, Object arg1, int arg2) throws Throwable {
        Object o2 = null, o3 = null, o4 = null, o5 = null, oA2 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i6 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.androidx.constraintlayout.core.SolverVariableValues) self).indexOf(arg1);
                    i1 = -1;
                    if (i0 != i1) { block = 2; continue; }
                case 1:
                    iA1 = 0;
                    arg1 = null;
                    return Float.intBitsToFloat(iA1);
                case 2:
                    ((api.androidx.constraintlayout.core.SolverVariableValues) self).removeFromHashMap(arg1);
                    o2 = ((api.androidx.constraintlayout.core.SolverVariableValues) self).values;
                    i2 = Float.floatToRawIntBits(((float[]) o2)[i0]);
                    i3 = ((api.androidx.constraintlayout.core.SolverVariableValues) self).head;
                    if (i3 != i0) { block = 4; continue; }
                case 3:
                    o3 = ((api.androidx.constraintlayout.core.SolverVariableValues) self).next;
                    i3 = ((int[]) o3)[i0];
                    ((api.androidx.constraintlayout.core.SolverVariableValues) self).head = i3;
                case 4:
                    o3 = ((api.androidx.constraintlayout.core.SolverVariableValues) self).variables;
                    ((int[]) o3)[i0] = i1;
                    o3 = ((api.androidx.constraintlayout.core.SolverVariableValues) self).previous;
                    i4 = ((int[]) o3)[i0];
                    if (i4 == i1) { block = 6; continue; }
                case 5:
                    o5 = ((api.androidx.constraintlayout.core.SolverVariableValues) self).next;
                    i6 = ((int[]) o5)[i0];
                    ((int[]) o5)[i4] = i6;
                case 6:
                    o4 = ((api.androidx.constraintlayout.core.SolverVariableValues) self).next;
                    i4 = ((int[]) o4)[i0];
                    if (i4 == i1) { block = 8; continue; }
                case 7:
                    i0 = ((int[]) o3)[i0];
                    ((int[]) o3)[i4] = i0;
                case 8:
                    i0 = ((api.androidx.constraintlayout.core.SolverVariableValues) self).mCount;
                    i0 = i0 + -1;
                    ((api.androidx.constraintlayout.core.SolverVariableValues) self).mCount = i0;
                    i0 = ((api.androidx.constraintlayout.core.SolverVariable) arg1).usageInRowCount;
                    i0 = i0 + -1;
                    ((api.androidx.constraintlayout.core.SolverVariable) arg1).usageInRowCount = i0;
                    if (arg2 == 0) { block = 10; continue; }
                case 9:
                    oA2 = ((api.androidx.constraintlayout.core.SolverVariableValues) self).mRow;
                    ((api.androidx.constraintlayout.core.SolverVariable) arg1).removeFromRow(oA2);
                case 10:
                    return Float.intBitsToFloat(i2);
            }
        }
    }

    /** sizeInBytes()I */
    public static int sizeInBytes(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        return i0;
    }

    /** toString()Ljava/lang/String; */
    public static Object $toString(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i6 = 0, i7 = 0, i8 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o0).$init();
                    i1 = ((api.java.lang.Object) self).$hashCode();
                    ((api.java.lang.StringBuilder) o0).append(i1);
                    o1 = " { ";
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    o0 = ((api.java.lang.StringBuilder) o0).$toString();
                    i1 = ((api.androidx.constraintlayout.core.SolverVariableValues) self).mCount;
                    i2 = 0;
                    o2 = null;
                case 1:
                    if (i2 >= i1) { block = 12; continue; }
                case 2:
                    o3 = ((api.androidx.constraintlayout.core.SolverVariableValues) self).getVariable(i2);
                    if (o3 != null) { block = 4; continue; }
                case 3:
                    block = 11; continue;
                case 4:
                    o4 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o4).$init();
                    ((api.java.lang.StringBuilder) o4).append(o0);
                    ((api.java.lang.StringBuilder) o4).append$2(o3);
                    o0 = " = ";
                    ((api.java.lang.StringBuilder) o4).append(o0);
                    i0 = Float.floatToRawIntBits(((api.androidx.constraintlayout.core.SolverVariableValues) self).getVariableValue(i2));
                    ((api.java.lang.StringBuilder) o4).append(Float.intBitsToFloat(i0));
                    o0 = " ";
                    ((api.java.lang.StringBuilder) o4).append(o0);
                    o0 = ((api.java.lang.StringBuilder) o4).$toString();
                    i3 = ((api.androidx.constraintlayout.core.SolverVariableValues) self).indexOf(o3);
                    o4 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o4).$init();
                    ((api.java.lang.StringBuilder) o4).append(o0);
                    o0 = "[p: ";
                    ((api.java.lang.StringBuilder) o4).append(o0);
                    o0 = ((api.java.lang.StringBuilder) o4).$toString();
                    o4 = ((api.androidx.constraintlayout.core.SolverVariableValues) self).previous;
                    i4 = ((int[]) o4)[i3];
                    o5 = "none";
                    i6 = -1;
                    if (i4 == i6) { block = 6; continue; }
                case 5:
                    o4 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o4).$init();
                    ((api.java.lang.StringBuilder) o4).append(o0);
                    o0 = ((api.androidx.constraintlayout.core.SolverVariableValues) self).mCache;
                    o0 = ((api.androidx.constraintlayout.core.Cache) o0).mIndexedVariables;
                    o7 = ((api.androidx.constraintlayout.core.SolverVariableValues) self).variables;
                    o8 = ((api.androidx.constraintlayout.core.SolverVariableValues) self).previous;
                    i8 = ((int[]) o8)[i3];
                    i7 = ((int[]) o7)[i8];
                    o0 = ((Object[]) o0)[i7];
                    ((api.java.lang.StringBuilder) o4).append$2(o0);
                    o0 = ((api.java.lang.StringBuilder) o4).$toString();
                    block = 7; continue;
                case 6:
                    o4 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o4).$init();
                    ((api.java.lang.StringBuilder) o4).append(o0);
                    ((api.java.lang.StringBuilder) o4).append(o5);
                    o0 = ((api.java.lang.StringBuilder) o4).$toString();
                case 7:
                    o4 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o4).$init();
                    ((api.java.lang.StringBuilder) o4).append(o0);
                    o0 = ", n: ";
                    ((api.java.lang.StringBuilder) o4).append(o0);
                    o0 = ((api.java.lang.StringBuilder) o4).$toString();
                    o4 = ((api.androidx.constraintlayout.core.SolverVariableValues) self).next;
                    i4 = ((int[]) o4)[i3];
                    if (i4 == i6) { block = 9; continue; }
                case 8:
                    o4 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o4).$init();
                    ((api.java.lang.StringBuilder) o4).append(o0);
                    o0 = ((api.androidx.constraintlayout.core.SolverVariableValues) self).mCache;
                    o0 = ((api.androidx.constraintlayout.core.Cache) o0).mIndexedVariables;
                    o5 = ((api.androidx.constraintlayout.core.SolverVariableValues) self).variables;
                    o6 = ((api.androidx.constraintlayout.core.SolverVariableValues) self).next;
                    i3 = ((int[]) o6)[i3];
                    i3 = ((int[]) o5)[i3];
                    o0 = ((Object[]) o0)[i3];
                    ((api.java.lang.StringBuilder) o4).append$2(o0);
                    o0 = ((api.java.lang.StringBuilder) o4).$toString();
                    block = 10; continue;
                case 9:
                    o3 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o3).$init();
                    ((api.java.lang.StringBuilder) o3).append(o0);
                    ((api.java.lang.StringBuilder) o3).append(o5);
                    o0 = ((api.java.lang.StringBuilder) o3).$toString();
                case 10:
                    o3 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o3).$init();
                    ((api.java.lang.StringBuilder) o3).append(o0);
                    o0 = "]";
                    ((api.java.lang.StringBuilder) o3).append(o0);
                    o0 = ((api.java.lang.StringBuilder) o3).$toString();
                case 11:
                    i2 = i2 + 1;
                    block = 1; continue;
                case 12:
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    ((api.java.lang.StringBuilder) o1).append(o0);
                    o0 = " }";
                    ((api.java.lang.StringBuilder) o1).append(o0);
                    o0 = ((api.java.lang.StringBuilder) o1).$toString();
                    return o0;
            }
        }
    }

    /** use(Landroidx/constraintlayout/core/ArrayRow;Z)F */
    public static float use(Object self, Object arg1, int arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o4 = null, o5 = null, o6 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.constraintlayout.core.ArrayRow) arg1).variable;
                    i0 = Float.floatToRawIntBits(((api.androidx.constraintlayout.core.SolverVariableValues) self).get(o0));
                    o1 = ((api.androidx.constraintlayout.core.ArrayRow) arg1).variable;
                    ((api.androidx.constraintlayout.core.SolverVariableValues) self).remove(o1, arg2);
                    arg1 = ((api.androidx.constraintlayout.core.ArrayRow) arg1).variables;
                    arg1 = bridge.Runtime.cast(arg1, api.androidx.constraintlayout.core.SolverVariableValues.class);
                    i1 = ((api.androidx.constraintlayout.core.SolverVariableValues) arg1).getCurrentSize();
                    i2 = 0;
                    o2 = null;
                    i3 = i2;
                case 1:
                    if (i2 >= i1) { block = 5; continue; }
                case 2:
                    o4 = ((api.androidx.constraintlayout.core.SolverVariableValues) arg1).variables;
                    i4 = ((int[]) o4)[i3];
                    i5 = -1;
                    if (i4 == i5) { block = 4; continue; }
                case 3:
                    o5 = ((api.androidx.constraintlayout.core.SolverVariableValues) arg1).values;
                    i5 = Float.floatToRawIntBits(((float[]) o5)[i3]);
                    o6 = ((api.androidx.constraintlayout.core.SolverVariableValues) self).mCache;
                    o6 = ((api.androidx.constraintlayout.core.Cache) o6).mIndexedVariables;
                    o4 = ((Object[]) o6)[i4];
                    i5 = Float.floatToRawIntBits(Float.intBitsToFloat(i5) * Float.intBitsToFloat(i0));
                    ((api.androidx.constraintlayout.core.SolverVariableValues) self).add(o4, Float.intBitsToFloat(i5), arg2);
                    i2 = i2 + 1;
                case 4:
                    i3 = i3 + 1;
                    block = 1; continue;
                case 5:
                    return Float.intBitsToFloat(i0);
            }
        }
    }
}
