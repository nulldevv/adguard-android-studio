package androidx.core.util;

/** Runnable.kt */
public final class RunnableKt {
    private RunnableKt() {}

    public static final Runnable asRunnable(j7.d item) {
        androidx.core.util.ContinuationRunnable continuationRunnable = new androidx.core.util.ContinuationRunnable(item);
        return continuationRunnable;
    }
}
