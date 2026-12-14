package E1;

/** HttpsFilteringSettingsStorageImpl.kt */
public final class C$j extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final E1.C e;

    public C$j(E1.C item) {
        super(1);
        this.e = item;
    }

    public final java.util.List a(String it) {
        kotlin.jvm.internal.p.g((Object) it, "it");
        E1.C item = this.e;
        X3.c item2 = E1.C.a(item);
        E1.C$j$a item3 = E1.C$j$a.e;
        Object object = item2.a(it, (kotlin.jvm.functions.Function1) item3);
        return (java.util.List) object;
    }

    public Object invoke(Object object) {
        String text = (String) object;
        java.util.List list = this.a(text);
        return list;
    }
}
