package android.support.v4.media.session;

import android.os.Parcel;
import android.os.Parcelable.Creator;

/** MediaSessionCompat.java */
public class MediaSessionCompat$ResultReceiverWrapper$a implements Creator {
    public MediaSessionCompat$ResultReceiverWrapper a(Parcel parcel) {
        return new MediaSessionCompat$ResultReceiverWrapper(parcel);
    }

    public MediaSessionCompat$ResultReceiverWrapper[] b(int number) {
        return new MediaSessionCompat$ResultReceiverWrapper[number];
    }

    public Object createFromParcel(Parcel parcel) {
        return this.a(parcel);
    }

    public Object[] newArray(int number) {
        return this.b(number);
    }
}
