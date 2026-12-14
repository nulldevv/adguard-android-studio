package K2;

/** BrowserProtectionConfiguration.kt */
public final class b {
    public final boolean a;
    public final com.adguard.android.management.filtering.a$c b;
    public final C.d$d c;
    public final I0.d$b$a d;
    public final n0.d e;

    public b(boolean flag, com.adguard.android.management.filtering.a$c paramsFromFiltering, C.d$d item, I0.d$b$a item2, n0.d item3) {
        kotlin.jvm.internal.p.g((Object) paramsFromFiltering, "paramsFromFiltering");
        this.a = flag;
        this.b = paramsFromFiltering;
        this.c = item;
        this.d = item2;
        this.e = item3;
    }

    public final boolean a() {
        return this.a;
    }

    public final C.d$d b() {
        return this.c;
    }

    public final com.adguard.android.management.filtering.a$c c() {
        return this.b;
    }

    public final I0.d$b$a d() {
        return this.d;
    }

    public final n0.d e() {
        return this.e;
    }

    public boolean equals(Object object) {
        if (this != object) {
            boolean flag = object instanceof K2.b;
            if (flag) {
                K2.b item = (K2.b) object;
                boolean flag2 = this.a;
                boolean flag3 = item.a;
                if (flag2 == flag3) {
                    com.adguard.android.management.filtering.a$c item2 = this.b;
                    com.adguard.android.management.filtering.a$c item3 = item.b;
                    boolean flag4 = kotlin.jvm.internal.p.b((Object) item2, (Object) item3);
                    if (flag4) {
                        C.d$d item4 = this.c;
                        C.d$d item5 = item.c;
                        boolean flag5 = kotlin.jvm.internal.p.b((Object) item4, (Object) item5);
                        if (flag5) {
                            I0.d$b$a item6 = this.d;
                            I0.d$b$a item7 = item.d;
                            boolean flag6 = kotlin.jvm.internal.p.b((Object) item6, (Object) item7);
                            if (flag6) {
                                n0.d item8 = this.e;
                                n0.d item9 = item.e;
                                boolean flag7 = kotlin.jvm.internal.p.b((Object) item8, (Object) item9);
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

    public int hashCode() {
        boolean flag = this.a;
        int value = Boolean.hashCode(flag);
        int value2 = (value * 31);
        com.adguard.android.management.filtering.a$c item = this.b;
        int value3 = item.hashCode();
        int value4 = (value2 + value3);
        int value5 = (value4 * 31);
        C.d$d item2 = this.c;
        if (item2 != null) {
            int value6 = item2.hashCode();
            int value7 = (value5 + value6);
            int value8 = (value7 * 31);
            I0.d$b$a item3 = this.d;
            if (item3 != null) {
                int value9 = item3.hashCode();
                int value10 = (value8 + value9);
                int value11 = (value10 * 31);
                n0.d item4 = this.e;
                if (item4 != null) {
                    int value12 = item4.hashCode();
                    return (value11 + value12);
                }
                return (value11 + 0);
            }
            int value13 = (value8 + 0);
            int value14 = (value13 * 31);
            n0.d item5 = this.e;
            if (item5 != null) {
                int value15 = item5.hashCode();
                return (value14 + value15);
            }
            return (value14 + 0);
        }
        int value16 = (value5 + 0);
        int value17 = (value16 * 31);
        I0.d$b$a item6 = this.d;
        if (item6 != null) {
            int value18 = item6.hashCode();
            int value19 = (value17 + value18);
            int value20 = (value19 * 31);
            n0.d item7 = this.e;
            if (item7 != null) {
                int value21 = item7.hashCode();
                return (value20 + value21);
            }
            return (value20 + 0);
        }
        int value22 = (value17 + 0);
        int value23 = (value22 * 31);
        n0.d item8 = this.e;
        if (item8 != null) {
            int value24 = item8.hashCode();
            return (value23 + value24);
        }
        return (value23 + 0);
    }

    public String toString() {
        boolean flag = this.a;
        com.adguard.android.management.filtering.a$c item = this.b;
        C.d$d item2 = this.c;
        I0.d$b$a item3 = this.d;
        n0.d item4 = this.e;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("BrowserProtectionConfiguration(fullFunctionalityAvailable=");
        stringBuilder.append(flag);
        stringBuilder.append(", paramsFromFiltering=");
        stringBuilder.append((Object) item);
        stringBuilder.append(", paramsFromExtensions=");
        stringBuilder.append((Object) item2);
        stringBuilder.append(", paramsFromOutboundProxy=");
        stringBuilder.append((Object) item3);
        stringBuilder.append(", protectionFunctionalityState=");
        stringBuilder.append((Object) item4);
        stringBuilder.append(")");
        return stringBuilder.toString();
    }
}
