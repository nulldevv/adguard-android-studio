package t1;

/** LocalizationSettingsStorageImpl.kt */
public final class I$c$a extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final t1.I e;

    public I$c$a(t1.I item) {
        super(1);
        this.e = item;
    }

    public final String a(java.util.Map info) {
        kotlin.jvm.internal.p.f((Object) info, "info");
        t1.I item = this.e;
        a3.c item2 = t1.I.l(item);
        e3.c item3 = new e3.c(info);
        return item2.c((a3.b) item3);
    }

    public Object invoke(Object object) {
        java.util.Map map = (java.util.Map) object;
        String text = this.a(map);
        return text;
    }
}
