package lowered.M8;

/** M8.q$a */
public final class q$a {
    /** Ljava/util/Iterator; */
    public Object e;
    public int i;
    /** LM8/q; */
    public Object j;

    /** <init>(LM8/q;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        ((api.M8.q$a) self).j = arg1;
        ((api.java.lang.Object) self).$init();
        arg1 = api.M8.q.d(arg1);
        arg1 = ((api.M8.h) arg1).iterator();
        ((api.M8.q$a) self).e = arg1;
        return;
    }

    /** a()V */
    public static void a(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.M8.q$a) self).i;
                    o1 = ((api.M8.q$a) self).j;
                    i1 = api.M8.q.e(o1);
                    if (i0 >= i1) { block = 3; continue; }
                case 1:
                    o0 = ((api.M8.q$a) self).e;
                    i0 = ((api.java.util.Iterator) o0).hasNext();
                    if (i0 == 0) { block = 3; continue; }
                case 2:
                    o0 = ((api.M8.q$a) self).e;
                    ((api.java.util.Iterator) o0).next();
                    i0 = ((api.M8.q$a) self).i;
                    i0 = i0 + 1;
                    ((api.M8.q$a) self).i = i0;
                    block = 0; continue;
                case 3:
                    return;
            }
        }
    }

    /** hasNext()Z */
    public static int hasNext(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.M8.q$a) self).a();
                    i0 = ((api.M8.q$a) self).i;
                    o1 = ((api.M8.q$a) self).j;
                    i1 = api.M8.q.c(o1);
                    if (i0 >= i1) { block = 3; continue; }
                case 1:
                    o0 = ((api.M8.q$a) self).e;
                    i0 = ((api.java.util.Iterator) o0).hasNext();
                    if (i0 == 0) { block = 3; continue; }
                case 2:
                    i0 = 1;
                    block = 4; continue;
                case 3:
                    i0 = 0;
                    o0 = null;
                case 4:
                    return i0;
            }
        }
    }

    /** next()Ljava/lang/Object; */
    public static Object next(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.M8.q$a) self).a();
                    i0 = ((api.M8.q$a) self).i;
                    o1 = ((api.M8.q$a) self).j;
                    i1 = api.M8.q.c(o1);
                    if (i0 >= i1) { block = 2; continue; }
                case 1:
                    i0 = ((api.M8.q$a) self).i;
                    i0 = i0 + 1;
                    ((api.M8.q$a) self).i = i0;
                    o0 = ((api.M8.q$a) self).e;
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
