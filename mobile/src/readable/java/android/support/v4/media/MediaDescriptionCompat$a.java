package android.support.v4.media;

import android.media.MediaDescription;
import android.os.Parcel;
import android.os.Parcelable;
import android.support.v4.media.MediaDescriptionCompat;

/** MediaDescriptionCompat.java */
public class MediaDescriptionCompat$a implements Parcelable.Creator {
    public MediaDescriptionCompat a(Parcel parcel) {
        return MediaDescriptionCompat.a(MediaDescription.CREATOR.createFromParcel(parcel));
    }

    public MediaDescriptionCompat[] b(int n2) {
        return new MediaDescriptionCompat[n2];
    }

    public Object createFromParcel(Parcel parcel) {
        return this.a(parcel);
    }

    public Object[] newArray(int n2) {
        return this.b(n2);
    }
}
