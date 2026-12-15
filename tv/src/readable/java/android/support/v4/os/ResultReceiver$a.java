package android.support.v4.os;

import android.os.Parcel;
import android.os.Parcelable.Creator;

/** ResultReceiver.java */
public class ResultReceiver$a implements Creator {
    public ResultReceiver a(Parcel parcel) {
        return new ResultReceiver(parcel);
    }

    public ResultReceiver[] b(int number) {
        return new ResultReceiver[number];
    }

    public Object createFromParcel(Parcel parcel) {
        return this.a(parcel);
    }

    public Object[] newArray(int number) {
        return this.b(number);
    }
}
