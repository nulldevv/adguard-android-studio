package lowered.M4;

/** PopupWindowWidthStrategy.kt (M4.g$a) */
public final class PopupWindowWidthStrategy$a {
    public int widthPixels;

    /** a()I */
    public static int getWidthPixels(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.M4.PopupWindowWidthStrategy$a) self).widthPixels;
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
                    i1 = (other instanceof api.M4.PopupWindowWidthStrategy$a ? 1 : 0);
                    i2 = 0;
                    o2 = null;
                    if (i1 != 0) { block = 4; continue; }
                case 3:
                    return i2;
                case 4:
                    other = bridge.Runtime.cast(other, api.M4.PopupWindowWidthStrategy$a.class);
                    i1 = ((api.M4.PopupWindowWidthStrategy$a) self).widthPixels;
                    iA1 = ((api.M4.PopupWindowWidthStrategy$a) other).widthPixels;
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
        i0 = ((api.M4.PopupWindowWidthStrategy$a) self).widthPixels;
        i0 = api.java.lang.Integer.$hashCode(i0);
        return i0;
    }

    /** toString()Ljava/lang/String; */
    public static Object $toString(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0;
        i0 = ((api.M4.PopupWindowWidthStrategy$a) self).widthPixels;
        o1 = api.java.lang.StringBuilder.$allocate();
        ((api.java.lang.StringBuilder) o1).$init();
        o2 = "Custom(widthPixels=";
        ((api.java.lang.StringBuilder) o1).append(o2);
        ((api.java.lang.StringBuilder) o1).append(i0);
        o0 = ")";
        ((api.java.lang.StringBuilder) o1).append(o0);
        o0 = ((api.java.lang.StringBuilder) o1).$toString();
        return o0;
    }
}
