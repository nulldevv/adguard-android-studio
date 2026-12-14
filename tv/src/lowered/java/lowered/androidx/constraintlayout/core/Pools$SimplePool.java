package lowered.androidx.constraintlayout.core;

/** androidx.constraintlayout.core.Pools$SimplePool */
public final class Pools$SimplePool {
    /** [Ljava/lang/Object; */
    public Object[] mPool;
    public int mPoolSize;

    /** <init>(I)V */
    public static void initialize(Object self, int arg1) throws Throwable {
        Object o0 = null, oA1 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.java.lang.Object) self).$init();
                    if (arg1 <= 0) { block = 2; continue; }
                case 1:
                    oA1 = new api.java.lang.Object[arg1];
                    ((api.androidx.constraintlayout.core.Pools$SimplePool) self).mPool = oA1;
                    return;
                case 2:
                    oA1 = api.java.lang.IllegalArgumentException.$allocate();
                    o0 = "The max pool size must be > 0";
                    ((api.java.lang.IllegalArgumentException) oA1).$init(o0);
                    throw (Throwable) oA1;
            }
        }
    }

    /** isInPool(Ljava/lang/Object;)Z */
    public static int isInPool(Object self, Object arg1) throws Throwable {
        Object o0 = null, o2 = null;
        int i0 = 0, i1 = 0, i2 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 0;
                    o0 = null;
                    i1 = i0;
                case 1:
                    i2 = ((api.androidx.constraintlayout.core.Pools$SimplePool) self).mPoolSize;
                    if (i1 >= i2) { block = 5; continue; }
                case 2:
                    o2 = ((api.androidx.constraintlayout.core.Pools$SimplePool) self).mPool;
                    o2 = ((Object[]) o2)[i1];
                    if (o2 != arg1) { block = 4; continue; }
                case 3:
                    iA1 = 1;
                    return iA1;
                case 4:
                    i1 = i1 + 1;
                    block = 1; continue;
                case 5:
                    return i0;
            }
        }
    }

    /** acquire()Ljava/lang/Object; */
    public static Object acquire(Object self) throws Throwable {
        Object o1 = null, o3 = null, o4 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.androidx.constraintlayout.core.Pools$SimplePool) self).mPoolSize;
                    i1 = 0;
                    o1 = null;
                    if (i0 <= 0) { block = 2; continue; }
                case 1:
                    i2 = i0 + -1;
                    o3 = ((api.androidx.constraintlayout.core.Pools$SimplePool) self).mPool;
                    o4 = ((Object[]) o3)[i2];
                    ((Object[]) o3)[i2] = o1;
                    i0 = i0 + -1;
                    ((api.androidx.constraintlayout.core.Pools$SimplePool) self).mPoolSize = i0;
                    return o4;
                case 2:
                    return o1;
            }
        }
    }

    /** release(Ljava/lang/Object;)Z */
    public static int release(Object self, Object arg1) throws Throwable {
        Object o1 = null;
        int i0 = 0, i2 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.androidx.constraintlayout.core.Pools$SimplePool) self).mPoolSize;
                    o1 = ((api.androidx.constraintlayout.core.Pools$SimplePool) self).mPool;
                    i2 = java.lang.reflect.Array.getLength(o1);
                    if (i0 >= i2) { block = 2; continue; }
                case 1:
                    ((Object[]) o1)[i0] = arg1;
                    iA1 = 1;
                    i0 = i0 + iA1;
                    ((api.androidx.constraintlayout.core.Pools$SimplePool) self).mPoolSize = i0;
                    return iA1;
                case 2:
                    iA1 = 0;
                    arg1 = null;
                    return iA1;
            }
        }
    }

    /** releaseAll([Ljava/lang/Object;I)V */
    public static void releaseAll(Object self, Object arg1, int arg2) throws Throwable {
        Object o0 = null, o1 = null, o3 = null;
        int i0 = 0, i2 = 0, i4 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = java.lang.reflect.Array.getLength(arg1);
                    if (arg2 <= i0) { block = 2; continue; }
                case 1:
                    arg2 = java.lang.reflect.Array.getLength(arg1);
                case 2:
                    i0 = 0;
                    o0 = null;
                case 3:
                    if (i0 >= arg2) { block = 7; continue; }
                case 4:
                    o1 = ((Object[]) arg1)[i0];
                    i2 = ((api.androidx.constraintlayout.core.Pools$SimplePool) self).mPoolSize;
                    o3 = ((api.androidx.constraintlayout.core.Pools$SimplePool) self).mPool;
                    i4 = java.lang.reflect.Array.getLength(o3);
                    if (i2 >= i4) { block = 6; continue; }
                case 5:
                    ((Object[]) o3)[i2] = o1;
                    i2 = i2 + 1;
                    ((api.androidx.constraintlayout.core.Pools$SimplePool) self).mPoolSize = i2;
                case 6:
                    i0 = i0 + 1;
                    block = 3; continue;
                case 7:
                    return;
            }
        }
    }
}
