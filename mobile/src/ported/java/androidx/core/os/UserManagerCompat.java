package androidx.core.os;

/** UserManagerCompat.java */
public class UserManagerCompat {
    private UserManagerCompat() {}

    public static boolean isUserUnlocked(android.content.Context context) {
        return androidx.core.os.UserManagerCompat$Api24Impl.isUserUnlocked(context);
    }
}
