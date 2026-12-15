package lowered.androidx.constraintlayout.core;

/** ArrayRow.java (androidx.constraintlayout.core.ArrayRow) */
public final class ArrayRow {
    public static boolean DEBUG;
    public static boolean FULL_NEW_CHECK;
    public float constantValue;
    public boolean isSimpleDefinition;
    public boolean used;
    /** Landroidx/constraintlayout/core/SolverVariable; */
    public Object variable;
    /** Landroidx/constraintlayout/core/ArrayRow$ArrayRowVariables; */
    public Object variables;
    /** Ljava/util/ArrayList; */
    public Object variablesToUpdate;

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0;
        ((api.java.lang.Object) self).$init();
        i0 = 0;
        o0 = null;
        ((api.androidx.constraintlayout.core.ArrayRow) self).variable = o0;
        i0 = 0;
        o0 = null;
        ((api.androidx.constraintlayout.core.ArrayRow) self).constantValue = Float.intBitsToFloat(i0);
        i0 = 0;
        o0 = null;
        ((api.androidx.constraintlayout.core.ArrayRow) self).used = i0;
        o1 = api.java.util.ArrayList.$allocate();
        ((api.java.util.ArrayList) o1).$init();
        ((api.androidx.constraintlayout.core.ArrayRow) self).variablesToUpdate = o1;
        ((api.androidx.constraintlayout.core.ArrayRow) self).isSimpleDefinition = i0;
        return;
    }

    /** <init>(Landroidx/constraintlayout/core/Cache;)V */
    public static void initialize$2(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0;
        ((api.java.lang.Object) self).$init();
        i0 = 0;
        o0 = null;
        ((api.androidx.constraintlayout.core.ArrayRow) self).variable = o0;
        i0 = 0;
        o0 = null;
        ((api.androidx.constraintlayout.core.ArrayRow) self).constantValue = Float.intBitsToFloat(i0);
        i0 = 0;
        o0 = null;
        ((api.androidx.constraintlayout.core.ArrayRow) self).used = i0;
        o1 = api.java.util.ArrayList.$allocate();
        ((api.java.util.ArrayList) o1).$init();
        ((api.androidx.constraintlayout.core.ArrayRow) self).variablesToUpdate = o1;
        ((api.androidx.constraintlayout.core.ArrayRow) self).isSimpleDefinition = i0;
        o0 = api.androidx.constraintlayout.core.ArrayLinkedVariables.$allocate();
        ((api.androidx.constraintlayout.core.ArrayLinkedVariables) o0).$init(self, arg1);
        ((api.androidx.constraintlayout.core.ArrayRow) self).variables = o0;
        return;
    }

    /** isNew(Landroidx/constraintlayout/core/SolverVariable;Landroidx/constraintlayout/core/LinearSystem;)Z */
    public static int isNew(Object self, Object arg1, Object arg2) throws Throwable {
        int iA1 = 0, iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    iA1 = ((api.androidx.constraintlayout.core.SolverVariable) arg1).usageInRowCount;
                    iA2 = 1;
                    if (iA1 > iA2) { block = 2; continue; }
                case 1:
                    block = 3; continue;
                case 2:
                    iA2 = 0;
                    arg2 = null;
                case 3:
                    return iA2;
            }
        }
    }

    /** pickPivotInVariables([ZLandroidx/constraintlayout/core/SolverVariable;)Landroidx/constraintlayout/core/SolverVariable; */
    public static Object pickPivotInVariables(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o5 = null, o6 = null, o7 = null, o8 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.constraintlayout.core.ArrayRow) self).variables;
                    i0 = ((api.androidx.constraintlayout.core.ArrayRow$ArrayRowVariables) o0).getCurrentSize();
                    i1 = 0;
                    o1 = null;
                    i2 = 0;
                    o2 = null;
                    i3 = 0;
                    o3 = null;
                    i4 = i1;
                case 1:
                    if (i3 >= i0) { block = 11; continue; }
                case 2:
                    o5 = ((api.androidx.constraintlayout.core.ArrayRow) self).variables;
                    i5 = Float.floatToRawIntBits(((api.androidx.constraintlayout.core.ArrayRow$ArrayRowVariables) o5).getVariableValue(i3));
                    i6 = bridge.Runtime.cmpg(Float.intBitsToFloat(i5), Float.intBitsToFloat(i1));
                    if (i6 >= 0) { block = 10; continue; }
                case 3:
                    o6 = ((api.androidx.constraintlayout.core.ArrayRow) self).variables;
                    o6 = ((api.androidx.constraintlayout.core.ArrayRow$ArrayRowVariables) o6).getVariable(i3);
                    if (arg1 == null) { block = 5; continue; }
                case 4:
                    i7 = ((api.androidx.constraintlayout.core.SolverVariable) o6).id;
                    i7 = ((byte[]) arg1)[i7];
                    if (i7 != 0) { block = 10; continue; }
                case 5:
                    if (o6 == arg2) { block = 10; continue; }
                case 6:
                    o7 = ((api.androidx.constraintlayout.core.SolverVariable) o6).mType;
                    o8 = api.androidx.constraintlayout.core.SolverVariable$Type.SLACK;
                    if (o7 == o8) { block = 8; continue; }
                case 7:
                    o8 = api.androidx.constraintlayout.core.SolverVariable$Type.ERROR;
                    if (o7 != o8) { block = 10; continue; }
                case 8:
                    i7 = bridge.Runtime.cmpg(Float.intBitsToFloat(i5), Float.intBitsToFloat(i4));
                    if (i7 >= 0) { block = 10; continue; }
                case 9:
                    i4 = i5;
                    o2 = o6;
                case 10:
                    i3 = i3 + 1;
                    block = 1; continue;
                case 11:
                    return o2;
            }
        }
    }

    /** addError(Landroidx/constraintlayout/core/LinearSystem;I)Landroidx/constraintlayout/core/ArrayRow; */
    public static Object addError(Object self, Object arg1, int arg2) throws Throwable {
        Object o0 = null, o1 = null;
        int i2 = 0;
        o0 = ((api.androidx.constraintlayout.core.ArrayRow) self).variables;
        o1 = "ep";
        o1 = ((api.androidx.constraintlayout.core.LinearSystem) arg1).createErrorVariable(arg2, o1);
        i2 = 0x3f800000;
        ((api.androidx.constraintlayout.core.ArrayRow$ArrayRowVariables) o0).put(o1, Float.intBitsToFloat(i2));
        o0 = ((api.androidx.constraintlayout.core.ArrayRow) self).variables;
        o1 = "em";
        arg1 = ((api.androidx.constraintlayout.core.LinearSystem) arg1).createErrorVariable(arg2, o1);
        arg2 = -1082130432;
        ((api.androidx.constraintlayout.core.ArrayRow$ArrayRowVariables) o0).put(arg1, Float.intBitsToFloat(arg2));
        return self;
    }

    /** addError(Landroidx/constraintlayout/core/SolverVariable;)V */
    public static void addError$2(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.androidx.constraintlayout.core.SolverVariable) arg1).strength;
                    i1 = 1;
                    i2 = 0x3f800000;
                    if (i0 != i1) { block = 2; continue; }
                case 1:
                    block = 10; continue;
                case 2:
                    i1 = 2;
                    if (i0 != i1) { block = 4; continue; }
                case 3:
                    i2 = 0x447a0000;
                    block = 10; continue;
                case 4:
                    i1 = 3;
                    if (i0 != i1) { block = 6; continue; }
                case 5:
                    i2 = 0x49742400;
                    block = 10; continue;
                case 6:
                    i1 = 4;
                    if (i0 != i1) { block = 8; continue; }
                case 7:
                    i2 = 0x4e6e6b28;
                    block = 10; continue;
                case 8:
                    i1 = 5;
                    if (i0 != i1) { block = 10; continue; }
                case 9:
                    i2 = 0x5368d4a5;
                case 10:
                    o0 = ((api.androidx.constraintlayout.core.ArrayRow) self).variables;
                    ((api.androidx.constraintlayout.core.ArrayRow$ArrayRowVariables) o0).put(arg1, Float.intBitsToFloat(i2));
                    return;
            }
        }
    }

    /** addSingleError(Landroidx/constraintlayout/core/SolverVariable;I)Landroidx/constraintlayout/core/ArrayRow; */
    public static Object addSingleError(Object self, Object arg1, int arg2) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.constraintlayout.core.ArrayRow) self).variables;
        arg2 = Float.floatToRawIntBits((float) arg2);
        ((api.androidx.constraintlayout.core.ArrayRow$ArrayRowVariables) o0).put(arg1, Float.intBitsToFloat(arg2));
        return self;
    }

    /** chooseSubject(Landroidx/constraintlayout/core/LinearSystem;)Z */
    public static int chooseSubject(Object self, Object arg1) throws Throwable {
        Object o1 = null;
        int i0 = 0, i1 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg1 = ((api.androidx.constraintlayout.core.ArrayRow) self).chooseSubjectInVariables(arg1);
                    i0 = 1;
                    if (arg1 != null) { block = 2; continue; }
                case 1:
                    iA1 = i0;
                    block = 3; continue;
                case 2:
                    ((api.androidx.constraintlayout.core.ArrayRow) self).pivot(arg1);
                    iA1 = 0;
                    arg1 = null;
                case 3:
                    o1 = ((api.androidx.constraintlayout.core.ArrayRow) self).variables;
                    i1 = ((api.androidx.constraintlayout.core.ArrayRow$ArrayRowVariables) o1).getCurrentSize();
                    if (i1 != 0) { block = 5; continue; }
                case 4:
                    ((api.androidx.constraintlayout.core.ArrayRow) self).isSimpleDefinition = i0;
                case 5:
                    return iA1;
            }
        }
    }

    /** chooseSubjectInVariables(Landroidx/constraintlayout/core/LinearSystem;)Landroidx/constraintlayout/core/SolverVariable; */
    public static Object chooseSubjectInVariables(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o9 = null, o10 = null, o11 = null, o12 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0, i8 = 0, i9 = 0, i11 = 0, i13 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.constraintlayout.core.ArrayRow) self).variables;
                    i0 = ((api.androidx.constraintlayout.core.ArrayRow$ArrayRowVariables) o0).getCurrentSize();
                    i1 = 0;
                    o1 = null;
                    i2 = 0;
                    o2 = null;
                    i3 = 0;
                    o3 = null;
                    i7 = i2;
                    i8 = i7;
                    i4 = i3;
                    i5 = i4;
                    i6 = i5;
                    o3 = o1;
                case 1:
                    if (i4 >= i0) { block = 22; continue; }
                case 2:
                    o9 = ((api.androidx.constraintlayout.core.ArrayRow) self).variables;
                    i9 = Float.floatToRawIntBits(((api.androidx.constraintlayout.core.ArrayRow$ArrayRowVariables) o9).getVariableValue(i4));
                    o10 = ((api.androidx.constraintlayout.core.ArrayRow) self).variables;
                    o10 = ((api.androidx.constraintlayout.core.ArrayRow$ArrayRowVariables) o10).getVariable(i4);
                    o11 = ((api.androidx.constraintlayout.core.SolverVariable) o10).mType;
                    o12 = api.androidx.constraintlayout.core.SolverVariable$Type.UNRESTRICTED;
                    i13 = 1;
                    if (o11 != o12) { block = 11; continue; }
                case 3:
                    if (o1 != null) { block = 6; continue; }
                case 4:
                    i1 = ((api.androidx.constraintlayout.core.ArrayRow) self).isNew(o10, arg1);
                case 5:
                    i5 = i1;
                    i7 = i9;
                    o1 = o10;
                    block = 21; continue;
                case 6:
                    i11 = bridge.Runtime.cmpl(Float.intBitsToFloat(i7), Float.intBitsToFloat(i9));
                    if (i11 <= 0) { block = 8; continue; }
                case 7:
                    i1 = ((api.androidx.constraintlayout.core.ArrayRow) self).isNew(o10, arg1);
                    block = 5; continue;
                case 8:
                    if (i5 != 0) { block = 21; continue; }
                case 9:
                    i11 = ((api.androidx.constraintlayout.core.ArrayRow) self).isNew(o10, arg1);
                    if (i11 == 0) { block = 21; continue; }
                case 10:
                    i7 = i9;
                    o1 = o10;
                    i5 = i13;
                    block = 21; continue;
                case 11:
                    if (o1 != null) { block = 21; continue; }
                case 12:
                    i11 = bridge.Runtime.cmpg(Float.intBitsToFloat(i9), Float.intBitsToFloat(i2));
                    if (i11 >= 0) { block = 21; continue; }
                case 13:
                    if (o3 != null) { block = 16; continue; }
                case 14:
                    i3 = ((api.androidx.constraintlayout.core.ArrayRow) self).isNew(o10, arg1);
                case 15:
                    i6 = i3;
                    i8 = i9;
                    o3 = o10;
                    block = 21; continue;
                case 16:
                    i11 = bridge.Runtime.cmpl(Float.intBitsToFloat(i8), Float.intBitsToFloat(i9));
                    if (i11 <= 0) { block = 18; continue; }
                case 17:
                    i3 = ((api.androidx.constraintlayout.core.ArrayRow) self).isNew(o10, arg1);
                    block = 15; continue;
                case 18:
                    if (i6 != 0) { block = 21; continue; }
                case 19:
                    i11 = ((api.androidx.constraintlayout.core.ArrayRow) self).isNew(o10, arg1);
                    if (i11 == 0) { block = 21; continue; }
                case 20:
                    i8 = i9;
                    o3 = o10;
                    i6 = i13;
                case 21:
                    i4 = i4 + 1;
                    block = 1; continue;
                case 22:
                    if (o1 == null) { block = 24; continue; }
                case 23:
                    return o1;
                case 24:
                    return o3;
            }
        }
    }

    /** clear()V */
    public static void clear(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = ((api.androidx.constraintlayout.core.ArrayRow) self).variables;
        ((api.androidx.constraintlayout.core.ArrayRow$ArrayRowVariables) o0).clear();
        i0 = 0;
        o0 = null;
        ((api.androidx.constraintlayout.core.ArrayRow) self).variable = o0;
        i0 = 0;
        o0 = null;
        ((api.androidx.constraintlayout.core.ArrayRow) self).constantValue = Float.intBitsToFloat(i0);
        return;
    }

    /** createRowCentering(Landroidx/constraintlayout/core/SolverVariable;Landroidx/constraintlayout/core/SolverVariable;IFLandroidx/constraintlayout/core/SolverVariable;Landroidx/constraintlayout/core/SolverVariable;I)Landroidx/constraintlayout/core/ArrayRow; */
    public static Object createRowCentering(Object self, Object arg1, Object arg2, int arg3, float arg4, Object arg5, Object arg6, int arg7) throws Throwable {
        int bits4 = Float.floatToRawIntBits(arg4);
        Object o1 = null, oA3 = null, oA4 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, iA1 = 0, iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 0x3f800000;
                    if (arg2 != arg5) { block = 2; continue; }
                case 1:
                    oA3 = ((api.androidx.constraintlayout.core.ArrayRow) self).variables;
                    ((api.androidx.constraintlayout.core.ArrayRow$ArrayRowVariables) oA3).put(arg1, Float.intBitsToFloat(i0));
                    arg1 = ((api.androidx.constraintlayout.core.ArrayRow) self).variables;
                    ((api.androidx.constraintlayout.core.ArrayRow$ArrayRowVariables) arg1).put(arg6, Float.intBitsToFloat(i0));
                    arg1 = ((api.androidx.constraintlayout.core.ArrayRow) self).variables;
                    arg3 = -1073741824;
                    ((api.androidx.constraintlayout.core.ArrayRow$ArrayRowVariables) arg1).put(arg2, Float.intBitsToFloat(arg3));
                    return self;
                case 2:
                    i1 = 0x3f000000;
                    i1 = bridge.Runtime.cmpl(Float.intBitsToFloat(bits4), Float.intBitsToFloat(i1));
                    i2 = -1082130432;
                    if (i1 != 0) { block = 6; continue; }
                case 3:
                    oA4 = ((api.androidx.constraintlayout.core.ArrayRow) self).variables;
                    ((api.androidx.constraintlayout.core.ArrayRow$ArrayRowVariables) oA4).put(arg1, Float.intBitsToFloat(i0));
                    arg1 = ((api.androidx.constraintlayout.core.ArrayRow) self).variables;
                    ((api.androidx.constraintlayout.core.ArrayRow$ArrayRowVariables) arg1).put(arg2, Float.intBitsToFloat(i2));
                    arg1 = ((api.androidx.constraintlayout.core.ArrayRow) self).variables;
                    ((api.androidx.constraintlayout.core.ArrayRow$ArrayRowVariables) arg1).put(arg5, Float.intBitsToFloat(i2));
                    arg1 = ((api.androidx.constraintlayout.core.ArrayRow) self).variables;
                    ((api.androidx.constraintlayout.core.ArrayRow$ArrayRowVariables) arg1).put(arg6, Float.intBitsToFloat(i0));
                    if (arg3 > 0) { block = 5; continue; }
                case 4:
                    if (arg7 <= 0) { block = 13; continue; }
                case 5:
                    iA1 = -arg3;
                    iA1 = iA1 + arg7;
                    iA1 = Float.floatToRawIntBits((float) iA1);
                    ((api.androidx.constraintlayout.core.ArrayRow) self).constantValue = Float.intBitsToFloat(iA1);
                    block = 13; continue;
                case 6:
                    i1 = 0;
                    o1 = null;
                    i1 = bridge.Runtime.cmpg(Float.intBitsToFloat(bits4), Float.intBitsToFloat(i1));
                    if (i1 > 0) { block = 8; continue; }
                case 7:
                    oA4 = ((api.androidx.constraintlayout.core.ArrayRow) self).variables;
                    ((api.androidx.constraintlayout.core.ArrayRow$ArrayRowVariables) oA4).put(arg1, Float.intBitsToFloat(i2));
                    arg1 = ((api.androidx.constraintlayout.core.ArrayRow) self).variables;
                    ((api.androidx.constraintlayout.core.ArrayRow$ArrayRowVariables) arg1).put(arg2, Float.intBitsToFloat(i0));
                    iA1 = Float.floatToRawIntBits((float) arg3);
                    ((api.androidx.constraintlayout.core.ArrayRow) self).constantValue = Float.intBitsToFloat(iA1);
                    block = 13; continue;
                case 8:
                    i1 = bridge.Runtime.cmpl(Float.intBitsToFloat(bits4), Float.intBitsToFloat(i0));
                    if (i1 < 0) { block = 10; continue; }
                case 9:
                    arg1 = ((api.androidx.constraintlayout.core.ArrayRow) self).variables;
                    ((api.androidx.constraintlayout.core.ArrayRow$ArrayRowVariables) arg1).put(arg6, Float.intBitsToFloat(i2));
                    arg1 = ((api.androidx.constraintlayout.core.ArrayRow) self).variables;
                    ((api.androidx.constraintlayout.core.ArrayRow$ArrayRowVariables) arg1).put(arg5, Float.intBitsToFloat(i0));
                    iA1 = -arg7;
                    iA1 = Float.floatToRawIntBits((float) iA1);
                    ((api.androidx.constraintlayout.core.ArrayRow) self).constantValue = Float.intBitsToFloat(iA1);
                    block = 13; continue;
                case 10:
                    o1 = ((api.androidx.constraintlayout.core.ArrayRow) self).variables;
                    i3 = Float.floatToRawIntBits(Float.intBitsToFloat(i0) - Float.intBitsToFloat(bits4));
                    i4 = Float.floatToRawIntBits(Float.intBitsToFloat(i3) * Float.intBitsToFloat(i0));
                    ((api.androidx.constraintlayout.core.ArrayRow$ArrayRowVariables) o1).put(arg1, Float.intBitsToFloat(i4));
                    arg1 = ((api.androidx.constraintlayout.core.ArrayRow) self).variables;
                    i1 = Float.floatToRawIntBits(Float.intBitsToFloat(i3) * Float.intBitsToFloat(i2));
                    ((api.androidx.constraintlayout.core.ArrayRow$ArrayRowVariables) arg1).put(arg2, Float.intBitsToFloat(i1));
                    arg1 = ((api.androidx.constraintlayout.core.ArrayRow) self).variables;
                    i2 = Float.floatToRawIntBits(Float.intBitsToFloat(i2) * Float.intBitsToFloat(bits4));
                    ((api.androidx.constraintlayout.core.ArrayRow$ArrayRowVariables) arg1).put(arg5, Float.intBitsToFloat(i2));
                    arg1 = ((api.androidx.constraintlayout.core.ArrayRow) self).variables;
                    i0 = Float.floatToRawIntBits(Float.intBitsToFloat(i0) * Float.intBitsToFloat(bits4));
                    ((api.androidx.constraintlayout.core.ArrayRow$ArrayRowVariables) arg1).put(arg6, Float.intBitsToFloat(i0));
                    if (arg3 > 0) { block = 12; continue; }
                case 11:
                    if (arg7 <= 0) { block = 13; continue; }
                case 12:
                    iA1 = -arg3;
                    iA1 = Float.floatToRawIntBits((float) iA1);
                    iA1 = Float.floatToRawIntBits(Float.intBitsToFloat(iA1) * Float.intBitsToFloat(i3));
                    iA2 = Float.floatToRawIntBits((float) arg7);
                    iA2 = Float.floatToRawIntBits(Float.intBitsToFloat(iA2) * Float.intBitsToFloat(bits4));
                    iA1 = Float.floatToRawIntBits(Float.intBitsToFloat(iA1) + Float.intBitsToFloat(iA2));
                    ((api.androidx.constraintlayout.core.ArrayRow) self).constantValue = Float.intBitsToFloat(iA1);
                case 13:
                    return self;
            }
        }
    }

    /** createRowDefinition(Landroidx/constraintlayout/core/SolverVariable;I)Landroidx/constraintlayout/core/ArrayRow; */
    public static Object createRowDefinition(Object self, Object arg1, int arg2) throws Throwable {
        int iA1 = 0;
        ((api.androidx.constraintlayout.core.ArrayRow) self).variable = arg1;
        arg2 = Float.floatToRawIntBits((float) arg2);
        ((api.androidx.constraintlayout.core.SolverVariable) arg1).computedValue = Float.intBitsToFloat(arg2);
        ((api.androidx.constraintlayout.core.ArrayRow) self).constantValue = Float.intBitsToFloat(arg2);
        iA1 = 1;
        ((api.androidx.constraintlayout.core.ArrayRow) self).isSimpleDefinition = iA1;
        return self;
    }

    /** createRowDimensionPercent(Landroidx/constraintlayout/core/SolverVariable;Landroidx/constraintlayout/core/SolverVariable;F)Landroidx/constraintlayout/core/ArrayRow; */
    public static Object createRowDimensionPercent(Object self, Object arg1, Object arg2, float arg3) throws Throwable {
        int bits3 = Float.floatToRawIntBits(arg3);
        Object o0 = null;
        int i1 = 0;
        o0 = ((api.androidx.constraintlayout.core.ArrayRow) self).variables;
        i1 = -1082130432;
        ((api.androidx.constraintlayout.core.ArrayRow$ArrayRowVariables) o0).put(arg1, Float.intBitsToFloat(i1));
        arg1 = ((api.androidx.constraintlayout.core.ArrayRow) self).variables;
        ((api.androidx.constraintlayout.core.ArrayRow$ArrayRowVariables) arg1).put(arg2, Float.intBitsToFloat(bits3));
        return self;
    }

    /** createRowDimensionRatio(Landroidx/constraintlayout/core/SolverVariable;Landroidx/constraintlayout/core/SolverVariable;Landroidx/constraintlayout/core/SolverVariable;Landroidx/constraintlayout/core/SolverVariable;F)Landroidx/constraintlayout/core/ArrayRow; */
    public static Object createRowDimensionRatio(Object self, Object arg1, Object arg2, Object arg3, Object arg4, float arg5) throws Throwable {
        int bits5 = Float.floatToRawIntBits(arg5);
        Object o0 = null;
        int i0 = 0, i1 = 0, iA2 = 0;
        o0 = ((api.androidx.constraintlayout.core.ArrayRow) self).variables;
        i1 = -1082130432;
        ((api.androidx.constraintlayout.core.ArrayRow$ArrayRowVariables) o0).put(arg1, Float.intBitsToFloat(i1));
        arg1 = ((api.androidx.constraintlayout.core.ArrayRow) self).variables;
        i0 = 0x3f800000;
        ((api.androidx.constraintlayout.core.ArrayRow$ArrayRowVariables) arg1).put(arg2, Float.intBitsToFloat(i0));
        arg1 = ((api.androidx.constraintlayout.core.ArrayRow) self).variables;
        ((api.androidx.constraintlayout.core.ArrayRow$ArrayRowVariables) arg1).put(arg3, Float.intBitsToFloat(bits5));
        arg1 = ((api.androidx.constraintlayout.core.ArrayRow) self).variables;
        iA2 = Float.floatToRawIntBits(-Float.intBitsToFloat(bits5));
        ((api.androidx.constraintlayout.core.ArrayRow$ArrayRowVariables) arg1).put(arg4, Float.intBitsToFloat(iA2));
        return self;
    }

    /** createRowEqualDimension(FFFLandroidx/constraintlayout/core/SolverVariable;ILandroidx/constraintlayout/core/SolverVariable;ILandroidx/constraintlayout/core/SolverVariable;ILandroidx/constraintlayout/core/SolverVariable;I)Landroidx/constraintlayout/core/ArrayRow; */
    public static Object createRowEqualDimension(Object self, float arg1, float arg2, float arg3, Object arg4, int arg5, Object arg6, int arg7, Object arg8, int arg9, Object arg10, int arg11) throws Throwable {
        int bits1 = Float.floatToRawIntBits(arg1);
        int bits2 = Float.floatToRawIntBits(arg2);
        int bits3 = Float.floatToRawIntBits(arg3);
        Object o0 = null, oA1 = null, oA2 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 0;
                    o0 = null;
                    i0 = bridge.Runtime.cmpl(Float.intBitsToFloat(bits2), Float.intBitsToFloat(i0));
                    i1 = -1082130432;
                    i2 = 0x3f800000;
                    if (i0 == 0) { block = 4; continue; }
                case 1:
                    i0 = bridge.Runtime.cmpl(Float.intBitsToFloat(bits1), Float.intBitsToFloat(bits3));
                    if (i0 != 0) { block = 3; continue; }
                case 2:
                    block = 4; continue;
                case 3:
                    bits1 = Float.floatToRawIntBits(Float.intBitsToFloat(bits1) / Float.intBitsToFloat(bits2));
                    bits3 = Float.floatToRawIntBits(Float.intBitsToFloat(bits3) / Float.intBitsToFloat(bits2));
                    bits1 = Float.floatToRawIntBits(Float.intBitsToFloat(bits1) / Float.intBitsToFloat(bits3));
                    bits2 = -arg5;
                    bits2 = bits2 - arg7;
                    bits2 = Float.floatToRawIntBits((float) bits2);
                    bits3 = Float.floatToRawIntBits((float) arg9);
                    bits3 = Float.floatToRawIntBits(Float.intBitsToFloat(bits3) * Float.intBitsToFloat(bits1));
                    bits2 = Float.floatToRawIntBits(Float.intBitsToFloat(bits2) + Float.intBitsToFloat(bits3));
                    bits3 = Float.floatToRawIntBits((float) arg11);
                    bits3 = Float.floatToRawIntBits(Float.intBitsToFloat(bits3) * Float.intBitsToFloat(bits1));
                    bits2 = Float.floatToRawIntBits(Float.intBitsToFloat(bits2) + Float.intBitsToFloat(bits3));
                    ((api.androidx.constraintlayout.core.ArrayRow) self).constantValue = Float.intBitsToFloat(bits2);
                    oA2 = ((api.androidx.constraintlayout.core.ArrayRow) self).variables;
                    ((api.androidx.constraintlayout.core.ArrayRow$ArrayRowVariables) oA2).put(arg4, Float.intBitsToFloat(i2));
                    oA2 = ((api.androidx.constraintlayout.core.ArrayRow) self).variables;
                    ((api.androidx.constraintlayout.core.ArrayRow$ArrayRowVariables) oA2).put(arg6, Float.intBitsToFloat(i1));
                    oA2 = ((api.androidx.constraintlayout.core.ArrayRow) self).variables;
                    ((api.androidx.constraintlayout.core.ArrayRow$ArrayRowVariables) oA2).put(arg10, Float.intBitsToFloat(bits1));
                    oA2 = ((api.androidx.constraintlayout.core.ArrayRow) self).variables;
                    bits1 = Float.floatToRawIntBits(-Float.intBitsToFloat(bits1));
                    ((api.androidx.constraintlayout.core.ArrayRow$ArrayRowVariables) oA2).put(arg8, Float.intBitsToFloat(bits1));
                    block = 5; continue;
                case 4:
                    bits1 = -arg5;
                    bits1 = bits1 - arg7;
                    bits1 = bits1 + arg9;
                    bits1 = bits1 + arg11;
                    bits1 = Float.floatToRawIntBits((float) bits1);
                    ((api.androidx.constraintlayout.core.ArrayRow) self).constantValue = Float.intBitsToFloat(bits1);
                    oA1 = ((api.androidx.constraintlayout.core.ArrayRow) self).variables;
                    ((api.androidx.constraintlayout.core.ArrayRow$ArrayRowVariables) oA1).put(arg4, Float.intBitsToFloat(i2));
                    oA1 = ((api.androidx.constraintlayout.core.ArrayRow) self).variables;
                    ((api.androidx.constraintlayout.core.ArrayRow$ArrayRowVariables) oA1).put(arg6, Float.intBitsToFloat(i1));
                    oA1 = ((api.androidx.constraintlayout.core.ArrayRow) self).variables;
                    ((api.androidx.constraintlayout.core.ArrayRow$ArrayRowVariables) oA1).put(arg10, Float.intBitsToFloat(i2));
                    oA1 = ((api.androidx.constraintlayout.core.ArrayRow) self).variables;
                    ((api.androidx.constraintlayout.core.ArrayRow$ArrayRowVariables) oA1).put(arg8, Float.intBitsToFloat(i1));
                case 5:
                    return self;
            }
        }
    }

    /** createRowEqualMatchDimensions(FFFLandroidx/constraintlayout/core/SolverVariable;Landroidx/constraintlayout/core/SolverVariable;Landroidx/constraintlayout/core/SolverVariable;Landroidx/constraintlayout/core/SolverVariable;)Landroidx/constraintlayout/core/ArrayRow; */
    public static Object createRowEqualMatchDimensions(Object self, float arg1, float arg2, float arg3, Object arg4, Object arg5, Object arg6, Object arg7) throws Throwable {
        int bits1 = Float.floatToRawIntBits(arg1);
        int bits2 = Float.floatToRawIntBits(arg2);
        int bits3 = Float.floatToRawIntBits(arg3);
        Object o0 = null, oA1 = null, oA2 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 0;
                    o0 = null;
                    ((api.androidx.constraintlayout.core.ArrayRow) self).constantValue = Float.intBitsToFloat(i0);
                    i1 = bridge.Runtime.cmpl(Float.intBitsToFloat(bits2), Float.intBitsToFloat(i0));
                    i2 = -1082130432;
                    i3 = 0x3f800000;
                    if (i1 == 0) { block = 8; continue; }
                case 1:
                    i1 = bridge.Runtime.cmpl(Float.intBitsToFloat(bits1), Float.intBitsToFloat(bits3));
                    if (i1 != 0) { block = 3; continue; }
                case 2:
                    block = 8; continue;
                case 3:
                    i1 = bridge.Runtime.cmpl(Float.intBitsToFloat(bits1), Float.intBitsToFloat(i0));
                    if (i1 != 0) { block = 5; continue; }
                case 4:
                    oA1 = ((api.androidx.constraintlayout.core.ArrayRow) self).variables;
                    ((api.androidx.constraintlayout.core.ArrayRow$ArrayRowVariables) oA1).put(arg4, Float.intBitsToFloat(i3));
                    oA1 = ((api.androidx.constraintlayout.core.ArrayRow) self).variables;
                    ((api.androidx.constraintlayout.core.ArrayRow$ArrayRowVariables) oA1).put(arg5, Float.intBitsToFloat(i2));
                    block = 9; continue;
                case 5:
                    i0 = bridge.Runtime.cmpl(Float.intBitsToFloat(bits3), Float.intBitsToFloat(i0));
                    if (i0 != 0) { block = 7; continue; }
                case 6:
                    oA1 = ((api.androidx.constraintlayout.core.ArrayRow) self).variables;
                    ((api.androidx.constraintlayout.core.ArrayRow$ArrayRowVariables) oA1).put(arg6, Float.intBitsToFloat(i3));
                    oA1 = ((api.androidx.constraintlayout.core.ArrayRow) self).variables;
                    ((api.androidx.constraintlayout.core.ArrayRow$ArrayRowVariables) oA1).put(arg7, Float.intBitsToFloat(i2));
                    block = 9; continue;
                case 7:
                    bits1 = Float.floatToRawIntBits(Float.intBitsToFloat(bits1) / Float.intBitsToFloat(bits2));
                    bits3 = Float.floatToRawIntBits(Float.intBitsToFloat(bits3) / Float.intBitsToFloat(bits2));
                    bits1 = Float.floatToRawIntBits(Float.intBitsToFloat(bits1) / Float.intBitsToFloat(bits3));
                    oA2 = ((api.androidx.constraintlayout.core.ArrayRow) self).variables;
                    ((api.androidx.constraintlayout.core.ArrayRow$ArrayRowVariables) oA2).put(arg4, Float.intBitsToFloat(i3));
                    oA2 = ((api.androidx.constraintlayout.core.ArrayRow) self).variables;
                    ((api.androidx.constraintlayout.core.ArrayRow$ArrayRowVariables) oA2).put(arg5, Float.intBitsToFloat(i2));
                    oA2 = ((api.androidx.constraintlayout.core.ArrayRow) self).variables;
                    ((api.androidx.constraintlayout.core.ArrayRow$ArrayRowVariables) oA2).put(arg7, Float.intBitsToFloat(bits1));
                    oA2 = ((api.androidx.constraintlayout.core.ArrayRow) self).variables;
                    bits1 = Float.floatToRawIntBits(-Float.intBitsToFloat(bits1));
                    ((api.androidx.constraintlayout.core.ArrayRow$ArrayRowVariables) oA2).put(arg6, Float.intBitsToFloat(bits1));
                    block = 9; continue;
                case 8:
                    oA1 = ((api.androidx.constraintlayout.core.ArrayRow) self).variables;
                    ((api.androidx.constraintlayout.core.ArrayRow$ArrayRowVariables) oA1).put(arg4, Float.intBitsToFloat(i3));
                    oA1 = ((api.androidx.constraintlayout.core.ArrayRow) self).variables;
                    ((api.androidx.constraintlayout.core.ArrayRow$ArrayRowVariables) oA1).put(arg5, Float.intBitsToFloat(i2));
                    oA1 = ((api.androidx.constraintlayout.core.ArrayRow) self).variables;
                    ((api.androidx.constraintlayout.core.ArrayRow$ArrayRowVariables) oA1).put(arg7, Float.intBitsToFloat(i3));
                    oA1 = ((api.androidx.constraintlayout.core.ArrayRow) self).variables;
                    ((api.androidx.constraintlayout.core.ArrayRow$ArrayRowVariables) oA1).put(arg6, Float.intBitsToFloat(i2));
                case 9:
                    return self;
            }
        }
    }

    /** createRowEquals(Landroidx/constraintlayout/core/SolverVariable;I)Landroidx/constraintlayout/core/ArrayRow; */
    public static Object createRowEquals(Object self, Object arg1, int arg2) throws Throwable {
        Object oA2 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg2 >= 0) { block = 2; continue; }
                case 1:
                    arg2 = arg2 * -1;
                    arg2 = Float.floatToRawIntBits((float) arg2);
                    ((api.androidx.constraintlayout.core.ArrayRow) self).constantValue = Float.intBitsToFloat(arg2);
                    oA2 = ((api.androidx.constraintlayout.core.ArrayRow) self).variables;
                    i0 = 0x3f800000;
                    ((api.androidx.constraintlayout.core.ArrayRow$ArrayRowVariables) oA2).put(arg1, Float.intBitsToFloat(i0));
                    block = 3; continue;
                case 2:
                    arg2 = Float.floatToRawIntBits((float) arg2);
                    ((api.androidx.constraintlayout.core.ArrayRow) self).constantValue = Float.intBitsToFloat(arg2);
                    oA2 = ((api.androidx.constraintlayout.core.ArrayRow) self).variables;
                    i0 = -1082130432;
                    ((api.androidx.constraintlayout.core.ArrayRow$ArrayRowVariables) oA2).put(arg1, Float.intBitsToFloat(i0));
                case 3:
                    return self;
            }
        }
    }

    /** createRowEquals(Landroidx/constraintlayout/core/SolverVariable;Landroidx/constraintlayout/core/SolverVariable;I)Landroidx/constraintlayout/core/ArrayRow; */
    public static Object createRowEquals$2(Object self, Object arg1, Object arg2, int arg3) throws Throwable {
        Object o2 = null, oA3 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 0x3f800000;
                    i1 = -1082130432;
                    if (arg3 == 0) { block = 7; continue; }
                case 1:
                    if (arg3 >= 0) { block = 3; continue; }
                case 2:
                    arg3 = arg3 * -1;
                    i2 = 1;
                    block = 4; continue;
                case 3:
                    i2 = 0;
                    o2 = null;
                case 4:
                    arg3 = Float.floatToRawIntBits((float) arg3);
                    ((api.androidx.constraintlayout.core.ArrayRow) self).constantValue = Float.intBitsToFloat(arg3);
                    if (i2 != 0) { block = 6; continue; }
                case 5:
                    block = 7; continue;
                case 6:
                    oA3 = ((api.androidx.constraintlayout.core.ArrayRow) self).variables;
                    ((api.androidx.constraintlayout.core.ArrayRow$ArrayRowVariables) oA3).put(arg1, Float.intBitsToFloat(i0));
                    arg1 = ((api.androidx.constraintlayout.core.ArrayRow) self).variables;
                    ((api.androidx.constraintlayout.core.ArrayRow$ArrayRowVariables) arg1).put(arg2, Float.intBitsToFloat(i1));
                    block = 8; continue;
                case 7:
                    oA3 = ((api.androidx.constraintlayout.core.ArrayRow) self).variables;
                    ((api.androidx.constraintlayout.core.ArrayRow$ArrayRowVariables) oA3).put(arg1, Float.intBitsToFloat(i1));
                    arg1 = ((api.androidx.constraintlayout.core.ArrayRow) self).variables;
                    ((api.androidx.constraintlayout.core.ArrayRow$ArrayRowVariables) arg1).put(arg2, Float.intBitsToFloat(i0));
                case 8:
                    return self;
            }
        }
    }

    /** createRowGreaterThan(Landroidx/constraintlayout/core/SolverVariable;ILandroidx/constraintlayout/core/SolverVariable;)Landroidx/constraintlayout/core/ArrayRow; */
    public static Object createRowGreaterThan(Object self, Object arg1, int arg2, Object arg3) throws Throwable {
        Object oA2 = null;
        int iA3 = 0;
        arg2 = Float.floatToRawIntBits((float) arg2);
        ((api.androidx.constraintlayout.core.ArrayRow) self).constantValue = Float.intBitsToFloat(arg2);
        oA2 = ((api.androidx.constraintlayout.core.ArrayRow) self).variables;
        iA3 = -1082130432;
        ((api.androidx.constraintlayout.core.ArrayRow$ArrayRowVariables) oA2).put(arg1, Float.intBitsToFloat(iA3));
        return self;
    }

    /** createRowGreaterThan(Landroidx/constraintlayout/core/SolverVariable;Landroidx/constraintlayout/core/SolverVariable;Landroidx/constraintlayout/core/SolverVariable;I)Landroidx/constraintlayout/core/ArrayRow; */
    public static Object createRowGreaterThan$2(Object self, Object arg1, Object arg2, Object arg3, int arg4) throws Throwable {
        Object o2 = null, oA4 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 0x3f800000;
                    i1 = -1082130432;
                    if (arg4 == 0) { block = 7; continue; }
                case 1:
                    if (arg4 >= 0) { block = 3; continue; }
                case 2:
                    arg4 = arg4 * -1;
                    i2 = 1;
                    block = 4; continue;
                case 3:
                    i2 = 0;
                    o2 = null;
                case 4:
                    arg4 = Float.floatToRawIntBits((float) arg4);
                    ((api.androidx.constraintlayout.core.ArrayRow) self).constantValue = Float.intBitsToFloat(arg4);
                    if (i2 != 0) { block = 6; continue; }
                case 5:
                    block = 7; continue;
                case 6:
                    oA4 = ((api.androidx.constraintlayout.core.ArrayRow) self).variables;
                    ((api.androidx.constraintlayout.core.ArrayRow$ArrayRowVariables) oA4).put(arg1, Float.intBitsToFloat(i0));
                    arg1 = ((api.androidx.constraintlayout.core.ArrayRow) self).variables;
                    ((api.androidx.constraintlayout.core.ArrayRow$ArrayRowVariables) arg1).put(arg2, Float.intBitsToFloat(i1));
                    arg1 = ((api.androidx.constraintlayout.core.ArrayRow) self).variables;
                    ((api.androidx.constraintlayout.core.ArrayRow$ArrayRowVariables) arg1).put(arg3, Float.intBitsToFloat(i1));
                    block = 8; continue;
                case 7:
                    oA4 = ((api.androidx.constraintlayout.core.ArrayRow) self).variables;
                    ((api.androidx.constraintlayout.core.ArrayRow$ArrayRowVariables) oA4).put(arg1, Float.intBitsToFloat(i1));
                    arg1 = ((api.androidx.constraintlayout.core.ArrayRow) self).variables;
                    ((api.androidx.constraintlayout.core.ArrayRow$ArrayRowVariables) arg1).put(arg2, Float.intBitsToFloat(i0));
                    arg1 = ((api.androidx.constraintlayout.core.ArrayRow) self).variables;
                    ((api.androidx.constraintlayout.core.ArrayRow$ArrayRowVariables) arg1).put(arg3, Float.intBitsToFloat(i0));
                case 8:
                    return self;
            }
        }
    }

    /** createRowLowerThan(Landroidx/constraintlayout/core/SolverVariable;Landroidx/constraintlayout/core/SolverVariable;Landroidx/constraintlayout/core/SolverVariable;I)Landroidx/constraintlayout/core/ArrayRow; */
    public static Object createRowLowerThan(Object self, Object arg1, Object arg2, Object arg3, int arg4) throws Throwable {
        Object o2 = null, oA4 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 0x3f800000;
                    i1 = -1082130432;
                    if (arg4 == 0) { block = 7; continue; }
                case 1:
                    if (arg4 >= 0) { block = 3; continue; }
                case 2:
                    arg4 = arg4 * -1;
                    i2 = 1;
                    block = 4; continue;
                case 3:
                    i2 = 0;
                    o2 = null;
                case 4:
                    arg4 = Float.floatToRawIntBits((float) arg4);
                    ((api.androidx.constraintlayout.core.ArrayRow) self).constantValue = Float.intBitsToFloat(arg4);
                    if (i2 != 0) { block = 6; continue; }
                case 5:
                    block = 7; continue;
                case 6:
                    oA4 = ((api.androidx.constraintlayout.core.ArrayRow) self).variables;
                    ((api.androidx.constraintlayout.core.ArrayRow$ArrayRowVariables) oA4).put(arg1, Float.intBitsToFloat(i0));
                    arg1 = ((api.androidx.constraintlayout.core.ArrayRow) self).variables;
                    ((api.androidx.constraintlayout.core.ArrayRow$ArrayRowVariables) arg1).put(arg2, Float.intBitsToFloat(i1));
                    arg1 = ((api.androidx.constraintlayout.core.ArrayRow) self).variables;
                    ((api.androidx.constraintlayout.core.ArrayRow$ArrayRowVariables) arg1).put(arg3, Float.intBitsToFloat(i0));
                    block = 8; continue;
                case 7:
                    oA4 = ((api.androidx.constraintlayout.core.ArrayRow) self).variables;
                    ((api.androidx.constraintlayout.core.ArrayRow$ArrayRowVariables) oA4).put(arg1, Float.intBitsToFloat(i1));
                    arg1 = ((api.androidx.constraintlayout.core.ArrayRow) self).variables;
                    ((api.androidx.constraintlayout.core.ArrayRow$ArrayRowVariables) arg1).put(arg2, Float.intBitsToFloat(i0));
                    arg1 = ((api.androidx.constraintlayout.core.ArrayRow) self).variables;
                    ((api.androidx.constraintlayout.core.ArrayRow$ArrayRowVariables) arg1).put(arg3, Float.intBitsToFloat(i1));
                case 8:
                    return self;
            }
        }
    }

    /** createRowWithAngle(Landroidx/constraintlayout/core/SolverVariable;Landroidx/constraintlayout/core/SolverVariable;Landroidx/constraintlayout/core/SolverVariable;Landroidx/constraintlayout/core/SolverVariable;F)Landroidx/constraintlayout/core/ArrayRow; */
    public static Object createRowWithAngle(Object self, Object arg1, Object arg2, Object arg3, Object arg4, float arg5) throws Throwable {
        int bits5 = Float.floatToRawIntBits(arg5);
        Object o0 = null;
        int i1 = 0, iA1 = 0, iA4 = 0;
        o0 = ((api.androidx.constraintlayout.core.ArrayRow) self).variables;
        i1 = 0x3f000000;
        ((api.androidx.constraintlayout.core.ArrayRow$ArrayRowVariables) o0).put(arg3, Float.intBitsToFloat(i1));
        arg3 = ((api.androidx.constraintlayout.core.ArrayRow) self).variables;
        ((api.androidx.constraintlayout.core.ArrayRow$ArrayRowVariables) arg3).put(arg4, Float.intBitsToFloat(i1));
        arg3 = ((api.androidx.constraintlayout.core.ArrayRow) self).variables;
        iA4 = -1090519040;
        ((api.androidx.constraintlayout.core.ArrayRow$ArrayRowVariables) arg3).put(arg1, Float.intBitsToFloat(iA4));
        arg1 = ((api.androidx.constraintlayout.core.ArrayRow) self).variables;
        ((api.androidx.constraintlayout.core.ArrayRow$ArrayRowVariables) arg1).put(arg2, Float.intBitsToFloat(iA4));
        iA1 = Float.floatToRawIntBits(-Float.intBitsToFloat(bits5));
        ((api.androidx.constraintlayout.core.ArrayRow) self).constantValue = Float.intBitsToFloat(iA1);
        return self;
    }

    /** ensurePositiveConstant()V */
    public static void ensurePositiveConstant(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = Float.floatToRawIntBits(((api.androidx.constraintlayout.core.ArrayRow) self).constantValue);
                    i1 = 0;
                    o1 = null;
                    i1 = bridge.Runtime.cmpg(Float.intBitsToFloat(i0), Float.intBitsToFloat(i1));
                    if (i1 >= 0) { block = 2; continue; }
                case 1:
                    i1 = -1082130432;
                    i0 = Float.floatToRawIntBits(Float.intBitsToFloat(i0) * Float.intBitsToFloat(i1));
                    ((api.androidx.constraintlayout.core.ArrayRow) self).constantValue = Float.intBitsToFloat(i0);
                    o0 = ((api.androidx.constraintlayout.core.ArrayRow) self).variables;
                    ((api.androidx.constraintlayout.core.ArrayRow$ArrayRowVariables) o0).invert();
                case 2:
                    return;
            }
        }
    }

    /** getKey()Landroidx/constraintlayout/core/SolverVariable; */
    public static Object getKey(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.constraintlayout.core.ArrayRow) self).variable;
        return o0;
    }

    /** getPivotCandidate(Landroidx/constraintlayout/core/LinearSystem;[Z)Landroidx/constraintlayout/core/SolverVariable; */
    public static Object getPivotCandidate(Object self, Object arg1, Object arg2) throws Throwable {
        int iA1 = 0;
        iA1 = 0;
        arg1 = null;
        arg1 = ((api.androidx.constraintlayout.core.ArrayRow) self).pickPivotInVariables(arg2, arg1);
        return arg1;
    }

    /** hasKeyVariable()Z */
    public static int hasKeyVariable(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.constraintlayout.core.ArrayRow) self).variable;
                    if (o0 == null) { block = 4; continue; }
                case 1:
                    o0 = ((api.androidx.constraintlayout.core.SolverVariable) o0).mType;
                    o1 = api.androidx.constraintlayout.core.SolverVariable$Type.UNRESTRICTED;
                    if (o0 == o1) { block = 3; continue; }
                case 2:
                    i0 = Float.floatToRawIntBits(((api.androidx.constraintlayout.core.ArrayRow) self).constantValue);
                    i1 = 0;
                    o1 = null;
                    i0 = bridge.Runtime.cmpg(Float.intBitsToFloat(i0), Float.intBitsToFloat(i1));
                    if (i0 < 0) { block = 4; continue; }
                case 3:
                    i0 = 1;
                    block = 5; continue;
                case 4:
                    i0 = 0;
                    o0 = null;
                case 5:
                    return i0;
            }
        }
    }

    /** hasVariable(Landroidx/constraintlayout/core/SolverVariable;)Z */
    public static int hasVariable(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int iA1 = 0;
        o0 = ((api.androidx.constraintlayout.core.ArrayRow) self).variables;
        iA1 = ((api.androidx.constraintlayout.core.ArrayRow$ArrayRowVariables) o0).contains(arg1);
        return iA1;
    }

    /** initFromRow(Landroidx/constraintlayout/core/LinearSystem$Row;)V */
    public static void initFromRow(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i0 = 0, i1 = 0, i2 = 0, i4 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = (arg1 instanceof api.androidx.constraintlayout.core.ArrayRow ? 1 : 0);
                    if (i0 == 0) { block = 4; continue; }
                case 1:
                    arg1 = bridge.Runtime.cast(arg1, api.androidx.constraintlayout.core.ArrayRow.class);
                    i0 = 0;
                    o0 = null;
                    ((api.androidx.constraintlayout.core.ArrayRow) self).variable = o0;
                    o0 = ((api.androidx.constraintlayout.core.ArrayRow) self).variables;
                    ((api.androidx.constraintlayout.core.ArrayRow$ArrayRowVariables) o0).clear();
                    i0 = 0;
                    o0 = null;
                case 2:
                    o1 = ((api.androidx.constraintlayout.core.ArrayRow) arg1).variables;
                    i1 = ((api.androidx.constraintlayout.core.ArrayRow$ArrayRowVariables) o1).getCurrentSize();
                    if (i0 >= i1) { block = 4; continue; }
                case 3:
                    o1 = ((api.androidx.constraintlayout.core.ArrayRow) arg1).variables;
                    o1 = ((api.androidx.constraintlayout.core.ArrayRow$ArrayRowVariables) o1).getVariable(i0);
                    o2 = ((api.androidx.constraintlayout.core.ArrayRow) arg1).variables;
                    i2 = Float.floatToRawIntBits(((api.androidx.constraintlayout.core.ArrayRow$ArrayRowVariables) o2).getVariableValue(i0));
                    o3 = ((api.androidx.constraintlayout.core.ArrayRow) self).variables;
                    i4 = 1;
                    ((api.androidx.constraintlayout.core.ArrayRow$ArrayRowVariables) o3).add(o1, Float.intBitsToFloat(i2), i4);
                    i0 = i0 + 1;
                    block = 2; continue;
                case 4:
                    return;
            }
        }
    }

    /** isEmpty()Z */
    public static int isEmpty(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.constraintlayout.core.ArrayRow) self).variable;
                    if (o0 != null) { block = 4; continue; }
                case 1:
                    i0 = Float.floatToRawIntBits(((api.androidx.constraintlayout.core.ArrayRow) self).constantValue);
                    i1 = 0;
                    o1 = null;
                    i0 = bridge.Runtime.cmpl(Float.intBitsToFloat(i0), Float.intBitsToFloat(i1));
                    if (i0 != 0) { block = 4; continue; }
                case 2:
                    o0 = ((api.androidx.constraintlayout.core.ArrayRow) self).variables;
                    i0 = ((api.androidx.constraintlayout.core.ArrayRow$ArrayRowVariables) o0).getCurrentSize();
                    if (i0 != 0) { block = 4; continue; }
                case 3:
                    i0 = 1;
                    block = 5; continue;
                case 4:
                    i0 = 0;
                    o0 = null;
                case 5:
                    return i0;
            }
        }
    }

    /** pickPivot(Landroidx/constraintlayout/core/SolverVariable;)Landroidx/constraintlayout/core/SolverVariable; */
    public static Object pickPivot(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        arg1 = ((api.androidx.constraintlayout.core.ArrayRow) self).pickPivotInVariables(o0, arg1);
        return arg1;
    }

    /** pivot(Landroidx/constraintlayout/core/SolverVariable;)V */
    public static void pivot(Object self, Object arg1) throws Throwable {
        Object o0 = null, o2 = null;
        int i0 = 0, i1 = 0, i2 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.constraintlayout.core.ArrayRow) self).variable;
                    i1 = -1082130432;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    o2 = ((api.androidx.constraintlayout.core.ArrayRow) self).variables;
                    ((api.androidx.constraintlayout.core.ArrayRow$ArrayRowVariables) o2).put(o0, Float.intBitsToFloat(i1));
                    o0 = ((api.androidx.constraintlayout.core.ArrayRow) self).variable;
                    i2 = -1;
                    ((api.androidx.constraintlayout.core.SolverVariable) o0).definitionId = i2;
                    i0 = 0;
                    o0 = null;
                    ((api.androidx.constraintlayout.core.ArrayRow) self).variable = o0;
                case 2:
                    o0 = ((api.androidx.constraintlayout.core.ArrayRow) self).variables;
                    i2 = 1;
                    i0 = Float.floatToRawIntBits(((api.androidx.constraintlayout.core.ArrayRow$ArrayRowVariables) o0).remove(arg1, i2));
                    i0 = Float.floatToRawIntBits(Float.intBitsToFloat(i0) * Float.intBitsToFloat(i1));
                    ((api.androidx.constraintlayout.core.ArrayRow) self).variable = arg1;
                    iA1 = 0x3f800000;
                    iA1 = bridge.Runtime.cmpl(Float.intBitsToFloat(i0), Float.intBitsToFloat(iA1));
                    if (iA1 != 0) { block = 4; continue; }
                case 3:
                    return;
                case 4:
                    iA1 = Float.floatToRawIntBits(((api.androidx.constraintlayout.core.ArrayRow) self).constantValue);
                    iA1 = Float.floatToRawIntBits(Float.intBitsToFloat(iA1) / Float.intBitsToFloat(i0));
                    ((api.androidx.constraintlayout.core.ArrayRow) self).constantValue = Float.intBitsToFloat(iA1);
                    arg1 = ((api.androidx.constraintlayout.core.ArrayRow) self).variables;
                    ((api.androidx.constraintlayout.core.ArrayRow$ArrayRowVariables) arg1).divideByAmount(Float.intBitsToFloat(i0));
                    return;
            }
        }
    }

    /** reset()V */
    public static void reset(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        ((api.androidx.constraintlayout.core.ArrayRow) self).variable = o0;
        o0 = ((api.androidx.constraintlayout.core.ArrayRow) self).variables;
        ((api.androidx.constraintlayout.core.ArrayRow$ArrayRowVariables) o0).clear();
        i0 = 0;
        o0 = null;
        ((api.androidx.constraintlayout.core.ArrayRow) self).constantValue = Float.intBitsToFloat(i0);
        i0 = 0;
        o0 = null;
        ((api.androidx.constraintlayout.core.ArrayRow) self).isSimpleDefinition = i0;
        return;
    }

    /** sizeInBytes()I */
    public static int sizeInBytes(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.constraintlayout.core.ArrayRow) self).variable;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    i0 = 4;
                    block = 3; continue;
                case 2:
                    i0 = 0;
                    o0 = null;
                case 3:
                    i0 = i0 + 8;
                    o1 = ((api.androidx.constraintlayout.core.ArrayRow) self).variables;
                    i1 = ((api.androidx.constraintlayout.core.ArrayRow$ArrayRowVariables) o1).sizeInBytes();
                    i0 = i0 + i1;
                    return i0;
            }
        }
    }

    /** toReadableString()Ljava/lang/String; */
    public static Object toReadableString(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o5 = null, o6 = null, o7 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i7 = 0, i8 = 0, i9 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.constraintlayout.core.ArrayRow) self).variable;
                    o1 = "";
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    o0 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o0).$init();
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    o1 = "0";
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    o0 = ((api.java.lang.StringBuilder) o0).$toString();
                    block = 3; continue;
                case 2:
                    o0 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o0).$init();
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    o1 = ((api.androidx.constraintlayout.core.ArrayRow) self).variable;
                    ((api.java.lang.StringBuilder) o0).append$2(o1);
                    o0 = ((api.java.lang.StringBuilder) o0).$toString();
                case 3:
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    ((api.java.lang.StringBuilder) o1).append(o0);
                    o0 = " = ";
                    ((api.java.lang.StringBuilder) o1).append(o0);
                    o0 = ((api.java.lang.StringBuilder) o1).$toString();
                    i1 = Float.floatToRawIntBits(((api.androidx.constraintlayout.core.ArrayRow) self).constantValue);
                    i2 = 0;
                    o2 = null;
                    i1 = bridge.Runtime.cmpl(Float.intBitsToFloat(i1), Float.intBitsToFloat(i2));
                    i3 = 0;
                    o3 = null;
                    i4 = 1;
                    if (i1 == 0) { block = 5; continue; }
                case 4:
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    ((api.java.lang.StringBuilder) o1).append(o0);
                    i0 = Float.floatToRawIntBits(((api.androidx.constraintlayout.core.ArrayRow) self).constantValue);
                    ((api.java.lang.StringBuilder) o1).append(Float.intBitsToFloat(i0));
                    o0 = ((api.java.lang.StringBuilder) o1).$toString();
                    i1 = i4;
                    block = 6; continue;
                case 5:
                    i1 = i3;
                case 6:
                    o5 = ((api.androidx.constraintlayout.core.ArrayRow) self).variables;
                    i5 = ((api.androidx.constraintlayout.core.ArrayRow$ArrayRowVariables) o5).getCurrentSize();
                case 7:
                    if (i3 >= i5) { block = 24; continue; }
                case 8:
                    o6 = ((api.androidx.constraintlayout.core.ArrayRow) self).variables;
                    o6 = ((api.androidx.constraintlayout.core.ArrayRow$ArrayRowVariables) o6).getVariable(i3);
                    if (o6 != null) { block = 10; continue; }
                case 9:
                    block = 23; continue;
                case 10:
                    o7 = ((api.androidx.constraintlayout.core.ArrayRow) self).variables;
                    i7 = Float.floatToRawIntBits(((api.androidx.constraintlayout.core.ArrayRow$ArrayRowVariables) o7).getVariableValue(i3));
                    i8 = bridge.Runtime.cmpl(Float.intBitsToFloat(i7), Float.intBitsToFloat(i2));
                    if (i8 != 0) { block = 12; continue; }
                case 11:
                    block = 23; continue;
                case 12:
                    o6 = ((api.androidx.constraintlayout.core.SolverVariable) o6).$toString();
                    i9 = -1082130432;
                    if (i1 != 0) { block = 16; continue; }
                case 13:
                    i1 = bridge.Runtime.cmpg(Float.intBitsToFloat(i7), Float.intBitsToFloat(i2));
                    if (i1 >= 0) { block = 19; continue; }
                case 14:
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    ((api.java.lang.StringBuilder) o1).append(o0);
                    o0 = "- ";
                    ((api.java.lang.StringBuilder) o1).append(o0);
                    o0 = ((api.java.lang.StringBuilder) o1).$toString();
                case 15:
                    i7 = Float.floatToRawIntBits(Float.intBitsToFloat(i7) * Float.intBitsToFloat(i9));
                    block = 19; continue;
                case 16:
                    if (i8 <= 0) { block = 18; continue; }
                case 17:
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    ((api.java.lang.StringBuilder) o1).append(o0);
                    o0 = " + ";
                    ((api.java.lang.StringBuilder) o1).append(o0);
                    o0 = ((api.java.lang.StringBuilder) o1).$toString();
                    block = 19; continue;
                case 18:
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    ((api.java.lang.StringBuilder) o1).append(o0);
                    o0 = " - ";
                    ((api.java.lang.StringBuilder) o1).append(o0);
                    o0 = ((api.java.lang.StringBuilder) o1).$toString();
                    block = 15; continue;
                case 19:
                    i1 = 0x3f800000;
                    i1 = bridge.Runtime.cmpl(Float.intBitsToFloat(i7), Float.intBitsToFloat(i1));
                    if (i1 != 0) { block = 21; continue; }
                case 20:
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    ((api.java.lang.StringBuilder) o1).append(o0);
                    ((api.java.lang.StringBuilder) o1).append(o6);
                    o0 = ((api.java.lang.StringBuilder) o1).$toString();
                    block = 22; continue;
                case 21:
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    ((api.java.lang.StringBuilder) o1).append(o0);
                    ((api.java.lang.StringBuilder) o1).append(Float.intBitsToFloat(i7));
                    o0 = " ";
                    ((api.java.lang.StringBuilder) o1).append(o0);
                    ((api.java.lang.StringBuilder) o1).append(o6);
                    o0 = ((api.java.lang.StringBuilder) o1).$toString();
                case 22:
                    i1 = i4;
                case 23:
                    i3 = i3 + 1;
                    block = 7; continue;
                case 24:
                    if (i1 != 0) { block = 26; continue; }
                case 25:
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    ((api.java.lang.StringBuilder) o1).append(o0);
                    o0 = "0.0";
                    ((api.java.lang.StringBuilder) o1).append(o0);
                    o0 = ((api.java.lang.StringBuilder) o1).$toString();
                case 26:
                    return o0;
            }
        }
    }

    /** toString()Ljava/lang/String; */
    public static Object $toString(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.constraintlayout.core.ArrayRow) self).toReadableString();
        return o0;
    }

    /** updateFromFinalVariable(Landroidx/constraintlayout/core/LinearSystem;Landroidx/constraintlayout/core/SolverVariable;Z)V */
    public static void updateFromFinalVariable(Object self, Object arg1, Object arg2, int arg3) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0, i2 = 0, iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg2 == null) { block = 8; continue; }
                case 1:
                    i0 = ((api.androidx.constraintlayout.core.SolverVariable) arg2).isFinalValue;
                    if (i0 != 0) { block = 3; continue; }
                case 2:
                    block = 8; continue;
                case 3:
                    o0 = ((api.androidx.constraintlayout.core.ArrayRow) self).variables;
                    i0 = Float.floatToRawIntBits(((api.androidx.constraintlayout.core.ArrayRow$ArrayRowVariables) o0).get(arg2));
                    i1 = Float.floatToRawIntBits(((api.androidx.constraintlayout.core.ArrayRow) self).constantValue);
                    i2 = Float.floatToRawIntBits(((api.androidx.constraintlayout.core.SolverVariable) arg2).computedValue);
                    i2 = Float.floatToRawIntBits(Float.intBitsToFloat(i2) * Float.intBitsToFloat(i0));
                    i1 = Float.floatToRawIntBits(Float.intBitsToFloat(i1) + Float.intBitsToFloat(i2));
                    ((api.androidx.constraintlayout.core.ArrayRow) self).constantValue = Float.intBitsToFloat(i1);
                    o0 = ((api.androidx.constraintlayout.core.ArrayRow) self).variables;
                    ((api.androidx.constraintlayout.core.ArrayRow$ArrayRowVariables) o0).remove(arg2, arg3);
                    if (arg3 == 0) { block = 5; continue; }
                case 4:
                    ((api.androidx.constraintlayout.core.SolverVariable) arg2).removeFromRow(self);
                case 5:
                    iA2 = api.androidx.constraintlayout.core.LinearSystem.SIMPLIFY_SYNONYMS;
                    if (iA2 == 0) { block = 8; continue; }
                case 6:
                    arg2 = ((api.androidx.constraintlayout.core.ArrayRow) self).variables;
                    iA2 = ((api.androidx.constraintlayout.core.ArrayRow$ArrayRowVariables) arg2).getCurrentSize();
                    if (iA2 != 0) { block = 8; continue; }
                case 7:
                    iA2 = 1;
                    ((api.androidx.constraintlayout.core.ArrayRow) self).isSimpleDefinition = iA2;
                    ((api.androidx.constraintlayout.core.LinearSystem) arg1).hasSimpleDefinition = iA2;
                case 8:
                    return;
            }
        }
    }

    /** updateFromRow(Landroidx/constraintlayout/core/LinearSystem;Landroidx/constraintlayout/core/ArrayRow;Z)V */
    public static void updateFromRow(Object self, Object arg1, Object arg2, int arg3) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0, i2 = 0, iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.constraintlayout.core.ArrayRow) self).variables;
                    i0 = Float.floatToRawIntBits(((api.androidx.constraintlayout.core.ArrayRow$ArrayRowVariables) o0).use(arg2, arg3));
                    i1 = Float.floatToRawIntBits(((api.androidx.constraintlayout.core.ArrayRow) self).constantValue);
                    i2 = Float.floatToRawIntBits(((api.androidx.constraintlayout.core.ArrayRow) arg2).constantValue);
                    i2 = Float.floatToRawIntBits(Float.intBitsToFloat(i2) * Float.intBitsToFloat(i0));
                    i1 = Float.floatToRawIntBits(Float.intBitsToFloat(i1) + Float.intBitsToFloat(i2));
                    ((api.androidx.constraintlayout.core.ArrayRow) self).constantValue = Float.intBitsToFloat(i1);
                    if (arg3 == 0) { block = 2; continue; }
                case 1:
                    arg2 = ((api.androidx.constraintlayout.core.ArrayRow) arg2).variable;
                    ((api.androidx.constraintlayout.core.SolverVariable) arg2).removeFromRow(self);
                case 2:
                    iA2 = api.androidx.constraintlayout.core.LinearSystem.SIMPLIFY_SYNONYMS;
                    if (iA2 == 0) { block = 6; continue; }
                case 3:
                    arg2 = ((api.androidx.constraintlayout.core.ArrayRow) self).variable;
                    if (arg2 == null) { block = 6; continue; }
                case 4:
                    arg2 = ((api.androidx.constraintlayout.core.ArrayRow) self).variables;
                    iA2 = ((api.androidx.constraintlayout.core.ArrayRow$ArrayRowVariables) arg2).getCurrentSize();
                    if (iA2 != 0) { block = 6; continue; }
                case 5:
                    iA2 = 1;
                    ((api.androidx.constraintlayout.core.ArrayRow) self).isSimpleDefinition = iA2;
                    ((api.androidx.constraintlayout.core.LinearSystem) arg1).hasSimpleDefinition = iA2;
                case 6:
                    return;
            }
        }
    }

    /** updateFromSynonymVariable(Landroidx/constraintlayout/core/LinearSystem;Landroidx/constraintlayout/core/SolverVariable;Z)V */
    public static void updateFromSynonymVariable(Object self, Object arg1, Object arg2, int arg3) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0, i2 = 0, iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg2 == null) { block = 8; continue; }
                case 1:
                    i0 = ((api.androidx.constraintlayout.core.SolverVariable) arg2).isSynonym;
                    if (i0 != 0) { block = 3; continue; }
                case 2:
                    block = 8; continue;
                case 3:
                    o0 = ((api.androidx.constraintlayout.core.ArrayRow) self).variables;
                    i0 = Float.floatToRawIntBits(((api.androidx.constraintlayout.core.ArrayRow$ArrayRowVariables) o0).get(arg2));
                    i1 = Float.floatToRawIntBits(((api.androidx.constraintlayout.core.ArrayRow) self).constantValue);
                    i2 = Float.floatToRawIntBits(((api.androidx.constraintlayout.core.SolverVariable) arg2).synonymDelta);
                    i2 = Float.floatToRawIntBits(Float.intBitsToFloat(i2) * Float.intBitsToFloat(i0));
                    i1 = Float.floatToRawIntBits(Float.intBitsToFloat(i1) + Float.intBitsToFloat(i2));
                    ((api.androidx.constraintlayout.core.ArrayRow) self).constantValue = Float.intBitsToFloat(i1);
                    o1 = ((api.androidx.constraintlayout.core.ArrayRow) self).variables;
                    ((api.androidx.constraintlayout.core.ArrayRow$ArrayRowVariables) o1).remove(arg2, arg3);
                    if (arg3 == 0) { block = 5; continue; }
                case 4:
                    ((api.androidx.constraintlayout.core.SolverVariable) arg2).removeFromRow(self);
                case 5:
                    o1 = ((api.androidx.constraintlayout.core.ArrayRow) self).variables;
                    o2 = ((api.androidx.constraintlayout.core.LinearSystem) arg1).mCache;
                    o2 = ((api.androidx.constraintlayout.core.Cache) o2).mIndexedVariables;
                    iA2 = ((api.androidx.constraintlayout.core.SolverVariable) arg2).synonym;
                    arg2 = ((Object[]) o2)[iA2];
                    ((api.androidx.constraintlayout.core.ArrayRow$ArrayRowVariables) o1).add(arg2, Float.intBitsToFloat(i0), arg3);
                    iA2 = api.androidx.constraintlayout.core.LinearSystem.SIMPLIFY_SYNONYMS;
                    if (iA2 == 0) { block = 8; continue; }
                case 6:
                    arg2 = ((api.androidx.constraintlayout.core.ArrayRow) self).variables;
                    iA2 = ((api.androidx.constraintlayout.core.ArrayRow$ArrayRowVariables) arg2).getCurrentSize();
                    if (iA2 != 0) { block = 8; continue; }
                case 7:
                    iA2 = 1;
                    ((api.androidx.constraintlayout.core.ArrayRow) self).isSimpleDefinition = iA2;
                    ((api.androidx.constraintlayout.core.LinearSystem) arg1).hasSimpleDefinition = iA2;
                case 8:
                    return;
            }
        }
    }

    /** updateFromSystem(Landroidx/constraintlayout/core/LinearSystem;)V */
    public static void updateFromSystem(Object self, Object arg1) throws Throwable {
        Object o0 = null, o2 = null, o3 = null, o5 = null, o6 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.constraintlayout.core.LinearSystem) arg1).mRows;
                    i0 = java.lang.reflect.Array.getLength(o0);
                    if (i0 != 0) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    i0 = 0;
                    o0 = null;
                    i1 = i0;
                case 3:
                    i2 = 1;
                    if (i1 != 0) { block = 22; continue; }
                case 4:
                    o3 = ((api.androidx.constraintlayout.core.ArrayRow) self).variables;
                    i3 = ((api.androidx.constraintlayout.core.ArrayRow$ArrayRowVariables) o3).getCurrentSize();
                    i4 = i0;
                case 5:
                    if (i4 >= i3) { block = 11; continue; }
                case 6:
                    o5 = ((api.androidx.constraintlayout.core.ArrayRow) self).variables;
                    o5 = ((api.androidx.constraintlayout.core.ArrayRow$ArrayRowVariables) o5).getVariable(i4);
                    i6 = ((api.androidx.constraintlayout.core.SolverVariable) o5).definitionId;
                    i7 = -1;
                    if (i6 != i7) { block = 9; continue; }
                case 7:
                    i6 = ((api.androidx.constraintlayout.core.SolverVariable) o5).isFinalValue;
                    if (i6 != 0) { block = 9; continue; }
                case 8:
                    i6 = ((api.androidx.constraintlayout.core.SolverVariable) o5).isSynonym;
                    if (i6 == 0) { block = 10; continue; }
                case 9:
                    o6 = ((api.androidx.constraintlayout.core.ArrayRow) self).variablesToUpdate;
                    ((api.java.util.ArrayList) o6).add(o5);
                case 10:
                    i4 = i4 + 1;
                    block = 5; continue;
                case 11:
                    o3 = ((api.androidx.constraintlayout.core.ArrayRow) self).variablesToUpdate;
                    i3 = ((api.java.util.ArrayList) o3).size();
                    if (i3 <= 0) { block = 21; continue; }
                case 12:
                    i4 = i0;
                case 13:
                    if (i4 >= i3) { block = 20; continue; }
                case 14:
                    o5 = ((api.androidx.constraintlayout.core.ArrayRow) self).variablesToUpdate;
                    o5 = ((api.java.util.ArrayList) o5).get(i4);
                    o5 = bridge.Runtime.cast(o5, api.androidx.constraintlayout.core.SolverVariable.class);
                    i6 = ((api.androidx.constraintlayout.core.SolverVariable) o5).isFinalValue;
                    if (i6 == 0) { block = 16; continue; }
                case 15:
                    ((api.androidx.constraintlayout.core.ArrayRow) self).updateFromFinalVariable(arg1, o5, i2);
                    block = 19; continue;
                case 16:
                    i6 = ((api.androidx.constraintlayout.core.SolverVariable) o5).isSynonym;
                    if (i6 == 0) { block = 18; continue; }
                case 17:
                    ((api.androidx.constraintlayout.core.ArrayRow) self).updateFromSynonymVariable(arg1, o5, i2);
                    block = 19; continue;
                case 18:
                    o6 = ((api.androidx.constraintlayout.core.LinearSystem) arg1).mRows;
                    i5 = ((api.androidx.constraintlayout.core.SolverVariable) o5).definitionId;
                    o5 = ((Object[]) o6)[i5];
                    ((api.androidx.constraintlayout.core.ArrayRow) self).updateFromRow(arg1, o5, i2);
                case 19:
                    i4 = i4 + 1;
                    block = 13; continue;
                case 20:
                    o2 = ((api.androidx.constraintlayout.core.ArrayRow) self).variablesToUpdate;
                    ((api.java.util.ArrayList) o2).clear();
                    block = 3; continue;
                case 21:
                    i1 = i2;
                    block = 3; continue;
                case 22:
                    i0 = api.androidx.constraintlayout.core.LinearSystem.SIMPLIFY_SYNONYMS;
                    if (i0 == 0) { block = 26; continue; }
                case 23:
                    o0 = ((api.androidx.constraintlayout.core.ArrayRow) self).variable;
                    if (o0 == null) { block = 26; continue; }
                case 24:
                    o0 = ((api.androidx.constraintlayout.core.ArrayRow) self).variables;
                    i0 = ((api.androidx.constraintlayout.core.ArrayRow$ArrayRowVariables) o0).getCurrentSize();
                    if (i0 != 0) { block = 26; continue; }
                case 25:
                    ((api.androidx.constraintlayout.core.ArrayRow) self).isSimpleDefinition = i2;
                    ((api.androidx.constraintlayout.core.LinearSystem) arg1).hasSimpleDefinition = i2;
                case 26:
                    return;
            }
        }
    }
}
