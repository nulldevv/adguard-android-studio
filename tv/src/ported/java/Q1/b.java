package Q1;

/** AndroidDeepLinkActivityLauncher.kt */
public final class b implements Q1.d {
    public static final Q1.b a;

    static {
        Q1.b item = new Q1.b();
        a = item;
    }

    public b() {}

    public void a(android.content.Context context, Class activityClass, String text, android.net.Uri uri, int value) {
        kotlin.jvm.internal.p.f((Object) context, "context");
        kotlin.jvm.internal.p.f((Object) activityClass, "activityClass");
        c4.f item = c4.f.a;
        if (text == null) {
            c4.f.i(item, context, activityClass, (android.os.Bundle) null, (android.content.Intent) null, uri, value, 8, (Object) null);
            return;
        }
        android.os.Bundle bundle = new android.os.Bundle();
        ((android.os.BaseBundle) bundle).putBoolean(text, true);
        c4.f.i(item, context, activityClass, bundle, (android.content.Intent) null, uri, value, 8, (Object) null);
    }
}
