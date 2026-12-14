package androidx.core.util;

/** AndroidXConsumer.kt */
public final class AndroidXConsumerKt {
    private AndroidXConsumerKt() {}

    public static final androidx.core.util.Consumer asAndroidXConsumer(j7.d item) {
        androidx.core.util.AndroidXContinuationConsumer androidXContinuationConsumer = new androidx.core.util.AndroidXContinuationConsumer(item);
        return androidXContinuationConsumer;
    }
}
