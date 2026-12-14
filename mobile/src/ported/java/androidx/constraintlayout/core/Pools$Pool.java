package androidx.constraintlayout.core;

/** Pools.java */
interface Pools$Pool {
    Object acquire();

    boolean release(Object object);

    void releaseAll(Object[] array, int value);
}
