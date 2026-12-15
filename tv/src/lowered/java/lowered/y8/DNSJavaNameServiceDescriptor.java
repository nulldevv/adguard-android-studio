package lowered.y8;

/** DNSJavaNameServiceDescriptor.java (y8.b) */
public final class DNSJavaNameServiceDescriptor {
    /** Lsun/net/spi/nameservice/NameService; */
    public static Object a;
    /** Ljava/lang/Class; */
    public static Object b;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.y8.DNSJavaNameServiceDescriptor.b;
                    o1 = "sun.net.spi.nameservice.NameService";
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    o0 = api.y8.DNSJavaNameServiceDescriptor.a(o1);
                    api.y8.DNSJavaNameServiceDescriptor.b = o0;
                case 2:
                    o0 = ((api.java.lang.Class) o0).getClassLoader();
                    o2 = api.y8.DNSJavaNameServiceDescriptor.b;
                    if (o2 != null) { block = 4; continue; }
                case 3:
                    o2 = api.y8.DNSJavaNameServiceDescriptor.a(o1);
                    api.y8.DNSJavaNameServiceDescriptor.b = o2;
                case 4:
                    o1 = new api.java.lang.Class[] {(api.java.lang.Class) o2};
                    o2 = api.y8.DNSJavaNameService.$allocate();
                    ((api.y8.DNSJavaNameService) o2).$init();
                    o0 = api.java.lang.reflect.Proxy.newProxyInstance(o0, o1, o2);
                    o0 = bridge.Runtime.cast(o0, api.sun.net.spi.nameservice.NameService.class);
                    api.y8.DNSJavaNameServiceDescriptor.a = o0;
                    return;
            }
        }
    }

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        ((api.java.lang.Object) self).$init();
        return;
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
}
