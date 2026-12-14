package lowered.L;

/** L.m */
public final class m {
    /** Ll4/c; */
    public Object a;
    /** Lm3/N; */
    public Object b;
    /** Ll4/e; */
    public Object c;
    /** Le4/f; */
    public Object d;
    /** Ljava/util/HashMap; */
    public Object e;

    /** <init>(Ll4/c;Lm3/N;)V */
    public static void initialize(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o2 = null;
        long l0 = 0L;
        o0 = "fsAdapter";
        api.kotlin.jvm.internal.p.g(arg1, o0);
        o0 = "threading";
        api.kotlin.jvm.internal.p.g(arg2, o0);
        ((api.java.lang.Object) self).$init();
        ((api.L.m) self).a = arg1;
        ((api.L.m) self).b = arg2;
        arg1 = ((api.l4.c) arg1).s();
        l0 = api.java.lang.System.currentTimeMillis();
        arg2 = api.java.lang.StringBuilder.$allocate();
        ((api.java.lang.StringBuilder) arg2).$init();
        o2 = "impex_space_";
        ((api.java.lang.StringBuilder) arg2).append(o2);
        ((api.java.lang.StringBuilder) arg2).append(l0);
        arg2 = ((api.java.lang.StringBuilder) arg2).$toString();
        arg1 = ((api.l4.e) arg1).b(arg2);
        ((api.L.m) self).c = arg1;
        arg1 = api.e4.f.$allocate();
        ((api.e4.f) arg1).$init();
        ((api.L.m) self).d = arg1;
        arg1 = api.java.util.HashMap.$allocate();
        ((api.java.util.HashMap) arg1).$init();
        ((api.L.m) self).e = arg1;
        return;
    }

    /** a()V */
    public static void a(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.L.m) self).d;
                    o0 = ((api.e4.f) o0).b();
                    o0 = ((api.java.lang.Iterable) o0).iterator();
                case 1:
                    i1 = ((api.java.util.Iterator) o0).hasNext();
                    if (i1 == 0) { block = 3; continue; }
                case 2:
                    o1 = ((api.java.util.Iterator) o0).next();
                    o1 = bridge.Runtime.cast(o1, api.t7.a.class);
                    ((api.t7.a) o1).invoke();
                    block = 1; continue;
                case 3:
                    o0 = ((api.L.m) self).a;
                    o1 = ((api.L.m) self).c;
                    ((api.l4.c) o0).m(o1);
                    return;
            }
        }
    }

    /** b()Lr0/a; */
    public static Object b(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null;
        o6 = api.O.a.$allocate();
        o1 = ((api.L.m) self).c;
        o2 = ((api.L.m) self).d;
        o3 = ((api.L.m) self).e;
        o4 = ((api.L.m) self).a;
        o5 = ((api.L.m) self).b;
        o0 = o6;
        ((api.O.a) o0).$init(o1, o2, o3, o4, o5);
        return o6;
    }
}
