package m3;

/** DefaultThreading.android.kt */
public final class q$a extends kotlin.jvm.internal.r implements t7.a {
    public final java.util.concurrent.atomic.AtomicReference e;

    public q$a(java.util.concurrent.atomic.AtomicReference atomicReference) {
        super(0);
        this.e = atomicReference;
    }

    public Object invoke() {
        this.invokeTyped();
        e7.E item = e7.E.a;
        return item;
    }

    public final void invokeTyped() {
        java.util.concurrent.atomic.AtomicReference atomicReference = this.e;
        Object object = atomicReference.getAndSet((Object) null);
        t7.a item = (t7.a) object;
        if (item == null) {
            return;
        }
        item.invoke();
    }
}
