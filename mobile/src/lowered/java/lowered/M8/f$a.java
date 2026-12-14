package lowered.M8;

/** M8.f$a */
public final class f$a {
    /** Ljava/util/Iterator; */
    public Object e;
    /** Ljava/util/Iterator; */
    public Object i;
    /** LM8/f; */
    public Object j;

    /** <init>(LM8/f;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        ((api.M8.f$a) self).j = arg1;
        ((api.java.lang.Object) self).$init();
        arg1 = api.M8.f.d(arg1);
        arg1 = ((api.M8.h) arg1).iterator();
        ((api.M8.f$a) self).e = arg1;
        return;
    }

    /** a()Z */
    public static int a(Object self) throws Throwable {
        Object o0 = null, o2 = null, o3 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.M8.f$a) self).i;
                    if (o0 == null) { block = 3; continue; }
                case 1:
                    i0 = ((api.java.util.Iterator) o0).hasNext();
                    if (i0 != 0) { block = 3; continue; }
                case 2:
                    i0 = 0;
                    o0 = null;
                    ((api.M8.f$a) self).i = o0;
                case 3:
                    o0 = ((api.M8.f$a) self).i;
                    i1 = 1;
                    if (o0 != null) { block = 8; continue; }
                case 4:
                    o0 = ((api.M8.f$a) self).e;
                    i0 = ((api.java.util.Iterator) o0).hasNext();
                    if (i0 != 0) { block = 6; continue; }
                case 5:
                    i0 = 0;
                    o0 = null;
                    return i0;
                case 6:
                    o0 = ((api.M8.f$a) self).e;
                    o0 = ((api.java.util.Iterator) o0).next();
                    o2 = ((api.M8.f$a) self).j;
                    o2 = api.M8.f.c(o2);
                    o3 = ((api.M8.f$a) self).j;
                    o3 = api.M8.f.e(o3);
                    o0 = ((api.kotlin.jvm.functions.Function1) o3).invoke(o0);
                    o0 = ((api.kotlin.jvm.functions.Function1) o2).invoke(o0);
                    o0 = bridge.Runtime.cast(o0, api.java.util.Iterator.class);
                    i2 = ((api.java.util.Iterator) o0).hasNext();
                    if (i2 == 0) { block = 3; continue; }
                case 7:
                    ((api.M8.f$a) self).i = o0;
                case 8:
                    return i1;
            }
        }
    }

    /** hasNext()Z */
    public static int hasNext(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.M8.f$a) self).a();
        return i0;
    }

    /** next()Ljava/lang/Object; */
    public static Object next(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.M8.f$a) self).a();
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    o0 = ((api.M8.f$a) self).i;
                    api.kotlin.jvm.internal.p.d(o0);
                    o0 = ((api.java.util.Iterator) o0).next();
                    return o0;
                case 2:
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
