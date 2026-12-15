package android.support.v4.media.session;

import android.os.Parcel;
import android.os.Parcelable;
import android.os.ResultReceiver;
import android.os.Parcelable.Creator;

/** MediaSessionCompat.java */
final class MediaSessionCompat$ResultReceiverWrapper implements Parcelable {
    public static final Creator CREATOR = new MediaSessionCompat$ResultReceiverWrapper$a();
    public ResultReceiver e;

    public MediaSessionCompat$ResultReceiverWrapper(Parcel parcel) {
        this.e = (ResultReceiver)ResultReceiver.CREATOR.createFromParcel(parcel);
    }

    public int describeContents() {
        return 0;
    }

    public void writeToParcel(Parcel parcel, int number) {
        this.e.writeToParcel(parcel, number);
    }
}
