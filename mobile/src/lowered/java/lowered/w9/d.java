package lowered.w9;

/** w9.d */
public final class d {
    /** [C */
    public static char[] a;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null;
        o0 = "0123456789ABCDEF";
        o0 = ((api.java.lang.String) o0).toCharArray();
        api.w9.d.a = o0;
        return;
    }

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        ((api.java.lang.Object) self).$init();
        return;
    }

    /** a(Ljava/lang/String;[B)Ljava/lang/String; */
    public static Object a(Object arg1, Object arg2) throws Throwable {
        Object o1 = null;
        int i0 = 0, i1 = 0;
        i0 = java.lang.reflect.Array.getLength(arg2);
        i1 = 0;
        o1 = null;
        arg1 = api.w9.d.b(arg1, arg2, i1, i0);
        return arg1;
    }

    /** b(Ljava/lang/String;[BII)Ljava/lang/String; */
    public static Object b(Object arg1, Object arg2, int arg3, int arg4) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o7 = null;
        int i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.java.lang.StringBuffer.$allocate();
                    ((api.java.lang.StringBuffer) o0).$init();
                    o1 = api.java.lang.StringBuffer.$allocate();
                    ((api.java.lang.StringBuffer) o1).$init();
                    ((api.java.lang.StringBuffer) o1).append$2(arg4);
                    o2 = "b";
                    ((api.java.lang.StringBuffer) o1).append(o2);
                    o1 = ((api.java.lang.StringBuffer) o1).$toString();
                    ((api.java.lang.StringBuffer) o0).append(o1);
                    if (arg1 == null) { block = 2; continue; }
                case 1:
                    o1 = api.java.lang.StringBuffer.$allocate();
                    ((api.java.lang.StringBuffer) o1).$init();
                    o2 = " (";
                    ((api.java.lang.StringBuffer) o1).append(o2);
                    ((api.java.lang.StringBuffer) o1).append(arg1);
                    arg1 = ")";
                    ((api.java.lang.StringBuffer) o1).append(arg1);
                    arg1 = ((api.java.lang.StringBuffer) o1).$toString();
                    ((api.java.lang.StringBuffer) o0).append(arg1);
                case 2:
                    iA0 = 58;
                    ((api.java.lang.StringBuffer) o0).append(iA0);
                    arg1 = ((api.java.lang.StringBuffer) o0).$toString();
                    iA0 = ((api.java.lang.String) arg1).length();
                    iA0 = iA0 + 8;
                    iA0 = iA0 & -8;
                    i1 = 9;
                    ((api.java.lang.StringBuffer) o0).append(i1);
                    i2 = 80 - iA0;
                    i2 = i2 / 3;
                    i3 = 0;
                    o3 = null;
                    i4 = i3;
                case 3:
                    i5 = 10;
                    if (i4 >= arg4) { block = 10; continue; }
                case 4:
                    if (i4 == 0) { block = 9; continue; }
                case 5:
                    i6 = i4 % i2;
                    if (i6 != 0) { block = 9; continue; }
                case 6:
                    ((api.java.lang.StringBuffer) o0).append(i5);
                    i5 = i3;
                case 7:
                    i6 = iA0 / 8;
                    if (i5 >= i6) { block = 9; continue; }
                case 8:
                    ((api.java.lang.StringBuffer) o0).append(i1);
                    i5 = i5 + 1;
                    block = 7; continue;
                case 9:
                    i5 = i4 + arg3;
                    i5 = ((byte[]) arg2)[i5];
                    i6 = i5 & 255;
                    o7 = api.w9.d.a;
                    i6 = i6 >> 4;
                    i6 = ((char[]) o7)[i6];
                    ((api.java.lang.StringBuffer) o0).append(i6);
                    i5 = i5 & 15;
                    i5 = ((char[]) o7)[i5];
                    ((api.java.lang.StringBuffer) o0).append(i5);
                    i5 = 32;
                    ((api.java.lang.StringBuffer) o0).append(i5);
                    i4 = i4 + 1;
                    block = 3; continue;
                case 10:
                    ((api.java.lang.StringBuffer) o0).append(i5);
                    arg1 = ((api.java.lang.StringBuffer) o0).$toString();
                    return arg1;
            }
        }
    }
}
