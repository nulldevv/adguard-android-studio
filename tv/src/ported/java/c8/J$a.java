package c8;

/** ThreadContext.kt */
public final class J$a extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function2 {
    public static final c8.J$a e;

    static {
        c8.J$a item = new c8.J$a();
        e = item;
    }

    public J$a() {
        super(2);
    }

    public final Object a(Object object, r6.g$b item) {
        boolean flag = item instanceof X7.G0;
        if (!flag) {
            return object;
        }
        boolean flag2 = object instanceof Integer;
        if (!flag2) {
            if (0 == 0) {
                if (1 != 0) {
                    int value = (1 + 1);
                    Integer integer = Integer.valueOf(value);
                    return integer;
                }
                return item;
            }
            int value2 = ((Integer) 0).intValue();
            if (value2 != 0) {
                int value3 = (value2 + 1);
                Integer integer2 = Integer.valueOf(value3);
                return integer2;
            }
            return item;
        }
        Integer integer3 = (Integer) object;
        if (integer3 == null) {
            if (1 != 0) {
                int value4 = (1 + 1);
                Integer integer4 = Integer.valueOf(value4);
                return integer4;
            }
            return item;
        }
        int value5 = integer3.intValue();
        if (value5 != 0) {
            int value6 = (value5 + 1);
            Integer integer5 = Integer.valueOf(value6);
            return integer5;
        }
        return item;
    }

    public Object invoke(Object object, Object object2) {
        r6.g$b item = (r6.g$b) object2;
        return this.a(object, item);
    }
}
