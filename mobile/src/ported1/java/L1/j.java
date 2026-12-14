package L1;

/** DnsServer_N93_3707ec4543.kt */
public final class j implements X3.b {
    public static final L1.j$a l;
    public int e;
    public String i;
    public L1.i j;
    public java.util.List k;

    static {
        L1.j$a item = new L1.j$a((kotlin.jvm.internal.h) null);
        l = item;
    }

    public j(int value, String name, L1.i type, java.util.List upstreams) {
        kotlin.jvm.internal.p.g((Object) name, "name");
        kotlin.jvm.internal.p.g((Object) type, "type");
        kotlin.jvm.internal.p.g((Object) upstreams, "upstreams");
        this.e = value;
        this.i = name;
        this.j = type;
        this.k = upstreams;
    }

    public final int a() {
        return this.e;
    }

    public boolean equals(Object object) {
        if (this != object) {
            boolean flag = object instanceof L1.j;
            if (flag) {
                L1.j item = (L1.j) object;
                int value = this.e;
                int value2 = item.e;
                if (value == value2) {
                    String text = this.i;
                    String text2 = item.i;
                    boolean flag2 = kotlin.jvm.internal.p.b((Object) text, (Object) text2);
                    if (flag2) {
                        L1.i item2 = this.j;
                        L1.i item3 = item.j;
                        if (item2 == item3) {
                            java.util.List list = this.k;
                            java.util.List list2 = item.k;
                            boolean flag3 = kotlin.jvm.internal.p.b((Object) list, (Object) list2);
                            if (flag3) {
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
        int value = this.e;
        int value2 = Integer.hashCode(value);
        int value3 = (value2 * 31);
        String text = this.i;
        int value4 = text.hashCode();
        int value5 = (value3 + value4);
        int value6 = (value5 * 31);
        L1.i item = this.j;
        int value7 = item.hashCode();
        int value8 = (value6 + value7);
        int value9 = (value8 * 31);
        java.util.List list = this.k;
        int value10 = list.hashCode();
        return (value9 + value10);
    }

    public void serialize(c4.b view) {
        kotlin.jvm.internal.p.g((Object) view, "view");
        int value = this.e;
        Integer integer = Integer.valueOf(value);
        view.j("id", integer);
        String text = this.i;
        view.e("name", text);
        L1.i item = this.j;
        String text2 = item.toString();
        view.e("type", text2);
        java.util.List list = this.k;
        L1.j$b item2 = L1.j$b.e;
        view.h("upstreams", (Iterable) list, (kotlin.jvm.functions.Function2) item2);
    }

    public String toString() {
        int value = this.e;
        String text = this.i;
        L1.i item = this.j;
        java.util.List list = this.k;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("DnsServer_N93_3707ec4543(id=");
        stringBuilder.append(value);
        stringBuilder.append(", name=");
        stringBuilder.append(text);
        stringBuilder.append(", type=");
        stringBuilder.append((Object) item);
        stringBuilder.append(", upstreams=");
        stringBuilder.append((Object) list);
        stringBuilder.append(")");
        return stringBuilder.toString();
    }
}
