package lowered.f2;

/** TabFragment.kt (f2.L$y$a$a$a) */
public final class TabFragment$y$a$a$a {
    /** Ljava/util/List; */
    public Object e;
    public String i;
    /** Lf2/L; */
    public Object j;
    /** Ly4/b; */
    public Object k;

    /** <init>(Ljava/util/List;Ljava/lang/String;Lf2/L;Ly4/b;)V */
    public static void initialize(Object self, Object arg1, Object arg2, Object arg3, Object arg4) throws Throwable {
        int iA1 = 0;
        ((api.f2.TabFragment$y$a$a$a) self).e = arg1;
        ((api.f2.TabFragment$y$a$a$a) self).i = arg2;
        ((api.f2.TabFragment$y$a$a$a) self).j = arg3;
        ((api.f2.TabFragment$y$a$a$a) self).k = arg4;
        iA1 = 1;
        ((api.kotlin.jvm.internal.Lambda) self).$init(iA1);
        return;
    }

    /** invoke(Ljava/lang/Object;)Ljava/lang/Object; */
    public static Object invoke(Object self, Object arg1) throws Throwable {
        arg1 = bridge.Runtime.cast(arg1, api.java.util.List.class);
        ((api.f2.TabFragment$y$a$a$a) self).invoke(arg1);
        arg1 = api.e7.Unit.a;
        return arg1;
    }

    /** invoke(Ljava/util/List;)V */
    public static void invoke$2(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null, o10 = null, o11 = null;
        int i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "$this$entities";
                    api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
                    o0 = ((api.f2.TabFragment$y$a$a$a) self).e;
                    o7 = ((api.f2.TabFragment$y$a$a$a) self).i;
                    o8 = ((api.f2.TabFragment$y$a$a$a) self).j;
                    o9 = ((api.f2.TabFragment$y$a$a$a) self).k;
                    o10 = api.java.util.ArrayList.$allocate();
                    i1 = 10;
                    i1 = api.f7.q.x(o0, i1);
                    ((api.java.util.ArrayList) o10).$init(i1);
                    o0 = ((api.java.lang.Iterable) o0).iterator();
                case 1:
                    i1 = ((api.java.util.Iterator) o0).hasNext();
                    if (i1 == 0) { block = 3; continue; }
                case 2:
                    o1 = ((api.java.util.Iterator) o0).next();
                    o1 = bridge.Runtime.cast(o1, api.s1.OtherBrowsers.class);
                    o11 = api.f2.TabFragment$y$a$a$c.$allocate();
                    o4 = ((api.java.lang.Enum) o1).name();
                    o5 = ((api.s1.OtherBrowsers) o1).getPackageName();
                    o1 = o11;
                    o2 = o8;
                    o3 = o9;
                    o6 = o7;
                    ((api.f2.TabFragment$y$a$a$c) o1).$init(o2, o3, o4, o5, o6);
                    ((api.java.util.Collection) o10).add(o11);
                    block = 1; continue;
                case 3:
                    ((api.java.util.List) arg1).addAll(o10);
                    return;
            }
        }
    }
}
