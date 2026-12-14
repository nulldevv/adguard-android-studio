package O6;

/** BuiltInsLoader.kt */
public final class a$a$a extends kotlin.jvm.internal.r implements B6.a {
    public static final O6.a$a$a e;

    static {
        O6.a$a$a item = new O6.a$a$a();
        e = item;
    }

    public a$a$a() {
        super(0);
    }

    public final O6.a a() {
        Class type = O6.a.class;
        ClassLoader classLoader = type.getClassLoader();
        java.util.ServiceLoader serviceLoader = java.util.ServiceLoader.load(type, classLoader);
        kotlin.jvm.internal.p.c((Object) serviceLoader);
        Object object = n6.q.n0((Iterable) serviceLoader);
        O6.a item = (O6.a) object;
        if (item == null) {
            IllegalStateException illegalStateException = new IllegalStateException("No BuiltInsLoader implementation was found. Please ensure that the META-INF/services/ is not stripped from your application and that the Java virtual machine is not running under a security manager");
            throw illegalStateException;
        }
        return item;
    }

    public Object invoke() {
        O6.a item = this.a();
        return item;
    }
}
