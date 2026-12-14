package com.adguard.android.ui.viewmodel.browser;

/** BrowserNavigationStrategy.kt */
public final class a$h implements com.adguard.android.ui.viewmodel.browser.a {
    public final String a;
    public final String b;

    public a$h(String sessionId, String text) {
        kotlin.jvm.internal.p.g((Object) sessionId, "sessionId");
        this.a = sessionId;
        this.b = text;
    }

    public final String a() {
        return this.a;
    }

    public final String b() {
        return this.b;
    }

    public boolean equals(Object object) {
        if (this != object) {
            boolean flag = object instanceof com.adguard.android.ui.viewmodel.browser.a$h;
            if (flag) {
                com.adguard.android.ui.viewmodel.browser.a$h item = (com.adguard.android.ui.viewmodel.browser.a$h) object;
                String text = this.a;
                String text2 = item.a;
                boolean flag2 = kotlin.jvm.internal.p.b((Object) text, (Object) text2);
                if (flag2) {
                    String text3 = this.b;
                    String text4 = item.b;
                    boolean flag3 = kotlin.jvm.internal.p.b((Object) text3, (Object) text4);
                    if (flag3) {
                        return true;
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
        if (text2 != null) {
            int value3 = text2.hashCode();
            return (value2 + value3);
        }
        return (value2 + 0);
    }

    public String toString() {
        String text = this.a;
        String text2 = this.b;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("OpenExistingTabAndCloseAnotherTabIfNecessary(sessionId=");
        stringBuilder.append(text);
        stringBuilder.append(", sessionIdToBeClosed=");
        stringBuilder.append(text2);
        stringBuilder.append(")");
        return stringBuilder.toString();
    }
}
