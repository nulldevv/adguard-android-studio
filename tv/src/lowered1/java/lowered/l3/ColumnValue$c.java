package lowered.l3;

/** ColumnValue.kt (l3.d$c) */
public final class ColumnValue$c {
    public long value;

    /** <init>(J)V */
    public static void initialize(Object self, long value) throws Throwable {
        ((api.java.lang.Object) self).$init();
        ((api.l3.ColumnValue$c) self).value = value;
        return;
    }

    /** a()J */
    public static long getValue(Object self) throws Throwable {
        long l0 = 0L;
        l0 = ((api.l3.ColumnValue$c) self).value;
        return l0;
    }

    /** equals(Ljava/lang/Object;)Z */
    public static int $equals(Object self, Object other) throws Throwable {
        Object o2 = null;
        int i0 = 0, i1 = 0, i2 = 0, iA1 = 0;
        long l3 = 0L, l5 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 1;
                    if (self != other) { block = 2; continue; }
                case 1:
                    return i0;
                case 2:
                    i1 = (other instanceof api.l3.ColumnValue$c ? 1 : 0);
                    i2 = 0;
                    o2 = null;
                    if (i1 != 0) { block = 4; continue; }
                case 3:
                    return i2;
                case 4:
                    other = bridge.Runtime.cast(other, api.l3.ColumnValue$c.class);
                    l3 = ((api.l3.ColumnValue$c) self).value;
                    l5 = ((api.l3.ColumnValue$c) other).value;
                    iA1 = Long.compare(l3, l5);
                    if (iA1 == 0) { block = 6; continue; }
                case 5:
                    return i2;
                case 6:
                    return i0;
            }
        }
    }

    /** hashCode()I */
    public static int $hashCode(Object self) throws Throwable {
        int i0 = 0;
        long l0 = 0L;
        l0 = ((api.l3.ColumnValue$c) self).value;
        i0 = api.java.lang.Long.$hashCode(l0);
        return i0;
    }

    /** toString()Ljava/lang/String; */
    public static Object $toString(Object self) throws Throwable {
        Object o0 = null, o2 = null, o3 = null;
        long l0 = 0L;
        l0 = ((api.l3.ColumnValue$c) self).value;
        o2 = api.java.lang.StringBuilder.$allocate();
        ((api.java.lang.StringBuilder) o2).$init();
        o3 = "Long(value=";
        ((api.java.lang.StringBuilder) o2).append(o3);
        ((api.java.lang.StringBuilder) o2).append(l0);
        o0 = ")";
        ((api.java.lang.StringBuilder) o2).append(o0);
        o0 = ((api.java.lang.StringBuilder) o2).$toString();
        return o0;
    }
}
