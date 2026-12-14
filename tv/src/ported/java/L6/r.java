package L6;

/** KProperty2Impl.kt */
public final class r extends L6.x implements I6.k, kotlin.jvm.functions.Function2, I6.g {
    public final m6.g x;

    public r(L6.n container, R6.V descriptor) {
        super(container, descriptor);
        kotlin.jvm.internal.p.f((Object) container, "container");
        kotlin.jvm.internal.p.f((Object) descriptor, "descriptor");
        m6.k item = m6.k.PUBLICATION;
        L6.s item2 = new L6.s(this);
        m6.g item3 = m6.h.b(item, (B6.a) item2);
        this.x = item3;
    }

    public L6.r$a S() {
        m6.g item = this.x;
        Object object = item.getValue();
        return (L6.r$a) object;
    }

    public void T(Object object, Object object2, Object object3) {
        L6.r$a item = this.S();
        Object[] array = new Object[] {object, object2, object3};
        ((L6.j) item).call(array);
    }

    public I6.g$a getSetter() {
        L6.r$a item = this.S();
        return item;
    }
}
