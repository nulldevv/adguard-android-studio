package com.adguard.android.ui.viewmodel.browser;

/** BrowserNavigationStrategy.kt */
public final class a$n implements com.adguard.android.ui.viewmodel.browser.a {
    public static final com.adguard.android.ui.viewmodel.browser.a$n a;

    static {
        com.adguard.android.ui.viewmodel.browser.a$n item = new com.adguard.android.ui.viewmodel.browser.a$n();
        a = item;
    }

    public a$n() {}

    public boolean equals(Object object) {
        if (this != object) {
            boolean flag = object instanceof com.adguard.android.ui.viewmodel.browser.a$n;
            if (flag) {
                return true;
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return -653960879;
    }

    public String toString() {
        return "ShowClearDataDialog";
    }
}
