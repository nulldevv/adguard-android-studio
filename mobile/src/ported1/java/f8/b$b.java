package f8;

/** Flags.java */
public class b$b extends f8.b$d {
    public b$b(int value) {
        super(value, 1, (f8.b$a) null);
    }

    public Object d(int value) {
        Boolean item = this.f(value);
        return item;
    }

    public int e(Object object) {
        Boolean item = (Boolean) object;
        return this.g(item);
    }

    public Boolean f(int value) {
        int value2 = this.a;
        int value3 = (1 << value2);
        int value4 = (value & value3);
        if (value4 == 0) {
            return Boolean.valueOf(false);
        }
        return Boolean.valueOf(true);
    }

    public int g(Boolean item) {
        boolean flag = item.booleanValue();
        if (!flag) {
            return 0;
        }
        int value = this.a;
        int value2 = (1 << value);
        return value2;
    }
}
