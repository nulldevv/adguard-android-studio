package J;

/** HttpsFilteringManager.kt */
public final class i$e {
    public final com.adguard.android.management.https.HttpsFilteringMode a;
    public final J.l b;
    public final java.util.List c;
    public final boolean d;
    public final boolean e;
    public final boolean f;
    public final boolean g;
    public final boolean h;
    public final boolean i;

    public i$e(com.adguard.android.management.https.HttpsFilteringMode httpsFilteringMode, J.l httpsFilteringState, java.util.List httpsFilteringExceptionsList, boolean flag, boolean flag2, boolean flag3, boolean flag4, boolean flag5, boolean flag6) {
        kotlin.jvm.internal.p.g((Object) httpsFilteringMode, "httpsFilteringMode");
        kotlin.jvm.internal.p.g((Object) httpsFilteringState, "httpsFilteringState");
        kotlin.jvm.internal.p.g((Object) httpsFilteringExceptionsList, "httpsFilteringExceptionsList");
        this.a = httpsFilteringMode;
        this.b = httpsFilteringState;
        this.c = httpsFilteringExceptionsList;
        this.d = flag;
        this.e = flag2;
        this.f = flag3;
        this.g = flag4;
        this.h = flag5;
        this.i = flag6;
    }

    public final boolean a() {
        return this.e;
    }

    public final boolean b() {
        return this.g;
    }

    public final boolean c() {
        return this.h;
    }

    public final boolean d() {
        return this.d;
    }

    public final boolean e() {
        return this.i;
    }

    public boolean equals(Object object) {
        if (this != object) {
            boolean flag = object instanceof J.i$e;
            if (flag) {
                J.i$e item = (J.i$e) object;
                com.adguard.android.management.https.HttpsFilteringMode httpsFilteringMode = this.a;
                com.adguard.android.management.https.HttpsFilteringMode httpsFilteringMode2 = item.a;
                if (httpsFilteringMode == httpsFilteringMode2) {
                    J.l item2 = this.b;
                    J.l item3 = item.b;
                    boolean flag2 = kotlin.jvm.internal.p.b((Object) item2, (Object) item3);
                    if (flag2) {
                        java.util.List list = this.c;
                        java.util.List list2 = item.c;
                        boolean flag3 = kotlin.jvm.internal.p.b((Object) list, (Object) list2);
                        if (flag3) {
                            boolean flag4 = this.d;
                            boolean flag5 = item.d;
                            if (flag4 == flag5) {
                                boolean flag6 = this.e;
                                boolean flag7 = item.e;
                                if (flag6 == flag7) {
                                    boolean flag8 = this.f;
                                    boolean flag9 = item.f;
                                    if (flag8 == flag9) {
                                        boolean flag10 = this.g;
                                        boolean flag11 = item.g;
                                        if (flag10 == flag11) {
                                            boolean flag12 = this.h;
                                            boolean flag13 = item.h;
                                            if (flag12 == flag13) {
                                                boolean flag14 = this.i;
                                                boolean flag15 = item.i;
                                                if (flag14 == flag15) {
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

    public final java.util.List f() {
        return this.c;
    }

    public final com.adguard.android.management.https.HttpsFilteringMode g() {
        return this.a;
    }

    public final J.l h() {
        return this.b;
    }

    public int hashCode() {
        com.adguard.android.management.https.HttpsFilteringMode httpsFilteringMode = this.a;
        int value = httpsFilteringMode.hashCode();
        int value2 = (value * 31);
        J.l item = this.b;
        int value3 = item.hashCode();
        int value4 = (value2 + value3);
        int value5 = (value4 * 31);
        java.util.List list = this.c;
        int value6 = list.hashCode();
        int value7 = (value5 + value6);
        int value8 = (value7 * 31);
        boolean flag = this.d;
        int value9 = Boolean.hashCode(flag);
        int value10 = (value8 + value9);
        int value11 = (value10 * 31);
        boolean flag2 = this.e;
        int value12 = Boolean.hashCode(flag2);
        int value13 = (value11 + value12);
        int value14 = (value13 * 31);
        boolean flag3 = this.f;
        int value15 = Boolean.hashCode(flag3);
        int value16 = (value14 + value15);
        int value17 = (value16 * 31);
        boolean flag4 = this.g;
        int value18 = Boolean.hashCode(flag4);
        int value19 = (value17 + value18);
        int value20 = (value19 * 31);
        boolean flag5 = this.h;
        int value21 = Boolean.hashCode(flag5);
        int value22 = (value20 + value21);
        int value23 = (value22 * 31);
        boolean flag6 = this.i;
        int value24 = Boolean.hashCode(flag6);
        return (value23 + value24);
    }

    public final boolean i() {
        return this.f;
    }

    public String toString() {
        com.adguard.android.management.https.HttpsFilteringMode httpsFilteringMode = this.a;
        J.l item = this.b;
        java.util.List list = this.c;
        boolean flag = this.d;
        boolean flag2 = this.e;
        boolean flag3 = this.f;
        boolean flag4 = this.g;
        boolean flag5 = this.h;
        boolean flag6 = this.i;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("ParamsForProtection(httpsFilteringMode=");
        stringBuilder.append((Object) httpsFilteringMode);
        stringBuilder.append(", httpsFilteringState=");
        stringBuilder.append((Object) item);
        stringBuilder.append(", httpsFilteringExceptionsList=");
        stringBuilder.append((Object) list);
        stringBuilder.append(", filterWithEvCertificate=");
        stringBuilder.append(flag);
        stringBuilder.append(", echEnabled=");
        stringBuilder.append(flag2);
        stringBuilder.append(", ocspCheckEnabled=");
        stringBuilder.append(flag3);
        stringBuilder.append(", enableTls13=");
        stringBuilder.append(flag4);
        stringBuilder.append(", enforceCertificateTransparency=");
        stringBuilder.append(flag5);
        stringBuilder.append(", http3FilteringEnabled=");
        stringBuilder.append(flag6);
        stringBuilder.append(")");
        return stringBuilder.toString();
    }
}
