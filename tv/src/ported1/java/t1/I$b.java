package t1;

/** LocalizationSettingsStorageImpl.kt */
public final class I$b extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final t1.I e;

    public I$b(t1.I item) {
        super(1);
        this.e = item;
    }

    public final java.util.Map a(String it) {
        kotlin.jvm.internal.p.f((Object) it, "it");
        t1.I item = this.e;
        a3.c item2 = t1.I.l(item);
        t1.I$b$a item3 = t1.I$b$a.e;
        e3.b item4 = new e3.b((B6.a) item3);
        Object object = item2.a(it, (a3.a) item4);
        return (java.util.Map) object;
    }

    public Object invoke(Object object) {
        String text = (String) object;
        java.util.Map map = this.a(text);
        return map;
    }
}
