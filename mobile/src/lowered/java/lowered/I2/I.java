package lowered.I2;

/** I2.I */
public final class I {
    /** LI2/I$b; */
    public static Object l;
    /** LJ/i; */
    public Object b;
    /** Lw/a; */
    public Object c;
    /** Lg5/l; */
    public Object d;
    /** Lm3/L; */
    public Object e;
    /** Ljava/util/List; */
    public Object f;
    /** Ljava/util/List; */
    public Object g;
    /** Ljava/util/List; */
    public Object h;
    /** Ljava/util/List; */
    public Object i;
    /** Ljava/util/List; */
    public Object j;
    public boolean k;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = api.I2.I$b.$allocate();
        i1 = 0;
        o1 = null;
        ((api.I2.I$b) o0).$init(o1);
        api.I2.I.l = o0;
        return;
    }

    /** <init>(LJ/i;Lw/a;LJ3/t;Lm3/N;)V */
    public static void initialize(Object self, Object arg1, Object arg2, Object arg3, Object arg4) throws Throwable {
        Object o0 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null;
        int i1 = 0, i3 = 0, i4 = 0, iA1 = 0, iA2 = 0, iA3 = 0;
        o0 = "httpsFilteringManager";
        api.kotlin.jvm.internal.p.g(arg1, o0);
        o0 = "deviceManager";
        api.kotlin.jvm.internal.p.g(arg2, o0);
        o0 = "eventsManager";
        api.kotlin.jvm.internal.p.g(arg3, o0);
        o0 = "threading";
        api.kotlin.jvm.internal.p.g(arg4, o0);
        ((api.M5.a) self).$init(arg3);
        ((api.I2.I) self).b = arg1;
        ((api.I2.I) self).c = arg2;
        arg1 = api.g5.l.$allocate();
        ((api.g5.l) arg1).$init();
        ((api.I2.I) self).d = arg1;
        arg1 = "https-install-ca-view-model";
        arg1 = ((api.m3.N) arg4).b(arg1);
        ((api.I2.I) self).e = arg1;
        arg1 = api.I2.I$d$f.$allocate();
        iA2 = 0;
        arg2 = null;
        iA3 = 1;
        ((api.I2.I$d$f) arg1).$init(arg2, iA3, arg2);
        arg4 = api.I2.I$d$a.a;
        o0 = api.I2.I$d$b.a;
        i1 = 4;
        o2 = new api.I2.I$d[i1];
        o3 = api.I2.I$d$d.a;
        i4 = 0;
        o4 = null;
        ((Object[]) o2)[i4] = o3;
        ((Object[]) o2)[iA3] = arg1;
        iA1 = 2;
        ((Object[]) o2)[iA1] = arg4;
        i3 = 3;
        ((Object[]) o2)[i3] = o0;
        o2 = api.f7.q.p(o2);
        ((api.I2.I) self).f = o2;
        o2 = api.I2.I$d$c.$allocate();
        o5 = "ca_certificate";
        ((api.I2.I$d$c) o2).$init(o5);
        o6 = api.I2.I$d$e.a;
        o7 = api.I2.I$d$f.$allocate();
        ((api.I2.I$d$f) o7).$init(arg2, iA3, arg2);
        iA2 = 5;
        o8 = new api.I2.I$d[iA2];
        ((Object[]) o8)[i4] = o2;
        ((Object[]) o8)[iA3] = o6;
        ((Object[]) o8)[iA1] = o7;
        ((Object[]) o8)[i3] = arg4;
        ((Object[]) o8)[i1] = o0;
        o2 = api.f7.q.p(o8);
        ((api.I2.I) self).g = o2;
        o2 = api.I2.I$d$c.$allocate();
        o7 = "credentials_install";
        ((api.I2.I$d$c) o2).$init(o7);
        o8 = api.I2.I$d$g.$allocate();
        ((api.I2.I$d$g) o8).$init(o7, o5);
        o7 = new api.I2.I$d[iA2];
        ((Object[]) o7)[i4] = o2;
        ((Object[]) o7)[iA3] = o6;
        ((Object[]) o7)[iA1] = o8;
        ((Object[]) o7)[i3] = arg4;
        ((Object[]) o7)[i1] = o0;
        o2 = api.f7.q.p(o7);
        ((api.I2.I) self).h = o2;
        o2 = api.I2.I$d$c.$allocate();
        o7 = "credentials_install_nosdcard";
        ((api.I2.I$d$c) o2).$init(o7);
        o7 = api.I2.I$d$f.$allocate();
        ((api.I2.I$d$f) o7).$init(o5);
        o8 = new api.I2.I$d[iA2];
        ((Object[]) o8)[i4] = o2;
        ((Object[]) o8)[iA3] = o6;
        ((Object[]) o8)[iA1] = o7;
        ((Object[]) o8)[i3] = arg4;
        ((Object[]) o8)[i1] = o0;
        o2 = api.f7.q.p(o8);
        ((api.I2.I) self).i = o2;
        o2 = api.I2.I$d$c.$allocate();
        o7 = "oplus_credentials_install";
        ((api.I2.I$d$c) o2).$init(o7);
        o7 = api.I2.I$d$f.$allocate();
        ((api.I2.I$d$f) o7).$init(o5);
        arg2 = new api.I2.I$d[iA2];
        ((Object[]) arg2)[i4] = o2;
        ((Object[]) arg2)[iA3] = o6;
        ((Object[]) arg2)[iA1] = o7;
        ((Object[]) arg2)[i3] = arg4;
        ((Object[]) arg2)[i1] = o0;
        arg1 = api.f7.q.p(arg2);
        ((api.I2.I) self).j = arg1;
        return;
    }

    /** c(LI2/I;)Z */
    public static int c(Object arg1) throws Throwable {
        int iA0 = 0;
        iA0 = ((api.I2.I) arg1).k;
        return iA0;
    }

    /** d(LI2/I;)Lw/a; */
    public static Object d(Object arg1) throws Throwable {
        arg1 = ((api.I2.I) arg1).c;
        return arg1;
    }

    /** e(LI2/I;)LJ/i; */
    public static Object e(Object arg1) throws Throwable {
        arg1 = ((api.I2.I) arg1).b;
        return arg1;
    }

    /** f(LI2/I;)Ljava/util/List; */
    public static Object f(Object arg1) throws Throwable {
        arg1 = ((api.I2.I) arg1).j;
        return arg1;
    }

    /** g(LI2/I;)Ljava/util/List; */
    public static Object g(Object arg1) throws Throwable {
        arg1 = ((api.I2.I) arg1).g;
        return arg1;
    }

    /** h(LI2/I;)Ljava/util/List; */
    public static Object h(Object arg1) throws Throwable {
        arg1 = ((api.I2.I) arg1).h;
        return arg1;
    }

    /** i(LI2/I;)Ljava/util/List; */
    public static Object i(Object arg1) throws Throwable {
        arg1 = ((api.I2.I) arg1).i;
        return arg1;
    }

    /** j(LI2/I;)Ljava/util/List; */
    public static Object j(Object arg1) throws Throwable {
        arg1 = ((api.I2.I) arg1).f;
        return arg1;
    }

    /** k(LI2/I;Le7/n;)LI2/I$a; */
    public static Object k(Object arg1, Object arg2) throws Throwable {
        arg1 = ((api.I2.I) arg1).o(arg2);
        return arg1;
    }

    /** l()Lg5/l; */
    public static Object l(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.I2.I) self).d;
        return o0;
    }

    /** m()V */
    public static void m(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.I2.I) self).e;
        o1 = api.I2.I$f.$allocate();
        ((api.I2.I$f) o1).$init(self);
        ((api.m3.P) o0).d(o1);
        return;
    }

    /** n(Z)V */
    public static void n(Object self, int arg1) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.I2.I) self).e;
        o1 = api.I2.I$g.$allocate();
        ((api.I2.I$g) o1).$init(self, arg1);
        ((api.m3.P) o0).d(o1);
        return;
    }

    /** o(Le7/n;)LI2/I$a; */
    public static Object o(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.w.a$b.Google;
                    o1 = api.w.a$a.Android_11;
                    o2 = api.e7.t.a(o0, o1);
                    i2 = api.kotlin.jvm.internal.p.b(arg1, o2);
                    if (i2 == 0) { block = 2; continue; }
                case 1:
                    arg1 = api.I2.I$a.GooglePixel11;
                    block = 63; continue;
                case 2:
                    o2 = api.w.a$a.Android_12;
                    o3 = api.e7.t.a(o0, o2);
                    i3 = api.kotlin.jvm.internal.p.b(arg1, o3);
                    if (i3 == 0) { block = 4; continue; }
                case 3:
                    arg1 = api.I2.I$a.GooglePixel12;
                    block = 63; continue;
                case 4:
                    o3 = api.w.a$a.Android_13;
                    o4 = api.e7.t.a(o0, o3);
                    i4 = api.kotlin.jvm.internal.p.b(arg1, o4);
                    if (i4 == 0) { block = 6; continue; }
                case 5:
                    arg1 = api.I2.I$a.GooglePixel13;
                    block = 63; continue;
                case 6:
                    o4 = api.w.a$a.Android_14;
                    o5 = api.e7.t.a(o0, o4);
                    i5 = api.kotlin.jvm.internal.p.b(arg1, o5);
                    if (i5 == 0) { block = 8; continue; }
                case 7:
                    arg1 = api.I2.I$a.GooglePixel14;
                    block = 63; continue;
                case 8:
                    o5 = api.w.a$a.Android_15;
                    o0 = api.e7.t.a(o0, o5);
                    i0 = api.kotlin.jvm.internal.p.b(arg1, o0);
                    if (i0 == 0) { block = 10; continue; }
                case 9:
                    arg1 = api.I2.I$a.GooglePixel15;
                    block = 63; continue;
                case 10:
                    o0 = api.w.a$b.Huawei;
                    o0 = api.e7.t.a(o0, o2);
                    i0 = api.kotlin.jvm.internal.p.b(arg1, o0);
                    if (i0 == 0) { block = 12; continue; }
                case 11:
                    arg1 = api.I2.I$a.Huawei12;
                    block = 63; continue;
                case 12:
                    o0 = api.w.a$b.Motorola;
                    o6 = api.e7.t.a(o0, o1);
                    i6 = api.kotlin.jvm.internal.p.b(arg1, o6);
                    if (i6 == 0) { block = 14; continue; }
                case 13:
                    arg1 = api.I2.I$a.Motorola11;
                    block = 63; continue;
                case 14:
                    o6 = api.e7.t.a(o0, o3);
                    i6 = api.kotlin.jvm.internal.p.b(arg1, o6);
                    if (i6 == 0) { block = 16; continue; }
                case 15:
                    arg1 = api.I2.I$a.Motorola13;
                    block = 63; continue;
                case 16:
                    o0 = api.e7.t.a(o0, o4);
                    i0 = api.kotlin.jvm.internal.p.b(arg1, o0);
                    if (i0 == 0) { block = 18; continue; }
                case 17:
                    arg1 = api.I2.I$a.Motorola14;
                    block = 63; continue;
                case 18:
                    o0 = api.w.a$b.OnePlus;
                    o6 = api.e7.t.a(o0, o1);
                    i6 = api.kotlin.jvm.internal.p.b(arg1, o6);
                    if (i6 == 0) { block = 20; continue; }
                case 19:
                    arg1 = api.I2.I$a.OnePlus11;
                    block = 63; continue;
                case 20:
                    o0 = api.e7.t.a(o0, o3);
                    i0 = api.kotlin.jvm.internal.p.b(arg1, o0);
                    if (i0 == 0) { block = 22; continue; }
                case 21:
                    arg1 = api.I2.I$a.OnePlus13;
                    block = 63; continue;
                case 22:
                    o0 = api.w.a$b.Oppo;
                    o6 = api.e7.t.a(o0, o2);
                    i6 = api.kotlin.jvm.internal.p.b(arg1, o6);
                    if (i6 == 0) { block = 24; continue; }
                case 23:
                    arg1 = api.I2.I$a.Oppo12;
                    block = 63; continue;
                case 24:
                    o6 = api.e7.t.a(o0, o3);
                    i6 = api.kotlin.jvm.internal.p.b(arg1, o6);
                    if (i6 == 0) { block = 26; continue; }
                case 25:
                    arg1 = api.I2.I$a.Oppo13;
                    block = 63; continue;
                case 26:
                    o6 = api.e7.t.a(o0, o4);
                    i6 = api.kotlin.jvm.internal.p.b(arg1, o6);
                    if (i6 == 0) { block = 28; continue; }
                case 27:
                    arg1 = api.I2.I$a.Oppo14;
                    block = 63; continue;
                case 28:
                    o0 = api.e7.t.a(o0, o5);
                    i0 = api.kotlin.jvm.internal.p.b(arg1, o0);
                    if (i0 == 0) { block = 30; continue; }
                case 29:
                    arg1 = api.I2.I$a.Oppo15;
                    block = 63; continue;
                case 30:
                    o0 = api.w.a$b.Realme;
                    o6 = api.e7.t.a(o0, o3);
                    i6 = api.kotlin.jvm.internal.p.b(arg1, o6);
                    if (i6 == 0) { block = 32; continue; }
                case 31:
                    arg1 = api.I2.I$a.Realme13;
                    block = 63; continue;
                case 32:
                    o0 = api.e7.t.a(o0, o4);
                    i0 = api.kotlin.jvm.internal.p.b(arg1, o0);
                    if (i0 == 0) { block = 34; continue; }
                case 33:
                    arg1 = api.I2.I$a.Realme14;
                    block = 63; continue;
                case 34:
                    o0 = api.w.a$b.Samsung;
                    o6 = api.e7.t.a(o0, o1);
                    i6 = api.kotlin.jvm.internal.p.b(arg1, o6);
                    if (i6 == 0) { block = 36; continue; }
                case 35:
                    arg1 = api.I2.I$a.Samsung11;
                    block = 63; continue;
                case 36:
                    o6 = api.e7.t.a(o0, o2);
                    i6 = api.kotlin.jvm.internal.p.b(arg1, o6);
                    if (i6 == 0) { block = 38; continue; }
                case 37:
                    arg1 = api.I2.I$a.Samsung12;
                    block = 63; continue;
                case 38:
                    o6 = api.e7.t.a(o0, o3);
                    i6 = api.kotlin.jvm.internal.p.b(arg1, o6);
                    if (i6 == 0) { block = 40; continue; }
                case 39:
                    arg1 = api.I2.I$a.Samsung13;
                    block = 63; continue;
                case 40:
                    o6 = api.e7.t.a(o0, o4);
                    i6 = api.kotlin.jvm.internal.p.b(arg1, o6);
                    if (i6 == 0) { block = 42; continue; }
                case 41:
                    arg1 = api.I2.I$a.Samsung14;
                    block = 63; continue;
                case 42:
                    o0 = api.e7.t.a(o0, o5);
                    i0 = api.kotlin.jvm.internal.p.b(arg1, o0);
                    if (i0 == 0) { block = 44; continue; }
                case 43:
                    arg1 = api.I2.I$a.Samsung15;
                    block = 63; continue;
                case 44:
                    o0 = api.w.a$b.Sony;
                    o6 = api.e7.t.a(o0, o4);
                    i6 = api.kotlin.jvm.internal.p.b(arg1, o6);
                    if (i6 == 0) { block = 46; continue; }
                case 45:
                    arg1 = api.I2.I$a.Sony14;
                    block = 63; continue;
                case 46:
                    o0 = api.e7.t.a(o0, o5);
                    i0 = api.kotlin.jvm.internal.p.b(arg1, o0);
                    if (i0 == 0) { block = 48; continue; }
                case 47:
                    arg1 = api.I2.I$a.Sony15;
                    block = 63; continue;
                case 48:
                    o0 = api.w.a$b.Vivo;
                    o1 = api.e7.t.a(o0, o1);
                    i1 = api.kotlin.jvm.internal.p.b(arg1, o1);
                    if (i1 == 0) { block = 50; continue; }
                case 49:
                    arg1 = api.I2.I$a.Vivo11;
                    block = 63; continue;
                case 50:
                    o0 = api.e7.t.a(o0, o4);
                    i0 = api.kotlin.jvm.internal.p.b(arg1, o0);
                    if (i0 == 0) { block = 52; continue; }
                case 51:
                    arg1 = api.I2.I$a.Vivo14;
                    block = 63; continue;
                case 52:
                    o0 = api.w.a$b.Xiaomi;
                    o0 = api.e7.t.a(o0, o3);
                    i0 = api.kotlin.jvm.internal.p.b(arg1, o0);
                    if (i0 == 0) { block = 54; continue; }
                case 53:
                    arg1 = api.I2.I$a.Xiaomi13;
                    block = 63; continue;
                case 54:
                    o0 = api.w.a$b.Honor;
                    o1 = api.e7.t.a(o0, o2);
                    i1 = api.kotlin.jvm.internal.p.b(arg1, o1);
                    if (i1 == 0) { block = 56; continue; }
                case 55:
                    arg1 = api.I2.I$a.Honor12;
                    block = 63; continue;
                case 56:
                    o1 = api.e7.t.a(o0, o3);
                    i1 = api.kotlin.jvm.internal.p.b(arg1, o1);
                    if (i1 == 0) { block = 58; continue; }
                case 57:
                    arg1 = api.I2.I$a.Honor13;
                    block = 63; continue;
                case 58:
                    o1 = api.e7.t.a(o0, o4);
                    i1 = api.kotlin.jvm.internal.p.b(arg1, o1);
                    if (i1 == 0) { block = 60; continue; }
                case 59:
                    arg1 = api.I2.I$a.Honor14;
                    block = 63; continue;
                case 60:
                    o0 = api.e7.t.a(o0, o5);
                    iA1 = api.kotlin.jvm.internal.p.b(arg1, o0);
                    if (iA1 == 0) { block = 62; continue; }
                case 61:
                    arg1 = api.I2.I$a.Honor15;
                    block = 63; continue;
                case 62:
                    iA1 = 0;
                    arg1 = null;
                case 63:
                    return arg1;
            }
        }
    }

    /** p()V */
    public static void p(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o8 = null, o10 = null;
        int i0 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0, i8 = 0, i9 = 0, i10 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.I2.I) self).k;
                    i0 = i0 ^ 1;
                    ((api.I2.I) self).k = i0;
                    o0 = ((api.I2.I) self).d;
                    o0 = ((api.androidx.lifecycle.LiveData) o0).getValue();
                    o1 = o0;
                    o1 = bridge.Runtime.cast(o1, api.I2.I$c.class);
                    if (o1 == null) { block = 2; continue; }
                case 1:
                    o0 = ((api.I2.I) self).d;
                    i7 = ((api.I2.I) self).k;
                    i9 = 95;
                    i10 = 0;
                    o10 = null;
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
                    i8 = 0;
                    o8 = null;
                    o1 = api.I2.I$c.b(o1, i2, i3, o4, o5, o6, i7, o8, i9, o10);
                    ((api.androidx.lifecycle.MutableLiveData) o0).postValue(o1);
                case 2:
                    return;
            }
        }
    }
}
