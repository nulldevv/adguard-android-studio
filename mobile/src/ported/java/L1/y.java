package L1;

/** OutboundProxy_N93_3707ec4543.kt */
public final class y implements X3.b {
    public static final L1.y$a l;
    public Integer e;
    public String i;
    public L1.y$b j;
    public boolean k;

    static {
        L1.y$a item = new L1.y$a((kotlin.jvm.internal.h) null);
        l = item;
    }

    public y(Integer integer, String name, L1.y$b settings, boolean flag) {
        kotlin.jvm.internal.p.g((Object) name, "name");
        kotlin.jvm.internal.p.g((Object) settings, "settings");
        this.e = integer;
        this.i = name;
        this.j = settings;
        this.k = flag;
    }

    public boolean equals(Object object) {
        if (this != object) {
            boolean flag = object instanceof L1.y;
            if (flag) {
                L1.y item = (L1.y) object;
                Integer integer = this.e;
                Integer integer2 = item.e;
                boolean flag2 = kotlin.jvm.internal.p.b((Object) integer, (Object) integer2);
                if (flag2) {
                    String text = this.i;
                    String text2 = item.i;
                    boolean flag3 = kotlin.jvm.internal.p.b((Object) text, (Object) text2);
                    if (flag3) {
                        L1.y$b item2 = this.j;
                        L1.y$b item3 = item.j;
                        boolean flag4 = kotlin.jvm.internal.p.b((Object) item2, (Object) item3);
                        if (flag4) {
                            boolean flag5 = this.k;
                            boolean flag6 = item.k;
                            if (flag5 == flag6) {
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
        Integer integer = this.e;
        if (integer != null) {
            int value = integer.hashCode();
            int value2 = (value * 31);
            String text = this.i;
            int value3 = text.hashCode();
            int value4 = (value2 + value3);
            int value5 = (value4 * 31);
            L1.y$b item = this.j;
            int value6 = item.hashCode();
            int value7 = (value5 + value6);
            int value8 = (value7 * 31);
            boolean flag = this.k;
            int value9 = Boolean.hashCode(flag);
            return (value8 + value9);
        }
        int value10 = (0 * 31);
        String text2 = this.i;
        int value11 = text2.hashCode();
        int value12 = (value10 + value11);
        int value13 = (value12 * 31);
        L1.y$b item2 = this.j;
        int value14 = item2.hashCode();
        int value15 = (value13 + value14);
        int value16 = (value15 * 31);
        boolean flag2 = this.k;
        int value17 = Boolean.hashCode(flag2);
        return (value16 + value17);
    }

    public void serialize(c4.b view) {
        kotlin.jvm.internal.p.g((Object) view, "view");
        Integer integer = this.e;
        view.j("id", integer);
        String text = this.i;
        view.e("name", text);
        L1.y$b item = this.j;
        view.c("settings", (X3.b) item);
        boolean flag = this.k;
        Boolean item2 = Boolean.valueOf(flag);
        view.o("orbotIntegration", item2);
    }

    public String toString() {
        Integer integer = this.e;
        String text = this.i;
        L1.y$b item = this.j;
        boolean flag = this.k;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("OutboundProxy_N93_3707ec4543(id=");
        stringBuilder.append((Object) integer);
        stringBuilder.append(", name=");
        stringBuilder.append(text);
        stringBuilder.append(", settings=");
        stringBuilder.append((Object) item);
        stringBuilder.append(", orbotIntegration=");
        stringBuilder.append(flag);
        stringBuilder.append(")");
        return stringBuilder.toString();
    }
}
