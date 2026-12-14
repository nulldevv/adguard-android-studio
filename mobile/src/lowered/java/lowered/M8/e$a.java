package lowered.M8;

/** M8.e$a */
public final class e$a {
    /** Ljava/util/Iterator; */
    public Object e;
    public int i;
    /** Ljava/lang/Object; */
    public Object j;
    /** LM8/e; */
    public Object k;

    /** <init>(LM8/e;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        int iA1 = 0;
        ((api.M8.e$a) self).k = arg1;
        ((api.java.lang.Object) self).$init();
        arg1 = api.M8.e.e(arg1);
        arg1 = ((api.M8.h) arg1).iterator();
        ((api.M8.e$a) self).e = arg1;
        iA1 = -1;
        ((api.M8.e$a) self).i = iA1;
        return;
    }

    /** a()V */
    public static void a(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.M8.e$a) self).e;
                    i0 = ((api.java.util.Iterator) o0).hasNext();
                    if (i0 == 0) { block = 3; continue; }
                case 1:
                    o0 = ((api.M8.e$a) self).e;
                    o0 = ((api.java.util.Iterator) o0).next();
                    o1 = ((api.M8.e$a) self).k;
                    o1 = api.M8.e.c(o1);
                    o1 = ((api.kotlin.jvm.functions.Function1) o1).invoke(o0);
                    o1 = bridge.Runtime.cast(o1, api.java.lang.Boolean.class);
                    i1 = ((api.java.lang.Boolean) o1).booleanValue();
                    o2 = ((api.M8.e$a) self).k;
                    i2 = api.M8.e.d(o2);
                    if (i1 != i2) { block = 0; continue; }
                case 2:
                    ((api.M8.e$a) self).j = o0;
                    i0 = 1;
                    ((api.M8.e$a) self).i = i0;
                    return;
                case 3:
                    i0 = 0;
                    o0 = null;
                    ((api.M8.e$a) self).i = i0;
                    return;
            }
        }
    }

    /** hasNext()Z */
    public static int hasNext(Object self) throws Throwable {
        Object o1 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.M8.e$a) self).i;
                    i1 = -1;
                    if (i0 != i1) { block = 2; continue; }
                case 1:
                    ((api.M8.e$a) self).a();
                case 2:
                    i0 = ((api.M8.e$a) self).i;
                    i1 = 1;
                    if (i0 != i1) { block = 4; continue; }
                case 3:
                    block = 5; continue;
                case 4:
                    i1 = 0;
                    o1 = null;
                case 5:
                    return i1;
            }
        }
    }

    /** next()Ljava/lang/Object; */
    public static Object next(Object self) throws Throwable {
        Object o0 = null, o2 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.M8.e$a) self).i;
                    i1 = -1;
                    if (i0 != i1) { block = 2; continue; }
                case 1:
                    ((api.M8.e$a) self).a();
                case 2:
                    i0 = ((api.M8.e$a) self).i;
                    if (i0 == 0) { block = 4; continue; }
                case 3:
                    o0 = ((api.M8.e$a) self).j;
                    i2 = 0;
                    o2 = null;
                    ((api.M8.e$a) self).j = o2;
                    ((api.M8.e$a) self).i = i1;
                    return o0;
                case 4:
                    o0 = api.java.util.NoSuchElementException.$allocate();
                    ((api.java.util.NoSuchElementException) o0).$init();
                    throw (Throwable) o0;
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
