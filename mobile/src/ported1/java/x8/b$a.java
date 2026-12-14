package x8;

/** BuiltInsLoaderImpl.kt */
public final class b$a extends kotlin.jvm.internal.m implements kotlin.jvm.functions.Function1 {
    public b$a(Object object) {
        super(1, object);
    }

    public final java.io.InputStream b(String p0) {
        kotlin.jvm.internal.p.g((Object) p0, "p0");
        Object object = this.receiver;
        x8.d item = (x8.d) object;
        return item.a(p0);
    }

    public final String getName() {
        return "loadResource";
    }

    public final A7.e getOwner() {
        Class type = x8.d.class;
        kotlin.reflect.KClass kClass = kotlin.jvm.internal.H.b(type);
        return kClass;
    }

    public final String getSignature() {
        return "loadResource(Ljava/lang/String;)Ljava/io/InputStream;";
    }

    public Object invoke(Object object) {
        String text = (String) object;
        java.io.InputStream inputStream = this.b(text);
        return inputStream;
    }
}
