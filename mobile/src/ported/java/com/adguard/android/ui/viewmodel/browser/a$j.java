package com.adguard.android.ui.viewmodel.browser;

/** BrowserNavigationStrategy.kt */
public final class a$j implements com.adguard.android.ui.viewmodel.browser.a {
    public final String a;
    public final String b;
    public final boolean c;

    public a$j(String sessionId, String input, boolean flag) {
        kotlin.jvm.internal.p.g((Object) sessionId, "sessionId");
        kotlin.jvm.internal.p.g((Object) input, "input");
        this.a = sessionId;
        this.b = input;
        this.c = flag;
    }

    public a$j(String text, String text2, boolean flag, int value, kotlin.jvm.internal.h item) {
        this(text, text2, ((value & 4) != 0 ? false : flag));
    }

    public final boolean a() {
        return this.c;
    }

    public final String b() {
        return this.b;
    }

    public final String c() {
        return this.a;
    }

    public boolean equals(Object object) {
        if (this != object) {
            boolean flag = object instanceof com.adguard.android.ui.viewmodel.browser.a$j;
            if (flag) {
                com.adguard.android.ui.viewmodel.browser.a$j item = (com.adguard.android.ui.viewmodel.browser.a$j) object;
                String text = this.a;
                String text2 = item.a;
                boolean flag2 = kotlin.jvm.internal.p.b((Object) text, (Object) text2);
                if (flag2) {
                    String text3 = this.b;
                    String text4 = item.b;
                    boolean flag3 = kotlin.jvm.internal.p.b((Object) text3, (Object) text4);
                    if (flag3) {
                        boolean flag4 = this.c;
                        boolean flag5 = item.c;
                        if (flag4 == flag5) {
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
        boolean flag = this.c;
        int value6 = Boolean.hashCode(flag);
        return (value5 + value6);
    }

    public String toString() {
        String text = this.a;
        String text2 = this.b;
        boolean flag = this.c;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("OpenNewTab(sessionId=");
        stringBuilder.append(text);
        stringBuilder.append(", input=");
        stringBuilder.append(text2);
        stringBuilder.append(", externalLink=");
        stringBuilder.append(flag);
        stringBuilder.append(")");
        return stringBuilder.toString();
    }
}
