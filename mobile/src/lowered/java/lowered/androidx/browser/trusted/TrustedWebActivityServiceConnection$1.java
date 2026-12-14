package lowered.androidx.browser.trusted;

/** androidx.browser.trusted.TrustedWebActivityServiceConnection$1 */
public final class TrustedWebActivityServiceConnection$1 {
    /** Landroidx/browser/trusted/TrustedWebActivityCallback; */
    public Object val$callback;

    /** <init>(Landroidx/browser/trusted/TrustedWebActivityCallback;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        ((api.androidx.browser.trusted.TrustedWebActivityServiceConnection$1) self).val$callback = arg1;
        ((api.android.support.customtabs.trusted.a$a) self).$init();
        return;
    }

    /** onExtraCallback(Ljava/lang/String;Landroid/os/Bundle;)V */
    public static void onExtraCallback(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.browser.trusted.TrustedWebActivityServiceConnection$1) self).val$callback;
        ((api.androidx.browser.trusted.TrustedWebActivityCallback) o0).onExtraCallback(arg1, arg2);
        return;
    }
}
