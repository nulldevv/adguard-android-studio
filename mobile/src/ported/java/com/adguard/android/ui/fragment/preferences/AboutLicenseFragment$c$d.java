package com.adguard.android.ui.fragment.preferences;

/** AboutLicenseFragment.kt */
public final class AboutLicenseFragment$c$d extends com.adguard.android.ui.fragment.preferences.AboutLicenseFragment$c {
    public final String f;

    public AboutLicenseFragment$c$d(String accountUrl) {
        super(true, true, false, true, accountUrl, 4, (kotlin.jvm.internal.h) null);
        kotlin.jvm.internal.p.g((Object) accountUrl, "accountUrl");
        this.f = accountUrl;
    }

    public String a() {
        return this.f;
    }

    public boolean equals(Object object) {
        if (this != object) {
            boolean flag = object instanceof com.adguard.android.ui.fragment.preferences.AboutLicenseFragment$c$d;
            if (flag) {
                com.adguard.android.ui.fragment.preferences.AboutLicenseFragment$c$d item = (com.adguard.android.ui.fragment.preferences.AboutLicenseFragment$c$d) object;
                String text = this.f;
                String text2 = item.f;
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
        String text = this.f;
        return text.hashCode();
    }

    public String toString() {
        String text = this.f;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("Paid(accountUrl=");
        stringBuilder.append(text);
        stringBuilder.append(")");
        return stringBuilder.toString();
    }
}
