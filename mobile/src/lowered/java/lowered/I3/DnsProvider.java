package lowered.I3;

/** DnsProvider.kt (I3.a) */
public final class DnsProvider {
    /** Lkotlin/jvm/functions/Function2; */
    public Object nameLocalizer;
    /** Lkotlin/jvm/functions/Function2; */
    public Object descriptionLocalizer;
    /** Ljava/util/List; */
    public Object servers;
    public int d;
    public String homepage;
    public String logo;

    /** <init>(Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Ljava/util/List;ILjava/lang/String;Ljava/lang/String;)V */
    public static void initialize(Object self, Object nameLocalizer, Object descriptionLocalizer, Object servers, int id, Object homepage, Object logo) throws Throwable {
        Object o0 = null;
        o0 = "nameLocalizer";
        api.kotlin.jvm.internal.Intrinsics.g(nameLocalizer, o0);
        o0 = "descriptionLocalizer";
        api.kotlin.jvm.internal.Intrinsics.g(descriptionLocalizer, o0);
        o0 = "servers";
        api.kotlin.jvm.internal.Intrinsics.g(servers, o0);
        ((api.java.lang.Object) self).$init();
        ((api.I3.DnsProvider) self).nameLocalizer = nameLocalizer;
        ((api.I3.DnsProvider) self).descriptionLocalizer = descriptionLocalizer;
        ((api.I3.DnsProvider) self).servers = servers;
        ((api.I3.DnsProvider) self).d = id;
        ((api.I3.DnsProvider) self).homepage = homepage;
        ((api.I3.DnsProvider) self).logo = logo;
        return;
    }

    /** b(LI3/a;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Ljava/util/List;ILjava/lang/String;Ljava/lang/String;ILjava/lang/Object;)LI3/a; */
    public static Object b(Object arg1, Object arg2, Object arg3, Object arg4, int arg5, Object arg6, Object arg7, int arg8, Object arg9) throws Throwable {
        Object o0 = null, o2 = null, o3 = null, oA4 = null, oA7 = null;
        int i1 = 0, iA2 = 0, iA6 = 0, iA8 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    iA8 = arg8 & 1;
                    if (iA8 == 0) { block = 2; continue; }
                case 1:
                    arg2 = ((api.I3.DnsProvider) arg1).nameLocalizer;
                case 2:
                    iA8 = arg8 & 2;
                    if (iA8 == 0) { block = 4; continue; }
                case 3:
                    arg3 = ((api.I3.DnsProvider) arg1).descriptionLocalizer;
                case 4:
                    arg9 = arg3;
                    iA2 = arg8 & 4;
                    if (iA2 == 0) { block = 6; continue; }
                case 5:
                    arg4 = ((api.I3.DnsProvider) arg1).servers;
                case 6:
                    o0 = arg4;
                    iA2 = arg8 & 8;
                    if (iA2 == 0) { block = 8; continue; }
                case 7:
                    arg5 = ((api.I3.DnsProvider) arg1).d;
                case 8:
                    i1 = arg5;
                    iA2 = arg8 & 16;
                    if (iA2 == 0) { block = 10; continue; }
                case 9:
                    arg6 = ((api.I3.DnsProvider) arg1).homepage;
                case 10:
                    o2 = arg6;
                    iA2 = arg8 & 32;
                    if (iA2 == 0) { block = 12; continue; }
                case 11:
                    arg7 = ((api.I3.DnsProvider) arg1).logo;
                case 12:
                    o3 = arg7;
                    arg3 = arg1;
                    arg4 = arg2;
                    oA4 = arg9;
                    arg6 = o0;
                    iA6 = i1;
                    oA7 = o2;
                    arg9 = o3;
                    arg1 = ((api.I3.DnsProvider) arg3).a(arg4, oA4, arg6, iA6, oA7, arg9);
                    return arg1;
            }
        }
    }

    /** a(Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Ljava/util/List;ILjava/lang/String;Ljava/lang/String;)LI3/a; */
    public static Object a(Object self, Object nameLocalizer, Object descriptionLocalizer, Object servers, int id, Object homepage, Object logo) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o6 = null, o7 = null;
        int i5 = 0;
        o0 = "nameLocalizer";
        api.kotlin.jvm.internal.Intrinsics.g(nameLocalizer, o0);
        o0 = "descriptionLocalizer";
        api.kotlin.jvm.internal.Intrinsics.g(descriptionLocalizer, o0);
        o0 = "servers";
        api.kotlin.jvm.internal.Intrinsics.g(servers, o0);
        o0 = api.I3.DnsProvider.$allocate();
        o1 = o0;
        o2 = nameLocalizer;
        o3 = descriptionLocalizer;
        o4 = servers;
        i5 = id;
        o6 = homepage;
        o7 = logo;
        ((api.I3.DnsProvider) o1).$init(o2, o3, o4, i5, o6, o7);
        return o0;
    }

    /** c()Ljava/lang/String; */
    public static Object getHomepage(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.I3.DnsProvider) self).homepage;
        return o0;
    }

    /** d()I */
    public static int getId(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.I3.DnsProvider) self).d;
        return i0;
    }

    /** e(LF5/f;)Ljava/lang/String; */
    public static Object e(Object self, Object localization) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = "localization";
        api.kotlin.jvm.internal.Intrinsics.g(localization, o0);
        localization = ((api.F5.Localization) localization).a();
        o0 = ((api.F5.LocaleInfo) localization).a();
        localization = ((api.F5.LocaleInfo) localization).c();
        o1 = ((api.I3.DnsProvider) self).descriptionLocalizer;
        localization = ((api.kotlin.jvm.functions.Function2) o1).invoke(o0, localization);
        localization = bridge.Runtime.cast(localization, api.java.lang.String.class);
        return localization;
    }

    /** equals(Ljava/lang/Object;)Z */
    public static int $equals(Object self, Object other) throws Throwable {
        Object o1 = null, o2 = null, o3 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 1;
                    if (self != other) { block = 2; continue; }
                case 1:
                    return i0;
                case 2:
                    i1 = (other instanceof api.I3.DnsProvider ? 1 : 0);
                    i2 = 0;
                    o2 = null;
                    if (i1 != 0) { block = 4; continue; }
                case 3:
                    return i2;
                case 4:
                    other = bridge.Runtime.cast(other, api.I3.DnsProvider.class);
                    o1 = ((api.I3.DnsProvider) self).nameLocalizer;
                    o3 = ((api.I3.DnsProvider) other).nameLocalizer;
                    i1 = api.kotlin.jvm.internal.Intrinsics.b(o1, o3);
                    if (i1 != 0) { block = 6; continue; }
                case 5:
                    return i2;
                case 6:
                    o1 = ((api.I3.DnsProvider) self).descriptionLocalizer;
                    o3 = ((api.I3.DnsProvider) other).descriptionLocalizer;
                    i1 = api.kotlin.jvm.internal.Intrinsics.b(o1, o3);
                    if (i1 != 0) { block = 8; continue; }
                case 7:
                    return i2;
                case 8:
                    o1 = ((api.I3.DnsProvider) self).servers;
                    o3 = ((api.I3.DnsProvider) other).servers;
                    i1 = api.kotlin.jvm.internal.Intrinsics.b(o1, o3);
                    if (i1 != 0) { block = 10; continue; }
                case 9:
                    return i2;
                case 10:
                    i1 = ((api.I3.DnsProvider) self).d;
                    i3 = ((api.I3.DnsProvider) other).d;
                    if (i1 == i3) { block = 12; continue; }
                case 11:
                    return i2;
                case 12:
                    o1 = ((api.I3.DnsProvider) self).homepage;
                    o3 = ((api.I3.DnsProvider) other).homepage;
                    i1 = api.kotlin.jvm.internal.Intrinsics.b(o1, o3);
                    if (i1 != 0) { block = 14; continue; }
                case 13:
                    return i2;
                case 14:
                    o1 = ((api.I3.DnsProvider) self).logo;
                    other = ((api.I3.DnsProvider) other).logo;
                    iA1 = api.kotlin.jvm.internal.Intrinsics.b(o1, other);
                    if (iA1 != 0) { block = 16; continue; }
                case 15:
                    return i2;
                case 16:
                    return i0;
            }
        }
    }

    /** f(LF5/f;)Ljava/lang/String; */
    public static Object f(Object self, Object localization) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = "localization";
        api.kotlin.jvm.internal.Intrinsics.g(localization, o0);
        localization = ((api.F5.Localization) localization).a();
        o0 = ((api.F5.LocaleInfo) localization).a();
        localization = ((api.F5.LocaleInfo) localization).c();
        o1 = ((api.I3.DnsProvider) self).nameLocalizer;
        localization = ((api.kotlin.jvm.functions.Function2) o1).invoke(o0, localization);
        localization = bridge.Runtime.cast(localization, api.java.lang.String.class);
        return localization;
    }

    /** g()Ljava/util/List; */
    public static Object getServers(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.I3.DnsProvider) self).servers;
        return o0;
    }

    /** hashCode()I */
    public static int $hashCode(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.I3.DnsProvider) self).nameLocalizer;
                    i0 = ((api.java.lang.Object) o0).$hashCode();
                    i0 = i0 * 31;
                    o1 = ((api.I3.DnsProvider) self).descriptionLocalizer;
                    i1 = ((api.java.lang.Object) o1).$hashCode();
                    i0 = i0 + i1;
                    i0 = i0 * 31;
                    o1 = ((api.I3.DnsProvider) self).servers;
                    i1 = ((api.java.lang.Object) o1).$hashCode();
                    i0 = i0 + i1;
                    i0 = i0 * 31;
                    i1 = ((api.I3.DnsProvider) self).d;
                    i1 = api.java.lang.Integer.$hashCode(i1);
                    i0 = i0 + i1;
                    i0 = i0 * 31;
                    o1 = ((api.I3.DnsProvider) self).homepage;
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
                    o1 = ((api.I3.DnsProvider) self).logo;
                    if (o1 != null) { block = 5; continue; }
                case 4:
                    block = 6; continue;
                case 5:
                    i2 = ((api.java.lang.String) o1).$hashCode();
                case 6:
                    i0 = i0 + i2;
                    return i0;
            }
        }
    }

    /** toString()Ljava/lang/String; */
    public static Object $toString(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o4 = null, o5 = null, o6 = null, o7 = null;
        int i3 = 0;
        o0 = ((api.I3.DnsProvider) self).nameLocalizer;
        o1 = ((api.I3.DnsProvider) self).descriptionLocalizer;
        o2 = ((api.I3.DnsProvider) self).servers;
        i3 = ((api.I3.DnsProvider) self).d;
        o4 = ((api.I3.DnsProvider) self).homepage;
        o5 = ((api.I3.DnsProvider) self).logo;
        o6 = api.java.lang.StringBuilder.$allocate();
        ((api.java.lang.StringBuilder) o6).$init();
        o7 = "DnsProvider(nameLocalizer=";
        ((api.java.lang.StringBuilder) o6).append(o7);
        ((api.java.lang.StringBuilder) o6).append$2(o0);
        o0 = ", descriptionLocalizer=";
        ((api.java.lang.StringBuilder) o6).append(o0);
        ((api.java.lang.StringBuilder) o6).append$2(o1);
        o0 = ", servers=";
        ((api.java.lang.StringBuilder) o6).append(o0);
        ((api.java.lang.StringBuilder) o6).append$2(o2);
        o0 = ", id=";
        ((api.java.lang.StringBuilder) o6).append(o0);
        ((api.java.lang.StringBuilder) o6).append(i3);
        o0 = ", homepage=";
        ((api.java.lang.StringBuilder) o6).append(o0);
        ((api.java.lang.StringBuilder) o6).append(o4);
        o0 = ", logo=";
        ((api.java.lang.StringBuilder) o6).append(o0);
        ((api.java.lang.StringBuilder) o6).append(o5);
        o0 = ")";
        ((api.java.lang.StringBuilder) o6).append(o0);
        o0 = ((api.java.lang.StringBuilder) o6).$toString();
        return o0;
    }
}
