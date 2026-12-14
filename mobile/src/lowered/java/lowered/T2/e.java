package lowered.T2;

/** T2.e */
public final class e {
    /** Lcom/adguard/corelibs/proxy/FilteringLogAction; */
    public Object e;
    /** Lcom/adguard/corelibs/proxy/RequestProcessedEvent; */
    public Object i;
    /** LT2/k; */
    public Object j;
    /** Lcom/adguard/filter/NativeFilterRule; */
    public Object k;
    /** Ljava/util/List; */
    public Object l;
    /** Ljava/util/List; */
    public Object m;
    /** Ljava/util/List; */
    public Object n;
    /** LT2/h; */
    public Object o;

    /** <init>(Lcom/adguard/corelibs/proxy/FilteringLogAction;Lcom/adguard/corelibs/proxy/RequestProcessedEvent;LT2/k;Lcom/adguard/filter/NativeFilterRule;)V */
    public static void initialize(Object self, Object arg1, Object arg2, Object arg3, Object arg4) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA3 = 0, iA4 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "filteringLogAction";
                    api.kotlin.jvm.internal.p.g(arg1, o0);
                    o0 = "requestProcessedEvent";
                    api.kotlin.jvm.internal.p.g(arg2, o0);
                    o0 = "ruleType";
                    api.kotlin.jvm.internal.p.g(arg3, o0);
                    ((api.java.lang.Object) self).$init();
                    ((api.T2.e) self).e = arg1;
                    ((api.T2.e) self).i = arg2;
                    ((api.T2.e) self).j = arg3;
                    ((api.T2.e) self).k = arg4;
                    arg1 = ((api.com.adguard.corelibs.proxy.FilteringLogAction) arg1).getRequiredOptions();
                    arg2 = "getRequiredOptions(...)";
                    api.kotlin.jvm.internal.p.f(arg1, arg2);
                    arg3 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) arg3).$init();
                    arg1 = ((api.java.lang.Iterable) arg1).iterator();
                case 1:
                    iA4 = ((api.java.util.Iterator) arg1).hasNext();
                    if (iA4 == 0) { block = 4; continue; }
                case 2:
                    arg4 = ((api.java.util.Iterator) arg1).next();
                    arg4 = bridge.Runtime.cast(arg4, api.com.adguard.corelibs.proxy.FilteringLogAction$RuleTemplate$Option.class);
                    api.kotlin.jvm.internal.p.d(arg4);
                    i0 = 1;
                    arg4 = ((api.T2.e) self).i(arg4, i0);
                    if (arg4 == null) { block = 1; continue; }
                case 3:
                    ((api.java.util.Collection) arg3).add(arg4);
                    block = 1; continue;
                case 4:
                    ((api.T2.e) self).l = arg3;
                    arg1 = ((api.T2.e) self).e;
                    arg1 = ((api.com.adguard.corelibs.proxy.FilteringLogAction) arg1).getAllowedOptions();
                    arg3 = "getAllowedOptions(...)";
                    api.kotlin.jvm.internal.p.f(arg1, arg3);
                    arg3 = ((api.T2.e) self).e;
                    arg3 = ((api.com.adguard.corelibs.proxy.FilteringLogAction) arg3).getRequiredOptions();
                    api.kotlin.jvm.internal.p.f(arg3, arg2);
                    arg1 = api.f7.V.j(arg1, arg3);
                    arg2 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) arg2).$init();
                    arg1 = ((api.java.lang.Iterable) arg1).iterator();
                case 5:
                    iA3 = ((api.java.util.Iterator) arg1).hasNext();
                    if (iA3 == 0) { block = 8; continue; }
                case 6:
                    arg3 = ((api.java.util.Iterator) arg1).next();
                    arg3 = bridge.Runtime.cast(arg3, api.com.adguard.corelibs.proxy.FilteringLogAction$RuleTemplate$Option.class);
                    api.kotlin.jvm.internal.p.d(arg3);
                    iA4 = ((api.T2.e) self).f(arg3);
                    arg3 = ((api.T2.e) self).i(arg3, iA4);
                    if (arg3 == null) { block = 5; continue; }
                case 7:
                    ((api.java.util.Collection) arg2).add(arg3);
                    block = 5; continue;
                case 8:
                    ((api.T2.e) self).m = arg2;
                    arg1 = ((api.T2.e) self).e;
                    arg1 = ((api.com.adguard.corelibs.proxy.FilteringLogAction) arg1).getTemplates();
                    arg2 = "getTemplates(...)";
                    api.kotlin.jvm.internal.p.f(arg1, arg2);
                    arg2 = api.java.util.ArrayList.$allocate();
                    iA3 = 10;
                    iA3 = api.f7.q.x(arg1, iA3);
                    ((api.java.util.ArrayList) arg2).$init(iA3);
                    arg1 = ((api.java.lang.Iterable) arg1).iterator();
                case 9:
                    iA3 = ((api.java.util.Iterator) arg1).hasNext();
                    if (iA3 == 0) { block = 11; continue; }
                case 10:
                    arg3 = ((api.java.util.Iterator) arg1).next();
                    arg3 = bridge.Runtime.cast(arg3, api.com.adguard.corelibs.proxy.FilteringLogAction$RuleTemplate.class);
                    arg4 = api.T2.f.$allocate();
                    api.kotlin.jvm.internal.p.d(arg3);
                    ((api.T2.f) arg4).$init(arg3);
                    ((api.java.util.Collection) arg2).add(arg4);
                    block = 9; continue;
                case 11:
                    ((api.T2.e) self).n = arg2;
                    arg1 = api.T2.h.UserRules;
                    ((api.T2.e) self).o = arg1;
                    return;
            }
        }
    }

    /** J0()LT2/h; */
    public static Object J0(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.T2.e) self).o;
        return o0;
    }

    /** O0()Ljava/util/List; */
    public static Object O0(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.T2.e) self).m;
        return o0;
    }

    /** U()Ljava/util/List; */
    public static Object U(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.T2.e) self).l;
        return o0;
    }

    /** Z()LT2/k; */
    public static Object Z(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.T2.e) self).j;
        return o0;
    }

    /** close()V */
    public static void close(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.T2.e) self).e;
        ((api.com.adguard.corelibs.proxy.FilteringLogAction) o0).close();
        return;
    }

    /** f(Lcom/adguard/corelibs/proxy/FilteringLogAction$RuleTemplate$Option;)Z */
    public static int f(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int iA1 = 0;
        o0 = ((api.T2.e) self).e;
        o0 = ((api.com.adguard.corelibs.proxy.FilteringLogAction) o0).getSuggestedOptions();
        iA1 = ((api.java.util.AbstractCollection) o0).contains(arg1);
        return iA1;
    }

    /** getTemplates()Ljava/util/List; */
    public static Object getTemplates(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.T2.e) self).n;
        return o0;
    }

    /** i(Lcom/adguard/corelibs/proxy/FilteringLogAction$RuleTemplate$Option;Z)LT2/i; */
    public static Object i(Object self, Object arg1, int arg2) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.T2.e$a.a;
                    iA1 = ((api.java.lang.Enum) arg1).ordinal();
                    iA1 = ((int[]) o0)[iA1];
                    i0 = 1;
                    if (iA1 == i0) { block = 10; continue; }
                case 1:
                    i0 = 2;
                    if (iA1 == i0) { block = 9; continue; }
                case 2:
                    i0 = 3;
                    if (iA1 == i0) { block = 8; continue; }
                case 3:
                    i0 = 4;
                    if (iA1 == i0) { block = 7; continue; }
                case 4:
                    i0 = 5;
                    if (iA1 == i0) { block = 6; continue; }
                case 5:
                    iA1 = 0;
                    arg1 = null;
                    block = 13; continue;
                case 6:
                    arg1 = api.T2.i$d.$allocate();
                    ((api.T2.i$d) arg1).$init(arg2);
                    block = 13; continue;
                case 7:
                    arg1 = api.T2.i$b.$allocate();
                    o0 = ((api.T2.e) self).i;
                    o0 = ((api.com.adguard.corelibs.proxy.RequestProcessedEvent) o0).appName;
                    o1 = "appName";
                    api.kotlin.jvm.internal.p.f(o0, o1);
                    ((api.T2.i$b) arg1).$init(arg2, o0);
                    block = 13; continue;
                case 8:
                    arg1 = api.T2.i$e.$allocate();
                    ((api.T2.i$e) arg1).$init(arg2);
                    block = 13; continue;
                case 9:
                    arg1 = api.T2.i$c.$allocate();
                    ((api.T2.i$c) arg1).$init(arg2);
                    block = 13; continue;
                case 10:
                    arg1 = api.T2.i$a.$allocate();
                    o0 = ((api.T2.e) self).i;
                    o1 = ((api.com.adguard.corelibs.proxy.RequestProcessedEvent) o0).requestUrl;
                    if (o1 != null) { block = 12; continue; }
                case 11:
                    o1 = ((api.com.adguard.corelibs.proxy.RequestProcessedEvent) o0).referrerUrl;
                case 12:
                    ((api.T2.i$a) arg1).$init(arg2, o1);
                case 13:
                    return arg1;
            }
        }
    }

    /** q()Lcom/adguard/filter/NativeFilterRule; */
    public static Object q(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.T2.e) self).k;
        return o0;
    }
}
