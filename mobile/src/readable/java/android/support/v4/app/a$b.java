package android.support.v4.app;

import android.os.Parcel;
import android.os.Parcelable;
import android.os.Parcelable.Creator;

/** INotificationSideChannel.java */
public class a$b {
    public static Object a(Parcel parcel, Creator creator) {
        return c(parcel, creator);
    }

    public static void b(Parcel parcel, Parcelable parcelable, int number) {
        d(parcel, parcelable, number);
    }

    public static Object c(Parcel parcel, Creator creator) {
        return parcel.readInt() != 0 ? creator.createFromParcel(parcel) : null;
    }

    public static void d(Parcel parcel, Parcelable parcelable, int number) {
        if (parcelable != null) {
            parcel.writeInt(1);
            parcelable.writeToParcel(parcel, number);
        } else {
            parcel.writeInt(0);
        }
    }
}
