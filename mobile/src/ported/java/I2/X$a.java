package I2;

/** RegionalListsViewModel.kt */
public final class X$a {
    public final boolean a;
    public final X4.a b;
    public boolean c;
    public java.util.List d;

    public X$a(boolean flag, X4.a colorStrategy, boolean flag2, java.util.List languageSpecificRecommendedFilters) {
        kotlin.jvm.internal.p.g((Object) colorStrategy, "colorStrategy");
        kotlin.jvm.internal.p.g((Object) languageSpecificRecommendedFilters, "languageSpecificRecommendedFilters");
        this.a = flag;
        this.b = colorStrategy;
        this.c = flag2;
        this.d = languageSpecificRecommendedFilters;
    }

    public final boolean a() {
        return this.a;
    }

    public final X4.a b() {
        return this.b;
    }

    public final boolean c() {
        return this.c;
    }

    public final java.util.List d() {
        return this.d;
    }

    public boolean equals(Object object) {
        if (this != object) {
            boolean flag = object instanceof I2.X$a;
            if (flag) {
                I2.X$a item = (I2.X$a) object;
                boolean flag2 = this.a;
                boolean flag3 = item.a;
                if (flag2 == flag3) {
                    X4.a item2 = this.b;
                    X4.a item3 = item.b;
                    if (item2 == item3) {
                        boolean flag4 = this.c;
                        boolean flag5 = item.c;
                        if (flag4 == flag5) {
                            java.util.List list = this.d;
                            java.util.List list2 = item.d;
                            boolean flag6 = kotlin.jvm.internal.p.b((Object) list, (Object) list2);
                            if (flag6) {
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
        return true;
    }

    public int hashCode() {
        boolean flag = this.a;
        int value = Boolean.hashCode(flag);
        int value2 = (value * 31);
        X4.a item = this.b;
        int value3 = item.hashCode();
        int value4 = (value2 + value3);
        int value5 = (value4 * 31);
        boolean flag2 = this.c;
        int value6 = Boolean.hashCode(flag2);
        int value7 = (value5 + value6);
        int value8 = (value7 * 31);
        java.util.List list = this.d;
        int value9 = list.hashCode();
        return (value8 + value9);
    }

    public String toString() {
        boolean flag = this.a;
        X4.a item = this.b;
        boolean flag2 = this.c;
        java.util.List list = this.d;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("Configuration(adBlockingEnabled=");
        stringBuilder.append(flag);
        stringBuilder.append(", colorStrategy=");
        stringBuilder.append((Object) item);
        stringBuilder.append(", languageSpecificAdBlockingEnabled=");
        stringBuilder.append(flag2);
        stringBuilder.append(", languageSpecificRecommendedFilters=");
        stringBuilder.append((Object) list);
        stringBuilder.append(")");
        return stringBuilder.toString();
    }
}
