package E1;

/** DnsSettingsStorageImpl.kt */
public final class m$i extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final E1.m e;

    public m$i(E1.m item) {
        super(1);
        this.e = item;
    }

    public final String a(java.util.List it) {
        kotlin.jvm.internal.p.g((Object) it, "it");
        E1.m item = this.e;
        X3.c item2 = E1.m.a(item);
        E1.m$i$a item3 = new E1.m$i$a(it);
        return item2.d((kotlin.jvm.functions.Function1) item3);
    }

    public Object invoke(Object object) {
        java.util.List list = (java.util.List) object;
        String text = this.a(list);
        return text;
    }
}
