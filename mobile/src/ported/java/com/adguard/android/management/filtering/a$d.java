package com.adguard.android.management.filtering;

/** FilteringManager.kt */
public final class a$d {
    public final java.util.Set a;
    public final boolean b;
    public final String c;
    public final boolean d;
    public final String e;

    public a$d(java.util.Set filters, boolean flag, String userRules, boolean flag2, String allowListRules) {
        kotlin.jvm.internal.p.g((Object) filters, "filters");
        kotlin.jvm.internal.p.g((Object) userRules, "userRules");
        kotlin.jvm.internal.p.g((Object) allowListRules, "allowListRules");
        this.a = filters;
        this.b = flag;
        this.c = userRules;
        this.d = flag2;
        this.e = allowListRules;
    }

    public final java.util.Set a() {
        return this.a;
    }

    public boolean equals(Object object) {
        if (this != object) {
            boolean flag = object instanceof com.adguard.android.management.filtering.a$d;
            if (flag) {
                com.adguard.android.management.filtering.a$d item = (com.adguard.android.management.filtering.a$d) object;
                java.util.Set set = this.a;
                java.util.Set set2 = item.a;
                boolean flag2 = kotlin.jvm.internal.p.b((Object) set, (Object) set2);
                if (flag2) {
                    boolean flag3 = this.b;
                    boolean flag4 = item.b;
                    if (flag3 == flag4) {
                        String text = this.c;
                        String text2 = item.c;
                        boolean flag5 = kotlin.jvm.internal.p.b((Object) text, (Object) text2);
                        if (flag5) {
                            boolean flag6 = this.d;
                            boolean flag7 = item.d;
                            if (flag6 == flag7) {
                                String text3 = this.e;
                                String text4 = item.e;
                                boolean flag8 = kotlin.jvm.internal.p.b((Object) text3, (Object) text4);
                                if (flag8) {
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
                return false;
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        java.util.Set set = this.a;
        int value = set.hashCode();
        int value2 = (value * 31);
        boolean flag = this.b;
        int value3 = Boolean.hashCode(flag);
        int value4 = (value2 + value3);
        int value5 = (value4 * 31);
        String text = this.c;
        int value6 = text.hashCode();
        int value7 = (value5 + value6);
        int value8 = (value7 * 31);
        boolean flag2 = this.d;
        int value9 = Boolean.hashCode(flag2);
        int value10 = (value8 + value9);
        int value11 = (value10 * 31);
        String text2 = this.e;
        int value12 = text2.hashCode();
        return (value11 + value12);
    }

    public String toString() {
        java.util.Set set = this.a;
        boolean flag = this.b;
        String text = this.c;
        boolean flag2 = this.d;
        String text2 = this.e;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("RulesSnapshot(filters=");
        stringBuilder.append((Object) set);
        stringBuilder.append(", userFiltersEnabled=");
        stringBuilder.append(flag);
        stringBuilder.append(", userRules=");
        stringBuilder.append(text);
        stringBuilder.append(", allowListEnabled=");
        stringBuilder.append(flag2);
        stringBuilder.append(", allowListRules=");
        stringBuilder.append(text2);
        stringBuilder.append(")");
        return stringBuilder.toString();
    }
}
