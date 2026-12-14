package S8;

/** SharedFlow.kt */
public final class u {
    public static final U8.F a;

    private u() {}

    static {
        U8.F item = new U8.F("NO_VALUE");
        a = item;
    }

    public static final S8.n a(int value, int value2, R8.a item) {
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
                S8.t item2 = new S8.t(value, value3, item);
                return item2;
            }
            S8.t item3 = new S8.t(value, 0x7fffffff, item);
            return item3;
        }
        if (value2 > 0) {
            int value4 = (value2 + value);
            if (value4 >= 0) {
                S8.t item4 = new S8.t(value, value4, item);
                return item4;
            }
            S8.t item5 = new S8.t(value, 0x7fffffff, item);
            return item5;
        }
        R8.a item6 = R8.a.SUSPEND;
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
            S8.t item7 = new S8.t(value, value5, item);
            return item7;
        }
        S8.t item8 = new S8.t(value, 0x7fffffff, item);
        return item8;
    }

    public static S8.n b(int value, int value2, R8.a item, int value3, Object object) {
        int value4 = (value3 & 1);
        if (value4 == 0) {
            int value5 = (value3 & 2);
            if (value5 == 0) {
                int value6 = (value3 & 4);
                if (value6 == 0) {
                    return S8.u.a(value, value2, item);
                }
                R8.a item2 = R8.a.SUSPEND;
                return S8.u.a(value, value2, item2);
            }
            int value7 = (value3 & 4);
            if (value7 == 0) {
                return S8.u.a(value, 0, item);
            }
            R8.a item3 = R8.a.SUSPEND;
            return S8.u.a(value, 0, item3);
        }
        int value8 = (value3 & 2);
        if (value8 == 0) {
            int value9 = (value3 & 4);
            if (value9 == 0) {
                return S8.u.a(0, value2, item);
            }
            R8.a item4 = R8.a.SUSPEND;
            return S8.u.a(0, value2, item4);
        }
        int value10 = (value3 & 4);
        if (value10 == 0) {
            return S8.u.a(0, 0, item);
        }
        R8.a item5 = R8.a.SUSPEND;
        return S8.u.a(0, 0, item5);
    }

    public static final Object c(Object[] array, long value) {
        return S8.u.f(array, value);
    }

    public static final void d(Object[] array, long value, Object object) {
        S8.u.g(array, value, object);
    }

    public static final S8.e e(S8.s item, j7.g item2, int value, R8.a item3) {
        if (value == 0) {
            R8.a item4 = R8.a.SUSPEND;
            if (item3 != item4) {
                T8.g item5 = new T8.g((S8.e) item, item2, value, item3);
                return item5;
            }
            return item;
        }
        if (value != -3) {
            T8.g item6 = new T8.g((S8.e) item, item2, value, item3);
            return item6;
        }
        R8.a item7 = R8.a.SUSPEND;
        if (item3 != item7) {
            T8.g item8 = new T8.g((S8.e) item, item2, value, item3);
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
