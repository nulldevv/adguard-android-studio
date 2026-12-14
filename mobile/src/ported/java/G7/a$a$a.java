package G7;

/** BuiltInsLoader.kt */
public final class a$a$a extends kotlin.jvm.internal.r implements t7.a {
    public static final G7.a$a$a e;

    static {
        G7.a$a$a item = new G7.a$a$a();
        e = item;
    }

    public a$a$a() {
        super(0);
    }

    public final G7.a a() {
        Class type = G7.a.class;
        ClassLoader classLoader = type.getClassLoader();
        java.util.ServiceLoader serviceLoader = java.util.ServiceLoader.load(type, classLoader);
        kotlin.jvm.internal.p.d((Object) serviceLoader);
        Object object = f7.q.m0((Iterable) serviceLoader);
        G7.a item = (G7.a) object;
        if (item == null) {
            IllegalStateException illegalStateException = new IllegalStateException("No BuiltInsLoader implementation was found. Please ensure that the META-INF/services/ is not stripped from your application and that the Java virtual machine is not running under a security manager");
            throw illegalStateException;
        }
        return item;
    }

    public Object invoke() {
        G7.a item = this.a();
        return item;
    }
}
