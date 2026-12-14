package lowered.M5;

/** M5.m */
public final class m {

    /** a(Ljava/lang/String;Z)Ljava/lang/String; */
    public static Object a(Object arg1, int arg2) throws Throwable {
        Object o0 = null, o1 = null, oA1 = null;
        int i0 = 0, i2 = 0, i3 = 0, i4 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "string";
                    api.kotlin.jvm.internal.p.f(arg1, o0);
                    i0 = ((api.java.lang.String) arg1).length();
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init(i0);
                    i0 = 0;
                    o0 = null;
                    i2 = i0;
                case 1:
                    i3 = ((api.java.lang.String) arg1).length();
                    if (i2 >= i3) { block = 9; continue; }
                case 2:
                    i3 = ((api.java.lang.String) arg1).codePointAt(i2);
                    i4 = api.java.lang.Character.charCount(i3);
                    i2 = i2 + i4;
                    i4 = 95;
                    if (i3 != i4) { block = 4; continue; }
                case 3:
                    arg2 = 1;
                    block = 1; continue;
                case 4:
                    if (arg2 == 0) { block = 8; continue; }
                case 5:
                    arg2 = 97;
                    if (arg2 > i3) { block = 8; continue; }
                case 6:
                    arg2 = 123;
                    if (i3 >= arg2) { block = 8; continue; }
                case 7:
                    i3 = i3 + -32;
                case 8:
                    ((api.java.lang.StringBuilder) o1).appendCodePoint(i3);
                    arg2 = i0;
                    block = 1; continue;
                case 9:
                    arg1 = ((api.java.lang.StringBuilder) o1).$toString();
                    oA1 = "toString(...)";
                    api.kotlin.jvm.internal.p.e(arg1, oA1);
                    return arg1;
            }
        }
    }

    /** b(Ljava/lang/String;ZILjava/lang/Object;)Ljava/lang/String; */
    public static Object b(Object arg1, int arg2, int arg3, Object arg4) throws Throwable {
        Object oA1 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg3 = arg3 & 2;
                    if (arg3 == 0) { block = 2; continue; }
                case 1:
                    arg2 = 0;
                    oA1 = null;
                case 2:
                    arg1 = api.M5.m.a(arg1, arg2);
                    return arg1;
            }
        }
    }
}
