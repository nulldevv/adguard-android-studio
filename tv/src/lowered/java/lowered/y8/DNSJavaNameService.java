package lowered.y8;

/** DNSJavaNameService.java (y8.a) */
public final class DNSJavaNameService {
    /** Ljava/lang/Class; */
    public static Object b;
    /** Ljava/lang/Class; */
    public static Object c;
    public boolean a;

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null;
        int i0 = 0, i1 = 0, i5 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.java.lang.Object) self).$init();
                    i0 = 0;
                    o0 = null;
                    ((api.y8.DNSJavaNameService) self).a = i0;
                    o1 = "sun.net.spi.nameservice.nameservers";
                    o1 = api.java.lang.System.getProperty(o1);
                    o2 = "sun.net.spi.nameservice.domain";
                    o2 = api.java.lang.System.getProperty(o2);
                    o3 = "java.net.preferIPv6Addresses";
                    o3 = api.java.lang.System.getProperty(o3);
                    if (o1 == null) { block = 7; continue; }
                case 1:
                    o4 = api.java.util.StringTokenizer.$allocate();
                    o5 = ",";
                    ((api.java.util.StringTokenizer) o4).$init(o1, o5);
                    i1 = ((api.java.util.StringTokenizer) o4).countTokens();
                    o1 = new api.java.lang.String[i1];
                case 2:
                    i5 = ((api.java.util.StringTokenizer) o4).hasMoreTokens();
                    if (i5 == 0) { block = 4; continue; }
                case 3:
                    i5 = i0 + 1;
                    o6 = ((api.java.util.StringTokenizer) o4).nextToken();
                    ((Object[]) o1)[i0] = o6;
                    i0 = i5;
                    block = 2; continue;
                case 4:
                    try {
                        o0 = api.x8.ExtendedResolver.$allocate();
                        ((api.x8.ExtendedResolver) o0).$init(o1);
                        api.x8.Lookup.l(o0);
                    } catch (caught.api.java.net.UnknownHostException error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 5:
                    block = 7; continue;
                case 6:
                    o0 = api.java.lang.System.err;
                    o1 = "DNSJavaNameService: invalid sun.net.spi.nameservice.nameservers";
                    ((api.java.io.PrintStream) o0).println(o1);
                case 7:
                    if (o2 == null) { block = 11; continue; }
                case 8:
                    try {
                        o0 = new api.java.lang.String[] {(api.java.lang.String) o2};
                        api.x8.Lookup.m(o0);
                    } catch (caught.x8.TextParseException error) {
                        caughtError = error;
                        block = 10; continue;
                    }
                case 9:
                    block = 11; continue;
                case 10:
                    o0 = api.java.lang.System.err;
                    o1 = "DNSJavaNameService: invalid sun.net.spi.nameservice.domain";
                    ((api.java.io.PrintStream) o0).println(o1);
                case 11:
                    if (o3 == null) { block = 14; continue; }
                case 12:
                    o0 = "true";
                    i0 = ((api.java.lang.String) o3).equalsIgnoreCase(o0);
                    if (i0 == 0) { block = 14; continue; }
                case 13:
                    i0 = 1;
                    ((api.y8.DNSJavaNameService) self).a = i0;
                case 14:
                    return;
            }
        }
    }

    /** a(Ljava/lang/String;)Ljava/lang/Class; */
    public static Object a(Object arg1) throws Throwable {
        Object o0 = null;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    try {
                        arg1 = api.java.lang.Class.forName(arg1);
                    } catch (caught.api.java.lang.ClassNotFoundException error) {
                        caughtError = error;
                        block = 2; continue;
                    }
                case 1:
                    return arg1;
                case 2:
                    arg1 = caughtError;
                    o0 = api.java.lang.NoClassDefFoundError.$allocate();
                    ((api.java.lang.NoClassDefFoundError) o0).$init();
                    arg1 = ((api.java.lang.Throwable) o0).initCause(arg1);
                    throw (Throwable) arg1;
            }
        }
    }

    /** b([B)Ljava/lang/String; */
    public static Object b(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg1 = api.java.net.InetAddress.getByAddress(arg1);
                    arg1 = api.x8.ReverseMap.a(arg1);
                    o0 = api.x8.Lookup.$allocate();
                    i1 = 12;
                    ((api.x8.Lookup) o0).$init(arg1, i1);
                    arg1 = ((api.x8.Lookup) o0).k();
                    if (arg1 == null) { block = 2; continue; }
                case 1:
                    i0 = 0;
                    o0 = null;
                    arg1 = ((Object[]) arg1)[i0];
                    arg1 = bridge.Runtime.cast(arg1, api.x8.PTRRecord.class);
                    arg1 = ((api.x8.PTRRecord) arg1).J();
                    arg1 = ((api.x8.Name) arg1).$toString();
                    return arg1;
                case 2:
                    arg1 = api.java.net.UnknownHostException.$allocate();
                    ((api.java.net.UnknownHostException) arg1).$init();
                    throw (Throwable) arg1;
            }
        }
    }

    /** c(Ljava/lang/String;)[Ljava/net/InetAddress; */
    public static Object c(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, iA1 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    try {
                        o0 = api.x8.Name.$allocate();
                        ((api.x8.Name) o0).$init(arg1);
                    } catch (caught.x8.TextParseException error) {
                        caughtError = error;
                        block = 18; continue;
                    }
                case 1:
                    i1 = ((api.y8.DNSJavaNameService) self).a;
                    i2 = 28;
                    if (i1 == 0) { block = 3; continue; }
                case 2:
                    o1 = api.x8.Lookup.$allocate();
                    ((api.x8.Lookup) o1).$init(o0, i2);
                    o1 = ((api.x8.Lookup) o1).k();
                    block = 4; continue;
                case 3:
                    i1 = 0;
                    o1 = null;
                case 4:
                    if (o1 != null) { block = 6; continue; }
                case 5:
                    o1 = api.x8.Lookup.$allocate();
                    i3 = 1;
                    ((api.x8.Lookup) o1).$init(o0, i3);
                    o1 = ((api.x8.Lookup) o1).k();
                case 6:
                    if (o1 != null) { block = 9; continue; }
                case 7:
                    i3 = ((api.y8.DNSJavaNameService) self).a;
                    if (i3 != 0) { block = 9; continue; }
                case 8:
                    o1 = api.x8.Lookup.$allocate();
                    ((api.x8.Lookup) o1).$init(o0, i2);
                    o1 = ((api.x8.Lookup) o1).k();
                case 9:
                    if (o1 == null) { block = 17; continue; }
                case 10:
                    iA1 = java.lang.reflect.Array.getLength(o1);
                    arg1 = new api.java.net.InetAddress[iA1];
                    i0 = 0;
                    o0 = null;
                case 11:
                    i2 = java.lang.reflect.Array.getLength(o1);
                    if (i0 >= i2) { block = 16; continue; }
                case 12:
                    o2 = ((Object[]) o1)[i0];
                    i3 = (o2 instanceof api.x8.ARecord ? 1 : 0);
                    if (i3 == 0) { block = 14; continue; }
                case 13:
                    o2 = bridge.Runtime.cast(o2, api.x8.ARecord.class);
                    o2 = ((api.x8.ARecord) o2).J();
                    ((Object[]) arg1)[i0] = o2;
                    block = 15; continue;
                case 14:
                    o2 = bridge.Runtime.cast(o2, api.x8.AAAARecord.class);
                    o2 = ((api.x8.AAAARecord) o2).I();
                    ((Object[]) arg1)[i0] = o2;
                case 15:
                    i0 = i0 + 1;
                    block = 11; continue;
                case 16:
                    return arg1;
                case 17:
                    o0 = api.java.net.UnknownHostException.$allocate();
                    ((api.java.net.UnknownHostException) o0).$init(arg1);
                    throw (Throwable) o0;
                case 18:
                    o0 = api.java.net.UnknownHostException.$allocate();
                    ((api.java.net.UnknownHostException) o0).$init(arg1);
                    throw (Throwable) o0;
            }
        }
    }

    /** invoke(Ljava/lang/Object;Ljava/lang/reflect/Method;[Ljava/lang/Object;)Ljava/lang/Object; */
    public static Object invoke(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, iA1 = 0, iA2 = 0, iA3 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    try {
                        arg1 = ((api.java.lang.reflect.Method) arg2).getName();
                        o0 = "getHostByAddr";
                        iA1 = ((api.java.lang.String) arg1).$equals(o0);
                        i0 = 0;
                        o0 = null;
                        if (iA1 == 0) { block = 3; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 2; continue;
                    }
                case 1:
                    try {
                        arg1 = ((Object[]) arg3)[i0];
                        arg1 = bridge.Runtime.cast(arg1, byte[].class);
                        arg1 = ((api.y8.DNSJavaNameService) self).b(arg1);
                        return arg1;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 2; continue;
                    }
                case 2:
                    try {
                        arg1 = caughtError;
                        block = 17; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 2; continue;
                    }
                case 3:
                    try {
                        arg1 = ((api.java.lang.reflect.Method) arg2).getName();
                        o1 = "lookupAllHostAddr";
                        iA1 = ((api.java.lang.String) arg1).$equals(o1);
                        if (iA1 == 0) { block = 16; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 2; continue;
                    }
                case 4:
                    try {
                        arg1 = ((Object[]) arg3)[i0];
                        arg1 = bridge.Runtime.cast(arg1, api.java.lang.String.class);
                        arg1 = ((api.y8.DNSJavaNameService) self).c(arg1);
                        arg2 = ((api.java.lang.reflect.Method) arg2).getReturnType();
                        arg3 = api.y8.DNSJavaNameService.b;
                        if (arg3 != null) { block = 6; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 2; continue;
                    }
                case 5:
                    try {
                        arg3 = "[Ljava.net.InetAddress;";
                        arg3 = api.y8.DNSJavaNameService.a(arg3);
                        api.y8.DNSJavaNameService.b = arg3;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 2; continue;
                    }
                case 6:
                    try {
                        iA3 = ((api.java.lang.Object) arg2).$equals(arg3);
                        if (iA3 == 0) { block = 8; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 2; continue;
                    }
                case 7:
                    try {
                        return arg1;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 2; continue;
                    }
                case 8:
                    try {
                        arg3 = api.y8.DNSJavaNameService.c;
                        if (arg3 != null) { block = 10; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 2; continue;
                    }
                case 9:
                    try {
                        arg3 = "[[B";
                        arg3 = api.y8.DNSJavaNameService.a(arg3);
                        api.y8.DNSJavaNameService.c = arg3;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 2; continue;
                    }
                case 10:
                    try {
                        iA2 = ((api.java.lang.Object) arg2).$equals(arg3);
                        if (iA2 == 0) { block = 16; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 2; continue;
                    }
                case 11:
                    try {
                        iA2 = java.lang.reflect.Array.getLength(arg1);
                        arg3 = new byte[iA2][];
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 2; continue;
                    }
                case 12:
                    try {
                        if (i0 >= iA2) { block = 15; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 2; continue;
                    }
                case 13:
                    try {
                        o1 = ((Object[]) arg1)[i0];
                        o1 = ((api.java.net.InetAddress) o1).getAddress();
                        ((Object[]) arg3)[i0] = o1;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 2; continue;
                    }
                case 14:
                    i0 = i0 + 1;
                    block = 12; continue;
                case 15:
                    return arg3;
                case 16:
                    arg1 = api.java.lang.IllegalArgumentException.$allocate();
                    arg2 = "Unknown function name or arguments.";
                    ((api.java.lang.IllegalArgumentException) arg1).$init(arg2);
                    throw (Throwable) arg1;
                case 17:
                    arg2 = api.java.lang.System.err;
                    arg3 = "DNSJavaNameService: Unexpected error.";
                    ((api.java.io.PrintStream) arg2).println(arg3);
                    ((api.java.lang.Throwable) arg1).printStackTrace();
                    throw (Throwable) arg1;
            }
        }
    }
}
