package L1;

/** DnsFilterMeta_N93_3707ec4543.kt */
public final class h implements X3.b {
    public static final L1.h$a k;
    public Integer e;
    public Boolean i;
    public Integer j;

    static {
        L1.h$a item = new L1.h$a((kotlin.jvm.internal.h) null);
        k = item;
    }

    public h(Integer integer, Boolean item, Integer integer2) {
        this.e = integer;
        this.i = item;
        this.j = integer2;
    }

    public boolean equals(Object object) {
        if (this != object) {
            boolean flag = object instanceof L1.h;
            if (flag) {
                L1.h item = (L1.h) object;
                Integer integer = this.e;
                Integer integer2 = item.e;
                boolean flag2 = kotlin.jvm.internal.p.b((Object) integer, (Object) integer2);
                if (flag2) {
                    Boolean item2 = this.i;
                    Boolean item3 = item.i;
                    boolean flag3 = kotlin.jvm.internal.p.b((Object) item2, (Object) item3);
                    if (flag3) {
                        Integer integer3 = this.j;
                        Integer integer4 = item.j;
                        boolean flag4 = kotlin.jvm.internal.p.b((Object) integer3, (Object) integer4);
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
        Integer integer = this.e;
        if (integer != null) {
            int value = integer.hashCode();
            int value2 = (value * 31);
            Boolean item = this.i;
            if (item != null) {
                int value3 = item.hashCode();
                int value4 = (value2 + value3);
                int value5 = (value4 * 31);
                Integer integer2 = this.j;
                if (integer2 != null) {
                    int value6 = integer2.hashCode();
                    return (value5 + value6);
                }
                return (value5 + 0);
            }
            int value7 = (value2 + 0);
            int value8 = (value7 * 31);
            Integer integer3 = this.j;
            if (integer3 != null) {
                int value9 = integer3.hashCode();
                return (value8 + value9);
            }
            return (value8 + 0);
        }
        int value10 = (0 * 31);
        Boolean item2 = this.i;
        if (item2 != null) {
            int value11 = item2.hashCode();
            int value12 = (value10 + value11);
            int value13 = (value12 * 31);
            Integer integer4 = this.j;
            if (integer4 != null) {
                int value14 = integer4.hashCode();
                return (value13 + value14);
            }
            return (value13 + 0);
        }
        int value15 = (value10 + 0);
        int value16 = (value15 * 31);
        Integer integer5 = this.j;
        if (integer5 != null) {
            int value17 = integer5.hashCode();
            return (value16 + value17);
        }
        return (value16 + 0);
    }

    public void serialize(c4.b view) {
        kotlin.jvm.internal.p.g((Object) view, "view");
        Integer integer = this.e;
        view.j("id", integer);
        Boolean item = this.i;
        view.o("enabled", item);
        Integer integer2 = this.j;
        view.j("rulesCount", integer2);
    }

    public String toString() {
        Integer integer = this.e;
        Boolean item = this.i;
        Integer integer2 = this.j;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("DnsFilterMeta_N93_3707ec4543(id=");
        stringBuilder.append((Object) integer);
        stringBuilder.append(", enabled=");
        stringBuilder.append((Object) item);
        stringBuilder.append(", rulesCount=");
        stringBuilder.append((Object) integer2);
        stringBuilder.append(")");
        return stringBuilder.toString();
    }
}
