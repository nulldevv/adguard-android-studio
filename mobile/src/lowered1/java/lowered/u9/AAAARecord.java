package lowered.u9;

/** AAAARecord.java (u9.b) */
public final class AAAARecord {
    /** [B */
    public byte[] m;

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        ((api.u9.Record) self).$init();
        return;
    }

    /** A(Lu9/u;Lu9/n;Z)V */
    public static void A(Object self, Object arg1, Object arg2, int arg3) throws Throwable {
        arg2 = ((api.u9.AAAARecord) self).m;
        ((api.u9.DNSOutput) arg1).f(arg2);
        return;
    }

    /** I()Ljava/net/InetAddress; */
    public static Object I(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    try {
                        o0 = ((api.u9.Record) self).e;
                        if (o0 != null) { block = 2; continue; }
                    } catch (caught.api.java.net.UnknownHostException error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 1:
                    try {
                        o0 = ((api.u9.AAAARecord) self).m;
                        o0 = api.java.net.InetAddress.getByAddress(o0);
                        return o0;
                    } catch (caught.api.java.net.UnknownHostException error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 2:
                    try {
                        o0 = ((api.u9.Name) o0).$toString();
                        o1 = ((api.u9.AAAARecord) self).m;
                        o0 = api.java.net.InetAddress.getByAddress(o0, o1);
                    } catch (caught.api.java.net.UnknownHostException error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 3:
                    return o0;
                case 4:
                    i0 = 0;
                    o0 = null;
                    return o0;
            }
        }
    }

    /** o()Lu9/v0; */
    public static Object o(Object self) throws Throwable {
        Object o0 = null;
        o0 = api.u9.AAAARecord.$allocate();
        ((api.u9.AAAARecord) o0).$init();
        return o0;
    }

    /** y(Lu9/s;)V */
    public static void y(Object self, Object arg1) throws Throwable {
        int i0 = 0;
        i0 = 16;
        arg1 = ((api.u9.DNSInput) arg1).f(i0);
        ((api.u9.AAAARecord) self).m = arg1;
        return;
    }

    /** z()Ljava/lang/String; */
    public static Object z(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 0;
                    o0 = null;
                case 1:
                    try {
                        o1 = ((api.u9.AAAARecord) self).m;
                        o0 = api.java.net.InetAddress.getByAddress(o0, o1);
                    } catch (caught.api.java.net.UnknownHostException error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 2:
                    o1 = ((api.java.net.InetAddress) o0).getAddress();
                    i1 = java.lang.reflect.Array.getLength(o1);
                    i2 = 4;
                    if (i1 != i2) { block = 4; continue; }
                case 3:
                    o0 = api.java.lang.StringBuffer.$allocate();
                    o1 = "0:0:0:0:0:ffff:";
                    ((api.java.lang.StringBuffer) o0).$init(o1);
                    o1 = ((api.u9.AAAARecord) self).m;
                    i2 = 12;
                    i2 = ((byte[]) o1)[i2];
                    i2 = i2 & 255;
                    i2 = i2 << 8;
                    i3 = 13;
                    i3 = ((byte[]) o1)[i3];
                    i3 = i3 & 255;
                    i2 = i2 + i3;
                    i3 = 14;
                    i3 = ((byte[]) o1)[i3];
                    i3 = i3 & 255;
                    i3 = i3 << 8;
                    i4 = 15;
                    i1 = ((byte[]) o1)[i4];
                    i1 = i1 & 255;
                    i3 = i3 + i1;
                    o1 = api.java.lang.Integer.toHexString(i2);
                    ((api.java.lang.StringBuffer) o0).append(o1);
                    i1 = 58;
                    ((api.java.lang.StringBuffer) o0).append(i1);
                    o1 = api.java.lang.Integer.toHexString(i3);
                    ((api.java.lang.StringBuffer) o0).append(o1);
                    o0 = ((api.java.lang.StringBuffer) o0).$toString();
                    return o0;
                case 4:
                    o0 = ((api.java.net.InetAddress) o0).getHostAddress();
                case 5:
                    return o0;
            }
        }
    }
}
