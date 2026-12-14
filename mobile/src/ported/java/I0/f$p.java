package I0;

/** OutboundProxyManagerImpl.kt */
public final class f$p extends kotlin.jvm.internal.r implements t7.a {
    public final I0.f e;
    public final int i;
    public final boolean j;

    public f$p(I0.f item, int value, boolean flag) {
        super(0);
        this.e = item;
        this.i = value;
        this.j = flag;
    }

    public Object invoke() {
        this.invokeTyped();
        e7.E item = e7.E.a;
        return item;
    }

    public final void invokeTyped() {
        I0.f item = this.e;
        int value = this.i;
        boolean flag = this.j;
        I0.f$p$a item2 = new I0.f$p$a(item, value, flag);
        I0.f.o7(item, (kotlin.jvm.functions.Function1) item2);
    }
}
