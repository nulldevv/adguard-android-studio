package lowered.E;

/** FilteringLogManager.kt (E.l$q) */
public final class FilteringLogManager$q {
    /** LE/l; */
    public Object e;
    /** Lcom/adguard/corelibs/proxy/ConnectionInfo; */
    public Object i;
    /** Lcom/adguard/corelibs/network/Protocol; */
    public Object j;
    public long k;
    public long l;

    /** <init>(LE/l;Lcom/adguard/corelibs/proxy/ConnectionInfo;Lcom/adguard/corelibs/network/Protocol;JJ)V */
    public static void initialize(Object self, Object arg1, Object arg2, Object arg3, long arg4, long arg5) throws Throwable {
        int iA1 = 0;
        ((api.E.FilteringLogManager$q) self).e = arg1;
        ((api.E.FilteringLogManager$q) self).i = arg2;
        ((api.E.FilteringLogManager$q) self).j = arg3;
        ((api.E.FilteringLogManager$q) self).k = arg4;
        ((api.E.FilteringLogManager$q) self).l = arg5;
        iA1 = 0;
        arg1 = null;
        ((api.kotlin.jvm.internal.Lambda) self).$init(iA1);
        return;
    }

    /** invoke()Ljava/lang/Object; */
    public static Object invoke(Object self) throws Throwable {
        Object o0 = null;
        ((api.E.FilteringLogManager$q) self).invoke();
        o0 = api.m6.Unit.a;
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
                    o0 = ((api.E.FilteringLogManager$q) self).e;
                    api.E.FilteringLogManager.Z1(o0);
                    o0 = ((api.E.FilteringLogManager$q) self).i;
                    o7 = ((api.com.adguard.corelibs.proxy.ConnectionInfo) o0).getDstAddress();
                    if (o7 == null) { block = 3; continue; }
                case 1:
                    o0 = api.C4.Networker.n;
                    o0 = ((api.C4.Networker) o0).t(o7);
                case 2:
                    o8 = o0;
                    block = 4; continue;
                case 3:
                    i0 = 0;
                    o0 = null;
                    block = 2; continue;
                case 4:
                    o0 = api.E.FilteringLogEvents$h.$allocate();
                    o1 = ((api.E.FilteringLogManager$q) self).i;
                    o2 = api.g.ConnectionInfoExtensions.a(o1);
                    o1 = ((api.E.FilteringLogManager$q) self).i;
                    l3 = ((api.com.adguard.corelibs.proxy.ConnectionInfo) o1).getCreationTime();
                    l5 = api.java.lang.System.currentTimeMillis();
                    o1 = ((api.E.FilteringLogManager$q) self).i;
                    l9 = ((api.com.adguard.corelibs.proxy.ConnectionInfo) o1).getCreationTime();
                    l5 = l5 - l9;
                    o1 = ((api.E.FilteringLogManager$q) self).j;
                    o9 = api.E.FilteringLogEventMapping.c(o1, o8);
                    l10 = ((api.E.FilteringLogManager$q) self).k;
                    l12 = ((api.E.FilteringLogManager$q) self).l;
                    o1 = o0;
                    ((api.E.FilteringLogEvents$h) o1).$init(o2, l3, l5, o7, o8, o9, l10, l12);
                    o1 = ((api.E.FilteringLogManager$q) self).i;
                    o1 = api.g.ConnectionInfoExtensions.a(o1);
                    o0 = api.m6.Tuples$t.a(o0, o1);
                    o1 = ((api.m6.Tuples$n) o0).a();
                    o1 = bridge.Runtime.cast(o1, api.E.h.class);
                    o0 = ((api.m6.Tuples$n) o0).b();
                    o0 = bridge.Runtime.cast(o0, api.java.lang.String.class);
                    o2 = ((api.E.FilteringLogManager$q) self).e;
                    o2 = api.E.FilteringLogManager.R1(o2);
                    o3 = api.m6.Tuples$n.$allocate();
                    o4 = ((api.E.FilteringLogManager$q) self).e;
                    o4 = api.E.FilteringLogManager.S1(o4);
                    l4 = ((api.E.FilteringLogManager$d) o4).a();
                    o4 = api.java.lang.Long.valueOf(l4);
                    ((api.m6.Tuples$n) o3).$init(o4, o1);
                    ((api.java.util.ArrayDeque) o2).addFirst(o3);
                case 5:
                    o1 = ((api.E.FilteringLogManager$q) self).e;
                    o1 = api.E.FilteringLogManager.R1(o1);
                    i1 = ((api.java.util.ArrayDeque) o1).size();
                    i2 = 10000;
                    if (i1 <= i2) { block = 7; continue; }
                case 6:
                    o1 = ((api.E.FilteringLogManager$q) self).e;
                    o1 = api.E.FilteringLogManager.R1(o1);
                    ((api.java.util.ArrayDeque) o1).pollLast();
                    block = 5; continue;
                case 7:
                    o1 = ((api.E.FilteringLogManager$q) self).e;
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
