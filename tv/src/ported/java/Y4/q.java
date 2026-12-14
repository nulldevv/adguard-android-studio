package Y4;

/** AesGcmParameters.java */
public final class q extends Y4.c {
    public final int a;
    public final int b;
    public final int c;
    public final Y4.q$c d;

    public q(int value, int value2, int value3, Y4.q$c item) {
        super();
        this.a = value;
        this.b = value2;
        this.c = value3;
        this.d = item;
    }

    public q(int value, int value2, int value3, Y4.q$c item, Y4.q$a item2) {
        this(value, value2, value3, item);
    }

    public static Y4.q$b a() {
        return new Y4.q$b((Y4.q$a) null);
    }

    public int b() {
        return this.b;
    }

    public int c() {
        return this.a;
    }

    public int d() {
        return this.c;
    }

    public Y4.q$c e() {
        return this.d;
    }

    public boolean equals(Object object) {
        boolean flag = object instanceof Y4.q;
        if (flag) {
            Y4.q item = (Y4.q) object;
            int value = item.c();
            int value2 = this.c();
            if (value != value2) {
                return false;
            }
            int value3 = item.b();
            int value4 = this.b();
            if (value3 != value4) {
                return false;
            }
            int value5 = item.d();
            int value6 = this.d();
            if (value5 != value6) {
                return false;
            }
            Y4.q$c item2 = item.e();
            Y4.q$c item3 = this.e();
            if (item2 != item3) {
                return false;
            }
            return true;
        }
        return false;
    }

    public boolean f() {
        Y4.q$c item = this.d;
        Y4.q$c item2 = Y4.q$c.d;
        if (item == item2) {
            return false;
        }
        return true;
    }

    public int hashCode() {
        int value = this.a;
        Integer integer = Integer.valueOf(value);
        int value2 = this.b;
        Integer integer2 = Integer.valueOf(value2);
        int value3 = this.c;
        Integer integer3 = Integer.valueOf(value3);
        Y4.q$c item = this.d;
        Object[] array = new Object[] {integer, integer2, integer3, item};
        return java.util.Objects.hash(array);
    }

    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("AesGcm Parameters (variant: ");
        Y4.q$c item = this.d;
        stringBuilder.append((Object) item);
        stringBuilder.append(", ");
        int value = this.b;
        stringBuilder.append(value);
        stringBuilder.append("-byte IV, ");
        int value2 = this.c;
        stringBuilder.append(value2);
        stringBuilder.append("-byte tag, and ");
        int value3 = this.a;
        stringBuilder.append(value3);
        stringBuilder.append("-byte key)");
        return stringBuilder.toString();
    }
}
