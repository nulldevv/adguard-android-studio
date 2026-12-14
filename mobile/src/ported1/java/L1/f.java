package L1;

/** DnsFilterJsonDto_N93_3707ec4543.kt */
public final class f implements X3.b {
    public static final L1.f$a j;
    public final L1.g e;
    public final String i;

    static {
        L1.f$a item = new L1.f$a((kotlin.jvm.internal.h) null);
        j = item;
    }

    public f(L1.g item, String text) {
        this.e = item;
        this.i = text;
    }

    public final L1.g a() {
        return this.e;
    }

    public final String b() {
        return this.i;
    }

    public boolean equals(Object object) {
        if (this != object) {
            boolean flag = object instanceof L1.f;
            if (flag) {
                L1.f item = (L1.f) object;
                L1.g item2 = this.e;
                L1.g item3 = item.e;
                boolean flag2 = kotlin.jvm.internal.p.b((Object) item2, (Object) item3);
                if (flag2) {
                    String text = this.i;
                    String text2 = item.i;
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
        L1.g item = this.e;
        if (item != null) {
            int value = item.hashCode();
            int value2 = (value * 31);
            String text = this.i;
            if (text != null) {
                int value3 = text.hashCode();
                return (value2 + value3);
            }
            return (value2 + 0);
        }
        int value4 = (0 * 31);
        String text2 = this.i;
        if (text2 != null) {
            int value5 = text2.hashCode();
            return (value4 + value5);
        }
        return (value4 + 0);
    }

    public void serialize(c4.b view) {
        kotlin.jvm.internal.p.g((Object) view, "view");
        L1.g item = this.e;
        if (item == null) {
            String text = this.i;
            view.e("relativePathToFilteringRules", text);
            return;
        }
        view.c("meta", (X3.b) item);
        String text2 = this.i;
        view.e("relativePathToFilteringRules", text2);
    }

    public String toString() {
        L1.g item = this.e;
        String text = this.i;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("DnsFilterJsonDto_N93_3707ec4543(meta=");
        stringBuilder.append((Object) item);
        stringBuilder.append(", relativePathToFilteringRules=");
        stringBuilder.append(text);
        stringBuilder.append(")");
        return stringBuilder.toString();
    }
}
