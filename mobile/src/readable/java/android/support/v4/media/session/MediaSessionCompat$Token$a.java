package android.support.v4.media.session;

import android.os.Parcel;
import android.os.Parcelable.Creator;
import android.support.v4.media.session.MediaSessionCompat$Token;

/** MediaSessionCompat.java */
public class MediaSessionCompat$Token$a implements Creator {
    public MediaSessionCompat$Token a(Parcel parcel) {
        return new MediaSessionCompat$Token(parcel.readParcelable(null));
    }

    public MediaSessionCompat$Token[] b(int number) {
        return new MediaSessionCompat$Token[number];
    }

    public Object createFromParcel(Parcel parcel) {
        return this.a(parcel);
    }

    public Object[] newArray(int number) {
        return this.b(number);
    }
}
