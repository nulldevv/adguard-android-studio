package g5;

/** ThemeAssistant.kt */
public final class t {
    public static final g5.t a;

    static {
        g5.t item = new g5.t();
        a = item;
    }

    public t() {}

    public final boolean a() {
        android.content.res.Resources resources = android.content.res.Resources.getSystem();
        android.content.res.Configuration configuration = resources.getConfiguration();
        int value = configuration.uiMode;
        int value2 = (value & 48);
        if (value2 != 32) {
            return false;
        }
        return true;
    }
}
