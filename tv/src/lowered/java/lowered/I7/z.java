package lowered.I7;

/** I7.z */
public final class z {

    /** a(LI7/r0;LM7/i;)LM7/i; */
    public static Object a(Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        o0 = "<this>";
        api.kotlin.jvm.internal.p.f(arg1, o0);
        o0 = "inlineClassType";
        api.kotlin.jvm.internal.p.f(arg2, o0);
        o0 = api.java.util.HashSet.$allocate();
        ((api.java.util.HashSet) o0).$init();
        arg1 = api.I7.z.b(arg1, arg2, o0);
        return arg1;
    }

    /** b(LI7/r0;LM7/i;Ljava/util/HashSet;)LM7/i; */
    public static Object b(Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0, i2 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.M7.o) arg1).n(arg2);
                    i1 = ((api.java.util.HashSet) arg3).add(o0);
                    i2 = 0;
                    o2 = null;
                    if (i1 != 0) { block = 2; continue; }
                case 1:
                    return o2;
                case 2:
                    o1 = ((api.M7.o) arg1).B(o0);
                    if (o1 == null) { block = 21; continue; }
                case 3:
                    o0 = ((api.I7.r0) arg1).d0(o1);
                    arg3 = api.I7.z.b(arg1, o0, arg3);
                    if (arg3 == null) { block = 20; continue; }
                case 4:
                    o1 = ((api.M7.o) arg1).n(o0);
                    i1 = ((api.I7.r0) arg1).e0(o1);
                    if (i1 != 0) { block = 9; continue; }
                case 5:
                    i1 = (o0 instanceof api.M7.j ? 1 : 0);
                    if (i1 == 0) { block = 8; continue; }
                case 6:
                    o1 = o0;
                    o1 = bridge.Runtime.cast(o1, api.M7.j.class);
                    i1 = ((api.M7.o) arg1).I(o1);
                    if (i1 == 0) { block = 8; continue; }
                case 7:
                    block = 9; continue;
                case 8:
                    i1 = 0;
                    o1 = null;
                    block = 10; continue;
                case 9:
                    i1 = 1;
                case 10:
                    i2 = (arg3 instanceof api.M7.j ? 1 : 0);
                    if (i2 == 0) { block = 16; continue; }
                case 11:
                    o2 = arg3;
                    o2 = bridge.Runtime.cast(o2, api.M7.j.class);
                    i2 = ((api.M7.o) arg1).I(o2);
                    if (i2 == 0) { block = 16; continue; }
                case 12:
                    i2 = ((api.M7.o) arg1).c0(arg2);
                    if (i2 == 0) { block = 16; continue; }
                case 13:
                    if (i1 == 0) { block = 16; continue; }
                case 14:
                    arg1 = ((api.I7.r0) arg1).N(o0);
                case 15:
                    arg2 = arg1;
                    block = 34; continue;
                case 16:
                    i0 = ((api.M7.o) arg1).c0(arg3);
                    if (i0 != 0) { block = 27; continue; }
                case 17:
                    iA1 = ((api.M7.o) arg1).m(arg2);
                    if (iA1 != 0) { block = 19; continue; }
                case 18:
                    block = 27; continue;
                case 19:
                    arg1 = ((api.I7.r0) arg1).N(arg3);
                    block = 15; continue;
                case 20:
                    arg2 = o2;
                    block = 34; continue;
                case 21:
                    i0 = ((api.I7.r0) arg1).e0(o0);
                    if (i0 == 0) { block = 34; continue; }
                case 22:
                    o0 = ((api.I7.r0) arg1).O(arg2);
                    if (o0 != null) { block = 24; continue; }
                case 23:
                    return o2;
                case 24:
                    arg3 = api.I7.z.b(arg1, o0, arg3);
                    if (arg3 != null) { block = 26; continue; }
                case 25:
                    return o2;
                case 26:
                    i0 = ((api.M7.o) arg1).c0(arg2);
                    if (i0 != 0) { block = 28; continue; }
                case 27:
                    arg2 = arg3;
                    block = 34; continue;
                case 28:
                    i0 = ((api.M7.o) arg1).c0(arg3);
                    if (i0 == 0) { block = 30; continue; }
                case 29:
                    block = 34; continue;
                case 30:
                    i0 = (arg3 instanceof api.M7.j ? 1 : 0);
                    if (i0 == 0) { block = 33; continue; }
                case 31:
                    o0 = arg3;
                    o0 = bridge.Runtime.cast(o0, api.M7.j.class);
                    i0 = ((api.M7.o) arg1).I(o0);
                    if (i0 == 0) { block = 33; continue; }
                case 32:
                    block = 34; continue;
                case 33:
                    arg2 = ((api.I7.r0) arg1).N(arg3);
                case 34:
                    return arg2;
            }
        }
    }
}
