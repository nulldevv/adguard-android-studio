package m9;

/** Evaluator.java */
public abstract class d$o extends m9.d {
    public final int a;
    public final int b;

    public d$o(int value, int value2) {
        super();
        this.a = value;
        this.b = value2;
    }

    public boolean a(l9.h item, l9.h item2) {
        l9.h item3 = item2.y0();
        if (item3 == null) {
            return false;
        }
        boolean flag = item3 instanceof l9.f;
        if (!flag) {
            int value = this.b(item, item2);
            int value2 = this.a;
            if (value2 != 0) {
                int value3 = this.b;
                int value4 = (value - value3);
                int value5 = (value4 * value2);
                if (value5 < 0) {
                    return false;
                }
                int value6 = (value - value3);
                int value7 = (value6 % value2);
                if (value7 != 0) {
                    return false;
                }
                return true;
            }
            int value8 = this.b;
            if (value != value8) {
                return false;
            }
            return true;
        }
        return false;
    }

    public abstract int b(l9.h item, l9.h item2);

    public abstract String c();

    public String toString() {
        int value = this.a;
        if (value != 0) {
            int value2 = this.b;
            if (value2 != 0) {
                String text = this.c();
                int value3 = this.a;
                Integer integer = Integer.valueOf(value3);
                int value4 = this.b;
                Integer integer2 = Integer.valueOf(value4);
                Object[] array = new Object[] {text, integer, integer2};
                return String.format(":%s(%dn%+d)", array);
            }
            String text2 = this.c();
            int value5 = this.a;
            Integer integer3 = Integer.valueOf(value5);
            Object[] array2 = new Object[] {text2, integer3};
            return String.format(":%s(%dn)", array2);
        }
        String text3 = this.c();
        int value6 = this.b;
        Integer integer4 = Integer.valueOf(value6);
        Object[] array3 = new Object[] {text3, integer4};
        return String.format(":%s(%d)", array3);
    }
}
