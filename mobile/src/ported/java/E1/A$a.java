package E1;

/** HomeStoryCardsStorageImpl.kt */
public final class A$a extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final E1.A e;

    public A$a(E1.A item) {
        super(1);
        this.e = item;
    }

    public final java.util.List a(String it) {
        kotlin.jvm.internal.p.g((Object) it, "it");
        E1.A item = this.e;
        X3.c item2 = E1.A.c(item);
        E1.A$a$a item3 = E1.A$a$a.e;
        Object object = item2.a(it, (kotlin.jvm.functions.Function1) item3);
        return (java.util.List) object;
    }

    public Object invoke(Object object) {
        String text = (String) object;
        java.util.List list = this.a(text);
        return list;
    }
}
