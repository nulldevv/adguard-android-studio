package lowered.E;

/** E.j$a */
public final class j$a {
    /** [I */
    public static int[] a;
    /** [I */
    public static int[] b;
    /** [I */
    public static int[] c;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.com.adguard.corelibs.proxy.RequestStatus.values();
                    i0 = java.lang.reflect.Array.getLength(o0);
                    o0 = new int[i0];
                    i1 = 1;
                case 1:
                    try {
                        o2 = api.com.adguard.corelibs.proxy.RequestStatus.BLOCKED;
                        i2 = ((api.java.lang.Enum) o2).ordinal();
                        ((int[]) o0)[i2] = i1;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 2; continue;
                    }
                case 2:
                    i2 = 2;
                case 3:
                    try {
                        o3 = api.com.adguard.corelibs.proxy.RequestStatus.ALLOWED;
                        i3 = ((api.java.lang.Enum) o3).ordinal();
                        ((int[]) o0)[i3] = i2;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 4:
                    i3 = 3;
                case 5:
                    try {
                        o4 = api.com.adguard.corelibs.proxy.RequestStatus.MODIFIED_META;
                        i4 = ((api.java.lang.Enum) o4).ordinal();
                        ((int[]) o0)[i4] = i3;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 6:
                    i4 = 4;
                case 7:
                    try {
                        o5 = api.com.adguard.corelibs.proxy.RequestStatus.MODIFIED_CONTENT;
                        i5 = ((api.java.lang.Enum) o5).ordinal();
                        ((int[]) o0)[i5] = i4;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 8:
                    i5 = 5;
                case 9:
                    try {
                        o6 = api.com.adguard.corelibs.proxy.RequestStatus.FAILED;
                        i6 = ((api.java.lang.Enum) o6).ordinal();
                        ((int[]) o0)[i6] = i5;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 10; continue;
                    }
                case 10:
                    i6 = 6;
                case 11:
                    try {
                        o7 = api.com.adguard.corelibs.proxy.RequestStatus.NONE;
                        i7 = ((api.java.lang.Enum) o7).ordinal();
                        ((int[]) o0)[i7] = i6;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 12; continue;
                    }
                case 12:
                    api.E.j$a.a = o0;
                    o0 = api.com.adguard.corelibs.network.Protocol.values();
                    i0 = java.lang.reflect.Array.getLength(o0);
                    o0 = new int[i0];
                case 13:
                    try {
                        o7 = api.com.adguard.corelibs.network.Protocol.HTTP1;
                        i7 = ((api.java.lang.Enum) o7).ordinal();
                        ((int[]) o0)[i7] = i1;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 14; continue;
                    }
                case 14:
                    try {
                        o7 = api.com.adguard.corelibs.network.Protocol.HTTP2;
                        i7 = ((api.java.lang.Enum) o7).ordinal();
                        ((int[]) o0)[i7] = i2;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 15; continue;
                    }
                case 15:
                    try {
                        o7 = api.com.adguard.corelibs.network.Protocol.HTTP3;
                        i7 = ((api.java.lang.Enum) o7).ordinal();
                        ((int[]) o0)[i7] = i3;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 16; continue;
                    }
                case 16:
                    try {
                        o7 = api.com.adguard.corelibs.network.Protocol.TLS;
                        i7 = ((api.java.lang.Enum) o7).ordinal();
                        ((int[]) o0)[i7] = i4;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 17; continue;
                    }
                case 17:
                    try {
                        o4 = api.com.adguard.corelibs.network.Protocol.TCP;
                        i4 = ((api.java.lang.Enum) o4).ordinal();
                        ((int[]) o0)[i4] = i5;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 18; continue;
                    }
                case 18:
                    try {
                        o4 = api.com.adguard.corelibs.network.Protocol.UDP;
                        i4 = ((api.java.lang.Enum) o4).ordinal();
                        ((int[]) o0)[i4] = i6;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 19; continue;
                    }
                case 19:
                    try {
                        o4 = api.com.adguard.corelibs.network.Protocol.GQUIC;
                        i4 = ((api.java.lang.Enum) o4).ordinal();
                        i5 = 7;
                        ((int[]) o0)[i4] = i5;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 20; continue;
                    }
                case 20:
                    try {
                        o4 = api.com.adguard.corelibs.network.Protocol.IQUIC;
                        i4 = ((api.java.lang.Enum) o4).ordinal();
                        i5 = 8;
                        ((int[]) o0)[i4] = i5;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 21; continue;
                    }
                case 21:
                    try {
                        o4 = api.com.adguard.corelibs.network.Protocol.STUN_TURN;
                        i4 = ((api.java.lang.Enum) o4).ordinal();
                        i5 = 9;
                        ((int[]) o0)[i4] = i5;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 22; continue;
                    }
                case 22:
                    api.E.j$a.b = o0;
                    o0 = api.E.o.values();
                    i0 = java.lang.reflect.Array.getLength(o0);
                    o0 = new int[i0];
                case 23:
                    try {
                        o4 = api.E.o.WebRequest;
                        i4 = ((api.java.lang.Enum) o4).ordinal();
                        ((int[]) o0)[i4] = i1;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 24; continue;
                    }
                case 24:
                    try {
                        o1 = api.E.o.TunnelRequest;
                        i1 = ((api.java.lang.Enum) o1).ordinal();
                        ((int[]) o0)[i1] = i2;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 25; continue;
                    }
                case 25:
                    try {
                        o1 = api.E.o.Connection;
                        i1 = ((api.java.lang.Enum) o1).ordinal();
                        ((int[]) o0)[i1] = i3;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 26; continue;
                    }
                case 26:
                    api.E.j$a.c = o0;
                    return;
            }
        }
    }
}
