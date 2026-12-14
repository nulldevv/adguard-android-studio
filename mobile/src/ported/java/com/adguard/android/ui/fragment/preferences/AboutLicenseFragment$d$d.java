package com.adguard.android.ui.fragment.preferences;

/** AboutLicenseFragment.kt */
public final class AboutLicenseFragment$d$d implements com.adguard.android.ui.fragment.preferences.AboutLicenseFragment$d {
    public final String a;

    public AboutLicenseFragment$d$d(String renewUrl) {
        kotlin.jvm.internal.p.g((Object) renewUrl, "renewUrl");
        this.a = renewUrl;
    }

    public final String a() {
        return this.a;
    }

    public boolean equals(Object object) {
        if (this != object) {
            boolean flag = object instanceof com.adguard.android.ui.fragment.preferences.AboutLicenseFragment$d$d;
            if (flag) {
                com.adguard.android.ui.fragment.preferences.AboutLicenseFragment$d$d item = (com.adguard.android.ui.fragment.preferences.AboutLicenseFragment$d$d) object;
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
        stringBuilder.append("Upgrade(renewUrl=");
        stringBuilder.append(text);
        stringBuilder.append(")");
        return stringBuilder.toString();
    }
}
