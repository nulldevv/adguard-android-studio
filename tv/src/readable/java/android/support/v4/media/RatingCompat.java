package android.support.v4.media;

import android.os.Parcel;
import android.os.Parcelable;
import android.os.Parcelable.Creator;

public final class RatingCompat implements Parcelable {
    public static final Creator CREATOR = new RatingCompat$a();
    public final int e;
    public final float i;

    public RatingCompat(int number, float amount) {
        this.e = number;
        this.i = amount;
    }

    public int describeContents() {
        return this.e;
    }

    public String toString() {
        StringBuilder builder = new StringBuilder();
        builder.append("Rating:style=");
        builder.append(this.e);
        builder.append(" rating=");
        float amount = this.i;
        String text;
        if (amount < 0.0F) {
            text = "unrated";
        } else {
            text = String.valueOf(amount);
        }

        builder.append(text);
        return builder.toString();
    }

    public void writeToParcel(Parcel parcel, int number) {
        parcel.writeInt(this.e);
        parcel.writeFloat(this.i);
    }
}
