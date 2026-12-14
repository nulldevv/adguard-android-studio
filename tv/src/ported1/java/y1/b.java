package y1;

/** DnsServer_N91_98309020.kt */
public final class b implements a3.b {
    public static final y1.b$a l;
    public int e;
    public String i;
    public y1.a j;
    public java.util.List k;

    static {
        y1.b$a item = new y1.b$a((kotlin.jvm.internal.h) null);
        l = item;
    }

    public b(int value, String name, y1.a type, java.util.List upstreams) {
        kotlin.jvm.internal.p.f((Object) name, "name");
        kotlin.jvm.internal.p.f((Object) type, "type");
        kotlin.jvm.internal.p.f((Object) upstreams, "upstreams");
        this.e = value;
        this.i = name;
        this.j = type;
        this.k = upstreams;
    }

    public boolean equals(Object object) {
        if (this != object) {
            boolean flag = object instanceof y1.b;
            if (flag) {
                y1.b item = (y1.b) object;
                int value = this.e;
                int value2 = item.e;
                if (value == value2) {
                    String text = this.i;
                    String text2 = item.i;
                    boolean flag2 = kotlin.jvm.internal.p.a((Object) text, (Object) text2);
                    if (flag2) {
                        y1.a item2 = this.j;
                        y1.a item3 = item.j;
                        if (item2 == item3) {
                            java.util.List list = this.k;
                            java.util.List list2 = item.k;
                            boolean flag3 = kotlin.jvm.internal.p.a((Object) list, (Object) list2);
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
        y1.a item = this.j;
        int value7 = item.hashCode();
        int value8 = (value6 + value7);
        int value9 = (value8 * 31);
        java.util.List list = this.k;
        int value10 = list.hashCode();
        return (value9 + value10);
    }

    public void serialize(f3.b view) {
        kotlin.jvm.internal.p.f((Object) view, "view");
        int value = this.e;
        Integer integer = Integer.valueOf(value);
        view.g("id", integer);
        String text = this.i;
        view.b("name", text);
        y1.a item = this.j;
        String text2 = item.toString();
        view.b("type", text2);
        java.util.List list = this.k;
        y1.b$b item2 = y1.b$b.e;
        view.e("upstreams", (Iterable) list, (kotlin.jvm.functions.Function2) item2);
    }

    public String toString() {
        int value = this.e;
        String text = this.i;
        y1.a item = this.j;
        java.util.List list = this.k;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("DnsServer_N91_98309020(id=");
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
