package L1;

/** LocalizationInfo_N93_3707ec4543.kt */
public final class u implements X3.b {
    public static final L1.u$a j;
    public String e;
    public String i;

    static {
        L1.u$a item = new L1.u$a((kotlin.jvm.internal.h) null);
        j = item;
    }

    public u(String name, String description) {
        kotlin.jvm.internal.p.g((Object) name, "name");
        kotlin.jvm.internal.p.g((Object) description, "description");
        this.e = name;
        this.i = description;
    }

    public final String a() {
        return this.i;
    }

    public final String b() {
        return this.e;
    }

    public boolean equals(Object object) {
        if (this != object) {
            boolean flag = object instanceof L1.u;
            if (flag) {
                L1.u item = (L1.u) object;
                String text = this.e;
                String text2 = item.e;
                boolean flag2 = kotlin.jvm.internal.p.b((Object) text, (Object) text2);
                if (flag2) {
                    String text3 = this.i;
                    String text4 = item.i;
                    boolean flag3 = kotlin.jvm.internal.p.b((Object) text3, (Object) text4);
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
        String text = this.e;
        int value = text.hashCode();
        int value2 = (value * 31);
        String text2 = this.i;
        int value3 = text2.hashCode();
        return (value2 + value3);
    }

    public void serialize(c4.b view) {
        kotlin.jvm.internal.p.g((Object) view, "view");
        String text = this.e;
        view.e("name", text);
        String text2 = this.i;
        view.e("description", text2);
    }

    public String toString() {
        String text = this.e;
        String text2 = this.i;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("LocalizationInfo_N93_3707ec4543(name=");
        stringBuilder.append(text);
        stringBuilder.append(", description=");
        stringBuilder.append(text2);
        stringBuilder.append(")");
        return stringBuilder.toString();
    }
}
