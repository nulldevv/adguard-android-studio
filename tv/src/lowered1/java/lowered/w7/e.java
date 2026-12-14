package lowered.w7;

/** w7.e */
public final class e {

    /** <init>(C)V */
    public static void initialize(Object self, int arg1) throws Throwable {
        Object oA1 = null;
        oA1 = api.java.lang.Character.valueOf(arg1);
        ((api.w7.o) self).$init(oA1);
        return;
    }

    /** a(LR6/H;)LI7/G; */
    public static Object a(Object self, Object arg1) throws Throwable {
        arg1 = ((api.w7.e) self).d(arg1);
        return arg1;
    }

    /** c(C)Ljava/lang/String; */
    public static Object c(Object self, int arg1) throws Throwable {
        Object oA1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 8;
                    if (arg1 != i0) { block = 2; continue; }
                case 1:
                    oA1 = "\\b";
                    block = 13; continue;
                case 2:
                    i0 = 9;
                    if (arg1 != i0) { block = 4; continue; }
                case 3:
                    oA1 = "\\t";
                    block = 13; continue;
                case 4:
                    i0 = 10;
                    if (arg1 != i0) { block = 6; continue; }
                case 5:
                    oA1 = "\\n";
                    block = 13; continue;
                case 6:
                    i0 = 12;
                    if (arg1 != i0) { block = 8; continue; }
                case 7:
                    oA1 = "\\f";
                    block = 13; continue;
                case 8:
                    i0 = 13;
                    if (arg1 != i0) { block = 10; continue; }
                case 9:
                    oA1 = "\\r";
                    block = 13; continue;
                case 10:
                    i0 = ((api.w7.e) self).e(arg1);
                    if (i0 == 0) { block = 12; continue; }
                case 11:
                    oA1 = api.java.lang.String.valueOf(arg1);
                    block = 13; continue;
                case 12:
                    oA1 = "?";
                case 13:
                    return oA1;
            }
        }
    }

    /** d(LR6/H;)LI7/O; */
    public static Object d(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = "module";
        api.kotlin.jvm.internal.p.f(arg1, o0);
        arg1 = ((api.R6.H) arg1).n();
        arg1 = ((api.O6.h) arg1).u();
        o0 = "getCharType(...)";
        api.kotlin.jvm.internal.p.e(arg1, o0);
        return arg1;
    }

    /** e(C)Z */
    public static int e(Object self, int arg1) throws Throwable {
        Object oA1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg1 = api.java.lang.Character.getType$2(arg1);
                    arg1 = (byte) arg1;
                    if (arg1 == 0) { block = 8; continue; }
                case 1:
                    i0 = 13;
                    if (arg1 == i0) { block = 8; continue; }
                case 2:
                    i0 = 14;
                    if (arg1 == i0) { block = 8; continue; }
                case 3:
                    i0 = 15;
                    if (arg1 == i0) { block = 8; continue; }
                case 4:
                    i0 = 16;
                    if (arg1 == i0) { block = 8; continue; }
                case 5:
                    i0 = 18;
                    if (arg1 == i0) { block = 8; continue; }
                case 6:
                    i0 = 19;
                    if (arg1 == i0) { block = 8; continue; }
                case 7:
                    arg1 = 1;
                    block = 9; continue;
                case 8:
                    arg1 = 0;
                    oA1 = null;
                case 9:
                    return arg1;
            }
        }
    }

    /** toString()Ljava/lang/String; */
    public static Object $toString(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0;
        o0 = ((api.w7.g) self).b();
        o0 = bridge.Runtime.cast(o0, api.java.lang.Character.class);
        i0 = ((api.java.lang.Character) o0).charValue();
        o0 = api.java.lang.Integer.valueOf(i0);
        o1 = ((api.w7.g) self).b();
        o1 = bridge.Runtime.cast(o1, api.java.lang.Character.class);
        i1 = ((api.java.lang.Character) o1).charValue();
        o1 = ((api.w7.e) self).c(i1);
        o0 = new api.java.lang.Object[] {(api.java.lang.Object) o0, (api.java.lang.Object) o1};
        i1 = 2;
        o0 = api.java.util.Arrays.copyOf$2(o0, i1);
        o1 = "\\u%04X (\'%s\')";
        o0 = api.java.lang.String.format(o1, o0);
        o1 = "format(...)";
        api.kotlin.jvm.internal.p.e(o0, o1);
        return o0;
    }
}
