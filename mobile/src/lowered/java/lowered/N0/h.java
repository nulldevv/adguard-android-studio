package lowered.N0;

/** N0.h */
public final class h {
    /** LN0/h$a; */
    public static Object h;
    /** LC3/n; */
    public static Object i;
    /** LD1/h; */
    public Object a;
    /** La1/a; */
    public Object b;
    /** Landroid/content/Context; */
    public Object c;
    /** LF5/f; */
    public Object d;
    /** LN0/a; */
    public Object e;
    /** LQ3/a; */
    public Object f;
    /** LX3/c; */
    public Object g;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = api.N0.h$a.$allocate();
        i1 = 0;
        o1 = null;
        ((api.N0.h$a) o0).$init(o1);
        api.N0.h.h = o0;
        o0 = api.C3.q.a;
        o1 = api.N0.h.class;
        o1 = api.kotlin.jvm.internal.H.b(o1);
        o0 = ((api.C3.q) o0).b(o1);
        api.N0.h.i = o0;
        return;
    }

    /** <init>(LD1/h;La1/a;Landroid/content/Context;LF5/f;LN0/a;LQ3/a;LX3/c;)V */
    public static void initialize(Object self, Object arg1, Object arg2, Object arg3, Object arg4, Object arg5, Object arg6, Object arg7) throws Throwable {
        Object o0 = null;
        o0 = "links";
        api.kotlin.jvm.internal.p.g(arg1, o0);
        o0 = "settingsManager";
        api.kotlin.jvm.internal.p.g(arg2, o0);
        o0 = "context";
        api.kotlin.jvm.internal.p.g(arg3, o0);
        o0 = "localization";
        api.kotlin.jvm.internal.p.g(arg4, o0);
        o0 = "activeProtectionState";
        api.kotlin.jvm.internal.p.g(arg5, o0);
        o0 = "httpClient";
        api.kotlin.jvm.internal.p.g(arg6, o0);
        o0 = "jsonSerializer";
        api.kotlin.jvm.internal.p.g(arg7, o0);
        ((api.java.lang.Object) self).$init();
        ((api.N0.h) self).a = arg1;
        ((api.N0.h) self).b = arg2;
        ((api.N0.h) self).c = arg3;
        ((api.N0.h) self).d = arg4;
        ((api.N0.h) self).e = arg5;
        ((api.N0.h) self).f = arg6;
        ((api.N0.h) self).g = arg7;
        return;
    }

    /** c(LN0/h;)LN0/a; */
    public static Object c(Object arg1) throws Throwable {
        arg1 = ((api.N0.h) arg1).e;
        return arg1;
    }

    /** d(LN0/h;)Landroid/content/Context; */
    public static Object d(Object arg1) throws Throwable {
        arg1 = ((api.N0.h) arg1).c;
        return arg1;
    }

    /** e(LN0/h;)LD1/h; */
    public static Object e(Object arg1) throws Throwable {
        arg1 = ((api.N0.h) arg1).a;
        return arg1;
    }

    /** f(LN0/h;)LF5/f; */
    public static Object f(Object arg1) throws Throwable {
        arg1 = ((api.N0.h) arg1).d;
        return arg1;
    }

    /** g(LN0/h;)La1/a; */
    public static Object g(Object arg1) throws Throwable {
        arg1 = ((api.N0.h) arg1).b;
        return arg1;
    }

    /** Y1(Ljava/lang/String;)LN0/f; */
    public static Object Y1(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "licenseKey";
                    api.kotlin.jvm.internal.p.g(arg1, o0);
                    o0 = ((api.N0.h) self).f;
                    o1 = ((api.N0.h) self).a;
                    o1 = ((api.D1.h) o1).h();
                    o2 = api.N0.h$c.$allocate();
                    i3 = 2000;
                    ((api.N0.h$c) o2).$init(self, i3, arg1);
                    o0 = ((api.Q3.a) o0).b(o1, o2);
                    o1 = api.N0.h.i;
                    api.x3.l.a(o0, o1);
                    o1 = api.L0.f.u;
                    o2 = ((api.N0.h) self).g;
                    o0 = api.Q3.m.a(o0, o1, o2);
                    o0 = bridge.Runtime.cast(o0, api.L0.f.class);
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    arg1 = api.N0.f$f.a;
                    return arg1;
                case 2:
                    o1 = ((api.L0.f) o0).j();
                    i2 = -1;
                    if (o1 != null) { block = 4; continue; }
                case 3:
                    i1 = i2;
                    block = 5; continue;
                case 4:
                    o3 = api.N0.h$b.a;
                    i1 = ((api.java.lang.Enum) o1).ordinal();
                    i1 = ((int[]) o3)[i1];
                case 5:
                    if (i1 == i2) { block = 27; continue; }
                case 6:
                    i3 = 1;
                    if (i1 == i3) { block = 26; continue; }
                case 7:
                    i4 = 2;
                    if (i1 == i4) { block = 25; continue; }
                case 8:
                    i5 = 3;
                    if (i1 == i5) { block = 21; continue; }
                case 9:
                    o0 = ((api.L0.f) o0).f();
                    if (o0 != null) { block = 11; continue; }
                case 10:
                    block = 12; continue;
                case 11:
                    o1 = api.N0.h$b.b;
                    i0 = ((api.java.lang.Enum) o0).ordinal();
                    i2 = ((int[]) o1)[i0];
                case 12:
                    if (i2 == i3) { block = 20; continue; }
                case 13:
                    if (i2 == i4) { block = 19; continue; }
                case 14:
                    if (i2 == i5) { block = 18; continue; }
                case 15:
                    i0 = 4;
                    if (i2 == i0) { block = 17; continue; }
                case 16:
                    arg1 = api.N0.f$f.a;
                    return arg1;
                case 17:
                    o0 = api.N0.f$c.$allocate();
                    ((api.N0.f$c) o0).$init(arg1);
                    return o0;
                case 18:
                    o0 = api.N0.f$b.$allocate();
                    ((api.N0.f$b) o0).$init(arg1);
                    return o0;
                case 19:
                    arg1 = api.N0.f$d.a;
                    return arg1;
                case 20:
                    o0 = api.N0.f$a.$allocate();
                    ((api.N0.f$a) o0).$init(arg1);
                    return o0;
                case 21:
                    arg1 = api.N0.f$e.$allocate();
                    i0 = ((api.L0.f) o0).l();
                    if (i0 == 0) { block = 23; continue; }
                case 22:
                    o0 = api.w2.b.Trial;
                    block = 24; continue;
                case 23:
                    o0 = api.w2.b.License;
                case 24:
                    ((api.N0.f$e) arg1).$init(o0);
                    return arg1;
                case 25:
                    arg1 = api.N0.f$e.$allocate();
                    o0 = api.w2.b.Trial;
                    ((api.N0.f$e) arg1).$init(o0);
                    return arg1;
                case 26:
                    o0 = api.N0.f$b.$allocate();
                    ((api.N0.f$b) o0).$init(arg1);
                    return o0;
                case 27:
                    arg1 = api.N0.f$f.a;
                    return arg1;
            }
        }
    }

    /** a(Ljava/lang/String;)LN0/k; */
    public static Object a(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null;
        int i7 = 0, i8 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.N0.h) self).q(arg1);
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    arg1 = api.N0.k$t.e;
                    o0 = api.N0.h.i;
                    o1 = "The Backend response is null, let\'s provide the Unknown Plus state";
                    ((api.C3.n) o0).debug(o1);
                    return arg1;
                case 2:
                    o1 = ((api.L0.f) o0).j();
                    o2 = api.L0.e.Error;
                    if (o1 == o2) { block = 20; continue; }
                case 3:
                    o1 = ((api.L0.f) o0).f();
                    o2 = api.L0.c.Blocked;
                    if (o1 != o2) { block = 5; continue; }
                case 4:
                    block = 20; continue;
                case 5:
                    o1 = ((api.N0.h) self).p(o0);
                    if (o1 == null) { block = 7; continue; }
                case 6:
                    return o1;
                case 7:
                    o1 = ((api.N0.h) self).o(o0);
                    if (o1 == null) { block = 9; continue; }
                case 8:
                    return o1;
                case 9:
                    arg1 = ((api.N0.h) self).n(o0, arg1);
                    if (arg1 == null) { block = 11; continue; }
                case 10:
                    return arg1;
                case 11:
                    arg1 = ((api.L0.f) o0).j();
                    o1 = api.L0.e.Trial;
                    if (arg1 == o1) { block = 19; continue; }
                case 12:
                    iA1 = ((api.L0.f) o0).l();
                    if (iA1 == 0) { block = 14; continue; }
                case 13:
                    block = 19; continue;
                case 14:
                    arg1 = ((api.L0.f) o0).j();
                    o1 = api.L0.e.Premium;
                    if (arg1 != o1) { block = 18; continue; }
                case 15:
                    arg1 = ((api.N0.h) self).i(o0);
                    if (arg1 != null) { block = 17; continue; }
                case 16:
                    arg1 = ((api.N0.h) self).h(o0);
                case 17:
                    return arg1;
                case 18:
                    arg1 = api.N0.k$k.$allocate();
                    o1 = ((api.L0.f) o0).d();
                    o0 = ((api.L0.f) o0).b();
                    ((api.N0.k$k) arg1).$init(o1, o0);
                    return arg1;
                case 19:
                    arg1 = api.N0.k$s.$allocate();
                    o3 = ((api.L0.f) o0).d();
                    o4 = ((api.L0.f) o0).a();
                    o5 = ((api.L0.f) o0).e();
                    o6 = ((api.L0.f) o0).b();
                    i7 = ((api.L0.f) o0).c();
                    i8 = ((api.L0.f) o0).g();
                    o2 = arg1;
                    ((api.N0.k$s) o2).$init(o3, o4, o5, o6, i7, i8);
                    return arg1;
                case 20:
                    arg1 = ((api.N0.h) self).k(o0);
                    if (arg1 != null) { block = 23; continue; }
                case 21:
                    arg1 = ((api.N0.h) self).l(o0);
                    if (arg1 != null) { block = 23; continue; }
                case 22:
                    arg1 = ((api.N0.h) self).m(o0);
                case 23:
                    return arg1;
            }
        }
    }

    /** b()Z */
    public static int b(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.N0.h) self).f;
                    o1 = ((api.N0.h) self).a;
                    o1 = ((api.D1.h) o1).Q();
                    o2 = api.N0.h$e.$allocate();
                    ((api.N0.h$e) o2).$init(self);
                    o0 = ((api.Q3.a) o0).b(o1, o2);
                    i0 = ((api.Q3.l) o0).c();
                    o0 = api.java.lang.Integer.valueOf(i0);
                    i1 = ((api.java.lang.Number) o0).intValue();
                    i2 = 200;
                    if (i1 != i2) { block = 2; continue; }
                case 1:
                    block = 3; continue;
                case 2:
                    i0 = 0;
                    o0 = null;
                case 3:
                    if (o0 == null) { block = 5; continue; }
                case 4:
                    i0 = 1;
                    block = 6; continue;
                case 5:
                    i0 = 0;
                    o0 = null;
                case 6:
                    return i0;
            }
        }
    }

    /** h(LL0/f;)LN0/k; */
    public static Object h(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o6 = null, o7 = null;
        int i1 = 0, i4 = 0, i5 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o1 = ((api.L0.f) arg1).d();
                    if (o1 != null) { block = 2; continue; }
                case 1:
                    o0 = api.N0.k$k.$allocate();
                    i1 = 0;
                    o1 = null;
                    arg1 = ((api.L0.f) arg1).b();
                    ((api.N0.k$k) o0).$init(o1, arg1);
                    arg1 = api.N0.h.i;
                    o1 = "We didn\'t receive the license key and can\'t inflate the \'Paid license\' plus state. Let\'s provide a \'Free\' plus state";
                    ((api.C3.n) arg1).warn(o1);
                    return o0;
                case 2:
                    o7 = api.N0.k$n.$allocate();
                    o0 = ((api.L0.f) arg1).h();
                    o2 = ((api.N0.h) self).r(o0);
                    o3 = ((api.N0.h) self).j(arg1);
                    i4 = ((api.L0.f) arg1).c();
                    i5 = ((api.L0.f) arg1).g();
                    o6 = ((api.L0.f) arg1).e();
                    o0 = o7;
                    ((api.N0.k$n) o0).$init(o1, o2, o3, i4, i5, o6);
                    return o7;
            }
        }
    }

    /** i(LL0/f;)LN0/k; */
    public static Object i(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o9 = null, o10 = null;
        int i0 = 0, i1 = 0, i7 = 0, i8 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.L0.f) arg1).i();
                    i1 = 0;
                    o1 = null;
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    return o1;
                case 2:
                    o0 = ((api.L0.f) arg1).k();
                    if (o0 != null) { block = 4; continue; }
                case 3:
                    return o1;
                case 4:
                    o0 = ((api.L0.f) arg1).k();
                    o0 = ((api.L0.g) o0).c();
                    o2 = api.L0.g$c.Active;
                    if (o0 == o2) { block = 6; continue; }
                case 5:
                    return o1;
                case 6:
                    o0 = ((api.L0.f) arg1).k();
                    o0 = ((api.L0.g) o0).a();
                    if (o0 != null) { block = 8; continue; }
                case 7:
                    return o1;
                case 8:
                    o9 = ((api.L0.f) arg1).a();
                    if (o9 != null) { block = 10; continue; }
                case 9:
                    return o1;
                case 10:
                    o3 = ((api.L0.f) arg1).d();
                    if (o3 != null) { block = 12; continue; }
                case 11:
                    o0 = api.N0.k$k.$allocate();
                    arg1 = ((api.L0.f) arg1).b();
                    ((api.N0.k$k) o0).$init(o1, arg1);
                    arg1 = api.N0.h.i;
                    o1 = "We didn\'t receive the license key and can\'t inflate the \'Paid Subscription\' plus state. Let\'s provide a \'Free\' plus state";
                    ((api.C3.n) arg1).warn(o1);
                    return o0;
                case 12:
                    o1 = api.N0.k$o.$allocate();
                    o2 = ((api.L0.f) arg1).h();
                    o4 = ((api.N0.h) self).t(o2);
                    o5 = ((api.N0.h) self).s(o0);
                    o6 = ((api.N0.h) self).j(arg1);
                    i7 = ((api.L0.f) arg1).c();
                    i8 = ((api.L0.f) arg1).g();
                    o10 = ((api.L0.f) arg1).e();
                    o2 = o1;
                    ((api.N0.k$o) o2).$init(o3, o4, o5, o6, i7, i8, o9, o10);
                    return o1;
            }
        }
    }

    /** j(LL0/f;)LN0/k$l; */
    public static Object j(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.L0.f) arg1).i();
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    arg1 = api.N0.k$l$a.e;
                    block = 11; continue;
                case 2:
                    o0 = ((api.L0.f) arg1).k();
                    if (o0 == null) { block = 4; continue; }
                case 3:
                    o0 = ((api.L0.g) o0).b();
                    block = 5; continue;
                case 4:
                    i0 = 0;
                    o0 = null;
                case 5:
                    if (o0 == null) { block = 8; continue; }
                case 6:
                    o0 = api.N0.k$l$d.$allocate();
                    arg1 = ((api.L0.f) arg1).k();
                    arg1 = ((api.L0.g) arg1).b();
                    ((api.N0.k$l$d) o0).$init(arg1);
                case 7:
                    arg1 = o0;
                    block = 11; continue;
                case 8:
                    o0 = ((api.L0.f) arg1).a();
                    if (o0 == null) { block = 10; continue; }
                case 9:
                    o0 = api.N0.k$l$c.$allocate();
                    arg1 = ((api.L0.f) arg1).a();
                    ((api.N0.k$l$c) o0).$init(arg1);
                    block = 7; continue;
                case 10:
                    arg1 = api.N0.k$l$b.e;
                    o0 = api.N0.h.i;
                    o1 = "We received a license without expiration. Let\'s call it \'Unknown\'";
                    ((api.C3.n) o0).warn(o1);
                case 11:
                    return arg1;
            }
        }
    }

    /** k(LL0/f;)LN0/k; */
    public static Object k(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.L0.f) arg1).j();
                    o1 = api.L0.e.Error;
                    if (o0 != o1) { block = 4; continue; }
                case 1:
                    o0 = ((api.L0.f) arg1).f();
                    o1 = api.L0.c.Blocked;
                    if (o0 != o1) { block = 4; continue; }
                case 2:
                    arg1 = ((api.L0.f) arg1).d();
                    if (arg1 != null) { block = 4; continue; }
                case 3:
                    arg1 = api.N0.k$a.e;
                    return arg1;
                case 4:
                    iA1 = 0;
                    arg1 = null;
                    return arg1;
            }
        }
    }

    /** l(LL0/f;)LN0/k; */
    public static Object l(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o8 = null;
        int i0 = 0, i2 = 0, i6 = 0, i7 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.L0.f) arg1).j();
                    o1 = api.L0.e.Error;
                    i2 = 0;
                    o2 = null;
                    if (o0 != o1) { block = 8; continue; }
                case 1:
                    o0 = ((api.L0.f) arg1).f();
                    o1 = api.L0.c.Blocked;
                    if (o0 != o1) { block = 8; continue; }
                case 2:
                    o0 = ((api.L0.f) arg1).d();
                    if (o0 == null) { block = 8; continue; }
                case 3:
                    i0 = ((api.L0.f) arg1).l();
                    if (i0 == 0) { block = 5; continue; }
                case 4:
                    block = 8; continue;
                case 5:
                    o0 = ((api.L0.f) arg1).h();
                    if (o0 != null) { block = 7; continue; }
                case 6:
                    o0 = api.N0.k$k.$allocate();
                    arg1 = ((api.L0.f) arg1).b();
                    ((api.N0.k$k) o0).$init(o2, arg1);
                    arg1 = api.N0.h.i;
                    o1 = "We didn\'t receive license type and can\'t inflate \'Blocked license\' plus state. Let\'s provide a \'Free\' state";
                    ((api.C3.n) arg1).warn(o1);
                    return o0;
                case 7:
                    o1 = api.N0.k$b.$allocate();
                    o3 = ((api.L0.f) arg1).d();
                    o4 = ((api.N0.h) self).r(o0);
                    o5 = ((api.N0.h) self).j(arg1);
                    i6 = ((api.L0.f) arg1).c();
                    i7 = ((api.L0.f) arg1).g();
                    o8 = ((api.L0.f) arg1).e();
                    o2 = o1;
                    ((api.N0.k$b) o2).$init(o3, o4, o5, i6, i7, o8);
                    return o1;
                case 8:
                    return o2;
            }
        }
    }

    /** m(LL0/f;)LN0/k; */
    public static Object m(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null;
        int i0 = 0, i2 = 0, i7 = 0, i8 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.L0.f) arg1).j();
                    o1 = api.L0.e.Error;
                    i2 = 0;
                    o2 = null;
                    if (o0 != o1) { block = 7; continue; }
                case 1:
                    o0 = ((api.L0.f) arg1).f();
                    o1 = api.L0.c.Blocked;
                    if (o0 != o1) { block = 7; continue; }
                case 2:
                    i0 = ((api.L0.f) arg1).l();
                    if (i0 != 0) { block = 4; continue; }
                case 3:
                    block = 7; continue;
                case 4:
                    o0 = ((api.L0.f) arg1).h();
                    if (o0 != null) { block = 6; continue; }
                case 5:
                    o0 = api.N0.k$k.$allocate();
                    arg1 = ((api.L0.f) arg1).b();
                    ((api.N0.k$k) o0).$init(o2, arg1);
                    arg1 = api.N0.h.i;
                    o1 = "We didn\'t receive license type and can\'t inflate \'Blocked trial\' plus state. Let\'s provide a \'Free\' state";
                    ((api.C3.n) arg1).warn(o1);
                    return o0;
                case 6:
                    o0 = api.N0.k$c.$allocate();
                    o3 = ((api.L0.f) arg1).d();
                    o4 = ((api.L0.f) arg1).a();
                    o5 = ((api.L0.f) arg1).e();
                    o6 = ((api.L0.f) arg1).b();
                    i7 = ((api.L0.f) arg1).c();
                    i8 = ((api.L0.f) arg1).g();
                    o2 = o0;
                    ((api.N0.k$c) o2).$init(o3, o4, o5, o6, i7, i8);
                    return o0;
                case 7:
                    return o2;
            }
        }
    }

    /** n(LL0/f;Ljava/lang/String;)LN0/k; */
    public static Object n(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o6 = null, o7 = null;
        int i2 = 0, i4 = 0, i5 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.L0.f) arg1).j();
                    o1 = api.L0.e.Expired;
                    i2 = 0;
                    o2 = null;
                    if (o0 == o1) { block = 3; continue; }
                case 1:
                    o0 = ((api.L0.f) arg1).j();
                    o1 = api.L0.e.Error;
                    if (o0 == o1) { block = 3; continue; }
                case 2:
                    return o2;
                case 3:
                    o0 = ((api.L0.f) arg1).d();
                    if (o0 != null) { block = 6; continue; }
                case 4:
                    if (arg2 != null) { block = 7; continue; }
                case 5:
                    arg2 = api.N0.k$k.$allocate();
                    arg1 = ((api.L0.f) arg1).b();
                    ((api.N0.k$k) arg2).$init(o2, arg1);
                    arg1 = api.N0.h.i;
                    o0 = "We didn\'t receive the license key and can\'t inflate the \'Expired license\' plus state. Let\'s provide a \'Free\' plus state";
                    ((api.C3.n) arg1).warn(o0);
                    return arg2;
                case 6:
                    arg2 = o0;
                case 7:
                    o0 = ((api.L0.f) arg1).a();
                    if (o0 != null) { block = 9; continue; }
                case 8:
                    arg2 = api.N0.k$k.$allocate();
                    arg1 = ((api.L0.f) arg1).b();
                    ((api.N0.k$k) arg2).$init(o2, arg1);
                    arg1 = api.N0.h.i;
                    o0 = "We didn\'t receive the expiration date and can\'t inflate the \'Expired license\' plus state. Let\'s provide a \'Free\' plus state";
                    ((api.C3.n) arg1).warn(o0);
                    return arg2;
                case 9:
                    o0 = api.N0.k$i.$allocate();
                    o1 = ((api.L0.f) arg1).h();
                    o3 = ((api.N0.h) self).r(o1);
                    i4 = ((api.L0.f) arg1).c();
                    i5 = ((api.L0.f) arg1).g();
                    o6 = ((api.N0.h) self).j(arg1);
                    o7 = ((api.L0.f) arg1).e();
                    o1 = o0;
                    o2 = arg2;
                    ((api.N0.k$i) o1).$init(o2, o3, i4, i5, o6, o7);
                    return o0;
            }
        }
    }

    /** o(LL0/f;)LN0/k; */
    public static Object o(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null;
        int i0 = 0, i6 = 0, i7 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.L0.f) arg1).j();
                    o1 = api.L0.e.Expired;
                    if (o0 != o1) { block = 4; continue; }
                case 1:
                    i0 = ((api.L0.f) arg1).l();
                    if (i0 != 0) { block = 3; continue; }
                case 2:
                    block = 4; continue;
                case 3:
                    o0 = api.N0.k$j.$allocate();
                    o2 = ((api.L0.f) arg1).d();
                    o3 = ((api.L0.f) arg1).a();
                    o4 = ((api.L0.f) arg1).e();
                    o5 = ((api.L0.f) arg1).b();
                    i6 = ((api.L0.f) arg1).c();
                    i7 = ((api.L0.f) arg1).g();
                    o1 = o0;
                    ((api.N0.k$j) o1).$init(o2, o3, o4, o5, i6, i7);
                    return o0;
                case 4:
                    iA1 = 0;
                    arg1 = null;
                    return arg1;
            }
        }
    }

    /** p(LL0/f;)LN0/k; */
    public static Object p(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o8 = null, o9 = null, o10 = null, o11 = null;
        int i1 = 0, i6 = 0, i7 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.L0.f) arg1).k();
                    i1 = 0;
                    o1 = null;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    o0 = ((api.L0.g) o0).c();
                    block = 3; continue;
                case 2:
                    o0 = o1;
                case 3:
                    o2 = api.L0.g$c.PastDue;
                    if (o0 == o2) { block = 5; continue; }
                case 4:
                    return o1;
                case 5:
                    o0 = ((api.L0.f) arg1).k();
                    o0 = ((api.L0.g) o0).a();
                    if (o0 != null) { block = 7; continue; }
                case 6:
                    o0 = api.N0.k$k.$allocate();
                    arg1 = ((api.L0.f) arg1).b();
                    ((api.N0.k$k) o0).$init(o1, arg1);
                    arg1 = api.N0.h.i;
                    o1 = "We didn\'t receive the subscription duration and can\'t inflate the \'Past Due Subscription\' plus state. Let\'s provide a \'Free\' plus state";
                    ((api.C3.n) arg1).warn(o1);
                    return o0;
                case 7:
                    o2 = ((api.L0.f) arg1).k();
                    o8 = ((api.L0.g) o2).b();
                    if (o8 != null) { block = 9; continue; }
                case 8:
                    o0 = api.N0.k$k.$allocate();
                    arg1 = ((api.L0.f) arg1).b();
                    ((api.N0.k$k) o0).$init(o1, arg1);
                    arg1 = api.N0.h.i;
                    o1 = "We didn\'t receive the subscription\'s expiration date and can\'t inflate the \'Past Due Subscription\' plus state. Let\'s provide a \'Free\' plus state";
                    ((api.C3.n) arg1).warn(o1);
                    return o0;
                case 9:
                    o4 = ((api.L0.f) arg1).d();
                    if (o4 != null) { block = 11; continue; }
                case 10:
                    o0 = api.N0.k$k.$allocate();
                    arg1 = ((api.L0.f) arg1).b();
                    ((api.N0.k$k) o0).$init(o1, arg1);
                    arg1 = api.N0.h.i;
                    o1 = "We didn\'t receive the license key and can\'t inflate the \'Past Due Subscription\' plus state. Let\'s provide a \'Free\' plus state";
                    ((api.C3.n) arg1).warn(o1);
                    return o0;
                case 11:
                    o1 = api.N0.k$p.$allocate();
                    o2 = ((api.L0.f) arg1).h();
                    o5 = ((api.N0.h) self).t(o2);
                    i6 = ((api.L0.f) arg1).c();
                    i7 = ((api.L0.f) arg1).g();
                    o9 = ((api.N0.h) self).s(o0);
                    o10 = ((api.N0.h) self).j(arg1);
                    o11 = ((api.L0.f) arg1).e();
                    o3 = o1;
                    ((api.N0.k$p) o3).$init(o4, o5, i6, i7, o8, o9, o10, o11);
                    return o1;
            }
        }
    }

    /** q(Ljava/lang/String;)LL0/f; */
    public static Object q(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o5 = null, o6 = null, o7 = null, o8 = null;
        int i4 = 0, i6 = 0, i7 = 0;
        o0 = ((api.N0.h) self).f;
        o1 = ((api.N0.h) self).a;
        o1 = ((api.D1.h) o1).w();
        o8 = api.N0.h$d.$allocate();
        i4 = 2000;
        i6 = 0;
        o6 = null;
        i7 = 0;
        o7 = null;
        o2 = o8;
        o3 = self;
        o5 = arg1;
        ((api.N0.h$d) o2).$init(o3, i4, o5, o6, o7);
        arg1 = ((api.Q3.a) o0).b(o1, o8);
        o0 = api.N0.h.i;
        api.x3.l.a(arg1, o0);
        o0 = api.L0.f.u;
        o1 = ((api.N0.h) self).g;
        arg1 = api.Q3.m.a(arg1, o0, o1);
        arg1 = bridge.Runtime.cast(arg1, api.L0.f.class);
        return arg1;
    }

    /** r(LL0/d;)LN0/k$m; */
    public static Object r(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 != null) { block = 2; continue; }
                case 1:
                    iA1 = -1;
                    block = 3; continue;
                case 2:
                    o0 = api.N0.h$b.c;
                    iA1 = ((api.java.lang.Enum) arg1).ordinal();
                    iA1 = ((int[]) o0)[iA1];
                case 3:
                    i0 = 1;
                    if (iA1 == i0) { block = 13; continue; }
                case 4:
                    i0 = 2;
                    if (iA1 == i0) { block = 12; continue; }
                case 5:
                    i0 = 3;
                    if (iA1 == i0) { block = 11; continue; }
                case 6:
                    i0 = 4;
                    if (iA1 == i0) { block = 10; continue; }
                case 7:
                    i0 = 5;
                    if (iA1 == i0) { block = 9; continue; }
                case 8:
                    arg1 = api.N0.k$m.Custom;
                    block = 14; continue;
                case 9:
                    arg1 = api.N0.k$m.Bonus;
                    block = 14; continue;
                case 10:
                    arg1 = api.N0.k$m.Beta;
                    block = 14; continue;
                case 11:
                    arg1 = api.N0.k$m.Standard;
                    block = 14; continue;
                case 12:
                    arg1 = api.N0.k$m.Family;
                    block = 14; continue;
                case 13:
                    arg1 = api.N0.k$m.Personal;
                case 14:
                    return arg1;
            }
        }
    }

    /** s(LL0/g$b;)LN0/k$q; */
    public static Object s(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.N0.h$b.d;
                    iA1 = ((api.java.lang.Enum) arg1).ordinal();
                    iA1 = ((int[]) o0)[iA1];
                    i0 = 1;
                    if (iA1 == i0) { block = 4; continue; }
                case 1:
                    i0 = 2;
                    if (iA1 != i0) { block = 3; continue; }
                case 2:
                    arg1 = api.N0.k$q.Yearly;
                    block = 5; continue;
                case 3:
                    arg1 = api.e7.l.$allocate();
                    ((api.e7.l) arg1).$init();
                    throw (Throwable) arg1;
                case 4:
                    arg1 = api.N0.k$q.Monthly;
                case 5:
                    return arg1;
            }
        }
    }

    /** t(LL0/d;)LN0/k$r; */
    public static Object t(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 != null) { block = 2; continue; }
                case 1:
                    iA1 = -1;
                    block = 3; continue;
                case 2:
                    o0 = api.N0.h$b.c;
                    iA1 = ((api.java.lang.Enum) arg1).ordinal();
                    iA1 = ((int[]) o0)[iA1];
                case 3:
                    i0 = 1;
                    if (iA1 == i0) { block = 13; continue; }
                case 4:
                    i0 = 2;
                    if (iA1 == i0) { block = 12; continue; }
                case 5:
                    i0 = 3;
                    if (iA1 == i0) { block = 11; continue; }
                case 6:
                    i0 = 4;
                    if (iA1 == i0) { block = 10; continue; }
                case 7:
                    i0 = 5;
                    if (iA1 == i0) { block = 9; continue; }
                case 8:
                    arg1 = api.N0.k$r.Custom;
                    block = 14; continue;
                case 9:
                    arg1 = api.N0.k$r.Bonus;
                    block = 14; continue;
                case 10:
                    arg1 = api.N0.k$r.Beta;
                    block = 14; continue;
                case 11:
                    arg1 = api.N0.k$r.Standard;
                    block = 14; continue;
                case 12:
                    arg1 = api.N0.k$r.Family;
                    block = 14; continue;
                case 13:
                    arg1 = api.N0.k$r.Personal;
                case 14:
                    return arg1;
            }
        }
    }
}
