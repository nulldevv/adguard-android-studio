package o1;

/** AssetDescriptionsSource.kt */
public final class a implements o1.e {
    public final a3.c a;
    public final m2.a b;
    public final m2.a c;

    public a(a3.c jsonSerializer) {
        kotlin.jvm.internal.p.f((Object) jsonSerializer, "jsonSerializer");
        this.a = jsonSerializer;
        m2.b$b item = m2.b$b.b;
        o1.a$a item2 = new o1.a$a(this);
        m2.a item3 = new m2.a((m2.b) item, false, false, (B6.a) item2, 6, (kotlin.jvm.internal.h) null);
        this.b = item3;
        o1.a$b item4 = new o1.a$b(this);
        m2.a item5 = new m2.a((m2.b) item, false, false, (B6.a) item4, 6, (kotlin.jvm.internal.h) null);
        this.c = item5;
    }

    public static final a3.c a(o1.a item) {
        return item.a;
    }
}
