package lowered.androidx.constraintlayout.core;

/** ArrayLinkedVariables.java (androidx.constraintlayout.core.ArrayLinkedVariables) */
public final class ArrayLinkedVariables {
    public static final boolean DEBUG = false;
    public static final boolean FULL_NEW_CHECK = false;
    public static final int NONE = -1;
    public static float epsilon;
    public int ROW_SIZE;
    /** Landroidx/constraintlayout/core/SolverVariable; */
    public Object candidate;
    public int currentSize;
    /** [I */
    public int[] mArrayIndices;
    /** [I */
    public int[] mArrayNextIndices;
    /** [F */
    public float[] mArrayValues;
    /** Landroidx/constraintlayout/core/Cache; */
    public Object mCache;
    public boolean mDidFillOnce;
    public int mHead;
    public int mLast;
    /** Landroidx/constraintlayout/core/ArrayRow; */
    public Object mRow;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        return;
    }

    /** <init>(Landroidx/constraintlayout/core/ArrayRow;Landroidx/constraintlayout/core/Cache;)V */
    public static void initialize(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        ((api.java.lang.Object) self).$init();
        i0 = 0;
        o0 = null;
        ((api.androidx.constraintlayout.core.ArrayLinkedVariables) self).currentSize = i0;
        i1 = 8;
        ((api.androidx.constraintlayout.core.ArrayLinkedVariables) self).ROW_SIZE = i1;
        i2 = 0;
        o2 = null;
        ((api.androidx.constraintlayout.core.ArrayLinkedVariables) self).candidate = o2;
        o2 = new int[i1];
        ((api.androidx.constraintlayout.core.ArrayLinkedVariables) self).mArrayIndices = o2;
        o2 = new int[i1];
        ((api.androidx.constraintlayout.core.ArrayLinkedVariables) self).mArrayNextIndices = o2;
        o1 = new float[i1];
        ((api.androidx.constraintlayout.core.ArrayLinkedVariables) self).mArrayValues = o1;
        i1 = -1;
        ((api.androidx.constraintlayout.core.ArrayLinkedVariables) self).mHead = i1;
        ((api.androidx.constraintlayout.core.ArrayLinkedVariables) self).mLast = i1;
        ((api.androidx.constraintlayout.core.ArrayLinkedVariables) self).mDidFillOnce = i0;
        ((api.androidx.constraintlayout.core.ArrayLinkedVariables) self).mRow = arg1;
        ((api.androidx.constraintlayout.core.ArrayLinkedVariables) self).mCache = arg2;
        return;
    }

    /** add(Landroidx/constraintlayout/core/SolverVariable;FZ)V */
    public static void add(Object self, Object arg1, float arg2, int arg3) throws Throwable {
        int bits2 = Float.floatToRawIntBits(arg2);
        Object o0 = null, o1 = null, o4 = null, o6 = null, oA2 = null, oA3 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = Float.floatToRawIntBits(api.androidx.constraintlayout.core.ArrayLinkedVariables.epsilon);
                    i1 = Float.floatToRawIntBits(-Float.intBitsToFloat(i0));
                    i1 = bridge.Runtime.cmpl(Float.intBitsToFloat(bits2), Float.intBitsToFloat(i1));
                    if (i1 <= 0) { block = 3; continue; }
                case 1:
                    i0 = bridge.Runtime.cmpg(Float.intBitsToFloat(bits2), Float.intBitsToFloat(i0));
                    if (i0 >= 0) { block = 3; continue; }
                case 2:
                    return;
                case 3:
                    i0 = ((api.androidx.constraintlayout.core.ArrayLinkedVariables) self).mHead;
                    i1 = 0;
                    o1 = null;
                    i2 = -1;
                    i3 = 1;
                    if (i0 != i2) { block = 8; continue; }
                case 4:
                    ((api.androidx.constraintlayout.core.ArrayLinkedVariables) self).mHead = i1;
                    oA3 = ((api.androidx.constraintlayout.core.ArrayLinkedVariables) self).mArrayValues;
                    ((float[]) oA3)[i1] = Float.intBitsToFloat(bits2);
                    oA2 = ((api.androidx.constraintlayout.core.ArrayLinkedVariables) self).mArrayIndices;
                    arg3 = ((api.androidx.constraintlayout.core.SolverVariable) arg1).id;
                    ((int[]) oA2)[i1] = arg3;
                    oA2 = ((api.androidx.constraintlayout.core.ArrayLinkedVariables) self).mArrayNextIndices;
                    ((int[]) oA2)[i1] = i2;
                    bits2 = ((api.androidx.constraintlayout.core.SolverVariable) arg1).usageInRowCount;
                    bits2 = bits2 + i3;
                    ((api.androidx.constraintlayout.core.SolverVariable) arg1).usageInRowCount = bits2;
                    oA2 = ((api.androidx.constraintlayout.core.ArrayLinkedVariables) self).mRow;
                    ((api.androidx.constraintlayout.core.SolverVariable) arg1).addToRow(oA2);
                    iA1 = ((api.androidx.constraintlayout.core.ArrayLinkedVariables) self).currentSize;
                    iA1 = iA1 + i3;
                    ((api.androidx.constraintlayout.core.ArrayLinkedVariables) self).currentSize = iA1;
                    iA1 = ((api.androidx.constraintlayout.core.ArrayLinkedVariables) self).mDidFillOnce;
                    if (iA1 != 0) { block = 7; continue; }
                case 5:
                    iA1 = ((api.androidx.constraintlayout.core.ArrayLinkedVariables) self).mLast;
                    iA1 = iA1 + i3;
                    ((api.androidx.constraintlayout.core.ArrayLinkedVariables) self).mLast = iA1;
                    oA2 = ((api.androidx.constraintlayout.core.ArrayLinkedVariables) self).mArrayIndices;
                    arg3 = java.lang.reflect.Array.getLength(oA2);
                    if (iA1 < arg3) { block = 7; continue; }
                case 6:
                    ((api.androidx.constraintlayout.core.ArrayLinkedVariables) self).mDidFillOnce = i3;
                    iA1 = java.lang.reflect.Array.getLength(oA2);
                    iA1 = iA1 - i3;
                    ((api.androidx.constraintlayout.core.ArrayLinkedVariables) self).mLast = iA1;
                case 7:
                    return;
                case 8:
                    i4 = i1;
                    i5 = i2;
                case 9:
                    if (i0 == i2) { block = 28; continue; }
                case 10:
                    i6 = ((api.androidx.constraintlayout.core.ArrayLinkedVariables) self).currentSize;
                    if (i4 >= i6) { block = 28; continue; }
                case 11:
                    o6 = ((api.androidx.constraintlayout.core.ArrayLinkedVariables) self).mArrayIndices;
                    i6 = ((int[]) o6)[i0];
                    i7 = ((api.androidx.constraintlayout.core.SolverVariable) arg1).id;
                    if (i6 != i7) { block = 25; continue; }
                case 12:
                    o1 = ((api.androidx.constraintlayout.core.ArrayLinkedVariables) self).mArrayValues;
                    i2 = Float.floatToRawIntBits(((float[]) o1)[i0]);
                    i2 = Float.floatToRawIntBits(Float.intBitsToFloat(i2) + Float.intBitsToFloat(bits2));
                    bits2 = Float.floatToRawIntBits(api.androidx.constraintlayout.core.ArrayLinkedVariables.epsilon);
                    i4 = Float.floatToRawIntBits(-Float.intBitsToFloat(bits2));
                    i4 = bridge.Runtime.cmpl(Float.intBitsToFloat(i2), Float.intBitsToFloat(i4));
                    i6 = 0;
                    o6 = null;
                    if (i4 <= 0) { block = 15; continue; }
                case 13:
                    bits2 = bridge.Runtime.cmpg(Float.intBitsToFloat(i2), Float.intBitsToFloat(bits2));
                    if (bits2 >= 0) { block = 15; continue; }
                case 14:
                    i2 = i6;
                case 15:
                    ((float[]) o1)[i0] = Float.intBitsToFloat(i2);
                    bits2 = bridge.Runtime.cmpl(Float.intBitsToFloat(i2), Float.intBitsToFloat(i6));
                    if (bits2 != 0) { block = 24; continue; }
                case 16:
                    bits2 = ((api.androidx.constraintlayout.core.ArrayLinkedVariables) self).mHead;
                    if (i0 != bits2) { block = 18; continue; }
                case 17:
                    oA2 = ((api.androidx.constraintlayout.core.ArrayLinkedVariables) self).mArrayNextIndices;
                    bits2 = ((int[]) oA2)[i0];
                    ((api.androidx.constraintlayout.core.ArrayLinkedVariables) self).mHead = bits2;
                    block = 19; continue;
                case 18:
                    oA2 = ((api.androidx.constraintlayout.core.ArrayLinkedVariables) self).mArrayNextIndices;
                    i1 = ((int[]) oA2)[i0];
                    ((int[]) oA2)[i5] = i1;
                case 19:
                    if (arg3 == 0) { block = 21; continue; }
                case 20:
                    oA2 = ((api.androidx.constraintlayout.core.ArrayLinkedVariables) self).mRow;
                    ((api.androidx.constraintlayout.core.SolverVariable) arg1).removeFromRow(oA2);
                case 21:
                    bits2 = ((api.androidx.constraintlayout.core.ArrayLinkedVariables) self).mDidFillOnce;
                    if (bits2 == 0) { block = 23; continue; }
                case 22:
                    ((api.androidx.constraintlayout.core.ArrayLinkedVariables) self).mLast = i0;
                case 23:
                    bits2 = ((api.androidx.constraintlayout.core.SolverVariable) arg1).usageInRowCount;
                    bits2 = bits2 - i3;
                    ((api.androidx.constraintlayout.core.SolverVariable) arg1).usageInRowCount = bits2;
                    iA1 = ((api.androidx.constraintlayout.core.ArrayLinkedVariables) self).currentSize;
                    iA1 = iA1 - i3;
                    ((api.androidx.constraintlayout.core.ArrayLinkedVariables) self).currentSize = iA1;
                case 24:
                    return;
                case 25:
                    if (i6 >= i7) { block = 27; continue; }
                case 26:
                    i5 = i0;
                case 27:
                    o6 = ((api.androidx.constraintlayout.core.ArrayLinkedVariables) self).mArrayNextIndices;
                    i0 = ((int[]) o6)[i0];
                    i4 = i4 + 1;
                    block = 9; continue;
                case 28:
                    arg3 = ((api.androidx.constraintlayout.core.ArrayLinkedVariables) self).mLast;
                    i0 = arg3 + 1;
                    i4 = ((api.androidx.constraintlayout.core.ArrayLinkedVariables) self).mDidFillOnce;
                    if (i4 == 0) { block = 32; continue; }
                case 29:
                    o0 = ((api.androidx.constraintlayout.core.ArrayLinkedVariables) self).mArrayIndices;
                    i4 = ((int[]) o0)[arg3];
                    if (i4 != i2) { block = 31; continue; }
                case 30:
                    block = 33; continue;
                case 31:
                    arg3 = java.lang.reflect.Array.getLength(o0);
                    block = 33; continue;
                case 32:
                    arg3 = i0;
                case 33:
                    o0 = ((api.androidx.constraintlayout.core.ArrayLinkedVariables) self).mArrayIndices;
                    i4 = java.lang.reflect.Array.getLength(o0);
                    if (arg3 < i4) { block = 40; continue; }
                case 34:
                    i4 = ((api.androidx.constraintlayout.core.ArrayLinkedVariables) self).currentSize;
                    i0 = java.lang.reflect.Array.getLength(o0);
                    if (i4 >= i0) { block = 40; continue; }
                case 35:
                    i0 = i1;
                case 36:
                    o4 = ((api.androidx.constraintlayout.core.ArrayLinkedVariables) self).mArrayIndices;
                    i6 = java.lang.reflect.Array.getLength(o4);
                    if (i0 >= i6) { block = 40; continue; }
                case 37:
                    i4 = ((int[]) o4)[i0];
                    if (i4 != i2) { block = 39; continue; }
                case 38:
                    arg3 = i0;
                    block = 40; continue;
                case 39:
                    i0 = i0 + 1;
                    block = 36; continue;
                case 40:
                    o0 = ((api.androidx.constraintlayout.core.ArrayLinkedVariables) self).mArrayIndices;
                    i4 = java.lang.reflect.Array.getLength(o0);
                    if (arg3 < i4) { block = 42; continue; }
                case 41:
                    arg3 = java.lang.reflect.Array.getLength(o0);
                    i0 = ((api.androidx.constraintlayout.core.ArrayLinkedVariables) self).ROW_SIZE;
                    i0 = i0 * 2;
                    ((api.androidx.constraintlayout.core.ArrayLinkedVariables) self).ROW_SIZE = i0;
                    ((api.androidx.constraintlayout.core.ArrayLinkedVariables) self).mDidFillOnce = i1;
                    i1 = arg3 + -1;
                    ((api.androidx.constraintlayout.core.ArrayLinkedVariables) self).mLast = i1;
                    o1 = ((api.androidx.constraintlayout.core.ArrayLinkedVariables) self).mArrayValues;
                    o0 = api.java.util.Arrays.copyOf$2(o1, i0);
                    ((api.androidx.constraintlayout.core.ArrayLinkedVariables) self).mArrayValues = o0;
                    o0 = ((api.androidx.constraintlayout.core.ArrayLinkedVariables) self).mArrayIndices;
                    i1 = ((api.androidx.constraintlayout.core.ArrayLinkedVariables) self).ROW_SIZE;
                    o0 = api.java.util.Arrays.copyOf$3(o0, i1);
                    ((api.androidx.constraintlayout.core.ArrayLinkedVariables) self).mArrayIndices = o0;
                    o0 = ((api.androidx.constraintlayout.core.ArrayLinkedVariables) self).mArrayNextIndices;
                    i1 = ((api.androidx.constraintlayout.core.ArrayLinkedVariables) self).ROW_SIZE;
                    o0 = api.java.util.Arrays.copyOf$3(o0, i1);
                    ((api.androidx.constraintlayout.core.ArrayLinkedVariables) self).mArrayNextIndices = o0;
                case 42:
                    o0 = ((api.androidx.constraintlayout.core.ArrayLinkedVariables) self).mArrayIndices;
                    i1 = ((api.androidx.constraintlayout.core.SolverVariable) arg1).id;
                    ((int[]) o0)[arg3] = i1;
                    o0 = ((api.androidx.constraintlayout.core.ArrayLinkedVariables) self).mArrayValues;
                    ((float[]) o0)[arg3] = Float.intBitsToFloat(bits2);
                    if (i5 == i2) { block = 44; continue; }
                case 43:
                    oA2 = ((api.androidx.constraintlayout.core.ArrayLinkedVariables) self).mArrayNextIndices;
                    i0 = ((int[]) oA2)[i5];
                    ((int[]) oA2)[arg3] = i0;
                    ((int[]) oA2)[i5] = arg3;
                    block = 45; continue;
                case 44:
                    oA2 = ((api.androidx.constraintlayout.core.ArrayLinkedVariables) self).mArrayNextIndices;
                    i0 = ((api.androidx.constraintlayout.core.ArrayLinkedVariables) self).mHead;
                    ((int[]) oA2)[arg3] = i0;
                    ((api.androidx.constraintlayout.core.ArrayLinkedVariables) self).mHead = arg3;
                case 45:
                    bits2 = ((api.androidx.constraintlayout.core.SolverVariable) arg1).usageInRowCount;
                    bits2 = bits2 + i3;
                    ((api.androidx.constraintlayout.core.SolverVariable) arg1).usageInRowCount = bits2;
                    oA2 = ((api.androidx.constraintlayout.core.ArrayLinkedVariables) self).mRow;
                    ((api.androidx.constraintlayout.core.SolverVariable) arg1).addToRow(oA2);
                    iA1 = ((api.androidx.constraintlayout.core.ArrayLinkedVariables) self).currentSize;
                    iA1 = iA1 + i3;
                    ((api.androidx.constraintlayout.core.ArrayLinkedVariables) self).currentSize = iA1;
                    iA1 = ((api.androidx.constraintlayout.core.ArrayLinkedVariables) self).mDidFillOnce;
                    if (iA1 != 0) { block = 47; continue; }
                case 46:
                    iA1 = ((api.androidx.constraintlayout.core.ArrayLinkedVariables) self).mLast;
                    iA1 = iA1 + i3;
                    ((api.androidx.constraintlayout.core.ArrayLinkedVariables) self).mLast = iA1;
                case 47:
                    iA1 = ((api.androidx.constraintlayout.core.ArrayLinkedVariables) self).mLast;
                    oA2 = ((api.androidx.constraintlayout.core.ArrayLinkedVariables) self).mArrayIndices;
                    arg3 = java.lang.reflect.Array.getLength(oA2);
                    if (iA1 < arg3) { block = 49; continue; }
                case 48:
                    ((api.androidx.constraintlayout.core.ArrayLinkedVariables) self).mDidFillOnce = i3;
                    iA1 = java.lang.reflect.Array.getLength(oA2);
                    iA1 = iA1 - i3;
                    ((api.androidx.constraintlayout.core.ArrayLinkedVariables) self).mLast = iA1;
                case 49:
                    return;
            }
        }
    }

    /** clear()V */
    public static void clear(Object self) throws Throwable {
        Object o1 = null, o3 = null, o4 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.androidx.constraintlayout.core.ArrayLinkedVariables) self).mHead;
                    i1 = 0;
                    o1 = null;
                    i2 = i1;
                case 1:
                    i3 = -1;
                    if (i0 == i3) { block = 6; continue; }
                case 2:
                    i4 = ((api.androidx.constraintlayout.core.ArrayLinkedVariables) self).currentSize;
                    if (i2 >= i4) { block = 6; continue; }
                case 3:
                    o3 = ((api.androidx.constraintlayout.core.ArrayLinkedVariables) self).mCache;
                    o3 = ((api.androidx.constraintlayout.core.Cache) o3).mIndexedVariables;
                    o4 = ((api.androidx.constraintlayout.core.ArrayLinkedVariables) self).mArrayIndices;
                    i4 = ((int[]) o4)[i0];
                    o3 = ((Object[]) o3)[i4];
                    if (o3 == null) { block = 5; continue; }
                case 4:
                    o4 = ((api.androidx.constraintlayout.core.ArrayLinkedVariables) self).mRow;
                    ((api.androidx.constraintlayout.core.SolverVariable) o3).removeFromRow(o4);
                case 5:
                    o3 = ((api.androidx.constraintlayout.core.ArrayLinkedVariables) self).mArrayNextIndices;
                    i0 = ((int[]) o3)[i0];
                    i2 = i2 + 1;
                    block = 1; continue;
                case 6:
                    ((api.androidx.constraintlayout.core.ArrayLinkedVariables) self).mHead = i3;
                    ((api.androidx.constraintlayout.core.ArrayLinkedVariables) self).mLast = i3;
                    ((api.androidx.constraintlayout.core.ArrayLinkedVariables) self).mDidFillOnce = i1;
                    ((api.androidx.constraintlayout.core.ArrayLinkedVariables) self).currentSize = i1;
                    return;
            }
        }
    }

    /** contains(Landroidx/constraintlayout/core/SolverVariable;)Z */
    public static int contains(Object self, Object arg1) throws Throwable {
        Object o1 = null, o4 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.androidx.constraintlayout.core.ArrayLinkedVariables) self).mHead;
                    i1 = 0;
                    o1 = null;
                    i2 = -1;
                    if (i0 != i2) { block = 2; continue; }
                case 1:
                    return i1;
                case 2:
                    i3 = i1;
                case 3:
                    if (i0 == i2) { block = 8; continue; }
                case 4:
                    i4 = ((api.androidx.constraintlayout.core.ArrayLinkedVariables) self).currentSize;
                    if (i3 >= i4) { block = 8; continue; }
                case 5:
                    o4 = ((api.androidx.constraintlayout.core.ArrayLinkedVariables) self).mArrayIndices;
                    i4 = ((int[]) o4)[i0];
                    i5 = ((api.androidx.constraintlayout.core.SolverVariable) arg1).id;
                    if (i4 != i5) { block = 7; continue; }
                case 6:
                    iA1 = 1;
                    return iA1;
                case 7:
                    o4 = ((api.androidx.constraintlayout.core.ArrayLinkedVariables) self).mArrayNextIndices;
                    i0 = ((int[]) o4)[i0];
                    i3 = i3 + 1;
                    block = 3; continue;
                case 8:
                    return i1;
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
                    i0 = ((api.androidx.constraintlayout.core.ArrayLinkedVariables) self).currentSize;
                    o1 = api.java.lang.System.out;
                    o2 = "{ ";
                    ((api.java.io.PrintStream) o1).print(o2);
                    i1 = 0;
                    o1 = null;
                case 1:
                    if (i1 >= i0) { block = 6; continue; }
                case 2:
                    o2 = ((api.androidx.constraintlayout.core.ArrayLinkedVariables) self).getVariable(i1);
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
                    i2 = Float.floatToRawIntBits(((api.androidx.constraintlayout.core.ArrayLinkedVariables) self).getVariableValue(i1));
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
        Object o1 = null, o2 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.androidx.constraintlayout.core.ArrayLinkedVariables) self).mHead;
                    i1 = 0;
                    o1 = null;
                case 1:
                    i2 = -1;
                    if (i0 == i2) { block = 4; continue; }
                case 2:
                    i2 = ((api.androidx.constraintlayout.core.ArrayLinkedVariables) self).currentSize;
                    if (i1 >= i2) { block = 4; continue; }
                case 3:
                    o2 = ((api.androidx.constraintlayout.core.ArrayLinkedVariables) self).mArrayValues;
                    i3 = Float.floatToRawIntBits(((float[]) o2)[i0]);
                    i3 = Float.floatToRawIntBits(Float.intBitsToFloat(i3) / Float.intBitsToFloat(bits1));
                    ((float[]) o2)[i0] = Float.intBitsToFloat(i3);
                    o2 = ((api.androidx.constraintlayout.core.ArrayLinkedVariables) self).mArrayNextIndices;
                    i0 = ((int[]) o2)[i0];
                    i1 = i1 + 1;
                    block = 1; continue;
                case 4:
                    return;
            }
        }
    }

    /** get(Landroidx/constraintlayout/core/SolverVariable;)F */
    public static float get(Object self, Object arg1) throws Throwable {
        Object o1 = null, o2 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.androidx.constraintlayout.core.ArrayLinkedVariables) self).mHead;
                    i1 = 0;
                    o1 = null;
                case 1:
                    i2 = -1;
                    if (i0 == i2) { block = 6; continue; }
                case 2:
                    i2 = ((api.androidx.constraintlayout.core.ArrayLinkedVariables) self).currentSize;
                    if (i1 >= i2) { block = 6; continue; }
                case 3:
                    o2 = ((api.androidx.constraintlayout.core.ArrayLinkedVariables) self).mArrayIndices;
                    i2 = ((int[]) o2)[i0];
                    i3 = ((api.androidx.constraintlayout.core.SolverVariable) arg1).id;
                    if (i2 != i3) { block = 5; continue; }
                case 4:
                    arg1 = ((api.androidx.constraintlayout.core.ArrayLinkedVariables) self).mArrayValues;
                    iA1 = Float.floatToRawIntBits(((float[]) arg1)[i0]);
                    return Float.intBitsToFloat(iA1);
                case 5:
                    o2 = ((api.androidx.constraintlayout.core.ArrayLinkedVariables) self).mArrayNextIndices;
                    i0 = ((int[]) o2)[i0];
                    i1 = i1 + 1;
                    block = 1; continue;
                case 6:
                    iA1 = 0;
                    arg1 = null;
                    return Float.intBitsToFloat(iA1);
            }
        }
    }

    /** getCurrentSize()I */
    public static int getCurrentSize(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.androidx.constraintlayout.core.ArrayLinkedVariables) self).currentSize;
        return i0;
    }

    /** getHead()I */
    public static int getHead(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.androidx.constraintlayout.core.ArrayLinkedVariables) self).mHead;
        return i0;
    }

    /** getId(I)I */
    public static int getId(Object self, int arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.constraintlayout.core.ArrayLinkedVariables) self).mArrayIndices;
        arg1 = ((int[]) o0)[arg1];
        return arg1;
    }

    /** getNextIndice(I)I */
    public static int getNextIndice(Object self, int arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.constraintlayout.core.ArrayLinkedVariables) self).mArrayNextIndices;
        arg1 = ((int[]) o0)[arg1];
        return arg1;
    }

    /** getPivotCandidate()Landroidx/constraintlayout/core/SolverVariable; */
    public static Object getPivotCandidate(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.constraintlayout.core.ArrayLinkedVariables) self).candidate;
                    if (o0 != null) { block = 10; continue; }
                case 1:
                    i0 = ((api.androidx.constraintlayout.core.ArrayLinkedVariables) self).mHead;
                    i1 = 0;
                    o1 = null;
                    i2 = 0;
                    o2 = null;
                case 2:
                    i3 = -1;
                    if (i0 == i3) { block = 9; continue; }
                case 3:
                    i3 = ((api.androidx.constraintlayout.core.ArrayLinkedVariables) self).currentSize;
                    if (i1 >= i3) { block = 9; continue; }
                case 4:
                    o3 = ((api.androidx.constraintlayout.core.ArrayLinkedVariables) self).mArrayValues;
                    i3 = Float.floatToRawIntBits(((float[]) o3)[i0]);
                    i4 = 0;
                    o4 = null;
                    i3 = bridge.Runtime.cmpg(Float.intBitsToFloat(i3), Float.intBitsToFloat(i4));
                    if (i3 >= 0) { block = 8; continue; }
                case 5:
                    o3 = ((api.androidx.constraintlayout.core.ArrayLinkedVariables) self).mCache;
                    o3 = ((api.androidx.constraintlayout.core.Cache) o3).mIndexedVariables;
                    o4 = ((api.androidx.constraintlayout.core.ArrayLinkedVariables) self).mArrayIndices;
                    i4 = ((int[]) o4)[i0];
                    o3 = ((Object[]) o3)[i4];
                    if (o2 == null) { block = 7; continue; }
                case 6:
                    i4 = ((api.androidx.constraintlayout.core.SolverVariable) o2).strength;
                    i5 = ((api.androidx.constraintlayout.core.SolverVariable) o3).strength;
                    if (i4 >= i5) { block = 8; continue; }
                case 7:
                    o2 = o3;
                case 8:
                    o3 = ((api.androidx.constraintlayout.core.ArrayLinkedVariables) self).mArrayNextIndices;
                    i0 = ((int[]) o3)[i0];
                    i1 = i1 + 1;
                    block = 2; continue;
                case 9:
                    return o2;
                case 10:
                    return o0;
            }
        }
    }

    /** getValue(I)F */
    public static float getValue(Object self, int arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.constraintlayout.core.ArrayLinkedVariables) self).mArrayValues;
        arg1 = Float.floatToRawIntBits(((float[]) o0)[arg1]);
        return Float.intBitsToFloat(arg1);
    }

    /** getVariable(I)Landroidx/constraintlayout/core/SolverVariable; */
    public static Object getVariable(Object self, int arg1) throws Throwable {
        Object o1 = null, o2 = null, oA1 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.androidx.constraintlayout.core.ArrayLinkedVariables) self).mHead;
                    i1 = 0;
                    o1 = null;
                case 1:
                    i2 = -1;
                    if (i0 == i2) { block = 6; continue; }
                case 2:
                    i2 = ((api.androidx.constraintlayout.core.ArrayLinkedVariables) self).currentSize;
                    if (i1 >= i2) { block = 6; continue; }
                case 3:
                    if (i1 != arg1) { block = 5; continue; }
                case 4:
                    oA1 = ((api.androidx.constraintlayout.core.ArrayLinkedVariables) self).mCache;
                    oA1 = ((api.androidx.constraintlayout.core.Cache) oA1).mIndexedVariables;
                    o1 = ((api.androidx.constraintlayout.core.ArrayLinkedVariables) self).mArrayIndices;
                    i0 = ((int[]) o1)[i0];
                    oA1 = ((Object[]) oA1)[i0];
                    return oA1;
                case 5:
                    o2 = ((api.androidx.constraintlayout.core.ArrayLinkedVariables) self).mArrayNextIndices;
                    i0 = ((int[]) o2)[i0];
                    i1 = i1 + 1;
                    block = 1; continue;
                case 6:
                    arg1 = 0;
                    oA1 = null;
                    return oA1;
            }
        }
    }

    /** getVariableValue(I)F */
    public static float getVariableValue(Object self, int arg1) throws Throwable {
        Object o1 = null, o2 = null, oA1 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.androidx.constraintlayout.core.ArrayLinkedVariables) self).mHead;
                    i1 = 0;
                    o1 = null;
                case 1:
                    i2 = -1;
                    if (i0 == i2) { block = 6; continue; }
                case 2:
                    i2 = ((api.androidx.constraintlayout.core.ArrayLinkedVariables) self).currentSize;
                    if (i1 >= i2) { block = 6; continue; }
                case 3:
                    if (i1 != arg1) { block = 5; continue; }
                case 4:
                    oA1 = ((api.androidx.constraintlayout.core.ArrayLinkedVariables) self).mArrayValues;
                    arg1 = Float.floatToRawIntBits(((float[]) oA1)[i0]);
                    return Float.intBitsToFloat(arg1);
                case 5:
                    o2 = ((api.androidx.constraintlayout.core.ArrayLinkedVariables) self).mArrayNextIndices;
                    i0 = ((int[]) o2)[i0];
                    i1 = i1 + 1;
                    block = 1; continue;
                case 6:
                    arg1 = 0;
                    oA1 = null;
                    return Float.intBitsToFloat(arg1);
            }
        }
    }

    /** hasAtLeastOnePositiveVariable()Z */
    public static int hasAtLeastOnePositiveVariable(Object self) throws Throwable {
        Object o1 = null, o3 = null, o4 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.androidx.constraintlayout.core.ArrayLinkedVariables) self).mHead;
                    i1 = 0;
                    o1 = null;
                    i2 = i1;
                case 1:
                    i3 = -1;
                    if (i0 == i3) { block = 6; continue; }
                case 2:
                    i3 = ((api.androidx.constraintlayout.core.ArrayLinkedVariables) self).currentSize;
                    if (i2 >= i3) { block = 6; continue; }
                case 3:
                    o3 = ((api.androidx.constraintlayout.core.ArrayLinkedVariables) self).mArrayValues;
                    i3 = Float.floatToRawIntBits(((float[]) o3)[i0]);
                    i4 = 0;
                    o4 = null;
                    i3 = bridge.Runtime.cmpl(Float.intBitsToFloat(i3), Float.intBitsToFloat(i4));
                    if (i3 <= 0) { block = 5; continue; }
                case 4:
                    i0 = 1;
                    return i0;
                case 5:
                    o3 = ((api.androidx.constraintlayout.core.ArrayLinkedVariables) self).mArrayNextIndices;
                    i0 = ((int[]) o3)[i0];
                    i2 = i2 + 1;
                    block = 1; continue;
                case 6:
                    return i1;
            }
        }
    }

    /** indexOf(Landroidx/constraintlayout/core/SolverVariable;)I */
    public static int indexOf(Object self, Object arg1) throws Throwable {
        Object o2 = null, o3 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.androidx.constraintlayout.core.ArrayLinkedVariables) self).mHead;
                    i1 = -1;
                    if (i0 != i1) { block = 2; continue; }
                case 1:
                    return i1;
                case 2:
                    i2 = 0;
                    o2 = null;
                case 3:
                    if (i0 == i1) { block = 8; continue; }
                case 4:
                    i3 = ((api.androidx.constraintlayout.core.ArrayLinkedVariables) self).currentSize;
                    if (i2 >= i3) { block = 8; continue; }
                case 5:
                    o3 = ((api.androidx.constraintlayout.core.ArrayLinkedVariables) self).mArrayIndices;
                    i3 = ((int[]) o3)[i0];
                    i4 = ((api.androidx.constraintlayout.core.SolverVariable) arg1).id;
                    if (i3 != i4) { block = 7; continue; }
                case 6:
                    return i0;
                case 7:
                    o3 = ((api.androidx.constraintlayout.core.ArrayLinkedVariables) self).mArrayNextIndices;
                    i0 = ((int[]) o3)[i0];
                    i2 = i2 + 1;
                    block = 3; continue;
                case 8:
                    return i1;
            }
        }
    }

    /** invert()V */
    public static void invert(Object self) throws Throwable {
        Object o1 = null, o2 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.androidx.constraintlayout.core.ArrayLinkedVariables) self).mHead;
                    i1 = 0;
                    o1 = null;
                case 1:
                    i2 = -1;
                    if (i0 == i2) { block = 4; continue; }
                case 2:
                    i2 = ((api.androidx.constraintlayout.core.ArrayLinkedVariables) self).currentSize;
                    if (i1 >= i2) { block = 4; continue; }
                case 3:
                    o2 = ((api.androidx.constraintlayout.core.ArrayLinkedVariables) self).mArrayValues;
                    i3 = Float.floatToRawIntBits(((float[]) o2)[i0]);
                    i4 = -1082130432;
                    i3 = Float.floatToRawIntBits(Float.intBitsToFloat(i3) * Float.intBitsToFloat(i4));
                    ((float[]) o2)[i0] = Float.intBitsToFloat(i3);
                    o2 = ((api.androidx.constraintlayout.core.ArrayLinkedVariables) self).mArrayNextIndices;
                    i0 = ((int[]) o2)[i0];
                    i1 = i1 + 1;
                    block = 1; continue;
                case 4:
                    return;
            }
        }
    }

    /** put(Landroidx/constraintlayout/core/SolverVariable;F)V */
    public static void put(Object self, Object arg1, float arg2) throws Throwable {
        int bits2 = Float.floatToRawIntBits(arg2);
        Object o0 = null, o2 = null, o4 = null, o6 = null, oA2 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 0;
                    o0 = null;
                    i0 = bridge.Runtime.cmpl(Float.intBitsToFloat(bits2), Float.intBitsToFloat(i0));
                    i1 = 1;
                    if (i0 != 0) { block = 2; continue; }
                case 1:
                    ((api.androidx.constraintlayout.core.ArrayLinkedVariables) self).remove(arg1, i1);
                    return;
                case 2:
                    i0 = ((api.androidx.constraintlayout.core.ArrayLinkedVariables) self).mHead;
                    i2 = 0;
                    o2 = null;
                    i3 = -1;
                    if (i0 != i3) { block = 7; continue; }
                case 3:
                    ((api.androidx.constraintlayout.core.ArrayLinkedVariables) self).mHead = i2;
                    o0 = ((api.androidx.constraintlayout.core.ArrayLinkedVariables) self).mArrayValues;
                    ((float[]) o0)[i2] = Float.intBitsToFloat(bits2);
                    oA2 = ((api.androidx.constraintlayout.core.ArrayLinkedVariables) self).mArrayIndices;
                    i0 = ((api.androidx.constraintlayout.core.SolverVariable) arg1).id;
                    ((int[]) oA2)[i2] = i0;
                    oA2 = ((api.androidx.constraintlayout.core.ArrayLinkedVariables) self).mArrayNextIndices;
                    ((int[]) oA2)[i2] = i3;
                    bits2 = ((api.androidx.constraintlayout.core.SolverVariable) arg1).usageInRowCount;
                    bits2 = bits2 + i1;
                    ((api.androidx.constraintlayout.core.SolverVariable) arg1).usageInRowCount = bits2;
                    oA2 = ((api.androidx.constraintlayout.core.ArrayLinkedVariables) self).mRow;
                    ((api.androidx.constraintlayout.core.SolverVariable) arg1).addToRow(oA2);
                    iA1 = ((api.androidx.constraintlayout.core.ArrayLinkedVariables) self).currentSize;
                    iA1 = iA1 + i1;
                    ((api.androidx.constraintlayout.core.ArrayLinkedVariables) self).currentSize = iA1;
                    iA1 = ((api.androidx.constraintlayout.core.ArrayLinkedVariables) self).mDidFillOnce;
                    if (iA1 != 0) { block = 6; continue; }
                case 4:
                    iA1 = ((api.androidx.constraintlayout.core.ArrayLinkedVariables) self).mLast;
                    iA1 = iA1 + i1;
                    ((api.androidx.constraintlayout.core.ArrayLinkedVariables) self).mLast = iA1;
                    oA2 = ((api.androidx.constraintlayout.core.ArrayLinkedVariables) self).mArrayIndices;
                    i0 = java.lang.reflect.Array.getLength(oA2);
                    if (iA1 < i0) { block = 6; continue; }
                case 5:
                    ((api.androidx.constraintlayout.core.ArrayLinkedVariables) self).mDidFillOnce = i1;
                    iA1 = java.lang.reflect.Array.getLength(oA2);
                    iA1 = iA1 - i1;
                    ((api.androidx.constraintlayout.core.ArrayLinkedVariables) self).mLast = iA1;
                case 6:
                    return;
                case 7:
                    i4 = i2;
                    i5 = i3;
                case 8:
                    if (i0 == i3) { block = 15; continue; }
                case 9:
                    i6 = ((api.androidx.constraintlayout.core.ArrayLinkedVariables) self).currentSize;
                    if (i4 >= i6) { block = 15; continue; }
                case 10:
                    o6 = ((api.androidx.constraintlayout.core.ArrayLinkedVariables) self).mArrayIndices;
                    i6 = ((int[]) o6)[i0];
                    i7 = ((api.androidx.constraintlayout.core.SolverVariable) arg1).id;
                    if (i6 != i7) { block = 12; continue; }
                case 11:
                    arg1 = ((api.androidx.constraintlayout.core.ArrayLinkedVariables) self).mArrayValues;
                    ((float[]) arg1)[i0] = Float.intBitsToFloat(bits2);
                    return;
                case 12:
                    if (i6 >= i7) { block = 14; continue; }
                case 13:
                    i5 = i0;
                case 14:
                    o6 = ((api.androidx.constraintlayout.core.ArrayLinkedVariables) self).mArrayNextIndices;
                    i0 = ((int[]) o6)[i0];
                    i4 = i4 + 1;
                    block = 8; continue;
                case 15:
                    i0 = ((api.androidx.constraintlayout.core.ArrayLinkedVariables) self).mLast;
                    i4 = i0 + 1;
                    i6 = ((api.androidx.constraintlayout.core.ArrayLinkedVariables) self).mDidFillOnce;
                    if (i6 == 0) { block = 19; continue; }
                case 16:
                    o4 = ((api.androidx.constraintlayout.core.ArrayLinkedVariables) self).mArrayIndices;
                    i6 = ((int[]) o4)[i0];
                    if (i6 != i3) { block = 18; continue; }
                case 17:
                    block = 20; continue;
                case 18:
                    i0 = java.lang.reflect.Array.getLength(o4);
                    block = 20; continue;
                case 19:
                    i0 = i4;
                case 20:
                    o4 = ((api.androidx.constraintlayout.core.ArrayLinkedVariables) self).mArrayIndices;
                    i6 = java.lang.reflect.Array.getLength(o4);
                    if (i0 < i6) { block = 27; continue; }
                case 21:
                    i6 = ((api.androidx.constraintlayout.core.ArrayLinkedVariables) self).currentSize;
                    i4 = java.lang.reflect.Array.getLength(o4);
                    if (i6 >= i4) { block = 27; continue; }
                case 22:
                    i4 = i2;
                case 23:
                    o6 = ((api.androidx.constraintlayout.core.ArrayLinkedVariables) self).mArrayIndices;
                    i7 = java.lang.reflect.Array.getLength(o6);
                    if (i4 >= i7) { block = 27; continue; }
                case 24:
                    i6 = ((int[]) o6)[i4];
                    if (i6 != i3) { block = 26; continue; }
                case 25:
                    i0 = i4;
                    block = 27; continue;
                case 26:
                    i4 = i4 + 1;
                    block = 23; continue;
                case 27:
                    o4 = ((api.androidx.constraintlayout.core.ArrayLinkedVariables) self).mArrayIndices;
                    i6 = java.lang.reflect.Array.getLength(o4);
                    if (i0 < i6) { block = 29; continue; }
                case 28:
                    i0 = java.lang.reflect.Array.getLength(o4);
                    i4 = ((api.androidx.constraintlayout.core.ArrayLinkedVariables) self).ROW_SIZE;
                    i4 = i4 * 2;
                    ((api.androidx.constraintlayout.core.ArrayLinkedVariables) self).ROW_SIZE = i4;
                    ((api.androidx.constraintlayout.core.ArrayLinkedVariables) self).mDidFillOnce = i2;
                    i2 = i0 + -1;
                    ((api.androidx.constraintlayout.core.ArrayLinkedVariables) self).mLast = i2;
                    o2 = ((api.androidx.constraintlayout.core.ArrayLinkedVariables) self).mArrayValues;
                    o2 = api.java.util.Arrays.copyOf$2(o2, i4);
                    ((api.androidx.constraintlayout.core.ArrayLinkedVariables) self).mArrayValues = o2;
                    o2 = ((api.androidx.constraintlayout.core.ArrayLinkedVariables) self).mArrayIndices;
                    i4 = ((api.androidx.constraintlayout.core.ArrayLinkedVariables) self).ROW_SIZE;
                    o2 = api.java.util.Arrays.copyOf$3(o2, i4);
                    ((api.androidx.constraintlayout.core.ArrayLinkedVariables) self).mArrayIndices = o2;
                    o2 = ((api.androidx.constraintlayout.core.ArrayLinkedVariables) self).mArrayNextIndices;
                    i4 = ((api.androidx.constraintlayout.core.ArrayLinkedVariables) self).ROW_SIZE;
                    o2 = api.java.util.Arrays.copyOf$3(o2, i4);
                    ((api.androidx.constraintlayout.core.ArrayLinkedVariables) self).mArrayNextIndices = o2;
                case 29:
                    o2 = ((api.androidx.constraintlayout.core.ArrayLinkedVariables) self).mArrayIndices;
                    i4 = ((api.androidx.constraintlayout.core.SolverVariable) arg1).id;
                    ((int[]) o2)[i0] = i4;
                    o2 = ((api.androidx.constraintlayout.core.ArrayLinkedVariables) self).mArrayValues;
                    ((float[]) o2)[i0] = Float.intBitsToFloat(bits2);
                    if (i5 == i3) { block = 31; continue; }
                case 30:
                    oA2 = ((api.androidx.constraintlayout.core.ArrayLinkedVariables) self).mArrayNextIndices;
                    i2 = ((int[]) oA2)[i5];
                    ((int[]) oA2)[i0] = i2;
                    ((int[]) oA2)[i5] = i0;
                    block = 32; continue;
                case 31:
                    oA2 = ((api.androidx.constraintlayout.core.ArrayLinkedVariables) self).mArrayNextIndices;
                    i2 = ((api.androidx.constraintlayout.core.ArrayLinkedVariables) self).mHead;
                    ((int[]) oA2)[i0] = i2;
                    ((api.androidx.constraintlayout.core.ArrayLinkedVariables) self).mHead = i0;
                case 32:
                    bits2 = ((api.androidx.constraintlayout.core.SolverVariable) arg1).usageInRowCount;
                    bits2 = bits2 + i1;
                    ((api.androidx.constraintlayout.core.SolverVariable) arg1).usageInRowCount = bits2;
                    oA2 = ((api.androidx.constraintlayout.core.ArrayLinkedVariables) self).mRow;
                    ((api.androidx.constraintlayout.core.SolverVariable) arg1).addToRow(oA2);
                    iA1 = ((api.androidx.constraintlayout.core.ArrayLinkedVariables) self).currentSize;
                    iA1 = iA1 + i1;
                    ((api.androidx.constraintlayout.core.ArrayLinkedVariables) self).currentSize = iA1;
                    bits2 = ((api.androidx.constraintlayout.core.ArrayLinkedVariables) self).mDidFillOnce;
                    if (bits2 != 0) { block = 34; continue; }
                case 33:
                    bits2 = ((api.androidx.constraintlayout.core.ArrayLinkedVariables) self).mLast;
                    bits2 = bits2 + i1;
                    ((api.androidx.constraintlayout.core.ArrayLinkedVariables) self).mLast = bits2;
                case 34:
                    oA2 = ((api.androidx.constraintlayout.core.ArrayLinkedVariables) self).mArrayIndices;
                    i0 = java.lang.reflect.Array.getLength(oA2);
                    if (iA1 < i0) { block = 36; continue; }
                case 35:
                    ((api.androidx.constraintlayout.core.ArrayLinkedVariables) self).mDidFillOnce = i1;
                case 36:
                    iA1 = ((api.androidx.constraintlayout.core.ArrayLinkedVariables) self).mLast;
                    i0 = java.lang.reflect.Array.getLength(oA2);
                    if (iA1 < i0) { block = 38; continue; }
                case 37:
                    ((api.androidx.constraintlayout.core.ArrayLinkedVariables) self).mDidFillOnce = i1;
                    iA1 = java.lang.reflect.Array.getLength(oA2);
                    iA1 = iA1 - i1;
                    ((api.androidx.constraintlayout.core.ArrayLinkedVariables) self).mLast = iA1;
                case 38:
                    return;
            }
        }
    }

    /** remove(Landroidx/constraintlayout/core/SolverVariable;Z)F */
    public static float remove(Object self, Object arg1, int arg2) throws Throwable {
        Object o0 = null, o1 = null, o3 = null, o4 = null, o5 = null, oA2 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.constraintlayout.core.ArrayLinkedVariables) self).candidate;
                    if (o0 != arg1) { block = 2; continue; }
                case 1:
                    i0 = 0;
                    o0 = null;
                    ((api.androidx.constraintlayout.core.ArrayLinkedVariables) self).candidate = o0;
                case 2:
                    i0 = ((api.androidx.constraintlayout.core.ArrayLinkedVariables) self).mHead;
                    i1 = 0;
                    o1 = null;
                    i2 = -1;
                    if (i0 != i2) { block = 4; continue; }
                case 3:
                    return Float.intBitsToFloat(i1);
                case 4:
                    i3 = 0;
                    o3 = null;
                    i4 = i2;
                case 5:
                    if (i0 == i2) { block = 17; continue; }
                case 6:
                    i5 = ((api.androidx.constraintlayout.core.ArrayLinkedVariables) self).currentSize;
                    if (i3 >= i5) { block = 17; continue; }
                case 7:
                    o5 = ((api.androidx.constraintlayout.core.ArrayLinkedVariables) self).mArrayIndices;
                    i5 = ((int[]) o5)[i0];
                    i6 = ((api.androidx.constraintlayout.core.SolverVariable) arg1).id;
                    if (i5 != i6) { block = 16; continue; }
                case 8:
                    i1 = ((api.androidx.constraintlayout.core.ArrayLinkedVariables) self).mHead;
                    if (i0 != i1) { block = 10; continue; }
                case 9:
                    o1 = ((api.androidx.constraintlayout.core.ArrayLinkedVariables) self).mArrayNextIndices;
                    i1 = ((int[]) o1)[i0];
                    ((api.androidx.constraintlayout.core.ArrayLinkedVariables) self).mHead = i1;
                    block = 11; continue;
                case 10:
                    o1 = ((api.androidx.constraintlayout.core.ArrayLinkedVariables) self).mArrayNextIndices;
                    i3 = ((int[]) o1)[i0];
                    ((int[]) o1)[i4] = i3;
                case 11:
                    if (arg2 == 0) { block = 13; continue; }
                case 12:
                    oA2 = ((api.androidx.constraintlayout.core.ArrayLinkedVariables) self).mRow;
                    ((api.androidx.constraintlayout.core.SolverVariable) arg1).removeFromRow(oA2);
                case 13:
                    arg2 = ((api.androidx.constraintlayout.core.SolverVariable) arg1).usageInRowCount;
                    arg2 = arg2 + -1;
                    ((api.androidx.constraintlayout.core.SolverVariable) arg1).usageInRowCount = arg2;
                    iA1 = ((api.androidx.constraintlayout.core.ArrayLinkedVariables) self).currentSize;
                    iA1 = iA1 + -1;
                    ((api.androidx.constraintlayout.core.ArrayLinkedVariables) self).currentSize = iA1;
                    arg1 = ((api.androidx.constraintlayout.core.ArrayLinkedVariables) self).mArrayIndices;
                    ((int[]) arg1)[i0] = i2;
                    iA1 = ((api.androidx.constraintlayout.core.ArrayLinkedVariables) self).mDidFillOnce;
                    if (iA1 == 0) { block = 15; continue; }
                case 14:
                    ((api.androidx.constraintlayout.core.ArrayLinkedVariables) self).mLast = i0;
                case 15:
                    arg1 = ((api.androidx.constraintlayout.core.ArrayLinkedVariables) self).mArrayValues;
                    iA1 = Float.floatToRawIntBits(((float[]) arg1)[i0]);
                    return Float.intBitsToFloat(iA1);
                case 16:
                    o4 = ((api.androidx.constraintlayout.core.ArrayLinkedVariables) self).mArrayNextIndices;
                    i4 = ((int[]) o4)[i0];
                    i3 = i3 + 1;
                    i7 = i4;
                    i4 = i0;
                    i0 = i7;
                    block = 5; continue;
                case 17:
                    return Float.intBitsToFloat(i1);
            }
        }
    }

    /** sizeInBytes()I */
    public static int sizeInBytes(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = ((api.androidx.constraintlayout.core.ArrayLinkedVariables) self).mArrayIndices;
        i0 = java.lang.reflect.Array.getLength(o0);
        i0 = i0 * 12;
        i0 = i0 + 36;
        return i0;
    }

    /** toString()Ljava/lang/String; */
    public static Object $toString(Object self) throws Throwable {
        Object o1 = null, o2 = null, o3 = null, o4 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.androidx.constraintlayout.core.ArrayLinkedVariables) self).mHead;
                    o1 = "";
                    i2 = 0;
                    o2 = null;
                case 1:
                    i3 = -1;
                    if (i0 == i3) { block = 4; continue; }
                case 2:
                    i3 = ((api.androidx.constraintlayout.core.ArrayLinkedVariables) self).currentSize;
                    if (i2 >= i3) { block = 4; continue; }
                case 3:
                    o3 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o3).$init();
                    ((api.java.lang.StringBuilder) o3).append(o1);
                    o1 = " -> ";
                    ((api.java.lang.StringBuilder) o3).append(o1);
                    o1 = ((api.java.lang.StringBuilder) o3).$toString();
                    o3 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o3).$init();
                    ((api.java.lang.StringBuilder) o3).append(o1);
                    o1 = ((api.androidx.constraintlayout.core.ArrayLinkedVariables) self).mArrayValues;
                    i1 = Float.floatToRawIntBits(((float[]) o1)[i0]);
                    ((api.java.lang.StringBuilder) o3).append(Float.intBitsToFloat(i1));
                    o1 = " : ";
                    ((api.java.lang.StringBuilder) o3).append(o1);
                    o1 = ((api.java.lang.StringBuilder) o3).$toString();
                    o3 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o3).$init();
                    ((api.java.lang.StringBuilder) o3).append(o1);
                    o1 = ((api.androidx.constraintlayout.core.ArrayLinkedVariables) self).mCache;
                    o1 = ((api.androidx.constraintlayout.core.Cache) o1).mIndexedVariables;
                    o4 = ((api.androidx.constraintlayout.core.ArrayLinkedVariables) self).mArrayIndices;
                    i4 = ((int[]) o4)[i0];
                    o1 = ((Object[]) o1)[i4];
                    ((api.java.lang.StringBuilder) o3).append$2(o1);
                    o1 = ((api.java.lang.StringBuilder) o3).$toString();
                    o3 = ((api.androidx.constraintlayout.core.ArrayLinkedVariables) self).mArrayNextIndices;
                    i0 = ((int[]) o3)[i0];
                    i2 = i2 + 1;
                    block = 1; continue;
                case 4:
                    return o1;
            }
        }
    }

    /** use(Landroidx/constraintlayout/core/ArrayRow;Z)F */
    public static float use(Object self, Object arg1, int arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i0 = 0, i1 = 0, i2 = 0, i4 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.constraintlayout.core.ArrayRow) arg1).variable;
                    i0 = Float.floatToRawIntBits(((api.androidx.constraintlayout.core.ArrayLinkedVariables) self).get(o0));
                    o1 = ((api.androidx.constraintlayout.core.ArrayRow) arg1).variable;
                    ((api.androidx.constraintlayout.core.ArrayLinkedVariables) self).remove(o1, arg2);
                    arg1 = ((api.androidx.constraintlayout.core.ArrayRow) arg1).variables;
                    i1 = ((api.androidx.constraintlayout.core.ArrayRow$ArrayRowVariables) arg1).getCurrentSize();
                    i2 = 0;
                    o2 = null;
                case 1:
                    if (i2 >= i1) { block = 3; continue; }
                case 2:
                    o3 = ((api.androidx.constraintlayout.core.ArrayRow$ArrayRowVariables) arg1).getVariable(i2);
                    i4 = Float.floatToRawIntBits(((api.androidx.constraintlayout.core.ArrayRow$ArrayRowVariables) arg1).get(o3));
                    i4 = Float.floatToRawIntBits(Float.intBitsToFloat(i4) * Float.intBitsToFloat(i0));
                    ((api.androidx.constraintlayout.core.ArrayLinkedVariables) self).add(o3, Float.intBitsToFloat(i4), arg2);
                    i2 = i2 + 1;
                    block = 1; continue;
                case 3:
                    return Float.intBitsToFloat(i0);
            }
        }
    }
}
