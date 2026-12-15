package lowered.E;

/** FilteringLogManager.kt (E.l$o) */
public final class FilteringLogManager$o {
    /** LE/l; */
    public Object e;
    /** Lcom/adguard/corelibs/proxy/ConnectionInfo; */
    public Object i;
    /** Lcom/adguard/corelibs/network/Protocol; */
    public Object j;
    /** LF/w; */
    public Object k;

    /** <init>(LE/l;Lcom/adguard/corelibs/proxy/ConnectionInfo;Lcom/adguard/corelibs/network/Protocol;LF/w;)V */
    public static void initialize(Object self, Object arg1, Object arg2, Object arg3, Object arg4) throws Throwable {
        int iA1 = 0;
        ((api.E.FilteringLogManager$o) self).e = arg1;
        ((api.E.FilteringLogManager$o) self).i = arg2;
        ((api.E.FilteringLogManager$o) self).j = arg3;
        ((api.E.FilteringLogManager$o) self).k = arg4;
        iA1 = 0;
        arg1 = null;
        ((api.kotlin.jvm.internal.Lambda) self).$init(iA1);
        return;
    }

    /** invoke()Ljava/lang/Object; */
    public static Object invoke(Object self) throws Throwable {
        Object o0 = null;
        ((api.E.FilteringLogManager$o) self).invoke();
        o0 = api.m6.Unit.a;
        return o0;
    }

    /** invoke()V */
    public static void invoke$2(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o12 = null;
        int i1 = 0, i2 = 0, i3 = 0;
        long l0 = 0L, l4 = 0L, l8 = 0L, l10 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.E.FilteringLogManager$o) self).e;
                    api.E.FilteringLogManager.Z1(o0);
                    o0 = ((api.E.FilteringLogManager$o) self).i;
                    o0 = ((api.com.adguard.corelibs.proxy.ConnectionInfo) o0).getDstAddress();
                    i1 = 0;
                    o1 = null;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    o2 = api.C4.Networker.n;
                    o2 = ((api.C4.Networker) o2).t(o0);
                    o6 = o2;
                    block = 3; continue;
                case 2:
                    o6 = o1;
                case 3:
                    o2 = api.E.FilteringLogEvents$c.$allocate();
                    o3 = ((api.E.FilteringLogManager$o) self).i;
                    o4 = api.g.ConnectionInfoExtensions.a(o3);
                    if (o0 == null) { block = 7; continue; }
                case 4:
                    o3 = ((api.java.net.InetSocketAddress) o0).getAddress();
                    if (o3 == null) { block = 7; continue; }
                case 5:
                    i3 = ((api.java.net.InetAddress) o3).isLoopbackAddress();
                    if (i3 != 0) { block = 7; continue; }
                case 6:
                    o5 = o0;
                    block = 8; continue;
                case 7:
                    o5 = o1;
                case 8:
                    o0 = ((api.E.FilteringLogManager$o) self).j;
                    o7 = api.E.FilteringLogEventMapping.c(o0, o6);
                    o0 = ((api.E.FilteringLogManager$o) self).i;
                    l8 = ((api.com.adguard.corelibs.proxy.ConnectionInfo) o0).getCreationTime();
                    l0 = api.java.lang.System.currentTimeMillis();
                    o3 = ((api.E.FilteringLogManager$o) self).i;
                    l10 = ((api.com.adguard.corelibs.proxy.ConnectionInfo) o3).getCreationTime();
                    l10 = l0 - l10;
                    o12 = ((api.E.FilteringLogManager$o) self).k;
                    o3 = o2;
                    ((api.E.FilteringLogEvents$c) o3).$init(o4, o5, o6, o7, l8, l10, o12);
                    o0 = ((api.E.FilteringLogManager$o) self).i;
                    o0 = api.g.ConnectionInfoExtensions.a(o0);
                    o0 = api.m6.Tuples$t.a(o2, o0);
                    o1 = ((api.m6.Tuples$n) o0).a();
                    o1 = bridge.Runtime.cast(o1, api.E.h.class);
                    o0 = ((api.m6.Tuples$n) o0).b();
                    o0 = bridge.Runtime.cast(o0, api.java.lang.String.class);
                    o2 = ((api.E.FilteringLogManager$o) self).e;
                    o2 = api.E.FilteringLogManager.R1(o2);
                    o3 = api.m6.Tuples$n.$allocate();
                    o4 = ((api.E.FilteringLogManager$o) self).e;
                    o4 = api.E.FilteringLogManager.S1(o4);
                    l4 = ((api.E.FilteringLogManager$d) o4).a();
                    o4 = api.java.lang.Long.valueOf(l4);
                    ((api.m6.Tuples$n) o3).$init(o4, o1);
                    ((api.java.util.ArrayDeque) o2).addFirst(o3);
                case 9:
                    o1 = ((api.E.FilteringLogManager$o) self).e;
                    o1 = api.E.FilteringLogManager.R1(o1);
                    i1 = ((api.java.util.ArrayDeque) o1).size();
                    i2 = 10000;
                    if (i1 <= i2) { block = 11; continue; }
                case 10:
                    o1 = ((api.E.FilteringLogManager$o) self).e;
                    o1 = api.E.FilteringLogManager.R1(o1);
                    ((api.java.util.ArrayDeque) o1).pollLast();
                    block = 9; continue;
                case 11:
                    o1 = ((api.E.FilteringLogManager$o) self).e;
                    o1 = api.E.FilteringLogManager.O0(o1);
                    o2 = api.E.FilteringLogUpdatedEvent.$allocate();
                    ((api.E.FilteringLogUpdatedEvent) o2).$init(o0);
                    o0 = api.E.FilteringLogUpdatedEvent.class;
                    o0 = api.kotlin.jvm.internal.Reflection.b(o0);
                    ((api.p2.Bus) o1).b(o0, o2);
                    return;
            }
        }
    }
}
