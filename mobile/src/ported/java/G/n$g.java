package G;

/** FilteringLogManager.kt */
public final class n$g {
    public final m3.e a;
    public int b;

    public n$g(m3.e bus) {
        kotlin.jvm.internal.p.g((Object) bus, "bus");
        this.a = bus;
    }

    public final void a() {
        m3.e item = this.a;
        G.n$f item2 = new G.n$f(100);
        Class type = G.n$f.class;
        kotlin.reflect.KClass kClass = kotlin.jvm.internal.H.b(type);
        item.a((Object) kClass, (Object) item2);
    }

    public final void b() {
        m3.e item = this.a;
        G.n$f item2 = new G.n$f(-1);
        Class type = G.n$f.class;
        kotlin.reflect.KClass kClass = kotlin.jvm.internal.H.b(type);
        item.a((Object) kClass, (Object) item2);
    }

    public final void c() {
        m3.e item = this.a;
        G.n$f item2 = new G.n$f(0);
        Class type = G.n$f.class;
        kotlin.reflect.KClass kClass = kotlin.jvm.internal.H.b(type);
        item.a((Object) kClass, (Object) item2);
    }

    public final void d(double value) {
        int value2 = (int) value;
        int value3 = z7.l.j(value2, 0, 100);
        int value4 = this.b;
        int value5 = Math.max(value3, value4);
        int value6 = this.b;
        if (value5 == value6) {
            return;
        }
        this.b = value5;
        m3.e item = this.a;
        G.n$f item2 = new G.n$f(value5);
        Class type = G.n$f.class;
        kotlin.reflect.KClass kClass = kotlin.jvm.internal.H.b(type);
        item.a((Object) kClass, (Object) item2);
    }
}
