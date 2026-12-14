package lowered.y;

/** y.c$e */
public final class c$e {
    /** Ljava/util/List; */
    public Object A;
    /** Ljava/util/List; */
    public Object B;
    public boolean C;
    /** Lcom/adguard/android/storage/FilterSecureDnsType; */
    public Object D;
    public boolean E;
    public boolean F;
    public boolean a;
    public long b;
    /** Ljava/util/List; */
    public Object c;
    /** Ljava/util/List; */
    public Object d;
    public boolean e;
    /** Ljava/util/List; */
    public Object f;
    /** Ljava/util/List; */
    public Object g;
    public long h;
    public long i;
    /** Ljava/util/List; */
    public Object j;
    /** Lcom/adguard/dnslibs/proxy/DnsProxySettings$BlockingMode; */
    public Object k;
    /** Lcom/adguard/dnslibs/proxy/DnsProxySettings$BlockingMode; */
    public Object l;
    public boolean m;
    public boolean n;
    public boolean o;
    public long p;
    public String q;
    public String r;
    public long s;
    public boolean t;
    public boolean u;
    public boolean v;
    public boolean w;
    public boolean x;
    /** Ljava/util/List; */
    public Object y;
    /** Ljava/util/List; */
    public Object z;

    /** <init>(ZJLjava/util/List;Ljava/util/List;ZLjava/util/List;Ljava/util/List;JJLjava/util/List;Lcom/adguard/dnslibs/proxy/DnsProxySettings$BlockingMode;Lcom/adguard/dnslibs/proxy/DnsProxySettings$BlockingMode;ZZZJLjava/lang/String;Ljava/lang/String;JZZZZZLjava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;ZLcom/adguard/android/storage/FilterSecureDnsType;ZZ)V */
    public static void initialize(Object self, int arg1, long arg2, Object arg3, Object arg4, int arg5, Object arg6, Object arg7, long arg8, long arg9, Object arg10, Object arg11, Object arg12, int arg13, int arg14, int arg15, long arg16, Object arg17, Object arg18, long arg19, int arg20, int arg21, int arg22, int arg23, int arg24, Object arg25, Object arg26, Object arg27, Object arg28, int arg29, Object arg30, int arg31, int arg32) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null, o10 = null, o11 = null, o12 = null;
        int i1 = 0, i12 = 0;
        long l1 = 0L, l12 = 0L;
        o0 = self;
        o1 = arg7;
        o2 = arg10;
        o3 = arg11;
        o4 = arg12;
        o5 = arg17;
        o6 = arg18;
        o7 = arg25;
        o8 = arg26;
        o9 = arg27;
        o10 = arg28;
        o11 = arg30;
        o12 = "fallbackDomains";
        api.kotlin.jvm.internal.p.g(o1, o12);
        o12 = "filterParams";
        api.kotlin.jvm.internal.p.g(o2, o12);
        o12 = "adblockRulesBlockingMode";
        api.kotlin.jvm.internal.p.g(o3, o12);
        o12 = "hostsRulesBlockingMode";
        api.kotlin.jvm.internal.p.g(o4, o12);
        o12 = "customBlockingIpv4";
        api.kotlin.jvm.internal.p.g(o5, o12);
        o12 = "customBlockingIpv6";
        api.kotlin.jvm.internal.p.g(o6, o12);
        o12 = "outboundProxyUpstreams";
        api.kotlin.jvm.internal.p.g(o7, o12);
        o12 = "defaultUpstreams";
        api.kotlin.jvm.internal.p.g(o8, o12);
        o12 = "systemUpstreamsWithoutVpnInterfaces";
        api.kotlin.jvm.internal.p.g(o9, o12);
        o12 = "systemUpstreamsWithVpnInterfaces";
        api.kotlin.jvm.internal.p.g(o10, o12);
        o12 = "filterSecureDnsType";
        api.kotlin.jvm.internal.p.g(o11, o12);
        ((api.java.lang.Object) self).$init();
        i12 = arg1;
        ((api.y.c$e) o0).a = i12;
        l12 = arg2;
        ((api.y.c$e) o0).b = l12;
        o12 = arg3;
        ((api.y.c$e) o0).c = o12;
        o12 = arg4;
        ((api.y.c$e) o0).d = o12;
        i12 = arg5;
        ((api.y.c$e) o0).e = i12;
        o12 = arg6;
        ((api.y.c$e) o0).f = o12;
        ((api.y.c$e) o0).g = o1;
        l12 = arg8;
        ((api.y.c$e) o0).h = l12;
        l12 = arg9;
        ((api.y.c$e) o0).i = l12;
        ((api.y.c$e) o0).j = o2;
        ((api.y.c$e) o0).k = o3;
        ((api.y.c$e) o0).l = o4;
        i1 = arg13;
        ((api.y.c$e) o0).m = i1;
        i1 = arg14;
        ((api.y.c$e) o0).n = i1;
        i1 = arg15;
        ((api.y.c$e) o0).o = i1;
        l1 = arg16;
        ((api.y.c$e) o0).p = l1;
        ((api.y.c$e) o0).q = o5;
        ((api.y.c$e) o0).r = o6;
        l1 = arg19;
        ((api.y.c$e) o0).s = l1;
        i1 = arg20;
        ((api.y.c$e) o0).t = i1;
        i1 = arg21;
        ((api.y.c$e) o0).u = i1;
        i1 = arg22;
        ((api.y.c$e) o0).v = i1;
        i1 = arg23;
        ((api.y.c$e) o0).w = i1;
        i1 = arg24;
        ((api.y.c$e) o0).x = i1;
        ((api.y.c$e) o0).y = o7;
        ((api.y.c$e) o0).z = o8;
        ((api.y.c$e) o0).A = o9;
        ((api.y.c$e) o0).B = o10;
        i1 = arg29;
        ((api.y.c$e) o0).C = i1;
        ((api.y.c$e) o0).D = o11;
        i1 = arg31;
        ((api.y.c$e) o0).E = i1;
        i1 = arg32;
        ((api.y.c$e) o0).F = i1;
        return;
    }

    /** A()Ljava/util/List; */
    public static Object A(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.y.c$e) self).B;
        return o0;
    }

    /** B()Ljava/util/List; */
    public static Object B(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.y.c$e) self).A;
        return o0;
    }

    /** C()Z */
    public static int C(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.y.c$e) self).u;
        return i0;
    }

    /** D()Ljava/util/List; */
    public static Object D(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.y.c$e) self).c;
        return o0;
    }

    /** E()J */
    public static long E(Object self) throws Throwable {
        long l0 = 0L;
        l0 = ((api.y.c$e) self).h;
        return l0;
    }

    /** F()Z */
    public static int F(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.y.c$e) self).o;
        return i0;
    }

    /** a()Lcom/adguard/dnslibs/proxy/DnsProxySettings$BlockingMode; */
    public static Object a(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.y.c$e) self).k;
        return o0;
    }

    /** b()Z */
    public static int b(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.y.c$e) self).a;
        return i0;
    }

    /** c()Z */
    public static int c(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.y.c$e) self).t;
        return i0;
    }

    /** d()Z */
    public static int d(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.y.c$e) self).F;
        return i0;
    }

    /** e()Z */
    public static int e(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.y.c$e) self).n;
        return i0;
    }

    /** equals(Ljava/lang/Object;)Z */
    public static int $equals(Object self, Object arg1) throws Throwable {
        Object o1 = null, o2 = null, o3 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, iA1 = 0;
        long l3 = 0L, l5 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 1;
                    if (self != arg1) { block = 2; continue; }
                case 1:
                    return i0;
                case 2:
                    i1 = (arg1 instanceof api.y.c$e ? 1 : 0);
                    i2 = 0;
                    o2 = null;
                    if (i1 != 0) { block = 4; continue; }
                case 3:
                    return i2;
                case 4:
                    arg1 = bridge.Runtime.cast(arg1, api.y.c$e.class);
                    i1 = ((api.y.c$e) self).a;
                    i3 = ((api.y.c$e) arg1).a;
                    if (i1 == i3) { block = 6; continue; }
                case 5:
                    return i2;
                case 6:
                    l3 = ((api.y.c$e) self).b;
                    l5 = ((api.y.c$e) arg1).b;
                    i1 = Long.compare(l3, l5);
                    if (i1 == 0) { block = 8; continue; }
                case 7:
                    return i2;
                case 8:
                    o1 = ((api.y.c$e) self).c;
                    o3 = ((api.y.c$e) arg1).c;
                    i1 = api.kotlin.jvm.internal.p.b(o1, o3);
                    if (i1 != 0) { block = 10; continue; }
                case 9:
                    return i2;
                case 10:
                    o1 = ((api.y.c$e) self).d;
                    o3 = ((api.y.c$e) arg1).d;
                    i1 = api.kotlin.jvm.internal.p.b(o1, o3);
                    if (i1 != 0) { block = 12; continue; }
                case 11:
                    return i2;
                case 12:
                    i1 = ((api.y.c$e) self).e;
                    i3 = ((api.y.c$e) arg1).e;
                    if (i1 == i3) { block = 14; continue; }
                case 13:
                    return i2;
                case 14:
                    o1 = ((api.y.c$e) self).f;
                    o3 = ((api.y.c$e) arg1).f;
                    i1 = api.kotlin.jvm.internal.p.b(o1, o3);
                    if (i1 != 0) { block = 16; continue; }
                case 15:
                    return i2;
                case 16:
                    o1 = ((api.y.c$e) self).g;
                    o3 = ((api.y.c$e) arg1).g;
                    i1 = api.kotlin.jvm.internal.p.b(o1, o3);
                    if (i1 != 0) { block = 18; continue; }
                case 17:
                    return i2;
                case 18:
                    l3 = ((api.y.c$e) self).h;
                    l5 = ((api.y.c$e) arg1).h;
                    i1 = Long.compare(l3, l5);
                    if (i1 == 0) { block = 20; continue; }
                case 19:
                    return i2;
                case 20:
                    l3 = ((api.y.c$e) self).i;
                    l5 = ((api.y.c$e) arg1).i;
                    i1 = Long.compare(l3, l5);
                    if (i1 == 0) { block = 22; continue; }
                case 21:
                    return i2;
                case 22:
                    o1 = ((api.y.c$e) self).j;
                    o3 = ((api.y.c$e) arg1).j;
                    i1 = api.kotlin.jvm.internal.p.b(o1, o3);
                    if (i1 != 0) { block = 24; continue; }
                case 23:
                    return i2;
                case 24:
                    o1 = ((api.y.c$e) self).k;
                    o3 = ((api.y.c$e) arg1).k;
                    if (o1 == o3) { block = 26; continue; }
                case 25:
                    return i2;
                case 26:
                    o1 = ((api.y.c$e) self).l;
                    o3 = ((api.y.c$e) arg1).l;
                    if (o1 == o3) { block = 28; continue; }
                case 27:
                    return i2;
                case 28:
                    i1 = ((api.y.c$e) self).m;
                    i3 = ((api.y.c$e) arg1).m;
                    if (i1 == i3) { block = 30; continue; }
                case 29:
                    return i2;
                case 30:
                    i1 = ((api.y.c$e) self).n;
                    i3 = ((api.y.c$e) arg1).n;
                    if (i1 == i3) { block = 32; continue; }
                case 31:
                    return i2;
                case 32:
                    i1 = ((api.y.c$e) self).o;
                    i3 = ((api.y.c$e) arg1).o;
                    if (i1 == i3) { block = 34; continue; }
                case 33:
                    return i2;
                case 34:
                    l3 = ((api.y.c$e) self).p;
                    l5 = ((api.y.c$e) arg1).p;
                    i1 = Long.compare(l3, l5);
                    if (i1 == 0) { block = 36; continue; }
                case 35:
                    return i2;
                case 36:
                    o1 = ((api.y.c$e) self).q;
                    o3 = ((api.y.c$e) arg1).q;
                    i1 = api.kotlin.jvm.internal.p.b(o1, o3);
                    if (i1 != 0) { block = 38; continue; }
                case 37:
                    return i2;
                case 38:
                    o1 = ((api.y.c$e) self).r;
                    o3 = ((api.y.c$e) arg1).r;
                    i1 = api.kotlin.jvm.internal.p.b(o1, o3);
                    if (i1 != 0) { block = 40; continue; }
                case 39:
                    return i2;
                case 40:
                    l3 = ((api.y.c$e) self).s;
                    l5 = ((api.y.c$e) arg1).s;
                    i1 = Long.compare(l3, l5);
                    if (i1 == 0) { block = 42; continue; }
                case 41:
                    return i2;
                case 42:
                    i1 = ((api.y.c$e) self).t;
                    i3 = ((api.y.c$e) arg1).t;
                    if (i1 == i3) { block = 44; continue; }
                case 43:
                    return i2;
                case 44:
                    i1 = ((api.y.c$e) self).u;
                    i3 = ((api.y.c$e) arg1).u;
                    if (i1 == i3) { block = 46; continue; }
                case 45:
                    return i2;
                case 46:
                    i1 = ((api.y.c$e) self).v;
                    i3 = ((api.y.c$e) arg1).v;
                    if (i1 == i3) { block = 48; continue; }
                case 47:
                    return i2;
                case 48:
                    i1 = ((api.y.c$e) self).w;
                    i3 = ((api.y.c$e) arg1).w;
                    if (i1 == i3) { block = 50; continue; }
                case 49:
                    return i2;
                case 50:
                    i1 = ((api.y.c$e) self).x;
                    i3 = ((api.y.c$e) arg1).x;
                    if (i1 == i3) { block = 52; continue; }
                case 51:
                    return i2;
                case 52:
                    o1 = ((api.y.c$e) self).y;
                    o3 = ((api.y.c$e) arg1).y;
                    i1 = api.kotlin.jvm.internal.p.b(o1, o3);
                    if (i1 != 0) { block = 54; continue; }
                case 53:
                    return i2;
                case 54:
                    o1 = ((api.y.c$e) self).z;
                    o3 = ((api.y.c$e) arg1).z;
                    i1 = api.kotlin.jvm.internal.p.b(o1, o3);
                    if (i1 != 0) { block = 56; continue; }
                case 55:
                    return i2;
                case 56:
                    o1 = ((api.y.c$e) self).A;
                    o3 = ((api.y.c$e) arg1).A;
                    i1 = api.kotlin.jvm.internal.p.b(o1, o3);
                    if (i1 != 0) { block = 58; continue; }
                case 57:
                    return i2;
                case 58:
                    o1 = ((api.y.c$e) self).B;
                    o3 = ((api.y.c$e) arg1).B;
                    i1 = api.kotlin.jvm.internal.p.b(o1, o3);
                    if (i1 != 0) { block = 60; continue; }
                case 59:
                    return i2;
                case 60:
                    i1 = ((api.y.c$e) self).C;
                    i3 = ((api.y.c$e) arg1).C;
                    if (i1 == i3) { block = 62; continue; }
                case 61:
                    return i2;
                case 62:
                    o1 = ((api.y.c$e) self).D;
                    o3 = ((api.y.c$e) arg1).D;
                    if (o1 == o3) { block = 64; continue; }
                case 63:
                    return i2;
                case 64:
                    i1 = ((api.y.c$e) self).E;
                    i3 = ((api.y.c$e) arg1).E;
                    if (i1 == i3) { block = 66; continue; }
                case 65:
                    return i2;
                case 66:
                    i1 = ((api.y.c$e) self).F;
                    iA1 = ((api.y.c$e) arg1).F;
                    if (i1 == iA1) { block = 68; continue; }
                case 67:
                    return i2;
                case 68:
                    return i0;
            }
        }
    }

    /** f()J */
    public static long f(Object self) throws Throwable {
        long l0 = 0L;
        l0 = ((api.y.c$e) self).p;
        return l0;
    }

    /** g()Ljava/util/List; */
    public static Object g(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.y.c$e) self).d;
        return o0;
    }

    /** h()Ljava/lang/String; */
    public static Object h(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.y.c$e) self).q;
        return o0;
    }

    /** hashCode()I */
    public static int $hashCode(Object self) throws Throwable {
        Object o1 = null, o2 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        long l1 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.y.c$e) self).a;
                    i0 = api.java.lang.Boolean.$hashCode(i0);
                    i0 = i0 * 31;
                    l1 = ((api.y.c$e) self).b;
                    i1 = api.java.lang.Long.$hashCode(l1);
                    i0 = i0 + i1;
                    i0 = i0 * 31;
                    o1 = ((api.y.c$e) self).c;
                    i2 = 0;
                    o2 = null;
                    if (o1 != null) { block = 2; continue; }
                case 1:
                    i1 = i2;
                    block = 3; continue;
                case 2:
                    i1 = ((api.java.lang.Object) o1).$hashCode();
                case 3:
                    i0 = i0 + i1;
                    i0 = i0 * 31;
                    o1 = ((api.y.c$e) self).d;
                    if (o1 != null) { block = 5; continue; }
                case 4:
                    i1 = i2;
                    block = 6; continue;
                case 5:
                    i1 = ((api.java.lang.Object) o1).$hashCode();
                case 6:
                    i0 = i0 + i1;
                    i0 = i0 * 31;
                    i1 = ((api.y.c$e) self).e;
                    i1 = api.java.lang.Boolean.$hashCode(i1);
                    i0 = i0 + i1;
                    i0 = i0 * 31;
                    o1 = ((api.y.c$e) self).f;
                    if (o1 != null) { block = 8; continue; }
                case 7:
                    block = 9; continue;
                case 8:
                    i2 = ((api.java.lang.Object) o1).$hashCode();
                case 9:
                    i0 = i0 + i2;
                    i0 = i0 * 31;
                    o1 = ((api.y.c$e) self).g;
                    i1 = ((api.java.lang.Object) o1).$hashCode();
                    i0 = i0 + i1;
                    i0 = i0 * 31;
                    l1 = ((api.y.c$e) self).h;
                    i1 = api.java.lang.Long.$hashCode(l1);
                    i0 = i0 + i1;
                    i0 = i0 * 31;
                    l1 = ((api.y.c$e) self).i;
                    i1 = api.java.lang.Long.$hashCode(l1);
                    i0 = i0 + i1;
                    i0 = i0 * 31;
                    o1 = ((api.y.c$e) self).j;
                    i1 = ((api.java.lang.Object) o1).$hashCode();
                    i0 = i0 + i1;
                    i0 = i0 * 31;
                    o1 = ((api.y.c$e) self).k;
                    i1 = ((api.java.lang.Object) o1).$hashCode();
                    i0 = i0 + i1;
                    i0 = i0 * 31;
                    o1 = ((api.y.c$e) self).l;
                    i1 = ((api.java.lang.Object) o1).$hashCode();
                    i0 = i0 + i1;
                    i0 = i0 * 31;
                    i1 = ((api.y.c$e) self).m;
                    i1 = api.java.lang.Boolean.$hashCode(i1);
                    i0 = i0 + i1;
                    i0 = i0 * 31;
                    i1 = ((api.y.c$e) self).n;
                    i1 = api.java.lang.Boolean.$hashCode(i1);
                    i0 = i0 + i1;
                    i0 = i0 * 31;
                    i1 = ((api.y.c$e) self).o;
                    i1 = api.java.lang.Boolean.$hashCode(i1);
                    i0 = i0 + i1;
                    i0 = i0 * 31;
                    l1 = ((api.y.c$e) self).p;
                    i1 = api.java.lang.Long.$hashCode(l1);
                    i0 = i0 + i1;
                    i0 = i0 * 31;
                    o1 = ((api.y.c$e) self).q;
                    i1 = ((api.java.lang.String) o1).$hashCode();
                    i0 = i0 + i1;
                    i0 = i0 * 31;
                    o1 = ((api.y.c$e) self).r;
                    i1 = ((api.java.lang.String) o1).$hashCode();
                    i0 = i0 + i1;
                    i0 = i0 * 31;
                    l1 = ((api.y.c$e) self).s;
                    i1 = api.java.lang.Long.$hashCode(l1);
                    i0 = i0 + i1;
                    i0 = i0 * 31;
                    i1 = ((api.y.c$e) self).t;
                    i1 = api.java.lang.Boolean.$hashCode(i1);
                    i0 = i0 + i1;
                    i0 = i0 * 31;
                    i1 = ((api.y.c$e) self).u;
                    i1 = api.java.lang.Boolean.$hashCode(i1);
                    i0 = i0 + i1;
                    i0 = i0 * 31;
                    i1 = ((api.y.c$e) self).v;
                    i1 = api.java.lang.Boolean.$hashCode(i1);
                    i0 = i0 + i1;
                    i0 = i0 * 31;
                    i1 = ((api.y.c$e) self).w;
                    i1 = api.java.lang.Boolean.$hashCode(i1);
                    i0 = i0 + i1;
                    i0 = i0 * 31;
                    i1 = ((api.y.c$e) self).x;
                    i1 = api.java.lang.Boolean.$hashCode(i1);
                    i0 = i0 + i1;
                    i0 = i0 * 31;
                    o1 = ((api.y.c$e) self).y;
                    i1 = ((api.java.lang.Object) o1).$hashCode();
                    i0 = i0 + i1;
                    i0 = i0 * 31;
                    o1 = ((api.y.c$e) self).z;
                    i1 = ((api.java.lang.Object) o1).$hashCode();
                    i0 = i0 + i1;
                    i0 = i0 * 31;
                    o1 = ((api.y.c$e) self).A;
                    i1 = ((api.java.lang.Object) o1).$hashCode();
                    i0 = i0 + i1;
                    i0 = i0 * 31;
                    o1 = ((api.y.c$e) self).B;
                    i1 = ((api.java.lang.Object) o1).$hashCode();
                    i0 = i0 + i1;
                    i0 = i0 * 31;
                    i1 = ((api.y.c$e) self).C;
                    i1 = api.java.lang.Boolean.$hashCode(i1);
                    i0 = i0 + i1;
                    i0 = i0 * 31;
                    o1 = ((api.y.c$e) self).D;
                    i1 = ((api.java.lang.Object) o1).$hashCode();
                    i0 = i0 + i1;
                    i0 = i0 * 31;
                    i1 = ((api.y.c$e) self).E;
                    i1 = api.java.lang.Boolean.$hashCode(i1);
                    i0 = i0 + i1;
                    i0 = i0 * 31;
                    i1 = ((api.y.c$e) self).F;
                    i1 = api.java.lang.Boolean.$hashCode(i1);
                    i0 = i0 + i1;
                    return i0;
            }
        }
    }

    /** i()Ljava/lang/String; */
    public static Object i(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.y.c$e) self).r;
        return o0;
    }

    /** j()Ljava/util/List; */
    public static Object j(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.y.c$e) self).z;
        return o0;
    }

    /** k()Z */
    public static int k(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.y.c$e) self).m;
        return i0;
    }

    /** l()J */
    public static long l(Object self) throws Throwable {
        long l0 = 0L;
        l0 = ((api.y.c$e) self).s;
        return l0;
    }

    /** m()Z */
    public static int m(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.y.c$e) self).w;
        return i0;
    }

    /** n()Z */
    public static int n(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.y.c$e) self).x;
        return i0;
    }

    /** o()Z */
    public static int o(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.y.c$e) self).E;
        return i0;
    }

    /** p()Z */
    public static int p(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.y.c$e) self).v;
        return i0;
    }

    /** q()Z */
    public static int q(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.y.c$e) self).e;
        return i0;
    }

    /** r()Ljava/util/List; */
    public static Object r(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.y.c$e) self).g;
        return o0;
    }

    /** s()Ljava/util/List; */
    public static Object s(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.y.c$e) self).f;
        return o0;
    }

    /** t()Ljava/util/List; */
    public static Object t(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.y.c$e) self).j;
        return o0;
    }

    /** toString()Ljava/lang/String; */
    public static Object $toString(Object self) throws Throwable {
        Object o0 = null, o1 = null, o4 = null, o5 = null, o7 = null, o8 = null, o13 = null, o14 = null, o15 = null, o16 = null, o19 = null, o23 = null, o24 = null, o31 = null, o32 = null, o33 = null, o34 = null, o36 = null;
        int i1 = 0, i6 = 0, i14 = 0, i15 = 0, i17 = 0, i18 = 0, i20 = 0, i27 = 0, i28 = 0, i29 = 0, i30 = 0, i35 = 0, i37 = 0, i38 = 0;
        long l1 = 0L, l2 = 0L, l9 = 0L, l11 = 0L, l14 = 0L, l21 = 0L, l25 = 0L;
        o0 = self;
        i1 = ((api.y.c$e) o0).a;
        l2 = ((api.y.c$e) o0).b;
        o4 = ((api.y.c$e) o0).c;
        o5 = ((api.y.c$e) o0).d;
        i6 = ((api.y.c$e) o0).e;
        o7 = ((api.y.c$e) o0).f;
        o8 = ((api.y.c$e) o0).g;
        l9 = ((api.y.c$e) o0).h;
        l11 = ((api.y.c$e) o0).i;
        o13 = ((api.y.c$e) o0).j;
        o14 = ((api.y.c$e) o0).k;
        o15 = ((api.y.c$e) o0).l;
        o16 = o15;
        i15 = ((api.y.c$e) o0).m;
        i17 = i15;
        i15 = ((api.y.c$e) o0).n;
        i18 = i15;
        i15 = ((api.y.c$e) o0).o;
        o19 = o14;
        i20 = i15;
        l14 = ((api.y.c$e) o0).p;
        l21 = l14;
        o14 = ((api.y.c$e) o0).q;
        o15 = ((api.y.c$e) o0).r;
        o23 = o14;
        o24 = o15;
        l14 = ((api.y.c$e) o0).s;
        l25 = l14;
        i14 = ((api.y.c$e) o0).t;
        i15 = ((api.y.c$e) o0).u;
        i27 = i15;
        i15 = ((api.y.c$e) o0).v;
        i28 = i15;
        i15 = ((api.y.c$e) o0).w;
        i29 = i15;
        i15 = ((api.y.c$e) o0).x;
        i30 = i15;
        o15 = ((api.y.c$e) o0).y;
        o31 = o15;
        o15 = ((api.y.c$e) o0).z;
        o32 = o15;
        o15 = ((api.y.c$e) o0).A;
        o33 = o15;
        o15 = ((api.y.c$e) o0).B;
        o34 = o15;
        i15 = ((api.y.c$e) o0).C;
        i35 = i15;
        o15 = ((api.y.c$e) o0).D;
        o36 = o15;
        i15 = ((api.y.c$e) o0).E;
        i37 = i15;
        i15 = ((api.y.c$e) o0).F;
        o0 = api.java.lang.StringBuilder.$allocate();
        ((api.java.lang.StringBuilder) o0).$init();
        i38 = i15;
        o15 = "ParamsForProtection(automaticDns=";
        ((api.java.lang.StringBuilder) o0).append(o15);
        ((api.java.lang.StringBuilder) o0).append$2(i1);
        o1 = ", requestTimeout=";
        ((api.java.lang.StringBuilder) o0).append(o1);
        ((api.java.lang.StringBuilder) o0).append(l2);
        o1 = ", upstreams=";
        ((api.java.lang.StringBuilder) o0).append(o1);
        ((api.java.lang.StringBuilder) o0).append$2(o4);
        o1 = ", bootstrapUpstreams=";
        ((api.java.lang.StringBuilder) o0).append(o1);
        ((api.java.lang.StringBuilder) o0).append$2(o5);
        o1 = ", fallbackDisabled=";
        ((api.java.lang.StringBuilder) o0).append(o1);
        ((api.java.lang.StringBuilder) o0).append$2(i6);
        o1 = ", fallbackUpstreams=";
        ((api.java.lang.StringBuilder) o0).append(o1);
        ((api.java.lang.StringBuilder) o0).append$2(o7);
        o1 = ", fallbackDomains=";
        ((api.java.lang.StringBuilder) o0).append(o1);
        ((api.java.lang.StringBuilder) o0).append$2(o8);
        o1 = ", waitTimeForDNS64=";
        ((api.java.lang.StringBuilder) o0).append(o1);
        ((api.java.lang.StringBuilder) o0).append(l9);
        o1 = ", maxTriesForDNS64=";
        ((api.java.lang.StringBuilder) o0).append(o1);
        ((api.java.lang.StringBuilder) o0).append(l11);
        o1 = ", filterParams=";
        ((api.java.lang.StringBuilder) o0).append(o1);
        ((api.java.lang.StringBuilder) o0).append$2(o13);
        o1 = ", adblockRulesBlockingMode=";
        ((api.java.lang.StringBuilder) o0).append(o1);
        o1 = o19;
        ((api.java.lang.StringBuilder) o0).append$2(o1);
        o1 = ", hostsRulesBlockingMode=";
        ((api.java.lang.StringBuilder) o0).append(o1);
        o1 = o16;
        ((api.java.lang.StringBuilder) o0).append$2(o1);
        o1 = ", detectSearchDomains=";
        ((api.java.lang.StringBuilder) o0).append(o1);
        i1 = i17;
        ((api.java.lang.StringBuilder) o0).append$2(i1);
        o1 = ", blockIPv6=";
        ((api.java.lang.StringBuilder) o0).append(o1);
        i1 = i18;
        ((api.java.lang.StringBuilder) o0).append$2(i1);
        o1 = ", isIPv6Available=";
        ((api.java.lang.StringBuilder) o0).append(o1);
        i1 = i20;
        ((api.java.lang.StringBuilder) o0).append$2(i1);
        o1 = ", blockedResponseTtlSecs=";
        ((api.java.lang.StringBuilder) o0).append(o1);
        l1 = l21;
        ((api.java.lang.StringBuilder) o0).append(l1);
        o1 = ", customBlockingIpv4=";
        ((api.java.lang.StringBuilder) o0).append(o1);
        o1 = o23;
        ((api.java.lang.StringBuilder) o0).append(o1);
        o1 = ", customBlockingIpv6=";
        ((api.java.lang.StringBuilder) o0).append(o1);
        o1 = o24;
        ((api.java.lang.StringBuilder) o0).append(o1);
        o1 = ", dnsCacheSize=";
        ((api.java.lang.StringBuilder) o0).append(o1);
        l1 = l25;
        ((api.java.lang.StringBuilder) o0).append(l1);
        o1 = ", blockEch=";
        ((api.java.lang.StringBuilder) o0).append(o1);
        ((api.java.lang.StringBuilder) o0).append$2(i14);
        o1 = ", tryHttp3ForDoH=";
        ((api.java.lang.StringBuilder) o0).append(o1);
        i1 = i27;
        ((api.java.lang.StringBuilder) o0).append$2(i1);
        o1 = ", enableServfailOnUpstreamsFailure=";
        ((api.java.lang.StringBuilder) o0).append(o1);
        i1 = i28;
        ((api.java.lang.StringBuilder) o0).append$2(i1);
        o1 = ", enableFallbackForNonFallbackDomains=";
        ((api.java.lang.StringBuilder) o0).append(o1);
        i1 = i29;
        ((api.java.lang.StringBuilder) o0).append$2(i1);
        o1 = ", enableParallelUpstreamQueries=";
        ((api.java.lang.StringBuilder) o0).append(o1);
        i1 = i30;
        ((api.java.lang.StringBuilder) o0).append$2(i1);
        o1 = ", outboundProxyUpstreams=";
        ((api.java.lang.StringBuilder) o0).append(o1);
        o1 = o31;
        ((api.java.lang.StringBuilder) o0).append$2(o1);
        o1 = ", defaultUpstreams=";
        ((api.java.lang.StringBuilder) o0).append(o1);
        o1 = o32;
        ((api.java.lang.StringBuilder) o0).append$2(o1);
        o1 = ", systemUpstreamsWithoutVpnInterfaces=";
        ((api.java.lang.StringBuilder) o0).append(o1);
        o1 = o33;
        ((api.java.lang.StringBuilder) o0).append$2(o1);
        o1 = ", systemUpstreamsWithVpnInterfaces=";
        ((api.java.lang.StringBuilder) o0).append(o1);
        o1 = o34;
        ((api.java.lang.StringBuilder) o0).append$2(o1);
        o1 = ", filterSecureDnsEnabled=";
        ((api.java.lang.StringBuilder) o0).append(o1);
        i1 = i35;
        ((api.java.lang.StringBuilder) o0).append$2(i1);
        o1 = ", filterSecureDnsType=";
        ((api.java.lang.StringBuilder) o0).append(o1);
        o1 = o36;
        ((api.java.lang.StringBuilder) o0).append$2(o1);
        o1 = ", enablePostQuantumCryptography=";
        ((api.java.lang.StringBuilder) o0).append(o1);
        i1 = i37;
        ((api.java.lang.StringBuilder) o0).append$2(i1);
        o1 = ", blockH3Alpn=";
        ((api.java.lang.StringBuilder) o0).append(o1);
        i1 = i38;
        ((api.java.lang.StringBuilder) o0).append$2(i1);
        o1 = ")";
        ((api.java.lang.StringBuilder) o0).append(o1);
        o0 = ((api.java.lang.StringBuilder) o0).$toString();
        return o0;
    }

    /** u()Z */
    public static int u(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.y.c$e) self).C;
        return i0;
    }

    /** v()Lcom/adguard/android/storage/FilterSecureDnsType; */
    public static Object v(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.y.c$e) self).D;
        return o0;
    }

    /** w()Lcom/adguard/dnslibs/proxy/DnsProxySettings$BlockingMode; */
    public static Object w(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.y.c$e) self).l;
        return o0;
    }

    /** x()J */
    public static long x(Object self) throws Throwable {
        long l0 = 0L;
        l0 = ((api.y.c$e) self).i;
        return l0;
    }

    /** y()Ljava/util/List; */
    public static Object y(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.y.c$e) self).y;
        return o0;
    }

    /** z()J */
    public static long z(Object self) throws Throwable {
        long l0 = 0L;
        l0 = ((api.y.c$e) self).b;
        return l0;
    }
}
