package lowered.l3;

/** ColumnConstraint.kt (l3.a$b) */
public final class ColumnConstraint$b {
    public String value;

    /** a()Ljava/lang/String; */
    public static Object getValue(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.l3.ColumnConstraint$b) self).value;
        return o0;
    }

    /** equals(Ljava/lang/Object;)Z */
    public static int $equals(Object self, Object other) throws Throwable {
        Object o1 = null, o2 = null;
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
                    i1 = (other instanceof api.l3.ColumnConstraint$b ? 1 : 0);
                    i2 = 0;
                    o2 = null;
                    if (i1 != 0) { block = 4; continue; }
                case 3:
                    return i2;
                case 4:
                    other = bridge.Runtime.cast(other, api.l3.ColumnConstraint$b.class);
                    o1 = ((api.l3.ColumnConstraint$b) self).value;
                    other = ((api.l3.ColumnConstraint$b) other).value;
                    iA1 = api.kotlin.jvm.internal.Intrinsics.a(o1, other);
                    if (iA1 != 0) { block = 6; continue; }
                case 5:
                    return i2;
                case 6:
                    return i0;
            }
        }
    }

    /** hashCode()I */
    public static int $hashCode(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = ((api.l3.ColumnConstraint$b) self).value;
        i0 = ((api.java.lang.String) o0).$hashCode();
        return i0;
    }

    /** toString()Ljava/lang/String; */
    public static Object $toString(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        o0 = ((api.l3.ColumnConstraint$b) self).value;
        o1 = api.java.lang.StringBuilder.$allocate();
        ((api.java.lang.StringBuilder) o1).$init();
        o2 = "Default(value=";
        ((api.java.lang.StringBuilder) o1).append(o2);
        ((api.java.lang.StringBuilder) o1).append(o0);
        o0 = ")";
        ((api.java.lang.StringBuilder) o1).append(o0);
        o0 = ((api.java.lang.StringBuilder) o1).$toString();
        return o0;
    }
}
