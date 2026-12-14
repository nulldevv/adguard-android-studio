package R8;

/** ChannelCoroutine.kt */
public class e extends P8.a implements R8.d {
    public final R8.d k;

    public e(j7.g item, R8.d item2, boolean flag, boolean flag2) {
        super(item, flag, flag2);
        this.k = item2;
    }

    public final R8.d J0() {
        return this;
    }

    public final R8.d K0() {
        return this.k;
    }

    public Object a(Object object, j7.d item) {
        R8.d item2 = this.k;
        return ((R8.u) item2).a(object, item);
    }

    public Object b() {
        R8.d item = this.k;
        return ((R8.t) item).b();
    }

    public Object c(j7.d item) {
        R8.d item2 = this.k;
        Object object = ((R8.t) item2).c(item);
        k7.b.d();
        return object;
    }

    public boolean g(Throwable throwable) {
        R8.d item = this.k;
        return ((R8.u) item).g(throwable);
    }

    public final void i(java.util.concurrent.CancellationException cancellationException) {
        boolean flag = this.W();
        if (!flag) {
            if (cancellationException != null) {
                this.y((Throwable) cancellationException);
                return;
            }
            String text = P8.u0.q((P8.u0) this);
            P8.o0 item = new P8.o0(text, (Throwable) null, (P8.n0) this);
            this.y((Throwable) item);
            return;
        }
    }

    public R8.f iterator() {
        R8.d item = this.k;
        return ((R8.t) item).iterator();
    }

    public void k(kotlin.jvm.functions.Function1 function1) {
        R8.d item = this.k;
        ((R8.u) item).k(function1);
    }

    public Object l(Object object) {
        R8.d item = this.k;
        return ((R8.u) item).l(object);
    }

    public boolean m() {
        R8.d item = this.k;
        return ((R8.u) item).m();
    }

    public void y(Throwable throwable) {
        java.util.concurrent.CancellationException cancellationException = P8.u0.y0((P8.u0) this, throwable, (String) null, 1, (Object) null);
        R8.d item = this.k;
        ((R8.t) item).i(cancellationException);
        this.w((Throwable) cancellationException);
    }
}
