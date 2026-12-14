package lowered.X2;

/** X2.e */
public final class e {

    /** <init>(Ljava/util/List;Lkotlin/jvm/functions/Function1;)V */
    public static void initialize(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o2 = null;
        int i0 = 0, i1 = 0, i3 = 0, iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "columns";
                    api.kotlin.jvm.internal.p.f(arg1, o0);
                    o0 = "print";
                    api.kotlin.jvm.internal.p.f(arg2, o0);
                    ((api.X2.d) self).$init(arg2);
                    ((api.X2.d) self).g(arg1);
                    arg1 = ((api.java.lang.Iterable) arg1).iterator();
                    iA2 = 0;
                    arg2 = null;
                case 1:
                    i0 = ((api.java.util.Iterator) arg1).hasNext();
                    if (i0 == 0) { block = 5; continue; }
                case 2:
                    o0 = ((api.java.util.Iterator) arg1).next();
                    i1 = iA2 + 1;
                    if (iA2 >= 0) { block = 4; continue; }
                case 3:
                    api.n6.q.w();
                case 4:
                    o0 = bridge.Runtime.cast(o0, api.java.lang.String.class);
                    arg2 = api.java.lang.Integer.valueOf(iA2);
                    o2 = ((api.X2.d) self).d();
                    i0 = ((api.java.lang.String) o0).length();
                    i3 = ((api.X2.d) self).c();
                    i0 = i0 + i3;
                    i3 = ((api.X2.d) self).b();
                    i0 = i0 + i3;
                    o0 = api.java.lang.Integer.valueOf(i0);
                    ((api.java.util.Map) o2).put(arg2, o0);
                    iA2 = i1;
                    block = 1; continue;
                case 5:
                    return;
            }
        }
    }

    /** i(LB6/a;)V */
    public static void i(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = "block";
        api.kotlin.jvm.internal.p.f(arg1, o0);
        arg1 = ((api.B6.a) arg1).invoke();
        arg1 = bridge.Runtime.cast(arg1, api.java.util.List.class);
        ((api.X2.d) self).a(arg1);
        return;
    }
}
