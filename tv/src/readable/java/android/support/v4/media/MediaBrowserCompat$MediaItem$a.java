package android.support.v4.media;

import android.os.Parcel;
import android.os.Parcelable.Creator;
import android.support.v4.media.MediaBrowserCompat$MediaItem;

/** MediaBrowserCompat.java */
public class MediaBrowserCompat$MediaItem$a implements Creator {
    public MediaBrowserCompat$MediaItem a(Parcel parcel) {
        return new MediaBrowserCompat$MediaItem(parcel);
    }

    public MediaBrowserCompat$MediaItem[] b(int number) {
        return new MediaBrowserCompat$MediaItem[number];
    }

    public Object createFromParcel(Parcel parcel) {
        return this.a(parcel);
    }

    public Object[] newArray(int number) {
        return this.b(number);
    }
}
