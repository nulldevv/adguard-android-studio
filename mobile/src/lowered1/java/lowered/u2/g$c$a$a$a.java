package lowered.u2;

/** u2.g$c$a$a$a */
public final class g$c$a$a$a {
    /** Ljava/util/List; */
    public Object e;
    public String i;
    /** Lp0/a; */
    public Object j;

    /** <init>(Ljava/util/List;Ljava/lang/String;Lp0/a;)V */
    public static void initialize(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        int iA1 = 0;
        ((api.u2.g$c$a$a$a) self).e = arg1;
        ((api.u2.g$c$a$a$a) self).i = arg2;
        ((api.u2.g$c$a$a$a) self).j = arg3;
        iA1 = 1;
        ((api.kotlin.jvm.internal.r) self).$init(iA1);
        return;
    }

    /** invoke(Ljava/lang/Object;)Ljava/lang/Object; */
    public static Object invoke(Object self, Object arg1) throws Throwable {
        arg1 = bridge.Runtime.cast(arg1, api.java.util.List.class);
        ((api.u2.g$c$a$a$a) self).invoke(arg1);
        arg1 = api.e7.E.a;
        return arg1;
    }

    /** invoke(Ljava/util/List;)V */
    public static void invoke$2(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null;
        int i1 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "$this$entities";
                    api.kotlin.jvm.internal.p.g(arg1, o0);
                    o0 = api.u2.c.$allocate();
                    o1 = ((api.u2.g$c$a$a$a) self).e;
                    i1 = ((api.java.util.List) o1).size();
                    ((api.u2.c) o0).$init(i1);
                    ((api.java.util.List) arg1).add(o0);
                    o0 = ((api.u2.g$c$a$a$a) self).e;
                    o1 = ((api.u2.g$c$a$a$a) self).j;
                    o2 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o2).$init();
                    o0 = ((api.java.lang.Iterable) o0).iterator();
                case 1:
                    i3 = ((api.java.util.Iterator) o0).hasNext();
                    if (i3 == 0) { block = 3; continue; }
                case 2:
                    o3 = ((api.java.util.Iterator) o0).next();
                    o3 = bridge.Runtime.cast(o3, api.p1.d.class);
                    o4 = api.u2.e.$allocate();
                    o5 = api.u2.g.b(o1, o3);
                    o6 = api.u2.g.a(o1, o3);
                    o3 = ((api.p1.d) o3).a();
                    o3 = ((api.p1.a) o3).d();
                    ((api.u2.e) o4).$init(o5, o6, o3);
                    ((api.java.util.Collection) o2).add(o4);
                    block = 1; continue;
                case 3:
                    ((api.java.util.List) arg1).addAll(o2);
                    o0 = api.u2.b.$allocate();
                    o1 = ((api.u2.g$c$a$a$a) self).i;
                    ((api.u2.b) o0).$init(o1);
                    ((api.java.util.List) arg1).add(o0);
                    return;
            }
        }
    }
}
