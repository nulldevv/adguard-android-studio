package androidx.core.os;

/** ParcelableCompatCreatorCallbacks.java */
public interface ParcelableCompatCreatorCallbacks {
    Object createFromParcel(android.os.Parcel parcel, ClassLoader classLoader);

    Object[] newArray(int value);
}
