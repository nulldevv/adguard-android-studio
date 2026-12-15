package lowered.G;

/** FilteringLogManager.kt (G.n$u) */
public final class FilteringLogManager$u {
    /** LG/n; */
    public Object e;
    /** Lcom/adguard/corelibs/proxy/ConnectionInfo; */
    public Object i;
    /** Lcom/adguard/corelibs/network/Protocol; */
    public Object j;
    /** LH/w; */
    public Object k;

    /** <init>(LG/n;Lcom/adguard/corelibs/proxy/ConnectionInfo;Lcom/adguard/corelibs/network/Protocol;LH/w;)V */
    public static void initialize(Object self, Object arg1, Object arg2, Object arg3, Object arg4) throws Throwable {
        int iA1 = 0;
        ((api.G.FilteringLogManager$u) self).e = arg1;
        ((api.G.FilteringLogManager$u) self).i = arg2;
        ((api.G.FilteringLogManager$u) self).j = arg3;
        ((api.G.FilteringLogManager$u) self).k = arg4;
        iA1 = 0;
        arg1 = null;
        ((api.kotlin.jvm.internal.Lambda) self).$init(iA1);
        return;
    }

    /** invoke()Ljava/lang/Object; */
    public static Object invoke(Object self) throws Throwable {
        Object o0 = null;
        ((api.G.FilteringLogManager$u) self).invoke();
        o0 = api.e7.Unit.a;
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
                    o0 = ((api.G.FilteringLogManager$u) self).e;
                    api.G.FilteringLogManager.Ib(o0);
                    o0 = ((api.G.FilteringLogManager$u) self).i;
                    o0 = ((api.com.adguard.corelibs.proxy.ConnectionInfo) o0).getDstAddress();
                    i1 = 0;
                    o1 = null;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    o2 = api.G5.Networker.n;
                    o2 = ((api.G5.Networker) o2).z(o0);
                    o6 = o2;
                    block = 3; continue;
                case 2:
                    o6 = o1;
                case 3:
                    o2 = api.G.FilteringLogEvents$c.$allocate();
                    o3 = ((api.G.FilteringLogManager$u) self).i;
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
                    o0 = ((api.G.FilteringLogManager$u) self).j;
                    o7 = api.G.FilteringLogEventMapping.c(o0, o6);
                    o0 = ((api.G.FilteringLogManager$u) self).i;
                    l8 = ((api.com.adguard.corelibs.proxy.ConnectionInfo) o0).getCreationTime();
                    l0 = api.java.lang.System.currentTimeMillis();
                    o3 = ((api.G.FilteringLogManager$u) self).i;
                    l10 = ((api.com.adguard.corelibs.proxy.ConnectionInfo) o3).getCreationTime();
                    l10 = l0 - l10;
                    o12 = ((api.G.FilteringLogManager$u) self).k;
                    o3 = o2;
                    ((api.G.FilteringLogEvents$c) o3).$init(o4, o5, o6, o7, l8, l10, o12);
                    o0 = ((api.G.FilteringLogManager$u) self).i;
                    o0 = api.g.ConnectionInfoExtensions.a(o0);
                    o0 = api.e7.Tuples$t.a(o2, o0);
                    o1 = ((api.e7.Tuples$n) o0).a();
                    o1 = bridge.Runtime.cast(o1, api.G.h.class);
                    o0 = ((api.e7.Tuples$n) o0).b();
                    o0 = bridge.Runtime.cast(o0, api.java.lang.String.class);
                    o2 = ((api.G.FilteringLogManager$u) self).e;
                    o2 = api.G.FilteringLogManager.zb(o2);
                    o3 = api.e7.Tuples$n.$allocate();
                    o4 = ((api.G.FilteringLogManager$u) self).e;
                    o4 = api.G.FilteringLogManager.Bb(o4);
                    l4 = ((api.G.FilteringLogManager$h) o4).a();
                    o4 = api.java.lang.Long.valueOf(l4);
                    ((api.e7.Tuples$n) o3).$init(o4, o1);
                    ((api.java.util.ArrayDeque) o2).addFirst(o3);
                case 9:
                    o1 = ((api.G.FilteringLogManager$u) self).e;
                    o1 = api.G.FilteringLogManager.zb(o1);
                    i1 = ((api.java.util.ArrayDeque) o1).size();
                    i2 = 10000;
                    if (i1 <= i2) { block = 11; continue; }
                case 10:
                    o1 = ((api.G.FilteringLogManager$u) self).e;
                    o1 = api.G.FilteringLogManager.zb(o1);
                    ((api.java.util.ArrayDeque) o1).pollLast();
                    block = 9; continue;
                case 11:
                    o1 = ((api.G.FilteringLogManager$u) self).e;
                    o1 = api.G.FilteringLogManager.yb(o1);
                    o2 = api.G.FilteringLogUpdatedEvent.$allocate();
                    ((api.G.FilteringLogUpdatedEvent) o2).$init(o0);
                    o0 = api.G.FilteringLogUpdatedEvent.class;
                    o0 = api.kotlin.jvm.internal.Reflection.b(o0);
                    ((api.m3.Bus$e) o1).a(o0, o2);
                    return;
            }
        }
    }
}
