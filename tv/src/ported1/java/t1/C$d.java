package t1;

/** HttpsFilteringSettingsStorageImpl.kt */
public final class C$d extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final t1.C e;

    public C$d(t1.C item) {
        super(1);
        this.e = item;
    }

    public final java.util.List a(String it) {
        kotlin.jvm.internal.p.f((Object) it, "it");
        t1.C item = this.e;
        a3.c item2 = t1.C.v(item);
        t1.C$d$a item3 = t1.C$d$a.e;
        Object object = item2.b(it, (kotlin.jvm.functions.Function1) item3);
        return (java.util.List) object;
    }

    public Object invoke(Object object) {
        String text = (String) object;
        java.util.List list = this.a(text);
        return list;
    }
}
