package E1;

/** PlusSettingsStorageImpl.kt */
public final class M$a extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final E1.M e;

    public M$a(E1.M item) {
        super(1);
        this.e = item;
    }

    public final N0.k a(String it) {
        kotlin.jvm.internal.p.g((Object) it, "it");
        E1.M item = this.e;
        X3.c item2 = E1.M.c(item);
        N0.k$g item3 = N0.k.b;
        Object object = item2.b(it, (X3.a) item3);
        return (N0.k) object;
    }

    public Object invoke(Object object) {
        String text = (String) object;
        N0.k item = this.a(text);
        return item;
    }
}
