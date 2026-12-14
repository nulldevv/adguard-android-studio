package b6;

/** SequentialDisposable.java */
public final class d extends java.util.concurrent.atomic.AtomicReference implements Y5.b {
    public d() {
        super();
    }

    public d(Y5.b item) {
        super();
        this.lazySet((Object) item);
    }

    public boolean a(Y5.b item) {
        return b6.a.replace((java.util.concurrent.atomic.AtomicReference) this, item);
    }

    public void dispose() {
        b6.a.dispose((java.util.concurrent.atomic.AtomicReference) this);
    }
}
