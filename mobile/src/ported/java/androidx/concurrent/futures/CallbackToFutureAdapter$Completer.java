package androidx.concurrent.futures;

/** CallbackToFutureAdapter.java */
public final class CallbackToFutureAdapter$Completer {
    private boolean attemptedSetting;
    private androidx.concurrent.futures.ResolvableFuture cancellationFuture;
    androidx.concurrent.futures.CallbackToFutureAdapter$SafeFuture future;
    Object tag;

    public CallbackToFutureAdapter$Completer() {
        androidx.concurrent.futures.ResolvableFuture resolvableFuture = androidx.concurrent.futures.ResolvableFuture.create();
        this.cancellationFuture = resolvableFuture;
    }

    private void setCompletedNormally() {
        this.tag = null;
        this.future = null;
        this.cancellationFuture = null;
    }

    public void addCancellationListener(Runnable runnable, java.util.concurrent.Executor executor) {
        androidx.concurrent.futures.ResolvableFuture resolvableFuture = this.cancellationFuture;
        if (resolvableFuture == null) {
            return;
        }
        ((a6.a) resolvableFuture).addListener(runnable, executor);
    }

    public void finalize() {
        androidx.concurrent.futures.CallbackToFutureAdapter$SafeFuture safeFuture = this.future;
        if (safeFuture == null) {
            boolean flag = this.attemptedSetting;
            if (flag) {
                return;
            }
            androidx.concurrent.futures.ResolvableFuture resolvableFuture = this.cancellationFuture;
            if (resolvableFuture == null) {
                return;
            }
            resolvableFuture.set((Object) null);
            return;
        }
        boolean flag2 = safeFuture.isDone();
        if (flag2) {
            boolean flag3 = this.attemptedSetting;
            if (flag3) {
                return;
            }
            androidx.concurrent.futures.ResolvableFuture resolvableFuture2 = this.cancellationFuture;
            if (resolvableFuture2 == null) {
                return;
            }
            resolvableFuture2.set((Object) null);
            return;
        }
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("The completer object was garbage collected - this future would otherwise never complete. The tag was: ");
        Object object = this.tag;
        stringBuilder.append(object);
        String text = stringBuilder.toString();
        androidx.concurrent.futures.CallbackToFutureAdapter$FutureGarbageCollectedException futureGarbageCollectedException = new androidx.concurrent.futures.CallbackToFutureAdapter$FutureGarbageCollectedException(text);
        safeFuture.setException((Throwable) futureGarbageCollectedException);
        boolean flag4 = this.attemptedSetting;
        if (flag4) {
            return;
        }
        androidx.concurrent.futures.ResolvableFuture resolvableFuture3 = this.cancellationFuture;
        if (resolvableFuture3 == null) {
            return;
        }
        resolvableFuture3.set((Object) null);
    }

    public void fireCancellationListeners() {
        this.tag = null;
        this.future = null;
        androidx.concurrent.futures.ResolvableFuture resolvableFuture = this.cancellationFuture;
        resolvableFuture.set((Object) null);
    }

    public boolean set(Object object) {
        this.attemptedSetting = true;
        androidx.concurrent.futures.CallbackToFutureAdapter$SafeFuture safeFuture = this.future;
        if (safeFuture == null) {
            if (0 == 0) {
                return false;
            }
            this.setCompletedNormally();
            return false;
        }
        boolean flag = safeFuture.set(object);
        if (!flag) {
            if (0 == 0) {
                return false;
            }
            this.setCompletedNormally();
            return false;
        }
        if (1 == 0) {
            return true;
        }
        this.setCompletedNormally();
        return true;
    }

    public boolean setCancelled() {
        this.attemptedSetting = true;
        androidx.concurrent.futures.CallbackToFutureAdapter$SafeFuture safeFuture = this.future;
        if (safeFuture == null) {
            if (0 == 0) {
                return false;
            }
            this.setCompletedNormally();
            return false;
        }
        boolean flag = safeFuture.cancelWithoutNotifyingCompleter(true);
        if (!flag) {
            if (0 == 0) {
                return false;
            }
            this.setCompletedNormally();
            return false;
        }
        if (1 == 0) {
            return true;
        }
        this.setCompletedNormally();
        return true;
    }

    public boolean setException(Throwable throwable) {
        this.attemptedSetting = true;
        androidx.concurrent.futures.CallbackToFutureAdapter$SafeFuture safeFuture = this.future;
        if (safeFuture == null) {
            if (0 == 0) {
                return false;
            }
            this.setCompletedNormally();
            return false;
        }
        boolean flag = safeFuture.setException(throwable);
        if (!flag) {
            if (0 == 0) {
                return false;
            }
            this.setCompletedNormally();
            return false;
        }
        if (1 == 0) {
            return true;
        }
        this.setCompletedNormally();
        return true;
    }
}
