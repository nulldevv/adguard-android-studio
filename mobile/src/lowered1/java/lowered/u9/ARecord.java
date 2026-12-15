package lowered.u9;

/** ARecord.java (u9.f) */
public final class ARecord {
    public int m;

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        ((api.u9.Record) self).$init();
        return;
    }

    /** I([B)I */
    public static int I(Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0, iA0 = 0;
        i0 = 0;
        o0 = null;
        i0 = ((byte[]) arg1)[i0];
        i0 = i0 & 255;
        i0 = i0 << 24;
        i1 = 1;
        i1 = ((byte[]) arg1)[i1];
        i1 = i1 & 255;
        i1 = i1 << 16;
        i0 = i0 | i1;
        i1 = 2;
        i1 = ((byte[]) arg1)[i1];
        i1 = i1 & 255;
        i1 = i1 << 8;
        i0 = i0 | i1;
        i1 = 3;
        iA0 = ((byte[]) arg1)[i1];
        iA0 = iA0 & 255;
        iA0 = iA0 | i0;
        return iA0;
    }

    /** K(I)[B */
    public static Object K(int arg1) throws Throwable {
        Object o3 = null, o4 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0;
        i0 = arg1 >>> 24;
        i0 = i0 & 255;
        i0 = (byte) i0;
        i1 = arg1 >>> 16;
        i1 = i1 & 255;
        i1 = (byte) i1;
        i2 = arg1 >>> 8;
        i2 = i2 & 255;
        i2 = (byte) i2;
        arg1 = arg1 & 255;
        arg1 = (byte) arg1;
        i3 = 4;
        o3 = new byte[i3];
        i4 = 0;
        o4 = null;
        ((byte[]) o3)[i4] = (byte) i0;
        i0 = 1;
        ((byte[]) o3)[i0] = (byte) i1;
        i0 = 2;
        ((byte[]) o3)[i0] = (byte) i2;
        i0 = 3;
        ((byte[]) o3)[i0] = (byte) arg1;
        return o3;
    }

    /** A(Lu9/u;Lu9/n;Z)V */
    public static void A(Object self, Object arg1, Object arg2, int arg3) throws Throwable {
        int iA2 = 0;
        long l0 = 0L, lA2 = 0L;
        iA2 = ((api.u9.ARecord) self).m;
        lA2 = (long) iA2;
        l0 = 4294967295L;
        lA2 = lA2 & l0;
        ((api.u9.DNSOutput) arg1).k(lA2);
        return;
    }

    /** J()Ljava/net/InetAddress; */
    public static Object J(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0;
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
                        i0 = ((api.u9.ARecord) self).m;
                        o0 = api.u9.ARecord.K(i0);
                        o0 = api.java.net.InetAddress.getByAddress(o0);
                        return o0;
                    } catch (caught.api.java.net.UnknownHostException error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 2:
                    try {
                        o0 = ((api.u9.Name) o0).$toString();
                        i1 = ((api.u9.ARecord) self).m;
                        o1 = api.u9.ARecord.K(i1);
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
        o0 = api.u9.ARecord.$allocate();
        ((api.u9.ARecord) o0).$init();
        return o0;
    }

    /** y(Lu9/s;)V */
    public static void y(Object self, Object arg1) throws Throwable {
        int i0 = 0, iA1 = 0;
        i0 = 4;
        arg1 = ((api.u9.DNSInput) arg1).f(i0);
        iA1 = api.u9.ARecord.I(arg1);
        ((api.u9.ARecord) self).m = iA1;
        return;
    }

    /** z()Ljava/lang/String; */
    public static Object z(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = ((api.u9.ARecord) self).m;
        o0 = api.u9.ARecord.K(i0);
        o0 = api.u9.Address.c(o0);
        return o0;
    }
}
