package androidx.constraintlayout.core;

/** PriorityGoalRow.java */
class PriorityGoalRow$1 implements java.util.Comparator {
    final androidx.constraintlayout.core.PriorityGoalRow this$0;

    public PriorityGoalRow$1(androidx.constraintlayout.core.PriorityGoalRow priorityGoalRow) {
        this.this$0 = priorityGoalRow;
    }

    public int compare(androidx.constraintlayout.core.SolverVariable solverVariable, androidx.constraintlayout.core.SolverVariable solverVariable2) {
        int value = solverVariable.id;
        int value2 = solverVariable2.id;
        return (value - value2);
    }

    public int compare(Object object, Object object2) {
        androidx.constraintlayout.core.SolverVariable solverVariable = (androidx.constraintlayout.core.SolverVariable) object;
        androidx.constraintlayout.core.SolverVariable solverVariable2 = (androidx.constraintlayout.core.SolverVariable) object2;
        return this.compare(solverVariable, solverVariable2);
    }
}
