package lowered.G;

/** G.n$v */
public final class n$v {
    /** LG/n; */
    public Object e;
    /** Lcom/adguard/corelibs/proxy/ConnectionInfo; */
    public Object i;
    /** Lcom/adguard/corelibs/network/Protocol; */
    public Object j;
    /** Lcom/adguard/filter/NativeFilterRule; */
    public Object k;

    /** <init>(LG/n;Lcom/adguard/corelibs/proxy/ConnectionInfo;Lcom/adguard/corelibs/network/Protocol;Lcom/adguard/filter/NativeFilterRule;)V */
    public static void initialize(Object self, Object arg1, Object arg2, Object arg3, Object arg4) throws Throwable {
        int iA1 = 0;
        ((api.G.n$v) self).e = arg1;
        ((api.G.n$v) self).i = arg2;
        ((api.G.n$v) self).j = arg3;
        ((api.G.n$v) self).k = arg4;
        iA1 = 0;
        arg1 = null;
        ((api.kotlin.jvm.internal.r) self).$init(iA1);
        return;
    }

    /** invoke()Ljava/lang/Object; */
    public static Object invoke(Object self) throws Throwable {
        Object o0 = null;
        ((api.G.n$v) self).invoke();
        o0 = api.e7.E.a;
        return o0;
    }

    /** invoke()V */
    public static void invoke$2(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o10 = null, o11 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        long l4 = 0L, l6 = 0L, l8 = 0L, l10 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.G.n$v) self).e;
                    api.G.n.Ib(o0);
                    o0 = ((api.G.n$v) self).i;
                    o3 = ((api.com.adguard.corelibs.proxy.ConnectionInfo) o0).getDstAddress();
                    if (o3 == null) { block = 3; continue; }
                case 1:
                    o0 = api.G5.e.n;
                    o0 = ((api.G5.e) o0).z(o3);
                case 2:
                    o4 = o0;
                    block = 4; continue;
                case 3:
                    i0 = 0;
                    o0 = null;
                    block = 2; continue;
                case 4:
                    o0 = api.G.h$d.$allocate();
                    o1 = ((api.G.n$v) self).i;
                    o2 = api.g.d.a(o1);
                    o1 = ((api.G.n$v) self).j;
                    o5 = api.G.l.c(o1, o4);
                    o1 = ((api.G.n$v) self).i;
                    l6 = ((api.com.adguard.corelibs.proxy.ConnectionInfo) o1).getCreationTime();
                    l8 = api.java.lang.System.currentTimeMillis();
                    o1 = ((api.G.n$v) self).i;
                    l10 = ((api.com.adguard.corelibs.proxy.ConnectionInfo) o1).getCreationTime();
                    l8 = l8 - l10;
                    o10 = ((api.G.n$v) self).k;
                    o1 = api.com.adguard.corelibs.proxy.RequestBlockedReason.NETWORK_RULE;
                    o11 = api.java.util.EnumSet.of(o1);
                    o1 = o0;
                    ((api.G.h$d) o1).$init(o2, o3, o4, o5, l6, l8, o10, o11);
                    o1 = ((api.G.n$v) self).i;
                    o1 = api.g.d.a(o1);
                    o0 = api.e7.t.a(o0, o1);
                    o1 = ((api.e7.n) o0).a();
                    o1 = bridge.Runtime.cast(o1, api.G.h.class);
                    o0 = ((api.e7.n) o0).b();
                    o0 = bridge.Runtime.cast(o0, api.java.lang.String.class);
                    o2 = ((api.G.n$v) self).e;
                    o2 = api.G.n.zb(o2);
                    o3 = api.e7.n.$allocate();
                    o4 = ((api.G.n$v) self).e;
                    o4 = api.G.n.Bb(o4);
                    l4 = ((api.G.n$h) o4).a();
                    o4 = api.java.lang.Long.valueOf(l4);
                    ((api.e7.n) o3).$init(o4, o1);
                    ((api.java.util.ArrayDeque) o2).addFirst(o3);
                case 5:
                    o1 = ((api.G.n$v) self).e;
                    o1 = api.G.n.zb(o1);
                    i1 = ((api.java.util.ArrayDeque) o1).size();
                    i2 = 10000;
                    if (i1 <= i2) { block = 7; continue; }
                case 6:
                    o1 = ((api.G.n$v) self).e;
                    o1 = api.G.n.zb(o1);
                    ((api.java.util.ArrayDeque) o1).pollLast();
                    block = 5; continue;
                case 7:
                    o1 = ((api.G.n$v) self).e;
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
