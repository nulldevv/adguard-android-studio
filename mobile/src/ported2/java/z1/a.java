package z1;

/** AssetDescriptionsSource.kt */
public final class a implements z1.e {
    public final X3.c a;
    public final j3.a b;
    public final j3.a c;

    public a(X3.c jsonSerializer) {
        kotlin.jvm.internal.p.g((Object) jsonSerializer, "jsonSerializer");
        this.a = jsonSerializer;
        j3.b$b item = j3.b$b.b;
        z1.a$a item2 = new z1.a$a(this);
        j3.a item3 = new j3.a((j3.b) item, false, false, (t7.a) item2, 6, (kotlin.jvm.internal.h) null);
        this.b = item3;
        z1.a$b item4 = new z1.a$b(this);
        j3.a item5 = new j3.a((j3.b) item, false, false, (t7.a) item4, 6, (kotlin.jvm.internal.h) null);
        this.c = item5;
    }

    public static final X3.c c(z1.a item) {
        return item.a;
    }

    public java.util.Map a() {
        j3.a item = this.b;
        Object object = item.b();
        return (java.util.Map) object;
    }

    public java.util.Map b() {
        j3.a item = this.c;
        Object object = item.b();
        return (java.util.Map) object;
    }
}
