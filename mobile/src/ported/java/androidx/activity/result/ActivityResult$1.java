package androidx.activity.result;

/** ActivityResult.java */
class ActivityResult$1 implements android.os.Parcelable.Creator {
    public ActivityResult$1() {}

    public androidx.activity.result.ActivityResult createFromParcelTyped(android.os.Parcel parcel) {
        return new androidx.activity.result.ActivityResult(parcel);
    }

    public Object createFromParcel(android.os.Parcel parcel) {
        androidx.activity.result.ActivityResult activityResult = this.createFromParcelTyped(parcel);
        return activityResult;
    }

    public androidx.activity.result.ActivityResult[] newArrayTyped(int value) {
        return new androidx.activity.result.ActivityResult[value];
    }

    public Object[] newArray(int value) {
        androidx.activity.result.ActivityResult[] array = this.newArrayTyped(value);
        return array;
    }
}
