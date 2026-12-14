package lowered.U7;

/** U7.b$a */
public final class b$a {
    /** Ljava/util/Iterator; */
    public Object e;
    public int i;

    /** <init>(LU7/b;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int iA1 = 0;
        ((api.java.lang.Object) self).$init();
        o0 = api.U7.b.c(arg1);
        o0 = ((api.U7.h) o0).iterator();
        ((api.U7.b$a) self).e = o0;
        iA1 = api.U7.b.b(arg1);
        ((api.U7.b$a) self).i = iA1;
        return;
    }

    /** a()V */
    public static void a(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.U7.b$a) self).i;
                    if (i0 <= 0) { block = 3; continue; }
                case 1:
                    o0 = ((api.U7.b$a) self).e;
                    i0 = ((api.java.util.Iterator) o0).hasNext();
                    if (i0 == 0) { block = 3; continue; }
                case 2:
                    o0 = ((api.U7.b$a) self).e;
                    ((api.java.util.Iterator) o0).next();
                    i0 = ((api.U7.b$a) self).i;
                    i0 = i0 + -1;
                    ((api.U7.b$a) self).i = i0;
                    block = 0; continue;
                case 3:
                    return;
            }
        }
    }

    /** hasNext()Z */
    public static int hasNext(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        ((api.U7.b$a) self).a();
        o0 = ((api.U7.b$a) self).e;
        i0 = ((api.java.util.Iterator) o0).hasNext();
        return i0;
    }

    /** next()Ljava/lang/Object; */
    public static Object next(Object self) throws Throwable {
        Object o0 = null;
        ((api.U7.b$a) self).a();
        o0 = ((api.U7.b$a) self).e;
        o0 = ((api.java.util.Iterator) o0).next();
        return o0;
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
