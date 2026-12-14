package lowered.f7;

/** f7.c$c */
public final class c$c {
    /** Lf7/c; */
    public Object j;

    /** <init>(Lf7/c;I)V */
    public static void initialize(Object self, Object arg1, int arg2) throws Throwable {
        Object o0 = null;
        int iA1 = 0;
        ((api.f7.c$c) self).j = arg1;
        ((api.f7.c$b) self).$init(arg1);
        o0 = api.f7.c.e;
        iA1 = ((api.f7.a) arg1).size();
        ((api.f7.c$a) o0).c(arg2, iA1);
        ((api.f7.c$b) self).b(arg2);
        return;
    }

    /** add(Ljava/lang/Object;)V */
    public static void add(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        arg1 = api.java.lang.UnsupportedOperationException.$allocate();
        o0 = "Operation is not supported for read-only collection";
        ((api.java.lang.UnsupportedOperationException) arg1).$init(o0);
        throw (Throwable) arg1;
    }

    /** hasPrevious()Z */
    public static int hasPrevious(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.f7.c$b) self).a();
                    if (i0 <= 0) { block = 2; continue; }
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

    /** nextIndex()I */
    public static int nextIndex(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.f7.c$b) self).a();
        return i0;
    }

    /** previous()Ljava/lang/Object; */
    public static Object previous(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.f7.c$c) self).hasPrevious();
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    o0 = ((api.f7.c$c) self).j;
                    i1 = ((api.f7.c$b) self).a();
                    i1 = i1 + -1;
                    ((api.f7.c$b) self).b(i1);
                    i1 = ((api.f7.c$b) self).a();
                    o0 = ((api.f7.c) o0).get(i1);
                    return o0;
                case 2:
                    o0 = api.java.util.NoSuchElementException.$allocate();
                    ((api.java.util.NoSuchElementException) o0).$init();
                    throw (Throwable) o0;
            }
        }
    }

    /** previousIndex()I */
    public static int previousIndex(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.f7.c$b) self).a();
        i0 = i0 + -1;
        return i0;
    }

    /** set(Ljava/lang/Object;)V */
    public static void set(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        arg1 = api.java.lang.UnsupportedOperationException.$allocate();
        o0 = "Operation is not supported for read-only collection";
        ((api.java.lang.UnsupportedOperationException) arg1).$init(o0);
        throw (Throwable) arg1;
    }
}
