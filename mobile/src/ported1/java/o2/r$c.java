package o2;

/** ExtensionsCatalog.kt */
public final class r$c extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final String e;

    public r$c(String text) {
        super(1);
        this.e = text;
    }

    public final void a(android.os.Bundle bundle) {
        kotlin.jvm.internal.p.g((Object) bundle, "$this$$receiver");
        String text = this.e;
        ((android.os.BaseBundle) bundle).putString("extension_key", text);
    }

    public Object invoke(Object object) {
        android.os.Bundle bundle = (android.os.Bundle) object;
        this.a(bundle);
        e7.E item = e7.E.a;
        return item;
    }
}
