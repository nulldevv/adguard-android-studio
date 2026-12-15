package lowered.E;

/** FilteringLogEvents.kt (E.h$r) */
public final class FilteringLogEvents$r {
    public String packageName;
    public String htmlElementName;
    public String htmlElement;
    /** Lcom/adguard/filter/NativeFilterRule; */
    public Object appliedRule;
    public String blockedUrl;
    public String requestUrl;
    public String referrerUrl;
    public String domain;
    public long creationTime;
    /** Ljava/util/EnumSet; */
    public Object resourceTypes;

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o11 = null, o13 = null;
        int i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0, i8 = 0, i11 = 0, i12 = 0, i13 = 0;
        long l9 = 0L;
        i12 = 1023;
        i13 = 0;
        o13 = null;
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
        l9 = 0L;
        i11 = 0;
        o11 = null;
        o0 = self;
        ((api.E.FilteringLogEvents$r) o0).$init(o1, o2, o3, o4, o5, o6, o7, o8, l9, o11, i12, o13);
        return;
    }

    /** <init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/adguard/filter/NativeFilterRule;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;JLjava/util/EnumSet;)V */
    public static void initialize$2(Object self, Object packageName, Object htmlElementName, Object htmlElement, Object appliedRule, Object blockedUrl, Object requestUrl, Object referrerUrl, Object domain, long creationTime, Object resourceTypes) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = "packageName";
        api.kotlin.jvm.internal.Intrinsics.f(packageName, o0);
        o0 = "htmlElementName";
        api.kotlin.jvm.internal.Intrinsics.f(htmlElementName, o0);
        o0 = "htmlElement";
        api.kotlin.jvm.internal.Intrinsics.f(htmlElement, o0);
        i0 = 0;
        o0 = null;
        ((api.E.h) self).$init(o0);
        ((api.E.FilteringLogEvents$r) self).packageName = packageName;
        ((api.E.FilteringLogEvents$r) self).htmlElementName = htmlElementName;
        ((api.E.FilteringLogEvents$r) self).htmlElement = htmlElement;
        ((api.E.FilteringLogEvents$r) self).appliedRule = appliedRule;
        ((api.E.FilteringLogEvents$r) self).blockedUrl = blockedUrl;
        ((api.E.FilteringLogEvents$r) self).requestUrl = requestUrl;
        ((api.E.FilteringLogEvents$r) self).referrerUrl = referrerUrl;
        ((api.E.FilteringLogEvents$r) self).domain = domain;
        ((api.E.FilteringLogEvents$r) self).creationTime = creationTime;
        ((api.E.FilteringLogEvents$r) self).resourceTypes = resourceTypes;
        return;
    }

    /** <init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/adguard/filter/NativeFilterRule;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;JLjava/util/EnumSet;ILkotlin/jvm/internal/h;)V */
    public static void initialize$3(Object self, Object arg1, Object arg2, Object arg3, Object arg4, Object arg5, Object arg6, Object arg7, Object arg8, long arg9, Object arg10, int arg11, Object arg12) throws Throwable {
        Object o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null, oA9 = null, oA12 = null;
        int i0 = 0, i1 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0, i8 = 0, i9 = 0, i10 = 0;
        long l10 = 0L, lA10 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = arg11;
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
                    if (i3 == 0) { block = 5; continue; }
                case 4:
                    o3 = o2;
                    block = 6; continue;
                case 5:
                    o3 = arg2;
                case 6:
                    i4 = i0 & 4;
                    if (i4 == 0) { block = 8; continue; }
                case 7:
                    block = 9; continue;
                case 8:
                    o2 = arg3;
                case 9:
                    i4 = i0 & 8;
                    i5 = 0;
                    o5 = null;
                    if (i4 == 0) { block = 11; continue; }
                case 10:
                    o4 = o5;
                    block = 12; continue;
                case 11:
                    o4 = arg4;
                case 12:
                    i6 = i0 & 16;
                    if (i6 == 0) { block = 14; continue; }
                case 13:
                    o6 = o5;
                    block = 15; continue;
                case 14:
                    o6 = arg5;
                case 15:
                    i7 = i0 & 32;
                    if (i7 == 0) { block = 17; continue; }
                case 16:
                    o7 = o5;
                    block = 18; continue;
                case 17:
                    o7 = arg6;
                case 18:
                    i8 = i0 & 64;
                    if (i8 == 0) { block = 20; continue; }
                case 19:
                    o8 = o5;
                    block = 21; continue;
                case 20:
                    o8 = arg7;
                case 21:
                    i9 = i0 & 128;
                    if (i9 == 0) { block = 23; continue; }
                case 22:
                    o9 = o5;
                    block = 24; continue;
                case 23:
                    o9 = arg8;
                case 24:
                    i10 = i0 & 256;
                    if (i10 == 0) { block = 26; continue; }
                case 25:
                    l10 = 0L;
                    block = 27; continue;
                case 26:
                    l10 = arg9;
                case 27:
                    i0 = i0 & 512;
                    if (i0 == 0) { block = 29; continue; }
                case 28:
                    block = 30; continue;
                case 29:
                    o5 = arg10;
                case 30:
                    arg1 = self;
                    arg2 = o1;
                    arg3 = o3;
                    arg4 = o2;
                    arg5 = o4;
                    arg6 = o6;
                    arg7 = o7;
                    arg8 = o8;
                    oA9 = o9;
                    lA10 = l10;
                    oA12 = o5;
                    ((api.E.FilteringLogEvents$r) arg1).$init(arg2, arg3, arg4, arg5, arg6, arg7, arg8, oA9, lA10, oA12);
                    return;
            }
        }
    }

    /** a()Lcom/adguard/filter/NativeFilterRule; */
    public static Object getAppliedRule(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.E.FilteringLogEvents$r) self).appliedRule;
        return o0;
    }

    /** b()Ljava/lang/String; */
    public static Object getBlockedUrl(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.E.FilteringLogEvents$r) self).blockedUrl;
        return o0;
    }

    /** c()J */
    public static long getCreationTime(Object self) throws Throwable {
        long l0 = 0L;
        l0 = ((api.E.FilteringLogEvents$r) self).creationTime;
        return l0;
    }

    /** d()Ljava/lang/String; */
    public static Object getDomain(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.E.FilteringLogEvents$r) self).domain;
        return o0;
    }

    /** e()Ljava/lang/String; */
    public static Object getHtmlElement(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.E.FilteringLogEvents$r) self).htmlElement;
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
                    i1 = (other instanceof api.E.FilteringLogEvents$r ? 1 : 0);
                    i2 = 0;
                    o2 = null;
                    if (i1 != 0) { block = 4; continue; }
                case 3:
                    return i2;
                case 4:
                    other = bridge.Runtime.cast(other, api.E.FilteringLogEvents$r.class);
                    o1 = ((api.E.FilteringLogEvents$r) self).packageName;
                    o3 = ((api.E.FilteringLogEvents$r) other).packageName;
                    i1 = api.kotlin.jvm.internal.Intrinsics.a(o1, o3);
                    if (i1 != 0) { block = 6; continue; }
                case 5:
                    return i2;
                case 6:
                    o1 = ((api.E.FilteringLogEvents$r) self).htmlElementName;
                    o3 = ((api.E.FilteringLogEvents$r) other).htmlElementName;
                    i1 = api.kotlin.jvm.internal.Intrinsics.a(o1, o3);
                    if (i1 != 0) { block = 8; continue; }
                case 7:
                    return i2;
                case 8:
                    o1 = ((api.E.FilteringLogEvents$r) self).htmlElement;
                    o3 = ((api.E.FilteringLogEvents$r) other).htmlElement;
                    i1 = api.kotlin.jvm.internal.Intrinsics.a(o1, o3);
                    if (i1 != 0) { block = 10; continue; }
                case 9:
                    return i2;
                case 10:
                    o1 = ((api.E.FilteringLogEvents$r) self).appliedRule;
                    o3 = ((api.E.FilteringLogEvents$r) other).appliedRule;
                    i1 = api.kotlin.jvm.internal.Intrinsics.a(o1, o3);
                    if (i1 != 0) { block = 12; continue; }
                case 11:
                    return i2;
                case 12:
                    o1 = ((api.E.FilteringLogEvents$r) self).blockedUrl;
                    o3 = ((api.E.FilteringLogEvents$r) other).blockedUrl;
                    i1 = api.kotlin.jvm.internal.Intrinsics.a(o1, o3);
                    if (i1 != 0) { block = 14; continue; }
                case 13:
                    return i2;
                case 14:
                    o1 = ((api.E.FilteringLogEvents$r) self).requestUrl;
                    o3 = ((api.E.FilteringLogEvents$r) other).requestUrl;
                    i1 = api.kotlin.jvm.internal.Intrinsics.a(o1, o3);
                    if (i1 != 0) { block = 16; continue; }
                case 15:
                    return i2;
                case 16:
                    o1 = ((api.E.FilteringLogEvents$r) self).referrerUrl;
                    o3 = ((api.E.FilteringLogEvents$r) other).referrerUrl;
                    i1 = api.kotlin.jvm.internal.Intrinsics.a(o1, o3);
                    if (i1 != 0) { block = 18; continue; }
                case 17:
                    return i2;
                case 18:
                    o1 = ((api.E.FilteringLogEvents$r) self).domain;
                    o3 = ((api.E.FilteringLogEvents$r) other).domain;
                    i1 = api.kotlin.jvm.internal.Intrinsics.a(o1, o3);
                    if (i1 != 0) { block = 20; continue; }
                case 19:
                    return i2;
                case 20:
                    l3 = ((api.E.FilteringLogEvents$r) self).creationTime;
                    l5 = ((api.E.FilteringLogEvents$r) other).creationTime;
                    i1 = Long.compare(l3, l5);
                    if (i1 == 0) { block = 22; continue; }
                case 21:
                    return i2;
                case 22:
                    o1 = ((api.E.FilteringLogEvents$r) self).resourceTypes;
                    other = ((api.E.FilteringLogEvents$r) other).resourceTypes;
                    iA1 = api.kotlin.jvm.internal.Intrinsics.a(o1, other);
                    if (iA1 != 0) { block = 24; continue; }
                case 23:
                    return i2;
                case 24:
                    return i0;
            }
        }
    }

    /** f()Ljava/lang/String; */
    public static Object getHtmlElementName(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.E.FilteringLogEvents$r) self).htmlElementName;
        return o0;
    }

    /** g()Ljava/lang/String; */
    public static Object getPackageName(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.E.FilteringLogEvents$r) self).packageName;
        return o0;
    }

    /** h()Ljava/lang/String; */
    public static Object getReferrerUrl(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.E.FilteringLogEvents$r) self).referrerUrl;
        return o0;
    }

    /** hashCode()I */
    public static int $hashCode(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        long l3 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.E.FilteringLogEvents$r) self).packageName;
                    i0 = ((api.java.lang.String) o0).$hashCode();
                    i0 = i0 * 31;
                    o1 = ((api.E.FilteringLogEvents$r) self).htmlElementName;
                    i1 = ((api.java.lang.String) o1).$hashCode();
                    i0 = i0 + i1;
                    i0 = i0 * 31;
                    o1 = ((api.E.FilteringLogEvents$r) self).htmlElement;
                    i1 = ((api.java.lang.String) o1).$hashCode();
                    i0 = i0 + i1;
                    i0 = i0 * 31;
                    o1 = ((api.E.FilteringLogEvents$r) self).appliedRule;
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
                    o1 = ((api.E.FilteringLogEvents$r) self).blockedUrl;
                    if (o1 != null) { block = 5; continue; }
                case 4:
                    i1 = i2;
                    block = 6; continue;
                case 5:
                    i1 = ((api.java.lang.String) o1).$hashCode();
                case 6:
                    i0 = i0 + i1;
                    i0 = i0 * 31;
                    o1 = ((api.E.FilteringLogEvents$r) self).requestUrl;
                    if (o1 != null) { block = 8; continue; }
                case 7:
                    i1 = i2;
                    block = 9; continue;
                case 8:
                    i1 = ((api.java.lang.String) o1).$hashCode();
                case 9:
                    i0 = i0 + i1;
                    i0 = i0 * 31;
                    o1 = ((api.E.FilteringLogEvents$r) self).referrerUrl;
                    if (o1 != null) { block = 11; continue; }
                case 10:
                    i1 = i2;
                    block = 12; continue;
                case 11:
                    i1 = ((api.java.lang.String) o1).$hashCode();
                case 12:
                    i0 = i0 + i1;
                    i0 = i0 * 31;
                    o1 = ((api.E.FilteringLogEvents$r) self).domain;
                    if (o1 != null) { block = 14; continue; }
                case 13:
                    i1 = i2;
                    block = 15; continue;
                case 14:
                    i1 = ((api.java.lang.String) o1).$hashCode();
                case 15:
                    i0 = i0 + i1;
                    i0 = i0 * 31;
                    l3 = ((api.E.FilteringLogEvents$r) self).creationTime;
                    i1 = api.java.lang.Long.$hashCode(l3);
                    i0 = i0 + i1;
                    i0 = i0 * 31;
                    o1 = ((api.E.FilteringLogEvents$r) self).resourceTypes;
                    if (o1 != null) { block = 17; continue; }
                case 16:
                    block = 18; continue;
                case 17:
                    i2 = ((api.java.lang.Object) o1).$hashCode();
                case 18:
                    i0 = i0 + i2;
                    return i0;
            }
        }
    }

    /** i()Ljava/lang/String; */
    public static Object getRequestUrl(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.E.FilteringLogEvents$r) self).requestUrl;
        return o0;
    }

    /** j()Ljava/util/EnumSet; */
    public static Object getResourceTypes(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.E.FilteringLogEvents$r) self).resourceTypes;
        return o0;
    }

    /** toString()Ljava/lang/String; */
    public static Object $toString(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o10 = null, o11 = null, o12 = null;
        long l8 = 0L;
        o0 = ((api.E.FilteringLogEvents$r) self).packageName;
        o1 = ((api.E.FilteringLogEvents$r) self).htmlElementName;
        o2 = ((api.E.FilteringLogEvents$r) self).htmlElement;
        o3 = ((api.E.FilteringLogEvents$r) self).appliedRule;
        o4 = ((api.E.FilteringLogEvents$r) self).blockedUrl;
        o5 = ((api.E.FilteringLogEvents$r) self).requestUrl;
        o6 = ((api.E.FilteringLogEvents$r) self).referrerUrl;
        o7 = ((api.E.FilteringLogEvents$r) self).domain;
        l8 = ((api.E.FilteringLogEvents$r) self).creationTime;
        o10 = ((api.E.FilteringLogEvents$r) self).resourceTypes;
        o11 = api.java.lang.StringBuilder.$allocate();
        ((api.java.lang.StringBuilder) o11).$init();
        o12 = "RemovedHtmlElement(packageName=";
        ((api.java.lang.StringBuilder) o11).append(o12);
        ((api.java.lang.StringBuilder) o11).append(o0);
        o0 = ", htmlElementName=";
        ((api.java.lang.StringBuilder) o11).append(o0);
        ((api.java.lang.StringBuilder) o11).append(o1);
        o0 = ", htmlElement=";
        ((api.java.lang.StringBuilder) o11).append(o0);
        ((api.java.lang.StringBuilder) o11).append(o2);
        o0 = ", appliedRule=";
        ((api.java.lang.StringBuilder) o11).append(o0);
        ((api.java.lang.StringBuilder) o11).append$2(o3);
        o0 = ", blockedUrl=";
        ((api.java.lang.StringBuilder) o11).append(o0);
        ((api.java.lang.StringBuilder) o11).append(o4);
        o0 = ", requestUrl=";
        ((api.java.lang.StringBuilder) o11).append(o0);
        ((api.java.lang.StringBuilder) o11).append(o5);
        o0 = ", referrerUrl=";
        ((api.java.lang.StringBuilder) o11).append(o0);
        ((api.java.lang.StringBuilder) o11).append(o6);
        o0 = ", domain=";
        ((api.java.lang.StringBuilder) o11).append(o0);
        ((api.java.lang.StringBuilder) o11).append(o7);
        o0 = ", creationTime=";
        ((api.java.lang.StringBuilder) o11).append(o0);
        ((api.java.lang.StringBuilder) o11).append(l8);
        o0 = ", resourceTypes=";
        ((api.java.lang.StringBuilder) o11).append(o0);
        ((api.java.lang.StringBuilder) o11).append$2(o10);
        o0 = ")";
        ((api.java.lang.StringBuilder) o11).append(o0);
        o0 = ((api.java.lang.StringBuilder) o11).$toString();
        return o0;
    }
}
