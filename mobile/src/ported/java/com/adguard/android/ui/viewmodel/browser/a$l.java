package com.adguard.android.ui.viewmodel.browser;

/** BrowserNavigationStrategy.kt */
public final class a$l implements com.adguard.android.ui.viewmodel.browser.a {
    public final String a;

    public a$l(String sessionId) {
        kotlin.jvm.internal.p.g((Object) sessionId, "sessionId");
        this.a = sessionId;
    }

    public final String a() {
        return this.a;
    }

    public boolean equals(Object object) {
        if (this != object) {
            boolean flag = object instanceof com.adguard.android.ui.viewmodel.browser.a$l;
            if (flag) {
                com.adguard.android.ui.viewmodel.browser.a$l item = (com.adguard.android.ui.viewmodel.browser.a$l) object;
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
        stringBuilder.append("RemoveTab(sessionId=");
        stringBuilder.append(text);
        stringBuilder.append(")");
        return stringBuilder.toString();
    }
}
