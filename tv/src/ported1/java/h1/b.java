package h1;

/** FilterMeta.kt */
public final class b implements a3.b {
    public static final h1.b$a k;
    public int e;
    public boolean i;
    public boolean j;

    static {
        h1.b$a item = new h1.b$a((kotlin.jvm.internal.h) null);
        k = item;
    }

    public b(int value, boolean flag, boolean flag2) {
        this.e = value;
        this.i = flag;
        this.j = flag2;
    }

    public final boolean a() {
        return this.i;
    }

    public final int b() {
        return this.e;
    }

    public final boolean c() {
        return this.j;
    }

    public boolean equals(Object object) {
        if (this != object) {
            boolean flag = object instanceof h1.b;
            if (flag) {
                h1.b item = (h1.b) object;
                int value = this.e;
                int value2 = item.e;
                if (value == value2) {
                    boolean flag2 = this.i;
                    boolean flag3 = item.i;
                    if (flag2 == flag3) {
                        boolean flag4 = this.j;
                        boolean flag5 = item.j;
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
        return true;
    }

    public int hashCode() {
        int value = this.e;
        int value2 = Integer.hashCode(value);
        int value3 = (value2 * 31);
        boolean flag = this.i;
        int value4 = Boolean.hashCode(flag);
        int value5 = (value3 + value4);
        int value6 = (value5 * 31);
        boolean flag2 = this.j;
        int value7 = Boolean.hashCode(flag2);
        return (value6 + value7);
    }

    public void serialize(f3.b view) {
        kotlin.jvm.internal.p.f((Object) view, "view");
        int value = this.e;
        Integer integer = Integer.valueOf(value);
        view.g("id", integer);
        boolean flag = this.i;
        Boolean item = Boolean.valueOf(flag);
        view.l("enabled", item);
        boolean flag2 = this.j;
        Boolean item2 = Boolean.valueOf(flag2);
        view.l("trusted", item2);
    }

    public String toString() {
        int value = this.e;
        boolean flag = this.i;
        boolean flag2 = this.j;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("FilterMeta(id=");
        stringBuilder.append(value);
        stringBuilder.append(", enabled=");
        stringBuilder.append(flag);
        stringBuilder.append(", trusted=");
        stringBuilder.append(flag2);
        stringBuilder.append(")");
        return stringBuilder.toString();
    }
}
