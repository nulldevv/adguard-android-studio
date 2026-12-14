package com.adguard.android.ui.viewmodel.browser;

/** BrowserNavigationStrategy.kt */
public final class a$b implements com.adguard.android.ui.viewmodel.browser.a {
    public final boolean a;

    public a$b(boolean flag) {
        this.a = flag;
    }

    public final boolean a() {
        return this.a;
    }

    public boolean equals(Object object) {
        if (this != object) {
            boolean flag = object instanceof com.adguard.android.ui.viewmodel.browser.a$b;
            if (flag) {
                com.adguard.android.ui.viewmodel.browser.a$b item = (com.adguard.android.ui.viewmodel.browser.a$b) object;
                boolean flag2 = this.a;
                boolean flag3 = item.a;
                if (flag2 == flag3) {
                    return true;
                }
                return false;
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        boolean flag = this.a;
        return Boolean.hashCode(flag);
    }

    public String toString() {
        boolean flag = this.a;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("CloseAllTabsAndOpenHomeScreen(clearWebViews=");
        stringBuilder.append(flag);
        stringBuilder.append(")");
        return stringBuilder.toString();
    }
}
