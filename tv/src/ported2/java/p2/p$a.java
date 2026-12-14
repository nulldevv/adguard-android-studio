package p2;

/** DefaultThreading.android.kt */
public final class p$a extends kotlin.jvm.internal.r implements B6.a {
    public final java.util.concurrent.atomic.AtomicReference e;

    public p$a(java.util.concurrent.atomic.AtomicReference atomicReference) {
        super(0);
        this.e = atomicReference;
    }

    public Object invoke() {
        this.invokeTyped();
        m6.E item = m6.E.a;
        return item;
    }

    public final void invokeTyped() {
        java.util.concurrent.atomic.AtomicReference atomicReference = this.e;
        Object object = atomicReference.getAndSet((Object) null);
        B6.a item = (B6.a) object;
        if (item == null) {
            return;
        }
        item.invoke();
    }
}
