package j7;

/** AbstractBinaryClassAnnotationAndConstantLoader.kt */
public final class a$b implements j7.t$d {
    public final j7.a a;
    public final java.util.HashMap b;
    public final j7.t c;
    public final java.util.HashMap d;
    public final java.util.HashMap e;

    public a$b(j7.a item, java.util.HashMap hashMap, j7.t item2, java.util.HashMap hashMap2, java.util.HashMap hashMap3) {
        this.a = item;
        this.b = hashMap;
        this.c = item2;
        this.d = hashMap2;
        this.e = hashMap3;
    }

    public j7.t$c a(q7.f name, String desc, Object object) {
        kotlin.jvm.internal.p.f((Object) name, "name");
        kotlin.jvm.internal.p.f((Object) desc, "desc");
        j7.w$a item = j7.w.b;
        String text = name.e();
        kotlin.jvm.internal.p.e((Object) text, "asString(...)");
        j7.w item2 = item.a(text, desc);
        if (object == null) {
            j7.a$b$b item3 = new j7.a$b$b(this, item2);
            return item3;
        }
        j7.a item4 = this.a;
        Object object2 = item4.F(desc, object);
        if (object2 == null) {
            j7.a$b$b item5 = new j7.a$b$b(this, item2);
            return item5;
        }
        java.util.HashMap hashMap = this.e;
        ((java.util.Map) hashMap).put((Object) item2, object2);
        j7.a$b$b item6 = new j7.a$b$b(this, item2);
        return item6;
    }

    public j7.t$e b(q7.f name, String desc) {
        kotlin.jvm.internal.p.f((Object) name, "name");
        kotlin.jvm.internal.p.f((Object) desc, "desc");
        j7.w$a item = j7.w.b;
        String text = name.e();
        kotlin.jvm.internal.p.e((Object) text, "asString(...)");
        j7.w item2 = item.d(text, desc);
        j7.a$b$a item3 = new j7.a$b$a(this, item2);
        return item3;
    }
}
