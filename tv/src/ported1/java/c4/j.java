package c4;

/** ThemeAssistant.kt */
public final class j {
    public static final c4.j a;

    static {
        c4.j item = new c4.j();
        a = item;
    }

    public j() {}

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
