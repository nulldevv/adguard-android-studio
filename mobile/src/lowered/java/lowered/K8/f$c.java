package lowered.K8;

/** K8.f$c */
public final class f$c {
    public int i;
    /** LK8/f; */
    public Object j;

    /** <init>(LK8/f;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA1 = 0;
        ((api.K8.f$c) self).j = arg1;
        i0 = 0;
        o0 = null;
        ((api.K8.f$d) self).$init(o0);
        iA1 = api.K8.f.b(arg1);
        ((api.K8.f$c) self).i = iA1;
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
                    o0 = ((api.K8.f$c) self).j;
                    i0 = api.K8.f.d(o0);
                    i1 = ((api.K8.f$c) self).i;
                    if (i0 != i1) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    o0 = api.java.util.ConcurrentModificationException.$allocate();
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    o2 = "ModCount: ";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    o2 = ((api.K8.f$c) self).j;
                    i2 = api.K8.f.e(o2);
                    ((api.java.lang.StringBuilder) o1).append(i2);
                    o2 = "; expected: ";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    i2 = ((api.K8.f$c) self).i;
                    ((api.java.lang.StringBuilder) o1).append(i2);
                    o1 = ((api.java.lang.StringBuilder) o1).$toString();
                    ((api.java.util.ConcurrentModificationException) o0).$init(o1);
                    throw (Throwable) o0;
            }
        }
    }

    /** b()Ljava/lang/Object; */
    public static Object b(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.K8.f$c) self).j;
        o0 = api.K8.f.c(o0);
        return o0;
    }

    /** remove()V */
    public static void remove(Object self) throws Throwable {
        Object o0 = null;
        ((api.K8.f$c) self).a();
        o0 = ((api.K8.f$c) self).j;
        ((api.K8.f) o0).clear();
        return;
    }
}
