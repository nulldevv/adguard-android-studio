package lowered.E3;

/** Acts.kt (E3.a) */
public final class Acts$a {
    public int e;
    /** Lz3/a; */
    public Object type;

    /** a()I */
    public static int getId(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.E3.Acts$a) self).e;
        return i0;
    }

    /** b()Lz3/a; */
    public static Object getType(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.E3.Acts$a) self).type;
        return o0;
    }

    /** equals(Ljava/lang/Object;)Z */
    public static int $equals(Object self, Object other) throws Throwable {
        Object o1 = null, o2 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 1;
                    if (self != other) { block = 2; continue; }
                case 1:
                    return i0;
                case 2:
                    i1 = (other instanceof api.E3.Acts$a ? 1 : 0);
                    i2 = 0;
                    o2 = null;
                    if (i1 != 0) { block = 4; continue; }
                case 3:
                    return i2;
                case 4:
                    other = bridge.Runtime.cast(other, api.E3.Acts$a.class);
                    i1 = ((api.E3.Acts$a) self).e;
                    i3 = ((api.E3.Acts$a) other).e;
                    if (i1 == i3) { block = 6; continue; }
                case 5:
                    return i2;
                case 6:
                    o1 = ((api.E3.Acts$a) self).type;
                    other = ((api.E3.Acts$a) other).type;
                    if (o1 == other) { block = 8; continue; }
                case 7:
                    return i2;
                case 8:
                    return i0;
            }
        }
    }

    /** hashCode()I */
    public static int $hashCode(Object self) throws Throwable {
        Object o1 = null;
        int i0 = 0, i1 = 0;
        i0 = ((api.E3.Acts$a) self).e;
        i0 = api.java.lang.Integer.$hashCode(i0);
        i0 = i0 * 31;
        o1 = ((api.E3.Acts$a) self).type;
        i1 = ((api.java.lang.Object) o1).$hashCode();
        i0 = i0 + i1;
        return i0;
    }

    /** toString()Ljava/lang/String; */
    public static Object $toString(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i0 = 0;
        i0 = ((api.E3.Acts$a) self).e;
        o1 = ((api.E3.Acts$a) self).type;
        o2 = api.java.lang.StringBuilder.$allocate();
        ((api.java.lang.StringBuilder) o2).$init();
        o3 = "ActMeta(id=";
        ((api.java.lang.StringBuilder) o2).append(o3);
        ((api.java.lang.StringBuilder) o2).append(i0);
        o0 = ", type=";
        ((api.java.lang.StringBuilder) o2).append(o0);
        ((api.java.lang.StringBuilder) o2).append$2(o1);
        o0 = ")";
        ((api.java.lang.StringBuilder) o2).append(o0);
        o0 = ((api.java.lang.StringBuilder) o2).$toString();
        return o0;
    }
}
