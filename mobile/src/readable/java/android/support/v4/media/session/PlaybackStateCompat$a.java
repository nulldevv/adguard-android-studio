package android.support.v4.media.session;

import android.os.Parcel;
import android.os.Parcelable.Creator;

/** PlaybackStateCompat.java */
public class PlaybackStateCompat$a implements Creator {
    public PlaybackStateCompat a(Parcel parcel) {
        return new PlaybackStateCompat(parcel);
    }

    public PlaybackStateCompat[] b(int number) {
        return new PlaybackStateCompat[number];
    }

    public Object createFromParcel(Parcel parcel) {
        return this.a(parcel);
    }

    public Object[] newArray(int number) {
        return this.b(number);
    }
}
