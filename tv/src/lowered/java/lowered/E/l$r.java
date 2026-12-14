package lowered.E;

/** E.l$r */
public final class l$r {
    /** LE/l; */
    public Object e;
    /** Lcom/adguard/corelibs/proxy/ConnectionInfo; */
    public Object i;
    /** Lcom/adguard/corelibs/network/Protocol; */
    public Object j;
    /** Lcom/adguard/filter/NativeFilterRule; */
    public Object k;
    public long l;
    public long m;

    /** <init>(LE/l;Lcom/adguard/corelibs/proxy/ConnectionInfo;Lcom/adguard/corelibs/network/Protocol;Lcom/adguard/filter/NativeFilterRule;JJ)V */
    public static void initialize(Object self, Object arg1, Object arg2, Object arg3, Object arg4, long arg5, long arg6) throws Throwable {
        int iA1 = 0;
        ((api.E.l$r) self).e = arg1;
        ((api.E.l$r) self).i = arg2;
        ((api.E.l$r) self).j = arg3;
        ((api.E.l$r) self).k = arg4;
        ((api.E.l$r) self).l = arg5;
        ((api.E.l$r) self).m = arg6;
        iA1 = 0;
        arg1 = null;
        ((api.kotlin.jvm.internal.r) self).$init(iA1);
        return;
    }

    /** invoke()Ljava/lang/Object; */
    public static Object invoke(Object self) throws Throwable {
        Object o0 = null;
        ((api.E.l$r) self).invoke();
        o0 = api.m6.E.a;
        return o0;
    }

    /** invoke()V */
    public static void invoke$2(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o10 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        long l4 = 0L, l6 = 0L, l8 = 0L, l10 = 0L, l11 = 0L, l13 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.E.l$r) self).e;
                    api.E.l.Z1(o0);
                    o0 = ((api.E.l$r) self).i;
                    o3 = ((api.com.adguard.corelibs.proxy.ConnectionInfo) o0).getDstAddress();
                    if (o3 == null) { block = 3; continue; }
                case 1:
                    o0 = api.C4.e.n;
                    o0 = ((api.C4.e) o0).t(o3);
                case 2:
                    o4 = o0;
                    block = 4; continue;
                case 3:
                    i0 = 0;
                    o0 = null;
                    block = 2; continue;
                case 4:
                    o0 = api.E.h$s.$allocate();
                    o1 = ((api.E.l$r) self).i;
                    o2 = api.g.b.a(o1);
                    o1 = ((api.E.l$r) self).j;
                    o5 = api.E.j.c(o1, o4);
                    o1 = ((api.E.l$r) self).i;
                    l6 = ((api.com.adguard.corelibs.proxy.ConnectionInfo) o1).getCreationTime();
                    l8 = api.java.lang.System.currentTimeMillis();
                    o1 = ((api.E.l$r) self).i;
                    l10 = ((api.com.adguard.corelibs.proxy.ConnectionInfo) o1).getCreationTime();
                    l8 = l8 - l10;
                    o10 = ((api.E.l$r) self).k;
                    l11 = ((api.E.l$r) self).l;
                    l13 = ((api.E.l$r) self).m;
                    o1 = o0;
                    ((api.E.h$s) o1).$init(o2, o3, o4, o5, l6, l8, o10, l11, l13);
                    o1 = ((api.E.l$r) self).i;
                    o1 = api.g.b.a(o1);
                    o0 = api.m6.t.a(o0, o1);
                    o1 = ((api.m6.n) o0).a();
                    o1 = bridge.Runtime.cast(o1, api.E.h.class);
                    o0 = ((api.m6.n) o0).b();
                    o0 = bridge.Runtime.cast(o0, api.java.lang.String.class);
                    o2 = ((api.E.l$r) self).e;
                    o2 = api.E.l.R1(o2);
                    o3 = api.m6.n.$allocate();
                    o4 = ((api.E.l$r) self).e;
                    o4 = api.E.l.S1(o4);
                    l4 = ((api.E.l$d) o4).a();
                    o4 = api.java.lang.Long.valueOf(l4);
                    ((api.m6.n) o3).$init(o4, o1);
                    ((api.java.util.ArrayDeque) o2).addFirst(o3);
                case 5:
                    o1 = ((api.E.l$r) self).e;
                    o1 = api.E.l.R1(o1);
                    i1 = ((api.java.util.ArrayDeque) o1).size();
                    i2 = 10000;
                    if (i1 <= i2) { block = 7; continue; }
                case 6:
                    o1 = ((api.E.l$r) self).e;
                    o1 = api.E.l.R1(o1);
                    ((api.java.util.ArrayDeque) o1).pollLast();
                    block = 5; continue;
                case 7:
                    o1 = ((api.E.l$r) self).e;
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
