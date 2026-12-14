package androidx.constraintlayout.core;

/** Cache.java */
public class Cache {
    androidx.constraintlayout.core.Pools$Pool arrayRowPool;
    androidx.constraintlayout.core.SolverVariable[] mIndexedVariables;
    androidx.constraintlayout.core.Pools$Pool optimizedArrayRowPool;
    androidx.constraintlayout.core.Pools$Pool solverVariablePool;

    public Cache() {
        androidx.constraintlayout.core.Pools$SimplePool simplePool = new androidx.constraintlayout.core.Pools$SimplePool(256);
        this.optimizedArrayRowPool = simplePool;
        androidx.constraintlayout.core.Pools$SimplePool simplePool2 = new androidx.constraintlayout.core.Pools$SimplePool(256);
        this.arrayRowPool = simplePool2;
        androidx.constraintlayout.core.Pools$SimplePool simplePool3 = new androidx.constraintlayout.core.Pools$SimplePool(256);
        this.solverVariablePool = simplePool3;
        androidx.constraintlayout.core.SolverVariable[] array = new androidx.constraintlayout.core.SolverVariable[32];
        this.mIndexedVariables = array;
    }
}
