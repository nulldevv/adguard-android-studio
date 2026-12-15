package lowered.u9;

/** A6Record.java (u9.a) */
public final class A6Record {
    public int m;
    /** Ljava/net/InetAddress; */
    public Object n;
    /** Lu9/j0; */
    public Object o;

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        ((api.u9.Record) self).$init();
        return;
    }

    /** A(Lu9/u;Lu9/n;Z)V */
    public static void A(Object self, Object arg1, Object arg2, int arg3) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0, iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    iA2 = ((api.u9.A6Record) self).m;
                    ((api.u9.DNSOutput) arg1).l(iA2);
                    arg2 = ((api.u9.A6Record) self).n;
                    if (arg2 == null) { block = 2; continue; }
                case 1:
                    i0 = ((api.u9.A6Record) self).m;
                    i0 = 135 - i0;
                    i0 = i0 / 8;
                    arg2 = ((api.java.net.InetAddress) arg2).getAddress();
                    i1 = 16 - i0;
                    ((api.u9.DNSOutput) arg1).g(arg2, i1, i0);
                case 2:
                    arg2 = ((api.u9.A6Record) self).o;
                    if (arg2 == null) { block = 4; continue; }
                case 3:
                    i0 = 0;
                    o0 = null;
                    ((api.u9.Name) arg2).A(arg1, o0, arg3);
                case 4:
                    return;
            }
        }
    }

    /** o()Lu9/v0; */
    public static Object o(Object self) throws Throwable {
        Object o0 = null;
        o0 = api.u9.A6Record.$allocate();
        ((api.u9.A6Record) o0).$init();
        return o0;
    }

    /** y(Lu9/s;)V */
    public static void y(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.u9.DNSInput) arg1).j();
                    ((api.u9.A6Record) self).m = i0;
                    i1 = 135 - i0;
                    i1 = i1 / 8;
                    i2 = 128;
                    if (i0 >= i2) { block = 2; continue; }
                case 1:
                    i0 = 16;
                    o0 = new byte[i0];
                    i2 = 16 - i1;
                    ((api.u9.DNSInput) arg1).d(o0, i2, i1);
                    o0 = api.java.net.InetAddress.getByAddress(o0);
                    ((api.u9.A6Record) self).n = o0;
                case 2:
                    i0 = ((api.u9.A6Record) self).m;
                    if (i0 <= 0) { block = 4; continue; }
                case 3:
                    o0 = api.u9.Name.$allocate();
                    ((api.u9.Name) o0).$init$2(arg1);
                    ((api.u9.A6Record) self).o = o0;
                case 4:
                    return;
            }
        }
    }

    /** z()Ljava/lang/String; */
    public static Object z(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.java.lang.StringBuffer.$allocate();
                    ((api.java.lang.StringBuffer) o0).$init();
                    i1 = ((api.u9.A6Record) self).m;
                    ((api.java.lang.StringBuffer) o0).append$2(i1);
                    o1 = ((api.u9.A6Record) self).n;
                    o2 = " ";
                    if (o1 == null) { block = 2; continue; }
                case 1:
                    ((api.java.lang.StringBuffer) o0).append(o2);
                    o1 = ((api.u9.A6Record) self).n;
                    o1 = ((api.java.net.InetAddress) o1).getHostAddress();
                    ((api.java.lang.StringBuffer) o0).append(o1);
                case 2:
                    o1 = ((api.u9.A6Record) self).o;
                    if (o1 == null) { block = 4; continue; }
                case 3:
                    ((api.java.lang.StringBuffer) o0).append(o2);
                    o1 = ((api.u9.A6Record) self).o;
                    ((api.java.lang.StringBuffer) o0).append$2(o1);
                case 4:
                    o0 = ((api.java.lang.StringBuffer) o0).$toString();
                    return o0;
            }
        }
    }
}
