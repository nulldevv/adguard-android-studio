package lowered.com.adguard.android.management.filtering;

/** com.adguard.android.management.filtering.a$c$f */
public final class a$c$f {
    /** Lcom/adguard/android/management/filtering/a$c$d; */
    public Object a;
    /** Lcom/adguard/android/management/filtering/a$c$g; */
    public Object b;
    /** Lcom/adguard/android/management/filtering/a$c$c; */
    public Object c;
    /** Lcom/adguard/android/management/filtering/a$c$a; */
    public Object d;
    /** Lcom/adguard/android/management/filtering/a$c$b; */
    public Object e;
    public boolean f;
    public boolean g;
    public boolean h;
    public boolean i;
    public boolean j;
    public boolean k;
    /** Lcom/adguard/android/management/filtering/a$c$e; */
    public Object l;
    public int m;
    public boolean n;
    public boolean o;

    /** <init>(Lcom/adguard/android/management/filtering/a$c$d;Lcom/adguard/android/management/filtering/a$c$g;Lcom/adguard/android/management/filtering/a$c$c;Lcom/adguard/android/management/filtering/a$c$a;Lcom/adguard/android/management/filtering/a$c$b;ZZZZZZLcom/adguard/android/management/filtering/a$c$e;IZZ)V */
    public static void initialize(Object self, Object arg1, Object arg2, Object arg3, Object arg4, Object arg5, int arg6, int arg7, int arg8, int arg9, int arg10, int arg11, Object arg12, int arg13, int arg14, int arg15) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null;
        int i1 = 0;
        o0 = self;
        o1 = arg1;
        o2 = arg2;
        o3 = arg3;
        o4 = arg4;
        o5 = arg5;
        o6 = arg12;
        o7 = "firstPartyCookieParams";
        api.kotlin.jvm.internal.p.f(arg1, o7);
        o7 = "thirdPartyCookieParams";
        api.kotlin.jvm.internal.p.f(arg2, o7);
        o7 = "customUserAgentParams";
        api.kotlin.jvm.internal.p.f(arg3, o7);
        o7 = "customIPAddressParams";
        api.kotlin.jvm.internal.p.f(arg4, o7);
        o7 = "customRefererParams";
        api.kotlin.jvm.internal.p.f(arg5, o7);
        o7 = "protectFromDpiParams";
        api.kotlin.jvm.internal.p.f(o6, o7);
        ((api.java.lang.Object) self).$init();
        ((api.com.adguard.android.management.filtering.a$c$f) o0).a = o1;
        ((api.com.adguard.android.management.filtering.a$c$f) o0).b = o2;
        ((api.com.adguard.android.management.filtering.a$c$f) o0).c = o3;
        ((api.com.adguard.android.management.filtering.a$c$f) o0).d = o4;
        ((api.com.adguard.android.management.filtering.a$c$f) o0).e = o5;
        i1 = arg6;
        ((api.com.adguard.android.management.filtering.a$c$f) o0).f = i1;
        i1 = arg7;
        ((api.com.adguard.android.management.filtering.a$c$f) o0).g = i1;
        i1 = arg8;
        ((api.com.adguard.android.management.filtering.a$c$f) o0).h = i1;
        i1 = arg9;
        ((api.com.adguard.android.management.filtering.a$c$f) o0).i = i1;
        i1 = arg10;
        ((api.com.adguard.android.management.filtering.a$c$f) o0).j = i1;
        i1 = arg11;
        ((api.com.adguard.android.management.filtering.a$c$f) o0).k = i1;
        ((api.com.adguard.android.management.filtering.a$c$f) o0).l = o6;
        i1 = arg13;
        ((api.com.adguard.android.management.filtering.a$c$f) o0).m = i1;
        i1 = arg14;
        ((api.com.adguard.android.management.filtering.a$c$f) o0).n = i1;
        i1 = arg15;
        ((api.com.adguard.android.management.filtering.a$c$f) o0).o = i1;
        return;
    }

    /** a()Z */
    public static int a(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.com.adguard.android.management.filtering.a$c$f) self).f;
        return i0;
    }

    /** b()Z */
    public static int b(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.com.adguard.android.management.filtering.a$c$f) self).g;
        return i0;
    }

    /** c()Z */
    public static int c(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.com.adguard.android.management.filtering.a$c$f) self).h;
        return i0;
    }

    /** d()Lcom/adguard/android/management/filtering/a$c$a; */
    public static Object d(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.adguard.android.management.filtering.a$c$f) self).d;
        return o0;
    }

    /** e()Lcom/adguard/android/management/filtering/a$c$b; */
    public static Object e(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.adguard.android.management.filtering.a$c$f) self).e;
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
                    i1 = (arg1 instanceof api.com.adguard.android.management.filtering.a$c$f ? 1 : 0);
                    i2 = 0;
                    o2 = null;
                    if (i1 != 0) { block = 4; continue; }
                case 3:
                    return i2;
                case 4:
                    arg1 = bridge.Runtime.cast(arg1, api.com.adguard.android.management.filtering.a$c$f.class);
                    o1 = ((api.com.adguard.android.management.filtering.a$c$f) self).a;
                    o3 = ((api.com.adguard.android.management.filtering.a$c$f) arg1).a;
                    i1 = api.kotlin.jvm.internal.p.a(o1, o3);
                    if (i1 != 0) { block = 6; continue; }
                case 5:
                    return i2;
                case 6:
                    o1 = ((api.com.adguard.android.management.filtering.a$c$f) self).b;
                    o3 = ((api.com.adguard.android.management.filtering.a$c$f) arg1).b;
                    i1 = api.kotlin.jvm.internal.p.a(o1, o3);
                    if (i1 != 0) { block = 8; continue; }
                case 7:
                    return i2;
                case 8:
                    o1 = ((api.com.adguard.android.management.filtering.a$c$f) self).c;
                    o3 = ((api.com.adguard.android.management.filtering.a$c$f) arg1).c;
                    i1 = api.kotlin.jvm.internal.p.a(o1, o3);
                    if (i1 != 0) { block = 10; continue; }
                case 9:
                    return i2;
                case 10:
                    o1 = ((api.com.adguard.android.management.filtering.a$c$f) self).d;
                    o3 = ((api.com.adguard.android.management.filtering.a$c$f) arg1).d;
                    i1 = api.kotlin.jvm.internal.p.a(o1, o3);
                    if (i1 != 0) { block = 12; continue; }
                case 11:
                    return i2;
                case 12:
                    o1 = ((api.com.adguard.android.management.filtering.a$c$f) self).e;
                    o3 = ((api.com.adguard.android.management.filtering.a$c$f) arg1).e;
                    i1 = api.kotlin.jvm.internal.p.a(o1, o3);
                    if (i1 != 0) { block = 14; continue; }
                case 13:
                    return i2;
                case 14:
                    i1 = ((api.com.adguard.android.management.filtering.a$c$f) self).f;
                    i3 = ((api.com.adguard.android.management.filtering.a$c$f) arg1).f;
                    if (i1 == i3) { block = 16; continue; }
                case 15:
                    return i2;
                case 16:
                    i1 = ((api.com.adguard.android.management.filtering.a$c$f) self).g;
                    i3 = ((api.com.adguard.android.management.filtering.a$c$f) arg1).g;
                    if (i1 == i3) { block = 18; continue; }
                case 17:
                    return i2;
                case 18:
                    i1 = ((api.com.adguard.android.management.filtering.a$c$f) self).h;
                    i3 = ((api.com.adguard.android.management.filtering.a$c$f) arg1).h;
                    if (i1 == i3) { block = 20; continue; }
                case 19:
                    return i2;
                case 20:
                    i1 = ((api.com.adguard.android.management.filtering.a$c$f) self).i;
                    i3 = ((api.com.adguard.android.management.filtering.a$c$f) arg1).i;
                    if (i1 == i3) { block = 22; continue; }
                case 21:
                    return i2;
                case 22:
                    i1 = ((api.com.adguard.android.management.filtering.a$c$f) self).j;
                    i3 = ((api.com.adguard.android.management.filtering.a$c$f) arg1).j;
                    if (i1 == i3) { block = 24; continue; }
                case 23:
                    return i2;
                case 24:
                    i1 = ((api.com.adguard.android.management.filtering.a$c$f) self).k;
                    i3 = ((api.com.adguard.android.management.filtering.a$c$f) arg1).k;
                    if (i1 == i3) { block = 26; continue; }
                case 25:
                    return i2;
                case 26:
                    o1 = ((api.com.adguard.android.management.filtering.a$c$f) self).l;
                    o3 = ((api.com.adguard.android.management.filtering.a$c$f) arg1).l;
                    i1 = api.kotlin.jvm.internal.p.a(o1, o3);
                    if (i1 != 0) { block = 28; continue; }
                case 27:
                    return i2;
                case 28:
                    i1 = ((api.com.adguard.android.management.filtering.a$c$f) self).m;
                    i3 = ((api.com.adguard.android.management.filtering.a$c$f) arg1).m;
                    if (i1 == i3) { block = 30; continue; }
                case 29:
                    return i2;
                case 30:
                    i1 = ((api.com.adguard.android.management.filtering.a$c$f) self).n;
                    i3 = ((api.com.adguard.android.management.filtering.a$c$f) arg1).n;
                    if (i1 == i3) { block = 32; continue; }
                case 31:
                    return i2;
                case 32:
                    i1 = ((api.com.adguard.android.management.filtering.a$c$f) self).o;
                    iA1 = ((api.com.adguard.android.management.filtering.a$c$f) arg1).o;
                    if (i1 == iA1) { block = 34; continue; }
                case 33:
                    return i2;
                case 34:
                    return i0;
            }
        }
    }

    /** f()Lcom/adguard/android/management/filtering/a$c$c; */
    public static Object f(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.adguard.android.management.filtering.a$c$f) self).c;
        return o0;
    }

    /** g()Z */
    public static int g(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.com.adguard.android.management.filtering.a$c$f) self).j;
        return i0;
    }

    /** h()Z */
    public static int h(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.com.adguard.android.management.filtering.a$c$f) self).i;
        return i0;
    }

    /** hashCode()I */
    public static int $hashCode(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0;
        o0 = ((api.com.adguard.android.management.filtering.a$c$f) self).a;
        i0 = ((api.com.adguard.android.management.filtering.a$c$d) o0).$hashCode();
        i0 = i0 * 31;
        o1 = ((api.com.adguard.android.management.filtering.a$c$f) self).b;
        i1 = ((api.com.adguard.android.management.filtering.a$c$g) o1).$hashCode();
        i0 = i0 + i1;
        i0 = i0 * 31;
        o1 = ((api.com.adguard.android.management.filtering.a$c$f) self).c;
        i1 = ((api.com.adguard.android.management.filtering.a$c$c) o1).$hashCode();
        i0 = i0 + i1;
        i0 = i0 * 31;
        o1 = ((api.com.adguard.android.management.filtering.a$c$f) self).d;
        i1 = ((api.com.adguard.android.management.filtering.a$c$a) o1).$hashCode();
        i0 = i0 + i1;
        i0 = i0 * 31;
        o1 = ((api.com.adguard.android.management.filtering.a$c$f) self).e;
        i1 = ((api.com.adguard.android.management.filtering.a$c$b) o1).$hashCode();
        i0 = i0 + i1;
        i0 = i0 * 31;
        i1 = ((api.com.adguard.android.management.filtering.a$c$f) self).f;
        i1 = api.java.lang.Boolean.$hashCode(i1);
        i0 = i0 + i1;
        i0 = i0 * 31;
        i1 = ((api.com.adguard.android.management.filtering.a$c$f) self).g;
        i1 = api.java.lang.Boolean.$hashCode(i1);
        i0 = i0 + i1;
        i0 = i0 * 31;
        i1 = ((api.com.adguard.android.management.filtering.a$c$f) self).h;
        i1 = api.java.lang.Boolean.$hashCode(i1);
        i0 = i0 + i1;
        i0 = i0 * 31;
        i1 = ((api.com.adguard.android.management.filtering.a$c$f) self).i;
        i1 = api.java.lang.Boolean.$hashCode(i1);
        i0 = i0 + i1;
        i0 = i0 * 31;
        i1 = ((api.com.adguard.android.management.filtering.a$c$f) self).j;
        i1 = api.java.lang.Boolean.$hashCode(i1);
        i0 = i0 + i1;
        i0 = i0 * 31;
        i1 = ((api.com.adguard.android.management.filtering.a$c$f) self).k;
        i1 = api.java.lang.Boolean.$hashCode(i1);
        i0 = i0 + i1;
        i0 = i0 * 31;
        o1 = ((api.com.adguard.android.management.filtering.a$c$f) self).l;
        i1 = ((api.com.adguard.android.management.filtering.a$c$e) o1).$hashCode();
        i0 = i0 + i1;
        i0 = i0 * 31;
        i1 = ((api.com.adguard.android.management.filtering.a$c$f) self).m;
        i1 = api.java.lang.Integer.$hashCode(i1);
        i0 = i0 + i1;
        i0 = i0 * 31;
        i1 = ((api.com.adguard.android.management.filtering.a$c$f) self).n;
        i1 = api.java.lang.Boolean.$hashCode(i1);
        i0 = i0 + i1;
        i0 = i0 * 31;
        i1 = ((api.com.adguard.android.management.filtering.a$c$f) self).o;
        i1 = api.java.lang.Boolean.$hashCode(i1);
        i0 = i0 + i1;
        return i0;
    }

    /** i()Lcom/adguard/android/management/filtering/a$c$d; */
    public static Object i(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.adguard.android.management.filtering.a$c$f) self).a;
        return o0;
    }

    /** j()Z */
    public static int j(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.com.adguard.android.management.filtering.a$c$f) self).o;
        return i0;
    }

    /** k()Lcom/adguard/android/management/filtering/a$c$e; */
    public static Object k(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.adguard.android.management.filtering.a$c$f) self).l;
        return o0;
    }

    /** l()Z */
    public static int l(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.com.adguard.android.management.filtering.a$c$f) self).k;
        return i0;
    }

    /** m()Z */
    public static int m(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.com.adguard.android.management.filtering.a$c$f) self).n;
        return i0;
    }

    /** n()I */
    public static int n(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.com.adguard.android.management.filtering.a$c$f) self).m;
        return i0;
    }

    /** o()Lcom/adguard/android/management/filtering/a$c$g; */
    public static Object o(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.adguard.android.management.filtering.a$c$f) self).b;
        return o0;
    }

    /** toString()Ljava/lang/String; */
    public static Object $toString(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o12 = null, o15 = null;
        int i1 = 0, i6 = 0, i7 = 0, i8 = 0, i9 = 0, i10 = 0, i11 = 0, i13 = 0, i14 = 0, i15 = 0, i16 = 0;
        o0 = self;
        o1 = ((api.com.adguard.android.management.filtering.a$c$f) o0).a;
        o2 = ((api.com.adguard.android.management.filtering.a$c$f) o0).b;
        o3 = ((api.com.adguard.android.management.filtering.a$c$f) o0).c;
        o4 = ((api.com.adguard.android.management.filtering.a$c$f) o0).d;
        o5 = ((api.com.adguard.android.management.filtering.a$c$f) o0).e;
        i6 = ((api.com.adguard.android.management.filtering.a$c$f) o0).f;
        i7 = ((api.com.adguard.android.management.filtering.a$c$f) o0).g;
        i8 = ((api.com.adguard.android.management.filtering.a$c$f) o0).h;
        i9 = ((api.com.adguard.android.management.filtering.a$c$f) o0).i;
        i10 = ((api.com.adguard.android.management.filtering.a$c$f) o0).j;
        i11 = ((api.com.adguard.android.management.filtering.a$c$f) o0).k;
        o12 = ((api.com.adguard.android.management.filtering.a$c$f) o0).l;
        i13 = ((api.com.adguard.android.management.filtering.a$c$f) o0).m;
        i14 = ((api.com.adguard.android.management.filtering.a$c$f) o0).n;
        i15 = ((api.com.adguard.android.management.filtering.a$c$f) o0).o;
        o0 = api.java.lang.StringBuilder.$allocate();
        ((api.java.lang.StringBuilder) o0).$init();
        i16 = i15;
        o15 = "StealthModeParams(firstPartyCookieParams=";
        ((api.java.lang.StringBuilder) o0).append(o15);
        ((api.java.lang.StringBuilder) o0).append$2(o1);
        o1 = ", thirdPartyCookieParams=";
        ((api.java.lang.StringBuilder) o0).append(o1);
        ((api.java.lang.StringBuilder) o0).append$2(o2);
        o1 = ", customUserAgentParams=";
        ((api.java.lang.StringBuilder) o0).append(o1);
        ((api.java.lang.StringBuilder) o0).append$2(o3);
        o1 = ", customIPAddressParams=";
        ((api.java.lang.StringBuilder) o0).append(o1);
        ((api.java.lang.StringBuilder) o0).append$2(o4);
        o1 = ", customRefererParams=";
        ((api.java.lang.StringBuilder) o0).append(o1);
        ((api.java.lang.StringBuilder) o0).append$2(o5);
        o1 = ", blockLocation=";
        ((api.java.lang.StringBuilder) o0).append(o1);
        ((api.java.lang.StringBuilder) o0).append$3(i6);
        o1 = ", blockPushApi=";
        ((api.java.lang.StringBuilder) o0).append(o1);
        ((api.java.lang.StringBuilder) o0).append$3(i7);
        o1 = ", blockWebRtc=";
        ((api.java.lang.StringBuilder) o0).append(o1);
        ((api.java.lang.StringBuilder) o0).append$3(i8);
        o1 = ", disableThirdPartyRequestsAuthorization=";
        ((api.java.lang.StringBuilder) o0).append(o1);
        ((api.java.lang.StringBuilder) o0).append$3(i9);
        o1 = ", disableCacheForThirdPartyRequests=";
        ((api.java.lang.StringBuilder) o0).append(o1);
        ((api.java.lang.StringBuilder) o0).append$3(i10);
        o1 = ", removeXClientDataHeader=";
        ((api.java.lang.StringBuilder) o0).append(o1);
        ((api.java.lang.StringBuilder) o0).append$3(i11);
        o1 = ", protectFromDpiParams=";
        ((api.java.lang.StringBuilder) o0).append(o1);
        ((api.java.lang.StringBuilder) o0).append$2(o12);
        o1 = ", splitDelayMs=";
        ((api.java.lang.StringBuilder) o0).append(o1);
        ((api.java.lang.StringBuilder) o0).append(i13);
        o1 = ", sendDoNotTrackSignals=";
        ((api.java.lang.StringBuilder) o0).append(o1);
        ((api.java.lang.StringBuilder) o0).append$3(i14);
        o1 = ", hideSearchQuery=";
        ((api.java.lang.StringBuilder) o0).append(o1);
        i1 = i16;
        ((api.java.lang.StringBuilder) o0).append$3(i1);
        o1 = ")";
        ((api.java.lang.StringBuilder) o0).append(o1);
        o0 = ((api.java.lang.StringBuilder) o0).$toString();
        return o0;
    }
}
