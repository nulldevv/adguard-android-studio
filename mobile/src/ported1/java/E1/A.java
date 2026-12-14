package E1;

/** HomeStoryCardsStorageImpl.kt */
public final class A implements E1.z {
    public final o4.b a;
    public final X3.c b;
    public java.util.List c;

    public A(o4.b prefsAdapter, X3.c jsonSerializer) {
        kotlin.jvm.internal.p.g((Object) prefsAdapter, "prefsAdapter");
        kotlin.jvm.internal.p.g((Object) jsonSerializer, "jsonSerializer");
        this.a = prefsAdapter;
        this.b = jsonSerializer;
    }

    public static final X3.c c(E1.A item) {
        return item.b;
    }

    public java.util.List a() {
        o4.b item = this.a;
        z1.p item2 = z1.p.ShownHomeStoryCards;
        java.util.List list = this.c;
        E1.A$a item3 = new E1.A$a(this);
        Object object = item.c((e4.c) item2, (Object) list, (kotlin.jvm.functions.Function1) item3);
        return (java.util.List) object;
    }

    public void b(java.util.List list) {
        o4.b item = this.a;
        z1.p item2 = z1.p.ShownHomeStoryCards;
        java.util.Collection collection = x3.g.b((java.util.Collection) list);
        E1.A$b item3 = new E1.A$b(this);
        item.i((e4.c) item2, (Object) collection, (kotlin.jvm.functions.Function1) item3);
    }
}
