package o2;

/** HttpsFilteredWebsitesCatalog.kt */
public final class K$i extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public static final o2.K$i e;

    static {
        o2.K$i item = new o2.K$i();
        e = item;
    }

    public K$i() {
        super(1);
    }

    public final void a(android.os.Bundle bundle) {
        kotlin.jvm.internal.p.g((Object) bundle, "$this$$receiver");
        ((android.os.BaseBundle) bundle).putBoolean("show_allowlist", false);
    }

    public Object invoke(Object object) {
        android.os.Bundle bundle = (android.os.Bundle) object;
        this.a(bundle);
        e7.E item = e7.E.a;
        return item;
    }
}
