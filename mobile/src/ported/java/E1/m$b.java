package E1;

/** DnsSettingsStorageImpl.kt */
public final class m$b extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final E1.m e;

    public m$b(E1.m item) {
        super(1);
        this.e = item;
    }

    public final java.util.List a(String it) {
        kotlin.jvm.internal.p.g((Object) it, "it");
        E1.m item = this.e;
        X3.c item2 = E1.m.a(item);
        E1.m$b$a item3 = E1.m$b$a.e;
        Object object = item2.a(it, (kotlin.jvm.functions.Function1) item3);
        return (java.util.List) object;
    }

    public Object invoke(Object object) {
        String text = (String) object;
        java.util.List list = this.a(text);
        return list;
    }
}
