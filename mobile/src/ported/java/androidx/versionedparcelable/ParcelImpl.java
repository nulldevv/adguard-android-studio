package androidx.versionedparcelable;

/** ParcelImpl.java */
public class ParcelImpl implements android.os.Parcelable {
    public static final android.os.Parcelable.Creator CREATOR;
    private final androidx.versionedparcelable.VersionedParcelable mParcel;

    static {
        androidx.versionedparcelable.ParcelImpl$1 item = new androidx.versionedparcelable.ParcelImpl$1();
        CREATOR = item;
    }

    public ParcelImpl(android.os.Parcel parcel) {
        androidx.versionedparcelable.VersionedParcelParcel versionedParcelParcel = new androidx.versionedparcelable.VersionedParcelParcel(parcel);
        androidx.versionedparcelable.VersionedParcelable versionedParcelable = ((androidx.versionedparcelable.VersionedParcel) versionedParcelParcel).readVersionedParcelable();
        this.mParcel = versionedParcelable;
    }

    public ParcelImpl(androidx.versionedparcelable.VersionedParcelable versionedParcelable) {
        this.mParcel = versionedParcelable;
    }

    public int describeContents() {
        return 0;
    }

    public androidx.versionedparcelable.VersionedParcelable getVersionedParcel() {
        return this.mParcel;
    }

    public void writeToParcel(android.os.Parcel parcel, int value) {
        androidx.versionedparcelable.VersionedParcelParcel versionedParcelParcel = new androidx.versionedparcelable.VersionedParcelParcel(parcel);
        androidx.versionedparcelable.VersionedParcelable versionedParcelable = this.mParcel;
        ((androidx.versionedparcelable.VersionedParcel) versionedParcelParcel).writeVersionedParcelable(versionedParcelable);
    }
}
