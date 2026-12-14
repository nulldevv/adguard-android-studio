package b8;

/** AbstractBinaryClassAnnotationAndConstantLoader.kt */
public final class a$b implements b8.t$d {
    public final b8.a a;
    public final java.util.HashMap b;
    public final b8.t c;
    public final java.util.HashMap d;
    public final java.util.HashMap e;

    public a$b(b8.a item, java.util.HashMap hashMap, b8.t item2, java.util.HashMap hashMap2, java.util.HashMap hashMap3) {
        this.a = item;
        this.b = hashMap;
        this.c = item2;
        this.d = hashMap2;
        this.e = hashMap3;
    }

    public b8.t$c a(i8.f name, String desc, Object object) {
        kotlin.jvm.internal.p.g((Object) name, "name");
        kotlin.jvm.internal.p.g((Object) desc, "desc");
        b8.w$a item = b8.w.b;
        String text = name.d();
        kotlin.jvm.internal.p.f((Object) text, "asString(...)");
        b8.w item2 = item.a(text, desc);
        if (object == null) {
            b8.a$b$b item3 = new b8.a$b$b(this, item2);
            return item3;
        }
        b8.a item4 = this.a;
        Object object2 = item4.F(desc, object);
        if (object2 == null) {
            b8.a$b$b item5 = new b8.a$b$b(this, item2);
            return item5;
        }
        java.util.HashMap hashMap = this.e;
        ((java.util.Map) hashMap).put((Object) item2, object2);
        b8.a$b$b item6 = new b8.a$b$b(this, item2);
        return item6;
    }

    public b8.t$e b(i8.f name, String desc) {
        kotlin.jvm.internal.p.g((Object) name, "name");
        kotlin.jvm.internal.p.g((Object) desc, "desc");
        b8.w$a item = b8.w.b;
        String text = name.d();
        kotlin.jvm.internal.p.f((Object) text, "asString(...)");
        b8.w item2 = item.d(text, desc);
        b8.a$b$a item3 = new b8.a$b$a(this, item2);
        return item3;
    }
}
