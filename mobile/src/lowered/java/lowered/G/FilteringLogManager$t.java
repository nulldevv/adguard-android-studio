package lowered.G;

/** FilteringLogManager.kt (G.n$t) */
public final class FilteringLogManager$t {
    /** LG/n; */
    public Object e;
    /** Lcom/adguard/corelibs/proxy/RequestProcessedEvent; */
    public Object i;
    /** Lcom/adguard/corelibs/proxy/TlsInfoEvent; */
    public Object j;

    /** <init>(LG/n;Lcom/adguard/corelibs/proxy/RequestProcessedEvent;Lcom/adguard/corelibs/proxy/TlsInfoEvent;)V */
    public static void initialize(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        int iA1 = 0;
        ((api.G.FilteringLogManager$t) self).e = arg1;
        ((api.G.FilteringLogManager$t) self).i = arg2;
        ((api.G.FilteringLogManager$t) self).j = arg3;
        iA1 = 0;
        arg1 = null;
        ((api.kotlin.jvm.internal.Lambda) self).$init(iA1);
        return;
    }

    /** invoke()Ljava/lang/Object; */
    public static Object invoke(Object self) throws Throwable {
        Object o0 = null;
        ((api.G.FilteringLogManager$t) self).invoke();
        o0 = api.e7.Unit.a;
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
                    o0 = ((api.G.FilteringLogManager$t) self).e;
                    api.G.FilteringLogManager.Ib(o0);
                    o0 = ((api.G.FilteringLogManager$t) self).i;
                    o1 = ((api.G.FilteringLogManager$t) self).j;
                    o0 = api.G.FilteringLogEventMapping.e(o0, o1);
                    o1 = ((api.G.FilteringLogManager$t) self).i;
                    o1 = ((api.com.adguard.corelibs.proxy.RequestProcessedEvent) o1).appName;
                    o0 = api.e7.Tuples$t.a(o0, o1);
                    o1 = ((api.e7.Tuples$n) o0).a();
                    o1 = bridge.Runtime.cast(o1, api.G.h.class);
                    o0 = ((api.e7.Tuples$n) o0).b();
                    o0 = bridge.Runtime.cast(o0, api.java.lang.String.class);
                    o2 = ((api.G.FilteringLogManager$t) self).e;
                    o2 = api.G.FilteringLogManager.zb(o2);
                    o3 = api.e7.Tuples$n.$allocate();
                    o4 = ((api.G.FilteringLogManager$t) self).e;
                    o4 = api.G.FilteringLogManager.Bb(o4);
                    l4 = ((api.G.FilteringLogManager$h) o4).a();
                    o4 = api.java.lang.Long.valueOf(l4);
                    ((api.e7.Tuples$n) o3).$init(o4, o1);
                    ((api.java.util.ArrayDeque) o2).addFirst(o3);
                case 1:
                    o1 = ((api.G.FilteringLogManager$t) self).e;
                    o1 = api.G.FilteringLogManager.zb(o1);
                    i1 = ((api.java.util.ArrayDeque) o1).size();
                    i2 = 10000;
                    if (i1 <= i2) { block = 3; continue; }
                case 2:
                    o1 = ((api.G.FilteringLogManager$t) self).e;
                    o1 = api.G.FilteringLogManager.zb(o1);
                    ((api.java.util.ArrayDeque) o1).pollLast();
                    block = 1; continue;
                case 3:
                    o1 = ((api.G.FilteringLogManager$t) self).e;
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
