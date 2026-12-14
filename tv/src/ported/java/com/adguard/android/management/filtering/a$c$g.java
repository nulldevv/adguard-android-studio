package com.adguard.android.management.filtering;

/** FilteringManager.kt */
public final class a$c$g {
    public final boolean a;
    public final int b;

    public a$c$g(boolean flag, int value) {
        this.a = flag;
        this.b = value;
    }

    public final boolean a() {
        return this.a;
    }

    public final int b() {
        return this.b;
    }

    public boolean equals(Object object) {
        if (this != object) {
            boolean flag = object instanceof com.adguard.android.management.filtering.a$c$g;
            if (flag) {
                com.adguard.android.management.filtering.a$c$g item = (com.adguard.android.management.filtering.a$c$g) object;
                boolean flag2 = this.a;
                boolean flag3 = item.a;
                if (flag2 == flag3) {
                    int value = this.b;
                    int value2 = item.b;
                    if (value == value2) {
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
        int value3 = this.b;
        int value4 = Integer.hashCode(value3);
        return (value2 + value4);
    }

    public String toString() {
        boolean flag = this.a;
        int value = this.b;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("ThirdPartyCookieParams(selfDestructingThirdPartyCookie=");
        stringBuilder.append(flag);
        stringBuilder.append(", thirdPartyCookieValue=");
        stringBuilder.append(value);
        stringBuilder.append(")");
        return stringBuilder.toString();
    }
}
