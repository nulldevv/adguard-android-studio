package E1;

/** LocalizationSettingsStorageImpl.kt */
public final class I$i$a extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final E1.I e;

    public I$i$a(E1.I item) {
        super(1);
        this.e = item;
    }

    public final String a(java.util.Map info) {
        kotlin.jvm.internal.p.g((Object) info, "info");
        E1.I item = this.e;
        X3.c item2 = E1.I.c(item);
        b4.c item3 = new b4.c(info);
        return item2.c((X3.b) item3);
    }

    public Object invoke(Object object) {
        java.util.Map map = (java.util.Map) object;
        String text = this.a(map);
        return text;
    }
}
