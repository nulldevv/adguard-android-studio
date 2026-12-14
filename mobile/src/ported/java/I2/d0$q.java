package I2;

/** UpdatesViewModel.kt */
public final class d0$q extends kotlin.jvm.internal.r implements t7.a {
    public final t7.a e;
    public final java.util.concurrent.atomic.AtomicReference i;

    public d0$q(t7.a item, java.util.concurrent.atomic.AtomicReference atomicReference) {
        super(0);
        this.e = item;
        this.i = atomicReference;
    }

    public Object invoke() {
        this.invokeTyped();
        e7.E item = e7.E.a;
        return item;
    }

    public final void invokeTyped() {
        t7.a item = this.e;
        item.invoke();
        java.util.concurrent.atomic.AtomicReference atomicReference = this.i;
        atomicReference.set((Object) null);
    }
}
