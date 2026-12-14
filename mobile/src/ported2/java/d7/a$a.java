package d7;

/** PublishSubject.java */
public final class a$a extends java.util.concurrent.atomic.AtomicBoolean implements Q6.b {
    public final P6.f e;
    public final d7.a i;

    public a$a(P6.f item, d7.a item2) {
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
        P6.f item = this.e;
        item.a();
    }

    public void c(Throwable throwable) {
        boolean flag = this.get();
        if (!flag) {
            P6.f item = this.e;
            item.onError(throwable);
            return;
        }
        b7.a.k(throwable);
    }

    public void dispose() {
        boolean flag = this.compareAndSet(false, true);
        if (!flag) {
            return;
        }
        d7.a item = this.i;
        item.m(this);
    }

    public void f(Object object) {
        boolean flag = this.get();
        if (flag) {
            return;
        }
        P6.f item = this.e;
        item.c(object);
    }
}
