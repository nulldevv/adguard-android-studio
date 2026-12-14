package P8;

/** JobSupport.kt */
public final class C0 extends P8.t0 {
    public final j7.d l;

    public C0(j7.d item) {
        super();
        this.l = item;
    }

    public Object invoke(Object object) {
        Throwable throwable = (Throwable) object;
        this.t(throwable);
        e7.E item = e7.E.a;
        return item;
    }

    public void t(Throwable throwable) {
        j7.d item = this.l;
        e7.o$a item2 = e7.o.e;
        e7.E item3 = e7.E.a;
        Object object = e7.o.a((Object) item3);
        item.resumeWith(object);
    }
}
