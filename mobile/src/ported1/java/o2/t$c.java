package o2;

/** FiltersCatalog.kt */
public final class t$c extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final int e;

    public t$c(int value) {
        super(1);
        this.e = value;
    }

    public final void a(android.os.Bundle bundle) {
        kotlin.jvm.internal.p.g((Object) bundle, "$this$$receiver");
        int value = this.e;
        ((android.os.BaseBundle) bundle).putInt("filter_id", value);
    }

    public Object invoke(Object object) {
        android.os.Bundle bundle = (android.os.Bundle) object;
        this.a(bundle);
        e7.E item = e7.E.a;
        return item;
    }
}
