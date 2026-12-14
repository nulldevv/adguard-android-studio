package lowered.T0;

/** T0.g$G0 */
public final class g$G0 {
    /** LT0/g; */
    public Object e;

    /** <init>(LT0/g;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        int iA1 = 0;
        ((api.T0.g$G0) self).e = arg1;
        iA1 = 1;
        ((api.kotlin.jvm.internal.r) self).$init(iA1);
        return;
    }

    /** a(Lo3/i;)Ljava/lang/Boolean; */
    public static Object a(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null;
        int i0 = 0, i2 = 0, i3 = 0, i5 = 0, i6 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "it";
                    api.kotlin.jvm.internal.p.g(arg1, o0);
                    arg1 = ((api.T0.g$G0) self).e;
                    arg1 = api.T0.g.o(arg1);
                    if (arg1 != null) { block = 2; continue; }
                case 1:
                    arg1 = ((api.T0.g$G0) self).e;
                    o0 = api.T0.i$b.ConfigurationIsNull;
                    api.T0.g.e(arg1, o0);
                    arg1 = api.java.lang.Boolean.FALSE;
                    return arg1;
                case 2:
                    o0 = ((api.T0.a) arg1).p();
                    o0 = ((api.I0.d$b) o0).a();
                    if (o0 == null) { block = 6; continue; }
                case 3:
                    o0 = ((api.I0.d$b$a) o0).a();
                    if (o0 == null) { block = 6; continue; }
                case 4:
                    o0 = ((api.I0.c) o0).h();
                    if (o0 == null) { block = 6; continue; }
                case 5:
                    i0 = ((api.I0.c$a) o0).e();
                    o0 = api.java.lang.Boolean.valueOf(i0);
                    block = 7; continue;
                case 6:
                    i0 = 0;
                    o0 = null;
                case 7:
                    o1 = api.java.lang.Boolean.TRUE;
                    i0 = api.kotlin.jvm.internal.p.b(o0, o1);
                    i2 = 0;
                    o2 = null;
                    if (i0 == 0) { block = 9; continue; }
                case 8:
                    arg1 = ((api.T0.g$G0) self).e;
                    o0 = api.com.adguard.corelibs.network.FakeDns.$allocate();
                    ((api.com.adguard.corelibs.network.FakeDns) o0).$init(i2);
                    api.T0.g.W(arg1, o0);
                    arg1 = ((api.T0.g$G0) self).e;
                    arg1 = api.T0.g.s(arg1);
                    api.com.adguard.corelibs.proxy.ProxyUtils.setFakeDnsForOutboundProxy(arg1);
                    return o1;
                case 9:
                    o0 = ((api.T0.a) arg1).l();
                    if (o0 != null) { block = 11; continue; }
                case 10:
                    return o1;
                case 11:
                    o3 = ((api.T0.g$G0) self).e;
                    i3 = api.T0.g.Y(o3, arg1, o0);
                    if (i3 != 0) { block = 13; continue; }
                case 12:
                    arg1 = ((api.T0.g$G0) self).e;
                    o0 = api.T0.i$b.DnsProxyNotStarted;
                    api.T0.g.e(arg1, o0);
                    arg1 = api.java.lang.Boolean.FALSE;
                    return arg1;
                case 13:
                    o3 = ((api.T0.a) arg1).o();
                    if (o3 != null) { block = 15; continue; }
                case 14:
                    return o1;
                case 15:
                    o4 = ((api.T0.g$G0) self).e;
                    o4 = api.T0.g.r(o4);
                    if (o4 != null) { block = 17; continue; }
                case 16:
                    arg1 = ((api.T0.g$G0) self).e;
                    o0 = api.T0.i$b.DnsProxyIsNull;
                    api.T0.g.e(arg1, o0);
                    arg1 = api.java.lang.Boolean.FALSE;
                    return arg1;
                case 17:
                    i5 = ((api.V0.d) o4).p();
                    o5 = api.java.lang.Integer.valueOf(i5);
                    ((api.T0.a) arg1).v(o5);
                    i5 = ((api.y.c$e) o0).u();
                    if (i5 == 0) { block = 24; continue; }
                case 18:
                    o5 = ((api.y.c$e) o0).v();
                    o6 = api.T0.g$G0$a.a;
                    i5 = ((api.java.lang.Enum) o5).ordinal();
                    i5 = ((int[]) o6)[i5];
                    i6 = 1;
                    if (i5 == i6) { block = 22; continue; }
                case 19:
                    i2 = 2;
                    if (i5 != i2) { block = 21; continue; }
                case 20:
                    i2 = ((api.V0.d) o4).p();
                    o2 = api.java.lang.Integer.valueOf(i2);
                    block = 23; continue;
                case 21:
                    arg1 = api.e7.l.$allocate();
                    ((api.e7.l) arg1).$init();
                    throw (Throwable) arg1;
                case 22:
                    o2 = api.java.lang.Integer.valueOf(i2);
                case 23:
                    ((api.T0.a) arg1).x(o2);
                case 24:
                    i2 = ((api.J.i$e) o3).a();
                    if (i2 == 0) { block = 30; continue; }
                case 25:
                    i0 = ((api.y.c$e) o0).c();
                    if (i0 == 0) { block = 28; continue; }
                case 26:
                    i0 = ((api.V0.d) o4).n();
                case 27:
                    o0 = api.java.lang.Integer.valueOf(i0);
                    block = 29; continue;
                case 28:
                    i0 = ((api.V0.d) o4).p();
                    block = 27; continue;
                case 29:
                    ((api.T0.a) arg1).w(o0);
                case 30:
                    return o1;
            }
        }
    }

    /** invoke(Ljava/lang/Object;)Ljava/lang/Object; */
    public static Object invoke(Object self, Object arg1) throws Throwable {
        arg1 = bridge.Runtime.cast(arg1, api.o3.i.class);
        arg1 = ((api.T0.g$G0) self).a(arg1);
        return arg1;
    }
}
