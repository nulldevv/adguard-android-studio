package lowered.K2;

/** K2.d$i$a */
public final class d$i$a {
    public int e;
    public String i;
    /** Ljava/util/List; */
    public Object j;

    /** <init>(ILjava/lang/String;Ljava/util/List;)V */
    public static void initialize(Object self, int arg1, Object arg2, Object arg3) throws Throwable {
        ((api.K2.d$i$a) self).e = arg1;
        ((api.K2.d$i$a) self).i = arg2;
        ((api.K2.d$i$a) self).j = arg3;
        arg1 = 1;
        ((api.kotlin.jvm.internal.r) self).$init(arg1);
        return;
    }

    /** invoke(Ljava/lang/Object;)Ljava/lang/Object; */
    public static Object invoke(Object self, Object arg1) throws Throwable {
        arg1 = bridge.Runtime.cast(arg1, api.java.util.List.class);
        ((api.K2.d$i$a) self).invoke(arg1);
        arg1 = api.m6.E.a;
        return arg1;
    }

    /** invoke(Ljava/util/List;)V */
    public static void invoke$2(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "list";
                    api.kotlin.jvm.internal.p.f(arg1, o0);
                    i0 = ((api.K2.d$i$a) self).e;
                    arg1 = ((api.java.lang.Iterable) arg1).iterator();
                case 1:
                    i1 = ((api.java.util.Iterator) arg1).hasNext();
                    if (i1 == 0) { block = 4; continue; }
                case 2:
                    o1 = ((api.java.util.Iterator) arg1).next();
                    o2 = o1;
                    o2 = bridge.Runtime.cast(o2, api.L2.b.class);
                    i2 = ((api.L2.b) o2).a();
                    if (i2 != i0) { block = 1; continue; }
                case 3:
                    block = 5; continue;
                case 4:
                    i1 = 0;
                    o1 = null;
                case 5:
                    o1 = bridge.Runtime.cast(o1, api.L2.b.class);
                    if (o1 == null) { block = 7; continue; }
                case 6:
                    arg1 = ((api.K2.d$i$a) self).i;
                    o0 = ((api.K2.d$i$a) self).j;
                    ((api.L2.b) o1).e(arg1);
                    ((api.L2.b) o1).f(o0);
                case 7:
                    return;
            }
        }
    }
}
