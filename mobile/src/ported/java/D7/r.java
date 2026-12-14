package D7;

/** KProperty2Impl.kt */
public final class r extends D7.x implements A7.k, kotlin.jvm.functions.Function2, A7.g {
    public final e7.g x;

    public r(D7.n container, J7.V descriptor) {
        super(container, descriptor);
        kotlin.jvm.internal.p.g((Object) container, "container");
        kotlin.jvm.internal.p.g((Object) descriptor, "descriptor");
        e7.k item = e7.k.PUBLICATION;
        D7.s item2 = new D7.s(this);
        e7.g item3 = e7.h.a(item, (t7.a) item2);
        this.x = item3;
    }

    public D7.r$a S() {
        e7.g item = this.x;
        Object object = item.getValue();
        return (D7.r$a) object;
    }

    public void T(Object object, Object object2, Object object3) {
        D7.r$a item = this.S();
        Object[] array = new Object[] {object, object2, object3};
        ((D7.j) item).call(array);
    }

    public A7.g$a getSetter() {
        D7.r$a item = this.S();
        return item;
    }
}
