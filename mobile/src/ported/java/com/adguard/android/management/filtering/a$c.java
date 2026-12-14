package com.adguard.android.management.filtering;

/** FilteringManager.kt */
public final class a$c {
    public final com.adguard.android.storage.FilteringQuality a;
    public final boolean b;
    public final boolean c;
    public final com.adguard.android.management.filtering.a$c$f d;
    public final com.adguard.android.management.filtering.a$d e;
    public java.util.Map f;

    public a$c(com.adguard.android.storage.FilteringQuality filteringQuality, boolean flag, boolean flag2, com.adguard.android.management.filtering.a$c$f item, com.adguard.android.management.filtering.a$d rulesSnapshot) {
        kotlin.jvm.internal.p.g((Object) filteringQuality, "filteringQuality");
        kotlin.jvm.internal.p.g((Object) rulesSnapshot, "rulesSnapshot");
        this.a = filteringQuality;
        this.b = flag;
        this.c = flag2;
        this.d = item;
        this.e = rulesSnapshot;
        java.util.Map map = f7.L.h();
        this.f = map;
    }

    public final java.util.Map a() {
        return this.f;
    }

    public final boolean b() {
        return this.b;
    }

    public final com.adguard.android.storage.FilteringQuality c() {
        return this.a;
    }

    public final com.adguard.android.management.filtering.a$d d() {
        return this.e;
    }

    public final com.adguard.android.management.filtering.a$c$f e() {
        return this.d;
    }

    public boolean equals(Object object) {
        if (this != object) {
            boolean flag = object instanceof com.adguard.android.management.filtering.a$c;
            if (flag) {
                com.adguard.android.management.filtering.a$c item = (com.adguard.android.management.filtering.a$c) object;
                com.adguard.android.storage.FilteringQuality filteringQuality = this.a;
                com.adguard.android.storage.FilteringQuality filteringQuality2 = item.a;
                if (filteringQuality == filteringQuality2) {
                    boolean flag2 = this.b;
                    boolean flag3 = item.b;
                    if (flag2 == flag3) {
                        boolean flag4 = this.c;
                        boolean flag5 = item.c;
                        if (flag4 == flag5) {
                            com.adguard.android.management.filtering.a$c$f item2 = this.d;
                            com.adguard.android.management.filtering.a$c$f item3 = item.d;
                            boolean flag6 = kotlin.jvm.internal.p.b((Object) item2, (Object) item3);
                            if (flag6) {
                                com.adguard.android.management.filtering.a$d item4 = this.e;
                                com.adguard.android.management.filtering.a$d item5 = item.e;
                                boolean flag7 = kotlin.jvm.internal.p.b((Object) item4, (Object) item5);
                                if (flag7) {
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

    public final boolean f() {
        return this.c;
    }

    public final void g(java.util.Map map) {
        kotlin.jvm.internal.p.g((Object) map, "<set-?>");
        this.f = map;
    }

    public int hashCode() {
        com.adguard.android.storage.FilteringQuality filteringQuality = this.a;
        int value = filteringQuality.hashCode();
        int value2 = (value * 31);
        boolean flag = this.b;
        int value3 = Boolean.hashCode(flag);
        int value4 = (value2 + value3);
        int value5 = (value4 * 31);
        boolean flag2 = this.c;
        int value6 = Boolean.hashCode(flag2);
        int value7 = (value5 + value6);
        int value8 = (value7 * 31);
        com.adguard.android.management.filtering.a$c$f item = this.d;
        if (item != null) {
            int value9 = item.hashCode();
            int value10 = (value8 + value9);
            int value11 = (value10 * 31);
            com.adguard.android.management.filtering.a$d item2 = this.e;
            int value12 = item2.hashCode();
            return (value11 + value12);
        }
        int value13 = (value8 + 0);
        int value14 = (value13 * 31);
        com.adguard.android.management.filtering.a$d item3 = this.e;
        int value15 = item3.hashCode();
        return (value14 + value15);
    }

    public String toString() {
        com.adguard.android.storage.FilteringQuality filteringQuality = this.a;
        boolean flag = this.b;
        boolean flag2 = this.c;
        com.adguard.android.management.filtering.a$c$f item = this.d;
        com.adguard.android.management.filtering.a$d item2 = this.e;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("ParamsForProtection(filteringQuality=");
        stringBuilder.append((Object) filteringQuality);
        stringBuilder.append(", browsingSecurityEnabled=");
        stringBuilder.append(flag);
        stringBuilder.append(", writeHar=");
        stringBuilder.append(flag2);
        stringBuilder.append(", stealthModeParams=");
        stringBuilder.append((Object) item);
        stringBuilder.append(", rulesSnapshot=");
        stringBuilder.append((Object) item2);
        stringBuilder.append(")");
        return stringBuilder.toString();
    }
}
