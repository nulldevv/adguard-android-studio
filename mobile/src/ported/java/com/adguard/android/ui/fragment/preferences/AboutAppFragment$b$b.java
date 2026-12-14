package com.adguard.android.ui.fragment.preferences;

/** AboutAppFragment.kt */
public final class AboutAppFragment$b$b implements com.adguard.android.ui.fragment.preferences.AboutAppFragment$b {
    public final String a;
    public final String b;

    public AboutAppFragment$b$b(String versionTitle, String appVersionToUpdate) {
        kotlin.jvm.internal.p.g((Object) versionTitle, "versionTitle");
        kotlin.jvm.internal.p.g((Object) appVersionToUpdate, "appVersionToUpdate");
        this.a = versionTitle;
        this.b = appVersionToUpdate;
    }

    public final String a() {
        return this.b;
    }

    public final String b() {
        return this.a;
    }

    public boolean equals(Object object) {
        if (this != object) {
            boolean flag = object instanceof com.adguard.android.ui.fragment.preferences.AboutAppFragment$b$b;
            if (flag) {
                com.adguard.android.ui.fragment.preferences.AboutAppFragment$b$b item = (com.adguard.android.ui.fragment.preferences.AboutAppFragment$b$b) object;
                String text = this.a;
                String text2 = item.a;
                boolean flag2 = kotlin.jvm.internal.p.b((Object) text, (Object) text2);
                if (flag2) {
                    String text3 = this.b;
                    String text4 = item.b;
                    boolean flag3 = kotlin.jvm.internal.p.b((Object) text3, (Object) text4);
                    if (flag3) {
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
        String text = this.a;
        int value = text.hashCode();
        int value2 = (value * 31);
        String text2 = this.b;
        int value3 = text2.hashCode();
        return (value2 + value3);
    }

    public String toString() {
        String text = this.a;
        String text2 = this.b;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("TechnicalInfo(versionTitle=");
        stringBuilder.append(text);
        stringBuilder.append(", appVersionToUpdate=");
        stringBuilder.append(text2);
        stringBuilder.append(")");
        return stringBuilder.toString();
    }
}
