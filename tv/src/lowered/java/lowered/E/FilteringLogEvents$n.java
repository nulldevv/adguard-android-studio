package lowered.E;

/** FilteringLogEvents.kt (E.h$n) */
public final class FilteringLogEvents$n {
    public String packageName;
    /** Lcom/adguard/corelibs/proxy/CookieModifiedEvent$CookieModifySource; */
    public Object source;
    public String originalCookieValue;
    public String originalCookieName;
    public String modifiedCookieValue;
    public String modifiedCookieName;
    /** [Lcom/adguard/filter/NativeFilterRule; */
    public Object[] appliedRules;
    public String requestUrl;
    public String referrerUrl;
    public String domain;
    public long creationTime;

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null, o10 = null, o14 = null;
        int i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0, i8 = 0, i9 = 0, i10 = 0, i13 = 0, i14 = 0;
        long l11 = 0L;
        i13 = 2047;
        i14 = 0;
        o14 = null;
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
        i10 = 0;
        o10 = null;
        l11 = 0L;
        o0 = self;
        ((api.E.FilteringLogEvents$n) o0).$init(o1, o2, o3, o4, o5, o6, o7, o8, o9, o10, l11, i13, o14);
        return;
    }

    /** <init>(Ljava/lang/String;Lcom/adguard/corelibs/proxy/CookieModifiedEvent$CookieModifySource;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;[Lcom/adguard/filter/NativeFilterRule;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;J)V */
    public static void initialize$2(Object self, Object packageName, Object source, Object originalCookieValue, Object originalCookieName, Object modifiedCookieValue, Object modifiedCookieName, Object appliedRules, Object requestUrl, Object referrerUrl, Object domain, long creationTime) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = "packageName";
        api.kotlin.jvm.internal.Intrinsics.f(packageName, o0);
        o0 = "originalCookieValue";
        api.kotlin.jvm.internal.Intrinsics.f(originalCookieValue, o0);
        o0 = "originalCookieName";
        api.kotlin.jvm.internal.Intrinsics.f(originalCookieName, o0);
        o0 = "modifiedCookieValue";
        api.kotlin.jvm.internal.Intrinsics.f(modifiedCookieValue, o0);
        o0 = "modifiedCookieName";
        api.kotlin.jvm.internal.Intrinsics.f(modifiedCookieName, o0);
        i0 = 0;
        o0 = null;
        ((api.E.h) self).$init(o0);
        ((api.E.FilteringLogEvents$n) self).packageName = packageName;
        ((api.E.FilteringLogEvents$n) self).source = source;
        ((api.E.FilteringLogEvents$n) self).originalCookieValue = originalCookieValue;
        ((api.E.FilteringLogEvents$n) self).originalCookieName = originalCookieName;
        ((api.E.FilteringLogEvents$n) self).modifiedCookieValue = modifiedCookieValue;
        ((api.E.FilteringLogEvents$n) self).modifiedCookieName = modifiedCookieName;
        ((api.E.FilteringLogEvents$n) self).appliedRules = appliedRules;
        ((api.E.FilteringLogEvents$n) self).requestUrl = requestUrl;
        ((api.E.FilteringLogEvents$n) self).referrerUrl = referrerUrl;
        ((api.E.FilteringLogEvents$n) self).domain = domain;
        ((api.E.FilteringLogEvents$n) self).creationTime = creationTime;
        return;
    }

    /** <init>(Ljava/lang/String;Lcom/adguard/corelibs/proxy/CookieModifiedEvent$CookieModifySource;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;[Lcom/adguard/filter/NativeFilterRule;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;JILkotlin/jvm/internal/h;)V */
    public static void initialize$3(Object self, Object arg1, Object arg2, Object arg3, Object arg4, Object arg5, Object arg6, Object arg7, Object arg8, Object arg9, Object arg10, long arg11, int arg12, Object arg13) throws Throwable {
        Object o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null, o10 = null, oA11 = null;
        int i0 = 0, i1 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0, i8 = 0, i9 = 0, i10 = 0, i11 = 0;
        long l11 = 0L, lA12 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = arg12;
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
                    o3 = o4;
                    block = 6; continue;
                case 5:
                    o3 = arg2;
                case 6:
                    i5 = i0 & 4;
                    if (i5 == 0) { block = 8; continue; }
                case 7:
                    o5 = o2;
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
                    o7 = o2;
                    block = 15; continue;
                case 14:
                    o7 = arg5;
                case 15:
                    i8 = i0 & 32;
                    if (i8 == 0) { block = 17; continue; }
                case 16:
                    block = 18; continue;
                case 17:
                    o2 = arg6;
                case 18:
                    i8 = i0 & 64;
                    if (i8 == 0) { block = 20; continue; }
                case 19:
                    o8 = o4;
                    block = 21; continue;
                case 20:
                    o8 = arg7;
                case 21:
                    i9 = i0 & 128;
                    if (i9 == 0) { block = 23; continue; }
                case 22:
                    o9 = o4;
                    block = 24; continue;
                case 23:
                    o9 = arg8;
                case 24:
                    i10 = i0 & 256;
                    if (i10 == 0) { block = 26; continue; }
                case 25:
                    o10 = o4;
                    block = 27; continue;
                case 26:
                    o10 = arg9;
                case 27:
                    i11 = i0 & 512;
                    if (i11 == 0) { block = 29; continue; }
                case 28:
                    block = 30; continue;
                case 29:
                    o4 = arg10;
                case 30:
                    i0 = i0 & 1024;
                    if (i0 == 0) { block = 32; continue; }
                case 31:
                    l11 = 0L;
                    block = 33; continue;
                case 32:
                    l11 = arg11;
                case 33:
                    arg1 = self;
                    arg2 = o1;
                    arg3 = o3;
                    arg4 = o5;
                    arg5 = o6;
                    arg6 = o7;
                    arg7 = o2;
                    arg8 = o8;
                    arg9 = o9;
                    arg10 = o10;
                    oA11 = o4;
                    lA12 = l11;
                    ((api.E.FilteringLogEvents$n) arg1).$init(arg2, arg3, arg4, arg5, arg6, arg7, arg8, arg9, arg10, oA11, lA12);
                    return;
            }
        }
    }

    /** a()[Lcom/adguard/filter/NativeFilterRule; */
    public static Object getAppliedRules(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.E.FilteringLogEvents$n) self).appliedRules;
        return o0;
    }

    /** b()J */
    public static long getCreationTime(Object self) throws Throwable {
        long l0 = 0L;
        l0 = ((api.E.FilteringLogEvents$n) self).creationTime;
        return l0;
    }

    /** c()Ljava/lang/String; */
    public static Object getDomain(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.E.FilteringLogEvents$n) self).domain;
        return o0;
    }

    /** d()Ljava/lang/String; */
    public static Object getModifiedCookieName(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.E.FilteringLogEvents$n) self).modifiedCookieName;
        return o0;
    }

    /** e()Ljava/lang/String; */
    public static Object getModifiedCookieValue(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.E.FilteringLogEvents$n) self).modifiedCookieValue;
        return o0;
    }

    /** equals(Ljava/lang/Object;)Z */
    public static int $equals(Object self, Object other) throws Throwable {
        Object o1 = null, o2 = null, o3 = null;
        int i0 = 0, i1 = 0, i2 = 0, iA1 = 0;
        long l3 = 0L, l5 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 1;
                    if (self != other) { block = 2; continue; }
                case 1:
                    return i0;
                case 2:
                    i1 = (other instanceof api.E.FilteringLogEvents$n ? 1 : 0);
                    i2 = 0;
                    o2 = null;
                    if (i1 != 0) { block = 4; continue; }
                case 3:
                    return i2;
                case 4:
                    other = bridge.Runtime.cast(other, api.E.FilteringLogEvents$n.class);
                    o1 = ((api.E.FilteringLogEvents$n) self).packageName;
                    o3 = ((api.E.FilteringLogEvents$n) other).packageName;
                    i1 = api.kotlin.jvm.internal.Intrinsics.a(o1, o3);
                    if (i1 != 0) { block = 6; continue; }
                case 5:
                    return i2;
                case 6:
                    o1 = ((api.E.FilteringLogEvents$n) self).source;
                    o3 = ((api.E.FilteringLogEvents$n) other).source;
                    if (o1 == o3) { block = 8; continue; }
                case 7:
                    return i2;
                case 8:
                    o1 = ((api.E.FilteringLogEvents$n) self).originalCookieValue;
                    o3 = ((api.E.FilteringLogEvents$n) other).originalCookieValue;
                    i1 = api.kotlin.jvm.internal.Intrinsics.a(o1, o3);
                    if (i1 != 0) { block = 10; continue; }
                case 9:
                    return i2;
                case 10:
                    o1 = ((api.E.FilteringLogEvents$n) self).originalCookieName;
                    o3 = ((api.E.FilteringLogEvents$n) other).originalCookieName;
                    i1 = api.kotlin.jvm.internal.Intrinsics.a(o1, o3);
                    if (i1 != 0) { block = 12; continue; }
                case 11:
                    return i2;
                case 12:
                    o1 = ((api.E.FilteringLogEvents$n) self).modifiedCookieValue;
                    o3 = ((api.E.FilteringLogEvents$n) other).modifiedCookieValue;
                    i1 = api.kotlin.jvm.internal.Intrinsics.a(o1, o3);
                    if (i1 != 0) { block = 14; continue; }
                case 13:
                    return i2;
                case 14:
                    o1 = ((api.E.FilteringLogEvents$n) self).modifiedCookieName;
                    o3 = ((api.E.FilteringLogEvents$n) other).modifiedCookieName;
                    i1 = api.kotlin.jvm.internal.Intrinsics.a(o1, o3);
                    if (i1 != 0) { block = 16; continue; }
                case 15:
                    return i2;
                case 16:
                    o1 = ((api.E.FilteringLogEvents$n) self).appliedRules;
                    o3 = ((api.E.FilteringLogEvents$n) other).appliedRules;
                    i1 = api.kotlin.jvm.internal.Intrinsics.a(o1, o3);
                    if (i1 != 0) { block = 18; continue; }
                case 17:
                    return i2;
                case 18:
                    o1 = ((api.E.FilteringLogEvents$n) self).requestUrl;
                    o3 = ((api.E.FilteringLogEvents$n) other).requestUrl;
                    i1 = api.kotlin.jvm.internal.Intrinsics.a(o1, o3);
                    if (i1 != 0) { block = 20; continue; }
                case 19:
                    return i2;
                case 20:
                    o1 = ((api.E.FilteringLogEvents$n) self).referrerUrl;
                    o3 = ((api.E.FilteringLogEvents$n) other).referrerUrl;
                    i1 = api.kotlin.jvm.internal.Intrinsics.a(o1, o3);
                    if (i1 != 0) { block = 22; continue; }
                case 21:
                    return i2;
                case 22:
                    o1 = ((api.E.FilteringLogEvents$n) self).domain;
                    o3 = ((api.E.FilteringLogEvents$n) other).domain;
                    i1 = api.kotlin.jvm.internal.Intrinsics.a(o1, o3);
                    if (i1 != 0) { block = 24; continue; }
                case 23:
                    return i2;
                case 24:
                    l3 = ((api.E.FilteringLogEvents$n) self).creationTime;
                    l5 = ((api.E.FilteringLogEvents$n) other).creationTime;
                    iA1 = Long.compare(l3, l5);
                    if (iA1 == 0) { block = 26; continue; }
                case 25:
                    return i2;
                case 26:
                    return i0;
            }
        }
    }

    /** f()Ljava/lang/String; */
    public static Object getOriginalCookieName(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.E.FilteringLogEvents$n) self).originalCookieName;
        return o0;
    }

    /** g()Ljava/lang/String; */
    public static Object getOriginalCookieValue(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.E.FilteringLogEvents$n) self).originalCookieValue;
        return o0;
    }

    /** h()Ljava/lang/String; */
    public static Object getPackageName(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.E.FilteringLogEvents$n) self).packageName;
        return o0;
    }

    /** hashCode()I */
    public static int $hashCode(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        long l1 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.E.FilteringLogEvents$n) self).packageName;
                    i0 = ((api.java.lang.String) o0).$hashCode();
                    i0 = i0 * 31;
                    o1 = ((api.E.FilteringLogEvents$n) self).source;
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
                    o1 = ((api.E.FilteringLogEvents$n) self).originalCookieValue;
                    i1 = ((api.java.lang.String) o1).$hashCode();
                    i0 = i0 + i1;
                    i0 = i0 * 31;
                    o1 = ((api.E.FilteringLogEvents$n) self).originalCookieName;
                    i1 = ((api.java.lang.String) o1).$hashCode();
                    i0 = i0 + i1;
                    i0 = i0 * 31;
                    o1 = ((api.E.FilteringLogEvents$n) self).modifiedCookieValue;
                    i1 = ((api.java.lang.String) o1).$hashCode();
                    i0 = i0 + i1;
                    i0 = i0 * 31;
                    o1 = ((api.E.FilteringLogEvents$n) self).modifiedCookieName;
                    i1 = ((api.java.lang.String) o1).$hashCode();
                    i0 = i0 + i1;
                    i0 = i0 * 31;
                    o1 = ((api.E.FilteringLogEvents$n) self).appliedRules;
                    if (o1 != null) { block = 5; continue; }
                case 4:
                    i1 = i2;
                    block = 6; continue;
                case 5:
                    i1 = api.java.util.Arrays.$hashCode(o1);
                case 6:
                    i0 = i0 + i1;
                    i0 = i0 * 31;
                    o1 = ((api.E.FilteringLogEvents$n) self).requestUrl;
                    if (o1 != null) { block = 8; continue; }
                case 7:
                    i1 = i2;
                    block = 9; continue;
                case 8:
                    i1 = ((api.java.lang.String) o1).$hashCode();
                case 9:
                    i0 = i0 + i1;
                    i0 = i0 * 31;
                    o1 = ((api.E.FilteringLogEvents$n) self).referrerUrl;
                    if (o1 != null) { block = 11; continue; }
                case 10:
                    i1 = i2;
                    block = 12; continue;
                case 11:
                    i1 = ((api.java.lang.String) o1).$hashCode();
                case 12:
                    i0 = i0 + i1;
                    i0 = i0 * 31;
                    o1 = ((api.E.FilteringLogEvents$n) self).domain;
                    if (o1 != null) { block = 14; continue; }
                case 13:
                    block = 15; continue;
                case 14:
                    i2 = ((api.java.lang.String) o1).$hashCode();
                case 15:
                    i0 = i0 + i2;
                    i0 = i0 * 31;
                    l1 = ((api.E.FilteringLogEvents$n) self).creationTime;
                    i1 = api.java.lang.Long.$hashCode(l1);
                    i0 = i0 + i1;
                    return i0;
            }
        }
    }

    /** i()Ljava/lang/String; */
    public static Object getReferrerUrl(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.E.FilteringLogEvents$n) self).referrerUrl;
        return o0;
    }

    /** j()Ljava/lang/String; */
    public static Object getRequestUrl(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.E.FilteringLogEvents$n) self).requestUrl;
        return o0;
    }

    /** k()Lcom/adguard/corelibs/proxy/CookieModifiedEvent$CookieModifySource; */
    public static Object getSource(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.E.FilteringLogEvents$n) self).source;
        return o0;
    }

    /** toString()Ljava/lang/String; */
    public static Object $toString(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null, o12 = null, o13 = null;
        long l10 = 0L;
        o0 = ((api.E.FilteringLogEvents$n) self).packageName;
        o1 = ((api.E.FilteringLogEvents$n) self).source;
        o2 = ((api.E.FilteringLogEvents$n) self).originalCookieValue;
        o3 = ((api.E.FilteringLogEvents$n) self).originalCookieName;
        o4 = ((api.E.FilteringLogEvents$n) self).modifiedCookieValue;
        o5 = ((api.E.FilteringLogEvents$n) self).modifiedCookieName;
        o6 = ((api.E.FilteringLogEvents$n) self).appliedRules;
        o6 = api.java.util.Arrays.$toString$2(o6);
        o7 = ((api.E.FilteringLogEvents$n) self).requestUrl;
        o8 = ((api.E.FilteringLogEvents$n) self).referrerUrl;
        o9 = ((api.E.FilteringLogEvents$n) self).domain;
        l10 = ((api.E.FilteringLogEvents$n) self).creationTime;
        o12 = api.java.lang.StringBuilder.$allocate();
        ((api.java.lang.StringBuilder) o12).$init();
        o13 = "ModifiedCookie(packageName=";
        ((api.java.lang.StringBuilder) o12).append(o13);
        ((api.java.lang.StringBuilder) o12).append(o0);
        o0 = ", source=";
        ((api.java.lang.StringBuilder) o12).append(o0);
        ((api.java.lang.StringBuilder) o12).append$2(o1);
        o0 = ", originalCookieValue=";
        ((api.java.lang.StringBuilder) o12).append(o0);
        ((api.java.lang.StringBuilder) o12).append(o2);
        o0 = ", originalCookieName=";
        ((api.java.lang.StringBuilder) o12).append(o0);
        ((api.java.lang.StringBuilder) o12).append(o3);
        o0 = ", modifiedCookieValue=";
        ((api.java.lang.StringBuilder) o12).append(o0);
        ((api.java.lang.StringBuilder) o12).append(o4);
        o0 = ", modifiedCookieName=";
        ((api.java.lang.StringBuilder) o12).append(o0);
        ((api.java.lang.StringBuilder) o12).append(o5);
        o0 = ", appliedRules=";
        ((api.java.lang.StringBuilder) o12).append(o0);
        ((api.java.lang.StringBuilder) o12).append(o6);
        o0 = ", requestUrl=";
        ((api.java.lang.StringBuilder) o12).append(o0);
        ((api.java.lang.StringBuilder) o12).append(o7);
        o0 = ", referrerUrl=";
        ((api.java.lang.StringBuilder) o12).append(o0);
        ((api.java.lang.StringBuilder) o12).append(o8);
        o0 = ", domain=";
        ((api.java.lang.StringBuilder) o12).append(o0);
        ((api.java.lang.StringBuilder) o12).append(o9);
        o0 = ", creationTime=";
        ((api.java.lang.StringBuilder) o12).append(o0);
        ((api.java.lang.StringBuilder) o12).append(l10);
        o0 = ")";
        ((api.java.lang.StringBuilder) o12).append(o0);
        o0 = ((api.java.lang.StringBuilder) o12).$toString();
        return o0;
    }
}
