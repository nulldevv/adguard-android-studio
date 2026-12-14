package F6;

/** PlatformRandom.kt */
public final class b extends F6.a {
    public final F6.b$a j;

    public b() {
        super();
        F6.b$a item = new F6.b$a();
        this.j = item;
    }

    public java.util.Random h() {
        F6.b$a item = this.j;
        Object object = ((ThreadLocal) item).get();
        kotlin.jvm.internal.p.e(object, "get(...)");
        return (java.util.Random) object;
    }
}
