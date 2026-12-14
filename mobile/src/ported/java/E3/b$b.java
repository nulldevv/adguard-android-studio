package E3;

/** ResolveApplicationIdImpl.kt */
public final class b$b {
    public b$b() {}

    public b$b(kotlin.jvm.internal.h item) {
        this();
    }

    public static final String a(E3.b$b item, android.content.Context context) {
        return item.b(context);
    }

    public final String b(android.content.Context context) {
        android.content.ContentResolver contentResolver = context.getContentResolver();
        return android.provider.Settings.Secure.getString(contentResolver, "android_id");
    }
}
