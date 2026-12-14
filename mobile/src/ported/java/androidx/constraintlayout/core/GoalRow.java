package androidx.constraintlayout.core;

/** GoalRow.java */
public class GoalRow extends androidx.constraintlayout.core.ArrayRow {
    public GoalRow(androidx.constraintlayout.core.Cache cache) {
        super(cache);
    }

    public void addError(androidx.constraintlayout.core.SolverVariable solverVariable) {
        super.addError(solverVariable);
        int value = solverVariable.usageInRowCount;
        int value2 = (value + -1);
        solverVariable.usageInRowCount = value2;
    }
}
