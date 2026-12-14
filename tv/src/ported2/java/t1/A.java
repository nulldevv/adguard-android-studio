package t1;

/** HomeStoryCardsStorageImpl.kt */
public final class A implements t1.z {
    public final r3.b a;
    public final a3.c b;
    public java.util.List c;

    public A(r3.b prefsAdapter, a3.c jsonSerializer) {
        kotlin.jvm.internal.p.f((Object) prefsAdapter, "prefsAdapter");
        kotlin.jvm.internal.p.f((Object) jsonSerializer, "jsonSerializer");
        this.a = prefsAdapter;
        this.b = jsonSerializer;
    }

    public static final a3.c b(t1.A item) {
        return item.b;
    }

    public java.util.List a() {
        r3.b item = this.a;
        o1.p item2 = o1.p.ShownHomeStoryCards;
        java.util.List list = this.c;
        t1.A$a item3 = new t1.A$a(this);
        Object object = item.o((h3.c) item2, (Object) list, (kotlin.jvm.functions.Function1) item3);
        return (java.util.List) object;
    }
}
