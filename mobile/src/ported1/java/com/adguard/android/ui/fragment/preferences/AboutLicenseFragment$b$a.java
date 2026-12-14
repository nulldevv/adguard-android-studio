package com.adguard.android.ui.fragment.preferences;

/** AboutLicenseFragment.kt */
public final class AboutLicenseFragment$b$a implements com.adguard.android.ui.fragment.preferences.AboutLicenseFragment$b {
    public final String a;
    public final String b;
    public final String c;

    public AboutLicenseFragment$b$a(String licenseUrl, String activateLicenseUrl, String adBlockerUrl) {
        kotlin.jvm.internal.p.g((Object) licenseUrl, "licenseUrl");
        kotlin.jvm.internal.p.g((Object) activateLicenseUrl, "activateLicenseUrl");
        kotlin.jvm.internal.p.g((Object) adBlockerUrl, "adBlockerUrl");
        this.a = licenseUrl;
        this.b = activateLicenseUrl;
        this.c = adBlockerUrl;
    }

    public final String a() {
        return this.b;
    }

    public final String b() {
        return this.c;
    }

    public final String c() {
        return this.a;
    }

    public boolean equals(Object object) {
        if (this != object) {
            boolean flag = object instanceof com.adguard.android.ui.fragment.preferences.AboutLicenseFragment$b$a;
            if (flag) {
                com.adguard.android.ui.fragment.preferences.AboutLicenseFragment$b$a item = (com.adguard.android.ui.fragment.preferences.AboutLicenseFragment$b$a) object;
                String text = this.a;
                String text2 = item.a;
                boolean flag2 = kotlin.jvm.internal.p.b((Object) text, (Object) text2);
                if (flag2) {
                    String text3 = this.b;
                    String text4 = item.b;
                    boolean flag3 = kotlin.jvm.internal.p.b((Object) text3, (Object) text4);
                    if (flag3) {
                        String text5 = this.c;
                        String text6 = item.c;
                        boolean flag4 = kotlin.jvm.internal.p.b((Object) text5, (Object) text6);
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
        String text = this.a;
        int value = text.hashCode();
        int value2 = (value * 31);
        String text2 = this.b;
        int value3 = text2.hashCode();
        int value4 = (value2 + value3);
        int value5 = (value4 * 31);
        String text3 = this.c;
        int value6 = text3.hashCode();
        return (value5 + value6);
    }

    public String toString() {
        String text = this.a;
        String text2 = this.b;
        String text3 = this.c;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("AlreadyPurchased(licenseUrl=");
        stringBuilder.append(text);
        stringBuilder.append(", activateLicenseUrl=");
        stringBuilder.append(text2);
        stringBuilder.append(", adBlockerUrl=");
        stringBuilder.append(text3);
        stringBuilder.append(")");
        return stringBuilder.toString();
    }
}
