package c6;

/** AesEaxParameters.java */
public final class i extends c6.c {
    public final int a;
    public final int b;
    public final int c;
    public final c6.i$c d;

    public i(int value, int value2, int value3, c6.i$c item) {
        super();
        this.a = value;
        this.b = value2;
        this.c = value3;
        this.d = item;
    }

    public i(int value, int value2, int value3, c6.i$c item, c6.i$a item2) {
        this(value, value2, value3, item);
    }

    public static c6.i$b a() {
        return new c6.i$b((c6.i$a) null);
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

    public c6.i$c e() {
        return this.d;
    }

    public boolean equals(Object object) {
        boolean flag = object instanceof c6.i;
        if (flag) {
            c6.i item = (c6.i) object;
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
            c6.i$c item2 = item.e();
            c6.i$c item3 = this.e();
            if (item2 != item3) {
                return false;
            }
            return true;
        }
        return false;
    }

    public boolean f() {
        c6.i$c item = this.d;
        c6.i$c item2 = c6.i$c.d;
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
        c6.i$c item = this.d;
        Object[] array = new Object[] {integer, integer2, integer3, item};
        return java.util.Objects.hash(array);
    }

    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("AesEax Parameters (variant: ");
        c6.i$c item = this.d;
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
