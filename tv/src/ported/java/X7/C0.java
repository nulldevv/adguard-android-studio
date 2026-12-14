package X7;

/** JobSupport.kt */
public final class C0 extends X7.t0 {
    public final r6.d l;

    public C0(r6.d item) {
        super();
        this.l = item;
    }

    public Object invoke(Object object) {
        Throwable throwable = (Throwable) object;
        this.t(throwable);
        m6.E item = m6.E.a;
        return item;
    }

    public void t(Throwable throwable) {
        r6.d item = this.l;
        m6.o$a item2 = m6.o.e;
        m6.E item3 = m6.E.a;
        Object object = m6.o.a((Object) item3);
        item.resumeWith(object);
    }
}
