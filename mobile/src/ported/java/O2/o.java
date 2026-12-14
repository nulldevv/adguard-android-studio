package O2;

/** ThemeSnapshot.kt */
public final class o {
    public final com.adguard.android.storage.Theme a;
    public final boolean b;
    public final String c;

    public o(com.adguard.android.storage.Theme theme, boolean flag, String languageCode) {
        kotlin.jvm.internal.p.g((Object) theme, "theme");
        kotlin.jvm.internal.p.g((Object) languageCode, "languageCode");
        this.a = theme;
        this.b = flag;
        this.c = languageCode;
    }

    public boolean equals(Object object) {
        if (this != object) {
            boolean flag = object instanceof O2.o;
            if (flag) {
                O2.o item = (O2.o) object;
                com.adguard.android.storage.Theme theme = this.a;
                com.adguard.android.storage.Theme theme2 = item.a;
                if (theme == theme2) {
                    boolean flag2 = this.b;
                    boolean flag3 = item.b;
                    if (flag2 == flag3) {
                        String text = this.c;
                        String text2 = item.c;
                        boolean flag4 = kotlin.jvm.internal.p.b((Object) text, (Object) text2);
                        if (flag4) {
                            return true;
                        }
                        return false;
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
        int value4 = (value2 + value3);
        int value5 = (value4 * 31);
        String text = this.c;
        int value6 = text.hashCode();
        return (value5 + value6);
    }

    public String toString() {
        com.adguard.android.storage.Theme theme = this.a;
        boolean flag = this.b;
        String text = this.c;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("ThemeSnapshot(theme=");
        stringBuilder.append((Object) theme);
        stringBuilder.append(", highContrast=");
        stringBuilder.append(flag);
        stringBuilder.append(", languageCode=");
        stringBuilder.append(text);
        stringBuilder.append(")");
        return stringBuilder.toString();
    }
}
