package lowered.androidx.constraintlayout.core;

/** androidx.constraintlayout.core.PriorityGoalRow$GoalVariableAccessor */
public final class PriorityGoalRow$GoalVariableAccessor {
    /** Landroidx/constraintlayout/core/PriorityGoalRow; */
    public Object row;
    /** Landroidx/constraintlayout/core/PriorityGoalRow; */
    public Object this$0;
    /** Landroidx/constraintlayout/core/SolverVariable; */
    public Object variable;

    /** <init>(Landroidx/constraintlayout/core/PriorityGoalRow;Landroidx/constraintlayout/core/PriorityGoalRow;)V */
    public static void initialize(Object self, Object arg1, Object arg2) throws Throwable {
        ((api.androidx.constraintlayout.core.PriorityGoalRow$GoalVariableAccessor) self).this$0 = arg1;
        ((api.java.lang.Object) self).$init();
        ((api.androidx.constraintlayout.core.PriorityGoalRow$GoalVariableAccessor) self).row = arg2;
        return;
    }

    /** add(Landroidx/constraintlayout/core/SolverVariable;)V */
    public static void add(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 0;
                    o0 = null;
                case 1:
                    i1 = 9;
                    if (i0 >= i1) { block = 5; continue; }
                case 2:
                    o1 = ((api.androidx.constraintlayout.core.PriorityGoalRow$GoalVariableAccessor) self).variable;
                    o1 = ((api.androidx.constraintlayout.core.SolverVariable) o1).goalStrengthVector;
                    i2 = Float.floatToRawIntBits(((float[]) o1)[i0]);
                    o3 = ((api.androidx.constraintlayout.core.SolverVariable) arg1).goalStrengthVector;
                    i3 = Float.floatToRawIntBits(((float[]) o3)[i0]);
                    i2 = Float.floatToRawIntBits(Float.intBitsToFloat(i2) + Float.intBitsToFloat(i3));
                    ((float[]) o1)[i0] = Float.intBitsToFloat(i2);
                    i1 = Float.floatToRawIntBits(api.java.lang.Math.abs(Float.intBitsToFloat(i2)));
                    i2 = 0x38d1b717;
                    i1 = bridge.Runtime.cmpg(Float.intBitsToFloat(i1), Float.intBitsToFloat(i2));
                    if (i1 >= 0) { block = 4; continue; }
                case 3:
                    o1 = ((api.androidx.constraintlayout.core.PriorityGoalRow$GoalVariableAccessor) self).variable;
                    o1 = ((api.androidx.constraintlayout.core.SolverVariable) o1).goalStrengthVector;
                    i2 = 0;
                    o2 = null;
                    ((float[]) o1)[i0] = Float.intBitsToFloat(i2);
                case 4:
                    i0 = i0 + 1;
                    block = 1; continue;
                case 5:
                    return;
            }
        }
    }

    /** addToGoal(Landroidx/constraintlayout/core/SolverVariable;F)Z */
    public static int addToGoal(Object self, Object arg1, float arg2) throws Throwable {
        int bits2 = Float.floatToRawIntBits(arg2);
        Object o0 = null, o3 = null, o4 = null, o6 = null, o8 = null, oA2 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0, i8 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.constraintlayout.core.PriorityGoalRow$GoalVariableAccessor) self).variable;
                    i0 = ((api.androidx.constraintlayout.core.SolverVariable) o0).inGoal;
                    i1 = 0x38d1b717;
                    i2 = 9;
                    i3 = 0;
                    o3 = null;
                    i4 = 0;
                    o4 = null;
                    i5 = 1;
                    if (i0 == 0) { block = 10; continue; }
                case 1:
                    i0 = i4;
                case 2:
                    if (i0 >= i2) { block = 7; continue; }
                case 3:
                    o6 = ((api.androidx.constraintlayout.core.PriorityGoalRow$GoalVariableAccessor) self).variable;
                    o6 = ((api.androidx.constraintlayout.core.SolverVariable) o6).goalStrengthVector;
                    i7 = Float.floatToRawIntBits(((float[]) o6)[i0]);
                    o8 = ((api.androidx.constraintlayout.core.SolverVariable) arg1).goalStrengthVector;
                    i8 = Float.floatToRawIntBits(((float[]) o8)[i0]);
                    i8 = Float.floatToRawIntBits(Float.intBitsToFloat(i8) * Float.intBitsToFloat(bits2));
                    i7 = Float.floatToRawIntBits(Float.intBitsToFloat(i7) + Float.intBitsToFloat(i8));
                    ((float[]) o6)[i0] = Float.intBitsToFloat(i7);
                    i6 = Float.floatToRawIntBits(api.java.lang.Math.abs(Float.intBitsToFloat(i7)));
                    i6 = bridge.Runtime.cmpg(Float.intBitsToFloat(i6), Float.intBitsToFloat(i1));
                    if (i6 >= 0) { block = 5; continue; }
                case 4:
                    o6 = ((api.androidx.constraintlayout.core.PriorityGoalRow$GoalVariableAccessor) self).variable;
                    o6 = ((api.androidx.constraintlayout.core.SolverVariable) o6).goalStrengthVector;
                    ((float[]) o6)[i0] = Float.intBitsToFloat(i3);
                    block = 6; continue;
                case 5:
                    i5 = i4;
                case 6:
                    i0 = i0 + 1;
                    block = 2; continue;
                case 7:
                    if (i5 == 0) { block = 9; continue; }
                case 8:
                    arg1 = ((api.androidx.constraintlayout.core.PriorityGoalRow$GoalVariableAccessor) self).this$0;
                    oA2 = ((api.androidx.constraintlayout.core.PriorityGoalRow$GoalVariableAccessor) self).variable;
                    api.androidx.constraintlayout.core.PriorityGoalRow.access$000(arg1, oA2);
                case 9:
                    return i4;
                case 10:
                    if (i4 >= i2) { block = 17; continue; }
                case 11:
                    o0 = ((api.androidx.constraintlayout.core.SolverVariable) arg1).goalStrengthVector;
                    i0 = Float.floatToRawIntBits(((float[]) o0)[i4]);
                    i6 = bridge.Runtime.cmpl(Float.intBitsToFloat(i0), Float.intBitsToFloat(i3));
                    if (i6 == 0) { block = 15; continue; }
                case 12:
                    i0 = Float.floatToRawIntBits(Float.intBitsToFloat(i0) * Float.intBitsToFloat(bits2));
                    i6 = Float.floatToRawIntBits(api.java.lang.Math.abs(Float.intBitsToFloat(i0)));
                    i6 = bridge.Runtime.cmpg(Float.intBitsToFloat(i6), Float.intBitsToFloat(i1));
                    if (i6 >= 0) { block = 14; continue; }
                case 13:
                    i0 = i3;
                case 14:
                    o6 = ((api.androidx.constraintlayout.core.PriorityGoalRow$GoalVariableAccessor) self).variable;
                    o6 = ((api.androidx.constraintlayout.core.SolverVariable) o6).goalStrengthVector;
                    ((float[]) o6)[i4] = Float.intBitsToFloat(i0);
                    block = 16; continue;
                case 15:
                    o0 = ((api.androidx.constraintlayout.core.PriorityGoalRow$GoalVariableAccessor) self).variable;
                    o0 = ((api.androidx.constraintlayout.core.SolverVariable) o0).goalStrengthVector;
                    ((float[]) o0)[i4] = Float.intBitsToFloat(i3);
                case 16:
                    i4 = i4 + 1;
                    block = 10; continue;
                case 17:
                    return i5;
            }
        }
    }

    /** init(Landroidx/constraintlayout/core/SolverVariable;)V */
    public static void init(Object self, Object arg1) throws Throwable {
        ((api.androidx.constraintlayout.core.PriorityGoalRow$GoalVariableAccessor) self).variable = arg1;
        return;
    }

    /** isNegative()Z */
    public static int isNegative(Object self) throws Throwable {
        Object o1 = null, o2 = null, o3 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 8;
                case 1:
                    i1 = 0;
                    o1 = null;
                    if (i0 < 0) { block = 7; continue; }
                case 2:
                    o2 = ((api.androidx.constraintlayout.core.PriorityGoalRow$GoalVariableAccessor) self).variable;
                    o2 = ((api.androidx.constraintlayout.core.SolverVariable) o2).goalStrengthVector;
                    i2 = Float.floatToRawIntBits(((float[]) o2)[i0]);
                    i3 = 0;
                    o3 = null;
                    i4 = bridge.Runtime.cmpl(Float.intBitsToFloat(i2), Float.intBitsToFloat(i3));
                    if (i4 <= 0) { block = 4; continue; }
                case 3:
                    return i1;
                case 4:
                    i1 = bridge.Runtime.cmpg(Float.intBitsToFloat(i2), Float.intBitsToFloat(i3));
                    if (i1 >= 0) { block = 6; continue; }
                case 5:
                    i0 = 1;
                    return i0;
                case 6:
                    i0 = i0 + -1;
                    block = 1; continue;
                case 7:
                    return i1;
            }
        }
    }

    /** isNull()Z */
    public static int isNull(Object self) throws Throwable {
        Object o0 = null, o2 = null, o3 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 0;
                    o0 = null;
                    i1 = i0;
                case 1:
                    i2 = 9;
                    if (i1 >= i2) { block = 5; continue; }
                case 2:
                    o2 = ((api.androidx.constraintlayout.core.PriorityGoalRow$GoalVariableAccessor) self).variable;
                    o2 = ((api.androidx.constraintlayout.core.SolverVariable) o2).goalStrengthVector;
                    i2 = Float.floatToRawIntBits(((float[]) o2)[i1]);
                    i3 = 0;
                    o3 = null;
                    i2 = bridge.Runtime.cmpl(Float.intBitsToFloat(i2), Float.intBitsToFloat(i3));
                    if (i2 == 0) { block = 4; continue; }
                case 3:
                    return i0;
                case 4:
                    i1 = i1 + 1;
                    block = 1; continue;
                case 5:
                    i0 = 1;
                    return i0;
            }
        }
    }

    /** isSmallerThan(Landroidx/constraintlayout/core/SolverVariable;)Z */
    public static int isSmallerThan(Object self, Object arg1) throws Throwable {
        Object o1 = null, o2 = null, o3 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 8;
                case 1:
                    i1 = 0;
                    o1 = null;
                    if (i0 < 0) { block = 6; continue; }
                case 2:
                    o2 = ((api.androidx.constraintlayout.core.SolverVariable) arg1).goalStrengthVector;
                    i2 = Float.floatToRawIntBits(((float[]) o2)[i0]);
                    o3 = ((api.androidx.constraintlayout.core.PriorityGoalRow$GoalVariableAccessor) self).variable;
                    o3 = ((api.androidx.constraintlayout.core.SolverVariable) o3).goalStrengthVector;
                    i3 = Float.floatToRawIntBits(((float[]) o3)[i0]);
                    i4 = bridge.Runtime.cmpl(Float.intBitsToFloat(i3), Float.intBitsToFloat(i2));
                    if (i4 != 0) { block = 4; continue; }
                case 3:
                    i0 = i0 + -1;
                    block = 1; continue;
                case 4:
                    iA1 = bridge.Runtime.cmpg(Float.intBitsToFloat(i3), Float.intBitsToFloat(i2));
                    if (iA1 >= 0) { block = 6; continue; }
                case 5:
                    iA1 = 1;
                    return iA1;
                case 6:
                    return i1;
            }
        }
    }

    /** reset()V */
    public static void reset(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = ((api.androidx.constraintlayout.core.PriorityGoalRow$GoalVariableAccessor) self).variable;
        o0 = ((api.androidx.constraintlayout.core.SolverVariable) o0).goalStrengthVector;
        i1 = 0;
        o1 = null;
        api.java.util.Arrays.fill(o0, Float.intBitsToFloat(i1));
        return;
    }

    /** toString()Ljava/lang/String; */
    public static Object $toString(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.constraintlayout.core.PriorityGoalRow$GoalVariableAccessor) self).variable;
                    o1 = "[ ";
                    if (o0 == null) { block = 4; continue; }
                case 1:
                    i0 = 0;
                    o0 = null;
                case 2:
                    i2 = 9;
                    if (i0 >= i2) { block = 4; continue; }
                case 3:
                    o2 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o2).$init();
                    ((api.java.lang.StringBuilder) o2).append(o1);
                    o1 = ((api.androidx.constraintlayout.core.PriorityGoalRow$GoalVariableAccessor) self).variable;
                    o1 = ((api.androidx.constraintlayout.core.SolverVariable) o1).goalStrengthVector;
                    i1 = Float.floatToRawIntBits(((float[]) o1)[i0]);
                    ((api.java.lang.StringBuilder) o2).append(Float.intBitsToFloat(i1));
                    o1 = " ";
                    ((api.java.lang.StringBuilder) o2).append(o1);
                    o1 = ((api.java.lang.StringBuilder) o2).$toString();
                    i0 = i0 + 1;
                    block = 2; continue;
                case 4:
                    o0 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o0).$init();
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    o1 = "] ";
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    o1 = ((api.androidx.constraintlayout.core.PriorityGoalRow$GoalVariableAccessor) self).variable;
                    ((api.java.lang.StringBuilder) o0).append$2(o1);
                    o0 = ((api.java.lang.StringBuilder) o0).$toString();
                    return o0;
            }
        }
    }
}
