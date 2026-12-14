package I0;

/** OutboundProxyManagerImpl.kt */
public final class f$q extends kotlin.jvm.internal.r implements t7.a {
    public final I0.f e;
    public final java.util.List i;
    public final boolean j;

    public f$q(I0.f item, java.util.List list, boolean flag) {
        super(0);
        this.e = item;
        this.i = list;
        this.j = flag;
    }

    public Object invoke() {
        this.invokeTyped();
        e7.E item = e7.E.a;
        return item;
    }

    public final void invokeTyped() {
        I0.f item = this.e;
        java.util.List list = this.i;
        boolean flag = this.j;
        I0.f$q$a item2 = new I0.f$q$a(list, item, flag);
        I0.f.o7(item, (kotlin.jvm.functions.Function1) item2);
    }
}
