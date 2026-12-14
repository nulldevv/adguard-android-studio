package androidx.versionedparcelable;

/** ParcelImpl.java */
final class ParcelImpl$1 implements android.os.Parcelable.Creator {
    public ParcelImpl$1() {}

    public androidx.versionedparcelable.ParcelImpl createFromParcelTyped(android.os.Parcel parcel) {
        return new androidx.versionedparcelable.ParcelImpl(parcel);
    }

    public Object createFromParcel(android.os.Parcel parcel) {
        androidx.versionedparcelable.ParcelImpl parcelImpl = this.createFromParcelTyped(parcel);
        return parcelImpl;
    }

    public androidx.versionedparcelable.ParcelImpl[] newArrayTyped(int value) {
        return new androidx.versionedparcelable.ParcelImpl[value];
    }

    public Object[] newArray(int value) {
        androidx.versionedparcelable.ParcelImpl[] array = this.newArrayTyped(value);
        return array;
    }
}
