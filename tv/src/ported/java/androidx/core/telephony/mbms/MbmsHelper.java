package androidx.core.telephony.mbms;

/** MbmsHelper.java */
public final class MbmsHelper {
    private MbmsHelper() {}

    public static CharSequence getBestNameForService(android.content.Context context, android.telephony.mbms.ServiceInfo serviceInfo) {
        return androidx.core.telephony.mbms.MbmsHelper$Api28Impl.getBestNameForService(context, serviceInfo);
    }
}
