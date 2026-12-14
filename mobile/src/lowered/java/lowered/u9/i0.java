package lowered.u9;

/** u9.i0 */
public final class i0 {
    /** Lu9/j0; */
    public Object m;
    /** Ljava/util/BitSet; */
    public Object n;

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        ((api.u9.v0) self).$init();
        return;
    }

    /** A(Lu9/u;Lu9/n;Z)V */
    public static void A(Object self, Object arg1, Object arg2, int arg3) throws Throwable {
        Object o0 = null, o2 = null, oA3 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg2 = ((api.u9.i0) self).m;
                    i0 = 0;
                    o0 = null;
                    ((api.u9.j0) arg2).A(arg1, o0, arg3);
                    arg2 = ((api.u9.i0) self).n;
                    iA2 = ((api.java.util.BitSet) arg2).length();
                    arg3 = 0;
                    oA3 = null;
                    i0 = arg3;
                    i1 = i0;
                case 1:
                    if (i0 >= iA2) { block = 9; continue; }
                case 2:
                    o2 = ((api.u9.i0) self).n;
                    i2 = ((api.java.util.BitSet) o2).get(i0);
                    i3 = 7;
                    if (i2 == 0) { block = 4; continue; }
                case 3:
                    i2 = i0 % 8;
                    i2 = 7 - i2;
                    i4 = 1;
                    i2 = i4 << i2;
                    block = 5; continue;
                case 4:
                    i2 = arg3;
                case 5:
                    i1 = i1 | i2;
                    i2 = i0 % 8;
                    if (i2 == i3) { block = 7; continue; }
                case 6:
                    i2 = iA2 + -1;
                    if (i0 != i2) { block = 8; continue; }
                case 7:
                    ((api.u9.u) arg1).l(i1);
                    i1 = arg3;
                case 8:
                    i0 = i0 + 1;
                    block = 1; continue;
                case 9:
                    return;
            }
        }
    }

    /** o()Lu9/v0; */
    public static Object o(Object self) throws Throwable {
        Object o0 = null;
        o0 = api.u9.i0.$allocate();
        ((api.u9.i0) o0).$init();
        return o0;
    }

    /** y(Lu9/s;)V */
    public static void y(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o5 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.u9.j0.$allocate();
                    ((api.u9.j0) o0).$init$2(arg1);
                    ((api.u9.i0) self).m = o0;
                    o0 = api.java.util.BitSet.$allocate();
                    ((api.java.util.BitSet) o0).$init();
                    ((api.u9.i0) self).n = o0;
                    i0 = ((api.u9.s) arg1).k();
                    i1 = 0;
                    o1 = null;
                    i2 = i1;
                case 1:
                    if (i2 >= i0) { block = 8; continue; }
                case 2:
                    i3 = ((api.u9.s) arg1).j();
                    i4 = i1;
                case 3:
                    i5 = 8;
                    if (i4 >= i5) { block = 7; continue; }
                case 4:
                    i5 = 7 - i4;
                    i6 = 1;
                    i5 = i6 << i5;
                    i5 = i5 & i3;
                    if (i5 == 0) { block = 6; continue; }
                case 5:
                    o5 = ((api.u9.i0) self).n;
                    i6 = i2 * 8;
                    i6 = i6 + i4;
                    ((api.java.util.BitSet) o5).set(i6);
                case 6:
                    i4 = i4 + 1;
                    block = 3; continue;
                case 7:
                    i2 = i2 + 1;
                    block = 1; continue;
                case 8:
                    return;
            }
        }
    }

    /** z()Ljava/lang/String; */
    public static Object z(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i1 = 0, i2 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.java.lang.StringBuffer.$allocate();
                    ((api.java.lang.StringBuffer) o0).$init();
                    o1 = ((api.u9.i0) self).m;
                    ((api.java.lang.StringBuffer) o0).append$2(o1);
                    o1 = ((api.u9.i0) self).n;
                    i1 = ((api.java.util.BitSet) o1).length();
                    i2 = 0;
                    o2 = null;
                case 1:
                    if (i2 >= i1) { block = 5; continue; }
                case 2:
                    o3 = ((api.u9.i0) self).n;
                    i3 = ((api.java.util.BitSet) o3).get(i2);
                    if (i3 == 0) { block = 4; continue; }
                case 3:
                    o3 = " ";
                    ((api.java.lang.StringBuffer) o0).append(o3);
                    o3 = api.u9.X0.d(i2);
                    ((api.java.lang.StringBuffer) o0).append(o3);
                case 4:
                    i2 = i2 + 1;
                    i2 = (short) i2;
                    block = 1; continue;
                case 5:
                    o0 = ((api.java.lang.StringBuffer) o0).$toString();
                    return o0;
            }
        }
    }
}
