package D7;

/** KProperty2Impl.kt */
public class x extends D7.A implements A7.k, kotlin.jvm.functions.Function2 {
    public final e7.g v;
    public final e7.g w;

    public x(D7.n container, J7.V descriptor) {
        super(container, descriptor);
        kotlin.jvm.internal.p.g((Object) container, "container");
        kotlin.jvm.internal.p.g((Object) descriptor, "descriptor");
        e7.k item = e7.k.PUBLICATION;
        D7.y item2 = new D7.y(this);
        e7.g item3 = e7.h.a(item, (t7.a) item2);
        this.v = item3;
        D7.z item4 = new D7.z(this);
        e7.g item5 = e7.h.a(item, (t7.a) item4);
        this.w = item5;
    }

    public D7.A$c N() {
        D7.x$a item = this.R();
        return item;
    }

    public Object Q(Object object, Object object2) {
        D7.x$a item = this.R();
        Object[] array = new Object[] {object, object2};
        return ((D7.j) item).call(array);
    }

    public D7.x$a R() {
        e7.g item = this.v;
        Object object = item.getValue();
        return (D7.x$a) object;
    }

    public A7.k$b getGetter() {
        D7.x$a item = this.R();
        return item;
    }

    public Object invoke(Object object, Object object2) {
        return this.Q(object, object2);
    }
}
