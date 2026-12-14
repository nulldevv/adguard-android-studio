package androidx.concurrent.futures;

/** CallbackToFutureAdapter.java */
final class CallbackToFutureAdapter$SafeFuture implements a6.a {
    final java.lang.ref.WeakReference completerWeakReference;
    private final androidx.concurrent.futures.AbstractResolvableFuture delegate;

    public CallbackToFutureAdapter$SafeFuture(androidx.concurrent.futures.CallbackToFutureAdapter$Completer completer) {
        androidx.concurrent.futures.CallbackToFutureAdapter$SafeFuture$1 item = new androidx.concurrent.futures.CallbackToFutureAdapter$SafeFuture$1(this);
        this.delegate = item;
        java.lang.ref.WeakReference weakReference = new java.lang.ref.WeakReference((Object) completer);
        this.completerWeakReference = weakReference;
    }

    public void addListener(Runnable runnable, java.util.concurrent.Executor executor) {
        androidx.concurrent.futures.AbstractResolvableFuture abstractResolvableFuture = this.delegate;
        abstractResolvableFuture.addListener(runnable, executor);
    }

    public boolean cancel(boolean flag) {
        java.lang.ref.WeakReference weakReference = this.completerWeakReference;
        Object object = ((java.lang.ref.Reference) weakReference).get();
        androidx.concurrent.futures.CallbackToFutureAdapter$Completer completer = (androidx.concurrent.futures.CallbackToFutureAdapter$Completer) object;
        androidx.concurrent.futures.AbstractResolvableFuture abstractResolvableFuture = this.delegate;
        boolean flag2 = abstractResolvableFuture.cancel(flag);
        if (!flag2) {
            return flag2;
        }
        if (completer == null) {
            return flag2;
        }
        completer.fireCancellationListeners();
        return flag2;
    }

    public boolean cancelWithoutNotifyingCompleter(boolean flag) {
        androidx.concurrent.futures.AbstractResolvableFuture abstractResolvableFuture = this.delegate;
        return abstractResolvableFuture.cancel(flag);
    }

    public Object get() {
        androidx.concurrent.futures.AbstractResolvableFuture abstractResolvableFuture = this.delegate;
        return abstractResolvableFuture.get();
    }

    public Object get(long value, java.util.concurrent.TimeUnit timeUnit) {
        androidx.concurrent.futures.AbstractResolvableFuture abstractResolvableFuture = this.delegate;
        return abstractResolvableFuture.get(value, timeUnit);
    }

    public boolean isCancelled() {
        androidx.concurrent.futures.AbstractResolvableFuture abstractResolvableFuture = this.delegate;
        return abstractResolvableFuture.isCancelled();
    }

    public boolean isDone() {
        androidx.concurrent.futures.AbstractResolvableFuture abstractResolvableFuture = this.delegate;
        return abstractResolvableFuture.isDone();
    }

    public boolean set(Object object) {
        androidx.concurrent.futures.AbstractResolvableFuture abstractResolvableFuture = this.delegate;
        return abstractResolvableFuture.set(object);
    }

    public boolean setException(Throwable throwable) {
        androidx.concurrent.futures.AbstractResolvableFuture abstractResolvableFuture = this.delegate;
        return abstractResolvableFuture.setException(throwable);
    }

    public String toString() {
        androidx.concurrent.futures.AbstractResolvableFuture abstractResolvableFuture = this.delegate;
        return abstractResolvableFuture.toString();
    }
}
