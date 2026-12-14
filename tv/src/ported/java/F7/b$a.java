package F7;

/** BuiltInsLoaderImpl.kt */
public final class b$a extends kotlin.jvm.internal.m implements kotlin.jvm.functions.Function1 {
    public b$a(Object object) {
        super(1, object);
    }

    public final String getName() {
        return "loadResource";
    }

    public final I6.e getOwner() {
        Class type = F7.d.class;
        kotlin.reflect.KClass kClass = kotlin.jvm.internal.G.b(type);
        return kClass;
    }

    public final String getSignature() {
        return "loadResource(Ljava/lang/String;)Ljava/io/InputStream;";
    }

    public Object invoke(Object object) {
        String text = (String) object;
        java.io.InputStream inputStream = this.t(text);
        return inputStream;
    }

    public final java.io.InputStream t(String p0) {
        kotlin.jvm.internal.p.f((Object) p0, "p0");
        Object object = this.receiver;
        F7.d item = (F7.d) object;
        return item.a(p0);
    }
}
