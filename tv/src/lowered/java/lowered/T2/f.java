package lowered.T2;

/** T2.f */
public final class f {
    public String a;
    /** LT2/j; */
    public Object b;
    /** Ljava/util/Map; */
    public Object c;
    /** LT2/g; */
    public Object d;
    /** LT2/k; */
    public Object e;
    /** LT2/n; */
    public Object f;

    /** <init>(Ljava/lang/String;LT2/j;Ljava/util/Map;LT2/g;LT2/k;LT2/n;)V */
    public static void initialize(Object self, Object arg1, Object arg2, Object arg3, Object arg4, Object arg5, Object arg6) throws Throwable {
        Object o0 = null;
        o0 = "url";
        api.kotlin.jvm.internal.p.f(arg1, o0);
        o0 = "method";
        api.kotlin.jvm.internal.p.f(arg2, o0);
        o0 = "headers";
        api.kotlin.jvm.internal.p.f(arg3, o0);
        o0 = "body";
        api.kotlin.jvm.internal.p.f(arg4, o0);
        o0 = "options";
        api.kotlin.jvm.internal.p.f(arg5, o0);
        ((api.java.lang.Object) self).$init();
        ((api.T2.f) self).a = arg1;
        ((api.T2.f) self).b = arg2;
        ((api.T2.f) self).c = arg3;
        ((api.T2.f) self).d = arg4;
        ((api.T2.f) self).e = arg5;
        ((api.T2.f) self).f = arg6;
        return;
    }

    /** <init>(Ljava/lang/String;LT2/j;Ljava/util/Map;LT2/g;LT2/k;LT2/n;ILkotlin/jvm/internal/h;)V */
    public static void initialize$2(Object self, Object arg1, Object arg2, Object arg3, Object arg4, Object arg5, Object arg6, int arg7, Object arg8) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null;
        int iA3 = 0, iA6 = 0, iA8 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    iA8 = arg7 & 4;
                    if (iA8 == 0) { block = 2; continue; }
                case 1:
                    arg3 = api.n6.L.h();
                case 2:
                    o3 = arg3;
                    iA3 = arg7 & 8;
                    if (iA3 == 0) { block = 4; continue; }
                case 3:
                    arg4 = api.T2.g$a.a;
                case 4:
                    o4 = arg4;
                    iA3 = arg7 & 16;
                    if (iA3 == 0) { block = 6; continue; }
                case 5:
                    arg3 = api.T2.k.f;
                    arg5 = ((api.T2.k$a) arg3).a();
                case 6:
                    o5 = arg5;
                    iA3 = arg7 & 32;
                    if (iA3 == 0) { block = 8; continue; }
                case 7:
                    iA6 = 0;
                    arg6 = null;
                case 8:
                    o6 = arg6;
                    o0 = self;
                    o1 = arg1;
                    o2 = arg2;
                    ((api.T2.f) o0).$init(o1, o2, o3, o4, o5, o6);
                    return;
            }
        }
    }

    /** a()LT2/g; */
    public static Object a(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.T2.f) self).d;
        return o0;
    }

    /** b()Ljava/util/Map; */
    public static Object b(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.T2.f) self).c;
        return o0;
    }

    /** c()LT2/j; */
    public static Object c(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.T2.f) self).b;
        return o0;
    }

    /** d()LT2/k; */
    public static Object d(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.T2.f) self).e;
        return o0;
    }

    /** e()LT2/n; */
    public static Object e(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.T2.f) self).f;
        return o0;
    }

    /** equals(Ljava/lang/Object;)Z */
    public static int $equals(Object self, Object arg1) throws Throwable {
        Object o1 = null, o2 = null, o3 = null;
        int i0 = 0, i1 = 0, i2 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 1;
                    if (self != arg1) { block = 2; continue; }
                case 1:
                    return i0;
                case 2:
                    i1 = (arg1 instanceof api.T2.f ? 1 : 0);
                    i2 = 0;
                    o2 = null;
                    if (i1 != 0) { block = 4; continue; }
                case 3:
                    return i2;
                case 4:
                    arg1 = bridge.Runtime.cast(arg1, api.T2.f.class);
                    o1 = ((api.T2.f) self).a;
                    o3 = ((api.T2.f) arg1).a;
                    i1 = api.kotlin.jvm.internal.p.a(o1, o3);
                    if (i1 != 0) { block = 6; continue; }
                case 5:
                    return i2;
                case 6:
                    o1 = ((api.T2.f) self).b;
                    o3 = ((api.T2.f) arg1).b;
                    if (o1 == o3) { block = 8; continue; }
                case 7:
                    return i2;
                case 8:
                    o1 = ((api.T2.f) self).c;
                    o3 = ((api.T2.f) arg1).c;
                    i1 = api.kotlin.jvm.internal.p.a(o1, o3);
                    if (i1 != 0) { block = 10; continue; }
                case 9:
                    return i2;
                case 10:
                    o1 = ((api.T2.f) self).d;
                    o3 = ((api.T2.f) arg1).d;
                    i1 = api.kotlin.jvm.internal.p.a(o1, o3);
                    if (i1 != 0) { block = 12; continue; }
                case 11:
                    return i2;
                case 12:
                    o1 = ((api.T2.f) self).e;
                    o3 = ((api.T2.f) arg1).e;
                    i1 = api.kotlin.jvm.internal.p.a(o1, o3);
                    if (i1 != 0) { block = 14; continue; }
                case 13:
                    return i2;
                case 14:
                    o1 = ((api.T2.f) self).f;
                    arg1 = ((api.T2.f) arg1).f;
                    iA1 = api.kotlin.jvm.internal.p.a(o1, arg1);
                    if (iA1 != 0) { block = 16; continue; }
                case 15:
                    return i2;
                case 16:
                    return i0;
            }
        }
    }

    /** f()Ljava/lang/String; */
    public static Object f(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.T2.f) self).a;
        return o0;
    }

    /** hashCode()I */
    public static int $hashCode(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.T2.f) self).a;
                    i0 = ((api.java.lang.String) o0).$hashCode();
                    i0 = i0 * 31;
                    o1 = ((api.T2.f) self).b;
                    i1 = ((api.java.lang.Object) o1).$hashCode();
                    i0 = i0 + i1;
                    i0 = i0 * 31;
                    o1 = ((api.T2.f) self).c;
                    i1 = ((api.java.lang.Object) o1).$hashCode();
                    i0 = i0 + i1;
                    i0 = i0 * 31;
                    o1 = ((api.T2.f) self).d;
                    i1 = ((api.java.lang.Object) o1).$hashCode();
                    i0 = i0 + i1;
                    i0 = i0 * 31;
                    o1 = ((api.T2.f) self).e;
                    i1 = ((api.T2.k) o1).$hashCode();
                    i0 = i0 + i1;
                    i0 = i0 * 31;
                    o1 = ((api.T2.f) self).f;
                    if (o1 != null) { block = 2; continue; }
                case 1:
                    i1 = 0;
                    o1 = null;
                    block = 3; continue;
                case 2:
                    i1 = ((api.java.lang.Object) o1).$hashCode();
                case 3:
                    i0 = i0 + i1;
                    return i0;
            }
        }
    }

    /** toString()Ljava/lang/String; */
    public static Object $toString(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null;
        o0 = ((api.T2.f) self).a;
        o1 = ((api.T2.f) self).b;
        o2 = ((api.T2.f) self).c;
        o3 = ((api.T2.f) self).d;
        o4 = ((api.T2.f) self).e;
        o5 = ((api.T2.f) self).f;
        o6 = api.java.lang.StringBuilder.$allocate();
        ((api.java.lang.StringBuilder) o6).$init();
        o7 = "HttpRequest(url=";
        ((api.java.lang.StringBuilder) o6).append(o7);
        ((api.java.lang.StringBuilder) o6).append(o0);
        o0 = ", method=";
        ((api.java.lang.StringBuilder) o6).append(o0);
        ((api.java.lang.StringBuilder) o6).append$2(o1);
        o0 = ", headers=";
        ((api.java.lang.StringBuilder) o6).append(o0);
        ((api.java.lang.StringBuilder) o6).append$2(o2);
        o0 = ", body=";
        ((api.java.lang.StringBuilder) o6).append(o0);
        ((api.java.lang.StringBuilder) o6).append$2(o3);
        o0 = ", options=";
        ((api.java.lang.StringBuilder) o6).append(o0);
        ((api.java.lang.StringBuilder) o6).append$2(o4);
        o0 = ", responseSink=";
        ((api.java.lang.StringBuilder) o6).append(o0);
        ((api.java.lang.StringBuilder) o6).append$2(o5);
        o0 = ")";
        ((api.java.lang.StringBuilder) o6).append(o0);
        o0 = ((api.java.lang.StringBuilder) o6).$toString();
        return o0;
    }
}
