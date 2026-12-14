package G1;

/** DnsServer_N85_7efee084.kt */
public final class h implements X3.b {
    public static final G1.h$a n;
    public final int e;
    public final int i;
    public final String j;
    public final G1.g k;
    public final java.util.List l;
    public final boolean m;

    static {
        G1.h$a item = new G1.h$a((kotlin.jvm.internal.h) null);
        n = item;
    }

    public h(int value, int value2, String name, G1.g type, java.util.List upstreams, boolean flag) {
        kotlin.jvm.internal.p.g((Object) name, "name");
        kotlin.jvm.internal.p.g((Object) type, "type");
        kotlin.jvm.internal.p.g((Object) upstreams, "upstreams");
        this.e = value;
        this.i = value2;
        this.j = name;
        this.k = type;
        this.l = upstreams;
        this.m = flag;
    }

    public final int a() {
        return this.e;
    }

    public final int b() {
        return this.i;
    }

    public final G1.g c() {
        return this.k;
    }

    public boolean equals(Object object) {
        if (this != object) {
            boolean flag = object instanceof G1.h;
            if (flag) {
                G1.h item = (G1.h) object;
                int value = this.e;
                int value2 = item.e;
                if (value == value2) {
                    int value3 = this.i;
                    int value4 = item.i;
                    if (value3 == value4) {
                        String text = this.j;
                        String text2 = item.j;
                        boolean flag2 = kotlin.jvm.internal.p.b((Object) text, (Object) text2);
                        if (flag2) {
                            G1.g item2 = this.k;
                            G1.g item3 = item.k;
                            if (item2 == item3) {
                                java.util.List list = this.l;
                                java.util.List list2 = item.l;
                                boolean flag3 = kotlin.jvm.internal.p.b((Object) list, (Object) list2);
                                if (flag3) {
                                    boolean flag4 = this.m;
                                    boolean flag5 = item.m;
                                    if (flag4 == flag5) {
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
        return true;
    }

    public int hashCode() {
        int value = this.e;
        int value2 = Integer.hashCode(value);
        int value3 = (value2 * 31);
        int value4 = this.i;
        int value5 = Integer.hashCode(value4);
        int value6 = (value3 + value5);
        int value7 = (value6 * 31);
        String text = this.j;
        int value8 = text.hashCode();
        int value9 = (value7 + value8);
        int value10 = (value9 * 31);
        G1.g item = this.k;
        int value11 = item.hashCode();
        int value12 = (value10 + value11);
        int value13 = (value12 * 31);
        java.util.List list = this.l;
        int value14 = list.hashCode();
        int value15 = (value13 + value14);
        int value16 = (value15 * 31);
        boolean flag = this.m;
        int value17 = Boolean.hashCode(flag);
        return (value16 + value17);
    }

    public void serialize(c4.b view) {
        kotlin.jvm.internal.p.g((Object) view, "view");
        int value = this.e;
        Integer integer = Integer.valueOf(value);
        view.j("id", integer);
        int value2 = this.i;
        Integer integer2 = Integer.valueOf(value2);
        view.j("providerId", integer2);
        String text = this.j;
        view.e("name", text);
        G1.g item = this.k;
        String text2 = ((Enum) item).name();
        view.e("type", text2);
        java.util.List list = this.l;
        G1.h$b item2 = G1.h$b.e;
        view.h("upstreams", (Iterable) list, (kotlin.jvm.functions.Function2) item2);
        boolean flag = this.m;
        Boolean item3 = Boolean.valueOf(flag);
        view.o("parallelResolve", item3);
    }

    public String toString() {
        int value = this.e;
        int value2 = this.i;
        String text = this.j;
        G1.g item = this.k;
        java.util.List list = this.l;
        boolean flag = this.m;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("DnsServer_N85_7efee084(id=");
        stringBuilder.append(value);
        stringBuilder.append(", providerId=");
        stringBuilder.append(value2);
        stringBuilder.append(", name=");
        stringBuilder.append(text);
        stringBuilder.append(", type=");
        stringBuilder.append((Object) item);
        stringBuilder.append(", upstreams=");
        stringBuilder.append((Object) list);
        stringBuilder.append(", parallelResolve=");
        stringBuilder.append(flag);
        stringBuilder.append(")");
        return stringBuilder.toString();
    }
}
