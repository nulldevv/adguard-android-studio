package lowered.e0;

/** e0.a */
public final class a {
    /** Le0/a$a; */
    public static Object o;
    /** Ljava/lang/Integer; */
    public Object e;
    public String i;
    /** Ljava/lang/Boolean; */
    public Object j;
    /** Ljava/lang/Boolean; */
    public Object k;
    /** Ljava/lang/Boolean; */
    public Object l;
    public String m;
    /** Ljava/lang/Boolean; */
    public Object n;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = api.e0.a$a.$allocate();
        i1 = 0;
        o1 = null;
        ((api.e0.a$a) o0).$init(o1);
        api.e0.a.o = o0;
        return;
    }

    /** <init>(Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/Boolean;)V */
    public static void initialize(Object self, Object arg1, Object arg2, Object arg3, Object arg4, Object arg5, Object arg6, Object arg7) throws Throwable {
        ((api.java.lang.Object) self).$init();
        ((api.e0.a) self).e = arg1;
        ((api.e0.a) self).i = arg2;
        ((api.e0.a) self).j = arg3;
        ((api.e0.a) self).k = arg4;
        ((api.e0.a) self).l = arg5;
        ((api.e0.a) self).m = arg6;
        ((api.e0.a) self).n = arg7;
        return;
    }

    /** a(Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/Boolean;)Le0/a; */
    public static Object a(Object self, Object arg1, Object arg2, Object arg3, Object arg4, Object arg5, Object arg6, Object arg7) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null;
        o8 = api.e0.a.$allocate();
        o0 = o8;
        o1 = arg1;
        o2 = arg2;
        o3 = arg3;
        o4 = arg4;
        o5 = arg5;
        o6 = arg6;
        o7 = arg7;
        ((api.e0.a) o0).$init(o1, o2, o3, o4, o5, o6, o7);
        return o8;
    }

    /** b()Ljava/lang/Boolean; */
    public static Object b(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.e0.a) self).l;
        return o0;
    }

    /** c()Ljava/lang/Boolean; */
    public static Object c(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.e0.a) self).k;
        return o0;
    }

    /** d()Ljava/lang/Boolean; */
    public static Object d(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.e0.a) self).j;
        return o0;
    }

    /** e()Ljava/lang/String; */
    public static Object e(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.e0.a) self).i;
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
                    i1 = (arg1 instanceof api.e0.a ? 1 : 0);
                    i2 = 0;
                    o2 = null;
                    if (i1 != 0) { block = 4; continue; }
                case 3:
                    return i2;
                case 4:
                    arg1 = bridge.Runtime.cast(arg1, api.e0.a.class);
                    o1 = ((api.e0.a) self).e;
                    o3 = ((api.e0.a) arg1).e;
                    i1 = api.kotlin.jvm.internal.p.a(o1, o3);
                    if (i1 != 0) { block = 6; continue; }
                case 5:
                    return i2;
                case 6:
                    o1 = ((api.e0.a) self).i;
                    o3 = ((api.e0.a) arg1).i;
                    i1 = api.kotlin.jvm.internal.p.a(o1, o3);
                    if (i1 != 0) { block = 8; continue; }
                case 7:
                    return i2;
                case 8:
                    o1 = ((api.e0.a) self).j;
                    o3 = ((api.e0.a) arg1).j;
                    i1 = api.kotlin.jvm.internal.p.a(o1, o3);
                    if (i1 != 0) { block = 10; continue; }
                case 9:
                    return i2;
                case 10:
                    o1 = ((api.e0.a) self).k;
                    o3 = ((api.e0.a) arg1).k;
                    i1 = api.kotlin.jvm.internal.p.a(o1, o3);
                    if (i1 != 0) { block = 12; continue; }
                case 11:
                    return i2;
                case 12:
                    o1 = ((api.e0.a) self).l;
                    o3 = ((api.e0.a) arg1).l;
                    i1 = api.kotlin.jvm.internal.p.a(o1, o3);
                    if (i1 != 0) { block = 14; continue; }
                case 13:
                    return i2;
                case 14:
                    o1 = ((api.e0.a) self).m;
                    o3 = ((api.e0.a) arg1).m;
                    i1 = api.kotlin.jvm.internal.p.a(o1, o3);
                    if (i1 != 0) { block = 16; continue; }
                case 15:
                    return i2;
                case 16:
                    o1 = ((api.e0.a) self).n;
                    arg1 = ((api.e0.a) arg1).n;
                    iA1 = api.kotlin.jvm.internal.p.a(o1, arg1);
                    if (iA1 != 0) { block = 18; continue; }
                case 17:
                    return i2;
                case 18:
                    return i0;
            }
        }
    }

    /** f()Ljava/lang/String; */
    public static Object f(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.e0.a) self).m;
        return o0;
    }

    /** g()Ljava/lang/Integer; */
    public static Object g(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.e0.a) self).e;
        return o0;
    }

    /** h()Ljava/lang/Boolean; */
    public static Object h(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.e0.a) self).n;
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
                    o0 = ((api.e0.a) self).e;
                    i1 = 0;
                    o1 = null;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    i0 = i1;
                    block = 3; continue;
                case 2:
                    i0 = ((api.java.lang.Object) o0).$hashCode();
                case 3:
                    i0 = i0 * 31;
                    o2 = ((api.e0.a) self).i;
                    if (o2 != null) { block = 5; continue; }
                case 4:
                    i2 = i1;
                    block = 6; continue;
                case 5:
                    i2 = ((api.java.lang.String) o2).$hashCode();
                case 6:
                    i0 = i0 + i2;
                    i0 = i0 * 31;
                    o2 = ((api.e0.a) self).j;
                    if (o2 != null) { block = 8; continue; }
                case 7:
                    i2 = i1;
                    block = 9; continue;
                case 8:
                    i2 = ((api.java.lang.Object) o2).$hashCode();
                case 9:
                    i0 = i0 + i2;
                    i0 = i0 * 31;
                    o2 = ((api.e0.a) self).k;
                    if (o2 != null) { block = 11; continue; }
                case 10:
                    i2 = i1;
                    block = 12; continue;
                case 11:
                    i2 = ((api.java.lang.Object) o2).$hashCode();
                case 12:
                    i0 = i0 + i2;
                    i0 = i0 * 31;
                    o2 = ((api.e0.a) self).l;
                    if (o2 != null) { block = 14; continue; }
                case 13:
                    i2 = i1;
                    block = 15; continue;
                case 14:
                    i2 = ((api.java.lang.Object) o2).$hashCode();
                case 15:
                    i0 = i0 + i2;
                    i0 = i0 * 31;
                    o2 = ((api.e0.a) self).m;
                    if (o2 != null) { block = 17; continue; }
                case 16:
                    i2 = i1;
                    block = 18; continue;
                case 17:
                    i2 = ((api.java.lang.String) o2).$hashCode();
                case 18:
                    i0 = i0 + i2;
                    i0 = i0 * 31;
                    o2 = ((api.e0.a) self).n;
                    if (o2 != null) { block = 20; continue; }
                case 19:
                    block = 21; continue;
                case 20:
                    i1 = ((api.java.lang.Object) o2).$hashCode();
                case 21:
                    i0 = i0 + i1;
                    return i0;
            }
        }
    }

    /** serialize(Lf3/b;)V */
    public static void serialize(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = "view";
        api.kotlin.jvm.internal.p.f(arg1, o0);
        o0 = api.J.b.VpnMtu;
        o0 = ((api.J.b) o0).getIdentifier();
        o1 = ((api.e0.a) self).e;
        ((api.f3.b) arg1).g(o0, o1);
        o0 = api.J.b.VpnIpv4Address;
        o0 = ((api.J.b) o0).getIdentifier();
        o1 = ((api.e0.a) self).i;
        ((api.f3.b) arg1).b(o0, o1);
        o0 = api.J.b.VpnIncludeGateway;
        o0 = ((api.J.b) o0).getIdentifier();
        o1 = ((api.e0.a) self).j;
        ((api.f3.b) arg1).l(o0, o1);
        o0 = api.J.b.VpnForceIPv4DefaultRoute;
        o0 = ((api.J.b) o0).getIdentifier();
        o1 = ((api.e0.a) self).k;
        ((api.f3.b) arg1).l(o0, o1);
        o0 = api.J.b.VpnForceIPv4ComplexRoute;
        o0 = ((api.J.b) o0).getIdentifier();
        o1 = ((api.e0.a) self).l;
        ((api.f3.b) arg1).l(o0, o1);
        o0 = api.J.b.VpnIpv6Address;
        o0 = ((api.J.b) o0).getIdentifier();
        o1 = ((api.e0.a) self).m;
        ((api.f3.b) arg1).b(o0, o1);
        o0 = api.J.b.VpnWritePcap;
        o0 = ((api.J.b) o0).getIdentifier();
        o1 = ((api.e0.a) self).n;
        ((api.f3.b) arg1).l(o0, o1);
        return;
    }

    /** toString()Ljava/lang/String; */
    public static Object $toString(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null;
        o0 = ((api.e0.a) self).e;
        o1 = ((api.e0.a) self).i;
        o2 = ((api.e0.a) self).j;
        o3 = ((api.e0.a) self).k;
        o4 = ((api.e0.a) self).l;
        o5 = ((api.e0.a) self).m;
        o6 = ((api.e0.a) self).n;
        o7 = api.java.lang.StringBuilder.$allocate();
        ((api.java.lang.StringBuilder) o7).$init();
        o8 = "VpnSettingsImpExData(mtu=";
        ((api.java.lang.StringBuilder) o7).append(o8);
        ((api.java.lang.StringBuilder) o7).append$2(o0);
        o0 = ", ipv4Address=";
        ((api.java.lang.StringBuilder) o7).append(o0);
        ((api.java.lang.StringBuilder) o7).append(o1);
        o0 = ", includeGateway=";
        ((api.java.lang.StringBuilder) o7).append(o0);
        ((api.java.lang.StringBuilder) o7).append$2(o2);
        o0 = ", forceIPv4DefaultRoute=";
        ((api.java.lang.StringBuilder) o7).append(o0);
        ((api.java.lang.StringBuilder) o7).append$2(o3);
        o0 = ", forceIPv4ComplexRoute=";
        ((api.java.lang.StringBuilder) o7).append(o0);
        ((api.java.lang.StringBuilder) o7).append$2(o4);
        o0 = ", ipv6Address=";
        ((api.java.lang.StringBuilder) o7).append(o0);
        ((api.java.lang.StringBuilder) o7).append(o5);
        o0 = ", writePcap=";
        ((api.java.lang.StringBuilder) o7).append(o0);
        ((api.java.lang.StringBuilder) o7).append$2(o6);
        o0 = ")";
        ((api.java.lang.StringBuilder) o7).append(o0);
        o0 = ((api.java.lang.StringBuilder) o7).$toString();
        return o0;
    }
}
