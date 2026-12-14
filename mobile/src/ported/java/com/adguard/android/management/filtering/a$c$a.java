package com.adguard.android.management.filtering;

/** FilteringManager.kt */
public final class a$c$a {
    public final boolean a;
    public final String b;

    public a$c$a(boolean flag, String customIpAddress) {
        kotlin.jvm.internal.p.g((Object) customIpAddress, "customIpAddress");
        this.a = flag;
        this.b = customIpAddress;
    }

    public final String a() {
        return this.b;
    }

    public final boolean b() {
        return this.a;
    }

    public boolean equals(Object object) {
        if (this != object) {
            boolean flag = object instanceof com.adguard.android.management.filtering.a$c$a;
            if (flag) {
                com.adguard.android.management.filtering.a$c$a item = (com.adguard.android.management.filtering.a$c$a) object;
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
        stringBuilder.append("CustomIPAddressParams(hideIpAddress=");
        stringBuilder.append(flag);
        stringBuilder.append(", customIpAddress=");
        stringBuilder.append(text);
        stringBuilder.append(")");
        return stringBuilder.toString();
    }
}
