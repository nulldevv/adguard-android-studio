package lowered.I2;

/** I2.U$b */
public final class U$b {
    public boolean a;
    public boolean b;
    /** Le3/d; */
    public Object c;
    /** Lcom/adguard/android/storage/UpdateChannel; */
    public Object d;
    /** Ljava/util/List; */
    public Object e;
    public boolean f;
    public boolean g;
    public boolean h;
    public boolean i;
    public String j;
    public String k;

    /** <init>(ZZLe3/d;Lcom/adguard/android/storage/UpdateChannel;Ljava/util/List;ZZZZLjava/lang/String;Ljava/lang/String;)V */
    public static void initialize(Object self, int arg1, int arg2, Object arg3, Object arg4, Object arg5, int arg6, int arg7, int arg8, int arg9, Object arg10, Object arg11) throws Throwable {
        Object o0 = null;
        o0 = "integrationInfo";
        api.kotlin.jvm.internal.p.g(arg3, o0);
        o0 = "updateChannel";
        api.kotlin.jvm.internal.p.g(arg4, o0);
        o0 = "annoyanceFiltersWithoutConsent";
        api.kotlin.jvm.internal.p.g(arg5, o0);
        o0 = "privacyUrl";
        api.kotlin.jvm.internal.p.g(arg10, o0);
        o0 = "filterPolicy";
        api.kotlin.jvm.internal.p.g(arg11, o0);
        ((api.java.lang.Object) self).$init();
        ((api.I2.U$b) self).a = arg1;
        ((api.I2.U$b) self).b = arg2;
        ((api.I2.U$b) self).c = arg3;
        ((api.I2.U$b) self).d = arg4;
        ((api.I2.U$b) self).e = arg5;
        ((api.I2.U$b) self).f = arg6;
        ((api.I2.U$b) self).g = arg7;
        ((api.I2.U$b) self).h = arg8;
        ((api.I2.U$b) self).i = arg9;
        ((api.I2.U$b) self).j = arg10;
        ((api.I2.U$b) self).k = arg11;
        return;
    }

    /** a()Z */
    public static int a(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.I2.U$b) self).f;
        return i0;
    }

    /** b()Ljava/util/List; */
    public static Object b(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.I2.U$b) self).e;
        return o0;
    }

    /** c()Z */
    public static int c(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.I2.U$b) self).g;
        return i0;
    }

    /** d()Ljava/lang/String; */
    public static Object d(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.I2.U$b) self).k;
        return o0;
    }

    /** e()Z */
    public static int e(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.I2.U$b) self).a;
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
                    i1 = (arg1 instanceof api.I2.U$b ? 1 : 0);
                    i2 = 0;
                    o2 = null;
                    if (i1 != 0) { block = 4; continue; }
                case 3:
                    return i2;
                case 4:
                    arg1 = bridge.Runtime.cast(arg1, api.I2.U$b.class);
                    i1 = ((api.I2.U$b) self).a;
                    i3 = ((api.I2.U$b) arg1).a;
                    if (i1 == i3) { block = 6; continue; }
                case 5:
                    return i2;
                case 6:
                    i1 = ((api.I2.U$b) self).b;
                    i3 = ((api.I2.U$b) arg1).b;
                    if (i1 == i3) { block = 8; continue; }
                case 7:
                    return i2;
                case 8:
                    o1 = ((api.I2.U$b) self).c;
                    o3 = ((api.I2.U$b) arg1).c;
                    i1 = api.kotlin.jvm.internal.p.b(o1, o3);
                    if (i1 != 0) { block = 10; continue; }
                case 9:
                    return i2;
                case 10:
                    o1 = ((api.I2.U$b) self).d;
                    o3 = ((api.I2.U$b) arg1).d;
                    if (o1 == o3) { block = 12; continue; }
                case 11:
                    return i2;
                case 12:
                    o1 = ((api.I2.U$b) self).e;
                    o3 = ((api.I2.U$b) arg1).e;
                    i1 = api.kotlin.jvm.internal.p.b(o1, o3);
                    if (i1 != 0) { block = 14; continue; }
                case 13:
                    return i2;
                case 14:
                    i1 = ((api.I2.U$b) self).f;
                    i3 = ((api.I2.U$b) arg1).f;
                    if (i1 == i3) { block = 16; continue; }
                case 15:
                    return i2;
                case 16:
                    i1 = ((api.I2.U$b) self).g;
                    i3 = ((api.I2.U$b) arg1).g;
                    if (i1 == i3) { block = 18; continue; }
                case 17:
                    return i2;
                case 18:
                    i1 = ((api.I2.U$b) self).h;
                    i3 = ((api.I2.U$b) arg1).h;
                    if (i1 == i3) { block = 20; continue; }
                case 19:
                    return i2;
                case 20:
                    i1 = ((api.I2.U$b) self).i;
                    i3 = ((api.I2.U$b) arg1).i;
                    if (i1 == i3) { block = 22; continue; }
                case 21:
                    return i2;
                case 22:
                    o1 = ((api.I2.U$b) self).j;
                    o3 = ((api.I2.U$b) arg1).j;
                    i1 = api.kotlin.jvm.internal.p.b(o1, o3);
                    if (i1 != 0) { block = 24; continue; }
                case 23:
                    return i2;
                case 24:
                    o1 = ((api.I2.U$b) self).k;
                    arg1 = ((api.I2.U$b) arg1).k;
                    iA1 = api.kotlin.jvm.internal.p.b(o1, arg1);
                    if (iA1 != 0) { block = 26; continue; }
                case 25:
                    return i2;
                case 26:
                    return i0;
            }
        }
    }

    /** f()Le3/d; */
    public static Object f(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.I2.U$b) self).c;
        return o0;
    }

    /** g()Ljava/lang/String; */
    public static Object g(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.I2.U$b) self).j;
        return o0;
    }

    /** h()Z */
    public static int h(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.I2.U$b) self).h;
        return i0;
    }

    /** hashCode()I */
    public static int $hashCode(Object self) throws Throwable {
        Object o1 = null;
        int i0 = 0, i1 = 0;
        i0 = ((api.I2.U$b) self).a;
        i0 = api.java.lang.Boolean.$hashCode(i0);
        i0 = i0 * 31;
        i1 = ((api.I2.U$b) self).b;
        i1 = api.java.lang.Boolean.$hashCode(i1);
        i0 = i0 + i1;
        i0 = i0 * 31;
        o1 = ((api.I2.U$b) self).c;
        i1 = ((api.java.lang.Object) o1).$hashCode();
        i0 = i0 + i1;
        i0 = i0 * 31;
        o1 = ((api.I2.U$b) self).d;
        i1 = ((api.java.lang.Object) o1).$hashCode();
        i0 = i0 + i1;
        i0 = i0 * 31;
        o1 = ((api.I2.U$b) self).e;
        i1 = ((api.java.lang.Object) o1).$hashCode();
        i0 = i0 + i1;
        i0 = i0 * 31;
        i1 = ((api.I2.U$b) self).f;
        i1 = api.java.lang.Boolean.$hashCode(i1);
        i0 = i0 + i1;
        i0 = i0 * 31;
        i1 = ((api.I2.U$b) self).g;
        i1 = api.java.lang.Boolean.$hashCode(i1);
        i0 = i0 + i1;
        i0 = i0 * 31;
        i1 = ((api.I2.U$b) self).h;
        i1 = api.java.lang.Boolean.$hashCode(i1);
        i0 = i0 + i1;
        i0 = i0 * 31;
        i1 = ((api.I2.U$b) self).i;
        i1 = api.java.lang.Boolean.$hashCode(i1);
        i0 = i0 + i1;
        i0 = i0 * 31;
        o1 = ((api.I2.U$b) self).j;
        i1 = ((api.java.lang.String) o1).$hashCode();
        i0 = i0 + i1;
        i0 = i0 * 31;
        o1 = ((api.I2.U$b) self).k;
        i1 = ((api.java.lang.String) o1).$hashCode();
        i0 = i0 + i1;
        return i0;
    }

    /** i()Z */
    public static int i(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.I2.U$b) self).b;
        return i0;
    }

    /** j()Z */
    public static int j(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.I2.U$b) self).i;
        return i0;
    }

    /** toString()Ljava/lang/String; */
    public static Object $toString(Object self) throws Throwable {
        Object o0 = null, o2 = null, o3 = null, o4 = null, o9 = null, o10 = null, o11 = null, o12 = null;
        int i0 = 0, i1 = 0, i5 = 0, i6 = 0, i7 = 0, i8 = 0;
        i0 = ((api.I2.U$b) self).a;
        i1 = ((api.I2.U$b) self).b;
        o2 = ((api.I2.U$b) self).c;
        o3 = ((api.I2.U$b) self).d;
        o4 = ((api.I2.U$b) self).e;
        i5 = ((api.I2.U$b) self).f;
        i6 = ((api.I2.U$b) self).g;
        i7 = ((api.I2.U$b) self).h;
        i8 = ((api.I2.U$b) self).i;
        o9 = ((api.I2.U$b) self).j;
        o10 = ((api.I2.U$b) self).k;
        o11 = api.java.lang.StringBuilder.$allocate();
        ((api.java.lang.StringBuilder) o11).$init();
        o12 = "Configuration(fullFunctionalityAvailable=";
        ((api.java.lang.StringBuilder) o11).append(o12);
        ((api.java.lang.StringBuilder) o11).append$2(i0);
        o0 = ", showProtectionLevelBadge=";
        ((api.java.lang.StringBuilder) o11).append(o0);
        ((api.java.lang.StringBuilder) o11).append$2(i1);
        o0 = ", integrationInfo=";
        ((api.java.lang.StringBuilder) o11).append(o0);
        ((api.java.lang.StringBuilder) o11).append$2(o2);
        o0 = ", updateChannel=";
        ((api.java.lang.StringBuilder) o11).append(o0);
        ((api.java.lang.StringBuilder) o11).append$2(o3);
        o0 = ", annoyanceFiltersWithoutConsent=";
        ((api.java.lang.StringBuilder) o11).append(o0);
        ((api.java.lang.StringBuilder) o11).append$2(o4);
        o0 = ", adGuardVpnPromotionAllowed=";
        ((api.java.lang.StringBuilder) o11).append(o0);
        ((api.java.lang.StringBuilder) o11).append$2(i5);
        o0 = ", disableYoutubePlayer=";
        ((api.java.lang.StringBuilder) o11).append(o0);
        ((api.java.lang.StringBuilder) o11).append$2(i6);
        o0 = ", securityRelatedFeaturesAllowed=";
        ((api.java.lang.StringBuilder) o11).append(o0);
        ((api.java.lang.StringBuilder) o11).append$2(i7);
        o0 = ", usageAccessGiven=";
        ((api.java.lang.StringBuilder) o11).append(o0);
        ((api.java.lang.StringBuilder) o11).append$2(i8);
        o0 = ", privacyUrl=";
        ((api.java.lang.StringBuilder) o11).append(o0);
        ((api.java.lang.StringBuilder) o11).append(o9);
        o0 = ", filterPolicy=";
        ((api.java.lang.StringBuilder) o11).append(o0);
        ((api.java.lang.StringBuilder) o11).append(o10);
        o0 = ")";
        ((api.java.lang.StringBuilder) o11).append(o0);
        o0 = ((api.java.lang.StringBuilder) o11).$toString();
        return o0;
    }
}
