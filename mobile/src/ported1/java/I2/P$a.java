package I2;

/** PreferencesViewModel.kt */
public final class P$a {
    public final com.adguard.android.storage.Theme a;
    public final boolean b;

    public P$a(com.adguard.android.storage.Theme currentTheme, boolean flag) {
        kotlin.jvm.internal.p.g((Object) currentTheme, "currentTheme");
        this.a = currentTheme;
        this.b = flag;
    }

    public final boolean a() {
        return this.b;
    }

    public final com.adguard.android.storage.Theme b() {
        return this.a;
    }

    public boolean equals(Object object) {
        if (this != object) {
            boolean flag = object instanceof I2.P$a;
            if (flag) {
                I2.P$a item = (I2.P$a) object;
                com.adguard.android.storage.Theme theme = this.a;
                com.adguard.android.storage.Theme theme2 = item.a;
                if (theme == theme2) {
                    boolean flag2 = this.b;
                    boolean flag3 = item.b;
                    if (flag2 == flag3) {
                        return true;
                    }
                    return false;
                }
                return false;
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        com.adguard.android.storage.Theme theme = this.a;
        int value = theme.hashCode();
        int value2 = (value * 31);
        boolean flag = this.b;
        int value3 = Boolean.hashCode(flag);
        return (value2 + value3);
    }

    public String toString() {
        com.adguard.android.storage.Theme theme = this.a;
        boolean flag = this.b;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("Configuration(currentTheme=");
        stringBuilder.append((Object) theme);
        stringBuilder.append(", currentHighContrastTheme=");
        stringBuilder.append(flag);
        stringBuilder.append(")");
        return stringBuilder.toString();
    }
}
