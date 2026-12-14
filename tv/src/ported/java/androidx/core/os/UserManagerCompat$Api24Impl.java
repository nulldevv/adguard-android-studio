package androidx.core.os;

/** UserManagerCompat.java */
class UserManagerCompat$Api24Impl {
    private UserManagerCompat$Api24Impl() {}

    public static boolean isUserUnlocked(android.content.Context context) {
        Class type = android.os.UserManager.class;
        Object object = context.getSystemService(type);
        android.os.UserManager userManager = (android.os.UserManager) object;
        return userManager.isUserUnlocked();
    }
}
