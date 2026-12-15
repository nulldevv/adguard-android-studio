package android.support.v4.media.session;

import android.os.Parcel;
import android.os.Parcelable.Creator;

/** ParcelableVolumeInfo.java */
public class ParcelableVolumeInfo$a implements Creator {
    public ParcelableVolumeInfo a(Parcel parcel) {
        return new ParcelableVolumeInfo(parcel);
    }

    public ParcelableVolumeInfo[] b(int number) {
        return new ParcelableVolumeInfo[number];
    }

    public Object createFromParcel(Parcel parcel) {
        return this.a(parcel);
    }

    public Object[] newArray(int number) {
        return this.b(number);
    }
}
