package lowered.I0;

/** I0.c$a */
public final class c$a {
    public String e;
    public int i;
    /** Lcom/adguard/corelibs/network/OutboundProxyMode; */
    public Object j;
    public String k;
    public String l;
    public boolean m;
    public boolean n;
    public boolean o;
    public boolean p;

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null, o11 = null;
        int i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0, i8 = 0, i9 = 0, i10 = 0, i11 = 0;
        i10 = 511;
        i11 = 0;
        o11 = null;
        i1 = 0;
        o1 = null;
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
        o0 = self;
        ((api.I0.c$a) o0).$init(o1, i2, o3, o4, o5, i6, i7, i8, i9, i10, o11);
        return;
    }

    /** <init>(Ljava/lang/String;ILcom/adguard/corelibs/network/OutboundProxyMode;Ljava/lang/String;Ljava/lang/String;ZZZZ)V */
    public static void initialize$2(Object self, Object arg1, int arg2, Object arg3, Object arg4, Object arg5, int arg6, int arg7, int arg8, int arg9) throws Throwable {
        Object o0 = null;
        o0 = "proxyHost";
        api.kotlin.jvm.internal.p.g(arg1, o0);
        o0 = "proxyMode";
        api.kotlin.jvm.internal.p.g(arg3, o0);
        o0 = "username";
        api.kotlin.jvm.internal.p.g(arg4, o0);
        o0 = "password";
        api.kotlin.jvm.internal.p.g(arg5, o0);
        ((api.java.lang.Object) self).$init();
        ((api.I0.c$a) self).e = arg1;
        ((api.I0.c$a) self).i = arg2;
        ((api.I0.c$a) self).j = arg3;
        ((api.I0.c$a) self).k = arg4;
        ((api.I0.c$a) self).l = arg5;
        ((api.I0.c$a) self).m = arg6;
        ((api.I0.c$a) self).n = arg7;
        ((api.I0.c$a) self).o = arg8;
        ((api.I0.c$a) self).p = arg9;
        return;
    }

    /** <init>(Ljava/lang/String;ILcom/adguard/corelibs/network/OutboundProxyMode;Ljava/lang/String;Ljava/lang/String;ZZZZILkotlin/jvm/internal/h;)V */
    public static void initialize$3(Object self, Object arg1, int arg2, Object arg3, Object arg4, Object arg5, int arg6, int arg7, int arg8, int arg9, int arg10, Object arg11) throws Throwable {
        Object o1 = null, o2 = null, o4 = null, o5 = null, o6 = null, oA2 = null, oA6 = null;
        int i0 = 0, i1 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0, i8 = 0, i9 = 0, iA3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = arg10;
                    i1 = i0 & 1;
                    o2 = "";
                    if (i1 == 0) { block = 2; continue; }
                case 1:
                    o1 = o2;
                    block = 3; continue;
                case 2:
                    o1 = arg1;
                case 3:
                    i3 = i0 & 2;
                    i4 = 0;
                    o4 = null;
                    if (i3 == 0) { block = 5; continue; }
                case 4:
                    i3 = i4;
                    block = 6; continue;
                case 5:
                    i3 = arg2;
                case 6:
                    i5 = i0 & 4;
                    if (i5 == 0) { block = 8; continue; }
                case 7:
                    o5 = api.com.adguard.corelibs.network.OutboundProxyMode.DIRECT;
                    block = 9; continue;
                case 8:
                    o5 = arg3;
                case 9:
                    i6 = i0 & 8;
                    if (i6 == 0) { block = 11; continue; }
                case 10:
                    o6 = o2;
                    block = 12; continue;
                case 11:
                    o6 = arg4;
                case 12:
                    i7 = i0 & 16;
                    if (i7 == 0) { block = 14; continue; }
                case 13:
                    block = 15; continue;
                case 14:
                    o2 = arg5;
                case 15:
                    i7 = i0 & 32;
                    if (i7 == 0) { block = 17; continue; }
                case 16:
                    i7 = 1;
                    block = 18; continue;
                case 17:
                    i7 = arg6;
                case 18:
                    i8 = i0 & 64;
                    if (i8 == 0) { block = 20; continue; }
                case 19:
                    i8 = i4;
                    block = 21; continue;
                case 20:
                    i8 = arg7;
                case 21:
                    i9 = i0 & 128;
                    if (i9 == 0) { block = 23; continue; }
                case 22:
                    i9 = i4;
                    block = 24; continue;
                case 23:
                    i9 = arg8;
                case 24:
                    i0 = i0 & 256;
                    if (i0 == 0) { block = 26; continue; }
                case 25:
                    block = 27; continue;
                case 26:
                    i4 = arg9;
                case 27:
                    arg1 = self;
                    oA2 = o1;
                    iA3 = i3;
                    arg4 = o5;
                    arg5 = o6;
                    oA6 = o2;
                    arg7 = i7;
                    arg8 = i8;
                    arg9 = i9;
                    arg10 = i4;
                    ((api.I0.c$a) arg1).$init(oA2, iA3, arg4, arg5, oA6, arg7, arg8, arg9, arg10);
                    return;
            }
        }
    }

    /** c(LI0/c$a;Ljava/lang/String;ILcom/adguard/corelibs/network/OutboundProxyMode;Ljava/lang/String;Ljava/lang/String;ZZZZILjava/lang/Object;)LI0/c$a; */
    public static Object c(Object arg1, Object arg2, int arg3, Object arg4, Object arg5, Object arg6, int arg7, int arg8, int arg9, int arg10, int arg11, Object arg12) throws Throwable {
        Object o0 = null, o2 = null, o4 = null, o5 = null, o6 = null;
        int i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0, i8 = 0, i9 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = arg1;
                    i1 = arg11;
                    i2 = i1 & 1;
                    if (i2 == 0) { block = 2; continue; }
                case 1:
                    o2 = ((api.I0.c$a) o0).e;
                    block = 3; continue;
                case 2:
                    o2 = arg2;
                case 3:
                    i3 = i1 & 2;
                    if (i3 == 0) { block = 5; continue; }
                case 4:
                    i3 = ((api.I0.c$a) o0).i;
                    block = 6; continue;
                case 5:
                    i3 = arg3;
                case 6:
                    i4 = i1 & 4;
                    if (i4 == 0) { block = 8; continue; }
                case 7:
                    o4 = ((api.I0.c$a) o0).j;
                    block = 9; continue;
                case 8:
                    o4 = arg4;
                case 9:
                    i5 = i1 & 8;
                    if (i5 == 0) { block = 11; continue; }
                case 10:
                    o5 = ((api.I0.c$a) o0).k;
                    block = 12; continue;
                case 11:
                    o5 = arg5;
                case 12:
                    i6 = i1 & 16;
                    if (i6 == 0) { block = 14; continue; }
                case 13:
                    o6 = ((api.I0.c$a) o0).l;
                    block = 15; continue;
                case 14:
                    o6 = arg6;
                case 15:
                    i7 = i1 & 32;
                    if (i7 == 0) { block = 17; continue; }
                case 16:
                    i7 = ((api.I0.c$a) o0).m;
                    block = 18; continue;
                case 17:
                    i7 = arg7;
                case 18:
                    i8 = i1 & 64;
                    if (i8 == 0) { block = 20; continue; }
                case 19:
                    i8 = ((api.I0.c$a) o0).n;
                    block = 21; continue;
                case 20:
                    i8 = arg8;
                case 21:
                    i9 = i1 & 128;
                    if (i9 == 0) { block = 23; continue; }
                case 22:
                    i9 = ((api.I0.c$a) o0).o;
                    block = 24; continue;
                case 23:
                    i9 = arg9;
                case 24:
                    i1 = i1 & 256;
                    if (i1 == 0) { block = 26; continue; }
                case 25:
                    i1 = ((api.I0.c$a) o0).p;
                    block = 27; continue;
                case 26:
                    i1 = arg10;
                case 27:
                    arg2 = o2;
                    arg3 = i3;
                    arg4 = o4;
                    arg5 = o5;
                    arg6 = o6;
                    arg7 = i7;
                    arg8 = i8;
                    arg9 = i9;
                    arg10 = i1;
                    o0 = ((api.I0.c$a) arg1).b(arg2, arg3, arg4, arg5, arg6, arg7, arg8, arg9, arg10);
                    return o0;
            }
        }
    }

    /** a(Lc4/a;)Ljava/lang/Object; */
    public static Object a(Object self, Object arg1) throws Throwable {
        arg1 = ((api.I0.c$a) self).d(arg1);
        return arg1;
    }

    /** b(Ljava/lang/String;ILcom/adguard/corelibs/network/OutboundProxyMode;Ljava/lang/String;Ljava/lang/String;ZZZZ)LI0/c$a; */
    public static Object b(Object self, Object arg1, int arg2, Object arg3, Object arg4, Object arg5, int arg6, int arg7, int arg8, int arg9) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o4 = null, o5 = null, o6 = null;
        int i3 = 0, i7 = 0, i8 = 0, i9 = 0, i10 = 0;
        o0 = "proxyHost";
        o2 = arg1;
        api.kotlin.jvm.internal.p.g(arg1, o0);
        o0 = "proxyMode";
        o4 = arg3;
        api.kotlin.jvm.internal.p.g(arg3, o0);
        o0 = "username";
        o5 = arg4;
        api.kotlin.jvm.internal.p.g(arg4, o0);
        o0 = "password";
        o6 = arg5;
        api.kotlin.jvm.internal.p.g(o6, o0);
        o0 = api.I0.c$a.$allocate();
        o1 = o0;
        i3 = arg2;
        i7 = arg6;
        i8 = arg7;
        i9 = arg8;
        i10 = arg9;
        ((api.I0.c$a) o1).$init(o2, i3, o4, o5, o6, i7, i8, i9, i10);
        return o0;
    }

    /** d(Lc4/a;)LI0/c$a; */
    public static Object d(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o5 = null, o6 = null, o7 = null;
        int i0 = 0, i1 = 0, i2 = 0, i4 = 0, i8 = 0, i9 = 0, i10 = 0, i11 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "view";
                    api.kotlin.jvm.internal.p.g(arg1, o0);
                    o0 = "proxyHost";
                    o0 = ((api.c4.a) arg1).p(o0);
                    o1 = "";
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    o3 = o1;
                    block = 3; continue;
                case 2:
                    o3 = o0;
                case 3:
                    o0 = "proxyPort";
                    o0 = ((api.c4.a) arg1).b(o0);
                    i2 = 0;
                    o2 = null;
                    if (o0 == null) { block = 5; continue; }
                case 4:
                    i0 = ((api.java.lang.Integer) o0).intValue();
                    i4 = i0;
                    block = 6; continue;
                case 5:
                    i4 = i2;
                case 6:
                    o0 = "username";
                    o0 = ((api.c4.a) arg1).p(o0);
                    if (o0 != null) { block = 8; continue; }
                case 7:
                    o6 = o1;
                    block = 9; continue;
                case 8:
                    o6 = o0;
                case 9:
                    o0 = "password";
                    o0 = ((api.c4.a) arg1).p(o0);
                    if (o0 != null) { block = 11; continue; }
                case 10:
                    o7 = o1;
                    block = 12; continue;
                case 11:
                    o7 = o0;
                case 12:
                    o0 = "filterDnsRequests";
                    o0 = ((api.c4.a) arg1).g(o0);
                    if (o0 == null) { block = 15; continue; }
                case 13:
                    i0 = ((api.java.lang.Boolean) o0).booleanValue();
                case 14:
                    i8 = i0;
                    block = 16; continue;
                case 15:
                    i0 = 1;
                    block = 14; continue;
                case 16:
                    o0 = "trustAnyCertificate";
                    o0 = ((api.c4.a) arg1).g(o0);
                    if (o0 == null) { block = 18; continue; }
                case 17:
                    i0 = ((api.java.lang.Boolean) o0).booleanValue();
                    i9 = i0;
                    block = 19; continue;
                case 18:
                    i9 = i2;
                case 19:
                    o0 = "udpThroughSocks5Enabled";
                    o0 = ((api.c4.a) arg1).g(o0);
                    if (o0 == null) { block = 21; continue; }
                case 20:
                    i0 = ((api.java.lang.Boolean) o0).booleanValue();
                    i10 = i0;
                    block = 22; continue;
                case 21:
                    i10 = i2;
                case 22:
                    o0 = "fakeDnsEnabled";
                    o0 = ((api.c4.a) arg1).g(o0);
                    if (o0 == null) { block = 24; continue; }
                case 23:
                    i0 = ((api.java.lang.Boolean) o0).booleanValue();
                    i11 = i0;
                    block = 25; continue;
                case 24:
                    i11 = i2;
                case 25:
                    o0 = "proxyMode";
                    arg1 = ((api.c4.a) arg1).p(o0);
                    if (arg1 == null) { block = 34; continue; }
                case 26:
                    o0 = api.I0.c$a$a.a;
                    o0 = ((api.java.lang.Iterable) o0).iterator();
                case 27:
                    i1 = ((api.java.util.Iterator) o0).hasNext();
                    if (i1 == 0) { block = 30; continue; }
                case 28:
                    o1 = ((api.java.util.Iterator) o0).next();
                    o2 = o1;
                    o2 = bridge.Runtime.cast(o2, api.com.adguard.corelibs.network.OutboundProxyMode.class);
                    o2 = ((api.java.lang.Enum) o2).name();
                    i2 = api.kotlin.jvm.internal.p.b(o2, arg1);
                    if (i2 == 0) { block = 27; continue; }
                case 29:
                    block = 31; continue;
                case 30:
                    i1 = 0;
                    o1 = null;
                case 31:
                    o1 = bridge.Runtime.cast(o1, api.com.adguard.corelibs.network.OutboundProxyMode.class);
                    if (o1 != null) { block = 33; continue; }
                case 32:
                    block = 34; continue;
                case 33:
                    o5 = o1;
                    block = 35; continue;
                case 34:
                    arg1 = api.com.adguard.corelibs.network.OutboundProxyMode.DIRECT;
                    o5 = arg1;
                case 35:
                    arg1 = api.I0.c$a.$allocate();
                    o2 = arg1;
                    ((api.I0.c$a) o2).$init(o3, i4, o5, o6, o7, i8, i9, i10, i11);
                    return arg1;
            }
        }
    }

    /** e()Z */
    public static int e(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.I0.c$a) self).p;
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
                    i1 = (arg1 instanceof api.I0.c$a ? 1 : 0);
                    i2 = 0;
                    o2 = null;
                    if (i1 != 0) { block = 4; continue; }
                case 3:
                    return i2;
                case 4:
                    arg1 = bridge.Runtime.cast(arg1, api.I0.c$a.class);
                    o1 = ((api.I0.c$a) self).e;
                    o3 = ((api.I0.c$a) arg1).e;
                    i1 = api.kotlin.jvm.internal.p.b(o1, o3);
                    if (i1 != 0) { block = 6; continue; }
                case 5:
                    return i2;
                case 6:
                    i1 = ((api.I0.c$a) self).i;
                    i3 = ((api.I0.c$a) arg1).i;
                    if (i1 == i3) { block = 8; continue; }
                case 7:
                    return i2;
                case 8:
                    o1 = ((api.I0.c$a) self).j;
                    o3 = ((api.I0.c$a) arg1).j;
                    if (o1 == o3) { block = 10; continue; }
                case 9:
                    return i2;
                case 10:
                    o1 = ((api.I0.c$a) self).k;
                    o3 = ((api.I0.c$a) arg1).k;
                    i1 = api.kotlin.jvm.internal.p.b(o1, o3);
                    if (i1 != 0) { block = 12; continue; }
                case 11:
                    return i2;
                case 12:
                    o1 = ((api.I0.c$a) self).l;
                    o3 = ((api.I0.c$a) arg1).l;
                    i1 = api.kotlin.jvm.internal.p.b(o1, o3);
                    if (i1 != 0) { block = 14; continue; }
                case 13:
                    return i2;
                case 14:
                    i1 = ((api.I0.c$a) self).m;
                    i3 = ((api.I0.c$a) arg1).m;
                    if (i1 == i3) { block = 16; continue; }
                case 15:
                    return i2;
                case 16:
                    i1 = ((api.I0.c$a) self).n;
                    i3 = ((api.I0.c$a) arg1).n;
                    if (i1 == i3) { block = 18; continue; }
                case 17:
                    return i2;
                case 18:
                    i1 = ((api.I0.c$a) self).o;
                    i3 = ((api.I0.c$a) arg1).o;
                    if (i1 == i3) { block = 20; continue; }
                case 19:
                    return i2;
                case 20:
                    i1 = ((api.I0.c$a) self).p;
                    iA1 = ((api.I0.c$a) arg1).p;
                    if (i1 == iA1) { block = 22; continue; }
                case 21:
                    return i2;
                case 22:
                    return i0;
            }
        }
    }

    /** f()Z */
    public static int f(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.I0.c$a) self).m;
        return i0;
    }

    /** g()Ljava/lang/String; */
    public static Object g(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.I0.c$a) self).l;
        return o0;
    }

    /** h()Ljava/lang/String; */
    public static Object h(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.I0.c$a) self).e;
        return o0;
    }

    /** hashCode()I */
    public static int $hashCode(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0;
        o0 = ((api.I0.c$a) self).e;
        i0 = ((api.java.lang.String) o0).$hashCode();
        i0 = i0 * 31;
        i1 = ((api.I0.c$a) self).i;
        i1 = api.java.lang.Integer.$hashCode(i1);
        i0 = i0 + i1;
        i0 = i0 * 31;
        o1 = ((api.I0.c$a) self).j;
        i1 = ((api.java.lang.Object) o1).$hashCode();
        i0 = i0 + i1;
        i0 = i0 * 31;
        o1 = ((api.I0.c$a) self).k;
        i1 = ((api.java.lang.String) o1).$hashCode();
        i0 = i0 + i1;
        i0 = i0 * 31;
        o1 = ((api.I0.c$a) self).l;
        i1 = ((api.java.lang.String) o1).$hashCode();
        i0 = i0 + i1;
        i0 = i0 * 31;
        i1 = ((api.I0.c$a) self).m;
        i1 = api.java.lang.Boolean.$hashCode(i1);
        i0 = i0 + i1;
        i0 = i0 * 31;
        i1 = ((api.I0.c$a) self).n;
        i1 = api.java.lang.Boolean.$hashCode(i1);
        i0 = i0 + i1;
        i0 = i0 * 31;
        i1 = ((api.I0.c$a) self).o;
        i1 = api.java.lang.Boolean.$hashCode(i1);
        i0 = i0 + i1;
        i0 = i0 * 31;
        i1 = ((api.I0.c$a) self).p;
        i1 = api.java.lang.Boolean.$hashCode(i1);
        i0 = i0 + i1;
        return i0;
    }

    /** i()Lcom/adguard/corelibs/network/OutboundProxyMode; */
    public static Object i(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.I0.c$a) self).j;
        return o0;
    }

    /** j()I */
    public static int j(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.I0.c$a) self).i;
        return i0;
    }

    /** k()Z */
    public static int k(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.I0.c$a) self).n;
        return i0;
    }

    /** l()Z */
    public static int l(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.I0.c$a) self).o;
        return i0;
    }

    /** m()Ljava/lang/String; */
    public static Object m(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.I0.c$a) self).k;
        return o0;
    }

    /** n(Z)V */
    public static void n(Object self, int arg1) throws Throwable {
        ((api.I0.c$a) self).p = arg1;
        return;
    }

    /** o(Z)V */
    public static void o(Object self, int arg1) throws Throwable {
        ((api.I0.c$a) self).m = arg1;
        return;
    }

    /** p(Ljava/lang/String;)V */
    public static void p(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = "<set-?>";
        api.kotlin.jvm.internal.p.g(arg1, o0);
        ((api.I0.c$a) self).l = arg1;
        return;
    }

    /** q(Ljava/lang/String;)V */
    public static void q(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = "<set-?>";
        api.kotlin.jvm.internal.p.g(arg1, o0);
        ((api.I0.c$a) self).e = arg1;
        return;
    }

    /** r(Lcom/adguard/corelibs/network/OutboundProxyMode;)V */
    public static void r(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = "<set-?>";
        api.kotlin.jvm.internal.p.g(arg1, o0);
        ((api.I0.c$a) self).j = arg1;
        return;
    }

    /** s(I)V */
    public static void s(Object self, int arg1) throws Throwable {
        ((api.I0.c$a) self).i = arg1;
        return;
    }

    /** serialize(Lc4/b;)V */
    public static void serialize(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0;
        o0 = "view";
        api.kotlin.jvm.internal.p.g(arg1, o0);
        o0 = "proxyHost";
        o1 = ((api.I0.c$a) self).e;
        ((api.c4.b) arg1).e(o0, o1);
        i0 = ((api.I0.c$a) self).i;
        o0 = api.java.lang.Integer.valueOf(i0);
        o1 = "proxyPort";
        ((api.c4.b) arg1).j(o1, o0);
        o0 = ((api.I0.c$a) self).j;
        o0 = ((api.java.lang.Enum) o0).name();
        o1 = "proxyMode";
        ((api.c4.b) arg1).e(o1, o0);
        o0 = "username";
        o1 = ((api.I0.c$a) self).k;
        ((api.c4.b) arg1).e(o0, o1);
        o0 = "password";
        o1 = ((api.I0.c$a) self).l;
        ((api.c4.b) arg1).e(o0, o1);
        i0 = ((api.I0.c$a) self).m;
        o0 = api.java.lang.Boolean.valueOf(i0);
        o1 = "filterDnsRequests";
        ((api.c4.b) arg1).o(o1, o0);
        i0 = ((api.I0.c$a) self).n;
        o0 = api.java.lang.Boolean.valueOf(i0);
        o1 = "trustAnyCertificate";
        ((api.c4.b) arg1).o(o1, o0);
        i0 = ((api.I0.c$a) self).o;
        o0 = api.java.lang.Boolean.valueOf(i0);
        o1 = "udpThroughSocks5Enabled";
        ((api.c4.b) arg1).o(o1, o0);
        i0 = ((api.I0.c$a) self).p;
        o0 = api.java.lang.Boolean.valueOf(i0);
        o1 = "fakeDnsEnabled";
        ((api.c4.b) arg1).o(o1, o0);
        return;
    }

    /** t(Z)V */
    public static void t(Object self, int arg1) throws Throwable {
        ((api.I0.c$a) self).n = arg1;
        return;
    }

    /** toString()Ljava/lang/String; */
    public static Object $toString(Object self) throws Throwable {
        Object o0 = null, o2 = null, o3 = null, o4 = null, o9 = null, o10 = null;
        int i1 = 0, i5 = 0, i6 = 0, i7 = 0, i8 = 0;
        o0 = ((api.I0.c$a) self).e;
        i1 = ((api.I0.c$a) self).i;
        o2 = ((api.I0.c$a) self).j;
        o3 = ((api.I0.c$a) self).k;
        o4 = ((api.I0.c$a) self).l;
        i5 = ((api.I0.c$a) self).m;
        i6 = ((api.I0.c$a) self).n;
        i7 = ((api.I0.c$a) self).o;
        i8 = ((api.I0.c$a) self).p;
        o9 = api.java.lang.StringBuilder.$allocate();
        ((api.java.lang.StringBuilder) o9).$init();
        o10 = "Settings(proxyHost=";
        ((api.java.lang.StringBuilder) o9).append(o10);
        ((api.java.lang.StringBuilder) o9).append(o0);
        o0 = ", proxyPort=";
        ((api.java.lang.StringBuilder) o9).append(o0);
        ((api.java.lang.StringBuilder) o9).append(i1);
        o0 = ", proxyMode=";
        ((api.java.lang.StringBuilder) o9).append(o0);
        ((api.java.lang.StringBuilder) o9).append$2(o2);
        o0 = ", username=";
        ((api.java.lang.StringBuilder) o9).append(o0);
        ((api.java.lang.StringBuilder) o9).append(o3);
        o0 = ", password=";
        ((api.java.lang.StringBuilder) o9).append(o0);
        ((api.java.lang.StringBuilder) o9).append(o4);
        o0 = ", filterDnsRequests=";
        ((api.java.lang.StringBuilder) o9).append(o0);
        ((api.java.lang.StringBuilder) o9).append$2(i5);
        o0 = ", trustAnyCertificate=";
        ((api.java.lang.StringBuilder) o9).append(o0);
        ((api.java.lang.StringBuilder) o9).append$2(i6);
        o0 = ", udpThroughSocks5Enabled=";
        ((api.java.lang.StringBuilder) o9).append(o0);
        ((api.java.lang.StringBuilder) o9).append$2(i7);
        o0 = ", fakeDnsEnabled=";
        ((api.java.lang.StringBuilder) o9).append(o0);
        ((api.java.lang.StringBuilder) o9).append$2(i8);
        o0 = ")";
        ((api.java.lang.StringBuilder) o9).append(o0);
        o0 = ((api.java.lang.StringBuilder) o9).$toString();
        return o0;
    }

    /** u(Z)V */
    public static void u(Object self, int arg1) throws Throwable {
        ((api.I0.c$a) self).o = arg1;
        return;
    }

    /** v(Ljava/lang/String;)V */
    public static void v(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = "<set-?>";
        api.kotlin.jvm.internal.p.g(arg1, o0);
        ((api.I0.c$a) self).k = arg1;
        return;
    }
}
