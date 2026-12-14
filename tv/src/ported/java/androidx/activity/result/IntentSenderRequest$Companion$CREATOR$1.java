package androidx.activity.result;

/** IntentSenderRequest.kt */
public final class IntentSenderRequest$Companion$CREATOR$1 implements android.os.Parcelable.Creator {
    public IntentSenderRequest$Companion$CREATOR$1() {}

    public androidx.activity.result.IntentSenderRequest createFromParcelTyped(android.os.Parcel inParcel) {
        kotlin.jvm.internal.p.f((Object) inParcel, "inParcel");
        return new androidx.activity.result.IntentSenderRequest(inParcel);
    }

    public Object createFromParcel(android.os.Parcel parcel) {
        androidx.activity.result.IntentSenderRequest intentSenderRequest = this.createFromParcelTyped(parcel);
        return intentSenderRequest;
    }

    public androidx.activity.result.IntentSenderRequest[] newArrayTyped(int value) {
        return new androidx.activity.result.IntentSenderRequest[value];
    }

    public Object[] newArray(int value) {
        androidx.activity.result.IntentSenderRequest[] array = this.newArrayTyped(value);
        return array;
    }
}
