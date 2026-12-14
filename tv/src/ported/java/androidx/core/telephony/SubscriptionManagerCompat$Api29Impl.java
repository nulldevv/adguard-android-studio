package androidx.core.telephony;

/** SubscriptionManagerCompat.java */
class SubscriptionManagerCompat$Api29Impl {
    private SubscriptionManagerCompat$Api29Impl() {}

    public static int getSlotIndex(int value) {
        return android.telephony.SubscriptionManager.getSlotIndex(value);
    }
}
