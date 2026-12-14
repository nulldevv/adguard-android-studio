package E1;

/** HomeStoryCardsStorageImpl.kt */
public final class A$b extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final E1.A e;

    public A$b(E1.A item) {
        super(1);
        this.e = item;
    }

    public final String a(java.util.List listValue) {
        kotlin.jvm.internal.p.g((Object) listValue, "listValue");
        E1.A item = this.e;
        X3.c item2 = E1.A.c(item);
        E1.A$b$a item3 = new E1.A$b$a(listValue);
        return item2.d((kotlin.jvm.functions.Function1) item3);
    }

    public Object invoke(Object object) {
        java.util.List list = (java.util.List) object;
        String text = this.a(list);
        return text;
    }
}
