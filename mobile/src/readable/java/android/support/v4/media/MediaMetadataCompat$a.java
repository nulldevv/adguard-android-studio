package android.support.v4.media;

import android.os.Parcel;
import android.os.Parcelable.Creator;

/** MediaMetadataCompat.java */
public class MediaMetadataCompat$a implements Creator {
    public MediaMetadataCompat a(Parcel parcel) {
        return new MediaMetadataCompat(parcel);
    }

    public MediaMetadataCompat[] b(int number) {
        return new MediaMetadataCompat[number];
    }

    public Object createFromParcel(Parcel parcel) {
        return this.a(parcel);
    }

    public Object[] newArray(int number) {
        return this.b(number);
    }
}
