package o1;

/** PortRange.kt */
public final class o implements a3.b {
    public static final o1.o$a j;
    public final int e;
    public final int i;

    static {
        o1.o$a item = new o1.o$a((kotlin.jvm.internal.h) null);
        j = item;
    }

    public o() {
        this(0, 0);
    }

    public o(int value, int value2) {
        this.e = value;
        this.i = value2;
    }

    public final boolean a(int value) {
        int value2 = this.e;
        int value3 = this.i;
        if (value > value3) {
            return false;
        }
        if (value2 > value) {
            return false;
        }
        return true;
    }

    public final int b() {
        return this.e;
    }

    public final int c() {
        return this.i;
    }

    public boolean equals(Object object) {
        if (this != object) {
            boolean flag = object instanceof o1.o;
            if (flag) {
                o1.o item = (o1.o) object;
                int value = this.e;
                int value2 = item.e;
                if (value == value2) {
                    int value3 = this.i;
                    int value4 = item.i;
                    if (value3 == value4) {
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
        int value4 = this.i;
        int value5 = Integer.hashCode(value4);
        return (value3 + value5);
    }

    public void serialize(f3.b view) {
        kotlin.jvm.internal.p.f((Object) view, "view");
        int value = this.e;
        Integer integer = Integer.valueOf(value);
        view.g("firstPort", integer);
        int value2 = this.i;
        Integer integer2 = Integer.valueOf(value2);
        view.g("lastPort", integer2);
    }

    public String toString() {
        int value = this.e;
        int value2 = this.i;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("PortRange(firstPort=");
        stringBuilder.append(value);
        stringBuilder.append(", lastPort=");
        stringBuilder.append(value2);
        stringBuilder.append(")");
        return stringBuilder.toString();
    }
}
