package lowered.l0;

/** l0.a */
public final class a {
    /** Ll0/a$d; */
    public static Object q;
    /** LF2/n; */
    public static Object r;
    /** Lm6/g; */
    public static Object s;
    /** Ljava/util/Set; */
    public static Object t;
    /** Ll0/b; */
    public Object a;
    /** LJ/o; */
    public Object b;
    /** Lh/m; */
    public Object c;
    /** Ls1/a; */
    public Object d;
    /** LI2/e; */
    public Object e;
    /** Lz2/f; */
    public Object f;
    /** Lw/b; */
    public Object g;
    /** LH/g; */
    public Object h;
    /** Lh/d; */
    public Object i;
    /** Lh/k; */
    public Object j;
    /** Lt3/a; */
    public Object k;
    /** Lp2/e; */
    public Object l;
    /** Lt4/t; */
    public Object m;
    /** La3/c; */
    public Object n;
    /** Lp2/M; */
    public Object o;
    /** Lu3/a; */
    public Object p;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i1 = 0, i2 = 0, i3 = 0;
        o0 = api.l0.a$d.$allocate();
        i1 = 0;
        o1 = null;
        ((api.l0.a$d) o0).$init(o1);
        api.l0.a.q = o0;
        o0 = api.F2.q.a;
        o1 = api.l0.a.class;
        o1 = api.kotlin.jvm.internal.G.b(o1);
        o0 = ((api.F2.q) o0).b(o1);
        api.l0.a.r = o0;
        o0 = api.l0.a$c.e;
        o0 = api.m6.h.a(o0);
        api.l0.a.s = o0;
        o0 = api.l0.a$e$g.$allocate();
        o1 = api.J.a.values();
        o1 = api.n6.i.G0(o1);
        ((api.l0.a$e$g) o0).$init(o1);
        i1 = 9;
        o1 = new api.l0.a$e[i1];
        o2 = api.l0.a$e$e.a;
        i3 = 0;
        o3 = null;
        ((Object[]) o1)[i3] = o2;
        o2 = api.l0.a$e$f.a;
        i3 = 1;
        ((Object[]) o1)[i3] = o2;
        o2 = api.l0.a$e$i.a;
        i3 = 2;
        ((Object[]) o1)[i3] = o2;
        o2 = api.l0.a$e$c.a;
        i3 = 3;
        ((Object[]) o1)[i3] = o2;
        o2 = api.l0.a$e$b.a;
        i3 = 4;
        ((Object[]) o1)[i3] = o2;
        o2 = api.l0.a$e$h.a;
        i3 = 5;
        ((Object[]) o1)[i3] = o2;
        o2 = api.l0.a$e$d.a;
        i3 = 6;
        ((Object[]) o1)[i3] = o2;
        o2 = api.l0.a$e$a.a;
        i3 = 7;
        ((Object[]) o1)[i3] = o2;
        i2 = 8;
        ((Object[]) o1)[i2] = o0;
        o0 = api.n6.V.i(o1);
        api.l0.a.t = o0;
        return;
    }

    /** <init>(Ll0/b;LJ/o;Lh/m;Ls1/a;LI2/e;Lz2/f;Lw/b;LH/g;Lh/d;Lh/k;Lt3/a;Lp2/e;Lu3/b;Lt4/t;La3/c;Lp2/M;)V */
    public static void initialize(Object self, Object arg1, Object arg2, Object arg3, Object arg4, Object arg5, Object arg6, Object arg7, Object arg8, Object arg9, Object arg10, Object arg11, Object arg12, Object arg13, Object arg14, Object arg15, Object arg16) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null, o10 = null, o11 = null, o12 = null, o13 = null, o14 = null, o15 = null;
        o0 = self;
        o1 = arg1;
        o2 = arg2;
        o3 = arg3;
        o4 = arg4;
        o5 = arg5;
        o6 = arg6;
        o7 = arg7;
        o8 = arg8;
        o9 = arg9;
        o10 = arg10;
        o11 = arg11;
        o12 = arg12;
        o13 = arg13;
        o14 = arg14;
        o15 = arg15;
        o0 = "sections";
        api.kotlin.jvm.internal.p.f(o1, o0);
        o0 = "impExManager";
        api.kotlin.jvm.internal.p.f(o2, o0);
        o0 = "pcapManager";
        api.kotlin.jvm.internal.p.f(o3, o0);
        o0 = "configurations";
        api.kotlin.jvm.internal.p.f(o4, o0);
        o0 = "connectivityManager";
        api.kotlin.jvm.internal.p.f(o5, o0);
        o0 = "privateDnsConflictManager";
        api.kotlin.jvm.internal.p.f(o6, o0);
        o0 = "dnsFilteringManager";
        api.kotlin.jvm.internal.p.f(o7, o0);
        o0 = "httpsFilteringManager";
        api.kotlin.jvm.internal.p.f(o8, o0);
        o0 = "appsProvider";
        api.kotlin.jvm.internal.p.f(o9, o0);
        o0 = "loggerConfigurator";
        api.kotlin.jvm.internal.p.f(o10, o0);
        o0 = "fsAdapter";
        api.kotlin.jvm.internal.p.f(o11, o0);
        o0 = "bus";
        api.kotlin.jvm.internal.p.f(o12, o0);
        o0 = "zipperFactory";
        api.kotlin.jvm.internal.p.f(o13, o0);
        o0 = "threader";
        api.kotlin.jvm.internal.p.f(o14, o0);
        o0 = "jsonSerializer";
        api.kotlin.jvm.internal.p.f(o15, o0);
        o0 = "threading";
        o13 = arg16;
        api.kotlin.jvm.internal.p.f(o13, o0);
        ((api.java.lang.Object) self).$init();
        o0 = self;
        ((api.l0.a) o0).a = o1;
        ((api.l0.a) o0).b = o2;
        ((api.l0.a) o0).c = o3;
        ((api.l0.a) o0).d = o4;
        ((api.l0.a) o0).e = o5;
        ((api.l0.a) o0).f = o6;
        ((api.l0.a) o0).g = o7;
        ((api.l0.a) o0).h = o8;
        ((api.l0.a) o0).i = o9;
        ((api.l0.a) o0).j = o10;
        ((api.l0.a) o0).k = o11;
        ((api.l0.a) o0).l = o12;
        ((api.l0.a) o0).m = o14;
        ((api.l0.a) o0).n = o15;
        ((api.l0.a) o0).o = o13;
        o1 = arg13;
        o1 = ((api.u3.b) o1).a(o11);
        ((api.l0.a) o0).p = o1;
        o1 = ((api.p2.M) arg16).getBackground();
        o2 = api.l0.a$a.e;
        ((api.p2.O) o1).a(o2);
        return;
    }

    /** a()LF2/n; */
    public static Object a() throws Throwable {
        Object o0 = null;
        o0 = api.l0.a.r;
        return o0;
    }

    /** b()Lm6/g; */
    public static Object b() throws Throwable {
        Object o0 = null;
        o0 = api.l0.a.s;
        return o0;
    }

    /** c()Ljava/lang/String; */
    public static Object c(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null;
        int i1 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.l0.a) self).i;
                    i1 = 0;
                    o1 = null;
                    o0 = ((api.h.d) o0).a(i1);
                    o1 = api.G4.a.$allocate();
                    ((api.G4.a) o1).$init();
                    o2 = "Installed Apps";
                    o1 = ((api.G4.a) o1).e(o2);
                    o2 = api.java.util.ArrayList.$allocate();
                    i3 = 10;
                    i3 = api.n6.q.x(o0, i3);
                    ((api.java.util.ArrayList) o2).$init(i3);
                    o0 = ((api.java.lang.Iterable) o0).iterator();
                case 1:
                    i3 = ((api.java.util.Iterator) o0).hasNext();
                    if (i3 == 0) { block = 3; continue; }
                case 2:
                    o3 = ((api.java.util.Iterator) o0).next();
                    o3 = bridge.Runtime.cast(o3, api.h.d$d.class);
                    o4 = ((api.h.d$d) o3).a();
                    o5 = ((api.h.d$d) o3).b();
                    i3 = ((api.h.d$d) o3).c();
                    o6 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o6).$init();
                    o7 = "app_name: ";
                    ((api.java.lang.StringBuilder) o6).append(o7);
                    ((api.java.lang.StringBuilder) o6).append(o4);
                    o4 = ", package_name: ";
                    ((api.java.lang.StringBuilder) o6).append(o4);
                    ((api.java.lang.StringBuilder) o6).append(o5);
                    o4 = ", uid: ";
                    ((api.java.lang.StringBuilder) o6).append(o4);
                    ((api.java.lang.StringBuilder) o6).append(i3);
                    o3 = ((api.java.lang.StringBuilder) o6).$toString();
                    ((api.java.util.Collection) o2).add(o3);
                    block = 1; continue;
                case 3:
                    o0 = ((api.G4.a) o1).f(o2);
                    o0 = ((api.G4.c) o0).$toString();
                    return o0;
            }
        }
    }

    /** d()Ljava/lang/String; */
    public static Object d(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        o0 = api.l0.c.$allocate();
        o1 = ((api.l0.a) self).a;
        o2 = ((api.l0.a) self).n;
        ((api.l0.c) o0).$init(o1, o2);
        o1 = api.G4.a.$allocate();
        ((api.G4.a) o1).$init();
        o1 = ((api.l0.a) self).g(o1);
        o1 = ((api.l0.a) self).h(o1);
        o1 = ((api.l0.a) self).i(o1);
        o2 = "General application Settings";
        o3 = ((api.l0.c) o0).i();
        o1 = ((api.l0.a) self).j(o1, o2, o3);
        o2 = "Dev only";
        o3 = ((api.l0.c) o0).b();
        o1 = ((api.l0.a) self).j(o1, o2, o3);
        o2 = "UI Settings";
        o3 = ((api.l0.c) o0).s();
        o1 = ((api.l0.a) self).j(o1, o2, o3);
        o2 = "Filters";
        o3 = ((api.l0.c) o0).g();
        o1 = ((api.l0.a) self).j(o1, o2, o3);
        o2 = "Filtering settings";
        o3 = ((api.l0.c) o0).f();
        o1 = ((api.l0.a) self).j(o1, o2, o3);
        o2 = "Stealth mode settings";
        o3 = ((api.l0.c) o0).r();
        o1 = ((api.l0.a) self).j(o1, o2, o3);
        o2 = "HTTPS Filtering info";
        o3 = ((api.l0.c) o0).j();
        o1 = ((api.l0.a) self).j(o1, o2, o3);
        o2 = "Outbound Proxy";
        o3 = ((api.l0.c) o0).l();
        o1 = ((api.l0.a) self).j(o1, o2, o3);
        o2 = "Protection settings";
        o3 = ((api.l0.c) o0).n();
        o1 = ((api.l0.a) self).j(o1, o2, o3);
        o2 = "Samsung Pay detection";
        o3 = ((api.l0.c) o0).p();
        o1 = ((api.l0.a) self).j(o1, o2, o3);
        o2 = "App conflicts";
        o3 = ((api.l0.c) o0).a();
        o1 = ((api.l0.a) self).j(o1, o2, o3);
        o2 = "Widgets settings";
        o3 = ((api.l0.c) o0).u();
        o1 = ((api.l0.a) self).j(o1, o2, o3);
        o2 = "VPN service";
        o3 = ((api.l0.c) o0).t();
        o1 = ((api.l0.a) self).j(o1, o2, o3);
        o2 = "Providers";
        o3 = ((api.l0.c) o0).o();
        o1 = ((api.l0.a) self).j(o1, o2, o3);
        o2 = "DNS filtering";
        o3 = ((api.l0.c) o0).c();
        o1 = ((api.l0.a) self).j(o1, o2, o3);
        o2 = "DNS filters";
        o3 = ((api.l0.c) o0).d();
        o1 = ((api.l0.a) self).j(o1, o2, o3);
        o2 = "Userscripts";
        o3 = ((api.l0.c) o0).e();
        o1 = ((api.l0.a) self).j(o1, o2, o3);
        o2 = "Statistics";
        o3 = ((api.l0.c) o0).q();
        o1 = ((api.l0.a) self).j(o1, o2, o3);
        o2 = "Firewall";
        o3 = ((api.l0.c) o0).h();
        o1 = ((api.l0.a) self).j(o1, o2, o3);
        o2 = "Plus settings";
        o3 = ((api.l0.c) o0).m();
        o1 = ((api.l0.a) self).j(o1, o2, o3);
        o2 = "Integration settings";
        o0 = ((api.l0.c) o0).k();
        o0 = ((api.l0.a) self).j(o1, o2, o0);
        o0 = ((api.G4.c) o0).$toString();
        return o0;
    }

    /** e(Landroid/content/Context;Ljava/lang/String;Ljava/util/Set;)Ljava/io/File; */
    public static Object e(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i0 = 0, i1 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "fileName";
                    api.kotlin.jvm.internal.p.f(arg2, o0);
                    o0 = "exportConfig";
                    api.kotlin.jvm.internal.p.f(arg3, o0);
                    i0 = 0;
                    o0 = null;
                    if (arg1 != null) { block = 2; continue; }
                case 1:
                    return o0;
                case 2:
                    o1 = ((api.l0.a) self).k;
                    o1 = ((api.o3.a) o1).e();
                    if (o1 != null) { block = 4; continue; }
                case 3:
                    return o0;
                case 4:
                    o2 = api.x4.a.Zip;
                    o2 = ((api.x4.a) o2).getExtension();
                    o3 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o3).$init();
                    ((api.java.lang.StringBuilder) o3).append(arg2);
                    arg2 = ".";
                    ((api.java.lang.StringBuilder) o3).append(arg2);
                    ((api.java.lang.StringBuilder) o3).append(o2);
                    arg2 = ((api.java.lang.StringBuilder) o3).$toString();
                    arg2 = ((api.o3.c) o1).b(arg2);
                    o1 = ((api.l0.a) self).k;
                    i1 = ((api.o3.a) o1).r(arg2);
                    if (i1 != 0) { block = 6; continue; }
                case 5:
                    o1 = ((api.l0.a) self).k;
                    ((api.o3.a) o1).i(arg2);
                case 6:
                    o1 = api.java.io.File.$allocate();
                    arg2 = ((api.o3.c) arg2).a();
                    ((api.java.io.File) o1).$init(arg2);
                case 7:
                    try {
                        arg2 = api.android.net.Uri.fromFile(o1);
                        ((api.l0.a) self).f(arg1, arg2, o0, arg3);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 9; continue;
                    }
                case 8:
                    o0 = o1;
                    block = 10; continue;
                case 9:
                    arg1 = caughtError;
                    arg2 = api.l0.a.r;
                    arg3 = "The error occurred while exporting logs";
                    ((api.F2.n) arg2).error(arg3, arg1);
                case 10:
                    return o0;
            }
        }
    }

    /** f(Landroid/content/Context;Landroid/net/Uri;Ll0/a$f;Ljava/util/Set;)V */
    public static void f(Object self, Object arg1, Object arg2, Object arg3, Object arg4) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null;
        int i1 = 0, i2 = 0, i4 = 0, i5 = 0, i6 = 0, iA1 = 0, iA2 = 0, iA4 = 0;
        long l0 = 0L, l2 = 0L;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg3 = api.l0.a.r;
                    o0 = "Logs export is starting...";
                    ((api.F2.n) arg3).info(o0);
                    if (arg1 == null) { block = 41; continue; }
                case 1:
                    arg3 = api.java.io.File.$allocate();
                    arg1 = ((api.android.content.Context) arg1).getCacheDir();
                    o0 = "temp_sanitized_logs";
                    ((api.java.io.File) arg3).$init(arg1, o0);
                    iA1 = ((api.java.io.File) arg3).exists();
                    if (iA1 == 0) { block = 3; continue; }
                case 2:
                    api.y6.i.l(arg3);
                case 3:
                    ((api.java.io.File) arg3).mkdirs();
                case 4:
                    try {
                        arg1 = ((api.l0.a) self).l(arg4);
                        arg4 = ((api.java.lang.Iterable) arg1).iterator();
                        l0 = 0L;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 5:
                    try {
                        i2 = ((api.java.util.Iterator) arg4).hasNext();
                        if (i2 == 0) { block = 8; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 6:
                    try {
                        o2 = ((api.java.util.Iterator) arg4).next();
                        o2 = bridge.Runtime.cast(o2, api.l0.a$k.class);
                        l2 = ((api.l0.a$k) o2).a();
                        l0 = l0 + l2;
                        block = 5; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 7:
                    try {
                        arg1 = caughtError;
                        block = 38; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 8:
                    try {
                        arg4 = api.l0.a.r;
                        o2 = api.java.lang.StringBuilder.$allocate();
                        ((api.java.lang.StringBuilder) o2).$init();
                        o3 = "The log files size in bytes: ";
                        ((api.java.lang.StringBuilder) o2).append(o3);
                        ((api.java.lang.StringBuilder) o2).append(l0);
                        o0 = ((api.java.lang.StringBuilder) o2).$toString();
                        ((api.F2.n) arg4).info(o0);
                        arg4 = api.n6.q.c();
                        o0 = ((api.java.lang.Iterable) arg1).iterator();
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 9:
                    try {
                        i1 = ((api.java.util.Iterator) o0).hasNext();
                        if (i1 == 0) { block = 28; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 10:
                    try {
                        o1 = ((api.java.util.Iterator) o0).next();
                        o1 = bridge.Runtime.cast(o1, api.l0.a$k.class);
                        i2 = (o1 instanceof api.l0.a$g ? 1 : 0);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 11:
                    o3 = "/";
                    if (i2 == 0) { block = 16; continue; }
                case 12:
                    try {
                        o2 = o1;
                        o2 = bridge.Runtime.cast(o2, api.l0.a$g.class);
                        o2 = ((api.l0.a$g) o2).b();
                        o2 = ((api.java.lang.Iterable) o2).iterator();
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 13:
                    try {
                        i4 = ((api.java.util.Iterator) o2).hasNext();
                        if (i4 == 0) { block = 9; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 14:
                    try {
                        o4 = ((api.java.util.Iterator) o2).next();
                        o4 = bridge.Runtime.cast(o4, api.o3.c.class);
                        o4 = ((api.l0.a) self).k(o4, arg3);
                        if (o4 == null) { block = 13; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 15:
                    try {
                        o5 = api.u3.h$b.$allocate();
                        o6 = ((api.java.io.File) o4).getAbsolutePath();
                        o7 = "getAbsolutePath(...)";
                        api.kotlin.jvm.internal.p.e(o6, o7);
                        o7 = o1;
                        o7 = bridge.Runtime.cast(o7, api.l0.a$g.class);
                        o7 = ((api.l0.a$g) o7).c();
                        o4 = ((api.java.io.File) o4).getName();
                        o8 = api.java.lang.StringBuilder.$allocate();
                        ((api.java.lang.StringBuilder) o8).$init();
                        ((api.java.lang.StringBuilder) o8).append(o7);
                        ((api.java.lang.StringBuilder) o8).append(o3);
                        ((api.java.lang.StringBuilder) o8).append(o4);
                        o4 = ((api.java.lang.StringBuilder) o8).$toString();
                        ((api.u3.h$b) o5).$init(o6, o4);
                        ((api.java.util.List) arg4).add(o5);
                        block = 13; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 16:
                    try {
                        i2 = (o1 instanceof api.l0.a$h ? 1 : 0);
                        if (i2 == 0) { block = 22; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 17:
                    try {
                        o2 = o1;
                        o2 = bridge.Runtime.cast(o2, api.l0.a$h.class);
                        o2 = ((api.l0.a$h) o2).b();
                        o2 = ((api.java.lang.Iterable) o2).iterator();
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 18:
                    try {
                        i4 = ((api.java.util.Iterator) o2).hasNext();
                        if (i4 == 0) { block = 9; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 19:
                    try {
                        o4 = ((api.java.util.Iterator) o2).next();
                        o4 = bridge.Runtime.cast(o4, api.o3.c.class);
                        o5 = ((api.o3.c) o4).c();
                        o6 = o1;
                        o6 = bridge.Runtime.cast(o6, api.l0.a$h.class);
                        o6 = ((api.l0.a$h) o6).c();
                        if (o6 == null) { block = 21; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 20:
                    try {
                        o6 = o1;
                        o6 = bridge.Runtime.cast(o6, api.l0.a$h.class);
                        o6 = ((api.l0.a$h) o6).c();
                        o7 = api.java.lang.StringBuilder.$allocate();
                        ((api.java.lang.StringBuilder) o7).$init();
                        ((api.java.lang.StringBuilder) o7).append(o6);
                        ((api.java.lang.StringBuilder) o7).append(o3);
                        ((api.java.lang.StringBuilder) o7).append(o5);
                        o5 = ((api.java.lang.StringBuilder) o7).$toString();
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 21:
                    try {
                        o6 = api.u3.h$b.$allocate();
                        o4 = ((api.o3.c) o4).a();
                        ((api.u3.h$b) o6).$init(o4, o5);
                        ((api.java.util.List) arg4).add(o6);
                        block = 18; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 22:
                    try {
                        i2 = (o1 instanceof api.l0.a$i ? 1 : 0);
                        if (i2 == 0) { block = 26; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 23:
                    try {
                        o2 = o1;
                        o2 = bridge.Runtime.cast(o2, api.l0.a$i.class);
                        o2 = ((api.l0.a$i) o2).c();
                        o2 = ((api.o3.c) o2).c();
                        o4 = o1;
                        o4 = bridge.Runtime.cast(o4, api.l0.a$i.class);
                        o4 = ((api.l0.a$i) o4).b();
                        if (o4 == null) { block = 25; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 24:
                    try {
                        o4 = o1;
                        o4 = bridge.Runtime.cast(o4, api.l0.a$i.class);
                        o4 = ((api.l0.a$i) o4).b();
                        o5 = api.java.lang.StringBuilder.$allocate();
                        ((api.java.lang.StringBuilder) o5).$init();
                        ((api.java.lang.StringBuilder) o5).append(o4);
                        ((api.java.lang.StringBuilder) o5).append(o3);
                        ((api.java.lang.StringBuilder) o5).append(o2);
                        o2 = ((api.java.lang.StringBuilder) o5).$toString();
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 25:
                    try {
                        o3 = api.u3.h$b.$allocate();
                        o1 = bridge.Runtime.cast(o1, api.l0.a$i.class);
                        o1 = ((api.l0.a$i) o1).c();
                        o1 = ((api.o3.c) o1).a();
                        ((api.u3.h$b) o3).$init(o1, o2);
                        ((api.java.util.List) arg4).add(o3);
                        block = 9; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 26:
                    try {
                        i2 = (o1 instanceof api.l0.a$j ? 1 : 0);
                        if (i2 == 0) { block = 9; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 27:
                    try {
                        o2 = api.u3.h$c.$allocate();
                        o3 = o1;
                        o3 = bridge.Runtime.cast(o3, api.l0.a$j.class);
                        o3 = ((api.l0.a$j) o3).c();
                        o1 = bridge.Runtime.cast(o1, api.l0.a$j.class);
                        o1 = ((api.l0.a$j) o1).b();
                        ((api.u3.h$c) o2).$init(o3, o1);
                        ((api.java.util.List) arg4).add(o2);
                        block = 9; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 28:
                    try {
                        o1 = api.n6.q.a(arg4);
                        o0 = ((api.l0.a) self).p;
                        o3 = api.u3.f.BestCompression;
                        i5 = 8;
                        i6 = 0;
                        o6 = null;
                        i4 = 0;
                        o4 = null;
                        o2 = arg2;
                        iA2 = api.u3.a$a.a(o0, o1, o2, o3, o4, i5, o6);
                        if (iA2 == 0) { block = 37; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 29:
                    try {
                        arg1 = ((api.java.lang.Iterable) arg1).iterator();
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 30:
                    try {
                        iA2 = ((api.java.util.Iterator) arg1).hasNext();
                        if (iA2 == 0) { block = 34; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 31:
                    try {
                        arg2 = ((api.java.util.Iterator) arg1).next();
                        arg2 = bridge.Runtime.cast(arg2, api.l0.a$k.class);
                        iA4 = (arg2 instanceof api.l0.a$b ? 1 : 0);
                        if (iA4 == 0) { block = 30; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 32:
                    try {
                        arg2 = bridge.Runtime.cast(arg2, api.l0.a$b.class);
                        ((api.l0.a$b) arg2).clear();
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 33:
                    block = 30; continue;
                case 34:
                    iA1 = ((api.java.io.File) arg3).exists();
                    if (iA1 == 0) { block = 36; continue; }
                case 35:
                    api.y6.i.l(arg3);
                case 36:
                    return;
                case 37:
                    try {
                        arg1 = api.java.io.IOException.$allocate();
                        arg2 = "Failed to create ZIP archive";
                        ((api.java.io.IOException) arg1).$init(arg2);
                        throw (Throwable) arg1;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 38:
                    iA2 = ((api.java.io.File) arg3).exists();
                    if (iA2 == 0) { block = 40; continue; }
                case 39:
                    api.y6.i.l(arg3);
                case 40:
                    throw (Throwable) arg1;
                case 41:
                    arg1 = api.java.io.IOException.$allocate();
                    arg2 = "Context is null";
                    ((api.java.io.IOException) arg1).$init(arg2);
                    throw (Throwable) arg1;
            }
        }
    }

    /** g(LG4/a;)LG4/a; */
    public static Object g(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null;
        o0 = "Application information";
        ((api.G4.a) arg1).e(o0);
        o0 = ((api.l0.a) self).d;
        o0 = ((api.s1.a) o0).b();
        o1 = api.java.lang.StringBuilder.$allocate();
        ((api.java.lang.StringBuilder) o1).$init();
        o2 = "app_version = ";
        ((api.java.lang.StringBuilder) o1).append(o2);
        ((api.java.lang.StringBuilder) o1).append(o0);
        o0 = ((api.java.lang.StringBuilder) o1).$toString();
        o1 = ((api.l0.a) self).d;
        o1 = ((api.s1.a) o1).c();
        o2 = api.java.lang.StringBuilder.$allocate();
        ((api.java.lang.StringBuilder) o2).$init();
        o3 = "version_title = ";
        ((api.java.lang.StringBuilder) o2).append(o3);
        ((api.java.lang.StringBuilder) o2).append(o1);
        o1 = ((api.java.lang.StringBuilder) o2).$toString();
        o2 = api.com.adguard.corelibs.CoreLibs.getCoreLibsVersions();
        o3 = "getCoreLibsVersions(...)";
        api.kotlin.jvm.internal.p.e(o2, o3);
        o2 = ((api.l0.a) self).m(o2);
        o3 = api.java.lang.StringBuilder.$allocate();
        ((api.java.lang.StringBuilder) o3).$init();
        o4 = "core_libs_versions = ";
        ((api.java.lang.StringBuilder) o3).append(o4);
        ((api.java.lang.StringBuilder) o3).append(o2);
        o2 = ((api.java.lang.StringBuilder) o3).$toString();
        o3 = "dns_libs_versions = 2.10.2";
        o4 = "multikit_version = 4.0.24";
        o0 = new api.java.lang.String[] {(api.java.lang.String) o0, (api.java.lang.String) o1, (api.java.lang.String) o2, (api.java.lang.String) o3, (api.java.lang.String) o4};
        o0 = api.n6.q.p(o0);
        ((api.G4.a) arg1).f(o0);
        return arg1;
    }

    /** h(LG4/a;)LG4/a; */
    public static Object h(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null;
        o0 = "Current device information";
        ((api.G4.a) arg1).e(o0);
        o0 = api.android.os.Build.BRAND;
        o1 = api.java.lang.StringBuilder.$allocate();
        ((api.java.lang.StringBuilder) o1).$init();
        o2 = "brand = ";
        ((api.java.lang.StringBuilder) o1).append(o2);
        ((api.java.lang.StringBuilder) o1).append(o0);
        o0 = ((api.java.lang.StringBuilder) o1).$toString();
        o1 = api.android.os.Build.MANUFACTURER;
        o2 = api.java.lang.StringBuilder.$allocate();
        ((api.java.lang.StringBuilder) o2).$init();
        o3 = "manufacturer = ";
        ((api.java.lang.StringBuilder) o2).append(o3);
        ((api.java.lang.StringBuilder) o2).append(o1);
        o1 = ((api.java.lang.StringBuilder) o2).$toString();
        o2 = api.android.os.Build.MODEL;
        o3 = api.java.lang.StringBuilder.$allocate();
        ((api.java.lang.StringBuilder) o3).$init();
        o4 = "model = ";
        ((api.java.lang.StringBuilder) o3).append(o4);
        ((api.java.lang.StringBuilder) o3).append(o2);
        o2 = ((api.java.lang.StringBuilder) o3).$toString();
        o3 = api.android.os.Build$VERSION.RELEASE;
        o4 = api.java.lang.StringBuilder.$allocate();
        ((api.java.lang.StringBuilder) o4).$init();
        o5 = "version = ";
        ((api.java.lang.StringBuilder) o4).append(o5);
        ((api.java.lang.StringBuilder) o4).append(o3);
        o3 = ((api.java.lang.StringBuilder) o4).$toString();
        o0 = new api.java.lang.String[] {(api.java.lang.String) o0, (api.java.lang.String) o1, (api.java.lang.String) o2, (api.java.lang.String) o3};
        o0 = api.n6.q.p(o0);
        ((api.G4.a) arg1).f(o0);
        o0 = api.android.os.Build$VERSION.SECURITY_PATCH;
        o1 = api.java.lang.StringBuilder.$allocate();
        ((api.java.lang.StringBuilder) o1).$init();
        o2 = "security_patch = ";
        ((api.java.lang.StringBuilder) o1).append(o2);
        ((api.java.lang.StringBuilder) o1).append(o0);
        o0 = ((api.java.lang.StringBuilder) o1).$toString();
        ((api.G4.a) arg1).g(o0);
        return arg1;
    }

    /** i(LG4/a;)LG4/a; */
    public static Object i(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null, o11 = null;
        int i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0, i8 = 0, i9 = 0, i10 = 0, i11 = 0;
        o0 = "Environment information";
        ((api.G4.a) arg1).e(o0);
        o0 = ((api.l0.a) self).e;
        o0 = ((api.I2.e) o0).j();
        o0 = ((api.I2.e$c) o0).a();
        o1 = api.java.lang.StringBuilder.$allocate();
        ((api.java.lang.StringBuilder) o1).$init();
        o2 = "connectivity_state = ";
        ((api.java.lang.StringBuilder) o1).append(o2);
        ((api.java.lang.StringBuilder) o1).append$2(o0);
        o0 = ((api.java.lang.StringBuilder) o1).$toString();
        o1 = ((api.l0.a) self).f;
        i2 = 1;
        i3 = 0;
        o3 = null;
        i4 = 0;
        o4 = null;
        o1 = api.z2.f$a.a(o1, i4, i2, o3);
        o1 = ((api.z2.c) o1).getMessage();
        o2 = api.java.lang.StringBuilder.$allocate();
        ((api.java.lang.StringBuilder) o2).$init();
        o3 = "private_dns = ";
        ((api.java.lang.StringBuilder) o2).append(o3);
        ((api.java.lang.StringBuilder) o2).append(o1);
        o1 = ((api.java.lang.StringBuilder) o2).$toString();
        o2 = ((api.l0.a) self).g;
        o2 = ((api.w.b) o2).I();
        o3 = ((api.w.b$c) o2).a();
        i10 = 62;
        i11 = 0;
        o11 = null;
        o4 = ", ";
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
        o2 = api.n6.q.v0(o3, o4, o5, o6, i7, o8, o9, i10, o11);
        o3 = api.java.lang.StringBuilder.$allocate();
        ((api.java.lang.StringBuilder) o3).$init();
        o4 = "system_dns = ";
        ((api.java.lang.StringBuilder) o3).append(o4);
        ((api.java.lang.StringBuilder) o3).append(o2);
        o2 = ((api.java.lang.StringBuilder) o3).$toString();
        o3 = ((api.l0.a) self).h;
        o3 = ((api.H.g) o3).I();
        o3 = ((api.H.g$b) o3).a();
        o3 = ((api.l0.a) self).n(o3);
        o4 = api.java.lang.StringBuilder.$allocate();
        ((api.java.lang.StringBuilder) o4).$init();
        o5 = "https_filtering = ";
        ((api.java.lang.StringBuilder) o4).append(o5);
        ((api.java.lang.StringBuilder) o4).append(o3);
        o3 = ((api.java.lang.StringBuilder) o4).$toString();
        o0 = new api.java.lang.String[] {(api.java.lang.String) o0, (api.java.lang.String) o1, (api.java.lang.String) o2, (api.java.lang.String) o3};
        o0 = api.n6.q.p(o0);
        ((api.G4.a) arg1).f(o0);
        return arg1;
    }

    /** j(LG4/a;Ljava/lang/String;Ljava/util/Map;)LG4/a; */
    public static Object j(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.G4.a) arg1).e(arg2);
                    arg2 = api.java.util.ArrayList.$allocate();
                    i0 = ((api.java.util.Map) arg3).size();
                    ((api.java.util.ArrayList) arg2).$init(i0);
                    arg3 = ((api.java.util.Map) arg3).entrySet();
                    arg3 = ((api.java.util.Set) arg3).iterator();
                case 1:
                    i0 = ((api.java.util.Iterator) arg3).hasNext();
                    if (i0 == 0) { block = 3; continue; }
                case 2:
                    o0 = ((api.java.util.Iterator) arg3).next();
                    o0 = bridge.Runtime.cast(o0, api.java.util.Map$Entry.class);
                    o1 = ((api.java.util.Map$Entry) o0).getKey();
                    o0 = ((api.java.util.Map$Entry) o0).getValue();
                    o2 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o2).$init();
                    ((api.java.lang.StringBuilder) o2).append$2(o1);
                    o1 = ": ";
                    ((api.java.lang.StringBuilder) o2).append(o1);
                    ((api.java.lang.StringBuilder) o2).append$2(o0);
                    o0 = ((api.java.lang.StringBuilder) o2).$toString();
                    ((api.java.util.Collection) arg2).add(o0);
                    block = 1; continue;
                case 3:
                    ((api.G4.a) arg1).f(arg2);
                    return arg1;
            }
        }
    }

    /** k(Lo3/c;Ljava/io/File;)Ljava/io/File; */
    public static Object k(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null;
        int i2 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.o3.c) arg1).c();
                    o1 = api.java.io.File.$allocate();
                    ((api.java.io.File) o1).$init(arg2, o0);
                    arg2 = api.l0.a.q;
                    arg2 = api.l0.a$d.a(arg2);
                    o0 = "";
                    arg2 = ((api.java.util.regex.Pattern) arg2).matcher(o0);
                    o0 = "matcher(...)";
                    api.kotlin.jvm.internal.p.e(arg2, o0);
                    o0 = ((api.l0.a) self).k;
                    o0 = ((api.o3.a) o0).h(arg1);
                    i2 = 0;
                    o2 = null;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    arg2 = api.l0.a.r;
                    o0 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o0).$init();
                    o1 = "Failed to open input stream for ";
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    ((api.java.lang.StringBuilder) o0).append$2(arg1);
                    arg1 = ", skipping file";
                    ((api.java.lang.StringBuilder) o0).append(arg1);
                    arg1 = ((api.java.lang.StringBuilder) o0).$toString();
                    ((api.F2.n) arg2).warn(arg1);
                    return o2;
                case 2:
                    try {
                        o3 = api.java.io.BufferedReader.$allocate();
                        o4 = api.java.io.InputStreamReader.$allocate();
                        ((api.java.io.InputStreamReader) o4).$init(o0);
                        ((api.java.io.BufferedReader) o3).$init(o4);
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 11; continue;
                    }
                case 3:
                    try {
                        o0 = api.java.io.BufferedWriter.$allocate();
                        o4 = api.io.sentry.instrumentation.file.m.$allocate();
                        ((api.io.sentry.instrumentation.file.m) o4).$init(o1);
                        ((api.java.io.BufferedWriter) o0).$init(o4);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 12; continue;
                    }
                case 4:
                    try {
                        o4 = ((api.java.io.BufferedReader) o3).readLine();
                        if (o4 == null) { block = 7; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 5:
                    try {
                        api.kotlin.jvm.internal.p.c(o4);
                        ((api.java.util.regex.Matcher) arg2).reset(o4);
                        o4 = "$1: [stripped]";
                        o4 = ((api.java.util.regex.Matcher) arg2).replaceAll(o4);
                        ((api.java.io.Writer) o0).write(o4);
                        ((api.java.io.BufferedWriter) o0).newLine();
                        block = 4; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 6:
                    try {
                        arg2 = caughtError;
                        block = 13; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 7:
                    try {
                        arg2 = api.m6.E.a;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 8:
                    try {
                        api.y6.c.a(o0, o2);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 12; continue;
                    }
                case 9:
                    try {
                        api.y6.c.a(o3, o2);
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 11; continue;
                    }
                case 10:
                    block = 20; continue;
                case 11:
                    arg2 = caughtError;
                    block = 19; continue;
                case 12:
                    arg2 = caughtError;
                    block = 16; continue;
                case 13:
                    try {
                        throw (Throwable) arg2;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 14; continue;
                    }
                case 14:
                    o1 = caughtError;
                case 15:
                    try {
                        api.y6.c.a(o0, arg2);
                        throw (Throwable) o1;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 12; continue;
                    }
                case 16:
                    try {
                        throw (Throwable) arg2;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 17; continue;
                    }
                case 17:
                    o0 = caughtError;
                case 18:
                    try {
                        api.y6.c.a(o3, arg2);
                        throw (Throwable) o0;
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 11; continue;
                    }
                case 19:
                    o0 = api.l0.a.r;
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    o3 = "Failed to sanitize log file ";
                    ((api.java.lang.StringBuilder) o1).append(o3);
                    ((api.java.lang.StringBuilder) o1).append$2(arg1);
                    arg1 = ((api.java.lang.StringBuilder) o1).$toString();
                    ((api.F2.n) o0).error(arg1, arg2);
                    o1 = o2;
                case 20:
                    return o1;
            }
        }
    }

    /** l(Ljava/util/Set;)Ljava/util/List; */
    public static Object l(Object self, Object arg1) throws Throwable {
        Object o0 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null, o10 = null;
        int i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i7 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.java.util.ArrayList.$allocate();
                    i1 = 10;
                    i2 = api.n6.q.x(arg1, i1);
                    ((api.java.util.ArrayList) o0).$init(i2);
                    arg1 = ((api.java.lang.Iterable) arg1).iterator();
                case 1:
                    i2 = ((api.java.util.Iterator) arg1).hasNext();
                    if (i2 == 0) { block = 45; continue; }
                case 2:
                    o2 = ((api.java.util.Iterator) arg1).next();
                    o2 = bridge.Runtime.cast(o2, api.l0.a$e.class);
                    o3 = api.l0.a$e$e.a;
                    i3 = api.kotlin.jvm.internal.p.a(o2, o3);
                    if (i3 == 0) { block = 7; continue; }
                case 3:
                    o2 = ((api.l0.a) self).j;
                    o2 = ((api.h.k) o2).e();
                    if (o2 == null) { block = 5; continue; }
                case 4:
                    o3 = ((api.l0.a) self).k;
                    o2 = ((api.o3.a) o3).c(o2);
                    if (o2 != null) { block = 6; continue; }
                case 5:
                    o2 = api.n6.q.m();
                case 6:
                    o3 = api.l0.a$g.$allocate();
                    o4 = "log";
                    o5 = ((api.l0.a) self).k;
                    ((api.l0.a$g) o3).$init(o2, o4, o5);
                    block = 43; continue;
                case 7:
                    o3 = api.l0.a$e$f.a;
                    i3 = api.kotlin.jvm.internal.p.a(o2, o3);
                    i4 = 0;
                    o4 = null;
                    if (i3 == 0) { block = 13; continue; }
                case 8:
                    o2 = ((api.l0.a) self).c;
                    o2 = ((api.h.m) o2).b();
                    o3 = api.java.util.ArrayList.$allocate();
                    i5 = api.n6.q.x(o2, i1);
                    ((api.java.util.ArrayList) o3).$init(i5);
                    o2 = ((api.java.lang.Iterable) o2).iterator();
                case 9:
                    i5 = ((api.java.util.Iterator) o2).hasNext();
                    if (i5 == 0) { block = 11; continue; }
                case 10:
                    o5 = ((api.java.util.Iterator) o2).next();
                    o5 = bridge.Runtime.cast(o5, api.java.lang.String.class);
                    o6 = ((api.l0.a) self).k;
                    o5 = ((api.o3.a) o6).j(o5);
                    ((api.java.util.Collection) o3).add(o5);
                    block = 9; continue;
                case 11:
                    o2 = api.l0.a$h.$allocate();
                    o5 = ((api.l0.a) self).k;
                    ((api.l0.a$h) o2).$init(o3, o4, o5);
                case 12:
                    o3 = o2;
                    block = 43; continue;
                case 13:
                    o3 = api.l0.a$e$c.a;
                    i3 = api.kotlin.jvm.internal.p.a(o2, o3);
                    if (i3 == 0) { block = 18; continue; }
                case 14:
                    o2 = api.l0.a.q;
                    o3 = ((api.l0.a) self).k;
                    o2 = ((api.l0.a$d) o2).b(o3);
                    if (o2 == null) { block = 16; continue; }
                case 15:
                    o3 = ((api.l0.a) self).k;
                    o2 = ((api.o3.a) o3).c(o2);
                    o3 = api.l0.a$l.$allocate();
                    ((api.l0.a$l) o3).$init();
                    o2 = api.n6.q.S0(o2, o3);
                    i3 = 3;
                    o2 = api.n6.q.V0(o2, i3);
                    if (o2 != null) { block = 17; continue; }
                case 16:
                    o2 = api.n6.q.m();
                case 17:
                    o3 = api.l0.a$h.$allocate();
                    o4 = "dump";
                    o5 = ((api.l0.a) self).k;
                    ((api.l0.a$h) o3).$init(o2, o4, o5);
                    block = 43; continue;
                case 18:
                    o3 = api.l0.a$e$h.a;
                    i3 = api.kotlin.jvm.internal.p.a(o2, o3);
                    if (i3 == 0) { block = 23; continue; }
                case 19:
                    o2 = api.l0.a.q;
                    o3 = ((api.l0.a) self).k;
                    o2 = ((api.l0.a$d) o2).g(o3);
                    if (o2 == null) { block = 21; continue; }
                case 20:
                    o3 = ((api.l0.a) self).k;
                    o2 = ((api.o3.a) o3).c(o2);
                    if (o2 != null) { block = 22; continue; }
                case 21:
                    o2 = api.n6.q.m();
                case 22:
                    o3 = api.l0.a$h.$allocate();
                    o4 = "android preferences";
                    o5 = ((api.l0.a) self).k;
                    ((api.l0.a$h) o3).$init(o2, o4, o5);
                    block = 43; continue;
                case 23:
                    o3 = api.l0.a$e$b.a;
                    i3 = api.kotlin.jvm.internal.p.a(o2, o3);
                    if (i3 == 0) { block = 28; continue; }
                case 24:
                    o2 = api.l0.a.q;
                    o3 = ((api.l0.a) self).k;
                    o2 = ((api.l0.a$d) o2).c(o3);
                    if (o2 == null) { block = 26; continue; }
                case 25:
                    o3 = ((api.l0.a) self).k;
                    o2 = ((api.o3.a) o3).c(o2);
                    if (o2 != null) { block = 27; continue; }
                case 26:
                    o2 = api.n6.q.m();
                case 27:
                    o3 = api.l0.a$h.$allocate();
                    o4 = "har";
                    o5 = ((api.l0.a) self).k;
                    ((api.l0.a$h) o3).$init(o2, o4, o5);
                    block = 43; continue;
                case 28:
                    o3 = api.l0.a$e$i.a;
                    i3 = api.kotlin.jvm.internal.p.a(o2, o3);
                    if (i3 == 0) { block = 30; continue; }
                case 29:
                    o2 = ((api.l0.a) self).d();
                    o3 = api.l0.a$j.$allocate();
                    o4 = "state.md";
                    ((api.l0.a$j) o3).$init(o4, o2);
                    block = 43; continue;
                case 30:
                    o3 = api.l0.a$e$d.a;
                    i3 = api.kotlin.jvm.internal.p.a(o2, o3);
                    if (i3 == 0) { block = 32; continue; }
                case 31:
                    o2 = ((api.l0.a) self).c();
                    o3 = api.l0.a$j.$allocate();
                    o4 = "installed_apps.txt";
                    ((api.l0.a$j) o3).$init(o4, o2);
                    block = 43; continue;
                case 32:
                    o3 = api.l0.a$e$a.a;
                    i3 = api.kotlin.jvm.internal.p.a(o2, o3);
                    if (i3 == 0) { block = 34; continue; }
                case 33:
                    o2 = ((api.l0.a) self).m;
                    o2 = ((api.t4.t) o2).a();
                    o3 = api.l0.a$j.$allocate();
                    o4 = "thread_dump.txt";
                    ((api.l0.a$j) o3).$init(o4, o2);
                    block = 43; continue;
                case 34:
                    i3 = (o2 instanceof api.l0.a$e$g ? 1 : 0);
                    if (i3 == 0) { block = 44; continue; }
                case 35:
                    o3 = "settings";
                    o5 = ".zip";
                    o3 = api.java.io.File.createTempFile(o3, o5);
                    o2 = bridge.Runtime.cast(o2, api.l0.a$e$g.class);
                    o2 = ((api.l0.a$e$g) o2).a();
                    o5 = ((api.l0.a) self).b;
                    api.kotlin.jvm.internal.p.c(o3);
                    o6 = api.android.net.Uri.fromFile(o3);
                    o5 = ((api.J.o) o5).a(o6);
                    o6 = api.l0.a.r;
                    o7 = ((api.f0.a) o5).a();
                    o8 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o8).$init();
                    o9 = "Export requisite collecting result is: ";
                    ((api.java.lang.StringBuilder) o8).append(o9);
                    ((api.java.lang.StringBuilder) o8).append(o7);
                    o7 = ((api.java.lang.StringBuilder) o8).$toString();
                    ((api.F2.n) o6).debug(o7);
                    i7 = (o5 instanceof api.f0.a$a ? 1 : 0);
                    if (i7 == 0) { block = 37; continue; }
                case 36:
                    o5 = bridge.Runtime.cast(o5, api.f0.a$a.class);
                    block = 38; continue;
                case 37:
                    o5 = o4;
                case 38:
                    if (o5 == null) { block = 41; continue; }
                case 39:
                    o7 = ((api.l0.a) self).b;
                    o8 = api.android.net.Uri.fromFile(o3);
                    o9 = api.f0.c.$allocate();
                    o10 = ((api.f0.a$a) o5).b();
                    o10 = ((api.f0.c) o10).c();
                    o5 = ((api.f0.a$a) o5).b();
                    o5 = ((api.f0.c) o5).b();
                    o2 = api.n6.q.b1(o2);
                    ((api.f0.c) o9).$init(o10, o5, o2);
                    o2 = ((api.J.o) o7).b(o8, o9);
                    if (o2 == null) { block = 41; continue; }
                case 40:
                    o2 = ((api.f0.b) o2).a();
                    o5 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o5).$init();
                    o7 = "Storage export result is: ";
                    ((api.java.lang.StringBuilder) o5).append(o7);
                    ((api.java.lang.StringBuilder) o5).append(o2);
                    o2 = ((api.java.lang.StringBuilder) o5).$toString();
                    ((api.F2.n) o6).debug(o2);
                    block = 42; continue;
                case 41:
                    o2 = "Failed to export settings to the logs";
                    ((api.F2.n) o6).error(o2);
                case 42:
                    o2 = api.l0.a$i.$allocate();
                    o5 = ((api.l0.a) self).k;
                    o3 = ((api.java.io.File) o3).getAbsolutePath();
                    o6 = "getAbsolutePath(...)";
                    api.kotlin.jvm.internal.p.e(o3, o6);
                    o3 = ((api.o3.a) o5).j(o3);
                    o5 = ((api.l0.a) self).k;
                    ((api.l0.a$i) o2).$init(o3, o4, o5);
                    block = 12; continue;
                case 43:
                    ((api.java.util.Collection) o0).add(o3);
                    block = 1; continue;
                case 44:
                    arg1 = api.m6.l.$allocate();
                    ((api.m6.l) arg1).$init();
                    throw (Throwable) arg1;
                case 45:
                    return o0;
            }
        }
    }

    /** m(Lcom/adguard/corelibs/CoreLibs$Versions;)Ljava/lang/String; */
    public static Object m(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null;
        o0 = ((api.com.adguard.corelibs.CoreLibs$Versions) arg1).core;
        o1 = ((api.com.adguard.corelibs.CoreLibs$Versions) arg1).contentScript;
        o2 = ((api.com.adguard.corelibs.CoreLibs$Versions) arg1).scriptletsLibrary;
        o3 = ((api.com.adguard.corelibs.CoreLibs$Versions) arg1).stealthScript;
        arg1 = ((api.com.adguard.corelibs.CoreLibs$Versions) arg1).userScriptWrapper;
        o4 = api.java.lang.StringBuilder.$allocate();
        ((api.java.lang.StringBuilder) o4).$init();
        o5 = "[core=";
        ((api.java.lang.StringBuilder) o4).append(o5);
        ((api.java.lang.StringBuilder) o4).append(o0);
        o0 = " contentScript=";
        ((api.java.lang.StringBuilder) o4).append(o0);
        ((api.java.lang.StringBuilder) o4).append(o1);
        o0 = " scriptletsLibrary=";
        ((api.java.lang.StringBuilder) o4).append(o0);
        ((api.java.lang.StringBuilder) o4).append(o2);
        o0 = " stealthScript=";
        ((api.java.lang.StringBuilder) o4).append(o0);
        ((api.java.lang.StringBuilder) o4).append(o3);
        o0 = " userScriptWrapper=";
        ((api.java.lang.StringBuilder) o4).append(o0);
        ((api.java.lang.StringBuilder) o4).append(arg1);
        arg1 = "]";
        ((api.java.lang.StringBuilder) o4).append(arg1);
        arg1 = ((api.java.lang.StringBuilder) o4).$toString();
        return arg1;
    }

    /** n(LH/i;)Ljava/lang/String; */
    public static Object n(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null;
        int i0 = 0, i2 = 0;
        long l4 = 0L, l6 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.H.i) arg1).d();
                    o1 = ((api.H.i) arg1).b();
                    i2 = 0;
                    o2 = null;
                    if (o1 == null) { block = 2; continue; }
                case 1:
                    o1 = ((api.H.b) o1).g();
                    block = 3; continue;
                case 2:
                    o1 = o2;
                case 3:
                    o3 = ((api.H.i) arg1).b();
                    if (o3 == null) { block = 5; continue; }
                case 4:
                    o3 = ((api.H.b) o3).e();
                    block = 6; continue;
                case 5:
                    o3 = o2;
                case 6:
                    o4 = ((api.H.i) arg1).b();
                    if (o4 == null) { block = 9; continue; }
                case 7:
                    o4 = ((api.H.b) o4).f();
                    if (o4 == null) { block = 9; continue; }
                case 8:
                    l4 = ((api.java.util.Date) o4).getTime();
                    o4 = api.java.lang.Long.valueOf(l4);
                    block = 10; continue;
                case 9:
                    o4 = o2;
                case 10:
                    o5 = ((api.H.i) arg1).b();
                    if (o5 == null) { block = 12; continue; }
                case 11:
                    o5 = ((api.H.b) o5).c();
                    block = 13; continue;
                case 12:
                    o5 = o2;
                case 13:
                    arg1 = ((api.H.i) arg1).b();
                    if (arg1 == null) { block = 16; continue; }
                case 14:
                    arg1 = ((api.H.b) arg1).d();
                    if (arg1 == null) { block = 16; continue; }
                case 15:
                    l6 = ((api.java.util.Date) arg1).getTime();
                    o2 = api.java.lang.Long.valueOf(l6);
                case 16:
                    arg1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) arg1).$init();
                    o6 = "enabled: ";
                    ((api.java.lang.StringBuilder) arg1).append(o6);
                    ((api.java.lang.StringBuilder) arg1).append$3(i0);
                    o0 = ", cert_state: ";
                    ((api.java.lang.StringBuilder) arg1).append(o0);
                    ((api.java.lang.StringBuilder) arg1).append$2(o1);
                    o0 = ", personal_name: ";
                    ((api.java.lang.StringBuilder) arg1).append(o0);
                    ((api.java.lang.StringBuilder) arg1).append(o3);
                    o0 = ", personal_validation_date: ";
                    ((api.java.lang.StringBuilder) arg1).append(o0);
                    ((api.java.lang.StringBuilder) arg1).append$2(o4);
                    o0 = ", intermediate_name: ";
                    ((api.java.lang.StringBuilder) arg1).append(o0);
                    ((api.java.lang.StringBuilder) arg1).append(o5);
                    o0 = ", intermediate_validation_date: ";
                    ((api.java.lang.StringBuilder) arg1).append(o0);
                    ((api.java.lang.StringBuilder) arg1).append$2(o2);
                    arg1 = ((api.java.lang.StringBuilder) arg1).$toString();
                    return arg1;
            }
        }
    }
}
