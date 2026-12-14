package o2;

/** FilteringSettingsCatalog.kt */
public final class s$j extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public static final o2.s$j e;

    static {
        o2.s$j item = new o2.s$j();
        e = item;
    }

    public s$j() {
        super(1);
    }

    public final void a(android.os.Bundle bundle) {
        kotlin.jvm.internal.p.g((Object) bundle, "$this$$receiver");
        X2.a item = X2.a.HttpsFilter;
        bundle.putSerializable("user_filter_mode", (java.io.Serializable) item);
    }

    public Object invoke(Object object) {
        android.os.Bundle bundle = (android.os.Bundle) object;
        this.a(bundle);
        e7.E item = e7.E.a;
        return item;
    }
}
