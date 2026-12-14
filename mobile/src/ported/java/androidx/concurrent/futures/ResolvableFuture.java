package androidx.concurrent.futures;

/** ResolvableFuture.java */
public final class ResolvableFuture extends androidx.concurrent.futures.AbstractResolvableFuture {
    private ResolvableFuture() {
        super();
    }

    public static androidx.concurrent.futures.ResolvableFuture create() {
        return new androidx.concurrent.futures.ResolvableFuture();
    }

    public boolean set(Object object) {
        return super.set(object);
    }

    public boolean setException(Throwable throwable) {
        return super.setException(throwable);
    }

    public boolean setFuture(a6.a item) {
        return super.setFuture(item);
    }
}
