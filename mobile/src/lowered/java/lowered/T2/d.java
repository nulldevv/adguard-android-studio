package lowered.T2;

/** T2.d */
public final class d {
    /** LT2/d; */
    public static Object a;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null;
        o0 = api.T2.d.$allocate();
        ((api.T2.d) o0).$init();
        api.T2.d.a = o0;
        return;
    }

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        ((api.java.lang.Object) self).$init();
        return;
    }

    /** a(LG/h;)LT2/c; */
    public static Object a(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "event";
                    api.kotlin.jvm.internal.p.g(arg1, o0);
                    i0 = (arg1 instanceof api.G.h$c ? 1 : 0);
                    i1 = 0;
                    o1 = null;
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    block = 18; continue;
                case 2:
                    i0 = (arg1 instanceof api.G.h$f ? 1 : 0);
                    if (i0 == 0) { block = 4; continue; }
                case 3:
                    block = 18; continue;
                case 4:
                    i0 = (arg1 instanceof api.G.h$h ? 1 : 0);
                    if (i0 == 0) { block = 6; continue; }
                case 5:
                    arg1 = bridge.Runtime.cast(arg1, api.G.h$h.class);
                    o1 = ((api.T2.d) self).e(arg1);
                    block = 18; continue;
                case 6:
                    i0 = (arg1 instanceof api.G.h$d ? 1 : 0);
                    if (i0 == 0) { block = 8; continue; }
                case 7:
                    arg1 = bridge.Runtime.cast(arg1, api.G.h$d.class);
                    o1 = ((api.T2.d) self).d(arg1);
                    block = 18; continue;
                case 8:
                    i0 = (arg1 instanceof api.G.h$s ? 1 : 0);
                    if (i0 == 0) { block = 10; continue; }
                case 9:
                    arg1 = bridge.Runtime.cast(arg1, api.G.h$s.class);
                    o1 = ((api.T2.d) self).j(arg1);
                    block = 18; continue;
                case 10:
                    i0 = (arg1 instanceof api.G.h$k ? 1 : 0);
                    if (i0 == 0) { block = 12; continue; }
                case 11:
                    arg1 = bridge.Runtime.cast(arg1, api.G.h$k.class);
                    o1 = ((api.T2.d) self).f(arg1);
                    block = 18; continue;
                case 12:
                    i0 = (arg1 instanceof api.G.h$n ? 1 : 0);
                    if (i0 == 0) { block = 14; continue; }
                case 13:
                    arg1 = bridge.Runtime.cast(arg1, api.G.h$n.class);
                    o1 = ((api.T2.d) self).g(arg1);
                    block = 18; continue;
                case 14:
                    i0 = (arg1 instanceof api.G.h$r ? 1 : 0);
                    if (i0 == 0) { block = 16; continue; }
                case 15:
                    arg1 = bridge.Runtime.cast(arg1, api.G.h$r.class);
                    o1 = ((api.T2.d) self).i(arg1);
                    block = 18; continue;
                case 16:
                    i0 = (arg1 instanceof api.G.h$o ? 1 : 0);
                    if (i0 == 0) { block = 19; continue; }
                case 17:
                    arg1 = bridge.Runtime.cast(arg1, api.G.h$o.class);
                    o1 = ((api.T2.d) self).h(arg1, o1);
                case 18:
                    return o1;
                case 19:
                    arg1 = api.e7.l.$allocate();
                    ((api.e7.l) arg1).$init();
                    throw (Throwable) arg1;
            }
        }
    }

    /** b(LG/h;)Ljava/util/List; */
    public static Object b(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "event";
                    api.kotlin.jvm.internal.p.g(arg1, o0);
                    i0 = (arg1 instanceof api.G.h$o ? 1 : 0);
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    arg1 = bridge.Runtime.cast(arg1, api.G.h$o.class);
                    arg1 = ((api.T2.d) self).k(arg1);
                    block = 3; continue;
                case 2:
                    arg1 = ((api.T2.d) self).a(arg1);
                    arg1 = api.f7.q.q(arg1);
                case 3:
                    return arg1;
            }
        }
    }

    /** c(Lcom/adguard/corelibs/proxy/RequestProcessedEvent$AppliedRules;)Ljava/util/List; */
    public static Object c(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o5 = null;
        int i1 = 0, i2 = 0, i3 = 0, i4 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.f7.q.c();
                    o1 = ((api.com.adguard.corelibs.proxy.RequestProcessedEvent$AppliedRules) arg1).url;
                    if (o1 == null) { block = 2; continue; }
                case 1:
                    api.kotlin.jvm.internal.p.d(o1);
                    ((api.java.util.List) o0).add(o1);
                case 2:
                    o1 = ((api.com.adguard.corelibs.proxy.RequestProcessedEvent$AppliedRules) arg1).referrer;
                    if (o1 == null) { block = 4; continue; }
                case 3:
                    api.kotlin.jvm.internal.p.d(o1);
                    ((api.java.util.List) o0).add(o1);
                case 4:
                    o1 = ((api.com.adguard.corelibs.proxy.RequestProcessedEvent$AppliedRules) arg1).removeparam;
                    i2 = 0;
                    o2 = null;
                    if (o1 == null) { block = 8; continue; }
                case 5:
                    api.kotlin.jvm.internal.p.d(o1);
                    i3 = java.lang.reflect.Array.getLength(o1);
                    i4 = i2;
                case 6:
                    if (i4 >= i3) { block = 8; continue; }
                case 7:
                    o5 = ((Object[]) o1)[i4];
                    api.kotlin.jvm.internal.p.d(o5);
                    ((api.java.util.List) o0).add(o5);
                    i4 = i4 + 1;
                    block = 6; continue;
                case 8:
                    o1 = ((api.com.adguard.corelibs.proxy.RequestProcessedEvent$AppliedRules) arg1).urltransform;
                    if (o1 == null) { block = 12; continue; }
                case 9:
                    api.kotlin.jvm.internal.p.d(o1);
                    i3 = java.lang.reflect.Array.getLength(o1);
                    i4 = i2;
                case 10:
                    if (i4 >= i3) { block = 12; continue; }
                case 11:
                    o5 = ((Object[]) o1)[i4];
                    api.kotlin.jvm.internal.p.d(o5);
                    ((api.java.util.List) o0).add(o5);
                    i4 = i4 + 1;
                    block = 10; continue;
                case 12:
                    o1 = ((api.com.adguard.corelibs.proxy.RequestProcessedEvent$AppliedRules) arg1).basicContent;
                    if (o1 == null) { block = 14; continue; }
                case 13:
                    api.kotlin.jvm.internal.p.d(o1);
                    ((api.java.util.List) o0).add(o1);
                case 14:
                    o1 = ((api.com.adguard.corelibs.proxy.RequestProcessedEvent$AppliedRules) arg1).xmlprune;
                    if (o1 == null) { block = 18; continue; }
                case 15:
                    api.kotlin.jvm.internal.p.d(o1);
                    i3 = java.lang.reflect.Array.getLength(o1);
                    i4 = i2;
                case 16:
                    if (i4 >= i3) { block = 18; continue; }
                case 17:
                    o5 = ((Object[]) o1)[i4];
                    api.kotlin.jvm.internal.p.d(o5);
                    ((api.java.util.List) o0).add(o5);
                    i4 = i4 + 1;
                    block = 16; continue;
                case 18:
                    o1 = ((api.com.adguard.corelibs.proxy.RequestProcessedEvent$AppliedRules) arg1).jsonprune;
                    if (o1 == null) { block = 22; continue; }
                case 19:
                    api.kotlin.jvm.internal.p.d(o1);
                    i3 = java.lang.reflect.Array.getLength(o1);
                    i4 = i2;
                case 20:
                    if (i4 >= i3) { block = 22; continue; }
                case 21:
                    o5 = ((Object[]) o1)[i4];
                    api.kotlin.jvm.internal.p.d(o5);
                    ((api.java.util.List) o0).add(o5);
                    i4 = i4 + 1;
                    block = 20; continue;
                case 22:
                    o1 = ((api.com.adguard.corelibs.proxy.RequestProcessedEvent$AppliedRules) arg1).hls;
                    if (o1 == null) { block = 26; continue; }
                case 23:
                    api.kotlin.jvm.internal.p.d(o1);
                    i3 = java.lang.reflect.Array.getLength(o1);
                    i4 = i2;
                case 24:
                    if (i4 >= i3) { block = 26; continue; }
                case 25:
                    o5 = ((Object[]) o1)[i4];
                    api.kotlin.jvm.internal.p.d(o5);
                    ((api.java.util.List) o0).add(o5);
                    i4 = i4 + 1;
                    block = 24; continue;
                case 26:
                    o1 = ((api.com.adguard.corelibs.proxy.RequestProcessedEvent$AppliedRules) arg1).csp;
                    if (o1 == null) { block = 30; continue; }
                case 27:
                    api.kotlin.jvm.internal.p.d(o1);
                    i3 = java.lang.reflect.Array.getLength(o1);
                    i4 = i2;
                case 28:
                    if (i4 >= i3) { block = 30; continue; }
                case 29:
                    o5 = ((Object[]) o1)[i4];
                    api.kotlin.jvm.internal.p.d(o5);
                    ((api.java.util.List) o0).add(o5);
                    i4 = i4 + 1;
                    block = 28; continue;
                case 30:
                    o1 = ((api.com.adguard.corelibs.proxy.RequestProcessedEvent$AppliedRules) arg1).replace;
                    if (o1 == null) { block = 34; continue; }
                case 31:
                    api.kotlin.jvm.internal.p.d(o1);
                    i3 = java.lang.reflect.Array.getLength(o1);
                    i4 = i2;
                case 32:
                    if (i4 >= i3) { block = 34; continue; }
                case 33:
                    o5 = ((Object[]) o1)[i4];
                    api.kotlin.jvm.internal.p.d(o5);
                    ((api.java.util.List) o0).add(o5);
                    i4 = i4 + 1;
                    block = 32; continue;
                case 34:
                    o1 = ((api.com.adguard.corelibs.proxy.RequestProcessedEvent$AppliedRules) arg1).removeheader;
                    if (o1 == null) { block = 38; continue; }
                case 35:
                    api.kotlin.jvm.internal.p.d(o1);
                    i3 = java.lang.reflect.Array.getLength(o1);
                    i4 = i2;
                case 36:
                    if (i4 >= i3) { block = 38; continue; }
                case 37:
                    o5 = ((Object[]) o1)[i4];
                    api.kotlin.jvm.internal.p.d(o5);
                    ((api.java.util.List) o0).add(o5);
                    i4 = i4 + 1;
                    block = 36; continue;
                case 38:
                    o1 = ((api.com.adguard.corelibs.proxy.RequestProcessedEvent$AppliedRules) arg1).permissions;
                    if (o1 == null) { block = 42; continue; }
                case 39:
                    api.kotlin.jvm.internal.p.d(o1);
                    i3 = java.lang.reflect.Array.getLength(o1);
                    i4 = i2;
                case 40:
                    if (i4 >= i3) { block = 42; continue; }
                case 41:
                    o5 = ((Object[]) o1)[i4];
                    api.kotlin.jvm.internal.p.d(o5);
                    ((api.java.util.List) o0).add(o5);
                    i4 = i4 + 1;
                    block = 40; continue;
                case 42:
                    o1 = ((api.com.adguard.corelibs.proxy.RequestProcessedEvent$AppliedRules) arg1).referrerpolicy;
                    if (o1 == null) { block = 46; continue; }
                case 43:
                    api.kotlin.jvm.internal.p.d(o1);
                    i3 = java.lang.reflect.Array.getLength(o1);
                    i4 = i2;
                case 44:
                    if (i4 >= i3) { block = 46; continue; }
                case 45:
                    o5 = ((Object[]) o1)[i4];
                    api.kotlin.jvm.internal.p.d(o5);
                    ((api.java.util.List) o0).add(o5);
                    i4 = i4 + 1;
                    block = 44; continue;
                case 46:
                    o1 = ((api.com.adguard.corelibs.proxy.RequestProcessedEvent$AppliedRules) arg1).cookie;
                    if (o1 == null) { block = 50; continue; }
                case 47:
                    api.kotlin.jvm.internal.p.d(o1);
                    i3 = java.lang.reflect.Array.getLength(o1);
                    i4 = i2;
                case 48:
                    if (i4 >= i3) { block = 50; continue; }
                case 49:
                    o5 = ((Object[]) o1)[i4];
                    api.kotlin.jvm.internal.p.d(o5);
                    ((api.java.util.List) o0).add(o5);
                    i4 = i4 + 1;
                    block = 48; continue;
                case 50:
                    o1 = ((api.com.adguard.corelibs.proxy.RequestProcessedEvent$AppliedRules) arg1).stealth;
                    if (o1 == null) { block = 54; continue; }
                case 51:
                    api.kotlin.jvm.internal.p.d(o1);
                    i3 = java.lang.reflect.Array.getLength(o1);
                    i4 = i2;
                case 52:
                    if (i4 >= i3) { block = 54; continue; }
                case 53:
                    o5 = ((Object[]) o1)[i4];
                    api.kotlin.jvm.internal.p.d(o5);
                    ((api.java.util.List) o0).add(o5);
                    i4 = i4 + 1;
                    block = 52; continue;
                case 54:
                    arg1 = ((api.com.adguard.corelibs.proxy.RequestProcessedEvent$AppliedRules) arg1).extension;
                    if (arg1 == null) { block = 58; continue; }
                case 55:
                    api.kotlin.jvm.internal.p.d(arg1);
                    i1 = java.lang.reflect.Array.getLength(arg1);
                case 56:
                    if (i2 >= i1) { block = 58; continue; }
                case 57:
                    o3 = ((Object[]) arg1)[i2];
                    api.kotlin.jvm.internal.p.d(o3);
                    ((api.java.util.List) o0).add(o3);
                    i2 = i2 + 1;
                    block = 56; continue;
                case 58:
                    arg1 = api.f7.q.a(o0);
                    return arg1;
            }
        }
    }

    /** d(LG/h$d;)LT2/c; */
    public static Object d(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.com.adguard.corelibs.proxy.RequestProcessedEvent.$allocate();
                    ((api.com.adguard.corelibs.proxy.RequestProcessedEvent) o0).$init();
                    o1 = ((api.G.h$d) arg1).f();
                    ((api.com.adguard.corelibs.proxy.RequestProcessedEvent) o0).appName = o1;
                    o1 = api.com.adguard.corelibs.proxy.RequestProcessedEvent$AppliedRules.$allocate();
                    ((api.com.adguard.corelibs.proxy.RequestProcessedEvent$AppliedRules) o1).$init();
                    o2 = ((api.G.h$d) arg1).a();
                    ((api.com.adguard.corelibs.proxy.RequestProcessedEvent$AppliedRules) o1).url = o2;
                    ((api.com.adguard.corelibs.proxy.RequestProcessedEvent) o0).appliedRules = o1;
                    arg1 = ((api.G.h$d) arg1).c();
                    ((api.com.adguard.corelibs.proxy.RequestProcessedEvent) o0).remoteAddress = arg1;
                    arg1 = api.com.adguard.corelibs.proxy.RequestStatus.BLOCKED;
                    ((api.com.adguard.corelibs.proxy.RequestProcessedEvent) o0).mainRequestStatus = arg1;
                    arg1 = api.com.adguard.corelibs.proxy.FilteringLogAction.actionFromEvent(o0);
                    i1 = 0;
                    o1 = null;
                    if (arg1 != null) { block = 2; continue; }
                case 1:
                    return o1;
                case 2:
                    o2 = api.T2.e.$allocate();
                    o3 = ((api.com.adguard.corelibs.proxy.FilteringLogAction) arg1).getCode();
                    o3 = ((api.T2.d) self).l(o3);
                    if (o3 != null) { block = 4; continue; }
                case 3:
                    return o1;
                case 4:
                    ((api.T2.e) o2).$init(arg1, o0, o3, o1);
                    return o2;
            }
        }
    }

    /** e(LG/h$h;)LT2/c; */
    public static Object e(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.com.adguard.corelibs.proxy.RequestProcessedEvent.$allocate();
                    ((api.com.adguard.corelibs.proxy.RequestProcessedEvent) o0).$init();
                    o1 = ((api.G.h$h) arg1).e();
                    ((api.com.adguard.corelibs.proxy.RequestProcessedEvent) o0).appName = o1;
                    o1 = api.com.adguard.corelibs.proxy.RequestProcessedEvent$AppliedRules.$allocate();
                    ((api.com.adguard.corelibs.proxy.RequestProcessedEvent$AppliedRules) o1).$init();
                    ((api.com.adguard.corelibs.proxy.RequestProcessedEvent) o0).appliedRules = o1;
                    arg1 = ((api.G.h$h) arg1).b();
                    ((api.com.adguard.corelibs.proxy.RequestProcessedEvent) o0).remoteAddress = arg1;
                    arg1 = api.com.adguard.corelibs.proxy.RequestStatus.NONE;
                    ((api.com.adguard.corelibs.proxy.RequestProcessedEvent) o0).mainRequestStatus = arg1;
                    arg1 = api.com.adguard.corelibs.proxy.FilteringLogAction.actionFromEvent(o0);
                    i1 = 0;
                    o1 = null;
                    if (arg1 != null) { block = 2; continue; }
                case 1:
                    return o1;
                case 2:
                    o2 = api.T2.e.$allocate();
                    o3 = ((api.com.adguard.corelibs.proxy.FilteringLogAction) arg1).getCode();
                    o3 = ((api.T2.d) self).l(o3);
                    if (o3 != null) { block = 4; continue; }
                case 3:
                    return o1;
                case 4:
                    ((api.T2.e) o2).$init(arg1, o0, o3, o1);
                    return o2;
            }
        }
    }

    /** f(LG/h$k;)LT2/c; */
    public static Object f(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null, o10 = null, o11 = null, o12 = null;
        int i0 = 0, i1 = 0, i3 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.G.h$k) arg1).b();
                    o0 = ((api.G.a) o0).b();
                    if (o0 == null) { block = 14; continue; }
                case 1:
                    o1 = ".";
                    o0 = api.N8.o.u0(o0, o1);
                    if (o0 != null) { block = 3; continue; }
                case 2:
                    block = 14; continue;
                case 3:
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    o2 = "||";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    ((api.java.lang.StringBuilder) o1).append(o0);
                    o2 = "^";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    o1 = ((api.java.lang.StringBuilder) o1).$toString();
                    o3 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o3).$init();
                    o4 = "0.0.0.0 ";
                    ((api.java.lang.StringBuilder) o3).append(o4);
                    ((api.java.lang.StringBuilder) o3).append(o0);
                    o3 = ((api.java.lang.StringBuilder) o3).$toString();
                    o1 = new api.java.lang.String[] {(api.java.lang.String) o1, (api.java.lang.String) o3};
                    o1 = api.f7.q.p(o1);
                    o6 = api.java.util.ArrayList.$allocate();
                    i3 = 10;
                    i3 = api.f7.q.x(o1, i3);
                    ((api.java.util.ArrayList) o6).$init(i3);
                    o1 = ((api.java.lang.Iterable) o1).iterator();
                case 4:
                    i3 = ((api.java.util.Iterator) o1).hasNext();
                    if (i3 == 0) { block = 6; continue; }
                case 5:
                    o3 = ((api.java.util.Iterator) o1).next();
                    o3 = bridge.Runtime.cast(o3, api.java.lang.String.class);
                    o4 = api.T2.b.$allocate();
                    ((api.T2.b) o4).$init(o3);
                    ((api.java.util.Collection) o6).add(o4);
                    block = 4; continue;
                case 6:
                    i1 = (arg1 instanceof api.G.h$e ? 1 : 0);
                    if (i1 == 0) { block = 8; continue; }
                case 7:
                    arg1 = api.T2.a.$allocate();
                    o8 = api.f7.q.m();
                    o9 = api.f7.q.m();
                    o1 = api.T2.b.$allocate();
                    o3 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o3).$init();
                    o4 = "@@||";
                    ((api.java.lang.StringBuilder) o3).append(o4);
                    ((api.java.lang.StringBuilder) o3).append(o0);
                    ((api.java.lang.StringBuilder) o3).append(o2);
                    o0 = ((api.java.lang.StringBuilder) o3).$toString();
                    ((api.T2.b) o1).$init(o0);
                    o10 = api.f7.q.e(o1);
                    o11 = api.T2.k.Whitelist;
                    o12 = api.T2.h.DnsUserRules;
                    o7 = arg1;
                    ((api.T2.a) o7).$init(o8, o9, o10, o11, o12);
                    block = 12; continue;
                case 8:
                    i0 = (arg1 instanceof api.G.h$a ? 1 : 0);
                    if (i0 == 0) { block = 10; continue; }
                case 9:
                    arg1 = api.T2.a.$allocate();
                    o0 = api.T2.i$c.$allocate();
                    i1 = 1;
                    ((api.T2.i$c) o0).$init(i1);
                    o4 = api.f7.q.e(o0);
                    o5 = api.f7.q.m();
                    o7 = api.T2.k.Block;
                    o8 = api.T2.h.DnsUserRules;
                    o3 = arg1;
                    ((api.T2.a) o3).$init(o4, o5, o6, o7, o8);
                    block = 12; continue;
                case 10:
                    iA1 = (arg1 instanceof api.G.h$p ? 1 : 0);
                    if (iA1 == 0) { block = 13; continue; }
                case 11:
                    arg1 = api.T2.a.$allocate();
                    o4 = api.f7.q.m();
                    o5 = api.f7.q.m();
                    o7 = api.T2.k.Block;
                    o8 = api.T2.h.DnsUserRules;
                    o3 = arg1;
                    ((api.T2.a) o3).$init(o4, o5, o6, o7, o8);
                case 12:
                    return arg1;
                case 13:
                    arg1 = api.e7.l.$allocate();
                    ((api.e7.l) arg1).$init();
                    throw (Throwable) arg1;
                case 14:
                    iA1 = 0;
                    arg1 = null;
                    return arg1;
            }
        }
    }

    /** g(LG/h$n;)LT2/c; */
    public static Object g(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null;
        int i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.com.adguard.corelibs.proxy.RequestProcessedEvent.$allocate();
                    ((api.com.adguard.corelibs.proxy.RequestProcessedEvent) o0).$init();
                    o1 = ((api.G.h$n) arg1).j();
                    ((api.com.adguard.corelibs.proxy.RequestProcessedEvent) o0).appName = o1;
                    o1 = ((api.G.h$n) arg1).l();
                    ((api.com.adguard.corelibs.proxy.RequestProcessedEvent) o0).requestUrl = o1;
                    o1 = ((api.G.h$n) arg1).k();
                    ((api.com.adguard.corelibs.proxy.RequestProcessedEvent) o0).referrerUrl = o1;
                    o1 = api.com.adguard.corelibs.proxy.CookieModifiedEvent.$allocate();
                    ((api.com.adguard.corelibs.proxy.CookieModifiedEvent) o1).$init();
                    o2 = ((api.G.h$n) arg1).m();
                    ((api.com.adguard.corelibs.proxy.CookieModifiedEvent) o1).source = o2;
                    o2 = ((api.G.h$n) arg1).c();
                    ((api.com.adguard.corelibs.proxy.CookieModifiedEvent) o1).appliedRules = o2;
                    o2 = api.com.adguard.corelibs.proxy.HttpHeader.$allocate();
                    o3 = ((api.G.h$n) arg1).h();
                    o4 = ((api.G.h$n) arg1).i();
                    ((api.com.adguard.corelibs.proxy.HttpHeader) o2).$init(o3, o4);
                    ((api.com.adguard.corelibs.proxy.CookieModifiedEvent) o1).original = o2;
                    o2 = api.com.adguard.corelibs.proxy.HttpHeader.$allocate();
                    o3 = ((api.G.h$n) arg1).f();
                    arg1 = ((api.G.h$n) arg1).g();
                    ((api.com.adguard.corelibs.proxy.HttpHeader) o2).$init(o3, arg1);
                    ((api.com.adguard.corelibs.proxy.CookieModifiedEvent) o1).modified = o2;
                    arg1 = api.com.adguard.corelibs.proxy.FilteringLogAction.actionFromCookieEvent(o1, o0);
                    i1 = 0;
                    o1 = null;
                    if (arg1 != null) { block = 2; continue; }
                case 1:
                    return o1;
                case 2:
                    o2 = api.T2.e.$allocate();
                    o3 = ((api.com.adguard.corelibs.proxy.FilteringLogAction) arg1).getCode();
                    o3 = ((api.T2.d) self).l(o3);
                    if (o3 != null) { block = 4; continue; }
                case 3:
                    return o1;
                case 4:
                    ((api.T2.e) o2).$init(arg1, o0, o3, o1);
                    return o2;
            }
        }
    }

    /** h(LG/h$o;Lcom/adguard/filter/NativeFilterRule;)LT2/c; */
    public static Object h(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = (arg1 instanceof api.G.h$g ? 1 : 0);
                    i1 = 0;
                    o1 = null;
                    if (i0 == 0) { block = 3; continue; }
                case 1:
                    o0 = arg1;
                    o0 = bridge.Runtime.cast(o0, api.G.h$g.class);
                    i0 = ((api.G.h$g) o0).g();
                    if (i0 == 0) { block = 3; continue; }
                case 2:
                    return o1;
                case 3:
                    o0 = api.com.adguard.corelibs.proxy.RequestProcessedEvent.$allocate();
                    ((api.com.adguard.corelibs.proxy.RequestProcessedEvent) o0).$init();
                    o2 = ((api.G.h$o) arg1).b();
                    o2 = ((api.G.p) o2).m();
                    ((api.com.adguard.corelibs.proxy.RequestProcessedEvent) o0).appName = o2;
                    o2 = ((api.G.h$o) arg1).b();
                    o2 = ((api.G.p) o2).s();
                    ((api.com.adguard.corelibs.proxy.RequestProcessedEvent) o0).requestUrl = o2;
                    o2 = ((api.G.h$o) arg1).b();
                    o2 = ((api.G.p) o2).q();
                    ((api.com.adguard.corelibs.proxy.RequestProcessedEvent) o0).referrerUrl = o2;
                    o2 = ((api.G.h$o) arg1).b();
                    o2 = ((api.G.p) o2).c();
                    ((api.com.adguard.corelibs.proxy.RequestProcessedEvent) o0).appliedRules = o2;
                    o2 = ((api.G.h$o) arg1).b();
                    o2 = ((api.G.p) o2).r();
                    ((api.com.adguard.corelibs.proxy.RequestProcessedEvent) o0).remoteAddress = o2;
                    o2 = ((api.G.h$o) arg1).b();
                    o2 = ((api.G.p) o2).z();
                    o2 = api.G.l.f(o2);
                    ((api.com.adguard.corelibs.proxy.RequestProcessedEvent) o0).protocol = o2;
                    o2 = ((api.G.h$o) arg1).a();
                    ((api.com.adguard.corelibs.proxy.RequestProcessedEvent) o0).mainRequestStatus = o2;
                    arg1 = ((api.G.h$o) arg1).b();
                    arg1 = ((api.G.p) arg1).w();
                    ((api.com.adguard.corelibs.proxy.RequestProcessedEvent) o0).requestStatus = arg1;
                    if (arg2 != null) { block = 5; continue; }
                case 4:
                    arg1 = api.com.adguard.corelibs.proxy.FilteringLogAction.actionFromEvent(o0);
                    block = 6; continue;
                case 5:
                    arg1 = ((api.com.adguard.filter.NativeFilterRule) arg2).ruleText;
                    arg1 = api.com.adguard.corelibs.proxy.FilteringLogAction.actionFromEventAndRule(o0, arg1);
                case 6:
                    if (arg1 != null) { block = 8; continue; }
                case 7:
                    return o1;
                case 8:
                    o2 = api.T2.e.$allocate();
                    o3 = ((api.com.adguard.corelibs.proxy.FilteringLogAction) arg1).getCode();
                    o3 = ((api.T2.d) self).l(o3);
                    if (o3 != null) { block = 10; continue; }
                case 9:
                    return o1;
                case 10:
                    ((api.T2.e) o2).$init(arg1, o0, o3, arg2);
                    return o2;
            }
        }
    }

    /** i(LG/h$r;)LT2/c; */
    public static Object i(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.com.adguard.corelibs.proxy.RequestProcessedEvent.$allocate();
                    ((api.com.adguard.corelibs.proxy.RequestProcessedEvent) o0).$init();
                    o1 = ((api.G.h$r) arg1).g();
                    ((api.com.adguard.corelibs.proxy.RequestProcessedEvent) o0).appName = o1;
                    o1 = ((api.G.h$r) arg1).i();
                    ((api.com.adguard.corelibs.proxy.RequestProcessedEvent) o0).requestUrl = o1;
                    o1 = ((api.G.h$r) arg1).h();
                    ((api.com.adguard.corelibs.proxy.RequestProcessedEvent) o0).referrerUrl = o1;
                    o1 = api.com.adguard.corelibs.proxy.HtmlElementRemovedEvent.$allocate();
                    ((api.com.adguard.corelibs.proxy.HtmlElementRemovedEvent) o1).$init();
                    o2 = ((api.G.h$r) arg1).a();
                    ((api.com.adguard.corelibs.proxy.HtmlElementRemovedEvent) o1).filterRule = o2;
                    o2 = ((api.G.h$r) arg1).b();
                    ((api.com.adguard.corelibs.proxy.HtmlElementRemovedEvent) o1).blockedUrl = o2;
                    o2 = ((api.G.h$r) arg1).f();
                    ((api.com.adguard.corelibs.proxy.HtmlElementRemovedEvent) o1).htmlElementName = o2;
                    o2 = ((api.G.h$r) arg1).e();
                    ((api.com.adguard.corelibs.proxy.HtmlElementRemovedEvent) o1).htmlElement = o2;
                    arg1 = ((api.G.h$r) arg1).j();
                    ((api.com.adguard.corelibs.proxy.HtmlElementRemovedEvent) o1).resourceType = arg1;
                    arg1 = api.com.adguard.corelibs.proxy.FilteringLogAction.actionFromHtmlEvent(o1, o0);
                    i1 = 0;
                    o1 = null;
                    if (arg1 != null) { block = 2; continue; }
                case 1:
                    return o1;
                case 2:
                    o2 = api.T2.e.$allocate();
                    o3 = ((api.com.adguard.corelibs.proxy.FilteringLogAction) arg1).getCode();
                    o3 = ((api.T2.d) self).l(o3);
                    if (o3 != null) { block = 4; continue; }
                case 3:
                    return o1;
                case 4:
                    ((api.T2.e) o2).$init(arg1, o0, o3, o1);
                    return o2;
            }
        }
    }

    /** j(LG/h$s;)LT2/c; */
    public static Object j(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.com.adguard.corelibs.proxy.RequestProcessedEvent.$allocate();
                    ((api.com.adguard.corelibs.proxy.RequestProcessedEvent) o0).$init();
                    o1 = ((api.G.h$s) arg1).f();
                    ((api.com.adguard.corelibs.proxy.RequestProcessedEvent) o0).appName = o1;
                    o1 = api.com.adguard.corelibs.proxy.RequestProcessedEvent$AppliedRules.$allocate();
                    ((api.com.adguard.corelibs.proxy.RequestProcessedEvent$AppliedRules) o1).$init();
                    o2 = ((api.G.h$s) arg1).a();
                    ((api.com.adguard.corelibs.proxy.RequestProcessedEvent$AppliedRules) o1).url = o2;
                    ((api.com.adguard.corelibs.proxy.RequestProcessedEvent) o0).appliedRules = o1;
                    arg1 = ((api.G.h$s) arg1).c();
                    ((api.com.adguard.corelibs.proxy.RequestProcessedEvent) o0).remoteAddress = arg1;
                    arg1 = api.com.adguard.corelibs.proxy.RequestStatus.ALLOWED;
                    ((api.com.adguard.corelibs.proxy.RequestProcessedEvent) o0).mainRequestStatus = arg1;
                    arg1 = api.com.adguard.corelibs.proxy.FilteringLogAction.actionFromEvent(o0);
                    i1 = 0;
                    o1 = null;
                    if (arg1 != null) { block = 2; continue; }
                case 1:
                    return o1;
                case 2:
                    o2 = api.T2.e.$allocate();
                    o3 = ((api.com.adguard.corelibs.proxy.FilteringLogAction) arg1).getCode();
                    o3 = ((api.T2.d) self).l(o3);
                    if (o3 != null) { block = 4; continue; }
                case 3:
                    return o1;
                case 4:
                    ((api.T2.e) o2).$init(arg1, o0, o3, o1);
                    return o2;
            }
        }
    }

    /** k(LG/h$o;)Ljava/util/List; */
    public static Object k(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i1 = 0, i2 = 0, i3 = 0, i4 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.G.h$o) arg1).b();
                    o0 = ((api.G.p) o0).c();
                    i1 = 0;
                    o1 = null;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    o0 = ((api.T2.d) self).c(o0);
                    block = 3; continue;
                case 2:
                    o0 = o1;
                case 3:
                    if (o0 != null) { block = 5; continue; }
                case 4:
                    o0 = api.f7.q.m();
                case 5:
                    i2 = ((api.java.util.List) o0).isEmpty();
                    if (i2 == 0) { block = 7; continue; }
                case 6:
                    arg1 = ((api.T2.d) self).h(arg1, o1);
                    arg1 = api.f7.q.q(arg1);
                    return arg1;
                case 7:
                    o1 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o1).$init();
                    o0 = ((api.java.lang.Iterable) o0).iterator();
                case 8:
                    i2 = ((api.java.util.Iterator) o0).hasNext();
                    if (i2 == 0) { block = 11; continue; }
                case 9:
                    o2 = ((api.java.util.Iterator) o0).next();
                    o3 = o2;
                    o3 = bridge.Runtime.cast(o3, api.com.adguard.filter.NativeFilterRule.class);
                    i3 = ((api.com.adguard.filter.NativeFilterRule) o3).filterListId;
                    i4 = -1;
                    if (i3 == i4) { block = 8; continue; }
                case 10:
                    ((api.java.util.Collection) o1).add(o2);
                    block = 8; continue;
                case 11:
                    o0 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o0).$init();
                    o1 = ((api.java.lang.Iterable) o1).iterator();
                case 12:
                    i2 = ((api.java.util.Iterator) o1).hasNext();
                    if (i2 == 0) { block = 15; continue; }
                case 13:
                    o2 = ((api.java.util.Iterator) o1).next();
                    o2 = bridge.Runtime.cast(o2, api.com.adguard.filter.NativeFilterRule.class);
                    o3 = api.T2.d.a;
                    o2 = ((api.T2.d) o3).h(arg1, o2);
                    if (o2 == null) { block = 12; continue; }
                case 14:
                    ((api.java.util.Collection) o0).add(o2);
                    block = 12; continue;
                case 15:
                    return o0;
            }
        }
    }

    /** l(Lcom/adguard/corelibs/proxy/FilteringLogAction$Code;)LT2/k; */
    public static Object l(Object self, Object arg1) throws Throwable {
        Object o1 = null;
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = -1;
                    if (arg1 != null) { block = 2; continue; }
                case 1:
                    iA1 = i0;
                    block = 3; continue;
                case 2:
                    o1 = api.T2.d$a.a;
                    iA1 = ((api.java.lang.Enum) arg1).ordinal();
                    iA1 = ((int[]) o1)[iA1];
                case 3:
                    if (iA1 == i0) { block = 9; continue; }
                case 4:
                    i0 = 1;
                    if (iA1 == i0) { block = 8; continue; }
                case 5:
                    i0 = 2;
                    if (iA1 != i0) { block = 7; continue; }
                case 6:
                    arg1 = api.T2.k.Whitelist;
                    block = 10; continue;
                case 7:
                    arg1 = api.e7.l.$allocate();
                    ((api.e7.l) arg1).$init();
                    throw (Throwable) arg1;
                case 8:
                    arg1 = api.T2.k.Block;
                    block = 10; continue;
                case 9:
                    iA1 = 0;
                    arg1 = null;
                case 10:
                    return arg1;
            }
        }
    }
}
