package lowered.E;

/** E.l$j */
public final class l$j {
    /** LE/l; */
    public Object e;
    /** Lcom/adguard/dnslibs/proxy/DnsRequestProcessedEvent; */
    public Object i;
    /** Landroid/util/SparseArray; */
    public Object j;

    /** <init>(LE/l;Lcom/adguard/dnslibs/proxy/DnsRequestProcessedEvent;Landroid/util/SparseArray;)V */
    public static void initialize(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        int iA1 = 0;
        ((api.E.l$j) self).e = arg1;
        ((api.E.l$j) self).i = arg2;
        ((api.E.l$j) self).j = arg3;
        iA1 = 0;
        arg1 = null;
        ((api.kotlin.jvm.internal.r) self).$init(iA1);
        return;
    }

    /** invoke()Ljava/lang/Object; */
    public static Object invoke(Object self) throws Throwable {
        Object o0 = null;
        ((api.E.l$j) self).invoke();
        o0 = api.m6.E.a;
        return o0;
    }

    /** invoke()V */
    public static void invoke$2(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null;
        int i1 = 0, i2 = 0;
        long l4 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.E.l$j) self).e;
                    api.E.l.Z1(o0);
                    o0 = ((api.E.l$j) self).i;
                    o1 = api.E.l$k.$allocate();
                    o2 = ((api.E.l$j) self).j;
                    ((api.E.l$k) o1).$init(o2);
                    o0 = api.E.j.d(o0, o1);
                    o1 = "com.adguard.dns";
                    o0 = api.m6.t.a(o0, o1);
                    o1 = ((api.m6.n) o0).a();
                    o1 = bridge.Runtime.cast(o1, api.E.h.class);
                    o0 = ((api.m6.n) o0).b();
                    o0 = bridge.Runtime.cast(o0, api.java.lang.String.class);
                    o2 = ((api.E.l$j) self).e;
                    o2 = api.E.l.R1(o2);
                    o3 = api.m6.n.$allocate();
                    o4 = ((api.E.l$j) self).e;
                    o4 = api.E.l.S1(o4);
                    l4 = ((api.E.l$d) o4).a();
                    o4 = api.java.lang.Long.valueOf(l4);
                    ((api.m6.n) o3).$init(o4, o1);
                    ((api.java.util.ArrayDeque) o2).addFirst(o3);
                case 1:
                    o1 = ((api.E.l$j) self).e;
                    o1 = api.E.l.R1(o1);
                    i1 = ((api.java.util.ArrayDeque) o1).size();
                    i2 = 10000;
                    if (i1 <= i2) { block = 3; continue; }
                case 2:
                    o1 = ((api.E.l$j) self).e;
                    o1 = api.E.l.R1(o1);
                    ((api.java.util.ArrayDeque) o1).pollLast();
                    block = 1; continue;
                case 3:
                    o1 = ((api.E.l$j) self).e;
                    o1 = api.E.l.O0(o1);
                    o2 = api.E.m.$allocate();
                    ((api.E.m) o2).$init(o0);
                    o0 = api.E.m.class;
                    o0 = api.kotlin.jvm.internal.G.b(o0);
                    ((api.p2.e) o1).b(o0, o2);
                    return;
            }
        }
    }
}
