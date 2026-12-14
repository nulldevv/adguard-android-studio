package lowered.K;

/** K.d */
public final class d {
    /** LK/d$a; */
    public static Object f;
    /** LF2/n; */
    public static Object g;
    /** Lo3/a; */
    public Object a;
    /** LM/b; */
    public Object b;
    /** Lu3/b; */
    public Object c;
    /** La3/c; */
    public Object d;
    public String e;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = api.K.d$a.$allocate();
        i1 = 0;
        o1 = null;
        ((api.K.d$a) o0).$init(o1);
        api.K.d.f = o0;
        o0 = api.F2.q.a;
        o1 = api.K.d.class;
        o1 = api.kotlin.jvm.internal.G.b(o1);
        o0 = ((api.F2.q) o0).b(o1);
        api.K.d.g = o0;
        return;
    }

    /** <init>(Lo3/a;LM/b;Lu3/b;La3/c;Ljava/lang/String;)V */
    public static void initialize(Object self, Object arg1, Object arg2, Object arg3, Object arg4, Object arg5) throws Throwable {
        Object o0 = null;
        o0 = "fsAdapter";
        api.kotlin.jvm.internal.p.f(arg1, o0);
        o0 = "converter";
        api.kotlin.jvm.internal.p.f(arg2, o0);
        o0 = "zipperFactory";
        api.kotlin.jvm.internal.p.f(arg3, o0);
        o0 = "jsonSerializer";
        api.kotlin.jvm.internal.p.f(arg4, o0);
        o0 = "appVersion";
        api.kotlin.jvm.internal.p.f(arg5, o0);
        ((api.java.lang.Object) self).$init();
        ((api.K.d) self).a = arg1;
        ((api.K.d) self).b = arg2;
        ((api.K.d) self).c = arg3;
        ((api.K.d) self).d = arg4;
        ((api.K.d) self).e = arg5;
        return;
    }

    /** a(Lc0/b;LY/b;LN/b;LO/a;LT/b;LU/b;LV/b;LW/b;LX/b;La0/b;Lb0/b;LQ/d;LR/d;LP/d;Ld0/b;Le0/b;LZ/a;LS/c;)LJ/c; */
    public static Object a(Object self, Object arg1, Object arg2, Object arg3, Object arg4, Object arg5, Object arg6, Object arg7, Object arg8, Object arg9, Object arg10, Object arg11, Object arg12, Object arg13, Object arg14, Object arg15, Object arg16, Object arg17, Object arg18) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null, o10 = null, o11 = null, o12 = null, o13 = null, o14 = null, o15 = null, o16 = null;
        o0 = "settingsImpexParamsProvider";
        o1 = arg1;
        api.kotlin.jvm.internal.p.f(o1, o0);
        o0 = "plusSettingsImpexParamsProvider";
        o2 = arg2;
        api.kotlin.jvm.internal.p.f(o2, o0);
        o0 = "automationSettingsImpexParamsProvider";
        o3 = arg3;
        api.kotlin.jvm.internal.p.f(o3, o0);
        o0 = "conflictCaseImpexParamsProvider";
        o4 = arg4;
        api.kotlin.jvm.internal.p.f(o4, o0);
        o0 = "firewallSettingsImpexParamsProvider";
        o5 = arg5;
        api.kotlin.jvm.internal.p.f(o5, o0);
        o0 = "httpsFilteringSettingsImpexParamsProvider";
        o6 = arg6;
        api.kotlin.jvm.internal.p.f(o6, o0);
        o0 = "integrationSettingsImpexParamsProvider";
        o7 = arg7;
        api.kotlin.jvm.internal.p.f(o7, o0);
        o0 = "localizationSettingsImpexParamsProvider";
        o8 = arg8;
        api.kotlin.jvm.internal.p.f(o8, o0);
        o0 = "outboundProxySettingsImpexParamsProvider";
        o9 = arg9;
        api.kotlin.jvm.internal.p.f(o9, o0);
        o0 = "protectionSettingsImpexParamsProvider";
        o10 = arg10;
        api.kotlin.jvm.internal.p.f(o10, o0);
        o0 = "samsungPaySettingsImpexParamsProvider";
        o11 = arg11;
        api.kotlin.jvm.internal.p.f(o11, o0);
        o0 = "extensionsSettingsImpexParamsProvider";
        o12 = arg12;
        api.kotlin.jvm.internal.p.f(o12, o0);
        o0 = "filteringSettingsImpexParamsProvider";
        o13 = arg13;
        api.kotlin.jvm.internal.p.f(o13, o0);
        o0 = "dnsSettingsImpexParamsProvider";
        o14 = arg14;
        api.kotlin.jvm.internal.p.f(o14, o0);
        o0 = "uiSettingsImpexParamsProvider";
        o15 = arg15;
        api.kotlin.jvm.internal.p.f(o15, o0);
        o0 = "vpnSettingsImpexParamsProvider";
        o1 = arg16;
        api.kotlin.jvm.internal.p.f(o1, o0);
        o0 = "privateBrowserImpexParamsProvider";
        o1 = arg17;
        api.kotlin.jvm.internal.p.f(o1, o0);
        o0 = "filteringLogImpexParamsProvider";
        o1 = arg18;
        api.kotlin.jvm.internal.p.f(o1, o0);
        o0 = api.J.c.$allocate();
        ((api.J.c) o0).$init();
        o16 = ((api.M.e) arg1).P1();
        o1 = o16;
        o1 = bridge.Runtime.cast(o1, api.c0.a.class);
        ((api.J.c) o0).H(o1);
        o1 = ((api.M.e) arg13).P1();
        o1 = bridge.Runtime.cast(o1, api.R.c.class);
        ((api.J.c) o0).x(o1);
        o1 = ((api.M.e) arg14).P1();
        o1 = bridge.Runtime.cast(o1, api.P.c.class);
        ((api.J.c) o0).u(o1);
        o1 = ((api.M.e) arg6).P1();
        o1 = bridge.Runtime.cast(o1, api.U.a.class);
        ((api.J.c) o0).z(o1);
        o1 = ((api.M.e) arg9).P1();
        o1 = bridge.Runtime.cast(o1, api.X.a.class);
        ((api.J.c) o0).C(o1);
        o1 = ((api.M.e) arg10).P1();
        o1 = bridge.Runtime.cast(o1, api.a0.a.class);
        ((api.J.c) o0).F(o1);
        o1 = ((api.M.e) arg12).P1();
        o1 = bridge.Runtime.cast(o1, api.Q.c.class);
        ((api.J.c) o0).v(o1);
        o1 = ((api.M.e) arg5).P1();
        o1 = bridge.Runtime.cast(o1, api.T.a.class);
        ((api.J.c) o0).y(o1);
        o1 = ((api.M.e) arg11).P1();
        o1 = bridge.Runtime.cast(o1, api.b0.a.class);
        ((api.J.c) o0).G(o1);
        o1 = ((api.M.e) arg4).P1();
        o1 = bridge.Runtime.cast(o1, api.O.b.class);
        ((api.J.c) o0).t(o1);
        o1 = ((api.M.e) arg3).P1();
        o1 = bridge.Runtime.cast(o1, api.N.a.class);
        ((api.J.c) o0).s(o1);
        o1 = ((api.M.e) arg2).P1();
        o1 = bridge.Runtime.cast(o1, api.Y.a.class);
        ((api.J.c) o0).D(o1);
        o1 = ((api.M.e) arg7).P1();
        o1 = bridge.Runtime.cast(o1, api.V.a.class);
        ((api.J.c) o0).A(o1);
        o1 = ((api.M.e) arg8).P1();
        o1 = bridge.Runtime.cast(o1, api.W.a.class);
        ((api.J.c) o0).B(o1);
        o1 = ((api.M.e) arg15).P1();
        o1 = bridge.Runtime.cast(o1, api.d0.a.class);
        ((api.J.c) o0).I(o1);
        o1 = ((api.M.e) arg16).P1();
        o1 = bridge.Runtime.cast(o1, api.e0.a.class);
        ((api.J.c) o0).J(o1);
        o1 = ((api.M.e) arg17).P1();
        o1 = bridge.Runtime.cast(o1, api.Z.b.class);
        ((api.J.c) o0).E(o1);
        o1 = ((api.M.e) arg18).P1();
        o1 = bridge.Runtime.cast(o1, api.S.a.class);
        ((api.J.c) o0).w(o1);
        return o0;
    }

    /** b(Landroid/net/Uri;Lg0/b;LJ/c;)Lf0/b; */
    public static Object b(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null;
        int i1 = 0, iA1 = 0;
        long l1 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "uri";
                    api.kotlin.jvm.internal.p.f(arg1, o0);
                    o0 = "terminal";
                    api.kotlin.jvm.internal.p.f(arg2, o0);
                    o0 = "dataToExport";
                    api.kotlin.jvm.internal.p.f(arg3, o0);
                    o0 = ((api.K.d) self).a;
                    o0 = ((api.o3.a) o0).b();
                    l1 = api.java.lang.System.currentTimeMillis();
                    o3 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o3).$init();
                    o4 = "storage_export_";
                    ((api.java.lang.StringBuilder) o3).append(o4);
                    ((api.java.lang.StringBuilder) o3).append(l1);
                    o1 = ((api.java.lang.StringBuilder) o3).$toString();
                    o0 = ((api.o3.c) o0).b(o1);
                    o1 = ((api.K.d) self).a;
                    i1 = ((api.o3.a) o1).r(o0);
                    if (i1 != 0) { block = 2; continue; }
                case 1:
                    o1 = ((api.K.d) self).a;
                    ((api.o3.a) o1).n(o0);
                case 2:
                    o1 = api.K.d$b.$allocate();
                    o2 = ((api.K.d) self).a;
                    o3 = ((api.K.d) self).d;
                    ((api.K.d$b) o1).$init(o2, o0, o3);
                    o2 = ((api.J.c) arg3).p();
                    o3 = "settings";
                    ((api.K.d$b) o1).a(o3, o2);
                    o2 = "plus_settings";
                    o3 = ((api.J.c) arg3).l();
                    ((api.K.d$b) o1).a(o2, o3);
                    o2 = "automation_settings";
                    o3 = ((api.J.c) arg3).a();
                    ((api.K.d$b) o1).a(o2, o3);
                    o2 = "conflict_case_settings";
                    o3 = ((api.J.c) arg3).b();
                    ((api.K.d$b) o1).a(o2, o3);
                    o2 = "firewall_settings";
                    o3 = ((api.J.c) arg3).g();
                    ((api.K.d$b) o1).a(o2, o3);
                    o2 = "https_filtering_settings";
                    o3 = ((api.J.c) arg3).h();
                    ((api.K.d$b) o1).a(o2, o3);
                    o2 = "integration_settings";
                    o3 = ((api.J.c) arg3).i();
                    ((api.K.d$b) o1).a(o2, o3);
                    o2 = "localization_settings";
                    o3 = ((api.J.c) arg3).j();
                    ((api.K.d$b) o1).a(o2, o3);
                    o2 = "outbound_proxy_settings";
                    o3 = ((api.J.c) arg3).k();
                    ((api.K.d$b) o1).a(o2, o3);
                    o2 = "protection_settings";
                    o3 = ((api.J.c) arg3).n();
                    ((api.K.d$b) o1).a(o2, o3);
                    o2 = "samsung_pay_settings";
                    o3 = ((api.J.c) arg3).o();
                    ((api.K.d$b) o1).a(o2, o3);
                    o2 = ((api.J.c) arg3).d();
                    o3 = ((api.K.d) self).a;
                    ((api.K.d) self).e(o2, o1, o3, o0);
                    o2 = ((api.J.c) arg3).f();
                    o3 = ((api.K.d) self).a;
                    ((api.K.d) self).f(o2, o1, o3, o0);
                    o2 = ((api.J.c) arg3).c();
                    ((api.K.d) self).d(o2, o1, o0);
                    o2 = "ui_settings_settings";
                    o3 = ((api.J.c) arg3).q();
                    ((api.K.d$b) o1).a(o2, o3);
                    o2 = "vpn_service_settings";
                    o3 = ((api.J.c) arg3).r();
                    ((api.K.d$b) o1).a(o2, o3);
                    o2 = "private_browser_settings";
                    o3 = ((api.J.c) arg3).m();
                    ((api.K.d$b) o1).a(o2, o3);
                    o2 = "filtering_log_settings";
                    arg3 = ((api.J.c) arg3).e();
                    ((api.K.d$b) o1).a(o2, arg3);
                    arg3 = ((api.K.d) self).a;
                    o1 = api.x4.a.Manifest;
                    o1 = ((api.x4.a) o1).getExtensionWithDot();
                    o2 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o2).$init();
                    o3 = "Manifest";
                    ((api.java.lang.StringBuilder) o2).append(o3);
                    ((api.java.lang.StringBuilder) o2).append(o1);
                    o1 = ((api.java.lang.StringBuilder) o2).$toString();
                    o1 = ((api.o3.c) o0).b(o1);
                    arg2 = ((api.K.d) self).c(arg2);
                    ((api.o3.a) arg3).l(o1, arg2);
                    iA1 = ((api.K.d) self).g(arg1, o0);
                    arg2 = ((api.K.d) self).a;
                    ((api.o3.a) arg2).m(o0);
                    if (iA1 == 0) { block = 4; continue; }
                case 3:
                    arg1 = api.f0.b$c.b;
                    block = 5; continue;
                case 4:
                    arg1 = api.f0.b$a.b;
                case 5:
                    return arg1;
            }
        }
    }

    /** c(Lg0/b;)Ljava/lang/String; */
    public static Object c(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.L.a.$allocate();
                    ((api.L.a) o0).$init();
                    iA1 = ((api.g0.b) arg1).getId();
                    arg1 = api.java.lang.Integer.valueOf(iA1);
                    ((api.L.a) o0).e(arg1);
                    arg1 = ((api.K.d) self).e;
                    ((api.L.a) o0).g(arg1);
                    arg1 = api.java.util.Date.$allocate();
                    ((api.java.util.Date) arg1).$init();
                    ((api.L.a) o0).d(arg1);
                    arg1 = "Android";
                    ((api.L.a) o0).f(arg1);
                    arg1 = ((api.K.d) self).d;
                    arg1 = ((api.a3.c) arg1).c(o0);
                    if (arg1 != null) { block = 2; continue; }
                case 1:
                    arg1 = "";
                case 2:
                    return arg1;
            }
        }
    }

    /** d(LP/c;LK/d$b;Lo3/c;)V */
    public static void d(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null;
        int i1 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0, i8 = 0, i9 = 0, iA3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "dns_settings";
                    ((api.K.d$b) arg2).a(o0, arg1);
                    o0 = ((api.P.c) arg1).y();
                    i1 = 0;
                    o1 = null;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    o2 = ((api.K.d) self).b;
                    o0 = ((api.M.b) o2).a(o0);
                    block = 3; continue;
                case 2:
                    o0 = o1;
                case 3:
                    o2 = api.java.util.LinkedHashSet.$allocate();
                    ((api.java.util.LinkedHashSet) o2).$init();
                    arg1 = ((api.P.c) arg1).y();
                    if (arg1 == null) { block = 25; continue; }
                case 4:
                    arg1 = ((api.java.lang.Iterable) arg1).iterator();
                case 5:
                    i3 = ((api.java.util.Iterator) arg1).hasNext();
                    if (i3 == 0) { block = 25; continue; }
                case 6:
                    o3 = ((api.java.util.Iterator) arg1).next();
                    o3 = bridge.Runtime.cast(o3, api.m6.n.class);
                    o4 = ((api.m6.n) o3).a();
                    o4 = bridge.Runtime.cast(o4, api.g1.b.class);
                    o3 = ((api.m6.n) o3).b();
                    o3 = bridge.Runtime.cast(o3, api.java.lang.String.class);
                    o5 = "DNS Filter ";
                    if (o3 != null) { block = 8; continue; }
                case 7:
                    o3 = api.K.d.g;
                    i4 = ((api.g1.b) o4).b();
                    o6 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o6).$init();
                    ((api.java.lang.StringBuilder) o6).append(o5);
                    ((api.java.lang.StringBuilder) o6).append(i4);
                    o4 = " doesn\'t have absolute path";
                    ((api.java.lang.StringBuilder) o6).append(o4);
                    o4 = ((api.java.lang.StringBuilder) o6).$toString();
                    ((api.F2.n) o3).error(o4);
                    block = 5; continue;
                case 8:
                    if (o0 == null) { block = 24; continue; }
                case 9:
                    o6 = ((api.java.lang.Iterable) o0).iterator();
                case 10:
                    i7 = ((api.java.util.Iterator) o6).hasNext();
                    if (i7 == 0) { block = 14; continue; }
                case 11:
                    o7 = ((api.java.util.Iterator) o6).next();
                    o8 = o7;
                    o8 = bridge.Runtime.cast(o8, api.P.a.class);
                    o8 = ((api.P.a) o8).a();
                    if (o8 == null) { block = 10; continue; }
                case 12:
                    i8 = ((api.P.b) o8).a();
                    i9 = ((api.g1.b) o4).b();
                    if (i8 != i9) { block = 10; continue; }
                case 13:
                    block = 15; continue;
                case 14:
                    o7 = o1;
                case 15:
                    o7 = bridge.Runtime.cast(o7, api.P.a.class);
                    if (o7 == null) { block = 24; continue; }
                case 16:
                    o6 = ((api.P.a) o7).b();
                    if (o6 != null) { block = 18; continue; }
                case 17:
                    block = 24; continue;
                case 18:
                    o7 = ((api.K.d) self).a;
                    o8 = ((api.o3.a) o7).j(o3);
                    o7 = ((api.o3.a) o7).g(o8);
                    if (o7 != null) { block = 20; continue; }
                case 19:
                    o3 = api.K.d.g;
                    i4 = ((api.g1.b) o4).b();
                    o6 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o6).$init();
                    ((api.java.lang.StringBuilder) o6).append(o5);
                    ((api.java.lang.StringBuilder) o6).append(i4);
                    o4 = " has empty content";
                    ((api.java.lang.StringBuilder) o6).append(o4);
                    o4 = ((api.java.lang.StringBuilder) o6).$toString();
                    ((api.F2.n) o3).error(o4);
                    block = 5; continue;
                case 20:
                    o5 = ((api.K.d) self).a;
                    o6 = ((api.o3.c) arg3).b(o6);
                    i5 = ((api.o3.a) o5).l(o6, o7);
                    i6 = 1;
                    if (i5 != i6) { block = 22; continue; }
                case 21:
                    i3 = ((api.g1.b) o4).b();
                    o3 = api.java.lang.Integer.valueOf(i3);
                    ((api.java.util.Set) o2).add(o3);
                    block = 5; continue;
                case 22:
                    if (i5 != 0) { block = 5; continue; }
                case 23:
                    o5 = api.K.d.g;
                    i4 = ((api.g1.b) o4).b();
                    o6 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o6).$init();
                    o7 = "Failed to save DNS filters file id ";
                    ((api.java.lang.StringBuilder) o6).append(o7);
                    ((api.java.lang.StringBuilder) o6).append(i4);
                    o4 = ", path ";
                    ((api.java.lang.StringBuilder) o6).append(o4);
                    ((api.java.lang.StringBuilder) o6).append(o3);
                    o3 = ((api.java.lang.StringBuilder) o6).$toString();
                    ((api.F2.n) o5).error(o3);
                    block = 5; continue;
                case 24:
                    o3 = api.K.d.g;
                    i4 = ((api.g1.b) o4).b();
                    o6 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o6).$init();
                    ((api.java.lang.StringBuilder) o6).append(o5);
                    ((api.java.lang.StringBuilder) o6).append(i4);
                    o4 = " doesn\'t have relative path";
                    ((api.java.lang.StringBuilder) o6).append(o4);
                    o4 = ((api.java.lang.StringBuilder) o6).$toString();
                    ((api.F2.n) o3).error(o4);
                    block = 5; continue;
                case 25:
                    if (o0 == null) { block = 33; continue; }
                case 26:
                    arg1 = ((api.java.lang.Iterable) o0).iterator();
                case 27:
                    iA3 = ((api.java.util.Iterator) arg1).hasNext();
                    if (iA3 == 0) { block = 33; continue; }
                case 28:
                    arg3 = ((api.java.util.Iterator) arg1).next();
                    arg3 = bridge.Runtime.cast(arg3, api.P.a.class);
                    o3 = ((api.P.a) arg3).a();
                    if (o3 == null) { block = 30; continue; }
                case 29:
                    i3 = ((api.P.b) o3).a();
                    o3 = api.java.lang.Integer.valueOf(i3);
                    block = 31; continue;
                case 30:
                    o3 = o1;
                case 31:
                    i3 = api.n6.q.b0(o2, o3);
                    if (i3 != 0) { block = 27; continue; }
                case 32:
                    ((api.P.a) arg3).c(o1);
                    block = 27; continue;
                case 33:
                    arg1 = api.K.d$c.$allocate();
                    ((api.K.d$c) arg1).$init(o0);
                    arg3 = "dns_filters";
                    ((api.K.d$b) arg2).a(arg3, arg1);
                    return;
            }
        }
    }

    /** e(LQ/c;LK/d$b;Lo3/a;Lo3/c;)V */
    public static void e(Object self, Object arg1, Object arg2, Object arg3, Object arg4) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null;
        int i1 = 0, i4 = 0, i5 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.Q.c) arg1).b();
                    if (o0 == null) { block = 13; continue; }
                case 1:
                    o0 = ((api.java.lang.Iterable) o0).iterator();
                case 2:
                    i1 = ((api.java.util.Iterator) o0).hasNext();
                    if (i1 == 0) { block = 13; continue; }
                case 3:
                    o1 = ((api.java.util.Iterator) o0).next();
                    o1 = bridge.Runtime.cast(o1, api.m6.n.class);
                    o2 = ((api.m6.n) o1).a();
                    o2 = bridge.Runtime.cast(o2, api.Q.a.class);
                    o1 = ((api.m6.n) o1).b();
                    o1 = bridge.Runtime.cast(o1, api.A.a.class);
                    o3 = ((api.Q.a) o2).b();
                    if (o3 == null) { block = 8; continue; }
                case 4:
                    o3 = ((api.o3.c) arg4).b(o3);
                    o4 = ((api.o3.c) o3).getParent();
                    if (o4 == null) { block = 7; continue; }
                case 5:
                    i5 = ((api.o3.a) arg3).r(o4);
                    if (i5 != 0) { block = 7; continue; }
                case 6:
                    ((api.o3.a) arg3).n(o4);
                case 7:
                    ((api.o3.a) arg3).i(o3);
                    o4 = ((api.A.a) o1).e();
                    ((api.o3.a) arg3).l(o3, o4);
                case 8:
                    o2 = ((api.Q.a) o2).c();
                    if (o2 == null) { block = 2; continue; }
                case 9:
                    o2 = ((api.o3.c) arg4).b(o2);
                    o3 = ((api.o3.c) o2).getParent();
                    if (o3 == null) { block = 12; continue; }
                case 10:
                    i4 = ((api.o3.a) arg3).r(o3);
                    if (i4 != 0) { block = 12; continue; }
                case 11:
                    ((api.o3.a) arg3).n(o3);
                case 12:
                    ((api.o3.a) arg3).i(o2);
                    o1 = ((api.A.a) o1).f();
                    ((api.o3.a) arg3).l(o2, o1);
                    block = 2; continue;
                case 13:
                    arg3 = "extensions_settings";
                    ((api.K.d$b) arg2).a(arg3, arg1);
                    return;
            }
        }
    }

    /** f(LR/c;LK/d$b;Lo3/a;Lo3/c;)V */
    public static void f(Object self, Object arg1, Object arg2, Object arg3, Object arg4) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null;
        int i1 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0, i8 = 0, i9 = 0, i10 = 0, iA3 = 0, iA4 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "filtering_settings";
                    ((api.K.d$b) arg2).a(o0, arg1);
                    o0 = ((api.R.c) arg1).x();
                    i1 = 0;
                    o1 = null;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    o2 = ((api.K.d) self).b;
                    o0 = ((api.M.b) o2).b(o0);
                    block = 3; continue;
                case 2:
                    o0 = o1;
                case 3:
                    o2 = ((api.R.c) arg1).g();
                    if (o2 == null) { block = 8; continue; }
                case 4:
                    o3 = ((api.K.d) self).b;
                    o4 = api.java.util.ArrayList.$allocate();
                    i5 = 10;
                    i5 = api.n6.q.x(o2, i5);
                    ((api.java.util.ArrayList) o4).$init(i5);
                    o2 = ((api.java.lang.Iterable) o2).iterator();
                case 5:
                    i5 = ((api.java.util.Iterator) o2).hasNext();
                    if (i5 == 0) { block = 7; continue; }
                case 6:
                    o5 = ((api.java.util.Iterator) o2).next();
                    o5 = bridge.Runtime.cast(o5, api.h1.d.class);
                    o5 = api.m6.t.a(o5, o1);
                    ((api.java.util.Collection) o4).add(o5);
                    block = 5; continue;
                case 7:
                    o2 = ((api.M.b) o3).b(o4);
                    block = 9; continue;
                case 8:
                    o2 = o1;
                case 9:
                    o3 = api.java.util.LinkedHashSet.$allocate();
                    ((api.java.util.LinkedHashSet) o3).$init();
                    arg1 = ((api.R.c) arg1).x();
                    if (arg1 == null) { block = 31; continue; }
                case 10:
                    arg1 = ((api.java.lang.Iterable) arg1).iterator();
                case 11:
                    i4 = ((api.java.util.Iterator) arg1).hasNext();
                    if (i4 == 0) { block = 31; continue; }
                case 12:
                    o4 = ((api.java.util.Iterator) arg1).next();
                    o4 = bridge.Runtime.cast(o4, api.m6.n.class);
                    o5 = ((api.m6.n) o4).a();
                    o5 = bridge.Runtime.cast(o5, api.h1.d.class);
                    o4 = ((api.m6.n) o4).b();
                    o4 = bridge.Runtime.cast(o4, api.java.lang.String.class);
                    o6 = "Filter ";
                    if (o4 != null) { block = 14; continue; }
                case 13:
                    o4 = api.K.d.g;
                    i5 = ((api.h1.d) o5).b();
                    o7 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o7).$init();
                    ((api.java.lang.StringBuilder) o7).append(o6);
                    ((api.java.lang.StringBuilder) o7).append(i5);
                    o5 = " doesn\'t have absolute path";
                    ((api.java.lang.StringBuilder) o7).append(o5);
                    o5 = ((api.java.lang.StringBuilder) o7).$toString();
                    ((api.F2.n) o4).error(o5);
                    block = 11; continue;
                case 14:
                    if (o0 == null) { block = 30; continue; }
                case 15:
                    o7 = ((api.java.lang.Iterable) o0).iterator();
                case 16:
                    i8 = ((api.java.util.Iterator) o7).hasNext();
                    if (i8 == 0) { block = 20; continue; }
                case 17:
                    o8 = ((api.java.util.Iterator) o7).next();
                    o9 = o8;
                    o9 = bridge.Runtime.cast(o9, api.R.a.class);
                    o9 = ((api.R.a) o9).c();
                    if (o9 == null) { block = 16; continue; }
                case 18:
                    i9 = ((api.R.b) o9).a();
                    i10 = ((api.h1.d) o5).b();
                    if (i9 != i10) { block = 16; continue; }
                case 19:
                    block = 21; continue;
                case 20:
                    o8 = o1;
                case 21:
                    o8 = bridge.Runtime.cast(o8, api.R.a.class);
                    if (o8 == null) { block = 30; continue; }
                case 22:
                    o7 = ((api.R.a) o8).d();
                    if (o7 != null) { block = 24; continue; }
                case 23:
                    block = 30; continue;
                case 24:
                    o8 = ((api.o3.a) arg3).j(o4);
                    o8 = ((api.o3.a) arg3).g(o8);
                    if (o8 != null) { block = 26; continue; }
                case 25:
                    o4 = api.K.d.g;
                    i5 = ((api.h1.d) o5).b();
                    o7 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o7).$init();
                    ((api.java.lang.StringBuilder) o7).append(o6);
                    ((api.java.lang.StringBuilder) o7).append(i5);
                    o5 = " has empty content";
                    ((api.java.lang.StringBuilder) o7).append(o5);
                    o5 = ((api.java.lang.StringBuilder) o7).$toString();
                    ((api.F2.n) o4).error(o5);
                    block = 11; continue;
                case 26:
                    o6 = ((api.o3.c) arg4).b(o7);
                    i6 = ((api.o3.a) arg3).l(o6, o8);
                    i7 = 1;
                    if (i6 != i7) { block = 28; continue; }
                case 27:
                    o4 = ((api.h1.d) o5).a();
                    i4 = ((api.h1.a) o4).e();
                    o4 = api.java.lang.Integer.valueOf(i4);
                    ((api.java.util.Set) o3).add(o4);
                    block = 11; continue;
                case 28:
                    if (i6 != 0) { block = 11; continue; }
                case 29:
                    o6 = api.K.d.g;
                    i5 = ((api.h1.d) o5).b();
                    o7 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o7).$init();
                    o8 = "Failed to save filters file id ";
                    ((api.java.lang.StringBuilder) o7).append(o8);
                    ((api.java.lang.StringBuilder) o7).append(i5);
                    o5 = ", path ";
                    ((api.java.lang.StringBuilder) o7).append(o5);
                    ((api.java.lang.StringBuilder) o7).append(o4);
                    o4 = ((api.java.lang.StringBuilder) o7).$toString();
                    ((api.F2.n) o6).error(o4);
                    block = 11; continue;
                case 30:
                    o4 = api.K.d.g;
                    i5 = ((api.h1.d) o5).b();
                    o7 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o7).$init();
                    ((api.java.lang.StringBuilder) o7).append(o6);
                    ((api.java.lang.StringBuilder) o7).append(i5);
                    o5 = " doesn\'t have relative path";
                    ((api.java.lang.StringBuilder) o7).append(o5);
                    o5 = ((api.java.lang.StringBuilder) o7).$toString();
                    ((api.F2.n) o4).error(o5);
                    block = 11; continue;
                case 31:
                    if (o0 == null) { block = 39; continue; }
                case 32:
                    arg1 = ((api.java.lang.Iterable) o0).iterator();
                case 33:
                    iA3 = ((api.java.util.Iterator) arg1).hasNext();
                    if (iA3 == 0) { block = 39; continue; }
                case 34:
                    arg3 = ((api.java.util.Iterator) arg1).next();
                    arg3 = bridge.Runtime.cast(arg3, api.R.a.class);
                    arg4 = ((api.R.a) arg3).c();
                    if (arg4 == null) { block = 36; continue; }
                case 35:
                    iA4 = ((api.R.b) arg4).a();
                    arg4 = api.java.lang.Integer.valueOf(iA4);
                    block = 37; continue;
                case 36:
                    arg4 = o1;
                case 37:
                    iA4 = api.n6.q.b0(o3, arg4);
                    if (iA4 != 0) { block = 33; continue; }
                case 38:
                    ((api.R.a) arg3).e(o1);
                    block = 33; continue;
                case 39:
                    arg1 = api.K.d$d.$allocate();
                    ((api.K.d$d) arg1).$init(o0);
                    arg3 = "filters";
                    ((api.K.d$b) arg2).a(arg3, arg1);
                    arg1 = api.K.d$e.$allocate();
                    ((api.K.d$e) arg1).$init(o2);
                    arg3 = "annoyances_and_social_filters";
                    ((api.K.d$b) arg2).a(arg3, arg1);
                    return;
            }
        }
    }

    /** g(Landroid/net/Uri;Lo3/c;)Z */
    public static int g(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o10 = null;
        int i0 = 0, i1 = 0, i8 = 0, i9 = 0, i10 = 0, iA1 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 0;
                    o0 = null;
                case 1:
                    try {
                        o1 = ((api.K.d) self).a;
                        o1 = ((api.o3.a) o1).f(arg1);
                        o2 = api.c4.c.a;
                        o3 = api.x4.a.Zip;
                        o3 = ((api.x4.a) o3).getExtension();
                        ((api.c4.c) o2).a(o1, o3);
                        o1 = ((api.K.d) self).a;
                        i1 = ((api.o3.a) o1).r(arg2);
                        if (i1 != 0) { block = 4; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 2:
                    try {
                        arg1 = api.K.d.g;
                        arg2 = ((api.o3.c) arg2).a();
                        o1 = api.java.lang.StringBuilder.$allocate();
                        ((api.java.lang.StringBuilder) o1).$init();
                        o2 = "Directory to zip doesn\'t exist, path: ";
                        ((api.java.lang.StringBuilder) o1).append(o2);
                        ((api.java.lang.StringBuilder) o1).append(arg2);
                        arg2 = ((api.java.lang.StringBuilder) o1).$toString();
                        ((api.F2.n) arg1).warn(arg2);
                        return i0;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 3:
                    try {
                        arg1 = caughtError;
                        block = 6; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 4:
                    try {
                        o1 = ((api.K.d) self).c;
                        o2 = ((api.K.d) self).a;
                        o3 = ((api.u3.b) o1).a(o2);
                        o4 = ((api.o3.c) arg2).a();
                        o6 = "";
                        o7 = api.u3.f.BestCompression;
                        i9 = 16;
                        i10 = 0;
                        o10 = null;
                        i8 = 0;
                        o8 = null;
                        o5 = arg1;
                        iA1 = api.u3.a$a.b(o3, o4, o5, o6, o7, o8, i9, o10);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 5:
                    return iA1;
                case 6:
                    arg2 = api.K.d.g;
                    o1 = "The error occurred while zipping a cache dir";
                    ((api.F2.n) arg2).error(o1, arg1);
                    return i0;
            }
        }
    }
}
