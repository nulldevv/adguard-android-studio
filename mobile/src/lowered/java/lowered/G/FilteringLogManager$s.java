package lowered.G;

/** FilteringLogManager.kt (G.n$s) */
public final class FilteringLogManager$s {
    /** LG/n; */
    public Object e;
    public String i;
    /** Lcom/adguard/corelibs/proxy/HtmlElementRemovedEvent; */
    public Object j;
    /** Lcom/adguard/corelibs/proxy/BeforeRequestEvent; */
    public Object k;

    /** <init>(LG/n;Ljava/lang/String;Lcom/adguard/corelibs/proxy/HtmlElementRemovedEvent;Lcom/adguard/corelibs/proxy/BeforeRequestEvent;)V */
    public static void initialize(Object self, Object arg1, Object arg2, Object arg3, Object arg4) throws Throwable {
        int iA1 = 0;
        ((api.G.FilteringLogManager$s) self).e = arg1;
        ((api.G.FilteringLogManager$s) self).i = arg2;
        ((api.G.FilteringLogManager$s) self).j = arg3;
        ((api.G.FilteringLogManager$s) self).k = arg4;
        iA1 = 0;
        arg1 = null;
        ((api.kotlin.jvm.internal.Lambda) self).$init(iA1);
        return;
    }

    /** invoke()Ljava/lang/Object; */
    public static Object invoke(Object self) throws Throwable {
        Object o0 = null;
        ((api.G.FilteringLogManager$s) self).invoke();
        o0 = api.e7.Unit.a;
        return o0;
    }

    /** invoke()V */
    public static void invoke$2(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null, o12 = null;
        int i1 = 0, i2 = 0, i4 = 0;
        long l4 = 0L, l10 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.G.FilteringLogManager$s) self).e;
                    api.G.FilteringLogManager.Ib(o0);
                    o2 = ((api.G.FilteringLogManager$s) self).i;
                    o0 = ((api.G.FilteringLogManager$s) self).j;
                    o3 = ((api.com.adguard.corelibs.proxy.HtmlElementRemovedEvent) o0).htmlElementName;
                    o0 = "htmlElementName";
                    api.kotlin.jvm.internal.Intrinsics.f(o3, o0);
                    o0 = ((api.G.FilteringLogManager$s) self).j;
                    o0 = ((api.com.adguard.corelibs.proxy.HtmlElementRemovedEvent) o0).htmlElement;
                    i1 = ((api.java.lang.String) o0).length();
                    i4 = 1000;
                    if (i1 <= i4) { block = 2; continue; }
                case 1:
                    api.kotlin.jvm.internal.Intrinsics.d(o0);
                    i1 = 0;
                    o1 = null;
                    o0 = ((api.java.lang.String) o0).substring(i1, i4);
                    o1 = "substring(...)";
                    api.kotlin.jvm.internal.Intrinsics.f(o0, o1);
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    ((api.java.lang.StringBuilder) o1).append(o0);
                    o0 = "...";
                    ((api.java.lang.StringBuilder) o1).append(o0);
                    o0 = ((api.java.lang.StringBuilder) o1).$toString();
                case 2:
                    o4 = o0;
                    o0 = "let(...)";
                    api.kotlin.jvm.internal.Intrinsics.f(o4, o0);
                    o0 = ((api.G.FilteringLogManager$s) self).j;
                    o5 = ((api.com.adguard.corelibs.proxy.HtmlElementRemovedEvent) o0).filterRule;
                    o6 = ((api.com.adguard.corelibs.proxy.HtmlElementRemovedEvent) o0).blockedUrl;
                    o0 = ((api.G.FilteringLogManager$s) self).k;
                    o7 = ((api.com.adguard.corelibs.proxy.BeforeRequestEvent) o0).url;
                    o8 = ((api.com.adguard.corelibs.proxy.BeforeRequestEvent) o0).referer;
                    o9 = ((api.com.adguard.corelibs.proxy.BeforeRequestEvent) o0).host;
                    l10 = api.java.lang.System.currentTimeMillis();
                    o0 = ((api.G.FilteringLogManager$s) self).j;
                    o12 = ((api.com.adguard.corelibs.proxy.HtmlElementRemovedEvent) o0).resourceType;
                    o0 = api.G.FilteringLogEvents$r.$allocate();
                    o1 = o0;
                    ((api.G.FilteringLogEvents$r) o1).$init(o2, o3, o4, o5, o6, o7, o8, o9, l10, o12);
                    o1 = ((api.G.FilteringLogManager$s) self).i;
                    o0 = api.e7.Tuples$t.a(o0, o1);
                    o1 = ((api.e7.Tuples$n) o0).a();
                    o1 = bridge.Runtime.cast(o1, api.G.h.class);
                    o0 = ((api.e7.Tuples$n) o0).b();
                    o0 = bridge.Runtime.cast(o0, api.java.lang.String.class);
                    o2 = ((api.G.FilteringLogManager$s) self).e;
                    o2 = api.G.FilteringLogManager.zb(o2);
                    o3 = api.e7.Tuples$n.$allocate();
                    o4 = ((api.G.FilteringLogManager$s) self).e;
                    o4 = api.G.FilteringLogManager.Bb(o4);
                    l4 = ((api.G.FilteringLogManager$h) o4).a();
                    o4 = api.java.lang.Long.valueOf(l4);
                    ((api.e7.Tuples$n) o3).$init(o4, o1);
                    ((api.java.util.ArrayDeque) o2).addFirst(o3);
                case 3:
                    o1 = ((api.G.FilteringLogManager$s) self).e;
                    o1 = api.G.FilteringLogManager.zb(o1);
                    i1 = ((api.java.util.ArrayDeque) o1).size();
                    i2 = 10000;
                    if (i1 <= i2) { block = 5; continue; }
                case 4:
                    o1 = ((api.G.FilteringLogManager$s) self).e;
                    o1 = api.G.FilteringLogManager.zb(o1);
                    ((api.java.util.ArrayDeque) o1).pollLast();
                    block = 3; continue;
                case 5:
                    o1 = ((api.G.FilteringLogManager$s) self).e;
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
