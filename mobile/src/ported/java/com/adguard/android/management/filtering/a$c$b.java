package com.adguard.android.management.filtering;

/** FilteringManager.kt */
public final class a$c$b {
    public final boolean a;
    public final String b;

    public a$c$b(boolean flag, String customReferer) {
        kotlin.jvm.internal.p.g((Object) customReferer, "customReferer");
        this.a = flag;
        this.b = customReferer;
    }

    public final String a() {
        return this.b;
    }

    public final boolean b() {
        return this.a;
    }

    public boolean equals(Object object) {
        if (this != object) {
            boolean flag = object instanceof com.adguard.android.management.filtering.a$c$b;
            if (flag) {
                com.adguard.android.management.filtering.a$c$b item = (com.adguard.android.management.filtering.a$c$b) object;
                boolean flag2 = this.a;
                boolean flag3 = item.a;
                if (flag2 == flag3) {
                    String text = this.b;
                    String text2 = item.b;
                    boolean flag4 = kotlin.jvm.internal.p.b((Object) text, (Object) text2);
                    if (flag4) {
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
        boolean flag = this.a;
        int value = Boolean.hashCode(flag);
        int value2 = (value * 31);
        String text = this.b;
        int value3 = text.hashCode();
        return (value2 + value3);
    }

    public String toString() {
        boolean flag = this.a;
        String text = this.b;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("CustomRefererParams(hideRefererFromThirdParties=");
        stringBuilder.append(flag);
        stringBuilder.append(", customReferer=");
        stringBuilder.append(text);
        stringBuilder.append(")");
        return stringBuilder.toString();
    }
}
