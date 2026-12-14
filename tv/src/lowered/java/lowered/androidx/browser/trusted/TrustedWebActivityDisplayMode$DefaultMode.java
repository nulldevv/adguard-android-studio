package lowered.androidx.browser.trusted;

/** androidx.browser.trusted.TrustedWebActivityDisplayMode$DefaultMode */
public final class TrustedWebActivityDisplayMode$DefaultMode {
    public static int ID;

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        ((api.java.lang.Object) self).$init();
        return;
    }

    /** toBundle()Landroid/os/Bundle; */
    public static Object toBundle(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i2 = 0;
        o0 = api.android.os.Bundle.$allocate();
        ((api.android.os.Bundle) o0).$init();
        o1 = "androidx.browser.trusted.displaymode.KEY_ID";
        i2 = 0;
        o2 = null;
        ((api.android.os.BaseBundle) o0).putInt(o1, i2);
        return o0;
    }
}
