package lowered.i4;

/** ColumnValue.kt (i4.d$b) */
public final class ColumnValue$b {
    public int value;

    /** <init>(I)V */
    public static void initialize(Object self, int value) throws Throwable {
        ((api.java.lang.Object) self).$init();
        ((api.i4.ColumnValue$b) self).value = value;
        return;
    }

    /** a()I */
    public static int getValue(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.i4.ColumnValue$b) self).value;
        return i0;
    }

    /** equals(Ljava/lang/Object;)Z */
    public static int $equals(Object self, Object other) throws Throwable {
        Object o2 = null;
        int i0 = 0, i1 = 0, i2 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 1;
                    if (self != other) { block = 2; continue; }
                case 1:
                    return i0;
                case 2:
                    i1 = (other instanceof api.i4.ColumnValue$b ? 1 : 0);
                    i2 = 0;
                    o2 = null;
                    if (i1 != 0) { block = 4; continue; }
                case 3:
                    return i2;
                case 4:
                    other = bridge.Runtime.cast(other, api.i4.ColumnValue$b.class);
                    i1 = ((api.i4.ColumnValue$b) self).value;
                    iA1 = ((api.i4.ColumnValue$b) other).value;
                    if (i1 == iA1) { block = 6; continue; }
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
        i0 = ((api.i4.ColumnValue$b) self).value;
        i0 = api.java.lang.Integer.$hashCode(i0);
        return i0;
    }

    /** toString()Ljava/lang/String; */
    public static Object $toString(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0;
        i0 = ((api.i4.ColumnValue$b) self).value;
        o1 = api.java.lang.StringBuilder.$allocate();
        ((api.java.lang.StringBuilder) o1).$init();
        o2 = "Int(value=";
        ((api.java.lang.StringBuilder) o1).append(o2);
        ((api.java.lang.StringBuilder) o1).append(i0);
        o0 = ")";
        ((api.java.lang.StringBuilder) o1).append(o0);
        o0 = ((api.java.lang.StringBuilder) o1).$toString();
        return o0;
    }
}
