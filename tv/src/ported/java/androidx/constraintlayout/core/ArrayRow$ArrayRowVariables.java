package androidx.constraintlayout.core;

/** ArrayRow.java */
public interface ArrayRow$ArrayRowVariables {
    void add(androidx.constraintlayout.core.SolverVariable solverVariable, float value, boolean flag);

    void clear();

    boolean contains(androidx.constraintlayout.core.SolverVariable solverVariable);

    void display();

    void divideByAmount(float value);

    float get(androidx.constraintlayout.core.SolverVariable solverVariable);

    int getCurrentSize();

    androidx.constraintlayout.core.SolverVariable getVariable(int value);

    float getVariableValue(int value);

    int indexOf(androidx.constraintlayout.core.SolverVariable solverVariable);

    void invert();

    void put(androidx.constraintlayout.core.SolverVariable solverVariable, float value);

    float remove(androidx.constraintlayout.core.SolverVariable solverVariable, boolean flag);

    int sizeInBytes();

    float use(androidx.constraintlayout.core.ArrayRow arrayRow, boolean flag);
}
