package lowered.androidx.constraintlayout.core;

/** SolverVariable.java (androidx.constraintlayout.core.SolverVariable) */
public final class SolverVariable {
    public static final boolean INTERNAL_DEBUG = false;
    public static final int MAX_STRENGTH = 9;
    public static final int STRENGTH_BARRIER = 6;
    public static final int STRENGTH_CENTERING = 7;
    public static final int STRENGTH_EQUALITY = 5;
    public static final int STRENGTH_FIXED = 8;
    public static final int STRENGTH_HIGH = 3;
    public static final int STRENGTH_HIGHEST = 4;
    public static final int STRENGTH_LOW = 1;
    public static final int STRENGTH_MEDIUM = 2;
    public static final int STRENGTH_NONE = 0;
    public static final boolean VAR_USE_HASH = false;
    public static int uniqueConstantId;
    public static int uniqueErrorId;
    public static int uniqueId;
    public static int uniqueSlackId;
    public static int uniqueUnrestrictedId;
    public float computedValue;
    public int definitionId;
    /** [F */
    public float[] goalStrengthVector;
    public int id;
    public boolean inGoal;
    /** Ljava/util/HashSet; */
    public Object inRows;
    public boolean isFinalValue;
    public boolean isSynonym;
    /** [Landroidx/constraintlayout/core/ArrayRow; */
    public Object[] mClientEquations;
    public int mClientEquationsCount;
    public String mName;
    /** Landroidx/constraintlayout/core/SolverVariable$Type; */
    public Object mType;
    public int strength;
    /** [F */
    public float[] strengthVector;
    public int synonym;
    public float synonymDelta;
    public int usageInRowCount;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        return;
    }

    /** <init>(Landroidx/constraintlayout/core/SolverVariable$Type;Ljava/lang/String;)V */
    public static void initialize(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0, iA2 = 0;
        ((api.java.lang.Object) self).$init();
        iA2 = -1;
        ((api.androidx.constraintlayout.core.SolverVariable) self).id = iA2;
        ((api.androidx.constraintlayout.core.SolverVariable) self).definitionId = iA2;
        i0 = 0;
        o0 = null;
        ((api.androidx.constraintlayout.core.SolverVariable) self).strength = i0;
        ((api.androidx.constraintlayout.core.SolverVariable) self).isFinalValue = i0;
        i1 = 9;
        o2 = new float[i1];
        ((api.androidx.constraintlayout.core.SolverVariable) self).strengthVector = o2;
        o1 = new float[i1];
        ((api.androidx.constraintlayout.core.SolverVariable) self).goalStrengthVector = o1;
        i1 = 16;
        o1 = new api.androidx.constraintlayout.core.ArrayRow[i1];
        ((api.androidx.constraintlayout.core.SolverVariable) self).mClientEquations = o1;
        ((api.androidx.constraintlayout.core.SolverVariable) self).mClientEquationsCount = i0;
        ((api.androidx.constraintlayout.core.SolverVariable) self).usageInRowCount = i0;
        ((api.androidx.constraintlayout.core.SolverVariable) self).isSynonym = i0;
        ((api.androidx.constraintlayout.core.SolverVariable) self).synonym = iA2;
        iA2 = 0;
        arg2 = null;
        ((api.androidx.constraintlayout.core.SolverVariable) self).synonymDelta = Float.intBitsToFloat(iA2);
        iA2 = 0;
        arg2 = null;
        ((api.androidx.constraintlayout.core.SolverVariable) self).inRows = arg2;
        ((api.androidx.constraintlayout.core.SolverVariable) self).mType = arg1;
        return;
    }

    /** <init>(Ljava/lang/String;Landroidx/constraintlayout/core/SolverVariable$Type;)V */
    public static void initialize$2(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        ((api.java.lang.Object) self).$init();
        i0 = -1;
        ((api.androidx.constraintlayout.core.SolverVariable) self).id = i0;
        ((api.androidx.constraintlayout.core.SolverVariable) self).definitionId = i0;
        i1 = 0;
        o1 = null;
        ((api.androidx.constraintlayout.core.SolverVariable) self).strength = i1;
        ((api.androidx.constraintlayout.core.SolverVariable) self).isFinalValue = i1;
        i2 = 9;
        o3 = new float[i2];
        ((api.androidx.constraintlayout.core.SolverVariable) self).strengthVector = o3;
        o2 = new float[i2];
        ((api.androidx.constraintlayout.core.SolverVariable) self).goalStrengthVector = o2;
        i2 = 16;
        o2 = new api.androidx.constraintlayout.core.ArrayRow[i2];
        ((api.androidx.constraintlayout.core.SolverVariable) self).mClientEquations = o2;
        ((api.androidx.constraintlayout.core.SolverVariable) self).mClientEquationsCount = i1;
        ((api.androidx.constraintlayout.core.SolverVariable) self).usageInRowCount = i1;
        ((api.androidx.constraintlayout.core.SolverVariable) self).isSynonym = i1;
        ((api.androidx.constraintlayout.core.SolverVariable) self).synonym = i0;
        i0 = 0;
        o0 = null;
        ((api.androidx.constraintlayout.core.SolverVariable) self).synonymDelta = Float.intBitsToFloat(i0);
        i0 = 0;
        o0 = null;
        ((api.androidx.constraintlayout.core.SolverVariable) self).inRows = o0;
        ((api.androidx.constraintlayout.core.SolverVariable) self).mName = arg1;
        ((api.androidx.constraintlayout.core.SolverVariable) self).mType = arg2;
        return;
    }

    /** getUniqueName(Landroidx/constraintlayout/core/SolverVariable$Type;Ljava/lang/String;)Ljava/lang/String; */
    public static Object getUniqueName(Object arg1, Object arg2) throws Throwable {
        int i0 = 0, i1 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg2 == null) { block = 2; continue; }
                case 1:
                    arg1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) arg1).$init();
                    ((api.java.lang.StringBuilder) arg1).append(arg2);
                    iA1 = api.androidx.constraintlayout.core.SolverVariable.uniqueErrorId;
                    ((api.java.lang.StringBuilder) arg1).append(iA1);
                    arg1 = ((api.java.lang.StringBuilder) arg1).$toString();
                    return arg1;
                case 2:
                    arg2 = api.androidx.constraintlayout.core.SolverVariable$1.$SwitchMap$androidx$constraintlayout$core$SolverVariable$Type;
                    i0 = ((api.java.lang.Enum) arg1).ordinal();
                    iA1 = ((int[]) arg2)[i0];
                    i0 = 1;
                    if (iA1 == i0) { block = 12; continue; }
                case 3:
                    i1 = 2;
                    if (iA1 == i1) { block = 11; continue; }
                case 4:
                    i1 = 3;
                    if (iA1 == i1) { block = 10; continue; }
                case 5:
                    i1 = 4;
                    if (iA1 == i1) { block = 9; continue; }
                case 6:
                    i1 = 5;
                    if (iA1 != i1) { block = 8; continue; }
                case 7:
                    arg1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) arg1).$init();
                    arg2 = "V";
                    ((api.java.lang.StringBuilder) arg1).append(arg2);
                    iA1 = api.androidx.constraintlayout.core.SolverVariable.uniqueId;
                    iA1 = iA1 + i0;
                    api.androidx.constraintlayout.core.SolverVariable.uniqueId = iA1;
                    ((api.java.lang.StringBuilder) arg1).append(iA1);
                    arg1 = ((api.java.lang.StringBuilder) arg1).$toString();
                    return arg1;
                case 8:
                    arg2 = api.java.lang.AssertionError.$allocate();
                    arg1 = ((api.java.lang.Enum) arg1).name();
                    ((api.java.lang.AssertionError) arg2).$init(arg1);
                    throw (Throwable) arg2;
                case 9:
                    arg1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) arg1).$init();
                    arg2 = "e";
                    ((api.java.lang.StringBuilder) arg1).append(arg2);
                    iA1 = api.androidx.constraintlayout.core.SolverVariable.uniqueErrorId;
                    iA1 = iA1 + i0;
                    api.androidx.constraintlayout.core.SolverVariable.uniqueErrorId = iA1;
                    ((api.java.lang.StringBuilder) arg1).append(iA1);
                    arg1 = ((api.java.lang.StringBuilder) arg1).$toString();
                    return arg1;
                case 10:
                    arg1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) arg1).$init();
                    arg2 = "S";
                    ((api.java.lang.StringBuilder) arg1).append(arg2);
                    iA1 = api.androidx.constraintlayout.core.SolverVariable.uniqueSlackId;
                    iA1 = iA1 + i0;
                    api.androidx.constraintlayout.core.SolverVariable.uniqueSlackId = iA1;
                    ((api.java.lang.StringBuilder) arg1).append(iA1);
                    arg1 = ((api.java.lang.StringBuilder) arg1).$toString();
                    return arg1;
                case 11:
                    arg1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) arg1).$init();
                    arg2 = "C";
                    ((api.java.lang.StringBuilder) arg1).append(arg2);
                    iA1 = api.androidx.constraintlayout.core.SolverVariable.uniqueConstantId;
                    iA1 = iA1 + i0;
                    api.androidx.constraintlayout.core.SolverVariable.uniqueConstantId = iA1;
                    ((api.java.lang.StringBuilder) arg1).append(iA1);
                    arg1 = ((api.java.lang.StringBuilder) arg1).$toString();
                    return arg1;
                case 12:
                    arg1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) arg1).$init();
                    arg2 = "U";
                    ((api.java.lang.StringBuilder) arg1).append(arg2);
                    iA1 = api.androidx.constraintlayout.core.SolverVariable.uniqueUnrestrictedId;
                    iA1 = iA1 + i0;
                    api.androidx.constraintlayout.core.SolverVariable.uniqueUnrestrictedId = iA1;
                    ((api.java.lang.StringBuilder) arg1).append(iA1);
                    arg1 = ((api.java.lang.StringBuilder) arg1).$toString();
                    return arg1;
            }
        }
    }

    /** increaseErrorId()V */
    public static void increaseErrorId() throws Throwable {
        int i0 = 0;
        i0 = api.androidx.constraintlayout.core.SolverVariable.uniqueErrorId;
        i0 = i0 + 1;
        api.androidx.constraintlayout.core.SolverVariable.uniqueErrorId = i0;
        return;
    }

    /** addToRow(Landroidx/constraintlayout/core/ArrayRow;)V */
    public static void addToRow(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 0;
                    o0 = null;
                case 1:
                    i1 = ((api.androidx.constraintlayout.core.SolverVariable) self).mClientEquationsCount;
                    if (i0 >= i1) { block = 5; continue; }
                case 2:
                    o1 = ((api.androidx.constraintlayout.core.SolverVariable) self).mClientEquations;
                    o1 = ((Object[]) o1)[i0];
                    if (o1 != arg1) { block = 4; continue; }
                case 3:
                    return;
                case 4:
                    i0 = i0 + 1;
                    block = 1; continue;
                case 5:
                    o0 = ((api.androidx.constraintlayout.core.SolverVariable) self).mClientEquations;
                    i2 = java.lang.reflect.Array.getLength(o0);
                    if (i1 < i2) { block = 7; continue; }
                case 6:
                    i1 = java.lang.reflect.Array.getLength(o0);
                    i1 = i1 * 2;
                    o0 = api.java.util.Arrays.copyOf$2(o0, i1);
                    o0 = bridge.Runtime.cast(o0, api.androidx.constraintlayout.core.ArrayRow[].class);
                    ((api.androidx.constraintlayout.core.SolverVariable) self).mClientEquations = o0;
                case 7:
                    o0 = ((api.androidx.constraintlayout.core.SolverVariable) self).mClientEquations;
                    i1 = ((api.androidx.constraintlayout.core.SolverVariable) self).mClientEquationsCount;
                    ((Object[]) o0)[i1] = arg1;
                    i1 = i1 + 1;
                    ((api.androidx.constraintlayout.core.SolverVariable) self).mClientEquationsCount = i1;
                    return;
            }
        }
    }

    /** clearStrengths()V */
    public static void clearStrengths(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 0;
                    o0 = null;
                case 1:
                    i1 = 9;
                    if (i0 >= i1) { block = 3; continue; }
                case 2:
                    o1 = ((api.androidx.constraintlayout.core.SolverVariable) self).strengthVector;
                    i2 = 0;
                    o2 = null;
                    ((float[]) o1)[i0] = Float.intBitsToFloat(i2);
                    i0 = i0 + 1;
                    block = 1; continue;
                case 3:
                    return;
            }
        }
    }

    /** compareTo(Landroidx/constraintlayout/core/SolverVariable;)I */
    public static int compareTo(Object self, Object arg1) throws Throwable {
        int i0 = 0, iA1 = 0;
        i0 = ((api.androidx.constraintlayout.core.SolverVariable) self).id;
        iA1 = ((api.androidx.constraintlayout.core.SolverVariable) arg1).id;
        i0 = i0 - iA1;
        return i0;
    }

    /** compareTo(Ljava/lang/Object;)I */
    public static int compareTo$2(Object self, Object arg1) throws Throwable {
        int iA1 = 0;
        arg1 = bridge.Runtime.cast(arg1, api.androidx.constraintlayout.core.SolverVariable.class);
        iA1 = ((api.androidx.constraintlayout.core.SolverVariable) self).compareTo(arg1);
        return iA1;
    }

    /** getName()Ljava/lang/String; */
    public static Object getName(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.constraintlayout.core.SolverVariable) self).mName;
        return o0;
    }

    /** removeFromRow(Landroidx/constraintlayout/core/ArrayRow;)V */
    public static void removeFromRow(Object self, Object arg1) throws Throwable {
        Object o1 = null, o2 = null, o3 = null;
        int i0 = 0, i1 = 0, i2 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.androidx.constraintlayout.core.SolverVariable) self).mClientEquationsCount;
                    i1 = 0;
                    o1 = null;
                case 1:
                    if (i1 >= i0) { block = 7; continue; }
                case 2:
                    o2 = ((api.androidx.constraintlayout.core.SolverVariable) self).mClientEquations;
                    o2 = ((Object[]) o2)[i1];
                    if (o2 != arg1) { block = 6; continue; }
                case 3:
                    iA1 = i0 + -1;
                    if (i1 >= iA1) { block = 5; continue; }
                case 4:
                    arg1 = ((api.androidx.constraintlayout.core.SolverVariable) self).mClientEquations;
                    i2 = i1 + 1;
                    o3 = ((Object[]) arg1)[i2];
                    ((Object[]) arg1)[i1] = o3;
                    i1 = i2;
                    block = 3; continue;
                case 5:
                    iA1 = ((api.androidx.constraintlayout.core.SolverVariable) self).mClientEquationsCount;
                    iA1 = iA1 + -1;
                    ((api.androidx.constraintlayout.core.SolverVariable) self).mClientEquationsCount = iA1;
                    return;
                case 6:
                    i1 = i1 + 1;
                    block = 1; continue;
                case 7:
                    return;
            }
        }
    }

    /** reset()V */
    public static void reset(Object self) throws Throwable {
        Object o0 = null, o1 = null, o3 = null, o5 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 0;
                    o0 = null;
                    ((api.androidx.constraintlayout.core.SolverVariable) self).mName = o0;
                    o1 = api.androidx.constraintlayout.core.SolverVariable$Type.UNKNOWN;
                    ((api.androidx.constraintlayout.core.SolverVariable) self).mType = o1;
                    i1 = 0;
                    o1 = null;
                    ((api.androidx.constraintlayout.core.SolverVariable) self).strength = i1;
                    i2 = -1;
                    ((api.androidx.constraintlayout.core.SolverVariable) self).id = i2;
                    ((api.androidx.constraintlayout.core.SolverVariable) self).definitionId = i2;
                    i3 = 0;
                    o3 = null;
                    ((api.androidx.constraintlayout.core.SolverVariable) self).computedValue = Float.intBitsToFloat(i3);
                    ((api.androidx.constraintlayout.core.SolverVariable) self).isFinalValue = i1;
                    ((api.androidx.constraintlayout.core.SolverVariable) self).isSynonym = i1;
                    ((api.androidx.constraintlayout.core.SolverVariable) self).synonym = i2;
                    ((api.androidx.constraintlayout.core.SolverVariable) self).synonymDelta = Float.intBitsToFloat(i3);
                    i2 = ((api.androidx.constraintlayout.core.SolverVariable) self).mClientEquationsCount;
                    i4 = i1;
                case 1:
                    if (i4 >= i2) { block = 3; continue; }
                case 2:
                    o5 = ((api.androidx.constraintlayout.core.SolverVariable) self).mClientEquations;
                    ((Object[]) o5)[i4] = o0;
                    i4 = i4 + 1;
                    block = 1; continue;
                case 3:
                    ((api.androidx.constraintlayout.core.SolverVariable) self).mClientEquationsCount = i1;
                    ((api.androidx.constraintlayout.core.SolverVariable) self).usageInRowCount = i1;
                    ((api.androidx.constraintlayout.core.SolverVariable) self).inGoal = i1;
                    o0 = ((api.androidx.constraintlayout.core.SolverVariable) self).goalStrengthVector;
                    api.java.util.Arrays.fill(o0, Float.intBitsToFloat(i3));
                    return;
            }
        }
    }

    /** setFinalValue(Landroidx/constraintlayout/core/LinearSystem;F)V */
    public static void setFinalValue(Object self, Object arg1, float arg2) throws Throwable {
        int bits2 = Float.floatToRawIntBits(arg2);
        Object o1 = null, o2 = null, oA2 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.androidx.constraintlayout.core.SolverVariable) self).computedValue = Float.intBitsToFloat(bits2);
                    bits2 = 1;
                    ((api.androidx.constraintlayout.core.SolverVariable) self).isFinalValue = bits2;
                    bits2 = 0;
                    oA2 = null;
                    ((api.androidx.constraintlayout.core.SolverVariable) self).isSynonym = bits2;
                    i0 = -1;
                    ((api.androidx.constraintlayout.core.SolverVariable) self).synonym = i0;
                    i1 = 0;
                    o1 = null;
                    ((api.androidx.constraintlayout.core.SolverVariable) self).synonymDelta = Float.intBitsToFloat(i1);
                    i1 = ((api.androidx.constraintlayout.core.SolverVariable) self).mClientEquationsCount;
                    ((api.androidx.constraintlayout.core.SolverVariable) self).definitionId = i0;
                    i0 = bits2;
                case 1:
                    if (i0 >= i1) { block = 3; continue; }
                case 2:
                    o2 = ((api.androidx.constraintlayout.core.SolverVariable) self).mClientEquations;
                    o2 = ((Object[]) o2)[i0];
                    ((api.androidx.constraintlayout.core.ArrayRow) o2).updateFromFinalVariable(arg1, self, bits2);
                    i0 = i0 + 1;
                    block = 1; continue;
                case 3:
                    ((api.androidx.constraintlayout.core.SolverVariable) self).mClientEquationsCount = bits2;
                    return;
            }
        }
    }

    /** setName(Ljava/lang/String;)V */
    public static void setName(Object self, Object arg1) throws Throwable {
        ((api.androidx.constraintlayout.core.SolverVariable) self).mName = arg1;
        return;
    }

    /** setSynonym(Landroidx/constraintlayout/core/LinearSystem;Landroidx/constraintlayout/core/SolverVariable;F)V */
    public static void setSynonym(Object self, Object arg1, Object arg2, float arg3) throws Throwable {
        int bits3 = Float.floatToRawIntBits(arg3);
        Object o1 = null, oA3 = null;
        int i0 = 0, iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 1;
                    ((api.androidx.constraintlayout.core.SolverVariable) self).isSynonym = i0;
                    iA2 = ((api.androidx.constraintlayout.core.SolverVariable) arg2).id;
                    ((api.androidx.constraintlayout.core.SolverVariable) self).synonym = iA2;
                    ((api.androidx.constraintlayout.core.SolverVariable) self).synonymDelta = Float.intBitsToFloat(bits3);
                    iA2 = ((api.androidx.constraintlayout.core.SolverVariable) self).mClientEquationsCount;
                    bits3 = -1;
                    ((api.androidx.constraintlayout.core.SolverVariable) self).definitionId = bits3;
                    bits3 = 0;
                    oA3 = null;
                    i0 = bits3;
                case 1:
                    if (i0 >= iA2) { block = 3; continue; }
                case 2:
                    o1 = ((api.androidx.constraintlayout.core.SolverVariable) self).mClientEquations;
                    o1 = ((Object[]) o1)[i0];
                    ((api.androidx.constraintlayout.core.ArrayRow) o1).updateFromSynonymVariable(arg1, self, bits3);
                    i0 = i0 + 1;
                    block = 1; continue;
                case 3:
                    ((api.androidx.constraintlayout.core.SolverVariable) self).mClientEquationsCount = bits3;
                    ((api.androidx.constraintlayout.core.LinearSystem) arg1).displayReadableRows();
                    return;
            }
        }
    }

    /** setType(Landroidx/constraintlayout/core/SolverVariable$Type;Ljava/lang/String;)V */
    public static void setType(Object self, Object arg1, Object arg2) throws Throwable {
        ((api.androidx.constraintlayout.core.SolverVariable) self).mType = arg1;
        return;
    }

    /** strengthsToString()Ljava/lang/String; */
    public static Object strengthsToString(Object self) throws Throwable {
        Object o0 = null, o1 = null, o6 = null, o8 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0, i8 = 0, i9 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o0).$init();
                    ((api.java.lang.StringBuilder) o0).append$2(self);
                    o1 = "[";
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    o0 = ((api.java.lang.StringBuilder) o0).$toString();
                    i1 = 0;
                    o1 = null;
                    i2 = 1;
                    i3 = i1;
                    i4 = i3;
                    i5 = i2;
                case 1:
                    o6 = ((api.androidx.constraintlayout.core.SolverVariable) self).strengthVector;
                    i6 = java.lang.reflect.Array.getLength(o6);
                    if (i3 >= i6) { block = 12; continue; }
                case 2:
                    o6 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o6).$init();
                    ((api.java.lang.StringBuilder) o6).append(o0);
                    o0 = ((api.androidx.constraintlayout.core.SolverVariable) self).strengthVector;
                    i0 = Float.floatToRawIntBits(((float[]) o0)[i3]);
                    ((api.java.lang.StringBuilder) o6).append(Float.intBitsToFloat(i0));
                    o0 = ((api.java.lang.StringBuilder) o6).$toString();
                    o6 = ((api.androidx.constraintlayout.core.SolverVariable) self).strengthVector;
                    i7 = Float.floatToRawIntBits(((float[]) o6)[i3]);
                    i8 = 0;
                    o8 = null;
                    i9 = bridge.Runtime.cmpl(Float.intBitsToFloat(i7), Float.intBitsToFloat(i8));
                    if (i9 <= 0) { block = 4; continue; }
                case 3:
                    i4 = i1;
                    block = 6; continue;
                case 4:
                    i9 = bridge.Runtime.cmpg(Float.intBitsToFloat(i7), Float.intBitsToFloat(i8));
                    if (i9 >= 0) { block = 6; continue; }
                case 5:
                    i4 = i2;
                case 6:
                    i7 = bridge.Runtime.cmpl(Float.intBitsToFloat(i7), Float.intBitsToFloat(i8));
                    if (i7 == 0) { block = 8; continue; }
                case 7:
                    i5 = i1;
                case 8:
                    i6 = java.lang.reflect.Array.getLength(o6);
                    i6 = i6 - i2;
                    if (i3 >= i6) { block = 10; continue; }
                case 9:
                    o6 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o6).$init();
                    ((api.java.lang.StringBuilder) o6).append(o0);
                    o0 = ", ";
                    ((api.java.lang.StringBuilder) o6).append(o0);
                    o0 = ((api.java.lang.StringBuilder) o6).$toString();
                    block = 11; continue;
                case 10:
                    o6 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o6).$init();
                    ((api.java.lang.StringBuilder) o6).append(o0);
                    o0 = "] ";
                    ((api.java.lang.StringBuilder) o6).append(o0);
                    o0 = ((api.java.lang.StringBuilder) o6).$toString();
                case 11:
                    i3 = i3 + 1;
                    block = 1; continue;
                case 12:
                    if (i4 == 0) { block = 14; continue; }
                case 13:
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    ((api.java.lang.StringBuilder) o1).append(o0);
                    o0 = " (-)";
                    ((api.java.lang.StringBuilder) o1).append(o0);
                    o0 = ((api.java.lang.StringBuilder) o1).$toString();
                case 14:
                    if (i5 == 0) { block = 16; continue; }
                case 15:
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    ((api.java.lang.StringBuilder) o1).append(o0);
                    o0 = " (*)";
                    ((api.java.lang.StringBuilder) o1).append(o0);
                    o0 = ((api.java.lang.StringBuilder) o1).$toString();
                case 16:
                    return o0;
            }
        }
    }

    /** toString()Ljava/lang/String; */
    public static Object $toString(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.constraintlayout.core.SolverVariable) self).mName;
                    o1 = "";
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    o0 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o0).$init();
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    o1 = ((api.androidx.constraintlayout.core.SolverVariable) self).mName;
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    o0 = ((api.java.lang.StringBuilder) o0).$toString();
                    block = 3; continue;
                case 2:
                    o0 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o0).$init();
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    i1 = ((api.androidx.constraintlayout.core.SolverVariable) self).id;
                    ((api.java.lang.StringBuilder) o0).append(i1);
                    o0 = ((api.java.lang.StringBuilder) o0).$toString();
                case 3:
                    return o0;
            }
        }
    }

    /** updateReferencesWithNewDefinition(Landroidx/constraintlayout/core/LinearSystem;Landroidx/constraintlayout/core/ArrayRow;)V */
    public static void updateReferencesWithNewDefinition(Object self, Object arg1, Object arg2) throws Throwable {
        Object o1 = null, o3 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.androidx.constraintlayout.core.SolverVariable) self).mClientEquationsCount;
                    i1 = 0;
                    o1 = null;
                    i2 = i1;
                case 1:
                    if (i2 >= i0) { block = 3; continue; }
                case 2:
                    o3 = ((api.androidx.constraintlayout.core.SolverVariable) self).mClientEquations;
                    o3 = ((Object[]) o3)[i2];
                    ((api.androidx.constraintlayout.core.ArrayRow) o3).updateFromRow(arg1, arg2, i1);
                    i2 = i2 + 1;
                    block = 1; continue;
                case 3:
                    ((api.androidx.constraintlayout.core.SolverVariable) self).mClientEquationsCount = i1;
                    return;
            }
        }
    }
}
