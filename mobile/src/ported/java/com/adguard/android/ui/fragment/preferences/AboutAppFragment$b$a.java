package com.adguard.android.ui.fragment.preferences;

/** AboutAppFragment.kt */
public final class AboutAppFragment$b$a implements com.adguard.android.ui.fragment.preferences.AboutAppFragment$b {
    public final String a;

    public AboutAppFragment$b$a(String versionTitle) {
        kotlin.jvm.internal.p.g((Object) versionTitle, "versionTitle");
        this.a = versionTitle;
    }

    public final String a() {
        return this.a;
    }

    public boolean equals(Object object) {
        if (this != object) {
            boolean flag = object instanceof com.adguard.android.ui.fragment.preferences.AboutAppFragment$b$a;
            if (flag) {
                com.adguard.android.ui.fragment.preferences.AboutAppFragment$b$a item = (com.adguard.android.ui.fragment.preferences.AboutAppFragment$b$a) object;
                String text = this.a;
                String text2 = item.a;
                boolean flag2 = kotlin.jvm.internal.p.b((Object) text, (Object) text2);
                if (flag2) {
                    return true;
                }
                return false;
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        String text = this.a;
        return text.hashCode();
    }

    public String toString() {
        String text = this.a;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("SimplifiedInfo(versionTitle=");
        stringBuilder.append(text);
        stringBuilder.append(")");
        return stringBuilder.toString();
    }
}
