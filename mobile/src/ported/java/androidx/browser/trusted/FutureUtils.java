package androidx.browser.trusted;

/** FutureUtils.java */
class FutureUtils {
    private FutureUtils() {}

    public static a6.a immediateFailedFuture(Throwable throwable) {
        androidx.concurrent.futures.ResolvableFuture resolvableFuture = androidx.concurrent.futures.ResolvableFuture.create();
        resolvableFuture.setException(throwable);
        return resolvableFuture;
    }
}
