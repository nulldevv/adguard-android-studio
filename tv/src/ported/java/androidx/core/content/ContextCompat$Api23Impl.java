package androidx.core.content;

/** ContextCompat.java */
class ContextCompat$Api23Impl {
    private ContextCompat$Api23Impl() {}

    public static int getColor(android.content.Context context, int value) {
        return context.getColor(value);
    }

    public static Object getSystemService(android.content.Context context, Class type) {
        return context.getSystemService(type);
    }

    public static String getSystemServiceName(android.content.Context context, Class type) {
        return context.getSystemServiceName(type);
    }
}
