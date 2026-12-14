package Z2;

/** AndroidRespawnConfigurator.kt */
public final class b$c$m extends kotlin.jvm.internal.r implements B6.a {
    public final y2.e e;

    public b$c$m(y2.e item) {
        super(0);
        this.e = item;
    }

    public final Z3.o a() {
        y2.e item = this.e;
        Class type = Z3.n.class;
        kotlin.reflect.KClass kClass = kotlin.jvm.internal.G.b(type);
        Object object = item.b((Object) kClass, (String) null);
        Z3.n item2 = (Z3.n) object;
        Z3.b item3 = new Z3.b();
        Z2.b$c$m$a item4 = Z2.b$c$m$a.e;
        return new Z3.o(item2, (Z3.j) item3, (B6.a) item4);
    }

    public Object invoke() {
        Z3.o item = this.a();
        return item;
    }
}
