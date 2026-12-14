package androidx.activity.result;

/** ActivityResult.java */
public final class ActivityResult implements android.os.Parcelable {
    public static final android.os.Parcelable.Creator CREATOR;
    private final android.content.Intent mData;
    private final int mResultCode;

    static {
        androidx.activity.result.ActivityResult$1 item = new androidx.activity.result.ActivityResult$1();
        CREATOR = item;
    }

    public ActivityResult(int value, android.content.Intent intent) {
        this.mResultCode = value;
        this.mData = intent;
    }

    public ActivityResult(android.os.Parcel parcel) {
        int value = parcel.readInt();
        this.mResultCode = value;
        int value2 = parcel.readInt();
        if (value2 != 0) {
            android.os.Parcelable.Creator creator = android.content.Intent.CREATOR;
            Object object = creator.createFromParcel(parcel);
            android.content.Intent intent = (android.content.Intent) object;
            this.mData = intent;
            return;
        }
        this.mData = null;
    }

    public static String resultCodeToString(int value) {
        if (value == -1) {
            return "RESULT_OK";
        }
        if (value == 0) {
            return "RESULT_CANCELED";
        }
        return String.valueOf(value);
    }

    public int describeContents() {
        return 0;
    }

    public android.content.Intent getData() {
        return this.mData;
    }

    public int getResultCode() {
        return this.mResultCode;
    }

    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("ActivityResult{resultCode=");
        int value = this.mResultCode;
        String text = androidx.activity.result.ActivityResult.resultCodeToString(value);
        stringBuilder.append(text);
        stringBuilder.append(", data=");
        android.content.Intent intent = this.mData;
        stringBuilder.append((Object) intent);
        stringBuilder.append((char) 125);
        return stringBuilder.toString();
    }

    public void writeToParcel(android.os.Parcel parcel, int value) {
        int value2 = this.mResultCode;
        parcel.writeInt(value2);
        android.content.Intent intent = this.mData;
        if (intent != null) {
            parcel.writeInt(1);
            android.content.Intent intent2 = this.mData;
            if (intent2 == null) {
                return;
            }
            intent2.writeToParcel(parcel, value);
            return;
        }
        parcel.writeInt(0);
        android.content.Intent intent3 = this.mData;
        if (intent3 == null) {
            return;
        }
        intent3.writeToParcel(parcel, value);
    }
}
