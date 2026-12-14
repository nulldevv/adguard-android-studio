package E1;

/** LocalizationSettingsStorageImpl.kt */
public final class I$c extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final E1.I e;

    public I$c(E1.I item) {
        super(1);
        this.e = item;
    }

    public final java.util.Map a(String it) {
        kotlin.jvm.internal.p.g((Object) it, "it");
        E1.I item = this.e;
        X3.c item2 = E1.I.c(item);
        E1.I$c$a item3 = E1.I$c$a.e;
        b4.b item4 = new b4.b((t7.a) item3);
        Object object = item2.b(it, (X3.a) item4);
        return (java.util.Map) object;
    }

    public Object invoke(Object object) {
        String text = (String) object;
        java.util.Map map = this.a(text);
        return map;
    }
}
