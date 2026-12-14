package I2;

/** FiltersGroupViewModel.kt */
public final class z$a {
    public final com.adguard.android.model.filter.FilterGroup a;
    public final java.util.List b;
    public final boolean c;
    public final boolean d;
    public final boolean e;
    public final boolean f;
    public final boolean g;
    public final X4.a h;
    public final boolean i;

    public z$a(com.adguard.android.model.filter.FilterGroup filterGroup, java.util.List filtersWithMetaList, boolean flag, boolean flag2, boolean flag3, boolean flag4, boolean flag5, X4.a colorStrategy, boolean flag6) {
        kotlin.jvm.internal.p.g((Object) filterGroup, "filterGroup");
        kotlin.jvm.internal.p.g((Object) filtersWithMetaList, "filtersWithMetaList");
        kotlin.jvm.internal.p.g((Object) colorStrategy, "colorStrategy");
        this.a = filterGroup;
        this.b = filtersWithMetaList;
        this.c = flag;
        this.d = flag2;
        this.e = flag3;
        this.f = flag4;
        this.g = flag5;
        this.h = colorStrategy;
        this.i = flag6;
    }

    public final boolean a() {
        return this.c;
    }

    public final boolean b() {
        return this.d;
    }

    public final X4.a c() {
        return this.h;
    }

    public final com.adguard.android.model.filter.FilterGroup d() {
        return this.a;
    }

    public final java.util.List e() {
        return this.b;
    }

    public boolean equals(Object object) {
        if (this != object) {
            boolean flag = object instanceof I2.z$a;
            if (flag) {
                I2.z$a item = (I2.z$a) object;
                com.adguard.android.model.filter.FilterGroup filterGroup = this.a;
                com.adguard.android.model.filter.FilterGroup filterGroup2 = item.a;
                if (filterGroup == filterGroup2) {
                    java.util.List list = this.b;
                    java.util.List list2 = item.b;
                    boolean flag2 = kotlin.jvm.internal.p.b((Object) list, (Object) list2);
                    if (flag2) {
                        boolean flag3 = this.c;
                        boolean flag4 = item.c;
                        if (flag3 == flag4) {
                            boolean flag5 = this.d;
                            boolean flag6 = item.d;
                            if (flag5 == flag6) {
                                boolean flag7 = this.e;
                                boolean flag8 = item.e;
                                if (flag7 == flag8) {
                                    boolean flag9 = this.f;
                                    boolean flag10 = item.f;
                                    if (flag9 == flag10) {
                                        boolean flag11 = this.g;
                                        boolean flag12 = item.g;
                                        if (flag11 == flag12) {
                                            X4.a item2 = this.h;
                                            X4.a item3 = item.h;
                                            if (item2 == item3) {
                                                boolean flag13 = this.i;
                                                boolean flag14 = item.i;
                                                if (flag13 == flag14) {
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

    public final boolean f() {
        return this.g;
    }

    public final boolean g() {
        return this.e;
    }

    public final boolean h() {
        return this.f;
    }

    public int hashCode() {
        com.adguard.android.model.filter.FilterGroup filterGroup = this.a;
        int value = filterGroup.hashCode();
        int value2 = (value * 31);
        java.util.List list = this.b;
        int value3 = list.hashCode();
        int value4 = (value2 + value3);
        int value5 = (value4 * 31);
        boolean flag = this.c;
        int value6 = Boolean.hashCode(flag);
        int value7 = (value5 + value6);
        int value8 = (value7 * 31);
        boolean flag2 = this.d;
        int value9 = Boolean.hashCode(flag2);
        int value10 = (value8 + value9);
        int value11 = (value10 * 31);
        boolean flag3 = this.e;
        int value12 = Boolean.hashCode(flag3);
        int value13 = (value11 + value12);
        int value14 = (value13 * 31);
        boolean flag4 = this.f;
        int value15 = Boolean.hashCode(flag4);
        int value16 = (value14 + value15);
        int value17 = (value16 * 31);
        boolean flag5 = this.g;
        int value18 = Boolean.hashCode(flag5);
        int value19 = (value17 + value18);
        int value20 = (value19 * 31);
        X4.a item = this.h;
        int value21 = item.hashCode();
        int value22 = (value20 + value21);
        int value23 = (value22 * 31);
        boolean flag6 = this.i;
        int value24 = Boolean.hashCode(flag6);
        return (value23 + value24);
    }

    public String toString() {
        com.adguard.android.model.filter.FilterGroup filterGroup = this.a;
        java.util.List list = this.b;
        boolean flag = this.c;
        boolean flag2 = this.d;
        boolean flag3 = this.e;
        boolean flag4 = this.f;
        boolean flag5 = this.g;
        X4.a item = this.h;
        boolean flag6 = this.i;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("Configuration(filterGroup=");
        stringBuilder.append((Object) filterGroup);
        stringBuilder.append(", filtersWithMetaList=");
        stringBuilder.append((Object) list);
        stringBuilder.append(", adBlockingEnabled=");
        stringBuilder.append(flag);
        stringBuilder.append(", annoyancesBlockingEnabled=");
        stringBuilder.append(flag2);
        stringBuilder.append(", languageSpecificAdBlockingEnabled=");
        stringBuilder.append(flag3);
        stringBuilder.append(", trackingProtectionEnabled=");
        stringBuilder.append(flag4);
        stringBuilder.append(", fullFunctionalityAvailable=");
        stringBuilder.append(flag5);
        stringBuilder.append(", colorStrategy=");
        stringBuilder.append((Object) item);
        stringBuilder.append(", showErrorSnack=");
        stringBuilder.append(flag6);
        stringBuilder.append(")");
        return stringBuilder.toString();
    }
}
