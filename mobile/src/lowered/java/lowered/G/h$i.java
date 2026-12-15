package lowered.G;

/** FilteringLogEvents.kt (G.h$i) */
public final class h$i {

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        ((api.java.lang.Object) self).$init();
        return;
    }

    /** <init>(Lkotlin/jvm/internal/h;)V */
    public static void initialize$2(Object self, Object arg1) throws Throwable {
        ((api.G.h$i) self).$init();
        return;
    }

    /** b(LG/h$i;Lc4/a;)Lcom/adguard/filter/NativeFilterRule; */
    public static Object b(Object arg1, Object arg2) throws Throwable {
        arg1 = ((api.G.h$i) arg1).t(arg2);
        return arg1;
    }

    /** c(LG/h$i;Lc4/a;)LG/a; */
    public static Object c(Object arg1, Object arg2) throws Throwable {
        arg1 = ((api.G.h$i) arg1).w(arg2);
        return arg1;
    }

    /** d(LG/h$i;Lc4/a;Ljava/lang/String;)Lcom/adguard/filter/NativeFilterRule; */
    public static Object d(Object arg1, Object arg2, Object arg3) throws Throwable {
        arg1 = ((api.G.h$i) arg1).x(arg2, arg3);
        return arg1;
    }

    /** e(LG/h$i;Lc4/a;Ljava/lang/String;)[Lcom/adguard/filter/NativeFilterRule; */
    public static Object e(Object arg1, Object arg2, Object arg3) throws Throwable {
        arg1 = ((api.G.h$i) arg1).y(arg2, arg3);
        return arg1;
    }

    /** f(LG/h$i;Lc4/a;Ljava/lang/String;)Ljava/net/InetSocketAddress; */
    public static Object f(Object arg1, Object arg2, Object arg3) throws Throwable {
        arg1 = ((api.G.h$i) arg1).z(arg2, arg3);
        return arg1;
    }

    /** g(LG/h$i;Lc4/a;)LG/p; */
    public static Object g(Object arg1, Object arg2) throws Throwable {
        arg1 = ((api.G.h$i) arg1).C(arg2);
        return arg1;
    }

    /** h(LG/h$i;Lc4/b;LG/a;)V */
    public static void h(Object arg1, Object arg2, Object arg3) throws Throwable {
        ((api.G.h$i) arg1).E(arg2, arg3);
        return;
    }

    /** i(LG/h$i;Lc4/b;Ljava/lang/String;Lcom/adguard/filter/NativeFilterRule;)V */
    public static void i(Object arg1, Object arg2, Object arg3, Object arg4) throws Throwable {
        ((api.G.h$i) arg1).F(arg2, arg3, arg4);
        return;
    }

    /** j(LG/h$i;Lc4/b;Ljava/lang/String;[Lcom/adguard/filter/NativeFilterRule;)V */
    public static void j(Object arg1, Object arg2, Object arg3, Object arg4) throws Throwable {
        ((api.G.h$i) arg1).G(arg2, arg3, arg4);
        return;
    }

    /** k(LG/h$i;Lc4/b;Ljava/lang/String;Ljava/net/InetSocketAddress;)V */
    public static void k(Object arg1, Object arg2, Object arg3, Object arg4) throws Throwable {
        ((api.G.h$i) arg1).H(arg2, arg3, arg4);
        return;
    }

    /** l(LG/h$i;Lc4/b;Ljava/lang/String;Ljava/util/Map;)V */
    public static void l(Object arg1, Object arg2, Object arg3, Object arg4) throws Throwable {
        ((api.G.h$i) arg1).I(arg2, arg3, arg4);
        return;
    }

    /** m(LG/h$i;Lc4/b;LG/p;)V */
    public static void m(Object arg1, Object arg2, Object arg3) throws Throwable {
        ((api.G.h$i) arg1).J(arg2, arg3);
        return;
    }

    /** n(LG/h$i;Lc4/a;)LG/h$a; */
    public static Object n(Object arg1, Object arg2) throws Throwable {
        arg1 = ((api.G.h$i) arg1).K(arg2);
        return arg1;
    }

    /** o(LG/h$i;Lc4/a;)LG/h$e; */
    public static Object o(Object arg1, Object arg2) throws Throwable {
        arg1 = ((api.G.h$i) arg1).L(arg2);
        return arg1;
    }

    /** p(LG/h$i;Lc4/a;)LG/h$g; */
    public static Object p(Object arg1, Object arg2) throws Throwable {
        arg1 = ((api.G.h$i) arg1).M(arg2);
        return arg1;
    }

    /** q(LG/h$i;Lc4/a;)LG/h$l; */
    public static Object q(Object arg1, Object arg2) throws Throwable {
        arg1 = ((api.G.h$i) arg1).N(arg2);
        return arg1;
    }

    /** r(LG/h$i;Lc4/a;)LG/h$k; */
    public static Object r(Object arg1, Object arg2) throws Throwable {
        arg1 = ((api.G.h$i) arg1).O(arg2);
        return arg1;
    }

    /** s(LG/h$i;Lc4/a;)LG/h$o; */
    public static Object s(Object arg1, Object arg2) throws Throwable {
        arg1 = ((api.G.h$i) arg1).P(arg2);
        return arg1;
    }

    /** A(Lc4/a;Ljava/lang/String;)Ljava/util/Map; */
    public static Object A(Object self, Object view, Object key) throws Throwable {
        Object o0 = null;
        o0 = api.G.FilteringLogEvents$i$x.e;
        view = ((api.c4.DeserializedJsonView) view).k(key, o0);
        view = bridge.Runtime.cast(view, api.java.util.Map.class);
        return view;
    }

    /** B(Lc4/a;)Lcom/adguard/filter/NativeFilterRule$RuleType; */
    public static Object B(Object self, Object ruleView) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA1 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "type";
                    ruleView = ((api.c4.DeserializedJsonView) ruleView).p(o0);
                    if (ruleView != null) { block = 2; continue; }
                case 1:
                    ruleView = api.com.adguard.filter.NativeFilterRule$RuleType.INVALID_RULE;
                    return ruleView;
                case 2:
                    try {
                        o0 = api.e7.Result$o.e;
                        ruleView = api.com.adguard.filter.NativeFilterRule$RuleType.valueOf(ruleView);
                        ruleView = api.e7.Result$o.a(ruleView);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 3:
                    block = 5; continue;
                case 4:
                    ruleView = caughtError;
                    o0 = api.e7.Result$o.e;
                    ruleView = api.e7.Result$p.a(ruleView);
                    ruleView = api.e7.Result$o.a(ruleView);
                case 5:
                    i0 = api.e7.Result$o.c(ruleView);
                    if (i0 == 0) { block = 7; continue; }
                case 6:
                    iA1 = 0;
                    ruleView = null;
                case 7:
                    ruleView = bridge.Runtime.cast(ruleView, api.com.adguard.filter.NativeFilterRule$RuleType.class);
                    if (ruleView != null) { block = 9; continue; }
                case 8:
                    ruleView = api.com.adguard.filter.NativeFilterRule$RuleType.INVALID_RULE;
                case 9:
                    return ruleView;
            }
        }
    }

    /** C(Lc4/a;)LG/p; */
    public static Object C(Object self, Object view) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null, o10 = null, o11 = null, o12 = null, o13 = null, o14 = null, o15 = null, o16 = null, o17 = null, o18 = null, o20 = null, o21 = null, o22 = null, o25 = null, o26 = null, o27 = null, o28 = null, o29 = null, o30 = null, o31 = null, o34 = null, o35 = null, o36 = null;
        int i0 = 0, i3 = 0, i5 = 0, i6 = 0, i7 = 0, i14 = 0, i15 = 0, i17 = 0, i19 = 0, i20 = 0, i21 = 0, i28 = 0, i34 = 0, i36 = 0;
        long l6 = 0L, l8 = 0L, l17 = 0L, l19 = 0L, l21 = 0L, l22 = 0L, l23 = 0L, l24 = 0L, l26 = 0L, l32 = 0L;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o1 = self;
                    o2 = view;
                    o0 = "packageName";
                    o0 = ((api.c4.DeserializedJsonView) o2).p(o0);
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    o0 = "";
                case 2:
                    o4 = o0;
                    o0 = "protocol";
                    o0 = ((api.c4.DeserializedJsonView) o2).p(o0);
                    if (o0 == null) { block = 12; continue; }
                case 3:
                    o5 = api.G.h.e;
                case 4:
                    try {
                        o5 = api.e7.Result$o.e;
                        o0 = api.com.adguard.corelibs.network.Protocol.valueOf(o0);
                        o0 = api.e7.Result$o.a(o0);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 5:
                    block = 7; continue;
                case 6:
                    o0 = caughtError;
                    o5 = api.e7.Result$o.e;
                    o0 = api.e7.Result$p.a(o0);
                    o0 = api.e7.Result$o.a(o0);
                case 7:
                    i5 = api.e7.Result$o.c(o0);
                    if (i5 == 0) { block = 9; continue; }
                case 8:
                    i0 = 0;
                    o0 = null;
                case 9:
                    o0 = bridge.Runtime.cast(o0, api.com.adguard.corelibs.network.Protocol.class);
                    if (o0 != null) { block = 11; continue; }
                case 10:
                    block = 12; continue;
                case 11:
                    o5 = o0;
                    block = 15; continue;
                case 12:
                    o0 = "type";
                    o0 = ((api.c4.DeserializedJsonView) o2).p(o0);
                    if (o0 == null) { block = 14; continue; }
                case 13:
                    o0 = api.G.ProxyRequestType.valueOf(o0);
                    o0 = api.G.FilteringLogEventMapping.f(o0);
                    block = 11; continue;
                case 14:
                    o0 = api.com.adguard.corelibs.network.Protocol.UDP;
                    block = 11; continue;
                case 15:
                    o0 = "sessionId";
                    o0 = ((api.c4.DeserializedJsonView) o2).a(o0);
                    if (o0 == null) { block = 17; continue; }
                case 16:
                    l8 = ((api.java.lang.Long) o0).longValue();
                    block = 18; continue;
                case 17:
                    l8 = 0L;
                case 18:
                    o0 = "httpMethod";
                    o0 = ((api.c4.DeserializedJsonView) o2).p(o0);
                    o10 = "requestUrl";
                    o10 = ((api.c4.DeserializedJsonView) o2).p(o10);
                    o11 = "destinationAddress";
                    o11 = ((api.G.h$i) o1).z(o2, o11);
                    o12 = "domain";
                    o12 = ((api.c4.DeserializedJsonView) o2).p(o12);
                    o13 = "referrerUrl";
                    o13 = ((api.c4.DeserializedJsonView) o2).p(o13);
                    o14 = "redirectUrl";
                    o14 = ((api.c4.DeserializedJsonView) o2).p(o14);
                    o15 = "thirdPartyRequest";
                    o15 = ((api.c4.DeserializedJsonView) o2).g(o15);
                    if (o15 == null) { block = 20; continue; }
                case 19:
                    i15 = ((api.java.lang.Boolean) o15).booleanValue();
                    block = 21; continue;
                case 20:
                    i15 = 0;
                    o15 = null;
                case 21:
                    o3 = "modifiedMetaReason";
                    o6 = api.G.FilteringLogEvents$i.e;
                    o3 = ((api.c4.DeserializedJsonView) o2).m(o3, o6);
                    o6 = "noneOf(...)";
                    if (o3 == null) { block = 25; continue; }
                case 22:
                    o3 = api.f7.q.i0(o3);
                    if (o3 != null) { block = 24; continue; }
                case 23:
                    block = 25; continue;
                case 24:
                    i7 = ((api.java.util.List) o3).isEmpty();
                    if (i7 == 0) { block = 27; continue; }
                case 25:
                    i19 = i15;
                case 26:
                    i15 = 0;
                    o15 = null;
                    block = 32; continue;
                case 27:
                    o7 = api.com.adguard.corelibs.proxy.ModifiedMetaReason.class;
                    i19 = i15;
                    o15 = api.java.util.EnumSet.noneOf(o7);
                    api.kotlin.jvm.internal.Intrinsics.f(o15, o6);
                    o3 = ((api.java.util.List) o3).iterator();
                case 28:
                    i20 = ((api.java.util.Iterator) o3).hasNext();
                    if (i20 == 0) { block = 30; continue; }
                case 29:
                    o20 = ((api.java.util.Iterator) o3).next();
                    o21 = o3;
                    o3 = o20;
                    o3 = bridge.Runtime.cast(o3, api.java.lang.String.class);
                    o3 = api.java.lang.Enum.valueOf(o7, o3);
                    ((api.java.util.AbstractCollection) o15).add(o3);
                    o3 = o21;
                    block = 28; continue;
                case 30:
                    i3 = ((api.java.util.AbstractCollection) o15).isEmpty();
                    if (i3 == 0) { block = 32; continue; }
                case 31:
                    block = 26; continue;
                case 32:
                    o3 = "modifiedContentReasons";
                    o7 = api.G.FilteringLogEvents$i.e;
                    o3 = ((api.c4.DeserializedJsonView) o2).m(o3, o7);
                    if (o3 == null) { block = 36; continue; }
                case 33:
                    o3 = api.f7.q.i0(o3);
                    if (o3 != null) { block = 35; continue; }
                case 34:
                    block = 36; continue;
                case 35:
                    i7 = ((api.java.util.List) o3).isEmpty();
                    if (i7 == 0) { block = 38; continue; }
                case 36:
                    o20 = o15;
                case 37:
                    i21 = 0;
                    o21 = null;
                    block = 44; continue;
                case 38:
                    o7 = api.com.adguard.corelibs.proxy.ModifiedContentReason.class;
                    o20 = o15;
                    o15 = api.java.util.EnumSet.noneOf(o7);
                    api.kotlin.jvm.internal.Intrinsics.f(o15, o6);
                    o3 = ((api.java.util.List) o3).iterator();
                case 39:
                    i21 = ((api.java.util.Iterator) o3).hasNext();
                    if (i21 == 0) { block = 41; continue; }
                case 40:
                    o21 = ((api.java.util.Iterator) o3).next();
                    o22 = o3;
                    o3 = o21;
                    o3 = bridge.Runtime.cast(o3, api.java.lang.String.class);
                    o3 = api.java.lang.Enum.valueOf(o7, o3);
                    ((api.java.util.AbstractCollection) o15).add(o3);
                    o3 = o22;
                    block = 39; continue;
                case 41:
                    i3 = ((api.java.util.AbstractCollection) o15).isEmpty();
                    if (i3 == 0) { block = 43; continue; }
                case 42:
                    block = 37; continue;
                case 43:
                    o21 = o15;
                case 44:
                    o3 = "creationTime";
                    o3 = ((api.c4.DeserializedJsonView) o2).a(o3);
                    if (o3 == null) { block = 46; continue; }
                case 45:
                    l22 = ((api.java.lang.Long) o3).longValue();
                    block = 47; continue;
                case 46:
                    l22 = 0L;
                case 47:
                    o3 = "elapsedTime";
                    o3 = ((api.c4.DeserializedJsonView) o2).a(o3);
                    if (o3 == null) { block = 49; continue; }
                case 48:
                    l24 = ((api.java.lang.Long) o3).longValue();
                    block = 50; continue;
                case 49:
                    l24 = 0L;
                case 50:
                    o3 = "sent";
                    o3 = ((api.c4.DeserializedJsonView) o2).a(o3);
                    if (o3 == null) { block = 52; continue; }
                case 51:
                    l26 = ((api.java.lang.Long) o3).longValue();
                    block = 53; continue;
                case 52:
                    l26 = 0L;
                case 53:
                    o3 = "received";
                    o3 = ((api.c4.DeserializedJsonView) o2).a(o3);
                    if (o3 == null) { block = 55; continue; }
                case 54:
                    l17 = ((api.java.lang.Long) o3).longValue();
                    l32 = l17;
                    block = 56; continue;
                case 55:
                    l32 = 0L;
                case 56:
                    o3 = "resourceTypes";
                    o7 = api.G.FilteringLogEvents$i.e;
                    o3 = ((api.c4.DeserializedJsonView) o2).m(o3, o7);
                    if (o3 == null) { block = 60; continue; }
                case 57:
                    o3 = api.f7.q.i0(o3);
                    if (o3 != null) { block = 59; continue; }
                case 58:
                    block = 60; continue;
                case 59:
                    i7 = ((api.java.util.List) o3).isEmpty();
                    if (i7 == 0) { block = 61; continue; }
                case 60:
                    i28 = 0;
                    o28 = null;
                    block = 67; continue;
                case 61:
                    o7 = api.d3.ResourceType.class;
                    o15 = api.java.util.EnumSet.noneOf(o7);
                    api.kotlin.jvm.internal.Intrinsics.f(o15, o6);
                    o3 = ((api.java.util.List) o3).iterator();
                case 62:
                    i17 = ((api.java.util.Iterator) o3).hasNext();
                    if (i17 == 0) { block = 64; continue; }
                case 63:
                    o17 = ((api.java.util.Iterator) o3).next();
                    o18 = o3;
                    o3 = o17;
                    o3 = bridge.Runtime.cast(o3, api.java.lang.String.class);
                    o3 = api.java.lang.Enum.valueOf(o7, o3);
                    ((api.java.util.AbstractCollection) o15).add(o3);
                    o3 = o18;
                    block = 62; continue;
                case 64:
                    i3 = ((api.java.util.AbstractCollection) o15).isEmpty();
                    if (i3 == 0) { block = 66; continue; }
                case 65:
                    block = 60; continue;
                case 66:
                    o28 = o15;
                case 67:
                    o3 = "requestStatuses";
                    o7 = api.G.FilteringLogEvents$i.e;
                    o3 = ((api.c4.DeserializedJsonView) o2).m(o3, o7);
                    if (o3 == null) { block = 71; continue; }
                case 68:
                    o3 = api.f7.q.i0(o3);
                    if (o3 != null) { block = 70; continue; }
                case 69:
                    block = 71; continue;
                case 70:
                    i7 = ((api.java.util.List) o3).isEmpty();
                    if (i7 == 0) { block = 72; continue; }
                case 71:
                    i34 = 0;
                    o34 = null;
                    block = 78; continue;
                case 72:
                    o7 = api.com.adguard.corelibs.proxy.RequestStatus.class;
                    o15 = api.java.util.EnumSet.noneOf(o7);
                    api.kotlin.jvm.internal.Intrinsics.f(o15, o6);
                    o3 = ((api.java.util.List) o3).iterator();
                case 73:
                    i17 = ((api.java.util.Iterator) o3).hasNext();
                    if (i17 == 0) { block = 75; continue; }
                case 74:
                    o17 = ((api.java.util.Iterator) o3).next();
                    o18 = o3;
                    o3 = o17;
                    o3 = bridge.Runtime.cast(o3, api.java.lang.String.class);
                    o3 = api.java.lang.Enum.valueOf(o7, o3);
                    ((api.java.util.AbstractCollection) o15).add(o3);
                    o3 = o18;
                    block = 73; continue;
                case 75:
                    i3 = ((api.java.util.AbstractCollection) o15).isEmpty();
                    if (i3 == 0) { block = 77; continue; }
                case 76:
                    block = 71; continue;
                case 77:
                    o34 = o15;
                case 78:
                    o3 = "appliedRules";
                    o35 = ((api.G.h$i) o1).v(o2, o3);
                    o3 = "appliedStealthModeOptions";
                    o7 = api.G.FilteringLogEvents$i.e;
                    o3 = ((api.c4.DeserializedJsonView) o2).m(o3, o7);
                    if (o3 == null) { block = 82; continue; }
                case 79:
                    o3 = api.f7.q.i0(o3);
                    if (o3 != null) { block = 81; continue; }
                case 80:
                    block = 82; continue;
                case 81:
                    i7 = ((api.java.util.List) o3).isEmpty();
                    if (i7 == 0) { block = 83; continue; }
                case 82:
                    i36 = 0;
                    o36 = null;
                    block = 89; continue;
                case 83:
                    o7 = api.com.adguard.corelibs.proxy.AppliedStealthmodeOptions.class;
                    o15 = api.java.util.EnumSet.noneOf(o7);
                    api.kotlin.jvm.internal.Intrinsics.f(o15, o6);
                    o3 = ((api.java.util.List) o3).iterator();
                case 84:
                    i6 = ((api.java.util.Iterator) o3).hasNext();
                    if (i6 == 0) { block = 86; continue; }
                case 85:
                    o6 = ((api.java.util.Iterator) o3).next();
                    o6 = bridge.Runtime.cast(o6, api.java.lang.String.class);
                    o6 = api.java.lang.Enum.valueOf(o7, o6);
                    ((api.java.util.AbstractCollection) o15).add(o6);
                    block = 84; continue;
                case 86:
                    i3 = ((api.java.util.AbstractCollection) o15).isEmpty();
                    if (i3 == 0) { block = 88; continue; }
                case 87:
                    block = 82; continue;
                case 88:
                    o36 = o15;
                case 89:
                    o3 = "remoteAddress";
                    o29 = ((api.G.h$i) o1).z(o2, o3);
                    o3 = "language";
                    o30 = ((api.c4.DeserializedJsonView) o2).p(o3);
                    o3 = "tlsInfo";
                    o6 = api.G.TlsInfo$s.m;
                    o2 = ((api.c4.DeserializedJsonView) o2).q(o3, o6);
                    o31 = o2;
                    o31 = bridge.Runtime.cast(o31, api.G.TlsInfo$s.class);
                    o2 = api.G.ProxyRequestInfo.$allocate();
                    o3 = o2;
                    l6 = l8;
                    o8 = o0;
                    o9 = o10;
                    o10 = o11;
                    o11 = o12;
                    o12 = o13;
                    o13 = o14;
                    i14 = i19;
                    o15 = o20;
                    o16 = o21;
                    l17 = l22;
                    l19 = l24;
                    l21 = l26;
                    l23 = l32;
                    o25 = o28;
                    o26 = o34;
                    o27 = o35;
                    o28 = o36;
                    ((api.G.ProxyRequestInfo) o3).$init(o4, o5, l6, o8, o9, o10, o11, o12, o13, i14, o15, o16, l17, l19, l21, l23, o25, o26, o27, o28, o29, o30, o31);
                    return o2;
            }
        }
    }

    /** D(Lc4/b;Ljava/lang/String;Lcom/adguard/corelibs/proxy/RequestProcessedEvent$AppliedRules;)V */
    public static void D(Object self, Object view, Object key, Object value) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (value != null) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    o0 = api.G.FilteringLogEvents$i$y.$allocate();
                    ((api.G.FilteringLogEvents$i$y) o0).$init(value);
                    ((api.c4.SerializedJsonView) view).b(key, o0);
                    return;
            }
        }
    }

    /** E(Lc4/b;LG/a;)V */
    public static void E(Object self, Object view, Object info) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0;
        long l0 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.G.DnsRequestInfo) info).getPackageName();
                    o1 = "packageName";
                    ((api.c4.SerializedJsonView) view).e(o1, o0);
                    o0 = ((api.G.DnsRequestInfo) info).getDomain();
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    o1 = "domain";
                    ((api.c4.SerializedJsonView) view).e(o1, o0);
                case 2:
                    o0 = ((api.G.DnsRequestInfo) info).getRequestUrl();
                    if (o0 == null) { block = 4; continue; }
                case 3:
                    o1 = "requestUrl";
                    ((api.c4.SerializedJsonView) view).e(o1, o0);
                case 4:
                    o0 = "requestType";
                    o1 = ((api.G.DnsRequestInfo) info).getRequestType();
                    ((api.c4.SerializedJsonView) view).e(o0, o1);
                    o0 = ((api.G.DnsRequestInfo) info).getAnswer();
                    if (o0 == null) { block = 6; continue; }
                case 5:
                    o1 = "answer";
                    ((api.c4.SerializedJsonView) view).e(o1, o0);
                case 6:
                    o0 = ((api.G.DnsRequestInfo) info).getOriginalAnswer();
                    if (o0 == null) { block = 8; continue; }
                case 7:
                    o1 = "originalAnswer";
                    ((api.c4.SerializedJsonView) view).e(o1, o0);
                case 8:
                    o0 = ((api.G.DnsRequestInfo) info).getUpstream();
                    if (o0 == null) { block = 10; continue; }
                case 9:
                    o1 = "upstream";
                    ((api.c4.SerializedJsonView) view).e(o1, o0);
                case 10:
                    i0 = ((api.G.DnsRequestInfo) info).getElapsedTime();
                    o0 = api.java.lang.Integer.valueOf(i0);
                    o1 = "elapsedTime";
                    ((api.c4.SerializedJsonView) view).j(o1, o0);
                    l0 = ((api.G.DnsRequestInfo) info).getStartTime();
                    o0 = api.java.lang.Long.valueOf(l0);
                    o1 = "startTime";
                    ((api.c4.SerializedJsonView) view).f(o1, o0);
                    l0 = ((api.G.DnsRequestInfo) info).getSent();
                    o0 = api.java.lang.Long.valueOf(l0);
                    o1 = "sent";
                    ((api.c4.SerializedJsonView) view).f(o1, o0);
                    l0 = ((api.G.DnsRequestInfo) info).getReceived();
                    info = api.java.lang.Long.valueOf(l0);
                    o0 = "received";
                    ((api.c4.SerializedJsonView) view).f(o0, info);
                    return;
            }
        }
    }

    /** F(Lc4/b;Ljava/lang/String;Lcom/adguard/filter/NativeFilterRule;)V */
    public static void F(Object self, Object view, Object key, Object rule) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (rule != null) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    o0 = api.G.FilteringLogEvents$i$z.$allocate();
                    ((api.G.FilteringLogEvents$i$z) o0).$init(rule);
                    ((api.c4.SerializedJsonView) view).b(key, o0);
                    return;
            }
        }
    }

    /** G(Lc4/b;Ljava/lang/String;[Lcom/adguard/filter/NativeFilterRule;)V */
    public static void G(Object self, Object view, Object key, Object rules) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (rules != null) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    rules = api.f7.i.y0(rules);
                    o0 = api.G.FilteringLogEvents$i$A.e;
                    ((api.c4.SerializedJsonView) view).h(key, rules, o0);
                    return;
            }
        }
    }

    /** H(Lc4/b;Ljava/lang/String;Ljava/net/InetSocketAddress;)V */
    public static void H(Object self, Object view, Object key, Object value) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (value != null) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    o0 = api.G.FilteringLogEvents$i$B.$allocate();
                    ((api.G.FilteringLogEvents$i$B) o0).$init(value);
                    ((api.c4.SerializedJsonView) view).b(key, o0);
                    return;
            }
        }
    }

    /** I(Lc4/b;Ljava/lang/String;Ljava/util/Map;)V */
    public static void I(Object self, Object view, Object stringKey, Object map) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (map != null) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    o0 = api.G.FilteringLogEvents$i$C.$allocate();
                    ((api.G.FilteringLogEvents$i$C) o0).$init(map);
                    ((api.c4.SerializedJsonView) view).b(stringKey, o0);
                    return;
            }
        }
    }

    /** J(Lc4/b;LG/p;)V */
    public static void J(Object self, Object view, Object info) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0;
        long l0 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.G.ProxyRequestInfo) info).getPackageName();
                    o1 = "packageName";
                    ((api.c4.SerializedJsonView) view).e(o1, o0);
                    o0 = ((api.G.ProxyRequestInfo) info).getType();
                    o0 = ((api.java.lang.Enum) o0).name();
                    o1 = "type";
                    ((api.c4.SerializedJsonView) view).e(o1, o0);
                    o0 = ((api.G.ProxyRequestInfo) info).getProtocol();
                    o0 = ((api.java.lang.Enum) o0).name();
                    o1 = "protocol";
                    ((api.c4.SerializedJsonView) view).e(o1, o0);
                    l0 = ((api.G.ProxyRequestInfo) info).getSessionId();
                    o0 = api.java.lang.Long.valueOf(l0);
                    o1 = "sessionId";
                    ((api.c4.SerializedJsonView) view).f(o1, o0);
                    o0 = ((api.G.ProxyRequestInfo) info).getHttpMethod();
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    o1 = "httpMethod";
                    ((api.c4.SerializedJsonView) view).e(o1, o0);
                case 2:
                    o0 = ((api.G.ProxyRequestInfo) info).getRequestUrl();
                    if (o0 == null) { block = 4; continue; }
                case 3:
                    o1 = "requestUrl";
                    ((api.c4.SerializedJsonView) view).e(o1, o0);
                case 4:
                    o0 = "destinationAddress";
                    o1 = ((api.G.ProxyRequestInfo) info).getDestinationAddress();
                    ((api.G.h$i) self).H(view, o0, o1);
                    o0 = ((api.G.ProxyRequestInfo) info).getDomain();
                    if (o0 == null) { block = 6; continue; }
                case 5:
                    o1 = "domain";
                    ((api.c4.SerializedJsonView) view).e(o1, o0);
                case 6:
                    o0 = ((api.G.ProxyRequestInfo) info).getReferrerUrl();
                    if (o0 == null) { block = 8; continue; }
                case 7:
                    o1 = "referrerUrl";
                    ((api.c4.SerializedJsonView) view).e(o1, o0);
                case 8:
                    o0 = ((api.G.ProxyRequestInfo) info).getRedirectUrl();
                    if (o0 == null) { block = 10; continue; }
                case 9:
                    o1 = "redirectUrl";
                    ((api.c4.SerializedJsonView) view).e(o1, o0);
                case 10:
                    i0 = ((api.G.ProxyRequestInfo) info).getThirdPartyRequest();
                    o0 = api.java.lang.Boolean.valueOf(i0);
                    o1 = "thirdPartyRequest";
                    ((api.c4.SerializedJsonView) view).o(o1, o0);
                    o0 = ((api.G.ProxyRequestInfo) info).getModifiedMetaReasons();
                    if (o0 != null) { block = 12; continue; }
                case 11:
                    block = 13; continue;
                case 12:
                    o0 = api.f7.q.Z0(o0);
                    o1 = api.G.FilteringLogEvents$i$D.e;
                    o2 = "modifiedMetaReason";
                    ((api.c4.SerializedJsonView) view).h(o2, o0, o1);
                case 13:
                    o0 = ((api.G.ProxyRequestInfo) info).getModifiedContentReasons();
                    if (o0 != null) { block = 15; continue; }
                case 14:
                    block = 16; continue;
                case 15:
                    o0 = api.f7.q.Z0(o0);
                    o1 = api.G.FilteringLogEvents$i$E.e;
                    o2 = "modifiedContentReasons";
                    ((api.c4.SerializedJsonView) view).h(o2, o0, o1);
                case 16:
                    l0 = ((api.G.ProxyRequestInfo) info).getCreationTime();
                    o0 = api.java.lang.Long.valueOf(l0);
                    o1 = "creationTime";
                    ((api.c4.SerializedJsonView) view).f(o1, o0);
                    l0 = ((api.G.ProxyRequestInfo) info).getElapsedTime();
                    o0 = api.java.lang.Long.valueOf(l0);
                    o1 = "elapsedTime";
                    ((api.c4.SerializedJsonView) view).f(o1, o0);
                    l0 = ((api.G.ProxyRequestInfo) info).getSent();
                    o0 = api.java.lang.Long.valueOf(l0);
                    o1 = "sent";
                    ((api.c4.SerializedJsonView) view).f(o1, o0);
                    l0 = ((api.G.ProxyRequestInfo) info).getReceived();
                    o0 = api.java.lang.Long.valueOf(l0);
                    o1 = "received";
                    ((api.c4.SerializedJsonView) view).f(o1, o0);
                    o0 = ((api.G.ProxyRequestInfo) info).getResourceTypes();
                    if (o0 != null) { block = 18; continue; }
                case 17:
                    block = 19; continue;
                case 18:
                    o0 = api.f7.q.Z0(o0);
                    o1 = api.G.FilteringLogEvents$i$F.e;
                    o2 = "resourceTypes";
                    ((api.c4.SerializedJsonView) view).h(o2, o0, o1);
                case 19:
                    o0 = ((api.G.ProxyRequestInfo) info).getStatuses();
                    if (o0 != null) { block = 21; continue; }
                case 20:
                    block = 22; continue;
                case 21:
                    o0 = api.f7.q.Z0(o0);
                    o1 = api.G.FilteringLogEvents$i$G.e;
                    o2 = "requestStatuses";
                    ((api.c4.SerializedJsonView) view).h(o2, o0, o1);
                case 22:
                    o0 = "appliedRules";
                    o1 = ((api.G.ProxyRequestInfo) info).getAppliedRules();
                    ((api.G.h$i) self).D(view, o0, o1);
                    o0 = ((api.G.ProxyRequestInfo) info).getAppliedStealthModeOptions();
                    if (o0 != null) { block = 24; continue; }
                case 23:
                    block = 25; continue;
                case 24:
                    o0 = api.f7.q.Z0(o0);
                    o1 = api.G.FilteringLogEvents$i$H.e;
                    o2 = "appliedStealthModeOptions";
                    ((api.c4.SerializedJsonView) view).h(o2, o0, o1);
                case 25:
                    o0 = "remoteAddress";
                    o1 = ((api.G.ProxyRequestInfo) info).getRemoteAddress();
                    ((api.G.h$i) self).H(view, o0, o1);
                    o0 = ((api.G.ProxyRequestInfo) info).getLanguage();
                    if (o0 == null) { block = 27; continue; }
                case 26:
                    o1 = "language";
                    ((api.c4.SerializedJsonView) view).e(o1, o0);
                case 27:
                    info = ((api.G.ProxyRequestInfo) info).getTlsInfo();
                    if (info == null) { block = 29; continue; }
                case 28:
                    o0 = "tlsInfo";
                    ((api.c4.SerializedJsonView) view).c(o0, info);
                case 29:
                    return;
            }
        }
    }

    /** K(Lc4/a;)LG/h$a; */
    public static Object K(Object self, Object view) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        o0 = api.G.FilteringLogEvents$a.$allocate();
        o1 = ((api.G.h$i) self).w(view);
        o2 = "rules";
        view = ((api.G.h$i) self).A(view, o2);
        ((api.G.FilteringLogEvents$a) o0).$init(o1, view);
        return o0;
    }

    /** L(Lc4/a;)LG/h$e; */
    public static Object L(Object self, Object view) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.G.h$i) self).w(view);
                    o1 = "rules";
                    o1 = ((api.G.h$i) self).A(view, o1);
                    o2 = "blockingReason";
                    view = ((api.c4.DeserializedJsonView) view).p(o2);
                    if (view == null) { block = 2; continue; }
                case 1:
                    view = api.com.adguard.dnslibs.proxy.DnsBlockingReason.valueOf(view);
                    if (view != null) { block = 3; continue; }
                case 2:
                    view = api.com.adguard.dnslibs.proxy.DnsBlockingReason.NONE;
                case 3:
                    o2 = api.G.FilteringLogEvents$e.$allocate();
                    ((api.G.FilteringLogEvents$e) o2).$init(o0, o1, view);
                    return o2;
            }
        }
    }

    /** M(Lc4/a;)LG/h$g; */
    public static Object M(Object self, Object view) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null;
        int i1 = 0, i2 = 0, i3 = 0, i5 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.G.h$i) self).C(view);
                    o1 = "requestBlockedReason";
                    o2 = api.G.FilteringLogEvents$i.e;
                    o1 = ((api.c4.DeserializedJsonView) view).m(o1, o2);
                    i2 = 0;
                    o2 = null;
                    if (o1 == null) { block = 11; continue; }
                case 1:
                    o1 = api.f7.q.i0(o1);
                    if (o1 != null) { block = 3; continue; }
                case 2:
                    block = 11; continue;
                case 3:
                    i3 = ((api.java.util.List) o1).isEmpty();
                    if (i3 == 0) { block = 5; continue; }
                case 4:
                    block = 11; continue;
                case 5:
                    o3 = api.com.adguard.corelibs.proxy.RequestBlockedReason.class;
                    o4 = api.java.util.EnumSet.noneOf(o3);
                    o5 = "noneOf(...)";
                    api.kotlin.jvm.internal.Intrinsics.f(o4, o5);
                    o1 = ((api.java.util.List) o1).iterator();
                case 6:
                    i5 = ((api.java.util.Iterator) o1).hasNext();
                    if (i5 == 0) { block = 8; continue; }
                case 7:
                    o5 = ((api.java.util.Iterator) o1).next();
                    o5 = bridge.Runtime.cast(o5, api.java.lang.String.class);
                    o5 = api.java.lang.Enum.valueOf(o3, o5);
                    ((api.java.util.AbstractCollection) o4).add(o5);
                    block = 6; continue;
                case 8:
                    i1 = ((api.java.util.AbstractCollection) o4).isEmpty();
                    if (i1 == 0) { block = 10; continue; }
                case 9:
                    block = 11; continue;
                case 10:
                    o2 = o4;
                case 11:
                    o1 = "requestBlockedByBrowsingSecurityModule";
                    view = ((api.c4.DeserializedJsonView) view).g(o1);
                    if (view == null) { block = 13; continue; }
                case 12:
                    iA1 = ((api.java.lang.Boolean) view).booleanValue();
                    block = 14; continue;
                case 13:
                    iA1 = 0;
                    view = null;
                case 14:
                    o1 = api.G.FilteringLogEvents$g.$allocate();
                    ((api.G.FilteringLogEvents$g) o1).$init(o0, o2, iA1);
                    return o1;
            }
        }
    }

    /** N(Lc4/a;)LG/h$l; */
    public static Object N(Object self, Object view) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null;
        int i1 = 0, i2 = 0, i4 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.G.h$i) self).C(view);
                    o1 = "requestFailedReason";
                    o2 = api.G.FilteringLogEvents$i.e;
                    view = ((api.c4.DeserializedJsonView) view).m(o1, o2);
                    i1 = 0;
                    o1 = null;
                    if (view == null) { block = 11; continue; }
                case 1:
                    view = api.f7.q.i0(view);
                    if (view != null) { block = 3; continue; }
                case 2:
                    block = 11; continue;
                case 3:
                    i2 = ((api.java.util.List) view).isEmpty();
                    if (i2 == 0) { block = 5; continue; }
                case 4:
                    block = 11; continue;
                case 5:
                    o2 = api.com.adguard.corelibs.proxy.RequestFailedReason.class;
                    o3 = api.java.util.EnumSet.noneOf(o2);
                    o4 = "noneOf(...)";
                    api.kotlin.jvm.internal.Intrinsics.f(o3, o4);
                    view = ((api.java.util.List) view).iterator();
                case 6:
                    i4 = ((api.java.util.Iterator) view).hasNext();
                    if (i4 == 0) { block = 8; continue; }
                case 7:
                    o4 = ((api.java.util.Iterator) view).next();
                    o4 = bridge.Runtime.cast(o4, api.java.lang.String.class);
                    o4 = api.java.lang.Enum.valueOf(o2, o4);
                    ((api.java.util.AbstractCollection) o3).add(o4);
                    block = 6; continue;
                case 8:
                    iA1 = ((api.java.util.AbstractCollection) o3).isEmpty();
                    if (iA1 == 0) { block = 10; continue; }
                case 9:
                    block = 11; continue;
                case 10:
                    o1 = o3;
                case 11:
                    view = api.G.FilteringLogEvents$l.$allocate();
                    ((api.G.FilteringLogEvents$l) view).$init(o0, o1);
                    return view;
            }
        }
    }

    /** O(Lc4/a;)LG/h$k; */
    public static Object O(Object self, Object view) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "requestStatus";
                    o0 = ((api.c4.DeserializedJsonView) view).p(o0);
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    o0 = api.com.adguard.corelibs.proxy.RequestStatus.valueOf(o0);
                    if (o0 != null) { block = 3; continue; }
                case 2:
                    o0 = api.com.adguard.corelibs.proxy.RequestStatus.NONE;
                case 3:
                    o1 = api.G.FilteringLogEvents$i$a.a;
                    i0 = ((api.java.lang.Enum) o0).ordinal();
                    i0 = ((int[]) o1)[i0];
                    switch (i0) {
                        case 1: block = 7; continue;
                        case 2: block = 6; continue;
                        case 3: block = 5; continue;
                        case 4: block = 5; continue;
                        case 5: block = 5; continue;
                        case 6: block = 5; continue;
                    }
                case 4:
                    view = api.e7.NoWhenBranchMatchedException.$allocate();
                    ((api.e7.NoWhenBranchMatchedException) view).$init();
                    throw (Throwable) view;
                case 5:
                    o0 = api.G.FilteringLogEvents$p.$allocate();
                    view = ((api.G.h$i) self).w(view);
                    ((api.G.FilteringLogEvents$p) o0).$init(view);
                    block = 8; continue;
                case 6:
                    o0 = ((api.G.h$i) self).K(view);
                    block = 8; continue;
                case 7:
                    o0 = ((api.G.h$i) self).L(view);
                case 8:
                    return o0;
            }
        }
    }

    /** P(Lc4/a;)LG/h$o; */
    public static Object P(Object self, Object view) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "mainRequestStatus";
                    o0 = ((api.c4.DeserializedJsonView) view).p(o0);
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    o0 = api.com.adguard.corelibs.proxy.RequestStatus.valueOf(o0);
                    if (o0 != null) { block = 3; continue; }
                case 2:
                    o0 = api.com.adguard.corelibs.proxy.RequestStatus.NONE;
                case 3:
                    o1 = api.G.FilteringLogEvents$i$a.a;
                    i0 = ((api.java.lang.Enum) o0).ordinal();
                    i0 = ((int[]) o1)[i0];
                    switch (i0) {
                        case 1: block = 10; continue;
                        case 2: block = 9; continue;
                        case 3: block = 8; continue;
                        case 4: block = 7; continue;
                        case 5: block = 6; continue;
                        case 6: block = 5; continue;
                    }
                case 4:
                    view = api.e7.NoWhenBranchMatchedException.$allocate();
                    ((api.e7.NoWhenBranchMatchedException) view).$init();
                    throw (Throwable) view;
                case 5:
                    o0 = api.G.FilteringLogEvents$q.$allocate();
                    view = ((api.G.h$i) self).C(view);
                    ((api.G.FilteringLogEvents$q) o0).$init(view);
                    block = 11; continue;
                case 6:
                    o0 = ((api.G.h$i) self).N(view);
                    block = 11; continue;
                case 7:
                    o0 = api.G.FilteringLogEvents$j.$allocate();
                    view = ((api.G.h$i) self).C(view);
                    ((api.G.FilteringLogEvents$j) o0).$init(view);
                    block = 11; continue;
                case 8:
                    o0 = api.G.FilteringLogEvents$m.$allocate();
                    view = ((api.G.h$i) self).C(view);
                    ((api.G.FilteringLogEvents$m) o0).$init(view);
                    block = 11; continue;
                case 9:
                    o0 = api.G.FilteringLogEvents$b.$allocate();
                    view = ((api.G.h$i) self).C(view);
                    ((api.G.FilteringLogEvents$b) o0).$init(view);
                    block = 11; continue;
                case 10:
                    o0 = ((api.G.h$i) self).M(view);
                case 11:
                    return o0;
            }
        }
    }

    /** a(Lc4/a;)Ljava/lang/Object; */
    public static Object a(Object self, Object arg1) throws Throwable {
        arg1 = ((api.G.h$i) self).u(arg1);
        return arg1;
    }

    /** t(Lc4/a;)Lcom/adguard/filter/NativeFilterRule; */
    public static Object t(Object self, Object ruleView) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "ruleText";
                    o0 = ((api.c4.DeserializedJsonView) ruleView).p(o0);
                    i1 = 0;
                    o1 = null;
                    if (o0 == null) { block = 80; continue; }
                case 1:
                    i2 = api.N8.o.y(o0);
                    i2 = i2 ^ 1;
                    if (i2 == 0) { block = 3; continue; }
                case 2:
                    block = 4; continue;
                case 3:
                    o0 = o1;
                case 4:
                    if (o0 == null) { block = 80; continue; }
                case 5:
                    o1 = api.com.adguard.filter.NativeFilterRule.$allocate();
                    ((api.com.adguard.filter.NativeFilterRule) o1).$init();
                    ((api.com.adguard.filter.NativeFilterRule) o1).ruleText = o0;
                    o0 = "filterListId";
                    o0 = ((api.c4.DeserializedJsonView) ruleView).b(o0);
                    i2 = 0;
                    o2 = null;
                    if (o0 == null) { block = 7; continue; }
                case 6:
                    i0 = ((api.java.lang.Integer) o0).intValue();
                    block = 8; continue;
                case 7:
                    i0 = i2;
                case 8:
                    ((api.com.adguard.filter.NativeFilterRule) o1).filterListId = i0;
                    o0 = "isWhitelist";
                    o0 = ((api.c4.DeserializedJsonView) ruleView).g(o0);
                    if (o0 == null) { block = 10; continue; }
                case 9:
                    i0 = ((api.java.lang.Boolean) o0).booleanValue();
                    block = 11; continue;
                case 10:
                    i0 = i2;
                case 11:
                    ((api.com.adguard.filter.NativeFilterRule) o1).isWhitelist = i0;
                    o0 = api.G.h.e;
                    o0 = ((api.G.h$i) o0).B(ruleView);
                    ((api.com.adguard.filter.NativeFilterRule) o1).type = o0;
                    o0 = "isPopup";
                    o0 = ((api.c4.DeserializedJsonView) ruleView).g(o0);
                    if (o0 == null) { block = 13; continue; }
                case 12:
                    i0 = ((api.java.lang.Boolean) o0).booleanValue();
                    block = 14; continue;
                case 13:
                    i0 = i2;
                case 14:
                    ((api.com.adguard.filter.NativeFilterRule) o1).isPopup = i0;
                    o0 = "isReplace";
                    o0 = ((api.c4.DeserializedJsonView) ruleView).g(o0);
                    if (o0 == null) { block = 16; continue; }
                case 15:
                    i0 = ((api.java.lang.Boolean) o0).booleanValue();
                    block = 17; continue;
                case 16:
                    i0 = i2;
                case 17:
                    ((api.com.adguard.filter.NativeFilterRule) o1).isReplace = i0;
                    o0 = "isUrlTransform";
                    o0 = ((api.c4.DeserializedJsonView) ruleView).g(o0);
                    if (o0 == null) { block = 19; continue; }
                case 18:
                    i0 = ((api.java.lang.Boolean) o0).booleanValue();
                    block = 20; continue;
                case 19:
                    i0 = i2;
                case 20:
                    ((api.com.adguard.filter.NativeFilterRule) o1).isUrlTransform = i0;
                    o0 = "isElemhide";
                    o0 = ((api.c4.DeserializedJsonView) ruleView).g(o0);
                    if (o0 == null) { block = 22; continue; }
                case 21:
                    i0 = ((api.java.lang.Boolean) o0).booleanValue();
                    block = 23; continue;
                case 22:
                    i0 = i2;
                case 23:
                    ((api.com.adguard.filter.NativeFilterRule) o1).isElemhide = i0;
                    o0 = "isContent";
                    o0 = ((api.c4.DeserializedJsonView) ruleView).g(o0);
                    if (o0 == null) { block = 25; continue; }
                case 24:
                    i0 = ((api.java.lang.Boolean) o0).booleanValue();
                    block = 26; continue;
                case 25:
                    i0 = i2;
                case 26:
                    ((api.com.adguard.filter.NativeFilterRule) o1).isContent = i0;
                    o0 = "isGenericHide";
                    o0 = ((api.c4.DeserializedJsonView) ruleView).g(o0);
                    if (o0 == null) { block = 28; continue; }
                case 27:
                    i0 = ((api.java.lang.Boolean) o0).booleanValue();
                    block = 29; continue;
                case 28:
                    i0 = i2;
                case 29:
                    ((api.com.adguard.filter.NativeFilterRule) o1).isGenericHide = i0;
                    o0 = "isGenericBlock";
                    o0 = ((api.c4.DeserializedJsonView) ruleView).g(o0);
                    if (o0 == null) { block = 31; continue; }
                case 30:
                    i0 = ((api.java.lang.Boolean) o0).booleanValue();
                    block = 32; continue;
                case 31:
                    i0 = i2;
                case 32:
                    ((api.com.adguard.filter.NativeFilterRule) o1).isGenericBlock = i0;
                    o0 = "isUrlBlock";
                    o0 = ((api.c4.DeserializedJsonView) ruleView).g(o0);
                    if (o0 == null) { block = 34; continue; }
                case 33:
                    i0 = ((api.java.lang.Boolean) o0).booleanValue();
                    block = 35; continue;
                case 34:
                    i0 = i2;
                case 35:
                    ((api.com.adguard.filter.NativeFilterRule) o1).isUrlBlock = i0;
                    o0 = "isJsInject";
                    o0 = ((api.c4.DeserializedJsonView) ruleView).g(o0);
                    if (o0 == null) { block = 37; continue; }
                case 36:
                    i0 = ((api.java.lang.Boolean) o0).booleanValue();
                    block = 38; continue;
                case 37:
                    i0 = i2;
                case 38:
                    ((api.com.adguard.filter.NativeFilterRule) o1).isJsInject = i0;
                    o0 = "isConnectionRule";
                    o0 = ((api.c4.DeserializedJsonView) ruleView).g(o0);
                    if (o0 == null) { block = 40; continue; }
                case 39:
                    i0 = ((api.java.lang.Boolean) o0).booleanValue();
                    block = 41; continue;
                case 40:
                    i0 = i2;
                case 41:
                    ((api.com.adguard.filter.NativeFilterRule) o1).isConnectionRule = i0;
                    o0 = "isStealth";
                    o0 = ((api.c4.DeserializedJsonView) ruleView).g(o0);
                    if (o0 == null) { block = 43; continue; }
                case 42:
                    i0 = ((api.java.lang.Boolean) o0).booleanValue();
                    block = 44; continue;
                case 43:
                    i0 = i2;
                case 44:
                    ((api.com.adguard.filter.NativeFilterRule) o1).isStealth = i0;
                    o0 = "isCookie";
                    o0 = ((api.c4.DeserializedJsonView) ruleView).g(o0);
                    if (o0 == null) { block = 46; continue; }
                case 45:
                    i0 = ((api.java.lang.Boolean) o0).booleanValue();
                    block = 47; continue;
                case 46:
                    i0 = i2;
                case 47:
                    ((api.com.adguard.filter.NativeFilterRule) o1).isCookie = i0;
                    o0 = "isRedirect";
                    o0 = ((api.c4.DeserializedJsonView) ruleView).g(o0);
                    if (o0 == null) { block = 49; continue; }
                case 48:
                    i0 = ((api.java.lang.Boolean) o0).booleanValue();
                    block = 50; continue;
                case 49:
                    i0 = i2;
                case 50:
                    ((api.com.adguard.filter.NativeFilterRule) o1).isRedirect = i0;
                    o0 = "isRemoveParam";
                    o0 = ((api.c4.DeserializedJsonView) ruleView).g(o0);
                    if (o0 == null) { block = 52; continue; }
                case 51:
                    i0 = ((api.java.lang.Boolean) o0).booleanValue();
                    block = 53; continue;
                case 52:
                    i0 = i2;
                case 53:
                    ((api.com.adguard.filter.NativeFilterRule) o1).isRemoveParam = i0;
                    o0 = "isSpecificHide";
                    o0 = ((api.c4.DeserializedJsonView) ruleView).g(o0);
                    if (o0 == null) { block = 55; continue; }
                case 54:
                    i0 = ((api.java.lang.Boolean) o0).booleanValue();
                    block = 56; continue;
                case 55:
                    i0 = i2;
                case 56:
                    ((api.com.adguard.filter.NativeFilterRule) o1).isSpecificHide = i0;
                    o0 = "isRemoveHeader";
                    o0 = ((api.c4.DeserializedJsonView) ruleView).g(o0);
                    if (o0 == null) { block = 58; continue; }
                case 57:
                    i0 = ((api.java.lang.Boolean) o0).booleanValue();
                    block = 59; continue;
                case 58:
                    i0 = i2;
                case 59:
                    ((api.com.adguard.filter.NativeFilterRule) o1).isRemoveHeader = i0;
                    o0 = "isHls";
                    o0 = ((api.c4.DeserializedJsonView) ruleView).g(o0);
                    if (o0 == null) { block = 61; continue; }
                case 60:
                    i0 = ((api.java.lang.Boolean) o0).booleanValue();
                    block = 62; continue;
                case 61:
                    i0 = i2;
                case 62:
                    ((api.com.adguard.filter.NativeFilterRule) o1).isHls = i0;
                    o0 = "isJsonprune";
                    o0 = ((api.c4.DeserializedJsonView) ruleView).g(o0);
                    if (o0 == null) { block = 64; continue; }
                case 63:
                    i0 = ((api.java.lang.Boolean) o0).booleanValue();
                    block = 65; continue;
                case 64:
                    i0 = i2;
                case 65:
                    ((api.com.adguard.filter.NativeFilterRule) o1).isJsonprune = i0;
                    o0 = "isPermissions";
                    o0 = ((api.c4.DeserializedJsonView) ruleView).g(o0);
                    if (o0 == null) { block = 67; continue; }
                case 66:
                    i0 = ((api.java.lang.Boolean) o0).booleanValue();
                    block = 68; continue;
                case 67:
                    i0 = i2;
                case 68:
                    ((api.com.adguard.filter.NativeFilterRule) o1).isPermissions = i0;
                    o0 = "isCsp";
                    o0 = ((api.c4.DeserializedJsonView) ruleView).g(o0);
                    if (o0 == null) { block = 70; continue; }
                case 69:
                    i0 = ((api.java.lang.Boolean) o0).booleanValue();
                    block = 71; continue;
                case 70:
                    i0 = i2;
                case 71:
                    ((api.com.adguard.filter.NativeFilterRule) o1).isCsp = i0;
                    o0 = "isReferrerPolicy";
                    o0 = ((api.c4.DeserializedJsonView) ruleView).g(o0);
                    if (o0 == null) { block = 73; continue; }
                case 72:
                    i0 = ((api.java.lang.Boolean) o0).booleanValue();
                    block = 74; continue;
                case 73:
                    i0 = i2;
                case 74:
                    ((api.com.adguard.filter.NativeFilterRule) o1).isReferrerPolicy = i0;
                    o0 = "isExtension";
                    o0 = ((api.c4.DeserializedJsonView) ruleView).g(o0);
                    if (o0 == null) { block = 76; continue; }
                case 75:
                    i0 = ((api.java.lang.Boolean) o0).booleanValue();
                    block = 77; continue;
                case 76:
                    i0 = i2;
                case 77:
                    ((api.com.adguard.filter.NativeFilterRule) o1).isExtension = i0;
                    o0 = "isXmlprune";
                    ruleView = ((api.c4.DeserializedJsonView) ruleView).g(o0);
                    if (ruleView == null) { block = 79; continue; }
                case 78:
                    i2 = ((api.java.lang.Boolean) ruleView).booleanValue();
                case 79:
                    ((api.com.adguard.filter.NativeFilterRule) o1).isXmlprune = i2;
                case 80:
                    return o1;
            }
        }
    }

    /** u(Lc4/a;)LG/h; */
    public static Object u(Object self, Object view) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null, o10 = null, o11 = null, o12 = null, o13 = null, o14 = null, o15 = null, o16 = null;
        int i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0, i8 = 0, i9 = 0, i10 = 0, i11 = 0, i12 = 0, i13 = 0, i14 = 0, i15 = 0, i16 = 0;
        long l3 = 0L, l5 = 0L, l6 = 0L, l8 = 0L, l10 = 0L, l11 = 0L, l12 = 0L, l13 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = view;
                    o1 = "view";
                    api.kotlin.jvm.internal.Intrinsics.g(o0, o1);
                    o1 = ((api.c4.DeserializedJsonView) view).i();
                    if (o1 == null) { block = 60; continue; }
                case 1:
                    o1 = api.f7.q.n0(o1);
                    o1 = bridge.Runtime.cast(o1, api.java.lang.String.class);
                    if (o1 == null) { block = 60; continue; }
                case 2:
                    i2 = ((api.java.lang.String) o1).$hashCode();
                    i3 = 3;
                    i4 = 1;
                    i5 = 0;
                    o5 = null;
                    switch (i2) {
                        case -2041584977: block = 55; continue;
                        case -1970372370: block = 52; continue;
                        case -1820951475: block = 49; continue;
                        case -1662131703: block = 46; continue;
                        case -1028885240: block = 43; continue;
                        case -435663025: block = 40; continue;
                        case -315621747: block = 37; continue;
                        case -39673374: block = 34; continue;
                        case 2297256: block = 31; continue;
                        case 182238690: block = 28; continue;
                        case 442653777: block = 25; continue;
                        case 608230450: block = 22; continue;
                        case 957934486: block = 19; continue;
                        case 1117827581: block = 16; continue;
                        case 1453370307: block = 13; continue;
                        case 1613558668: block = 10; continue;
                        case 1892062502: block = 7; continue;
                        case 1993227550: block = 4; continue;
                    }
                case 3:
                    block = 59; continue;
                case 4:
                    o2 = "failedProxyRequest";
                    i2 = ((api.java.lang.String) o1).$equals(o2);
                    if (i2 == 0) { block = 59; continue; }
                case 5:
                    o2 = api.G.FilteringLogEvents$i$c.e;
                    o0 = ((api.c4.DeserializedJsonView) o0).k(o1, o2);
                    o0 = bridge.Runtime.cast(o0, api.G.FilteringLogEvents$l.class);
                    if (o0 != null) { block = 58; continue; }
                case 6:
                    o0 = api.G.FilteringLogEvents$l.$allocate();
                    ((api.G.FilteringLogEvents$l) o0).$init(o5, o5, i3, o5);
                    block = 58; continue;
                case 7:
                    o2 = "dnsRequest";
                    i2 = ((api.java.lang.String) o1).$equals(o2);
                    if (i2 == 0) { block = 59; continue; }
                case 8:
                    o2 = api.G.FilteringLogEvents$i$j.e;
                    o0 = ((api.c4.DeserializedJsonView) o0).k(o1, o2);
                    o0 = bridge.Runtime.cast(o0, api.G.FilteringLogEvents$k.class);
                    if (o0 != null) { block = 58; continue; }
                case 9:
                    o0 = api.G.FilteringLogEvents$p.$allocate();
                    ((api.G.FilteringLogEvents$p) o0).$init(o5, i4, o5);
                    block = 58; continue;
                case 10:
                    o2 = "blockedByFirewallRequest";
                    i2 = ((api.java.lang.String) o1).$equals(o2);
                    if (i2 == 0) { block = 59; continue; }
                case 11:
                    o2 = api.G.FilteringLogEvents$i$k.e;
                    o0 = ((api.c4.DeserializedJsonView) o0).k(o1, o2);
                    o0 = bridge.Runtime.cast(o0, api.G.FilteringLogEvents$c.class);
                    if (o0 != null) { block = 58; continue; }
                case 12:
                    o0 = api.G.FilteringLogEvents$c.$allocate();
                    i11 = 127;
                    i12 = 0;
                    o12 = null;
                    i2 = 0;
                    o2 = null;
                    i3 = 0;
                    o3 = null;
                    i4 = 0;
                    o4 = null;
                    i5 = 0;
                    o5 = null;
                    l6 = 0L;
                    l8 = 0L;
                    i10 = 0;
                    o10 = null;
                    o1 = o0;
                    ((api.G.FilteringLogEvents$c) o1).$init(o2, o3, o4, o5, l6, l8, o10, i11, o12);
                    block = 58; continue;
                case 13:
                    o2 = "contentModifiedProxyRequest";
                    i2 = ((api.java.lang.String) o1).$equals(o2);
                    if (i2 == 0) { block = 59; continue; }
                case 14:
                    o2 = api.G.FilteringLogEvents$i$s.e;
                    o0 = ((api.c4.DeserializedJsonView) o0).k(o1, o2);
                    o0 = bridge.Runtime.cast(o0, api.G.FilteringLogEvents$j.class);
                    if (o0 != null) { block = 58; continue; }
                case 15:
                    o0 = api.G.FilteringLogEvents$j.$allocate();
                    ((api.G.FilteringLogEvents$j) o0).$init(o5, i4, o5);
                    block = 58; continue;
                case 16:
                    o2 = "regularProxyRequest";
                    i2 = ((api.java.lang.String) o1).$equals(o2);
                    if (i2 == 0) { block = 59; continue; }
                case 17:
                    o2 = api.G.FilteringLogEvents$i$b.e;
                    o0 = ((api.c4.DeserializedJsonView) o0).k(o1, o2);
                    o0 = bridge.Runtime.cast(o0, api.G.FilteringLogEvents$q.class);
                    if (o0 != null) { block = 58; continue; }
                case 18:
                    o0 = api.G.FilteringLogEvents$q.$allocate();
                    ((api.G.FilteringLogEvents$q) o0).$init(o5, i4, o5);
                    block = 58; continue;
                case 19:
                    o2 = "blockedGQuicRequest";
                    i2 = ((api.java.lang.String) o1).$equals(o2);
                    if (i2 == 0) { block = 59; continue; }
                case 20:
                    o2 = api.G.FilteringLogEvents$i$m.e;
                    o0 = ((api.c4.DeserializedJsonView) o0).k(o1, o2);
                    o0 = bridge.Runtime.cast(o0, api.G.FilteringLogEvents$f.class);
                    if (o0 != null) { block = 58; continue; }
                case 21:
                    o0 = api.G.FilteringLogEvents$f.$allocate();
                    i10 = 63;
                    i11 = 0;
                    o11 = null;
                    i2 = 0;
                    o2 = null;
                    i3 = 0;
                    o3 = null;
                    i4 = 0;
                    o4 = null;
                    i5 = 0;
                    o5 = null;
                    l6 = 0L;
                    l8 = 0L;
                    o1 = o0;
                    ((api.G.FilteringLogEvents$f) o1).$init(o2, o3, o4, o5, l6, l8, i10, o11);
                    block = 58; continue;
                case 22:
                    o2 = "blockedDnsRequest";
                    i2 = ((api.java.lang.String) o1).$equals(o2);
                    if (i2 == 0) { block = 59; continue; }
                case 23:
                    o2 = api.G.FilteringLogEvents$i$g.e;
                    o0 = ((api.c4.DeserializedJsonView) o0).k(o1, o2);
                    o0 = bridge.Runtime.cast(o0, api.G.FilteringLogEvents$e.class);
                    if (o0 != null) { block = 58; continue; }
                case 24:
                    o0 = api.G.FilteringLogEvents$e.$allocate();
                    i5 = 7;
                    i6 = 0;
                    o6 = null;
                    i2 = 0;
                    o2 = null;
                    i3 = 0;
                    o3 = null;
                    i4 = 0;
                    o4 = null;
                    o1 = o0;
                    ((api.G.FilteringLogEvents$e) o1).$init(o2, o3, o4, i5, o6);
                    block = 58; continue;
                case 25:
                    o2 = "removedHtmlElement";
                    i2 = ((api.java.lang.String) o1).$equals(o2);
                    if (i2 == 0) { block = 59; continue; }
                case 26:
                    o2 = api.G.FilteringLogEvents$i$e.e;
                    o0 = ((api.c4.DeserializedJsonView) o0).k(o1, o2);
                    o0 = bridge.Runtime.cast(o0, api.G.FilteringLogEvents$r.class);
                    if (o0 != null) { block = 58; continue; }
                case 27:
                    o0 = api.G.FilteringLogEvents$r.$allocate();
                    i13 = 1023;
                    i14 = 0;
                    o14 = null;
                    i2 = 0;
                    o2 = null;
                    i3 = 0;
                    o3 = null;
                    i4 = 0;
                    o4 = null;
                    i5 = 0;
                    o5 = null;
                    i6 = 0;
                    o6 = null;
                    i7 = 0;
                    o7 = null;
                    i8 = 0;
                    o8 = null;
                    i9 = 0;
                    o9 = null;
                    l10 = 0L;
                    i12 = 0;
                    o12 = null;
                    o1 = o0;
                    ((api.G.FilteringLogEvents$r) o1).$init(o2, o3, o4, o5, o6, o7, o8, o9, l10, o12, i13, o14);
                    block = 58; continue;
                case 28:
                    o2 = "regularDnsRequest";
                    i2 = ((api.java.lang.String) o1).$equals(o2);
                    if (i2 == 0) { block = 59; continue; }
                case 29:
                    o2 = api.G.FilteringLogEvents$i$i.e;
                    o0 = ((api.c4.DeserializedJsonView) o0).k(o1, o2);
                    o0 = bridge.Runtime.cast(o0, api.G.FilteringLogEvents$p.class);
                    if (o0 != null) { block = 58; continue; }
                case 30:
                    o0 = api.G.FilteringLogEvents$p.$allocate();
                    ((api.G.FilteringLogEvents$p) o0).$init(o5, i4, o5);
                    block = 58; continue;
                case 31:
                    o2 = "blockedByNetworkRuleRequest";
                    i2 = ((api.java.lang.String) o1).$equals(o2);
                    if (i2 == 0) { block = 59; continue; }
                case 32:
                    o2 = api.G.FilteringLogEvents$i$l.e;
                    o0 = ((api.c4.DeserializedJsonView) o0).k(o1, o2);
                    o0 = bridge.Runtime.cast(o0, api.G.FilteringLogEvents$d.class);
                    if (o0 != null) { block = 58; continue; }
                case 33:
                    o0 = api.G.FilteringLogEvents$d.$allocate();
                    i12 = 255;
                    i13 = 0;
                    o13 = null;
                    i2 = 0;
                    o2 = null;
                    i3 = 0;
                    o3 = null;
                    i4 = 0;
                    o4 = null;
                    i5 = 0;
                    o5 = null;
                    l6 = 0L;
                    l8 = 0L;
                    i10 = 0;
                    o10 = null;
                    i11 = 0;
                    o11 = null;
                    o1 = o0;
                    ((api.G.FilteringLogEvents$d) o1).$init(o2, o3, o4, o5, l6, l8, o10, o11, i12, o13);
                    block = 58; continue;
                case 34:
                    o2 = "whitelistedByNetworkRuleRequest";
                    i2 = ((api.java.lang.String) o1).$equals(o2);
                    if (i2 == 0) { block = 59; continue; }
                case 35:
                    o2 = api.G.FilteringLogEvents$i$o.e;
                    o0 = ((api.c4.DeserializedJsonView) o0).k(o1, o2);
                    o0 = bridge.Runtime.cast(o0, api.G.FilteringLogEvents$s.class);
                    if (o0 != null) { block = 58; continue; }
                case 36:
                    o0 = api.G.FilteringLogEvents$s.$allocate();
                    i15 = 511;
                    i16 = 0;
                    o16 = null;
                    i2 = 0;
                    o2 = null;
                    i3 = 0;
                    o3 = null;
                    i4 = 0;
                    o4 = null;
                    i5 = 0;
                    o5 = null;
                    l6 = 0L;
                    l8 = 0L;
                    i10 = 0;
                    o10 = null;
                    l11 = 0L;
                    l13 = 0L;
                    o1 = o0;
                    ((api.G.FilteringLogEvents$s) o1).$init(o2, o3, o4, o5, l6, l8, o10, l11, l13, i15, o16);
                    block = 58; continue;
                case 37:
                    o2 = "modifiedCookie";
                    i2 = ((api.java.lang.String) o1).$equals(o2);
                    if (i2 == 0) { block = 59; continue; }
                case 38:
                    o2 = api.G.FilteringLogEvents$i$f.e;
                    o0 = ((api.c4.DeserializedJsonView) o0).k(o1, o2);
                    o0 = bridge.Runtime.cast(o0, api.G.FilteringLogEvents$n.class);
                    if (o0 != null) { block = 58; continue; }
                case 39:
                    o0 = api.G.FilteringLogEvents$n.$allocate();
                    i14 = 2047;
                    i15 = 0;
                    o15 = null;
                    i2 = 0;
                    o2 = null;
                    i3 = 0;
                    o3 = null;
                    i4 = 0;
                    o4 = null;
                    i5 = 0;
                    o5 = null;
                    i6 = 0;
                    o6 = null;
                    i7 = 0;
                    o7 = null;
                    i8 = 0;
                    o8 = null;
                    i9 = 0;
                    o9 = null;
                    i10 = 0;
                    o10 = null;
                    i11 = 0;
                    o11 = null;
                    l12 = 0L;
                    o1 = o0;
                    ((api.G.FilteringLogEvents$n) o1).$init(o2, o3, o4, o5, o6, o7, o8, o9, o10, o11, l12, i14, o15);
                    block = 58; continue;
                case 40:
                    o2 = "metaModifiedProxyRequest";
                    i2 = ((api.java.lang.String) o1).$equals(o2);
                    if (i2 == 0) { block = 59; continue; }
                case 41:
                    o2 = api.G.FilteringLogEvents$i$r.e;
                    o0 = ((api.c4.DeserializedJsonView) o0).k(o1, o2);
                    o0 = bridge.Runtime.cast(o0, api.G.FilteringLogEvents$m.class);
                    if (o0 != null) { block = 58; continue; }
                case 42:
                    o0 = api.G.FilteringLogEvents$m.$allocate();
                    ((api.G.FilteringLogEvents$m) o0).$init(o5, i4, o5);
                    block = 58; continue;
                case 43:
                    o2 = "bypassedRequest";
                    i2 = ((api.java.lang.String) o1).$equals(o2);
                    if (i2 == 0) { block = 59; continue; }
                case 44:
                    o2 = api.G.FilteringLogEvents$i$n.e;
                    o0 = ((api.c4.DeserializedJsonView) o0).k(o1, o2);
                    o0 = bridge.Runtime.cast(o0, api.G.FilteringLogEvents$h.class);
                    if (o0 != null) { block = 58; continue; }
                case 45:
                    o0 = api.G.FilteringLogEvents$h.$allocate();
                    i14 = 255;
                    i15 = 0;
                    o15 = null;
                    i2 = 0;
                    o2 = null;
                    l3 = 0L;
                    l5 = 0L;
                    i7 = 0;
                    o7 = null;
                    i8 = 0;
                    o8 = null;
                    i9 = 0;
                    o9 = null;
                    l10 = 0L;
                    l12 = 0L;
                    o1 = o0;
                    ((api.G.FilteringLogEvents$h) o1).$init(o2, l3, l5, o7, o8, o9, l10, l12, i14, o15);
                    block = 58; continue;
                case 46:
                    o2 = "allowedProxyRequest";
                    i2 = ((api.java.lang.String) o1).$equals(o2);
                    if (i2 == 0) { block = 59; continue; }
                case 47:
                    o2 = api.G.FilteringLogEvents$i$q.e;
                    o0 = ((api.c4.DeserializedJsonView) o0).k(o1, o2);
                    o0 = bridge.Runtime.cast(o0, api.G.FilteringLogEvents$b.class);
                    if (o0 != null) { block = 58; continue; }
                case 48:
                    o0 = api.G.FilteringLogEvents$b.$allocate();
                    ((api.G.FilteringLogEvents$b) o0).$init(o5, i4, o5);
                    block = 58; continue;
                case 49:
                    o2 = "blockedProxyRequest";
                    i2 = ((api.java.lang.String) o1).$equals(o2);
                    if (i2 == 0) { block = 59; continue; }
                case 50:
                    o2 = api.G.FilteringLogEvents$i$p.e;
                    o0 = ((api.c4.DeserializedJsonView) o0).k(o1, o2);
                    o0 = bridge.Runtime.cast(o0, api.G.FilteringLogEvents$g.class);
                    if (o0 != null) { block = 58; continue; }
                case 51:
                    o0 = api.G.FilteringLogEvents$g.$allocate();
                    i5 = 7;
                    i6 = 0;
                    o6 = null;
                    i2 = 0;
                    o2 = null;
                    i3 = 0;
                    o3 = null;
                    i4 = 0;
                    o4 = null;
                    o1 = o0;
                    ((api.G.FilteringLogEvents$g) o1).$init(o2, o3, i4, i5, o6);
                    block = 58; continue;
                case 52:
                    o2 = "allowedDnsRequest";
                    i2 = ((api.java.lang.String) o1).$equals(o2);
                    if (i2 == 0) { block = 59; continue; }
                case 53:
                    o2 = api.G.FilteringLogEvents$i$h.e;
                    o0 = ((api.c4.DeserializedJsonView) o0).k(o1, o2);
                    o0 = bridge.Runtime.cast(o0, api.G.FilteringLogEvents$a.class);
                    if (o0 != null) { block = 58; continue; }
                case 54:
                    o0 = api.G.FilteringLogEvents$a.$allocate();
                    ((api.G.FilteringLogEvents$a) o0).$init(o5, o5, i3, o5);
                    block = 58; continue;
                case 55:
                    o2 = "processedProxyRequest";
                    i2 = ((api.java.lang.String) o1).$equals(o2);
                    if (i2 == 0) { block = 59; continue; }
                case 56:
                    o2 = api.G.FilteringLogEvents$i$d.e;
                    o0 = ((api.c4.DeserializedJsonView) o0).k(o1, o2);
                    o0 = bridge.Runtime.cast(o0, api.G.FilteringLogEvents$o.class);
                    if (o0 != null) { block = 58; continue; }
                case 57:
                    o0 = api.G.FilteringLogEvents$q.$allocate();
                    ((api.G.FilteringLogEvents$q) o0).$init(o5, i4, o5);
                case 58:
                    return o0;
                case 59:
                    o0 = api.java.lang.IllegalArgumentException.$allocate();
                    o2 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o2).$init();
                    o3 = "Unknown filtering log event: ";
                    ((api.java.lang.StringBuilder) o2).append(o3);
                    ((api.java.lang.StringBuilder) o2).append(o1);
                    o1 = ((api.java.lang.StringBuilder) o2).$toString();
                    ((api.java.lang.IllegalArgumentException) o0).$init(o1);
                    throw (Throwable) o0;
                case 60:
                    o0 = api.java.lang.IllegalArgumentException.$allocate();
                    o1 = "A filtering log event names its class as its only key";
                    ((api.java.lang.IllegalArgumentException) o0).$init(o1);
                    throw (Throwable) o0;
            }
        }
    }

    /** v(Lc4/a;Ljava/lang/String;)Lcom/adguard/corelibs/proxy/RequestProcessedEvent$AppliedRules; */
    public static Object v(Object self, Object view, Object key) throws Throwable {
        Object o0 = null;
        o0 = api.G.FilteringLogEvents$i$t.e;
        view = ((api.c4.DeserializedJsonView) view).k(key, o0);
        view = bridge.Runtime.cast(view, api.com.adguard.corelibs.proxy.RequestProcessedEvent$AppliedRules.class);
        return view;
    }

    /** w(Lc4/a;)LG/a; */
    public static Object w(Object self, Object view) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o15 = null;
        int i2 = 0, i8 = 0, i9 = 0;
        long l9 = 0L, l10 = 0L, l11 = 0L, l12 = 0L, l13 = 0L, l16 = 0L, l18 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = view;
                    o15 = api.G.DnsRequestInfo.$allocate();
                    o1 = "packageName";
                    o1 = ((api.c4.DeserializedJsonView) o0).p(o1);
                    o2 = "";
                    if (o1 != null) { block = 2; continue; }
                case 1:
                    o1 = o2;
                case 2:
                    o3 = "domain";
                    o3 = ((api.c4.DeserializedJsonView) o0).p(o3);
                    o4 = "requestUrl";
                    o4 = ((api.c4.DeserializedJsonView) o0).p(o4);
                    o5 = "requestType";
                    o5 = ((api.c4.DeserializedJsonView) o0).p(o5);
                    if (o5 != null) { block = 4; continue; }
                case 3:
                    o5 = o2;
                case 4:
                    o2 = "answer";
                    o6 = ((api.c4.DeserializedJsonView) o0).p(o2);
                    o2 = "originalAnswer";
                    o7 = ((api.c4.DeserializedJsonView) o0).p(o2);
                    o2 = "upstream";
                    o8 = ((api.c4.DeserializedJsonView) o0).p(o2);
                    o2 = "elapsedTime";
                    o2 = ((api.c4.DeserializedJsonView) o0).b(o2);
                    if (o2 == null) { block = 7; continue; }
                case 5:
                    i2 = ((api.java.lang.Integer) o2).intValue();
                case 6:
                    i9 = i2;
                    block = 8; continue;
                case 7:
                    i2 = 0;
                    o2 = null;
                    block = 6; continue;
                case 8:
                    o2 = "startTime";
                    o2 = ((api.c4.DeserializedJsonView) o0).a(o2);
                    l10 = 0L;
                    if (o2 == null) { block = 10; continue; }
                case 9:
                    l12 = ((api.java.lang.Long) o2).longValue();
                    block = 11; continue;
                case 10:
                    l12 = l10;
                case 11:
                    o2 = "sent";
                    o2 = ((api.c4.DeserializedJsonView) o0).a(o2);
                    if (o2 == null) { block = 13; continue; }
                case 12:
                    l16 = ((api.java.lang.Long) o2).longValue();
                    block = 14; continue;
                case 13:
                    l16 = l10;
                case 14:
                    o2 = "received";
                    o0 = ((api.c4.DeserializedJsonView) o0).a(o2);
                    if (o0 == null) { block = 16; continue; }
                case 15:
                    l10 = ((api.java.lang.Long) o0).longValue();
                case 16:
                    l18 = l10;
                    o0 = o15;
                    o2 = o3;
                    o3 = o4;
                    o4 = o5;
                    o5 = o6;
                    o6 = o7;
                    o7 = o8;
                    i8 = i9;
                    l9 = l12;
                    l11 = l16;
                    l13 = l18;
                    ((api.G.DnsRequestInfo) o0).$init(o1, o2, o3, o4, o5, o6, o7, i8, l9, l11, l13);
                    return o15;
            }
        }
    }

    /** x(Lc4/a;Ljava/lang/String;)Lcom/adguard/filter/NativeFilterRule; */
    public static Object x(Object self, Object view, Object key) throws Throwable {
        Object o0 = null;
        o0 = api.G.FilteringLogEvents$i$u.e;
        view = ((api.c4.DeserializedJsonView) view).k(key, o0);
        view = bridge.Runtime.cast(view, api.com.adguard.filter.NativeFilterRule.class);
        return view;
    }

    /** y(Lc4/a;Ljava/lang/String;)[Lcom/adguard/filter/NativeFilterRule; */
    public static Object y(Object self, Object view, Object key) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.G.FilteringLogEvents$i$v.e;
                    view = ((api.c4.DeserializedJsonView) view).m(key, o0);
                    iA2 = 0;
                    key = null;
                    if (view == null) { block = 5; continue; }
                case 1:
                    view = api.f7.q.i0(view);
                    if (view == null) { block = 5; continue; }
                case 2:
                    i0 = ((api.java.util.List) view).isEmpty();
                    if (i0 == 0) { block = 4; continue; }
                case 3:
                    block = 5; continue;
                case 4:
                    iA2 = 0;
                    key = null;
                    key = new api.com.adguard.filter.NativeFilterRule[iA2];
                    view = ((api.java.util.Collection) view).toArray(key);
                    key = view;
                    key = bridge.Runtime.cast(key, api.com.adguard.filter.NativeFilterRule[].class);
                case 5:
                    return key;
            }
        }
    }

    /** z(Lc4/a;Ljava/lang/String;)Ljava/net/InetSocketAddress; */
    public static Object z(Object self, Object view, Object key) throws Throwable {
        Object o0 = null;
        o0 = api.G.FilteringLogEvents$i$w.e;
        view = ((api.c4.DeserializedJsonView) view).k(key, o0);
        view = bridge.Runtime.cast(view, api.java.net.InetSocketAddress.class);
        return view;
    }
}
