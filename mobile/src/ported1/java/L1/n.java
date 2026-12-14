package L1;

/** FilterMeta_N93_3707ec4543.kt */
public final class n implements X3.b {
    public static final L1.n$a k;
    public Integer e;
    public Boolean i;
    public Boolean j;

    static {
        L1.n$a item = new L1.n$a((kotlin.jvm.internal.h) null);
        k = item;
    }

    public n(Integer integer, Boolean item, Boolean item2) {
        this.e = integer;
        this.i = item;
        this.j = item2;
    }

    public boolean equals(Object object) {
        if (this != object) {
            boolean flag = object instanceof L1.n;
            if (flag) {
                L1.n item = (L1.n) object;
                Integer integer = this.e;
                Integer integer2 = item.e;
                boolean flag2 = kotlin.jvm.internal.p.b((Object) integer, (Object) integer2);
                if (flag2) {
                    Boolean item2 = this.i;
                    Boolean item3 = item.i;
                    boolean flag3 = kotlin.jvm.internal.p.b((Object) item2, (Object) item3);
                    if (flag3) {
                        Boolean item4 = this.j;
                        Boolean item5 = item.j;
                        boolean flag4 = kotlin.jvm.internal.p.b((Object) item4, (Object) item5);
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
                Boolean item2 = this.j;
                if (item2 != null) {
                    int value6 = item2.hashCode();
                    return (value5 + value6);
                }
                return (value5 + 0);
            }
            int value7 = (value2 + 0);
            int value8 = (value7 * 31);
            Boolean item3 = this.j;
            if (item3 != null) {
                int value9 = item3.hashCode();
                return (value8 + value9);
            }
            return (value8 + 0);
        }
        int value10 = (0 * 31);
        Boolean item4 = this.i;
        if (item4 != null) {
            int value11 = item4.hashCode();
            int value12 = (value10 + value11);
            int value13 = (value12 * 31);
            Boolean item5 = this.j;
            if (item5 != null) {
                int value14 = item5.hashCode();
                return (value13 + value14);
            }
            return (value13 + 0);
        }
        int value15 = (value10 + 0);
        int value16 = (value15 * 31);
        Boolean item6 = this.j;
        if (item6 != null) {
            int value17 = item6.hashCode();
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
        Boolean item2 = this.j;
        view.o("trusted", item2);
    }

    public String toString() {
        Integer integer = this.e;
        Boolean item = this.i;
        Boolean item2 = this.j;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("FilterMeta_N93_3707ec4543(id=");
        stringBuilder.append((Object) integer);
        stringBuilder.append(", enabled=");
        stringBuilder.append((Object) item);
        stringBuilder.append(", trusted=");
        stringBuilder.append((Object) item2);
        stringBuilder.append(")");
        return stringBuilder.toString();
    }
}
