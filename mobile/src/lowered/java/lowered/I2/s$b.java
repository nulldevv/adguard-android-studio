package lowered.I2;

/** I2.s$b */
public final class s$b {
    /** Lcom/adguard/android/storage/LogLevel; */
    public Object a;
    public String b;
    public boolean c;
    public boolean d;
    public boolean e;
    public boolean f;
    public boolean g;
    public boolean h;
    public boolean i;
    public boolean j;
    public boolean k;
    public boolean l;
    public boolean m;
    public boolean n;
    public boolean o;
    /** Ljava/util/List; */
    public Object p;
    public boolean q;
    public String r;
    public String s;

    /** <init>(Lcom/adguard/android/storage/LogLevel;Ljava/lang/String;ZZZZZZZZZZZZZLjava/util/List;ZLjava/lang/String;Ljava/lang/String;)V */
    public static void initialize(Object self, Object arg1, Object arg2, int arg3, int arg4, int arg5, int arg6, int arg7, int arg8, int arg9, int arg10, int arg11, int arg12, int arg13, int arg14, int arg15, Object arg16, int arg17, Object arg18, Object arg19) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null;
        int i1 = 0;
        o0 = self;
        o1 = arg1;
        o2 = arg2;
        o3 = arg16;
        o4 = arg18;
        o5 = arg19;
        o6 = "logLevel";
        api.kotlin.jvm.internal.p.g(arg1, o6);
        o6 = "developerName";
        api.kotlin.jvm.internal.p.g(arg2, o6);
        o6 = "annoyances";
        api.kotlin.jvm.internal.p.g(o3, o6);
        o6 = "filterPolicyUrl";
        api.kotlin.jvm.internal.p.g(o4, o6);
        o6 = "privacyUrl";
        api.kotlin.jvm.internal.p.g(o5, o6);
        ((api.java.lang.Object) self).$init();
        ((api.I2.s$b) o0).a = o1;
        ((api.I2.s$b) o0).b = o2;
        i1 = arg3;
        ((api.I2.s$b) o0).c = i1;
        i1 = arg4;
        ((api.I2.s$b) o0).d = i1;
        i1 = arg5;
        ((api.I2.s$b) o0).e = i1;
        i1 = arg6;
        ((api.I2.s$b) o0).f = i1;
        i1 = arg7;
        ((api.I2.s$b) o0).g = i1;
        i1 = arg8;
        ((api.I2.s$b) o0).h = i1;
        i1 = arg9;
        ((api.I2.s$b) o0).i = i1;
        i1 = arg10;
        ((api.I2.s$b) o0).j = i1;
        i1 = arg11;
        ((api.I2.s$b) o0).k = i1;
        i1 = arg12;
        ((api.I2.s$b) o0).l = i1;
        i1 = arg13;
        ((api.I2.s$b) o0).m = i1;
        i1 = arg14;
        ((api.I2.s$b) o0).n = i1;
        i1 = arg15;
        ((api.I2.s$b) o0).o = i1;
        ((api.I2.s$b) o0).p = o3;
        i1 = arg17;
        ((api.I2.s$b) o0).q = i1;
        ((api.I2.s$b) o0).r = o4;
        ((api.I2.s$b) o0).s = o5;
        return;
    }

    /** a()Z */
    public static int a(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.I2.s$b) self).g;
        return i0;
    }

    /** b()Ljava/util/List; */
    public static Object b(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.I2.s$b) self).p;
        return o0;
    }

    /** c()Z */
    public static int c(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.I2.s$b) self).o;
        return i0;
    }

    /** d()Z */
    public static int d(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.I2.s$b) self).h;
        return i0;
    }

    /** e()Z */
    public static int e(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.I2.s$b) self).q;
        return i0;
    }

    /** equals(Ljava/lang/Object;)Z */
    public static int $equals(Object self, Object arg1) throws Throwable {
        Object o1 = null, o2 = null, o3 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 1;
                    if (self != arg1) { block = 2; continue; }
                case 1:
                    return i0;
                case 2:
                    i1 = (arg1 instanceof api.I2.s$b ? 1 : 0);
                    i2 = 0;
                    o2 = null;
                    if (i1 != 0) { block = 4; continue; }
                case 3:
                    return i2;
                case 4:
                    arg1 = bridge.Runtime.cast(arg1, api.I2.s$b.class);
                    o1 = ((api.I2.s$b) self).a;
                    o3 = ((api.I2.s$b) arg1).a;
                    if (o1 == o3) { block = 6; continue; }
                case 5:
                    return i2;
                case 6:
                    o1 = ((api.I2.s$b) self).b;
                    o3 = ((api.I2.s$b) arg1).b;
                    i1 = api.kotlin.jvm.internal.p.b(o1, o3);
                    if (i1 != 0) { block = 8; continue; }
                case 7:
                    return i2;
                case 8:
                    i1 = ((api.I2.s$b) self).c;
                    i3 = ((api.I2.s$b) arg1).c;
                    if (i1 == i3) { block = 10; continue; }
                case 9:
                    return i2;
                case 10:
                    i1 = ((api.I2.s$b) self).d;
                    i3 = ((api.I2.s$b) arg1).d;
                    if (i1 == i3) { block = 12; continue; }
                case 11:
                    return i2;
                case 12:
                    i1 = ((api.I2.s$b) self).e;
                    i3 = ((api.I2.s$b) arg1).e;
                    if (i1 == i3) { block = 14; continue; }
                case 13:
                    return i2;
                case 14:
                    i1 = ((api.I2.s$b) self).f;
                    i3 = ((api.I2.s$b) arg1).f;
                    if (i1 == i3) { block = 16; continue; }
                case 15:
                    return i2;
                case 16:
                    i1 = ((api.I2.s$b) self).g;
                    i3 = ((api.I2.s$b) arg1).g;
                    if (i1 == i3) { block = 18; continue; }
                case 17:
                    return i2;
                case 18:
                    i1 = ((api.I2.s$b) self).h;
                    i3 = ((api.I2.s$b) arg1).h;
                    if (i1 == i3) { block = 20; continue; }
                case 19:
                    return i2;
                case 20:
                    i1 = ((api.I2.s$b) self).i;
                    i3 = ((api.I2.s$b) arg1).i;
                    if (i1 == i3) { block = 22; continue; }
                case 21:
                    return i2;
                case 22:
                    i1 = ((api.I2.s$b) self).j;
                    i3 = ((api.I2.s$b) arg1).j;
                    if (i1 == i3) { block = 24; continue; }
                case 23:
                    return i2;
                case 24:
                    i1 = ((api.I2.s$b) self).k;
                    i3 = ((api.I2.s$b) arg1).k;
                    if (i1 == i3) { block = 26; continue; }
                case 25:
                    return i2;
                case 26:
                    i1 = ((api.I2.s$b) self).l;
                    i3 = ((api.I2.s$b) arg1).l;
                    if (i1 == i3) { block = 28; continue; }
                case 27:
                    return i2;
                case 28:
                    i1 = ((api.I2.s$b) self).m;
                    i3 = ((api.I2.s$b) arg1).m;
                    if (i1 == i3) { block = 30; continue; }
                case 29:
                    return i2;
                case 30:
                    i1 = ((api.I2.s$b) self).n;
                    i3 = ((api.I2.s$b) arg1).n;
                    if (i1 == i3) { block = 32; continue; }
                case 31:
                    return i2;
                case 32:
                    i1 = ((api.I2.s$b) self).o;
                    i3 = ((api.I2.s$b) arg1).o;
                    if (i1 == i3) { block = 34; continue; }
                case 33:
                    return i2;
                case 34:
                    o1 = ((api.I2.s$b) self).p;
                    o3 = ((api.I2.s$b) arg1).p;
                    i1 = api.kotlin.jvm.internal.p.b(o1, o3);
                    if (i1 != 0) { block = 36; continue; }
                case 35:
                    return i2;
                case 36:
                    i1 = ((api.I2.s$b) self).q;
                    i3 = ((api.I2.s$b) arg1).q;
                    if (i1 == i3) { block = 38; continue; }
                case 37:
                    return i2;
                case 38:
                    o1 = ((api.I2.s$b) self).r;
                    o3 = ((api.I2.s$b) arg1).r;
                    i1 = api.kotlin.jvm.internal.p.b(o1, o3);
                    if (i1 != 0) { block = 40; continue; }
                case 39:
                    return i2;
                case 40:
                    o1 = ((api.I2.s$b) self).s;
                    arg1 = ((api.I2.s$b) arg1).s;
                    iA1 = api.kotlin.jvm.internal.p.b(o1, arg1);
                    if (iA1 != 0) { block = 42; continue; }
                case 41:
                    return i2;
                case 42:
                    return i0;
            }
        }
    }

    /** f()Z */
    public static int f(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.I2.s$b) self).i;
        return i0;
    }

    /** g()Z */
    public static int g(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.I2.s$b) self).m;
        return i0;
    }

    /** h()Ljava/lang/String; */
    public static Object h(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.I2.s$b) self).r;
        return o0;
    }

    /** hashCode()I */
    public static int $hashCode(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0;
        o0 = ((api.I2.s$b) self).a;
        i0 = ((api.java.lang.Object) o0).$hashCode();
        i0 = i0 * 31;
        o1 = ((api.I2.s$b) self).b;
        i1 = ((api.java.lang.String) o1).$hashCode();
        i0 = i0 + i1;
        i0 = i0 * 31;
        i1 = ((api.I2.s$b) self).c;
        i1 = api.java.lang.Boolean.$hashCode(i1);
        i0 = i0 + i1;
        i0 = i0 * 31;
        i1 = ((api.I2.s$b) self).d;
        i1 = api.java.lang.Boolean.$hashCode(i1);
        i0 = i0 + i1;
        i0 = i0 * 31;
        i1 = ((api.I2.s$b) self).e;
        i1 = api.java.lang.Boolean.$hashCode(i1);
        i0 = i0 + i1;
        i0 = i0 * 31;
        i1 = ((api.I2.s$b) self).f;
        i1 = api.java.lang.Boolean.$hashCode(i1);
        i0 = i0 + i1;
        i0 = i0 * 31;
        i1 = ((api.I2.s$b) self).g;
        i1 = api.java.lang.Boolean.$hashCode(i1);
        i0 = i0 + i1;
        i0 = i0 * 31;
        i1 = ((api.I2.s$b) self).h;
        i1 = api.java.lang.Boolean.$hashCode(i1);
        i0 = i0 + i1;
        i0 = i0 * 31;
        i1 = ((api.I2.s$b) self).i;
        i1 = api.java.lang.Boolean.$hashCode(i1);
        i0 = i0 + i1;
        i0 = i0 * 31;
        i1 = ((api.I2.s$b) self).j;
        i1 = api.java.lang.Boolean.$hashCode(i1);
        i0 = i0 + i1;
        i0 = i0 * 31;
        i1 = ((api.I2.s$b) self).k;
        i1 = api.java.lang.Boolean.$hashCode(i1);
        i0 = i0 + i1;
        i0 = i0 * 31;
        i1 = ((api.I2.s$b) self).l;
        i1 = api.java.lang.Boolean.$hashCode(i1);
        i0 = i0 + i1;
        i0 = i0 * 31;
        i1 = ((api.I2.s$b) self).m;
        i1 = api.java.lang.Boolean.$hashCode(i1);
        i0 = i0 + i1;
        i0 = i0 * 31;
        i1 = ((api.I2.s$b) self).n;
        i1 = api.java.lang.Boolean.$hashCode(i1);
        i0 = i0 + i1;
        i0 = i0 * 31;
        i1 = ((api.I2.s$b) self).o;
        i1 = api.java.lang.Boolean.$hashCode(i1);
        i0 = i0 + i1;
        i0 = i0 * 31;
        o1 = ((api.I2.s$b) self).p;
        i1 = ((api.java.lang.Object) o1).$hashCode();
        i0 = i0 + i1;
        i0 = i0 * 31;
        i1 = ((api.I2.s$b) self).q;
        i1 = api.java.lang.Boolean.$hashCode(i1);
        i0 = i0 + i1;
        i0 = i0 * 31;
        o1 = ((api.I2.s$b) self).r;
        i1 = ((api.java.lang.String) o1).$hashCode();
        i0 = i0 + i1;
        i0 = i0 * 31;
        o1 = ((api.I2.s$b) self).s;
        i1 = ((api.java.lang.String) o1).$hashCode();
        i0 = i0 + i1;
        return i0;
    }

    /** i()Z */
    public static int i(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.I2.s$b) self).k;
        return i0;
    }

    /** j()Z */
    public static int j(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.I2.s$b) self).l;
        return i0;
    }

    /** k()Lcom/adguard/android/storage/LogLevel; */
    public static Object k(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.I2.s$b) self).a;
        return o0;
    }

    /** l()Ljava/lang/String; */
    public static Object l(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.I2.s$b) self).s;
        return o0;
    }

    /** m()Z */
    public static int m(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.I2.s$b) self).e;
        return i0;
    }

    /** n()Z */
    public static int n(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.I2.s$b) self).n;
        return i0;
    }

    /** o()Z */
    public static int o(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.I2.s$b) self).j;
        return i0;
    }

    /** p()Z */
    public static int p(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.I2.s$b) self).f;
        return i0;
    }

    /** q()Z */
    public static int q(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.I2.s$b) self).c;
        return i0;
    }

    /** toString()Ljava/lang/String; */
    public static Object $toString(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o15 = null, o17 = null, o19 = null, o20 = null;
        int i1 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0, i8 = 0, i9 = 0, i10 = 0, i11 = 0, i12 = 0, i13 = 0, i14 = 0, i15 = 0, i16 = 0, i18 = 0;
        o0 = self;
        o1 = ((api.I2.s$b) o0).a;
        o2 = ((api.I2.s$b) o0).b;
        i3 = ((api.I2.s$b) o0).c;
        i4 = ((api.I2.s$b) o0).d;
        i5 = ((api.I2.s$b) o0).e;
        i6 = ((api.I2.s$b) o0).f;
        i7 = ((api.I2.s$b) o0).g;
        i8 = ((api.I2.s$b) o0).h;
        i9 = ((api.I2.s$b) o0).i;
        i10 = ((api.I2.s$b) o0).j;
        i11 = ((api.I2.s$b) o0).k;
        i12 = ((api.I2.s$b) o0).l;
        i13 = ((api.I2.s$b) o0).m;
        i14 = ((api.I2.s$b) o0).n;
        i15 = ((api.I2.s$b) o0).o;
        i16 = i15;
        o15 = ((api.I2.s$b) o0).p;
        o17 = o15;
        i15 = ((api.I2.s$b) o0).q;
        i18 = i15;
        o15 = ((api.I2.s$b) o0).r;
        o19 = o15;
        o15 = ((api.I2.s$b) o0).s;
        o0 = api.java.lang.StringBuilder.$allocate();
        ((api.java.lang.StringBuilder) o0).$init();
        o20 = o15;
        o15 = "Configuration(logLevel=";
        ((api.java.lang.StringBuilder) o0).append(o15);
        ((api.java.lang.StringBuilder) o0).append$2(o1);
        o1 = ", developerName=";
        ((api.java.lang.StringBuilder) o0).append(o1);
        ((api.java.lang.StringBuilder) o0).append(o2);
        o1 = ", writeHar=";
        ((api.java.lang.StringBuilder) o0).append(o1);
        ((api.java.lang.StringBuilder) o0).append$2(i3);
        o1 = ", showToastAfterProtectionRestart=";
        ((api.java.lang.StringBuilder) o0).append(o1);
        ((api.java.lang.StringBuilder) o0).append$2(i4);
        o1 = ", proxyEnabled=";
        ((api.java.lang.StringBuilder) o0).append(o1);
        ((api.java.lang.StringBuilder) o0).append$2(i5);
        o1 = ", userFiltersEnabled=";
        ((api.java.lang.StringBuilder) o0).append(o1);
        ((api.java.lang.StringBuilder) o0).append$2(i6);
        o1 = ", adBlockingEnabled=";
        ((api.java.lang.StringBuilder) o0).append(o1);
        ((api.java.lang.StringBuilder) o0).append$2(i7);
        o1 = ", dnsFilteringEnabled=";
        ((api.java.lang.StringBuilder) o0).append(o1);
        ((api.java.lang.StringBuilder) o0).append$2(i8);
        o1 = ", dnsUserFiltersEnabled=";
        ((api.java.lang.StringBuilder) o0).append(o1);
        ((api.java.lang.StringBuilder) o0).append$2(i9);
        o1 = ", usagePermission=";
        ((api.java.lang.StringBuilder) o0).append(o1);
        ((api.java.lang.StringBuilder) o0).append$2(i10);
        o1 = ", firewallEnabled=";
        ((api.java.lang.StringBuilder) o0).append(o1);
        ((api.java.lang.StringBuilder) o0).append$2(i11);
        o1 = ", fullFunctionalityAvailable=";
        ((api.java.lang.StringBuilder) o0).append(o1);
        ((api.java.lang.StringBuilder) o0).append$2(i12);
        o1 = ", extensionsEnabled=";
        ((api.java.lang.StringBuilder) o0).append(o1);
        ((api.java.lang.StringBuilder) o0).append$2(i13);
        o1 = ", trackingProtectionEnabled=";
        ((api.java.lang.StringBuilder) o0).append(o1);
        ((api.java.lang.StringBuilder) o0).append$2(i14);
        o1 = ", annoyancesEnabled=";
        ((api.java.lang.StringBuilder) o0).append(o1);
        i1 = i16;
        ((api.java.lang.StringBuilder) o0).append$2(i1);
        o1 = ", annoyances=";
        ((api.java.lang.StringBuilder) o0).append(o1);
        o1 = o17;
        ((api.java.lang.StringBuilder) o0).append$2(o1);
        o1 = ", dnsProtectionEnabled=";
        ((api.java.lang.StringBuilder) o0).append(o1);
        i1 = i18;
        ((api.java.lang.StringBuilder) o0).append$2(i1);
        o1 = ", filterPolicyUrl=";
        ((api.java.lang.StringBuilder) o0).append(o1);
        o1 = o19;
        ((api.java.lang.StringBuilder) o0).append(o1);
        o1 = ", privacyUrl=";
        ((api.java.lang.StringBuilder) o0).append(o1);
        o1 = o20;
        ((api.java.lang.StringBuilder) o0).append(o1);
        o1 = ")";
        ((api.java.lang.StringBuilder) o0).append(o1);
        o0 = ((api.java.lang.StringBuilder) o0).$toString();
        return o0;
    }
}
