package androidx.core.util;

/** PlatformConsumer.kt */
public final class ConsumerKt {
    private ConsumerKt() {}

    public static final java.util.function.Consumer asConsumer(j7.d item) {
        androidx.core.util.ContinuationConsumer continuationConsumer = new androidx.core.util.ContinuationConsumer(item);
        return continuationConsumer;
    }
}
