package Z7;

/** ChannelCoroutine.kt */
public class e extends X7.a implements Z7.d {
    public final Z7.d k;

    public e(r6.g item, Z7.d item2, boolean flag, boolean flag2) {
        super(item, flag, flag2);
        this.k = item2;
    }

    public final Z7.d J0() {
        return this;
    }

    public final Z7.d K0() {
        return this.k;
    }

    public Object a() {
        Z7.d item = this.k;
        return ((Z7.t) item).a();
    }

    public Object d(Object object, r6.d item) {
        Z7.d item2 = this.k;
        return ((Z7.u) item2).d(object, item);
    }

    public boolean e(Throwable throwable) {
        Z7.d item = this.k;
        return ((Z7.u) item).e(throwable);
    }

    public Object g(r6.d item) {
        Z7.d item2 = this.k;
        Object object = ((Z7.t) item2).g(item);
        s6.b.d();
        return object;
    }

    public final void i(java.util.concurrent.CancellationException cancellationException) {
        boolean flag = this.Y();
        if (!flag) {
            if (cancellationException != null) {
                this.y((Throwable) cancellationException);
                return;
            }
            String text = X7.u0.q((X7.u0) this);
            X7.o0 item = new X7.o0(text, (Throwable) null, (X7.n0) this);
            this.y((Throwable) item);
            return;
        }
    }

    public Z7.f iterator() {
        Z7.d item = this.k;
        return ((Z7.t) item).iterator();
    }

    public void k(kotlin.jvm.functions.Function1 function1) {
        Z7.d item = this.k;
        ((Z7.u) item).k(function1);
    }

    public Object l(Object object) {
        Z7.d item = this.k;
        return ((Z7.u) item).l(object);
    }

    public boolean n() {
        Z7.d item = this.k;
        return ((Z7.u) item).n();
    }

    public void y(Throwable throwable) {
        java.util.concurrent.CancellationException cancellationException = X7.u0.y0((X7.u0) this, throwable, (String) null, 1, (Object) null);
        Z7.d item = this.k;
        ((Z7.t) item).i(cancellationException);
        this.w((Throwable) cancellationException);
    }
}
