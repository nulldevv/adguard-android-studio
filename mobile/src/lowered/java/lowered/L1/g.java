package lowered.L1;

/** L1.g */
public final class g {
    /** LL1/g$a; */
    public static Object t;
    public int e;
    public int i;
    public String j;
    public String k;
    public String l;
    /** LL1/k; */
    public Object m;
    public String n;
    public String o;
    /** Ljava/util/List; */
    public Object p;
    /** Ljava/util/Date; */
    public Object q;
    /** Ljava/lang/Boolean; */
    public Object r;
    /** Ljava/lang/Integer; */
    public Object s;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = api.L1.g$a.$allocate();
        i1 = 0;
        o1 = null;
        ((api.L1.g$a) o0).$init(o1);
        api.L1.g.t = o0;
        return;
    }

    /** <init>(IILjava/lang/String;Ljava/lang/String;Ljava/lang/String;LL1/k;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/util/Date;Ljava/lang/Boolean;Ljava/lang/Integer;)V */
    public static void initialize(Object self, int arg1, int arg2, Object arg3, Object arg4, Object arg5, Object arg6, Object arg7, Object arg8, Object arg9, Object arg10, Object arg11, Object arg12) throws Throwable {
        Object o0 = null;
        o0 = "version";
        api.kotlin.jvm.internal.p.g(arg5, o0);
        o0 = "homepage";
        api.kotlin.jvm.internal.p.g(arg8, o0);
        o0 = "tags";
        api.kotlin.jvm.internal.p.g(arg9, o0);
        ((api.java.lang.Object) self).$init();
        ((api.L1.g) self).e = arg1;
        ((api.L1.g) self).i = arg2;
        ((api.L1.g) self).j = arg3;
        ((api.L1.g) self).k = arg4;
        ((api.L1.g) self).l = arg5;
        ((api.L1.g) self).m = arg6;
        ((api.L1.g) self).n = arg7;
        ((api.L1.g) self).o = arg8;
        ((api.L1.g) self).p = arg9;
        ((api.L1.g) self).q = arg10;
        ((api.L1.g) self).r = arg11;
        ((api.L1.g) self).s = arg12;
        return;
    }

    /** a()Ljava/lang/String; */
    public static Object a(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.L1.g) self).k;
        return o0;
    }

    /** b()I */
    public static int b(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.L1.g) self).i;
        return i0;
    }

    /** c()Ljava/lang/Boolean; */
    public static Object c(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.L1.g) self).r;
        return o0;
    }

    /** d()LL1/k; */
    public static Object d(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.L1.g) self).m;
        return o0;
    }

    /** e()Ljava/lang/String; */
    public static Object e(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.L1.g) self).o;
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
                    i1 = (arg1 instanceof api.L1.g ? 1 : 0);
                    i2 = 0;
                    o2 = null;
                    if (i1 != 0) { block = 4; continue; }
                case 3:
                    return i2;
                case 4:
                    arg1 = bridge.Runtime.cast(arg1, api.L1.g.class);
                    i1 = ((api.L1.g) self).e;
                    i3 = ((api.L1.g) arg1).e;
                    if (i1 == i3) { block = 6; continue; }
                case 5:
                    return i2;
                case 6:
                    i1 = ((api.L1.g) self).i;
                    i3 = ((api.L1.g) arg1).i;
                    if (i1 == i3) { block = 8; continue; }
                case 7:
                    return i2;
                case 8:
                    o1 = ((api.L1.g) self).j;
                    o3 = ((api.L1.g) arg1).j;
                    i1 = api.kotlin.jvm.internal.p.b(o1, o3);
                    if (i1 != 0) { block = 10; continue; }
                case 9:
                    return i2;
                case 10:
                    o1 = ((api.L1.g) self).k;
                    o3 = ((api.L1.g) arg1).k;
                    i1 = api.kotlin.jvm.internal.p.b(o1, o3);
                    if (i1 != 0) { block = 12; continue; }
                case 11:
                    return i2;
                case 12:
                    o1 = ((api.L1.g) self).l;
                    o3 = ((api.L1.g) arg1).l;
                    i1 = api.kotlin.jvm.internal.p.b(o1, o3);
                    if (i1 != 0) { block = 14; continue; }
                case 13:
                    return i2;
                case 14:
                    o1 = ((api.L1.g) self).m;
                    o3 = ((api.L1.g) arg1).m;
                    if (o1 == o3) { block = 16; continue; }
                case 15:
                    return i2;
                case 16:
                    o1 = ((api.L1.g) self).n;
                    o3 = ((api.L1.g) arg1).n;
                    i1 = api.kotlin.jvm.internal.p.b(o1, o3);
                    if (i1 != 0) { block = 18; continue; }
                case 17:
                    return i2;
                case 18:
                    o1 = ((api.L1.g) self).o;
                    o3 = ((api.L1.g) arg1).o;
                    i1 = api.kotlin.jvm.internal.p.b(o1, o3);
                    if (i1 != 0) { block = 20; continue; }
                case 19:
                    return i2;
                case 20:
                    o1 = ((api.L1.g) self).p;
                    o3 = ((api.L1.g) arg1).p;
                    i1 = api.kotlin.jvm.internal.p.b(o1, o3);
                    if (i1 != 0) { block = 22; continue; }
                case 21:
                    return i2;
                case 22:
                    o1 = ((api.L1.g) self).q;
                    o3 = ((api.L1.g) arg1).q;
                    i1 = api.kotlin.jvm.internal.p.b(o1, o3);
                    if (i1 != 0) { block = 24; continue; }
                case 23:
                    return i2;
                case 24:
                    o1 = ((api.L1.g) self).r;
                    o3 = ((api.L1.g) arg1).r;
                    i1 = api.kotlin.jvm.internal.p.b(o1, o3);
                    if (i1 != 0) { block = 26; continue; }
                case 25:
                    return i2;
                case 26:
                    o1 = ((api.L1.g) self).s;
                    arg1 = ((api.L1.g) arg1).s;
                    iA1 = api.kotlin.jvm.internal.p.b(o1, arg1);
                    if (iA1 != 0) { block = 28; continue; }
                case 27:
                    return i2;
                case 28:
                    return i0;
            }
        }
    }

    /** f()I */
    public static int f(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.L1.g) self).e;
        return i0;
    }

    /** g()Ljava/util/Date; */
    public static Object g(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.L1.g) self).q;
        return o0;
    }

    /** h()Ljava/lang/String; */
    public static Object h(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.L1.g) self).j;
        return o0;
    }

    /** hashCode()I */
    public static int $hashCode(Object self) throws Throwable {
        Object o1 = null, o2 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.L1.g) self).e;
                    i0 = api.java.lang.Integer.$hashCode(i0);
                    i0 = i0 * 31;
                    i1 = ((api.L1.g) self).i;
                    i1 = api.java.lang.Integer.$hashCode(i1);
                    i0 = i0 + i1;
                    i0 = i0 * 31;
                    o1 = ((api.L1.g) self).j;
                    i2 = 0;
                    o2 = null;
                    if (o1 != null) { block = 2; continue; }
                case 1:
                    i1 = i2;
                    block = 3; continue;
                case 2:
                    i1 = ((api.java.lang.String) o1).$hashCode();
                case 3:
                    i0 = i0 + i1;
                    i0 = i0 * 31;
                    o1 = ((api.L1.g) self).k;
                    if (o1 != null) { block = 5; continue; }
                case 4:
                    i1 = i2;
                    block = 6; continue;
                case 5:
                    i1 = ((api.java.lang.String) o1).$hashCode();
                case 6:
                    i0 = i0 + i1;
                    i0 = i0 * 31;
                    o1 = ((api.L1.g) self).l;
                    i1 = ((api.java.lang.String) o1).$hashCode();
                    i0 = i0 + i1;
                    i0 = i0 * 31;
                    o1 = ((api.L1.g) self).m;
                    if (o1 != null) { block = 8; continue; }
                case 7:
                    i1 = i2;
                    block = 9; continue;
                case 8:
                    i1 = ((api.java.lang.Object) o1).$hashCode();
                case 9:
                    i0 = i0 + i1;
                    i0 = i0 * 31;
                    o1 = ((api.L1.g) self).n;
                    if (o1 != null) { block = 11; continue; }
                case 10:
                    i1 = i2;
                    block = 12; continue;
                case 11:
                    i1 = ((api.java.lang.String) o1).$hashCode();
                case 12:
                    i0 = i0 + i1;
                    i0 = i0 * 31;
                    o1 = ((api.L1.g) self).o;
                    i1 = ((api.java.lang.String) o1).$hashCode();
                    i0 = i0 + i1;
                    i0 = i0 * 31;
                    o1 = ((api.L1.g) self).p;
                    i1 = ((api.java.lang.Object) o1).$hashCode();
                    i0 = i0 + i1;
                    i0 = i0 * 31;
                    o1 = ((api.L1.g) self).q;
                    if (o1 != null) { block = 14; continue; }
                case 13:
                    i1 = i2;
                    block = 15; continue;
                case 14:
                    i1 = ((api.java.util.Date) o1).$hashCode();
                case 15:
                    i0 = i0 + i1;
                    i0 = i0 * 31;
                    o1 = ((api.L1.g) self).r;
                    if (o1 != null) { block = 17; continue; }
                case 16:
                    i1 = i2;
                    block = 18; continue;
                case 17:
                    i1 = ((api.java.lang.Object) o1).$hashCode();
                case 18:
                    i0 = i0 + i1;
                    i0 = i0 * 31;
                    o1 = ((api.L1.g) self).s;
                    if (o1 != null) { block = 20; continue; }
                case 19:
                    block = 21; continue;
                case 20:
                    i2 = ((api.java.lang.Object) o1).$hashCode();
                case 21:
                    i0 = i0 + i2;
                    return i0;
            }
        }
    }

    /** i()Ljava/lang/Integer; */
    public static Object i(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.L1.g) self).s;
        return o0;
    }

    /** j()Ljava/lang/String; */
    public static Object j(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.L1.g) self).n;
        return o0;
    }

    /** k()Ljava/util/List; */
    public static Object k(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.L1.g) self).p;
        return o0;
    }

    /** l()Ljava/lang/String; */
    public static Object l(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.L1.g) self).l;
        return o0;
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
                    i0 = ((api.L1.g) self).e;
                    o0 = api.java.lang.Integer.valueOf(i0);
                    o1 = "id";
                    ((api.c4.b) arg1).j(o1, o0);
                    i0 = ((api.L1.g) self).i;
                    o0 = api.java.lang.Integer.valueOf(i0);
                    o1 = "displayOrder";
                    ((api.c4.b) arg1).j(o1, o0);
                    o0 = "name";
                    o1 = ((api.L1.g) self).j;
                    ((api.c4.b) arg1).e(o0, o1);
                    o0 = "description";
                    o1 = ((api.L1.g) self).k;
                    ((api.c4.b) arg1).e(o0, o1);
                    o0 = "version";
                    o1 = ((api.L1.g) self).l;
                    ((api.c4.b) arg1).e(o0, o1);
                    o0 = "subscriptionUrl";
                    o1 = ((api.L1.g) self).n;
                    ((api.c4.b) arg1).e(o0, o1);
                    o0 = "homepage";
                    o1 = ((api.L1.g) self).o;
                    ((api.c4.b) arg1).e(o0, o1);
                    o0 = "tags";
                    o1 = ((api.L1.g) self).p;
                    ((api.c4.b) arg1).p(o0, o1);
                    o0 = "enabled";
                    o1 = ((api.L1.g) self).r;
                    ((api.c4.b) arg1).o(o0, o1);
                    o0 = "rulesCount";
                    o1 = ((api.L1.g) self).s;
                    ((api.c4.b) arg1).j(o0, o1);
                    o0 = ((api.L1.g) self).m;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    o1 = "group";
                    o0 = ((api.L1.k) o0).toJsonString();
                    ((api.c4.b) arg1).e(o1, o0);
                case 2:
                    o0 = ((api.L1.g) self).q;
                    if (o0 == null) { block = 4; continue; }
                case 3:
                    l0 = ((api.java.util.Date) o0).getTime();
                    o0 = api.java.lang.Long.valueOf(l0);
                    o1 = "lastTimeDownloaded";
                    ((api.c4.b) arg1).f(o1, o0);
                case 4:
                    return;
            }
        }
    }

    /** toString()Ljava/lang/String; */
    public static Object $toString(Object self) throws Throwable {
        Object o0 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null, o10 = null, o11 = null, o12 = null, o13 = null;
        int i0 = 0, i1 = 0;
        i0 = ((api.L1.g) self).e;
        i1 = ((api.L1.g) self).i;
        o2 = ((api.L1.g) self).j;
        o3 = ((api.L1.g) self).k;
        o4 = ((api.L1.g) self).l;
        o5 = ((api.L1.g) self).m;
        o6 = ((api.L1.g) self).n;
        o7 = ((api.L1.g) self).o;
        o8 = ((api.L1.g) self).p;
        o9 = ((api.L1.g) self).q;
        o10 = ((api.L1.g) self).r;
        o11 = ((api.L1.g) self).s;
        o12 = api.java.lang.StringBuilder.$allocate();
        ((api.java.lang.StringBuilder) o12).$init();
        o13 = "DnsFilterMetaJsonDto_N93_3707ec4543(id=";
        ((api.java.lang.StringBuilder) o12).append(o13);
        ((api.java.lang.StringBuilder) o12).append(i0);
        o0 = ", displayOrder=";
        ((api.java.lang.StringBuilder) o12).append(o0);
        ((api.java.lang.StringBuilder) o12).append(i1);
        o0 = ", name=";
        ((api.java.lang.StringBuilder) o12).append(o0);
        ((api.java.lang.StringBuilder) o12).append(o2);
        o0 = ", description=";
        ((api.java.lang.StringBuilder) o12).append(o0);
        ((api.java.lang.StringBuilder) o12).append(o3);
        o0 = ", version=";
        ((api.java.lang.StringBuilder) o12).append(o0);
        ((api.java.lang.StringBuilder) o12).append(o4);
        o0 = ", group=";
        ((api.java.lang.StringBuilder) o12).append(o0);
        ((api.java.lang.StringBuilder) o12).append$2(o5);
        o0 = ", subscriptionUrl=";
        ((api.java.lang.StringBuilder) o12).append(o0);
        ((api.java.lang.StringBuilder) o12).append(o6);
        o0 = ", homepage=";
        ((api.java.lang.StringBuilder) o12).append(o0);
        ((api.java.lang.StringBuilder) o12).append(o7);
        o0 = ", tags=";
        ((api.java.lang.StringBuilder) o12).append(o0);
        ((api.java.lang.StringBuilder) o12).append$2(o8);
        o0 = ", lastTimeDownloaded=";
        ((api.java.lang.StringBuilder) o12).append(o0);
        ((api.java.lang.StringBuilder) o12).append$2(o9);
        o0 = ", enabled=";
        ((api.java.lang.StringBuilder) o12).append(o0);
        ((api.java.lang.StringBuilder) o12).append$2(o10);
        o0 = ", rulesCount=";
        ((api.java.lang.StringBuilder) o12).append(o0);
        ((api.java.lang.StringBuilder) o12).append$2(o11);
        o0 = ")";
        ((api.java.lang.StringBuilder) o12).append(o0);
        o0 = ((api.java.lang.StringBuilder) o12).$toString();
        return o0;
    }
}
