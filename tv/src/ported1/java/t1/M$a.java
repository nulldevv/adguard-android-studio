package t1;

/** PlusSettingsStorageImpl.kt */
public final class M$a extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final t1.M e;

    public M$a(t1.M item) {
        super(1);
        this.e = item;
    }

    public final H0.i a(String it) {
        kotlin.jvm.internal.p.f((Object) it, "it");
        t1.M item = this.e;
        a3.c item2 = t1.M.c(item);
        H0.i$g item3 = H0.i.a;
        Object object = item2.a(it, (a3.a) item3);
        return (H0.i) object;
    }

    public Object invoke(Object object) {
        String text = (String) object;
        H0.i item = this.a(text);
        return item;
    }
}
