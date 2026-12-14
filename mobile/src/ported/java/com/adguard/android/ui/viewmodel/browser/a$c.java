package com.adguard.android.ui.viewmodel.browser;

/** BrowserNavigationStrategy.kt */
public final class a$c implements com.adguard.android.ui.viewmodel.browser.a {
    public static final com.adguard.android.ui.viewmodel.browser.a$c a;

    static {
        com.adguard.android.ui.viewmodel.browser.a$c item = new com.adguard.android.ui.viewmodel.browser.a$c();
        a = item;
    }

    public a$c() {}

    public boolean equals(Object object) {
        if (this != object) {
            boolean flag = object instanceof com.adguard.android.ui.viewmodel.browser.a$c;
            if (flag) {
                return true;
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return 0x44c9faa1;
    }

    public String toString() {
        return "CloseBrowser";
    }
}
