package lowered.kotlinx.datetime.internal;

/** kotlinx.datetime.internal.ToKotlinCodeKt */
public final class ToKotlinCodeKt {

    /** toKotlinCode(C)Ljava/lang/String; */
    public static Object toKotlinCode(int arg1) throws Throwable {
        Object o1 = null, oA0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 39;
                    if (arg1 != i0) { block = 2; continue; }
                case 1:
                    oA0 = "\'\\\'\'";
                    block = 3; continue;
                case 2:
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    ((api.java.lang.StringBuilder) o1).append$3(i0);
                    ((api.java.lang.StringBuilder) o1).append$3(arg1);
                    ((api.java.lang.StringBuilder) o1).append$3(i0);
                    oA0 = ((api.java.lang.StringBuilder) o1).$toString();
                case 3:
                    return oA0;
            }
        }
    }

    /** toKotlinCode(Ljava/lang/String;)Ljava/lang/String; */
    public static Object toKotlinCode$2(Object arg1) throws Throwable {
        Object o0 = null, o3 = null, o4 = null;
        int i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "<this>";
                    api.kotlin.jvm.internal.p.g(arg1, o0);
                    o0 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o0).$init();
                    i1 = 34;
                    ((api.java.lang.StringBuilder) o0).append$3(i1);
                    i2 = ((api.java.lang.String) arg1).length();
                    i3 = 0;
                    o3 = null;
                case 1:
                    if (i3 >= i2) { block = 16; continue; }
                case 2:
                    i4 = ((api.java.lang.String) arg1).charAt(i3);
                    if (i4 != i1) { block = 4; continue; }
                case 3:
                    o4 = "\\\"";
                    ((api.java.lang.StringBuilder) o0).append(o4);
                    block = 15; continue;
                case 4:
                    i5 = 92;
                    if (i4 != i5) { block = 6; continue; }
                case 5:
                    o4 = "\\\\";
                    ((api.java.lang.StringBuilder) o0).append(o4);
                    block = 15; continue;
                case 6:
                    i5 = 8;
                    if (i4 != i5) { block = 8; continue; }
                case 7:
                    o4 = "\\b";
                    ((api.java.lang.StringBuilder) o0).append(o4);
                    block = 15; continue;
                case 8:
                    i5 = 9;
                    if (i4 != i5) { block = 10; continue; }
                case 9:
                    o4 = "\\t";
                    ((api.java.lang.StringBuilder) o0).append(o4);
                    block = 15; continue;
                case 10:
                    i5 = 10;
                    if (i4 != i5) { block = 12; continue; }
                case 11:
                    o4 = "\\n";
                    ((api.java.lang.StringBuilder) o0).append(o4);
                    block = 15; continue;
                case 12:
                    i5 = 13;
                    if (i4 != i5) { block = 14; continue; }
                case 13:
                    o4 = "\\r";
                    ((api.java.lang.StringBuilder) o0).append(o4);
                    block = 15; continue;
                case 14:
                    ((api.java.lang.StringBuilder) o0).append$3(i4);
                case 15:
                    i3 = i3 + 1;
                    block = 1; continue;
                case 16:
                    ((api.java.lang.StringBuilder) o0).append$3(i1);
                    arg1 = ((api.java.lang.StringBuilder) o0).$toString();
                    o0 = "toString(...)";
                    api.kotlin.jvm.internal.p.f(arg1, o0);
                    return arg1;
            }
        }
    }
}
