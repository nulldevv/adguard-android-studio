package lowered.G;

/** FilteringLogManager.kt (G.n$o) */
public final class FilteringLogManager$o {
    /** LG/n; */
    public Object e;
    public String i;
    /** Lcom/adguard/corelibs/proxy/CookieModifiedEvent; */
    public Object j;
    /** Lcom/adguard/corelibs/proxy/BeforeRequestEvent; */
    public Object k;

    /** <init>(LG/n;Ljava/lang/String;Lcom/adguard/corelibs/proxy/CookieModifiedEvent;Lcom/adguard/corelibs/proxy/BeforeRequestEvent;)V */
    public static void initialize(Object self, Object arg1, Object arg2, Object arg3, Object arg4) throws Throwable {
        int iA1 = 0;
        ((api.G.FilteringLogManager$o) self).e = arg1;
        ((api.G.FilteringLogManager$o) self).i = arg2;
        ((api.G.FilteringLogManager$o) self).j = arg3;
        ((api.G.FilteringLogManager$o) self).k = arg4;
        iA1 = 0;
        arg1 = null;
        ((api.kotlin.jvm.internal.Lambda) self).$init(iA1);
        return;
    }

    /** invoke()Ljava/lang/Object; */
    public static Object invoke(Object self) throws Throwable {
        Object o0 = null;
        ((api.G.FilteringLogManager$o) self).invoke();
        o0 = api.e7.Unit.a;
        return o0;
    }

    /** invoke()V */
    public static void invoke$2(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null, o10 = null, o11 = null, o12 = null, o16 = null;
        int i2 = 0, i3 = 0, i4 = 0, i15 = 0, i16 = 0;
        long l5 = 0L, l13 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = self;
                    o1 = ((api.G.FilteringLogManager$o) o0).e;
                    api.G.FilteringLogManager.Ib(o1);
                    o1 = api.G.FilteringLogEvents$n.$allocate();
                    o3 = ((api.G.FilteringLogManager$o) o0).i;
                    o2 = ((api.G.FilteringLogManager$o) o0).j;
                    o2 = ((api.com.adguard.corelibs.proxy.CookieModifiedEvent) o2).original;
                    o5 = ((api.com.adguard.corelibs.proxy.HttpHeader) o2).getValue();
                    o2 = "getValue(...)";
                    api.kotlin.jvm.internal.Intrinsics.f(o5, o2);
                    o4 = ((api.G.FilteringLogManager$o) o0).j;
                    o4 = ((api.com.adguard.corelibs.proxy.CookieModifiedEvent) o4).original;
                    o6 = ((api.com.adguard.corelibs.proxy.HttpHeader) o4).getName();
                    o4 = "getName(...)";
                    api.kotlin.jvm.internal.Intrinsics.f(o6, o4);
                    o7 = ((api.G.FilteringLogManager$o) o0).j;
                    o7 = ((api.com.adguard.corelibs.proxy.CookieModifiedEvent) o7).modified;
                    o7 = ((api.com.adguard.corelibs.proxy.HttpHeader) o7).getValue();
                    api.kotlin.jvm.internal.Intrinsics.f(o7, o2);
                    o2 = ((api.G.FilteringLogManager$o) o0).j;
                    o2 = ((api.com.adguard.corelibs.proxy.CookieModifiedEvent) o2).modified;
                    o8 = ((api.com.adguard.corelibs.proxy.HttpHeader) o2).getName();
                    api.kotlin.jvm.internal.Intrinsics.f(o8, o4);
                    o2 = ((api.G.FilteringLogManager$o) o0).j;
                    o9 = ((api.com.adguard.corelibs.proxy.CookieModifiedEvent) o2).appliedRules;
                    o2 = ((api.G.FilteringLogManager$o) o0).k;
                    o10 = ((api.com.adguard.corelibs.proxy.BeforeRequestEvent) o2).url;
                    o11 = ((api.com.adguard.corelibs.proxy.BeforeRequestEvent) o2).referer;
                    o12 = ((api.com.adguard.corelibs.proxy.BeforeRequestEvent) o2).host;
                    l13 = api.java.lang.System.currentTimeMillis();
                    i15 = 2;
                    i16 = 0;
                    o16 = null;
                    i4 = 0;
                    o4 = null;
                    o2 = o1;
                    ((api.G.FilteringLogEvents$n) o2).$init(o3, o4, o5, o6, o7, o8, o9, o10, o11, o12, l13, i15, o16);
                    o2 = ((api.G.FilteringLogManager$o) o0).i;
                    o1 = api.e7.Tuples$t.a(o1, o2);
                    o2 = ((api.e7.Tuples$n) o1).a();
                    o2 = bridge.Runtime.cast(o2, api.G.h.class);
                    o1 = ((api.e7.Tuples$n) o1).b();
                    o1 = bridge.Runtime.cast(o1, api.java.lang.String.class);
                    o3 = ((api.G.FilteringLogManager$o) o0).e;
                    o3 = api.G.FilteringLogManager.zb(o3);
                    o4 = api.e7.Tuples$n.$allocate();
                    o5 = ((api.G.FilteringLogManager$o) o0).e;
                    o5 = api.G.FilteringLogManager.Bb(o5);
                    l5 = ((api.G.FilteringLogManager$h) o5).a();
                    o5 = api.java.lang.Long.valueOf(l5);
                    ((api.e7.Tuples$n) o4).$init(o5, o2);
                    ((api.java.util.ArrayDeque) o3).addFirst(o4);
                case 1:
                    o2 = ((api.G.FilteringLogManager$o) o0).e;
                    o2 = api.G.FilteringLogManager.zb(o2);
                    i2 = ((api.java.util.ArrayDeque) o2).size();
                    i3 = 10000;
                    if (i2 <= i3) { block = 3; continue; }
                case 2:
                    o2 = ((api.G.FilteringLogManager$o) o0).e;
                    o2 = api.G.FilteringLogManager.zb(o2);
                    ((api.java.util.ArrayDeque) o2).pollLast();
                    block = 1; continue;
                case 3:
                    o2 = ((api.G.FilteringLogManager$o) o0).e;
                    o2 = api.G.FilteringLogManager.yb(o2);
                    o3 = api.G.FilteringLogUpdatedEvent.$allocate();
                    ((api.G.FilteringLogUpdatedEvent) o3).$init(o1);
                    o1 = api.G.FilteringLogUpdatedEvent.class;
                    o1 = api.kotlin.jvm.internal.Reflection.b(o1);
                    ((api.m3.Bus$e) o2).a(o1, o3);
                    return;
            }
        }
    }
}
