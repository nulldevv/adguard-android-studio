package J2;

/** AppLanguageViewModel.kt */
public final class a$a implements M5.b$a {
    public com.adguard.android.storage.Theme a;
    public boolean b;
    public String c;
    public String d;
    public java.util.Map e;

    public a$a(com.adguard.android.storage.Theme theme, boolean flag, String languageCode, String defaultLanguageCode, java.util.Map supportedLanguages) {
        kotlin.jvm.internal.p.g((Object) theme, "theme");
        kotlin.jvm.internal.p.g((Object) languageCode, "languageCode");
        kotlin.jvm.internal.p.g((Object) defaultLanguageCode, "defaultLanguageCode");
        kotlin.jvm.internal.p.g((Object) supportedLanguages, "supportedLanguages");
        this.a = theme;
        this.b = flag;
        this.c = languageCode;
        this.d = defaultLanguageCode;
        this.e = supportedLanguages;
    }

    public final String a() {
        return this.d;
    }

    public final boolean b() {
        return this.b;
    }

    public final String c() {
        return this.c;
    }

    public final java.util.Map d() {
        return this.e;
    }

    public final com.adguard.android.storage.Theme e() {
        return this.a;
    }

    public boolean equals(Object object) {
        if (this != object) {
            boolean flag = object instanceof J2.a$a;
            if (flag) {
                J2.a$a item = (J2.a$a) object;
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
                            String text3 = this.d;
                            String text4 = item.d;
                            boolean flag5 = kotlin.jvm.internal.p.b((Object) text3, (Object) text4);
                            if (flag5) {
                                java.util.Map map = this.e;
                                java.util.Map map2 = item.e;
                                boolean flag6 = kotlin.jvm.internal.p.b((Object) map, (Object) map2);
                                if (flag6) {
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
                return false;
            }
            return false;
        }
        return true;
    }

    public final void f(String text) {
        kotlin.jvm.internal.p.g((Object) text, "<set-?>");
        this.d = text;
    }

    public final void g(boolean flag) {
        this.b = flag;
    }

    public final void h(String text) {
        kotlin.jvm.internal.p.g((Object) text, "<set-?>");
        this.c = text;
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
        int value7 = (value5 + value6);
        int value8 = (value7 * 31);
        String text2 = this.d;
        int value9 = text2.hashCode();
        int value10 = (value8 + value9);
        int value11 = (value10 * 31);
        java.util.Map map = this.e;
        int value12 = map.hashCode();
        return (value11 + value12);
    }

    public final void i(java.util.Map map) {
        kotlin.jvm.internal.p.g((Object) map, "<set-?>");
        this.e = map;
    }

    public final void j(com.adguard.android.storage.Theme theme) {
        kotlin.jvm.internal.p.g((Object) theme, "<set-?>");
        this.a = theme;
    }

    public String toString() {
        com.adguard.android.storage.Theme theme = this.a;
        boolean flag = this.b;
        String text = this.c;
        String text2 = this.d;
        java.util.Map map = this.e;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("Configuration(theme=");
        stringBuilder.append((Object) theme);
        stringBuilder.append(", highContrastTheme=");
        stringBuilder.append(flag);
        stringBuilder.append(", languageCode=");
        stringBuilder.append(text);
        stringBuilder.append(", defaultLanguageCode=");
        stringBuilder.append(text2);
        stringBuilder.append(", supportedLanguages=");
        stringBuilder.append((Object) map);
        stringBuilder.append(")");
        return stringBuilder.toString();
    }
}
