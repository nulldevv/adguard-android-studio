package androidx.work.impl.utils.futures;

/** SettableFuture.java */
public final class SettableFuture extends androidx.work.impl.utils.futures.AbstractFuture {
    private SettableFuture() {
        super();
    }

    public static androidx.work.impl.utils.futures.SettableFuture create() {
        return new androidx.work.impl.utils.futures.SettableFuture();
    }

    public boolean set(Object object) {
        return super.set(object);
    }

    public boolean setException(Throwable throwable) {
        return super.setException(throwable);
    }

    public boolean setFuture(W4.a item) {
        return super.setFuture(item);
    }
}
