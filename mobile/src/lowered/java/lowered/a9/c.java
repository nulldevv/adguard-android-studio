package lowered.a9;

/** a9.c */
public final class c {

    /** a([IIII)I */
    public static int a(Object arg1, int arg2, int arg3, int arg4) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0, iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "<this>";
                    api.kotlin.jvm.internal.p.g(arg1, o0);
                    arg4 = arg4 + -1;
                case 1:
                    if (arg3 > arg4) { block = 7; continue; }
                case 2:
                    i0 = arg3 + arg4;
                    i0 = i0 >>> 1;
                    i1 = ((int[]) arg1)[i0];
                    if (i1 >= arg2) { block = 4; continue; }
                case 3:
                    arg3 = i0 + 1;
                    block = 1; continue;
                case 4:
                    if (i1 <= arg2) { block = 6; continue; }
                case 5:
                    arg4 = i0 + -1;
                    block = 1; continue;
                case 6:
                    return i0;
                case 7:
                    iA0 = -arg3;
                    iA0 = iA0 + -1;
                    return iA0;
            }
        }
    }

    /** b(LZ8/q;I)I */
    public static int b(Object arg1, int arg2) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0, iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "<this>";
                    api.kotlin.jvm.internal.p.g(arg1, o0);
                    o0 = ((api.Z8.q) arg1).y();
                    arg2 = arg2 + 1;
                    arg1 = ((api.Z8.q) arg1).z();
                    iA0 = java.lang.reflect.Array.getLength(arg1);
                    i1 = 0;
                    o1 = null;
                    iA0 = api.a9.c.a(o0, arg2, i1, iA0);
                    if (iA0 < 0) { block = 2; continue; }
                case 1:
                    block = 3; continue;
                case 2:
                    iA0 = ~iA0;
                case 3:
                    return iA0;
            }
        }
    }
}
