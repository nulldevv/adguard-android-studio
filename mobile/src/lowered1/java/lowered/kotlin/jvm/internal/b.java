package lowered.kotlin.jvm.internal;

/** kotlin.jvm.internal.b */
public final class b {
    /** [Ljava/lang/Object; */
    public Object[] e;
    public int i;

    /** <init>([Ljava/lang/Object;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = "array";
        api.kotlin.jvm.internal.p.g(arg1, o0);
        ((api.java.lang.Object) self).$init();
        ((api.kotlin.jvm.internal.b) self).e = arg1;
        return;
    }

    /** hasNext()Z */
    public static int hasNext(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.kotlin.jvm.internal.b) self).i;
                    o1 = ((api.kotlin.jvm.internal.b) self).e;
                    i1 = java.lang.reflect.Array.getLength(o1);
                    if (i0 >= i1) { block = 2; continue; }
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

    /** next()Ljava/lang/Object; */
    public static Object next(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0, i2 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    try {
                        o0 = ((api.kotlin.jvm.internal.b) self).e;
                        i1 = ((api.kotlin.jvm.internal.b) self).i;
                        i2 = i1 + 1;
                        ((api.kotlin.jvm.internal.b) self).i = i2;
                        o0 = ((Object[]) o0)[i1];
                    } catch (caught.api.java.lang.ArrayIndexOutOfBoundsException error) {
                        caughtError = error;
                        block = 2; continue;
                    }
                case 1:
                    return o0;
                case 2:
                    o0 = caughtError;
                    i1 = ((api.kotlin.jvm.internal.b) self).i;
                    i1 = i1 + -1;
                    ((api.kotlin.jvm.internal.b) self).i = i1;
                    o1 = api.java.util.NoSuchElementException.$allocate();
                    o0 = ((api.java.lang.Throwable) o0).getMessage();
                    ((api.java.util.NoSuchElementException) o1).$init(o0);
                    throw (Throwable) o1;
            }
        }
    }

    /** remove()V */
    public static void remove(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = api.java.lang.UnsupportedOperationException.$allocate();
        o1 = "Operation is not supported for read-only collection";
        ((api.java.lang.UnsupportedOperationException) o0).$init(o1);
        throw (Throwable) o0;
    }
}
