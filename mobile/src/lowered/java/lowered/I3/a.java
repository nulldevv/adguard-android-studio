package lowered.I3;

/** I3.a */
public final class a {
    /** Lkotlin/jvm/functions/Function2; */
    public Object a;
    /** Lkotlin/jvm/functions/Function2; */
    public Object b;
    /** Ljava/util/List; */
    public Object c;
    public int d;
    public String e;
    public String f;

    /** <init>(Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Ljava/util/List;ILjava/lang/String;Ljava/lang/String;)V */
    public static void initialize(Object self, Object arg1, Object arg2, Object arg3, int arg4, Object arg5, Object arg6) throws Throwable {
        Object o0 = null;
        o0 = "nameLocalizer";
        api.kotlin.jvm.internal.p.g(arg1, o0);
        o0 = "descriptionLocalizer";
        api.kotlin.jvm.internal.p.g(arg2, o0);
        o0 = "servers";
        api.kotlin.jvm.internal.p.g(arg3, o0);
        ((api.java.lang.Object) self).$init();
        ((api.I3.a) self).a = arg1;
        ((api.I3.a) self).b = arg2;
        ((api.I3.a) self).c = arg3;
        ((api.I3.a) self).d = arg4;
        ((api.I3.a) self).e = arg5;
        ((api.I3.a) self).f = arg6;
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
                    arg2 = ((api.I3.a) arg1).a;
                case 2:
                    iA8 = arg8 & 2;
                    if (iA8 == 0) { block = 4; continue; }
                case 3:
                    arg3 = ((api.I3.a) arg1).b;
                case 4:
                    arg9 = arg3;
                    iA2 = arg8 & 4;
                    if (iA2 == 0) { block = 6; continue; }
                case 5:
                    arg4 = ((api.I3.a) arg1).c;
                case 6:
                    o0 = arg4;
                    iA2 = arg8 & 8;
                    if (iA2 == 0) { block = 8; continue; }
                case 7:
                    arg5 = ((api.I3.a) arg1).d;
                case 8:
                    i1 = arg5;
                    iA2 = arg8 & 16;
                    if (iA2 == 0) { block = 10; continue; }
                case 9:
                    arg6 = ((api.I3.a) arg1).e;
                case 10:
                    o2 = arg6;
                    iA2 = arg8 & 32;
                    if (iA2 == 0) { block = 12; continue; }
                case 11:
                    arg7 = ((api.I3.a) arg1).f;
                case 12:
                    o3 = arg7;
                    arg3 = arg1;
                    arg4 = arg2;
                    oA4 = arg9;
                    arg6 = o0;
                    iA6 = i1;
                    oA7 = o2;
                    arg9 = o3;
                    arg1 = ((api.I3.a) arg3).a(arg4, oA4, arg6, iA6, oA7, arg9);
                    return arg1;
            }
        }
    }

    /** a(Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Ljava/util/List;ILjava/lang/String;Ljava/lang/String;)LI3/a; */
    public static Object a(Object self, Object arg1, Object arg2, Object arg3, int arg4, Object arg5, Object arg6) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o6 = null, o7 = null;
        int i5 = 0;
        o0 = "nameLocalizer";
        api.kotlin.jvm.internal.p.g(arg1, o0);
        o0 = "descriptionLocalizer";
        api.kotlin.jvm.internal.p.g(arg2, o0);
        o0 = "servers";
        api.kotlin.jvm.internal.p.g(arg3, o0);
        o0 = api.I3.a.$allocate();
        o1 = o0;
        o2 = arg1;
        o3 = arg2;
        o4 = arg3;
        i5 = arg4;
        o6 = arg5;
        o7 = arg6;
        ((api.I3.a) o1).$init(o2, o3, o4, i5, o6, o7);
        return o0;
    }

    /** c()Ljava/lang/String; */
    public static Object c(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.I3.a) self).e;
        return o0;
    }

    /** d()I */
    public static int d(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.I3.a) self).d;
        return i0;
    }

    /** e(LF5/f;)Ljava/lang/String; */
    public static Object e(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = "localization";
        api.kotlin.jvm.internal.p.g(arg1, o0);
        arg1 = ((api.F5.f) arg1).a();
        o0 = ((api.F5.e) arg1).a();
        arg1 = ((api.F5.e) arg1).c();
        o1 = ((api.I3.a) self).b;
        arg1 = ((api.kotlin.jvm.functions.Function2) o1).invoke(o0, arg1);
        arg1 = bridge.Runtime.cast(arg1, api.java.lang.String.class);
        return arg1;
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
                    i1 = (arg1 instanceof api.I3.a ? 1 : 0);
                    i2 = 0;
                    o2 = null;
                    if (i1 != 0) { block = 4; continue; }
                case 3:
                    return i2;
                case 4:
                    arg1 = bridge.Runtime.cast(arg1, api.I3.a.class);
                    o1 = ((api.I3.a) self).a;
                    o3 = ((api.I3.a) arg1).a;
                    i1 = api.kotlin.jvm.internal.p.b(o1, o3);
                    if (i1 != 0) { block = 6; continue; }
                case 5:
                    return i2;
                case 6:
                    o1 = ((api.I3.a) self).b;
                    o3 = ((api.I3.a) arg1).b;
                    i1 = api.kotlin.jvm.internal.p.b(o1, o3);
                    if (i1 != 0) { block = 8; continue; }
                case 7:
                    return i2;
                case 8:
                    o1 = ((api.I3.a) self).c;
                    o3 = ((api.I3.a) arg1).c;
                    i1 = api.kotlin.jvm.internal.p.b(o1, o3);
                    if (i1 != 0) { block = 10; continue; }
                case 9:
                    return i2;
                case 10:
                    i1 = ((api.I3.a) self).d;
                    i3 = ((api.I3.a) arg1).d;
                    if (i1 == i3) { block = 12; continue; }
                case 11:
                    return i2;
                case 12:
                    o1 = ((api.I3.a) self).e;
                    o3 = ((api.I3.a) arg1).e;
                    i1 = api.kotlin.jvm.internal.p.b(o1, o3);
                    if (i1 != 0) { block = 14; continue; }
                case 13:
                    return i2;
                case 14:
                    o1 = ((api.I3.a) self).f;
                    arg1 = ((api.I3.a) arg1).f;
                    iA1 = api.kotlin.jvm.internal.p.b(o1, arg1);
                    if (iA1 != 0) { block = 16; continue; }
                case 15:
                    return i2;
                case 16:
                    return i0;
            }
        }
    }

    /** f(LF5/f;)Ljava/lang/String; */
    public static Object f(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = "localization";
        api.kotlin.jvm.internal.p.g(arg1, o0);
        arg1 = ((api.F5.f) arg1).a();
        o0 = ((api.F5.e) arg1).a();
        arg1 = ((api.F5.e) arg1).c();
        o1 = ((api.I3.a) self).a;
        arg1 = ((api.kotlin.jvm.functions.Function2) o1).invoke(o0, arg1);
        arg1 = bridge.Runtime.cast(arg1, api.java.lang.String.class);
        return arg1;
    }

    /** g()Ljava/util/List; */
    public static Object g(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.I3.a) self).c;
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
                    o0 = ((api.I3.a) self).a;
                    i0 = ((api.java.lang.Object) o0).$hashCode();
                    i0 = i0 * 31;
                    o1 = ((api.I3.a) self).b;
                    i1 = ((api.java.lang.Object) o1).$hashCode();
                    i0 = i0 + i1;
                    i0 = i0 * 31;
                    o1 = ((api.I3.a) self).c;
                    i1 = ((api.java.lang.Object) o1).$hashCode();
                    i0 = i0 + i1;
                    i0 = i0 * 31;
                    i1 = ((api.I3.a) self).d;
                    i1 = api.java.lang.Integer.$hashCode(i1);
                    i0 = i0 + i1;
                    i0 = i0 * 31;
                    o1 = ((api.I3.a) self).e;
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
                    o1 = ((api.I3.a) self).f;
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
        o0 = ((api.I3.a) self).a;
        o1 = ((api.I3.a) self).b;
        o2 = ((api.I3.a) self).c;
        i3 = ((api.I3.a) self).d;
        o4 = ((api.I3.a) self).e;
        o5 = ((api.I3.a) self).f;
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
