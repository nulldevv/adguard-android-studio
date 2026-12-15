package lowered.x8;

/** ClientSubnetOption.java (x8.l) */
public final class ClientSubnetOption {
    public int b;
    public int c;
    public int d;
    /** Ljava/net/InetAddress; */
    public Object e;

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        int i0 = 0;
        i0 = 8;
        ((api.x8.EDNSOption) self).$init(i0);
        return;
    }

    /** c(Lx8/s;)V */
    public static void c(Object self, Object arg1) throws Throwable {
        Object o0 = null, o2 = null, o3 = null;
        int i0 = 0, i1 = 0, i3 = 0, iA1 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.x8.DNSInput) arg1).h();
                    ((api.x8.ClientSubnetOption) self).b = i0;
                    i1 = 1;
                    if (i0 == i1) { block = 4; continue; }
                case 1:
                    i1 = 2;
                    if (i0 != i1) { block = 3; continue; }
                case 2:
                    block = 4; continue;
                case 3:
                    arg1 = api.x8.WireParseException.$allocate();
                    o0 = "unknown address family";
                    ((api.x8.WireParseException) arg1).$init(o0);
                    throw (Throwable) arg1;
                case 4:
                    i0 = ((api.x8.DNSInput) arg1).j();
                    ((api.x8.ClientSubnetOption) self).c = i0;
                    i1 = ((api.x8.ClientSubnetOption) self).b;
                    i1 = api.x8.Address.a(i1);
                    i1 = i1 * 8;
                    if (i0 > i1) { block = 15; continue; }
                case 5:
                    i0 = ((api.x8.DNSInput) arg1).j();
                    ((api.x8.ClientSubnetOption) self).d = i0;
                    i1 = ((api.x8.ClientSubnetOption) self).b;
                    i1 = api.x8.Address.a(i1);
                    i1 = i1 * 8;
                    if (i0 > i1) { block = 14; continue; }
                case 6:
                    arg1 = ((api.x8.DNSInput) arg1).e();
                    i0 = java.lang.reflect.Array.getLength(arg1);
                    i1 = ((api.x8.ClientSubnetOption) self).c;
                    i1 = i1 + 7;
                    i1 = i1 / 8;
                    o2 = "invalid address";
                    if (i0 != i1) { block = 13; continue; }
                case 7:
                    i0 = ((api.x8.ClientSubnetOption) self).b;
                    i0 = api.x8.Address.a(i0);
                    o0 = new byte[i0];
                    i1 = java.lang.reflect.Array.getLength(arg1);
                    i3 = 0;
                    o3 = null;
                    api.java.lang.System.arraycopy(arg1, i3, o0, i3, i1);
                case 8:
                    try {
                        arg1 = api.java.net.InetAddress.getByAddress(o0);
                        ((api.x8.ClientSubnetOption) self).e = arg1;
                    } catch (caught.api.java.net.UnknownHostException error) {
                        caughtError = error;
                        block = 12; continue;
                    }
                case 9:
                    i0 = ((api.x8.ClientSubnetOption) self).c;
                    arg1 = api.x8.Address.d(arg1, i0);
                    o0 = ((api.x8.ClientSubnetOption) self).e;
                    iA1 = ((api.java.net.InetAddress) arg1).$equals(o0);
                    if (iA1 == 0) { block = 11; continue; }
                case 10:
                    return;
                case 11:
                    arg1 = api.x8.WireParseException.$allocate();
                    o0 = "invalid padding";
                    ((api.x8.WireParseException) arg1).$init(o0);
                    throw (Throwable) arg1;
                case 12:
                    arg1 = caughtError;
                    o0 = api.x8.WireParseException.$allocate();
                    ((api.x8.WireParseException) o0).$init(o2, arg1);
                    throw (Throwable) o0;
                case 13:
                    arg1 = api.x8.WireParseException.$allocate();
                    ((api.x8.WireParseException) arg1).$init(o2);
                    throw (Throwable) arg1;
                case 14:
                    arg1 = api.x8.WireParseException.$allocate();
                    o0 = "invalid scope netmask";
                    ((api.x8.WireParseException) arg1).$init(o0);
                    throw (Throwable) arg1;
                case 15:
                    arg1 = api.x8.WireParseException.$allocate();
                    o0 = "invalid source netmask";
                    ((api.x8.WireParseException) arg1).$init(o0);
                    throw (Throwable) arg1;
            }
        }
    }

    /** d()Ljava/lang/String; */
    public static Object d(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = api.java.lang.StringBuffer.$allocate();
        ((api.java.lang.StringBuffer) o0).$init();
        o1 = ((api.x8.ClientSubnetOption) self).e;
        o1 = ((api.java.net.InetAddress) o1).getHostAddress();
        ((api.java.lang.StringBuffer) o0).append(o1);
        o1 = "/";
        ((api.java.lang.StringBuffer) o0).append(o1);
        i1 = ((api.x8.ClientSubnetOption) self).c;
        ((api.java.lang.StringBuffer) o0).append$2(i1);
        o1 = ", scope netmask ";
        ((api.java.lang.StringBuffer) o0).append(o1);
        i1 = ((api.x8.ClientSubnetOption) self).d;
        ((api.java.lang.StringBuffer) o0).append$2(i1);
        o0 = ((api.java.lang.StringBuffer) o0).$toString();
        return o0;
    }

    /** e(Lx8/u;)V */
    public static void e(Object self, Object arg1) throws Throwable {
        Object o0 = null, o2 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        i0 = ((api.x8.ClientSubnetOption) self).b;
        ((api.x8.DNSOutput) arg1).i(i0);
        i0 = ((api.x8.ClientSubnetOption) self).c;
        ((api.x8.DNSOutput) arg1).l(i0);
        i0 = ((api.x8.ClientSubnetOption) self).d;
        ((api.x8.DNSOutput) arg1).l(i0);
        o0 = ((api.x8.ClientSubnetOption) self).e;
        o0 = ((api.java.net.InetAddress) o0).getAddress();
        i1 = ((api.x8.ClientSubnetOption) self).c;
        i1 = i1 + 7;
        i1 = i1 / 8;
        i2 = 0;
        o2 = null;
        ((api.x8.DNSOutput) arg1).g(o0, i2, i1);
        return;
    }
}
