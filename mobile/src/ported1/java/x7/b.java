package x7;

/** PlatformRandom.kt */
public final class b extends x7.a {
    public final x7.b$a j;

    public b() {
        super();
        x7.b$a item = new x7.b$a();
        this.j = item;
    }

    public java.util.Random h() {
        x7.b$a item = this.j;
        Object object = ((ThreadLocal) item).get();
        kotlin.jvm.internal.p.f(object, "get(...)");
        return (java.util.Random) object;
    }
}
