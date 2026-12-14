package com.adguard.android.ui.viewmodel.browser;

/** BrowserNavigationStrategy.kt */
public final class a$a implements com.adguard.android.ui.viewmodel.browser.a {
    public final long a;

    public a$a(long value) {
        this.a = value;
    }

    public final long a() {
        return this.a;
    }

    public boolean equals(Object object) {
        if (this != object) {
            boolean flag = object instanceof com.adguard.android.ui.viewmodel.browser.a$a;
            if (flag) {
                com.adguard.android.ui.viewmodel.browser.a$a item = (com.adguard.android.ui.viewmodel.browser.a$a) object;
                long value = this.a;
                long value2 = item.a;
                int value3 = Long.compare(value, value2);
                if (value3 == 0) {
                    return true;
                }
                return false;
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        long value = this.a;
        return Long.hashCode(value);
    }

    public String toString() {
        long value = this.a;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("ClearCookiesAndOpenSplashScreen(startTime=");
        stringBuilder.append(value);
        stringBuilder.append(")");
        return stringBuilder.toString();
    }
}
