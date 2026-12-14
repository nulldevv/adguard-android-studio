package c6;

/** AesGcmSivParameters.java */
public final class v extends c6.c {
    public final int a;
    public final c6.v$c b;

    public v(int value, c6.v$c item) {
        super();
        this.a = value;
        this.b = item;
    }

    public v(int value, c6.v$c item, c6.v$a item2) {
        this(value, item);
    }

    public static c6.v$b a() {
        return new c6.v$b((c6.v$a) null);
    }

    public int b() {
        return this.a;
    }

    public c6.v$c c() {
        return this.b;
    }

    public boolean d() {
        c6.v$c item = this.b;
        c6.v$c item2 = c6.v$c.d;
        if (item == item2) {
            return false;
        }
        return true;
    }

    public boolean equals(Object object) {
        boolean flag = object instanceof c6.v;
        if (flag) {
            c6.v item = (c6.v) object;
            int value = item.b();
            int value2 = this.b();
            if (value != value2) {
                return false;
            }
            c6.v$c item2 = item.c();
            c6.v$c item3 = this.c();
            if (item2 != item3) {
                return false;
            }
            return true;
        }
        return false;
    }

    public int hashCode() {
        int value = this.a;
        Integer integer = Integer.valueOf(value);
        c6.v$c item = this.b;
        Object[] array = new Object[] {integer, item};
        return java.util.Objects.hash(array);
    }

    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("AesGcmSiv Parameters (variant: ");
        c6.v$c item = this.b;
        stringBuilder.append((Object) item);
        stringBuilder.append(", ");
        int value = this.a;
        stringBuilder.append(value);
        stringBuilder.append("-byte key)");
        return stringBuilder.toString();
    }
}
