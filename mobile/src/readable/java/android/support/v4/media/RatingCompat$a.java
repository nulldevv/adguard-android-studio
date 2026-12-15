package android.support.v4.media;

import android.os.Parcel;
import android.os.Parcelable.Creator;

/** RatingCompat.java */
public class RatingCompat$a implements Creator {
    public RatingCompat a(Parcel parcel) {
        return new RatingCompat(parcel.readInt(), parcel.readFloat());
    }

    public RatingCompat[] b(int number) {
        return new RatingCompat[number];
    }

    public Object createFromParcel(Parcel parcel) {
        return this.a(parcel);
    }

    public Object[] newArray(int number) {
        return this.b(number);
    }
}
