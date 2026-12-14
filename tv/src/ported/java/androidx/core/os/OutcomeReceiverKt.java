package androidx.core.os;

/** OutcomeReceiver.kt */
public final class OutcomeReceiverKt {
    private OutcomeReceiverKt() {}

    public static final android.os.OutcomeReceiver asOutcomeReceiver(r6.d item) {
        androidx.core.os.ContinuationOutcomeReceiver continuationOutcomeReceiver = new androidx.core.os.ContinuationOutcomeReceiver(item);
        return androidx.core.os.b.a((Object) continuationOutcomeReceiver);
    }
}
