package com.adguard.android.ui.viewmodel.browser;

/** BrowserNavigationStrategy.kt */
public final class a$d implements com.adguard.android.ui.viewmodel.browser.a {
    public static final com.adguard.android.ui.viewmodel.browser.a$d a;

    static {
        com.adguard.android.ui.viewmodel.browser.a$d item = new com.adguard.android.ui.viewmodel.browser.a$d();
        a = item;
    }

    public a$d() {}

    public boolean equals(Object object) {
        if (this != object) {
            boolean flag = object instanceof com.adguard.android.ui.viewmodel.browser.a$d;
            if (flag) {
                return true;
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return 0x1033f6af;
    }

    public String toString() {
        return "CloseSplashScreenAndOpenHomeTab";
    }
}
