package l;

/** PreSetFilterMeta.kt */
public final class c implements X3.b {
    public static final l.c$a j;
    public final int e;
    public final boolean i;

    static {
        l.c$a item = new l.c$a((kotlin.jvm.internal.h) null);
        j = item;
    }

    public c(int value, boolean flag) {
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
            boolean flag = object instanceof l.c;
            if (flag) {
                l.c item = (l.c) object;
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
        view.o("enable", item);
    }

    public String toString() {
        int value = this.e;
        boolean flag = this.i;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("PreSetFilterMeta(id=");
        stringBuilder.append(value);
        stringBuilder.append(", enable=");
        stringBuilder.append(flag);
        stringBuilder.append(")");
        return stringBuilder.toString();
    }
}
