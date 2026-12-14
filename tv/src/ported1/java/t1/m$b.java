package t1;

/** DnsSettingsStorageImpl.kt */
public final class m$b extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final t1.m e;

    public m$b(t1.m item) {
        super(1);
        this.e = item;
    }

    public final java.util.List a(String it) {
        kotlin.jvm.internal.p.f((Object) it, "it");
        t1.m item = this.e;
        a3.c item2 = t1.m.a(item);
        t1.m$b$a item3 = t1.m$b$a.e;
        Object object = item2.b(it, (kotlin.jvm.functions.Function1) item3);
        return (java.util.List) object;
    }

    public Object invoke(Object object) {
        String text = (String) object;
        java.util.List list = this.a(text);
        return list;
    }
}
