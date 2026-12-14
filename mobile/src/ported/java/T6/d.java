package T6;

/** SequentialDisposable.java */
public final class d extends java.util.concurrent.atomic.AtomicReference implements Q6.b {
    public d() {
        super();
    }

    public d(Q6.b item) {
        super();
        this.lazySet((Object) item);
    }

    public boolean a(Q6.b item) {
        return T6.a.replace((java.util.concurrent.atomic.AtomicReference) this, item);
    }

    public void dispose() {
        T6.a.dispose((java.util.concurrent.atomic.AtomicReference) this);
    }
}
