package lowered.L0;

/** L0.f */
public final class f {
    /** LL0/f$a; */
    public static Object u;
    /** LL0/e; */
    public Object e;
    /** LL0/c; */
    public Object i;
    public String j;
    public String k;
    /** LL0/d; */
    public Object l;
    public int m;
    public int n;
    public boolean o;
    public boolean p;
    public String q;
    /** Ljava/util/Date; */
    public Object r;
    /** LL0/g; */
    public Object s;
    /** LL0/a; */
    public Object t;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = api.L0.f$a.$allocate();
        i1 = 0;
        o1 = null;
        ((api.L0.f$a) o0).$init(o1);
        api.L0.f.u = o0;
        return;
    }

    /** <init>(LL0/e;LL0/c;Ljava/lang/String;Ljava/lang/String;LL0/d;IIZZLjava/lang/String;Ljava/util/Date;LL0/g;LL0/a;)V */
    public static void initialize(Object self, Object arg1, Object arg2, Object arg3, Object arg4, Object arg5, int arg6, int arg7, int arg8, int arg9, Object arg10, Object arg11, Object arg12, Object arg13) throws Throwable {
        ((api.java.lang.Object) self).$init();
        ((api.L0.f) self).e = arg1;
        ((api.L0.f) self).i = arg2;
        ((api.L0.f) self).j = arg3;
        ((api.L0.f) self).k = arg4;
        ((api.L0.f) self).l = arg5;
        ((api.L0.f) self).m = arg6;
        ((api.L0.f) self).n = arg7;
        ((api.L0.f) self).o = arg8;
        ((api.L0.f) self).p = arg9;
        ((api.L0.f) self).q = arg10;
        ((api.L0.f) self).r = arg11;
        ((api.L0.f) self).s = arg12;
        ((api.L0.f) self).t = arg13;
        return;
    }

    /** a()Ljava/util/Date; */
    public static Object a(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.L0.f) self).r;
        return o0;
    }

    /** b()LL0/a; */
    public static Object b(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.L0.f) self).t;
        return o0;
    }

    /** c()I */
    public static int c(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.L0.f) self).m;
        return i0;
    }

    /** d()Ljava/lang/String; */
    public static Object d(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.L0.f) self).j;
        return o0;
    }

    /** e()Ljava/lang/String; */
    public static Object e(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.L0.f) self).k;
        return o0;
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
                    i1 = (arg1 instanceof api.L0.f ? 1 : 0);
                    i2 = 0;
                    o2 = null;
                    if (i1 != 0) { block = 4; continue; }
                case 3:
                    return i2;
                case 4:
                    arg1 = bridge.Runtime.cast(arg1, api.L0.f.class);
                    o1 = ((api.L0.f) self).e;
                    o3 = ((api.L0.f) arg1).e;
                    if (o1 == o3) { block = 6; continue; }
                case 5:
                    return i2;
                case 6:
                    o1 = ((api.L0.f) self).i;
                    o3 = ((api.L0.f) arg1).i;
                    if (o1 == o3) { block = 8; continue; }
                case 7:
                    return i2;
                case 8:
                    o1 = ((api.L0.f) self).j;
                    o3 = ((api.L0.f) arg1).j;
                    i1 = api.kotlin.jvm.internal.p.b(o1, o3);
                    if (i1 != 0) { block = 10; continue; }
                case 9:
                    return i2;
                case 10:
                    o1 = ((api.L0.f) self).k;
                    o3 = ((api.L0.f) arg1).k;
                    i1 = api.kotlin.jvm.internal.p.b(o1, o3);
                    if (i1 != 0) { block = 12; continue; }
                case 11:
                    return i2;
                case 12:
                    o1 = ((api.L0.f) self).l;
                    o3 = ((api.L0.f) arg1).l;
                    if (o1 == o3) { block = 14; continue; }
                case 13:
                    return i2;
                case 14:
                    i1 = ((api.L0.f) self).m;
                    i3 = ((api.L0.f) arg1).m;
                    if (i1 == i3) { block = 16; continue; }
                case 15:
                    return i2;
                case 16:
                    i1 = ((api.L0.f) self).n;
                    i3 = ((api.L0.f) arg1).n;
                    if (i1 == i3) { block = 18; continue; }
                case 17:
                    return i2;
                case 18:
                    i1 = ((api.L0.f) self).o;
                    i3 = ((api.L0.f) arg1).o;
                    if (i1 == i3) { block = 20; continue; }
                case 19:
                    return i2;
                case 20:
                    i1 = ((api.L0.f) self).p;
                    i3 = ((api.L0.f) arg1).p;
                    if (i1 == i3) { block = 22; continue; }
                case 21:
                    return i2;
                case 22:
                    o1 = ((api.L0.f) self).q;
                    o3 = ((api.L0.f) arg1).q;
                    i1 = api.kotlin.jvm.internal.p.b(o1, o3);
                    if (i1 != 0) { block = 24; continue; }
                case 23:
                    return i2;
                case 24:
                    o1 = ((api.L0.f) self).r;
                    o3 = ((api.L0.f) arg1).r;
                    i1 = api.kotlin.jvm.internal.p.b(o1, o3);
                    if (i1 != 0) { block = 26; continue; }
                case 25:
                    return i2;
                case 26:
                    o1 = ((api.L0.f) self).s;
                    o3 = ((api.L0.f) arg1).s;
                    i1 = api.kotlin.jvm.internal.p.b(o1, o3);
                    if (i1 != 0) { block = 28; continue; }
                case 27:
                    return i2;
                case 28:
                    o1 = ((api.L0.f) self).t;
                    arg1 = ((api.L0.f) arg1).t;
                    iA1 = api.kotlin.jvm.internal.p.b(o1, arg1);
                    if (iA1 != 0) { block = 30; continue; }
                case 29:
                    return i2;
                case 30:
                    return i0;
            }
        }
    }

    /** f()LL0/c; */
    public static Object f(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.L0.f) self).i;
        return o0;
    }

    /** g()I */
    public static int g(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.L0.f) self).n;
        return i0;
    }

    /** h()LL0/d; */
    public static Object h(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.L0.f) self).l;
        return o0;
    }

    /** hashCode()I */
    public static int $hashCode(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.L0.f) self).e;
                    i1 = 0;
                    o1 = null;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    i0 = i1;
                    block = 3; continue;
                case 2:
                    i0 = ((api.java.lang.Object) o0).$hashCode();
                case 3:
                    i0 = i0 * 31;
                    o2 = ((api.L0.f) self).i;
                    if (o2 != null) { block = 5; continue; }
                case 4:
                    i2 = i1;
                    block = 6; continue;
                case 5:
                    i2 = ((api.java.lang.Object) o2).$hashCode();
                case 6:
                    i0 = i0 + i2;
                    i0 = i0 * 31;
                    o2 = ((api.L0.f) self).j;
                    if (o2 != null) { block = 8; continue; }
                case 7:
                    i2 = i1;
                    block = 9; continue;
                case 8:
                    i2 = ((api.java.lang.String) o2).$hashCode();
                case 9:
                    i0 = i0 + i2;
                    i0 = i0 * 31;
                    o2 = ((api.L0.f) self).k;
                    if (o2 != null) { block = 11; continue; }
                case 10:
                    i2 = i1;
                    block = 12; continue;
                case 11:
                    i2 = ((api.java.lang.String) o2).$hashCode();
                case 12:
                    i0 = i0 + i2;
                    i0 = i0 * 31;
                    o2 = ((api.L0.f) self).l;
                    if (o2 != null) { block = 14; continue; }
                case 13:
                    i2 = i1;
                    block = 15; continue;
                case 14:
                    i2 = ((api.java.lang.Object) o2).$hashCode();
                case 15:
                    i0 = i0 + i2;
                    i0 = i0 * 31;
                    i2 = ((api.L0.f) self).m;
                    i2 = api.java.lang.Integer.$hashCode(i2);
                    i0 = i0 + i2;
                    i0 = i0 * 31;
                    i2 = ((api.L0.f) self).n;
                    i2 = api.java.lang.Integer.$hashCode(i2);
                    i0 = i0 + i2;
                    i0 = i0 * 31;
                    i2 = ((api.L0.f) self).o;
                    i2 = api.java.lang.Boolean.$hashCode(i2);
                    i0 = i0 + i2;
                    i0 = i0 * 31;
                    i2 = ((api.L0.f) self).p;
                    i2 = api.java.lang.Boolean.$hashCode(i2);
                    i0 = i0 + i2;
                    i0 = i0 * 31;
                    o2 = ((api.L0.f) self).q;
                    if (o2 != null) { block = 17; continue; }
                case 16:
                    i2 = i1;
                    block = 18; continue;
                case 17:
                    i2 = ((api.java.lang.String) o2).$hashCode();
                case 18:
                    i0 = i0 + i2;
                    i0 = i0 * 31;
                    o2 = ((api.L0.f) self).r;
                    if (o2 != null) { block = 20; continue; }
                case 19:
                    i2 = i1;
                    block = 21; continue;
                case 20:
                    i2 = ((api.java.util.Date) o2).$hashCode();
                case 21:
                    i0 = i0 + i2;
                    i0 = i0 * 31;
                    o2 = ((api.L0.f) self).s;
                    if (o2 != null) { block = 23; continue; }
                case 22:
                    i2 = i1;
                    block = 24; continue;
                case 23:
                    i2 = ((api.L0.g) o2).$hashCode();
                case 24:
                    i0 = i0 + i2;
                    i0 = i0 * 31;
                    o2 = ((api.L0.f) self).t;
                    if (o2 != null) { block = 26; continue; }
                case 25:
                    block = 27; continue;
                case 26:
                    i1 = ((api.L0.a) o2).$hashCode();
                case 27:
                    i0 = i0 + i1;
                    return i0;
            }
        }
    }

    /** i()Z */
    public static int i(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.L0.f) self).o;
        return i0;
    }

    /** j()LL0/e; */
    public static Object j(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.L0.f) self).e;
        return o0;
    }

    /** k()LL0/g; */
    public static Object k(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.L0.f) self).s;
        return o0;
    }

    /** l()Z */
    public static int l(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.L0.f) self).p;
        return i0;
    }

    /** serialize(Lc4/b;)V */
    public static void serialize(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0;
        long l0 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "view";
                    api.kotlin.jvm.internal.p.g(arg1, o0);
                    o0 = "license_key";
                    o1 = ((api.L0.f) self).j;
                    ((api.c4.b) arg1).e(o0, o1);
                    o0 = "license_key_owner";
                    o1 = ((api.L0.f) self).k;
                    ((api.c4.b) arg1).e(o0, o1);
                    i0 = ((api.L0.f) self).m;
                    o0 = api.java.lang.Integer.valueOf(i0);
                    o1 = "license_devices_count";
                    ((api.c4.b) arg1).j(o1, o0);
                    i0 = ((api.L0.f) self).n;
                    o0 = api.java.lang.Integer.valueOf(i0);
                    o1 = "license_max_devices_count";
                    ((api.c4.b) arg1).j(o1, o0);
                    i0 = ((api.L0.f) self).o;
                    o0 = api.java.lang.Boolean.valueOf(i0);
                    o1 = "lifetime";
                    ((api.c4.b) arg1).o(o1, o0);
                    i0 = ((api.L0.f) self).p;
                    o0 = api.java.lang.Boolean.valueOf(i0);
                    o1 = "license_trial";
                    ((api.c4.b) arg1).o(o1, o0);
                    o0 = "country_code";
                    o1 = ((api.L0.f) self).q;
                    ((api.c4.b) arg1).e(o0, o1);
                    o0 = ((api.L0.f) self).r;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    l0 = ((api.java.util.Date) o0).getTime();
                    o0 = api.java.lang.Long.valueOf(l0);
                    block = 3; continue;
                case 2:
                    i0 = 0;
                    o0 = null;
                case 3:
                    o1 = "expiration_time_millis";
                    ((api.c4.b) arg1).f(o1, o0);
                    o0 = ((api.L0.f) self).s;
                    if (o0 == null) { block = 5; continue; }
                case 4:
                    o1 = "subscription";
                    ((api.c4.b) arg1).c(o1, o0);
                case 5:
                    o0 = ((api.L0.f) self).t;
                    if (o0 == null) { block = 7; continue; }
                case 6:
                    o1 = "ext_trial_info";
                    ((api.c4.b) arg1).c(o1, o0);
                case 7:
                    o0 = ((api.L0.f) self).i;
                    if (o0 == null) { block = 9; continue; }
                case 8:
                    o1 = "license_key_status";
                    o0 = ((api.L0.c) o0).getWire();
                    ((api.c4.b) arg1).e(o1, o0);
                case 9:
                    o0 = ((api.L0.f) self).l;
                    if (o0 == null) { block = 11; continue; }
                case 10:
                    o1 = "license_type";
                    o0 = ((api.L0.d) o0).getWire();
                    ((api.c4.b) arg1).e(o1, o0);
                case 11:
                    o0 = ((api.L0.f) self).e;
                    if (o0 == null) { block = 13; continue; }
                case 12:
                    o1 = "status";
                    o0 = ((api.L0.e) o0).getWire();
                    ((api.c4.b) arg1).e(o1, o0);
                case 13:
                    return;
            }
        }
    }

    /** toString()Ljava/lang/String; */
    public static Object $toString(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o9 = null, o10 = null, o11 = null, o12 = null, o13 = null, o14 = null;
        int i5 = 0, i6 = 0, i7 = 0, i8 = 0;
        o0 = ((api.L0.f) self).e;
        o1 = ((api.L0.f) self).i;
        o2 = ((api.L0.f) self).j;
        o3 = ((api.L0.f) self).k;
        o4 = ((api.L0.f) self).l;
        i5 = ((api.L0.f) self).m;
        i6 = ((api.L0.f) self).n;
        i7 = ((api.L0.f) self).o;
        i8 = ((api.L0.f) self).p;
        o9 = ((api.L0.f) self).q;
        o10 = ((api.L0.f) self).r;
        o11 = ((api.L0.f) self).s;
        o12 = ((api.L0.f) self).t;
        o13 = api.java.lang.StringBuilder.$allocate();
        ((api.java.lang.StringBuilder) o13).$init();
        o14 = "MobileStatusResponse(status=";
        ((api.java.lang.StringBuilder) o13).append(o14);
        ((api.java.lang.StringBuilder) o13).append$2(o0);
        o0 = ", licenseKeyStatus=";
        ((api.java.lang.StringBuilder) o13).append(o0);
        ((api.java.lang.StringBuilder) o13).append$2(o1);
        o0 = ", licenseKey=";
        ((api.java.lang.StringBuilder) o13).append(o0);
        ((api.java.lang.StringBuilder) o13).append(o2);
        o0 = ", licenseKeyOwner=";
        ((api.java.lang.StringBuilder) o13).append(o0);
        ((api.java.lang.StringBuilder) o13).append(o3);
        o0 = ", licenseType=";
        ((api.java.lang.StringBuilder) o13).append(o0);
        ((api.java.lang.StringBuilder) o13).append$2(o4);
        o0 = ", licenseDevicesCount=";
        ((api.java.lang.StringBuilder) o13).append(o0);
        ((api.java.lang.StringBuilder) o13).append(i5);
        o0 = ", licenseMaxDevicesCount=";
        ((api.java.lang.StringBuilder) o13).append(o0);
        ((api.java.lang.StringBuilder) o13).append(i6);
        o0 = ", lifetime=";
        ((api.java.lang.StringBuilder) o13).append(o0);
        ((api.java.lang.StringBuilder) o13).append$2(i7);
        o0 = ", trial=";
        ((api.java.lang.StringBuilder) o13).append(o0);
        ((api.java.lang.StringBuilder) o13).append$2(i8);
        o0 = ", countryCode=";
        ((api.java.lang.StringBuilder) o13).append(o0);
        ((api.java.lang.StringBuilder) o13).append(o9);
        o0 = ", expirationDate=";
        ((api.java.lang.StringBuilder) o13).append(o0);
        ((api.java.lang.StringBuilder) o13).append$2(o10);
        o0 = ", subscriptionStatusResponse=";
        ((api.java.lang.StringBuilder) o13).append(o0);
        ((api.java.lang.StringBuilder) o13).append$2(o11);
        o0 = ", extTrialInfo=";
        ((api.java.lang.StringBuilder) o13).append(o0);
        ((api.java.lang.StringBuilder) o13).append$2(o12);
        o0 = ")";
        ((api.java.lang.StringBuilder) o13).append(o0);
        o0 = ((api.java.lang.StringBuilder) o13).$toString();
        return o0;
    }
}
