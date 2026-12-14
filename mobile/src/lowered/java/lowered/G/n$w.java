package lowered.G;

/** G.n$w */
public final class n$w {
    /** LG/n; */
    public Object e;
    /** Lcom/adguard/corelibs/proxy/ConnectionInfo; */
    public Object i;
    /** Lcom/adguard/corelibs/network/Protocol; */
    public Object j;
    public long k;
    public long l;

    /** <init>(LG/n;Lcom/adguard/corelibs/proxy/ConnectionInfo;Lcom/adguard/corelibs/network/Protocol;JJ)V */
    public static void initialize(Object self, Object arg1, Object arg2, Object arg3, long arg4, long arg5) throws Throwable {
        int iA1 = 0;
        ((api.G.n$w) self).e = arg1;
        ((api.G.n$w) self).i = arg2;
        ((api.G.n$w) self).j = arg3;
        ((api.G.n$w) self).k = arg4;
        ((api.G.n$w) self).l = arg5;
        iA1 = 0;
        arg1 = null;
        ((api.kotlin.jvm.internal.r) self).$init(iA1);
        return;
    }

    /** invoke()Ljava/lang/Object; */
    public static Object invoke(Object self) throws Throwable {
        Object o0 = null;
        ((api.G.n$w) self).invoke();
        o0 = api.e7.E.a;
        return o0;
    }

    /** invoke()V */
    public static void invoke$2(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o7 = null, o8 = null, o9 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        long l3 = 0L, l4 = 0L, l5 = 0L, l9 = 0L, l10 = 0L, l12 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.G.n$w) self).e;
                    api.G.n.Ib(o0);
                    o0 = ((api.G.n$w) self).i;
                    o7 = ((api.com.adguard.corelibs.proxy.ConnectionInfo) o0).getDstAddress();
                    if (o7 == null) { block = 3; continue; }
                case 1:
                    o0 = api.G5.e.n;
                    o0 = ((api.G5.e) o0).z(o7);
                case 2:
                    o8 = o0;
                    block = 4; continue;
                case 3:
                    i0 = 0;
                    o0 = null;
                    block = 2; continue;
                case 4:
                    o0 = api.G.h$h.$allocate();
                    o1 = ((api.G.n$w) self).i;
                    o2 = api.g.d.a(o1);
                    o1 = ((api.G.n$w) self).i;
                    l3 = ((api.com.adguard.corelibs.proxy.ConnectionInfo) o1).getCreationTime();
                    l5 = api.java.lang.System.currentTimeMillis();
                    o1 = ((api.G.n$w) self).i;
                    l9 = ((api.com.adguard.corelibs.proxy.ConnectionInfo) o1).getCreationTime();
                    l5 = l5 - l9;
                    o1 = ((api.G.n$w) self).j;
                    o9 = api.G.l.c(o1, o8);
                    l10 = ((api.G.n$w) self).k;
                    l12 = ((api.G.n$w) self).l;
                    o1 = o0;
                    ((api.G.h$h) o1).$init(o2, l3, l5, o7, o8, o9, l10, l12);
                    o1 = ((api.G.n$w) self).i;
                    o1 = api.g.d.a(o1);
                    o0 = api.e7.t.a(o0, o1);
                    o1 = ((api.e7.n) o0).a();
                    o1 = bridge.Runtime.cast(o1, api.G.h.class);
                    o0 = ((api.e7.n) o0).b();
                    o0 = bridge.Runtime.cast(o0, api.java.lang.String.class);
                    o2 = ((api.G.n$w) self).e;
                    o2 = api.G.n.zb(o2);
                    o3 = api.e7.n.$allocate();
                    o4 = ((api.G.n$w) self).e;
                    o4 = api.G.n.Bb(o4);
                    l4 = ((api.G.n$h) o4).a();
                    o4 = api.java.lang.Long.valueOf(l4);
                    ((api.e7.n) o3).$init(o4, o1);
                    ((api.java.util.ArrayDeque) o2).addFirst(o3);
                case 5:
                    o1 = ((api.G.n$w) self).e;
                    o1 = api.G.n.zb(o1);
                    i1 = ((api.java.util.ArrayDeque) o1).size();
                    i2 = 10000;
                    if (i1 <= i2) { block = 7; continue; }
                case 6:
                    o1 = ((api.G.n$w) self).e;
                    o1 = api.G.n.zb(o1);
                    ((api.java.util.ArrayDeque) o1).pollLast();
                    block = 5; continue;
                case 7:
                    o1 = ((api.G.n$w) self).e;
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
