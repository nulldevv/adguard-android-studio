package I2;

/** FiltersViewModel.kt */
public final class A$a {
    public final java.util.List a;
    public final String b;

    public A$a(java.util.List rows, String filtersFaqLink) {
        kotlin.jvm.internal.p.g((Object) rows, "rows");
        kotlin.jvm.internal.p.g((Object) filtersFaqLink, "filtersFaqLink");
        this.a = rows;
        this.b = filtersFaqLink;
    }

    public final String a() {
        return this.b;
    }

    public final java.util.List b() {
        return this.a;
    }

    public boolean equals(Object object) {
        if (this != object) {
            boolean flag = object instanceof I2.A$a;
            if (flag) {
                I2.A$a item = (I2.A$a) object;
                java.util.List list = this.a;
                java.util.List list2 = item.a;
                boolean flag2 = kotlin.jvm.internal.p.b((Object) list, (Object) list2);
                if (flag2) {
                    String text = this.b;
                    String text2 = item.b;
                    boolean flag3 = kotlin.jvm.internal.p.b((Object) text, (Object) text2);
                    if (flag3) {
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
        java.util.List list = this.a;
        int value = list.hashCode();
        int value2 = (value * 31);
        String text = this.b;
        int value3 = text.hashCode();
        return (value2 + value3);
    }

    public String toString() {
        java.util.List list = this.a;
        String text = this.b;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("Configuration(rows=");
        stringBuilder.append((Object) list);
        stringBuilder.append(", filtersFaqLink=");
        stringBuilder.append(text);
        stringBuilder.append(")");
        return stringBuilder.toString();
    }
}
