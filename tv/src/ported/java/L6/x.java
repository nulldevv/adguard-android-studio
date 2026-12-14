package L6;

/** KProperty2Impl.kt */
public class x extends L6.A implements I6.k, kotlin.jvm.functions.Function2 {
    public final m6.g v;
    public final m6.g w;

    public x(L6.n container, R6.V descriptor) {
        super(container, descriptor);
        kotlin.jvm.internal.p.f((Object) container, "container");
        kotlin.jvm.internal.p.f((Object) descriptor, "descriptor");
        m6.k item = m6.k.PUBLICATION;
        L6.y item2 = new L6.y(this);
        m6.g item3 = m6.h.b(item, (B6.a) item2);
        this.v = item3;
        L6.z item4 = new L6.z(this);
        m6.g item5 = m6.h.b(item, (B6.a) item4);
        this.w = item5;
    }

    public L6.A$c N() {
        L6.x$a item = this.R();
        return item;
    }

    public Object Q(Object object, Object object2) {
        L6.x$a item = this.R();
        Object[] array = new Object[] {object, object2};
        return ((L6.j) item).call(array);
    }

    public L6.x$a R() {
        m6.g item = this.v;
        Object object = item.getValue();
        return (L6.x$a) object;
    }

    public I6.k$b getGetter() {
        L6.x$a item = this.R();
        return item;
    }

    public Object invoke(Object object, Object object2) {
        return this.Q(object, object2);
    }
}
