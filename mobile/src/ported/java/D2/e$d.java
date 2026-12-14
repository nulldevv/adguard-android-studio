package D2;

/** MobileThemeResolver.kt */
public final class e$d extends kotlin.jvm.internal.r implements t7.a {
    public final com.adguard.android.storage.Theme e;
    public final boolean i;
    public final int j;

    public e$d(com.adguard.android.storage.Theme theme, boolean flag, int value) {
        super(0);
        this.e = theme;
        this.i = flag;
        this.j = value;
    }

    public Object invoke() {
        String text = this.invokeTyped();
        return text;
    }

    public final String invokeTyped() {
        com.adguard.android.storage.Theme theme = this.e;
        String text = ((Enum) theme).name();
        boolean flag = this.i;
        int value = this.j;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("Resolved ID for theme=");
        stringBuilder.append(text);
        stringBuilder.append(" isContrast=");
        stringBuilder.append(flag);
        stringBuilder.append(": ");
        stringBuilder.append(value);
        return stringBuilder.toString();
    }
}
