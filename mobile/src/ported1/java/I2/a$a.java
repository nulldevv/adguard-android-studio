package I2;

/** AboutAppViewModel.kt */
public final class a$a {
    public final java.util.List a;
    public final String b;
    public final String c;

    public a$a(java.util.List rows, String versionTitle, String appVersionToUpdate) {
        kotlin.jvm.internal.p.g((Object) rows, "rows");
        kotlin.jvm.internal.p.g((Object) versionTitle, "versionTitle");
        kotlin.jvm.internal.p.g((Object) appVersionToUpdate, "appVersionToUpdate");
        this.a = rows;
        this.b = versionTitle;
        this.c = appVersionToUpdate;
    }

    public final String a() {
        return this.c;
    }

    public final java.util.List b() {
        return this.a;
    }

    public final String c() {
        return this.b;
    }

    public boolean equals(Object object) {
        if (this != object) {
            boolean flag = object instanceof I2.a$a;
            if (flag) {
                I2.a$a item = (I2.a$a) object;
                java.util.List list = this.a;
                java.util.List list2 = item.a;
                boolean flag2 = kotlin.jvm.internal.p.b((Object) list, (Object) list2);
                if (flag2) {
                    String text = this.b;
                    String text2 = item.b;
                    boolean flag3 = kotlin.jvm.internal.p.b((Object) text, (Object) text2);
                    if (flag3) {
                        String text3 = this.c;
                        String text4 = item.c;
                        boolean flag4 = kotlin.jvm.internal.p.b((Object) text3, (Object) text4);
                        if (flag4) {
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
        return true;
    }

    public int hashCode() {
        java.util.List list = this.a;
        int value = list.hashCode();
        int value2 = (value * 31);
        String text = this.b;
        int value3 = text.hashCode();
        int value4 = (value2 + value3);
        int value5 = (value4 * 31);
        String text2 = this.c;
        int value6 = text2.hashCode();
        return (value5 + value6);
    }

    public String toString() {
        java.util.List list = this.a;
        String text = this.b;
        String text2 = this.c;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("Configuration(rows=");
        stringBuilder.append((Object) list);
        stringBuilder.append(", versionTitle=");
        stringBuilder.append(text);
        stringBuilder.append(", appVersionToUpdate=");
        stringBuilder.append(text2);
        stringBuilder.append(")");
        return stringBuilder.toString();
    }
}
