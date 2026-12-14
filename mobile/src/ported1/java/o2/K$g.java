package o2;

/** HttpsFilteredWebsitesCatalog.kt */
public final class K$g extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public static final o2.K$g e;

    static {
        o2.K$g item = new o2.K$g();
        e = item;
    }

    public K$g() {
        super(1);
    }

    public final void a(android.os.Bundle bundle) {
        kotlin.jvm.internal.p.g((Object) bundle, "$this$$receiver");
        ((android.os.BaseBundle) bundle).putBoolean("show_allowlist", true);
    }

    public Object invoke(Object object) {
        android.os.Bundle bundle = (android.os.Bundle) object;
        this.a(bundle);
        e7.E item = e7.E.a;
        return item;
    }
}
