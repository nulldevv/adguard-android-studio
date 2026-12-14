package o1;

/** DnsFilterMeta.kt */
public final class a implements X3.b {
    public static final o1.a$a j;
    public int e;
    public boolean i;

    static {
        o1.a$a item = new o1.a$a((kotlin.jvm.internal.h) null);
        j = item;
    }

    public a(int value, boolean flag) {
        this.e = value;
        this.i = flag;
    }

    public final boolean a() {
        return this.i;
    }

    public final int b() {
        return this.e;
    }

    public boolean equals(Object object) {
        if (this != object) {
            boolean flag = object instanceof o1.a;
            if (flag) {
                o1.a item = (o1.a) object;
                int value = this.e;
                int value2 = item.e;
                if (value == value2) {
                    boolean flag2 = this.i;
                    boolean flag3 = item.i;
                    if (flag2 == flag3) {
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
        int value = this.e;
        int value2 = Integer.hashCode(value);
        int value3 = (value2 * 31);
        boolean flag = this.i;
        int value4 = Boolean.hashCode(flag);
        return (value3 + value4);
    }

    public void serialize(c4.b view) {
        kotlin.jvm.internal.p.g((Object) view, "view");
        int value = this.e;
        Integer integer = Integer.valueOf(value);
        view.j("id", integer);
        boolean flag = this.i;
        Boolean item = Boolean.valueOf(flag);
        view.o("enabled", item);
    }

    public String toString() {
        int value = this.e;
        boolean flag = this.i;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("DnsFilterMeta(id=");
        stringBuilder.append(value);
        stringBuilder.append(", enabled=");
        stringBuilder.append(flag);
        stringBuilder.append(")");
        return stringBuilder.toString();
    }
}
