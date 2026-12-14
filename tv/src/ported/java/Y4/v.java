package Y4;

/** AesGcmSivParameters.java */
public final class v extends Y4.c {
    public final int a;
    public final Y4.v$c b;

    public v(int value, Y4.v$c item) {
        super();
        this.a = value;
        this.b = item;
    }

    public v(int value, Y4.v$c item, Y4.v$a item2) {
        this(value, item);
    }

    public static Y4.v$b a() {
        return new Y4.v$b((Y4.v$a) null);
    }

    public int b() {
        return this.a;
    }

    public Y4.v$c c() {
        return this.b;
    }

    public boolean d() {
        Y4.v$c item = this.b;
        Y4.v$c item2 = Y4.v$c.d;
        if (item == item2) {
            return false;
        }
        return true;
    }

    public boolean equals(Object object) {
        boolean flag = object instanceof Y4.v;
        if (flag) {
            Y4.v item = (Y4.v) object;
            int value = item.b();
            int value2 = this.b();
            if (value != value2) {
                return false;
            }
            Y4.v$c item2 = item.c();
            Y4.v$c item3 = this.c();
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
        Y4.v$c item = this.b;
        Object[] array = new Object[] {integer, item};
        return java.util.Objects.hash(array);
    }

    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("AesGcmSiv Parameters (variant: ");
        Y4.v$c item = this.b;
        stringBuilder.append((Object) item);
        stringBuilder.append(", ");
        int value = this.a;
        stringBuilder.append(value);
        stringBuilder.append("-byte key)");
        return stringBuilder.toString();
    }
}
