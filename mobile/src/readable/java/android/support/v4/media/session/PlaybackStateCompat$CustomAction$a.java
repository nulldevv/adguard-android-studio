package android.support.v4.media.session;

import android.os.Parcel;
import android.os.Parcelable.Creator;
import android.support.v4.media.session.PlaybackStateCompat$CustomAction;

/** PlaybackStateCompat.java */
public class PlaybackStateCompat$CustomAction$a implements Creator {
    public PlaybackStateCompat$CustomAction a(Parcel parcel) {
        return new PlaybackStateCompat$CustomAction(parcel);
    }

    public PlaybackStateCompat$CustomAction[] b(int number) {
        return new PlaybackStateCompat$CustomAction[number];
    }

    public Object createFromParcel(Parcel parcel) {
        return this.a(parcel);
    }

    public Object[] newArray(int number) {
        return this.b(number);
    }
}
