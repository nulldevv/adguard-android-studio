package a8;

/** SharedFlow.kt */
public final class u {
    public static final c8.F a;

    private u() {}

    static {
        c8.F item = new c8.F("NO_VALUE");
        a = item;
    }

    public static final a8.n a(int value, int value2, Z7.a item) {
        if (value < 0) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("replay cannot be negative, but was ");
            stringBuilder.append(value);
            String text = stringBuilder.toString();
            String text2 = text.toString();
            IllegalArgumentException illegalArgumentException = new IllegalArgumentException(text2);
            throw illegalArgumentException;
        }
        if (value2 < 0) {
            StringBuilder stringBuilder2 = new StringBuilder();
            stringBuilder2.append("extraBufferCapacity cannot be negative, but was ");
            stringBuilder2.append(value2);
            String text3 = stringBuilder2.toString();
            String text4 = text3.toString();
            IllegalArgumentException illegalArgumentException2 = new IllegalArgumentException(text4);
            throw illegalArgumentException2;
        }
        if (value > 0) {
            int value3 = (value2 + value);
            if (value3 >= 0) {
                a8.t item2 = new a8.t(value, value3, item);
                return item2;
            }
            a8.t item3 = new a8.t(value, 0x7fffffff, item);
            return item3;
        }
        if (value2 > 0) {
            int value4 = (value2 + value);
            if (value4 >= 0) {
                a8.t item4 = new a8.t(value, value4, item);
                return item4;
            }
            a8.t item5 = new a8.t(value, 0x7fffffff, item);
            return item5;
        }
        Z7.a item6 = Z7.a.SUSPEND;
        if (item != item6) {
            StringBuilder stringBuilder3 = new StringBuilder();
            stringBuilder3.append("replay or extraBufferCapacity must be positive with non-default onBufferOverflow strategy ");
            stringBuilder3.append((Object) item);
            String text5 = stringBuilder3.toString();
            String text6 = text5.toString();
            IllegalArgumentException illegalArgumentException3 = new IllegalArgumentException(text6);
            throw illegalArgumentException3;
        }
        int value5 = (value2 + value);
        if (value5 >= 0) {
            a8.t item7 = new a8.t(value, value5, item);
            return item7;
        }
        a8.t item8 = new a8.t(value, 0x7fffffff, item);
        return item8;
    }

    public static a8.n b(int value, int value2, Z7.a item, int value3, Object object) {
        int value4 = (value3 & 1);
        if (value4 == 0) {
            int value5 = (value3 & 2);
            if (value5 == 0) {
                int value6 = (value3 & 4);
                if (value6 == 0) {
                    return a8.u.a(value, value2, item);
                }
                Z7.a item2 = Z7.a.SUSPEND;
                return a8.u.a(value, value2, item2);
            }
            int value7 = (value3 & 4);
            if (value7 == 0) {
                return a8.u.a(value, 0, item);
            }
            Z7.a item3 = Z7.a.SUSPEND;
            return a8.u.a(value, 0, item3);
        }
        int value8 = (value3 & 2);
        if (value8 == 0) {
            int value9 = (value3 & 4);
            if (value9 == 0) {
                return a8.u.a(0, value2, item);
            }
            Z7.a item4 = Z7.a.SUSPEND;
            return a8.u.a(0, value2, item4);
        }
        int value10 = (value3 & 4);
        if (value10 == 0) {
            return a8.u.a(0, 0, item);
        }
        Z7.a item5 = Z7.a.SUSPEND;
        return a8.u.a(0, 0, item5);
    }

    public static final Object c(Object[] array, long value) {
        return a8.u.f(array, value);
    }

    public static final void d(Object[] array, long value, Object object) {
        a8.u.g(array, value, object);
    }

    public static final a8.e e(a8.s item, r6.g item2, int value, Z7.a item3) {
        if (value == 0) {
            Z7.a item4 = Z7.a.SUSPEND;
            if (item3 != item4) {
                b8.g item5 = new b8.g((a8.e) item, item2, value, item3);
                return item5;
            }
            return item;
        }
        if (value != -3) {
            b8.g item6 = new b8.g((a8.e) item, item2, value, item3);
            return item6;
        }
        Z7.a item7 = Z7.a.SUSPEND;
        if (item3 != item7) {
            b8.g item8 = new b8.g((a8.e) item, item2, value, item3);
            return item8;
        }
        return item;
    }

    public static final Object f(Object[] array, long value) {
        int value2 = (int) value;
        int length = array.length;
        int value3 = (length + -1);
        int value4 = (value2 & value3);
        return array[value4];
    }

    public static final void g(Object[] array, long value, Object object) {
        int value2 = (int) value;
        int length = array.length;
        int value3 = (length + -1);
        int value4 = (value2 & value3);
        array[value4] = object;
    }
}
