package androidx.core.util;

/** Pools.kt */
public interface Pools$Pool {
    Object acquire();

    boolean release(Object object);
}
