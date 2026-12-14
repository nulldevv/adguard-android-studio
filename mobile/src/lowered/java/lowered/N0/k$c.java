package lowered.N0;

/** N0.k$c */
public final class k$c {
    public String e;
    /** Ljava/util/Date; */
    public Object i;
    public String j;
    /** LL0/a; */
    public Object k;
    public int l;
    public int m;

    /** <init>(Ljava/lang/String;Ljava/util/Date;Ljava/lang/String;LL0/a;II)V */
    public static void initialize(Object self, Object arg1, Object arg2, Object arg3, Object arg4, int arg5, int arg6) throws Throwable {
        ((api.java.lang.Object) self).$init();
        ((api.N0.k$c) self).e = arg1;
        ((api.N0.k$c) self).i = arg2;
        ((api.N0.k$c) self).j = arg3;
        ((api.N0.k$c) self).k = arg4;
        ((api.N0.k$c) self).l = arg5;
        ((api.N0.k$c) self).m = arg6;
        return;
    }

    /** a()Ljava/util/Date; */
    public static Object a(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.N0.k$c) self).i;
        return o0;
    }

    /** b()I */
    public static int b(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.N0.k$c) self).l;
        return i0;
    }

    /** c()Ljava/lang/String; */
    public static Object c(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.N0.k$c) self).e;
        return o0;
    }

    /** d()Ljava/lang/String; */
    public static Object d(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.N0.k$c) self).j;
        return o0;
    }

    /** e()I */
    public static int e(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.N0.k$c) self).m;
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
                    i1 = (arg1 instanceof api.N0.k$c ? 1 : 0);
                    i2 = 0;
                    o2 = null;
                    if (i1 != 0) { block = 4; continue; }
                case 3:
                    return i2;
                case 4:
                    arg1 = bridge.Runtime.cast(arg1, api.N0.k$c.class);
                    o1 = ((api.N0.k$c) self).e;
                    o3 = ((api.N0.k$c) arg1).e;
                    i1 = api.kotlin.jvm.internal.p.b(o1, o3);
                    if (i1 != 0) { block = 6; continue; }
                case 5:
                    return i2;
                case 6:
                    o1 = ((api.N0.k$c) self).i;
                    o3 = ((api.N0.k$c) arg1).i;
                    i1 = api.kotlin.jvm.internal.p.b(o1, o3);
                    if (i1 != 0) { block = 8; continue; }
                case 7:
                    return i2;
                case 8:
                    o1 = ((api.N0.k$c) self).j;
                    o3 = ((api.N0.k$c) arg1).j;
                    i1 = api.kotlin.jvm.internal.p.b(o1, o3);
                    if (i1 != 0) { block = 10; continue; }
                case 9:
                    return i2;
                case 10:
                    o1 = ((api.N0.k$c) self).k;
                    o3 = ((api.N0.k$c) arg1).k;
                    i1 = api.kotlin.jvm.internal.p.b(o1, o3);
                    if (i1 != 0) { block = 12; continue; }
                case 11:
                    return i2;
                case 12:
                    i1 = ((api.N0.k$c) self).l;
                    i3 = ((api.N0.k$c) arg1).l;
                    if (i1 == i3) { block = 14; continue; }
                case 13:
                    return i2;
                case 14:
                    i1 = ((api.N0.k$c) self).m;
                    iA1 = ((api.N0.k$c) arg1).m;
                    if (i1 == iA1) { block = 16; continue; }
                case 15:
                    return i2;
                case 16:
                    return i0;
            }
        }
    }

    /** hashCode()I */
    public static int $hashCode(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.N0.k$c) self).e;
                    i1 = 0;
                    o1 = null;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    i0 = i1;
                    block = 3; continue;
                case 2:
                    i0 = ((api.java.lang.String) o0).$hashCode();
                case 3:
                    i0 = i0 * 31;
                    o2 = ((api.N0.k$c) self).i;
                    if (o2 != null) { block = 5; continue; }
                case 4:
                    i2 = i1;
                    block = 6; continue;
                case 5:
                    i2 = ((api.java.util.Date) o2).$hashCode();
                case 6:
                    i0 = i0 + i2;
                    i0 = i0 * 31;
                    o2 = ((api.N0.k$c) self).j;
                    if (o2 != null) { block = 8; continue; }
                case 7:
                    i2 = i1;
                    block = 9; continue;
                case 8:
                    i2 = ((api.java.lang.String) o2).$hashCode();
                case 9:
                    i0 = i0 + i2;
                    i0 = i0 * 31;
                    o2 = ((api.N0.k$c) self).k;
                    if (o2 != null) { block = 11; continue; }
                case 10:
                    block = 12; continue;
                case 11:
                    i1 = ((api.L0.a) o2).$hashCode();
                case 12:
                    i0 = i0 + i1;
                    i0 = i0 * 31;
                    i1 = ((api.N0.k$c) self).l;
                    i1 = api.java.lang.Integer.$hashCode(i1);
                    i0 = i0 + i1;
                    i0 = i0 * 31;
                    i1 = ((api.N0.k$c) self).m;
                    i1 = api.java.lang.Integer.$hashCode(i1);
                    i0 = i0 + i1;
                    return i0;
            }
        }
    }

    /** serialize(Lc4/b;)V */
    public static void serialize(Object self, Object arg1) throws Throwable {
        api.N0.k$h.a(self, arg1);
        return;
    }

    /** toString()Ljava/lang/String; */
    public static Object $toString(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o6 = null, o7 = null;
        int i4 = 0, i5 = 0;
        o0 = ((api.N0.k$c) self).e;
        o1 = ((api.N0.k$c) self).i;
        o2 = ((api.N0.k$c) self).j;
        o3 = ((api.N0.k$c) self).k;
        i4 = ((api.N0.k$c) self).l;
        i5 = ((api.N0.k$c) self).m;
        o6 = api.java.lang.StringBuilder.$allocate();
        ((api.java.lang.StringBuilder) o6).$init();
        o7 = "BlockedTrial(licenseKey=";
        ((api.java.lang.StringBuilder) o6).append(o7);
        ((api.java.lang.StringBuilder) o6).append(o0);
        o0 = ", expirationDate=";
        ((api.java.lang.StringBuilder) o6).append(o0);
        ((api.java.lang.StringBuilder) o6).append$2(o1);
        o0 = ", licenseKeyOwner=";
        ((api.java.lang.StringBuilder) o6).append(o0);
        ((api.java.lang.StringBuilder) o6).append(o2);
        o0 = ", extTrialInfo=";
        ((api.java.lang.StringBuilder) o6).append(o0);
        ((api.java.lang.StringBuilder) o6).append$2(o3);
        o0 = ", licenseDevicesCount=";
        ((api.java.lang.StringBuilder) o6).append(o0);
        ((api.java.lang.StringBuilder) o6).append(i4);
        o0 = ", licenseMaxDevicesCount=";
        ((api.java.lang.StringBuilder) o6).append(o0);
        ((api.java.lang.StringBuilder) o6).append(i5);
        o0 = ")";
        ((api.java.lang.StringBuilder) o6).append(o0);
        o0 = ((api.java.lang.StringBuilder) o6).$toString();
        return o0;
    }
}
