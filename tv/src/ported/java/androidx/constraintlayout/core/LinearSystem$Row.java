package androidx.constraintlayout.core;

/** LinearSystem.java */
interface LinearSystem$Row {
    void addError(androidx.constraintlayout.core.SolverVariable solverVariable);

    void clear();

    androidx.constraintlayout.core.SolverVariable getKey();

    androidx.constraintlayout.core.SolverVariable getPivotCandidate(androidx.constraintlayout.core.LinearSystem linearSystem, boolean[] array);

    void initFromRow(androidx.constraintlayout.core.LinearSystem$Row row);

    boolean isEmpty();

    void updateFromFinalVariable(androidx.constraintlayout.core.LinearSystem linearSystem, androidx.constraintlayout.core.SolverVariable solverVariable, boolean flag);

    void updateFromRow(androidx.constraintlayout.core.LinearSystem linearSystem, androidx.constraintlayout.core.ArrayRow arrayRow, boolean flag);

    void updateFromSystem(androidx.constraintlayout.core.LinearSystem linearSystem);
}
