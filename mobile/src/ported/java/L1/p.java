package L1;

/** FilterTag_N93_3707ec4543.kt */
public final class p implements X3.b {
    public static final L1.p$a j;
    public Integer e;
    public final String i;

    static {
        L1.p$a item = new L1.p$a((kotlin.jvm.internal.h) null);
        j = item;
    }

    public p(Integer integer, String text) {
        this.e = integer;
        this.i = text;
    }

    public boolean equals(Object object) {
        if (this != object) {
            boolean flag = object instanceof L1.p;
            if (flag) {
                L1.p item = (L1.p) object;
                Integer integer = this.e;
                Integer integer2 = item.e;
                boolean flag2 = kotlin.jvm.internal.p.b((Object) integer, (Object) integer2);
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
        Integer integer = this.e;
        if (integer != null) {
            int value = integer.hashCode();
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
        Integer integer = this.e;
        view.j("id", integer);
        String text = this.i;
        view.e("keyword", text);
    }

    public String toString() {
        Integer integer = this.e;
        String text = this.i;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("FilterTag_N93_3707ec4543(id=");
        stringBuilder.append((Object) integer);
        stringBuilder.append(", keyword=");
        stringBuilder.append(text);
        stringBuilder.append(")");
        return stringBuilder.toString();
    }
}
