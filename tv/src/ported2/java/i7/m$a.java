package i7;

/** predefinedEnhancementInfo.kt */
public final class m$a {
    public final String a;
    public final i7.m b;

    public m$a(i7.m item, String className) {
        kotlin.jvm.internal.p.f((Object) className, "className");
        this.b = item;
        this.a = className;
    }

    public final void a(String name, kotlin.jvm.functions.Function1 block) {
        kotlin.jvm.internal.p.f((Object) name, "name");
        kotlin.jvm.internal.p.f((Object) block, "block");
        i7.m item = this.b;
        java.util.Map map = i7.m.a(item);
        i7.m$a$a item2 = new i7.m$a$a(this, name);
        block.invoke((Object) item2);
        m6.n item3 = item2.a();
        Object object = item3.c();
        Object object2 = item3.d();
        map.put(object, object2);
    }

    public final String b() {
        return this.a;
    }
}
