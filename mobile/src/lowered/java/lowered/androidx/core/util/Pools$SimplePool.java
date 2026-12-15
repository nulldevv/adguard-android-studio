package lowered.androidx.core.util;

/** Pools.kt (androidx.core.util.Pools$SimplePool) */
public final class Pools$SimplePool {
    /** [Ljava/lang/Object; */
    public Object[] pool;
    public int poolSize;

    /** <init>(I)V */
    public static void initialize(Object self, int maxPoolSize) throws Throwable {
        Object o0 = null, oA1 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.java.lang.Object) self).$init();
                    if (maxPoolSize <= 0) { block = 2; continue; }
                case 1:
                    oA1 = new api.java.lang.Object[maxPoolSize];
                    ((api.androidx.core.util.Pools$SimplePool) self).pool = oA1;
                    return;
                case 2:
                    oA1 = api.java.lang.IllegalArgumentException.$allocate();
                    o0 = "The max pool size must be > 0";
                    o0 = ((api.java.lang.Object) o0).$toString();
                    ((api.java.lang.IllegalArgumentException) oA1).$init(o0);
                    throw (Throwable) oA1;
            }
        }
    }

    /** isInPool(Ljava/lang/Object;)Z */
    public static int isInPool(Object self, Object instance) throws Throwable {
        Object o1 = null, o3 = null;
        int i0 = 0, i1 = 0, i2 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.androidx.core.util.Pools$SimplePool) self).poolSize;
                    i1 = 0;
                    o1 = null;
                    i2 = i1;
                case 1:
                    if (i2 >= i0) { block = 5; continue; }
                case 2:
                    o3 = ((api.androidx.core.util.Pools$SimplePool) self).pool;
                    o3 = ((Object[]) o3)[i2];
                    if (o3 != instance) { block = 4; continue; }
                case 3:
                    iA1 = 1;
                    return iA1;
                case 4:
                    i2 = i2 + 1;
                    block = 1; continue;
                case 5:
                    return i1;
            }
        }
    }

    /** acquire()Ljava/lang/Object; */
    public static Object acquire(Object self) throws Throwable {
        Object o1 = null, o2 = null, o3 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.androidx.core.util.Pools$SimplePool) self).poolSize;
                    i1 = 0;
                    o1 = null;
                    if (i0 <= 0) { block = 2; continue; }
                case 1:
                    i0 = i0 + -1;
                    o2 = ((api.androidx.core.util.Pools$SimplePool) self).pool;
                    o2 = ((Object[]) o2)[i0];
                    o3 = "null cannot be cast to non-null type T of androidx.core.util.Pools.SimplePool";
                    api.kotlin.jvm.internal.Intrinsics.e(o2, o3);
                    o3 = ((api.androidx.core.util.Pools$SimplePool) self).pool;
                    ((Object[]) o3)[i0] = o1;
                    i0 = ((api.androidx.core.util.Pools$SimplePool) self).poolSize;
                    i0 = i0 + -1;
                    ((api.androidx.core.util.Pools$SimplePool) self).poolSize = i0;
                    return o2;
                case 2:
                    return o1;
            }
        }
    }

    /** release(Ljava/lang/Object;)Z */
    public static int release(Object self, Object instance) throws Throwable {
        Object o0 = null, o2 = null;
        int i0 = 0, i1 = 0, i3 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "instance";
                    api.kotlin.jvm.internal.Intrinsics.g(instance, o0);
                    i0 = ((api.androidx.core.util.Pools$SimplePool) self).isInPool(instance);
                    i1 = 1;
                    i0 = i0 ^ i1;
                    if (i0 == 0) { block = 4; continue; }
                case 1:
                    i0 = ((api.androidx.core.util.Pools$SimplePool) self).poolSize;
                    o2 = ((api.androidx.core.util.Pools$SimplePool) self).pool;
                    i3 = java.lang.reflect.Array.getLength(o2);
                    if (i0 >= i3) { block = 3; continue; }
                case 2:
                    ((Object[]) o2)[i0] = instance;
                    i0 = i0 + i1;
                    ((api.androidx.core.util.Pools$SimplePool) self).poolSize = i0;
                    return i1;
                case 3:
                    iA1 = 0;
                    instance = null;
                    return iA1;
                case 4:
                    instance = api.java.lang.IllegalStateException.$allocate();
                    o0 = "Already in the pool!";
                    o0 = ((api.java.lang.Object) o0).$toString();
                    ((api.java.lang.IllegalStateException) instance).$init(o0);
                    throw (Throwable) instance;
            }
        }
    }
}
