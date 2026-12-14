package lowered.G;

/** G.n$t */
public final class n$t {
    /** LG/n; */
    public Object e;
    /** Lcom/adguard/corelibs/proxy/RequestProcessedEvent; */
    public Object i;
    /** Lcom/adguard/corelibs/proxy/TlsInfoEvent; */
    public Object j;

    /** <init>(LG/n;Lcom/adguard/corelibs/proxy/RequestProcessedEvent;Lcom/adguard/corelibs/proxy/TlsInfoEvent;)V */
    public static void initialize(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        int iA1 = 0;
        ((api.G.n$t) self).e = arg1;
        ((api.G.n$t) self).i = arg2;
        ((api.G.n$t) self).j = arg3;
        iA1 = 0;
        arg1 = null;
        ((api.kotlin.jvm.internal.r) self).$init(iA1);
        return;
    }

    /** invoke()Ljava/lang/Object; */
    public static Object invoke(Object self) throws Throwable {
        Object o0 = null;
        ((api.G.n$t) self).invoke();
        o0 = api.e7.E.a;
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
                    o0 = ((api.G.n$t) self).e;
                    api.G.n.Ib(o0);
                    o0 = ((api.G.n$t) self).i;
                    o1 = ((api.G.n$t) self).j;
                    o0 = api.G.l.e(o0, o1);
                    o1 = ((api.G.n$t) self).i;
                    o1 = ((api.com.adguard.corelibs.proxy.RequestProcessedEvent) o1).appName;
                    o0 = api.e7.t.a(o0, o1);
                    o1 = ((api.e7.n) o0).a();
                    o1 = bridge.Runtime.cast(o1, api.G.h.class);
                    o0 = ((api.e7.n) o0).b();
                    o0 = bridge.Runtime.cast(o0, api.java.lang.String.class);
                    o2 = ((api.G.n$t) self).e;
                    o2 = api.G.n.zb(o2);
                    o3 = api.e7.n.$allocate();
                    o4 = ((api.G.n$t) self).e;
                    o4 = api.G.n.Bb(o4);
                    l4 = ((api.G.n$h) o4).a();
                    o4 = api.java.lang.Long.valueOf(l4);
                    ((api.e7.n) o3).$init(o4, o1);
                    ((api.java.util.ArrayDeque) o2).addFirst(o3);
                case 1:
                    o1 = ((api.G.n$t) self).e;
                    o1 = api.G.n.zb(o1);
                    i1 = ((api.java.util.ArrayDeque) o1).size();
                    i2 = 10000;
                    if (i1 <= i2) { block = 3; continue; }
                case 2:
                    o1 = ((api.G.n$t) self).e;
                    o1 = api.G.n.zb(o1);
                    ((api.java.util.ArrayDeque) o1).pollLast();
                    block = 1; continue;
                case 3:
                    o1 = ((api.G.n$t) self).e;
                    o1 = api.G.n.yb(o1);
                    o2 = api.G.o.$allocate();
                    ((api.G.o) o2).$init(o0);
                    o0 = api.G.o.class;
                    o0 = api.kotlin.jvm.internal.H.b(o0);
                    ((api.m3.e) o1).a(o0, o2);
                    return;
            }
        }
    }
}
