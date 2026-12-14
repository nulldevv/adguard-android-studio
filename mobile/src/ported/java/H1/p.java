package H1;

/** OutboundProxy_N86_4509e61d.kt */
public final class p implements X3.b {
    public static final H1.p$a l;
    public Integer e;
    public String i;
    public H1.p$b j;
    public boolean k;

    static {
        H1.p$a item = new H1.p$a((kotlin.jvm.internal.h) null);
        l = item;
    }

    public p(Integer integer, String name, H1.p$b settings, boolean flag) {
        kotlin.jvm.internal.p.g((Object) name, "name");
        kotlin.jvm.internal.p.g((Object) settings, "settings");
        this.e = integer;
        this.i = name;
        this.j = settings;
        this.k = flag;
    }

    public boolean equals(Object object) {
        if (this != object) {
            boolean flag = object instanceof H1.p;
            if (flag) {
                H1.p item = (H1.p) object;
                Integer integer = this.e;
                Integer integer2 = item.e;
                boolean flag2 = kotlin.jvm.internal.p.b((Object) integer, (Object) integer2);
                if (flag2) {
                    String text = this.i;
                    String text2 = item.i;
                    boolean flag3 = kotlin.jvm.internal.p.b((Object) text, (Object) text2);
                    if (flag3) {
                        H1.p$b item2 = this.j;
                        H1.p$b item3 = item.j;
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
            H1.p$b item = this.j;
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
        H1.p$b item2 = this.j;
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
        H1.p$b item = this.j;
        view.c("settings", (X3.b) item);
        boolean flag = this.k;
        Boolean item2 = Boolean.valueOf(flag);
        view.o("orbotIntegration", item2);
    }

    public String toString() {
        Integer integer = this.e;
        String text = this.i;
        H1.p$b item = this.j;
        boolean flag = this.k;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("OutboundProxy_N86_4509e61d(id=");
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
