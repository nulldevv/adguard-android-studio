package E6;

/** FieldOrOneOfBinding.kt */
public abstract class b {
    public final e7.g a;

    public b() {
        E6.b$a item = new E6.b$a(this);
        e7.g item2 = e7.h.b((t7.a) item);
        this.a = item2;
    }

    public abstract Object a(Object object);

    public final com.squareup.wire.q b() {
        e7.g item = this.a;
        Object object = item.getValue();
        return (com.squareup.wire.q) object;
    }

    public abstract String c();

    public abstract Object d(Object object);

    public abstract com.squareup.wire.q e();

    public abstract com.squareup.wire.A.a f();

    public abstract String g();

    public abstract boolean h();

    public abstract com.squareup.wire.q i();

    public abstract int j();

    public abstract String k();

    public abstract boolean l();

    public abstract boolean m();

    public abstract void n(Object object, Object object2);

    public abstract void o(Object object, Object object2);
}
