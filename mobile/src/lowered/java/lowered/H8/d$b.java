package lowered.H8;

/** H8.d$b */
public final class d$b {
    public int j;
    /** LH8/d; */
    public Object k;

    /** <init>(LH8/d;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        int iA1 = 0;
        ((api.H8.d$b) self).k = arg1;
        ((api.f7.b) self).$init();
        iA1 = -1;
        ((api.H8.d$b) self).j = iA1;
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
                    i0 = ((api.H8.d$b) self).j;
                    i0 = i0 + 1;
                    ((api.H8.d$b) self).j = i0;
                    o1 = ((api.H8.d$b) self).k;
                    o1 = api.H8.d.c(o1);
                    i1 = java.lang.reflect.Array.getLength(o1);
                    if (i0 >= i1) { block = 2; continue; }
                case 1:
                    o0 = ((api.H8.d$b) self).k;
                    o0 = api.H8.d.c(o0);
                    i1 = ((api.H8.d$b) self).j;
                    o0 = ((Object[]) o0)[i1];
                    if (o0 == null) { block = 0; continue; }
                case 2:
                    i0 = ((api.H8.d$b) self).j;
                    o1 = ((api.H8.d$b) self).k;
                    o1 = api.H8.d.c(o1);
                    i1 = java.lang.reflect.Array.getLength(o1);
                    if (i0 < i1) { block = 4; continue; }
                case 3:
                    ((api.f7.b) self).b();
                    block = 5; continue;
                case 4:
                    o0 = ((api.H8.d$b) self).k;
                    o0 = api.H8.d.c(o0);
                    i1 = ((api.H8.d$b) self).j;
                    o0 = ((Object[]) o0)[i1];
                    o1 = "null cannot be cast to non-null type T of org.jetbrains.kotlin.util.ArrayMapImpl";
                    api.kotlin.jvm.internal.p.e(o0, o1);
                    ((api.f7.b) self).c(o0);
                case 5:
                    return;
            }
        }
    }
}
