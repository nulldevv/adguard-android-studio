package y2;

/** AndroidDeepLinkActivityLauncher.kt */
public final class b implements y2.d {
    public static final y2.b a;

    static {
        y2.b item = new y2.b();
        a = item;
    }

    public b() {}

    public void a(android.content.Context context, Class activityClass, String text, android.net.Uri uri, int value) {
        kotlin.jvm.internal.p.g((Object) context, "context");
        kotlin.jvm.internal.p.g((Object) activityClass, "activityClass");
        g5.k item = g5.k.a;
        if (text == null) {
            g5.k.x(item, context, activityClass, (android.os.Bundle) null, (android.content.Intent) null, uri, value, 8, (Object) null);
            return;
        }
        android.os.Bundle bundle = new android.os.Bundle();
        ((android.os.BaseBundle) bundle).putBoolean(text, true);
        g5.k.x(item, context, activityClass, bundle, (android.content.Intent) null, uri, value, 8, (Object) null);
    }
}
