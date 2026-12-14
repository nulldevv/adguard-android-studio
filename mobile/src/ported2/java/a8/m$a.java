package a8;

/** predefinedEnhancementInfo.kt */
public final class m$a {
    public final String a;
    public final a8.m b;

    public m$a(a8.m item, String className) {
        kotlin.jvm.internal.p.g((Object) className, "className");
        this.b = item;
        this.a = className;
    }

    public final void a(String name, kotlin.jvm.functions.Function1 block) {
        kotlin.jvm.internal.p.g((Object) name, "name");
        kotlin.jvm.internal.p.g((Object) block, "block");
        a8.m item = this.b;
        java.util.Map map = a8.m.a(item);
        a8.m$a$a item2 = new a8.m$a$a(this, name);
        block.invoke((Object) item2);
        e7.n item3 = item2.a();
        Object object = item3.c();
        Object object2 = item3.d();
        map.put(object, object2);
    }

    public final String b() {
        return this.a;
    }
}
