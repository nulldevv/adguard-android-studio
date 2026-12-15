package lowered.androidx.constraintlayout.core;

/** PriorityGoalRow.java (androidx.constraintlayout.core.PriorityGoalRow) */
public final class PriorityGoalRow {
    public static final boolean DEBUG = false;
    public static final int NOT_FOUND = -1;
    public static final float epsilon = 0x1.a36e2e0000000p-14f;
    public int TABLE_SIZE;
    /** Landroidx/constraintlayout/core/PriorityGoalRow$GoalVariableAccessor; */
    public Object accessor;
    /** [Landroidx/constraintlayout/core/SolverVariable; */
    public Object[] arrayGoals;
    /** Landroidx/constraintlayout/core/Cache; */
    public Object mCache;
    public int numGoals;
    /** [Landroidx/constraintlayout/core/SolverVariable; */
    public Object[] sortArray;

    /** <init>(Landroidx/constraintlayout/core/Cache;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0;
        ((api.androidx.constraintlayout.core.ArrayRow) self).$init(arg1);
        i0 = 128;
        ((api.androidx.constraintlayout.core.PriorityGoalRow) self).TABLE_SIZE = i0;
        o1 = new api.androidx.constraintlayout.core.SolverVariable[i0];
        ((api.androidx.constraintlayout.core.PriorityGoalRow) self).arrayGoals = o1;
        o0 = new api.androidx.constraintlayout.core.SolverVariable[i0];
        ((api.androidx.constraintlayout.core.PriorityGoalRow) self).sortArray = o0;
        i0 = 0;
        o0 = null;
        ((api.androidx.constraintlayout.core.PriorityGoalRow) self).numGoals = i0;
        o0 = api.androidx.constraintlayout.core.PriorityGoalRow$GoalVariableAccessor.$allocate();
        ((api.androidx.constraintlayout.core.PriorityGoalRow$GoalVariableAccessor) o0).$init(self, self);
        ((api.androidx.constraintlayout.core.PriorityGoalRow) self).accessor = o0;
        ((api.androidx.constraintlayout.core.PriorityGoalRow) self).mCache = arg1;
        return;
    }

    /** access$000(Landroidx/constraintlayout/core/PriorityGoalRow;Landroidx/constraintlayout/core/SolverVariable;)V */
    public static void access$000(Object arg1, Object arg2) throws Throwable {
        ((api.androidx.constraintlayout.core.PriorityGoalRow) arg1).removeGoal(arg2);
        return;
    }

    /** addToGoal(Landroidx/constraintlayout/core/SolverVariable;)V */
    public static void addToGoal(Object self, Object arg1) throws Throwable {
        Object o0 = null, o2 = null, o3 = null, o4 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.androidx.constraintlayout.core.PriorityGoalRow) self).numGoals;
                    i1 = 1;
                    i0 = i0 + i1;
                    o2 = ((api.androidx.constraintlayout.core.PriorityGoalRow) self).arrayGoals;
                    i3 = java.lang.reflect.Array.getLength(o2);
                    if (i0 <= i3) { block = 2; continue; }
                case 1:
                    i0 = java.lang.reflect.Array.getLength(o2);
                    i0 = i0 * 2;
                    o0 = api.java.util.Arrays.copyOf$2(o2, i0);
                    o0 = bridge.Runtime.cast(o0, api.androidx.constraintlayout.core.SolverVariable[].class);
                    ((api.androidx.constraintlayout.core.PriorityGoalRow) self).arrayGoals = o0;
                    i2 = java.lang.reflect.Array.getLength(o0);
                    i2 = i2 * 2;
                    o0 = api.java.util.Arrays.copyOf$2(o0, i2);
                    o0 = bridge.Runtime.cast(o0, api.androidx.constraintlayout.core.SolverVariable[].class);
                    ((api.androidx.constraintlayout.core.PriorityGoalRow) self).sortArray = o0;
                case 2:
                    o0 = ((api.androidx.constraintlayout.core.PriorityGoalRow) self).arrayGoals;
                    i2 = ((api.androidx.constraintlayout.core.PriorityGoalRow) self).numGoals;
                    ((Object[]) o0)[i2] = arg1;
                    i3 = i2 + 1;
                    ((api.androidx.constraintlayout.core.PriorityGoalRow) self).numGoals = i3;
                    if (i3 <= i1) { block = 10; continue; }
                case 3:
                    o0 = ((Object[]) o0)[i2];
                    i0 = ((api.androidx.constraintlayout.core.SolverVariable) o0).id;
                    i2 = ((api.androidx.constraintlayout.core.SolverVariable) arg1).id;
                    if (i0 <= i2) { block = 10; continue; }
                case 4:
                    i0 = 0;
                    o0 = null;
                    i2 = i0;
                case 5:
                    i3 = ((api.androidx.constraintlayout.core.PriorityGoalRow) self).numGoals;
                    if (i2 >= i3) { block = 7; continue; }
                case 6:
                    o3 = ((api.androidx.constraintlayout.core.PriorityGoalRow) self).sortArray;
                    o4 = ((api.androidx.constraintlayout.core.PriorityGoalRow) self).arrayGoals;
                    o4 = ((Object[]) o4)[i2];
                    ((Object[]) o3)[i2] = o4;
                    i2 = i2 + 1;
                    block = 5; continue;
                case 7:
                    o2 = ((api.androidx.constraintlayout.core.PriorityGoalRow) self).sortArray;
                    o4 = api.androidx.constraintlayout.core.PriorityGoalRow$1.$allocate();
                    ((api.androidx.constraintlayout.core.PriorityGoalRow$1) o4).$init(self);
                    api.java.util.Arrays.sort(o2, i0, i3, o4);
                case 8:
                    i2 = ((api.androidx.constraintlayout.core.PriorityGoalRow) self).numGoals;
                    if (i0 >= i2) { block = 10; continue; }
                case 9:
                    o2 = ((api.androidx.constraintlayout.core.PriorityGoalRow) self).arrayGoals;
                    o3 = ((api.androidx.constraintlayout.core.PriorityGoalRow) self).sortArray;
                    o3 = ((Object[]) o3)[i0];
                    ((Object[]) o2)[i0] = o3;
                    i0 = i0 + 1;
                    block = 8; continue;
                case 10:
                    ((api.androidx.constraintlayout.core.SolverVariable) arg1).inGoal = i1;
                    ((api.androidx.constraintlayout.core.SolverVariable) arg1).addToRow(self);
                    return;
            }
        }
    }

    /** removeGoal(Landroidx/constraintlayout/core/SolverVariable;)V */
    public static void removeGoal(Object self, Object arg1) throws Throwable {
        Object o0 = null, o2 = null, o4 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 0;
                    o0 = null;
                    i1 = i0;
                case 1:
                    i2 = ((api.androidx.constraintlayout.core.PriorityGoalRow) self).numGoals;
                    if (i1 >= i2) { block = 7; continue; }
                case 2:
                    o2 = ((api.androidx.constraintlayout.core.PriorityGoalRow) self).arrayGoals;
                    o2 = ((Object[]) o2)[i1];
                    if (o2 != arg1) { block = 6; continue; }
                case 3:
                    i2 = ((api.androidx.constraintlayout.core.PriorityGoalRow) self).numGoals;
                    i3 = i2 + -1;
                    if (i1 >= i3) { block = 5; continue; }
                case 4:
                    o2 = ((api.androidx.constraintlayout.core.PriorityGoalRow) self).arrayGoals;
                    i3 = i1 + 1;
                    o4 = ((Object[]) o2)[i3];
                    ((Object[]) o2)[i1] = o4;
                    i1 = i3;
                    block = 3; continue;
                case 5:
                    i2 = i2 + -1;
                    ((api.androidx.constraintlayout.core.PriorityGoalRow) self).numGoals = i2;
                    ((api.androidx.constraintlayout.core.SolverVariable) arg1).inGoal = i0;
                    return;
                case 6:
                    i1 = i1 + 1;
                    block = 1; continue;
                case 7:
                    return;
            }
        }
    }

    /** addError(Landroidx/constraintlayout/core/SolverVariable;)V */
    public static void addError(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i1 = 0, i2 = 0;
        o0 = ((api.androidx.constraintlayout.core.PriorityGoalRow) self).accessor;
        ((api.androidx.constraintlayout.core.PriorityGoalRow$GoalVariableAccessor) o0).init(arg1);
        o0 = ((api.androidx.constraintlayout.core.PriorityGoalRow) self).accessor;
        ((api.androidx.constraintlayout.core.PriorityGoalRow$GoalVariableAccessor) o0).reset();
        o0 = ((api.androidx.constraintlayout.core.SolverVariable) arg1).goalStrengthVector;
        i1 = ((api.androidx.constraintlayout.core.SolverVariable) arg1).strength;
        i2 = 0x3f800000;
        ((float[]) o0)[i1] = Float.intBitsToFloat(i2);
        ((api.androidx.constraintlayout.core.PriorityGoalRow) self).addToGoal(arg1);
        return;
    }

    /** clear()V */
    public static void clear(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        ((api.androidx.constraintlayout.core.PriorityGoalRow) self).numGoals = i0;
        i0 = 0;
        o0 = null;
        ((api.androidx.constraintlayout.core.ArrayRow) self).constantValue = Float.intBitsToFloat(i0);
        return;
    }

    /** getPivotCandidate(Landroidx/constraintlayout/core/LinearSystem;[Z)Landroidx/constraintlayout/core/SolverVariable; */
    public static Object getPivotCandidate(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o2 = null, o3 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    iA1 = -1;
                    i0 = 0;
                    o0 = null;
                    i1 = iA1;
                case 1:
                    i2 = ((api.androidx.constraintlayout.core.PriorityGoalRow) self).numGoals;
                    if (i0 >= i2) { block = 10; continue; }
                case 2:
                    o2 = ((api.androidx.constraintlayout.core.PriorityGoalRow) self).arrayGoals;
                    o2 = ((Object[]) o2)[i0];
                    i3 = ((api.androidx.constraintlayout.core.SolverVariable) o2).id;
                    i3 = ((byte[]) arg2)[i3];
                    if (i3 == 0) { block = 4; continue; }
                case 3:
                    block = 9; continue;
                case 4:
                    o3 = ((api.androidx.constraintlayout.core.PriorityGoalRow) self).accessor;
                    ((api.androidx.constraintlayout.core.PriorityGoalRow$GoalVariableAccessor) o3).init(o2);
                    if (i1 != iA1) { block = 7; continue; }
                case 5:
                    o2 = ((api.androidx.constraintlayout.core.PriorityGoalRow) self).accessor;
                    i2 = ((api.androidx.constraintlayout.core.PriorityGoalRow$GoalVariableAccessor) o2).isNegative();
                    if (i2 == 0) { block = 9; continue; }
                case 6:
                    block = 8; continue;
                case 7:
                    o2 = ((api.androidx.constraintlayout.core.PriorityGoalRow) self).accessor;
                    o3 = ((api.androidx.constraintlayout.core.PriorityGoalRow) self).arrayGoals;
                    o3 = ((Object[]) o3)[i1];
                    i2 = ((api.androidx.constraintlayout.core.PriorityGoalRow$GoalVariableAccessor) o2).isSmallerThan(o3);
                    if (i2 == 0) { block = 9; continue; }
                case 8:
                    i1 = i0;
                case 9:
                    i0 = i0 + 1;
                    block = 1; continue;
                case 10:
                    if (i1 != iA1) { block = 12; continue; }
                case 11:
                    iA1 = 0;
                    arg1 = null;
                    return arg1;
                case 12:
                    arg1 = ((api.androidx.constraintlayout.core.PriorityGoalRow) self).arrayGoals;
                    arg1 = ((Object[]) arg1)[i1];
                    return arg1;
            }
        }
    }

    /** isEmpty()Z */
    public static int isEmpty(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.androidx.constraintlayout.core.PriorityGoalRow) self).numGoals;
                    if (i0 != 0) { block = 2; continue; }
                case 1:
                    i0 = 1;
                    block = 3; continue;
                case 2:
                    i0 = 0;
                    o0 = null;
                case 3:
                    return i0;
            }
        }
    }

    /** toString()Ljava/lang/String; */
    public static Object $toString(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o0).$init();
                    o1 = "";
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    o1 = " goal -> (";
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    i1 = Float.floatToRawIntBits(((api.androidx.constraintlayout.core.ArrayRow) self).constantValue);
                    ((api.java.lang.StringBuilder) o0).append(Float.intBitsToFloat(i1));
                    o1 = ") : ";
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    o0 = ((api.java.lang.StringBuilder) o0).$toString();
                    i1 = 0;
                    o1 = null;
                case 1:
                    i2 = ((api.androidx.constraintlayout.core.PriorityGoalRow) self).numGoals;
                    if (i1 >= i2) { block = 3; continue; }
                case 2:
                    o2 = ((api.androidx.constraintlayout.core.PriorityGoalRow) self).arrayGoals;
                    o2 = ((Object[]) o2)[i1];
                    o3 = ((api.androidx.constraintlayout.core.PriorityGoalRow) self).accessor;
                    ((api.androidx.constraintlayout.core.PriorityGoalRow$GoalVariableAccessor) o3).init(o2);
                    o2 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o2).$init();
                    ((api.java.lang.StringBuilder) o2).append(o0);
                    o0 = ((api.androidx.constraintlayout.core.PriorityGoalRow) self).accessor;
                    ((api.java.lang.StringBuilder) o2).append$2(o0);
                    o0 = " ";
                    ((api.java.lang.StringBuilder) o2).append(o0);
                    o0 = ((api.java.lang.StringBuilder) o2).$toString();
                    i1 = i1 + 1;
                    block = 1; continue;
                case 3:
                    return o0;
            }
        }
    }

    /** updateFromRow(Landroidx/constraintlayout/core/LinearSystem;Landroidx/constraintlayout/core/ArrayRow;Z)V */
    public static void updateFromRow(Object self, Object arg1, Object arg2, int arg3) throws Throwable {
        Object o1 = null, o2 = null, o4 = null, oA3 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg1 = ((api.androidx.constraintlayout.core.ArrayRow) arg2).variable;
                    if (arg1 != null) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    oA3 = ((api.androidx.constraintlayout.core.ArrayRow) arg2).variables;
                    i0 = ((api.androidx.constraintlayout.core.ArrayRow$ArrayRowVariables) oA3).getCurrentSize();
                    i1 = 0;
                    o1 = null;
                case 3:
                    if (i1 >= i0) { block = 7; continue; }
                case 4:
                    o2 = ((api.androidx.constraintlayout.core.ArrayRow$ArrayRowVariables) oA3).getVariable(i1);
                    i3 = Float.floatToRawIntBits(((api.androidx.constraintlayout.core.ArrayRow$ArrayRowVariables) oA3).getVariableValue(i1));
                    o4 = ((api.androidx.constraintlayout.core.PriorityGoalRow) self).accessor;
                    ((api.androidx.constraintlayout.core.PriorityGoalRow$GoalVariableAccessor) o4).init(o2);
                    o4 = ((api.androidx.constraintlayout.core.PriorityGoalRow) self).accessor;
                    i4 = ((api.androidx.constraintlayout.core.PriorityGoalRow$GoalVariableAccessor) o4).addToGoal(arg1, Float.intBitsToFloat(i3));
                    if (i4 == 0) { block = 6; continue; }
                case 5:
                    ((api.androidx.constraintlayout.core.PriorityGoalRow) self).addToGoal(o2);
                case 6:
                    i2 = Float.floatToRawIntBits(((api.androidx.constraintlayout.core.ArrayRow) self).constantValue);
                    i4 = Float.floatToRawIntBits(((api.androidx.constraintlayout.core.ArrayRow) arg2).constantValue);
                    i4 = Float.floatToRawIntBits(Float.intBitsToFloat(i4) * Float.intBitsToFloat(i3));
                    i2 = Float.floatToRawIntBits(Float.intBitsToFloat(i2) + Float.intBitsToFloat(i4));
                    ((api.androidx.constraintlayout.core.ArrayRow) self).constantValue = Float.intBitsToFloat(i2);
                    i1 = i1 + 1;
                    block = 3; continue;
                case 7:
                    ((api.androidx.constraintlayout.core.PriorityGoalRow) self).removeGoal(arg1);
                    return;
            }
        }
    }
}
