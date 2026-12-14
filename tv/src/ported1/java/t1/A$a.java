package t1;

/** HomeStoryCardsStorageImpl.kt */
public final class A$a extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final t1.A e;

    public A$a(t1.A item) {
        super(1);
        this.e = item;
    }

    public final java.util.List a(String it) {
        kotlin.jvm.internal.p.f((Object) it, "it");
        t1.A item = this.e;
        a3.c item2 = t1.A.b(item);
        t1.A$a$a item3 = t1.A$a$a.e;
        Object object = item2.b(it, (kotlin.jvm.functions.Function1) item3);
        return (java.util.List) object;
    }

    public Object invoke(Object object) {
        String text = (String) object;
        java.util.List list = this.a(text);
        return list;
    }
}
