package lowered.S2;

/** S2.a$a */
public final class a$a {
    /** Lcom/adguard/android/management/https/HttpsFilteringMode; */
    public Object a;
    /** Ljava/util/List; */
    public Object b;
    /** Ljava/util/List; */
    public Object c;
    public boolean d;
    public boolean e;
    /** LX4/a; */
    public Object f;

    /** <init>(Lcom/adguard/android/management/https/HttpsFilteringMode;Ljava/util/List;Ljava/util/List;ZZLX4/a;)V */
    public static void initialize(Object self, Object arg1, Object arg2, Object arg3, int arg4, int arg5, Object arg6) throws Throwable {
        Object o0 = null;
        o0 = "exclusionsMode";
        api.kotlin.jvm.internal.p.g(arg1, o0);
        o0 = "rulesList";
        api.kotlin.jvm.internal.p.g(arg2, o0);
        o0 = "customRulesList";
        api.kotlin.jvm.internal.p.g(arg3, o0);
        o0 = "colorStrategy";
        api.kotlin.jvm.internal.p.g(arg6, o0);
        ((api.java.lang.Object) self).$init();
        ((api.S2.a$a) self).a = arg1;
        ((api.S2.a$a) self).b = arg2;
        ((api.S2.a$a) self).c = arg3;
        ((api.S2.a$a) self).d = arg4;
        ((api.S2.a$a) self).e = arg5;
        ((api.S2.a$a) self).f = arg6;
        return;
    }

    /** <init>(Lcom/adguard/android/management/https/HttpsFilteringMode;Ljava/util/List;Ljava/util/List;ZZLX4/a;ILkotlin/jvm/internal/h;)V */
    public static void initialize$2(Object self, Object arg1, Object arg2, Object arg3, int arg4, int arg5, Object arg6, int arg7, Object arg8) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o6 = null;
        int i4 = 0, i5 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg7 = arg7 & 4;
                    if (arg7 == 0) { block = 2; continue; }
                case 1:
                    arg3 = api.f7.q.m();
                case 2:
                    o3 = arg3;
                    o0 = self;
                    o1 = arg1;
                    o2 = arg2;
                    i4 = arg4;
                    i5 = arg5;
                    o6 = arg6;
                    ((api.S2.a$a) o0).$init(o1, o2, o3, i4, i5, o6);
                    return;
            }
        }
    }

    /** a()LX4/a; */
    public static Object a(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.S2.a$a) self).f;
        return o0;
    }

    /** b()Ljava/util/List; */
    public static Object b(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.S2.a$a) self).c;
        return o0;
    }

    /** c()Lcom/adguard/android/management/https/HttpsFilteringMode; */
    public static Object c(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.S2.a$a) self).a;
        return o0;
    }

    /** d()Z */
    public static int d(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.S2.a$a) self).e;
        return i0;
    }

    /** e()Z */
    public static int e(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.S2.a$a) self).d;
        return i0;
    }

    /** equals(Ljava/lang/Object;)Z */
    public static int $equals(Object self, Object arg1) throws Throwable {
        Object o1 = null, o2 = null, o3 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 1;
                    if (self != arg1) { block = 2; continue; }
                case 1:
                    return i0;
                case 2:
                    i1 = (arg1 instanceof api.S2.a$a ? 1 : 0);
                    i2 = 0;
                    o2 = null;
                    if (i1 != 0) { block = 4; continue; }
                case 3:
                    return i2;
                case 4:
                    arg1 = bridge.Runtime.cast(arg1, api.S2.a$a.class);
                    o1 = ((api.S2.a$a) self).a;
                    o3 = ((api.S2.a$a) arg1).a;
                    if (o1 == o3) { block = 6; continue; }
                case 5:
                    return i2;
                case 6:
                    o1 = ((api.S2.a$a) self).b;
                    o3 = ((api.S2.a$a) arg1).b;
                    i1 = api.kotlin.jvm.internal.p.b(o1, o3);
                    if (i1 != 0) { block = 8; continue; }
                case 7:
                    return i2;
                case 8:
                    o1 = ((api.S2.a$a) self).c;
                    o3 = ((api.S2.a$a) arg1).c;
                    i1 = api.kotlin.jvm.internal.p.b(o1, o3);
                    if (i1 != 0) { block = 10; continue; }
                case 9:
                    return i2;
                case 10:
                    i1 = ((api.S2.a$a) self).d;
                    i3 = ((api.S2.a$a) arg1).d;
                    if (i1 == i3) { block = 12; continue; }
                case 11:
                    return i2;
                case 12:
                    i1 = ((api.S2.a$a) self).e;
                    i3 = ((api.S2.a$a) arg1).e;
                    if (i1 == i3) { block = 14; continue; }
                case 13:
                    return i2;
                case 14:
                    o1 = ((api.S2.a$a) self).f;
                    arg1 = ((api.S2.a$a) arg1).f;
                    if (o1 == arg1) { block = 16; continue; }
                case 15:
                    return i2;
                case 16:
                    return i0;
            }
        }
    }

    /** f()Ljava/util/List; */
    public static Object f(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.S2.a$a) self).b;
        return o0;
    }

    /** hashCode()I */
    public static int $hashCode(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0;
        o0 = ((api.S2.a$a) self).a;
        i0 = ((api.java.lang.Object) o0).$hashCode();
        i0 = i0 * 31;
        o1 = ((api.S2.a$a) self).b;
        i1 = ((api.java.lang.Object) o1).$hashCode();
        i0 = i0 + i1;
        i0 = i0 * 31;
        o1 = ((api.S2.a$a) self).c;
        i1 = ((api.java.lang.Object) o1).$hashCode();
        i0 = i0 + i1;
        i0 = i0 * 31;
        i1 = ((api.S2.a$a) self).d;
        i1 = api.java.lang.Boolean.$hashCode(i1);
        i0 = i0 + i1;
        i0 = i0 * 31;
        i1 = ((api.S2.a$a) self).e;
        i1 = api.java.lang.Boolean.$hashCode(i1);
        i0 = i0 + i1;
        i0 = i0 * 31;
        o1 = ((api.S2.a$a) self).f;
        i1 = ((api.java.lang.Object) o1).$hashCode();
        i0 = i0 + i1;
        return i0;
    }

    /** toString()Ljava/lang/String; */
    public static Object $toString(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o5 = null, o6 = null, o7 = null;
        int i3 = 0, i4 = 0;
        o0 = ((api.S2.a$a) self).a;
        o1 = ((api.S2.a$a) self).b;
        o2 = ((api.S2.a$a) self).c;
        i3 = ((api.S2.a$a) self).d;
        i4 = ((api.S2.a$a) self).e;
        o5 = ((api.S2.a$a) self).f;
        o6 = api.java.lang.StringBuilder.$allocate();
        ((api.java.lang.StringBuilder) o6).$init();
        o7 = "Configuration(exclusionsMode=";
        ((api.java.lang.StringBuilder) o6).append(o7);
        ((api.java.lang.StringBuilder) o6).append$2(o0);
        o0 = ", rulesList=";
        ((api.java.lang.StringBuilder) o6).append(o0);
        ((api.java.lang.StringBuilder) o6).append$2(o1);
        o0 = ", customRulesList=";
        ((api.java.lang.StringBuilder) o6).append(o0);
        ((api.java.lang.StringBuilder) o6).append$2(o2);
        o0 = ", httpsFilteringEnabled=";
        ((api.java.lang.StringBuilder) o6).append(o0);
        ((api.java.lang.StringBuilder) o6).append$2(i3);
        o0 = ", httpsCertificateInstalled=";
        ((api.java.lang.StringBuilder) o6).append(o0);
        ((api.java.lang.StringBuilder) o6).append$2(i4);
        o0 = ", colorStrategy=";
        ((api.java.lang.StringBuilder) o6).append(o0);
        ((api.java.lang.StringBuilder) o6).append$2(o5);
        o0 = ")";
        ((api.java.lang.StringBuilder) o6).append(o0);
        o0 = ((api.java.lang.StringBuilder) o6).$toString();
        return o0;
    }
}
