package E1;

/** HttpsFilteringSettingsStorageImpl.kt */
public final class C$i extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final E1.C e;

    public C$i(E1.C item) {
        super(1);
        this.e = item;
    }

    public final String a(java.util.List it) {
        kotlin.jvm.internal.p.g((Object) it, "it");
        E1.C item = this.e;
        X3.c item2 = E1.C.a(item);
        E1.C$i$a item3 = new E1.C$i$a(it);
        return item2.d((kotlin.jvm.functions.Function1) item3);
    }

    public Object invoke(Object object) {
        java.util.List list = (java.util.List) object;
        String text = this.a(list);
        return text;
    }
}
