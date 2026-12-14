package g;

/** ActivityExtensions.kt */
public final class a {
    private a() {}

    public static final void a(android.app.Activity activity) {
        kotlin.jvm.internal.p.g((Object) activity, "<this>");
        android.view.Window window = activity.getWindow();
        androidx.core.view.WindowCompat.setDecorFitsSystemWindows(window, false);
        window.clearFlags(0x4000000);
        window.addFlags(-2147483648);
        window.setStatusBarColor(0);
        window.setFlags(1024, 1024);
        android.app.ActionBar actionBar = activity.getActionBar();
        if (actionBar == null) {
            return;
        }
        actionBar.hide();
    }
}
