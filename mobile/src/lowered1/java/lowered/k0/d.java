package lowered.k0;

/** k0.d */
public final class d {
    /** Lk0/d$a; */
    public static Object o;
    /** LC3/n; */
    public static Object p;
    /** Landroid/content/Context; */
    public Object i;
    /** Ll4/c; */
    public Object j;
    /** LX3/c; */
    public Object k;
    /** Lm3/N; */
    public Object l;
    /** LX3/a; */
    public Object m;
    /** LX3/a; */
    public Object n;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = api.k0.d$a.$allocate();
        i1 = 0;
        o1 = null;
        ((api.k0.d$a) o0).$init(o1);
        api.k0.d.o = o0;
        o0 = api.C3.q.a;
        o1 = api.k0.d.class;
        o1 = api.kotlin.jvm.internal.H.b(o1);
        o0 = ((api.C3.q) o0).b(o1);
        api.k0.d.p = o0;
        return;
    }

    /** <init>(Landroid/content/Context;Ll4/c;Lr4/b;LX3/c;Lm3/N;)V */
    public static void initialize(Object self, Object arg1, Object arg2, Object arg3, Object arg4, Object arg5) throws Throwable {
        Object o0 = null;
        int i1 = 0;
        o0 = "context";
        api.kotlin.jvm.internal.p.g(arg1, o0);
        o0 = "fsAdapter";
        api.kotlin.jvm.internal.p.g(arg2, o0);
        o0 = "zipperFactory";
        api.kotlin.jvm.internal.p.g(arg3, o0);
        o0 = "jsonSerializer";
        api.kotlin.jvm.internal.p.g(arg4, o0);
        o0 = "threading";
        api.kotlin.jvm.internal.p.g(arg5, o0);
        o0 = api.F1.d.$allocate();
        ((api.F1.d) o0).$init();
        arg3 = ((api.r4.b) arg3).a(arg2);
        i1 = 86;
        ((api.k0.g) self).$init(i1, o0, arg3);
        ((api.k0.d) self).i = arg1;
        ((api.k0.d) self).j = arg2;
        ((api.k0.d) self).k = arg4;
        ((api.k0.d) self).l = arg5;
        arg1 = api.b4.a.$allocate();
        arg2 = api.k0.d$c.e;
        ((api.b4.a) arg1).$init(arg2);
        ((api.k0.d) self).m = arg1;
        arg1 = api.b4.a.$allocate();
        arg2 = api.k0.d$d.e;
        ((api.b4.a) arg1).$init(arg2);
        ((api.k0.d) self).n = arg1;
        return;
    }

    /** A(Lk0/d;Lo4/b;Ljava/lang/String;Lc4/a;)Z */
    public static int A(Object arg1, Object arg2, Object arg3, Object arg4) throws Throwable {
        int iA0 = 0;
        iA0 = ((api.k0.d) arg1).r0(arg2, arg3, arg4);
        return iA0;
    }

    /** B(Lk0/d;Lo4/b;Ljava/lang/String;Lc4/a;)Z */
    public static int B(Object arg1, Object arg2, Object arg3, Object arg4) throws Throwable {
        int iA0 = 0;
        iA0 = ((api.k0.d) arg1).u0(arg2, arg3, arg4);
        return iA0;
    }

    /** C(Lk0/d;Ll4/c;Lo4/b;Ljava/lang/String;Lc4/a;)Z */
    public static int C(Object arg1, Object arg2, Object arg3, Object arg4, Object arg5) throws Throwable {
        int iA0 = 0;
        iA0 = ((api.k0.d) arg1).v0(arg2, arg3, arg4, arg5);
        return iA0;
    }

    /** D(Lk0/d;Lo4/b;Ljava/lang/String;Lc4/a;)Z */
    public static int D(Object arg1, Object arg2, Object arg3, Object arg4) throws Throwable {
        int iA0 = 0;
        iA0 = ((api.k0.d) arg1).y0(arg2, arg3, arg4);
        return iA0;
    }

    /** T(Lo4/b;Ljava/lang/String;Lc4/a;)Z */
    public static int T(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "AutomationEnabled";
                    i0 = api.kotlin.jvm.internal.p.b(arg2, o0);
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    o0 = "automation_enabled";
                    arg2 = ((api.c4.a) arg3).g(arg2);
                    iA1 = ((api.k0.d) self).U(arg1, o0, arg2);
                    block = 5; continue;
                case 2:
                    o0 = "AutomationPinCode";
                    i0 = api.kotlin.jvm.internal.p.b(arg2, o0);
                    if (i0 == 0) { block = 4; continue; }
                case 3:
                    o0 = "automation_pin_code";
                    arg2 = ((api.c4.a) arg3).p(arg2);
                    iA1 = ((api.k0.d) self).s0(arg1, o0, arg2);
                    block = 5; continue;
                case 4:
                    iA1 = 0;
                    arg1 = null;
                case 5:
                    return iA1;
            }
        }
    }

    /** U(Lo4/b;Ljava/lang/String;Ljava/lang/Boolean;)Z */
    public static int U(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null;
        int iA1 = 0;
        o0 = api.e4.d.$allocate();
        ((api.e4.d) o0).$init(arg2);
        ((api.o4.b) arg1).m(o0, arg3);
        iA1 = ((api.o4.b) arg1).l(o0);
        return iA1;
    }

    /** V(Lo4/b;Ljava/lang/String;Lc4/a;)Z */
    public static int V(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA1 = 0, iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "ShownNotificationUniqueIds";
                    i0 = api.kotlin.jvm.internal.p.b(arg2, o0);
                    if (i0 == 0) { block = 6; continue; }
                case 1:
                    o0 = api.k0.d$f.e;
                    arg2 = ((api.c4.a) arg3).m(arg2, o0);
                    if (arg2 == null) { block = 4; continue; }
                case 2:
                    arg2 = api.f7.q.i0(arg2);
                    if (arg2 == null) { block = 4; continue; }
                case 3:
                    arg2 = api.f7.q.d1(arg2);
                    block = 5; continue;
                case 4:
                    iA2 = 0;
                    arg2 = null;
                case 5:
                    arg3 = "shown_app_conflict_notifications";
                    iA1 = ((api.k0.d) self).t0(arg1, arg3, arg2);
                    block = 7; continue;
                case 6:
                    iA1 = 0;
                    arg1 = null;
                case 7:
                    return iA1;
            }
        }
    }

    /** X(Ll4/c;Lo4/b;Ljava/lang/String;Lc4/a;)Z */
    public static int X(Object self, Object arg1, Object arg2, Object arg3, Object arg4) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i0 = 0, i2 = 0, i3 = 0, iA1 = 0, iA3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.java.lang.String) arg3).$hashCode();
                    o1 = "selected_dns_server_id";
                    i2 = 0;
                    o2 = null;
                    i3 = 0;
                    o3 = null;
                    switch (i0) {
                        case -1950346284: block = 147; continue;
                        case -1696832019: block = 140; continue;
                        case -1411029174: block = 132; continue;
                        case -1204975513: block = 129; continue;
                        case -1135967391: block = 126; continue;
                        case -1102267548: block = 123; continue;
                        case -966908437: block = 120; continue;
                        case -966908435: block = 117; continue;
                        case -900058323: block = 109; continue;
                        case -697922671: block = 105; continue;
                        case -578398954: block = 97; continue;
                        case -569887324: block = 90; continue;
                        case -494443329: block = 85; continue;
                        case -399191859: block = 82; continue;
                        case -79086618: block = 79; continue;
                        case 122916850: block = 76; continue;
                        case 204817305: block = 73; continue;
                        case 417669018: block = 70; continue;
                        case 494481701: block = 63; continue;
                        case 541220049: block = 60; continue;
                        case 653609677: block = 52; continue;
                        case 680382554: block = 49; continue;
                        case 844904926: block = 46; continue;
                        case 1045458521: block = 43; continue;
                        case 1197948320: block = 40; continue;
                        case 1405309627: block = 37; continue;
                        case 1504828784: block = 30; continue;
                        case 1531300551: block = 22; continue;
                        case 1811678380: block = 19; continue;
                        case 1861950196: block = 11; continue;
                        case 1935286962: block = 5; continue;
                        case 2135564549: block = 2; continue;
                    }
                case 1:
                    block = 154; continue;
                case 2:
                    arg1 = "DnsEnableUpstreamsValidation";
                    iA1 = ((api.java.lang.String) arg3).$equals(arg1);
                    if (iA1 != 0) { block = 4; continue; }
                case 3:
                    block = 154; continue;
                case 4:
                    arg1 = "enable_upstreams_validation";
                    arg3 = ((api.c4.a) arg4).g(arg3);
                    i3 = ((api.k0.d) self).U(arg2, arg1, arg3);
                    block = 154; continue;
                case 5:
                    o0 = "DnsFilters";
                    i0 = ((api.java.lang.String) arg3).$equals(o0);
                    if (i0 != 0) { block = 7; continue; }
                case 6:
                    block = 154; continue;
                case 7:
                    o0 = api.k0.d$l.e;
                    arg3 = ((api.c4.a) arg4).m(arg3, o0);
                    if (arg3 == null) { block = 154; continue; }
                case 8:
                    arg3 = api.f7.q.i0(arg3);
                    if (arg3 == null) { block = 154; continue; }
                case 9:
                    arg3 = api.f7.q.Z0(arg3);
                    if (arg3 == null) { block = 154; continue; }
                case 10:
                    ((api.k0.d) self).W(arg2, arg1, arg3);
                    i3 = 1;
                    block = 154; continue;
                case 11:
                    arg1 = "DnsAllUserRules";
                    iA1 = ((api.java.lang.String) arg3).$equals(arg1);
                    if (iA1 != 0) { block = 13; continue; }
                case 12:
                    block = 154; continue;
                case 13:
                    arg1 = api.k0.d$j.e;
                    arg1 = ((api.c4.a) arg4).m(arg3, arg1);
                    if (arg1 == null) { block = 17; continue; }
                case 14:
                    arg1 = api.f7.q.i0(arg1);
                    if (arg1 == null) { block = 17; continue; }
                case 15:
                    arg1 = api.f7.q.Z0(arg1);
                    if (arg1 == null) { block = 17; continue; }
                case 16:
                    block = 18; continue;
                case 17:
                    arg1 = api.f7.q.m();
                case 18:
                    arg1 = ((api.k0.d) self).z0(arg1);
                    arg3 = "dns_user_rules";
                    i3 = ((api.k0.d) self).i0(arg2, arg3, arg1);
                    block = 154; continue;
                case 19:
                    arg1 = "DnsModuleEnabled";
                    iA1 = ((api.java.lang.String) arg3).$equals(arg1);
                    if (iA1 != 0) { block = 21; continue; }
                case 20:
                    block = 154; continue;
                case 21:
                    arg1 = "dns_enabled";
                    arg3 = ((api.c4.a) arg4).g(arg3);
                    i3 = ((api.k0.d) self).U(arg2, arg1, arg3);
                    block = 154; continue;
                case 22:
                    arg1 = "DnsDisabledUserRules";
                    iA1 = ((api.java.lang.String) arg3).$equals(arg1);
                    if (iA1 != 0) { block = 24; continue; }
                case 23:
                    block = 154; continue;
                case 24:
                    arg1 = api.k0.d$k.e;
                    arg1 = ((api.c4.a) arg4).m(arg3, arg1);
                    if (arg1 == null) { block = 28; continue; }
                case 25:
                    arg1 = api.f7.q.i0(arg1);
                    if (arg1 == null) { block = 28; continue; }
                case 26:
                    arg1 = api.f7.q.Z0(arg1);
                    if (arg1 == null) { block = 28; continue; }
                case 27:
                    block = 29; continue;
                case 28:
                    arg1 = api.f7.q.m();
                case 29:
                    arg1 = ((api.k0.d) self).z0(arg1);
                    arg3 = "disabled_dns_user_rules";
                    i3 = ((api.k0.d) self).i0(arg2, arg3, arg1);
                    block = 154; continue;
                case 30:
                    arg1 = "FallbackUpstreamsType";
                    iA1 = ((api.java.lang.String) arg3).$equals(arg1);
                    if (iA1 != 0) { block = 32; continue; }
                case 31:
                    block = 154; continue;
                case 32:
                    arg1 = ((api.c4.a) arg4).p(arg3);
                    iA3 = (arg1 instanceof api.java.lang.String ? 1 : 0);
                    if (iA3 == 0) { block = 154; continue; }
                case 33:
                    arg1 = ((api.k0.d) self).I(arg1);
                    if (arg1 == null) { block = 35; continue; }
                case 34:
                    iA1 = ((api.H1.e) arg1).getCode();
                    o2 = api.java.lang.Integer.valueOf(iA1);
                case 35:
                    if (o2 == null) { block = 154; continue; }
                case 36:
                    arg1 = api.e4.d.$allocate();
                    arg3 = "dns_fallback_upstreams_type";
                    ((api.e4.d) arg1).$init(arg3);
                    ((api.o4.b) arg2).t(arg1, o2);
                    i3 = ((api.o4.b) arg2).l(arg1);
                    block = 154; continue;
                case 37:
                    arg1 = "DnsEnableFallbackForNonFallbackDomains";
                    iA1 = ((api.java.lang.String) arg3).$equals(arg1);
                    if (iA1 != 0) { block = 39; continue; }
                case 38:
                    block = 154; continue;
                case 39:
                    arg1 = "enable_fallback_for_non_fallback_domains";
                    arg3 = ((api.c4.a) arg4).g(arg3);
                    i3 = ((api.k0.d) self).U(arg2, arg1, arg3);
                    block = 154; continue;
                case 40:
                    arg1 = "DnsFilteringEnabled";
                    iA1 = ((api.java.lang.String) arg3).$equals(arg1);
                    if (iA1 != 0) { block = 42; continue; }
                case 41:
                    block = 154; continue;
                case 42:
                    arg1 = "dns_filtering_enabled";
                    arg3 = ((api.c4.a) arg4).g(arg3);
                    i3 = ((api.k0.d) self).U(arg2, arg1, arg3);
                    block = 154; continue;
                case 43:
                    arg1 = "DnsIgnoreUnavailableProxy";
                    iA1 = ((api.java.lang.String) arg3).$equals(arg1);
                    if (iA1 != 0) { block = 45; continue; }
                case 44:
                    block = 154; continue;
                case 45:
                    arg1 = "dns_ignore_unavailable_outbound_proxy";
                    arg3 = ((api.c4.a) arg4).g(arg3);
                    i3 = ((api.k0.d) self).U(arg2, arg1, arg3);
                    block = 154; continue;
                case 46:
                    arg1 = "SelectedServer";
                    iA1 = ((api.java.lang.String) arg3).$equals(arg1);
                    if (iA1 != 0) { block = 48; continue; }
                case 47:
                    block = 154; continue;
                case 48:
                    arg1 = api.k0.d$m.e;
                    arg1 = ((api.c4.a) arg4).k(arg3, arg1);
                    arg1 = bridge.Runtime.cast(arg1, api.java.lang.Integer.class);
                    i3 = ((api.k0.d) self).g0(arg2, o1, arg1);
                    block = 154; continue;
                case 49:
                    arg1 = "DnsUserFiltersEnabled";
                    iA1 = ((api.java.lang.String) arg3).$equals(arg1);
                    if (iA1 != 0) { block = 51; continue; }
                case 50:
                    block = 154; continue;
                case 51:
                    arg1 = "dns_user_filter_enabled";
                    arg3 = ((api.c4.a) arg4).g(arg3);
                    i3 = ((api.k0.d) self).U(arg2, arg1, arg3);
                    block = 154; continue;
                case 52:
                    arg1 = "FallbackDomains";
                    iA1 = ((api.java.lang.String) arg3).$equals(arg1);
                    if (iA1 != 0) { block = 54; continue; }
                case 53:
                    block = 154; continue;
                case 54:
                    arg1 = api.k0.d$i.e;
                    arg1 = ((api.c4.a) arg4).m(arg3, arg1);
                    if (arg1 == null) { block = 58; continue; }
                case 55:
                    arg1 = api.f7.q.i0(arg1);
                    if (arg1 == null) { block = 58; continue; }
                case 56:
                    arg1 = api.f7.q.Z0(arg1);
                    if (arg1 == null) { block = 58; continue; }
                case 57:
                    block = 59; continue;
                case 58:
                    arg1 = api.f7.q.m();
                case 59:
                    arg1 = ((api.k0.d) self).z0(arg1);
                    arg3 = "dns_fallback_domains";
                    i3 = ((api.k0.d) self).i0(arg2, arg3, arg1);
                    block = 154; continue;
                case 60:
                    arg1 = "DnsEnableServfailOnUpstreamsFailure";
                    iA1 = ((api.java.lang.String) arg3).$equals(arg1);
                    if (iA1 != 0) { block = 62; continue; }
                case 61:
                    block = 154; continue;
                case 62:
                    arg1 = "enable_servfail_on_upstreams_failure";
                    arg3 = ((api.c4.a) arg4).g(arg3);
                    i3 = ((api.k0.d) self).U(arg2, arg1, arg3);
                    block = 154; continue;
                case 63:
                    arg1 = "AdBlockRulesBlockingMode";
                    iA1 = ((api.java.lang.String) arg3).$equals(arg1);
                    if (iA1 != 0) { block = 65; continue; }
                case 64:
                    block = 154; continue;
                case 65:
                    arg1 = ((api.c4.a) arg4).p(arg3);
                    iA3 = (arg1 instanceof api.java.lang.String ? 1 : 0);
                    if (iA3 == 0) { block = 154; continue; }
                case 66:
                    arg1 = ((api.k0.d) self).F(arg1);
                    if (arg1 == null) { block = 68; continue; }
                case 67:
                    iA1 = ((api.H1.b) arg1).getCode();
                    o2 = api.java.lang.Integer.valueOf(iA1);
                case 68:
                    if (o2 == null) { block = 154; continue; }
                case 69:
                    arg1 = api.e4.d.$allocate();
                    arg3 = "dns_ad_blocking_rules_blocking_type";
                    ((api.e4.d) arg1).$init(arg3);
                    ((api.o4.b) arg2).t(arg1, o2);
                    i3 = ((api.o4.b) arg2).l(arg1);
                    block = 154; continue;
                case 70:
                    arg1 = "DnsCacheSize";
                    iA1 = ((api.java.lang.String) arg3).$equals(arg1);
                    if (iA1 != 0) { block = 72; continue; }
                case 71:
                    block = 154; continue;
                case 72:
                    arg1 = "dns_cache_size";
                    arg3 = ((api.c4.a) arg4).a(arg3);
                    i3 = ((api.k0.d) self).l0(arg2, arg1, arg3);
                    block = 154; continue;
                case 73:
                    arg1 = "SelectedServerId";
                    iA1 = ((api.java.lang.String) arg3).$equals(arg1);
                    if (iA1 != 0) { block = 75; continue; }
                case 74:
                    block = 154; continue;
                case 75:
                    arg1 = ((api.c4.a) arg4).b(arg3);
                    i3 = ((api.k0.d) self).g0(arg2, o1, arg1);
                    block = 154; continue;
                case 76:
                    arg1 = "RequestTimeout";
                    iA1 = ((api.java.lang.String) arg3).$equals(arg1);
                    if (iA1 != 0) { block = 78; continue; }
                case 77:
                    block = 154; continue;
                case 78:
                    arg1 = "dns_request_timeout";
                    arg3 = ((api.c4.a) arg4).a(arg3);
                    i3 = ((api.k0.d) self).l0(arg2, arg1, arg3);
                    block = 154; continue;
                case 79:
                    arg1 = "DnsBlockEch";
                    iA1 = ((api.java.lang.String) arg3).$equals(arg1);
                    if (iA1 != 0) { block = 81; continue; }
                case 80:
                    block = 154; continue;
                case 81:
                    arg1 = "dns_block_ech";
                    arg3 = ((api.c4.a) arg4).g(arg3);
                    i3 = ((api.k0.d) self).U(arg2, arg1, arg3);
                    block = 154; continue;
                case 82:
                    arg1 = "DnsTryHttp3ForDoH";
                    iA1 = ((api.java.lang.String) arg3).$equals(arg1);
                    if (iA1 != 0) { block = 84; continue; }
                case 83:
                    block = 154; continue;
                case 84:
                    arg1 = "try_http_3_for_doh";
                    arg3 = ((api.c4.a) arg4).g(arg3);
                    i3 = ((api.k0.d) self).U(arg2, arg1, arg3);
                    block = 154; continue;
                case 85:
                    arg1 = "CustomServers";
                    iA1 = ((api.java.lang.String) arg3).$equals(arg1);
                    if (iA1 != 0) { block = 87; continue; }
                case 86:
                    block = 154; continue;
                case 87:
                    arg1 = api.k0.d$n.e;
                    arg1 = ((api.c4.a) arg4).m(arg3, arg1);
                    if (arg1 == null) { block = 154; continue; }
                case 88:
                    arg1 = api.f7.q.i0(arg1);
                    if (arg1 == null) { block = 154; continue; }
                case 89:
                    arg3 = api.a4.b.$allocate();
                    ((api.a4.b) arg3).$init(arg1);
                    arg1 = "dns_custom_servers";
                    i3 = ((api.k0.d) self).i0(arg2, arg1, arg3);
                    block = 154; continue;
                case 90:
                    arg1 = "HostsRulesBlockingMode";
                    iA1 = ((api.java.lang.String) arg3).$equals(arg1);
                    if (iA1 != 0) { block = 92; continue; }
                case 91:
                    block = 154; continue;
                case 92:
                    arg1 = ((api.c4.a) arg4).p(arg3);
                    iA3 = (arg1 instanceof api.java.lang.String ? 1 : 0);
                    if (iA3 == 0) { block = 154; continue; }
                case 93:
                    arg1 = ((api.k0.d) self).F(arg1);
                    if (arg1 == null) { block = 95; continue; }
                case 94:
                    iA1 = ((api.H1.b) arg1).getCode();
                    o2 = api.java.lang.Integer.valueOf(iA1);
                case 95:
                    if (o2 == null) { block = 154; continue; }
                case 96:
                    arg1 = api.e4.d.$allocate();
                    arg3 = "dns_hosts_rules_blocking_type";
                    ((api.e4.d) arg1).$init(arg3);
                    ((api.o4.b) arg2).t(arg1, o2);
                    i3 = ((api.o4.b) arg2).l(arg1);
                    block = 154; continue;
                case 97:
                    arg1 = "FallbackUpstreams";
                    iA1 = ((api.java.lang.String) arg3).$equals(arg1);
                    if (iA1 != 0) { block = 99; continue; }
                case 98:
                    block = 154; continue;
                case 99:
                    arg1 = api.k0.d$g.e;
                    arg1 = ((api.c4.a) arg4).m(arg3, arg1);
                    if (arg1 == null) { block = 103; continue; }
                case 100:
                    arg1 = api.f7.q.i0(arg1);
                    if (arg1 == null) { block = 103; continue; }
                case 101:
                    arg1 = api.f7.q.Z0(arg1);
                    if (arg1 == null) { block = 103; continue; }
                case 102:
                    block = 104; continue;
                case 103:
                    arg1 = api.f7.q.m();
                case 104:
                    arg1 = ((api.k0.d) self).z0(arg1);
                    arg3 = "dns_fallback_upstreams";
                    i3 = ((api.k0.d) self).i0(arg2, arg3, arg1);
                    block = 154; continue;
                case 105:
                    arg1 = "PreferredServersByUser";
                    iA1 = ((api.java.lang.String) arg3).$equals(arg1);
                    if (iA1 != 0) { block = 107; continue; }
                case 106:
                    block = 154; continue;
                case 107:
                    arg1 = api.b4.d.j;
                    arg1 = ((api.b4.d$a) arg1).c();
                    arg1 = ((api.c4.a) arg4).q(arg3, arg1);
                    arg1 = bridge.Runtime.cast(arg1, api.java.util.Map.class);
                    if (arg1 == null) { block = 154; continue; }
                case 108:
                    arg3 = api.b4.e.$allocate();
                    ((api.b4.e) arg3).$init(arg1);
                    arg1 = "preferred_servers_by_user";
                    i3 = ((api.k0.d) self).i0(arg2, arg1, arg3);
                    block = 154; continue;
                case 109:
                    arg1 = "OutboundProxyDnsUpstreams";
                    iA1 = ((api.java.lang.String) arg3).$equals(arg1);
                    if (iA1 != 0) { block = 111; continue; }
                case 110:
                    block = 154; continue;
                case 111:
                    arg1 = api.k0.d$o.e;
                    arg1 = ((api.c4.a) arg4).m(arg3, arg1);
                    if (arg1 == null) { block = 115; continue; }
                case 112:
                    arg1 = api.f7.q.i0(arg1);
                    if (arg1 == null) { block = 115; continue; }
                case 113:
                    arg1 = api.f7.q.Z0(arg1);
                    if (arg1 == null) { block = 115; continue; }
                case 114:
                    block = 116; continue;
                case 115:
                    arg1 = api.f7.q.m();
                case 116:
                    arg1 = ((api.k0.d) self).z0(arg1);
                    arg3 = "dns_outbound_proxy_upstreams";
                    i3 = ((api.k0.d) self).i0(arg2, arg3, arg1);
                    block = 154; continue;
                case 117:
                    arg1 = "CustomBlockingIpv6";
                    iA1 = ((api.java.lang.String) arg3).$equals(arg1);
                    if (iA1 != 0) { block = 119; continue; }
                case 118:
                    block = 154; continue;
                case 119:
                    arg1 = "dns_custom_blocking_ipv6";
                    arg3 = ((api.c4.a) arg4).p(arg3);
                    i3 = ((api.k0.d) self).s0(arg2, arg1, arg3);
                    block = 154; continue;
                case 120:
                    arg1 = "CustomBlockingIpv4";
                    iA1 = ((api.java.lang.String) arg3).$equals(arg1);
                    if (iA1 != 0) { block = 122; continue; }
                case 121:
                    block = 154; continue;
                case 122:
                    arg1 = "dns_custom_blocking_ipv4";
                    arg3 = ((api.c4.a) arg4).p(arg3);
                    i3 = ((api.k0.d) self).s0(arg2, arg1, arg3);
                    block = 154; continue;
                case 123:
                    arg1 = "DetectSearchDomains";
                    iA1 = ((api.java.lang.String) arg3).$equals(arg1);
                    if (iA1 != 0) { block = 125; continue; }
                case 124:
                    block = 154; continue;
                case 125:
                    arg1 = "dns_detect_search_domains";
                    arg3 = ((api.c4.a) arg4).g(arg3);
                    i3 = ((api.k0.d) self).U(arg2, arg1, arg3);
                    block = 154; continue;
                case 126:
                    arg1 = "BlockedResponseTtlSecs";
                    iA1 = ((api.java.lang.String) arg3).$equals(arg1);
                    if (iA1 != 0) { block = 128; continue; }
                case 127:
                    block = 154; continue;
                case 128:
                    arg1 = "dns_blocked_response_ttl_secs";
                    arg3 = ((api.c4.a) arg4).a(arg3);
                    i3 = ((api.k0.d) self).l0(arg2, arg1, arg3);
                    block = 154; continue;
                case 129:
                    arg1 = "FilterSecureDnsEnabled";
                    iA1 = ((api.java.lang.String) arg3).$equals(arg1);
                    if (iA1 != 0) { block = 131; continue; }
                case 130:
                    block = 154; continue;
                case 131:
                    arg1 = "filter_secure_dns_enabled";
                    arg3 = ((api.c4.a) arg4).g(arg3);
                    i3 = ((api.k0.d) self).U(arg2, arg1, arg3);
                    block = 154; continue;
                case 132:
                    arg1 = "BootstrapUpstreams";
                    iA1 = ((api.java.lang.String) arg3).$equals(arg1);
                    if (iA1 != 0) { block = 134; continue; }
                case 133:
                    block = 154; continue;
                case 134:
                    arg1 = api.k0.d$h.e;
                    arg1 = ((api.c4.a) arg4).m(arg3, arg1);
                    if (arg1 == null) { block = 138; continue; }
                case 135:
                    arg1 = api.f7.q.i0(arg1);
                    if (arg1 == null) { block = 138; continue; }
                case 136:
                    arg1 = api.f7.q.Z0(arg1);
                    if (arg1 == null) { block = 138; continue; }
                case 137:
                    block = 139; continue;
                case 138:
                    arg1 = api.f7.q.m();
                case 139:
                    arg1 = ((api.k0.d) self).z0(arg1);
                    arg3 = "dns_bootstrap_upstreams";
                    i3 = ((api.k0.d) self).i0(arg2, arg3, arg1);
                    block = 154; continue;
                case 140:
                    arg1 = "DnsBootstrapUpstreamsType";
                    iA1 = ((api.java.lang.String) arg3).$equals(arg1);
                    if (iA1 != 0) { block = 142; continue; }
                case 141:
                    block = 154; continue;
                case 142:
                    arg1 = ((api.c4.a) arg4).p(arg3);
                    iA3 = (arg1 instanceof api.java.lang.String ? 1 : 0);
                    if (iA3 == 0) { block = 154; continue; }
                case 143:
                    arg1 = ((api.k0.d) self).H(arg1);
                    if (arg1 == null) { block = 145; continue; }
                case 144:
                    iA1 = ((api.H1.d) arg1).getCode();
                    o2 = api.java.lang.Integer.valueOf(iA1);
                case 145:
                    if (o2 == null) { block = 154; continue; }
                case 146:
                    arg1 = api.e4.d.$allocate();
                    arg3 = "dns_bootstrap_upstreams_type";
                    ((api.e4.d) arg1).$init(arg3);
                    ((api.o4.b) arg2).t(arg1, o2);
                    i3 = ((api.o4.b) arg2).l(arg1);
                    block = 154; continue;
                case 147:
                    arg1 = "FilterSecureDnsType";
                    iA1 = ((api.java.lang.String) arg3).$equals(arg1);
                    if (iA1 != 0) { block = 149; continue; }
                case 148:
                    block = 154; continue;
                case 149:
                    arg1 = ((api.c4.a) arg4).p(arg3);
                    iA3 = (arg1 instanceof api.java.lang.String ? 1 : 0);
                    if (iA3 == 0) { block = 154; continue; }
                case 150:
                    arg1 = ((api.k0.d) self).J(arg1);
                    if (arg1 == null) { block = 152; continue; }
                case 151:
                    iA1 = ((api.com.adguard.android.timevariance.timeline_type.N86.FilterSecureDnsType_N86_4509e61d) arg1).getCode();
                    o2 = api.java.lang.Integer.valueOf(iA1);
                case 152:
                    if (o2 == null) { block = 154; continue; }
                case 153:
                    arg1 = api.e4.d.$allocate();
                    arg3 = "filter_secure_dns_type";
                    ((api.e4.d) arg1).$init(arg3);
                    ((api.o4.b) arg2).t(arg1, o2);
                    i3 = ((api.o4.b) arg2).l(arg1);
                case 154:
                    return i3;
            }
        }
    }

    /** Y(Ll4/c;Ljava/lang/String;Ljava/lang/String;)Z */
    public static int Y(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        int iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg2 = ((api.k0.g) self).k(arg2);
                    if (arg2 == null) { block = 2; continue; }
                case 1:
                    iA1 = ((api.k0.a) self).d(arg3, arg2, arg1);
                    return iA1;
                case 2:
                    iA1 = 0;
                    arg1 = null;
                    return iA1;
            }
        }
    }

    /** Z(Lo4/b;Ljava/lang/String;Lc4/a;)Z */
    public static int Z(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0, i2 = 0, iA2 = 0, iA3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.java.util.LinkedHashMap.$allocate();
                    ((api.java.util.LinkedHashMap) o0).$init();
                    o1 = api.k0.d$p.$allocate();
                    ((api.k0.d$p) o1).$init(o0);
                    arg3 = ((api.c4.a) arg3).k(arg2, o1);
                    arg3 = bridge.Runtime.cast(arg3, api.e7.E.class);
                    i1 = 0;
                    o1 = null;
                    if (arg3 != null) { block = 2; continue; }
                case 1:
                    return i1;
                case 2:
                    iA3 = ((api.java.lang.String) arg2).$hashCode();
                    i2 = -1348367499;
                    if (iA3 == i2) { block = 12; continue; }
                case 3:
                    i2 = 0x1b618063;
                    if (iA3 == i2) { block = 9; continue; }
                case 4:
                    i2 = 0x51aa268a;
                    if (iA3 == i2) { block = 6; continue; }
                case 5:
                    block = 14; continue;
                case 6:
                    arg3 = "AdBlockingPermissionsList";
                    iA2 = ((api.java.lang.String) arg2).$equals(arg3);
                    if (iA2 != 0) { block = 8; continue; }
                case 7:
                    block = 14; continue;
                case 8:
                    arg2 = api.k0.d$b$a.a;
                    i1 = ((api.k0.d) self).n0(arg1, arg2, o0);
                    block = 14; continue;
                case 9:
                    arg3 = "HttpsFilteringPermissionsList";
                    iA2 = ((api.java.lang.String) arg2).$equals(arg3);
                    if (iA2 != 0) { block = 11; continue; }
                case 10:
                    block = 14; continue;
                case 11:
                    arg2 = api.k0.d$b$b.a;
                    i1 = ((api.k0.d) self).n0(arg1, arg2, o0);
                    block = 14; continue;
                case 12:
                    arg3 = "TrafficFilteringPermissionsList";
                    iA2 = ((api.java.lang.String) arg2).$equals(arg3);
                    if (iA2 == 0) { block = 14; continue; }
                case 13:
                    arg2 = api.k0.d$b$c.a;
                    i1 = ((api.k0.d) self).n0(arg1, arg2, o0);
                case 14:
                    return i1;
            }
        }
    }

    /** a0(Ll4/c;Lo4/b;Ljava/lang/String;Lc4/a;)Z */
    public static int a0(Object self, Object arg1, Object arg2, Object arg3, Object arg4) throws Throwable {
        int iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    iA1 = ((api.k0.d) self).b0(arg1, arg2, arg3, arg4);
                    if (iA1 != 0) { block = 2; continue; }
                case 1:
                    iA1 = ((api.k0.d) self).c0(arg2, arg3, arg4);
                case 2:
                    return iA1;
            }
        }
    }

    /** b0(Ll4/c;Lo4/b;Ljava/lang/String;Lc4/a;)Z */
    public static int b0(Object self, Object arg1, Object arg2, Object arg3, Object arg4) throws Throwable {
        Object o0 = null, o2 = null, o3 = null, o4 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.java.lang.String) arg3).$hashCode();
                    i1 = 1;
                    i2 = 0;
                    o2 = null;
                    switch (i0) {
                        case -1663608157: block = 65; continue;
                        case -1612867189: block = 62; continue;
                        case -1393523620: block = 59; continue;
                        case -1379045936: block = 48; continue;
                        case -1265279657: block = 45; continue;
                        case -1043668225: block = 42; continue;
                        case -882182084: block = 39; continue;
                        case -81652294: block = 36; continue;
                        case 480831379: block = 33; continue;
                        case 810105819: block = 26; continue;
                        case 839785282: block = 23; continue;
                        case 1359497912: block = 20; continue;
                        case 1656767113: block = 17; continue;
                        case 1679868922: block = 14; continue;
                        case 1854662715: block = 11; continue;
                        case 1882309362: block = 8; continue;
                        case 1931723278: block = 5; continue;
                        case 2090183017: block = 2; continue;
                    }
                case 1:
                    block = 66; continue;
                case 2:
                    arg1 = "CustomUserAgent";
                    iA1 = ((api.java.lang.String) arg3).$equals(arg1);
                    if (iA1 != 0) { block = 4; continue; }
                case 3:
                    block = 66; continue;
                case 4:
                    arg1 = "custom_user_agent";
                    arg3 = ((api.c4.a) arg4).p(arg3);
                    i1 = ((api.k0.d) self).s0(arg2, arg1, arg3);
                    block = 68; continue;
                case 5:
                    arg1 = "ThirdPartyCookieValue";
                    iA1 = ((api.java.lang.String) arg3).$equals(arg1);
                    if (iA1 != 0) { block = 7; continue; }
                case 6:
                    block = 66; continue;
                case 7:
                    arg1 = "third_party_cookie_value";
                    arg3 = ((api.c4.a) arg4).b(arg3);
                    i1 = ((api.k0.d) self).g0(arg2, arg1, arg3);
                    block = 68; continue;
                case 8:
                    arg1 = "HideRefererFromThirdParties";
                    iA1 = ((api.java.lang.String) arg3).$equals(arg1);
                    if (iA1 != 0) { block = 10; continue; }
                case 9:
                    block = 66; continue;
                case 10:
                    arg1 = "hide_referer_from_third_parties";
                    arg3 = ((api.c4.a) arg4).g(arg3);
                    i1 = ((api.k0.d) self).U(arg2, arg1, arg3);
                    block = 68; continue;
                case 11:
                    arg1 = "StealthModeEnabled";
                    iA1 = ((api.java.lang.String) arg3).$equals(arg1);
                    if (iA1 != 0) { block = 13; continue; }
                case 12:
                    block = 66; continue;
                case 13:
                    arg1 = "stealth_mode_enabled";
                    arg3 = ((api.c4.a) arg4).g(arg3);
                    i1 = ((api.k0.d) self).U(arg2, arg1, arg3);
                    block = 68; continue;
                case 14:
                    arg1 = "BrowsingSecurityEnabled";
                    iA1 = ((api.java.lang.String) arg3).$equals(arg1);
                    if (iA1 != 0) { block = 16; continue; }
                case 15:
                    block = 66; continue;
                case 16:
                    arg1 = "browsing_security_enabled";
                    arg3 = ((api.c4.a) arg4).g(arg3);
                    i1 = ((api.k0.d) self).U(arg2, arg1, arg3);
                    block = 68; continue;
                case 17:
                    arg1 = "AdBlockingEnabled";
                    iA1 = ((api.java.lang.String) arg3).$equals(arg1);
                    if (iA1 != 0) { block = 19; continue; }
                case 18:
                    block = 66; continue;
                case 19:
                    arg1 = "ad_blocking_enabled";
                    arg3 = ((api.c4.a) arg4).g(arg3);
                    i1 = ((api.k0.d) self).U(arg2, arg1, arg3);
                    block = 68; continue;
                case 20:
                    arg1 = "HideUserAgent";
                    iA1 = ((api.java.lang.String) arg3).$equals(arg1);
                    if (iA1 != 0) { block = 22; continue; }
                case 21:
                    block = 66; continue;
                case 22:
                    arg1 = "hide_user_agent";
                    arg3 = ((api.c4.a) arg4).g(arg3);
                    i1 = ((api.k0.d) self).U(arg2, arg1, arg3);
                    block = 68; continue;
                case 23:
                    arg1 = "BlockLocation";
                    iA1 = ((api.java.lang.String) arg3).$equals(arg1);
                    if (iA1 != 0) { block = 25; continue; }
                case 24:
                    block = 66; continue;
                case 25:
                    arg1 = "block_location";
                    arg3 = ((api.c4.a) arg4).g(arg3);
                    i1 = ((api.k0.d) self).U(arg2, arg1, arg3);
                    block = 68; continue;
                case 26:
                    o0 = "Filters";
                    i0 = ((api.java.lang.String) arg3).$equals(o0);
                    if (i0 != 0) { block = 28; continue; }
                case 27:
                    block = 66; continue;
                case 28:
                    o0 = api.k0.d$q.e;
                    arg3 = ((api.c4.a) arg4).m(arg3, o0);
                    if (arg3 == null) { block = 32; continue; }
                case 29:
                    arg3 = api.f7.q.i0(arg3);
                    if (arg3 == null) { block = 32; continue; }
                case 30:
                    arg3 = api.f7.q.Z0(arg3);
                    if (arg3 == null) { block = 32; continue; }
                case 31:
                    ((api.k0.d) self).d0(arg1, arg2, arg3);
                    block = 68; continue;
                case 32:
                    i1 = i2;
                    block = 68; continue;
                case 33:
                    arg1 = "AnnoyancesBlockingEnabled";
                    iA1 = ((api.java.lang.String) arg3).$equals(arg1);
                    if (iA1 != 0) { block = 35; continue; }
                case 34:
                    block = 66; continue;
                case 35:
                    arg1 = "annoyances_enabled";
                    arg3 = ((api.c4.a) arg4).g(arg3);
                    i1 = ((api.k0.d) self).U(arg2, arg1, arg3);
                    block = 68; continue;
                case 36:
                    arg1 = "SelfDestructingFirstPartyCookie";
                    iA1 = ((api.java.lang.String) arg3).$equals(arg1);
                    if (iA1 != 0) { block = 38; continue; }
                case 37:
                    block = 66; continue;
                case 38:
                    arg1 = "self_destructing_first_party_cookie";
                    arg3 = ((api.c4.a) arg4).g(arg3);
                    i1 = ((api.k0.d) self).U(arg2, arg1, arg3);
                    block = 68; continue;
                case 39:
                    arg1 = "CustomIpAddress";
                    iA1 = ((api.java.lang.String) arg3).$equals(arg1);
                    if (iA1 != 0) { block = 41; continue; }
                case 40:
                    block = 66; continue;
                case 41:
                    arg1 = "custom_ip_address";
                    arg3 = ((api.c4.a) arg4).p(arg3);
                    i1 = ((api.k0.d) self).s0(arg2, arg1, arg3);
                    block = 68; continue;
                case 42:
                    arg1 = "LanguageSpecificAdBlockingEnabled";
                    iA1 = ((api.java.lang.String) arg3).$equals(arg1);
                    if (iA1 != 0) { block = 44; continue; }
                case 43:
                    block = 66; continue;
                case 44:
                    arg1 = "language_specific_ad_blocking";
                    arg3 = ((api.c4.a) arg4).g(arg3);
                    i1 = ((api.k0.d) self).U(arg2, arg1, arg3);
                    block = 68; continue;
                case 45:
                    arg1 = "FirstPartyCookieValue";
                    iA1 = ((api.java.lang.String) arg3).$equals(arg1);
                    if (iA1 != 0) { block = 47; continue; }
                case 46:
                    block = 66; continue;
                case 47:
                    arg1 = "first_party_cookie_value";
                    arg3 = ((api.c4.a) arg4).b(arg3);
                    i1 = ((api.k0.d) self).g0(arg2, arg1, arg3);
                    block = 68; continue;
                case 48:
                    o0 = "AnnoyancesAndSocialFilters";
                    i0 = ((api.java.lang.String) arg3).$equals(o0);
                    if (i0 != 0) { block = 50; continue; }
                case 49:
                    block = 66; continue;
                case 50:
                    o0 = api.e4.d.$allocate();
                    o3 = "filters_list";
                    ((api.e4.d) o0).$init(o3);
                    i3 = 0;
                    o3 = null;
                    o0 = ((api.o4.b) arg2).n(o0, o3);
                    if (o0 == null) { block = 54; continue; }
                case 51:
                    o0 = api.e4.d.$allocate();
                    o4 = "filters_list_meta";
                    ((api.e4.d) o0).$init(o4);
                    o0 = ((api.o4.b) arg2).n(o0, o3);
                    if (o0 != null) { block = 53; continue; }
                case 52:
                    block = 54; continue;
                case 53:
                    arg4 = o3;
                case 54:
                    if (arg4 == null) { block = 32; continue; }
                case 55:
                    o0 = api.k0.d$r.e;
                    arg3 = ((api.c4.a) arg4).m(arg3, o0);
                    if (arg3 == null) { block = 32; continue; }
                case 56:
                    arg3 = api.f7.q.i0(arg3);
                    if (arg3 == null) { block = 32; continue; }
                case 57:
                    arg3 = api.f7.q.Z0(arg3);
                    if (arg3 == null) { block = 32; continue; }
                case 58:
                    ((api.k0.d) self).d0(arg1, arg2, arg3);
                    block = 68; continue;
                case 59:
                    arg1 = "CustomReferer";
                    iA1 = ((api.java.lang.String) arg3).$equals(arg1);
                    if (iA1 != 0) { block = 61; continue; }
                case 60:
                    block = 66; continue;
                case 61:
                    arg1 = "custom_referer";
                    arg3 = ((api.c4.a) arg4).p(arg3);
                    i1 = ((api.k0.d) self).s0(arg2, arg1, arg3);
                    block = 68; continue;
                case 62:
                    arg1 = "HideIpAddress";
                    iA1 = ((api.java.lang.String) arg3).$equals(arg1);
                    if (iA1 != 0) { block = 64; continue; }
                case 63:
                    block = 66; continue;
                case 64:
                    arg1 = "hide_ip_address";
                    arg3 = ((api.c4.a) arg4).g(arg3);
                    i1 = ((api.k0.d) self).U(arg2, arg1, arg3);
                    block = 68; continue;
                case 65:
                    arg1 = "SelfDestructingThirdPartyCookie";
                    iA1 = ((api.java.lang.String) arg3).$equals(arg1);
                    if (iA1 != 0) { block = 67; continue; }
                case 66:
                    block = 32; continue;
                case 67:
                    arg1 = "self_destructing_third_party_cookie";
                    arg3 = ((api.c4.a) arg4).g(arg3);
                    i1 = ((api.k0.d) self).U(arg2, arg1, arg3);
                case 68:
                    return i1;
            }
        }
    }

    /** c0(Lo4/b;Ljava/lang/String;Lc4/a;)Z */
    public static int c0(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.java.lang.String) arg2).$hashCode();
                    switch (i0) {
                        case -1935559206: block = 75; continue;
                        case -1781848486: block = 72; continue;
                        case -1642086086: block = 69; continue;
                        case -1567362140: block = 66; continue;
                        case -1545023773: block = 63; continue;
                        case -1375750985: block = 60; continue;
                        case -1008458900: block = 57; continue;
                        case -931911010: block = 54; continue;
                        case -808246413: block = 51; continue;
                        case -602295978: block = 48; continue;
                        case -455568495: block = 45; continue;
                        case 265752977: block = 42; continue;
                        case 613826002: block = 39; continue;
                        case 663372976: block = 31; continue;
                        case 1151390368: block = 28; continue;
                        case 1398631983: block = 25; continue;
                        case 1535316654: block = 22; continue;
                        case 1586123627: block = 14; continue;
                        case 1618153790: block = 11; continue;
                        case 1820748095: block = 8; continue;
                        case 1941215519: block = 5; continue;
                        case 2099496388: block = 2; continue;
                    }
                case 1:
                    block = 76; continue;
                case 2:
                    o0 = "ClientHelloSplitFragmentSize";
                    i0 = ((api.java.lang.String) arg2).$equals(o0);
                    if (i0 != 0) { block = 4; continue; }
                case 3:
                    block = 76; continue;
                case 4:
                    o0 = "client_hello_split_fragment_size";
                    arg2 = ((api.c4.a) arg3).b(arg2);
                    iA1 = ((api.k0.d) self).g0(arg1, o0, arg2);
                    block = 78; continue;
                case 5:
                    o0 = "HttpSplitFragmentEnabled";
                    i0 = ((api.java.lang.String) arg2).$equals(o0);
                    if (i0 != 0) { block = 7; continue; }
                case 6:
                    block = 76; continue;
                case 7:
                    o0 = "http_split_fragment_enabled";
                    arg2 = ((api.c4.a) arg3).g(arg2);
                    iA1 = ((api.k0.d) self).U(arg1, o0, arg2);
                    block = 78; continue;
                case 8:
                    o0 = "HttpSpaceJuggling";
                    i0 = ((api.java.lang.String) arg2).$equals(o0);
                    if (i0 != 0) { block = 10; continue; }
                case 9:
                    block = 76; continue;
                case 10:
                    o0 = "http_space_juggling";
                    arg2 = ((api.c4.a) arg3).g(arg2);
                    iA1 = ((api.k0.d) self).U(arg1, o0, arg2);
                    block = 78; continue;
                case 11:
                    o0 = "HideSearchQuery";
                    i0 = ((api.java.lang.String) arg2).$equals(o0);
                    if (i0 != 0) { block = 13; continue; }
                case 12:
                    block = 76; continue;
                case 13:
                    o0 = "hide_search_query";
                    arg2 = ((api.c4.a) arg3).g(arg2);
                    iA1 = ((api.k0.d) self).U(arg1, o0, arg2);
                    block = 78; continue;
                case 14:
                    o0 = "AllUserRules";
                    i0 = ((api.java.lang.String) arg2).$equals(o0);
                    if (i0 != 0) { block = 16; continue; }
                case 15:
                    block = 76; continue;
                case 16:
                    o0 = api.k0.d$s.e;
                    arg2 = ((api.c4.a) arg3).m(arg2, o0);
                    if (arg2 == null) { block = 20; continue; }
                case 17:
                    arg2 = api.f7.q.i0(arg2);
                    if (arg2 == null) { block = 20; continue; }
                case 18:
                    arg2 = api.f7.q.Z0(arg2);
                    if (arg2 == null) { block = 20; continue; }
                case 19:
                    block = 21; continue;
                case 20:
                    arg2 = api.f7.q.m();
                case 21:
                    arg2 = ((api.k0.d) self).z0(arg2);
                    arg3 = "all_user_filter_rules";
                    iA1 = ((api.k0.d) self).i0(arg1, arg3, arg2);
                    block = 78; continue;
                case 22:
                    o0 = "DisableThirdPartyRequestsAuthorization";
                    i0 = ((api.java.lang.String) arg2).$equals(o0);
                    if (i0 != 0) { block = 24; continue; }
                case 23:
                    block = 76; continue;
                case 24:
                    o0 = "disable_third_party_requests_authorization";
                    arg2 = ((api.c4.a) arg3).g(arg2);
                    iA1 = ((api.k0.d) self).U(arg1, o0, arg2);
                    block = 78; continue;
                case 25:
                    o0 = "SplitDelayMs";
                    i0 = ((api.java.lang.String) arg2).$equals(o0);
                    if (i0 != 0) { block = 27; continue; }
                case 26:
                    block = 76; continue;
                case 27:
                    o0 = "split_delay_ms";
                    arg2 = ((api.c4.a) arg3).b(arg2);
                    iA1 = ((api.k0.d) self).g0(arg1, o0, arg2);
                    block = 78; continue;
                case 28:
                    o0 = "SendDoNotTrackSignals";
                    i0 = ((api.java.lang.String) arg2).$equals(o0);
                    if (i0 != 0) { block = 30; continue; }
                case 29:
                    block = 76; continue;
                case 30:
                    o0 = "send_do_not_track_signals";
                    arg2 = ((api.c4.a) arg3).g(arg2);
                    iA1 = ((api.k0.d) self).U(arg1, o0, arg2);
                    block = 78; continue;
                case 31:
                    o0 = "DisabledUserRules";
                    i0 = ((api.java.lang.String) arg2).$equals(o0);
                    if (i0 != 0) { block = 33; continue; }
                case 32:
                    block = 76; continue;
                case 33:
                    o0 = api.k0.d$t.e;
                    arg2 = ((api.c4.a) arg3).m(arg2, o0);
                    if (arg2 == null) { block = 37; continue; }
                case 34:
                    arg2 = api.f7.q.i0(arg2);
                    if (arg2 == null) { block = 37; continue; }
                case 35:
                    arg2 = api.f7.q.Z0(arg2);
                    if (arg2 == null) { block = 37; continue; }
                case 36:
                    block = 38; continue;
                case 37:
                    arg2 = api.f7.q.m();
                case 38:
                    arg2 = ((api.k0.d) self).z0(arg2);
                    arg3 = "disabled_user_filter_rules";
                    iA1 = ((api.k0.d) self).i0(arg1, arg3, arg2);
                    block = 78; continue;
                case 39:
                    o0 = "DisableCacheForThirdPartyRequests";
                    i0 = ((api.java.lang.String) arg2).$equals(o0);
                    if (i0 != 0) { block = 41; continue; }
                case 40:
                    block = 76; continue;
                case 41:
                    o0 = "disable_cache_for_third_party_requests";
                    arg2 = ((api.c4.a) arg3).g(arg2);
                    iA1 = ((api.k0.d) self).U(arg1, o0, arg2);
                    block = 78; continue;
                case 42:
                    o0 = "AllAllowListRules";
                    i0 = ((api.java.lang.String) arg2).$equals(o0);
                    if (i0 != 0) { block = 44; continue; }
                case 43:
                    block = 76; continue;
                case 44:
                    o0 = "all_allow_list_rules";
                    arg2 = ((api.c4.a) arg3).p(arg2);
                    iA1 = ((api.k0.d) self).s0(arg1, o0, arg2);
                    block = 78; continue;
                case 45:
                    o0 = "UserFiltersEnabled";
                    i0 = ((api.java.lang.String) arg2).$equals(o0);
                    if (i0 != 0) { block = 47; continue; }
                case 46:
                    block = 76; continue;
                case 47:
                    o0 = "user_filter_enabled";
                    arg2 = ((api.c4.a) arg3).g(arg2);
                    iA1 = ((api.k0.d) self).U(arg1, o0, arg2);
                    block = 78; continue;
                case 48:
                    o0 = "RemoveXClientDataHeader";
                    i0 = ((api.java.lang.String) arg2).$equals(o0);
                    if (i0 != 0) { block = 50; continue; }
                case 49:
                    block = 76; continue;
                case 50:
                    o0 = "remove_x_client_data_header";
                    arg2 = ((api.c4.a) arg3).g(arg2);
                    iA1 = ((api.k0.d) self).U(arg1, o0, arg2);
                    block = 78; continue;
                case 51:
                    o0 = "BlockPushApi";
                    i0 = ((api.java.lang.String) arg2).$equals(o0);
                    if (i0 != 0) { block = 53; continue; }
                case 52:
                    block = 76; continue;
                case 53:
                    o0 = "block_push_api";
                    arg2 = ((api.c4.a) arg3).g(arg2);
                    iA1 = ((api.k0.d) self).U(arg1, o0, arg2);
                    block = 78; continue;
                case 54:
                    o0 = "ClientHelloSplitFragmentEnabled";
                    i0 = ((api.java.lang.String) arg2).$equals(o0);
                    if (i0 != 0) { block = 56; continue; }
                case 55:
                    block = 76; continue;
                case 56:
                    o0 = "client_hello_split_fragment_enabled";
                    arg2 = ((api.c4.a) arg3).g(arg2);
                    iA1 = ((api.k0.d) self).U(arg1, o0, arg2);
                    block = 78; continue;
                case 57:
                    o0 = "DisabledAllowListRules";
                    i0 = ((api.java.lang.String) arg2).$equals(o0);
                    if (i0 != 0) { block = 59; continue; }
                case 58:
                    block = 76; continue;
                case 59:
                    o0 = "disabled_allow_list_rules";
                    arg2 = ((api.c4.a) arg3).p(arg2);
                    iA1 = ((api.k0.d) self).s0(arg1, o0, arg2);
                    block = 78; continue;
                case 60:
                    o0 = "IncreaseFirstPacketSize";
                    i0 = ((api.java.lang.String) arg2).$equals(o0);
                    if (i0 != 0) { block = 62; continue; }
                case 61:
                    block = 76; continue;
                case 62:
                    o0 = "increase_first_packet_size";
                    arg2 = ((api.c4.a) arg3).g(arg2);
                    iA1 = ((api.k0.d) self).U(arg1, o0, arg2);
                    block = 78; continue;
                case 63:
                    o0 = "HttpSplitFragmentSize";
                    i0 = ((api.java.lang.String) arg2).$equals(o0);
                    if (i0 != 0) { block = 65; continue; }
                case 64:
                    block = 76; continue;
                case 65:
                    o0 = "http_split_fragment_size";
                    arg2 = ((api.c4.a) arg3).b(arg2);
                    iA1 = ((api.k0.d) self).g0(arg1, o0, arg2);
                    block = 78; continue;
                case 66:
                    o0 = "ProtectFromDpi";
                    i0 = ((api.java.lang.String) arg2).$equals(o0);
                    if (i0 != 0) { block = 68; continue; }
                case 67:
                    block = 76; continue;
                case 68:
                    o0 = "protect_from_dpi";
                    arg2 = ((api.c4.a) arg3).g(arg2);
                    iA1 = ((api.k0.d) self).U(arg1, o0, arg2);
                    block = 78; continue;
                case 69:
                    o0 = "BlockWebRtc";
                    i0 = ((api.java.lang.String) arg2).$equals(o0);
                    if (i0 != 0) { block = 71; continue; }
                case 70:
                    block = 76; continue;
                case 71:
                    o0 = "block_web_rtc";
                    arg2 = ((api.c4.a) arg3).g(arg2);
                    iA1 = ((api.k0.d) self).U(arg1, o0, arg2);
                    block = 78; continue;
                case 72:
                    o0 = "WriteHar";
                    i0 = ((api.java.lang.String) arg2).$equals(o0);
                    if (i0 != 0) { block = 74; continue; }
                case 73:
                    block = 76; continue;
                case 74:
                    o0 = "write_har";
                    arg2 = ((api.c4.a) arg3).g(arg2);
                    iA1 = ((api.k0.d) self).U(arg1, o0, arg2);
                    block = 78; continue;
                case 75:
                    o0 = "AllowListEnabled";
                    i0 = ((api.java.lang.String) arg2).$equals(o0);
                    if (i0 != 0) { block = 77; continue; }
                case 76:
                    iA1 = 0;
                    arg1 = null;
                    block = 78; continue;
                case 77:
                    o0 = "allow_list_enabled";
                    arg2 = ((api.c4.a) arg3).g(arg2);
                    iA1 = ((api.k0.d) self).U(arg1, o0, arg2);
                case 78:
                    return iA1;
            }
        }
    }

    /** d0(Ll4/c;Lo4/b;Ljava/util/List;)V */
    public static void d0(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null, o12 = null, o13 = null, o14 = null, o15 = null, o16 = null, o17 = null, o18 = null, o19 = null;
        int i1 = 0, i4 = 0, i6 = 0, i7 = 0, i9 = 0, i10 = 0, i11 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = self;
                    o1 = arg2;
                    o2 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o2).$init();
                    o3 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o3).$init();
                    o4 = api.java.util.HashMap.$allocate();
                    ((api.java.util.HashMap) o4).$init();
                    o5 = ((api.java.lang.Iterable) arg3).iterator();
                case 1:
                    i6 = ((api.java.util.Iterator) o5).hasNext();
                    i7 = 0;
                    o7 = null;
                    if (i6 == 0) { block = 16; continue; }
                case 2:
                    o6 = ((api.java.util.Iterator) o5).next();
                    o6 = bridge.Runtime.cast(o6, api.com.adguard.android.timevariance.timeline_type.N86.c.class);
                    o8 = ((api.com.adguard.android.timevariance.timeline_type.N86.c) o6).a();
                    if (o8 != null) { block = 4; continue; }
                case 3:
                    arg3 = o5;
                    block = 15; continue;
                case 4:
                    i9 = ((api.com.adguard.android.timevariance.timeline_type.N86.d) o8).f();
                    o9 = api.java.lang.Integer.valueOf(i9);
                    i10 = ((api.java.lang.Number) o9).intValue();
                    if (i10 <= 0) { block = 6; continue; }
                case 5:
                    o7 = o9;
                case 6:
                    if (o7 == null) { block = 3; continue; }
                case 7:
                    i10 = ((api.java.lang.Integer) o7).intValue();
                    i11 = ((api.com.adguard.android.timevariance.timeline_type.N86.d) o8).b();
                    o12 = ((api.com.adguard.android.timevariance.timeline_type.N86.d) o8).h();
                    if (o12 != null) { block = 9; continue; }
                case 8:
                    block = 3; continue;
                case 9:
                    o13 = ((api.com.adguard.android.timevariance.timeline_type.N86.d) o8).a();
                    o14 = ((api.com.adguard.android.timevariance.timeline_type.N86.d) o8).l();
                    o15 = ((api.com.adguard.android.timevariance.timeline_type.N86.d) o8).d();
                    if (o15 != null) { block = 11; continue; }
                case 10:
                    block = 3; continue;
                case 11:
                    o16 = ((api.com.adguard.android.timevariance.timeline_type.N86.d) o8).i();
                    o17 = ((api.com.adguard.android.timevariance.timeline_type.N86.d) o8).e();
                    o18 = ((api.com.adguard.android.timevariance.timeline_type.N86.d) o8).j();
                    o19 = ((api.com.adguard.android.timevariance.timeline_type.N86.d) o8).g();
                    o9 = ((api.com.adguard.android.timevariance.timeline_type.N86.d) o8).c();
                    if (o9 == null) { block = 3; continue; }
                case 12:
                    arg3 = o5;
                    o5 = ((api.com.adguard.android.timevariance.timeline_type.N86.d) o8).k();
                    if (o5 == null) { block = 15; continue; }
                case 13:
                    o1 = api.com.adguard.android.timevariance.timeline_type.N86.f.$allocate();
                    o0 = o9;
                    o9 = o1;
                    ((api.com.adguard.android.timevariance.timeline_type.N86.f) o9).$init(i10, i11, o12, o13, o14, o15, o16, o17, o18, o19);
                    ((api.java.util.ArrayList) o2).add(o1);
                    o1 = api.H1.i.$allocate();
                    ((api.H1.i) o1).$init(o7, o0, o5);
                    ((api.java.util.ArrayList) o3).add(o1);
                    o0 = ((api.com.adguard.android.timevariance.timeline_type.N86.c) o6).b();
                    if (o0 == null) { block = 15; continue; }
                case 14:
                    i1 = ((api.com.adguard.android.timevariance.timeline_type.N86.d) o8).f();
                    o1 = api.java.lang.Integer.valueOf(i1);
                    ((api.java.util.Map) o4).put(o1, o0);
                case 15:
                    o0 = self;
                    o1 = arg2;
                    o5 = arg3;
                    block = 1; continue;
                case 16:
                    o0 = ((api.java.util.Map) o4).entrySet();
                    o0 = ((api.java.util.Set) o0).iterator();
                case 17:
                    i1 = ((api.java.util.Iterator) o0).hasNext();
                    if (i1 == 0) { block = 19; continue; }
                case 18:
                    o1 = ((api.java.util.Iterator) o0).next();
                    o1 = bridge.Runtime.cast(o1, api.java.util.Map$Entry.class);
                    o4 = ((api.java.util.Map$Entry) o1).getKey();
                    o4 = bridge.Runtime.cast(o4, api.java.lang.Number.class);
                    i4 = ((api.java.lang.Number) o4).intValue();
                    o1 = ((api.java.util.Map$Entry) o1).getValue();
                    o1 = bridge.Runtime.cast(o1, api.java.lang.String.class);
                    o5 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o5).$init();
                    o6 = "/files/filters/filter_";
                    ((api.java.lang.StringBuilder) o5).append(o6);
                    ((api.java.lang.StringBuilder) o5).append(i4);
                    o4 = ".txt";
                    ((api.java.lang.StringBuilder) o5).append(o4);
                    o4 = ((api.java.lang.StringBuilder) o5).$toString();
                    o5 = self;
                    o6 = arg1;
                    ((api.k0.d) o5).Y(o6, o1, o4);
                    block = 17; continue;
                case 19:
                    o5 = self;
                    o0 = api.f7.q.Z0(o2);
                    o0 = api.x3.g.b(o0);
                    o0 = bridge.Runtime.cast(o0, api.java.util.List.class);
                    if (o0 == null) { block = 21; continue; }
                case 20:
                    o1 = api.a4.b.$allocate();
                    ((api.a4.b) o1).$init(o0);
                    block = 22; continue;
                case 21:
                    o1 = o7;
                case 22:
                    o0 = "filters_list";
                    o2 = arg2;
                    ((api.k0.d) o5).i0(o2, o0, o1);
                    o0 = api.f7.q.Z0(o3);
                    o0 = api.x3.g.b(o0);
                    o0 = bridge.Runtime.cast(o0, api.java.util.List.class);
                    if (o0 == null) { block = 24; continue; }
                case 23:
                    o7 = api.a4.b.$allocate();
                    ((api.a4.b) o7).$init(o0);
                case 24:
                    o0 = "filters_list_meta";
                    ((api.k0.d) o5).i0(o2, o0, o7);
                    return;
            }
        }
    }

    /** e0(Lo4/b;Ljava/lang/String;Lc4/a;)Z */
    public static int e0(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.java.lang.String) arg2).$hashCode();
                    i1 = 0;
                    o1 = null;
                    switch (i0) {
                        case -1632715263: block = 25; continue;
                        case -533922183: block = 22; continue;
                        case -140632378: block = 17; continue;
                        case 1721879490: block = 14; continue;
                        case 1826773631: block = 10; continue;
                        case 1845294900: block = 7; continue;
                        case 2078698892: block = 2; continue;
                    }
                case 1:
                    block = 27; continue;
                case 2:
                    o0 = "FirewallNotificationRules";
                    i0 = ((api.java.lang.String) arg2).$equals(o0);
                    if (i0 != 0) { block = 4; continue; }
                case 3:
                    block = 27; continue;
                case 4:
                    o0 = api.k0.d$v.e;
                    arg2 = ((api.c4.a) arg3).m(arg2, o0);
                    if (arg2 == null) { block = 27; continue; }
                case 5:
                    arg2 = api.f7.q.i0(arg2);
                    if (arg2 == null) { block = 27; continue; }
                case 6:
                    arg3 = api.a4.b.$allocate();
                    ((api.a4.b) arg3).$init(arg2);
                    arg2 = "firewall_notification_rules";
                    i1 = ((api.k0.d) self).i0(arg1, arg2, arg3);
                    block = 27; continue;
                case 7:
                    o0 = "FirewallCustomRuleEnabled";
                    i0 = ((api.java.lang.String) arg2).$equals(o0);
                    if (i0 != 0) { block = 9; continue; }
                case 8:
                    block = 27; continue;
                case 9:
                    o0 = "firewall_custom_rules_enabled";
                    arg2 = ((api.c4.a) arg3).g(arg2);
                    i1 = ((api.k0.d) self).U(arg1, o0, arg2);
                    block = 27; continue;
                case 10:
                    o0 = "FirewallGlobalRule";
                    i0 = ((api.java.lang.String) arg2).$equals(o0);
                    if (i0 != 0) { block = 12; continue; }
                case 11:
                    block = 27; continue;
                case 12:
                    o0 = api.H1.j.m;
                    arg2 = ((api.c4.a) arg3).q(arg2, o0);
                    arg2 = bridge.Runtime.cast(arg2, api.H1.j.class);
                    if (arg2 == null) { block = 27; continue; }
                case 13:
                    arg3 = "firewall_global_rule";
                    i1 = ((api.k0.d) self).i0(arg1, arg3, arg2);
                    block = 27; continue;
                case 14:
                    o0 = "FirewallGlobalRuleEnabled";
                    i0 = ((api.java.lang.String) arg2).$equals(o0);
                    if (i0 != 0) { block = 16; continue; }
                case 15:
                    block = 27; continue;
                case 16:
                    o0 = "firewall_global_rule_enabled";
                    arg2 = ((api.c4.a) arg3).g(arg2);
                    i1 = ((api.k0.d) self).U(arg1, o0, arg2);
                    block = 27; continue;
                case 17:
                    o0 = "FirewallCustomRules";
                    i0 = ((api.java.lang.String) arg2).$equals(o0);
                    if (i0 != 0) { block = 19; continue; }
                case 18:
                    block = 27; continue;
                case 19:
                    o0 = api.k0.d$u.e;
                    arg2 = ((api.c4.a) arg3).m(arg2, o0);
                    if (arg2 == null) { block = 27; continue; }
                case 20:
                    arg2 = api.f7.q.i0(arg2);
                    if (arg2 == null) { block = 27; continue; }
                case 21:
                    arg3 = api.a4.b.$allocate();
                    ((api.a4.b) arg3).$init(arg2);
                    arg2 = "firewall_custom_rules";
                    i1 = ((api.k0.d) self).i0(arg1, arg2, arg3);
                    block = 27; continue;
                case 22:
                    o0 = "FirewallNotificationsEnabled";
                    i0 = ((api.java.lang.String) arg2).$equals(o0);
                    if (i0 != 0) { block = 24; continue; }
                case 23:
                    block = 27; continue;
                case 24:
                    o0 = "firewall_notifications_enabled";
                    arg2 = ((api.c4.a) arg3).g(arg2);
                    i1 = ((api.k0.d) self).U(arg1, o0, arg2);
                    block = 27; continue;
                case 25:
                    o0 = "FirewallEnabled";
                    i0 = ((api.java.lang.String) arg2).$equals(o0);
                    if (i0 == 0) { block = 27; continue; }
                case 26:
                    o0 = "firewall_enabled";
                    arg2 = ((api.c4.a) arg3).g(arg2);
                    i1 = ((api.k0.d) self).U(arg1, o0, arg2);
                case 27:
                    return i1;
            }
        }
    }

    /** f0(Lo4/b;Ljava/lang/String;Lc4/a;)Z */
    public static int f0(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0, iA2 = 0, iA3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.java.lang.String) arg2).$hashCode();
                    i1 = 0;
                    o1 = null;
                    switch (i0) {
                        case -2093848306: block = 71; continue;
                        case -2065320196: block = 66; continue;
                        case -1891643749: block = 61; continue;
                        case -1840795798: block = 58; continue;
                        case -1620724894: block = 53; continue;
                        case -1564895680: block = 48; continue;
                        case -1437312914: block = 43; continue;
                        case -1235221214: block = 40; continue;
                        case -1232157973: block = 35; continue;
                        case -770747638: block = 32; continue;
                        case -522746526: block = 29; continue;
                        case -57110646: block = 24; continue;
                        case 307888925: block = 21; continue;
                        case 328948993: block = 18; continue;
                        case 707706526: block = 13; continue;
                        case 1372288743: block = 10; continue;
                        case 1665844174: block = 5; continue;
                        case 2052184229: block = 2; continue;
                    }
                case 1:
                    block = 79; continue;
                case 2:
                    o0 = "HttpsAllowListEnabled";
                    i0 = ((api.java.lang.String) arg2).$equals(o0);
                    if (i0 != 0) { block = 4; continue; }
                case 3:
                    block = 79; continue;
                case 4:
                    o0 = "https_allow_list_enabled";
                    arg2 = ((api.c4.a) arg3).g(arg2);
                    i1 = ((api.k0.d) self).U(arg1, o0, arg2);
                    block = 79; continue;
                case 5:
                    o0 = "DisabledHttpsAllowlistDefaultRules";
                    i0 = ((api.java.lang.String) arg2).$equals(o0);
                    if (i0 != 0) { block = 7; continue; }
                case 6:
                    block = 79; continue;
                case 7:
                    o0 = api.k0.d$E.e;
                    arg2 = ((api.c4.a) arg3).m(arg2, o0);
                    if (arg2 == null) { block = 79; continue; }
                case 8:
                    arg2 = api.f7.q.i0(arg2);
                    if (arg2 == null) { block = 79; continue; }
                case 9:
                    arg3 = "disabled_https_allow_list_default_rules";
                    arg2 = ((api.k0.d) self).z0(arg2);
                    i1 = ((api.k0.d) self).i0(arg1, arg3, arg2);
                    block = 79; continue;
                case 10:
                    o0 = "EnableEch";
                    i0 = ((api.java.lang.String) arg2).$equals(o0);
                    if (i0 != 0) { block = 12; continue; }
                case 11:
                    block = 79; continue;
                case 12:
                    o0 = "enable_ech";
                    arg2 = ((api.c4.a) arg3).g(arg2);
                    i1 = ((api.k0.d) self).U(arg1, o0, arg2);
                    block = 79; continue;
                case 13:
                    o0 = "ExcludedSubdomainsHttpsBlocklistRules";
                    i0 = ((api.java.lang.String) arg2).$equals(o0);
                    if (i0 != 0) { block = 15; continue; }
                case 14:
                    block = 79; continue;
                case 15:
                    o0 = api.k0.d$A.e;
                    arg2 = ((api.c4.a) arg3).m(arg2, o0);
                    if (arg2 == null) { block = 79; continue; }
                case 16:
                    arg2 = api.f7.q.i0(arg2);
                    if (arg2 == null) { block = 79; continue; }
                case 17:
                    arg3 = "excluded_subdomains_https_block_list_rules";
                    arg2 = ((api.k0.d) self).z0(arg2);
                    i1 = ((api.k0.d) self).i0(arg1, arg3, arg2);
                    block = 79; continue;
                case 18:
                    o0 = "HttpsBlocklistEnabled";
                    i0 = ((api.java.lang.String) arg2).$equals(o0);
                    if (i0 != 0) { block = 20; continue; }
                case 19:
                    block = 79; continue;
                case 20:
                    o0 = "https_block_list_enabled";
                    arg2 = ((api.c4.a) arg3).g(arg2);
                    i1 = ((api.k0.d) self).U(arg1, o0, arg2);
                    block = 79; continue;
                case 21:
                    o0 = "HttpsFilterWithEvCertificate";
                    i0 = ((api.java.lang.String) arg2).$equals(o0);
                    if (i0 != 0) { block = 23; continue; }
                case 22:
                    block = 79; continue;
                case 23:
                    o0 = "filter_with_ev_certificate";
                    arg2 = ((api.c4.a) arg3).g(arg2);
                    i1 = ((api.k0.d) self).U(arg1, o0, arg2);
                    block = 79; continue;
                case 24:
                    o0 = "HttpsAllowlistCustomRules";
                    i0 = ((api.java.lang.String) arg2).$equals(o0);
                    if (i0 != 0) { block = 26; continue; }
                case 25:
                    block = 79; continue;
                case 26:
                    o0 = api.k0.d$w.e;
                    arg2 = ((api.c4.a) arg3).m(arg2, o0);
                    if (arg2 == null) { block = 79; continue; }
                case 27:
                    arg2 = api.f7.q.i0(arg2);
                    if (arg2 == null) { block = 79; continue; }
                case 28:
                    arg3 = "https_allow_list_custom_rules";
                    arg2 = ((api.k0.d) self).z0(arg2);
                    i1 = ((api.k0.d) self).i0(arg1, arg3, arg2);
                    block = 79; continue;
                case 29:
                    o0 = "HttpsFilteringEnabled";
                    i0 = ((api.java.lang.String) arg2).$equals(o0);
                    if (i0 != 0) { block = 31; continue; }
                case 30:
                    block = 79; continue;
                case 31:
                    o0 = "https_filtering_enabled";
                    arg2 = ((api.c4.a) arg3).g(arg2);
                    i1 = ((api.k0.d) self).U(arg1, o0, arg2);
                    block = 79; continue;
                case 32:
                    o0 = "OcspCheckEnabled";
                    i0 = ((api.java.lang.String) arg2).$equals(o0);
                    if (i0 != 0) { block = 34; continue; }
                case 33:
                    block = 79; continue;
                case 34:
                    o0 = "enable_ocsp";
                    arg2 = ((api.c4.a) arg3).g(arg2);
                    i1 = ((api.k0.d) self).U(arg1, o0, arg2);
                    block = 79; continue;
                case 35:
                    o0 = "DeletedHttpsAllowlistDefaultRules";
                    i0 = ((api.java.lang.String) arg2).$equals(o0);
                    if (i0 != 0) { block = 37; continue; }
                case 36:
                    block = 79; continue;
                case 37:
                    o0 = api.k0.d$D.e;
                    arg2 = ((api.c4.a) arg3).m(arg2, o0);
                    if (arg2 == null) { block = 79; continue; }
                case 38:
                    arg2 = api.f7.q.i0(arg2);
                    if (arg2 == null) { block = 79; continue; }
                case 39:
                    arg3 = "deleted_https_allow_list_default_rules";
                    arg2 = ((api.k0.d) self).z0(arg2);
                    i1 = ((api.k0.d) self).i0(arg1, arg3, arg2);
                    block = 79; continue;
                case 40:
                    o0 = "Http3FilteringEnabled";
                    i0 = ((api.java.lang.String) arg2).$equals(o0);
                    if (i0 != 0) { block = 42; continue; }
                case 41:
                    block = 79; continue;
                case 42:
                    o0 = "http_3_filtering_enabled";
                    arg2 = ((api.c4.a) arg3).g(arg2);
                    i1 = ((api.k0.d) self).U(arg1, o0, arg2);
                    block = 79; continue;
                case 43:
                    o0 = "DisabledHttpsAllowlistCustomRules";
                    i0 = ((api.java.lang.String) arg2).$equals(o0);
                    if (i0 != 0) { block = 45; continue; }
                case 44:
                    block = 79; continue;
                case 45:
                    o0 = api.k0.d$x.e;
                    arg2 = ((api.c4.a) arg3).m(arg2, o0);
                    if (arg2 == null) { block = 79; continue; }
                case 46:
                    arg2 = api.f7.q.i0(arg2);
                    if (arg2 == null) { block = 79; continue; }
                case 47:
                    arg3 = "disabled_https_allow_list_custom_rules";
                    arg2 = ((api.k0.d) self).z0(arg2);
                    i1 = ((api.k0.d) self).i0(arg1, arg3, arg2);
                    block = 79; continue;
                case 48:
                    o0 = "HttpsBlockList";
                    i0 = ((api.java.lang.String) arg2).$equals(o0);
                    if (i0 != 0) { block = 50; continue; }
                case 49:
                    block = 79; continue;
                case 50:
                    o0 = api.k0.d$C.e;
                    arg2 = ((api.c4.a) arg3).m(arg2, o0);
                    if (arg2 == null) { block = 79; continue; }
                case 51:
                    arg2 = api.f7.q.i0(arg2);
                    if (arg2 == null) { block = 79; continue; }
                case 52:
                    arg3 = "https_block_list";
                    arg2 = ((api.k0.d) self).z0(arg2);
                    i1 = ((api.k0.d) self).i0(arg1, arg3, arg2);
                    block = 79; continue;
                case 53:
                    o0 = "ExcludedSubdomainsHttpsAllowlistRules";
                    i0 = ((api.java.lang.String) arg2).$equals(o0);
                    if (i0 != 0) { block = 55; continue; }
                case 54:
                    block = 79; continue;
                case 55:
                    o0 = api.k0.d$z.e;
                    arg2 = ((api.c4.a) arg3).m(arg2, o0);
                    if (arg2 == null) { block = 79; continue; }
                case 56:
                    arg2 = api.f7.q.i0(arg2);
                    if (arg2 == null) { block = 79; continue; }
                case 57:
                    arg3 = "excluded_subdomains_https_allow_list_rules";
                    arg2 = ((api.k0.d) self).z0(arg2);
                    i1 = ((api.k0.d) self).i0(arg1, arg3, arg2);
                    block = 79; continue;
                case 58:
                    o0 = "RedirectDnsOverHttps";
                    i0 = ((api.java.lang.String) arg2).$equals(o0);
                    if (i0 != 0) { block = 60; continue; }
                case 59:
                    block = 79; continue;
                case 60:
                    o0 = "redirect_dns_over_https";
                    arg2 = ((api.c4.a) arg3).g(arg2);
                    i1 = ((api.k0.d) self).U(arg1, o0, arg2);
                    block = 79; continue;
                case 61:
                    o0 = "DisabledHttpsBlocklistRules";
                    i0 = ((api.java.lang.String) arg2).$equals(o0);
                    if (i0 != 0) { block = 63; continue; }
                case 62:
                    block = 79; continue;
                case 63:
                    o0 = api.k0.d$y.e;
                    arg2 = ((api.c4.a) arg3).m(arg2, o0);
                    if (arg2 == null) { block = 79; continue; }
                case 64:
                    arg2 = api.f7.q.i0(arg2);
                    if (arg2 == null) { block = 79; continue; }
                case 65:
                    arg3 = "disabled_https_block_list_rules";
                    arg2 = ((api.k0.d) self).z0(arg2);
                    i1 = ((api.k0.d) self).i0(arg1, arg3, arg2);
                    block = 79; continue;
                case 66:
                    o0 = "HttpsAllowList";
                    i0 = ((api.java.lang.String) arg2).$equals(o0);
                    if (i0 != 0) { block = 68; continue; }
                case 67:
                    block = 79; continue;
                case 68:
                    o0 = api.k0.d$B.e;
                    arg2 = ((api.c4.a) arg3).m(arg2, o0);
                    if (arg2 == null) { block = 79; continue; }
                case 69:
                    arg2 = api.f7.q.i0(arg2);
                    if (arg2 == null) { block = 79; continue; }
                case 70:
                    arg3 = "https_allow_list";
                    arg2 = ((api.k0.d) self).z0(arg2);
                    i1 = ((api.k0.d) self).i0(arg1, arg3, arg2);
                    block = 79; continue;
                case 71:
                    o0 = "HttpsMode";
                    i0 = ((api.java.lang.String) arg2).$equals(o0);
                    if (i0 != 0) { block = 73; continue; }
                case 72:
                    block = 79; continue;
                case 73:
                    arg2 = ((api.c4.a) arg3).p(arg2);
                    iA3 = (arg2 instanceof api.java.lang.String ? 1 : 0);
                    if (iA3 == 0) { block = 79; continue; }
                case 74:
                    arg2 = ((api.k0.d) self).L(arg2);
                    if (arg2 == null) { block = 76; continue; }
                case 75:
                    iA2 = ((api.H1.l) arg2).getCode();
                    arg2 = api.java.lang.Integer.valueOf(iA2);
                    block = 77; continue;
                case 76:
                    iA2 = 0;
                    arg2 = null;
                case 77:
                    if (arg2 == null) { block = 79; continue; }
                case 78:
                    arg3 = api.e4.d.$allocate();
                    o0 = "https_filtering_mode";
                    ((api.e4.d) arg3).$init(o0);
                    ((api.o4.b) arg1).t(arg3, arg2);
                    i1 = ((api.o4.b) arg1).l(arg3);
                case 79:
                    return i1;
            }
        }
    }

    /** g0(Lo4/b;Ljava/lang/String;Ljava/lang/Integer;)Z */
    public static int g0(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null;
        int iA1 = 0;
        o0 = api.e4.d.$allocate();
        ((api.e4.d) o0).$init(arg2);
        ((api.o4.b) arg1).t(o0, arg3);
        iA1 = ((api.o4.b) arg1).l(o0);
        return iA1;
    }

    /** h0(Lo4/b;Ljava/lang/String;Lc4/a;)Z */
    public static int h0(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "IntegrationEnabled";
                    i0 = api.kotlin.jvm.internal.p.b(arg2, o0);
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    o0 = "integration_enabled";
                    arg2 = ((api.c4.a) arg3).g(arg2);
                    iA1 = ((api.k0.d) self).U(arg1, o0, arg2);
                    block = 3; continue;
                case 2:
                    iA1 = 0;
                    arg1 = null;
                case 3:
                    return iA1;
            }
        }
    }

    /** i0(Lo4/b;Ljava/lang/String;LX3/b;)Z */
    public static int i0(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null;
        int iA1 = 0;
        o0 = api.e4.d.$allocate();
        ((api.e4.d) o0).$init(arg2);
        arg2 = api.k0.d$F.$allocate();
        ((api.k0.d$F) arg2).$init(self);
        ((api.o4.b) arg1).i(o0, arg3, arg2);
        iA1 = ((api.o4.b) arg1).l(o0);
        return iA1;
    }

    /** j0(Lo4/b;Ljava/lang/String;Lc4/a;)Z */
    public static int j0(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "LicenseKey";
                    i0 = api.kotlin.jvm.internal.p.b(arg2, o0);
                    if (i0 == 0) { block = 4; continue; }
                case 1:
                    arg2 = ((api.c4.a) arg3).p(arg2);
                    if (arg2 == null) { block = 3; continue; }
                case 2:
                    arg3 = api.H1.u.$allocate();
                    ((api.H1.u) arg3).$init(arg2);
                    arg2 = "plus_cached_state";
                    ((api.k0.d) self).i0(arg1, arg2, arg3);
                case 3:
                    iA1 = 1;
                    block = 5; continue;
                case 4:
                    iA1 = 0;
                    arg1 = null;
                case 5:
                    return iA1;
            }
        }
    }

    /** l(Lk0/d;)LX3/c; */
    public static Object l(Object arg1) throws Throwable {
        arg1 = ((api.k0.d) arg1).k;
        return arg1;
    }

    /** l0(Lo4/b;Ljava/lang/String;Ljava/lang/Long;)Z */
    public static int l0(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null;
        int iA1 = 0;
        o0 = api.e4.d.$allocate();
        ((api.e4.d) o0).$init(arg2);
        ((api.o4.b) arg1).b(o0, arg3);
        iA1 = ((api.o4.b) arg1).l(o0);
        return iA1;
    }

    /** m(Lk0/d;Lo4/b;Ljava/lang/String;Lc4/a;)Z */
    public static int m(Object arg1, Object arg2, Object arg3, Object arg4) throws Throwable {
        int iA0 = 0;
        iA0 = ((api.k0.d) arg1).T(arg2, arg3, arg4);
        return iA0;
    }

    /** m0(Lo4/b;Ljava/lang/String;Lc4/a;)Z */
    public static int m0(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.java.lang.String) arg2).$hashCode();
                    i1 = 0;
                    o1 = null;
                    switch (i0) {
                        case -1870776082: block = 18; continue;
                        case -1813543654: block = 13; continue;
                        case -1024398301: block = 10; continue;
                        case -531851740: block = 5; continue;
                        case -485306993: block = 2; continue;
                    }
                case 1:
                    block = 21; continue;
                case 2:
                    o0 = "OutboundProxyAllowToFilterDnsRequests";
                    i0 = ((api.java.lang.String) arg2).$equals(o0);
                    if (i0 != 0) { block = 4; continue; }
                case 3:
                    block = 21; continue;
                case 4:
                    o0 = "outbound_proxy_allow_to_filter_dns_requests";
                    arg2 = ((api.c4.a) arg3).g(arg2);
                    i1 = ((api.k0.d) self).U(arg1, o0, arg2);
                    block = 21; continue;
                case 5:
                    o0 = "OutboundProxyPermissionsList";
                    i0 = ((api.java.lang.String) arg2).$equals(o0);
                    if (i0 != 0) { block = 7; continue; }
                case 6:
                    block = 21; continue;
                case 7:
                    o0 = api.k0.d$H.e;
                    arg2 = ((api.c4.a) arg3).m(arg2, o0);
                    if (arg2 == null) { block = 21; continue; }
                case 8:
                    arg2 = api.f7.q.i0(arg2);
                    if (arg2 == null) { block = 21; continue; }
                case 9:
                    arg3 = api.a4.b.$allocate();
                    ((api.a4.b) arg3).$init(arg2);
                    arg2 = "outbound_proxy_permissions_list";
                    i1 = ((api.k0.d) self).i0(arg1, arg2, arg3);
                    block = 21; continue;
                case 10:
                    o0 = "OutboundProxyEnabled";
                    i0 = ((api.java.lang.String) arg2).$equals(o0);
                    if (i0 != 0) { block = 12; continue; }
                case 11:
                    block = 21; continue;
                case 12:
                    o0 = "outbound_proxy_enabled";
                    arg2 = ((api.c4.a) arg3).g(arg2);
                    i1 = ((api.k0.d) self).U(arg1, o0, arg2);
                    block = 21; continue;
                case 13:
                    o0 = "OutboundProxiesList";
                    i0 = ((api.java.lang.String) arg2).$equals(o0);
                    if (i0 != 0) { block = 15; continue; }
                case 14:
                    block = 21; continue;
                case 15:
                    o0 = api.k0.d$G.e;
                    arg2 = ((api.c4.a) arg3).m(arg2, o0);
                    if (arg2 == null) { block = 21; continue; }
                case 16:
                    arg2 = api.f7.q.i0(arg2);
                    if (arg2 == null) { block = 21; continue; }
                case 17:
                    arg3 = api.a4.b.$allocate();
                    ((api.a4.b) arg3).$init(arg2);
                    arg2 = "proxies";
                    i1 = ((api.k0.d) self).i0(arg1, arg2, arg3);
                    block = 21; continue;
                case 18:
                    o0 = "SelectedProxyId";
                    i0 = ((api.java.lang.String) arg2).$equals(o0);
                    if (i0 != 0) { block = 20; continue; }
                case 19:
                    block = 21; continue;
                case 20:
                    o0 = "selected_proxy_id";
                    arg2 = ((api.c4.a) arg3).b(arg2);
                    i1 = ((api.k0.d) self).g0(arg1, o0, arg2);
                case 21:
                    return i1;
            }
        }
    }

    /** n(Lk0/d;Lo4/b;Ljava/lang/String;Lc4/a;)Z */
    public static int n(Object arg1, Object arg2, Object arg3, Object arg4) throws Throwable {
        int iA0 = 0;
        iA0 = ((api.k0.d) arg1).V(arg2, arg3, arg4);
        return iA0;
    }

    /** o(Lk0/d;Ll4/c;Lo4/b;Ljava/lang/String;Lc4/a;)Z */
    public static int o(Object arg1, Object arg2, Object arg3, Object arg4, Object arg5) throws Throwable {
        int iA0 = 0;
        iA0 = ((api.k0.d) arg1).X(arg2, arg3, arg4, arg5);
        return iA0;
    }

    /** p(Lk0/d;Lo4/b;Ljava/lang/String;Lc4/a;)Z */
    public static int p(Object arg1, Object arg2, Object arg3, Object arg4) throws Throwable {
        int iA0 = 0;
        iA0 = ((api.k0.d) arg1).Z(arg2, arg3, arg4);
        return iA0;
    }

    /** p0(Lo4/b;Ljava/lang/String;Lc4/a;)Z */
    public static int p0(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0, iA2 = 0, iA3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.java.lang.String) arg2).$hashCode();
                    i1 = 0;
                    o1 = null;
                    switch (i0) {
                        case -2012585053: block = 54; continue;
                        case -1909420932: block = 51; continue;
                        case -1672698893: block = 48; continue;
                        case -1655354125: block = 45; continue;
                        case -1478161482: block = 42; continue;
                        case -1207528711: block = 39; continue;
                        case -831741496: block = 36; continue;
                        case -459334018: block = 33; continue;
                        case -430185623: block = 25; continue;
                        case -260249097: block = 22; continue;
                        case 567478651: block = 19; continue;
                        case 629623186: block = 16; continue;
                        case 1162838826: block = 13; continue;
                        case 1351807813: block = 10; continue;
                        case 1527844847: block = 7; continue;
                        case 1823484631: block = 2; continue;
                    }
                case 1:
                    block = 57; continue;
                case 2:
                    o0 = "PortRanges";
                    i0 = ((api.java.lang.String) arg2).$equals(o0);
                    if (i0 != 0) { block = 4; continue; }
                case 3:
                    block = 57; continue;
                case 4:
                    o0 = api.k0.d$K.e;
                    arg2 = ((api.c4.a) arg3).m(arg2, o0);
                    if (arg2 == null) { block = 57; continue; }
                case 5:
                    arg2 = api.f7.q.i0(arg2);
                    if (arg2 == null) { block = 57; continue; }
                case 6:
                    arg3 = api.a4.b.$allocate();
                    ((api.a4.b) arg3).$init(arg2);
                    arg2 = "port_ranges";
                    i1 = ((api.k0.d) self).i0(arg1, arg2, arg3);
                    block = 57; continue;
                case 7:
                    o0 = "ProxyPort";
                    i0 = ((api.java.lang.String) arg2).$equals(o0);
                    if (i0 != 0) { block = 9; continue; }
                case 8:
                    block = 57; continue;
                case 9:
                    o0 = "proxy_port";
                    arg2 = ((api.c4.a) arg3).b(arg2);
                    i1 = ((api.k0.d) self).g0(arg1, o0, arg2);
                    block = 57; continue;
                case 10:
                    o0 = "TcpKeepAliveTimeoutSeconds";
                    i0 = ((api.java.lang.String) arg2).$equals(o0);
                    if (i0 != 0) { block = 12; continue; }
                case 11:
                    block = 57; continue;
                case 12:
                    o0 = "tcp_keep_alive_timeout_seconds";
                    arg2 = ((api.c4.a) arg3).b(arg2);
                    i1 = ((api.k0.d) self).g0(arg1, o0, arg2);
                    block = 57; continue;
                case 13:
                    o0 = "TcpKeepAliveProbes";
                    i0 = ((api.java.lang.String) arg2).$equals(o0);
                    if (i0 != 0) { block = 15; continue; }
                case 14:
                    block = 57; continue;
                case 15:
                    o0 = "tcp_keep_alive_probes";
                    arg2 = ((api.c4.a) arg3).g(arg2);
                    i1 = ((api.k0.d) self).U(arg1, o0, arg2);
                    block = 57; continue;
                case 16:
                    o0 = "VpnRevocationRecoveryRescheduleDelay";
                    i0 = ((api.java.lang.String) arg2).$equals(o0);
                    if (i0 != 0) { block = 18; continue; }
                case 17:
                    block = 57; continue;
                case 18:
                    o0 = "vpn_revocation_recovery_reschedule_delay";
                    arg2 = ((api.c4.a) arg3).a(arg2);
                    i1 = ((api.k0.d) self).l0(arg1, o0, arg2);
                    block = 57; continue;
                case 19:
                    o0 = "ExcludedIPv6Routes";
                    i0 = ((api.java.lang.String) arg2).$equals(o0);
                    if (i0 != 0) { block = 21; continue; }
                case 20:
                    block = 57; continue;
                case 21:
                    o0 = "excluded_ipv6_routes";
                    arg2 = ((api.c4.a) arg3).p(arg2);
                    i1 = ((api.k0.d) self).s0(arg1, o0, arg2);
                    block = 57; continue;
                case 22:
                    o0 = "TcpKeepAliveIdleTimeSeconds";
                    i0 = ((api.java.lang.String) arg2).$equals(o0);
                    if (i0 != 0) { block = 24; continue; }
                case 23:
                    block = 57; continue;
                case 24:
                    o0 = "tcp_keep_alive_idle_time_seconds";
                    arg2 = ((api.c4.a) arg3).b(arg2);
                    i1 = ((api.k0.d) self).g0(arg1, o0, arg2);
                    block = 57; continue;
                case 25:
                    o0 = "RoutingMode";
                    i0 = ((api.java.lang.String) arg2).$equals(o0);
                    if (i0 != 0) { block = 27; continue; }
                case 26:
                    block = 57; continue;
                case 27:
                    arg2 = ((api.c4.a) arg3).p(arg2);
                    iA3 = (arg2 instanceof api.java.lang.String ? 1 : 0);
                    if (iA3 == 0) { block = 57; continue; }
                case 28:
                    arg2 = ((api.k0.d) self).O(arg2);
                    if (arg2 == null) { block = 30; continue; }
                case 29:
                    iA2 = ((api.H1.w) arg2).getCode();
                    arg2 = api.java.lang.Integer.valueOf(iA2);
                    block = 31; continue;
                case 30:
                    iA2 = 0;
                    arg2 = null;
                case 31:
                    if (arg2 == null) { block = 57; continue; }
                case 32:
                    arg3 = api.e4.d.$allocate();
                    o0 = "routing_mode";
                    ((api.e4.d) arg3).$init(o0);
                    ((api.o4.b) arg1).t(arg3, arg2);
                    i1 = ((api.o4.b) arg1).l(arg3);
                    block = 57; continue;
                case 33:
                    o0 = "IPv6FilteringEnabled";
                    i0 = ((api.java.lang.String) arg2).$equals(o0);
                    if (i0 != 0) { block = 35; continue; }
                case 34:
                    block = 57; continue;
                case 35:
                    o0 = "ipv6_filtering_enabled";
                    arg2 = ((api.c4.a) arg3).g(arg2);
                    i1 = ((api.k0.d) self).U(arg1, o0, arg2);
                    block = 57; continue;
                case 36:
                    o0 = "RemovedHtmlLogEnabled";
                    i0 = ((api.java.lang.String) arg2).$equals(o0);
                    if (i0 != 0) { block = 38; continue; }
                case 37:
                    block = 57; continue;
                case 38:
                    o0 = "removed_html_log_enabled";
                    arg2 = ((api.c4.a) arg3).g(arg2);
                    i1 = ((api.k0.d) self).U(arg1, o0, arg2);
                    block = 57; continue;
                case 39:
                    o0 = "ExcludedIPv4Routes";
                    i0 = ((api.java.lang.String) arg2).$equals(o0);
                    if (i0 != 0) { block = 41; continue; }
                case 40:
                    block = 57; continue;
                case 41:
                    o0 = "excluded_ipv4_routes";
                    arg2 = ((api.c4.a) arg3).p(arg2);
                    i1 = ((api.k0.d) self).s0(arg1, o0, arg2);
                    block = 57; continue;
                case 42:
                    o0 = "ScriptletsDebuggingEnabled";
                    i0 = ((api.java.lang.String) arg2).$equals(o0);
                    if (i0 != 0) { block = 44; continue; }
                case 43:
                    block = 57; continue;
                case 44:
                    o0 = "scriptlets_debugging_enabled";
                    arg2 = ((api.c4.a) arg3).g(arg2);
                    i1 = ((api.k0.d) self).U(arg1, o0, arg2);
                    block = 57; continue;
                case 45:
                    o0 = "ReconfigureAutoProxyOnNetworkChange";
                    i0 = ((api.java.lang.String) arg2).$equals(o0);
                    if (i0 != 0) { block = 47; continue; }
                case 46:
                    block = 57; continue;
                case 47:
                    o0 = "reconfigure_auto_proxy";
                    arg2 = ((api.c4.a) arg3).g(arg2);
                    i1 = ((api.k0.d) self).U(arg1, o0, arg2);
                    block = 57; continue;
                case 48:
                    o0 = "QuicBypassPackages";
                    i0 = ((api.java.lang.String) arg2).$equals(o0);
                    if (i0 != 0) { block = 50; continue; }
                case 49:
                    block = 57; continue;
                case 50:
                    o0 = "quic_bypass_packages";
                    arg2 = ((api.c4.a) arg3).p(arg2);
                    i1 = ((api.k0.d) self).s0(arg1, o0, arg2);
                    block = 57; continue;
                case 51:
                    o0 = "VpnRevocationRecoveryDelay";
                    i0 = ((api.java.lang.String) arg2).$equals(o0);
                    if (i0 != 0) { block = 53; continue; }
                case 52:
                    block = 57; continue;
                case 53:
                    o0 = "vpn_revocation_recovery_delay";
                    arg2 = ((api.c4.a) arg3).a(arg2);
                    i1 = ((api.k0.d) self).l0(arg1, o0, arg2);
                    block = 57; continue;
                case 54:
                    o0 = "ExcludedPackagesAndUids";
                    i0 = ((api.java.lang.String) arg2).$equals(o0);
                    if (i0 != 0) { block = 56; continue; }
                case 55:
                    block = 57; continue;
                case 56:
                    o0 = "excluded_packages_and_uids";
                    arg2 = ((api.c4.a) arg3).p(arg2);
                    i1 = ((api.k0.d) self).s0(arg1, o0, arg2);
                case 57:
                    return i1;
            }
        }
    }

    /** q(Lk0/d;Ll4/c;Lo4/b;Ljava/lang/String;Lc4/a;)Z */
    public static int q(Object arg1, Object arg2, Object arg3, Object arg4, Object arg5) throws Throwable {
        int iA0 = 0;
        iA0 = ((api.k0.d) arg1).a0(arg2, arg3, arg4, arg5);
        return iA0;
    }

    /** q0(Lo4/b;Ljava/lang/String;Lc4/a;)Z */
    public static int q0(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "DetectSamsungPayEnabled";
                    i0 = api.kotlin.jvm.internal.p.b(arg2, o0);
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    o0 = "enable_samsung_pay_detection";
                    arg2 = ((api.c4.a) arg3).g(arg2);
                    iA1 = ((api.k0.d) self).U(arg1, o0, arg2);
                    block = 3; continue;
                case 2:
                    iA1 = 0;
                    arg1 = null;
                case 3:
                    return iA1;
            }
        }
    }

    /** r(Lk0/d;Lo4/b;Ljava/lang/String;Lc4/a;)Z */
    public static int r(Object arg1, Object arg2, Object arg3, Object arg4) throws Throwable {
        int iA0 = 0;
        iA0 = ((api.k0.d) arg1).e0(arg2, arg3, arg4);
        return iA0;
    }

    /** r0(Lo4/b;Ljava/lang/String;Lc4/a;)Z */
    public static int r0(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0, i2 = 0, iA2 = 0, iA3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.java.lang.String) arg2).$hashCode();
                    i1 = 0;
                    o1 = null;
                    i2 = 0;
                    o2 = null;
                    switch (i0) {
                        case -1975699855: block = 72; continue;
                        case -1956897094: block = 69; continue;
                        case -1928028795: block = 66; continue;
                        case -1343837015: block = 63; continue;
                        case -1296960478: block = 60; continue;
                        case -640791597: block = 57; continue;
                        case -428964007: block = 50; continue;
                        case 41961434: block = 43; continue;
                        case 80774569: block = 36; continue;
                        case 357817650: block = 33; continue;
                        case 384196909: block = 30; continue;
                        case 697002946: block = 27; continue;
                        case 768772180: block = 24; continue;
                        case 1024657998: block = 21; continue;
                        case 1088983260: block = 18; continue;
                        case 1373599342: block = 15; continue;
                        case 1963249589: block = 12; continue;
                        case 2060375744: block = 5; continue;
                        case 2094288197: block = 2; continue;
                    }
                case 1:
                    block = 75; continue;
                case 2:
                    o0 = "HighContrastTheme";
                    i0 = ((api.java.lang.String) arg2).$equals(o0);
                    if (i0 != 0) { block = 4; continue; }
                case 3:
                    block = 75; continue;
                case 4:
                    o0 = "high_contrast_theme";
                    arg2 = ((api.c4.a) arg3).g(arg2);
                    i2 = ((api.k0.d) self).U(arg1, o0, arg2);
                    block = 75; continue;
                case 5:
                    o0 = "LogLevel";
                    i0 = ((api.java.lang.String) arg2).$equals(o0);
                    if (i0 != 0) { block = 7; continue; }
                case 6:
                    block = 75; continue;
                case 7:
                    arg2 = ((api.c4.a) arg3).p(arg2);
                    iA3 = (arg2 instanceof api.java.lang.String ? 1 : 0);
                    if (iA3 == 0) { block = 75; continue; }
                case 8:
                    arg2 = ((api.k0.d) self).M(arg2);
                    if (arg2 == null) { block = 10; continue; }
                case 9:
                    iA2 = ((api.H1.n) arg2).getCode();
                    o1 = api.java.lang.Integer.valueOf(iA2);
                case 10:
                    if (o1 == null) { block = 75; continue; }
                case 11:
                    arg2 = api.e4.d.$allocate();
                    arg3 = "log_level";
                    ((api.e4.d) arg2).$init(arg3);
                    ((api.o4.b) arg1).t(arg2, o1);
                    i2 = ((api.o4.b) arg1).l(arg2);
                    block = 75; continue;
                case 12:
                    o0 = "ProtectionHasBeenStartedOnce";
                    i0 = ((api.java.lang.String) arg2).$equals(o0);
                    if (i0 != 0) { block = 14; continue; }
                case 13:
                    block = 75; continue;
                case 14:
                    o0 = "protection_has_been_started_once";
                    arg2 = ((api.c4.a) arg3).g(arg2);
                    i2 = ((api.k0.d) self).U(arg1, o0, arg2);
                    block = 75; continue;
                case 15:
                    o0 = "UpdateOnlyViaWiFi";
                    i0 = ((api.java.lang.String) arg2).$equals(o0);
                    if (i0 != 0) { block = 17; continue; }
                case 16:
                    block = 75; continue;
                case 17:
                    o0 = "update_via_wi_fi";
                    arg2 = ((api.c4.a) arg3).g(arg2);
                    i2 = ((api.k0.d) self).U(arg1, o0, arg2);
                    block = 75; continue;
                case 18:
                    o0 = "OnboardingFirstShown";
                    i0 = ((api.java.lang.String) arg2).$equals(o0);
                    if (i0 != 0) { block = 20; continue; }
                case 19:
                    block = 75; continue;
                case 20:
                    o0 = "onboarding_first_shown";
                    arg2 = ((api.c4.a) arg3).g(arg2);
                    i2 = ((api.k0.d) self).U(arg1, o0, arg2);
                    block = 75; continue;
                case 21:
                    o0 = "WatchdogPeriod";
                    i0 = ((api.java.lang.String) arg2).$equals(o0);
                    if (i0 != 0) { block = 23; continue; }
                case 22:
                    block = 75; continue;
                case 23:
                    o0 = "watchdog_period";
                    arg2 = ((api.c4.a) arg3).b(arg2);
                    i2 = ((api.k0.d) self).g0(arg1, o0, arg2);
                    block = 75; continue;
                case 24:
                    o0 = "WatchdogEnabled";
                    i0 = ((api.java.lang.String) arg2).$equals(o0);
                    if (i0 != 0) { block = 26; continue; }
                case 25:
                    block = 75; continue;
                case 26:
                    o0 = "watchdog_enabled";
                    arg2 = ((api.c4.a) arg3).g(arg2);
                    i2 = ((api.k0.d) self).U(arg1, o0, arg2);
                    block = 75; continue;
                case 27:
                    o0 = "OnboardingSecondShown";
                    i0 = ((api.java.lang.String) arg2).$equals(o0);
                    if (i0 != 0) { block = 29; continue; }
                case 28:
                    block = 75; continue;
                case 29:
                    o0 = "onboarding_second_shown";
                    arg2 = ((api.c4.a) arg3).g(arg2);
                    i2 = ((api.k0.d) self).U(arg1, o0, arg2);
                    block = 75; continue;
                case 30:
                    o0 = "UpdateNotificationShowsCount";
                    i0 = ((api.java.lang.String) arg2).$equals(o0);
                    if (i0 != 0) { block = 32; continue; }
                case 31:
                    block = 75; continue;
                case 32:
                    o0 = "update_notification_shows_count";
                    arg2 = ((api.c4.a) arg3).b(arg2);
                    i2 = ((api.k0.d) self).g0(arg1, o0, arg2);
                    block = 75; continue;
                case 33:
                    o0 = "AutomaticCrashReporting";
                    i0 = ((api.java.lang.String) arg2).$equals(o0);
                    if (i0 != 0) { block = 35; continue; }
                case 34:
                    block = 75; continue;
                case 35:
                    o0 = "automatic_crash_reporting";
                    arg2 = ((api.c4.a) arg3).g(arg2);
                    i2 = ((api.k0.d) self).U(arg1, o0, arg2);
                    block = 75; continue;
                case 36:
                    o0 = "Theme";
                    i0 = ((api.java.lang.String) arg2).$equals(o0);
                    if (i0 != 0) { block = 38; continue; }
                case 37:
                    block = 75; continue;
                case 38:
                    arg2 = ((api.c4.a) arg3).p(arg2);
                    iA3 = (arg2 instanceof api.java.lang.String ? 1 : 0);
                    if (iA3 == 0) { block = 75; continue; }
                case 39:
                    arg2 = ((api.k0.d) self).Q(arg2);
                    if (arg2 == null) { block = 41; continue; }
                case 40:
                    iA2 = ((api.H1.y) arg2).getCode();
                    o1 = api.java.lang.Integer.valueOf(iA2);
                case 41:
                    if (o1 == null) { block = 75; continue; }
                case 42:
                    arg2 = api.e4.d.$allocate();
                    arg3 = "theme";
                    ((api.e4.d) arg2).$init(arg3);
                    ((api.o4.b) arg1).t(arg2, o1);
                    i2 = ((api.o4.b) arg1).l(arg2);
                    block = 75; continue;
                case 43:
                    o0 = "UpdateChannel";
                    i0 = ((api.java.lang.String) arg2).$equals(o0);
                    if (i0 != 0) { block = 45; continue; }
                case 44:
                    block = 75; continue;
                case 45:
                    arg2 = ((api.c4.a) arg3).p(arg2);
                    iA3 = (arg2 instanceof api.java.lang.String ? 1 : 0);
                    if (iA3 == 0) { block = 75; continue; }
                case 46:
                    arg2 = ((api.k0.d) self).R(arg2);
                    if (arg2 == null) { block = 48; continue; }
                case 47:
                    iA2 = ((api.H1.z) arg2).getCode();
                    o1 = api.java.lang.Integer.valueOf(iA2);
                case 48:
                    if (o1 == null) { block = 75; continue; }
                case 49:
                    arg2 = api.e4.d.$allocate();
                    arg3 = "update_channel";
                    ((api.e4.d) arg2).$init(arg3);
                    ((api.o4.b) arg1).t(arg2, o1);
                    i2 = ((api.o4.b) arg1).l(arg2);
                    block = 75; continue;
                case 50:
                    o0 = "AutoUpdatePeriod";
                    i0 = ((api.java.lang.String) arg2).$equals(o0);
                    if (i0 != 0) { block = 52; continue; }
                case 51:
                    block = 75; continue;
                case 52:
                    arg2 = ((api.c4.a) arg3).p(arg2);
                    iA3 = (arg2 instanceof api.java.lang.String ? 1 : 0);
                    if (iA3 == 0) { block = 75; continue; }
                case 53:
                    arg2 = ((api.k0.d) self).E(arg2);
                    if (arg2 == null) { block = 55; continue; }
                case 54:
                    iA2 = ((api.H1.a) arg2).getCode();
                    o1 = api.java.lang.Integer.valueOf(iA2);
                case 55:
                    if (o1 == null) { block = 75; continue; }
                case 56:
                    arg2 = api.e4.d.$allocate();
                    arg3 = "auto_update_period";
                    ((api.e4.d) arg2).$init(arg3);
                    ((api.o4.b) arg1).t(arg2, o1);
                    i2 = ((api.o4.b) arg1).l(arg2);
                    block = 75; continue;
                case 57:
                    o0 = "AutoStart";
                    i0 = ((api.java.lang.String) arg2).$equals(o0);
                    if (i0 != 0) { block = 59; continue; }
                case 58:
                    block = 75; continue;
                case 59:
                    o0 = "auto_start";
                    arg2 = ((api.c4.a) arg3).g(arg2);
                    i2 = ((api.k0.d) self).U(arg1, o0, arg2);
                    block = 75; continue;
                case 60:
                    o0 = "TechnicalAndInteractionData";
                    i0 = ((api.java.lang.String) arg2).$equals(o0);
                    if (i0 != 0) { block = 62; continue; }
                case 61:
                    block = 75; continue;
                case 62:
                    o0 = "technical_and_interaction_data";
                    arg2 = ((api.c4.a) arg3).g(arg2);
                    i2 = ((api.k0.d) self).U(arg1, o0, arg2);
                    block = 75; continue;
                case 63:
                    o0 = "AutoUpdateEnabled";
                    i0 = ((api.java.lang.String) arg2).$equals(o0);
                    if (i0 != 0) { block = 65; continue; }
                case 64:
                    block = 75; continue;
                case 65:
                    o0 = "auto_update_enabled";
                    arg2 = ((api.c4.a) arg3).g(arg2);
                    i2 = ((api.k0.d) self).U(arg1, o0, arg2);
                    block = 75; continue;
                case 66:
                    o0 = "LanguageCode";
                    i0 = ((api.java.lang.String) arg2).$equals(o0);
                    if (i0 != 0) { block = 68; continue; }
                case 67:
                    block = 75; continue;
                case 68:
                    o0 = "language_code";
                    arg2 = ((api.c4.a) arg3).p(arg2);
                    i2 = ((api.k0.d) self).s0(arg1, o0, arg2);
                    block = 75; continue;
                case 69:
                    o0 = "PrivacyPolicy";
                    i0 = ((api.java.lang.String) arg2).$equals(o0);
                    if (i0 != 0) { block = 71; continue; }
                case 70:
                    block = 75; continue;
                case 71:
                    o0 = "privacy_policy";
                    arg2 = ((api.c4.a) arg3).g(arg2);
                    i2 = ((api.k0.d) self).U(arg1, o0, arg2);
                    block = 75; continue;
                case 72:
                    o0 = "UserEmail";
                    i0 = ((api.java.lang.String) arg2).$equals(o0);
                    if (i0 != 0) { block = 74; continue; }
                case 73:
                    block = 75; continue;
                case 74:
                    o0 = "user_email";
                    arg2 = ((api.c4.a) arg3).p(arg2);
                    i2 = ((api.k0.d) self).s0(arg1, o0, arg2);
                case 75:
                    return i2;
            }
        }
    }

    /** s(Lk0/d;Lo4/b;Ljava/lang/String;Lc4/a;)Z */
    public static int s(Object arg1, Object arg2, Object arg3, Object arg4) throws Throwable {
        int iA0 = 0;
        iA0 = ((api.k0.d) arg1).f0(arg2, arg3, arg4);
        return iA0;
    }

    /** s0(Lo4/b;Ljava/lang/String;Ljava/lang/String;)Z */
    public static int s0(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null;
        int iA1 = 0;
        o0 = api.e4.d.$allocate();
        ((api.e4.d) o0).$init(arg2);
        ((api.o4.b) arg1).j(o0, arg3);
        iA1 = ((api.o4.b) arg1).l(o0);
        return iA1;
    }

    /** t(Lk0/d;Lo4/b;Ljava/lang/String;Lc4/a;)Z */
    public static int t(Object arg1, Object arg2, Object arg3, Object arg4) throws Throwable {
        int iA0 = 0;
        iA0 = ((api.k0.d) arg1).h0(arg2, arg3, arg4);
        return iA0;
    }

    /** t0(Lo4/b;Ljava/lang/String;Ljava/util/Set;)Z */
    public static int t0(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null;
        int iA1 = 0;
        o0 = api.e4.d.$allocate();
        ((api.e4.d) o0).$init(arg2);
        ((api.o4.b) arg1).o(o0, arg3);
        iA1 = ((api.o4.b) arg1).l(o0);
        return iA1;
    }

    /** u(Lk0/d;Lo4/b;Ljava/lang/String;Lc4/a;)Z */
    public static int u(Object arg1, Object arg2, Object arg3, Object arg4) throws Throwable {
        int iA0 = 0;
        iA0 = ((api.k0.d) arg1).j0(arg2, arg3, arg4);
        return iA0;
    }

    /** u0(Lo4/b;Ljava/lang/String;Lc4/a;)Z */
    public static int u0(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0, i2 = 0, iA2 = 0, iA3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.java.lang.String) arg2).$hashCode();
                    i1 = 0;
                    o1 = null;
                    i2 = 0;
                    o2 = null;
                    switch (i0) {
                        case -2010731887: block = 77; continue;
                        case -1907252965: block = 70; continue;
                        case -1514427420: block = 67; continue;
                        case -1154135671: block = 60; continue;
                        case -1070977254: block = 52; continue;
                        case -876440325: block = 49; continue;
                        case -405346138: block = 46; continue;
                        case 226787640: block = 43; continue;
                        case 302075354: block = 36; continue;
                        case 384945284: block = 29; continue;
                        case 506030805: block = 26; continue;
                        case 1530175078: block = 23; continue;
                        case 1926977582: block = 16; continue;
                        case 2131370891: block = 9; continue;
                        case 2141713389: block = 2; continue;
                    }
                case 1:
                    block = 84; continue;
                case 2:
                    o0 = "SelectedStatisticsDatePeriod";
                    i0 = ((api.java.lang.String) arg2).$equals(o0);
                    if (i0 != 0) { block = 4; continue; }
                case 3:
                    block = 84; continue;
                case 4:
                    arg2 = ((api.c4.a) arg3).p(arg2);
                    iA3 = (arg2 instanceof api.java.lang.String ? 1 : 0);
                    if (iA3 == 0) { block = 84; continue; }
                case 5:
                    arg2 = ((api.k0.d) self).G(arg2);
                    if (arg2 == null) { block = 7; continue; }
                case 6:
                    iA2 = ((api.H1.c) arg2).getCode();
                    o1 = api.java.lang.Integer.valueOf(iA2);
                case 7:
                    if (o1 == null) { block = 84; continue; }
                case 8:
                    arg2 = api.e4.d.$allocate();
                    arg3 = "selected_statistics_date_period";
                    ((api.e4.d) arg2).$init(arg3);
                    ((api.o4.b) arg1).t(arg2, o1);
                    i2 = ((api.o4.b) arg1).l(arg2);
                    block = 84; continue;
                case 9:
                    o0 = "SelectedSortedByOnAllDomainsStatisticsScreen";
                    i0 = ((api.java.lang.String) arg2).$equals(o0);
                    if (i0 != 0) { block = 11; continue; }
                case 10:
                    block = 84; continue;
                case 11:
                    arg2 = ((api.c4.a) arg3).p(arg2);
                    iA3 = (arg2 instanceof api.java.lang.String ? 1 : 0);
                    if (iA3 == 0) { block = 84; continue; }
                case 12:
                    arg2 = ((api.k0.d) self).K(arg2);
                    if (arg2 == null) { block = 14; continue; }
                case 13:
                    iA2 = ((api.H1.k) arg2).getCode();
                    o1 = api.java.lang.Integer.valueOf(iA2);
                case 14:
                    if (o1 == null) { block = 84; continue; }
                case 15:
                    arg2 = api.e4.d.$allocate();
                    arg3 = "selected_sorted_by_on_all_domains_statistics_screen";
                    ((api.e4.d) arg2).$init(arg3);
                    ((api.o4.b) arg1).t(arg2, o1);
                    i2 = ((api.o4.b) arg1).l(arg2);
                    block = 84; continue;
                case 16:
                    o0 = "SelectedNetworkTypeForRequestsOnStatisticsScreen";
                    i0 = ((api.java.lang.String) arg2).$equals(o0);
                    if (i0 != 0) { block = 18; continue; }
                case 17:
                    block = 84; continue;
                case 18:
                    arg2 = ((api.c4.a) arg3).p(arg2);
                    iA3 = (arg2 instanceof api.java.lang.String ? 1 : 0);
                    if (iA3 == 0) { block = 84; continue; }
                case 19:
                    arg2 = ((api.k0.d) self).N(arg2);
                    if (arg2 == null) { block = 21; continue; }
                case 20:
                    iA2 = ((api.com.adguard.android.timevariance.timeline_type.N86.NetworkTypeForUI_N86_4509e61d) arg2).getCode();
                    o1 = api.java.lang.Integer.valueOf(iA2);
                case 21:
                    if (o1 == null) { block = 84; continue; }
                case 22:
                    arg2 = api.e4.d.$allocate();
                    arg3 = "selected_network_type_for_requests_on_statistics_screen";
                    ((api.e4.d) arg2).$init(arg3);
                    ((api.o4.b) arg1).t(arg2, o1);
                    i2 = ((api.o4.b) arg1).l(arg2);
                    block = 84; continue;
                case 23:
                    o0 = "PrivateBrowserCardShouldBeShown";
                    i0 = ((api.java.lang.String) arg2).$equals(o0);
                    if (i0 != 0) { block = 25; continue; }
                case 24:
                    block = 84; continue;
                case 25:
                    o0 = "private_browser_card_should_be_shown";
                    arg2 = ((api.c4.a) arg3).g(arg2);
                    i2 = ((api.k0.d) self).U(arg1, o0, arg2);
                    block = 84; continue;
                case 26:
                    o0 = "ExitDialogShouldBeShown";
                    i0 = ((api.java.lang.String) arg2).$equals(o0);
                    if (i0 != 0) { block = 28; continue; }
                case 27:
                    block = 84; continue;
                case 28:
                    o0 = "exit_dialog_should_be_shown";
                    arg2 = ((api.c4.a) arg3).g(arg2);
                    i2 = ((api.k0.d) self).U(arg1, o0, arg2);
                    block = 84; continue;
                case 29:
                    o0 = "SelectedStatisticsSortedByForCompanies";
                    i0 = ((api.java.lang.String) arg2).$equals(o0);
                    if (i0 != 0) { block = 31; continue; }
                case 30:
                    block = 84; continue;
                case 31:
                    arg2 = ((api.c4.a) arg3).p(arg2);
                    iA3 = (arg2 instanceof api.java.lang.String ? 1 : 0);
                    if (iA3 == 0) { block = 84; continue; }
                case 32:
                    arg2 = ((api.k0.d) self).K(arg2);
                    if (arg2 == null) { block = 34; continue; }
                case 33:
                    iA2 = ((api.H1.k) arg2).getCode();
                    o1 = api.java.lang.Integer.valueOf(iA2);
                case 34:
                    if (o1 == null) { block = 84; continue; }
                case 35:
                    arg2 = api.e4.d.$allocate();
                    arg3 = "selected_statistics_sorted_by_for_companies";
                    ((api.e4.d) arg2).$init(arg3);
                    ((api.o4.b) arg1).t(arg2, o1);
                    i2 = ((api.o4.b) arg1).l(arg2);
                    block = 84; continue;
                case 36:
                    o0 = "SelectedStatisticsSortedByForApplications";
                    i0 = ((api.java.lang.String) arg2).$equals(o0);
                    if (i0 != 0) { block = 38; continue; }
                case 37:
                    block = 84; continue;
                case 38:
                    arg2 = ((api.c4.a) arg3).p(arg2);
                    iA3 = (arg2 instanceof api.java.lang.String ? 1 : 0);
                    if (iA3 == 0) { block = 84; continue; }
                case 39:
                    arg2 = ((api.k0.d) self).K(arg2);
                    if (arg2 == null) { block = 41; continue; }
                case 40:
                    iA2 = ((api.H1.k) arg2).getCode();
                    o1 = api.java.lang.Integer.valueOf(iA2);
                case 41:
                    if (o1 == null) { block = 84; continue; }
                case 42:
                    arg2 = api.e4.d.$allocate();
                    arg3 = "selected_statistics_sorted_by_for_applications";
                    ((api.e4.d) arg2).$init(arg3);
                    ((api.o4.b) arg1).t(arg2, o1);
                    i2 = ((api.o4.b) arg1).l(arg2);
                    block = 84; continue;
                case 43:
                    o0 = "ShowDeveloperToolsOnHomeScreen";
                    i0 = ((api.java.lang.String) arg2).$equals(o0);
                    if (i0 != 0) { block = 45; continue; }
                case 44:
                    block = 84; continue;
                case 45:
                    o0 = "show_developer_tools_on_home_screen";
                    arg2 = ((api.c4.a) arg3).g(arg2);
                    i2 = ((api.k0.d) self).U(arg1, o0, arg2);
                    block = 84; continue;
                case 46:
                    o0 = "ForeverDismissedHttpsFilteringSnackbar";
                    i0 = ((api.java.lang.String) arg2).$equals(o0);
                    if (i0 != 0) { block = 48; continue; }
                case 47:
                    block = 84; continue;
                case 48:
                    o0 = "forever_dismissed_https_filtering_snackbar";
                    arg2 = ((api.c4.a) arg3).g(arg2);
                    i2 = ((api.k0.d) self).U(arg1, o0, arg2);
                    block = 84; continue;
                case 49:
                    o0 = "PrivateBrowserOnboardingShouldBeShown";
                    i0 = ((api.java.lang.String) arg2).$equals(o0);
                    if (i0 != 0) { block = 51; continue; }
                case 50:
                    block = 84; continue;
                case 51:
                    o0 = "private_browser_onboarding_should_be_shown";
                    arg2 = ((api.c4.a) arg3).g(arg2);
                    i2 = ((api.k0.d) self).U(arg1, o0, arg2);
                    block = 84; continue;
                case 52:
                    o0 = "HiddenHomeCards";
                    i0 = ((api.java.lang.String) arg2).$equals(o0);
                    if (i0 != 0) { block = 54; continue; }
                case 53:
                    block = 84; continue;
                case 54:
                    o0 = api.k0.d$L.e;
                    arg2 = ((api.c4.a) arg3).m(arg2, o0);
                    if (arg2 == null) { block = 56; continue; }
                case 55:
                    arg2 = api.f7.q.i0(arg2);
                    if (arg2 != null) { block = 57; continue; }
                case 56:
                    arg2 = api.f7.q.m();
                case 57:
                    iA3 = ((api.java.util.List) arg2).isEmpty();
                    o0 = "hidden_home_cards";
                    if (iA3 == 0) { block = 59; continue; }
                case 58:
                    arg2 = api.e4.d.$allocate();
                    ((api.e4.d) arg2).$init(o0);
                    arg3 = "[]";
                    ((api.o4.b) arg1).j(arg2, arg3);
                    i2 = 1;
                    block = 84; continue;
                case 59:
                    arg2 = ((api.k0.d) self).z0(arg2);
                    i2 = ((api.k0.d) self).i0(arg1, o0, arg2);
                    block = 84; continue;
                case 60:
                    o0 = "SelectedNetworkTypeForDataUsageOnStatisticsScreen";
                    i0 = ((api.java.lang.String) arg2).$equals(o0);
                    if (i0 != 0) { block = 62; continue; }
                case 61:
                    block = 84; continue;
                case 62:
                    arg2 = ((api.c4.a) arg3).p(arg2);
                    iA3 = (arg2 instanceof api.java.lang.String ? 1 : 0);
                    if (iA3 == 0) { block = 84; continue; }
                case 63:
                    arg2 = ((api.k0.d) self).N(arg2);
                    if (arg2 == null) { block = 65; continue; }
                case 64:
                    iA2 = ((api.com.adguard.android.timevariance.timeline_type.N86.NetworkTypeForUI_N86_4509e61d) arg2).getCode();
                    o1 = api.java.lang.Integer.valueOf(iA2);
                case 65:
                    if (o1 == null) { block = 84; continue; }
                case 66:
                    arg2 = api.e4.d.$allocate();
                    arg3 = "selected_network_type_for_data_usage_on_statistics_screen";
                    ((api.e4.d) arg2).$init(arg3);
                    ((api.o4.b) arg1).t(arg2, o1);
                    i2 = ((api.o4.b) arg1).l(arg2);
                    block = 84; continue;
                case 67:
                    o0 = "IntegrationDialogWasShown";
                    i0 = ((api.java.lang.String) arg2).$equals(o0);
                    if (i0 != 0) { block = 69; continue; }
                case 68:
                    block = 84; continue;
                case 69:
                    o0 = "integration_dialog_was_shown";
                    arg2 = ((api.c4.a) arg3).g(arg2);
                    i2 = ((api.k0.d) self).U(arg1, o0, arg2);
                    block = 84; continue;
                case 70:
                    o0 = "SelectedNetworkTypeForDnsOnStatisticsScreen";
                    i0 = ((api.java.lang.String) arg2).$equals(o0);
                    if (i0 != 0) { block = 72; continue; }
                case 71:
                    block = 84; continue;
                case 72:
                    arg2 = ((api.c4.a) arg3).p(arg2);
                    iA3 = (arg2 instanceof api.java.lang.String ? 1 : 0);
                    if (iA3 == 0) { block = 84; continue; }
                case 73:
                    arg2 = ((api.k0.d) self).N(arg2);
                    if (arg2 == null) { block = 75; continue; }
                case 74:
                    iA2 = ((api.com.adguard.android.timevariance.timeline_type.N86.NetworkTypeForUI_N86_4509e61d) arg2).getCode();
                    o1 = api.java.lang.Integer.valueOf(iA2);
                case 75:
                    if (o1 == null) { block = 84; continue; }
                case 76:
                    arg2 = api.e4.d.$allocate();
                    arg3 = "selected_network_type_for_dns_on_statistics_screen";
                    ((api.e4.d) arg2).$init(arg3);
                    ((api.o4.b) arg1).t(arg2, o1);
                    i2 = ((api.o4.b) arg1).l(arg2);
                    block = 84; continue;
                case 77:
                    o0 = "SelectedSortedByOnAllSubdomainsStatisticsScreen";
                    i0 = ((api.java.lang.String) arg2).$equals(o0);
                    if (i0 != 0) { block = 79; continue; }
                case 78:
                    block = 84; continue;
                case 79:
                    arg2 = ((api.c4.a) arg3).p(arg2);
                    iA3 = (arg2 instanceof api.java.lang.String ? 1 : 0);
                    if (iA3 == 0) { block = 84; continue; }
                case 80:
                    arg2 = ((api.k0.d) self).K(arg2);
                    if (arg2 == null) { block = 82; continue; }
                case 81:
                    iA2 = ((api.H1.k) arg2).getCode();
                    o1 = api.java.lang.Integer.valueOf(iA2);
                case 82:
                    if (o1 == null) { block = 84; continue; }
                case 83:
                    arg2 = api.e4.d.$allocate();
                    arg3 = "selected_sorted_by_on_all_subdomains_statistics_screen";
                    ((api.e4.d) arg2).$init(arg3);
                    ((api.o4.b) arg1).t(arg2, o1);
                    i2 = ((api.o4.b) arg1).l(arg2);
                case 84:
                    return i2;
            }
        }
    }

    /** v(Lk0/d;Ln4/g;Ljava/lang/String;Lc4/a;)Z */
    public static int v(Object arg1, Object arg2, Object arg3, Object arg4) throws Throwable {
        int iA0 = 0;
        iA0 = ((api.k0.d) arg1).k0(arg2, arg3, arg4);
        return iA0;
    }

    /** v0(Ll4/c;Lo4/b;Ljava/lang/String;Lc4/a;)Z */
    public static int v0(Object self, Object arg1, Object arg2, Object arg3, Object arg4) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0, iA1 = 0, iA3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "UserscriptsEnabled";
                    i0 = api.kotlin.jvm.internal.p.b(arg3, o0);
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    arg1 = "userscripts_enabled";
                    arg3 = ((api.c4.a) arg4).g(arg3);
                    iA1 = ((api.k0.d) self).U(arg2, arg1, arg3);
                    block = 12; continue;
                case 2:
                    o0 = "Userscripts";
                    i0 = api.kotlin.jvm.internal.p.b(arg3, o0);
                    i1 = 0;
                    o1 = null;
                    if (i0 == 0) { block = 11; continue; }
                case 3:
                    o0 = api.k0.d$M.e;
                    arg3 = ((api.c4.a) arg4).m(arg3, o0);
                    if (arg3 == null) { block = 5; continue; }
                case 4:
                    arg3 = api.f7.q.i0(arg3);
                    block = 6; continue;
                case 5:
                    iA3 = 0;
                    arg3 = null;
                case 6:
                    if (arg3 != null) { block = 8; continue; }
                case 7:
                    arg4 = api.f7.q.m();
                    block = 9; continue;
                case 8:
                    arg4 = arg3;
                case 9:
                    ((api.k0.d) self).w0(arg1, arg2, arg4);
                    if (arg3 == null) { block = 11; continue; }
                case 10:
                    iA1 = 1;
                    block = 12; continue;
                case 11:
                    iA1 = i1;
                case 12:
                    return iA1;
            }
        }
    }

    /** w(Lk0/d;Lo4/b;Ljava/lang/String;Lc4/a;)Z */
    public static int w(Object arg1, Object arg2, Object arg3, Object arg4) throws Throwable {
        int iA0 = 0;
        iA0 = ((api.k0.d) arg1).m0(arg2, arg3, arg4);
        return iA0;
    }

    /** w0(Ll4/c;Lo4/b;Ljava/util/List;)V */
    public static void w0(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null, o10 = null, o11 = null;
        int i1 = 0, iA3 = 0;
        long l7 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o0).$init();
                    arg3 = ((api.java.lang.Iterable) arg3).iterator();
                case 1:
                    i1 = ((api.java.util.Iterator) arg3).hasNext();
                    if (i1 == 0) { block = 18; continue; }
                case 2:
                    o1 = ((api.java.util.Iterator) arg3).next();
                    o1 = bridge.Runtime.cast(o1, api.H1.B.class);
                    o2 = ((api.H1.B) o1).a();
                    if (o2 != null) { block = 4; continue; }
                case 3:
                    block = 1; continue;
                case 4:
                    o4 = ((api.H1.C) o2).c();
                    if (o4 != null) { block = 6; continue; }
                case 5:
                    block = 1; continue;
                case 6:
                    o3 = ((api.H1.B) o1).c();
                    if (o3 != null) { block = 8; continue; }
                case 7:
                    block = 1; continue;
                case 8:
                    o1 = ((api.H1.B) o1).b();
                    if (o1 != null) { block = 10; continue; }
                case 9:
                    block = 1; continue;
                case 10:
                    o6 = ((api.H1.C) o2).a();
                    if (o6 == null) { block = 1; continue; }
                case 11:
                    o5 = ((api.H1.C) o2).d();
                    o2 = ((api.H1.C) o2).b();
                    if (o2 == null) { block = 13; continue; }
                case 12:
                    l7 = ((api.java.lang.Long) o2).longValue();
                    block = 14; continue;
                case 13:
                    l7 = 0L;
                case 14:
                    o2 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o2).$init();
                    ((api.java.lang.StringBuilder) o2).append(o4);
                    o9 = ".source";
                    ((api.java.lang.StringBuilder) o2).append(o9);
                    o2 = ((api.java.lang.StringBuilder) o2).$toString();
                    o9 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o9).$init();
                    ((api.java.lang.StringBuilder) o9).append(o4);
                    o10 = ".meta";
                    ((api.java.lang.StringBuilder) o9).append(o10);
                    o9 = ((api.java.lang.StringBuilder) o9).$toString();
                    o10 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o10).$init();
                    o11 = "/files/userscripts/";
                    ((api.java.lang.StringBuilder) o10).append(o11);
                    ((api.java.lang.StringBuilder) o10).append(o9);
                    o10 = ((api.java.lang.StringBuilder) o10).$toString();
                    i1 = ((api.k0.d) self).Y(arg1, o1, o10);
                    if (i1 == 0) { block = 1; continue; }
                case 15:
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    ((api.java.lang.StringBuilder) o1).append(o11);
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    o1 = ((api.java.lang.StringBuilder) o1).$toString();
                    i1 = ((api.k0.d) self).Y(arg1, o3, o1);
                    if (i1 != 0) { block = 17; continue; }
                case 16:
                    block = 1; continue;
                case 17:
                    o1 = api.H1.A.$allocate();
                    o10 = api.java.lang.Long.valueOf(l7);
                    o3 = o1;
                    o7 = o2;
                    o8 = o9;
                    o9 = o10;
                    ((api.H1.A) o3).$init(o4, o5, o6, o7, o8, o9);
                    ((api.java.util.ArrayList) o0).add(o1);
                    block = 1; continue;
                case 18:
                    arg1 = api.f7.q.Z0(o0);
                    arg1 = api.x3.g.b(arg1);
                    arg1 = bridge.Runtime.cast(arg1, api.java.util.List.class);
                    if (arg1 == null) { block = 20; continue; }
                case 19:
                    arg3 = api.a4.b.$allocate();
                    ((api.a4.b) arg3).$init(arg1);
                    block = 21; continue;
                case 20:
                    iA3 = 0;
                    arg3 = null;
                case 21:
                    arg1 = "userscript_infos";
                    ((api.k0.d) self).i0(arg2, arg1, arg3);
                    return;
            }
        }
    }

    /** x(Lk0/d;Lo4/b;Ljava/lang/String;Lc4/a;)Z */
    public static int x(Object arg1, Object arg2, Object arg3, Object arg4) throws Throwable {
        int iA0 = 0;
        iA0 = ((api.k0.d) arg1).o0(arg2, arg3, arg4);
        return iA0;
    }

    /** x0(LN/a;Lo4/b;)V */
    public static void x0(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 != null) { block = 2; continue; }
                case 1:
                    arg1 = api.k0.d.p;
                    arg2 = "Manifest has not been parsed but should be";
                    ((api.C3.n) arg1).warn(arg2);
                    return;
                case 2:
                    o0 = ((api.N.a) arg1).d();
                    if (o0 != null) { block = 4; continue; }
                case 3:
                    arg1 = api.k0.d.p;
                    arg2 = "Manifest doesn\'t contain ID but should";
                    ((api.C3.n) arg1).warn(arg2);
                    return;
                case 4:
                    o0 = api.e4.d.$allocate();
                    o1 = "point_id";
                    ((api.e4.d) o0).$init(o1);
                    arg1 = ((api.N.a) arg1).d();
                    ((api.o4.b) arg2).t(o0, arg1);
                    return;
            }
        }
    }

    /** y(Lk0/d;Lo4/b;Ljava/lang/String;Lc4/a;)Z */
    public static int y(Object arg1, Object arg2, Object arg3, Object arg4) throws Throwable {
        int iA0 = 0;
        iA0 = ((api.k0.d) arg1).p0(arg2, arg3, arg4);
        return iA0;
    }

    /** y0(Lo4/b;Ljava/lang/String;Lc4/a;)Z */
    public static int y0(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.java.lang.String) arg2).$hashCode();
                    switch (i0) {
                        case -1726071238: block = 23; continue;
                        case -932968223: block = 20; continue;
                        case -723014803: block = 17; continue;
                        case -134703504: block = 14; continue;
                        case 307141508: block = 11; continue;
                        case 657308277: block = 8; continue;
                        case 1029500569: block = 5; continue;
                        case 1838847195: block = 2; continue;
                    }
                case 1:
                    block = 24; continue;
                case 2:
                    o0 = "VpnIpv4Address";
                    i0 = ((api.java.lang.String) arg2).$equals(o0);
                    if (i0 != 0) { block = 4; continue; }
                case 3:
                    block = 24; continue;
                case 4:
                    o0 = "ipv4_address";
                    arg2 = ((api.c4.a) arg3).p(arg2);
                    iA1 = ((api.k0.d) self).s0(arg1, o0, arg2);
                    block = 26; continue;
                case 5:
                    o0 = "VpnIpv6Address";
                    i0 = ((api.java.lang.String) arg2).$equals(o0);
                    if (i0 != 0) { block = 7; continue; }
                case 6:
                    block = 24; continue;
                case 7:
                    o0 = "ipv6_address";
                    arg2 = ((api.c4.a) arg3).p(arg2);
                    iA1 = ((api.k0.d) self).s0(arg1, o0, arg2);
                    block = 26; continue;
                case 8:
                    o0 = "VpnForceIPv4ComplexRoute";
                    i0 = ((api.java.lang.String) arg2).$equals(o0);
                    if (i0 != 0) { block = 10; continue; }
                case 9:
                    block = 24; continue;
                case 10:
                    o0 = "force_ipv4_complex_route";
                    arg2 = ((api.c4.a) arg3).g(arg2);
                    iA1 = ((api.k0.d) self).U(arg1, o0, arg2);
                    block = 26; continue;
                case 11:
                    o0 = "VpnForceIPv4DefaultRoute";
                    i0 = ((api.java.lang.String) arg2).$equals(o0);
                    if (i0 != 0) { block = 13; continue; }
                case 12:
                    block = 24; continue;
                case 13:
                    o0 = "force_ipv4_default_route";
                    arg2 = ((api.c4.a) arg3).g(arg2);
                    iA1 = ((api.k0.d) self).U(arg1, o0, arg2);
                    block = 26; continue;
                case 14:
                    o0 = "VpnIncludeGateway";
                    i0 = ((api.java.lang.String) arg2).$equals(o0);
                    if (i0 != 0) { block = 16; continue; }
                case 15:
                    block = 24; continue;
                case 16:
                    o0 = "include_gateway";
                    arg2 = ((api.c4.a) arg3).g(arg2);
                    iA1 = ((api.k0.d) self).U(arg1, o0, arg2);
                    block = 26; continue;
                case 17:
                    o0 = "VpnWritePcap";
                    i0 = ((api.java.lang.String) arg2).$equals(o0);
                    if (i0 != 0) { block = 19; continue; }
                case 18:
                    block = 24; continue;
                case 19:
                    o0 = "write_pcap";
                    arg2 = ((api.c4.a) arg3).g(arg2);
                    iA1 = ((api.k0.d) self).U(arg1, o0, arg2);
                    block = 26; continue;
                case 20:
                    o0 = "VpnAutoPauseVpn";
                    i0 = ((api.java.lang.String) arg2).$equals(o0);
                    if (i0 != 0) { block = 22; continue; }
                case 21:
                    block = 24; continue;
                case 22:
                    o0 = "vpn_auto_pause";
                    arg2 = ((api.c4.a) arg3).g(arg2);
                    iA1 = ((api.k0.d) self).U(arg1, o0, arg2);
                    block = 26; continue;
                case 23:
                    o0 = "VpnMtu";
                    i0 = ((api.java.lang.String) arg2).$equals(o0);
                    if (i0 != 0) { block = 25; continue; }
                case 24:
                    iA1 = 0;
                    arg1 = null;
                    block = 26; continue;
                case 25:
                    o0 = "mtu";
                    arg2 = ((api.c4.a) arg3).b(arg2);
                    iA1 = ((api.k0.d) self).g0(arg1, o0, arg2);
                case 26:
                    return iA1;
            }
        }
    }

    /** z(Lk0/d;Lo4/b;Ljava/lang/String;Lc4/a;)Z */
    public static int z(Object arg1, Object arg2, Object arg3, Object arg4) throws Throwable {
        int iA0 = 0;
        iA0 = ((api.k0.d) arg1).q0(arg2, arg3, arg4);
        return iA0;
    }

    /** z0(Ljava/util/List;)LX3/b; */
    public static Object z0(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = api.k0.d$N.$allocate();
        ((api.k0.d$N) o0).$init(arg1);
        return o0;
    }

    /** E(Ljava/lang/String;)LH1/a; */
    public static Object E(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.java.lang.String) arg1).$hashCode();
                    switch (i0) {
                        case -841968682: block = 17; continue;
                        case 68476: block = 14; continue;
                        case 2255364: block = 11; continue;
                        case 752400547: block = 8; continue;
                        case 828390253: block = 5; continue;
                        case 897966129: block = 2; continue;
                    }
                case 1:
                    block = 18; continue;
                case 2:
                    o0 = "ThreeHours";
                    iA1 = ((api.java.lang.String) arg1).$equals(o0);
                    if (iA1 != 0) { block = 4; continue; }
                case 3:
                    block = 18; continue;
                case 4:
                    arg1 = api.H1.a.ThreeHours;
                    block = 20; continue;
                case 5:
                    o0 = "SixHours";
                    iA1 = ((api.java.lang.String) arg1).$equals(o0);
                    if (iA1 != 0) { block = 7; continue; }
                case 6:
                    block = 18; continue;
                case 7:
                    arg1 = api.H1.a.SixHours;
                    block = 20; continue;
                case 8:
                    o0 = "TwoDays";
                    iA1 = ((api.java.lang.String) arg1).$equals(o0);
                    if (iA1 != 0) { block = 10; continue; }
                case 9:
                    block = 18; continue;
                case 10:
                    arg1 = api.H1.a.TwoDays;
                    block = 20; continue;
                case 11:
                    o0 = "Hour";
                    iA1 = ((api.java.lang.String) arg1).$equals(o0);
                    if (iA1 != 0) { block = 13; continue; }
                case 12:
                    block = 18; continue;
                case 13:
                    arg1 = api.H1.a.Hour;
                    block = 20; continue;
                case 14:
                    o0 = "Day";
                    iA1 = ((api.java.lang.String) arg1).$equals(o0);
                    if (iA1 != 0) { block = 16; continue; }
                case 15:
                    block = 18; continue;
                case 16:
                    arg1 = api.H1.a.Day;
                    block = 20; continue;
                case 17:
                    o0 = "TwelveHours";
                    iA1 = ((api.java.lang.String) arg1).$equals(o0);
                    if (iA1 != 0) { block = 19; continue; }
                case 18:
                    iA1 = 0;
                    arg1 = null;
                    block = 20; continue;
                case 19:
                    arg1 = api.H1.a.TwelveHours;
                case 20:
                    return arg1;
            }
        }
    }

    /** F(Ljava/lang/String;)LH1/b; */
    public static Object F(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.java.lang.String) arg1).$hashCode();
                    switch (i0) {
                        case -429709356: block = 10; continue;
                        case 1313264398: block = 7; continue;
                        case 1743775404: block = 4; continue;
                        case 1803529904: block = 2; continue;
                    }
                case 1:
                    block = 11; continue;
                case 2:
                    o0 = "REFUSED";
                    iA1 = ((api.java.lang.String) arg1).$equals(o0);
                    if (iA1 == 0) { block = 11; continue; }
                case 3:
                    arg1 = api.H1.b.REFUSED;
                    block = 13; continue;
                case 4:
                    o0 = "UNSPECIFIED_ADDRESS";
                    iA1 = ((api.java.lang.String) arg1).$equals(o0);
                    if (iA1 != 0) { block = 6; continue; }
                case 5:
                    block = 11; continue;
                case 6:
                    arg1 = api.H1.b.UNSPECIFIED_ADDRESS;
                    block = 13; continue;
                case 7:
                    o0 = "NXDOMAIN";
                    iA1 = ((api.java.lang.String) arg1).$equals(o0);
                    if (iA1 != 0) { block = 9; continue; }
                case 8:
                    block = 11; continue;
                case 9:
                    arg1 = api.H1.b.NXDOMAIN;
                    block = 13; continue;
                case 10:
                    o0 = "ADDRESS";
                    iA1 = ((api.java.lang.String) arg1).$equals(o0);
                    if (iA1 != 0) { block = 12; continue; }
                case 11:
                    iA1 = 0;
                    arg1 = null;
                    block = 13; continue;
                case 12:
                    arg1 = api.H1.b.ADDRESS;
                case 13:
                    return arg1;
            }
        }
    }

    /** G(Ljava/lang/String;)LH1/c; */
    public static Object G(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.java.lang.String) arg1).$hashCode();
                    switch (i0) {
                        case -1394683958: block = 11; continue;
                        case -294458006: block = 8; continue;
                        case 80981793: block = 5; continue;
                        case 752492526: block = 2; continue;
                    }
                case 1:
                    block = 12; continue;
                case 2:
                    o0 = "AllTime";
                    iA1 = ((api.java.lang.String) arg1).$equals(o0);
                    if (iA1 != 0) { block = 4; continue; }
                case 3:
                    block = 12; continue;
                case 4:
                    arg1 = api.H1.c.AllTime;
                    block = 14; continue;
                case 5:
                    o0 = "Today";
                    iA1 = ((api.java.lang.String) arg1).$equals(o0);
                    if (iA1 != 0) { block = 7; continue; }
                case 6:
                    block = 12; continue;
                case 7:
                    arg1 = api.H1.c.Today;
                    block = 14; continue;
                case 8:
                    o0 = "LastMonth";
                    iA1 = ((api.java.lang.String) arg1).$equals(o0);
                    if (iA1 != 0) { block = 10; continue; }
                case 9:
                    block = 12; continue;
                case 10:
                    arg1 = api.H1.c.LastMonth;
                    block = 14; continue;
                case 11:
                    o0 = "LastWeek";
                    iA1 = ((api.java.lang.String) arg1).$equals(o0);
                    if (iA1 != 0) { block = 13; continue; }
                case 12:
                    iA1 = 0;
                    arg1 = null;
                    block = 14; continue;
                case 13:
                    arg1 = api.H1.c.LastWeek;
                case 14:
                    return arg1;
            }
        }
    }

    /** H(Ljava/lang/String;)LH1/d; */
    public static Object H(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "Automatic";
                    i0 = api.kotlin.jvm.internal.p.b(arg1, o0);
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    arg1 = api.H1.d.Automatic;
                    block = 5; continue;
                case 2:
                    o0 = "CustomDns";
                    iA1 = api.kotlin.jvm.internal.p.b(arg1, o0);
                    if (iA1 == 0) { block = 4; continue; }
                case 3:
                    arg1 = api.H1.d.CustomDns;
                    block = 5; continue;
                case 4:
                    iA1 = 0;
                    arg1 = null;
                case 5:
                    return arg1;
            }
        }
    }

    /** I(Ljava/lang/String;)LH1/e; */
    public static Object I(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.java.lang.String) arg1).$hashCode();
                    i1 = -679469096;
                    if (i0 == i1) { block = 9; continue; }
                case 1:
                    i1 = -617328117;
                    if (i0 == i1) { block = 7; continue; }
                case 2:
                    i1 = 0x252358;
                    if (i0 == i1) { block = 4; continue; }
                case 3:
                    block = 10; continue;
                case 4:
                    o0 = "None";
                    iA1 = ((api.java.lang.String) arg1).$equals(o0);
                    if (iA1 != 0) { block = 6; continue; }
                case 5:
                    block = 10; continue;
                case 6:
                    arg1 = api.H1.e.None;
                    block = 12; continue;
                case 7:
                    o0 = "Automatic";
                    iA1 = ((api.java.lang.String) arg1).$equals(o0);
                    if (iA1 == 0) { block = 10; continue; }
                case 8:
                    arg1 = api.H1.e.Automatic;
                    block = 12; continue;
                case 9:
                    o0 = "CustomDns";
                    iA1 = ((api.java.lang.String) arg1).$equals(o0);
                    if (iA1 != 0) { block = 11; continue; }
                case 10:
                    iA1 = 0;
                    arg1 = null;
                    block = 12; continue;
                case 11:
                    arg1 = api.H1.e.CustomDns;
                case 12:
                    return arg1;
            }
        }
    }

    /** J(Ljava/lang/String;)Lcom/adguard/android/timevariance/timeline_type/N86/FilterSecureDnsType_N86_4509e61d; */
    public static Object J(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "FilterOnTheFly";
                    i0 = api.kotlin.jvm.internal.p.b(arg1, o0);
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    arg1 = api.com.adguard.android.timevariance.timeline_type.N86.FilterSecureDnsType_N86_4509e61d.FilterOnTheFly;
                    block = 5; continue;
                case 2:
                    o0 = "RedirectToDnsProxy";
                    iA1 = api.kotlin.jvm.internal.p.b(arg1, o0);
                    if (iA1 == 0) { block = 4; continue; }
                case 3:
                    arg1 = api.com.adguard.android.timevariance.timeline_type.N86.FilterSecureDnsType_N86_4509e61d.RedirectToDnsProxy;
                    block = 5; continue;
                case 4:
                    iA1 = 0;
                    arg1 = null;
                case 5:
                    return arg1;
            }
        }
    }

    /** K(Ljava/lang/String;)LH1/k; */
    public static Object K(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.java.lang.String) arg1).$hashCode();
                    i1 = -2063502841;
                    if (i0 == i1) { block = 10; continue; }
                case 1:
                    i1 = -1017545527;
                    if (i0 == i1) { block = 7; continue; }
                case 2:
                    i1 = 0x4841ef0b;
                    if (i0 == i1) { block = 4; continue; }
                case 3:
                    block = 11; continue;
                case 4:
                    o0 = "MostRequested";
                    iA1 = ((api.java.lang.String) arg1).$equals(o0);
                    if (iA1 != 0) { block = 6; continue; }
                case 5:
                    block = 11; continue;
                case 6:
                    arg1 = api.H1.k.MostRequested;
                    block = 13; continue;
                case 7:
                    o0 = "MostBlocked";
                    iA1 = ((api.java.lang.String) arg1).$equals(o0);
                    if (iA1 != 0) { block = 9; continue; }
                case 8:
                    block = 11; continue;
                case 9:
                    arg1 = api.H1.k.MostBlocked;
                    block = 13; continue;
                case 10:
                    o0 = "MostTracked";
                    iA1 = ((api.java.lang.String) arg1).$equals(o0);
                    if (iA1 != 0) { block = 12; continue; }
                case 11:
                    iA1 = 0;
                    arg1 = null;
                    block = 13; continue;
                case 12:
                    arg1 = api.H1.k.MostTracked;
                case 13:
                    return arg1;
            }
        }
    }

    /** L(Ljava/lang/String;)LH1/l; */
    public static Object L(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "AllExceptDomainsFromList";
                    i0 = api.kotlin.jvm.internal.p.b(arg1, o0);
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    arg1 = api.H1.l.AllExceptDomainsFromList;
                    block = 5; continue;
                case 2:
                    o0 = "OnlyDomainsFromList";
                    iA1 = api.kotlin.jvm.internal.p.b(arg1, o0);
                    if (iA1 == 0) { block = 4; continue; }
                case 3:
                    arg1 = api.H1.l.OnlyDomainsFromList;
                    block = 5; continue;
                case 4:
                    iA1 = 0;
                    arg1 = null;
                case 5:
                    return arg1;
            }
        }
    }

    /** M(Ljava/lang/String;)LH1/n; */
    public static Object M(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "Default";
                    i0 = api.kotlin.jvm.internal.p.b(arg1, o0);
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    arg1 = api.H1.n.Default;
                    block = 5; continue;
                case 2:
                    o0 = "Debug";
                    iA1 = api.kotlin.jvm.internal.p.b(arg1, o0);
                    if (iA1 == 0) { block = 4; continue; }
                case 3:
                    arg1 = api.H1.n.Debug;
                    block = 5; continue;
                case 4:
                    iA1 = 0;
                    arg1 = null;
                case 5:
                    return arg1;
            }
        }
    }

    /** N(Ljava/lang/String;)Lcom/adguard/android/timevariance/timeline_type/N86/NetworkTypeForUI_N86_4509e61d; */
    public static Object N(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.java.lang.String) arg1).$hashCode();
                    i1 = -851952246;
                    if (i0 == i1) { block = 9; continue; }
                case 1:
                    i1 = 0x101cc;
                    if (i0 == i1) { block = 7; continue; }
                case 2:
                    i1 = 0x291f55;
                    if (i0 == i1) { block = 4; continue; }
                case 3:
                    block = 10; continue;
                case 4:
                    o0 = "WiFi";
                    iA1 = ((api.java.lang.String) arg1).$equals(o0);
                    if (iA1 != 0) { block = 6; continue; }
                case 5:
                    block = 10; continue;
                case 6:
                    arg1 = api.com.adguard.android.timevariance.timeline_type.N86.NetworkTypeForUI_N86_4509e61d.WiFi;
                    block = 12; continue;
                case 7:
                    o0 = "Any";
                    iA1 = ((api.java.lang.String) arg1).$equals(o0);
                    if (iA1 == 0) { block = 10; continue; }
                case 8:
                    arg1 = api.com.adguard.android.timevariance.timeline_type.N86.NetworkTypeForUI_N86_4509e61d.Any;
                    block = 12; continue;
                case 9:
                    o0 = "Cellular";
                    iA1 = ((api.java.lang.String) arg1).$equals(o0);
                    if (iA1 != 0) { block = 11; continue; }
                case 10:
                    iA1 = 0;
                    arg1 = null;
                    block = 12; continue;
                case 11:
                    arg1 = api.com.adguard.android.timevariance.timeline_type.N86.NetworkTypeForUI_N86_4509e61d.Cellular;
                case 12:
                    return arg1;
            }
        }
    }

    /** O(Ljava/lang/String;)LH1/w; */
    public static Object O(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.java.lang.String) arg1).$hashCode();
                    i1 = -643608097;
                    if (i0 == i1) { block = 9; continue; }
                case 1:
                    i1 = 0x50138628;
                    if (i0 == i1) { block = 6; continue; }
                case 2:
                    i1 = 0x752619a9;
                    if (i0 == i1) { block = 4; continue; }
                case 3:
                    block = 10; continue;
                case 4:
                    o0 = "LocalVpn";
                    iA1 = ((api.java.lang.String) arg1).$equals(o0);
                    if (iA1 == 0) { block = 10; continue; }
                case 5:
                    arg1 = api.H1.w.LocalVpn;
                    block = 12; continue;
                case 6:
                    o0 = "ManualProxy";
                    iA1 = ((api.java.lang.String) arg1).$equals(o0);
                    if (iA1 != 0) { block = 8; continue; }
                case 7:
                    block = 10; continue;
                case 8:
                    arg1 = api.H1.w.ManualProxy;
                    block = 12; continue;
                case 9:
                    o0 = "AutoProxy";
                    iA1 = ((api.java.lang.String) arg1).$equals(o0);
                    if (iA1 != 0) { block = 11; continue; }
                case 10:
                    iA1 = 0;
                    arg1 = null;
                    block = 12; continue;
                case 11:
                    arg1 = api.H1.w.AutoProxy;
                case 12:
                    return arg1;
            }
        }
    }

    /** P(Ljava/lang/String;)LH1/x; */
    public static Object P(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.java.lang.String) arg1).$hashCode();
                    switch (i0) {
                        case -1654014959: block = 17; continue;
                        case 2070624: block = 14; continue;
                        case 63946235: block = 11; continue;
                        case 85186592: block = 8; continue;
                        case 1774242234: block = 5; continue;
                        case 2138589785: block = 2; continue;
                    }
                case 1:
                    block = 18; continue;
                case 2:
                    o0 = "Google";
                    iA1 = ((api.java.lang.String) arg1).$equals(o0);
                    if (iA1 != 0) { block = 4; continue; }
                case 3:
                    block = 18; continue;
                case 4:
                    arg1 = api.H1.x.Google;
                    block = 20; continue;
                case 5:
                    o0 = "DuckDuckGo";
                    iA1 = ((api.java.lang.String) arg1).$equals(o0);
                    if (iA1 != 0) { block = 7; continue; }
                case 6:
                    block = 18; continue;
                case 7:
                    arg1 = api.H1.x.DuckDuckGo;
                    block = 20; continue;
                case 8:
                    o0 = "Yahoo";
                    iA1 = ((api.java.lang.String) arg1).$equals(o0);
                    if (iA1 != 0) { block = 10; continue; }
                case 9:
                    block = 18; continue;
                case 10:
                    arg1 = api.H1.x.Yahoo;
                    block = 20; continue;
                case 11:
                    o0 = "Baidu";
                    iA1 = ((api.java.lang.String) arg1).$equals(o0);
                    if (iA1 != 0) { block = 13; continue; }
                case 12:
                    block = 18; continue;
                case 13:
                    arg1 = api.H1.x.Baidu;
                    block = 20; continue;
                case 14:
                    o0 = "Bing";
                    iA1 = ((api.java.lang.String) arg1).$equals(o0);
                    if (iA1 != 0) { block = 16; continue; }
                case 15:
                    block = 18; continue;
                case 16:
                    arg1 = api.H1.x.Bing;
                    block = 20; continue;
                case 17:
                    o0 = "Yandex";
                    iA1 = ((api.java.lang.String) arg1).$equals(o0);
                    if (iA1 != 0) { block = 19; continue; }
                case 18:
                    iA1 = 0;
                    arg1 = null;
                    block = 20; continue;
                case 19:
                    arg1 = api.H1.x.Yandex;
                case 20:
                    return arg1;
            }
        }
    }

    /** Q(Ljava/lang/String;)LH1/y; */
    public static Object Q(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.java.lang.String) arg1).$hashCode();
                    switch (i0) {
                        case -1803461041: block = 11; continue;
                        case 2122646: block = 8; continue;
                        case 73417974: block = 5; continue;
                        case 657699568: block = 2; continue;
                    }
                case 1:
                    block = 13; continue;
                case 2:
                    o0 = "SystemDynamic";
                    iA1 = ((api.java.lang.String) arg1).$equals(o0);
                    if (iA1 != 0) { block = 4; continue; }
                case 3:
                    block = 13; continue;
                case 4:
                    arg1 = api.H1.y.SystemDynamic;
                    block = 14; continue;
                case 5:
                    o0 = "Light";
                    iA1 = ((api.java.lang.String) arg1).$equals(o0);
                    if (iA1 != 0) { block = 7; continue; }
                case 6:
                    block = 13; continue;
                case 7:
                    arg1 = api.H1.y.Light;
                    block = 14; continue;
                case 8:
                    o0 = "Dark";
                    iA1 = ((api.java.lang.String) arg1).$equals(o0);
                    if (iA1 != 0) { block = 10; continue; }
                case 9:
                    block = 13; continue;
                case 10:
                    arg1 = api.H1.y.Dark;
                    block = 14; continue;
                case 11:
                    o0 = "System";
                    iA1 = ((api.java.lang.String) arg1).$equals(o0);
                    if (iA1 == 0) { block = 13; continue; }
                case 12:
                    arg1 = api.H1.y.System;
                    block = 14; continue;
                case 13:
                    iA1 = 0;
                    arg1 = null;
                case 14:
                    return arg1;
            }
        }
    }

    /** R(Ljava/lang/String;)LH1/z; */
    public static Object R(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.java.lang.String) arg1).$hashCode();
                    i1 = -1539719193;
                    if (i0 == i1) { block = 10; continue; }
                case 1:
                    i1 = -684760187;
                    if (i0 == i1) { block = 7; continue; }
                case 2:
                    i1 = 0x1f8a10;
                    if (i0 == i1) { block = 4; continue; }
                case 3:
                    block = 11; continue;
                case 4:
                    o0 = "Beta";
                    iA1 = ((api.java.lang.String) arg1).$equals(o0);
                    if (iA1 != 0) { block = 6; continue; }
                case 5:
                    block = 11; continue;
                case 6:
                    arg1 = api.H1.z.Beta;
                    block = 13; continue;
                case 7:
                    o0 = "Nightly";
                    iA1 = ((api.java.lang.String) arg1).$equals(o0);
                    if (iA1 != 0) { block = 9; continue; }
                case 8:
                    block = 11; continue;
                case 9:
                    arg1 = api.H1.z.Nightly;
                    block = 13; continue;
                case 10:
                    o0 = "Release";
                    iA1 = ((api.java.lang.String) arg1).$equals(o0);
                    if (iA1 != 0) { block = 12; continue; }
                case 11:
                    iA1 = 0;
                    arg1 = null;
                    block = 13; continue;
                case 12:
                    arg1 = api.H1.z.Release;
                case 13:
                    return arg1;
            }
        }
    }

    /** S(Ln4/g;Ll4/c;Lo4/b;Ljava/lang/String;)V */
    public static void S(Object self, Object arg1, Object arg2, Object arg3, Object arg4) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.k0.d) self).k;
        o1 = api.k0.d$e.$allocate();
        ((api.k0.d$e) o1).$init(self, arg3, arg1, arg2);
        ((api.X3.c) o0).a(arg4, o1);
        return;
    }

    /** W(Lo4/b;Ll4/c;Ljava/util/List;)V */
    public static void W(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null, o12 = null, o13 = null, o14 = null, o15 = null, o16 = null, o17 = null, o18 = null, o19 = null;
        int i4 = 0, i5 = 0, i6 = 0, i7 = 0, i8 = 0, i9 = 0, i10 = 0, i11 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = self;
                    o1 = arg1;
                    o2 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o2).$init();
                    o3 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o3).$init();
                    o4 = api.java.util.HashMap.$allocate();
                    ((api.java.util.HashMap) o4).$init();
                    o5 = ((api.java.lang.Iterable) arg3).iterator();
                case 1:
                    i6 = ((api.java.util.Iterator) o5).hasNext();
                    i7 = 0;
                    o7 = null;
                    if (i6 == 0) { block = 19; continue; }
                case 2:
                    o6 = ((api.java.util.Iterator) o5).next();
                    o6 = bridge.Runtime.cast(o6, api.com.adguard.android.timevariance.timeline_type.N86.a.class);
                    o8 = ((api.com.adguard.android.timevariance.timeline_type.N86.a) o6).a();
                    if (o8 != null) { block = 4; continue; }
                case 3:
                    arg3 = o5;
                    block = 18; continue;
                case 4:
                    i9 = ((api.com.adguard.android.timevariance.timeline_type.N86.b) o8).f();
                    o9 = api.java.lang.Integer.valueOf(i9);
                    i10 = ((api.java.lang.Number) o9).intValue();
                    if (i10 <= 0) { block = 6; continue; }
                case 5:
                    o7 = o9;
                case 6:
                    if (o7 == null) { block = 3; continue; }
                case 7:
                    i10 = ((api.java.lang.Integer) o7).intValue();
                    i11 = ((api.com.adguard.android.timevariance.timeline_type.N86.b) o8).b();
                    o12 = ((api.com.adguard.android.timevariance.timeline_type.N86.b) o8).h();
                    if (o12 != null) { block = 9; continue; }
                case 8:
                    block = 3; continue;
                case 9:
                    o13 = ((api.com.adguard.android.timevariance.timeline_type.N86.b) o8).a();
                    o14 = ((api.com.adguard.android.timevariance.timeline_type.N86.b) o8).l();
                    o9 = ((api.com.adguard.android.timevariance.timeline_type.N86.b) o8).d();
                    if (o9 != null) { block = 11; continue; }
                case 10:
                    o9 = api.com.adguard.android.timevariance.timeline_type.N86.FilterGroup_N86_4509e61d.Custom;
                case 11:
                    o15 = o9;
                    o16 = ((api.com.adguard.android.timevariance.timeline_type.N86.b) o8).j();
                    o17 = ((api.com.adguard.android.timevariance.timeline_type.N86.b) o8).e();
                    o18 = ((api.com.adguard.android.timevariance.timeline_type.N86.b) o8).k();
                    o19 = ((api.com.adguard.android.timevariance.timeline_type.N86.b) o8).g();
                    o9 = ((api.com.adguard.android.timevariance.timeline_type.N86.b) o8).c();
                    if (o9 == null) { block = 3; continue; }
                case 12:
                    o8 = ((api.com.adguard.android.timevariance.timeline_type.N86.b) o8).i();
                    if (o8 == null) { block = 15; continue; }
                case 13:
                    i8 = ((api.java.lang.Integer) o8).intValue();
                case 14:
                    arg3 = o5;
                    block = 16; continue;
                case 15:
                    i8 = 0;
                    o8 = null;
                    block = 14; continue;
                case 16:
                    o5 = api.com.adguard.android.timevariance.timeline_type.N86.f.$allocate();
                    o1 = o9;
                    o9 = o5;
                    ((api.com.adguard.android.timevariance.timeline_type.N86.f) o9).$init(i10, i11, o12, o13, o14, o15, o16, o17, o18, o19);
                    ((api.java.util.ArrayList) o2).add(o5);
                    o5 = api.H1.f.$allocate();
                    o8 = api.java.lang.Integer.valueOf(i8);
                    ((api.H1.f) o5).$init(o7, o1, o8);
                    ((api.java.util.ArrayList) o3).add(o5);
                    o1 = ((api.com.adguard.android.timevariance.timeline_type.N86.a) o6).b();
                    if (o1 == null) { block = 18; continue; }
                case 17:
                    ((api.java.util.Map) o4).put(o7, o1);
                case 18:
                    o1 = arg1;
                    o5 = arg3;
                    block = 1; continue;
                case 19:
                    o1 = ((api.java.util.Map) o4).entrySet();
                    o1 = ((api.java.util.Set) o1).iterator();
                case 20:
                    i4 = ((api.java.util.Iterator) o1).hasNext();
                    if (i4 == 0) { block = 22; continue; }
                case 21:
                    o4 = ((api.java.util.Iterator) o1).next();
                    o4 = bridge.Runtime.cast(o4, api.java.util.Map$Entry.class);
                    o5 = ((api.java.util.Map$Entry) o4).getKey();
                    o5 = bridge.Runtime.cast(o5, api.java.lang.Number.class);
                    i5 = ((api.java.lang.Number) o5).intValue();
                    o4 = ((api.java.util.Map$Entry) o4).getValue();
                    o4 = bridge.Runtime.cast(o4, api.java.lang.String.class);
                    o6 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o6).$init();
                    o8 = "/files/dns_filters/filter_";
                    ((api.java.lang.StringBuilder) o6).append(o8);
                    ((api.java.lang.StringBuilder) o6).append(i5);
                    o5 = ".txt";
                    ((api.java.lang.StringBuilder) o6).append(o5);
                    o5 = ((api.java.lang.StringBuilder) o6).$toString();
                    o6 = arg2;
                    ((api.k0.d) o0).Y(o6, o4, o5);
                    block = 20; continue;
                case 22:
                    o1 = api.f7.q.Z0(o2);
                    o1 = api.x3.g.b(o1);
                    o1 = bridge.Runtime.cast(o1, api.java.util.List.class);
                    if (o1 == null) { block = 24; continue; }
                case 23:
                    o2 = api.a4.b.$allocate();
                    ((api.a4.b) o2).$init(o1);
                    block = 25; continue;
                case 24:
                    o2 = o7;
                case 25:
                    o1 = "dns_filters_list";
                    o4 = arg1;
                    ((api.k0.d) o0).i0(o4, o1, o2);
                    o1 = api.f7.q.Z0(o3);
                    o1 = api.x3.g.b(o1);
                    o1 = bridge.Runtime.cast(o1, api.java.util.List.class);
                    if (o1 == null) { block = 27; continue; }
                case 26:
                    o7 = api.a4.b.$allocate();
                    ((api.a4.b) o7).$init(o1);
                case 27:
                    o1 = "dns_filters_meta";
                    ((api.k0.d) o0).i0(o4, o1, o7);
                    return;
            }
        }
    }

    /** c(Landroid/net/Uri;)LL/j; */
    public static Object c(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null;
        int i4 = 0, i5 = 0, i6 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "uri";
                    api.kotlin.jvm.internal.p.g(arg1, o0);
                    o0 = api.L.m.$allocate();
                    o1 = ((api.k0.d) self).j;
                    o2 = ((api.k0.d) self).l;
                    ((api.L.m) o0).$init(o1, o2);
                case 1:
                    try {
                        o1 = ((api.L.m) o0).b();
                        o2 = ((api.n4.g) o1).d();
                        o3 = api.o4.c$a.$allocate();
                        o4 = "base";
                        o5 = ((api.k0.d) self).i;
                        ((api.o4.c$a) o3).$init(o4, o5);
                        o3 = ((api.n4.g) o1).e(o3);
                        i4 = ((api.k0.g) self).i(arg1);
                        if (i4 != 0) { block = 5; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 2:
                    try {
                        o1 = api.k0.d.p;
                        o2 = api.java.lang.StringBuilder.$allocate();
                        ((api.java.lang.StringBuilder) o2).$init();
                        o3 = "Failed to load ZIP structure from URI: ";
                        ((api.java.lang.StringBuilder) o2).append(o3);
                        ((api.java.lang.StringBuilder) o2).append$2(arg1);
                        arg1 = ((api.java.lang.StringBuilder) o2).$toString();
                        ((api.C3.n) o1).error(arg1);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 3:
                    ((api.k0.g) self).e();
                    return o0;
                case 4:
                    arg1 = caughtError;
                    block = 17; continue;
                case 5:
                    try {
                        arg1 = ((api.k0.g) self).h();
                        arg1 = ((api.java.lang.Iterable) arg1).iterator();
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 6:
                    try {
                        i4 = ((api.java.util.Iterator) arg1).hasNext();
                        if (i4 == 0) { block = 16; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 7:
                    try {
                        o4 = ((api.java.util.Iterator) arg1).next();
                        o4 = bridge.Runtime.cast(o4, api.r4.i.class);
                        o5 = api.java.io.File.$allocate();
                        o6 = ((api.r4.i) o4).a();
                        ((api.java.io.File) o5).$init(o6);
                        o5 = api.q7.i.m(o5);
                        o6 = api.B5.a.Json;
                        o6 = ((api.B5.a) o6).getExtension();
                        i6 = api.kotlin.jvm.internal.p.b(o5, o6);
                        if (i6 == 0) { block = 11; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 8:
                    try {
                        o4 = ((api.r4.i) o4).a();
                        o4 = ((api.k0.g) self).k(o4);
                        if (o4 != null) { block = 10; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 9:
                    try {
                        block = 6; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 10:
                    try {
                        ((api.k0.d) self).S(o1, o2, o3, o4);
                        block = 6; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 11:
                    try {
                        o6 = api.B5.a.Manifest;
                        o6 = ((api.B5.a) o6).getExtension();
                        i5 = api.kotlin.jvm.internal.p.b(o5, o6);
                        if (i5 == 0) { block = 6; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 12:
                    try {
                        o4 = ((api.r4.i) o4).a();
                        o4 = ((api.k0.g) self).k(o4);
                        if (o4 != null) { block = 14; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 13:
                    try {
                        block = 6; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 14:
                    try {
                        o5 = ((api.k0.d) self).k;
                        o6 = api.N.a.$allocate();
                        ((api.N.a) o6).$init();
                        o4 = ((api.X3.c) o5).b(o4, o6);
                        o4 = bridge.Runtime.cast(o4, api.N.a.class);
                        ((api.k0.d) self).x0(o4, o3);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 15:
                    block = 6; continue;
                case 16:
                    ((api.k0.g) self).e();
                    return o0;
                case 17:
                    ((api.k0.g) self).e();
                    throw (Throwable) arg1;
            }
        }
    }

    /** k0(Ln4/g;Ljava/lang/String;Lc4/a;)Z */
    public static int k0(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null;
        int i0 = 0, i1 = 0, i2 = 0, i4 = 0, i5 = 0, i6 = 0, iA3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.o4.c$a.$allocate();
                    o1 = "localizations";
                    o2 = ((api.k0.d) self).i;
                    ((api.o4.c$a) o0).$init(o1, o2);
                    arg1 = ((api.n4.g) arg1).e(o0);
                    o0 = "FiltersLocalizations";
                    i0 = api.kotlin.jvm.internal.p.b(arg2, o0);
                    i1 = 1;
                    i2 = 0;
                    o2 = null;
                    if (i0 == 0) { block = 9; continue; }
                case 1:
                    if (arg3 == null) { block = 25; continue; }
                case 2:
                    o0 = ((api.k0.d) self).m;
                    arg2 = ((api.c4.a) arg3).q(arg2, o0);
                    arg2 = bridge.Runtime.cast(arg2, api.java.util.Map.class);
                    if (arg2 == null) { block = 25; continue; }
                case 3:
                    arg2 = ((api.java.util.Map) arg2).entrySet();
                    arg2 = ((api.java.util.Set) arg2).iterator();
                case 4:
                    iA3 = ((api.java.util.Iterator) arg2).hasNext();
                    if (iA3 == 0) { block = 25; continue; }
                case 5:
                    arg3 = ((api.java.util.Iterator) arg2).next();
                    arg3 = bridge.Runtime.cast(arg3, api.java.util.Map$Entry.class);
                    o0 = ((api.java.util.Map$Entry) arg3).getKey();
                    o0 = bridge.Runtime.cast(o0, api.java.lang.Number.class);
                    i0 = ((api.java.lang.Number) o0).intValue();
                    arg3 = ((api.java.util.Map$Entry) arg3).getValue();
                    arg3 = bridge.Runtime.cast(arg3, api.java.util.Map.class);
                    o3 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o3).$init();
                    o4 = "filter_";
                    ((api.java.lang.StringBuilder) o3).append(o4);
                    ((api.java.lang.StringBuilder) o3).append(i0);
                    o0 = ((api.java.lang.StringBuilder) o3).$toString();
                    arg3 = api.x3.o.b(arg3);
                    if (arg3 == null) { block = 7; continue; }
                case 6:
                    o3 = api.b4.c.$allocate();
                    ((api.b4.c) o3).$init(arg3);
                    block = 8; continue;
                case 7:
                    o3 = o2;
                case 8:
                    ((api.k0.d) self).i0(arg1, o0, o3);
                    block = 4; continue;
                case 9:
                    o0 = "TagsLocalizations";
                    i0 = api.kotlin.jvm.internal.p.b(arg2, o0);
                    if (i0 == 0) { block = 24; continue; }
                case 10:
                    if (arg3 == null) { block = 25; continue; }
                case 11:
                    o0 = ((api.k0.d) self).n;
                    arg2 = ((api.c4.a) arg3).q(arg2, o0);
                    arg2 = bridge.Runtime.cast(arg2, api.java.util.Map.class);
                    if (arg2 == null) { block = 25; continue; }
                case 12:
                    arg2 = ((api.java.util.Map) arg2).entrySet();
                    arg2 = ((api.java.util.Set) arg2).iterator();
                case 13:
                    iA3 = ((api.java.util.Iterator) arg2).hasNext();
                    if (iA3 == 0) { block = 25; continue; }
                case 14:
                    arg3 = ((api.java.util.Iterator) arg2).next();
                    arg3 = bridge.Runtime.cast(arg3, api.java.util.Map$Entry.class);
                    o0 = ((api.java.util.Map$Entry) arg3).getKey();
                    o0 = bridge.Runtime.cast(o0, api.java.lang.Number.class);
                    i0 = ((api.java.lang.Number) o0).intValue();
                    arg3 = ((api.java.util.Map$Entry) arg3).getValue();
                    arg3 = bridge.Runtime.cast(arg3, api.java.util.Map.class);
                    o3 = api.java.util.LinkedHashMap.$allocate();
                    ((api.java.util.LinkedHashMap) o3).$init();
                    arg3 = ((api.java.util.Map) arg3).entrySet();
                    arg3 = ((api.java.util.Set) arg3).iterator();
                case 15:
                    i4 = ((api.java.util.Iterator) arg3).hasNext();
                    if (i4 == 0) { block = 20; continue; }
                case 16:
                    o4 = ((api.java.util.Iterator) arg3).next();
                    o4 = bridge.Runtime.cast(o4, api.java.util.Map$Entry.class);
                    o5 = ((api.java.util.Map$Entry) o4).getValue();
                    o5 = bridge.Runtime.cast(o5, api.H1.m.class);
                    o6 = ((api.H1.m) o5).b();
                    i6 = ((api.java.lang.CharSequence) o6).length();
                    if (i6 <= 0) { block = 18; continue; }
                case 17:
                    block = 19; continue;
                case 18:
                    o5 = ((api.H1.m) o5).a();
                    i5 = ((api.java.lang.CharSequence) o5).length();
                    if (i5 <= 0) { block = 15; continue; }
                case 19:
                    o5 = ((api.java.util.Map$Entry) o4).getKey();
                    o4 = ((api.java.util.Map$Entry) o4).getValue();
                    ((api.java.util.AbstractMap) o3).put(o5, o4);
                    block = 15; continue;
                case 20:
                    arg3 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) arg3).$init();
                    o4 = "tag_";
                    ((api.java.lang.StringBuilder) arg3).append(o4);
                    ((api.java.lang.StringBuilder) arg3).append(i0);
                    arg3 = ((api.java.lang.StringBuilder) arg3).$toString();
                    o0 = api.x3.o.b(o3);
                    if (o0 == null) { block = 22; continue; }
                case 21:
                    o0 = api.b4.c.$allocate();
                    ((api.b4.c) o0).$init(o3);
                    block = 23; continue;
                case 22:
                    o0 = o2;
                case 23:
                    ((api.k0.d) self).i0(arg1, arg3, o0);
                    block = 13; continue;
                case 24:
                    i1 = 0;
                    o1 = null;
                case 25:
                    return i1;
            }
        }
    }

    /** n0(Lo4/b;Lk0/d$b;Ljava/util/Map;)Z */
    public static int n0(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null, o10 = null, o11 = null, o12 = null, o13 = null, o15 = null;
        int i1 = 0, i6 = 0, i7 = 0, i8 = 0, i9 = 0, i10 = 0, i11 = 0, i12 = 0, i13 = 0, i14 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = self;
                    o1 = arg1;
                    o2 = api.f7.L.w(arg3);
                    o3 = api.e4.d.$allocate();
                    o4 = "filtering_permissions_list";
                    ((api.e4.d) o3).$init(o4);
                    o5 = api.k0.d$J.$allocate();
                    ((api.k0.d$J) o5).$init(o0);
                    i6 = 0;
                    o6 = null;
                    o3 = ((api.o4.b) o1).c(o3, o6, o5);
                    o3 = bridge.Runtime.cast(o3, api.java.util.List.class);
                    if (o3 == null) { block = 3; continue; }
                case 1:
                    o3 = api.f7.q.b1(o3);
                    if (o3 == null) { block = 3; continue; }
                case 2:
                    block = 4; continue;
                case 3:
                    o3 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o3).$init();
                case 4:
                    o5 = api.k0.d$I.$allocate();
                    o7 = arg2;
                    ((api.k0.d$I) o5).$init(o7);
                    o7 = ((api.java.lang.Iterable) o3).iterator();
                case 5:
                    i8 = ((api.java.util.Iterator) o7).hasNext();
                    if (i8 == 0) { block = 14; continue; }
                case 6:
                    o8 = ((api.java.util.Iterator) o7).next();
                    o8 = bridge.Runtime.cast(o8, api.H1.s.class);
                    o9 = ((api.H1.s) o8).c();
                    o9 = ((api.java.lang.Iterable) o9).iterator();
                case 7:
                    i10 = ((api.java.util.Iterator) o9).hasNext();
                    if (i10 == 0) { block = 10; continue; }
                case 8:
                    o10 = ((api.java.util.Iterator) o9).next();
                    i11 = ((api.java.util.Map) o2).containsKey(o10);
                    if (i11 == 0) { block = 7; continue; }
                case 9:
                    o9 = ((api.java.util.Map) o2).get(o10);
                    block = 11; continue;
                case 10:
                    o9 = o6;
                case 11:
                    ((api.kotlin.jvm.functions.Function2) o5).invoke(o8, o9);
                    o8 = ((api.H1.s) o8).c();
                    o8 = ((api.java.lang.Iterable) o8).iterator();
                case 12:
                    i9 = ((api.java.util.Iterator) o8).hasNext();
                    if (i9 == 0) { block = 5; continue; }
                case 13:
                    o9 = ((api.java.util.Iterator) o8).next();
                    o9 = bridge.Runtime.cast(o9, api.java.lang.String.class);
                    ((api.java.util.Map) o2).remove(o9);
                    block = 12; continue;
                case 14:
                    o6 = api.java.util.ArrayList.$allocate();
                    i7 = ((api.java.util.Map) o2).size();
                    ((api.java.util.ArrayList) o6).$init(i7);
                    o2 = ((api.java.util.Map) o2).entrySet();
                    o2 = ((api.java.util.Set) o2).iterator();
                case 15:
                    i7 = ((api.java.util.Iterator) o2).hasNext();
                    if (i7 == 0) { block = 17; continue; }
                case 16:
                    o7 = ((api.java.util.Iterator) o2).next();
                    o7 = bridge.Runtime.cast(o7, api.java.util.Map$Entry.class);
                    o8 = ((api.java.util.Map$Entry) o7).getKey();
                    o8 = bridge.Runtime.cast(o8, api.java.lang.String.class);
                    o7 = ((api.java.util.Map$Entry) o7).getValue();
                    o7 = bridge.Runtime.cast(o7, api.java.lang.Boolean.class);
                    o15 = api.H1.s.$allocate();
                    o10 = api.f7.q.e(o8);
                    i14 = 14;
                    i8 = 0;
                    o8 = null;
                    i11 = 0;
                    o11 = null;
                    i12 = 0;
                    o12 = null;
                    i13 = 0;
                    o13 = null;
                    o9 = o15;
                    arg2 = o2;
                    o2 = o15;
                    o15 = o8;
                    ((api.H1.s) o9).$init(o10, o11, o12, o13, i14, o15);
                    ((api.kotlin.jvm.functions.Function2) o5).invoke(o2, o7);
                    ((api.java.util.Collection) o6).add(o2);
                    o2 = arg2;
                    block = 15; continue;
                case 17:
                    ((api.java.util.List) o3).addAll(o6);
                    o2 = api.e4.d.$allocate();
                    ((api.e4.d) o2).$init(o4);
                    o4 = ((api.e4.d) o2).getValue();
                    o5 = api.a4.b.$allocate();
                    ((api.a4.b) o5).$init(o3);
                    ((api.k0.d) o0).i0(o1, o4, o5);
                    i1 = ((api.o4.b) o1).l(o2);
                    return i1;
            }
        }
    }

    /** o0(Lo4/b;Ljava/lang/String;Lc4/a;)Z */
    public static int o0(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0, iA2 = 0, iA3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.java.lang.String) arg2).$hashCode();
                    i1 = 0;
                    o1 = null;
                    switch (i0) {
                        case -366887118: block = 25; continue;
                        case -275196905: block = 22; continue;
                        case -185230922: block = 19; continue;
                        case -122043862: block = 11; continue;
                        case 1340603706: block = 8; continue;
                        case 1733307273: block = 5; continue;
                        case 1848844562: block = 2; continue;
                    }
                case 1:
                    block = 28; continue;
                case 2:
                    o0 = "CanShowCreateShortcutXiaomiDialog";
                    i0 = ((api.java.lang.String) arg2).$equals(o0);
                    if (i0 != 0) { block = 4; continue; }
                case 3:
                    block = 28; continue;
                case 4:
                    o0 = "can_show_create_shortcut_xiaomi_dialog";
                    arg2 = ((api.c4.a) arg3).g(arg2);
                    i1 = ((api.k0.d) self).U(arg1, o0, arg2);
                    block = 28; continue;
                case 5:
                    o0 = "BrowserDefaultDialogWasShown";
                    i0 = ((api.java.lang.String) arg2).$equals(o0);
                    if (i0 != 0) { block = 7; continue; }
                case 6:
                    block = 28; continue;
                case 7:
                    o0 = "browser_default_dialog_was_shown";
                    arg2 = ((api.c4.a) arg3).g(arg2);
                    i1 = ((api.k0.d) self).U(arg1, o0, arg2);
                    block = 28; continue;
                case 8:
                    o0 = "SearchSuggestionsEnabled";
                    i0 = ((api.java.lang.String) arg2).$equals(o0);
                    if (i0 != 0) { block = 10; continue; }
                case 9:
                    block = 28; continue;
                case 10:
                    o0 = "search_suggestions_enabled";
                    arg2 = ((api.c4.a) arg3).g(arg2);
                    i1 = ((api.k0.d) self).U(arg1, o0, arg2);
                    block = 28; continue;
                case 11:
                    o0 = "SearchEngine";
                    i0 = ((api.java.lang.String) arg2).$equals(o0);
                    if (i0 != 0) { block = 13; continue; }
                case 12:
                    block = 28; continue;
                case 13:
                    arg2 = ((api.c4.a) arg3).p(arg2);
                    iA3 = (arg2 instanceof api.java.lang.String ? 1 : 0);
                    if (iA3 == 0) { block = 28; continue; }
                case 14:
                    arg2 = ((api.k0.d) self).P(arg2);
                    if (arg2 == null) { block = 16; continue; }
                case 15:
                    iA2 = ((api.H1.x) arg2).getCode();
                    arg2 = api.java.lang.Integer.valueOf(iA2);
                    block = 17; continue;
                case 16:
                    iA2 = 0;
                    arg2 = null;
                case 17:
                    if (arg2 == null) { block = 28; continue; }
                case 18:
                    arg3 = api.e4.d.$allocate();
                    o0 = "search_engine";
                    ((api.e4.d) arg3).$init(o0);
                    ((api.o4.b) arg1).t(arg3, arg2);
                    i1 = ((api.o4.b) arg1).l(arg3);
                    block = 28; continue;
                case 19:
                    o0 = "EnabledSearchSuggestionsDialogWasShown";
                    i0 = ((api.java.lang.String) arg2).$equals(o0);
                    if (i0 != 0) { block = 21; continue; }
                case 20:
                    block = 28; continue;
                case 21:
                    o0 = "enable_search_suggestion_dialog_was_shown";
                    arg2 = ((api.c4.a) arg3).g(arg2);
                    i1 = ((api.k0.d) self).U(arg1, o0, arg2);
                    block = 28; continue;
                case 22:
                    o0 = "CountOfOpeningPrivateBrowser";
                    i0 = ((api.java.lang.String) arg2).$equals(o0);
                    if (i0 != 0) { block = 24; continue; }
                case 23:
                    block = 28; continue;
                case 24:
                    o0 = "count_of_opening_private_browser";
                    arg2 = ((api.c4.a) arg3).b(arg2);
                    i1 = ((api.k0.d) self).g0(arg1, o0, arg2);
                    block = 28; continue;
                case 25:
                    o0 = "CreateShortcutDialogWasShown";
                    i0 = ((api.java.lang.String) arg2).$equals(o0);
                    if (i0 != 0) { block = 27; continue; }
                case 26:
                    block = 28; continue;
                case 27:
                    o0 = "create_shortcut_dialog_was_shown";
                    arg2 = ((api.c4.a) arg3).g(arg2);
                    i1 = ((api.k0.d) self).U(arg1, o0, arg2);
                case 28:
                    return i1;
            }
        }
    }
}
