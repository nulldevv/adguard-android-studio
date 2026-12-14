package lowered.x8;

/** x8.g */
public final class g {

    /** a(I)I */
    public static int a(int arg1) throws Throwable {
        Object o0 = null, oA0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 1;
                    if (arg1 != i0) { block = 2; continue; }
                case 1:
                    arg1 = 4;
                    return arg1;
                case 2:
                    i0 = 2;
                    if (arg1 != i0) { block = 4; continue; }
                case 3:
                    arg1 = 16;
                    return arg1;
                case 4:
                    oA0 = api.java.lang.IllegalArgumentException.$allocate();
                    o0 = "unknown address family";
                    ((api.java.lang.IllegalArgumentException) oA0).$init(o0);
                    throw (Throwable) oA0;
            }
        }
    }

    /** b(Ljava/net/InetAddress;)I */
    public static int b(Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = (arg1 instanceof api.java.net.Inet4Address ? 1 : 0);
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    iA0 = 1;
                    return iA0;
                case 2:
                    iA0 = (arg1 instanceof api.java.net.Inet6Address ? 1 : 0);
                    if (iA0 == 0) { block = 4; continue; }
                case 3:
                    iA0 = 2;
                    return iA0;
                case 4:
                    arg1 = api.java.lang.IllegalArgumentException.$allocate();
                    o0 = "unknown address family";
                    ((api.java.lang.IllegalArgumentException) arg1).$init(o0);
                    throw (Throwable) arg1;
            }
        }
    }

    /** c([B)Ljava/lang/String; */
    public static Object c(Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0, i2 = 0, iA0 = 0;
        o0 = api.java.lang.StringBuffer.$allocate();
        ((api.java.lang.StringBuffer) o0).$init();
        i1 = 0;
        o1 = null;
        i1 = ((byte[]) arg1)[i1];
        i1 = i1 & 255;
        ((api.java.lang.StringBuffer) o0).append$2(i1);
        o1 = ".";
        ((api.java.lang.StringBuffer) o0).append(o1);
        i2 = 1;
        i2 = ((byte[]) arg1)[i2];
        i2 = i2 & 255;
        ((api.java.lang.StringBuffer) o0).append$2(i2);
        ((api.java.lang.StringBuffer) o0).append(o1);
        i2 = 2;
        i2 = ((byte[]) arg1)[i2];
        i2 = i2 & 255;
        ((api.java.lang.StringBuffer) o0).append$2(i2);
        ((api.java.lang.StringBuffer) o0).append(o1);
        i1 = 3;
        iA0 = ((byte[]) arg1)[i1];
        iA0 = iA0 & 255;
        ((api.java.lang.StringBuffer) o0).append$2(iA0);
        arg1 = ((api.java.lang.StringBuffer) o0).$toString();
        return arg1;
    }

    /** d(Ljava/net/InetAddress;I)Ljava/net/InetAddress; */
    public static Object d(Object arg1, int arg2) throws Throwable {
        Object o3 = null, oA1 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = api.x8.g.b(arg1);
                    i0 = api.x8.g.a(i0);
                    i0 = i0 * 8;
                    if (arg2 < 0) { block = 14; continue; }
                case 1:
                    if (arg2 > i0) { block = 14; continue; }
                case 2:
                    if (arg2 != i0) { block = 4; continue; }
                case 3:
                    return arg1;
                case 4:
                    arg1 = ((api.java.net.InetAddress) arg1).getAddress();
                    i0 = arg2 / 8;
                    i1 = i0 + 1;
                case 5:
                    i2 = java.lang.reflect.Array.getLength(arg1);
                    i3 = 0;
                    o3 = null;
                    if (i1 >= i2) { block = 7; continue; }
                case 6:
                    ((byte[]) arg1)[i1] = (byte) i3;
                    i1 = i1 + 1;
                    block = 5; continue;
                case 7:
                    arg2 = arg2 % 8;
                    i1 = i3;
                case 8:
                    if (i3 >= arg2) { block = 10; continue; }
                case 9:
                    i2 = 7 - i3;
                    i4 = 1;
                    i2 = i4 << i2;
                    i1 = i1 | i2;
                    i3 = i3 + 1;
                    block = 8; continue;
                case 10:
                    arg2 = ((byte[]) arg1)[i0];
                    arg2 = arg2 & i1;
                    arg2 = (byte) arg2;
                    ((byte[]) arg1)[i0] = (byte) arg2;
                case 11:
                    try {
                        arg1 = api.java.net.InetAddress.getByAddress(arg1);
                    } catch (caught.api.java.net.UnknownHostException error) {
                        caughtError = error;
                        block = 13; continue;
                    }
                case 12:
                    return arg1;
                case 13:
                    arg1 = api.java.lang.IllegalArgumentException.$allocate();
                    oA1 = "invalid address";
                    ((api.java.lang.IllegalArgumentException) arg1).$init(oA1);
                    throw (Throwable) arg1;
                case 14:
                    arg1 = api.java.lang.IllegalArgumentException.$allocate();
                    oA1 = "invalid mask length";
                    ((api.java.lang.IllegalArgumentException) arg1).$init(oA1);
                    throw (Throwable) arg1;
            }
        }
    }
}
