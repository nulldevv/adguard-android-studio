package l6;

/** PublishSubject.java */
public final class a$a extends java.util.concurrent.atomic.AtomicBoolean implements Y5.b {
    public final X5.f e;
    public final l6.a i;

    public a$a(X5.f item, l6.a item2) {
        super();
        this.e = item;
        this.i = item2;
    }

    public boolean a() {
        return this.get();
    }

    public void b() {
        boolean flag = this.get();
        if (flag) {
            return;
        }
        X5.f item = this.e;
        item.a();
    }

    public void c(Throwable throwable) {
        boolean flag = this.get();
        if (!flag) {
            X5.f item = this.e;
            item.onError(throwable);
            return;
        }
        j6.a.k(throwable);
    }

    public void dispose() {
        boolean flag = this.compareAndSet(false, true);
        if (!flag) {
            return;
        }
        l6.a item = this.i;
        item.m(this);
    }

    public void f(Object object) {
        boolean flag = this.get();
        if (flag) {
            return;
        }
        X5.f item = this.e;
        item.c(object);
    }
}
