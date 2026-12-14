package f6;

/** MpscLinkedQueue.java */
public final class a$a extends java.util.concurrent.atomic.AtomicReference {
    public Object e;

    public a$a() {
        super();
    }

    public a$a(Object object) {
        super();
        this.e(object);
    }

    public Object a() {
        Object object = this.b();
        this.e((Object) null);
        return object;
    }

    public Object b() {
        return this.e;
    }

    public f6.a$a c() {
        Object object = this.get();
        return (f6.a$a) object;
    }

    public void d(f6.a$a item) {
        this.lazySet((Object) item);
    }

    public void e(Object object) {
        this.e = object;
    }
}
