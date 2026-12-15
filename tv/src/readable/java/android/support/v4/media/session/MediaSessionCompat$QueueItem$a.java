package android.support.v4.media.session;

import android.os.Parcel;
import android.os.Parcelable.Creator;
import android.support.v4.media.session.MediaSessionCompat$QueueItem;

/** MediaSessionCompat.java */
public class MediaSessionCompat$QueueItem$a implements Creator {
    public MediaSessionCompat$QueueItem a(Parcel parcel) {
        return new MediaSessionCompat$QueueItem(parcel);
    }

    public MediaSessionCompat$QueueItem[] b(int number) {
        return new MediaSessionCompat$QueueItem[number];
    }

    public Object createFromParcel(Parcel parcel) {
        return this.a(parcel);
    }

    public Object[] newArray(int number) {
        return this.b(number);
    }
}
