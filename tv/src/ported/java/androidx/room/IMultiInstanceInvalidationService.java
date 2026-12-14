package androidx.room;

/** IMultiInstanceInvalidationService.java */
public interface IMultiInstanceInvalidationService extends android.os.IInterface {
    public static final String DESCRIPTOR = "androidx.room.IMultiInstanceInvalidationService";

    void broadcastInvalidation(int value, String[] array);

    int registerCallback(androidx.room.IMultiInstanceInvalidationCallback iMultiInstanceInvalidationCallback, String text);

    void unregisterCallback(androidx.room.IMultiInstanceInvalidationCallback iMultiInstanceInvalidationCallback, int value);
}
