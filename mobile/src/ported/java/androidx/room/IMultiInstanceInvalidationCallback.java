package androidx.room;

/** IMultiInstanceInvalidationCallback.java */
public interface IMultiInstanceInvalidationCallback extends android.os.IInterface {
    public static final String DESCRIPTOR = "androidx.room.IMultiInstanceInvalidationCallback";

    void onInvalidation(String[] array);
}
