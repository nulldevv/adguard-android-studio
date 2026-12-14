package lowered.L1;

/** L1.y$b */
public final class y$b {
    /** LL1/y$b$a; */
    public static Object q;
    public String e;
    public int i;
    /** LL1/x; */
    public Object j;
    public String k;
    public String l;
    public boolean m;
    public boolean n;
    public boolean o;
    public boolean p;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = api.L1.y$b$a.$allocate();
        i1 = 0;
        o1 = null;
        ((api.L1.y$b$a) o0).$init(o1);
        api.L1.y$b.q = o0;
        return;
    }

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
        ((api.L1.y$b) o0).$init(o1, i2, o3, o4, o5, i6, i7, i8, i9, i10, o11);
        return;
    }

    /** <init>(Ljava/lang/String;ILL1/x;Ljava/lang/String;Ljava/lang/String;ZZZZ)V */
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
        ((api.L1.y$b) self).e = arg1;
        ((api.L1.y$b) self).i = arg2;
        ((api.L1.y$b) self).j = arg3;
        ((api.L1.y$b) self).k = arg4;
        ((api.L1.y$b) self).l = arg5;
        ((api.L1.y$b) self).m = arg6;
        ((api.L1.y$b) self).n = arg7;
        ((api.L1.y$b) self).o = arg8;
        ((api.L1.y$b) self).p = arg9;
        return;
    }

    /** <init>(Ljava/lang/String;ILL1/x;Ljava/lang/String;Ljava/lang/String;ZZZZILkotlin/jvm/internal/h;)V */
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
                    o5 = api.L1.x.DIRECT;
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
                    ((api.L1.y$b) arg1).$init(oA2, iA3, arg4, arg5, oA6, arg7, arg8, arg9, arg10);
                    return;
            }
        }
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
                    i1 = (arg1 instanceof api.L1.y$b ? 1 : 0);
                    i2 = 0;
                    o2 = null;
                    if (i1 != 0) { block = 4; continue; }
                case 3:
                    return i2;
                case 4:
                    arg1 = bridge.Runtime.cast(arg1, api.L1.y$b.class);
                    o1 = ((api.L1.y$b) self).e;
                    o3 = ((api.L1.y$b) arg1).e;
                    i1 = api.kotlin.jvm.internal.p.b(o1, o3);
                    if (i1 != 0) { block = 6; continue; }
                case 5:
                    return i2;
                case 6:
                    i1 = ((api.L1.y$b) self).i;
                    i3 = ((api.L1.y$b) arg1).i;
                    if (i1 == i3) { block = 8; continue; }
                case 7:
                    return i2;
                case 8:
                    o1 = ((api.L1.y$b) self).j;
                    o3 = ((api.L1.y$b) arg1).j;
                    if (o1 == o3) { block = 10; continue; }
                case 9:
                    return i2;
                case 10:
                    o1 = ((api.L1.y$b) self).k;
                    o3 = ((api.L1.y$b) arg1).k;
                    i1 = api.kotlin.jvm.internal.p.b(o1, o3);
                    if (i1 != 0) { block = 12; continue; }
                case 11:
                    return i2;
                case 12:
                    o1 = ((api.L1.y$b) self).l;
                    o3 = ((api.L1.y$b) arg1).l;
                    i1 = api.kotlin.jvm.internal.p.b(o1, o3);
                    if (i1 != 0) { block = 14; continue; }
                case 13:
                    return i2;
                case 14:
                    i1 = ((api.L1.y$b) self).m;
                    i3 = ((api.L1.y$b) arg1).m;
                    if (i1 == i3) { block = 16; continue; }
                case 15:
                    return i2;
                case 16:
                    i1 = ((api.L1.y$b) self).n;
                    i3 = ((api.L1.y$b) arg1).n;
                    if (i1 == i3) { block = 18; continue; }
                case 17:
                    return i2;
                case 18:
                    i1 = ((api.L1.y$b) self).o;
                    i3 = ((api.L1.y$b) arg1).o;
                    if (i1 == i3) { block = 20; continue; }
                case 19:
                    return i2;
                case 20:
                    i1 = ((api.L1.y$b) self).p;
                    iA1 = ((api.L1.y$b) arg1).p;
                    if (i1 == iA1) { block = 22; continue; }
                case 21:
                    return i2;
                case 22:
                    return i0;
            }
        }
    }

    /** hashCode()I */
    public static int $hashCode(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0;
        o0 = ((api.L1.y$b) self).e;
        i0 = ((api.java.lang.String) o0).$hashCode();
        i0 = i0 * 31;
        i1 = ((api.L1.y$b) self).i;
        i1 = api.java.lang.Integer.$hashCode(i1);
        i0 = i0 + i1;
        i0 = i0 * 31;
        o1 = ((api.L1.y$b) self).j;
        i1 = ((api.java.lang.Object) o1).$hashCode();
        i0 = i0 + i1;
        i0 = i0 * 31;
        o1 = ((api.L1.y$b) self).k;
        i1 = ((api.java.lang.String) o1).$hashCode();
        i0 = i0 + i1;
        i0 = i0 * 31;
        o1 = ((api.L1.y$b) self).l;
        i1 = ((api.java.lang.String) o1).$hashCode();
        i0 = i0 + i1;
        i0 = i0 * 31;
        i1 = ((api.L1.y$b) self).m;
        i1 = api.java.lang.Boolean.$hashCode(i1);
        i0 = i0 + i1;
        i0 = i0 * 31;
        i1 = ((api.L1.y$b) self).n;
        i1 = api.java.lang.Boolean.$hashCode(i1);
        i0 = i0 + i1;
        i0 = i0 * 31;
        i1 = ((api.L1.y$b) self).o;
        i1 = api.java.lang.Boolean.$hashCode(i1);
        i0 = i0 + i1;
        i0 = i0 * 31;
        i1 = ((api.L1.y$b) self).p;
        i1 = api.java.lang.Boolean.$hashCode(i1);
        i0 = i0 + i1;
        return i0;
    }

    /** serialize(Lc4/b;)V */
    public static void serialize(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0;
        o0 = "view";
        api.kotlin.jvm.internal.p.g(arg1, o0);
        o0 = "proxyHost";
        o1 = ((api.L1.y$b) self).e;
        ((api.c4.b) arg1).e(o0, o1);
        i0 = ((api.L1.y$b) self).i;
        o0 = api.java.lang.Integer.valueOf(i0);
        o1 = "proxyPort";
        ((api.c4.b) arg1).j(o1, o0);
        o0 = ((api.L1.y$b) self).j;
        o0 = ((api.java.lang.Enum) o0).name();
        o1 = "proxyMode";
        ((api.c4.b) arg1).e(o1, o0);
        o0 = "username";
        o1 = ((api.L1.y$b) self).k;
        ((api.c4.b) arg1).e(o0, o1);
        o0 = "password";
        o1 = ((api.L1.y$b) self).l;
        ((api.c4.b) arg1).e(o0, o1);
        i0 = ((api.L1.y$b) self).m;
        o0 = api.java.lang.Boolean.valueOf(i0);
        o1 = "filterDnsRequests";
        ((api.c4.b) arg1).o(o1, o0);
        i0 = ((api.L1.y$b) self).n;
        o0 = api.java.lang.Boolean.valueOf(i0);
        o1 = "trustAnyCertificate";
        ((api.c4.b) arg1).o(o1, o0);
        i0 = ((api.L1.y$b) self).o;
        o0 = api.java.lang.Boolean.valueOf(i0);
        o1 = "udpThroughSocks5Enabled";
        ((api.c4.b) arg1).o(o1, o0);
        i0 = ((api.L1.y$b) self).p;
        o0 = api.java.lang.Boolean.valueOf(i0);
        o1 = "fakeDnsEnabled";
        ((api.c4.b) arg1).o(o1, o0);
        return;
    }

    /** toString()Ljava/lang/String; */
    public static Object $toString(Object self) throws Throwable {
        Object o0 = null, o2 = null, o3 = null, o4 = null, o9 = null, o10 = null;
        int i1 = 0, i5 = 0, i6 = 0, i7 = 0, i8 = 0;
        o0 = ((api.L1.y$b) self).e;
        i1 = ((api.L1.y$b) self).i;
        o2 = ((api.L1.y$b) self).j;
        o3 = ((api.L1.y$b) self).k;
        o4 = ((api.L1.y$b) self).l;
        i5 = ((api.L1.y$b) self).m;
        i6 = ((api.L1.y$b) self).n;
        i7 = ((api.L1.y$b) self).o;
        i8 = ((api.L1.y$b) self).p;
        o9 = api.java.lang.StringBuilder.$allocate();
        ((api.java.lang.StringBuilder) o9).$init();
        o10 = "Settings_3707ec4543(proxyHost=";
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
}
