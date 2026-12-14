package com.adguard.android.ui.viewmodel.browser;

/** BrowserNavigationStrategy.kt */
public final class a$i implements com.adguard.android.ui.viewmodel.browser.a {
    public final String a;

    public a$i() {
        this((String) null, 1, (kotlin.jvm.internal.h) null);
    }

    public a$i(String text) {
        this.a = text;
    }

    public a$i(String text, int value, kotlin.jvm.internal.h item) {
        this(((value & 1) != 0 ? null : text));
    }

    public final String a() {
        return this.a;
    }

    public boolean equals(Object object) {
        if (this != object) {
            boolean flag = object instanceof com.adguard.android.ui.viewmodel.browser.a$i;
            if (flag) {
                com.adguard.android.ui.viewmodel.browser.a$i item = (com.adguard.android.ui.viewmodel.browser.a$i) object;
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
        if (text != null) {
            return text.hashCode();
        }
        return 0;
    }

    public String toString() {
        String text = this.a;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("OpenHomeScreenAndCloseAnotherTabIfNecessary(sessionIdToBeClosed=");
        stringBuilder.append(text);
        stringBuilder.append(")");
        return stringBuilder.toString();
    }
}
